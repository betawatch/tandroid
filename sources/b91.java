// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b91 extends s81 {
    public xs2 n;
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
            arrayList.add(new hu6(0, ((z81) arrayList2.get(i)).d.a.getPath(), 0, ((z81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        if (this.s == null) {
            zo2 zo2Var = new zo2(new ColorDrawable(nwb.x0(null, nwb.X9, false)), nwb.R4);
            this.s = zo2Var;
            zo2Var.x = true;
        }
        ora oraVar = (ora) ig9Var.a;
        l81 l81Var = ((z81) this.e.get(i)).d;
        Object tag = oraVar.getTag();
        ImageReceiver imageReceiver = oraVar.c;
        boolean z = l81Var == tag;
        oraVar.setTag(l81Var);
        int max = (int) Math.max(100.0f, bm.e1().x / bm.p);
        byte b = l81Var.d;
        File file = l81Var.a;
        if (b == 1) {
            imageReceiver.d0(ws5.g("vthumb://0:" + file.getAbsolutePath()), bh4.m(max, max, "_"), this.s, null, null, 0);
            oraVar.m(bm.j0(l81Var.c, false, false), true);
        } else {
            imageReceiver.d0(ws5.g("thumb://0:" + file.getAbsolutePath()), bh4.m(max, max, "_"), this.s, null, null, 0);
            oraVar.m(bm.j0(l81Var.c, false, false), false);
        }
        oraVar.i(this.w.h.j.contains(l81Var), z);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new xs2(viewGroup.getContext(), null);
        }
        a91 a91Var = new a91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        a91Var.setStyle(1);
        return new re9(a91Var);
    }
}
