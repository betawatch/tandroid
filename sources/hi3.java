// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hi3 extends td9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ gk3 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hi3(gk3 gk3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = gk3Var;
    }

    @Override // td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.f3) {
            case 1:
                gk3 gk3Var = this.g3;
                ArrayList arrayList = gk3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    mi3 mi3Var = (mi3) getChildAt(i2);
                    int S = RecyclerView.S(mi3Var);
                    mi3Var.b = S;
                    boolean z = true;
                    mi3Var.a = true;
                    mi3Var.d = S == 0;
                    if (S != gk3Var.E.size() - 1) {
                        z = false;
                    }
                    mi3Var.c = z;
                    arrayList.add(mi3Var);
                }
                Collections.sort(arrayList, gk3Var.x0);
                while (i < arrayList.size()) {
                    mi3 mi3Var2 = (mi3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(mi3Var2.getX(), mi3Var2.getY());
                    if (mi3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-pl.M(4.0f), -pl.M(4.0f), pl.M(50.0f), pl.M(50.0f), (int) (mi3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(mi3Var2.getScaleX(), mi3Var2.getScaleY(), pl.M(14.0f), mi3Var2.getCy());
                    mi3Var2.draw(canvas2);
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

    @Override // td9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    gk3 gk3Var = this.g3;
                    if (gk3Var.d0 > 0.2f || gk3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
                ok5 ok5Var = this.g3.K;
                if (ok5Var != null) {
                    ok5Var.f(true);
                    break;
                }
                break;
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
