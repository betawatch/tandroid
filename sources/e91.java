// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e91 extends v81 {
    public it2 n;
    public final ArrayList r;
    public lp2 s;
    public final /* synthetic */ j91 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e91(j91 j91Var) {
        super(j91Var, 1);
        this.w = j91Var;
        this.r = new ArrayList();
    }

    @Override // v81, u81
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
            arrayList.add(new qu6(0, ((c91) arrayList2.get(i)).d.a.getPath(), 0, ((c91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        if (this.s == null) {
            lp2 lp2Var = new lp2(new ColorDrawable(vxb.v0(null, vxb.R9, false)), vxb.L4);
            this.s = lp2Var;
            lp2Var.x = true;
        }
        qsa qsaVar = (qsa) bh9Var.a;
        o81 o81Var = ((c91) this.e.get(i)).d;
        Object tag = qsaVar.getTag();
        ImageReceiver imageReceiver = qsaVar.c;
        boolean z = o81Var == tag;
        qsaVar.setTag(o81Var);
        int max = (int) Math.max(100.0f, bm.e1().x / bm.p);
        byte b = o81Var.d;
        File file = o81Var.a;
        if (b == 1) {
            imageReceiver.d0(qt5.g("vthumb://0:" + file.getAbsolutePath()), go4.m(max, max, "_"), this.s, null, null, 0);
            qsaVar.m(bm.j0(o81Var.c, false, false), true);
        } else {
            imageReceiver.d0(qt5.g("thumb://0:" + file.getAbsolutePath()), go4.m(max, max, "_"), this.s, null, null, 0);
            qsaVar.m(bm.j0(o81Var.c, false, false), false);
        }
        qsaVar.i(this.w.h.j.contains(o81Var), z);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new it2(viewGroup.getContext(), null);
        }
        d91 d91Var = new d91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        d91Var.setStyle(1);
        return new kf9(d91Var);
    }
}
