// default package

import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import org.telegram.messenger.a;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ul2 extends py7 {
    public static final wl2 l;
    public static final HashMap m;
    public final ExtendedDefaultDataSourceFactory e;
    public final uz1 f;
    public final bbh g;
    public final HashMap h;
    public Pair i;
    public boolean j;
    public final AtomicInteger k;

    static {
        wl2 wl2Var = new wl2(new vl2("image/png", Uri.parse("file:///android_asset/cast/default.png"), "/assets/default"));
        l = wl2Var;
        wl2[] wl2VarArr = {wl2Var};
        HashMap hashMap = new HashMap();
        m = hashMap;
        wl2 wl2Var2 = wl2VarArr[0];
        hashMap.put(wl2Var2.d, wl2Var2);
    }

    public ul2() {
        this.c = new gl2((byte) 5);
        this.h = new HashMap();
        this.i = null;
        this.j = false;
        this.k = new AtomicInteger();
        this.f = new uz1((byte) 16);
        this.g = new bbh((byte) 20);
        this.e = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
    }

    public static String h() {
        int ipAddress = ((WifiManager) a.b.getSystemService("wifi")).getConnectionInfo().getIpAddress();
        if (ipAddress == 0) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        if (nextElement.isSiteLocalAddress()) {
                            byte[] address = nextElement.getAddress();
                            ipAddress = ((address[0] + ConnectionsManager.USE_IPV4_ONLY) % 256) + (((address[1] + ConnectionsManager.USE_IPV4_ONLY) % 256) << 8) + (((address[2] + ConnectionsManager.USE_IPV4_ONLY) % 256) << 16) + (((address[3] + ConnectionsManager.USE_IPV4_ONLY) % 256) << 24);
                        }
                    }
                }
            } catch (SocketException e) {
                mk4.g(e, true);
            }
        }
        return (String.valueOf(ipAddress & e38.d4) + '.' + ((ipAddress >> 8) & e38.d4) + '.' + ((ipAddress >> 16) & e38.d4) + '.' + ((ipAddress >> 24) & e38.d4)).concat(":61578");
    }

    public static String i(String str, String str2) {
        return qz6.n("http://", str, str2);
    }

    @Override // py7
    public final ny7 d(ly7 ly7Var) {
        String str;
        int incrementAndGet = this.k.incrementAndGet();
        StringBuilder l2 = ayb.l(incrementAndGet, "Request ", " ");
        switch (ly7Var.g) {
            case 1:
                str = "GET";
                break;
            case 2:
                str = "PUT";
                break;
            case 3:
                str = "POST";
                break;
            case 4:
                str = "DELETE";
                break;
            case 5:
                str = "HEAD";
                break;
            case 6:
                str = "OPTIONS";
                break;
            case 7:
                str = "TRACE";
                break;
            case 8:
                str = "CONNECT";
                break;
            case 9:
                str = "PATCH";
                break;
            case 10:
                str = "PROPFIND";
                break;
            case 11:
                str = "PROPPATCH";
                break;
            case 12:
                str = "MKCOL";
                break;
            case 13:
                str = "MOVE";
                break;
            case 14:
                str = "COPY";
                break;
            case 15:
                str = "LOCK";
                break;
            case 16:
                str = "UNLOCK";
                break;
            default:
                str = "null";
                break;
        }
        l2.append(str);
        l2.append(" ");
        l2.append(ly7Var.f);
        l2.append(" ");
        l2.append((String) ly7Var.i.get("range"));
        Log.d("CAST_SERVER", l2.toString());
        try {
            ny7 j = j(ly7Var);
            e22 e22Var = j.e;
            e22Var.put("Access-Control-Allow-Origin", "*");
            e22Var.put("Access-Control-Max-Age", "3628800");
            e22Var.put("Access-Control-Allow-Methods", "*");
            e22Var.put("Access-Control-Allow-Headers", "*");
            return j;
        } catch (Throwable unused) {
            Log.d("CAST_SERVER", "Error " + incrementAndGet);
            ny7 b = py7.b(29, "text/plain", "Error reading file");
            e22 e22Var2 = b.e;
            e22Var2.put("Access-Control-Allow-Origin", "*");
            e22Var2.put("Access-Control-Max-Age", "3628800");
            e22Var2.put("Access-Control-Allow-Methods", "*");
            e22Var2.put("Access-Control-Allow-Headers", "*");
            return b;
        }
    }

    public final void g() {
        boolean isEmpty = this.h.isEmpty();
        boolean z = this.j;
        if (!isEmpty) {
            if (z) {
                return;
            }
            try {
                e();
                this.j = true;
                return;
            } catch (IOException e) {
                zwd.j(e);
                return;
            }
        }
        if (z) {
            try {
                py7.c(this.a);
                ArrayList arrayList = new ArrayList((List) this.c.c);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hy7 hy7Var = (hy7) obj;
                    py7.c(hy7Var.a);
                    py7.c(hy7Var.b);
                }
                Thread thread = this.b;
                if (thread != null) {
                    thread.join();
                }
            } catch (Exception e2) {
                py7.d.log(Level.SEVERE, "Could not stop all connections", (Throwable) e2);
            }
            this.j = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ny7 j(ly7 ly7Var) {
        String str;
        i11 i11Var;
        long j;
        long j2;
        ny7 b;
        long parseLong;
        long j3;
        long j4;
        String str2 = (String) ly7Var.i.get("host");
        StringBuilder l2 = w50.l("http://", str2);
        l2.append(ly7Var.f);
        String path = Uri.parse(l2.toString()).getPath();
        if (g19.c(6, ly7Var.g)) {
            return py7.b(2, "text/plain", "");
        }
        boolean equals = TextUtils.equals(path, "/");
        HashMap hashMap = this.h;
        HashMap hashMap2 = m;
        int i = 0;
        if (equals) {
            StringBuilder sb = new StringBuilder();
            if (this.i != null) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(i(str2, (String) this.i.first));
            }
            while (i < 2) {
                for (Map.Entry entry : (i == 0 ? hashMap2 : hashMap).entrySet()) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(i(str2, (String) entry.getKey()));
                    s67 s67Var = ((wl2) entry.getValue()).b;
                    if (s67Var != null) {
                        Bundle bundle = s67Var.b;
                        s67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string = bundle.getString("com.google.android.gms.cast.metadata.TITLE");
                        s67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                        String string2 = bundle.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                        if (string != null) {
                            sb.append(' ');
                            sb.append(string);
                        }
                        if (string2 != null) {
                            sb.append(" [");
                            sb.append(string2);
                            sb.append(']');
                        }
                    }
                }
                i++;
            }
            return py7.b(2, "text/plain", sb.toString());
        }
        wl2 wl2Var = (wl2) hashMap2.get(path);
        if (wl2Var == null) {
            wl2Var = (wl2) hashMap.get(path);
        }
        if (wl2Var == null) {
            Pair pair = this.i;
            File file = (pair == null || !((String) pair.first).equalsIgnoreCase(path)) ? null : (File) this.i.second;
            return file != null ? new ny7(2, "image/jpeg", new BufferedInputStream(new FileInputStream(file)), file.length()) : py7.b(16, "text/plain", "file not found");
        }
        Uri uri = wl2Var.c;
        String str3 = (String) ly7Var.i.get("host");
        String str4 = wl2Var.a;
        if (uri.toString().startsWith("data:application/x-mpegurl;base64,")) {
            return py7.b(2, str4, new String(Base64.decode(uri.toString().substring(34), 0)).replaceAll("mtproto:", i(str3, "/mtproto_")));
        }
        ec3 createDataSource = (uri.toString().startsWith("file://") ? uri.toString().startsWith("file:///android_asset/") ? this.f : this.g : this.e).createDataSource();
        Map map = Collections.EMPTY_MAP;
        long j5 = 0;
        long j6 = -1;
        long open = createDataSource.open(new kc3(uri, 1, null, map, 0L, -1L, null, 0));
        createDataSource.close();
        boolean equals2 = TextUtils.equals(str4, "application/x-mpegURL");
        if (!equals2) {
            String str5 = (String) ly7Var.i.get("range");
            if (!TextUtils.isEmpty(str5)) {
                String substring = str5.trim().substring(6);
                if (substring.startsWith("-")) {
                    parseLong = open - 1;
                    j3 = parseLong - Long.parseLong(substring.substring(1));
                } else {
                    String[] split = substring.split("-");
                    long parseLong2 = Long.parseLong(split[0]);
                    parseLong = split.length > 1 ? Long.parseLong(split[1]) : open - 1;
                    j3 = parseLong2;
                }
                long j7 = open - 1;
                if (parseLong > j7) {
                    str = "";
                    j4 = j7;
                } else {
                    str = "";
                    j4 = parseLong;
                }
                i11Var = new i11(j3, j4);
                if (i11Var == null) {
                    long j8 = i11Var.b;
                    long j9 = i11Var.a;
                    j6 = (j8 - j9) + 1;
                    j5 = j9;
                    j = j6;
                } else {
                    j = open;
                }
                if (!equals2) {
                    int i2 = (int) j;
                    byte[] bArr = new byte[i2];
                    createDataSource.open(new kc3(uri, 1, null, map, j5, j6, null, 0));
                    createDataSource.read(bArr, 0, i2);
                    createDataSource.close();
                    return py7.b(2, str4, new String(bArr).replaceAll("mtproto:", i(str3, "/mtproto_")));
                }
                if (j != 0) {
                    j2 = open;
                    b = new ny7(i11Var != null ? 6 : 2, wl2Var.a, new tl2(createDataSource, new kc3(uri, 1, null, map, j5, j6, null, 0)), j);
                } else {
                    j2 = open;
                    b = py7.b(5, str4, str);
                }
                ny7 ny7Var = b;
                if (i11Var != null) {
                    ny7Var.e.put("Content-Range", "bytes " + i11Var.a + "-" + i11Var.b + "/" + j2);
                }
                return ny7Var;
            }
        }
        str = "";
        i11Var = null;
        if (i11Var == null) {
        }
        if (!equals2) {
        }
    }

    public final void k(File file, String str) {
        if (str == null || file == null) {
            Pair pair = this.i;
            if (pair != null && ((File) pair.second).exists()) {
                try {
                    ((File) this.i.second).delete();
                } catch (Exception unused) {
                }
            }
            this.i = null;
        } else {
            this.i = new Pair(str, file);
        }
        g();
    }
}
