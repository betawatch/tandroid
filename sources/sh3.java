// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sh3 extends u99 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ pj3 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sh3(pj3 pj3Var, Context context, byte b) {
        super(context, null);
        this.f3 = b;
        this.g3 = pj3Var;
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.f3) {
            case 1:
                pj3 pj3Var = this.g3;
                ArrayList arrayList = pj3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    xh3 xh3Var = (xh3) getChildAt(i2);
                    int S = RecyclerView.S(xh3Var);
                    xh3Var.b = S;
                    boolean z = true;
                    xh3Var.a = true;
                    xh3Var.d = S == 0;
                    if (S != pj3Var.E.size() - 1) {
                        z = false;
                    }
                    xh3Var.c = z;
                    arrayList.add(xh3Var);
                }
                Collections.sort(arrayList, pj3Var.x0);
                while (i < arrayList.size()) {
                    xh3 xh3Var2 = (xh3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(xh3Var2.getX(), xh3Var2.getY());
                    if (xh3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-hm.L(4.0f), -hm.L(4.0f), hm.L(50.0f), hm.L(50.0f), (int) (xh3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(xh3Var2.getScaleX(), xh3Var2.getScaleY(), hm.L(14.0f), xh3Var2.getCy());
                    xh3Var2.draw(canvas2);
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

    @Override // u99, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    pj3 pj3Var = this.g3;
                    if (pj3Var.d0 > 0.2f || pj3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
    public final void n0(int i) {
        switch (this.f3) {
            case 1:
                ei5 ei5Var = this.g3.K;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    break;
                }
                break;
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
