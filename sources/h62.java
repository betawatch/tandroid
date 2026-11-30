// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h62 extends ViewGroup {
    public long E;
    public g62 F;
    public f62 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final e62 O;
    public int P;
    public final /* synthetic */ i62 Q;
    public final fl1 a;
    public final ArrayList b;
    public final HashMap c;
    public HashMap d;
    public ArrayList e;
    public HashMap f;
    public ArrayList h;
    public final int n;
    public final int r;
    public int s;
    public float w;
    public float x;
    public boolean[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h62(i62 i62Var, Context context) {
        super(context);
        this.Q = i62Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = gl.M(16.0f);
        this.r = gl.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 16);
        this.O = new e62(this);
        this.P = 0;
        setWillNotDraw(false);
        fl1 fl1Var = new fl1(i62Var.n, context, true);
        this.a = fl1Var;
        fl1Var.setCustomText(sc6.M0(2131753945, null));
        addView(fl1Var);
    }

    public final void a() {
        String str;
        this.d = this.Q.Q.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((g62) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    rp6 rp6Var = (rp6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(rp6Var)) {
                        Object obj = hashMap.get(rp6Var);
                        this.f.put(obj, rp6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == rp6Var) {
                                    Object key = entry.getKey();
                                    this.f.put(key, value);
                                    this.h.add(key);
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < this.e.size()) {
                                        Map.Entry entry2 = (Map.Entry) this.e.get(i4);
                                        Object value2 = entry2.getValue();
                                        if ((value2 instanceof rp6) && (str = ((rp6) value2).I) != null && rp6Var != null && str.equals(rp6Var.I)) {
                                            Object key2 = entry2.getKey();
                                            this.f.put(key2, value2);
                                            this.h.add(key2);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final PointF b() {
        i62 i62Var = this.Q;
        f62 f62Var = i62Var.K;
        PointF pointF = this.L;
        if (f62Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (i62Var.L) {
            RectF e = f62Var.e(f62Var.c());
            RectF e2 = i62Var.K.e(1.0f);
            pointF.x = gl.S1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = gl.S1((e.height() / 2.0f) + i62Var.K.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = f62Var.e(f62Var.c());
        RectF e4 = i62Var.K.e(1.0f);
        pointF.x = gl.S1((e3.width() / 2.0f) + e4.left, i62Var.E - ((i62Var.H - 0.5f) * i62Var.I), this.H);
        pointF.y = gl.S1((e3.height() / 2.0f) + i62Var.K.a.a + e4.top, (i62Var.F - ((i62Var.G - 0.5f) * i62Var.J)) + i62Var.N, this.H);
        return pointF;
    }

    public final void c() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            ArrayList arrayList2 = ((g62) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                f62 f62Var = (f62) arrayList2.get(i2);
                yra yraVar = f62Var.s;
                if (yraVar != null) {
                    yraVar.b(f62Var.O.z);
                    f62Var.s = null;
                }
            }
            i++;
        }
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        int size = this.h.size();
        int i3 = size - 1;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) this.h.get(i4);
            num.getClass();
            arrayList3.add((rp6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                g62 g62Var = new g62(this);
                g62Var.b(new c62(this.Q, arrayList3), false);
                arrayList.add(g62Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - r3.getListTopPadding());
        this.x = (r4.getMeasuredHeight() - r3.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((g62) arrayList.get(i)).a() + f;
            float f2 = this.w;
            zArr[i] = (f >= f2 && f <= this.x) || (a >= f2 && a <= this.x) || (f <= f2 && a >= this.x);
            i++;
            f = a;
        }
        return zArr;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final int e() {
        int i = this.n + this.r;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = (int) (((g62) arrayList.get(i2)).a() + i);
        }
        fl1 fl1Var = this.a;
        if (fl1Var.getMeasuredHeight() <= 0) {
            fl1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30), -2147473649);
        }
        return fl1Var.getMeasuredHeight() + i;
    }

    public final void f(g62 g62Var, rp6 rp6Var, int i) {
        ArrayList arrayList = (ArrayList) g62Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), rp6Var);
        if (((ArrayList) g62Var.k.f).size() == 11) {
            rp6 rp6Var2 = (rp6) ((ArrayList) g62Var.k.f).get(10);
            ((ArrayList) g62Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(g62Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                g62 g62Var2 = i2 == arrayList2.size() ? null : (g62) arrayList2.get(i2);
                if (g62Var2 == null) {
                    g62 g62Var3 = new g62(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rp6Var2);
                    g62Var3.b(new c62(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(g62Var2, rp6Var2, 0);
                }
            }
        }
        g62Var.b(g62Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            g62 g62Var = (g62) arrayList.get(i2);
            float a = g62Var.a();
            g62Var.a = f;
            g62Var.b = i;
            f += a;
            i += ((ArrayList) g62Var.k.f).size();
        }
    }

    public final void h() {
        i62 i62Var = this.Q;
        ValueAnimator valueAnimator = i62Var.M;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        i62Var.L = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        i62Var.M = ofFloat;
        ofFloat.addUpdateListener(new d62(this, (byte) 0));
        i62Var.M.addListener(new lb1((Object) this, (byte) 18));
        i62Var.M.setDuration(200L);
        i62Var.M.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        a62 a62Var = chatAttachAlertPhotoLayout.H;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        o52 o52Var = chatAttachAlertPhotoLayout.F;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.v1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.w1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.B0(false);
            chatAttachAlertPhotoLayout.z0();
            int childCount = o52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = a62Var.f;
                    boolean z3 = a62Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.N0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                        S--;
                    }
                    ba8 ba8Var = (ba8) childAt;
                    if (s12Var.N2 != 0 || s12Var.B1) {
                        ba8Var.getCheckBox().setVisibility(8);
                    }
                    rp6 c0 = chatAttachAlertPhotoLayout.c0(S);
                    if (c0 != null) {
                        int i2 = c0.C;
                        ba8Var.d(c0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0, S == a62Var.b() - 1, s12Var.c2);
                        if ((s12Var.Z1 instanceof cv1) && s12Var.Q3) {
                            ba8Var.b(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            ba8Var.b(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.Q.b.G1(1);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        int d = b00.d(45.0f, gl.q.y - a.getCurrentActionBarHeight(), e());
        if (this.s != d) {
            this.s = d;
            requestLayout();
        }
        super.invalidate();
    }

    public final void j() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            g62 g62Var = (g62) arrayList.get(i);
            if (((ArrayList) g62Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) g62Var.k.f).size();
                g62 g62Var2 = (g62) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) g62Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((rp6) ((ArrayList) g62Var2.k.f).remove(0));
                }
                ((ArrayList) g62Var.k.f).addAll(arrayList2);
                g62Var.b(g62Var.k, true);
                g62Var2.b(g62Var2.k, true);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        float f2;
        f62 f62Var;
        float f3 = this.n;
        i62 i62Var = this.Q;
        int computeVerticalScrollOffset = i62Var.r.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - i62Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - i62Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            g62 g62Var = (g62) arrayList2.get(i4);
            float a = g62Var.a();
            g62Var.a = f4;
            g62Var.b = i5;
            float f5 = this.w;
            if (f4 < f5 || f4 > this.x) {
                float f6 = f4 + a;
                if ((f6 < f5 || f6 > this.x) && (f4 > f5 || f6 < this.x)) {
                    f = a;
                    arrayList = arrayList2;
                    i = size;
                    i2 = i4;
                    i3 = i5;
                    canvas.translate(0.0f, f);
                    f4 += f;
                    i5 = ((ArrayList) g62Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = g62Var.h;
            int i6 = g62Var.l;
            y47 y47Var = g62Var.x;
            h62 h62Var = g62Var.z;
            arrayList = arrayList2;
            float interpolation = g62Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - g62Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            Point point = gl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            float S1 = gl.S1(g62Var.f, g62Var.d, interpolation);
            int width = h62Var.getWidth();
            i62 i62Var2 = h62Var.Q;
            float previewScale = width * S1 * i62Var2.getPreviewScale();
            boolean z2 = z;
            float previewScale2 = i62Var2.getPreviewScale() * gl.S1(g62Var.g, g62Var.e, interpolation) * max;
            if (y47Var != null) {
                f2 = 2.0f;
                g62Var.p = 0.0f;
                float width2 = h62Var.getWidth();
                float f7 = i6;
                g62Var.n = (width2 - Math.max(f7, previewScale)) / 2.0f;
                g62Var.o = (Math.max(f7, previewScale) + h62Var.getWidth()) / 2.0f;
                g62Var.q = Math.max(i6 << 1, previewScale2);
                g62Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                y47Var.setBounds((int) g62Var.n, (int) g62Var.p, (int) g62Var.o, (int) g62Var.q);
                y47Var.setAlpha((int) ((g62Var.d <= 0.0f ? 1.0f - interpolation : g62Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                y47Var.d(canvas, g62Var.y, null);
                g62Var.p += f7;
                g62Var.n += f7;
                g62Var.q -= f7;
                g62Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            g62Var.r = g62Var.o - g62Var.n;
            g62Var.s = g62Var.q - g62Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                f62 f62Var2 = (f62) arrayList3.get(i7);
                if (f62Var2 != null && (((f62Var = i62Var2.K) == null || f62Var.b != f62Var2.b) && f62Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = g62Var.w;
            RectF rectF = g62Var.t;
            long j = g62Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (g62Var.u == null || g62Var.v != j) {
                    g62Var.v = j;
                    g62Var.u = new enb(b2b.a1(false, sc6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, gl.o());
                }
                float M = gl.M(28.0f) + g62Var.u.c;
                float M2 = gl.M(32.0f);
                float f8 = g62Var.n;
                float f9 = g62Var.r;
                float f10 = f2;
                float z3 = dp1.z(f9, M, f10, f8);
                i = size;
                float f11 = g62Var.p;
                i2 = i4;
                float f12 = g62Var.s;
                i3 = i5;
                rectF.set(z3, dp1.z(f12, M2, f10, f11), me4.e(f9, M, f10, f8), me4.e(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                enb enbVar = g62Var.u;
                float M3 = gl.M(14.0f) + (((g62Var.r / f10) + g62Var.n) - (M / f10));
                float f14 = g62Var.p + (g62Var.s / f10);
                f = a;
                enbVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) g62Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        fl1 fl1Var = this.a;
        fl1Var.j0(f4, fl1Var.getMeasuredHeight());
        if (fl1Var.S()) {
            fl1Var.I(canvas, true);
            fl1Var.L(canvas, true);
        }
        fl1Var.draw(canvas);
        canvas.restore();
        if (i62Var.K != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (i62Var.K.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fl1 fl1Var = this.a;
        fl1Var.layout(0, 0, fl1Var.getMeasuredWidth(), fl1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            this.s = b00.d(45.0f, gl.q.y - a.getCurrentActionBarHeight(), e());
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05e3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        g62 g62Var;
        f62 f62Var;
        float f;
        g62 g62Var2;
        f62 f62Var2;
        int action;
        boolean z;
        int i;
        f62 f62Var3;
        int i2;
        cv1 cv1Var;
        f62 f62Var4;
        c62 c62Var;
        ArrayList arrayList;
        f62 f62Var5;
        ValueAnimator valueAnimator;
        c62 c62Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        i62 i62Var = this.Q;
        s12 s12Var = i62Var.b;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                g62Var = null;
                break;
            }
            g62Var = (g62) arrayList2.get(i6);
            float a = g62Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (g62Var != null) {
            ArrayList arrayList3 = g62Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                f62Var = (f62) arrayList3.get(i7);
                if (f62Var != null && f62Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        f62Var = null;
        f62 f62Var6 = i62Var.K;
        if (f62Var6 != null) {
            RectF e = f62Var6.e(f62Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            g62Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                g62 g62Var3 = (g62) arrayList2.get(i8);
                float a2 = g62Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            g62Var2 = g62Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (g62Var2 != null) {
                ArrayList arrayList4 = g62Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                f62Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    f62 f62Var7 = (f62) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (f62Var7 == null || f62Var7 == i62Var.K) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) g62Var2.k.f).contains(f62Var7.b)) {
                            RectF b2 = f62Var7.b();
                            int i11 = f62Var7.i;
                            if ((i11 & 4) > 0) {
                                i5 = i11;
                                f2 = 0.0f;
                                b2.top = 0.0f;
                            } else {
                                i5 = i11;
                                f2 = 0.0f;
                            }
                            if ((i5 & 1) > 0) {
                                b2.left = f2;
                            }
                            if ((i5 & 2) > 0) {
                                b2.right = getWidth();
                            }
                            if ((f62Var7.i & 8) > 0) {
                                b2.bottom = g62Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    f62Var2 = f62Var7;
                                }
                                i10 = i4 + 1;
                                arrayList4 = arrayList5;
                                size3 = i3;
                            }
                        }
                    }
                    i4 = i10;
                    i10 = i4 + 1;
                    arrayList4 = arrayList5;
                    size3 = i3;
                }
                action = motionEvent.getAction();
                p1 p1Var = this.N;
                if (action == 0 || i62Var.K != null || i62Var.r.J1 || (((valueAnimator = i62Var.M) != null && valueAnimator.isRunning()) || g62Var == null || f62Var == null || (c62Var2 = g62Var.k) == null || !((ArrayList) c62Var2.f).contains(f62Var.b))) {
                    if (action == 2 || i62Var.K == null || i62Var.L) {
                        if (action == 1) {
                            f62 f62Var8 = i62Var.K;
                            if (f62Var8 != null) {
                                if (g62Var == null || f62Var == null || f62Var == f62Var8) {
                                    if (g62Var2 == null || f62Var2 == null || f62Var2 == f62Var8 || f62Var2.b == f62Var8.b) {
                                        g62Var = null;
                                        f62Var = null;
                                    } else {
                                        g62Var = g62Var2;
                                        f62Var = f62Var2;
                                    }
                                }
                                if (g62Var != null) {
                                    ArrayList arrayList6 = g62Var.h;
                                    if (f62Var != null && f62Var != f62Var8) {
                                        int indexOf = ((ArrayList) f62Var8.a.k.f).indexOf(f62Var8.b);
                                        int indexOf2 = ((ArrayList) g62Var.k.f).indexOf(f62Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) i62Var.K.a.k.f).remove(indexOf);
                                            g62 g62Var4 = i62Var.K.a;
                                            g62Var4.b(g62Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(g62Var) > arrayList2.indexOf(i62Var.K.a)) {
                                                indexOf2++;
                                            }
                                            f(g62Var, i62Var.K.b, indexOf2);
                                            if (i62Var.K.a != g62Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        f62Var5 = null;
                                                        break;
                                                    }
                                                    f62Var5 = (f62) arrayList6.get(i12);
                                                    if (f62Var5.b == i62Var.K.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (f62Var5 != null) {
                                                    g();
                                                    f62 f62Var9 = i62Var.K;
                                                    g62 g62Var5 = f62Var5.O;
                                                    float f10 = f62Var9.j;
                                                    RectF rectF2 = f62Var9.g;
                                                    f62Var5.j = gl.S1(f10, f62Var9.k, f62Var9.c());
                                                    if (f62Var5.f == null) {
                                                        f62Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = f62Var5.f;
                                                    RectF rectF5 = f62Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        gl.W1(f62Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = f62Var9.f;
                                                    if (rectF6 != null) {
                                                        gl.W1(f62Var9.c(), rectF6, rectF2, f62Var5.f);
                                                        f62Var5.f.set(rectF3.centerX() - (((f62Var5.f.width() / f) * f62Var9.a.r) / g62Var5.r), rectF3.centerY() - (((f62Var5.f.height() / f) * f62Var9.a.s) / g62Var5.s), (((f62Var5.f.width() / f) * f62Var9.a.r) / g62Var5.r) + rectF3.centerX(), (((f62Var5.f.height() / f) * f62Var9.a.s) / g62Var5.s) + rectF3.centerY());
                                                    } else {
                                                        f62Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * f62Var9.a.r) / g62Var5.r), rectF3.centerY() - (((rectF2.height() / f) * f62Var9.a.s) / g62Var5.s), (((rectF2.width() / f) * f62Var9.a.r) / g62Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * f62Var9.a.s) / g62Var5.s) + rectF3.centerY());
                                                    }
                                                    f62Var5.j = gl.S1(f62Var5.j, f62Var5.k, f62Var5.c());
                                                    f62Var5.h = SystemClock.elapsedRealtime();
                                                    i62Var.K = f62Var5;
                                                    f62Var5.a = g62Var;
                                                    f62Var5.j = 1.0f;
                                                    f62Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            i62Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(i62Var.Q, false);
                                    }
                                }
                                h();
                            } else if (f62Var8 == null && (f62Var3 = this.G) != null && this.F != null) {
                                byte b3 = 4;
                                if (f62Var3.e && f62Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    f62Var3.m = x2;
                                    f62Var3.n = y2;
                                    RectF b4 = f62Var3.b();
                                    f62Var3.o = (float) Math.sqrt(Math.pow(b4.height(), 2.0d) + Math.pow(b4.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) bwe.a(f62Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(t43.j);
                                    duration.addUpdateListener(new dz1(f62Var3, b3));
                                    duration.addListener(new lb1((Object) f62Var3, (byte) 19));
                                    duration.start();
                                } else {
                                    RectF b5 = f62Var3.b();
                                    RectF rectF7 = gl.P;
                                    float M = b5.right - gl.M(36.4f);
                                    float f11 = this.F.p + b5.top;
                                    rectF7.set(M, f11, b5.right, gl.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            g62 g62Var6 = (g62) arrayList2.get(i13);
                                            if (g62Var6 != null && (c62Var = g62Var6.k) != null && (arrayList = (ArrayList) c62Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b6 = s12Var.N2;
                                        e eVar = s12Var.Z1;
                                        if (b6 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof cv1) {
                                            cv1Var = (cv1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!s12Var.W3.o()) {
                                                gl.u1(eVar.getFragmentView().findFocus());
                                                gl.u1(s12Var.c.findFocus());
                                            }
                                            PhotoViewer.q0().T1(null, eVar, i62Var.a);
                                            PhotoViewer.q0().U1(s12Var);
                                            PhotoViewer q0 = PhotoViewer.q0();
                                            int i14 = s12Var.P3;
                                            boolean z2 = s12Var.Q3;
                                            q0.h = i14;
                                            q0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.q0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, cv1Var);
                                            i62Var.Q.getClass();
                                            if (ChatAttachAlertPhotoLayout.T()) {
                                                PhotoViewer q02 = PhotoViewer.q0();
                                                Editable text = s12Var.V0().getText();
                                                q02.u7 = true;
                                                q02.v7 = text;
                                                f62Var4 = null;
                                                q02.J1(null, text, false, false);
                                                q02.E2(null);
                                                this.G = f62Var4;
                                                this.E = 0L;
                                                i62Var.K = f62Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        cv1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!s12Var.W3.o()) {
                                        }
                                        PhotoViewer.q0().T1(null, eVar, i62Var.a);
                                        PhotoViewer.q0().U1(s12Var);
                                        PhotoViewer q03 = PhotoViewer.q0();
                                        int i142 = s12Var.P3;
                                        boolean z22 = s12Var.Q3;
                                        q03.h = i142;
                                        q03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.q0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, cv1Var);
                                        i62Var.Q.getClass();
                                        if (ChatAttachAlertPhotoLayout.T()) {
                                        }
                                    } else if (i62Var.getSelectedItemsCount() > 1) {
                                        rp6 rp6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(rp6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = i62Var.Q;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == rp6Var) {
                                                        this.c.put(rp6Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            g62 g62Var7 = this.F;
                                            ((ArrayList) g62Var7.k.f).remove(indexOf4);
                                            g62Var7.b(g62Var7.k, true);
                                            j();
                                            i(i62Var.Q, false);
                                            int i16 = this.P + 1;
                                            this.P = i16;
                                            i62Var.x.k(0L, 82, rp6Var, null, null, new kq6((Object) this, (Object) g62Var7, (Object) rp6Var, indexOf4, (byte) 15));
                                            postDelayed(new yd((Object) this, i16, (byte) 25), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = i62Var.M;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    f62Var4 = null;
                                    this.G = f62Var4;
                                    this.E = 0L;
                                    i62Var.K = f62Var4;
                                    this.H = 0.0f;
                                }
                            }
                            z = true;
                            i = 1;
                            if (action != i || action == 3) {
                                this.E = 0L;
                                removeCallbacks(p1Var);
                                this.M = false;
                                if (!z) {
                                    h();
                                    return i;
                                }
                            }
                            return z;
                        }
                        z = false;
                        i = 1;
                        if (action != i) {
                        }
                        this.E = 0L;
                        removeCallbacks(p1Var);
                        this.M = false;
                        if (!z) {
                        }
                        return z;
                    }
                    i62Var.E = x;
                    i62Var.F = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = g62Var;
                    this.G = f62Var;
                    i62Var.E = x;
                    i62Var.F = y;
                    i62Var.K = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    gl.e3(new df2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
                    invalidate();
                }
                z = true;
                i = 1;
                if (action != i) {
                }
                this.E = 0L;
                removeCallbacks(p1Var);
                this.M = false;
                if (!z) {
                }
                return z;
            }
        } else {
            f = 2.0f;
            g62Var2 = null;
        }
        f62Var2 = null;
        action = motionEvent.getAction();
        p1 p1Var2 = this.N;
        if (action == 0) {
        }
        if (action == 2) {
        }
        if (action == 1) {
        }
        z = false;
        i = 1;
        if (action != i) {
        }
        this.E = 0L;
        removeCallbacks(p1Var2);
        this.M = false;
        if (!z) {
        }
        return z;
    }
}
