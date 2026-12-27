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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class mb2 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();

    /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(View view, Canvas canvas, int i, hh7 hh7Var, fo foVar, ImageReceiver imageReceiver, int i2) {
        ArrayList arrayList;
        String str;
        lb2 lb2Var;
        hqb hqbVar;
        StaticLayout staticLayout;
        iqb iqbVar;
        File file;
        Uri g2;
        iqb i3;
        if (canvas == null || hh7Var == null || imageReceiver == null) {
            e(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = pwa.o();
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
            if (!d && eke.c() && DictationAsr.U(i) && DictationAsr.s() && imageReceiver.Q0 >= an.M(140.0f) && imageReceiver.R0 >= an.M(100.0f)) {
                if (foVar.s()) {
                    TLRPC.Document I0 = hh7Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    sb.append("|");
                    byte b2 = 1;
                    sb.append(hh7.E0(hh7Var.k));
                    sb.append("|");
                    sb.append(hh7Var.i1());
                    sb.append("|");
                    sb.append(j);
                    String sb2 = sb.toString();
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        str = null;
                        if (i5 >= arrayList.size()) {
                            lb2Var = null;
                            break;
                        }
                        lb2Var = (lb2) arrayList.get(i5);
                        int i6 = i5;
                        if (lb2Var.a == view) {
                            break;
                        } else {
                            i5 = i6 + 1;
                        }
                    }
                    if (lb2Var != null && !sb2.equals(lb2Var.b)) {
                        e(view);
                        lb2Var = null;
                    }
                    if (lb2Var == null) {
                        if (!foVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        kb2 kb2Var = (kb2) weakHashMap.get(view);
                        if (kb2Var != null && sb2.equals(kb2Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - kb2Var.c <= 350) {
                                kb2Var.c = uptimeMillis;
                                if (uptimeMillis - kb2Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    lb2 lb2Var2 = (lb2) arrayList.get(size);
                                    if (!lb2Var2.a.isAttachedToWindow() || uptimeMillis - lb2Var2.h > 1500) {
                                        ((lb2) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = foVar.K;
                                } catch (Throwable unused2) {
                                }
                                if (b(file)) {
                                    long[] jArr = kqb.L;
                                    i3 = new m7b(file.getAbsolutePath(), file, b2);
                                } else {
                                    gk4.I(i);
                                    byte b3 = 1;
                                    File P = gk4.P(hh7Var.k, false, true);
                                    if (b(P)) {
                                        long[] jArr2 = kqb.L;
                                        i3 = new m7b(P.getAbsolutePath(), P, b3);
                                    } else {
                                        if (I0 != null && hh7Var.B() && (g2 = tl4.g(i, hh7Var, I0)) != null) {
                                            i3 = kqb.i(g2);
                                        }
                                        iqbVar = null;
                                        if (iqbVar != null) {
                                            return;
                                        }
                                        b.remove(view);
                                        long max = Math.max(0, foVar.o());
                                        lb2Var = new lb2(view, sb2);
                                        lb2Var.g = max;
                                        StringBuilder p = g09.p("Dictation: captions: autoplay bind ", sb2, " (");
                                        p.append(iqbVar.d() ? "tg" : "file");
                                        p.append("), active=");
                                        ArrayList arrayList2 = a;
                                        p.append(arrayList2.size() + 1);
                                        lk4.b(p.toString());
                                        kqb kqbVar = new kqb(iqbVar, new te1((Object) lb2Var, (byte) 22), eke.b(hh7Var, j2), new jb2(i, hh7Var, j2, (byte) 0), new cr1(lb2Var, r1, view, (byte) 13));
                                        lb2Var.c = kqbVar;
                                        kqb[] kqbVarArr = {kqbVar};
                                        kqbVar.d = 0;
                                        kqbVar.g = DictationAsr.y(i, hh7.E0(hh7Var.k), hh7Var);
                                        dke dkeVar = !eke.d(hh7Var, j2) ? null : new dke(ms7.b0(i), hh7.E0(hh7Var.k), hh7Var.i1(), j2);
                                        if (dkeVar != null) {
                                            lb2Var.c.s(dkeVar);
                                        }
                                        arrayList2.add(lb2Var);
                                    }
                                }
                                iqbVar = i3;
                                if (iqbVar != null) {
                                }
                            }
                        }
                        kb2 kb2Var2 = new kb2();
                        kb2Var2.a = sb2;
                        kb2Var2.b = uptimeMillis;
                        kb2Var2.c = uptimeMillis;
                        weakHashMap.put(view, kb2Var2);
                        return;
                    }
                    lb2Var.h = uptimeMillis;
                    lb2Var.g = Math.max(0, foVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(an.M(12.5f));
                        f.setTypeface(an.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(an.M(60.0f), imageReceiver.Q0 - an.M(32.0f));
                    if (lb2Var.c != null) {
                        if (Math.abs(max2 - lb2Var.i) > an.M(4.0f)) {
                            lb2Var.i = max2;
                            lb2Var.c.r(new bf1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (lb2Var.e) {
                            lb2Var.c.m(lb2Var.g);
                        }
                    }
                    ArrayList arrayList3 = lb2Var.d;
                    if (arrayList3 != null) {
                        long j3 = lb2Var.g;
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            hqbVar = (hqb) arrayList3.get(i7);
                            if (j3 >= hqbVar.a && j3 < hqbVar.b) {
                                break;
                            }
                        }
                    }
                    hqbVar = null;
                    if (hqbVar != null && !TextUtils.isEmpty(hqbVar.c)) {
                        str = hqbVar.c.toString().trim();
                    }
                    String str2 = str;
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    if (!isEmpty && !lb2Var.f) {
                        lb2Var.f = true;
                        String a2 = eke.a(i, hh7Var);
                        if (a2 != null) {
                            LinkedHashSet linkedHashSet = eke.l;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(a2);
                                linkedHashSet.add(a2);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = eke.l;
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
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - lb2Var.n));
                    lb2Var.n = uptimeMillis;
                    float f2 = lb2Var.m;
                    float f3 = 0.0f;
                    if (isEmpty) {
                        lb2Var.m = wr1.v(min, 180.0f, f2, 0.0f);
                    } else {
                        lb2Var.m = cz6.A(min, 120.0f, f2, 1.0f);
                        if (!TextUtils.equals(str2, lb2Var.j) || Math.abs(max2 - lb2Var.k) > an.M(2.0f)) {
                            lb2Var.j = str2;
                            lb2Var.k = max2;
                            lb2Var.l = StaticLayout.Builder.obtain(str2, 0, str2.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (lb2Var.m <= 0.01f || (staticLayout = lb2Var.l) == null) {
                        return;
                    }
                    int min2 = Math.min(staticLayout.getLineCount(), 3);
                    for (int i8 = 0; i8 < min2; i8++) {
                        f3 = Math.max(f3, staticLayout.getLineWidth(i8));
                    }
                    int lineBottom = staticLayout.getLineBottom(min2 - 1);
                    float M = an.M(8.0f);
                    float M2 = an.M(4.0f);
                    float min3 = Math.min(imageReceiver.Q0 - an.M(16.0f), (M * 2.0f) + f3);
                    float f4 = (2.0f * M2) + lineBottom;
                    float f5 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M3 = (imageReceiver.P0 + imageReceiver.R0) - an.M(i2);
                    float f6 = M3 - f4;
                    if (f6 >= imageReceiver.P0 + an.M(4.0f)) {
                        RectF rectF = h;
                        float f7 = min3 * 0.5f;
                        rectF.set(f5 - f7, f6, f7 + f5, M3);
                        int save = canvas.save();
                        float f8 = imageReceiver.O0;
                        float f9 = imageReceiver.P0;
                        canvas.clipRect(f8, f9, imageReceiver.Q0 + f8, imageReceiver.R0 + f9);
                        int alpha = g.getAlpha();
                        int alpha2 = f.getAlpha();
                        g.setAlpha(Utilities.j((int) (lb2Var.m * 136.0f), q28.d4, 0));
                        f.setAlpha(Utilities.j((int) (lb2Var.m * 255.0f), q28.d4, 0));
                        canvas.drawRoundRect(rectF, an.M(7.0f), an.M(7.0f), g);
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
            lb2 lb2Var = (lb2) arrayList.remove(size);
            lb2Var.a();
            View view = lb2Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((lb2) arrayList.get(size)).a == view) {
                ((lb2) arrayList.remove(size)).a();
            }
        }
    }
}
