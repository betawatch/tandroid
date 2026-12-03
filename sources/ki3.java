// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ki3 extends la {
    public final boolean d;
    public final /* synthetic */ hk3 e;

    public ki3(hk3 hk3Var, boolean z) {
        this.e = hk3Var;
        this.d = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        boolean z = this.d;
        hk3 hk3Var = this.e;
        return (z ? hk3Var.E : hk3Var.y).size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ni3 ni3Var = (ni3) pd9Var.a;
        ni3Var.b = i;
        boolean z = this.d;
        hk3 hk3Var = this.e;
        if (z) {
            ni3Var.setDialogId(((li3) hk3Var.E.get(i)).c);
        } else {
            ni3Var.setDialogId(((li3) hk3Var.y.get(i)).c);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ni3 ni3Var = new ni3(this.e, viewGroup.getContext());
        boolean z = this.d;
        ni3Var.O = z;
        if (z) {
            ni3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new wb9(ni3Var);
    }
}
