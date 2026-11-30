// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s71 extends k71 {
    public ce4 n;
    public final ArrayList r;
    public in2 s;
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
            arrayList.add(new rp6(0, ((q71) arrayList2.get(i)).d.a.getPath(), 0, ((q71) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        if (this.s == null) {
            in2 in2Var = new in2(new ColorDrawable(pqb.w0(null, pqb.X9, false)), pqb.R4);
            this.s = in2Var;
            in2Var.x = true;
        }
        vla vlaVar = (vla) na9Var.a;
        d71 d71Var = ((q71) this.e.get(i)).d;
        Object tag = vlaVar.getTag();
        ImageReceiver imageReceiver = vlaVar.c;
        boolean z = d71Var == tag;
        vlaVar.setTag(d71Var);
        int max = (int) Math.max(100.0f, gl.c1().x / gl.p);
        byte b = d71Var.d;
        File file = d71Var.a;
        if (b == 1) {
            imageReceiver.d0(io5.g("vthumb://0:" + file.getAbsolutePath()), me4.m(max, max, "_"), this.s, null, null, 0);
            vlaVar.m(gl.j0(d71Var.c, false, false), true);
        } else {
            imageReceiver.d0(io5.g("thumb://0:" + file.getAbsolutePath()), me4.m(max, max, "_"), this.s, null, null, 0);
            vlaVar.m(gl.j0(d71Var.c, false, false), false);
        }
        vlaVar.i(this.w.h.j.contains(d71Var), z);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new ce4(viewGroup.getContext(), null);
        }
        r71 r71Var = new r71(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        r71Var.setStyle(1);
        return new v89(r71Var);
    }
}
