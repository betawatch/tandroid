// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m6f extends xv5 {
    public boolean e;
    public final /* synthetic */ n6f f;

    public m6f(n6f n6fVar) {
        this.f = n6fVar;
    }

    @Override // xv5
    public final void a(RecyclerView recyclerView, z89 z89Var) {
        super.a(recyclerView, z89Var);
        z89Var.a.setPressed(false);
    }

    @Override // xv5
    public final int f(RecyclerView recyclerView, z89 z89Var) {
        n6f n6fVar = this.f;
        ArrayList arrayList = n6fVar.b;
        int m = xv5.m(0, 0);
        int b = z89Var.b();
        if (b >= 0 && b < arrayList.size() && ((i6f) arrayList.get(b)).c != null && lc2.y(15, n6fVar.k())) {
            xvb xvbVar = ((i6f) arrayList.get(b)).c;
            if (n6fVar.e0.isEmpty()) {
                View view = z89Var.a;
                if ((view instanceof l6f) && xvbVar.id == 1) {
                    this.e = true;
                    ((l6f) view).setSliding(true);
                    return xv5.m(0, 4);
                }
            }
            if (xvbVar.pinned) {
                return xv5.m(3, 0);
            }
        }
        return m;
    }

    @Override // xv5
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override // xv5
    public final boolean o(RecyclerView recyclerView, z89 z89Var, z89 z89Var2) {
        int b;
        n6f n6fVar = this.f;
        ArrayList arrayList = n6fVar.b;
        if (z89Var.f != z89Var2.f || (b = z89Var2.b()) < 0 || b >= arrayList.size() || ((i6f) arrayList.get(b)).c == null || !((i6f) arrayList.get(b)).c.pinned) {
            return false;
        }
        d83 d83Var = n6fVar.r;
        int b2 = z89Var.b();
        int b3 = z89Var2.b();
        n6f n6fVar2 = (n6f) d83Var.e;
        ArrayList arrayList2 = n6fVar2.b;
        arrayList2.add(b3, (i6f) arrayList2.remove(b2));
        i89 itemAnimator = n6fVar2.R.getItemAnimator();
        g6f g6fVar = n6fVar2.M0;
        if (itemAnimator != g6fVar) {
            n6fVar2.R.setItemAnimator(g6fVar);
        }
        d83Var.j(b2, b3);
        return true;
    }

    @Override // xv5
    public final void q(z89 z89Var, int i) {
        n6f n6fVar = this.f;
        if (i != 0) {
            n6fVar.R.P0(false);
            z89Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = n6fVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xvb xvbVar = ((i6f) arrayList.get(i2)).c;
            if (xvbVar != null && xvbVar.pinned) {
                arrayList2.add(Integer.valueOf(xvbVar.id));
            }
        }
        n6fVar.getMessagesController().m4.x(arrayList2, n6fVar.a);
    }

    @Override // xv5
    public final void r(z89 z89Var) {
        if (z89Var != null) {
            l6f l6fVar = (l6f) z89Var.a;
            xvb xvbVar = l6fVar.Q;
            n6f n6fVar = this.f;
            if (xvbVar != null) {
                t5f t5fVar = n6fVar.getMessagesController().m4;
                long j = n6fVar.a;
                xvb xvbVar2 = l6fVar.Q;
                t5fVar.B(xvbVar2.id, j, xvbVar2.hidden);
            }
            n6fVar.g1 = l6fVar;
            e6f e6fVar = n6fVar.R;
            boolean z = !l6fVar.Q.hidden;
            int i = e6f.s3;
            e6fVar.K1(z, l6fVar);
            n6fVar.h1(true, true);
            xvb xvbVar3 = l6fVar.g5;
            if (xvbVar3 != null) {
                l6fVar.setTopicIcon(xvbVar3);
            }
        }
    }
}
