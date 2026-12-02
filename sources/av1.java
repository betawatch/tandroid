// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class av1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final /* synthetic */ ov1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av1(ov1 ov1Var, Context context) {
        super(context);
        this.c = ov1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        ov1 ov1Var = this.c;
        arrayList.add(ov1Var.Z1);
        arrayList.add(ov1Var.A0);
        arrayList.add(ov1Var.Z);
        arrayList.add(ov1Var.Z3);
        arrayList.add(ov1Var.X1);
        arrayList.add(ov1Var.m3);
        arrayList.add(ov1Var.a0);
        arrayList.add(ov1Var.y1);
        arrayList.add(ov1Var.U);
        arrayList.add(ov1Var.g2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov1 ov1Var = this.c;
        ov1Var.rd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        ov1Var.rd = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        ov1 ov1Var = this.c;
        ov1Var.rd = true;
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
        ov1Var.rd = false;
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
