// default package

import android.app.Activity;
import android.app.Dialog;
import android.app.DownloadManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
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

    public /* synthetic */ jl0(nl0 nl0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, cv5 cv5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = nl0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = cv5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a4 A[Catch: all -> 0x02be, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x02be, blocks: (B:129:0x02bd, B:128:0x02ba, B:134:0x02a4, B:124:0x02b5), top: B:61:0x01f6, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f0 A[Catch: Exception -> 0x033f, TryCatch #17 {Exception -> 0x033f, blocks: (B:34:0x010f, B:52:0x01dd, B:54:0x01e3, B:55:0x01e6, B:138:0x02ec, B:140:0x02f0, B:144:0x02fc, B:171:0x02e7, B:178:0x0171, B:180:0x0184, B:185:0x0192, B:186:0x01cc, B:188:0x01d9, B:191:0x01b5, B:193:0x016b), top: B:33:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0330 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[Catch: all -> 0x02d0, SYNTHETIC, TRY_LEAVE, TryCatch #16 {all -> 0x02d0, blocks: (B:86:0x02cf, B:85:0x02cc, B:135:0x02a7, B:81:0x02c7), top: B:59:0x01f2, inners: #15 }] */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.view.ViewGroup, gv4] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        JSONObject jSONObject;
        byte[] bArr;
        boolean z;
        File file;
        String str;
        char c;
        char c2;
        char c3;
        char c4;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        char c5;
        Throwable th;
        ?? r21;
        Throwable th2;
        long j;
        long j2;
        mn4 n;
        String str2 = null;
        boolean z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                nl0 nl0Var = (nl0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                cv5 cv5Var = (cv5) this.f;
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
                            bitmap.compress(compressFormat, nl0Var.l, cv5Var);
                            int i2 = cv5Var.b;
                            synchronized (nl0Var.h) {
                                ml0 ml0Var = new ml0(i);
                                ml0Var.c = (int) randomAccessFile.length();
                                arrayList.add(ml0Var);
                                randomAccessFile.write(cv5Var.a, 0, i2);
                                ml0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        zf4.g(th3, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        cv5Var.b();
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
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) this.h;
                String str3 = (String) this.n;
                String str4 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    deVar.dismiss();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (tLObject != null) {
                    pk7.u1(i3).m4(authorizationform.users, false);
                    jb8 jb8Var = new jb8(5, tLMethod_account_getAuthorizationForm.bot_id, tLMethod_account_getAuthorizationForm.scope, tLMethod_account_getAuthorizationForm.public_key, str3, str4, (String) null, authorizationform, (TL_account.Password) tLObject);
                    jb8Var.D1 = true;
                    if (bm.S1()) {
                        externalActionActivity.d.b(-1, jb8Var);
                    } else {
                        externalActionActivity.c.b(-1, jb8Var);
                    }
                    if (!bm.S1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.d0();
                    if (bm.S1()) {
                        externalActionActivity.d.d0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i4 = this.b;
                String str5 = (String) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                cv4 cv4Var = (cv4) this.e;
                ?? r2 = (gv4) this.f;
                Activity activity = (Activity) this.h;
                k0c k0cVar = (k0c) this.n;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.r;
                TL_wallet.nftItem f = epc.f(i4, str5);
                if (f == null || zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                epc.d(i4, cv4Var);
                pi4 pi4Var = new pi4(cv4Var, f, (byte) 11);
                av4 av4Var = new av4(activity, i4, cv4Var, str5, k0cVar, (byte) 0);
                bv4 bv4Var = new bv4(activity, tL_collectibleInfo, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(r2.getContext());
                linearLayout.setOrientation(0);
                int[] iArr = {R.drawable.filled_gift_transfer, R.drawable.filled_user_transfer, R.drawable.filled_gift_sell_on};
                String[] strArr = {wi6.M0(2131742369, null), wi6.M0(2131750465, null), wi6.M0(2131742473, null)};
                Runnable[] runnableArr = {pi4Var, av4Var, bv4Var};
                r2.F = new l99[3];
                int i5 = 0;
                while (true) {
                    l99[] l99VarArr = r2.F;
                    if (i5 >= l99VarArr.length) {
                        r2.addView(linearLayout, o6f.d(-1, 56.0f, 80, 9.0f, 0.0f, 9.0f, 14.0f));
                        r2.G = 9.67f;
                        r2.b();
                        r2.getLayoutParams().height = bm.M(268.0f);
                        r2.requestLayout();
                        return;
                    }
                    Runnable runnable = runnableArr[i5];
                    l99VarArr[i5] = new l99(r2.getContext());
                    r2.F[i5].a(iArr[i5], strArr[i5], false);
                    l99 l99Var = r2.F[i5];
                    l99Var.b = 11.0f;
                    ((TextView) l99Var.d).setTranslationY(bm.M(-1.0f));
                    l99 l99Var2 = r2.F[i5];
                    int[] iArr2 = r2.M;
                    l99Var2.setBackground(p0c.X(fp2.f(0.25f, iArr2[1], iArr2[2]), 285212671, 16, 16));
                    r2.F[i5].setOnClickListener(new xn3(runnable, (byte) 4));
                    cdf.b(r2.F[i5], 0.075f, 1.5f);
                    LinearLayout.LayoutParams p = o6f.p(0, 56, 1.0f, xw7.D1);
                    p.rightMargin = i5 != r2.F.length + (-1) ? bm.M(7.33f) : 0;
                    linearLayout.addView(r2.F[i5], p);
                    i5++;
                }
                break;
            case 3:
                j95 j95Var = (j95) this.c;
                String str6 = (String) this.d;
                byte[] bArr2 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str7 = (String) this.h;
                int i6 = this.b;
                cc5 cc5Var = (cc5) this.n;
                c cVar = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(j95Var, dc5.e(), str6, bArr2, jSONObject2, str7, i6);
                    } catch (Throwable th4) {
                        j95Var.close();
                        throw th4;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject = null;
                }
                try {
                    byte[] f2 = dc5.f(j95Var, str6, bArr2);
                    j95Var.close();
                    bArr = f2;
                } catch (Exception e3) {
                    e = e3;
                    String h = pb5.h("widget sign data", e);
                    j95Var.close();
                    bArr = null;
                    str2 = h;
                    bm.g3(new li7((Object) jSONObject, (Object) str2, (Object) cc5Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                }
                bm.g3(new li7((Object) jSONObject, (Object) str2, (Object) cc5Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                return;
            case 4:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str8 = (String) this.d;
                de deVar2 = (de) this.e;
                boolean[] zArr3 = (boolean[]) this.f;
                String str9 = (String) this.h;
                cqc cqcVar = (cqc) this.n;
                boolean[] zArr4 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr4;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.c0(r1, file2, null);
                            c4 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr4;
                        } else {
                            if (r1 == 0) {
                                File file3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file3.mkdirs();
                                file = new File(file3, bm.q0(0, uf4.F(file2)));
                            } else if (r1 == 1) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, bm.q0(1, uf4.F(file2)));
                            } else {
                                File file5 = new File(r1 == 2 ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Telegram");
                                file5.mkdirs();
                                file = new File(file5, str8);
                                if (file.exists()) {
                                    int lastIndexOf = str8.lastIndexOf(46);
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < 10) {
                                            if (lastIndexOf != -1) {
                                                str = str8.substring(0, lastIndexOf) + "(" + (i7 + 1) + ")" + str8.substring(lastIndexOf);
                                            } else {
                                                str = str8 + "(" + (i7 + 1) + ")";
                                            }
                                            File file6 = new File(file5, str);
                                            if (file6.exists()) {
                                                i7++;
                                                file = file6;
                                            } else {
                                                file = file6;
                                            }
                                        }
                                    }
                                }
                            }
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            long currentTimeMillis = System.currentTimeMillis() - 500;
                            try {
                                try {
                                    fileInputStream = new FileInputStream(file2);
                                } catch (Exception e5) {
                                    e = e5;
                                    zf4.g(e, true);
                                    c2 = c;
                                    c3 = c;
                                    if (zArr3[c3]) {
                                    }
                                    if (c4 != 0) {
                                    }
                                    fromFile = Uri.fromFile(file);
                                    r1 = zArr;
                                    if (c4 != 0) {
                                        bm.g3(new bv6(cqcVar, fromFile, (byte) 1));
                                    }
                                    if (deVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                c = 0;
                                zf4.g(e, true);
                                c2 = c;
                                c3 = c;
                                if (zArr3[c3]) {
                                }
                                if (c4 != 0) {
                                }
                                fromFile = Uri.fromFile(file);
                                r1 = zArr;
                                if (c4 != 0) {
                                }
                                if (deVar2 != null) {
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
                                                    if (bm.K1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                        if (deVar2 != null) {
                                                            bm.g3(new fd(deVar2, (byte) 6));
                                                        }
                                                        if (channel2 != null) {
                                                            try {
                                                                channel2.close();
                                                            } catch (Throwable th5) {
                                                                th2 = th5;
                                                                c5 = 0;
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
                                                    zf4.g(th9, true);
                                                }
                                                long j3 = 0;
                                                while (j3 < size) {
                                                    if (zArr3[z2 ? 1 : 0]) {
                                                        c3 = z2 ? 1 : 0;
                                                        if (channel2 != null) {
                                                            channel2.close();
                                                        }
                                                        channel.close();
                                                        fileInputStream.close();
                                                        c2 = 1;
                                                        if (zArr3[c3]) {
                                                            c4 = c2;
                                                        } else {
                                                            file.delete();
                                                            c4 = c3;
                                                        }
                                                        if (c4 != 0) {
                                                            zArr = zArr4;
                                                        } else if (r1 == 2) {
                                                            zArr = zArr4;
                                                            ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(file.getName(), file.getName(), false, str9, file.getAbsolutePath(), file.length(), true);
                                                        } else {
                                                            zArr = zArr4;
                                                            bm.d(file.getAbsoluteFile());
                                                        }
                                                        fromFile = Uri.fromFile(file);
                                                        r1 = zArr;
                                                    } else {
                                                        long j4 = size - j3;
                                                        r21 = z2 ? 1 : 0;
                                                        long j5 = size;
                                                        try {
                                                            channel2.transferFrom(channel, j3, Math.min(4096L, j4));
                                                            long j6 = j3;
                                                            if (deVar2 == null || currentTimeMillis > System.currentTimeMillis() - 500) {
                                                                j = 4096;
                                                                j2 = j5;
                                                            } else {
                                                                currentTimeMillis = System.currentTimeMillis();
                                                                j = 4096;
                                                                j2 = j5;
                                                                bm.g3(new d33((Object) deVar2, (int) ((j6 / j2) * 100.0f), (byte) 21));
                                                            }
                                                            j3 = j6 + j;
                                                            size = j2;
                                                            z2 = r21;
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
                                                }
                                                c3 = z2 ? 1 : 0;
                                                if (channel2 != null) {
                                                }
                                                channel.close();
                                                fileInputStream.close();
                                                c2 = 1;
                                                if (zArr3[c3]) {
                                                }
                                                if (c4 != 0) {
                                                }
                                                fromFile = Uri.fromFile(file);
                                                r1 = zArr;
                                            } catch (Throwable th13) {
                                                th = th13;
                                                r21 = z2;
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            th2 = th;
                                            c5 = r21;
                                            if (channel == null) {
                                            }
                                        }
                                    } catch (Throwable th15) {
                                        th = th15;
                                        r21 = 0;
                                        th2 = th;
                                        c5 = r21;
                                        if (channel == null) {
                                        }
                                    }
                                } catch (Throwable th16) {
                                    th = th16;
                                    th = th;
                                    c = c5;
                                    fileInputStream.close();
                                    throw th;
                                }
                            } catch (Throwable th17) {
                                th = th17;
                                c5 = 0;
                                th = th;
                                c = c5;
                                fileInputStream.close();
                                throw th;
                            }
                        }
                        if (c4 != 0 && cqcVar != null) {
                            bm.g3(new bv6(cqcVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = zArr4;
                        zf4.g(e, z);
                        if (deVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    r1 = r1;
                    zf4.g(e, z);
                    if (deVar2 != null) {
                    }
                }
                if (deVar2 != null) {
                    bm.g3(new av6(deVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 5:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = (TLRPC.TL_inputStorePaymentPremiumSubscription) this.e;
                jw8 jw8Var = (jw8) this.f;
                syd sydVar = (syd) this.h;
                int i8 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) this.r;
                if (!(tLObject2 instanceof TLRPC.TL_boolTrue)) {
                    dk.c0(i8, tL_error, eVar, tLMethod_payments_canPurchaseStore, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : bm.v0();
                mj0 h2 = mj0.h();
                k5 accountInstance = eVar.getAccountInstance();
                a57 a57Var = new a57((byte) 7, z2);
                a57Var.Y(mj0.l);
                jw8Var.a();
                String str10 = jw8Var.g.a;
                if (TextUtils.isEmpty(str10)) {
                    vi6.i("offerToken can not be empty");
                    return;
                } else {
                    a57Var.c = str10;
                    h2.l(parentActivity, accountInstance, tL_inputStorePaymentPremiumSubscription, Collections.singletonList(a57Var.c()), sydVar, false);
                    return;
                }
            default:
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i9 = this.b;
                k0c k0cVar2 = (k0c) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr2 = (String[]) this.h;
                boolean[] zArr5 = (boolean[]) this.n;
                byte[] bArr3 = (byte[]) this.r;
                Runnable runnable2 = runnableArr2[0];
                if (runnable2 != null) {
                    runnable2.run();
                }
                f fVar = new f((Object) runnableArr2, (Object) textViewArr, i9, (Object) k0cVar2, (byte) 11);
                c F = c.F(i9);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    b95 b95Var = new b95(F, walletTransactionPeer.address, nftitem, strArr2[0], fVar);
                    F.H0(b95Var);
                    n = new mn4(b95Var, (byte) 27);
                } else {
                    n = F.n(walletTransactionPeer.address, wallettransaction.amount, strArr2[0], zArr5[0] ? bArr3 : null, fVar);
                }
                runnableArr2[0] = n;
                return;
        }
    }

    public /* synthetic */ jl0(int i, Object obj, Serializable serializable, Dialog dialog, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = serializable;
        this.e = dialog;
        this.f = obj2;
        this.h = obj3;
        this.n = obj4;
        this.r = obj5;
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

    public /* synthetic */ jl0(ExternalActionActivity externalActionActivity, de deVar, TLObject tLObject, int i, TL_account.authorizationForm authorizationform, TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = deVar;
        this.e = tLObject;
        this.b = i;
        this.f = authorizationform;
        this.h = tLMethod_account_getAuthorizationForm;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ jl0(Runnable[] runnableArr, TextView[] textViewArr, int i, k0c k0cVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 6;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = k0cVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
