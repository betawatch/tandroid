// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g2a extends p1a {
    public static Paint s0;
    public static Paint t0;
    public final boolean c0;
    public final ArrayList d0;
    public final int e0;
    public final int f0;
    public int g0;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public float l0;
    public int m0;
    public int n0;
    public int o0;
    public VelocityTracker p0;
    public ValueAnimator q0;
    private final Path r0;

    public g2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockSlideshow pageblockslideshow, boolean z) {
        super(t2aVar, rect, i);
        this.d0 = new ArrayList();
        this.r0 = new Path();
        this.c0 = z;
        for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
            TL_iv.PageBlock pageBlock = pageblockslideshow.items.get(i2);
            j1a j1aVar = pageBlock instanceof TL_iv.pageBlockPhoto ? new j1a(t2aVar, (TL_iv.pageBlockPhoto) pageBlock) : pageBlock instanceof TL_iv.pageBlockVideo ? new j1a(t2aVar, (TL_iv.pageBlockVideo) pageBlock) : null;
            if (j1aVar != null) {
                this.d0.add(j1aVar);
            }
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            this.f0 = 0;
            this.e0 = 0;
            return;
        }
        this.e0 = this.c;
        int size = arrayList.size();
        int i3 = 0;
        float f = 0.0f;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            float f2 = ((j1a) obj).I;
            if (f2 <= 0.0f) {
                f2 = 1.0f;
            }
            f += f2;
        }
        int max = (int) (this.e0 / Math.max(0.5f, f / arrayList.size()));
        Point point = cn.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        this.f0 = max > max2 ? max2 : max;
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            ((j1a) obj2).l(0, 0, this.e0, this.f0);
        }
    }

    @Override // p1a
    public final void B(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = rect2.left;
        int i3 = ((int) this.S) + rect2.top;
        rect.set(i2, i3, this.e0 + i2, this.f0 + i3);
    }

    @Override // p1a
    public final int C() {
        return !this.d0.isEmpty() ? 1 : 0;
    }

    @Override // p1a
    public final CharSequence E(int i) {
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return null;
        }
        int max = Math.max(0, Math.min(this.g0, arrayList.size() - 1));
        return TextUtils.concat(((j1a) arrayList.get(max)).f(), ", ", xo6.a0(null, null, 2131747391, Integer.valueOf(max + 1), Integer.valueOf(arrayList.size())));
    }

    @Override // p1a
    public final int J() {
        return this.f0;
    }

    @Override // p1a
    public final int K() {
        return L();
    }

    @Override // p1a
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override // p1a
    public final boolean Q() {
        if (this.i0) {
            return true;
        }
        ValueAnimator valueAnimator = this.q0;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // p1a
    public final void U() {
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j1a j1aVar = (j1a) obj;
            View view = this.b0;
            j1aVar.W = view;
            ImageReceiver imageReceiver = j1aVar.c;
            imageReceiver.o0(view);
            imageReceiver.H();
            ImageReceiver imageReceiver2 = j1aVar.d;
            imageReceiver2.o0(view);
            imageReceiver2.H();
            j1aVar.d(view);
            j1aVar.m(view, false);
        }
    }

    @Override // p1a
    public final boolean V(int i, View view) {
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return false;
        }
        return ((j1a) arrayList.get(Math.max(0, Math.min(this.g0, arrayList.size() - 1)))).j(view);
    }

    @Override // p1a
    public final void W() {
        int i = 0;
        b0(false);
        this.i0 = false;
        this.j0 = false;
        VelocityTracker velocityTracker = this.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.p0 = null;
        }
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j1a j1aVar = (j1a) obj;
            j1aVar.c.J();
            j1aVar.d.J();
            j1aVar.e = null;
            ix3.q(j1aVar.a.a).v(j1aVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017d  */
    @Override // p1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int M;
        int i6;
        int i7;
        int size;
        int i8;
        float i9;
        int i10;
        ArrayList arrayList;
        int i11;
        int i12;
        float f3;
        float f4;
        j1a j1aVar;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = this.d0;
        if (arrayList2.isEmpty()) {
            return;
        }
        if (t0 == null) {
            Paint paint = new Paint(1);
            t0 = paint;
            paint.setColor(251658240);
        }
        boolean R = R();
        int M2 = cn.M(2.0f);
        t2a t2aVar = this.a;
        int i13 = (R || t2aVar.C()) ? 0 : t2aVar.S - M2;
        int i14 = (R || t2aVar.C()) ? 0 : t2aVar.T - M2;
        int i15 = this.e0;
        int i16 = i15 + i13 + i14;
        canvas2.save();
        int i17 = this.f0;
        if (R) {
            M = cn.M(8.0f);
            this.r0.rewind();
            f = 2.0f;
            f2 = 3.0f;
            float f5 = M;
            this.r0.addRoundRect(0.0f, 0.0f, i15, i17, f5, f5, Path.Direction.CW);
            canvas2.clipPath(this.r0);
        } else {
            f = 2.0f;
            f2 = 3.0f;
            if (!t2aVar.C()) {
                if (this.c0) {
                    int i18 = yxa.U0;
                    int M3 = i18 > 2 ? cn.M(i18 - 2) : cn.M(i18);
                    int min = Math.min(cn.M(3.0f), M3);
                    i3 = ((t2aVar.D() || !t2aVar.F()) && !t2aVar.A()) ? M3 : min;
                    if ((t2aVar.D() && t2aVar.F()) || t2aVar.A()) {
                        M3 = min;
                    }
                    float f6 = i3;
                    float f7 = M3;
                    i = 1;
                    float f8 = min;
                    this.r0.rewind();
                    this.r0.addRoundRect(-i13, 0.0f, i15 + i14, i17, new float[]{f6, f6, f7, f7, f8, f8, f8, f8}, Path.Direction.CW);
                    canvas2.clipPath(this.r0);
                    i2 = M3;
                    i4 = min;
                    i5 = i4;
                } else {
                    i = 1;
                    canvas2.clipRect(-i13, 0, t2aVar.C + i14, i17);
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                }
                i6 = this.g0;
                float f9 = 0.0f;
                if ((i6 == 0 && this.h0 < 0.0f) || (i6 == arrayList2.size() - 1 && this.h0 > 0.0f)) {
                    canvas2.drawColor(l8c.q1(0.2f, l8c.u0(t2aVar.D() ? l8c.Nb : l8c.Hd, t2aVar.D)));
                }
                float f10 = i16;
                float f11 = (-this.h0) * f10;
                i7 = this.g0 - 1;
                while (i7 <= this.g0 + 1) {
                    if (i7 < 0 || i7 >= arrayList2.size()) {
                        i10 = i7;
                        arrayList = arrayList2;
                        i11 = i2;
                        i12 = i3;
                        f3 = f9;
                        f4 = f10;
                    } else {
                        j1a j1aVar2 = (j1a) arrayList2.get(i7);
                        canvas2.save();
                        canvas2.translate(((i7 - this.g0) * i16) + f11, f9);
                        ImageReceiver imageReceiver = j1aVar2.c;
                        ImageReceiver imageReceiver2 = j1aVar2.c;
                        arrayList = arrayList2;
                        i11 = i2;
                        i12 = i3;
                        imageReceiver.q0(i7 == 0 ? i3 : 0, i7 == arrayList2.size() + (-1) ? i2 : 0, i7 == arrayList.size() + (-1) ? i4 : 0, i7 == 0 ? i5 : 0);
                        j1aVar2.d.q0(i7 == 0 ? i12 : 0, i7 == arrayList.size() + (-1) ? i11 : 0, i7 == arrayList.size() + (-1) ? i4 : 0, i7 == 0 ? i5 : 0);
                        float f12 = -i13;
                        f3 = 0.0f;
                        imageReceiver2.h0(f12, 0.0f, f10, i17);
                        if (imageReceiver2.A() && imageReceiver2.l1 == 1.0f) {
                            canvas2 = canvas;
                            i10 = i7;
                            f4 = f10;
                            j1aVar = j1aVar2;
                        } else {
                            j1aVar = j1aVar2;
                            f4 = f10;
                            i10 = i7;
                            canvas2 = canvas;
                            canvas2.drawRect(f12, 0.0f, i16 + i14, i17, t0);
                        }
                        j1aVar.c(canvas2);
                        canvas2.restore();
                    }
                    i7 = i10 + 1;
                    f9 = f3;
                    f10 = f4;
                    i3 = i12;
                    arrayList2 = arrayList;
                    i2 = i11;
                }
                ArrayList arrayList3 = arrayList2;
                float f13 = f9;
                canvas2.restore();
                size = arrayList3.size();
                i8 = i;
                if (size > i8) {
                    if (s0 == null) {
                        Paint paint2 = new Paint(i8);
                        s0 = paint2;
                        paint2.setColor(-1);
                        s0.setShadowLayer(cn.O(f2), f13, cn.O(1.0f), TLObject.FLAG_31);
                    }
                    float M4 = cn.M(5.0f) + (i17 - cn.M(23.0f));
                    int M5 = cn.M(4.0f) + dg9.y(6.0f, size - 1, cn.M(7.0f) * size);
                    float f14 = this.g0 + this.h0;
                    if (M5 < i16) {
                        i9 = (i16 - M5) / f;
                    } else {
                        float M6 = cn.M(4.0f);
                        int M7 = cn.M(13.0f);
                        i9 = M6 - (Utilities.i(f14 - (((i16 - cn.M(8.0f)) / 2) / M7), Math.max(0, (size - (r10 << 1)) - 1), f13) * M7);
                    }
                    canvas2.save();
                    canvas2.clipRect(0, i17 - cn.M(23.0f), i16, i17);
                    for (int i19 = 0; i19 < size; i19++) {
                        float max = Math.max(f13, 1.0f - Math.abs(i19 - f14));
                        s0.setAlpha((int) ((max * 95.0f) + 160.0f));
                        canvas2.drawCircle(cn.M(4.0f) + i9 + (cn.M(13.0f) * i19), M4, (cn.M(1.0f) * max) + cn.M(f), s0);
                    }
                    canvas2.restore();
                    return;
                }
                return;
            }
            M = cn.M(12.0f);
            this.r0.rewind();
            float f15 = M;
            this.r0.addRoundRect(0.0f, 0.0f, i15, i17, f15, f15, Path.Direction.CW);
            canvas2.clipPath(this.r0);
        }
        i3 = M;
        i4 = i3;
        i5 = i4;
        i = 1;
        i2 = i5;
        i6 = this.g0;
        float f92 = 0.0f;
        if (i6 == 0) {
            canvas2.drawColor(l8c.q1(0.2f, l8c.u0(t2aVar.D() ? l8c.Nb : l8c.Hd, t2aVar.D)));
            float f102 = i16;
            float f112 = (-this.h0) * f102;
            i7 = this.g0 - 1;
            while (i7 <= this.g0 + 1) {
            }
            ArrayList arrayList32 = arrayList2;
            float f132 = f92;
            canvas2.restore();
            size = arrayList32.size();
            i8 = i;
            if (size > i8) {
            }
        }
        canvas2.drawColor(l8c.q1(0.2f, l8c.u0(t2aVar.D() ? l8c.Nb : l8c.Hd, t2aVar.D)));
        float f1022 = i16;
        float f1122 = (-this.h0) * f1022;
        i7 = this.g0 - 1;
        while (i7 <= this.g0 + 1) {
        }
        ArrayList arrayList322 = arrayList2;
        float f1322 = f92;
        canvas2.restore();
        size = arrayList322.size();
        i8 = i;
        if (size > i8) {
        }
    }

    @Override // p1a
    public final boolean Z(MotionEvent motionEvent) {
        boolean k;
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        ArrayList arrayList = this.d0;
        try {
            if (actionMasked == 0) {
                if (this.m0 == 0 && (view = this.b0) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.m0 = viewConfiguration.getScaledTouchSlop();
                    this.n0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.o0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                this.k0 = motionEvent.getX();
                this.l0 = motionEvent.getY();
                this.i0 = false;
                this.j0 = false;
                VelocityTracker velocityTracker2 = this.p0;
                if (velocityTracker2 == null) {
                    this.p0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.p0.addMovement(motionEvent);
                b0(true);
                ValueAnimator valueAnimator = this.q0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.q0 = null;
                }
                int i = this.g0;
                if (i >= 0 && i < arrayList.size()) {
                    ((j1a) arrayList.get(this.g0)).k(this.b0, motionEvent);
                }
            } else {
                float f = 0.0f;
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z = this.j0;
                        this.j0 = false;
                        if (!z && actionMasked == 1 && (velocityTracker = this.p0) != null) {
                            velocityTracker.addMovement(motionEvent);
                            this.p0.computeCurrentVelocity(1000, this.o0);
                            float xVelocity = this.p0.getXVelocity();
                            float yVelocity = this.p0.getYVelocity();
                            if (Math.abs(xVelocity) >= this.n0 && Math.abs(xVelocity) > Math.abs(yVelocity)) {
                                f = xVelocity;
                            }
                        }
                        VelocityTracker velocityTracker3 = this.p0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.p0 = null;
                        }
                        b0(false);
                        if (!z) {
                            if (this.i0) {
                                this.i0 = false;
                                j0(f);
                            } else {
                                int i2 = this.g0;
                                if (i2 >= 0 && i2 < arrayList.size()) {
                                    k = ((j1a) arrayList.get(this.g0)).k(this.b0, motionEvent);
                                    return k;
                                }
                            }
                        }
                    }
                    return false;
                }
                if (!this.j0) {
                    VelocityTracker velocityTracker4 = this.p0;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - this.k0;
                    float y = motionEvent.getY() - this.l0;
                    if (this.i0 || Math.abs(y) <= this.m0 || Math.abs(y) <= Math.abs(x)) {
                        if (!this.i0 && Math.abs(x) > this.m0 && Math.abs(x) > Math.abs(y)) {
                            this.i0 = true;
                            int i3 = this.g0;
                            if (i3 >= 0 && i3 < arrayList.size()) {
                                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                                obtain.setAction(3);
                                ((j1a) arrayList.get(this.g0)).k(this.b0, obtain);
                                obtain.recycle();
                            }
                        }
                        if (!this.i0) {
                            int i4 = this.g0;
                            if (i4 >= 0 && i4 < arrayList.size()) {
                                k = ((j1a) arrayList.get(this.g0)).k(this.b0, motionEvent);
                                return k;
                            }
                            return false;
                        }
                        float f2 = (-x) / this.e0;
                        int i5 = this.g0;
                        if (i5 == 0 && f2 < 0.0f) {
                            f2 *= 0.3f;
                        }
                        if (i5 == arrayList.size() - 1 && f2 > 0.0f) {
                            f2 *= 0.3f;
                        }
                        this.h0 = f2;
                        View view2 = this.b0;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                    } else {
                        this.j0 = true;
                        int i6 = this.g0;
                        if (i6 >= 0 && i6 < arrayList.size()) {
                            MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                            obtain2.setAction(3);
                            ((j1a) arrayList.get(this.g0)).k(this.b0, obtain2);
                            obtain2.recycle();
                        }
                        b0(false);
                    }
                }
            }
            return true;
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    public final void j0(float f) {
        int i;
        ArrayList arrayList = this.d0;
        if (f >= 0.0f || this.g0 >= arrayList.size() - 1) {
            i = -1;
            if (f <= 0.0f || this.g0 <= 0) {
                if (this.h0 <= 0.5f || this.g0 >= arrayList.size() - 1) {
                    if (this.h0 >= -0.5f || this.g0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i2 = i + this.g0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, i2 - r7);
            this.q0 = ofFloat;
            ofFloat.setDuration(420L);
            this.q0.setInterpolator(m93.h);
            this.q0.addUpdateListener(new f99(this, (byte) 17));
            this.q0.addListener(new fp(this, i2, (byte) 10));
            this.q0.start();
        }
        i = 1;
        int i22 = i + this.g0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.h0, i22 - r7);
        this.q0 = ofFloat2;
        ofFloat2.setDuration(420L);
        this.q0.setInterpolator(m93.h);
        this.q0.addUpdateListener(new f99(this, (byte) 17));
        this.q0.addListener(new fp(this, i22, (byte) 10));
        this.q0.start();
    }
}
