// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pm3 extends pn9 {
    public final /* synthetic */ byte i3;
    public final /* synthetic */ no3 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm3(no3 no3Var, Context context, byte b) {
        super(context, null);
        this.i3 = b;
        this.j3 = no3Var;
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.i3) {
            case 1:
                no3 no3Var = this.j3;
                ArrayList arrayList = no3Var.T;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    vm3 vm3Var = (vm3) getChildAt(i2);
                    int U = RecyclerView.U(vm3Var);
                    vm3Var.b = U;
                    boolean z = true;
                    vm3Var.a = true;
                    vm3Var.d = U == 0;
                    if (U != no3Var.H.size() - 1) {
                        z = false;
                    }
                    vm3Var.c = z;
                    arrayList.add(vm3Var);
                }
                Collections.sort(arrayList, no3Var.A0);
                while (i < arrayList.size()) {
                    vm3 vm3Var2 = (vm3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(vm3Var2.getX(), vm3Var2.getY());
                    if (vm3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-an.M(4.0f), -an.M(4.0f), an.M(50.0f), an.M(50.0f), (int) (vm3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(vm3Var2.getScaleX(), vm3Var2.getScaleY(), an.M(14.0f), vm3Var2.getCy());
                    vm3Var2.draw(canvas2);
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

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    no3 no3Var = this.j3;
                    if (no3Var.g0 > 0.2f || no3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 0:
                if (!this.j3.T.contains(view)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 0:
                ArrayList arrayList = this.j3.f0;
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

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        switch (this.i3) {
            case 1:
                ls5 ls5Var = this.j3.N;
                if (ls5Var != null) {
                    ls5Var.f(true);
                    break;
                }
                break;
        }
    }
}
