// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ap5 extends View implements GestureDetector.OnGestureListener {
    public float H;
    public float I;
    public int J;
    public long K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public final Scroller R;
    public final GestureDetector S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final Paint a;
    public int a0;
    public final ArrayList b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final ArrayList d;
    public zo5 d0;
    public final ArrayList e;
    public ValueAnimator e0;
    public int f;
    public ValueAnimator f0;
    public float g0;
    public long h;
    public final int n;
    public final int r;
    public final int s;
    public final int w;
    public int x;
    public float y;

    public ap5(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.H = 1.0f;
        this.I = 0.0f;
        this.P = -1;
        this.W = true;
        this.a0 = -1;
        this.c0 = true;
        this.S = new GestureDetector(contextThemeWrapper, this);
        this.R = new Scroller(contextThemeWrapper);
        this.n = cm.M(42.0f);
        this.r = cm.M(56.0f);
        this.w = cm.M(1.0f);
        this.s = i;
        paint.setColor(2130706432);
    }

    private ImageReceiver getFreeReceiver() {
        ImageReceiver imageReceiver;
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            imageReceiver = new ImageReceiver(this);
            imageReceiver.C1 = false;
        } else {
            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList.get(0);
            arrayList.remove(0);
            imageReceiver = imageReceiver2;
        }
        this.c.add(imageReceiver);
        imageReceiver.d = ((sq8) this.d0).a.X;
        return imageReceiver;
    }

    private int getMaxScrollX() {
        return (this.n + (this.w << 1)) * this.f;
    }

    private int getMinScrollX() {
        return (this.n + (this.w << 1)) * (-((this.d.size() - this.f) - 1));
    }

    public final void a(int i, boolean z) {
        int i2;
        int i3;
        Object obj;
        Object obj2;
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = this.c;
        if (!z && !arrayList2.isEmpty()) {
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.L = false;
            this.y = 1.0f;
            this.H = 1.0f;
            this.I = 0.0f;
        }
        invalidate();
        if (getMeasuredWidth() != 0) {
            ArrayList arrayList3 = this.d;
            if (arrayList3.isEmpty()) {
                return;
            }
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = getMeasuredWidth() / 2;
            int i4 = this.n;
            int i5 = measuredWidth2 - (i4 / 2);
            int i6 = this.w;
            if (z) {
                int size = arrayList2.size();
                int i7 = 0;
                i2 = Integer.MIN_VALUE;
                i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (i7 < size) {
                    ImageReceiver imageReceiver = (ImageReceiver) arrayList2.get(i7);
                    int i8 = imageReceiver.f;
                    int i9 = ((i4 + i6) * (i8 - this.f)) + i5 + i;
                    if (i9 > measuredWidth || i9 + i4 < 0) {
                        arrayList.add(imageReceiver);
                        arrayList2.remove(i7);
                        size--;
                        i7--;
                    }
                    i3 = Math.min(i3, i8 - 1);
                    i2 = Math.max(i2, i8 + 1);
                    i7++;
                }
            } else {
                i2 = this.f;
                i3 = i2 - 1;
            }
            int i10 = this.r;
            int i11 = this.s;
            ArrayList arrayList4 = this.e;
            if (i2 != Integer.MIN_VALUE) {
                int size2 = arrayList3.size();
                while (i2 < size2) {
                    int i12 = ((i4 + i6) * (i2 - this.f)) + i5 + i;
                    if (i12 >= measuredWidth) {
                        break;
                    }
                    qy5 qy5Var = (qy5) arrayList3.get(i2);
                    ImageReceiver freeReceiver = getFreeReceiver();
                    int i13 = measuredWidth;
                    int i14 = i5;
                    freeReceiver.h0(i12, i11, i4, i10);
                    if (arrayList4.get(0) instanceof ug7) {
                        obj2 = arrayList4.get(i2);
                    } else {
                        boolean z2 = arrayList4.get(0) instanceof TL_iv.PageBlock;
                        zo5 zo5Var = this.d0;
                        if (z2) {
                            ms8 ms8Var = ((sq8) zo5Var).a.m7;
                            obj2 = ms8Var != null ? ms8Var.g() : null;
                        } else {
                            obj2 = "avatar_" + ((sq8) zo5Var).a.B5;
                        }
                    }
                    freeReceiver.Y(null, null, qy5Var, "80_80", null, 0L, null, obj2, 1);
                    freeReceiver.f = i2;
                    i2++;
                    measuredWidth = i13;
                    i5 = i14;
                }
            }
            int i15 = i5;
            if (i3 != Integer.MAX_VALUE) {
                while (i3 >= 0) {
                    int i16 = ((i4 + i6) * (i3 - this.f)) + i15 + i + i4;
                    if (i16 <= 0) {
                        break;
                    }
                    qy5 qy5Var2 = (qy5) arrayList3.get(i3);
                    ImageReceiver freeReceiver2 = getFreeReceiver();
                    freeReceiver2.h0(i16, i11, i4, i10);
                    if (arrayList4.get(0) instanceof ug7) {
                        obj = arrayList4.get(i3);
                    } else {
                        boolean z3 = arrayList4.get(0) instanceof TL_iv.PageBlock;
                        zo5 zo5Var2 = this.d0;
                        if (z3) {
                            ms8 ms8Var2 = ((sq8) zo5Var2).a.m7;
                            obj = ms8Var2 != null ? ms8Var2.g() : null;
                        } else {
                            obj = "avatar_" + ((sq8) zo5Var2).a.B5;
                        }
                    }
                    freeReceiver2.Y(null, null, qy5Var2, "80_80", null, 0L, null, obj, 1);
                    freeReceiver2.f = i3;
                    i3--;
                }
            }
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator == null || valueAnimator.isStarted()) {
                return;
            }
            this.e0.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        byte b;
        long j;
        Object obj;
        int i;
        boolean z;
        TL_iv.PageBlock pageBlock;
        int i2;
        int i3;
        ps8 ps8Var;
        boolean z2;
        int i4;
        byte b2 = 0;
        if (this.V) {
            this.V = false;
            return;
        }
        PhotoViewer photoViewer = ((sq8) this.d0).a;
        int i5 = photoViewer.R4;
        ArrayList arrayList = photoViewer.c7;
        ArrayList arrayList2 = photoViewer.a7;
        ms8 ms8Var = photoViewer.m7;
        List all = ms8Var != null ? ms8Var.getAll() : null;
        int i6 = ((sq8) this.d0).a.w;
        this.b0 = false;
        long j2 = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (i5 >= arrayList.size()) {
                i5 = arrayList.size() - 1;
            }
            qy5 qy5Var = (qy5) arrayList.get(i5);
            int size = arrayList.size();
            this.b0 = true;
            b = 0;
            j = 0;
            i = size;
            z = false;
            obj = qy5Var;
        } else if (arrayList2 == null || arrayList2.isEmpty()) {
            b = 0;
            j = 0;
            if (all == null || all.isEmpty()) {
                obj = null;
                i = 0;
                z = false;
            } else {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) all.get(i5);
                long j3 = pageBlock2.groupId;
                long j4 = this.h;
                if (j3 != j4) {
                    this.h = j3;
                    z = true;
                } else {
                    j3 = j4;
                    z = false;
                }
                if (j3 != 0) {
                    this.b0 = true;
                    int size2 = all.size();
                    int i7 = i5;
                    i = 0;
                    TL_iv.PageBlock pageBlock3 = pageBlock2;
                    while (true) {
                        if (i7 >= size2) {
                            pageBlock = pageBlock3;
                            break;
                        }
                        pageBlock = pageBlock3;
                        if (((TL_iv.PageBlock) all.get(i7)).groupId != this.h) {
                            break;
                        }
                        i++;
                        i7++;
                        pageBlock3 = pageBlock;
                    }
                    for (int i8 = i5 - 1; i8 >= 0 && ((TL_iv.PageBlock) all.get(i8)).groupId == this.h; i8--) {
                        i++;
                    }
                    obj = pageBlock;
                } else {
                    i = 0;
                    obj = pageBlock2;
                }
            }
        } else {
            if (i5 >= arrayList2.size()) {
                i5 = arrayList2.size() - 1;
            }
            ug7 ug7Var = (ug7) arrayList2.get(i5);
            long e1 = ug7Var.e1();
            if (e1 != this.h) {
                this.h = e1;
                z = true;
            } else {
                z = false;
            }
            boolean z3 = arrayList2.size() > 1 && (ps8Var = ((sq8) this.d0).a.d) != null && ps8Var.K();
            if (this.h != 0 || z3) {
                this.b0 = true;
                int min = Math.min(i5 + 10, arrayList2.size());
                i2 = 0;
                int i9 = i5;
                while (true) {
                    if (i9 >= min) {
                        j = j2;
                        break;
                    }
                    ug7 ug7Var2 = (ug7) arrayList2.get(i9);
                    if (i6 == 0 && !z3) {
                        j = j2;
                        if (ug7Var2.e1() != this.h) {
                            break;
                        }
                    } else {
                        j = j2;
                    }
                    i2++;
                    i9++;
                    j2 = j;
                }
                int max = Math.max(i5 - 10, 0);
                int i10 = i5 - 1;
                while (true) {
                    if (i10 < max) {
                        b = b2;
                        i3 = i5;
                        break;
                    }
                    ug7 ug7Var3 = (ug7) arrayList2.get(i10);
                    if (i6 == 0 && !z3) {
                        b = b2;
                        i3 = i5;
                        if (ug7Var3.e1() != this.h) {
                            break;
                        }
                    } else {
                        b = b2;
                        i3 = i5;
                    }
                    i2++;
                    i10--;
                    b2 = b;
                    i5 = i3;
                }
            } else {
                i2 = 0;
                b = 0;
                i3 = i5;
                j = 0;
            }
            i = i2;
            i5 = i3;
            obj = ug7Var;
        }
        if (obj == null) {
            return;
        }
        boolean z4 = this.W;
        ArrayList arrayList3 = this.d;
        if (z4) {
            if (this.b0) {
                ValueAnimator valueAnimator = this.f0;
                if (valueAnimator != null) {
                    this.f0 = null;
                    valueAnimator.cancel();
                }
                float f = this.g0;
                if (f < 1.0f && this.e0 == null) {
                    final byte b3 = 1;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
                    this.e0 = ofFloat;
                    ofFloat.setDuration((long) ((1.0f - this.g0) * 200.0f));
                    this.e0.addListener(new yo5(this, b3));
                    this.e0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xo5
                        public final /* synthetic */ ap5 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            byte b4 = b3;
                            ap5 ap5Var = this.b;
                            ap5Var.getClass();
                            switch (b4) {
                                case 0:
                                    ap5Var.g0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                    ap5Var.invalidate();
                                    break;
                                default:
                                    ap5Var.g0 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                    ap5Var.invalidate();
                                    break;
                            }
                        }
                    });
                }
            } else {
                ValueAnimator valueAnimator2 = this.e0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                    this.e0 = null;
                }
                if (this.g0 > 0.0f && arrayList3.size() > 1) {
                    if (this.f0 == null) {
                        float[] fArr = new float[2];
                        fArr[b] = this.g0;
                        fArr[1] = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fArr);
                        this.f0 = ofFloat2;
                        ofFloat2.setDuration((long) (this.g0 * 200.0f));
                        final byte b4 = b;
                        this.f0.addListener(new yo5(this, b4));
                        this.f0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xo5
                            public final /* synthetic */ ap5 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                byte b42 = b4;
                                ap5 ap5Var = this.b;
                                ap5Var.getClass();
                                switch (b42) {
                                    case 0:
                                        ap5Var.g0 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                        ap5Var.invalidate();
                                        break;
                                    default:
                                        ap5Var.g0 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                        ap5Var.invalidate();
                                        break;
                                }
                            }
                        });
                        this.f0.start();
                        return;
                    }
                    return;
                }
            }
        }
        ArrayList arrayList4 = this.e;
        if (!z) {
            if (i == arrayList3.size() && arrayList4.contains(obj)) {
                int indexOf = arrayList4.indexOf(obj);
                int i11 = this.f;
                if (i11 != indexOf && indexOf != -1) {
                    boolean z5 = this.M;
                    if (!z5 && !this.L && (indexOf == i11 - 1 || indexOf == i11 + 1)) {
                        this.Q = true;
                        z5 = true;
                    }
                    int i12 = this.w;
                    int i13 = this.n;
                    if (z5) {
                        this.P = indexOf;
                        this.J = indexOf;
                        this.N = (i13 + i12) * (i11 - indexOf);
                        this.L = true;
                        this.M = false;
                        this.K = System.currentTimeMillis();
                        invalidate();
                        z2 = false;
                    } else {
                        z2 = false;
                        a((i13 + i12) * (i11 - indexOf), true);
                        this.f = indexOf;
                        this.L = false;
                    }
                    this.x = z2 ? 1 : 0;
                }
            } else {
                z2 = false;
                z = true;
            }
            if (z) {
                return;
            }
            int size3 = arrayList3.size();
            this.M = z2;
            arrayList3.clear();
            arrayList4.clear();
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList4.addAll(arrayList);
                arrayList3.addAll(arrayList);
                this.f = i5;
                this.P = -1;
                this.Q = z2;
            } else if (arrayList2 == null || arrayList2.isEmpty()) {
                int i14 = i5;
                if (all != null && !all.isEmpty() && this.h != j) {
                    int size4 = all.size();
                    for (int i15 = i14; i15 < size4; i15++) {
                        TL_iv.PageBlock pageBlock4 = (TL_iv.PageBlock) all.get(i15);
                        if (pageBlock4.groupId != this.h) {
                            break;
                        }
                        arrayList4.add(pageBlock4);
                        arrayList3.add(qy5.f(pageBlock4.thumb, pageBlock4.thumbObject));
                    }
                    int i16 = 0;
                    this.f = 0;
                    this.P = -1;
                    this.Q = false;
                    int i17 = i14 - 1;
                    while (i17 >= 0) {
                        TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) all.get(i17);
                        if (pageBlock5.groupId != this.h) {
                            break;
                        }
                        arrayList4.add(i16, pageBlock5);
                        arrayList3.add(i16, qy5.f(pageBlock5.thumb, pageBlock5.thumbObject));
                        this.f++;
                        i17--;
                        i16 = 0;
                    }
                }
            } else {
                ps8 ps8Var2 = ((sq8) this.d0).a.d;
                boolean z6 = ps8Var2 != null && ps8Var2.K() && arrayList2.size() > 1;
                if (this.h != j || z6 || i6 != 0) {
                    int min2 = Math.min(i5 + 10, arrayList2.size());
                    int i18 = i5;
                    while (true) {
                        if (i18 >= min2) {
                            i4 = i5;
                            break;
                        }
                        ug7 ug7Var4 = (ug7) arrayList2.get(i18);
                        if (i6 == 0 && !z6) {
                            i4 = i5;
                            if (ug7Var4.e1() != this.h) {
                                break;
                            }
                        } else {
                            i4 = i5;
                        }
                        arrayList4.add(ug7Var4);
                        arrayList3.add(qy5.f(kj4.x(ug7Var4.p0, 56, true, null, false), ug7Var4.n0));
                        i18++;
                        i5 = i4;
                    }
                    this.f = 0;
                    this.P = -1;
                    this.Q = false;
                    int max2 = Math.max(i4 - 10, 0);
                    for (int i19 = i4 - 1; i19 >= max2; i19--) {
                        ug7 ug7Var5 = (ug7) arrayList2.get(i19);
                        if (i6 == 0 && !z6 && ug7Var5.e1() != this.h) {
                            break;
                        }
                        arrayList4.add(0, ug7Var5);
                        arrayList3.add(0, qy5.f(kj4.x(ug7Var5.p0, 56, true, null, false), ug7Var5.n0));
                        this.f++;
                    }
                }
            }
            if (arrayList3.size() == 1) {
                arrayList3.clear();
                arrayList4.clear();
            }
            if (arrayList3.size() != size3) {
                requestLayout();
            }
            a(0, false);
            return;
        }
        z2 = false;
        if (z) {
        }
    }

    public final boolean c() {
        if (!this.b0 || this.f0 != null) {
            return false;
        }
        if (this.g0 > 0.0f || !this.c0) {
            return true;
        }
        ValueAnimator valueAnimator = this.e0;
        return valueAnimator != null && valueAnimator.isStarted();
    }

    public final void d() {
        this.b0 = false;
        if (this.W) {
            this.g0 = 0.0f;
        }
    }

    public final void e() {
        this.T = false;
        Scroller scroller = this.R;
        if (!scroller.isFinished()) {
            scroller.abortAnimation();
        }
        int i = this.a0;
        if (i >= 0 && i < this.e.size()) {
            this.U = true;
            this.Q = false;
            int i2 = this.a0;
            this.P = i2;
            this.J = i2;
            this.N = (this.n + this.w) * (this.f - i2);
            this.O = this.x;
            this.y = 1.0f;
            this.a0 = -1;
            zo5 zo5Var = this.d0;
            if (zo5Var != null) {
                PhotoViewer photoViewer = ((sq8) zo5Var).a;
                if (PhotoViewer.a2(photoViewer.V4)) {
                    photoViewer.b3 = true;
                    photoViewer.Y0(true);
                    photoViewer.u(0, true);
                }
            }
        }
        invalidate();
    }

    public final void f() {
        int i;
        int i2;
        int i3;
        int i4 = this.x;
        int abs = Math.abs(i4);
        int i5 = this.n;
        int i6 = this.w;
        int i7 = (i5 / 2) + i6;
        int i8 = -1;
        if (abs > i7) {
            if (i4 > 0) {
                i2 = i4 - i7;
                i3 = 1;
            } else {
                i2 = i4 + i7;
                i3 = -1;
            }
            i = (i2 / (i5 + (i6 << 1))) + i3;
        } else {
            i = 0;
        }
        this.a0 = this.f - i;
        PhotoViewer photoViewer = ((sq8) this.d0).a;
        int i9 = photoViewer.R4;
        ArrayList arrayList = photoViewer.c7;
        ArrayList arrayList2 = photoViewer.a7;
        ms8 ms8Var = photoViewer.m7;
        List all = ms8Var != null ? ms8Var.getAll() : null;
        int i10 = this.a0;
        if (i9 != i10 && i10 >= 0 && i10 < this.d.size()) {
            Object obj = this.e.get(this.a0);
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                i8 = arrayList2.indexOf((ug7) obj);
            } else if (all != null && !all.isEmpty()) {
                i8 = all.indexOf((TL_iv.PageBlock) obj);
            } else if (arrayList != null && !arrayList.isEmpty()) {
                i8 = arrayList.indexOf((qy5) obj);
            }
            if (i8 >= 0) {
                this.V = true;
                ((sq8) this.d0).a(i8);
            }
        }
        if (!this.T) {
            this.T = true;
            this.U = false;
        }
        a(this.x, true);
    }

    public int getCount() {
        return this.d.size();
    }

    public int getIndex() {
        return this.f;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = this.R;
        if (!scroller.isFinished()) {
            scroller.abortAnimation();
        }
        this.P = -1;
        this.Q = false;
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        TLRPC.PhotoSize photoSize;
        TLRPC.PhotoSize photoSize2;
        boolean z = this.b0;
        ArrayList arrayList = this.c;
        if (z || !arrayList.isEmpty()) {
            float f2 = this.g0;
            if (!this.c0) {
                f2 = this.b0 ? 1.0f : 0.0f;
            }
            Paint paint = this.a;
            paint.setAlpha((int) (f2 * 127.0f));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            int i2 = this.x;
            int i3 = this.n;
            float f3 = i3;
            int i4 = (int) (f3 * 2.0f);
            int M = cm.M(8.0f);
            int i5 = this.f;
            ArrayList arrayList2 = this.d;
            qy5 qy5Var = (qy5) arrayList2.get(i5);
            int i6 = this.r;
            int min = Math.min(i4, (qy5Var == null || (photoSize2 = qy5Var.k) == null) ? i6 : Math.max(i3, (int) ((i6 / photoSize2.h) * photoSize2.w)));
            float f4 = M << 1;
            float f5 = this.H;
            int i7 = ((int) ((min - i3) * f5)) + i3 + ((int) (f4 * f5));
            int i8 = this.J;
            if (i8 < 0 || i8 >= arrayList2.size()) {
                i6 = i3;
            } else {
                qy5 qy5Var2 = (qy5) arrayList2.get(this.J);
                if (qy5Var2 != null && (photoSize = qy5Var2.k) != null) {
                    i6 = Math.max(i3, (int) ((i6 / photoSize.h) * photoSize.w));
                }
            }
            int min2 = Math.min(i4, i6);
            float f6 = this.I;
            int i9 = (int) (((((min2 + r10) - i3) / 2) * f6 * (this.J > this.f ? -1 : 1)) + i2);
            int i10 = ((int) ((min2 - i3) * f6)) + i3 + ((int) (f4 * f6));
            int measuredWidth = (getMeasuredWidth() - i7) / 2;
            int i11 = 0;
            while (i11 < size) {
                ImageReceiver imageReceiver = (ImageReceiver) arrayList.get(i11);
                int i12 = imageReceiver.f;
                int i13 = this.f;
                if (i12 == i13) {
                    imageReceiver.O0 = (r8 / 2) + measuredWidth + i9;
                    imageReceiver.Q0 = i7 - r8;
                    i = size;
                } else {
                    int i14 = this.J;
                    i = size;
                    int i15 = this.w;
                    if (i14 < i13) {
                        if (i12 < i13) {
                            int i16 = i12 - i13;
                            if (i12 <= i14) {
                                f = ((((i3 + i15) * (i16 + 1)) + measuredWidth) - (i15 + i10)) + i9;
                                imageReceiver.O0 = f;
                            } else {
                                f = ((i15 + i3) * i16) + measuredWidth + i9;
                                imageReceiver.O0 = f;
                            }
                        } else {
                            f = ((i15 + i3) * ((i12 - i13) - 1)) + measuredWidth + i7 + i15 + i9;
                            imageReceiver.O0 = f;
                        }
                    } else if (i12 < i13) {
                        f = ((i15 + i3) * (i12 - i13)) + measuredWidth + i9;
                        imageReceiver.O0 = f;
                    } else {
                        int i17 = measuredWidth + i7 + i15;
                        int i18 = i12 - i13;
                        if (i12 <= i14) {
                            f = ((i15 + i3) * (i18 - 1)) + i17 + i9;
                            imageReceiver.O0 = f;
                        } else {
                            f = i15 + i10 + ((i3 + i15) * (i18 - 2)) + i17 + i9;
                            imageReceiver.O0 = f;
                        }
                    }
                    if (i12 == i14) {
                        imageReceiver.Q0 = i10 - r10;
                        imageReceiver.O0 = (int) (f + (r10 / 2));
                    } else {
                        imageReceiver.Q0 = f3;
                    }
                }
                imageReceiver.setAlpha(this.g0);
                imageReceiver.p0(cm.M(2.0f));
                imageReceiver.g(canvas);
                i11++;
                size = i;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.K;
            if (j > 17) {
                j = 17;
            }
            this.K = currentTimeMillis;
            int i19 = this.P;
            if (i19 >= 0) {
                float f7 = this.y;
                if (f7 > 0.0f) {
                    float f8 = j;
                    float f9 = f7 - (f8 / (this.Q ? 100.0f : 200.0f));
                    this.y = f9;
                    if (i19 == this.f) {
                        float f10 = this.H;
                        if (f10 < 1.0f) {
                            f10 += f8 / 200.0f;
                            this.H = f10;
                            if (f10 > 1.0f) {
                                this.H = 1.0f;
                                f10 = 1.0f;
                            }
                        }
                        this.x = this.O + ((int) Math.ceil(f10 * (this.N - r5)));
                    } else {
                        i83 i83Var = i83.g;
                        this.I = i83Var.getInterpolation(1.0f - f9);
                        if (this.U) {
                            float f11 = this.H;
                            if (f11 > 0.0f) {
                                float f12 = f11 - (f8 / 200.0f);
                                this.H = f12;
                                if (f12 < 0.0f) {
                                    this.H = 0.0f;
                                }
                            }
                            this.x = this.O + ((int) Math.ceil(r5 * (this.N - r1)));
                        } else {
                            this.H = i83Var.getInterpolation(this.y);
                            this.x = (int) Math.ceil(this.I * this.N);
                        }
                    }
                    if (this.y <= 0.0f) {
                        this.f = this.P;
                        this.y = 1.0f;
                        this.H = 1.0f;
                        this.I = 0.0f;
                        this.L = false;
                        this.U = false;
                        this.x = 0;
                        this.P = -1;
                        this.Q = false;
                    }
                }
                a(this.x, true);
                invalidate();
            }
            if (this.T) {
                float f13 = this.H;
                if (f13 > 0.0f) {
                    float f14 = f13 - (j / 200.0f);
                    this.H = f14;
                    if (f14 < 0.0f) {
                        this.H = 0.0f;
                    }
                    invalidate();
                }
            }
            Scroller scroller = this.R;
            if (scroller.isFinished()) {
                return;
            }
            if (scroller.computeScrollOffset()) {
                this.x = scroller.getCurrX();
                f();
                invalidate();
            }
            if (scroller.isFinished()) {
                e();
            }
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        Scroller scroller = this.R;
        scroller.abortAnimation();
        if (this.d.size() < 10) {
            return false;
        }
        scroller.fling(this.x, 0, Math.round(f), 0, getMinScrollX(), getMaxScrollX(), 0, 0);
        return false;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a(0, false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.x = (int) (this.x - f);
        int minScrollX = getMinScrollX();
        int maxScrollX = getMaxScrollX();
        int i = this.x;
        if (i < minScrollX) {
            this.x = minScrollX;
        } else if (i > maxScrollX) {
            this.x = maxScrollX;
        }
        f();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        PhotoViewer photoViewer = ((sq8) this.d0).a;
        int i = photoViewer.R4;
        ArrayList arrayList = photoViewer.c7;
        ArrayList arrayList2 = photoViewer.a7;
        ms8 ms8Var = photoViewer.m7;
        List all = ms8Var != null ? ms8Var.getAll() : null;
        e();
        ArrayList arrayList3 = this.c;
        int size = arrayList3.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            ImageReceiver imageReceiver = (ImageReceiver) arrayList3.get(i2);
            if (imageReceiver.G(motionEvent.getX(), motionEvent.getY())) {
                int i3 = imageReceiver.f;
                if (i3 >= 0) {
                    ArrayList arrayList4 = this.e;
                    if (i3 < arrayList4.size()) {
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            int indexOf = arrayList2.indexOf((ug7) arrayList4.get(i3));
                            if (i != indexOf) {
                                this.y = 1.0f;
                                this.M = true;
                                ((sq8) this.d0).a(indexOf);
                                return false;
                            }
                        } else if (all != null && !all.isEmpty()) {
                            int indexOf2 = all.indexOf((TL_iv.PageBlock) arrayList4.get(i3));
                            if (i != indexOf2) {
                                this.y = 1.0f;
                                this.M = true;
                                ((sq8) this.d0).a(indexOf2);
                                return false;
                            }
                        } else if (arrayList != null && !arrayList.isEmpty()) {
                            int indexOf3 = arrayList.indexOf((qy5) arrayList4.get(i3));
                            if (i != indexOf3) {
                                this.y = 1.0f;
                                this.M = true;
                                ((sq8) this.d0).a(indexOf3);
                                return false;
                            }
                        }
                    }
                }
                return true;
            }
            i2++;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.isEmpty() && getAlpha() == 1.0f) {
            r1 = this.S.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
            if (this.T && motionEvent.getAction() == 1 && this.R.isFinished()) {
                e();
            }
        }
        return r1;
    }

    public void setAnimateBackground(boolean z) {
        this.c0 = z;
    }

    public void setAnimationsEnabled(boolean z) {
        if (this.W != z) {
            this.W = z;
            if (z) {
                return;
            }
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.e0 = null;
            }
            ValueAnimator valueAnimator2 = this.f0;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f0 = null;
            }
            this.g0 = 0.0f;
            invalidate();
        }
    }

    public void setDelegate(zo5 zo5Var) {
        this.d0 = zo5Var;
    }

    public void setMoveProgress(float f) {
        int i;
        float f2;
        if (this.T || this.P >= 0) {
            return;
        }
        int i2 = this.f;
        if (f > 0.0f) {
            i = i2 - 1;
            this.J = i;
        } else {
            i = i2 + 1;
            this.J = i;
        }
        ArrayList arrayList = this.d;
        if (i < 0 || i >= arrayList.size()) {
            this.H = 1.0f;
            f2 = 1.0f;
        } else {
            f2 = 1.0f - Math.abs(f);
            this.H = f2;
        }
        this.I = 1.0f - f2;
        this.L = f != 0.0f;
        invalidate();
        if (arrayList.isEmpty()) {
            return;
        }
        if (f >= 0.0f || this.f != arrayList.size() - 1) {
            if (f <= 0.0f || this.f != 0) {
                int i3 = (int) (f * (this.n + this.w));
                this.x = i3;
                a(i3, true);
            }
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
