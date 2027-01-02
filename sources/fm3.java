// default package

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fm3 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ fm3(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 2:
                ou7 ou7Var = (ou7) view;
                float min = Math.min(19.0f, (float) Math.floor(ou7Var.f + 1.0f));
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ValueAnimator valueAnimator = ou7Var.I;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ou7Var.f, min);
                ou7Var.I = ofFloat;
                ofFloat.setDuration(250L);
                ou7Var.I.addUpdateListener(new ux1(ou7Var, x, y, (byte) 6));
                ou7Var.I.start();
                return true;
            case 3:
                qxe qxeVar = (qxe) view;
                int i = qxeVar.g6;
                if (qxeVar.bf != 2 || ut6.e0(i).T() == null) {
                    return false;
                }
                boolean X5 = qxeVar.getMessageObject().X5(a69.c(ut6.e0(i).T()), false);
                qxeVar.P3(qxeVar.getMessageObject(), null, false, false, false, false);
                qxeVar.requestLayout();
                w59.b(false);
                if (X5) {
                    txe txeVar = qxeVar.cf;
                    w59.d(txeVar.y, null, txeVar.r[1], null, motionEvent.getX(), motionEvent.getY(), a69.c(ut6.e0(i).T()), qxeVar.g6, 0);
                    w59.f();
                }
                qxeVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 10));
                return true;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                gm3 gm3Var = (gm3) view;
                gm3Var.n = true;
                gm3Var.a();
                return true;
            case 2:
                ((ou7) view).H.forceFinished(true);
            case 1:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 2:
                ou7 ou7Var = (ou7) this.b;
                ou7Var.S = 0;
                ou7Var.R = 0;
                ou7Var.H.fling(0, 0, (int) (-f), (int) (-f2), TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID, TLObject.FLAG_31, ConnectionsManager.DEFAULT_DATACENTER_ID);
                ou7Var.postInvalidateOnAnimation();
                return true;
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                rt4 rt4Var = ((gm3) view).a;
                rt4Var.d -= f * 0.5f;
                rt4Var.i -= f2 * 0.05f;
                return true;
            case 1:
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            case 2:
                ((ou7) view).c(f, f2);
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                gm3 gm3Var = (gm3) view;
                rt4 rt4Var = gm3Var.a;
                if (Math.abs(rt4Var.d) <= 10.0f) {
                    float max = Math.max(1.0f, gm3Var.getWidth() / 2.0f);
                    float x = ((max - motionEvent.getX()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    float y = ((max - motionEvent.getY()) * ((((float) Math.random()) * 30.0f) + 40.0f)) / max;
                    gm3Var.a();
                    float f = rt4Var.d;
                    float f2 = rt4Var.i;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gm3Var.d = ofFloat;
                    ofFloat.setDuration(220L);
                    gm3Var.d.setInterpolator(new PathInterpolator(0.23f, 1.0f, 0.32f, 1.0f));
                    gm3Var.d.addUpdateListener(new in(this, f, x, f2, y, (byte) 2));
                    gm3Var.d.addListener(new ve2((Object) this, (byte) 15));
                    gm3Var.d.start();
                    break;
                }
                break;
            case 1:
                j27 j27Var = ((i27) view).e;
                if (!j27Var.c.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (j27Var.f.getLeft() >= motionEvent.getX() || motionEvent.getX() >= j27Var.f.getRight() || j27Var.f.getTop() >= motionEvent.getY() || motionEvent.getY() >= j27Var.f.getBottom())) {
                    j27Var.e(false);
                }
                break;
        }
        return super.onSingleTapUp(motionEvent);
    }
}
