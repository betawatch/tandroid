// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s81 extends j81 {
    public je4 n;
    public final ArrayList r;
    public go2 s;
    public final /* synthetic */ x81 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s81(x81 x81Var) {
        super(x81Var, 1);
        this.w = x81Var;
        this.r = new ArrayList();
    }

    @Override // j81, i81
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
            arrayList.add(new lq6(0, ((q81) arrayList2.get(i)).d.a.getPath(), 0, ((q81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (this.s == null) {
            go2 go2Var = new go2(new ColorDrawable(brb.w0(null, brb.X9, false)), brb.R4);
            this.s = go2Var;
            go2Var.x = true;
        }
        dma dmaVar = (dma) xa9Var.a;
        c81 c81Var = ((q81) this.e.get(i)).d;
        Object tag = dmaVar.getTag();
        ImageReceiver imageReceiver = dmaVar.c;
        boolean z = c81Var == tag;
        dmaVar.setTag(c81Var);
        int max = (int) Math.max(100.0f, hm.b1().x / hm.p);
        byte b = c81Var.d;
        File file = c81Var.a;
        if (b == 1) {
            imageReceiver.d0(ep5.g("vthumb://0:" + file.getAbsolutePath()), te4.m(max, max, "_"), this.s, null, null, 0);
            dmaVar.m(hm.i0(c81Var.c, false, false), true);
        } else {
            imageReceiver.d0(ep5.g("thumb://0:" + file.getAbsolutePath()), te4.m(max, max, "_"), this.s, null, null, 0);
            dmaVar.m(hm.i0(c81Var.c, false, false), false);
        }
        dmaVar.i(this.w.h.j.contains(c81Var), z);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new je4(viewGroup.getContext(), null);
        }
        r81 r81Var = new r81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        r81Var.setStyle(1);
        return new e99(r81Var);
    }
}
