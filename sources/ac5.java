// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ac5 extends z79 {
    public jc2 c;
    public final int d;
    public ArrayList h;
    public ha5 n;
    public final vb5 r;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public boolean s = false;

    public ac5(jc2 jc2Var, int i, vb5 vb5Var) {
        this.c = jc2Var;
        this.d = i;
        this.r = vb5Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    public final void E(ArrayList arrayList, ha5 ha5Var) {
        this.h = arrayList;
        this.n = ha5Var;
    }

    public final void F(pv pvVar, boolean z) {
        this.s = z;
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            View childAt = pvVar.getChildAt(i);
            if (childAt instanceof zb5) {
                zb5 zb5Var = (zb5) childAt;
                if (zb5Var.getVideoParticipant() != null) {
                    zb5Var.b(z);
                }
            }
        }
    }

    public final void G(a89 a89Var, boolean z) {
        if (this.c == null) {
            return;
        }
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList2.clear();
            jc2 jc2Var = this.c;
            if (!jc2Var.b.rtmp_stream) {
                arrayList2.addAll(jc2Var.g);
            }
            arrayList.clear();
            jc2 jc2Var2 = this.c;
            if (!jc2Var2.b.rtmp_stream) {
                arrayList.addAll(jc2Var2.f);
            }
            f();
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        ArrayList arrayList4 = new ArrayList(arrayList);
        arrayList2.clear();
        jc2 jc2Var3 = this.c;
        if (!jc2Var3.b.rtmp_stream) {
            arrayList2.addAll(jc2Var3.g);
        }
        arrayList.clear();
        jc2 jc2Var4 = this.c;
        if (!jc2Var4.b.rtmp_stream) {
            arrayList.addAll(jc2Var4.f);
        }
        vp7.a(new xb5(this, arrayList4, arrayList3), true).c(this);
        pm.a4(a89Var);
    }

    @Override // d89
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        pwb pwbVar;
        kc2 kc2Var;
        zb5 zb5Var = (zb5) z89Var.a;
        kc2 kc2Var2 = zb5Var.f;
        ArrayList arrayList = this.e;
        if (i < arrayList.size()) {
            kc2Var = (kc2) arrayList.get(i);
            pwbVar = ((kc2) arrayList.get(i)).a;
        } else {
            int size = i - arrayList.size();
            ArrayList arrayList2 = this.f;
            if (size >= arrayList2.size()) {
                return;
            }
            pwbVar = (pwb) arrayList2.get(i - arrayList.size());
            kc2Var = null;
        }
        zb5Var.e(kc2Var, pwbVar);
        if (kc2Var2 != null && !kc2Var2.equals(kc2Var) && zb5Var.O && zb5Var.getRenderer() != null) {
            zb5Var.b(false);
            if (kc2Var != null) {
                zb5Var.b(true);
                return;
            }
            return;
        }
        if (zb5Var.O) {
            if (zb5Var.getRenderer() == null && kc2Var != null && this.s) {
                zb5Var.b(true);
            } else {
                if (zb5Var.getRenderer() == null || kc2Var != null) {
                    return;
                }
                zb5Var.b(false);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        return new k79(new zb5(this, viewGroup.getContext()));
    }
}
