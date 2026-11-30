// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sg3 extends l99 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ ri3 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sg3(ri3 ri3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = ri3Var;
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.f3) {
            case 1:
                ri3 ri3Var = this.g3;
                ArrayList arrayList = ri3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    xg3 xg3Var = (xg3) getChildAt(i2);
                    int S = RecyclerView.S(xg3Var);
                    xg3Var.b = S;
                    boolean z = true;
                    xg3Var.a = true;
                    xg3Var.d = S == 0;
                    if (S != ri3Var.E.size() - 1) {
                        z = false;
                    }
                    xg3Var.c = z;
                    arrayList.add(xg3Var);
                }
                Collections.sort(arrayList, ri3Var.x0);
                while (i < arrayList.size()) {
                    xg3 xg3Var2 = (xg3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(xg3Var2.getX(), xg3Var2.getY());
                    if (xg3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-gl.M(4.0f), -gl.M(4.0f), gl.M(50.0f), gl.M(50.0f), (int) (xg3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(xg3Var2.getScaleX(), xg3Var2.getScaleY(), gl.M(14.0f), xg3Var2.getCy());
                    xg3Var2.draw(canvas2);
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

    @Override // l99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    ri3 ri3Var = this.g3;
                    if (ri3Var.d0 > 0.2f || ri3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
                jh5 jh5Var = this.g3.K;
                if (jh5Var != null) {
                    jh5Var.f(true);
                    break;
                }
                break;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
