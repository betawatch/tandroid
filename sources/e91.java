// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
            arrayList.add(new tu6(0, ((c91) arrayList2.get(i)).d.a.getPath(), 0, ((c91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (this.s == null) {
            lp2 lp2Var = new lp2(new ColorDrawable(cyb.v0(null, cyb.R9, false)), cyb.L4);
            this.s = lp2Var;
            lp2Var.x = true;
        }
        tsa tsaVar = (tsa) eh9Var.a;
        o81 o81Var = ((c91) this.e.get(i)).d;
        Object tag = tsaVar.getTag();
        ImageReceiver imageReceiver = tsaVar.c;
        boolean z = o81Var == tag;
        tsaVar.setTag(o81Var);
        int max = (int) Math.max(100.0f, bm.e1().x / bm.p);
        byte b = o81Var.d;
        File file = o81Var.a;
        if (b == 1) {
            imageReceiver.d0(st5.g("vthumb://0:" + file.getAbsolutePath()), io4.m(max, max, "_"), this.s, null, null, 0);
            tsaVar.m(bm.j0(o81Var.c, false, false), true);
        } else {
            imageReceiver.d0(st5.g("thumb://0:" + file.getAbsolutePath()), io4.m(max, max, "_"), this.s, null, null, 0);
            tsaVar.m(bm.j0(o81Var.c, false, false), false);
        }
        tsaVar.i(this.w.h.j.contains(o81Var), z);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new it2(viewGroup.getContext(), null);
        }
        d91 d91Var = new d91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        d91Var.setStyle(1);
        return new nf9(d91Var);
    }
}
