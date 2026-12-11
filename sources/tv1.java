// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tv1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final /* synthetic */ hw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv1(hw1 hw1Var, Context context) {
        super(context);
        this.c = hw1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        hw1 hw1Var = this.c;
        arrayList.add(hw1Var.Z1);
        arrayList.add(hw1Var.A0);
        arrayList.add(hw1Var.Z);
        arrayList.add(hw1Var.Z3);
        arrayList.add(hw1Var.X1);
        arrayList.add(hw1Var.m3);
        arrayList.add(hw1Var.a0);
        arrayList.add(hw1Var.y1);
        arrayList.add(hw1Var.U);
        arrayList.add(hw1Var.g2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hw1 hw1Var = this.c;
        hw1Var.Ad = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        hw1Var.Ad = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        hw1 hw1Var = this.c;
        hw1Var.Ad = true;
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
        hw1Var.Ad = false;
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
