// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ov1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final /* synthetic */ cw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov1(cw1 cw1Var, Context context) {
        super(context);
        this.c = cw1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        cw1 cw1Var = this.c;
        arrayList.add(cw1Var.Z1);
        arrayList.add(cw1Var.A0);
        arrayList.add(cw1Var.Z);
        arrayList.add(cw1Var.Z3);
        arrayList.add(cw1Var.X1);
        arrayList.add(cw1Var.m3);
        arrayList.add(cw1Var.a0);
        arrayList.add(cw1Var.y1);
        arrayList.add(cw1Var.U);
        arrayList.add(cw1Var.g2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cw1 cw1Var = this.c;
        cw1Var.rd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        cw1Var.rd = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        cw1 cw1Var = this.c;
        cw1Var.rd = true;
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
        cw1Var.rd = false;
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
