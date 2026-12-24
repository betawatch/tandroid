// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rz9 extends npf {
    public final /* synthetic */ zz9 a;
    public final /* synthetic */ b0a b;

    public rz9(b0a b0aVar, zz9 zz9Var) {
        this.b = b0aVar;
        this.a = zz9Var;
    }

    @Override // npf
    public final void a(boolean z) {
        this.a.y();
        b0a b0aVar = this.b;
        if (z) {
            pz9 pz9Var = b0aVar.y3;
            b0aVar.A3 = pz9Var.B0;
            b0aVar.B3 = pz9Var.C0;
            b0aVar.C3 = pz9Var.D0;
            b0aVar.setEditTextsLocked(true);
            b0aVar.r3();
            b0aVar.Z2();
            return;
        }
        final int i = b0aVar.A3;
        final int i2 = b0aVar.B3;
        final int i3 = b0aVar.C3;
        b0aVar.A3 = -1;
        b0aVar.B3 = -1;
        b0aVar.C3 = 0;
        boolean z2 = b0aVar.D3;
        final float f = b0aVar.E3;
        final float f2 = b0aVar.F3;
        b0aVar.D3 = false;
        b0aVar.setEditTextsLocked(false);
        b0aVar.Z2();
        if (z2) {
            b0aVar.post(new Runnable() { // from class: qz9
                @Override // java.lang.Runnable
                public final void run() {
                    b0a b0aVar2 = rz9.this.b;
                    for (int i4 = 0; i4 < b0aVar2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = b0aVar2.getChildAt(i4);
                        boolean z3 = childAt instanceof w3a;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            w3a w3aVar = (w3a) childAt;
                            if (b0a.p4(w3aVar.getEditText(), f3, f4)) {
                                return;
                            }
                            if (w3aVar.l() && b0a.p4(w3aVar.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof ww9) {
                            if (b0a.p4(((ww9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof dx9) && b0a.p4(((dx9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        b0aVar2.G4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            b0aVar.post(new yp2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = b0aVar.findFocus();
        if (findFocus instanceof px9) {
            b0aVar.post(new kx9((px9) findFocus, (byte) 2));
        }
    }
}
