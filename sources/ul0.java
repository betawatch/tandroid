// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ul0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final /* synthetic */ Object d;

    public ul0(dp4 dp4Var) {
        this.a = (byte) 1;
        this.d = dp4Var;
        this.b = new Rect();
        this.c = new Rect();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((e4a) obj3).setProgress(vl0.i1);
                ((e4a) obj2).setProgress(vl0.j1);
                ((e4a) obj).setProgress(vl0.k1);
                break;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                dp4 dp4Var = (dp4) obj;
                bp4 bp4Var = dp4Var.b;
                if (bp4Var.e() && !rect.equals(rect2)) {
                    dp4Var.h = true;
                    if (bp4Var.e()) {
                        dp4Var.c();
                        break;
                    }
                }
                break;
        }
    }

    public ul0(e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.a = (byte) 0;
        this.b = e4aVar;
        this.c = e4aVar2;
        this.d = e4aVar3;
    }
}
