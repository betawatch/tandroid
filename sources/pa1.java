// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pa1 extends ha1 {
    public iv2 n;
    public final ArrayList r;
    public kr2 s;
    public final /* synthetic */ ua1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa1(ua1 ua1Var) {
        super(ua1Var, 1);
        this.w = ua1Var;
        this.r = new ArrayList();
    }

    @Override // ha1, ga1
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
            arrayList.add(new t17(0, ((na1) arrayList2.get(i)).d.a.getPath(), 0, ((na1) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (this.s == null) {
            kr2 kr2Var = new kr2(new ColorDrawable(ord.v0(null, ord.R9, false)), ord.L4);
            this.s = kr2Var;
            kr2Var.x = true;
        }
        v1b v1bVar = (v1b) pp9Var.a;
        aa1 aa1Var = ((na1) this.e.get(i)).d;
        Object tag = v1bVar.getTag();
        ImageReceiver imageReceiver = v1bVar.c;
        boolean z = aa1Var == tag;
        v1bVar.setTag(aa1Var);
        int max = (int) Math.max(100.0f, an.f1().x / an.p);
        byte b = aa1Var.d;
        File file = aa1Var.a;
        if (b == 1) {
            imageReceiver.c0(oz5.g("vthumb://0:" + file.getAbsolutePath()), kl4.o(max, max, "_"), this.s, null, null, 0);
            v1bVar.m(an.j0(aa1Var.c, false, false), true);
        } else {
            imageReceiver.c0(oz5.g("thumb://0:" + file.getAbsolutePath()), kl4.o(max, max, "_"), this.s, null, null, 0);
            v1bVar.m(an.j0(aa1Var.c, false, false), false);
        }
        v1bVar.j(this.w.h.j.contains(aa1Var), z);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new iv2(viewGroup.getContext(), (krd) null);
        }
        oa1 oa1Var = new oa1(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        oa1Var.setStyle(1);
        return new yn9(oa1Var);
    }
}
