// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b91 extends s81 {
    public ws2 n;
    public final ArrayList r;
    public zo2 s;
    public final /* synthetic */ g91 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(g91 g91Var) {
        super(g91Var, 1);
        this.w = g91Var;
        this.r = new ArrayList();
    }

    @Override // s81, r81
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
            arrayList.add(new vt6(0, ((z81) arrayList2.get(i)).d.a.getPath(), 0, ((z81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (this.s == null) {
            zo2 zo2Var = new zo2(new ColorDrawable(jwb.x0(null, jwb.X9, false)), jwb.R4);
            this.s = zo2Var;
            zo2Var.x = true;
        }
        hra hraVar = (hra) zf9Var.a;
        l81 l81Var = ((z81) this.e.get(i)).d;
        Object tag = hraVar.getTag();
        ImageReceiver imageReceiver = hraVar.c;
        boolean z = l81Var == tag;
        hraVar.setTag(l81Var);
        int max = (int) Math.max(100.0f, am.e1().x / am.p);
        byte b = l81Var.d;
        File file = l81Var.a;
        if (b == 1) {
            imageReceiver.d0(vs5.g("vthumb://0:" + file.getAbsolutePath()), ah4.m(max, max, "_"), this.s, null, null, 0);
            hraVar.m(am.j0(l81Var.c, false, false), true);
        } else {
            imageReceiver.d0(vs5.g("thumb://0:" + file.getAbsolutePath()), ah4.m(max, max, "_"), this.s, null, null, 0);
            hraVar.m(am.j0(l81Var.c, false, false), false);
        }
        hraVar.i(this.w.h.j.contains(l81Var), z);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new ws2(viewGroup.getContext(), null);
        }
        a91 a91Var = new a91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        a91Var.setStyle(1);
        return new ie9(a91Var);
    }
}
