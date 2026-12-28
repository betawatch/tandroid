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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n72 extends ViewGroup {
    public long H;
    public m72 I;
    public l72 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final k72 R;
    public int S;
    public final /* synthetic */ o72 T;
    public final om1 a;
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
    public n72(o72 o72Var, Context context) {
        super(context);
        this.T = o72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = nm.M(16.0f);
        this.r = nm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 19);
        this.R = new k72(this);
        this.S = 0;
        setWillNotDraw(false);
        om1 om1Var = new om1(o72Var.M, context, true);
        this.a = om1Var;
        om1Var.setCustomText(ki6.M0(2131753913, null));
        addView(om1Var);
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
            ArrayList arrayList2 = (ArrayList) ((m72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    uu6 uu6Var = (uu6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(uu6Var)) {
                        Object obj = hashMap.get(uu6Var);
                        this.f.put(obj, uu6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == uu6Var) {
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
                                        if ((value2 instanceof uu6) && (str = ((uu6) value2).I) != null && uu6Var != null && str.equals(uu6Var.I)) {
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
        o72 o72Var = this.T;
        l72 l72Var = o72Var.b0;
        PointF pointF = this.O;
        if (l72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (o72Var.c0) {
            RectF e = l72Var.e(l72Var.c());
            RectF e2 = o72Var.b0.e(1.0f);
            pointF.x = nm.V1((e.width() / 2.0f) + e2.left, this.L, this.K / this.N);
            pointF.y = nm.V1((e.height() / 2.0f) + o72Var.b0.a.a + e2.top, this.M, this.K / this.N);
            return pointF;
        }
        RectF e3 = l72Var.e(l72Var.c());
        RectF e4 = o72Var.b0.e(1.0f);
        pointF.x = nm.V1((e3.width() / 2.0f) + e4.left, o72Var.S - ((o72Var.V - 0.5f) * o72Var.W), this.K);
        pointF.y = nm.V1((e3.height() / 2.0f) + o72Var.b0.a.a + e4.top, (o72Var.T - ((o72Var.U - 0.5f) * o72Var.a0)) + o72Var.e0, this.K);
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
            ArrayList arrayList2 = ((m72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                l72 l72Var = (l72) arrayList2.get(i2);
                oxa oxaVar = l72Var.s;
                if (oxaVar != null) {
                    oxaVar.b(l72Var.O.z);
                    l72Var.s = null;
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
            arrayList3.add((uu6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                m72 m72Var = new m72(this);
                m72Var.b(new i72(this.T, arrayList3), false);
                arrayList.add(m72Var);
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
            float a = ((m72) arrayList.get(i)).a() + f;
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
            i = (int) (((m72) arrayList.get(i2)).a() + i);
        }
        om1 om1Var = this.a;
        if (om1Var.getMeasuredHeight() <= 0) {
            om1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, TLObject.FLAG_30), -2147473649);
        }
        return om1Var.getMeasuredHeight() + i;
    }

    public final void f(m72 m72Var, uu6 uu6Var, int i) {
        ArrayList arrayList = (ArrayList) m72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), uu6Var);
        if (((ArrayList) m72Var.k.f).size() == 11) {
            uu6 uu6Var2 = (uu6) ((ArrayList) m72Var.k.f).get(10);
            ((ArrayList) m72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(m72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                m72 m72Var2 = i2 == arrayList2.size() ? null : (m72) arrayList2.get(i2);
                if (m72Var2 == null) {
                    m72 m72Var3 = new m72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(uu6Var2);
                    m72Var3.b(new i72(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(m72Var2, uu6Var2, 0);
                }
            }
        }
        m72Var.b(m72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            m72 m72Var = (m72) arrayList.get(i2);
            float a = m72Var.a();
            m72Var.a = f;
            m72Var.b = i;
            f += a;
            i += ((ArrayList) m72Var.k.f).size();
        }
    }

    public final void h() {
        o72 o72Var = this.T;
        ValueAnimator valueAnimator = o72Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        o72Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        o72Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new j72(this, (byte) 0));
        o72Var.d0.addListener(new sz0(this, (byte) 21));
        o72Var.d0.setDuration(200L);
        o72Var.d0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        g72 g72Var = chatAttachAlertPhotoLayout.V;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        q62 q62Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = q62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = q62Var.getChildAt(i);
                if (childAt instanceof lg8) {
                    int U = RecyclerView.U(childAt);
                    boolean z2 = g72Var.f;
                    boolean z3 = g72Var.d;
                    if (z2 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    lg8 lg8Var = (lg8) childAt;
                    if (v22Var.c2 != 0 || v22Var.L0) {
                        lg8Var.getCheckBox().setVisibility(8);
                    }
                    uu6 x0 = chatAttachAlertPhotoLayout.x0(U);
                    if (x0 != null) {
                        int i2 = x0.C;
                        lg8Var.h(x0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, U == g72Var.b() - 1, v22Var.r1);
                        if ((v22Var.n1 instanceof yv1) && v22Var.a3) {
                            lg8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            lg8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        v22 v22Var = this.T.d;
        int d = h50.d(45.0f, v22Var.k0 - v22Var.N0(), e);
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
            m72 m72Var = (m72) arrayList.get(i);
            if (((ArrayList) m72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) m72Var.k.f).size();
                m72 m72Var2 = (m72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) m72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((uu6) ((ArrayList) m72Var2.k.f).remove(0));
                }
                ((ArrayList) m72Var.k.f).addAll(arrayList2);
                m72Var.b(m72Var.k, true);
                m72Var2.b(m72Var2.k, true);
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
        l72 l72Var;
        float f3 = this.n;
        o72 o72Var = this.T;
        int computeVerticalScrollOffset = o72Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - o72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - o72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            m72 m72Var = (m72) arrayList2.get(i4);
            float a = m72Var.a();
            m72Var.a = f4;
            m72Var.b = i5;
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
                    i5 = ((ArrayList) m72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = m72Var.h;
            int i6 = m72Var.l;
            x97 x97Var = m72Var.x;
            n72 n72Var = m72Var.z;
            arrayList = arrayList2;
            float interpolation = m72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - m72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            o72 o72Var2 = n72Var.T;
            groupHeightUnit = o72Var2.getGroupHeightUnit();
            float previewScale = o72Var2.getPreviewScale() * nm.V1(m72Var.f, m72Var.d, interpolation) * n72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = o72Var2.getPreviewScale() * nm.V1(m72Var.g, m72Var.e, interpolation) * groupHeightUnit;
            if (x97Var != null) {
                f2 = 2.0f;
                m72Var.p = 0.0f;
                float width = n72Var.getWidth();
                float f7 = i6;
                m72Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                m72Var.o = (Math.max(f7, previewScale) + n72Var.getWidth()) / 2.0f;
                m72Var.q = Math.max(i6 << 1, previewScale2);
                m72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                x97Var.setBounds((int) m72Var.n, (int) m72Var.p, (int) m72Var.o, (int) m72Var.q);
                x97Var.setAlpha((int) ((m72Var.d <= 0.0f ? 1.0f - interpolation : m72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                x97Var.d(canvas, m72Var.y, null);
                m72Var.p += f7;
                m72Var.n += f7;
                m72Var.q -= f7;
                m72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            m72Var.r = m72Var.o - m72Var.n;
            m72Var.s = m72Var.q - m72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                l72 l72Var2 = (l72) arrayList3.get(i7);
                if (l72Var2 != null && (((l72Var = o72Var2.b0) == null || l72Var.b != l72Var2.b) && l72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = m72Var.w;
            RectF rectF = m72Var.t;
            long j = m72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (m72Var.u == null || m72Var.v != j) {
                    m72Var.v = j;
                    m72Var.u = new qfe(s7b.j1(false, ki6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, nm.o());
                }
                float M = nm.M(28.0f) + m72Var.u.c;
                float M2 = nm.M(32.0f);
                float f8 = m72Var.n;
                float f9 = m72Var.r;
                float f10 = f2;
                float x = mq1.x(f9, M, f10, f8);
                i = size;
                float f11 = m72Var.p;
                i2 = i4;
                float f12 = m72Var.s;
                i3 = i5;
                rectF.set(x, mq1.x(f12, M2, f10, f11), rh4.x(f9, M, f10, f8), rh4.x(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                qfe qfeVar = m72Var.u;
                float M3 = nm.M(14.0f) + (((m72Var.r / f10) + m72Var.n) - (M / f10));
                float f14 = m72Var.p + (m72Var.s / f10);
                f = a;
                qfeVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) m72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        om1 om1Var = this.a;
        om1Var.h0(f4, om1Var.getMeasuredHeight());
        if (om1Var.V()) {
            om1Var.D(canvas, true);
            om1Var.L(canvas, true);
        }
        om1Var.draw(canvas);
        canvas.restore();
        if (o72Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (o72Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        om1 om1Var = this.a;
        om1Var.layout(0, 0, om1Var.getMeasuredWidth(), om1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            v22 v22Var = this.T.d;
            this.s = h50.d(45.0f, v22Var.k0 - v22Var.N0(), e);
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
        m72 m72Var;
        l72 l72Var;
        float f;
        m72 m72Var2;
        l72 l72Var2;
        int action;
        boolean z;
        int i;
        l72 l72Var3;
        int i2;
        yv1 yv1Var;
        l72 l72Var4;
        i72 i72Var;
        ArrayList arrayList;
        int i3;
        int i4;
        l72 l72Var5;
        ValueAnimator valueAnimator;
        i72 i72Var2;
        int i5;
        int i6;
        int i7;
        float f2;
        o72 o72Var = this.T;
        v22 v22Var = o72Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i8 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i8 >= size) {
                m72Var = null;
                break;
            }
            m72Var = (m72) arrayList2.get(i8);
            float a = m72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i8++;
        }
        if (m72Var != null) {
            ArrayList arrayList3 = m72Var.h;
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                l72Var = (l72) arrayList3.get(i9);
                if (l72Var != null && l72Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        l72Var = null;
        l72 l72Var6 = o72Var.b0;
        if (l72Var6 != null) {
            RectF e = l72Var6.e(l72Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i10 = 0;
            m72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i10 < size) {
                m72 m72Var3 = (m72) arrayList2.get(i10);
                float a2 = m72Var3.a() + f6;
                int i11 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            m72Var2 = m72Var3;
                        }
                    }
                }
                i10++;
                f6 = a2;
                size = i11;
            }
            if (m72Var2 != null) {
                ArrayList arrayList4 = m72Var2.h;
                int size3 = arrayList4.size();
                int i12 = 0;
                l72Var2 = null;
                float f9 = 0.0f;
                while (i12 < size3) {
                    l72 l72Var7 = (l72) arrayList4.get(i12);
                    ArrayList arrayList5 = arrayList4;
                    if (l72Var7 == null || l72Var7 == o72Var.b0) {
                        i5 = size3;
                    } else {
                        i5 = size3;
                        if (((ArrayList) m72Var2.k.f).contains(l72Var7.b)) {
                            RectF b2 = l72Var7.b();
                            int i13 = l72Var7.i;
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
                            if ((l72Var7.i & 8) > 0) {
                                b2.bottom = m72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i6 = i12;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    l72Var2 = l72Var7;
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
                if (action == 0 || o72Var.b0 != null || o72Var.N.M1 || (((valueAnimator = o72Var.d0) != null && valueAnimator.isRunning()) || m72Var == null || l72Var == null || (i72Var2 = m72Var.k) == null || !((ArrayList) i72Var2.f).contains(l72Var.b))) {
                    if (action == 2 || o72Var.b0 == null || o72Var.c0) {
                        if (action == 1) {
                            l72 l72Var8 = o72Var.b0;
                            if (l72Var8 != null) {
                                if (m72Var == null || l72Var == null || l72Var == l72Var8) {
                                    if (m72Var2 == null || l72Var2 == null || l72Var2 == l72Var8 || l72Var2.b == l72Var8.b) {
                                        m72Var = null;
                                        l72Var = null;
                                    } else {
                                        m72Var = m72Var2;
                                        l72Var = l72Var2;
                                    }
                                }
                                if (m72Var != null) {
                                    ArrayList arrayList6 = m72Var.h;
                                    if (l72Var != null && l72Var != l72Var8) {
                                        int indexOf = ((ArrayList) l72Var8.a.k.f).indexOf(l72Var8.b);
                                        int indexOf2 = ((ArrayList) m72Var.k.f).indexOf(l72Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) o72Var.b0.a.k.f).remove(indexOf);
                                            m72 m72Var4 = o72Var.b0.a;
                                            m72Var4.b(m72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(m72Var) > arrayList2.indexOf(o72Var.b0.a)) {
                                                indexOf2++;
                                            }
                                            f(m72Var, o72Var.b0.b, indexOf2);
                                            if (o72Var.b0.a != m72Var) {
                                                int size4 = arrayList6.size();
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= size4) {
                                                        l72Var5 = null;
                                                        break;
                                                    }
                                                    l72Var5 = (l72) arrayList6.get(i14);
                                                    if (l72Var5.b == o72Var.b0.b) {
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (l72Var5 != null) {
                                                    g();
                                                    l72 l72Var9 = o72Var.b0;
                                                    m72 m72Var5 = l72Var5.O;
                                                    float f10 = l72Var9.j;
                                                    RectF rectF2 = l72Var9.g;
                                                    l72Var5.j = nm.V1(f10, l72Var9.k, l72Var9.c());
                                                    if (l72Var5.f == null) {
                                                        l72Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = l72Var5.f;
                                                    RectF rectF5 = l72Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        nm.Z1(l72Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = l72Var9.f;
                                                    if (rectF6 != null) {
                                                        nm.Z1(l72Var9.c(), rectF6, rectF2, l72Var5.f);
                                                        l72Var5.f.set(rectF3.centerX() - (((l72Var5.f.width() / f) * l72Var9.a.r) / m72Var5.r), rectF3.centerY() - (((l72Var5.f.height() / f) * l72Var9.a.s) / m72Var5.s), (((l72Var5.f.width() / f) * l72Var9.a.r) / m72Var5.r) + rectF3.centerX(), (((l72Var5.f.height() / f) * l72Var9.a.s) / m72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        l72Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * l72Var9.a.r) / m72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * l72Var9.a.s) / m72Var5.s), (((rectF2.width() / f) * l72Var9.a.r) / m72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * l72Var9.a.s) / m72Var5.s) + rectF3.centerY());
                                                    }
                                                    l72Var5.j = nm.V1(l72Var5.j, l72Var5.k, l72Var5.c());
                                                    l72Var5.h = SystemClock.elapsedRealtime();
                                                    o72Var.b0 = l72Var5;
                                                    l72Var5.a = m72Var;
                                                    l72Var5.j = 1.0f;
                                                    l72Var5.k = 1.0f;
                                                    g();
                                                    i4 = 7;
                                                    i3 = 2;
                                                    o72Var.performHapticFeedback(i4, i3);
                                                    j();
                                                    i(o72Var.h0, false);
                                                }
                                            }
                                        }
                                        i3 = 2;
                                        i4 = 7;
                                        o72Var.performHapticFeedback(i4, i3);
                                        j();
                                        i(o72Var.h0, false);
                                    }
                                }
                                h();
                            } else if (l72Var8 == null && (l72Var3 = this.J) != null && this.I != null) {
                                if (l72Var3.e && l72Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    l72Var3.m = x2;
                                    l72Var3.n = y2;
                                    RectF b3 = l72Var3.b();
                                    l72Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) trh.a(l72Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(h63.j);
                                    duration.addUpdateListener(new ht1(l72Var3, (byte) 7));
                                    duration.addListener(new sz0(l72Var3, (byte) 22));
                                    duration.start();
                                } else {
                                    RectF b4 = l72Var3.b();
                                    RectF rectF7 = nm.P;
                                    float M = b4.right - nm.M(36.4f);
                                    float f11 = this.I.p + b4.top;
                                    rectF7.set(M, f11, b4.right, nm.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.J.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i15 = 0; i15 < size5; i15++) {
                                            m72 m72Var6 = (m72) arrayList2.get(i15);
                                            if (m72Var6 != null && (i72Var = m72Var6.k) != null && (arrayList = (ArrayList) i72Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.J.b);
                                        byte b5 = v22Var.c2;
                                        e eVar = v22Var.n1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof yv1) {
                                            yv1Var = (yv1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.R();
                                            }
                                            if (!v22Var.g3.a0()) {
                                                nm.x1(eVar.getFragmentView().findFocus());
                                                v22Var.j(v22Var.b.findFocus());
                                            }
                                            PhotoViewer.s0().U1(null, eVar, o72Var.c);
                                            PhotoViewer.s0().V1(v22Var);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            int i16 = v22Var.Z2;
                                            boolean z2 = v22Var.a3;
                                            s0.h = i16;
                                            s0.n = z2;
                                            this.R.a = arrayList7;
                                            PhotoViewer.s0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, yv1Var);
                                            o72Var.h0.getClass();
                                            if (ChatAttachAlertPhotoLayout.k0()) {
                                                PhotoViewer s02 = PhotoViewer.s0();
                                                Editable text = v22Var.j0().getText();
                                                s02.z7 = true;
                                                s02.A7 = text;
                                                l72Var4 = null;
                                                s02.K1(null, text, false, false);
                                                s02.F2(null);
                                                this.J = l72Var4;
                                                this.H = 0L;
                                                o72Var.b0 = l72Var4;
                                                this.K = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        yv1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!v22Var.g3.a0()) {
                                        }
                                        PhotoViewer.s0().U1(null, eVar, o72Var.c);
                                        PhotoViewer.s0().V1(v22Var);
                                        PhotoViewer s03 = PhotoViewer.s0();
                                        int i162 = v22Var.Z2;
                                        boolean z22 = v22Var.a3;
                                        s03.h = i162;
                                        s03.n = z22;
                                        this.R.a = arrayList7;
                                        PhotoViewer.s0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, yv1Var);
                                        o72Var.h0.getClass();
                                        if (ChatAttachAlertPhotoLayout.k0()) {
                                        }
                                    } else if (o72Var.getSelectedItemsCount() > 1) {
                                        uu6 uu6Var = this.J.b;
                                        int indexOf4 = ((ArrayList) this.I.k.f).indexOf(uu6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o72Var.h0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i17)).getValue() == uu6Var) {
                                                        this.c.put(uu6Var, ((Map.Entry) arrayList8.get(i17)).getKey());
                                                        break;
                                                    }
                                                    i17++;
                                                }
                                            }
                                            m72 m72Var7 = this.I;
                                            ((ArrayList) m72Var7.k.f).remove(indexOf4);
                                            m72Var7.b(m72Var7.k, true);
                                            j();
                                            i(o72Var.h0, false);
                                            int i18 = this.S + 1;
                                            this.S = i18;
                                            o72Var.Q.k(0L, 82, uu6Var, null, null, new qv6((Object) this, (Object) m72Var7, (Object) uu6Var, indexOf4, (byte) 15));
                                            postDelayed(new xe((Object) this, i18, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = o72Var.d0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    l72Var4 = null;
                                    this.J = l72Var4;
                                    this.H = 0L;
                                    o72Var.b0 = l72Var4;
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
                    o72Var.S = x;
                    o72Var.T = y;
                    if (!this.P) {
                        this.P = true;
                        postDelayed(o1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.I = m72Var;
                    this.J = l72Var;
                    o72Var.S = x;
                    o72Var.T = y;
                    o72Var.b0 = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.H = elapsedRealtime;
                    nm.i3(new ng2(this, elapsedRealtime, this.J, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            m72Var2 = null;
        }
        l72Var2 = null;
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
