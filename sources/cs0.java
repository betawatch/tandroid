// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class cs0 extends ub9 {
    public final Context c;
    public kbb e;
    public cs0 f;
    public ns2 h;
    public boolean r;
    public final /* synthetic */ ds0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public cs0(ds0 ds0Var, Context context) {
        this.s = ds0Var;
        this.c = context;
        M();
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // ub9
    public final String F(int i) {
        t87 t87Var;
        TL_stories.StoryItem storyItem;
        kbb kbbVar = this.e;
        if (kbbVar == null || i < 0 || i >= kbbVar.i.size() || (t87Var = (t87) this.e.i.get(i)) == null || (storyItem = t87Var.l) == null) {
            return null;
        }
        return pf6.e0(storyItem.date, true);
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        cs0 cs0Var = this.f;
        ds0 ds0Var = this.s;
        int i = this == cs0Var ? ds0Var.e : ds0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop();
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
        qla qlaVar = this.s.a0;
        return this.e != null && (X1 = zg7.s1(qlaVar.b).X1(Long.valueOf(qlaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            ds0 ds0Var = this.s;
            if ((!ds0Var.J || (ds0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    ds0Var.d = max;
                    ds0Var.I = max == 1;
                } else if (ds0Var.I || (max = ds0Var.d) == 1) {
                    ds0Var.I = false;
                    max = Math.max(2, mka.p1);
                    ds0Var.d = max;
                }
                ds0Var.h.x1(max);
                ds0Var.J = true;
            }
        }
    }

    @Override // sc9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // sc9
    public final int d(int i) {
        return 19;
    }

    @Override // sc9
    public final int e() {
        return b();
    }

    @Override // sc9
    public void f() {
        kbb kbbVar = this.e;
        boolean A = op8.A(kbbVar);
        ds0 ds0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = zg7.s1(this.e.c).O1().E(ds0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    wbb wbbVar = (wbb) E.get(i);
                    wdb wdbVar = wbbVar.c;
                    if (wdbVar != null && !wdbVar.g && TextUtils.equals(wdbVar.K0, kbbVar.E)) {
                        arrayList.add(wbbVar);
                    }
                }
            }
        }
        super.f();
        cs0 cs0Var = this.f;
        if (cs0Var != null) {
            cs0Var.f();
        }
        if (this != ds0Var.x) {
            M();
            ds0Var.c();
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (this.e != null) {
            View view = pd9Var.a;
            if (view instanceof yoa) {
                yoa yoaVar = (yoa) view;
                yoaVar.e0 = true;
                ds0 ds0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        yoaVar.g0 = false;
                        yoaVar.k(this == this.f ? ds0Var.e : ds0Var.d, null, false);
                        yoaVar.e0 = true;
                        return;
                    }
                    t87 t87Var = (t87) this.e.i.get(size);
                    yoaVar.g0 = t87Var != null && this.e.m(t87Var.e1());
                    yoaVar.setReorder(true);
                    yoaVar.k(this == this.f ? ds0Var.e : ds0Var.d, t87Var, false);
                    qla qlaVar = ds0Var.a0;
                    if (!qlaVar.H.F1 || t87Var == null) {
                        yoaVar.i(false, false);
                        return;
                    } else {
                        yoaVar.i(qlaVar.c(t87Var), true);
                        return;
                    }
                }
                wbb wbbVar = (wbb) arrayList.get(i);
                yoaVar.g0 = false;
                t87 t87Var2 = wbbVar.L;
                if (t87Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = wbbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = wbbVar.f;
                    bs0 bs0Var = new bs0(this.e.c, tL_storyItem);
                    wbbVar.L = bs0Var;
                    bs0Var.m = wbbVar;
                    t87Var2 = bs0Var;
                }
                yoaVar.k(this == this.f ? ds0Var.e : ds0Var.d, t87Var2, false);
                yoaVar.e0 = true;
                yoaVar.setReorder(false);
                yoaVar.i(false, false);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        qla qlaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ns2(viewGroup.getContext(), qlaVar.c);
        }
        yoa yoaVar = new yoa(this.c, this.h, qlaVar.b);
        yoaVar.x0 = true;
        yoaVar.setGradientView(null);
        yoaVar.e0 = true;
        return new wb9(yoaVar);
    }

    @Override // ub9
    public final void I() {
    }
}
