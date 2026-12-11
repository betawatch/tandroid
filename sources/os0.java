// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class os0 extends ge9 {
    public final Context c;
    public zdb e;
    public os0 f;
    public ws2 h;
    public boolean r;
    public final /* synthetic */ ps0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public os0(ps0 ps0Var, Context context) {
        this.s = ps0Var;
        this.c = context;
        M();
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // ge9
    public final String F(int i) {
        ca7 ca7Var;
        TL_stories.StoryItem storyItem;
        zdb zdbVar = this.e;
        if (zdbVar == null || i < 0 || i >= zdbVar.i.size() || (ca7Var = (ca7) this.e.i.get(i)) == null || (storyItem = ca7Var.l) == null) {
            return null;
        }
        return jh6.e0(storyItem.date, true);
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        int i = this == os0Var ? ps0Var.e : ps0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    public final boolean L(int i) {
        TLRPC.User X1;
        zna znaVar = this.s.a0;
        return this.e != null && (X1 = li7.s1(znaVar.b).X1(Long.valueOf(znaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            ps0 ps0Var = this.s;
            if ((!ps0Var.J || (ps0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    ps0Var.d = max;
                    ps0Var.I = max == 1;
                } else if (ps0Var.I || (max = ps0Var.d) == 1) {
                    ps0Var.I = false;
                    max = Math.max(2, uma.p1);
                    ps0Var.d = max;
                }
                ps0Var.h.x1(max);
                ps0Var.J = true;
            }
        }
    }

    @Override // df9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // df9
    public final int d(int i) {
        return 19;
    }

    @Override // df9
    public final int e() {
        return b();
    }

    @Override // df9
    public void f() {
        zdb zdbVar = this.e;
        boolean A = zr8.A(zdbVar);
        ps0 ps0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = li7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    leb lebVar = (leb) E.get(i);
                    kgb kgbVar = lebVar.c;
                    if (kgbVar != null && !kgbVar.g && TextUtils.equals(kgbVar.K0, zdbVar.E)) {
                        arrayList.add(lebVar);
                    }
                }
            }
        }
        super.f();
        os0 os0Var = this.f;
        if (os0Var != null) {
            os0Var.f();
        }
        if (this != ps0Var.x) {
            M();
            ps0Var.c();
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (this.e != null) {
            View view = zf9Var.a;
            if (view instanceof hra) {
                hra hraVar = (hra) view;
                hraVar.e0 = true;
                ps0 ps0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        hraVar.g0 = false;
                        hraVar.k(this == this.f ? ps0Var.e : ps0Var.d, null, false);
                        hraVar.e0 = true;
                        return;
                    }
                    ca7 ca7Var = (ca7) this.e.i.get(size);
                    hraVar.g0 = ca7Var != null && this.e.m(ca7Var.f1());
                    hraVar.setReorder(true);
                    hraVar.k(this == this.f ? ps0Var.e : ps0Var.d, ca7Var, false);
                    zna znaVar = ps0Var.a0;
                    if (!znaVar.H.F1 || ca7Var == null) {
                        hraVar.i(false, false);
                        return;
                    } else {
                        hraVar.i(znaVar.c(ca7Var), true);
                        return;
                    }
                }
                leb lebVar = (leb) arrayList.get(i);
                hraVar.g0 = false;
                ca7 ca7Var2 = lebVar.L;
                if (ca7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = lebVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = lebVar.f;
                    ns0 ns0Var = new ns0(this.e.c, tL_storyItem);
                    lebVar.L = ns0Var;
                    ns0Var.m = lebVar;
                    ca7Var2 = ns0Var;
                }
                hraVar.k(this == this.f ? ps0Var.e : ps0Var.d, ca7Var2, false);
                hraVar.e0 = true;
                hraVar.setReorder(false);
                hraVar.i(false, false);
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        zna znaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ws2(viewGroup.getContext(), znaVar.c);
        }
        hra hraVar = new hra(this.c, this.h, znaVar.b);
        hraVar.x0 = true;
        hraVar.setGradientView(null);
        hraVar.e0 = true;
        return new ie9(hraVar);
    }

    @Override // ge9
    public final void I() {
    }
}
