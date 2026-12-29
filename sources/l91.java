// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l91 extends d91 {
    public us2 n;
    public final ArrayList r;
    public wo2 s;
    public final /* synthetic */ q91 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l91(q91 q91Var) {
        super(q91Var, 1);
        this.w = q91Var;
        this.r = new ArrayList();
    }

    @Override // d91, c91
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
            arrayList.add(new bw6(0, ((j91) arrayList2.get(i)).d.a.getPath(), 0, ((j91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (this.s == null) {
            wo2 wo2Var = new wo2(new ColorDrawable(yle.v0(null, yle.R9, false)), yle.L4);
            this.s = wo2Var;
            wo2Var.x = true;
        }
        qsa qsaVar = (qsa) ci9Var.a;
        w81 w81Var = ((j91) this.e.get(i)).d;
        Object tag = qsaVar.getTag();
        ImageReceiver imageReceiver = qsaVar.c;
        boolean z = w81Var == tag;
        qsaVar.setTag(w81Var);
        int max = (int) Math.max(100.0f, nm.f1().x / nm.p);
        byte b = w81Var.d;
        File file = w81Var.a;
        if (b == 1) {
            imageReceiver.b0(au5.g("vthumb://0:" + file.getAbsolutePath()), sh4.o(max, max, "_"), this.s, null, null, 0);
            qsaVar.m(nm.j0(w81Var.c, false, false), true);
        } else {
            imageReceiver.b0(au5.g("thumb://0:" + file.getAbsolutePath()), sh4.o(max, max, "_"), this.s, null, null, 0);
            qsaVar.m(nm.j0(w81Var.c, false, false), false);
        }
        qsaVar.j(this.w.h.j.contains(w81Var), z);
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new us2(viewGroup.getContext(), (ule) null);
        }
        k91 k91Var = new k91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        k91Var.setStyle(1);
        return new mg9(k91Var);
    }
}
