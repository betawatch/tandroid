// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.location.Location;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ud9 extends FrameLayout {
    public int H;
    public boolean I;
    public k93 J;
    public t58 K;
    public t58 L;
    public jp6 M;
    public sd9 N;
    public TextView O;
    public boolean P;
    public TLRPC.User Q;
    public int R;
    public boolean S;
    public rd9 T;
    public kp6 U;
    public VelocityTracker a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public AnimatorSet h;
    public Rect n;
    public boolean r;
    public AnimatorSet s;
    public qd9 w;
    public boolean x;
    public int y;

    public final void a() {
        qd9 qd9Var = this.w;
        if (this.r) {
            return;
        }
        this.r = true;
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.s = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(qd9Var, (Property<qd9, Float>) View.TRANSLATION_Y, cn.M(10.0f) + qd9Var.getMeasuredHeight()));
        if (this.I) {
            float measuredHeight = qd9Var.getMeasuredHeight();
            this.s.setDuration(Math.max(60, (int) (((measuredHeight - qd9Var.getTranslationY()) * 250.0f) / measuredHeight)));
            this.I = false;
        } else {
            this.s.setDuration(250L);
        }
        this.s.setInterpolator(k93.f);
        this.s.addListener(new td9(this, (byte) 2));
        v28.e().k(v28.l1, 512);
        this.s.start();
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        qd9 qd9Var = this.w;
        byte b = 0;
        if (!this.r) {
            if (motionEvent == null || (!(motionEvent.getAction() == 0 || motionEvent.getAction() == 2) || this.f || this.e || motionEvent.getPointerCount() != 1)) {
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.d) {
                    if (this.a == null) {
                        this.a = VelocityTracker.obtain();
                    }
                    float abs = Math.abs((int) (motionEvent.getX() - this.b));
                    float y = ((int) motionEvent.getY()) - this.c;
                    this.a.addMovement(motionEvent);
                    if (this.e && !this.f && y > 0.0f && y / 3.0f > Math.abs(abs) && Math.abs(y) >= this.H) {
                        this.c = (int) motionEvent.getY();
                        this.e = false;
                        this.f = true;
                        requestDisallowInterceptTouchEvent(true);
                    } else if (this.f) {
                        float translationY = qd9Var.getTranslationY() + y;
                        qd9Var.setTranslationY(translationY >= 0.0f ? translationY : 0.0f);
                        this.c = (int) motionEvent.getY();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker = this.a;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.a = velocityTracker;
                    }
                    velocityTracker.computeCurrentVelocity(1000);
                    float translationY2 = qd9Var.getTranslationY();
                    if (this.f || translationY2 != 0.0f) {
                        float xVelocity = this.a.getXVelocity();
                        float yVelocity = this.a.getYVelocity();
                        if ((qd9Var.getTranslationY() >= cn.d1(false, 0.8f) || (yVelocity >= 3500.0f && Math.abs(yVelocity) >= Math.abs(xVelocity))) && (yVelocity >= 0.0f || Math.abs(yVelocity) < 3500.0f)) {
                            this.I = true;
                            a();
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.h = animatorSet;
                            animatorSet.playTogether(ObjectAnimator.ofFloat(qd9Var, (Property<qd9, Float>) View.TRANSLATION_Y, 0.0f));
                            this.h.setDuration((int) ((Math.max(0.0f, r6) / cn.d1(false, 0.8f)) * 150.0f));
                            this.h.setInterpolator(k93.g);
                            this.h.addListener(new td9(this, b));
                            v28.e().k(v28.l1, 512);
                            this.h.start();
                        }
                        this.f = false;
                    } else {
                        this.e = false;
                        this.f = false;
                    }
                    VelocityTracker velocityTracker2 = this.a;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.a = null;
                    }
                    this.d = -1;
                }
            } else {
                this.b = (int) motionEvent.getX();
                int y2 = (int) motionEvent.getY();
                this.c = y2;
                if (y2 < qd9Var.getTop() || this.b < qd9Var.getLeft() || this.b > qd9Var.getRight()) {
                    requestDisallowInterceptTouchEvent(true);
                    a();
                    return true;
                }
                this.d = motionEvent.getPointerId(0);
                this.e = true;
                AnimatorSet animatorSet2 = this.h;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                    this.h = null;
                }
                VelocityTracker velocityTracker3 = this.a;
                if (velocityTracker3 != null) {
                    velocityTracker3.clear();
                }
            }
            if ((!z && this.e) || this.f) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(boolean z) {
        boolean z2;
        TextView textView = this.O;
        TLRPC.User user = this.Q;
        sd9 sd9Var = this.N;
        float value = getValue();
        String y = uo6.y(value, 2, Boolean.valueOf(this.S));
        int i = (int) value;
        bq6 bq6Var = this.M.b;
        ArrayList arrayList = bq6Var.r0;
        yi4 yi4Var = bq6Var.O;
        if (yi4Var != null) {
            yi4Var.C(i);
            if (z) {
                sp4 sp4Var = (sp4) ((jxe) a.j()).onCreateLatLngBoundsBuilder();
                sp4Var.C(new hw5(bq6Var.C0.getLatitude(), bq6Var.C0.getLongitude()));
                try {
                    int max = Math.max(i, v28.Y3);
                    hw5 a = sp4Var.v().a();
                    double d = max;
                    hw5 H0 = bq6.H0(a, d, d);
                    double d2 = -max;
                    sp4Var.C(bq6.H0(a, d2, d2));
                    sp4Var.C(H0);
                    nc5 v = sp4Var.v();
                    try {
                        bq6Var.I.n(cn.M(70.0f), 0, cn.M(70.0f), ((int) ((bq6Var.R.getCustomView().getMeasuredHeight() - cn.M(40.0f)) + bq6Var.S.getTranslationY())) + bq6Var.k0 + bq6Var.f0);
                        bq6Var.I.c(((jxe) a.j()).newCameraUpdateLatLngBounds(v, 0));
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                } catch (Exception unused) {
                }
            }
        }
        if (!im3.y(bq6Var.p0)) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                wp6 wp6Var = (wp6) arrayList.get(i2);
                if (wp6Var.b != null && !lvc.D(wp6Var.c)) {
                    TLRPC.GeoPoint geoPoint = wp6Var.b.media.geo;
                    Location location = new Location("network");
                    location.setLatitude(geoPoint.lat);
                    location.setLongitude(geoPoint._long);
                    if (bq6Var.C0.distanceTo(location) > i) {
                    }
                }
            }
            z2 = false;
            if (z2 && user != null) {
                textView.setText(uo6.a0("LocationNotifiationCloser", null, 2131748392, y));
                if (sd9Var.getTag() == null) {
                    sd9Var.setTag(1);
                    sd9Var.animate().setDuration(180L).alpha(0.0f).scaleX(0.5f).scaleY(0.5f).start();
                    textView.animate().setDuration(180L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                    return;
                }
                return;
            }
            if (user != null) {
                sd9Var.setText(uo6.a0("LocationNotifiationButtonGroup", null, 2131748394, y));
            } else {
                sd9Var.setText(uo6.a0("LocationNotifiationButtonUser", null, 2131748393, TextUtils.ellipsize(lvc.k(user, true), sd9Var.getPaint(), Math.max(cn.M(10.0f), (int) (((this.R - cn.M(94.0f)) * 1.5f) - ((int) Math.ceil(sd9Var.getPaint().measureText(uo6.M0(2131748393, null)))))), TextUtils.TruncateAt.END), y));
            }
            if (sd9Var.getTag() == null) {
                sd9Var.setTag(null);
                sd9Var.animate().setDuration(180L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                textView.animate().setDuration(180L).alpha(0.0f).scaleX(0.5f).scaleY(0.5f).start();
                return;
            }
            return;
        }
        z2 = true;
        if (z2) {
        }
        if (user != null) {
        }
        if (sd9Var.getTag() == null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.r) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public View getCustomView() {
        return this.T;
    }

    public boolean getRadiusSet() {
        return this.P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r1 > 1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        r1 = r1 * 100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0023, code lost:
    
        if (r1 > 1) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float getValue() {
        float f;
        float value = this.K.getValue() * 1000;
        int value2 = this.L.getValue();
        boolean z = this.S;
        if (z) {
            if (value2 == 1) {
                f = 47.349f;
            }
        } else if (value2 == 1) {
            f = 50.0f;
        }
        float f2 = value + f;
        return z ? f2 * 1.60934f : f2;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.r || b(motionEvent, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = i4 - i2;
        qd9 qd9Var = this.w;
        int measuredHeight = i11 - qd9Var.getMeasuredHeight();
        int i12 = i3 - i;
        int measuredWidth = (i12 - qd9Var.getMeasuredWidth()) / 2;
        qd9Var.layout(measuredWidth, measuredHeight, qd9Var.getMeasuredWidth() + measuredWidth, qd9Var.getMeasuredHeight() + measuredHeight);
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && childAt != qd9Var) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i14 = layoutParams.gravity;
                if (i14 == -1) {
                    i14 = 51;
                }
                int i15 = i14 & v28.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    i5 = ((i12 - measuredWidth2) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i15 != 16) {
                        i8 = ((i11 - measuredHeight2) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    } else if (i15 != 80) {
                        i10 = layoutParams.topMargin;
                        childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                    } else {
                        i8 = i11 - measuredHeight2;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
                } else {
                    i5 = i3 - measuredWidth2;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i15 != 16) {
                }
                i10 = i8 - i9;
                childAt.layout(i7, i10, measuredWidth2 + i7, measuredHeight2 + i10);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ud9 ud9Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        getRootView();
        getWindowVisibleDisplayFrame(this.n);
        setMeasuredDimension(size, size2);
        qd9 qd9Var = this.w;
        qd9Var.measure(View.MeasureSpec.makeMeasureSpec((this.y << 1) + size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        int childCount = getChildCount();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = this.getChildAt(i3);
            if (childAt.getVisibility() == 8 || childAt == qd9Var) {
                ud9Var = this;
            } else {
                ud9Var = this;
                ud9Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
            }
            i3++;
            this = ud9Var;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.r || b(motionEvent, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.e && !this.f) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}
