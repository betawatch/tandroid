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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    public /* synthetic */ kl0(int i, File file, String str, de deVar, boolean[] zArr, String str2, zmc zmcVar, boolean[] zArr2) {
        this.a = (byte) 3;
        this.b = i;
        this.c = file;
        this.d = str;
        this.e = deVar;
        this.f = zArr;
        this.h = str2;
        this.n = zmcVar;
        this.r = zArr2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e5 A[Catch: Exception -> 0x0333, TryCatch #4 {Exception -> 0x0333, blocks: (B:34:0x010a, B:53:0x01d7, B:55:0x01dd, B:56:0x01e0, B:140:0x02e1, B:142:0x02e5, B:146:0x02f1, B:173:0x02dc, B:179:0x016d, B:181:0x0180, B:186:0x018e, B:187:0x01c8, B:189:0x01d3, B:191:0x01b1, B:194:0x0167), top: B:33:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0324 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[Catch: all -> 0x02c5, SYNTHETIC, TRY_LEAVE, TryCatch #14 {all -> 0x02c5, blocks: (B:87:0x02c4, B:86:0x02c1, B:137:0x029c, B:82:0x02bc), top: B:60:0x01ec, inners: #11 }] */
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
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17 */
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
        char c3;
        boolean[] zArr;
        Uri fromFile;
        Throwable th;
        Throwable th2;
        long j;
        ll4 l;
        ?? r5 = 0;
        switch (this.a) {
            case 0:
                ol0 ol0Var = (ol0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                qu5 qu5Var = (qu5) this.f;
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
                            bitmap.compress(compressFormat, ol0Var.l, qu5Var);
                            int i2 = qu5Var.b;
                            synchronized (ol0Var.h) {
                                nl0 nl0Var = new nl0(i);
                                nl0Var.c = (int) randomAccessFile.length();
                                arrayList.add(nl0Var);
                                randomAccessFile.write(qu5Var.a, 0, i2);
                                nl0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        cg4.g(th3, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        qu5Var.b();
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
                    mj7.s1(i3).k4(authorizationform.users, false);
                    s98 s98Var = new s98(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, (String) null, authorizationform, (TL_account.Password) tLObject);
                    s98Var.D1 = true;
                    if (bm.R1()) {
                        externalActionActivity.d.b(-1, s98Var);
                    } else {
                        externalActionActivity.c.b(-1, s98Var);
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
                z85 z85Var = (z85) this.c;
                String str4 = (String) this.d;
                byte[] bArr3 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str5 = (String) this.h;
                int i4 = this.b;
                tb5 tb5Var = (tb5) this.n;
                c cVar2 = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(z85Var, ub5.e(), str4, bArr3, jSONObject2, str5, i4);
                    } catch (Exception e2) {
                        e = e2;
                        jSONObject = null;
                    }
                    try {
                        byte[] f = ub5.f(z85Var, str4, bArr3);
                        z85Var.close();
                        bArr = f;
                        cVar = cVar2;
                        bArr2 = bArr3;
                        str = null;
                    } catch (Exception e3) {
                        e = e3;
                        String h = fb5.h("widget sign data", e);
                        z85Var.close();
                        cVar = cVar2;
                        bArr = null;
                        bArr2 = bArr3;
                        str = h;
                        bm.f3(new fh7((Object) jSONObject, (Object) str, (Object) tb5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                        return;
                    }
                    bm.f3(new fh7((Object) jSONObject, (Object) str, (Object) tb5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                } catch (Throwable th4) {
                    z85Var.close();
                    throw th4;
                }
            case 3:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str6 = (String) this.d;
                de deVar2 = (de) this.e;
                boolean[] zArr2 = (boolean[]) this.f;
                String str7 = (String) this.h;
                zmc zmcVar = (zmc) this.n;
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
                            fromFile = MediaController.c0(r1, file2, null);
                            c3 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr3;
                        } else {
                            if (r1 == 0) {
                                File file3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file3.mkdirs();
                                file = new File(file3, bm.q0(0, xf4.E(file2)));
                            } else if (r1 == 1) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, bm.q0(1, xf4.E(file2)));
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
                                    FileInputStream fileInputStream = new FileInputStream(file2);
                                    try {
                                        try {
                                            FileChannel channel = fileInputStream.getChannel();
                                            try {
                                                FileChannel channel2 = new FileOutputStream(file).getChannel();
                                                try {
                                                    try {
                                                        long size = channel.size();
                                                        try {
                                                            if (bm.J1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                                if (deVar2 != null) {
                                                                    bm.f3(new fd(deVar2, (byte) 6));
                                                                }
                                                                if (channel2 != null) {
                                                                    try {
                                                                        channel2.close();
                                                                    } catch (Throwable th5) {
                                                                        th2 = th5;
                                                                        c = 0;
                                                                        if (channel != null) {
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
                                                            cg4.g(th9, true);
                                                        }
                                                        long j2 = 0;
                                                        while (j2 < size && !zArr2[r5]) {
                                                            c = r5;
                                                            long j3 = currentTimeMillis;
                                                            try {
                                                                channel2.transferFrom(channel, j2, Math.min(4096L, size - j2));
                                                                long j4 = j2;
                                                                if (deVar2 == null || j3 > System.currentTimeMillis() - 500) {
                                                                    j = 4096;
                                                                    currentTimeMillis = j3;
                                                                } else {
                                                                    long currentTimeMillis2 = System.currentTimeMillis();
                                                                    j = 4096;
                                                                    bm.f3(new f33((Object) deVar2, (int) ((j4 / size) * 100.0f), (byte) 22));
                                                                    currentTimeMillis = currentTimeMillis2;
                                                                }
                                                                j2 = j4 + j;
                                                                r5 = c;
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
                                                        c = r5;
                                                        if (channel2 != null) {
                                                            channel2.close();
                                                        }
                                                        channel.close();
                                                        fileInputStream.close();
                                                        c2 = 1;
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        c = 0;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    th2 = th;
                                                    if (channel != null) {
                                                    }
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                c = 0;
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            th = th;
                                            fileInputStream.close();
                                            throw th;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        c = 0;
                                        th = th;
                                        fileInputStream.close();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    c = 0;
                                    cg4.g(e, true);
                                    c2 = c;
                                    if (zArr2[c]) {
                                    }
                                    if (c3 == 0) {
                                    }
                                    fromFile = Uri.fromFile(file);
                                    r1 = zArr;
                                    if (c3 != 0) {
                                        bm.f3(new yt6(zmcVar, fromFile, (byte) 1));
                                    }
                                    if (deVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                cg4.g(e, true);
                                c2 = c;
                                if (zArr2[c]) {
                                }
                                if (c3 == 0) {
                                }
                                fromFile = Uri.fromFile(file);
                                r1 = zArr;
                                if (c3 != 0) {
                                }
                                if (deVar2 != null) {
                                }
                            }
                            if (zArr2[c]) {
                                file.delete();
                                c3 = c;
                            } else {
                                c3 = c2;
                            }
                            if (c3 == 0) {
                                zArr = zArr3;
                            } else if (r1 == 2) {
                                zArr = zArr3;
                                ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file.getName(), file.getName(), false, str7, file.getAbsolutePath(), file.length(), true);
                            } else {
                                zArr = zArr3;
                                bm.d(file.getAbsoluteFile());
                            }
                            fromFile = Uri.fromFile(file);
                            r1 = zArr;
                        }
                        if (c3 != 0 && zmcVar != null) {
                            bm.f3(new yt6(zmcVar, fromFile, (byte) 1));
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
                    bm.f3(new xt6(deVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 4:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                pu8 pu8Var = (pu8) this.f;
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
                v37 v37Var = new v37((byte) 7, (boolean) r5);
                v37Var.T(mj0.l);
                pu8Var.a();
                String str8 = pu8Var.g.a;
                if (TextUtils.isEmpty(str8)) {
                    hi6.j("offerToken can not be empty");
                    return;
                } else {
                    v37Var.c = str8;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(v37Var.h()), oj0Var, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i7 = this.b;
                ayb aybVar = (ayb) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr = (String[]) this.h;
                boolean[] zArr4 = (boolean[]) this.n;
                byte[] bArr4 = (byte[]) this.r;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                f fVar = new f((Object) runnableArr, (Object) textViewArr, i7, (Object) aybVar, (byte) 11);
                c D = c.D(i7);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    r85 r85Var = new r85(D, walletTransactionPeer.address, nftitem, strArr[0], fVar);
                    D.E0(r85Var);
                    l = new ll4(r85Var, (byte) 27);
                } else {
                    l = D.l(walletTransactionPeer.address, wallettransaction.amount, strArr[0], zArr4[0] ? bArr4 : null, fVar);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ kl0(ol0 ol0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, qu5 qu5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = ol0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = qu5Var;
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

    public /* synthetic */ kl0(Runnable[] runnableArr, TextView[] textViewArr, int i, ayb aybVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 5;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = aybVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
