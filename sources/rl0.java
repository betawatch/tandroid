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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ rl0(wl0 wl0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, qp5 qp5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = wl0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = qp5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[Catch: all -> 0x02af, SYNTHETIC, TRY_LEAVE, TryCatch #12 {all -> 0x02af, blocks: (B:106:0x02ae, B:105:0x02ab, B:111:0x0293, B:101:0x02a6), top: B:64:0x0205, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0293 A[Catch: all -> 0x02af, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x02af, blocks: (B:106:0x02ae, B:105:0x02ab, B:111:0x0293, B:101:0x02a6), top: B:64:0x0205, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e7 A[Catch: Exception -> 0x0336, TryCatch #9 {Exception -> 0x0336, blocks: (B:34:0x0113, B:52:0x01e1, B:54:0x01e7, B:55:0x01ea, B:115:0x02e3, B:117:0x02e7, B:121:0x02f3, B:163:0x02de, B:169:0x0175, B:171:0x0188, B:176:0x0196, B:177:0x01d0, B:179:0x01dd, B:182:0x01b9, B:184:0x016f), top: B:33:0x0113 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0327 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [boolean[]] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.View, android.view.ViewGroup, sr4] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r34v13 */
    /* JADX WARN: Type inference failed for: r34v15 */
    /* JADX WARN: Type inference failed for: r34v4, types: [java.io.File] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        JSONObject jSONObject;
        byte[] bArr;
        boolean z;
        ?? file;
        String str;
        ?? r21;
        char c;
        ?? r34;
        char c2;
        char c3;
        boolean[] zArr;
        Uri fromFile;
        FileInputStream fileInputStream;
        Throwable th;
        FileChannel channel;
        long j;
        Runnable n;
        byte b = 8;
        String str2 = null;
        byte b2 = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                wl0 wl0Var = (wl0) this.c;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.d;
                Bitmap bitmap = (Bitmap) this.e;
                qp5 qp5Var = (qp5) this.f;
                int i = this.b;
                RandomAccessFile randomAccessFile = (RandomAccessFile) this.h;
                ArrayList arrayList = (ArrayList) this.n;
                CountDownLatch countDownLatch = (CountDownLatch) this.r;
                try {
                    if (!wl0Var.o.get() && !atomicBoolean.get()) {
                        if (bitmap.isRecycled()) {
                            atomicBoolean.set(true);
                        } else {
                            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.WEBP;
                            if (Build.VERSION.SDK_INT <= 28) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            }
                            bitmap.compress(compressFormat, wl0Var.l, qp5Var);
                            int i2 = qp5Var.b;
                            synchronized (wl0Var.h) {
                                vl0 vl0Var = new vl0(i);
                                vl0Var.c = (int) randomAccessFile.length();
                                arrayList.add(vl0Var);
                                randomAccessFile.write(qp5Var.a, 0, i2);
                                vl0Var.b = i2;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        xc4.g(th2, true);
                        atomicBoolean.set(true);
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused) {
                        }
                    } finally {
                        qp5Var.b();
                        countDownLatch.countDown();
                    }
                }
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.c;
                bf bfVar = (bf) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i3 = this.b;
                wdd wddVar = (wdd) this.f;
                nwd nwdVar = (nwd) this.h;
                String str3 = (String) this.n;
                String str4 = (String) this.r;
                ArrayList arrayList2 = ExternalActionActivity.y;
                try {
                    bfVar.dismiss();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                if (tLObject != null) {
                    rd7.w1(i3).o4(wddVar.users, false);
                    i48 i48Var = new i48(5, nwdVar.bot_id, nwdVar.scope, nwdVar.public_key, str3, str4, (String) null, wddVar, (oed) tLObject);
                    i48Var.G1 = true;
                    if (pm.S1()) {
                        externalActionActivity.d.b(-1, i48Var);
                    } else {
                        externalActionActivity.c.b(-1, i48Var);
                    }
                    if (!pm.S1()) {
                        externalActionActivity.e.setVisibility(8);
                    }
                    externalActionActivity.c.e0();
                    if (pm.S1()) {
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
                pr4 pr4Var = (pr4) this.e;
                ?? r2 = (sr4) this.f;
                Activity activity = (Activity) this.h;
                ave aveVar = (ave) this.n;
                kjd kjdVar = (kjd) this.r;
                bvd f = ajf.f(i4, str5);
                if (f == null || zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                ajf.d(i4, pr4Var);
                of4 of4Var = new of4(pr4Var, f, (byte) 19);
                nr4 nr4Var = new nr4(activity, i4, pr4Var, str5, aveVar, (byte) 0);
                or4 or4Var = new or4(activity, kjdVar, (byte) 0);
                LinearLayout linearLayout = new LinearLayout(r2.getContext());
                linearLayout.setOrientation(0);
                int[] iArr = {R.drawable.filled_gift_transfer, R.drawable.filled_user_transfer, R.drawable.filled_gift_sell_on};
                String[] strArr = {md6.M0(2131742242, null), md6.M0(2131750432, null), md6.M0(2131742346, null)};
                Runnable[] runnableArr = {of4Var, nr4Var, or4Var};
                r2.I = new zz8[3];
                int i5 = 0;
                while (true) {
                    zz8[] zz8VarArr = r2.I;
                    if (i5 >= zz8VarArr.length) {
                        r2.addView(linearLayout, f2i.d(-1, 56.0f, 80, 9.0f, 0.0f, 9.0f, 14.0f));
                        r2.J = 9.67f;
                        r2.b();
                        r2.getLayoutParams().height = pm.M(268.0f);
                        r2.requestLayout();
                        return;
                    }
                    Runnable runnable = runnableArr[i5];
                    zz8VarArr[i5] = new zz8(r2.getContext());
                    r2.I[i5].a(iArr[i5], strArr[i5], false);
                    zz8 zz8Var = r2.I[i5];
                    zz8Var.b = 11.0f;
                    ((TextView) zz8Var.d).setTranslationY(pm.M(-1.0f));
                    zz8 zz8Var2 = r2.I[i5];
                    int[] iArr2 = r2.P;
                    zz8Var2.setBackground(eve.X(im2.f(0.25f, iArr2[1], iArr2[2]), 285212671, 16, 16));
                    r2.I[i5].setOnClickListener(new ll3(runnable, (byte) 4));
                    bai.b(r2.I[i5], 0.075f, 1.5f);
                    LinearLayout.LayoutParams p = f2i.p(0, 56, 1.0f, jq7.D1);
                    p.rightMargin = i5 != r2.I.length + (-1) ? pm.M(7.33f) : 0;
                    linearLayout.addView(r2.I[i5], p);
                    i5++;
                }
                break;
            case 3:
                z55 z55Var = (z55) this.c;
                String str6 = (String) this.d;
                byte[] bArr2 = (byte[]) this.e;
                JSONObject jSONObject2 = (JSONObject) this.f;
                String str7 = (String) this.h;
                int i6 = this.b;
                r85 r85Var = (r85) this.n;
                c cVar = (c) this.r;
                try {
                    try {
                        jSONObject = WalletEngine2.signData(z55Var, s85.e(), str6, bArr2, jSONObject2, str7, i6);
                    } catch (Exception e2) {
                        e = e2;
                        jSONObject = null;
                    }
                    try {
                        byte[] f2 = s85.f(z55Var, str6, bArr2);
                        z55Var.close();
                        bArr = f2;
                    } catch (Exception e3) {
                        e = e3;
                        String h = e85.h("widget sign data", e);
                        z55Var.close();
                        bArr = null;
                        str2 = h;
                        pm.h3(new lb7((Object) jSONObject, (Object) str2, (Object) r85Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                        return;
                    }
                    pm.h3(new lb7((Object) jSONObject, (Object) str2, (Object) r85Var, (Object) cVar, (Object) str6, (Object) bArr2, (Object) bArr, (byte) 11));
                    return;
                } catch (Throwable th3) {
                    z55Var.close();
                    throw th3;
                }
            case 4:
                ?? r1 = this.b;
                File file2 = (File) this.c;
                String str8 = (String) this.d;
                bf bfVar2 = (bf) this.e;
                boolean[] zArr3 = (boolean[]) this.f;
                String str9 = (String) this.h;
                xjf xjfVar = (xjf) this.n;
                boolean[] zArr4 = (boolean[]) this.r;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                } catch (Exception e4) {
                    e = e4;
                    r1 = zArr4;
                }
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            fromFile = MediaController.c0(r1, file2, null);
                            c3 = fromFile != null ? (char) 1 : (char) 0;
                            r1 = zArr4;
                        } else {
                            if (r1 == 0) {
                                File file3 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                                file3.mkdirs();
                                file = new File(file3, pm.q0(0, sc4.F(file2)));
                            } else if (r1 == 1) {
                                File file4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES), "Telegram");
                                file4.mkdirs();
                                file = new File(file4, pm.q0(1, sc4.F(file2)));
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
                                    try {
                                        try {
                                            channel = fileInputStream.getChannel();
                                        } catch (Throwable th4) {
                                            th = th4;
                                            th = th;
                                            try {
                                                fileInputStream.close();
                                                throw th;
                                            } catch (Throwable th5) {
                                                th.addSuppressed(th5);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        this = file;
                                        r21 = 0;
                                        th = th;
                                        fileInputStream.close();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    this = file;
                                    r21 = 0;
                                    xc4.g(e, true);
                                    c = r21;
                                    c2 = r21;
                                    r34 = this;
                                    if (zArr3[c2]) {
                                    }
                                    if (c3 != 0) {
                                    }
                                    fromFile = Uri.fromFile(r34);
                                    r1 = zArr;
                                    if (c3 != 0) {
                                        pm.h3(new ep6(xjfVar, fromFile, (byte) 1));
                                    }
                                    if (bfVar2 != null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                xc4.g(e, true);
                                c = r21;
                                c2 = r21;
                                r34 = this;
                                if (zArr3[c2]) {
                                }
                                if (c3 != 0) {
                                }
                                fromFile = Uri.fromFile(r34);
                                r1 = zArr;
                                if (c3 != 0) {
                                }
                                if (bfVar2 != null) {
                                }
                            }
                            try {
                                FileChannel channel2 = new FileOutputStream((File) file).getChannel();
                                try {
                                    try {
                                        long size = channel.size();
                                        try {
                                            if (pm.K1(null, ((Integer) FileDescriptor.class.getDeclaredMethod("getInt$", null).invoke(fileInputStream.getFD(), null)).intValue())) {
                                                if (bfVar2 != null) {
                                                    pm.h3(new ee(bfVar2, (byte) 6));
                                                }
                                                if (channel2 != null) {
                                                    channel2.close();
                                                }
                                                channel.close();
                                                fileInputStream.close();
                                                return;
                                            }
                                        } catch (Throwable th7) {
                                            xc4.g(th7, true);
                                        }
                                        long j2 = 0;
                                        while (j2 < size) {
                                            if (zArr3[z2 ? 1 : 0]) {
                                                r34 = file;
                                                c2 = z2 ? 1 : 0;
                                                if (channel2 != null) {
                                                    channel2.close();
                                                }
                                                channel.close();
                                                fileInputStream.close();
                                                c = 1;
                                                if (zArr3[c2]) {
                                                    c3 = c;
                                                } else {
                                                    r34.delete();
                                                    c3 = c2;
                                                }
                                                if (c3 != 0) {
                                                    zArr = zArr4;
                                                } else if (r1 == 2) {
                                                    zArr = zArr4;
                                                    ((DownloadManager) a.b.getSystemService("download")).addCompletedDownload(r34.getName(), r34.getName(), false, str9, r34.getAbsolutePath(), r34.length(), true);
                                                } else {
                                                    zArr = zArr4;
                                                    pm.d(r34.getAbsoluteFile());
                                                }
                                                fromFile = Uri.fromFile(r34);
                                                r1 = zArr;
                                            } else {
                                                r21 = z2 ? 1 : 0;
                                                this = file;
                                                try {
                                                    channel2.transferFrom(channel, j2, Math.min(4096L, size - j2));
                                                    long j3 = j2;
                                                    if (bfVar2 == null || currentTimeMillis > System.currentTimeMillis() - 500) {
                                                        j = 4096;
                                                    } else {
                                                        currentTimeMillis = System.currentTimeMillis();
                                                        j = 4096;
                                                        pm.h3(new wz2((Object) bfVar2, (int) ((j3 / size) * 100.0f), (byte) 21));
                                                    }
                                                    j2 = j3 + j;
                                                    file = this;
                                                    z2 = r21;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    Throwable th9 = th;
                                                    if (channel2 != null) {
                                                        throw th9;
                                                    }
                                                    try {
                                                        channel2.close();
                                                        throw th9;
                                                    } catch (Throwable th10) {
                                                        th9.addSuppressed(th10);
                                                        throw th9;
                                                    }
                                                }
                                            }
                                        }
                                        r34 = file;
                                        c2 = z2 ? 1 : 0;
                                        if (channel2 != null) {
                                        }
                                        channel.close();
                                        fileInputStream.close();
                                        c = 1;
                                        if (zArr3[c2]) {
                                        }
                                        if (c3 != 0) {
                                        }
                                        fromFile = Uri.fromFile(r34);
                                        r1 = zArr;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        Throwable th12 = th;
                                        if (channel == null) {
                                            throw th12;
                                        }
                                        try {
                                            channel.close();
                                            throw th12;
                                        } catch (Throwable th13) {
                                            th12.addSuppressed(th13);
                                            throw th12;
                                        }
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    this = file;
                                    r21 = z2;
                                    Throwable th92 = th;
                                    if (channel2 != null) {
                                    }
                                }
                            } catch (Throwable th15) {
                                th = th15;
                                this = file;
                                r21 = 0;
                            }
                        }
                        if (c3 != 0 && xjfVar != null) {
                            pm.h3(new ep6(xjfVar, fromFile, (byte) 1));
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                        r1 = zArr4;
                        xc4.g(e, z);
                        if (bfVar2 != null) {
                        }
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    r1 = r1;
                    xc4.g(e, z);
                    if (bfVar2 != null) {
                    }
                }
                if (bfVar2 != null) {
                    pm.h3(new dp6(bfVar2, (boolean[]) r1, (byte) 3));
                    return;
                }
                return;
            case 5:
                TLObject tLObject2 = (TLObject) this.c;
                e eVar = (e) this.d;
                w5c w5cVar = (w5c) this.e;
                ao8 ao8Var = (ao8) this.f;
                vsg vsgVar = (vsg) this.h;
                int i8 = this.b;
                bvb bvbVar = (bvb) this.n;
                xge xgeVar = (xge) this.r;
                if (!dja.b(xfb.b, tLObject2)) {
                    sk.c0(i8, bvbVar, eVar, xgeVar, new Object[0]);
                    return;
                }
                Activity parentActivity = eVar != null ? eVar.getParentActivity() : pm.v0();
                vj0 h2 = vj0.h();
                l5 accountInstance = eVar.getAccountInstance();
                yg2 yg2Var = new yg2(b, z2);
                yg2Var.f0(vj0.l);
                ao8Var.a();
                String str10 = ao8Var.g.a;
                if (TextUtils.isEmpty(str10)) {
                    ld6.l("offerToken can not be empty");
                    return;
                } else {
                    yg2Var.c = str10;
                    h2.l(parentActivity, accountInstance, w5cVar, Collections.singletonList(yg2Var.e()), vsgVar, false);
                    return;
                }
            default:
                Runnable[] runnableArr2 = (Runnable[]) this.c;
                TextView[] textViewArr = (TextView[]) this.d;
                int i9 = this.b;
                ave aveVar2 = (ave) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                String[] strArr2 = (String[]) this.h;
                boolean[] zArr5 = (boolean[]) this.n;
                byte[] bArr3 = (byte[]) this.r;
                Runnable runnable2 = runnableArr2[0];
                if (runnable2 != null) {
                    runnable2.run();
                }
                e eVar2 = new e((Object) runnableArr2, (Object) textViewArr, i9, (Object) aveVar2, (byte) 11);
                c F = c.F(i9);
                bvd bvdVar = wallettransaction.nft;
                hcd hcdVar = wallettransaction.peer;
                if (bvdVar != null) {
                    r55 r55Var = new r55(F, hcdVar.address, bvdVar, strArr2[0], eVar2);
                    F.H0(r55Var);
                    n = new c55(r55Var, b2);
                } else {
                    n = F.n(hcdVar.address, wallettransaction.amount, strArr2[0], zArr5[0] ? bArr3 : null, eVar2);
                }
                runnableArr2[0] = n;
                return;
        }
    }

    public /* synthetic */ rl0(int i, Object obj, Serializable serializable, Dialog dialog, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public /* synthetic */ rl0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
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

    public /* synthetic */ rl0(ExternalActionActivity externalActionActivity, bf bfVar, TLObject tLObject, int i, wdd wddVar, nwd nwdVar, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = bfVar;
        this.e = tLObject;
        this.b = i;
        this.f = wddVar;
        this.h = nwdVar;
        this.n = str;
        this.r = str2;
    }

    public /* synthetic */ rl0(Runnable[] runnableArr, TextView[] textViewArr, int i, ave aveVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 6;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = aveVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
