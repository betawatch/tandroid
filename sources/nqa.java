// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nqa implements View.OnLayoutChangeListener {
    public final /* synthetic */ rsa a;

    public nqa(rsa rsaVar) {
        this.a = rsaVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        t7 t7Var = this.a.q0;
        if (t7Var == null) {
            return;
        }
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }
}
