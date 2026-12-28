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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ am0(fm0 fm0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, vu5 vu5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = fm0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = vu5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a8 A[Catch: all -> 0x02c2, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x02c2, blocks: (B:129:0x02c1, B:128:0x02be, B:134:0x02a8, B:124:0x02b9), top: B:61:0x01fa, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f4 A[Catch: Exception -> 0x0343, TryCatch #23 {Exception -> 0x0343, blocks: (B:34:0x0113, B:52:0x01e1, B:54:0x01e7, B:55:0x01ea, B:138:0x02f0, B:140:0x02f4, B:144:0x0300, B:172:0x02eb, B:178:0x0175, B:180:0x0188, B:185:0x0196, B:186:0x01d0, B:188:0x01dd, B:191:0x01b9, B:193:0x016f), top: B:33:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0334 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[Catch: all -> 0x02d4, SYNTHETIC, TRY_LEAVE, TryCatch #21 {all -> 0x02d4, blocks: (B:86:0x02d3, B:85:0x02d0, B:135:0x02ab, B:81:0x02cb), top: B:59:0x01f6, inners: #18 }] */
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
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.view.ViewGroup, aw4] */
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
        r45 n;
        String str2 = null;
        boolean z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                fm0 fm0Var = (fm0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                vu5 vu5Var = (vu5) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!fm0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, fm0Var.l, vu5Var);
                            int i2 = vu5Var.b;
                            synchronized (fm0Var.h) {
                                em0 em0Var = new em0(i);
                                em0Var.c = (int) randomAccessFile.length();
                                arrayList.add(em0Var);
                                randomAccessFile.write(vu5Var.a, 0, i2);
                                em0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        tg4.g(th3, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        vu5Var.b();
                        countDownLatch.countDown();
                    }
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.c;
                ze zeVar = (ze) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                x2d x2dVar = (x2d) this.f;
                lkd lkdVar = (lkd) this.h;
                String str3 = (String) this.n;
                String str4 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    zeVar.dismiss();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (tLObject != null) {
                    gj7.w1(i3).q4(x2dVar.users, false);
                    u98 u98Var = new u98(5, lkdVar.bot_id, lkdVar.scope, lkdVar.public_key, str3, str4, (String) null, x2dVar, (p3d) tLObject);
                    u98Var.G1 = true;
                    if (nm.S1()) {
                        externalActionActivity.d.b(-1, u98Var);
                    } else {
                        externalActionActivity.c.b(-1, u98Var);
                    }
                    if (!nm.S1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (nm.S1()) {
                        externalActionActivity.d.e0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i4 = this.b;
                String str5 = (String) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                wv4 wv4Var = (wv4) this.e;
                ?? r2 = (aw4) this.f;
                Activity activity = (Activity) this.h;
                wie wieVar = (wie) this.n;
                j8d j8dVar = (j8d) this.r;
                TL_wallet.nftItem f = f7f.f(i4, str5);
                if (f == null || zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                f7f.d(i4, wv4Var);
                mj4 mj4Var = new mj4(wv4Var, f, (byte) 19);
                uv4 uv4Var = new uv4(activity, i4, wv4Var, str5, wieVar, (byte) 0);
                vv4 vv4Var = new vv4(activity, j8dVar, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(r2.getContext());
                linearLayout.setOrientation(0);
                int[] iArr = {R.drawable.filled_gift_transfer, R.drawable.filled_user_transfer, R.drawable.filled_gift_sell_on};
                String[] strArr = {ki6.M0(2131742341, null), ki6.M0(2131750432, null), ki6.M0(2131742445, null)};
                Runnable[] runnableArr = {mj4Var, uv4Var, vv4Var};
                r2.I = new y69[3];
                int i5 = 0;
                while (true) {
                    y69[] y69VarArr = r2.I;
                    if (i5 >= y69VarArr.length) {
                        r2.addView(linearLayout, nqh.d(-1, 56.0f, 80, 9.0f, 0.0f, 9.0f, 14.0f));
                        r2.J = 9.67f;
                        r2.b();
                        r2.getLayoutParams().height = nm.M(268.0f);
                        r2.requestLayout();
                        return;
                    }
                    Runnable runnable = runnableArr[i5];
                    y69VarArr[i5] = new y69(r2.getContext());
                    r2.I[i5].a(iArr[i5], strArr[i5], false);
                    y69 y69Var = r2.I[i5];
                    y69Var.b = 11.0f;
                    ((TextView) y69Var.d).setTranslationY(nm.M(-1.0f));
                    y69 y69Var2 = r2.I[i5];
                    int[] iArr2 = r2.P;
                    y69Var2.setBackground(aje.X(ro2.f(0.25f, iArr2[1], iArr2[2]), 285212671, 16, 16));
                    r2.I[i5].setOnClickListener(new jo3(runnable, (byte) 4));
                    cxh.b(r2.I[i5], 0.075f, 1.5f);
                    LinearLayout.LayoutParams p = nqh.p(0, 56, 1.0f, yv7.D1);
                    p.rightMargin = i5 != r2.I.length + (-1) ? nm.M(7.33f) : 0;
                    linearLayout.addView(r2.I[i5], p);
                    i5++;
                }
                break;
            case 3:
                oa5 oa5Var = (oa5) this.c;
                String str6 = (String) this.d;
                byte[] bArr2 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str7 = (String) this.h;
                int i6 = this.b;
                fd5 fd5Var = (fd5) this.n;
                c cVar = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(oa5Var, gd5.e(), str6, bArr2, jSONObject2, str7, i6);
                    } catch (Throwable th4) {
                        oa5Var.close();
                        throw th4;
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject = null;
                }
                try {
                    byte[] f2 = gd5.f(oa5Var, str6, bArr2);
                    oa5Var.close();
                    bArr = f2;
                } catch (Exception e3) {
                    e = e3;
                    String h = sc5.h("widget sign data", e);
                    oa5Var.close();
                    bArr = null;
                    str2 = h;
                    nm.h3(new xg7((Object) jSONObject, (Object) str2, (Object) fd5Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                }
                nm.h3(new xg7((Object) jSONObject, (Object) str2, (Object) fd5Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                return;
            case 4:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str8 = (String) this.d;
                ze zeVar2 = (ze) this.e;
                boolean[] zArr3 = (boolean[]) this.f;
                String str9 = (String) this.h;
                d8f d8fVar = (d8f) this.n;
                boolean[] zArr4 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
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
                                    file = new File(file3, nm.q0(0, og4.F(file2)));
                                } else if (r1 == 1) {
                                    File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                    file4.mkdirs();
                                    file = new File(file4, nm.q0(1, og4.F(file2)));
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
                                    } catch (Exception e4) {
                                        e = e4;
                                        c = 0;
                                        tg4.g(e, true);
                                        c2 = c;
                                        c3 = c;
                                        if (zArr3[c3]) {
                                        }
                                        if (c4 != 0) {
                                        }
                                        fromFile = Uri.fromFile(file);
                                        r1 = zArr;
                                        if (c4 != 0) {
                                            nm.h3(new bu6(d8fVar, fromFile, (byte) 1));
                                        }
                                        if (zeVar2 != null) {
                                        }
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    tg4.g(e, true);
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
                                    if (zeVar2 != null) {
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
                                                        if (nm.K1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                            if (zeVar2 != null) {
                                                                nm.h3(new ce(zeVar2, (byte) 6));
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
                                                        tg4.g(th9, true);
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
                                                                nm.d(file.getAbsoluteFile());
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
                                                                if (zeVar2 == null || currentTimeMillis > System.currentTimeMillis() - 500) {
                                                                    j = 4096;
                                                                    j2 = j5;
                                                                } else {
                                                                    currentTimeMillis = System.currentTimeMillis();
                                                                    j = 4096;
                                                                    j2 = j5;
                                                                    nm.h3(new k23((Object) zeVar2, (int) ((j6 / j2) * 100.0f), (byte) 21));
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
                            if (c4 != 0 && d8fVar != null) {
                                nm.h3(new bu6(d8fVar, fromFile, (byte) 1));
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z = true;
                            r1 = zArr4;
                            tg4.g(e, z);
                            if (zeVar2 != null) {
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = r1;
                        tg4.g(e, z);
                        if (zeVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    r1 = zArr4;
                }
                if (zeVar2 != null) {
                    nm.h3(new au6(zeVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 5:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                r8c r8cVar = (r8c) this.e;
                hu8 hu8Var = (hu8) this.f;
                thg thgVar = (thg) this.h;
                int i8 = this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.n;
                r4e r4eVar = (r4e) this.r;
                if (!emb.d(hqb.b, tLObject2)) {
                    qk.c0(i8, tL_error, eVar, r4eVar, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : nm.v0();
                ck0 h2 = ck0.h();
                j5 accountInstance = eVar.getAccountInstance();
                fj2 fj2Var = new fj2((byte) 9, z2);
                fj2Var.m0(ck0.l);
                hu8Var.a();
                String str10 = hu8Var.g.a;
                if (TextUtils.isEmpty(str10)) {
                    ji6.l("offerToken can not be empty");
                    return;
                } else {
                    fj2Var.c = str10;
                    h2.l(parentActivity, accountInstance, r8cVar, Collections.singletonList(fj2Var.r()), thgVar, false);
                    return;
                }
            default:
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i9 = this.b;
                wie wieVar2 = (wie) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr2 = (String[]) this.h;
                boolean[] zArr5 = (boolean[]) this.n;
                byte[] bArr3 = (byte[]) this.r;
                Runnable runnable2 = runnableArr2[0];
                if (runnable2 != null) {
                    runnable2.run();
                }
                e eVar2 = new e((Object) runnableArr2, (Object) textViewArr, i9, (Object) wieVar2, (byte) 11);
                c F = c.F(i9);
                TL_wallet.nftItem nftitem = wallettransaction.nft;
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (nftitem != null) {
                    ga5 ga5Var = new ga5(F, walletTransactionPeer.address, nftitem, strArr2[0], eVar2);
                    F.H0(ga5Var);
                    n = new r45(ga5Var, (byte) 5);
                } else {
                    n = F.n(walletTransactionPeer.address, wallettransaction.amount, strArr2[0], zArr5[0] ? bArr3 : null, eVar2);
                }
                runnableArr2[0] = n;
                return;
        }
    }

    public /* synthetic */ am0(int i, Object obj, Serializable serializable, Dialog dialog, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ am0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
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

    public /* synthetic */ am0(ExternalActionActivity externalActionActivity, ze zeVar, TLObject tLObject, int i, x2d x2dVar, lkd lkdVar, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = zeVar;
        this.e = tLObject;
        this.b = i;
        this.f = x2dVar;
        this.h = lkdVar;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ am0(Runnable[] runnableArr, TextView[] textViewArr, int i, wie wieVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 6;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = wieVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
