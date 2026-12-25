// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class du4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ fu4 c;

    public du4(fu4 fu4Var) {
        this.c = fu4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        fu4 fu4Var = this.c;
        if (!fu4Var.f || fu4Var.n) {
            return false;
        }
        i8b i8bVar = fu4Var.c.m;
        if ((f / 7.0f) + ((float) i8bVar.i) >= fu4Var.getWidth() / 2.0f) {
            displayMetrics = fu4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = fu4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        i8bVar.i = fu4.a(displayMetrics, f3);
        fu4Var.d.m.i = fu4.b(fu4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) fu4Var.d.m.i));
        fu4Var.c.h();
        fu4Var.d.h();
        fu4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        fu4 fu4Var = this.c;
        int i = fu4Var.J;
        if (!fu4Var.n) {
            cn.r(fu4Var.r);
        }
        if (!fu4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) fu4Var.c.m.i;
            this.b = (float) fu4Var.d.m.i;
            fu4Var.f = true;
        }
        if (fu4Var.f && !fu4Var.n) {
            fu4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            fu4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            fu4Var.c.h();
            fu4Var.d.h();
        }
        return fu4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fu4 fu4Var = this.c;
        if (fu4Var.n || fu4Var.s) {
            return false;
        }
        fu4Var.c(true);
        return true;
    }
}
