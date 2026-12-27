// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oa1 extends ga1 {
    public hv2 n;
    public final ArrayList r;
    public jr2 s;
    public final /* synthetic */ ta1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa1(ta1 ta1Var) {
        super(ta1Var, 1);
        this.w = ta1Var;
        this.r = new ArrayList();
    }

    @Override // ga1, fa1
    public final void F() {
        super.F();
        ArrayList arrayList = this.r;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            arrayList.add(new f17(0, ((ma1) arrayList2.get(i)).d.a.getPath(), 0, ((ma1) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (this.s == null) {
            jr2 jr2Var = new jr2(new ColorDrawable(fqd.v0(null, fqd.R9, false)), fqd.L4);
            this.s = jr2Var;
            jr2Var.x = true;
        }
        w0b w0bVar = (w0b) qo9Var.a;
        z91 z91Var = ((ma1) this.e.get(i)).d;
        Object tag = w0bVar.getTag();
        ImageReceiver imageReceiver = w0bVar.c;
        boolean z = z91Var == tag;
        w0bVar.setTag(z91Var);
        int max = (int) Math.max(100.0f, an.f1().x / an.p);
        byte b = z91Var.d;
        File file = z91Var.a;
        if (b == 1) {
            imageReceiver.c0(mz5.g("vthumb://0:" + file.getAbsolutePath()), jl4.o(max, max, "_"), this.s, null, null, 0);
            w0bVar.m(an.j0(z91Var.c, false, false), true);
        } else {
            imageReceiver.c0(mz5.g("thumb://0:" + file.getAbsolutePath()), jl4.o(max, max, "_"), this.s, null, null, 0);
            w0bVar.m(an.j0(z91Var.c, false, false), false);
        }
        w0bVar.j(this.w.h.j.contains(z91Var), z);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new hv2(viewGroup.getContext(), (bqd) null);
        }
        na1 na1Var = new na1(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        na1Var.setStyle(1);
        return new zm9(na1Var);
    }
}
