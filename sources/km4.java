// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class km4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ mm4 c;

    public km4(mm4 mm4Var) {
        this.c = mm4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        mm4 mm4Var = this.c;
        if (!mm4Var.f || mm4Var.n) {
            return false;
        }
        qta qtaVar = mm4Var.c.m;
        if ((f / 7.0f) + ((float) qtaVar.i) >= mm4Var.getWidth() / 2.0f) {
            displayMetrics = mm4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = mm4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        qtaVar.i = mm4.a(displayMetrics, f3);
        mm4Var.d.m.i = mm4.b(mm4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) mm4Var.d.m.i));
        mm4Var.c.h();
        mm4Var.d.h();
        mm4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mm4 mm4Var = this.c;
        int i = mm4Var.G;
        if (!mm4Var.n) {
            hl.r(mm4Var.r);
        }
        if (!mm4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) mm4Var.c.m.i;
            this.b = (float) mm4Var.d.m.i;
            mm4Var.f = true;
        }
        if (mm4Var.f && !mm4Var.n) {
            mm4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            mm4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            mm4Var.c.h();
            mm4Var.d.h();
        }
        return mm4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        mm4 mm4Var = this.c;
        if (mm4Var.n || mm4Var.s) {
            return false;
        }
        mm4Var.c(true);
        return true;
    }
}
