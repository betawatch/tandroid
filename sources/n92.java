// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n92 extends ViewGroup {
    public long H;
    public m92 I;
    public l92 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final k92 R;
    public int S;
    public final /* synthetic */ o92 T;
    public final zn1 a;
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
    public n92(o92 o92Var, Context context) {
        super(context);
        this.T = o92Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = an.M(16.0f);
        this.r = an.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 18);
        this.R = new k92(this);
        this.S = 0;
        setWillNotDraw(false);
        zn1 zn1Var = new zn1(o92Var.M, context, true);
        this.a = zn1Var;
        zn1Var.setCustomText(qo6.M0(2131753913, null));
        addView(zn1Var);
    }

    public final void a() {
        String str;
        this.d = this.T.h0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((m92) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    t17 t17Var = (t17) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(t17Var)) {
                        Object obj = hashMap.get(t17Var);
                        this.f.put(obj, t17Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == t17Var) {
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
                                        if ((value2 instanceof t17) && (str = ((t17) value2).I) != null && t17Var != null && str.equals(t17Var.I)) {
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
        o92 o92Var = this.T;
        l92 l92Var = o92Var.b0;
        PointF pointF = this.O;
        if (l92Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (o92Var.c0) {
            RectF e = l92Var.e(l92Var.c());
            RectF e2 = o92Var.b0.e(1.0f);
            pointF.x = an.V1((e.width() / 2.0f) + e2.left, this.L, this.K / this.N);
            pointF.y = an.V1((e.height() / 2.0f) + o92Var.b0.a.a + e2.top, this.M, this.K / this.N);
            return pointF;
        }
        RectF e3 = l92Var.e(l92Var.c());
        RectF e4 = o92Var.b0.e(1.0f);
        pointF.x = an.V1((e3.width() / 2.0f) + e4.left, o92Var.S - ((o92Var.V - 0.5f) * o92Var.W), this.K);
        pointF.y = an.V1((e3.height() / 2.0f) + o92Var.b0.a.a + e4.top, (o92Var.T - ((o92Var.U - 0.5f) * o92Var.a0)) + o92Var.e0, this.K);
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
            ArrayList arrayList2 = ((m92) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                l92 l92Var = (l92) arrayList2.get(i2);
                q8b q8bVar = l92Var.s;
                if (q8bVar != null) {
                    q8bVar.b(l92Var.O.z);
                    l92Var.s = null;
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
            arrayList3.add((t17) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                m92 m92Var = new m92(this);
                m92Var.b(new i92(this.T, arrayList3), false);
                arrayList.add(m92Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - r3.getListTopPadding());
        this.x = (r4.getMeasuredHeight() - r3.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((m92) arrayList.get(i)).a() + f;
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
            i = (int) (((m92) arrayList.get(i2)).a() + i);
        }
        zn1 zn1Var = this.a;
        if (zn1Var.getMeasuredHeight() <= 0) {
            zn1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, TLObject.FLAG_30), -2147473649);
        }
        return zn1Var.getMeasuredHeight() + i;
    }

    public final void f(m92 m92Var, t17 t17Var, int i) {
        ArrayList arrayList = (ArrayList) m92Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), t17Var);
        if (((ArrayList) m92Var.k.f).size() == 11) {
            t17 t17Var2 = (t17) ((ArrayList) m92Var.k.f).get(10);
            ((ArrayList) m92Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(m92Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                m92 m92Var2 = i2 == arrayList2.size() ? null : (m92) arrayList2.get(i2);
                if (m92Var2 == null) {
                    m92 m92Var3 = new m92(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(t17Var2);
                    m92Var3.b(new i92(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(m92Var2, t17Var2, 0);
                }
            }
        }
        m92Var.b(m92Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            m92 m92Var = (m92) arrayList.get(i2);
            float a = m92Var.a();
            m92Var.a = f;
            m92Var.b = i;
            f += a;
            i += ((ArrayList) m92Var.k.f).size();
        }
    }

    public final void h() {
        o92 o92Var = this.T;
        ValueAnimator valueAnimator = o92Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        o92Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        o92Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new j92(this, (byte) 0));
        o92Var.d0.addListener(new k01(this, (byte) 22));
        o92Var.d0.setDuration(200L);
        o92Var.d0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        g92 g92Var = chatAttachAlertPhotoLayout.V;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = q82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = q82Var.getChildAt(i);
                if (childAt instanceof uo8) {
                    int U = RecyclerView.U(childAt);
                    boolean z2 = g92Var.f;
                    boolean z3 = g92Var.d;
                    if (z2 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    uo8 uo8Var = (uo8) childAt;
                    if (t42Var.c2 != 0 || t42Var.L0) {
                        uo8Var.getCheckBox().setVisibility(8);
                    }
                    t17 x0 = chatAttachAlertPhotoLayout.x0(U);
                    if (x0 != null) {
                        int i2 = x0.C;
                        uo8Var.h(x0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, U == g92Var.b() - 1, t42Var.r1);
                        if ((t42Var.n1 instanceof rx1) && t42Var.a3) {
                            uo8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            uo8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.T.d.m1(1);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        int e = e();
        t42 t42Var = this.T.d;
        int d = w50.d(45.0f, t42Var.k0 - t42Var.N0(), e);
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
            m92 m92Var = (m92) arrayList.get(i);
            if (((ArrayList) m92Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) m92Var.k.f).size();
                m92 m92Var2 = (m92) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) m92Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((t17) ((ArrayList) m92Var2.k.f).remove(0));
                }
                ((ArrayList) m92Var.k.f).addAll(arrayList2);
                m92Var.b(m92Var.k, true);
                m92Var2.b(m92Var2.k, true);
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
        float groupHeightUnit;
        float f2;
        l92 l92Var;
        float f3 = this.n;
        o92 o92Var = this.T;
        int computeVerticalScrollOffset = o92Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - o92Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - o92Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            m92 m92Var = (m92) arrayList2.get(i4);
            float a = m92Var.a();
            m92Var.a = f4;
            m92Var.b = i5;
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
                    i5 = ((ArrayList) m92Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = m92Var.h;
            int i6 = m92Var.l;
            vg7 vg7Var = m92Var.x;
            n92 n92Var = m92Var.z;
            arrayList = arrayList2;
            float interpolation = m92Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - m92Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            o92 o92Var2 = n92Var.T;
            groupHeightUnit = o92Var2.getGroupHeightUnit();
            float previewScale = o92Var2.getPreviewScale() * an.V1(m92Var.f, m92Var.d, interpolation) * n92Var.getWidth();
            boolean z2 = z;
            float previewScale2 = o92Var2.getPreviewScale() * an.V1(m92Var.g, m92Var.e, interpolation) * groupHeightUnit;
            if (vg7Var != null) {
                f2 = 2.0f;
                m92Var.p = 0.0f;
                float width = n92Var.getWidth();
                float f7 = i6;
                m92Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                m92Var.o = (Math.max(f7, previewScale) + n92Var.getWidth()) / 2.0f;
                m92Var.q = Math.max(i6 << 1, previewScale2);
                m92Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                vg7Var.setBounds((int) m92Var.n, (int) m92Var.p, (int) m92Var.o, (int) m92Var.q);
                vg7Var.setAlpha((int) ((m92Var.d <= 0.0f ? 1.0f - interpolation : m92Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                vg7Var.d(canvas, m92Var.y, null);
                m92Var.p += f7;
                m92Var.n += f7;
                m92Var.q -= f7;
                m92Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            m92Var.r = m92Var.o - m92Var.n;
            m92Var.s = m92Var.q - m92Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                l92 l92Var2 = (l92) arrayList3.get(i7);
                if (l92Var2 != null && (((l92Var = o92Var2.b0) == null || l92Var.b != l92Var2.b) && l92Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = m92Var.w;
            RectF rectF = m92Var.t;
            long j = m92Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (m92Var.u == null || m92Var.v != j) {
                    m92Var.v = j;
                    m92Var.u = new eod(wib.j1(false, qo6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, an.o());
                }
                float M = an.M(28.0f) + m92Var.u.c;
                float M2 = an.M(32.0f);
                float f8 = m92Var.n;
                float f9 = m92Var.r;
                float f10 = f2;
                float x = xr1.x(f9, M, f10, f8);
                i = size;
                float f11 = m92Var.p;
                i2 = i4;
                float f12 = m92Var.s;
                i3 = i5;
                rectF.set(x, xr1.x(f12, M2, f10, f11), kl4.x(f9, M, f10, f8), kl4.x(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                eod eodVar = m92Var.u;
                float M3 = an.M(14.0f) + (((m92Var.r / f10) + m92Var.n) - (M / f10));
                float f14 = m92Var.p + (m92Var.s / f10);
                f = a;
                eodVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) m92Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        zn1 zn1Var = this.a;
        zn1Var.g0(f4, zn1Var.getMeasuredHeight());
        if (zn1Var.T()) {
            zn1Var.B(canvas, true);
            zn1Var.H(canvas, true);
        }
        zn1Var.draw(canvas);
        canvas.restore();
        if (o92Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (o92Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zn1 zn1Var = this.a;
        zn1Var.layout(0, 0, zn1Var.getMeasuredWidth(), zn1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            t42 t42Var = this.T.d;
            this.s = w50.d(45.0f, t42Var.k0 - t42Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:118|(1:120)|(4:122|(1:124)|125|(3:127|(1:(2:129|(1:131)(1:132))(2:151|152))|(10:134|(1:136)|137|(1:139)(1:150)|140|(1:142)(1:149)|143|144|145|146)))|153|144|145|146) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05dd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m92 m92Var;
        l92 l92Var;
        float f;
        m92 m92Var2;
        l92 l92Var2;
        int action;
        boolean z;
        int i;
        l92 l92Var3;
        int i2;
        rx1 rx1Var;
        l92 l92Var4;
        i92 i92Var;
        ArrayList arrayList;
        int i3;
        int i4;
        l92 l92Var5;
        ValueAnimator valueAnimator;
        i92 i92Var2;
        int i5;
        int i6;
        int i7;
        float f2;
        o92 o92Var = this.T;
        t42 t42Var = o92Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i8 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i8 >= size) {
                m92Var = null;
                break;
            }
            m92Var = (m92) arrayList2.get(i8);
            float a = m92Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i8++;
        }
        if (m92Var != null) {
            ArrayList arrayList3 = m92Var.h;
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                l92Var = (l92) arrayList3.get(i9);
                if (l92Var != null && l92Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        l92Var = null;
        l92 l92Var6 = o92Var.b0;
        if (l92Var6 != null) {
            RectF e = l92Var6.e(l92Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i10 = 0;
            m92Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i10 < size) {
                m92 m92Var3 = (m92) arrayList2.get(i10);
                float a2 = m92Var3.a() + f6;
                int i11 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            m92Var2 = m92Var3;
                        }
                    }
                }
                i10++;
                f6 = a2;
                size = i11;
            }
            if (m92Var2 != null) {
                ArrayList arrayList4 = m92Var2.h;
                int size3 = arrayList4.size();
                int i12 = 0;
                l92Var2 = null;
                float f9 = 0.0f;
                while (i12 < size3) {
                    l92 l92Var7 = (l92) arrayList4.get(i12);
                    ArrayList arrayList5 = arrayList4;
                    if (l92Var7 == null || l92Var7 == o92Var.b0) {
                        i5 = size3;
                    } else {
                        i5 = size3;
                        if (((ArrayList) m92Var2.k.f).contains(l92Var7.b)) {
                            RectF b2 = l92Var7.b();
                            int i13 = l92Var7.i;
                            if ((i13 & 4) > 0) {
                                i7 = i13;
                                f2 = 0.0f;
                                b2.top = 0.0f;
                            } else {
                                i7 = i13;
                                f2 = 0.0f;
                            }
                            if ((i7 & 1) > 0) {
                                b2.left = f2;
                            }
                            if ((i7 & 2) > 0) {
                                b2.right = getWidth();
                            }
                            if ((l92Var7.i & 8) > 0) {
                                b2.bottom = m92Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i6 = i12;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    l92Var2 = l92Var7;
                                }
                                i12 = i6 + 1;
                                arrayList4 = arrayList5;
                                size3 = i5;
                            }
                        }
                    }
                    i6 = i12;
                    i12 = i6 + 1;
                    arrayList4 = arrayList5;
                    size3 = i5;
                }
                action = motionEvent.getAction();
                o1 o1Var = this.Q;
                if (action == 0 || o92Var.b0 != null || o92Var.N.M1 || (((valueAnimator = o92Var.d0) != null && valueAnimator.isRunning()) || m92Var == null || l92Var == null || (i92Var2 = m92Var.k) == null || !((ArrayList) i92Var2.f).contains(l92Var.b))) {
                    if (action == 2 || o92Var.b0 == null || o92Var.c0) {
                        if (action == 1) {
                            l92 l92Var8 = o92Var.b0;
                            if (l92Var8 != null) {
                                if (m92Var == null || l92Var == null || l92Var == l92Var8) {
                                    if (m92Var2 == null || l92Var2 == null || l92Var2 == l92Var8 || l92Var2.b == l92Var8.b) {
                                        m92Var = null;
                                        l92Var = null;
                                    } else {
                                        m92Var = m92Var2;
                                        l92Var = l92Var2;
                                    }
                                }
                                if (m92Var != null) {
                                    ArrayList arrayList6 = m92Var.h;
                                    if (l92Var != null && l92Var != l92Var8) {
                                        int indexOf = ((ArrayList) l92Var8.a.k.f).indexOf(l92Var8.b);
                                        int indexOf2 = ((ArrayList) m92Var.k.f).indexOf(l92Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) o92Var.b0.a.k.f).remove(indexOf);
                                            m92 m92Var4 = o92Var.b0.a;
                                            m92Var4.b(m92Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(m92Var) > arrayList2.indexOf(o92Var.b0.a)) {
                                                indexOf2++;
                                            }
                                            f(m92Var, o92Var.b0.b, indexOf2);
                                            if (o92Var.b0.a != m92Var) {
                                                int size4 = arrayList6.size();
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= size4) {
                                                        l92Var5 = null;
                                                        break;
                                                    }
                                                    l92Var5 = (l92) arrayList6.get(i14);
                                                    if (l92Var5.b == o92Var.b0.b) {
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (l92Var5 != null) {
                                                    g();
                                                    l92 l92Var9 = o92Var.b0;
                                                    m92 m92Var5 = l92Var5.O;
                                                    float f10 = l92Var9.j;
                                                    RectF rectF2 = l92Var9.g;
                                                    l92Var5.j = an.V1(f10, l92Var9.k, l92Var9.c());
                                                    if (l92Var5.f == null) {
                                                        l92Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = l92Var5.f;
                                                    RectF rectF5 = l92Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        an.Z1(l92Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = l92Var9.f;
                                                    if (rectF6 != null) {
                                                        an.Z1(l92Var9.c(), rectF6, rectF2, l92Var5.f);
                                                        l92Var5.f.set(rectF3.centerX() - (((l92Var5.f.width() / f) * l92Var9.a.r) / m92Var5.r), rectF3.centerY() - (((l92Var5.f.height() / f) * l92Var9.a.s) / m92Var5.s), (((l92Var5.f.width() / f) * l92Var9.a.r) / m92Var5.r) + rectF3.centerX(), (((l92Var5.f.height() / f) * l92Var9.a.s) / m92Var5.s) + rectF3.centerY());
                                                    } else {
                                                        l92Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * l92Var9.a.r) / m92Var5.r), rectF3.centerY() - (((rectF2.height() / f) * l92Var9.a.s) / m92Var5.s), (((rectF2.width() / f) * l92Var9.a.r) / m92Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * l92Var9.a.s) / m92Var5.s) + rectF3.centerY());
                                                    }
                                                    l92Var5.j = an.V1(l92Var5.j, l92Var5.k, l92Var5.c());
                                                    l92Var5.h = SystemClock.elapsedRealtime();
                                                    o92Var.b0 = l92Var5;
                                                    l92Var5.a = m92Var;
                                                    l92Var5.j = 1.0f;
                                                    l92Var5.k = 1.0f;
                                                    g();
                                                    i4 = 7;
                                                    i3 = 2;
                                                    o92Var.performHapticFeedback(i4, i3);
                                                    j();
                                                    i(o92Var.h0, false);
                                                }
                                            }
                                        }
                                        i3 = 2;
                                        i4 = 7;
                                        o92Var.performHapticFeedback(i4, i3);
                                        j();
                                        i(o92Var.h0, false);
                                    }
                                }
                                h();
                            } else if (l92Var8 == null && (l92Var3 = this.J) != null && this.I != null) {
                                if (l92Var3.e && l92Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    l92Var3.m = x2;
                                    l92Var3.n = y2;
                                    RectF b3 = l92Var3.b();
                                    l92Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) x0h.a(l92Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(d93.j);
                                    duration.addUpdateListener(new vu1(l92Var3, (byte) 7));
                                    duration.addListener(new k01(l92Var3, (byte) 23));
                                    duration.start();
                                } else {
                                    RectF b4 = l92Var3.b();
                                    RectF rectF7 = an.P;
                                    float M = b4.right - an.M(36.4f);
                                    float f11 = this.I.p + b4.top;
                                    rectF7.set(M, f11, b4.right, an.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.J.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i15 = 0; i15 < size5; i15++) {
                                            m92 m92Var6 = (m92) arrayList2.get(i15);
                                            if (m92Var6 != null && (i92Var = m92Var6.k) != null && (arrayList = (ArrayList) i92Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.J.b);
                                        byte b5 = t42Var.c2;
                                        e eVar = t42Var.n1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof rx1) {
                                            rx1Var = (rx1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.R();
                                            }
                                            if (!t42Var.g3.I()) {
                                                an.x1(eVar.getFragmentView().findFocus());
                                                t42Var.j(t42Var.b.findFocus());
                                            }
                                            PhotoViewer.s0().U1(null, eVar, o92Var.c);
                                            PhotoViewer.s0().V1(t42Var);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            int i16 = t42Var.Z2;
                                            boolean z2 = t42Var.a3;
                                            s0.h = i16;
                                            s0.n = z2;
                                            this.R.a = arrayList7;
                                            PhotoViewer.s0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, rx1Var);
                                            o92Var.h0.getClass();
                                            if (ChatAttachAlertPhotoLayout.k0()) {
                                                PhotoViewer s02 = PhotoViewer.s0();
                                                Editable text = t42Var.j0().getText();
                                                s02.z7 = true;
                                                s02.A7 = text;
                                                l92Var4 = null;
                                                s02.K1(null, text, false, false);
                                                s02.F2(null);
                                                this.J = l92Var4;
                                                this.H = 0L;
                                                o92Var.b0 = l92Var4;
                                                this.K = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        rx1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!t42Var.g3.I()) {
                                        }
                                        PhotoViewer.s0().U1(null, eVar, o92Var.c);
                                        PhotoViewer.s0().V1(t42Var);
                                        PhotoViewer s03 = PhotoViewer.s0();
                                        int i162 = t42Var.Z2;
                                        boolean z22 = t42Var.a3;
                                        s03.h = i162;
                                        s03.n = z22;
                                        this.R.a = arrayList7;
                                        PhotoViewer.s0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, rx1Var);
                                        o92Var.h0.getClass();
                                        if (ChatAttachAlertPhotoLayout.k0()) {
                                        }
                                    } else if (o92Var.getSelectedItemsCount() > 1) {
                                        t17 t17Var = this.J.b;
                                        int indexOf4 = ((ArrayList) this.I.k.f).indexOf(t17Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o92Var.h0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i17)).getValue() == t17Var) {
                                                        this.c.put(t17Var, ((Map.Entry) arrayList8.get(i17)).getKey());
                                                        break;
                                                    }
                                                    i17++;
                                                }
                                            }
                                            m92 m92Var7 = this.I;
                                            ((ArrayList) m92Var7.k.f).remove(indexOf4);
                                            m92Var7.b(m92Var7.k, true);
                                            j();
                                            i(o92Var.h0, false);
                                            int i18 = this.S + 1;
                                            this.S = i18;
                                            o92Var.Q.k(0L, 82, t17Var, null, null, new n27((Object) this, (Object) m92Var7, (Object) t17Var, indexOf4, (byte) 15));
                                            postDelayed(new bf((Object) this, i18, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = o92Var.d0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    l92Var4 = null;
                                    this.J = l92Var4;
                                    this.H = 0L;
                                    o92Var.b0 = l92Var4;
                                    this.K = 0.0f;
                                }
                            }
                            z = true;
                            i = 1;
                            if (action != i || action == 3) {
                                this.H = 0L;
                                removeCallbacks(o1Var);
                                this.P = false;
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
                        this.H = 0L;
                        removeCallbacks(o1Var);
                        this.P = false;
                        if (!z) {
                        }
                        return z;
                    }
                    o92Var.S = x;
                    o92Var.T = y;
                    if (!this.P) {
                        this.P = true;
                        postDelayed(o1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.I = m92Var;
                    this.J = l92Var;
                    o92Var.S = x;
                    o92Var.T = y;
                    o92Var.b0 = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.H = elapsedRealtime;
                    an.i3(new zi2(this, elapsedRealtime, this.J, (byte) 18), ViewConfiguration.getLongPressTimeout());
                    invalidate();
                }
                z = true;
                i = 1;
                if (action != i) {
                }
                this.H = 0L;
                removeCallbacks(o1Var);
                this.P = false;
                if (!z) {
                }
                return z;
            }
        } else {
            f = 2.0f;
            m92Var2 = null;
        }
        l92Var2 = null;
        action = motionEvent.getAction();
        o1 o1Var2 = this.Q;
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
        this.H = 0L;
        removeCallbacks(o1Var2);
        this.P = false;
        if (!z) {
        }
        return z;
    }
}
