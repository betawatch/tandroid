// default package

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u59 extends bn9 implements bob {
    public final /* synthetic */ ProfileActivity j3;
    public VelocityTracker k3;
    public final /* synthetic */ ProfileActivity l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u59(ProfileActivity profileActivity, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.l3 = profileActivity;
        this.j3 = profileActivity;
    }

    @Override // bn9
    public final boolean L0(View view) {
        return view != this.l3.R;
    }

    @Override // bn9
    public final boolean N0(View view, float f, float f2) {
        return !(view instanceof s1);
    }

    @Override // bob
    public final void b(int[] iArr) {
        a aVar;
        aVar = ((e) this.j3).actionBar;
        iArr[0] = aVar.getMeasuredHeight();
        iArr[1] = getMeasuredHeight() - getPaddingBottom();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        View view = this.l3.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s59 s59Var = this.l3.R;
        if (s59Var == null || !s59Var.p0()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = ProfileActivity.v7;
        this.l3.b4();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View m;
        a aVar;
        int l2;
        int action = motionEvent.getAction();
        ProfileActivity profileActivity = this.l3;
        if (action == 0) {
            VelocityTracker velocityTracker2 = this.k3;
            if (velocityTracker2 == null) {
                this.k3 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.k3.addMovement(motionEvent);
        } else if (action == 2) {
            VelocityTracker velocityTracker3 = this.k3;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.k3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.k3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        } else if ((action == 1 || action == 3) && (velocityTracker = this.k3) != null) {
            if (action == 1) {
                velocityTracker.addMovement(motionEvent);
                this.k3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.k3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            this.k3.recycle();
            this.k3 = null;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (action == 2) {
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            aVar = ((e) profileActivity).actionBar;
            int i = currentActionBarHeight + (aVar.getOccupyStatusBar() ? cm.m : 0);
            if (!profileActivity.r2 || profileActivity.M0) {
                i = profileActivity.a.getMeasuredWidth();
                l2 = profileActivity.l2();
            } else {
                l2 = profileActivity.v2();
            }
            if (profileActivity.T1 >= (l2 + i) - 1.0f) {
                profileActivity.s3(true);
                onTouchEvent = false;
            }
        }
        if ((action == 1 || action == 3) && (m = profileActivity.c.m(0)) != null) {
            if (profileActivity.R1) {
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
            }
            profileActivity.S3(m, profileActivity.m2);
        }
        return onTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void x0(View view, View view2) {
    }
}
