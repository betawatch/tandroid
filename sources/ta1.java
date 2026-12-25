// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ta1 extends la1 {
    public ov2 n;
    public final ArrayList r;
    public qr2 s;
    public final /* synthetic */ ya1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta1(ya1 ya1Var) {
        super(ya1Var, 1);
        this.w = ya1Var;
        this.r = new ArrayList();
    }

    @Override // la1, ka1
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
            arrayList.add(new l17(0, ((ra1) arrayList2.get(i)).d.a.getPath(), 0, ((ra1) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        if (this.s == null) {
            qr2 qr2Var = new qr2(new ColorDrawable(d7c.v0(null, d7c.R9, false)), d7c.L4);
            this.s = qr2Var;
            qr2Var.x = true;
        }
        d1b d1bVar = (d1b) vo9Var.a;
        ea1 ea1Var = ((ra1) this.e.get(i)).d;
        Object tag = d1bVar.getTag();
        ImageReceiver imageReceiver = d1bVar.c;
        boolean z = ea1Var == tag;
        d1bVar.setTag(ea1Var);
        int max = (int) Math.max(100.0f, cn.f1().x / cn.p);
        byte b = ea1Var.d;
        File file = ea1Var.a;
        if (b == 1) {
            imageReceiver.c0(tz5.g("vthumb://0:" + file.getAbsolutePath()), pl4.o(max, max, "_"), this.s, null, null, 0);
            d1bVar.m(cn.j0(ea1Var.c, false, false), true);
        } else {
            imageReceiver.c0(tz5.g("thumb://0:" + file.getAbsolutePath()), pl4.o(max, max, "_"), this.s, null, null, 0);
            d1bVar.m(cn.j0(ea1Var.c, false, false), false);
        }
        d1bVar.j(this.w.h.j.contains(ea1Var), z);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new ov2(viewGroup.getContext(), (z6c) null);
        }
        sa1 sa1Var = new sa1(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        sa1Var.setStyle(1);
        return new en9(sa1Var);
    }
}
