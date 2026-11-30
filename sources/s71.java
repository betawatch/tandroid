// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s71 extends k71 {
    public hr2 n;
    public final ArrayList r;
    public jn2 s;
    public final /* synthetic */ x71 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s71(x71 x71Var) {
        super(x71Var, 1);
        this.w = x71Var;
        this.r = new ArrayList();
    }

    @Override // k71, j71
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
            arrayList.add(new uq6(0, ((q71) arrayList2.get(i)).d.a.getPath(), 0, ((q71) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        if (this.s == null) {
            jn2 jn2Var = new jn2(new ColorDrawable(xrb.w0(null, xrb.X9, false)), xrb.R4);
            this.s = jn2Var;
            jn2Var.x = true;
        }
        cna cnaVar = (cna) ub9Var.a;
        d71 d71Var = ((q71) this.e.get(i)).d;
        Object tag = cnaVar.getTag();
        ImageReceiver imageReceiver = cnaVar.c;
        boolean z = d71Var == tag;
        cnaVar.setTag(d71Var);
        int max = (int) Math.max(100.0f, hl.c1().x / hl.p);
        byte b = d71Var.d;
        File file = d71Var.a;
        if (b == 1) {
            imageReceiver.d0(mp5.g("vthumb://0:" + file.getAbsolutePath()), se4.n(max, max, "_"), this.s, null, null, 0);
            cnaVar.m(hl.j0(d71Var.c, false, false), true);
        } else {
            imageReceiver.d0(mp5.g("thumb://0:" + file.getAbsolutePath()), se4.n(max, max, "_"), this.s, null, null, 0);
            cnaVar.m(hl.j0(d71Var.c, false, false), false);
        }
        cnaVar.i(this.w.h.j.contains(d71Var), z);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new hr2(viewGroup.getContext(), null);
        }
        r71 r71Var = new r71(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        r71Var.setStyle(1);
        return new ba9(r71Var);
    }
}
