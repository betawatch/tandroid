// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fj3 extends eg9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ dl3 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj3(dl3 dl3Var, Context context, byte b) {
        super(context, null);
        this.g3 = b;
        this.h3 = dl3Var;
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.g3) {
            case 1:
                dl3 dl3Var = this.h3;
                ArrayList arrayList = dl3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    kj3 kj3Var = (kj3) getChildAt(i2);
                    int T = RecyclerView.T(kj3Var);
                    kj3Var.b = T;
                    boolean z = true;
                    kj3Var.a = true;
                    kj3Var.d = T == 0;
                    if (T != dl3Var.E.size() - 1) {
                        z = false;
                    }
                    kj3Var.c = z;
                    arrayList.add(kj3Var);
                }
                Collections.sort(arrayList, dl3Var.x0);
                while (i < arrayList.size()) {
                    kj3 kj3Var2 = (kj3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(kj3Var2.getX(), kj3Var2.getY());
                    if (kj3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-bm.M(4.0f), -bm.M(4.0f), bm.M(50.0f), bm.M(50.0f), (int) (kj3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(kj3Var2.getScaleX(), kj3Var2.getScaleY(), bm.M(14.0f), kj3Var2.getCy());
                    kj3Var2.draw(canvas2);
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

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    dl3 dl3Var = this.h3;
                    if (dl3Var.d0 > 0.2f || dl3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        switch (this.g3) {
            case 1:
                vm5 vm5Var = this.h3.K;
                if (vm5Var != null) {
                    vm5Var.f(true);
                    break;
                }
                break;
        }
    }
}
