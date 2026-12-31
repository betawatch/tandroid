// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k6f extends zx5 {
    public boolean e;
    public final /* synthetic */ l6f f;

    public k6f(l6f l6fVar) {
        this.f = l6fVar;
    }

    @Override // zx5
    public final void a(RecyclerView recyclerView, rc9 rc9Var) {
        super.a(recyclerView, rc9Var);
        rc9Var.a.setPressed(false);
    }

    @Override // zx5
    public final int f(RecyclerView recyclerView, rc9 rc9Var) {
        l6f l6fVar = this.f;
        ArrayList arrayList = l6fVar.b;
        int m = zx5.m(0, 0);
        int b = rc9Var.b();
        if (b >= 0 && b < arrayList.size() && ((g6f) arrayList.get(b)).c != null && gd2.y(15, l6fVar.g())) {
            fyb fybVar = ((g6f) arrayList.get(b)).c;
            if (l6fVar.e0.isEmpty()) {
                View view = rc9Var.a;
                if ((view instanceof j6f) && fybVar.id == 1) {
                    this.e = true;
                    ((j6f) view).setSliding(true);
                    return zx5.m(0, 4);
                }
            }
            if (fybVar.pinned) {
                return zx5.m(3, 0);
            }
        }
        return m;
    }

    @Override // zx5
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override // zx5
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        int b;
        l6f l6fVar = this.f;
        ArrayList arrayList = l6fVar.b;
        if (rc9Var.f != rc9Var2.f || (b = rc9Var2.b()) < 0 || b >= arrayList.size() || ((g6f) arrayList.get(b)).c == null || !((g6f) arrayList.get(b)).c.pinned) {
            return false;
        }
        i93 i93Var = l6fVar.r;
        int b2 = rc9Var.b();
        int b3 = rc9Var2.b();
        l6f l6fVar2 = (l6f) i93Var.e;
        ArrayList arrayList2 = l6fVar2.b;
        arrayList2.add(b3, (g6f) arrayList2.remove(b2));
        ac9 itemAnimator = l6fVar2.R.getItemAnimator();
        e6f e6fVar = l6fVar2.M0;
        if (itemAnimator != e6fVar) {
            l6fVar2.R.setItemAnimator(e6fVar);
        }
        i93Var.j(b2, b3);
        return true;
    }

    @Override // zx5
    public final void q(rc9 rc9Var, int i) {
        l6f l6fVar = this.f;
        if (i != 0) {
            l6fVar.R.P0(false);
            rc9Var.a.setPressed(true);
            return;
        }
        ArrayList arrayList = l6fVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fyb fybVar = ((g6f) arrayList.get(i2)).c;
            if (fybVar != null && fybVar.pinned) {
                arrayList2.add(Integer.valueOf(fybVar.id));
            }
        }
        l6fVar.getMessagesController().m4.x(arrayList2, l6fVar.a);
    }

    @Override // zx5
    public final void r(rc9 rc9Var) {
        if (rc9Var != null) {
            j6f j6fVar = (j6f) rc9Var.a;
            fyb fybVar = j6fVar.Q;
            l6f l6fVar = this.f;
            if (fybVar != null) {
                r5f r5fVar = l6fVar.getMessagesController().m4;
                long j = l6fVar.a;
                fyb fybVar2 = j6fVar.Q;
                r5fVar.B(fybVar2.id, j, fybVar2.hidden);
            }
            l6fVar.g1 = j6fVar;
            c6f c6fVar = l6fVar.R;
            boolean z = !j6fVar.Q.hidden;
            int i = c6f.s3;
            c6fVar.K1(z, j6fVar);
            l6fVar.h1(true, true);
            fyb fybVar3 = j6fVar.g5;
            if (fybVar3 != null) {
                j6fVar.setTopicIcon(fybVar3);
            }
        }
    }
}
