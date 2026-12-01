// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class oh3 extends tb9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ nj3 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oh3(nj3 nj3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = nj3Var;
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.f3) {
            case 1:
                nj3 nj3Var = this.g3;
                ArrayList arrayList = nj3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    th3 th3Var = (th3) getChildAt(i2);
                    int S = RecyclerView.S(th3Var);
                    th3Var.b = S;
                    boolean z = true;
                    th3Var.a = true;
                    th3Var.d = S == 0;
                    if (S != nj3Var.E.size() - 1) {
                        z = false;
                    }
                    th3Var.c = z;
                    arrayList.add(th3Var);
                }
                Collections.sort(arrayList, nj3Var.x0);
                while (i < arrayList.size()) {
                    th3 th3Var2 = (th3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(th3Var2.getX(), th3Var2.getY());
                    if (th3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-gl.M(4.0f), -gl.M(4.0f), gl.M(50.0f), gl.M(50.0f), (int) (th3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(th3Var2.getScaleX(), th3Var2.getScaleY(), gl.M(14.0f), th3Var2.getCy());
                    th3Var2.draw(canvas2);
                    canvas2.restoreToCount(save);
                    i++;
                    canvas = canvas2;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    nj3 nj3Var = this.g3;
                    if (nj3Var.d0 > 0.2f || nj3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.f3) {
            case 0:
                if (!this.g3.Q.contains(view)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        switch (this.f3) {
            case 1:
                lj5 lj5Var = this.g3.K;
                if (lj5Var != null) {
                    lj5Var.f(true);
                    break;
                }
                break;
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.f3) {
            case 0:
                ArrayList arrayList = this.g3.c0;
                super.onLayout(z, i, i2, i3, i4);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((Runnable) arrayList.get(i5)).run();
                }
                arrayList.clear();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
