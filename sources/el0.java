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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class el0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ el0(int i, File file, String str, wd wdVar, boolean[] zArr, String str2, mkc mkcVar, boolean[] zArr2) {
        this.a = (byte) 3;
        this.b = i;
        this.c = file;
        this.d = str;
        this.e = wdVar;
        this.f = zArr;
        this.h = str2;
        this.n = mkcVar;
        this.r = zArr2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02a8 A[Catch: all -> 0x02c2, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x02c2, blocks: (B:131:0x02c1, B:130:0x02be, B:141:0x02a8, B:126:0x02b9), top: B:62:0x01f1, inners: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f4 A[Catch: Exception -> 0x0342, TryCatch #24 {Exception -> 0x0342, blocks: (B:34:0x010c, B:53:0x01d8, B:55:0x01de, B:56:0x01e1, B:145:0x02f0, B:147:0x02f4, B:151:0x0300, B:179:0x02eb, B:185:0x016f, B:187:0x0182, B:191:0x018f, B:192:0x01c9, B:194:0x01d4, B:196:0x01b2, B:199:0x0169), top: B:33:0x010c }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0333 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[Catch: all -> 0x02d4, SYNTHETIC, TRY_LEAVE, TryCatch #22 {all -> 0x02d4, blocks: (B:87:0x02d3, B:86:0x02d0, B:142:0x02ab, B:82:0x02cb), top: B:60:0x01ed, inners: #19 }] */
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
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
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
        char c;
        char c2;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        Throwable th;
        Throwable th2;
        long j;
        long j2;
        sk4 l;
        switch (this.a) {
            case 0:
                il0 il0Var = (il0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                ps5 ps5Var = (ps5) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!il0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, il0Var.l, ps5Var);
                            int i2 = ps5Var.b;
                            synchronized (il0Var.h) {
                                hl0 hl0Var = new hl0(i);
                                hl0Var.c = (int) randomAccessFile.length();
                                arrayList.add(hl0Var);
                                randomAccessFile.write(ps5Var.a, 0, i2);
                                hl0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        if4.g(th3, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        ps5Var.b();
                        countDownLatch.countDown();
                    }
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.c;
                wd wdVar = (wd) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) this.f;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) this.h;
                String str2 = (String) this.n;
                String str3 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    wdVar.dismiss();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (tLObject != null) {
                    qh7.s1(i3).k4(authorizationform.users, false);
                    r78 r78Var = new r78(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, (String) null, authorizationform, (TL_account.Password) tLObject);
                    r78Var.D1 = true;
                    if (ul.Q1()) {
                        externalActionActivity.d.b(-1, r78Var);
                    } else {
                        externalActionActivity.c.b(-1, r78Var);
                    }
                    if (!ul.Q1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (ul.Q1()) {
                        externalActionActivity.d.e0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                b75 b75Var = (b75) this.c;
                String str4 = (String) this.d;
                byte[] bArr3 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str5 = (String) this.h;
                int i4 = this.b;
                u95 u95Var = (u95) this.n;
                c cVar2 = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(b75Var, v95.e(), str4, bArr3, jSONObject2, str5, i4);
                    } catch (Throwable th4) {
                        b75Var.close();
                        throw th4;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject = null;
                }
                try {
                    byte[] f = v95.f(b75Var, str4, bArr3);
                    b75Var.close();
                    bArr = f;
                    cVar = cVar2;
                    bArr2 = bArr3;
                    str = null;
                } catch (Exception e3) {
                    e = e3;
                    String h = h95.h("widget sign data", e);
                    b75Var.close();
                    cVar = cVar2;
                    bArr = null;
                    bArr2 = bArr3;
                    str = h;
                    ul.e3(new lf7((Object) jSONObject, (Object) str, (Object) u95Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                }
                ul.e3(new lf7((Object) jSONObject, (Object) str, (Object) u95Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                return;
            case 3:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str6 = (String) this.d;
                wd wdVar2 = (wd) this.e;
                boolean[] zArr2 = (boolean[]) this.f;
                String str7 = (String) this.h;
                mkc mkcVar = (mkc) this.n;
                boolean[] zArr3 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    try {
                        try {
                            if (Build.VERSION.SDK_INT >= 29) {
                                fromFile = MediaController.h0(r1, file2, null);
                                r6 = fromFile != null ? (char) 1 : (char) 0;
                                r1 = zArr3;
                            } else {
                                if (r1 == 0) {
                                    File file3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                    file3.mkdirs();
                                    file = new File(file3, ul.q0(0, df4.E(file2)));
                                } else if (r1 == 1) {
                                    File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                    file4.mkdirs();
                                    file = new File(file4, ul.q0(1, df4.E(file2)));
                                } else {
                                    File file5 = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                    file5.mkdirs();
                                    File file6 = new File(file5, str6);
                                    if (file6.exists()) {
                                        int lastIndexOf = str6.lastIndexOf(46);
                                        for (int i5 = 0; i5 < 10; i5++) {
                                            file6 = new File(file5, lastIndexOf != -1 ? str6.substring(0, lastIndexOf) + "(" + (i5 + 1) + ")" + str6.substring(lastIndexOf) : str6 + "(" + (i5 + 1) + ")");
                                            if (file6.exists()) {
                                            }
                                        }
                                    }
                                    file = file6;
                                }
                                if (!file.exists()) {
                                    file.createNewFile();
                                }
                                long currentTimeMillis = System.currentTimeMillis() - 500;
                                try {
                                    try {
                                        fileInputStream = new FileInputStream(file2);
                                    } catch (Exception e4) {
                                        e = e4;
                                        c = 0;
                                        if4.g(e, true);
                                        c2 = c;
                                        if (zArr2[c]) {
                                        }
                                        if (r6 != 0) {
                                        }
                                        fromFile = Uri.fromFile(file);
                                        r1 = zArr;
                                        if (r6 != 0) {
                                            ul.e3(new bs6(mkcVar, fromFile, (byte) 1));
                                        }
                                        if (wdVar2 != null) {
                                        }
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    if4.g(e, true);
                                    c2 = c;
                                    if (zArr2[c]) {
                                    }
                                    if (r6 != 0) {
                                    }
                                    fromFile = Uri.fromFile(file);
                                    r1 = zArr;
                                    if (r6 != 0) {
                                    }
                                    if (wdVar2 != null) {
                                    }
                                }
                                try {
                                    try {
                                        FileChannel channel = fileInputStream.getChannel();
                                        try {
                                            try {
                                                FileChannel channel2 = new FileOutputStream(file).getChannel();
                                                try {
                                                    long size = channel.size();
                                                    try {
                                                        if (ul.I1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                            if (wdVar2 != null) {
                                                                ul.e3(new ed(wdVar2, (byte) 8));
                                                            }
                                                            if (channel2 != null) {
                                                                try {
                                                                    channel2.close();
                                                                } catch (Throwable th5) {
                                                                    th2 = th5;
                                                                    c = 0;
                                                                    if (channel == null) {
                                                                        throw th2;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th2;
                                                                    } catch (Throwable th6) {
                                                                        th2.addSuppressed(th6);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            }
                                                            try {
                                                                channel.close();
                                                                fileInputStream.close();
                                                                return;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                c = 0;
                                                                try {
                                                                    fileInputStream.close();
                                                                    throw th;
                                                                } catch (Throwable th8) {
                                                                    th.addSuppressed(th8);
                                                                    throw th;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th9) {
                                                        if4.g(th9, true);
                                                    }
                                                    long j3 = 0;
                                                    while (j3 < size) {
                                                        if (zArr2[r6]) {
                                                            c = r6;
                                                            if (channel2 != null) {
                                                                channel2.close();
                                                            }
                                                            channel.close();
                                                            fileInputStream.close();
                                                            c2 = 1;
                                                            if (zArr2[c]) {
                                                                r6 = c2;
                                                            } else {
                                                                file.delete();
                                                                r6 = c;
                                                            }
                                                            if (r6 != 0) {
                                                                zArr = zArr3;
                                                            } else if (r1 == 2) {
                                                                zArr = zArr3;
                                                                ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file.getName(), file.getName(), false, str7, file.getAbsolutePath(), file.length(), true);
                                                            } else {
                                                                zArr = zArr3;
                                                                ul.d(file.getAbsoluteFile());
                                                            }
                                                            fromFile = Uri.fromFile(file);
                                                            r1 = zArr;
                                                        } else {
                                                            char c3 = r6;
                                                            long j4 = size;
                                                            try {
                                                                channel2.transferFrom(channel, j3, Math.min(4096L, size - j3));
                                                                long j5 = j3;
                                                                if (wdVar2 == null || currentTimeMillis > System.currentTimeMillis() - 500) {
                                                                    j = 4096;
                                                                    j2 = j4;
                                                                    c = c3;
                                                                } else {
                                                                    currentTimeMillis = System.currentTimeMillis();
                                                                    j = 4096;
                                                                    j2 = j4;
                                                                    c = c3;
                                                                    try {
                                                                        ul.e3(new kn3((Object) wdVar2, (int) ((j5 / j2) * 100.0f), (byte) 22));
                                                                    } catch (Throwable th10) {
                                                                        th = th10;
                                                                        Throwable th11 = th;
                                                                        if (channel2 == null) {
                                                                            throw th11;
                                                                        }
                                                                        try {
                                                                            channel2.close();
                                                                            throw th11;
                                                                        } catch (Throwable th12) {
                                                                            th11.addSuppressed(th12);
                                                                            throw th11;
                                                                        }
                                                                    }
                                                                }
                                                                j3 = j5 + j;
                                                                size = j2;
                                                                r6 = c;
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                c = c3;
                                                            }
                                                        }
                                                    }
                                                    c = r6;
                                                    if (channel2 != null) {
                                                    }
                                                    channel.close();
                                                    fileInputStream.close();
                                                    c2 = 1;
                                                    if (zArr2[c]) {
                                                    }
                                                    if (r6 != 0) {
                                                    }
                                                    fromFile = Uri.fromFile(file);
                                                    r1 = zArr;
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    c = r6;
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                th2 = th;
                                                if (channel == null) {
                                                }
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            c = 0;
                                            th2 = th;
                                            if (channel == null) {
                                            }
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        th = th;
                                        fileInputStream.close();
                                        throw th;
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    c = 0;
                                    th = th;
                                    fileInputStream.close();
                                    throw th;
                                }
                            }
                            if (r6 != 0 && mkcVar != null) {
                                ul.e3(new bs6(mkcVar, fromFile, (byte) 1));
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z = true;
                            r1 = zArr3;
                            if4.g(e, z);
                            if (wdVar2 != null) {
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = r1;
                        if4.g(e, z);
                        if (wdVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    r1 = zArr3;
                }
                if (wdVar2 != null) {
                    ul.e3(new zr6(wdVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 4:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                qs8 qs8Var = (qs8) this.f;
                ij0 ij0Var = (ij0) this.h;
                int i6 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.r;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    xj.c0(i6, tL_error, eVar, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : ul.v0();
                gj0 h2 = gj0.h();
                k5 accountInstance = eVar.getAccountInstance();
                e27 e27Var = new e27((byte) 7, false);
                e27Var.T(gj0.l);
                qs8Var.a();
                String str8 = qs8Var.g.a;
                if (TextUtils.isEmpty(str8)) {
                    eg6.i("offerToken can not be empty");
                    return;
                } else {
                    e27Var.c = str8;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(e27Var.q()), ij0Var, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i7 = this.b;
                nvb nvbVar = (nvb) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr = (String[]) this.h;
                boolean[] zArr4 = (boolean[]) this.n;
                byte[] bArr4 = (byte[]) this.r;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                f fVar = new f((Object) runnableArr, (Object) textViewArr, i7, (Object) nvbVar, (byte) 11);
                c D = c.D(i7);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    t65 t65Var = new t65(D, walletTransactionPeer.address, nftitem, strArr[0], fVar);
                    D.D0(t65Var);
                    l = new sk4(t65Var, (byte) 26);
                } else {
                    l = D.l(walletTransactionPeer.address, wallettransaction.amount, strArr[0], zArr4[0] ? bArr4 : null, fVar);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ el0(il0 il0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, ps5 ps5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = il0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = ps5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    public /* synthetic */ el0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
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

    public /* synthetic */ el0(ExternalActionActivity externalActionActivity, wd wdVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = wdVar;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = getauthorizationform;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ el0(Runnable[] runnableArr, TextView[] textViewArr, int i, nvb nvbVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 5;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = nvbVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
