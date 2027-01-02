// default package

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cs8 extends a89 implements u3b {
    public final /* synthetic */ ProfileActivity i3;
    public VelocityTracker j3;
    public final /* synthetic */ ProfileActivity k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs8(ProfileActivity profileActivity, Context context, ave aveVar) {
        super(context, aveVar);
        this.k3 = profileActivity;
        this.i3 = profileActivity;
    }

    @Override // a89
    public final boolean M0(View view) {
        return view != this.k3.R;
    }

    @Override // a89
    public final boolean O0(View view, float f, float f2) {
        return !(view instanceof s1);
    }

    @Override // u3b
    public final void a(int[] iArr) {
        a aVar;
        aVar = ((e) this.i3).actionBar;
        iArr[0] = aVar.getMeasuredHeight();
        iArr[1] = getMeasuredHeight() - getPaddingBottom();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        View view = this.k3.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        as8 as8Var = this.k3.R;
        if (as8Var == null || !as8Var.r0()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = ProfileActivity.o7;
        this.k3.g4();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View m;
        a aVar;
        int k2;
        int action = motionEvent.getAction();
        ProfileActivity profileActivity = this.k3;
        if (action == 0) {
            VelocityTracker velocityTracker2 = this.j3;
            if (velocityTracker2 == null) {
                this.j3 = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.j3.addMovement(motionEvent);
        } else if (action == 2) {
            VelocityTracker velocityTracker3 = this.j3;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.j3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.j3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        } else if ((action == 1 || action == 3) && (velocityTracker = this.j3) != null) {
            if (action == 1) {
                velocityTracker.addMovement(motionEvent);
                this.j3.computeCurrentVelocity(1000);
                profileActivity.m2 = this.j3.getYVelocity(motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            this.j3.recycle();
            this.j3 = null;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (action == 2) {
            int currentActionBarHeight = a.getCurrentActionBarHeight();
            aVar = ((e) profileActivity).actionBar;
            int i = currentActionBarHeight + (aVar.getOccupyStatusBar() ? pm.m : 0);
            if (!profileActivity.r2 || profileActivity.M0) {
                i = profileActivity.a.getMeasuredWidth();
                k2 = profileActivity.k2();
            } else {
                k2 = profileActivity.r2();
            }
            if (profileActivity.T1 >= (k2 + i) - 1.0f) {
                profileActivity.x3(true);
                onTouchEvent = false;
            }
        }
        if ((action == 1 || action == 3) && (m = profileActivity.c.m(0)) != null) {
            if (profileActivity.R1) {
                profileActivity.R1 = false;
                profileActivity.a.S0 = true;
            }
            profileActivity.X3(m, profileActivity.m2);
        }
        return onTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void x0(View view, View view2) {
    }
}
