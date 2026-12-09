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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ jl0(int i, File file, String str, de deVar, boolean[] zArr, String str2, glc glcVar, boolean[] zArr2) {
        this.a = (byte) 3;
        this.b = i;
        this.c = file;
        this.d = str;
        this.e = deVar;
        this.f = zArr;
        this.h = str2;
        this.n = glcVar;
        this.r = zArr2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e3 A[Catch: Exception -> 0x0331, TryCatch #5 {Exception -> 0x0331, blocks: (B:34:0x0108, B:53:0x01d5, B:55:0x01db, B:56:0x01de, B:140:0x02df, B:142:0x02e3, B:146:0x02ef, B:173:0x02da, B:179:0x016b, B:181:0x017e, B:186:0x018c, B:187:0x01c6, B:189:0x01d1, B:191:0x01af, B:194:0x0165), top: B:33:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0322 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[Catch: all -> 0x02c3, SYNTHETIC, TRY_LEAVE, TryCatch #13 {all -> 0x02c3, blocks: (B:87:0x02c2, B:86:0x02bf, B:137:0x029a, B:82:0x02ba), top: B:60:0x01ea, inners: #11 }] */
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
        byte b;
        byte b2;
        boolean[] zArr;
        Uri fromFile;
        Throwable th;
        Throwable th2;
        long j;
        Runnable l;
        switch (this.a) {
            case 0:
                nl0 nl0Var = (nl0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                tt5 tt5Var = (tt5) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!nl0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, nl0Var.l, tt5Var);
                            int i2 = tt5Var.b;
                            synchronized (nl0Var.h) {
                                ml0 ml0Var = new ml0(i);
                                ml0Var.c = (int) randomAccessFile.length();
                                arrayList.add(ml0Var);
                                randomAccessFile.write(tt5Var.a, 0, i2);
                                ml0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        mf4.g(th3, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        tt5Var.b();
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
                    mf4.g(e, true);
                }
                if (tLObject != null) {
                    xi7.s1(i3).k4(authorizationform.users, false);
                    w88 w88Var = new w88(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, (String) null, authorizationform, (TL_account.Password) tLObject);
                    w88Var.D1 = true;
                    if (bm.R1()) {
                        externalActionActivity.d.b(-1, w88Var);
                    } else {
                        externalActionActivity.c.b(-1, w88Var);
                    }
                    if (!bm.R1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (bm.R1()) {
                        externalActionActivity.d.e0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                h85 h85Var = (h85) this.c;
                String str4 = (String) this.d;
                byte[] bArr3 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str5 = (String) this.h;
                int i4 = this.b;
                za5 za5Var = (za5) this.n;
                c cVar2 = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(h85Var, ab5.e(), str4, bArr3, jSONObject2, str5, i4);
                    } catch (Exception e2) {
                        e = e2;
                        jSONObject = null;
                    }
                    try {
                        byte[] f = ab5.f(h85Var, str4, bArr3);
                        h85Var.close();
                        bArr = f;
                        cVar = cVar2;
                        bArr2 = bArr3;
                        str = null;
                    } catch (Exception e3) {
                        e = e3;
                        String h = ma5.h("widget sign data", e);
                        h85Var.close();
                        cVar = cVar2;
                        bArr = null;
                        bArr2 = bArr3;
                        str = h;
                        bm.f3(new rg7((Object) jSONObject, (Object) str, (Object) za5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                        return;
                    }
                    bm.f3(new rg7((Object) jSONObject, (Object) str, (Object) za5Var, (Object) cVar, (Object) str4, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                } catch (Throwable th4) {
                    h85Var.close();
                    throw th4;
                }
            case 3:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str6 = (String) this.d;
                de deVar2 = (de) this.e;
                boolean[] zArr2 = (boolean[]) this.f;
                String str7 = (String) this.h;
                glc glcVar = (glc) this.n;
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
                            fromFile = MediaController.h0(r1, file2, null);
                            r5 = fromFile != null ? (byte) 1 : (byte) 0;
                            r1 = zArr3;
                        } else {
                            if (r1 == 0) {
                                File file3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file3.mkdirs();
                                file = new File(file3, bm.q0(0, hf4.E(file2)));
                            } else if (r1 == 1) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, bm.q0(1, hf4.E(file2)));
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
                                                                        b = 0;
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
                                                                    b = 0;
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
                                                            mf4.g(th9, true);
                                                        }
                                                        long j2 = 0;
                                                        while (j2 < size && !zArr2[r5]) {
                                                            b = r5;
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
                                                                    bm.f3(new v23((Object) deVar2, (int) ((j4 / size) * 100.0f), (byte) 23));
                                                                    currentTimeMillis = currentTimeMillis2;
                                                                }
                                                                j2 = j4 + j;
                                                                r5 = b;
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
                                                        b = r5;
                                                        if (channel2 != null) {
                                                            channel2.close();
                                                        }
                                                        channel.close();
                                                        fileInputStream.close();
                                                        b2 = 1;
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        b = 0;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    th2 = th;
                                                    if (channel != null) {
                                                    }
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                b = 0;
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            th = th;
                                            fileInputStream.close();
                                            throw th;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        b = 0;
                                        th = th;
                                        fileInputStream.close();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    b = 0;
                                    mf4.g(e, true);
                                    b2 = b;
                                    if (zArr2[b]) {
                                    }
                                    if (r5 == 0) {
                                    }
                                    fromFile = Uri.fromFile(file);
                                    r1 = zArr;
                                    if (r5 != 0) {
                                        bm.f3(new gt6(glcVar, fromFile, (byte) 1));
                                    }
                                    if (deVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                mf4.g(e, true);
                                b2 = b;
                                if (zArr2[b]) {
                                }
                                if (r5 == 0) {
                                }
                                fromFile = Uri.fromFile(file);
                                r1 = zArr;
                                if (r5 != 0) {
                                }
                                if (deVar2 != null) {
                                }
                            }
                            if (zArr2[b]) {
                                file.delete();
                                r5 = b;
                            } else {
                                r5 = b2;
                            }
                            if (r5 == 0) {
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
                        if (r5 != 0 && glcVar != null) {
                            bm.f3(new gt6(glcVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = r1;
                        mf4.g(e, z);
                        if (deVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    r1 = zArr3;
                    mf4.g(e, z);
                    if (deVar2 != null) {
                    }
                }
                if (deVar2 != null) {
                    bm.f3(new et6(deVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 4:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                vt8 vt8Var = (vt8) this.f;
                nj0 nj0Var = (nj0) this.h;
                int i6 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.r;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    dk.c0(i6, tL_error, eVar, tL_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : bm.v0();
                lj0 h2 = lj0.h();
                k5 accountInstance = eVar.getAccountInstance();
                i37 i37Var = new i37((byte) 7, false);
                i37Var.T(lj0.l);
                vt8Var.a();
                String str8 = vt8Var.g.a;
                if (TextUtils.isEmpty(str8)) {
                    jh6.j("offerToken can not be empty");
                    return;
                } else {
                    i37Var.c = str8;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(i37Var.f()), nj0Var, false);
                    return;
                }
            default:
                Runnable[] runnableArr = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i7 = this.b;
                iwb iwbVar = (iwb) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr = (String[]) this.h;
                boolean[] zArr4 = (boolean[]) this.n;
                byte[] bArr4 = (byte[]) this.r;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                }
                f fVar = new f((Object) runnableArr, (Object) textViewArr, i7, (Object) iwbVar, (byte) 11);
                c D = c.D(i7);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    z75 z75Var = new z75(D, walletTransactionPeer.address, nftitem, strArr[0], fVar);
                    D.D0(z75Var);
                    l = new k75(z75Var, r5);
                } else {
                    l = D.l(walletTransactionPeer.address, wallettransaction.amount, strArr[0], zArr4[0] ? bArr4 : null, fVar);
                }
                runnableArr[0] = l;
                return;
        }
    }

    public /* synthetic */ jl0(nl0 nl0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, tt5 tt5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = nl0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = tt5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    public /* synthetic */ jl0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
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

    public /* synthetic */ jl0(ExternalActionActivity externalActionActivity, de deVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TL_account.getAuthorizationForm getauthorizationform, String str, String str2) {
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

    public /* synthetic */ jl0(Runnable[] runnableArr, TextView[] textViewArr, int i, iwb iwbVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 5;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = iwbVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
