// default package

import android.app.Activity;
import android.app.DownloadManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.TextView;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j84 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ j84(int i, File file, String str, hd hdVar, boolean[] zArr, String str2, gfc gfcVar, boolean[] zArr2) {
        this.d = i;
        this.e = file;
        this.b = str;
        this.f = hdVar;
        this.h = zArr;
        this.c = str2;
        this.n = gfcVar;
        this.r = zArr2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:(1:52)(1:(1:168)(3:(1:170)(1:186)|171|(4:173|174|(5:177|(1:179)(1:184)|180|(1:182)(29:183|54|(1:56)|57|58|59|60|61|62|63|64|65|66|67|68|69|(5:(1:72)|(1:75)|77|78|80)|82|(3:85|(5:87|88|89|(2:96|97)(2:93|94)|95)(10:110|111|(1:113)|114|115|116|117|(1:119)(1:130)|(2:121|(3:123|124|125)(1:128))(1:129)|126)|83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|175)|185)))|66|67|68|69|(0)|82|(1:83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:50|(23:(1:52)(1:(1:168)(3:(1:170)(1:186)|171|(4:173|174|(5:177|(1:179)(1:184)|180|(1:182)(29:183|54|(1:56)|57|58|59|60|61|62|63|64|65|66|67|68|69|(5:(1:72)|(1:75)|77|78|80)|82|(3:85|(5:87|88|89|(2:96|97)(2:93|94)|95)(10:110|111|(1:113)|114|115|116|117|(1:119)(1:130)|(2:121|(3:123|124|125)(1:128))(1:129)|126)|83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|175)|185)))|61|62|63|64|65|66|67|68|69|(0)|82|(1:83)|132|111|(0)|114|115|116|117|(0)(0)|(0)(0)|126)|53|54|(0)|57|58|59|60) */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0236, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0238, code lost:
    
        yc4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02d0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02d1, code lost:
    
        r27 = r2;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02d5, code lost:
    
        yc4.g(r0, true);
        r0 = r15 == true ? 1 : 0;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02cd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[Catch: all -> 0x02a9, SYNTHETIC, TRY_LEAVE, TryCatch #6 {all -> 0x02a9, blocks: (B:108:0x02a8, B:107:0x02a5, B:113:0x028e, B:103:0x02a0), top: B:66:0x01fe, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028e A[Catch: all -> 0x02a9, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x02a9, blocks: (B:108:0x02a8, B:107:0x02a5, B:113:0x028e, B:103:0x02a0), top: B:66:0x01fe, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02dd A[Catch: Exception -> 0x032a, TryCatch #4 {Exception -> 0x032a, blocks: (B:34:0x0106, B:54:0x01da, B:56:0x01e0, B:57:0x01e3, B:117:0x02d9, B:119:0x02dd, B:123:0x02e8, B:165:0x02d5, B:171:0x016b, B:173:0x017e, B:179:0x018f, B:180:0x01c9, B:182:0x01d4, B:184:0x01b2, B:186:0x0165), top: B:33:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x031b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e0 A[Catch: Exception -> 0x032a, TryCatch #4 {Exception -> 0x032a, blocks: (B:34:0x0106, B:54:0x01da, B:56:0x01e0, B:57:0x01e3, B:117:0x02d9, B:119:0x02dd, B:123:0x02e8, B:165:0x02d5, B:171:0x016b, B:173:0x017e, B:179:0x018f, B:180:0x01c9, B:182:0x01d4, B:184:0x01b2, B:186:0x0165), top: B:33:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0241 A[Catch: all -> 0x0299, TRY_LEAVE, TryCatch #15 {all -> 0x0299, blocks: (B:67:0x01fe, B:85:0x0241, B:135:0x0238, B:69:0x0202, B:72:0x0220), top: B:66:0x01fe, inners: #13 }] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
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
        byte[] bArr;
        boolean z;
        ?? file;
        File file2;
        String str;
        File file3;
        File file4;
        ?? r15;
        boolean z2;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        Throwable th;
        FileChannel channel;
        FileChannel channel2;
        long size;
        long j;
        long j2;
        long j3;
        lm4 l;
        int i = -1;
        String str2 = null;
        boolean z3 = false;
        z3 = false;
        z3 = false;
        z3 = false;
        switch (this.a) {
            case 0:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.e;
                hd hdVar = (hd) this.f;
                TLObject tLObject = (TLObject) this.h;
                int i2 = this.d;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) this.n;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) this.r;
                String str3 = (String) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList = ExternalActionActivity.y;
                try {
                    hdVar.dismiss();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (tLObject != null) {
                    ce7.s1(i2).j4(authorizationform.users, false);
                    z28 z28Var = new z28(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, (String) null, authorizationform, (TL_account.Password) tLObject);
                    z28Var.D1 = true;
                    if (gl.P1()) {
                        externalActionActivity.d.b(-1, z28Var);
                    } else {
                        externalActionActivity.c.b(-1, z28Var);
                    }
                    if (!gl.P1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (gl.P1()) {
                        externalActionActivity.d.e0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                z35 z35Var = (z35) this.e;
                String str5 = (String) this.b;
                byte[] bArr2 = (byte[]) this.f;
                JSONObject jSONObject2 = (JSONObject) this.h;
                String str6 = (String) this.c;
                int i3 = this.d;
                k65 k65Var = (k65) this.n;
                c cVar = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(z35Var, l65.e(), str5, bArr2, jSONObject2, str6, i3);
                    } catch (Exception e2) {
                        e = e2;
                        jSONObject = null;
                    }
                    try {
                        byte[] f = l65.f(z35Var, str5, bArr2);
                        z35Var.close();
                        bArr = f;
                    } catch (Exception e3) {
                        e = e3;
                        String h = x55.h("widget sign data", e);
                        z35Var.close();
                        bArr = null;
                        str2 = h;
                        gl.d3(new zb7((Object) jSONObject, (Object) str2, (Object) k65Var, (Object) cVar, (Object) str5, (Object) bArr2, (Object) bArr, (byte) 11));
                        return;
                    }
                    gl.d3(new zb7((Object) jSONObject, (Object) str2, (Object) k65Var, (Object) cVar, (Object) str5, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                } catch (Throwable th2) {
                    z35Var.close();
                    throw th2;
                }
            case 2:
                ?? r1 = this.d;
                File file5 = (File) this.e;
                String str7 = (String) this.b;
                hd hdVar2 = (hd) this.f;
                boolean[] zArr2 = (boolean[]) this.h;
                String str8 = (String) this.c;
                gfc gfcVar = (gfc) this.n;
                boolean[] zArr3 = (boolean[]) this.r;
                String[] strArr = MediaController.W1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr3;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.i0(r1, file5, null);
                            z2 = fromFile != null;
                            r1 = zArr3;
                        } else {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (r1 == 0) {
                                                    File file6 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                                    file6.mkdirs();
                                                    file2 = new File(file6, gl.q0(0, tc4.E(file5)));
                                                } else if (r1 == 1) {
                                                    File file7 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                                    file7.mkdirs();
                                                    file2 = new File(file7, gl.q0(1, tc4.E(file5)));
                                                } else {
                                                    file = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                                    file.mkdirs();
                                                    file2 = new File((File) file, str7);
                                                    if (file2.exists()) {
                                                        int lastIndexOf = str7.lastIndexOf(46);
                                                        int i4 = 0;
                                                        while (i4 < 10) {
                                                            if (lastIndexOf != i) {
                                                                str = str7.substring(0, lastIndexOf) + "(" + (i4 + 1) + ")" + str7.substring(lastIndexOf);
                                                            } else {
                                                                str = str7 + "(" + (i4 + 1) + ")";
                                                            }
                                                            file3 = new File((File) file, str);
                                                            if (file3.exists()) {
                                                                i4++;
                                                                file2 = file3;
                                                                i = -1;
                                                            } else {
                                                                if (!file3.exists()) {
                                                                    file3.createNewFile();
                                                                }
                                                                long currentTimeMillis = System.currentTimeMillis() - 500;
                                                                fileInputStream = new FileInputStream(file5);
                                                                channel = fileInputStream.getChannel();
                                                                channel2 = new FileOutputStream(file3).getChannel();
                                                                size = channel.size();
                                                                if (gl.H1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                                    if (hdVar2 != null) {
                                                                        gl.d3(new tc(hdVar2, (byte) 5));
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
                                                                    if (zArr2[z3 ? 1 : 0]) {
                                                                        file4 = file3;
                                                                        r15 = z3 ? 1 : 0;
                                                                        if (channel2 != null) {
                                                                            channel2.close();
                                                                        }
                                                                        channel.close();
                                                                        fileInputStream.close();
                                                                        boolean z4 = true;
                                                                        if (zArr2[r15]) {
                                                                            file4.delete();
                                                                            z2 = r15;
                                                                        } else {
                                                                            z2 = z4;
                                                                        }
                                                                        if (!z2) {
                                                                            zArr = zArr3;
                                                                        } else if (r1 == 2) {
                                                                            zArr = zArr3;
                                                                            ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file4.getName(), file4.getName(), false, str8, file4.getAbsolutePath(), file4.length(), true);
                                                                        } else {
                                                                            zArr = zArr3;
                                                                            gl.d(file4.getAbsoluteFile());
                                                                        }
                                                                        fromFile = Uri.fromFile(file4);
                                                                        r1 = zArr;
                                                                    } else {
                                                                        file = z3 ? 1 : 0;
                                                                        file4 = file3;
                                                                        long j4 = currentTimeMillis;
                                                                        try {
                                                                            channel2.transferFrom(channel, j, Math.min(4096L, size - j));
                                                                            long j5 = j;
                                                                            if (hdVar2 == null || j4 > System.currentTimeMillis() - 500) {
                                                                                j2 = 4096;
                                                                                j3 = j4;
                                                                            } else {
                                                                                j3 = System.currentTimeMillis();
                                                                                j2 = 4096;
                                                                                gl.d3(new rl3((Object) hdVar2, (int) ((j5 / size) * 100.0f), (byte) 21));
                                                                            }
                                                                            j = j5 + j2;
                                                                            currentTimeMillis = j3;
                                                                            z3 = file;
                                                                            file3 = file4;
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
                                                                file4 = file3;
                                                                r15 = z3 ? 1 : 0;
                                                                if (channel2 != null) {
                                                                }
                                                                channel.close();
                                                                fileInputStream.close();
                                                                boolean z42 = true;
                                                                if (zArr2[r15]) {
                                                                }
                                                                if (!z2) {
                                                                }
                                                                fromFile = Uri.fromFile(file4);
                                                                r1 = zArr;
                                                            }
                                                        }
                                                    }
                                                }
                                                size = channel.size();
                                                if (gl.H1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                }
                                                j = 0;
                                                while (j < size) {
                                                }
                                                file4 = file3;
                                                r15 = z3 ? 1 : 0;
                                                if (channel2 != null) {
                                                }
                                                channel.close();
                                                fileInputStream.close();
                                                boolean z422 = true;
                                                if (zArr2[r15]) {
                                                }
                                                if (!z2) {
                                                }
                                                fromFile = Uri.fromFile(file4);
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
                                            file4 = file3;
                                            file = z3;
                                            Throwable th42 = th;
                                            if (channel2 != null) {
                                            }
                                        }
                                        channel2 = new FileOutputStream(file3).getChannel();
                                    } catch (Throwable th10) {
                                        th = th10;
                                        file4 = file3;
                                        file = 0;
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
                                file4 = file3;
                                file = 0;
                                th = th;
                                fileInputStream.close();
                                throw th;
                            }
                            file3 = file2;
                            if (!file3.exists()) {
                            }
                            long currentTimeMillis2 = System.currentTimeMillis() - 500;
                            fileInputStream = new FileInputStream(file5);
                        }
                        if (z2 && gfcVar != null) {
                            gl.d3(new po6(gfcVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e5) {
                        e = e5;
                        z = true;
                        r1 = zArr3;
                        yc4.g(e, z);
                        if (hdVar2 != null) {
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    z = true;
                    r1 = r1;
                    yc4.g(e, z);
                    if (hdVar2 != null) {
                    }
                }
                if (hdVar2 != null) {
                    gl.d3(new no6(hdVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 3:
                TLObject tLObject2 = (TLObject) this.h;
                e eVar = (e) this.e;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.f;
                yn8 yn8Var = (yn8) this.n;
                bnd bndVar = (bnd) this.r;
                int i5 = this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    ij.c0(i5, tL_error, eVar, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : gl.v0();
                di0 h2 = di0.h();
                k5 accountInstance = eVar.getAccountInstance();
                uy6 uy6Var = new uy6((byte) 7, z3);
                uy6Var.O(di0.l);
                yn8Var.a();
                String str9 = yn8Var.g.a;
                if (TextUtils.isEmpty(str9)) {
                    kr5.i("offerToken can not be empty");
                    return;
                } else {
                    uy6Var.c = str9;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(uy6Var.g()), bndVar, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.e;
                TextView[] textViewArr = (TextView[]) this.f;
                int i6 = this.d;
                kqb kqbVar = (kqb) this.h;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.n;
                String[] strArr2 = (String[]) this.r;
                boolean[] zArr4 = (boolean[]) this.b;
                byte[] bArr3 = (byte[]) this.c;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                f fVar = new f((Object) runnableArr, (Object) textViewArr, i6, (Object) kqbVar, (byte) 11);
                c C = c.C(i6);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    r35 r35Var = new r35(C, walletTransactionPeer.address, nftitem, strArr2[0], fVar);
                    C.A0(r35Var);
                    l = new lm4(r35Var, (byte) 21);
                } else {
                    l = C.l(walletTransactionPeer.address, wallettransaction.amount, strArr2[0], zArr4[0] ? bArr3 : null, fVar);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ j84(z35 z35Var, String str, byte[] bArr, JSONObject jSONObject, String str2, int i, k65 k65Var, c cVar) {
        this.e = z35Var;
        this.b = str;
        this.f = bArr;
        this.h = jSONObject;
        this.c = str2;
        this.d = i;
        this.n = k65Var;
        this.r = cVar;
    }

    public /* synthetic */ j84(TLObject tLObject, e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, yn8 yn8Var, bnd bndVar, int i, TLRPC.TL_error tL_error, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.h = tLObject;
        this.e = eVar;
        this.f = tL_inputStorePaymentPremiumSubscription;
        this.n = yn8Var;
        this.r = bndVar;
        this.d = i;
        this.b = tL_error;
        this.c = tL_payments_canPurchaseStore;
    }

    public /* synthetic */ j84(ExternalActionActivity externalActionActivity, hd hdVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.e = externalActionActivity;
        this.f = hdVar;
        this.h = tLObject;
        this.d = i;
        this.n = authorizationform;
        this.r = getauthorizationform;
        this.b = str;
        this.c = str2;
    }

    public /* synthetic */ j84(Runnable[] runnableArr, TextView[] textViewArr, int i, kqb kqbVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.e = runnableArr;
        this.f = textViewArr;
        this.d = i;
        this.h = kqbVar;
        this.n = wallettransaction;
        this.r = strArr;
        this.b = zArr;
        this.c = bArr;
    }
}
