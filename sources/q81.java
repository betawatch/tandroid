// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q81 extends i81 {
    public os2 n;
    public final ArrayList r;
    public qo2 s;
    public final /* synthetic */ v81 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q81(v81 v81Var) {
        super(v81Var, 1);
        this.w = v81Var;
        this.r = new ArrayList();
    }

    @Override // i81, h81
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
            arrayList.add(new ms6(0, ((o81) arrayList2.get(i)).d.a.getPath(), 0, ((o81) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (this.s == null) {
            qo2 qo2Var = new qo2(new ColorDrawable(wtb.w0(null, wtb.X9, false)), wtb.R4);
            this.s = qo2Var;
            qo2Var.x = true;
        }
        yoa yoaVar = (yoa) pd9Var.a;
        b81 b81Var = ((o81) this.e.get(i)).d;
        Object tag = yoaVar.getTag();
        ImageReceiver imageReceiver = yoaVar.c;
        boolean z = b81Var == tag;
        yoaVar.setTag(b81Var);
        int max = (int) Math.max(100.0f, pl.d1().x / pl.p);
        byte b = b81Var.d;
        File file = b81Var.a;
        if (b == 1) {
            imageReceiver.d0(er5.g("vthumb://0:" + file.getAbsolutePath()), en4.m(max, max, "_"), this.s, null, null, 0);
            yoaVar.m(pl.j0(b81Var.c, false, false), true);
        } else {
            imageReceiver.d0(er5.g("thumb://0:" + file.getAbsolutePath()), en4.m(max, max, "_"), this.s, null, null, 0);
            yoaVar.m(pl.j0(b81Var.c, false, false), false);
        }
        yoaVar.i(this.w.h.j.contains(b81Var), z);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new os2(viewGroup.getContext(), null);
        }
        p81 p81Var = new p81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        p81Var.setStyle(1);
        return new wb9(p81Var);
    }
}
