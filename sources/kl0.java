// default package

import android.app.Activity;
import android.app.DownloadManager;
import android.graphics.Bitmap;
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
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class kl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ kl0(int i, File file, String str, de deVar, boolean[] zArr, String str2, cnc cncVar, boolean[] zArr2) {
        this.a = (byte) 3;
        this.b = i;
        this.c = file;
        this.d = str;
        this.e = deVar;
        this.f = zArr;
        this.h = str2;
        this.n = cncVar;
        this.r = zArr2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[Catch: all -> 0x02b1, SYNTHETIC, TRY_LEAVE, TryCatch #10 {all -> 0x02b1, blocks: (B:107:0x02b0, B:106:0x02ad, B:112:0x0293, B:102:0x02a8), top: B:65:0x01fb, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0293 A[Catch: all -> 0x02b1, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02b1, blocks: (B:107:0x02b0, B:106:0x02ad, B:112:0x0293, B:102:0x02a8), top: B:65:0x01fb, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ed A[Catch: Exception -> 0x033b, TryCatch #15 {Exception -> 0x033b, blocks: (B:34:0x010a, B:53:0x01d7, B:55:0x01dd, B:56:0x01e0, B:116:0x02e9, B:118:0x02ed, B:122:0x02f9, B:164:0x02e4, B:170:0x016d, B:172:0x0180, B:177:0x018e, B:178:0x01c8, B:180:0x01d3, B:182:0x01b1, B:185:0x0167), top: B:33:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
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
        File file2;
        ?? r17;
        char c;
        char c2;
        char c3;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th;
        FileChannel channel;
        FileChannel channel2;
        long j;
        ll4 l;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                ol0 ol0Var = (ol0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                su5 su5Var = (su5) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!ol0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, ol0Var.l, su5Var);
                            int i2 = su5Var.b;
                            synchronized (ol0Var.h) {
                                nl0 nl0Var = new nl0(i);
                                nl0Var.c = (int) randomAccessFile.length();
                                arrayList.add(nl0Var);
                                randomAccessFile.write(su5Var.a, 0, i2);
                                nl0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        cg4.g(th2, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        su5Var.b();
                        countDownLatch.countDown();
                    }
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.c;
                de deVar = (de) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) this.f;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) this.h;
                String str2 = (String) this.n;
                String str3 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    deVar.dismiss();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (tLObject != null) {
                    oj7.s1(i3).k4(authorizationform.users, false);
                    u98 u98Var = new u98(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, (String) null, authorizationform, (TL_account.Password) tLObject);
                    u98Var.D1 = true;
                    if (bm.R1()) {
                        externalActionActivity.d.b(-1, u98Var);
                    } else {
                        externalActionActivity.c.b(-1, u98Var);
                    }
                    if (!bm.R1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.d0();
                    if (bm.R1()) {
                        externalActionActivity.d.d0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                b95 b95Var = (b95) this.c;
                String str4 = (String) this.d;
                byte[] bArr3 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str5 = (String) this.h;
                int i4 = this.b;
                wb5 wb5Var = (wb5) this.n;
                c cVar2 = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(b95Var, xb5.e(), str4, bArr3, jSONObject2, str5, i4);
                    } catch (Throwable th3) {
                        b95Var.close();
                        throw th3;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject = null;
                }
                try {
                    byte[] f = xb5.f(b95Var, str4, bArr3);
                    b95Var.close();
                    bArr = f;
                    cVar = cVar2;
                    bArr2 = bArr3;
                    str = null;
                } catch (Exception e3) {
                    e = e3;
                    String h = ib5.h("widget sign data", e);
                    b95Var.close();
                    cVar = cVar2;
                    bArr = null;
                    bArr2 = bArr3;
                    str = h;
                    bm.f3(new hh7((Object) jSONObject, (Object) str, (Object) wb5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                }
                bm.f3(new hh7((Object) jSONObject, (Object) str, (Object) wb5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                return;
            case 3:
                ?? r1 = this.b;
                File file3 = (File) this.c;
                String str6 = (String) this.d;
                de deVar2 = (de) this.e;
                boolean[] zArr2 = (boolean[]) this.f;
                String str7 = (String) this.h;
                cnc cncVar = (cnc) this.n;
                boolean[] zArr3 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr3;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.c0(r1, file3, null);
                            c3 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr3;
                        } else {
                            if (r1 == 0) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, bm.q0(0, xf4.E(file3)));
                            } else if (r1 == 1) {
                                File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file5.mkdirs();
                                file = new File(file5, bm.q0(1, xf4.E(file3)));
                            } else {
                                File file6 = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                file6.mkdirs();
                                File file7 = new File(file6, str6);
                                if (file7.exists()) {
                                    int lastIndexOf = str6.lastIndexOf(46);
                                    for (int i5 = 0; i5 < 10; i5++) {
                                        file7 = new File(file6, lastIndexOf != -1 ? str6.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + str6.substring(lastIndexOf) : str6 + "(" + (i5 + 1) + ")");
                                        if (file7.exists()) {
                                        }
                                    }
                                }
                                file = file7;
                            }
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            long currentTimeMillis = System.currentTimeMillis() - 500;
                            try {
                                try {
                                    fileInputStream = new FileInputStream(file3);
                                    try {
                                        try {
                                            channel = fileInputStream.getChannel();
                                            try {
                                                channel2 = new FileOutputStream(file).getChannel();
                                            } catch (Throwable th4) {
                                                th = th4;
                                                fileInputStream2 = fileInputStream;
                                                r17 = 0;
                                                file2 = file;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th = th;
                                            try {
                                                fileInputStream2.close();
                                                throw th;
                                            } catch (Throwable th6) {
                                                th.addSuppressed(th6);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        fileInputStream2 = fileInputStream;
                                        r17 = 0;
                                        file2 = file;
                                        th = th;
                                        fileInputStream2.close();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    r17 = 0;
                                    file2 = file;
                                    cg4.g(e, true);
                                    c = r17;
                                    c2 = r17;
                                    if (zArr2[c2]) {
                                    }
                                    if (c3 != 0) {
                                    }
                                    fromFile = Uri.fromFile(file2);
                                    r1 = zArr;
                                    if (c3 != 0) {
                                        bm.f3(new au6(cncVar, fromFile, (byte) 1));
                                    }
                                    if (deVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                cg4.g(e, true);
                                c = r17;
                                c2 = r17;
                                if (zArr2[c2]) {
                                }
                                if (c3 != 0) {
                                }
                                fromFile = Uri.fromFile(file2);
                                r1 = zArr;
                                if (c3 != 0) {
                                }
                                if (deVar2 != null) {
                                }
                            }
                            try {
                                try {
                                    long size = channel.size();
                                    try {
                                        if (bm.J1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                            if (deVar2 != null) {
                                                bm.f3(new fd(deVar2, (byte) 6));
                                            }
                                            if (channel2 != null) {
                                                channel2.close();
                                            }
                                            channel.close();
                                            fileInputStream.close();
                                            return;
                                        }
                                    } catch (Throwable th8) {
                                        cg4.g(th8, true);
                                    }
                                    long j2 = 0;
                                    while (j2 < size) {
                                        if (zArr2[z2 ? 1 : 0]) {
                                            FileInputStream fileInputStream3 = fileInputStream;
                                            c2 = z2 ? 1 : 0;
                                            file2 = file;
                                            if (channel2 != null) {
                                                channel2.close();
                                            }
                                            channel.close();
                                            fileInputStream3.close();
                                            c = 1;
                                            if (zArr2[c2]) {
                                                c3 = c;
                                            } else {
                                                file2.delete();
                                                c3 = c2;
                                            }
                                            if (c3 != 0) {
                                                zArr = zArr3;
                                            } else if (r1 == 2) {
                                                zArr = zArr3;
                                                ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file2.getName(), file2.getName(), false, str7, file2.getAbsolutePath(), file2.length(), true);
                                            } else {
                                                zArr = zArr3;
                                                bm.d(file2.getAbsoluteFile());
                                            }
                                            fromFile = Uri.fromFile(file2);
                                            r1 = zArr;
                                        } else {
                                            r17 = z2 ? 1 : 0;
                                            fileInputStream2 = fileInputStream;
                                            file2 = file;
                                            try {
                                                channel2.transferFrom(channel, j2, Math.min(4096L, size - j2));
                                                long j3 = j2;
                                                if (deVar2 == null || currentTimeMillis > System.currentTimeMillis() - 500) {
                                                    j = 4096;
                                                } else {
                                                    currentTimeMillis = System.currentTimeMillis();
                                                    j = 4096;
                                                    bm.f3(new f33((Object) deVar2, (int) ((j3 / size) * 100.0f), (byte) 22));
                                                }
                                                j2 = j3 + j;
                                                fileInputStream = fileInputStream2;
                                                z2 = r17;
                                                file = file2;
                                            } catch (Throwable th9) {
                                                th = th9;
                                                Throwable th10 = th;
                                                if (channel2 != null) {
                                                    throw th10;
                                                }
                                                try {
                                                    channel2.close();
                                                    throw th10;
                                                } catch (Throwable th11) {
                                                    th10.addSuppressed(th11);
                                                    throw th10;
                                                }
                                            }
                                        }
                                    }
                                    FileInputStream fileInputStream32 = fileInputStream;
                                    c2 = z2 ? 1 : 0;
                                    file2 = file;
                                    if (channel2 != null) {
                                    }
                                    channel.close();
                                    fileInputStream32.close();
                                    c = 1;
                                    if (zArr2[c2]) {
                                    }
                                    if (c3 != 0) {
                                    }
                                    fromFile = Uri.fromFile(file2);
                                    r1 = zArr;
                                } catch (Throwable th12) {
                                    th = th12;
                                    Throwable th13 = th;
                                    if (channel == null) {
                                        throw th13;
                                    }
                                    try {
                                        channel.close();
                                        throw th13;
                                    } catch (Throwable th14) {
                                        th13.addSuppressed(th14);
                                        throw th13;
                                    }
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                fileInputStream2 = fileInputStream;
                                r17 = z2;
                                file2 = file;
                                Throwable th102 = th;
                                if (channel2 != null) {
                                }
                            }
                        }
                        if (c3 != 0 && cncVar != null) {
                            bm.f3(new au6(cncVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = r1;
                        cg4.g(e, z);
                        if (deVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    r1 = zArr3;
                    cg4.g(e, z);
                    if (deVar2 != null) {
                    }
                }
                if (deVar2 != null) {
                    bm.f3(new zt6(deVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 4:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                ru8 ru8Var = (ru8) this.f;
                oj0 oj0Var = (oj0) this.h;
                int i6 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.r;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    dk.c0(i6, tL_error, eVar, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : bm.v0();
                mj0 h2 = mj0.h();
                k5 accountInstance = eVar.getAccountInstance();
                x37 x37Var = new x37((byte) 7, z2);
                x37Var.T(mj0.l);
                ru8Var.a();
                String str8 = ru8Var.g.a;
                if (TextUtils.isEmpty(str8)) {
                    ji6.j("offerToken can not be empty");
                    return;
                } else {
                    x37Var.c = str8;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(x37Var.h()), oj0Var, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i7 = this.b;
                cyb cybVar = (cyb) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr = (String[]) this.h;
                boolean[] zArr4 = (boolean[]) this.n;
                byte[] bArr4 = (byte[]) this.r;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                f fVar = new f((Object) runnableArr, (Object) textViewArr, i7, (Object) cybVar, (byte) 11);
                c D = c.D(i7);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    t85 t85Var = new t85(D, walletTransactionPeer.address, nftitem, strArr[0], fVar);
                    D.E0(t85Var);
                    l = new ll4(t85Var, (byte) 28);
                } else {
                    l = D.l(walletTransactionPeer.address, wallettransaction.amount, strArr[0], zArr4[0] ? bArr4 : null, fVar);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ kl0(ol0 ol0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, su5 su5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = ol0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = su5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    public /* synthetic */ kl0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
        this.n = obj6;
        this.r = obj7;
    }

    public /* synthetic */ kl0(ExternalActionActivity externalActionActivity, de deVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = deVar;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = getauthorizationform;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ kl0(Runnable[] runnableArr, TextView[] textViewArr, int i, cyb cybVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 5;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = cybVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
