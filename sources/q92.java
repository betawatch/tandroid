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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class q92 {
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
    public static void a(View view, Canvas canvas, int i, fc7 fc7Var, fn fnVar, ImageReceiver imageReceiver, int i2) {
        ArrayList arrayList;
        String str;
        p92 p92Var;
        tjb tjbVar;
        StaticLayout staticLayout;
        ujb ujbVar;
        File file;
        byte b2;
        Uri k;
        ujb i3;
        if (canvas == null || fc7Var == null || imageReceiver == null) {
            e(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = hqa.o();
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
            if (!d && ftc.c() && DictationAsr.U(i) && DictationAsr.s() && imageReceiver.N0 >= bm.M(140.0f) && imageReceiver.O0 >= bm.M(100.0f)) {
                if (fnVar.s()) {
                    TLRPC.Document I0 = fc7Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    String str2 = i + "|" + fc7.E0(fc7Var.k) + "|" + fc7Var.i1() + "|" + j;
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        str = null;
                        if (i5 >= arrayList.size()) {
                            p92Var = null;
                            break;
                        }
                        p92Var = (p92) arrayList.get(i5);
                        int i6 = i5;
                        if (p92Var.a == view) {
                            break;
                        } else {
                            i5 = i6 + 1;
                        }
                    }
                    if (p92Var != null && !str2.equals(p92Var.b)) {
                        e(view);
                        p92Var = null;
                    }
                    if (p92Var == null) {
                        if (!fnVar.c0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        o92 o92Var = (o92) weakHashMap.get(view);
                        if (o92Var != null && str2.equals(o92Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - o92Var.c <= 350) {
                                o92Var.c = uptimeMillis;
                                if (uptimeMillis - o92Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    p92 p92Var2 = (p92) arrayList.get(size);
                                    if (!p92Var2.a.isAttachedToWindow() || uptimeMillis - p92Var2.h > 1500) {
                                        ((p92) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = fnVar.H;
                                    b2 = 29;
                                } catch (Throwable unused2) {
                                }
                                if (b(file)) {
                                    long[] jArr = wjb.L;
                                    i3 = new xq4(file.getAbsolutePath(), file, b2);
                                } else {
                                    uf4.I(i);
                                    File P = uf4.P(fc7Var.k, false, true);
                                    if (b(P)) {
                                        long[] jArr2 = wjb.L;
                                        i3 = new xq4(P.getAbsolutePath(), P, b2);
                                    } else {
                                        if (I0 != null && fc7Var.B() && (k = fh4.k(i, fc7Var, I0)) != null) {
                                            i3 = wjb.i(k);
                                        }
                                        ujbVar = null;
                                        if (ujbVar != null) {
                                            return;
                                        }
                                        b.remove(view);
                                        long max = Math.max(0, fnVar.o());
                                        p92Var = new p92(view, str2);
                                        p92Var.g = max;
                                        StringBuilder p = vu8.p("Dictation: captions: autoplay bind ", str2, " (");
                                        p.append(ujbVar.c() ? "tg" : "file");
                                        p.append("), active=");
                                        ArrayList arrayList2 = a;
                                        p.append(arrayList2.size() + 1);
                                        zf4.b(p.toString());
                                        wjb wjbVar = new wjb(ujbVar, new bf1((Object) p92Var, (byte) 20), ftc.b(fc7Var, j2), new n92(i, fc7Var, j2, (byte) 0), new op1(p92Var, r1, view, (byte) 13));
                                        p92Var.c = wjbVar;
                                        wjb[] wjbVarArr = {wjbVar};
                                        wjbVar.d = 0;
                                        wjbVar.g = DictationAsr.y(i, fc7.E0(fc7Var.k), fc7Var);
                                        etc etcVar = !ftc.d(fc7Var, j2) ? null : new etc(en7.a0(i), fc7.E0(fc7Var.k), fc7Var.i1(), j2);
                                        if (etcVar != null) {
                                            p92Var.c.s(etcVar);
                                        }
                                        arrayList2.add(p92Var);
                                    }
                                }
                                ujbVar = i3;
                                if (ujbVar != null) {
                                }
                            }
                        }
                        o92 o92Var2 = new o92();
                        o92Var2.a = str2;
                        o92Var2.b = uptimeMillis;
                        o92Var2.c = uptimeMillis;
                        weakHashMap.put(view, o92Var2);
                        return;
                    }
                    p92Var.h = uptimeMillis;
                    p92Var.g = Math.max(0, fnVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(bm.M(12.5f));
                        f.setTypeface(bm.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(bm.M(60.0f), imageReceiver.N0 - bm.M(32.0f));
                    if (p92Var.c != null) {
                        if (Math.abs(max2 - p92Var.i) > bm.M(4.0f)) {
                            p92Var.i = max2;
                            p92Var.c.r(new od1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (p92Var.e) {
                            p92Var.c.m(p92Var.g);
                        }
                    }
                    ArrayList arrayList3 = p92Var.d;
                    if (arrayList3 != null) {
                        long j3 = p92Var.g;
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            tjbVar = (tjb) arrayList3.get(i7);
                            if (j3 >= tjbVar.a && j3 < tjbVar.b) {
                                break;
                            }
                        }
                    }
                    tjbVar = null;
                    if (tjbVar != null && !TextUtils.isEmpty(tjbVar.c)) {
                        str = tjbVar.c.toString().trim();
                    }
                    String str3 = str;
                    boolean isEmpty = TextUtils.isEmpty(str3);
                    if (!isEmpty && !p92Var.f) {
                        p92Var.f = true;
                        String a2 = ftc.a(i, fc7Var);
                        if (a2 != null) {
                            LinkedHashSet linkedHashSet = ftc.l;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(a2);
                                linkedHashSet.add(a2);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = ftc.l;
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
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - p92Var.n));
                    p92Var.n = uptimeMillis;
                    float f2 = p92Var.m;
                    if (isEmpty) {
                        p92Var.m = xr1.w(min, 180.0f, f2, 0.0f);
                    } else {
                        p92Var.m = j47.w(min, 120.0f, f2, 1.0f);
                        if (!TextUtils.equals(str3, p92Var.j) || Math.abs(max2 - p92Var.k) > bm.M(2.0f)) {
                            p92Var.j = str3;
                            p92Var.k = max2;
                            p92Var.l = StaticLayout.Builder.obtain(str3, 0, str3.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (p92Var.m <= 0.01f || (staticLayout = p92Var.l) == null) {
                        return;
                    }
                    int min2 = Math.min(staticLayout.getLineCount(), 3);
                    float f3 = 0.0f;
                    for (int i8 = 0; i8 < min2; i8++) {
                        f3 = Math.max(f3, staticLayout.getLineWidth(i8));
                    }
                    int lineBottom = staticLayout.getLineBottom(min2 - 1);
                    float M = bm.M(8.0f);
                    float M2 = bm.M(4.0f);
                    float min3 = Math.min(imageReceiver.N0 - bm.M(16.0f), (M * 2.0f) + f3);
                    float f4 = (2.0f * M2) + lineBottom;
                    float f5 = (imageReceiver.N0 * 0.5f) + imageReceiver.L0;
                    float M3 = (imageReceiver.M0 + imageReceiver.O0) - bm.M(i2);
                    float f6 = M3 - f4;
                    if (f6 >= imageReceiver.M0 + bm.M(4.0f)) {
                        RectF rectF = h;
                        float f7 = min3 * 0.5f;
                        rectF.set(f5 - f7, f6, f7 + f5, M3);
                        int save = canvas.save();
                        float f8 = imageReceiver.L0;
                        float f9 = imageReceiver.M0;
                        canvas.clipRect(f8, f9, imageReceiver.N0 + f8, imageReceiver.O0 + f9);
                        int alpha = g.getAlpha();
                        int alpha2 = f.getAlpha();
                        g.setAlpha(Utilities.j((int) (p92Var.m * 136.0f), xw7.d4, 0));
                        f.setAlpha(Utilities.j((int) (p92Var.m * 255.0f), xw7.d4, 0));
                        canvas.drawRoundRect(rectF, bm.M(7.0f), bm.M(7.0f), g);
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
            p92 p92Var = (p92) arrayList.remove(size);
            p92Var.a();
            View view = p92Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((p92) arrayList.get(size)).a == view) {
                ((p92) arrayList.remove(size)).a();
            }
        }
    }
}
