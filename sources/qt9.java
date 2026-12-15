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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qt9 extends zs9 {
    public static Paint p0;
    public static Paint q0;
    public final boolean Z;
    public final ArrayList a0;
    public final int b0;
    public final int c0;
    public int d0;
    public float e0;
    public boolean f0;
    public boolean g0;
    public float h0;
    public float i0;
    public int j0;
    public int k0;
    public int l0;
    public VelocityTracker m0;
    public ValueAnimator n0;
    private final Path o0;

    public qt9(du9 du9Var, Rect rect, int i, TL_iv.pageBlockSlideshow pageblockslideshow, boolean z) {
        super(du9Var, rect, i);
        this.a0 = new ArrayList();
        this.o0 = new Path();
        this.Z = z;
        for (int i2 = 0; i2 < pageblockslideshow.items.size(); i2++) {
            TL_iv.PageBlock pageBlock = pageblockslideshow.items.get(i2);
            ts9 ts9Var = pageBlock instanceof TL_iv.pageBlockPhoto ? new ts9(du9Var, (TL_iv.pageBlockPhoto) pageBlock) : pageBlock instanceof TL_iv.pageBlockVideo ? new ts9(du9Var, (TL_iv.pageBlockVideo) pageBlock) : null;
            if (ts9Var != null) {
                this.a0.add(ts9Var);
            }
        }
        ArrayList arrayList = this.a0;
        if (arrayList.isEmpty()) {
            this.c0 = 0;
            this.b0 = 0;
            return;
        }
        this.b0 = this.c;
        int size = arrayList.size();
        int i3 = 0;
        float f = 0.0f;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            float f2 = ((ts9) obj).F;
            if (f2 <= 0.0f) {
                f2 = 1.0f;
            }
            f += f2;
        }
        int max = (int) (this.b0 / Math.max(0.5f, f / arrayList.size()));
        Point point = bm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        this.c0 = max > max2 ? max2 : max;
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            ((ts9) obj2).l(0, 0, this.b0, this.c0);
        }
    }

    @Override // zs9
    public final void B(int i, Rect rect) {
        Rect rect2 = this.b;
        int i2 = rect2.left;
        int i3 = ((int) this.P) + rect2.top;
        rect.set(i2, i3, this.b0 + i2, this.c0 + i3);
    }

    @Override // zs9
    public final int D() {
        return !this.a0.isEmpty() ? 1 : 0;
    }

    @Override // zs9
    public final CharSequence F(int i) {
        ArrayList arrayList = this.a0;
        if (arrayList.isEmpty()) {
            return null;
        }
        int max = Math.max(0, Math.min(this.d0, arrayList.size() - 1));
        return TextUtils.concat(((ts9) arrayList.get(max)).f(), ", ", ii6.a0(null, null, 2131747471, Integer.valueOf(max + 1), Integer.valueOf(arrayList.size())));
    }

    @Override // zs9
    public final int J() {
        return this.c0;
    }

    @Override // zs9
    public final int K() {
        return L();
    }

    @Override // zs9
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override // zs9
    public final boolean R() {
        if (this.f0) {
            return true;
        }
        ValueAnimator valueAnimator = this.n0;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // zs9
    public final void U() {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ts9 ts9Var = (ts9) obj;
            View view = this.Y;
            ts9Var.T = view;
            ImageReceiver imageReceiver = ts9Var.c;
            imageReceiver.p0(view);
            imageReceiver.I();
            ImageReceiver imageReceiver2 = ts9Var.d;
            imageReceiver2.p0(view);
            imageReceiver2.I();
            ts9Var.d(view);
            ts9Var.n(view, false);
        }
    }

    @Override // zs9
    public final boolean V(int i, View view) {
        ArrayList arrayList = this.a0;
        if (arrayList.isEmpty()) {
            return false;
        }
        return ((ts9) arrayList.get(Math.max(0, Math.min(this.d0, arrayList.size() - 1)))).j(view);
    }

    @Override // zs9
    public final void W() {
        int i = 0;
        b0(false);
        this.f0 = false;
        this.g0 = false;
        VelocityTracker velocityTracker = this.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.m0 = null;
        }
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ts9 ts9Var = (ts9) obj;
            ts9Var.c.K();
            ts9Var.d.K();
            ts9Var.e = null;
            lt3.q(ts9Var.a.a).v(ts9Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017d  */
    @Override // zs9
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
        ts9 ts9Var;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = this.a0;
        if (arrayList2.isEmpty()) {
            return;
        }
        if (q0 == null) {
            Paint paint = new Paint(1);
            q0 = paint;
            paint.setColor(251658240);
        }
        boolean S = S();
        int M2 = bm.M(2.0f);
        du9 du9Var = this.a;
        int i13 = (S || du9Var.C()) ? 0 : du9Var.S - M2;
        int i14 = (S || du9Var.C()) ? 0 : du9Var.T - M2;
        int i15 = this.b0;
        int i16 = i15 + i13 + i14;
        canvas2.save();
        int i17 = this.c0;
        if (S) {
            M = bm.M(8.0f);
            this.o0.rewind();
            f = 2.0f;
            f2 = 3.0f;
            float f5 = M;
            this.o0.addRoundRect(0.0f, 0.0f, i15, i17, f5, f5, Path.Direction.CW);
            canvas2.clipPath(this.o0);
        } else {
            f = 2.0f;
            f2 = 3.0f;
            if (!du9Var.C()) {
                if (this.Z) {
                    int i18 = hoa.U0;
                    int M3 = i18 > 2 ? bm.M(i18 - 2) : bm.M(i18);
                    int min = Math.min(bm.M(3.0f), M3);
                    i3 = ((du9Var.D() || !du9Var.F()) && !du9Var.A()) ? M3 : min;
                    if ((du9Var.D() && du9Var.F()) || du9Var.A()) {
                        M3 = min;
                    }
                    float f6 = i3;
                    float f7 = M3;
                    i = 1;
                    float f8 = min;
                    this.o0.rewind();
                    this.o0.addRoundRect(-i13, 0.0f, i15 + i14, i17, new float[]{f6, f6, f7, f7, f8, f8, f8, f8}, Path.Direction.CW);
                    canvas2.clipPath(this.o0);
                    i2 = M3;
                    i4 = min;
                    i5 = i4;
                } else {
                    i = 1;
                    canvas2.clipRect(-i13, 0, du9Var.C + i14, i17);
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                }
                i6 = this.d0;
                float f9 = 0.0f;
                if ((i6 == 0 && this.e0 < 0.0f) || (i6 == arrayList2.size() - 1 && this.e0 > 0.0f)) {
                    canvas2.drawColor(eyb.p1(0.2f, eyb.u0(du9Var.D() ? eyb.Nb : eyb.Hd, du9Var.D)));
                }
                float f10 = i16;
                float f11 = (-this.e0) * f10;
                i7 = this.d0 - 1;
                while (i7 <= this.d0 + 1) {
                    if (i7 < 0 || i7 >= arrayList2.size()) {
                        i10 = i7;
                        arrayList = arrayList2;
                        i11 = i2;
                        i12 = i3;
                        f3 = f9;
                        f4 = f10;
                    } else {
                        ts9 ts9Var2 = (ts9) arrayList2.get(i7);
                        canvas2.save();
                        canvas2.translate(((i7 - this.d0) * i16) + f11, f9);
                        ImageReceiver imageReceiver = ts9Var2.c;
                        ImageReceiver imageReceiver2 = ts9Var2.c;
                        arrayList = arrayList2;
                        i11 = i2;
                        i12 = i3;
                        imageReceiver.r0(i7 == 0 ? i3 : 0, i7 == arrayList2.size() + (-1) ? i2 : 0, i7 == arrayList.size() + (-1) ? i4 : 0, i7 == 0 ? i5 : 0);
                        ts9Var2.d.r0(i7 == 0 ? i12 : 0, i7 == arrayList.size() + (-1) ? i11 : 0, i7 == arrayList.size() + (-1) ? i4 : 0, i7 == 0 ? i5 : 0);
                        float f12 = -i13;
                        f3 = 0.0f;
                        imageReceiver2.i0(f12, 0.0f, f10, i17);
                        if (imageReceiver2.B() && imageReceiver2.i1 == 1.0f) {
                            canvas2 = canvas;
                            i10 = i7;
                            f4 = f10;
                            ts9Var = ts9Var2;
                        } else {
                            ts9Var = ts9Var2;
                            f4 = f10;
                            i10 = i7;
                            canvas2 = canvas;
                            canvas2.drawRect(f12, 0.0f, i16 + i14, i17, q0);
                        }
                        ts9Var.c(canvas2);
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
                    if (p0 == null) {
                        Paint paint2 = new Paint(i8);
                        p0 = paint2;
                        paint2.setColor(-1);
                        p0.setShadowLayer(bm.O(f2), f13, bm.O(1.0f), TLObject.FLAG_31);
                    }
                    float M4 = bm.M(5.0f) + (i17 - bm.M(23.0f));
                    int M5 = bm.M(4.0f) + qs9.x(6.0f, size - 1, bm.M(7.0f) * size);
                    float f14 = this.d0 + this.e0;
                    if (M5 < i16) {
                        i9 = (i16 - M5) / f;
                    } else {
                        float M6 = bm.M(4.0f);
                        int M7 = bm.M(13.0f);
                        i9 = M6 - (Utilities.i(f14 - (((i16 - bm.M(8.0f)) / 2) / M7), Math.max(0, (size - (r10 << 1)) - 1), f13) * M7);
                    }
                    canvas2.save();
                    canvas2.clipRect(0, i17 - bm.M(23.0f), i16, i17);
                    for (int i19 = 0; i19 < size; i19++) {
                        float max = Math.max(f13, 1.0f - Math.abs(i19 - f14));
                        p0.setAlpha((int) ((max * 95.0f) + 160.0f));
                        canvas2.drawCircle(bm.M(4.0f) + i9 + (bm.M(13.0f) * i19), M4, (bm.M(1.0f) * max) + bm.M(f), p0);
                    }
                    canvas2.restore();
                    return;
                }
                return;
            }
            M = bm.M(12.0f);
            this.o0.rewind();
            float f15 = M;
            this.o0.addRoundRect(0.0f, 0.0f, i15, i17, f15, f15, Path.Direction.CW);
            canvas2.clipPath(this.o0);
        }
        i3 = M;
        i4 = i3;
        i5 = i4;
        i = 1;
        i2 = i5;
        i6 = this.d0;
        float f92 = 0.0f;
        if (i6 == 0) {
            canvas2.drawColor(eyb.p1(0.2f, eyb.u0(du9Var.D() ? eyb.Nb : eyb.Hd, du9Var.D)));
            float f102 = i16;
            float f112 = (-this.e0) * f102;
            i7 = this.d0 - 1;
            while (i7 <= this.d0 + 1) {
            }
            ArrayList arrayList32 = arrayList2;
            float f132 = f92;
            canvas2.restore();
            size = arrayList32.size();
            i8 = i;
            if (size > i8) {
            }
        }
        canvas2.drawColor(eyb.p1(0.2f, eyb.u0(du9Var.D() ? eyb.Nb : eyb.Hd, du9Var.D)));
        float f1022 = i16;
        float f1122 = (-this.e0) * f1022;
        i7 = this.d0 - 1;
        while (i7 <= this.d0 + 1) {
        }
        ArrayList arrayList322 = arrayList2;
        float f1322 = f92;
        canvas2.restore();
        size = arrayList322.size();
        i8 = i;
        if (size > i8) {
        }
    }

    @Override // zs9
    public final boolean Z(MotionEvent motionEvent) {
        boolean k;
        VelocityTracker velocityTracker;
        View view;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        ArrayList arrayList = this.a0;
        try {
            if (actionMasked == 0) {
                if (this.j0 == 0 && (view = this.Y) != null) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
                    this.j0 = viewConfiguration.getScaledTouchSlop();
                    this.k0 = viewConfiguration.getScaledMinimumFlingVelocity();
                    this.l0 = viewConfiguration.getScaledMaximumFlingVelocity();
                }
                this.h0 = motionEvent.getX();
                this.i0 = motionEvent.getY();
                this.f0 = false;
                this.g0 = false;
                VelocityTracker velocityTracker2 = this.m0;
                if (velocityTracker2 == null) {
                    this.m0 = VelocityTracker.obtain();
                } else {
                    velocityTracker2.clear();
                }
                this.m0.addMovement(motionEvent);
                b0(true);
                ValueAnimator valueAnimator = this.n0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.n0 = null;
                }
                int i = this.d0;
                if (i >= 0 && i < arrayList.size()) {
                    ((ts9) arrayList.get(this.d0)).k(this.Y, motionEvent);
                }
            } else {
                float f = 0.0f;
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        boolean z = this.g0;
                        this.g0 = false;
                        if (!z && actionMasked == 1 && (velocityTracker = this.m0) != null) {
                            velocityTracker.addMovement(motionEvent);
                            this.m0.computeCurrentVelocity(1000, this.l0);
                            float xVelocity = this.m0.getXVelocity();
                            float yVelocity = this.m0.getYVelocity();
                            if (Math.abs(xVelocity) >= this.k0 && Math.abs(xVelocity) > Math.abs(yVelocity)) {
                                f = xVelocity;
                            }
                        }
                        VelocityTracker velocityTracker3 = this.m0;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.m0 = null;
                        }
                        b0(false);
                        if (!z) {
                            if (this.f0) {
                                this.f0 = false;
                                j0(f);
                            } else {
                                int i2 = this.d0;
                                if (i2 >= 0 && i2 < arrayList.size()) {
                                    k = ((ts9) arrayList.get(this.d0)).k(this.Y, motionEvent);
                                    return k;
                                }
                            }
                        }
                    }
                    return false;
                }
                if (!this.g0) {
                    VelocityTracker velocityTracker4 = this.m0;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEvent);
                    }
                    float x = motionEvent.getX() - this.h0;
                    float y = motionEvent.getY() - this.i0;
                    if (this.f0 || Math.abs(y) <= this.j0 || Math.abs(y) <= Math.abs(x)) {
                        if (!this.f0 && Math.abs(x) > this.j0 && Math.abs(x) > Math.abs(y)) {
                            this.f0 = true;
                            int i3 = this.d0;
                            if (i3 >= 0 && i3 < arrayList.size()) {
                                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                                obtain.setAction(3);
                                ((ts9) arrayList.get(this.d0)).k(this.Y, obtain);
                                obtain.recycle();
                            }
                        }
                        if (!this.f0) {
                            int i4 = this.d0;
                            if (i4 >= 0 && i4 < arrayList.size()) {
                                k = ((ts9) arrayList.get(this.d0)).k(this.Y, motionEvent);
                                return k;
                            }
                            return false;
                        }
                        float f2 = (-x) / this.b0;
                        int i5 = this.d0;
                        if (i5 == 0 && f2 < 0.0f) {
                            f2 *= 0.3f;
                        }
                        if (i5 == arrayList.size() - 1 && f2 > 0.0f) {
                            f2 *= 0.3f;
                        }
                        this.e0 = f2;
                        View view2 = this.Y;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                    } else {
                        this.g0 = true;
                        int i6 = this.d0;
                        if (i6 >= 0 && i6 < arrayList.size()) {
                            MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                            obtain2.setAction(3);
                            ((ts9) arrayList.get(this.d0)).k(this.Y, obtain2);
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
        ArrayList arrayList = this.a0;
        if (f >= 0.0f || this.d0 >= arrayList.size() - 1) {
            i = -1;
            if (f <= 0.0f || this.d0 <= 0) {
                if (this.e0 <= 0.5f || this.d0 >= arrayList.size() - 1) {
                    if (this.e0 >= -0.5f || this.d0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i2 = i + this.d0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, i2 - r7);
            this.n0 = ofFloat;
            ofFloat.setDuration(420L);
            this.n0.setInterpolator(f73.h);
            this.n0.addUpdateListener(new f29(this, (byte) 15));
            this.n0.addListener(new eo(this, i2, (byte) 10));
            this.n0.start();
        }
        i = 1;
        int i22 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i22 - r7);
        this.n0 = ofFloat2;
        ofFloat2.setDuration(420L);
        this.n0.setInterpolator(f73.h);
        this.n0.addUpdateListener(new f29(this, (byte) 15));
        this.n0.addListener(new eo(this, i22, (byte) 10));
        this.n0.start();
    }
}
