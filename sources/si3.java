// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class si3 extends ye9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ pk3 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ si3(pk3 pk3Var, Context context, byte b) {
        super(context, null);
        this.g3 = b;
        this.h3 = pk3Var;
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.g3) {
            case 1:
                pk3 pk3Var = this.h3;
                ArrayList arrayList = pk3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    xi3 xi3Var = (xi3) getChildAt(i2);
                    int S = RecyclerView.S(xi3Var);
                    xi3Var.b = S;
                    boolean z = true;
                    xi3Var.a = true;
                    xi3Var.d = S == 0;
                    if (S != pk3Var.E.size() - 1) {
                        z = false;
                    }
                    xi3Var.c = z;
                    arrayList.add(xi3Var);
                }
                Collections.sort(arrayList, pk3Var.x0);
                while (i < arrayList.size()) {
                    xi3 xi3Var2 = (xi3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(xi3Var2.getX(), xi3Var2.getY());
                    if (xi3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-am.M(4.0f), -am.M(4.0f), am.M(50.0f), am.M(50.0f), (int) (xi3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(xi3Var2.getScaleX(), xi3Var2.getScaleY(), am.M(14.0f), xi3Var2.getCy());
                    xi3Var2.draw(canvas2);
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

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    pk3 pk3Var = this.h3;
                    if (pk3Var.d0 > 0.2f || pk3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 0:
                if (!this.h3.Q.contains(view)) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        switch (this.g3) {
            case 1:
                xl5 xl5Var = this.h3.K;
                if (xl5Var != null) {
                    xl5Var.f(true);
                    break;
                }
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.g3) {
            case 0:
                ArrayList arrayList = this.h3.c0;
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

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
