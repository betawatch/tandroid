// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class n8b extends l8b {
    public final ArrayList C;

    public n8b(int i, ArrayList arrayList) {
        super(i, 0L, 3, -1, null);
        this.C = new ArrayList();
        F(arrayList);
    }

    public final void F(ArrayList arrayList) {
        int i;
        ArrayList arrayList2 = this.i;
        arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            i = this.c;
            if (i2 >= size) {
                break;
            }
            e0d e0dVar = (e0d) arrayList.get(i2);
            if (e0dVar != null) {
                e0dVar.messageId = arrayList2.size();
                z77 z77Var = new z77(i, e0dVar);
                z77Var.s0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(z77Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            ws7.f(i).k(ws7.G5, this);
        }
    }

    @Override // l8b
    public final z77 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (z77) arrayList.get(i);
        }
        return null;
    }

    @Override // l8b
    public final int g() {
        return this.i.size();
    }

    @Override // l8b
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // l8b
    public final int i() {
        return this.i.size();
    }

    @Override // l8b
    public final boolean k() {
        return false;
    }

    @Override // l8b
    public final boolean l() {
        return false;
    }

    @Override // l8b
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // l8b
    public final boolean r(int i) {
        return false;
    }

    @Override // l8b
    public final void j() {
    }

    @Override // l8b
    public final void s() {
    }

    @Override // l8b
    public final void x() {
    }
}
