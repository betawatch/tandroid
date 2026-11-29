// default package

import android.app.Activity;
import android.app.DownloadManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d94 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ d94(int i, File file, String str, ie ieVar, boolean[] zArr, String str2, rfc rfcVar, boolean[] zArr2) {
        this.d = i;
        this.e = file;
        this.b = str;
        this.f = ieVar;
        this.h = zArr;
        this.c = str2;
        this.n = rfcVar;
        this.r = zArr2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:50|(4:(18:(1:52)(1:(1:168)(3:(1:170)(1:186)|171|(4:173|174|(5:177|(1:179)(1:184)|180|(1:182)(29:183|54|(1:56)|57|58|59|60|61|62|63|64|65|66|67|68|69|(5:(1:72)|(1:75)|77|78|80)|82|(3:85|(5:87|88|89|(2:96|97)(2:93|94)|95)(10:110|111|(1:113)|114|115|116|117|(1:119)(1:130)|(2:121|(3:123|124|125)(1:128))(1:129)|126)|83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|175)|185)))|66|67|68|69|(0)|82|(1:83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|63|64|65)|53|54|(0)|57|58|59|60|61|62) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:50|(18:(1:52)(1:(1:168)(3:(1:170)(1:186)|171|(4:173|174|(5:177|(1:179)(1:184)|180|(1:182)(29:183|54|(1:56)|57|58|59|60|61|62|63|64|65|66|67|68|69|(5:(1:72)|(1:75)|77|78|80)|82|(3:85|(5:87|88|89|(2:96|97)(2:93|94)|95)(10:110|111|(1:113)|114|115|116|117|(1:119)(1:130)|(2:121|(3:123|124|125)(1:128))(1:129)|126)|83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|175)|185)))|66|67|68|69|(0)|82|(1:83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|53|54|(0)|57|58|59|60|61|62|63|64|65) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:(1:52)(1:(1:168)(3:(1:170)(1:186)|171|(4:173|174|(5:177|(1:179)(1:184)|180|(1:182)(29:183|54|(1:56)|57|58|59|60|61|62|63|64|65|66|67|68|69|(5:(1:72)|(1:75)|77|78|80)|82|(3:85|(5:87|88|89|(2:96|97)(2:93|94)|95)(10:110|111|(1:113)|114|115|116|117|(1:119)(1:130)|(2:121|(3:123|124|125)(1:128))(1:129)|126)|83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|175)|185)))|66|67|68|69|(0)|82|(1:83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126) */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0237, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0239, code lost:
    
        fd4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02d6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02df, code lost:
    
        fd4.g(r0, true);
        r0 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02d9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02da, code lost:
    
        r26 = r2;
        r17 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[Catch: all -> 0x02b0, SYNTHETIC, TRY_LEAVE, TryCatch #9 {all -> 0x02b0, blocks: (B:108:0x02af, B:107:0x02ac, B:113:0x0294, B:103:0x02a7), top: B:66:0x01fe, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0294 A[Catch: all -> 0x02b0, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x02b0, blocks: (B:108:0x02af, B:107:0x02ac, B:113:0x0294, B:103:0x02a7), top: B:66:0x01fe, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e8 A[Catch: Exception -> 0x0336, TryCatch #5 {Exception -> 0x0336, blocks: (B:34:0x0106, B:54:0x01da, B:56:0x01e0, B:57:0x01e3, B:117:0x02e4, B:119:0x02e8, B:123:0x02f4, B:164:0x02df, B:171:0x016b, B:173:0x017e, B:179:0x018f, B:180:0x01c9, B:182:0x01d4, B:184:0x01b2, B:186:0x0165), top: B:33:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e0 A[Catch: Exception -> 0x0336, TryCatch #5 {Exception -> 0x0336, blocks: (B:34:0x0106, B:54:0x01da, B:56:0x01e0, B:57:0x01e3, B:117:0x02e4, B:119:0x02e8, B:123:0x02f4, B:164:0x02df, B:171:0x016b, B:173:0x017e, B:179:0x018f, B:180:0x01c9, B:182:0x01d4, B:184:0x01b2, B:186:0x0165), top: B:33:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0244 A[Catch: all -> 0x029f, TRY_LEAVE, TryCatch #18 {all -> 0x029f, blocks: (B:67:0x01fe, B:85:0x0244, B:135:0x0239, B:69:0x0202, B:72:0x0221), top: B:66:0x01fe, inners: #13 }] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        JSONObject jSONObject;
        c cVar;
        byte[] bArr;
        byte[] bArr2;
        String str;
        boolean z;
        File file;
        String str2;
        File file2;
        File file3;
        char c;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        Throwable th;
        FileChannel channel;
        FileChannel channel2;
        long size;
        long j;
        long j2;
        qi4 l;
        int i = -1;
        switch (this.a) {
            case 0:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.e;
                ie ieVar = (ie) this.f;
                TLObject tLObject = (TLObject) this.h;
                int i2 = this.d;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) this.n;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) this.r;
                String str3 = (String) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList = ExternalActionActivity.y;
                try {
                    ieVar.dismiss();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                if (tLObject != null) {
                    ye7.t1(i2).k4(authorizationform.users, false);
                    j38 j38Var = new j38(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, (String) null, authorizationform, (TL_account.Password) tLObject);
                    j38Var.D1 = true;
                    if (hm.O1()) {
                        externalActionActivity.d.b(-1, j38Var);
                    } else {
                        externalActionActivity.c.b(-1, j38Var);
                    }
                    if (!hm.O1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (hm.O1()) {
                        externalActionActivity.d.e0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                v45 v45Var = (v45) this.e;
                String str5 = (String) this.b;
                byte[] bArr3 = (byte[]) this.f;
                JSONObject jSONObject2 = (JSONObject) this.h;
                String str6 = (String) this.c;
                int i3 = this.d;
                f75 f75Var = (f75) this.n;
                c cVar2 = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(v45Var, g75.e(), str5, bArr3, jSONObject2, str6, i3);
                    } catch (Throwable th2) {
                        v45Var.close();
                        throw th2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject = null;
                }
                try {
                    byte[] f = g75.f(v45Var, str5, bArr3);
                    v45Var.close();
                    bArr = f;
                    cVar = cVar2;
                    bArr2 = bArr3;
                    str = null;
                } catch (Exception e3) {
                    e = e3;
                    String h = s65.h("widget sign data", e);
                    v45Var.close();
                    cVar = cVar2;
                    bArr = null;
                    bArr2 = bArr3;
                    str = h;
                    hm.c3(new vc7((Object) jSONObject, (Object) str, (Object) f75Var, (Object) cVar, (Object) str5, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                }
                hm.c3(new vc7((Object) jSONObject, (Object) str, (Object) f75Var, (Object) cVar, (Object) str5, (Object) bArr2, (Object) bArr, (byte) 11));
                return;
            case 2:
                ?? r1 = this.d;
                File file4 = (File) this.e;
                String str7 = (String) this.b;
                ie ieVar2 = (ie) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                String str8 = (String) this.c;
                rfc rfcVar = (rfc) this.n;
                boolean[] zArr3 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr3;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.h0(r1, file4, null);
                            r5 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr3;
                        } else {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (r1 == 0) {
                                                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                                    file5.mkdirs();
                                                    file = new File(file5, hm.p0(0, ad4.D(file4)));
                                                } else if (r1 == 1) {
                                                    File file6 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                                    file6.mkdirs();
                                                    file = new File(file6, hm.p0(1, ad4.D(file4)));
                                                } else {
                                                    File file7 = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                                    file7.mkdirs();
                                                    file = new File(file7, str7);
                                                    if (file.exists()) {
                                                        int lastIndexOf = str7.lastIndexOf(46);
                                                        int i4 = 0;
                                                        while (i4 < 10) {
                                                            if (lastIndexOf != i) {
                                                                str2 = str7.substring(0, lastIndexOf) + "(" + (i4 + 1) + ")" + str7.substring(lastIndexOf);
                                                            } else {
                                                                str2 = str7 + "(" + (i4 + 1) + ")";
                                                            }
                                                            file2 = new File(file7, str2);
                                                            if (file2.exists()) {
                                                                i4++;
                                                                file = file2;
                                                                i = -1;
                                                            } else {
                                                                if (!file2.exists()) {
                                                                    file2.createNewFile();
                                                                }
                                                                long currentTimeMillis = System.currentTimeMillis() - 500;
                                                                fileInputStream = new FileInputStream(file4);
                                                                channel = fileInputStream.getChannel();
                                                                channel2 = new FileOutputStream(file2).getChannel();
                                                                size = channel.size();
                                                                if (hm.G1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                                    if (ieVar2 != null) {
                                                                        hm.c3(new ud(ieVar2, (byte) 5));
                                                                    }
                                                                    if (channel2 != null) {
                                                                        channel2.close();
                                                                    }
                                                                    channel.close();
                                                                    fileInputStream.close();
                                                                    return;
                                                                }
                                                                j = 0;
                                                                while (j < size) {
                                                                    if (zArr2[r5]) {
                                                                        file3 = file2;
                                                                        c = r5;
                                                                        if (channel2 != null) {
                                                                            channel2.close();
                                                                        }
                                                                        channel.close();
                                                                        fileInputStream.close();
                                                                        char c2 = 1;
                                                                        if (zArr2[c]) {
                                                                            file3.delete();
                                                                            r5 = c;
                                                                        } else {
                                                                            r5 = c2;
                                                                        }
                                                                        if (r5 == 0) {
                                                                            zArr = zArr3;
                                                                        } else if (r1 == 2) {
                                                                            zArr = zArr3;
                                                                            ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file3.getName(), file3.getName(), false, str8, file3.getAbsolutePath(), file3.length(), true);
                                                                        } else {
                                                                            zArr = zArr3;
                                                                            hm.d(file3.getAbsoluteFile());
                                                                        }
                                                                        fromFile = Uri.fromFile(file3);
                                                                        r1 = zArr;
                                                                    } else {
                                                                        c = r5;
                                                                        file3 = file2;
                                                                        long j3 = currentTimeMillis;
                                                                        try {
                                                                            channel2.transferFrom(channel, j, Math.min(4096L, size - j));
                                                                            long j4 = j;
                                                                            if (ieVar2 == null || j3 > System.currentTimeMillis() - 500) {
                                                                                j2 = j3;
                                                                            } else {
                                                                                j2 = System.currentTimeMillis();
                                                                                hm.c3(new om3((Object) ieVar2, (int) ((j4 / size) * 100.0f), (byte) 21));
                                                                            }
                                                                            long j5 = j2;
                                                                            j = 4096 + j4;
                                                                            currentTimeMillis = j5;
                                                                            r5 = c;
                                                                            file2 = file3;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            Throwable th4 = th;
                                                                            if (channel2 != null) {
                                                                                throw th4;
                                                                            }
                                                                            try {
                                                                                channel2.close();
                                                                                throw th4;
                                                                            } catch (Throwable th5) {
                                                                                th4.addSuppressed(th5);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                file3 = file2;
                                                                c = r5;
                                                                if (channel2 != null) {
                                                                }
                                                                channel.close();
                                                                fileInputStream.close();
                                                                char c22 = 1;
                                                                if (zArr2[c]) {
                                                                }
                                                                if (r5 == 0) {
                                                                }
                                                                fromFile = Uri.fromFile(file3);
                                                                r1 = zArr;
                                                            }
                                                        }
                                                    }
                                                }
                                                size = channel.size();
                                                if (hm.G1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                }
                                                j = 0;
                                                while (j < size) {
                                                }
                                                file3 = file2;
                                                c = r5;
                                                if (channel2 != null) {
                                                }
                                                channel.close();
                                                fileInputStream.close();
                                                char c222 = 1;
                                                if (zArr2[c]) {
                                                }
                                                if (r5 == 0) {
                                                }
                                                fromFile = Uri.fromFile(file3);
                                                r1 = zArr;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                Throwable th7 = th;
                                                if (channel == null) {
                                                    throw th7;
                                                }
                                                try {
                                                    channel.close();
                                                    throw th7;
                                                } catch (Throwable th8) {
                                                    th7.addSuppressed(th8);
                                                    throw th7;
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            file3 = file2;
                                            c = r5;
                                            Throwable th42 = th;
                                            if (channel2 != null) {
                                            }
                                        }
                                        channel2 = new FileOutputStream(file2).getChannel();
                                    } catch (Throwable th10) {
                                        th = th10;
                                        file3 = file2;
                                        c = 0;
                                    }
                                    channel = fileInputStream.getChannel();
                                } catch (Throwable th11) {
                                    th = th11;
                                    th = th;
                                    try {
                                        fileInputStream.close();
                                        throw th;
                                    } catch (Throwable th12) {
                                        th.addSuppressed(th12);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                file3 = file2;
                                c = 0;
                                th = th;
                                fileInputStream.close();
                                throw th;
                            }
                            file2 = file;
                            if (!file2.exists()) {
                            }
                            long currentTimeMillis2 = System.currentTimeMillis() - 500;
                            fileInputStream = new FileInputStream(file4);
                        }
                        if (r5 != 0 && rfcVar != null) {
                            hm.c3(new jp6(rfcVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e5) {
                        e = e5;
                        z = true;
                        r1 = r1;
                        fd4.g(e, z);
                        if (ieVar2 != null) {
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    z = true;
                    r1 = zArr3;
                    fd4.g(e, z);
                    if (ieVar2 != null) {
                    }
                }
                if (ieVar2 != null) {
                    hm.c3(new hp6(ieVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 3:
                TLObject tLObject2 = (TLObject) this.h;
                e eVar = (e) this.e;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.f;
                go8 go8Var = (go8) this.n;
                nnd nndVar = (nnd) this.r;
                int i5 = this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    jk.c0(i5, tL_error, eVar, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : hm.u0();
                dj0 h2 = dj0.h();
                k5 accountInstance = eVar.getAccountInstance();
                si2 si2Var = new si2((byte) 9, false);
                si2Var.T(dj0.l);
                go8Var.a();
                String str9 = go8Var.g.a;
                if (TextUtils.isEmpty(str9)) {
                    no5.i("offerToken can not be empty");
                    return;
                } else {
                    si2Var.c = str9;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(si2Var.u()), nndVar, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.e;
                TextView[] textViewArr = (TextView[]) this.f;
                int i6 = this.d;
                wqb wqbVar = (wqb) this.h;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.n;
                String[] strArr = (String[]) this.r;
                boolean[] zArr4 = (boolean[]) this.b;
                byte[] bArr4 = (byte[]) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                f fVar = new f((Object) runnableArr, (Object) textViewArr, i6, (Object) wqbVar, (byte) 11);
                c C = c.C(i6);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    n45 n45Var = new n45(C, walletTransactionPeer.address, nftitem, strArr[0], fVar);
                    C.A0(n45Var);
                    l = new qi4(n45Var, (byte) 26);
                } else {
                    l = C.l(walletTransactionPeer.address, wallettransaction.amount, strArr[0], zArr4[0] ? bArr4 : null, fVar);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ d94(v45 v45Var, String str, byte[] bArr, JSONObject jSONObject, String str2, int i, f75 f75Var, c cVar) {
        this.e = v45Var;
        this.b = str;
        this.f = bArr;
        this.h = jSONObject;
        this.c = str2;
        this.d = i;
        this.n = f75Var;
        this.r = cVar;
    }

    public /* synthetic */ d94(TLObject tLObject, e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, go8 go8Var, nnd nndVar, int i, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.h = tLObject;
        this.e = eVar;
        this.f = tL_inputStorePaymentPremiumSubscription;
        this.n = go8Var;
        this.r = nndVar;
        this.d = i;
        this.b = tL_error;
        this.c = tL_payments_canPurchaseStore;
    }

    public /* synthetic */ d94(ExternalActionActivity externalActionActivity, ie ieVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.e = externalActionActivity;
        this.f = ieVar;
        this.h = tLObject;
        this.d = i;
        this.n = authorizationform;
        this.r = getauthorizationform;
        this.b = str;
        this.c = str2;
    }

    public /* synthetic */ d94(Runnable[] runnableArr, TextView[] textViewArr, int i, wqb wqbVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.e = runnableArr;
        this.f = textViewArr;
        this.d = i;
        this.h = wqbVar;
        this.n = wallettransaction;
        this.r = strArr;
        this.b = zArr;
        this.c = bArr;
    }
}
