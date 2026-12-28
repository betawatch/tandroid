// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class m92 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();

    /* JADX WARN: Removed duplicated region for block: B:82:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(View view, Canvas canvas, int i, xa7 xa7Var, rn rnVar, ImageReceiver imageReceiver, int i2) {
        ArrayList arrayList;
        String str;
        l92 l92Var;
        wfb wfbVar;
        StaticLayout staticLayout;
        xfb xfbVar;
        File file;
        byte b2;
        Uri d2;
        xfb i3;
        if (canvas == null || xa7Var == null || imageReceiver == null) {
            e(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = fna.o();
        int i4 = o == 0 ? 0 : o == 2 ? 2 : 1;
        if (i4 > 0) {
            if (uptimeMillis - e >= 2000) {
                e = uptimeMillis;
                try {
                    PowerManager powerManager = (PowerManager) a.b.getSystemService("power");
                    d = powerManager != null && powerManager.isPowerSaveMode();
                } catch (Throwable unused) {
                    d = false;
                }
            }
            if (!d && ecf.c() && DictationAsr.U(i) && DictationAsr.s() && imageReceiver.Q0 >= nm.M(140.0f) && imageReceiver.R0 >= nm.M(100.0f)) {
                if (rnVar.s()) {
                    TLRPC.Document I0 = xa7Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    String str2 = i + "|" + xa7.E0(xa7Var.k) + "|" + xa7Var.j1() + "|" + j;
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        str = null;
                        if (i5 >= arrayList.size()) {
                            l92Var = null;
                            break;
                        }
                        l92Var = (l92) arrayList.get(i5);
                        int i6 = i5;
                        if (l92Var.a == view) {
                            break;
                        } else {
                            i5 = i6 + 1;
                        }
                    }
                    if (l92Var != null && !str2.equals(l92Var.b)) {
                        e(view);
                        l92Var = null;
                    }
                    if (l92Var == null) {
                        if (!rnVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        k92 k92Var = (k92) weakHashMap.get(view);
                        if (k92Var != null && str2.equals(k92Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - k92Var.c <= 350) {
                                k92Var.c = uptimeMillis;
                                if (uptimeMillis - k92Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    l92 l92Var2 = (l92) arrayList.get(size);
                                    if (!l92Var2.a.isAttachedToWindow() || uptimeMillis - l92Var2.h > 1500) {
                                        ((l92) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = rnVar.K;
                                    b2 = 7;
                                } catch (Throwable unused2) {
                                }
                                if (b(file)) {
                                    long[] jArr = zfb.L;
                                    i3 = new ck9(file.getAbsolutePath(), file, false, b2);
                                } else {
                                    og4.I(i);
                                    boolean z = false;
                                    File P = og4.P(xa7Var.k, false, true);
                                    if (b(P)) {
                                        long[] jArr2 = zfb.L;
                                        i3 = new ck9(P.getAbsolutePath(), P, z, b2);
                                    } else {
                                        if (I0 != null && xa7Var.B() && (d2 = bi4.d(i, xa7Var, I0)) != null) {
                                            i3 = zfb.i(d2);
                                        }
                                        xfbVar = null;
                                        if (xfbVar != null) {
                                            return;
                                        }
                                        b.remove(view);
                                        long max = Math.max(0, rnVar.o());
                                        l92Var = new l92(view, str2);
                                        l92Var.g = max;
                                        StringBuilder p = vs8.p("Dictation: captions: autoplay bind ", str2, " (");
                                        p.append(xfbVar.d() ? "tg" : "file");
                                        p.append("), active=");
                                        ArrayList arrayList2 = a;
                                        p.append(arrayList2.size() + 1);
                                        tg4.b(p.toString());
                                        zfb zfbVar = new zfb(xfbVar, new ld1((Object) l92Var, (byte) 22), ecf.b(xa7Var, j2), new j92(i, xa7Var, j2, (byte) 0), new up1(l92Var, r1, view, (byte) 13));
                                        l92Var.c = zfbVar;
                                        zfb[] zfbVarArr = {zfbVar};
                                        zfbVar.d = 0;
                                        zfbVar.g = DictationAsr.y(i, xa7.E0(xa7Var.k), xa7Var);
                                        dcf dcfVar = !ecf.d(xa7Var, j2) ? null : new dcf(xl7.b0(i), xa7.E0(xa7Var.k), xa7Var.j1(), j2);
                                        if (dcfVar != null) {
                                            l92Var.c.s(dcfVar);
                                        }
                                        arrayList2.add(l92Var);
                                    }
                                }
                                xfbVar = i3;
                                if (xfbVar != null) {
                                }
                            }
                        }
                        k92 k92Var2 = new k92();
                        k92Var2.a = str2;
                        k92Var2.b = uptimeMillis;
                        k92Var2.c = uptimeMillis;
                        weakHashMap.put(view, k92Var2);
                        return;
                    }
                    l92Var.h = uptimeMillis;
                    l92Var.g = Math.max(0, rnVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(nm.M(12.5f));
                        f.setTypeface(nm.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(nm.M(60.0f), imageReceiver.Q0 - nm.M(32.0f));
                    if (l92Var.c != null) {
                        if (Math.abs(max2 - l92Var.i) > nm.M(4.0f)) {
                            l92Var.i = max2;
                            l92Var.c.r(new td1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (l92Var.e) {
                            l92Var.c.m(l92Var.g);
                        }
                    }
                    ArrayList arrayList3 = l92Var.d;
                    if (arrayList3 != null) {
                        long j3 = l92Var.g;
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            wfbVar = (wfb) arrayList3.get(i7);
                            if (j3 >= wfbVar.a && j3 < wfbVar.b) {
                                break;
                            }
                        }
                    }
                    wfbVar = null;
                    if (wfbVar != null && !TextUtils.isEmpty(wfbVar.c)) {
                        str = wfbVar.c.toString().trim();
                    }
                    String str3 = str;
                    boolean isEmpty = TextUtils.isEmpty(str3);
                    if (!isEmpty && !l92Var.f) {
                        l92Var.f = true;
                        String a2 = ecf.a(i, xa7Var);
                        if (a2 != null) {
                            LinkedHashSet linkedHashSet = ecf.l;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(a2);
                                linkedHashSet.add(a2);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = ecf.l;
                                    if (linkedHashSet2.size() <= 16) {
                                        break;
                                    }
                                    Iterator it = linkedHashSet2.iterator();
                                    it.next();
                                    it.remove();
                                }
                            }
                        }
                    }
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - l92Var.n));
                    l92Var.n = uptimeMillis;
                    float f2 = l92Var.m;
                    if (isEmpty) {
                        l92Var.m = mq1.v(min, 180.0f, f2, 0.0f);
                    } else {
                        l92Var.m = ss6.B(min, 120.0f, f2, 1.0f);
                        if (!TextUtils.equals(str3, l92Var.j) || Math.abs(max2 - l92Var.k) > nm.M(2.0f)) {
                            l92Var.j = str3;
                            l92Var.k = max2;
                            l92Var.l = StaticLayout.Builder.obtain(str3, 0, str3.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (l92Var.m <= 0.01f || (staticLayout = l92Var.l) == null) {
                        return;
                    }
                    int min2 = Math.min(staticLayout.getLineCount(), 3);
                    float f3 = 0.0f;
                    for (int i8 = 0; i8 < min2; i8++) {
                        f3 = Math.max(f3, staticLayout.getLineWidth(i8));
                    }
                    int lineBottom = staticLayout.getLineBottom(min2 - 1);
                    float M = nm.M(8.0f);
                    float M2 = nm.M(4.0f);
                    float min3 = Math.min(imageReceiver.Q0 - nm.M(16.0f), (M * 2.0f) + f3);
                    float f4 = (2.0f * M2) + lineBottom;
                    float f5 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M3 = (imageReceiver.P0 + imageReceiver.R0) - nm.M(i2);
                    float f6 = M3 - f4;
                    if (f6 >= imageReceiver.P0 + nm.M(4.0f)) {
                        RectF rectF = h;
                        float f7 = min3 * 0.5f;
                        rectF.set(f5 - f7, f6, f7 + f5, M3);
                        int save = canvas.save();
                        float f8 = imageReceiver.O0;
                        float f9 = imageReceiver.P0;
                        canvas.clipRect(f8, f9, imageReceiver.Q0 + f8, imageReceiver.R0 + f9);
                        int alpha = g.getAlpha();
                        int alpha2 = f.getAlpha();
                        g.setAlpha(Utilities.j((int) (l92Var.m * 136.0f), yv7.d4, 0));
                        f.setAlpha(Utilities.j((int) (l92Var.m * 255.0f), yv7.d4, 0));
                        canvas.drawRoundRect(rectF, nm.M(7.0f), nm.M(7.0f), g);
                        canvas.translate(f5 - (staticLayout.getWidth() * 0.5f), f6 + M2);
                        staticLayout.draw(canvas);
                        g.setAlpha(alpha);
                        f.setAlpha(alpha2);
                        canvas.restoreToCount(save);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e(view);
    }

    public static boolean b(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            String name = file.getName();
            if (!name.endsWith(".temp") && !name.endsWith(".preload")) {
                return true;
            }
        }
        return false;
    }

    public static void c(boolean z) {
        int i = c;
        if (z) {
            c = i + 1;
        } else {
            c = Math.max(0, i - 1);
        }
    }

    public static void d() {
        b.clear();
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l92 l92Var = (l92) arrayList.remove(size);
            l92Var.a();
            View view = l92Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((l92) arrayList.get(size)).a == view) {
                ((l92) arrayList.remove(size)).a();
            }
        }
    }
}
