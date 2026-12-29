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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i79 extends FrameLayout {
    public int H;
    public boolean I;
    public i63 J;
    public c08 K;
    public c08 L;
    public uj6 M;
    public r87 N;
    public TextView O;
    public boolean P;
    public k2d Q;
    public int R;
    public boolean S;
    public bk T;
    public vj6 U;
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
    public sn8 w;
    public boolean x;
    public int y;

    public final void a() {
        sn8 sn8Var = this.w;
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(sn8Var, (Property<sn8, Float>) View.TRANSLATION_Y, nm.M(10.0f) + sn8Var.getMeasuredHeight()));
        if (this.I) {
            float measuredHeight = sn8Var.getMeasuredHeight();
            this.s.setDuration(Math.max(60, (int) (((measuredHeight - sn8Var.getTranslationY()) * 250.0f) / measuredHeight)));
            this.I = false;
        } else {
            this.s.setDuration(250L);
        }
        this.s.setInterpolator(i63.f);
        this.s.addListener(new h79(this, (byte) 2));
        ex7.e().k(ex7.l1, 512);
        this.s.start();
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        sn8 sn8Var = this.w;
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
                        float translationY = sn8Var.getTranslationY() + y;
                        sn8Var.setTranslationY(translationY >= 0.0f ? translationY : 0.0f);
                        this.c = (int) motionEvent.getY();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.d && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    VelocityTracker velocityTracker = this.a;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.a = velocityTracker;
                    }
                    velocityTracker.computeCurrentVelocity(1000);
                    float translationY2 = sn8Var.getTranslationY();
                    if (this.f || translationY2 != 0.0f) {
                        float xVelocity = this.a.getXVelocity();
                        float yVelocity = this.a.getYVelocity();
                        if ((sn8Var.getTranslationY() >= nm.d1(false, 0.8f) || (yVelocity >= 3500.0f && Math.abs(yVelocity) >= Math.abs(xVelocity))) && (yVelocity >= 0.0f || Math.abs(yVelocity) < 3500.0f)) {
                            this.I = true;
                            a();
                        } else {
                            AnimatorSet animatorSet = new AnimatorSet();
                            this.h = animatorSet;
                            animatorSet.playTogether(ObjectAnimator.ofFloat(sn8Var, (Property<sn8, Float>) View.TRANSLATION_Y, 0.0f));
                            this.h.setDuration((int) ((Math.max(0.0f, r6) / nm.d1(false, 0.8f)) * 150.0f));
                            this.h.setInterpolator(i63.g);
                            this.h.addListener(new h79(this, b));
                            ex7.e().k(ex7.l1, 512);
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
                if (y2 < sn8Var.getTop() || this.b < sn8Var.getLeft() || this.b > sn8Var.getRight()) {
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
        k2d k2dVar = this.Q;
        r87 r87Var = this.N;
        float value = getValue();
        String y = fj6.y(value, 2, Boolean.valueOf(this.S));
        int i = (int) value;
        lk6 lk6Var = this.M.b;
        ArrayList arrayList = lk6Var.r0;
        ey3 ey3Var = lk6Var.O;
        if (ey3Var != null) {
            ey3Var.I(i);
            if (z) {
                be3 be3Var = (be3) ((jbi) a.j()).onCreateLatLngBoundsBuilder();
                be3Var.w(new pq5(lk6Var.C0.getLatitude(), lk6Var.C0.getLongitude()));
                try {
                    int max = Math.max(i, ex7.Y3);
                    pq5 a = be3Var.s().a();
                    double d = max;
                    pq5 H0 = lk6.H0(a, d, d);
                    double d2 = -max;
                    be3Var.w(lk6.H0(a, d2, d2));
                    be3Var.w(H0);
                    i85 s = be3Var.s();
                    try {
                        lk6Var.I.n(nm.M(70.0f), 0, nm.M(70.0f), ((int) ((lk6Var.R.getCustomView().getMeasuredHeight() - nm.M(40.0f)) + lk6Var.S.getTranslationY())) + lk6Var.k0 + lk6Var.f0);
                        lk6Var.I.c(((jbi) a.j()).newCameraUpdateLatLngBounds(s, 0));
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                } catch (Exception unused) {
                }
            }
        }
        if (!gj3.y(lk6Var.p0)) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                gk6 gk6Var = (gk6) arrayList.get(i2);
                if (gk6Var.b != null && !faf.D(gk6Var.c)) {
                    k3c k3cVar = gk6Var.b.media.geo;
                    Location location = new Location("network");
                    location.setLatitude(k3cVar.lat);
                    location.setLongitude(k3cVar._long);
                    if (lk6Var.C0.distanceTo(location) > i) {
                    }
                }
            }
            z2 = false;
            if (z2 && k2dVar != null) {
                textView.setText(fj6.a0("LocationNotifiationCloser", null, 2131748359, y));
                if (r87Var.getTag() == null) {
                    r87Var.setTag(1);
                    r87Var.animate().setDuration(180L).alpha(0.0f).scaleX(0.5f).scaleY(0.5f).start();
                    textView.animate().setDuration(180L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                    return;
                }
                return;
            }
            if (k2dVar != null) {
                r87Var.setText(fj6.a0("LocationNotifiationButtonGroup", null, 2131748361, y));
            } else {
                r87Var.setText(fj6.a0("LocationNotifiationButtonUser", null, 2131748360, TextUtils.ellipsize(faf.k(k2dVar, true), r87Var.getPaint(), Math.max(nm.M(10.0f), (int) (((this.R - nm.M(94.0f)) * 1.5f) - ((int) Math.ceil(r87Var.getPaint().measureText(fj6.M0(2131748360, null)))))), TextUtils.TruncateAt.END), y));
            }
            if (r87Var.getTag() == null) {
                r87Var.setTag(null);
                r87Var.animate().setDuration(180L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                textView.animate().setDuration(180L).alpha(0.0f).scaleX(0.5f).scaleY(0.5f).start();
                return;
            }
            return;
        }
        z2 = true;
        if (z2) {
        }
        if (k2dVar != null) {
        }
        if (r87Var.getTag() == null) {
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
        sn8 sn8Var = this.w;
        int measuredHeight = i11 - sn8Var.getMeasuredHeight();
        int i12 = i3 - i;
        int measuredWidth = (i12 - sn8Var.getMeasuredWidth()) / 2;
        sn8Var.layout(measuredWidth, measuredHeight, sn8Var.getMeasuredWidth() + measuredWidth, sn8Var.getMeasuredHeight() + measuredHeight);
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && childAt != sn8Var) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                int i14 = layoutParams.gravity;
                if (i14 == -1) {
                    i14 = 51;
                }
                int i15 = i14 & ex7.w1;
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
        i79 i79Var;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        getRootView();
        getWindowVisibleDisplayFrame(this.n);
        setMeasuredDimension(size, size2);
        sn8 sn8Var = this.w;
        sn8Var.measure(View.MeasureSpec.makeMeasureSpec((this.y << 1) + size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        int childCount = getChildCount();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = this.getChildAt(i3);
            if (childAt.getVisibility() == 8 || childAt == sn8Var) {
                i79Var = this;
            } else {
                i79Var = this;
                i79Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
            }
            i3++;
            this = i79Var;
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
