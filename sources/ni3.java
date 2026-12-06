// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ni3 extends ce9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ mk3 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ni3(mk3 mk3Var, Context context, byte b) {
        super(context, null);
        this.g3 = b;
        this.h3 = mk3Var;
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.g3) {
            case 1:
                mk3 mk3Var = this.h3;
                ArrayList arrayList = mk3Var.Q;
                arrayList.clear();
                int i = 0;
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    si3 si3Var = (si3) getChildAt(i2);
                    int S = RecyclerView.S(si3Var);
                    si3Var.b = S;
                    boolean z = true;
                    si3Var.a = true;
                    si3Var.d = S == 0;
                    if (S != mk3Var.E.size() - 1) {
                        z = false;
                    }
                    si3Var.c = z;
                    arrayList.add(si3Var);
                }
                Collections.sort(arrayList, mk3Var.x0);
                while (i < arrayList.size()) {
                    si3 si3Var2 = (si3) arrayList.get(i);
                    int save = canvas.save();
                    canvas.translate(si3Var2.getX(), si3Var2.getY());
                    if (si3Var2.getAlpha() != 1.0f) {
                        canvas2 = canvas;
                        canvas2.saveLayerAlpha(-ul.M(4.0f), -ul.M(4.0f), ul.M(50.0f), ul.M(50.0f), (int) (si3Var2.getAlpha() * 255.0f), 31);
                    } else {
                        canvas2 = canvas;
                    }
                    canvas2.scale(si3Var2.getScaleX(), si3Var2.getScaleY(), ul.M(14.0f), si3Var2.getCy());
                    si3Var2.draw(canvas2);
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

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    mk3 mk3Var = this.h3;
                    if (mk3Var.d0 > 0.2f || mk3Var.getAlpha() == 0.0f) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return false;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
                uk5 uk5Var = this.h3.K;
                if (uk5Var != null) {
                    uk5Var.f(true);
                    break;
                }
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
