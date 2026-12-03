// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nv1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final /* synthetic */ bw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(bw1 bw1Var, Context context) {
        super(context);
        this.c = bw1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        bw1 bw1Var = this.c;
        arrayList.add(bw1Var.Z1);
        arrayList.add(bw1Var.A0);
        arrayList.add(bw1Var.Z);
        arrayList.add(bw1Var.Z3);
        arrayList.add(bw1Var.X1);
        arrayList.add(bw1Var.m3);
        arrayList.add(bw1Var.a0);
        arrayList.add(bw1Var.y1);
        arrayList.add(bw1Var.U);
        arrayList.add(bw1Var.g2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw1 bw1Var = this.c;
        bw1Var.rd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        bw1Var.rd = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        bw1 bw1Var = this.c;
        bw1Var.rd = true;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.getVisibility() == 0) {
                view.setVisibility(8);
                this.b.add(view);
            }
        }
        bw1Var.rd = false;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        a();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view != null) {
                view.setTranslationX(f);
            }
        }
    }
}
