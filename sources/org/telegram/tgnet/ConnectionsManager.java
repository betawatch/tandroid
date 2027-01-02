package org.telegram.tgnet;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.KeepAliveJob;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ConnectionsManager extends ih0 {
    public static final int ConnectionStateConnected = 3;
    public static final int ConnectionStateConnecting = 1;
    public static final int ConnectionStateConnectingToProxy = 4;
    public static final int ConnectionStateUpdating = 5;
    public static final int ConnectionStateWaitingForNetwork = 2;
    public static final int ConnectionTypeDownload = 2;
    public static final int ConnectionTypeDownload2 = 65538;
    public static final int ConnectionTypeGeneric = 1;
    public static final int ConnectionTypePush = 8;
    public static final int ConnectionTypeUpload = 4;
    public static final int DEFAULT_DATACENTER_ID = Integer.MAX_VALUE;
    public static final int DownloadConnectionsCount = 8;
    public static final int FileTypeAudio = 50331648;
    public static final int FileTypeFile = 67108864;
    public static final int FileTypePhoto = 16777216;
    public static final int FileTypeVideo = 33554432;
    public static final int RequestFlagCanCompress = 4;
    public static final int RequestFlagDoNotWaitFloodWait = 1024;
    public static final int RequestFlagDownloadByteBudget = 262144;
    public static final int RequestFlagEnableUnauthorized = 1;
    public static final int RequestFlagFailOnServerErrors = 2;
    public static final int RequestFlagFailOnServerErrorsExceptFloodWait = 65536;
    public static final int RequestFlagForceDownload = 32;
    public static final int RequestFlagInvokeAfter = 64;
    public static final int RequestFlagListenAfterCancel = 2048;
    public static final int RequestFlagNeedQuickAck = 128;
    public static final int RequestFlagSmallDownload = 131072;
    public static final int RequestFlagTryDifferentDc = 16;
    public static final int RequestFlagWithoutLogin = 8;
    public static final byte USE_IPV4_IPV6_RANDOM = 2;
    public static final byte USE_IPV4_ONLY = 0;
    public static final byte USE_IPV6_ONLY = 1;
    public static final int UploadConnectionsCountPremium = 8;
    private static AsyncTask currentTask;
    private static long lastDnsRequestTime;
    private boolean appPaused;
    private int appResumeCount;
    private int connectionState;
    private boolean forceTryIpV6;
    private boolean isUpdating;
    private long lastPauseTime;
    private AtomicInteger lastRequestToken;
    private final ConcurrentHashMap<Integer, RequestCallbacks> requestCallbacks;
    public static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
    private static int lastClassGuid = 1;
    private static final ConnectionsManager[] Instance = new ConnectionsManager[4];
    public static long lastPremiumFloodWaitShown = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    static class GoogleDnsLoadTask extends AsyncTask<Void, Void, NativeByteBuffer> {
        private int currentAccount;
        private int responseDate;

        public GoogleDnsLoadTask(int i) {
            this.currentAccount = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$doInBackground$0(String str, String str2) {
            int length = str.length();
            int length2 = str2.length();
            if (length > length2) {
                return -1;
            }
            return length < length2 ? 1 : 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onPostExecute$1(NativeByteBuffer nativeByteBuffer) {
            xc4.b("3. currentTask = null, result = " + nativeByteBuffer);
            ConnectionsManager.currentTask = null;
            if (nativeByteBuffer != null) {
                int i = this.currentAccount;
                ConnectionsManager.native_applyDnsConfig(i, nativeByteBuffer.address, yhf.h(l5.a(i).a).d(), this.responseDate);
                return;
            }
            if (i21.a) {
                xc4.b("failed to get google result");
                xc4.b("start mozilla task");
            }
            MozillaDnsLoadTask mozillaDnsLoadTask = new MozillaDnsLoadTask(this.currentAccount);
            mozillaDnsLoadTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
            xc4.b("4. currentTask = mozilla");
            ConnectionsManager.currentTask = mozillaDnsLoadTask;
        }

        @Override // android.os.AsyncTask
        public NativeByteBuffer doInBackground(Void... voidArr) {
            ByteArrayOutputStream byteArrayOutputStream;
            InputStream inputStream;
            int read;
            boolean z = false;
            z = false;
            try {
                String str = ConnectionsManager.native_isTestBackend(this.currentAccount) != 0 ? "tapv3.stel.com" : rd7.w1(l5.a(this.currentAccount).a).w3;
                int nextInt = Utilities.b.nextInt(jq7.A1) + 13;
                StringBuilder sb = new StringBuilder(nextInt);
                for (int i = 0; i < nextInt; i++) {
                    sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(Utilities.b.nextInt(62)));
                }
                URLConnection openConnection = new URL("https://dns.google.com/resolve?name=" + str + "&type=ANY&random_padding=" + ((Object) sb)).openConnection();
                openConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (iPhone; CPU iPhone OS 10_0 like Mac OS X) AppleWebKit/602.1.38 (KHTML, like Gecko) Version/10.0 Mobile/14A5297c Safari/602.1");
                openConnection.setConnectTimeout(5000);
                openConnection.setReadTimeout(5000);
                openConnection.connect();
                inputStream = openConnection.getInputStream();
                try {
                    this.responseDate = (int) (openConnection.getDate() / 1000);
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                inputStream = null;
            }
            try {
                byte[] bArr = new byte[32768];
                while (!isCancelled() && (read = inputStream.read(bArr)) > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                JSONArray jSONArray = y8i.c(new String(byteArrayOutputStream.toByteArray())).getJSONArray("Answer");
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    if (jSONObject.getInt(TeXSymbolParser.TYPE_ATTR) == 16) {
                        arrayList.add(jSONObject.getString("data"));
                    }
                }
                Collections.sort(arrayList, new a(z ? (byte) 1 : (byte) 0));
                StringBuilder sb2 = new StringBuilder();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    sb2.append(((String) arrayList.get(i3)).replace("\"", ""));
                }
                byte[] decode = Base64.decode(sb2.toString(), 0);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(decode.length);
                nativeByteBuffer.writeBytes(decode);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th3) {
                        xc4.g(th3, true);
                    }
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
                return nativeByteBuffer;
            } catch (Throwable th4) {
                th = th4;
                try {
                    if (!(th instanceof SocketTimeoutException) && !(th instanceof SSLException)) {
                        z = true;
                    }
                    xc4.g(th, z);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th5) {
                            xc4.g(th5, true);
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return null;
                } finally {
                }
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(NativeByteBuffer nativeByteBuffer) {
            Utilities.d.b(new b(this, nativeByteBuffer, (byte) 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    static class MozillaDnsLoadTask extends AsyncTask<Void, Void, NativeByteBuffer> {
        private int currentAccount;
        private int responseDate;

        public MozillaDnsLoadTask(int i) {
            this.currentAccount = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$doInBackground$0(String str, String str2) {
            int length = str.length();
            int length2 = str2.length();
            if (length > length2) {
                return -1;
            }
            return length < length2 ? 1 : 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onPostExecute$1(NativeByteBuffer nativeByteBuffer) {
            xc4.b("5. currentTask = null");
            ConnectionsManager.currentTask = null;
            if (nativeByteBuffer != null) {
                int i = this.currentAccount;
                ConnectionsManager.native_applyDnsConfig(i, nativeByteBuffer.address, yhf.h(l5.a(i).a).d(), this.responseDate);
            } else if (i21.a) {
                xc4.b("failed to get mozilla txt result");
            }
        }

        @Override // android.os.AsyncTask
        public NativeByteBuffer doInBackground(Void... voidArr) {
            ByteArrayOutputStream byteArrayOutputStream;
            InputStream inputStream;
            int read;
            boolean z = true;
            char c = 1;
            try {
                String str = ConnectionsManager.native_isTestBackend(this.currentAccount) != 0 ? "tapv3.stel.com" : rd7.w1(l5.a(this.currentAccount).a).w3;
                int nextInt = Utilities.b.nextInt(jq7.A1) + 13;
                StringBuilder sb = new StringBuilder(nextInt);
                for (int i = 0; i < nextInt; i++) {
                    sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(Utilities.b.nextInt(62)));
                }
                URLConnection openConnection = new URL("https://mozilla.cloudflare-dns.com/dns-query?name=" + str + "&type=TXT&random_padding=" + ((Object) sb)).openConnection();
                openConnection.addRequestProperty("User-Agent", "Mozilla/5.0 (iPhone; CPU iPhone OS 10_0 like Mac OS X) AppleWebKit/602.1.38 (KHTML, like Gecko) Version/10.0 Mobile/14A5297c Safari/602.1");
                openConnection.addRequestProperty("accept", "application/dns-json");
                openConnection.setConnectTimeout(5000);
                openConnection.setReadTimeout(5000);
                openConnection.connect();
                inputStream = openConnection.getInputStream();
                try {
                    this.responseDate = (int) (openConnection.getDate() / 1000);
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[32768];
                        while (!isCancelled() && (read = inputStream.read(bArr)) > 0) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                        JSONArray jSONArray = y8i.c(new String(byteArrayOutputStream.toByteArray())).getJSONArray("Answer");
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            if (jSONObject.getInt(TeXSymbolParser.TYPE_ATTR) == 16) {
                                arrayList.add(jSONObject.getString("data"));
                            }
                        }
                        Collections.sort(arrayList, new a(c == true ? 1 : 0));
                        StringBuilder sb2 = new StringBuilder();
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            sb2.append(((String) arrayList.get(i3)).replace("\"", ""));
                        }
                        byte[] decode = Base64.decode(sb2.toString(), 0);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(decode.length);
                        nativeByteBuffer.writeBytes(decode);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th) {
                                xc4.g(th, true);
                            }
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused) {
                        }
                        return nativeByteBuffer;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            xc4.g(th, false);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th3) {
                                    xc4.g(th3, true);
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = null;
                inputStream = null;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(NativeByteBuffer nativeByteBuffer) {
            Utilities.d.b(new b(this, nativeByteBuffer, (byte) 1));
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    private static class RequestCallbacks {
        public Runnable onCancelled;
        public RequestDelegateInternal onComplete;
        public QuickAckDelegate onQuickAck;
        public WriteToSocketDelegate onWriteToSocket;
        public final TLMethod<?> request;
        public final long startRequestTime;

        public RequestCallbacks(TLMethod<?> tLMethod, long j, RequestDelegateInternal requestDelegateInternal, QuickAckDelegate quickAckDelegate, WriteToSocketDelegate writeToSocketDelegate) {
            this.request = tLMethod;
            this.startRequestTime = j;
            this.onComplete = requestDelegateInternal;
            this.onQuickAck = quickAckDelegate;
            this.onWriteToSocket = writeToSocketDelegate;
        }
    }

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class RequestException extends RuntimeException {
        public final int code;
        public final String text;

        public RequestException(bvb bvbVar) {
            super((bvbVar == null || (r0 = bvbVar.text) == null) ? null : r0);
            String str;
            if (bvbVar != null) {
                this.code = bvbVar.code;
                this.text = bvbVar.text;
            } else {
                this.code = 0;
                this.text = "NULL";
            }
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.text;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectionsManager(int i) {
        super(i);
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i2;
        String str7;
        byte b;
        File R0;
        String str8 = "";
        this.lastPauseTime = System.currentTimeMillis();
        this.appPaused = true;
        this.lastRequestToken = new AtomicInteger(1);
        this.requestCallbacks = new ConcurrentHashMap<>();
        this.connectionState = native_getConnectionState(this.currentAccount);
        File h = org.telegram.messenger.a.h();
        if (i != 0) {
            File file = new File(h, dja.j(i, "account"));
            file.mkdirs();
            h = file;
        }
        String file2 = h.toString();
        boolean isPushConnectionEnabled = isPushConnectionEnabled();
        try {
            str4 = md6.Q0().toLowerCase();
            str5 = md6.I0().toLowerCase();
            str3 = Build.MANUFACTURER + Build.MODEL;
            PackageInfo packageInfo = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0);
            String str9 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
            boolean z = i21.a;
            str2 = str9.concat(" beta");
            str = "SDK " + Build.VERSION.SDK_INT;
        } catch (Exception unused) {
            str = "SDK " + Build.VERSION.SDK_INT;
            str2 = "App version unknown";
            str3 = "Android unknown";
            str4 = "en";
            str5 = "";
        }
        String str10 = str4.trim().length() != 0 ? str4 : "en";
        String str11 = str3.trim().length() != 0 ? str3 : "Android unknown";
        str2 = str2.trim().length() == 0 ? "App version unknown" : str2;
        str = str.trim().length() == 0 ? "SDK Unknown" : str;
        getUserConfig().r();
        String regId = getRegId();
        Typeface typeface = pm.a;
        try {
            str6 = Utilities.f(Utilities.p(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 64).signatures[0].toByteArray()))).getEncoded()));
        } catch (Throwable unused2) {
            str6 = "";
        }
        int dSTSavings = (TimeZone.getDefault().getDSTSavings() + TimeZone.getDefault().getRawOffset()) / 1000;
        this.forceTryIpV6 = (this.currentAccount == 0 ? org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0) : op1.l(new StringBuilder("mainconfig"), this.currentAccount, org.telegram.messenger.a.b, 0)).getBoolean("forceTryIpV6", false);
        boolean z2 = getUserConfig().f() != null ? getUserConfig().f().premium : false;
        int d = yda.d();
        String str12 = str5;
        String str13 = str10;
        byte b2 = i21.d;
        boolean z3 = xc4.j;
        if (i21.a) {
            try {
                R0 = pm.R0();
            } catch (Throwable th) {
                th = th;
                i2 = d;
            }
            if (R0 != null) {
                xc4 j = xc4.j();
                StringBuilder sb = new StringBuilder();
                i2 = d;
                try {
                    str7 = str11;
                    b = b2;
                    try {
                        sb.append(xc4.j().c.format(System.currentTimeMillis()));
                        sb.append("_net.txt");
                        j.f = new File(R0, sb.toString());
                        str8 = xc4.j().f.getAbsolutePath();
                    } catch (Throwable th2) {
                        th = th2;
                        th.printStackTrace();
                        init(i2, 240, b, str7, str, str2, str12, str13, file2, str8, regId, str6, dSTSavings, getUserConfig().e(), z2, isPushConnectionEnabled);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str7 = str11;
                    b = b2;
                    th.printStackTrace();
                    init(i2, 240, b, str7, str, str2, str12, str13, file2, str8, regId, str6, dSTSavings, getUserConfig().e(), z2, isPushConnectionEnabled);
                }
                init(i2, 240, b, str7, str, str2, str12, str13, file2, str8, regId, str6, dSTSavings, getUserConfig().e(), z2, isPushConnectionEnabled);
            }
        }
        i2 = d;
        str7 = str11;
        b = b2;
        init(i2, 240, b, str7, str, str2, str12, str13, file2, str8, regId, str6, dSTSavings, getUserConfig().e(), z2, isPushConnectionEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkWebProxyInternal(zy8 zy8Var, int i, RequestTimeDelegate requestTimeDelegate) {
        native_checkProxy(this.currentAccount, "127.0.0.1", i, "", "", zy8Var.f, requestTimeDelegate);
    }

    public static int generateClassGuid() {
        int i = lastClassGuid;
        lastClassGuid = i + 1;
        return i;
    }

    public static int getInitFlags() {
        if (!s24.l(org.telegram.messenger.a.b).h()) {
            return 0;
        }
        if (!i21.a) {
            return 1024;
        }
        xc4.b("detected emu");
        return 1024;
    }

    public static ConnectionsManager getInstance(int i) {
        ConnectionsManager connectionsManager;
        ConnectionsManager[] connectionsManagerArr = Instance;
        ConnectionsManager connectionsManager2 = connectionsManagerArr[i];
        if (connectionsManager2 != null) {
            return connectionsManager2;
        }
        synchronized (ConnectionsManager.class) {
            connectionsManager = connectionsManagerArr[i];
            if (connectionsManager == null) {
                connectionsManager = new ConnectionsManager(i);
                connectionsManagerArr[i] = connectionsManager;
            }
        }
        return connectionsManager;
    }

    private String getRegId() {
        String str = yda.f;
        if (!TextUtils.isEmpty(str) && yda.e == 13) {
            str = b50.i("huawei://", str);
        }
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(yda.g)) {
            str = yda.g;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder p = qm8.p("__", yda.e == 2 ? "FIREBASE" : "HUAWEI", "_GENERATING_SINCE_");
        p.append(getCurrentTime());
        p.append("__");
        String sb = p.toString();
        yda.g = sb;
        return sb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cancelRequest$8(Runnable runnable) {
        Utilities.d.b(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelRequest$9(Runnable runnable, int i, boolean z) {
        if (runnable != null) {
            listenCancel(i, new ps2(runnable, (byte) 0));
        }
        native_cancelRequest(this.currentAccount, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelRequestsForGuid$10(int i) {
        native_cancelRequestsForGuid(this.currentAccount, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$failNotRunningRequest$0(int i) {
        native_failNotRunningRequest(this.currentAccount, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onCaptchaCheck$25(final int i, final int i2, final int i3, final String str, String str2) {
        final cc1 cc1Var = new cc1(i, i2, i3);
        Activity v0 = pm.v0();
        if (v0 != null) {
            Recaptcha.getTasksClient(v0.getApplication(), str2).addOnSuccessListener(new OnSuccessListener() { // from class: zb1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    String str3;
                    RecaptchaAction recaptchaAction;
                    RecaptchaTasksClient recaptchaTasksClient = (RecaptchaTasksClient) obj;
                    str3 = str;
                    str3.getClass();
                    switch (str3) {
                        case "SIGNUP":
                        case "signup":
                            recaptchaAction = RecaptchaAction.SIGNUP;
                            break;
                        case "LOGIN":
                        case "login":
                            recaptchaAction = RecaptchaAction.LOGIN;
                            break;
                        default:
                            recaptchaAction = RecaptchaAction.custom(str3);
                            break;
                    }
                    Task<String> executeTask = recaptchaTasksClient.executeTask(recaptchaAction);
                    final int i4 = i;
                    final int i5 = i2;
                    final int i6 = i3;
                    final cc1 cc1Var2 = cc1Var;
                    executeTask.addOnSuccessListener(new OnSuccessListener() { // from class: bc1
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj2) {
                            String str4 = (String) obj2;
                            if (i21.a) {
                                String concat = str4 == null ? "null" : str4.substring(0, Math.min(24, str4.length())).concat("...");
                                StringBuilder p = sr2.p("CaptchaController: got token for account=", i4, ", request=", i5, ", generation=");
                                p.append(i6);
                                p.append(", token=");
                                p.append(concat);
                                p.append(", length=");
                                b50.q(str4 != null ? str4.length() : 0, p);
                            }
                            cc1 cc1Var3 = cc1Var2;
                            if (str4 == null) {
                                cc1Var3.a("RECAPTCHA_FAILED_TOKEN_NULL");
                            } else {
                                cc1Var3.a(str4);
                            }
                        }
                    }).addOnFailureListener(new ac1(cc1Var2, (byte) 1));
                }
            }).addOnFailureListener(new ac1(cc1Var, (byte) 0));
        } else {
            xc4.d("CaptchaController: no activity found");
            cc1Var.a("RECAPTCHA_FAILED_NO_ACTIVITY");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onConnectionStateChanged$14(int i, int i2) {
        getInstance(i).connectionState = i2;
        sa9 sa9Var = ab4.a;
        if (i2 != 3 && i2 != 5) {
            ab4.a(ab4.k.n0(i, 0, 0, true));
        }
        jq7.f(l5.a(i).a).k(jq7.V1, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onIntegrityCheckClassic$22(int i, long j, int i2, String str, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            StringBuilder m = dja.m(i, "account", ": integrity check gave null token in ");
            m.append(System.currentTimeMillis() - j);
            m.append("ms");
            xc4.d(m.toString());
            native_receivedIntegrityCheckClassic(i, i2, str, "PLAYINTEGRITY_FAILED_EXCEPTION_NULL");
            return;
        }
        xc4.b("account" + i + ": integrity check successfully gave token: " + str2 + " in " + (System.currentTimeMillis() - j) + "ms");
        try {
            native_receivedIntegrityCheckClassic(i, i2, str, str2);
        } catch (Exception e) {
            xc4.e("receivedIntegrityCheckClassic failed", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onIntegrityCheckClassic$23(int i, long j, int i2, String str, Exception exc) {
        StringBuilder m = dja.m(i, "account", ": integrity check failed to give a token in ");
        m.append(System.currentTimeMillis() - j);
        m.append("ms");
        xc4.e(m.toString(), exc);
        native_receivedIntegrityCheckClassic(i, i2, str, "PLAYINTEGRITY_FAILED_EXCEPTION_" + pj6.E1(exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onIntegrityCheckClassic$24(int i, String str, String str2, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("account");
        sb.append(i);
        sb.append(": server requests integrity classic check with project = ");
        sb.append(str);
        sb.append(" nonce = ");
        s98.q(str2, sb);
        try {
            IntegrityManagerFactory.create(org.telegram.messenger.a.b).requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str2).setCloudProjectNumber(Long.parseLong(str)).build()).addOnSuccessListener(new ts2(i, currentTimeMillis, str2, i2)).addOnFailureListener(new ts2(i, currentTimeMillis, str2, i2));
        } catch (Exception unused) {
            xc4.b("account" + i + ": integrity check failes to parse project id");
            native_receivedIntegrityCheckClassic(i, i2, str2, "PLAYINTEGRITY_FAILED_EXCEPTION_NOPROJECT");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onLogout$15(int i) {
        int i2 = l5.a(i).a;
        if (yhf.h(i2).e() != 0) {
            yhf.h(i2).b();
            rd7.w1(i2).O3(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onPremiumFloodWait$20(boolean z, int i, int i2) {
        boolean z2;
        dc4 dc4Var = null;
        le4 le4Var = null;
        if (z) {
            Iterator it = sc4.I(i).h.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                le4 le4Var2 = (le4) it.next();
                if (le4Var2 != null && le4Var2.q.contains(Integer.valueOf(i2))) {
                    le4Var = le4Var2;
                    break;
                }
            }
            if (le4Var != null) {
                z2 = !le4Var.T;
                le4Var.T = true;
            }
            z2 = false;
        } else {
            Iterator it2 = sc4.I(i).w.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                dc4 dc4Var2 = (dc4) it2.next();
                if (dc4Var2 != null && dc4Var2.C0.contains(Integer.valueOf(i2))) {
                    dc4Var = dc4Var2;
                    break;
                }
            }
            if (dc4Var != null) {
                z2 = !dc4Var.l;
                dc4Var.l = true;
            }
            z2 = false;
        }
        if (z2) {
            jq7.f(i).k(jq7.z3, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPremiumFloodWait$21(int i, boolean z, int i2) {
        if (yhf.w0 != i) {
            return;
        }
        pm.h3(new os2(z, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onRequestNewServerIpAndPort$16(int i, boolean z, int i2) {
        xc4.b("13. currentTask == " + currentTask);
        if (currentTask != null || ((i == 0 && Math.abs(lastDnsRequestTime - System.currentTimeMillis()) < 10000) || !z)) {
            if (i21.a) {
                xc4.b("don't start task, current task = " + currentTask + " next task = " + i + " time diff = " + Math.abs(lastDnsRequestTime - System.currentTimeMillis()) + " network = " + org.telegram.messenger.a.r());
                return;
            }
            return;
        }
        lastDnsRequestTime = System.currentTimeMillis();
        if (i == 2) {
            if (i21.a) {
                xc4.b("start mozilla txt task");
            }
            MozillaDnsLoadTask mozillaDnsLoadTask = new MozillaDnsLoadTask(i2);
            mozillaDnsLoadTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
            xc4.b("9. currentTask = mozilla");
            currentTask = mozillaDnsLoadTask;
            return;
        }
        if (i21.a) {
            xc4.b("start google txt task");
        }
        GoogleDnsLoadTask googleDnsLoadTask = new GoogleDnsLoadTask(i2);
        googleDnsLoadTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
        xc4.b("11. currentTask = dnstxt");
        currentTask = googleDnsLoadTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onRequestNewServerIpAndPort$17(int i, int i2) {
        Utilities.d.b(new os2(i, org.telegram.messenger.a.r(), i2, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onSessionCreated$13(int i) {
        rd7.w1(l5.a(i).a).Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onUnparsedMessageReceived$11(int i, k8d k8dVar) {
        rd7.w1(l5.a(i).a).d4(k8dVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onUpdate$12(int i) {
        rd7.w1(l5.a(i).a).M5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onUpdateConfig$18(int i, mpb mpbVar) {
        pm.h3(new he2(rd7.w1(l5.a(i).a), mpbVar, (byte) 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$sendRequestInternal$6(RequestDelegate requestDelegate, TLObject tLObject, bvb bvbVar, RequestDelegateTimestamp requestDelegateTimestamp, long j) {
        if (requestDelegate != null) {
            requestDelegate.run(tLObject, bvbVar);
        } else if (requestDelegateTimestamp != null) {
            requestDelegateTimestamp.run(tLObject, bvbVar, j);
        } else if (tLObject instanceof k8d) {
            CountDownLatch countDownLatch = KeepAliveJob.a;
            Utilities.e.b(new yn3((byte) 16));
            rd7.w1(l5.a(this.currentAccount).a).d4((k8d) tLObject, false);
        }
        if (tLObject != null) {
            tLObject.freeResources();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$sendRequestInternal$7(TLMethod tLMethod, int i, long j, RequestDelegate requestDelegate, RequestDelegateTimestamp requestDelegateTimestamp, QuickAckDelegate quickAckDelegate, WriteToSocketDelegate writeToSocketDelegate, int i2, int i3, boolean z, int i4, long j2, int i5, String str, int i6, long j3, long j4, int i7) {
        int i8;
        TLObject tLObject;
        String str2;
        bvb bvbVar = null;
        try {
            if (j2 != 0) {
                NativeByteBuffer wrap = NativeByteBuffer.wrap(j2);
                wrap.setDataSourceType(TLDataSourceType.NETWORK);
                wrap.reused = true;
                i8 = wrap.limit();
                try {
                    tLObject = tLMethod.deserializeResponseT(wrap, wrap.readInt32(true), true);
                } catch (Exception e) {
                    boolean z2 = i21.a;
                    xc4.i(e, true);
                    return;
                }
            } else if (str != null) {
                bvb bvbVar2 = new bvb();
                bvbVar2.code = i5;
                bvbVar2.text = str;
                if (i21.a && i5 != -2000) {
                    xc4.d(tLMethod + " got error " + bvbVar2.code + " " + bvbVar2.text);
                }
                i8 = 0;
                tLObject = null;
                bvbVar = bvbVar2;
            } else {
                i8 = 0;
                tLObject = null;
            }
            if ((i & 2) != 0 && aof.t0.isEmpty()) {
                aa3.d(org.telegram.messenger.a.b).f(i8, Math.max(0L, (System.currentTimeMillis() - j) - native_getCurrentPingTime(this.currentAccount)));
            }
            boolean z3 = i21.a;
            if (tLObject != null) {
                tLObject.networkType = i6;
            }
            if (i21.a) {
                StringBuilder sb = new StringBuilder("java received ");
                sb.append(tLObject);
                if (bvbVar != null) {
                    str2 = " error = " + bvbVar;
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(" messageId = 0x");
                sb.append(Long.toHexString(j4));
                xc4.b(sb.toString());
            }
            if (bvbVar != null) {
                if ("SIM_BIND_REQUIRED".equals(bvbVar.text)) {
                    Utilities.d.b(new gja(lja.n(this.currentAccount), (byte) 8));
                } else if ("SIM_BIND_LIMITED".equals(bvbVar.text)) {
                    Utilities.d.b(new gja(lja.n(this.currentAccount), (byte) 10));
                }
            }
            Utilities.d.b(new qn1((Object) this, (Object) requestDelegate, (Object) tLObject, (TLObject) bvbVar, (Object) requestDelegateTimestamp, j3, (byte) 1));
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRequestTyped$2(Executor executor, qjf qjfVar, TLObject tLObject, bvb bvbVar) {
        if (executor != null) {
            executor.execute(new us2(qjfVar, tLObject, bvbVar, (byte) 0));
        } else {
            qjfVar.a(tLObject, bvbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendRequestTypedAndProcessUpdates$4(Executor executor, qjf qjfVar, k8d k8dVar, bvb bvbVar) {
        if (k8dVar != null) {
            getMessagesController().d4(k8dVar, false);
        }
        if (executor != null) {
            executor.execute(new jo1((Object) qjfVar, (Object) k8dVar, (Object) bvbVar, (byte) 27));
        } else {
            qjfVar.a(k8dVar, bvbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setIsUpdating$19(boolean z) {
        if (this.isUpdating != z) {
            this.isUpdating = z;
            if (this.connectionState == 3) {
                jq7.f(l5.a(this.currentAccount).a).k(jq7.V1, new Object[0]);
            }
        }
    }

    private void listen(int i, TLMethod<?> tLMethod, long j, RequestDelegateInternal requestDelegateInternal, QuickAckDelegate quickAckDelegate, WriteToSocketDelegate writeToSocketDelegate) {
        this.requestCallbacks.put(Integer.valueOf(i), new RequestCallbacks(tLMethod, j, requestDelegateInternal, quickAckDelegate, writeToSocketDelegate));
    }

    private void listenCancel(int i, Runnable runnable) {
        RequestCallbacks requestCallbacks = this.requestCallbacks.get(Integer.valueOf(i));
        if (requestCallbacks != null) {
            requestCallbacks.onCancelled = runnable;
        }
    }

    public static native void native_applyDatacenterAddress(int i, int i2, String str, int i3);

    public static native void native_applyDnsConfig(int i, long j, String str, int i2);

    public static native void native_bindRequestToGuid(int i, int i2, int i3);

    public static native void native_cancelRequest(int i, int i2, boolean z);

    public static native void native_cancelRequestsForGuid(int i, int i2);

    public static native long native_checkProxy(int i, String str, int i2, String str2, String str3, String str4, RequestTimeDelegate requestTimeDelegate);

    public static native void native_cleanUp(int i, boolean z);

    public static native void native_failNotRunningRequest(int i, int i2);

    public static native int native_getConnectionState(int i);

    public static native long native_getCurrentAuthKeyId(int i);

    public static native int native_getCurrentDatacenterId(int i);

    public static native int native_getCurrentPingTime(int i);

    public static native int native_getCurrentTime(int i);

    public static native long native_getCurrentTimeMillis(int i);

    public static native int native_getTimeDifference(int i);

    public static native void native_init(int i, int i2, int i3, int i4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i5, long j, boolean z, boolean z2, boolean z3, int i6, int i7);

    public static native boolean native_isGoodPrime(byte[] bArr, int i);

    public static native int native_isTestBackend(int i);

    public static native void native_moveDatacenter(int i, int i2);

    public static native void native_pauseNetwork(int i);

    public static native void native_receivedCaptchaResult(int i, int i2, int i3, String str);

    public static native void native_receivedIntegrityCheckClassic(int i, int i2, String str, String str2);

    public static native void native_resumeNetwork(int i, boolean z);

    public static native void native_sendRequest(int i, long j, int i2, int i3, int i4, boolean z, int i5, int i6);

    public static native void native_setIpStrategy(int i, byte b);

    public static native void native_setJava(boolean z);

    public static native void native_setLangCode(int i, String str);

    public static native void native_setNetworkAvailable(int i, boolean z, int i2, boolean z2);

    public static native void native_setProxySettings(int i, String str, int i2, String str2, String str3, String str4);

    public static native void native_setPushConnectionEnabled(int i, boolean z);

    public static native void native_setRegId(int i, String str);

    public static native void native_setSimBindFrozen(int i, boolean z);

    public static native void native_setSystemLangCode(int i, String str);

    public static native void native_setUserId(int i, long j);

    public static native void native_switchBackend(int i, boolean z);

    public static native void native_updateDcSettings(int i);

    public static void onBytesReceived(int i, int i2, int i3) {
        try {
            vza.c(i3).f(i2, 6, i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public static void onBytesSent(int i, int i2, int i3) {
        try {
            vza.c(l5.a(i3).a).h(i2, 6, i);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public static void onCaptchaCheck(int i, int i2, int i3, String str, String str2) {
        pm.h3(new vs2(i, i2, i3, str, str2, (byte) 0));
    }

    public static void onConnectionStateChanged(int i, int i2) {
        pm.h3(new ss2(i2, i, (byte) 1));
    }

    public static void onIntegrityCheckClassic(int i, int i2, String str, String str2) {
        pm.h3(new kq1(i, i2, str, str2));
    }

    public static void onInternalPushReceived(int i) {
        CountDownLatch countDownLatch = KeepAliveJob.a;
        Utilities.e.b(new yn3((byte) 17));
    }

    public static void onLogout(int i) {
        pm.h3(new hx0(i, (byte) 3));
    }

    public static void onPremiumFloodWait(int i, int i2, boolean z) {
        pm.h3(new os2(i, z, i2, (byte) 0));
    }

    public static void onRequestClear(int i, int i2, boolean z) {
        ConnectionsManager connectionsManager = getInstance(i);
        if (connectionsManager != null) {
            RequestCallbacks requestCallbacks = connectionsManager.requestCallbacks.get(Integer.valueOf(i2));
            if (!z) {
                if (requestCallbacks != null) {
                    connectionsManager.requestCallbacks.remove(Integer.valueOf(i2));
                }
            } else if (requestCallbacks != null) {
                Runnable runnable = requestCallbacks.onCancelled;
                if (runnable != null) {
                    runnable.run();
                }
                connectionsManager.requestCallbacks.remove(Integer.valueOf(i2));
            }
        }
    }

    public static void onRequestComplete(int i, int i2, long j, int i3, String str, int i4, long j2, long j3, int i5) {
        RequestDelegateInternal requestDelegateInternal;
        ConnectionsManager connectionsManager = getInstance(i);
        if (connectionsManager != null) {
            RequestCallbacks requestCallbacks = connectionsManager.requestCallbacks.get(Integer.valueOf(i2));
            connectionsManager.requestCallbacks.remove(Integer.valueOf(i2));
            if (requestCallbacks == null || (requestDelegateInternal = requestCallbacks.onComplete) == null) {
                return;
            }
            requestDelegateInternal.run(j, i3, str, i4, j2, j3, i5);
        }
    }

    public static void onRequestNewServerIpAndPort(int i, int i2) {
        Utilities.e.b(new ss2(i, i2, (byte) 0));
    }

    public static void onRequestQuickAck(int i, int i2) {
        RequestCallbacks requestCallbacks;
        QuickAckDelegate quickAckDelegate;
        ConnectionsManager connectionsManager = getInstance(i);
        if (connectionsManager == null || (requestCallbacks = connectionsManager.requestCallbacks.get(Integer.valueOf(i2))) == null || (quickAckDelegate = requestCallbacks.onQuickAck) == null) {
            return;
        }
        quickAckDelegate.run();
    }

    public static void onRequestServerError(int i, int i2, int i3, String str, long j) {
        if (!i21.a || getInstance(i).requestCallbacks.get(Integer.valueOf(i2)) == null) {
            return;
        }
        bvb bvbVar = new bvb();
        bvbVar.code = i3;
        bvbVar.text = str;
        boolean z = xc4.j;
    }

    public static void onRequestWriteToSocket(int i, int i2) {
        RequestCallbacks requestCallbacks;
        WriteToSocketDelegate writeToSocketDelegate;
        ConnectionsManager connectionsManager = getInstance(i);
        if (connectionsManager == null || (requestCallbacks = connectionsManager.requestCallbacks.get(Integer.valueOf(i2))) == null || (writeToSocketDelegate = requestCallbacks.onWriteToSocket) == null) {
            return;
        }
        writeToSocketDelegate.run();
    }

    public static void onSessionCreated(int i) {
        Utilities.d.b(new hx0(i, (byte) 2));
    }

    public static void onUnparsedMessageReceived(long j, int i, long j2) {
        byte b = 1;
        try {
            NativeByteBuffer wrap = NativeByteBuffer.wrap(j);
            wrap.setDataSourceType(TLDataSourceType.NETWORK);
            wrap.reused = true;
            int readInt32 = wrap.readInt32(true);
            k8d a = k8d.a(wrap, readInt32, true);
            boolean z = xc4.j;
            boolean z2 = i21.a;
            if (a == null) {
                if (i21.a) {
                    xc4.b(String.format("java received unknown constructor 0x%x", Integer.valueOf(readInt32)));
                    return;
                }
                return;
            }
            if (i21.a) {
                xc4.b("java received " + a);
            }
            CountDownLatch countDownLatch = KeepAliveJob.a;
            Utilities.e.b(new yn3((byte) 16));
            Utilities.d.b(new rg(i, a, b));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public static void onUpdate(int i) {
        Utilities.d.b(new hx0(i, (byte) 1));
    }

    public static void onUpdateConfig(long j, int i) {
        mpb mpbVar;
        try {
            NativeByteBuffer wrap = NativeByteBuffer.wrap(j);
            wrap.reused = true;
            int readInt32 = wrap.readInt32(true);
            if (-870702050 != readInt32) {
                int i2 = mpb.a;
                mpbVar = null;
            } else {
                mpbVar = new mpb();
                mpbVar.dc_options = new ArrayList<>();
            }
            mpb mpbVar2 = (mpb) TLObject.TLdeserialize("config", mpbVar, (InputSerializedData) wrap, readInt32, true);
            if (mpbVar2 != null) {
                Utilities.d.b(new ze(i, (Object) mpbVar2, (byte) 29));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendRequestInternal, reason: merged with bridge method [inline-methods] */
    public void lambda$sendRequest$5(final TLMethod<?> tLMethod, final RequestDelegate requestDelegate, final RequestDelegateTimestamp requestDelegateTimestamp, final QuickAckDelegate quickAckDelegate, final WriteToSocketDelegate writeToSocketDelegate, final int i, final int i2, final int i3, final boolean z, int i4) {
        int i5;
        int i6;
        if (i21.a) {
            StringBuilder sb = new StringBuilder("send request ");
            sb.append(tLMethod);
            sb.append(" with token = ");
            i5 = i4;
            sb.append(i5);
            xc4.b(sb.toString());
        } else {
            i5 = i4;
        }
        try {
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tLMethod.getObjectSize());
            tLMethod.serializeToStream(nativeByteBuffer);
            tLMethod.freeResources();
            final long currentTimeMillis = (i3 & 2) != 0 ? System.currentTimeMillis() : 0L;
            final int i7 = i5;
            listen(i4, tLMethod, currentTimeMillis, new RequestDelegateInternal() { // from class: qs2
                @Override // org.telegram.tgnet.RequestDelegateInternal
                public final void run(long j, int i8, String str, int i9, long j2, long j3, int i10) {
                    ConnectionsManager.this.lambda$sendRequestInternal$7(tLMethod, i3, currentTimeMillis, requestDelegate, requestDelegateTimestamp, quickAckDelegate, writeToSocketDelegate, i, i2, z, i7, j, i8, str, i9, j2, j3, i10);
                }
            }, quickAckDelegate, writeToSocketDelegate);
            if ((i & 262144) != 0 && (i3 & 65535) == 2) {
                if (tLMethod instanceof one) {
                    i6 = ((one) tLMethod).limit;
                } else if (tLMethod instanceof pne) {
                    i6 = ((pne) tLMethod).limit;
                } else if (tLMethod instanceof mne) {
                    i6 = ((mne) tLMethod).limit;
                }
                native_sendRequest(this.currentAccount, nativeByteBuffer.address, i, i2, i3, z, i4, i6);
            }
            i6 = 0;
            native_sendRequest(this.currentAccount, nativeByteBuffer.address, i, i2, i3, z, i4, i6);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public static void setLangCode(String str) {
        String lowerCase = str.replace('_', '-').toLowerCase();
        for (int i = 0; i < 4; i++) {
            native_setLangCode(i, lowerCase);
        }
    }

    public static void setProxySettings(boolean z, zy8 zy8Var) {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        int i2;
        String str5 = "";
        if (z && zy8Var != null && zy8Var.g()) {
            String str6 = zy8Var.b;
            int i3 = zy8Var.c;
            String str7 = zy8Var.d;
            String str8 = zy8Var.e;
            String str9 = zy8Var.f;
            if (zy8Var.a == 3) {
                i = q7g.o(str6, str9);
                if (i == 0) {
                    i = 9;
                }
                str2 = "";
                str3 = str9;
                str5 = "127.0.0.1";
                str = str2;
            } else {
                synchronized (q7g.y) {
                    q7g q7gVar = q7g.z;
                    if (q7gVar != null) {
                        q7gVar.q();
                        q7g.z = null;
                    }
                }
                str5 = str6;
                i = i3;
                str = str7;
                str2 = str8;
                str3 = str9;
            }
        } else {
            q7g.p();
            str = "";
            str2 = str;
            str3 = str2;
            i = 0;
        }
        int i4 = 0;
        while (i4 < 4) {
            if (z && zy8Var != null && zy8Var.g()) {
                str4 = str5;
                i2 = i4;
                native_setProxySettings(i2, str4, i, str, str2, str3);
            } else {
                str4 = str5;
                i2 = i4;
                native_setProxySettings(i2, "", 1080, "", "", "");
            }
            int i5 = l5.a(i2).a;
            if (yhf.h(i5).o()) {
                Utilities.d.b(new vb7(rd7.w1(i5), (byte) 5));
            }
            i4 = i2 + 1;
            str5 = str4;
        }
    }

    public static void setRegId(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str) && i == 13) {
            str = b50.i("huawei://", str);
        }
        if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        if (TextUtils.isEmpty(str2)) {
            StringBuilder p = qm8.p("__", i == 2 ? "FIREBASE" : "HUAWEI", "_GENERATING_SINCE_");
            p.append(getInstance(0).getCurrentTime());
            p.append("__");
            str2 = p.toString();
            yda.g = str2;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            native_setRegId(i2, str2);
        }
    }

    public static void setSystemLangCode(String str) {
        String lowerCase = str.replace('_', '-').toLowerCase();
        for (int i = 0; i < 4; i++) {
            native_setSystemLangCode(i, lowerCase);
        }
    }

    public void applyDatacenterAddress(int i, String str, int i2) {
        native_applyDatacenterAddress(this.currentAccount, i, str, i2);
    }

    public void bindRequestToGuid(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        native_bindRequestToGuid(this.currentAccount, i, i2);
    }

    public void cancelRequest(int i, boolean z, Runnable runnable) {
        Utilities.d.b(new ms1((Object) this, (Object) runnable, i, z, (byte) 2));
    }

    public void cancelRequestsForGuid(int i) {
        Utilities.d.b(new ns2(this, i, (byte) 1));
    }

    public void checkConnection() {
        byte ipStrategy = getIpStrategy();
        if (i21.a) {
            xc4.b("selected ip strategy " + ((int) ipStrategy));
        }
        native_setIpStrategy(this.currentAccount, ipStrategy);
        native_setNetworkAvailable(this.currentAccount, org.telegram.messenger.a.r(), org.telegram.messenger.a.f(), org.telegram.messenger.a.p());
    }

    public long checkProxy(zy8 zy8Var, RequestTimeDelegate requestTimeDelegate) {
        if (zy8Var != null && zy8Var.g()) {
            if (zy8Var.a != 3) {
                return native_checkProxy(this.currentAccount, zy8Var.b, zy8Var.c, zy8Var.d, zy8Var.e, zy8Var.f, requestTimeDelegate);
            }
            m7g m7gVar = m7g.f;
            if (m7gVar == null) {
                synchronized (m7g.class) {
                    m7gVar = m7g.f;
                    if (m7gVar == null) {
                        m7gVar = new m7g((byte) 0);
                        m7g.f = m7gVar;
                    }
                }
            }
            m7g m7gVar2 = m7gVar;
            ql2 ql2Var = new ql2(this, (byte) 1);
            if (zy8Var.a == 3 && zy8Var.g() && requestTimeDelegate != null) {
                pm.h3(new muf((Object) m7gVar2, (Object) ql2Var, (Object) zy8Var, (Object) requestTimeDelegate, (byte) 12));
                return 0L;
            }
            if (requestTimeDelegate != null) {
                requestTimeDelegate.run(-1L);
                return 0L;
            }
        }
        return 0L;
    }

    public void cleanup(boolean z) {
        native_cleanUp(this.currentAccount, z);
    }

    public void failNotRunningRequest(int i) {
        Utilities.d.b(new ns2(this, i, (byte) 0));
    }

    public int getConnectionState() {
        int i = this.connectionState;
        if (i == 3 && this.isUpdating) {
            return 5;
        }
        return i;
    }

    public long getCurrentAuthKeyId() {
        return native_getCurrentAuthKeyId(this.currentAccount);
    }

    public int getCurrentDatacenterId() {
        return native_getCurrentDatacenterId(this.currentAccount);
    }

    public int getCurrentTime() {
        return native_getCurrentTime(this.currentAccount);
    }

    public long getCurrentTimeMillis() {
        return native_getCurrentTimeMillis(this.currentAccount);
    }

    public byte getIpStrategy() {
        if (i21.a) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface nextElement = networkInterfaces.nextElement();
                    if (nextElement.isUp() && !nextElement.isLoopback() && !nextElement.getInterfaceAddresses().isEmpty()) {
                        if (i21.a) {
                            xc4.b("valid interface: " + nextElement);
                        }
                        List<InterfaceAddress> interfaceAddresses = nextElement.getInterfaceAddresses();
                        for (int i = 0; i < interfaceAddresses.size(); i++) {
                            InetAddress address = interfaceAddresses.get(i).getAddress();
                            if (i21.a) {
                                xc4.b("address: " + address.getHostAddress());
                            }
                            if (!address.isLinkLocalAddress() && !address.isLoopbackAddress() && !address.isMulticastAddress() && i21.a) {
                                xc4.b("address is good");
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces2 = NetworkInterface.getNetworkInterfaces();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (networkInterfaces2.hasMoreElements()) {
                NetworkInterface nextElement2 = networkInterfaces2.nextElement();
                if (nextElement2.isUp() && !nextElement2.isLoopback()) {
                    List<InterfaceAddress> interfaceAddresses2 = nextElement2.getInterfaceAddresses();
                    for (int i2 = 0; i2 < interfaceAddresses2.size(); i2++) {
                        InetAddress address2 = interfaceAddresses2.get(i2).getAddress();
                        if (!address2.isLinkLocalAddress() && !address2.isLoopbackAddress() && !address2.isMulticastAddress()) {
                            if (address2 instanceof Inet6Address) {
                                z = true;
                            } else if (address2 instanceof Inet4Address) {
                                if (address2.getHostAddress().startsWith("192.0.0.")) {
                                    z2 = true;
                                } else {
                                    z3 = true;
                                }
                            }
                        }
                    }
                }
            }
            if (z) {
                if (!this.forceTryIpV6) {
                    if (z2) {
                        return (byte) 2;
                    }
                    if (!z3) {
                    }
                }
                return (byte) 1;
            }
        } catch (Throwable th2) {
            xc4.g(th2, true);
        }
        return (byte) 0;
    }

    public long getPauseTime() {
        return this.lastPauseTime;
    }

    public int getTimeDifference() {
        return native_getTimeDifference(this.currentAccount);
    }

    public void init(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i4, long j, boolean z, boolean z2) {
        String str10;
        String str11;
        Context context;
        SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
        zy8 c = zy8.c(sharedPreferences);
        if (sharedPreferences.getBoolean("proxy_enabled", false) && c.g()) {
            if (c.a == 3) {
                int o = q7g.o(c.b, c.f);
                int i5 = this.currentAccount;
                if (o == 0) {
                    o = 9;
                }
                native_setProxySettings(i5, "127.0.0.1", o, "", "", c.f);
            } else {
                native_setProxySettings(this.currentAccount, c.b, c.c, c.d, c.e, c.f);
            }
        }
        try {
            context = org.telegram.messenger.a.b;
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT >= 30) {
            InstallSourceInfo installSourceInfo = context.getPackageManager().getInstallSourceInfo(context.getPackageName());
            if (installSourceInfo != null) {
                str10 = installSourceInfo.getInitiatingPackageName();
                if (str10 == null) {
                    try {
                        str10 = installSourceInfo.getInstallingPackageName();
                    } catch (Throwable unused2) {
                    }
                }
            }
            str10 = "";
        } else {
            str10 = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        }
        String str12 = str10 == null ? "" : str10;
        try {
            str11 = org.telegram.messenger.a.b.getPackageName();
        } catch (Throwable unused3) {
            str11 = "";
        }
        native_init(this.currentAccount, i, i2, i3, str, str2, str3, str4, str5, str6, str7, str8, str9, str12, str11 == null ? "" : str11, i4, j, z, z2, org.telegram.messenger.a.r(), org.telegram.messenger.a.f(), yda.u());
        checkConnection();
    }

    public boolean isPushConnectionEnabled() {
        SharedPreferences h1 = rd7.h1();
        return h1.contains("pushConnection") ? h1.getBoolean("pushConnection", true) : rd7.w1(yhf.w0).d4.getBoolean("backgroundConnection", false);
    }

    public boolean isTestBackend() {
        return native_isTestBackend(this.currentAccount) != 0;
    }

    public void resumeNetworkMaybe() {
        native_resumeNetwork(this.currentAccount, true);
    }

    public int sendRequest(final TLMethod<?> tLMethod, final RequestDelegate requestDelegate, final RequestDelegateTimestamp requestDelegateTimestamp, final QuickAckDelegate quickAckDelegate, final WriteToSocketDelegate writeToSocketDelegate, final int i, final int i2, final int i3, final boolean z) {
        final int andIncrement = this.lastRequestToken.getAndIncrement();
        Utilities.d.b(new Runnable() { // from class: rs2
            @Override // java.lang.Runnable
            public final void run() {
                ConnectionsManager.this.lambda$sendRequest$5(tLMethod, requestDelegate, requestDelegateTimestamp, quickAckDelegate, writeToSocketDelegate, i, i2, i3, z, andIncrement);
            }
        });
        return andIncrement;
    }

    public int sendRequestSync(TLMethod<?> tLMethod, RequestDelegate requestDelegate, QuickAckDelegate quickAckDelegate, WriteToSocketDelegate writeToSocketDelegate, int i, int i2, int i3, boolean z) {
        int andIncrement = this.lastRequestToken.getAndIncrement();
        lambda$sendRequest$5(tLMethod, requestDelegate, null, quickAckDelegate, writeToSocketDelegate, i, i2, i3, z, andIncrement);
        return andIncrement;
    }

    public <T extends TLObject> int sendRequestTyped(TLMethod<T> tLMethod, Executor executor, qjf qjfVar, int i, int i2) {
        return sendRequest(tLMethod, new ym(executor, qjfVar, (byte) 25), null, null, null, i2, i, 1, true);
    }

    public int sendRequestTypedAndProcessUpdates(TLMethod<k8d> tLMethod, Executor executor, qjf qjfVar) {
        return sendRequestTypedAndProcessUpdates(tLMethod, executor, qjfVar, DEFAULT_DATACENTER_ID, 0);
    }

    public void setAppPaused(boolean z, boolean z2) {
        if (!z2) {
            this.appPaused = z;
            if (i21.a) {
                xc4.b("app paused = " + z);
            }
            int i = this.appResumeCount;
            if (z) {
                this.appResumeCount = i - 1;
            } else {
                this.appResumeCount = i + 1;
            }
            if (i21.a) {
                b50.q(this.appResumeCount, new StringBuilder("app resume count "));
            }
            if (this.appResumeCount < 0) {
                this.appResumeCount = 0;
            }
        }
        if (this.appResumeCount == 0) {
            if (this.lastPauseTime == 0) {
                this.lastPauseTime = System.currentTimeMillis();
            }
            native_pauseNetwork(this.currentAccount);
        } else {
            if (this.appPaused) {
                return;
            }
            if (i21.a) {
                xc4.b("reset app pause time");
            }
            if (this.lastPauseTime != 0 && System.currentTimeMillis() - this.lastPauseTime > 5000) {
                wu2 contactsController = getContactsController();
                contactsController.getClass();
                Utilities.e.b(new au2(contactsController, (byte) 3));
            }
            this.lastPauseTime = 0L;
            native_resumeNetwork(this.currentAccount, false);
        }
    }

    public void setDefaultDatacenterId(int i) {
        native_moveDatacenter(this.currentAccount, i);
    }

    public void setForceTryIpV6(boolean z) {
        if (this.forceTryIpV6 != z) {
            this.forceTryIpV6 = z;
            checkConnection();
        }
    }

    public void setIsUpdating(boolean z) {
        pm.h3(new xhf(this, z, (byte) 14));
    }

    public void setPushConnectionEnabled(boolean z) {
        native_setPushConnectionEnabled(this.currentAccount, z);
    }

    public void setUserId(long j) {
        native_setUserId(this.currentAccount, j);
    }

    public void switchBackend(boolean z) {
        rd7.g1().edit().remove("language_showed2").commit();
        native_switchBackend(this.currentAccount, z);
    }

    public void updateDcSettings() {
        native_updateDcSettings(this.currentAccount);
    }

    public int sendRequestTypedAndProcessUpdates(TLMethod<k8d> tLMethod, Executor executor, qjf qjfVar, int i, int i2) {
        return sendRequestTyped(tLMethod, null, new p((Object) this, (Object) executor, (Object) qjfVar, (byte) 7), i, i2);
    }

    public void cancelRequest(int i, boolean z) {
        cancelRequest(i, z, null);
    }

    public <T extends TLObject> int sendRequestTyped(TLMethod<T> tLMethod, Executor executor, qjf qjfVar) {
        return sendRequestTyped(tLMethod, executor, qjfVar, DEFAULT_DATACENTER_ID, 0);
    }

    public <T extends TLObject> int sendRequestTyped(TLMethod<T> tLMethod, Executor executor, qjf qjfVar, int i) {
        return sendRequestTyped(tLMethod, executor, qjfVar, DEFAULT_DATACENTER_ID, i);
    }

    public <T extends TLObject> int sendRequestTyped(TLMethod<T> tLMethod, qjf qjfVar) {
        return sendRequestTyped(tLMethod, null, qjfVar);
    }

    public int sendRequest(TLMethod<?> tLMethod, RequestDelegate requestDelegate, int i) {
        return sendRequest(tLMethod, requestDelegate, null, null, null, i, DEFAULT_DATACENTER_ID, 1, true);
    }

    public int sendRequest(TLMethod<?> tLMethod, RequestDelegate requestDelegate, int i, int i2) {
        return sendRequest(tLMethod, requestDelegate, null, null, null, i, DEFAULT_DATACENTER_ID, i2, true);
    }

    public int sendRequest(TLMethod<?> tLMethod, RequestDelegateTimestamp requestDelegateTimestamp, int i, int i2, int i3) {
        return sendRequest(tLMethod, null, requestDelegateTimestamp, null, null, i, i3, i2, true);
    }

    public int sendRequest(TLMethod<?> tLMethod, RequestDelegate requestDelegate, QuickAckDelegate quickAckDelegate, int i) {
        return sendRequest(tLMethod, requestDelegate, null, quickAckDelegate, null, i, DEFAULT_DATACENTER_ID, 1, true);
    }

    public int sendRequest(TLMethod<?> tLMethod, RequestDelegate requestDelegate, QuickAckDelegate quickAckDelegate, WriteToSocketDelegate writeToSocketDelegate, int i, int i2, int i3, boolean z) {
        return sendRequest(tLMethod, requestDelegate, null, quickAckDelegate, writeToSocketDelegate, i, i2, i3, z);
    }

    public int sendRequest(TLMethod<?> tLMethod, RequestDelegate requestDelegate) {
        return sendRequest(tLMethod, requestDelegate, (QuickAckDelegate) null, 0);
    }
}
