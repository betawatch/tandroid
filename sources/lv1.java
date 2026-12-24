// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lv1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final /* synthetic */ zv1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv1(zv1 zv1Var, Context context) {
        super(context);
        this.c = zv1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        zv1 zv1Var = this.c;
        arrayList.add(zv1Var.a2);
        arrayList.add(zv1Var.B0);
        arrayList.add(zv1Var.a0);
        arrayList.add(zv1Var.a4);
        arrayList.add(zv1Var.Y1);
        arrayList.add(zv1Var.n3);
        arrayList.add(zv1Var.b0);
        arrayList.add(zv1Var.z1);
        arrayList.add(zv1Var.V);
        arrayList.add(zv1Var.h2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zv1 zv1Var = this.c;
        zv1Var.Cd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        zv1Var.Cd = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        zv1 zv1Var = this.c;
        zv1Var.Cd = true;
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
        zv1Var.Cd = false;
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
