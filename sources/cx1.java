// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cx1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final /* synthetic */ qx1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx1(qx1 qx1Var, Context context) {
        super(context);
        this.c = qx1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        qx1 qx1Var = this.c;
        arrayList.add(qx1Var.d2);
        arrayList.add(qx1Var.E0);
        arrayList.add(qx1Var.d0);
        arrayList.add(qx1Var.d4);
        arrayList.add(qx1Var.b2);
        arrayList.add(qx1Var.q3);
        arrayList.add(qx1Var.e0);
        arrayList.add(qx1Var.C1);
        arrayList.add(qx1Var.Y);
        arrayList.add(qx1Var.k2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qx1 qx1Var = this.c;
        qx1Var.Id = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        qx1Var.Id = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        qx1 qx1Var = this.c;
        qx1Var.Id = true;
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
        qx1Var.Id = false;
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
