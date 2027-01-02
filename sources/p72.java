// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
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
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class p72 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();
    private static final Path i = new Path();

    public static int a(StaticLayout staticLayout) {
        return staticLayout.getLineBottom(Math.min(staticLayout.getLineCount(), 3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(View view, Canvas canvas, int i2, n57 n57Var, tn tnVar, ImageReceiver imageReceiver, int i3) {
        ArrayList arrayList;
        o72 o72Var;
        f5b f5bVar;
        float f2;
        StaticLayout staticLayout;
        g5b g5bVar;
        File file;
        byte b2;
        Uri e2;
        g5b lq8Var;
        if (canvas == null || n57Var == null || imageReceiver == null) {
            g(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = yda.o();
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
            if (!d && cof.f() && DictationAsr.T(i2) && DictationAsr.s() && imageReceiver.Q0 >= pm.M(140.0f) && imageReceiver.R0 >= pm.M(100.0f)) {
                if (tnVar.s()) {
                    dsb I0 = n57Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    String str = i2 + "|" + n57.E0(n57Var.k) + "|" + n57Var.j1() + "|" + j;
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        if (i5 >= arrayList.size()) {
                            o72Var = null;
                            break;
                        }
                        o72Var = (o72) arrayList.get(i5);
                        if (o72Var.a == view) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (o72Var != null && !str.equals(o72Var.b)) {
                        g(view);
                        o72Var = null;
                    }
                    if (o72Var == null) {
                        if (!tnVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        n72 n72Var = (n72) weakHashMap.get(view);
                        if (n72Var != null && str.equals(n72Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - n72Var.c <= 350) {
                                n72Var.c = uptimeMillis;
                                if (uptimeMillis - n72Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    o72 o72Var2 = (o72) arrayList.get(size);
                                    if (!o72Var2.a.isAttachedToWindow() || uptimeMillis - o72Var2.h > 1500) {
                                        ((o72) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = tnVar.K;
                                    b2 = 13;
                                } catch (Throwable unused2) {
                                }
                                if (d(file)) {
                                    long[] jArr = j5b.S;
                                    lq8Var = new lq8(file.getAbsolutePath(), file, b2);
                                } else {
                                    sc4.I(i2);
                                    File P = sc4.P(n57Var.k, false, true);
                                    if (d(P)) {
                                        long[] jArr2 = j5b.S;
                                        lq8Var = new lq8(P.getAbsolutePath(), P, b2);
                                    } else {
                                        if (I0 != null && n57Var.B() && (e2 = fe4.e(i2, I0, n57Var)) != null) {
                                            g5bVar = j5b.k(e2);
                                            if (g5bVar == null) {
                                                return;
                                            }
                                            b.remove(view);
                                            long max = Math.max(0, tnVar.o());
                                            o72Var = new o72(view, str);
                                            o72Var.g = max;
                                            StringBuilder p = qm8.p("Dictation: captions: autoplay bind ", str, " (");
                                            p.append(g5bVar.r() ? "tg" : "file");
                                            p.append("), active=");
                                            ArrayList arrayList2 = a;
                                            p.append(arrayList2.size() + 1);
                                            xc4.b(p.toString());
                                            j5b j5bVar = new j5b(g5bVar, new rc1((Object) o72Var, (byte) 22), cof.e(n57Var, j2), new m72(i2, n57Var, j2, (byte) 0), new jo1((Object) o72Var, (Object) new j5b[]{j5bVar}, (Object) view, (byte) 14));
                                            o72Var.c = j5bVar;
                                            j5bVar.d = 0;
                                            j5bVar.g = DictationAsr.y(i2, n57.E0(n57Var.k), n57Var);
                                            bof bofVar = !cof.g(n57Var, j2) ? null : new bof(hg7.c0(i2), n57.E0(n57Var.k), n57Var.j1(), j2);
                                            if (bofVar != null) {
                                                o72Var.c.w(bofVar);
                                            }
                                            arrayList2.add(o72Var);
                                        }
                                        g5bVar = null;
                                        if (g5bVar == null) {
                                        }
                                    }
                                }
                                g5bVar = lq8Var;
                                if (g5bVar == null) {
                                }
                            }
                        }
                        n72 n72Var2 = new n72();
                        n72Var2.a = str;
                        n72Var2.b = uptimeMillis;
                        n72Var2.c = uptimeMillis;
                        weakHashMap.put(view, n72Var2);
                        return;
                    }
                    o72Var.h = uptimeMillis;
                    o72Var.g = Math.max(0, tnVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(pm.M(12.5f));
                        f.setTypeface(pm.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(pm.M(60.0f), imageReceiver.Q0 - pm.M(32.0f));
                    if (o72Var.c != null) {
                        if (Math.abs(max2 - o72Var.i) > pm.M(4.0f)) {
                            o72Var.i = max2;
                            o72Var.c.v(new zc1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (o72Var.e) {
                            o72Var.c.o(o72Var.g);
                        }
                    }
                    ArrayList arrayList3 = o72Var.d;
                    if (arrayList3 != null) {
                        long j3 = o72Var.g;
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            f5bVar = (f5b) arrayList3.get(i6);
                            if (j3 >= f5bVar.a && j3 < f5bVar.b) {
                                break;
                            }
                        }
                    }
                    f5bVar = null;
                    String trim = (f5bVar == null || TextUtils.isEmpty(f5bVar.c)) ? null : f5bVar.c.toString().trim();
                    long j4 = o72Var.g;
                    if (TextUtils.isEmpty(trim)) {
                        String str2 = o72Var.j;
                        if (str2 != null && o72Var.m > 0.01f && j4 >= o72Var.q && j4 - o72Var.r < 3000) {
                            trim = str2;
                        }
                    } else {
                        o72Var.q = f5bVar.a;
                        o72Var.r = f5bVar.b;
                    }
                    boolean isEmpty = TextUtils.isEmpty(trim);
                    boolean z = o72Var.s;
                    o72Var.s = !isEmpty;
                    if (!isEmpty && !o72Var.f) {
                        o72Var.f = true;
                        String b3 = cof.b(i2, n57Var);
                        if (b3 != null) {
                            LinkedHashSet linkedHashSet = cof.o;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(b3);
                                linkedHashSet.add(b3);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = cof.o;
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
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - o72Var.n));
                    o72Var.n = uptimeMillis;
                    float f3 = o72Var.m;
                    float f4 = 0.0f;
                    if (isEmpty) {
                        o72Var.m = op1.v(min, 180.0f, f3, 0.0f);
                    } else {
                        o72Var.m = s98.d(min, 120.0f, f3, 1.0f);
                        if (!TextUtils.equals(trim, o72Var.j) || Math.abs(max2 - o72Var.k) > pm.M(2.0f)) {
                            if (!TextUtils.equals(trim, o72Var.j) && (staticLayout = o72Var.l) != null && z) {
                                o72Var.o = staticLayout;
                                o72Var.p = uptimeMillis;
                            }
                            o72Var.j = trim;
                            o72Var.k = max2;
                            o72Var.l = StaticLayout.Builder.obtain(trim, 0, trim.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (o72Var.m <= 0.01f || o72Var.l == null) {
                        o72Var.o = null;
                        return;
                    }
                    if (o72Var.o != null) {
                        f2 = Utilities.i((uptimeMillis - o72Var.p) / 380.0f, 1.0f, 0.0f);
                        if (f2 >= 1.0f) {
                            o72Var.o = null;
                        }
                    } else {
                        f2 = 1.0f;
                    }
                    float interpolation = q33.h.getInterpolation(f2);
                    StaticLayout staticLayout2 = o72Var.l;
                    StaticLayout staticLayout3 = o72Var.o;
                    float M = pm.M(8.0f);
                    float M2 = pm.M(4.0f);
                    float M3 = imageReceiver.Q0 - pm.M(16.0f);
                    int min2 = Math.min(staticLayout2.getLineCount(), 3);
                    float f5 = 0.0f;
                    for (int i7 = 0; i7 < min2; i7++) {
                        f5 = Math.max(f5, staticLayout2.getLineWidth(i7));
                    }
                    float f6 = M * 2.0f;
                    float min3 = Math.min(M3, f5 + f6);
                    float f7 = 2.0f * M2;
                    float a2 = a(staticLayout2) + f7;
                    if (staticLayout3 != null) {
                        int min4 = Math.min(staticLayout3.getLineCount(), 3);
                        for (int i8 = 0; i8 < min4; i8++) {
                            f4 = Math.max(f4, staticLayout3.getLineWidth(i8));
                        }
                        min3 = pm.V1(Math.min(M3, f4 + f6), min3, interpolation);
                        a2 = pm.V1(a(staticLayout3) + f7, a2, interpolation);
                    }
                    float f8 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M4 = (imageReceiver.P0 + imageReceiver.R0) - pm.M(i3);
                    float f9 = M4 - a2;
                    if (f9 < imageReceiver.P0 + pm.M(4.0f)) {
                        return;
                    }
                    RectF rectF = h;
                    float f10 = min3 * 0.5f;
                    rectF.set(f8 - f10, f9, f10 + f8, M4);
                    int save = canvas.save();
                    float f11 = imageReceiver.O0;
                    float f12 = imageReceiver.P0;
                    canvas.clipRect(f11, f12, imageReceiver.Q0 + f11, imageReceiver.R0 + f12);
                    int alpha = g.getAlpha();
                    int alpha2 = f.getAlpha();
                    g.setAlpha(Utilities.j((int) (o72Var.m * 136.0f), jq7.d4, 0));
                    canvas.drawRoundRect(rectF, pm.M(7.0f), pm.M(7.0f), g);
                    Path path = i;
                    path.rewind();
                    path.addRoundRect(rectF, pm.M(7.0f), pm.M(7.0f), Path.Direction.CW);
                    canvas.clipPath(path);
                    float f13 = M4 - M2;
                    float a3 = f13 - a(staticLayout2);
                    if (staticLayout3 != null) {
                        float a4 = a(staticLayout3);
                        float f14 = 1.0f - interpolation;
                        c(canvas, staticLayout3, f8, (f13 - a4) - ((a4 + f7) * interpolation), o72Var.m * f14);
                        c(canvas, staticLayout2, f8, dja.v(a(staticLayout2), f7, f14, a3), o72Var.m * interpolation);
                        o72Var.a.invalidate();
                    } else {
                        c(canvas, staticLayout2, f8, a3, o72Var.m);
                    }
                    g.setAlpha(alpha);
                    f.setAlpha(alpha2);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            }
        }
        g(view);
    }

    public static void c(Canvas canvas, StaticLayout staticLayout, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        f.setAlpha(Utilities.j((int) (f4 * 255.0f), jq7.d4, 0));
        canvas.save();
        canvas.translate(f2 - (staticLayout.getWidth() * 0.5f), f3);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static boolean d(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            String name = file.getName();
            if (!name.endsWith(".temp") && !name.endsWith(".preload")) {
                return true;
            }
        }
        return false;
    }

    public static void e(boolean z) {
        int i2 = c;
        if (z) {
            c = i2 + 1;
        } else {
            c = Math.max(0, i2 - 1);
        }
    }

    public static void f() {
        b.clear();
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o72 o72Var = (o72) arrayList.remove(size);
            o72Var.a();
            View view = o72Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void g(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((o72) arrayList.get(size)).a == view) {
                ((o72) arrayList.remove(size)).a();
            }
        }
    }

    public static void h() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = a;
            if (i2 >= arrayList.size()) {
                return;
            }
            o72 o72Var = (o72) arrayList.get(i2);
            j5b j5bVar = o72Var.c;
            View view = o72Var.a;
            if (j5bVar != null && j5bVar.f != null) {
                j5bVar.x(cof.o(j5bVar), false);
                if (view.isAttachedToWindow()) {
                    view.invalidate();
                }
            }
            i2++;
        }
    }
}
