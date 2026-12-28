// default package

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k91 extends c91 {
    public ts2 n;
    public final ArrayList r;
    public vo2 s;
    public final /* synthetic */ p91 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k91(p91 p91Var) {
        super(p91Var, 1);
        this.w = p91Var;
        this.r = new ArrayList();
    }

    @Override // c91, b91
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
            arrayList.add(new uu6(0, ((i91) arrayList2.get(i)).d.a.getPath(), 0, ((i91) arrayList2.get(i)).d.d == 1, 0, 0));
            i++;
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (this.s == null) {
            vo2 vo2Var = new vo2(new ColorDrawable(aje.v0(null, aje.R9, false)), aje.L4);
            this.s = vo2Var;
            vo2Var.x = true;
        }
        xqa xqaVar = (xqa) kg9Var.a;
        v81 v81Var = ((i91) this.e.get(i)).d;
        Object tag = xqaVar.getTag();
        ImageReceiver imageReceiver = xqaVar.c;
        boolean z = v81Var == tag;
        xqaVar.setTag(v81Var);
        int max = (int) Math.max(100.0f, nm.f1().x / nm.p);
        byte b = v81Var.d;
        File file = v81Var.a;
        if (b == 1) {
            imageReceiver.b0(yt5.g("vthumb://0:" + file.getAbsolutePath()), rh4.o(max, max, "_"), this.s, null, null, 0);
            xqaVar.m(nm.j0(v81Var.c, false, false), true);
        } else {
            imageReceiver.b0(yt5.g("thumb://0:" + file.getAbsolutePath()), rh4.o(max, max, "_"), this.s, null, null, 0);
            xqaVar.m(nm.j0(v81Var.c, false, false), false);
        }
        xqaVar.j(this.w.h.j.contains(v81Var), z);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new ts2(viewGroup.getContext(), (wie) null);
        }
        j91 j91Var = new j91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        j91Var.setStyle(1);
        return new ue9(j91Var);
    }
}
