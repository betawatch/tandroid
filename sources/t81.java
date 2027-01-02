// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t81 extends l81 {
    public iq2 n;
    public final ArrayList r;
    public mm2 s;
    public final /* synthetic */ y81 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t81(y81 y81Var) {
        super(y81Var, 1);
        this.w = y81Var;
        this.r = new ArrayList();
    }

    @Override // l81, k81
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
            arrayList.add(new vp6(0, ((r81) arrayList2.get(i)).d.a.getPath(), 0, ((r81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (this.s == null) {
            mm2 mm2Var = new mm2(new ColorDrawable(eve.v0(null, eve.R9, false)), eve.L4);
            this.s = mm2Var;
            mm2Var.x = true;
        }
        bha bhaVar = (bha) z89Var.a;
        e81 e81Var = ((r81) this.e.get(i)).d;
        Object tag = bhaVar.getTag();
        ImageReceiver imageReceiver = bhaVar.c;
        boolean z = e81Var == tag;
        bhaVar.setTag(e81Var);
        int max = (int) Math.max(100.0f, pm.f1().x / pm.p);
        byte b = e81Var.d;
        File file = e81Var.a;
        if (b == 1) {
            imageReceiver.b0(vo5.g("vthumb://0:" + file.getAbsolutePath()), vd4.p(max, max, "_"), this.s, null, null, 0);
            bhaVar.m(pm.j0(e81Var.c, false, false), true);
        } else {
            imageReceiver.b0(vo5.g("thumb://0:" + file.getAbsolutePath()), vd4.p(max, max, "_"), this.s, null, null, 0);
            bhaVar.m(pm.j0(e81Var.c, false, false), false);
        }
        bhaVar.j(this.w.h.j.contains(e81Var), z);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new iq2(viewGroup.getContext(), (ave) null);
        }
        s81 s81Var = new s81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        s81Var.setStyle(1);
        return new k79(s81Var);
    }
}
