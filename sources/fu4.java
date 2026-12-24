// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fu4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ hu4 c;

    public fu4(hu4 hu4Var) {
        this.c = hu4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        hu4 hu4Var = this.c;
        if (!hu4Var.f || hu4Var.n) {
            return false;
        }
        h9b h9bVar = hu4Var.c.m;
        if ((f / 7.0f) + ((float) h9bVar.i) >= hu4Var.getWidth() / 2.0f) {
            displayMetrics = hu4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = hu4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        h9bVar.i = hu4.a(displayMetrics, f3);
        hu4Var.d.m.i = hu4.b(hu4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) hu4Var.d.m.i));
        hu4Var.c.h();
        hu4Var.d.h();
        hu4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hu4 hu4Var = this.c;
        int i = hu4Var.J;
        if (!hu4Var.n) {
            cn.r(hu4Var.r);
        }
        if (!hu4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) hu4Var.c.m.i;
            this.b = (float) hu4Var.d.m.i;
            hu4Var.f = true;
        }
        if (hu4Var.f && !hu4Var.n) {
            hu4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            hu4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            hu4Var.c.h();
            hu4Var.d.h();
        }
        return hu4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        hu4 hu4Var = this.c;
        if (hu4Var.n || hu4Var.s) {
            return false;
        }
        hu4Var.c(true);
        return true;
    }
}
