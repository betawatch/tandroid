// default package

import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ul0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final /* synthetic */ Object d;

    public ul0(ep4 ep4Var) {
        this.a = (byte) 1;
        this.d = ep4Var;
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
                ((f4a) obj3).setProgress(vl0.i1);
                ((f4a) obj2).setProgress(vl0.j1);
                ((f4a) obj).setProgress(vl0.k1);
                break;
            default:
                Rect rect = (Rect) obj3;
                rect.set(i, i2, i3, i4);
                Rect rect2 = (Rect) obj2;
                rect2.set(i5, i6, i7, i8);
                ep4 ep4Var = (ep4) obj;
                cp4 cp4Var = ep4Var.b;
                if (cp4Var.e() && !rect.equals(rect2)) {
                    ep4Var.h = true;
                    if (cp4Var.e()) {
                        ep4Var.c();
                        break;
                    }
                }
                break;
        }
    }

    public ul0(f4a f4aVar, f4a f4aVar2, f4a f4aVar3) {
        this.a = (byte) 0;
        this.b = f4aVar;
        this.c = f4aVar2;
        this.d = f4aVar3;
    }
}
