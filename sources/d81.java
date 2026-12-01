// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d81 extends v71 {
    public as2 n;
    public final ArrayList r;
    public co2 s;
    public final /* synthetic */ i81 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d81(i81 i81Var) {
        super(i81Var, 1);
        this.w = i81Var;
        this.r = new ArrayList();
    }

    @Override // v71, u71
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
            arrayList.add(new sr6(0, ((b81) arrayList2.get(i)).d.a.getPath(), 0, ((b81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        if (this.s == null) {
            co2 co2Var = new co2(new ColorDrawable(ctb.w0(null, ctb.X9, false)), ctb.R4);
            this.s = co2Var;
            co2Var.x = true;
        }
        ioa ioaVar = (ioa) yc9Var.a;
        o71 o71Var = ((b81) this.e.get(i)).d;
        Object tag = ioaVar.getTag();
        ImageReceiver imageReceiver = ioaVar.c;
        boolean z = o71Var == tag;
        ioaVar.setTag(o71Var);
        int max = (int) Math.max(100.0f, gl.c1().x / gl.p);
        byte b = o71Var.d;
        File file = o71Var.a;
        if (b == 1) {
            imageReceiver.d0(jq5.g("vthumb://0:" + file.getAbsolutePath()), of4.n(max, max, "_"), this.s, null, null, 0);
            ioaVar.m(gl.j0(o71Var.c, false, false), true);
        } else {
            imageReceiver.d0(jq5.g("thumb://0:" + file.getAbsolutePath()), of4.n(max, max, "_"), this.s, null, null, 0);
            ioaVar.m(gl.j0(o71Var.c, false, false), false);
        }
        ioaVar.i(this.w.h.j.contains(o71Var), z);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new as2(viewGroup.getContext(), null);
        }
        c81 c81Var = new c81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        c81Var.setStyle(1);
        return new db9(c81Var);
    }
}
