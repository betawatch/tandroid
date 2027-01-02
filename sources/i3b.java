// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class i3b extends g3b {
    public final ArrayList C;

    public i3b(int i, ArrayList arrayList) {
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
            i0d i0dVar = (i0d) arrayList.get(i2);
            if (i0dVar != null) {
                i0dVar.messageId = arrayList2.size();
                n57 n57Var = new n57(i, i0dVar);
                n57Var.s0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(n57Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            jq7.f(i).k(jq7.G5, this);
        }
    }

    @Override // g3b
    public final n57 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (n57) arrayList.get(i);
        }
        return null;
    }

    @Override // g3b
    public final int g() {
        return this.i.size();
    }

    @Override // g3b
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // g3b
    public final int i() {
        return this.i.size();
    }

    @Override // g3b
    public final boolean k() {
        return false;
    }

    @Override // g3b
    public final boolean l() {
        return false;
    }

    @Override // g3b
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // g3b
    public final boolean r(int i) {
        return false;
    }

    @Override // g3b
    public final void j() {
    }

    @Override // g3b
    public final void s() {
    }

    @Override // g3b
    public final void x() {
    }
}
