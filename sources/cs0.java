// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class cs0 extends tb9 {
    public final Context c;
    public jbb e;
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

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // tb9
    public final String F(int i) {
        s87 s87Var;
        TL_stories.StoryItem storyItem;
        jbb jbbVar = this.e;
        if (jbbVar == null || i < 0 || i >= jbbVar.i.size() || (s87Var = (s87) this.e.i.get(i)) == null || (storyItem = s87Var.l) == null) {
            return null;
        }
        return of6.e0(storyItem.date, true);
    }

    @Override // tb9
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        int measuredHeight = lc9Var.getChildAt(0).getMeasuredHeight();
        cs0 cs0Var = this.f;
        ds0 ds0Var = this.s;
        int i = this == cs0Var ? ds0Var.e : ds0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop();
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
        pla plaVar = this.s.a0;
        return this.e != null && (X1 = yg7.s1(plaVar.b).X1(Long.valueOf(plaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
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
                    max = Math.max(2, lka.p1);
                    ds0Var.d = max;
                }
                ds0Var.h.x1(max);
                ds0Var.J = true;
            }
        }
    }

    @Override // rc9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // rc9
    public final int d(int i) {
        return 19;
    }

    @Override // rc9
    public final int e() {
        return b();
    }

    @Override // rc9
    public void f() {
        jbb jbbVar = this.e;
        boolean A = np8.A(jbbVar);
        ds0 ds0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = yg7.s1(this.e.c).O1().E(ds0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    vbb vbbVar = (vbb) E.get(i);
                    vdb vdbVar = vbbVar.c;
                    if (vdbVar != null && !vdbVar.g && TextUtils.equals(vdbVar.K0, jbbVar.E)) {
                        arrayList.add(vbbVar);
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

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        if (this.e != null) {
            View view = od9Var.a;
            if (view instanceof xoa) {
                xoa xoaVar = (xoa) view;
                xoaVar.e0 = true;
                ds0 ds0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        xoaVar.g0 = false;
                        xoaVar.k(this == this.f ? ds0Var.e : ds0Var.d, null, false);
                        xoaVar.e0 = true;
                        return;
                    }
                    s87 s87Var = (s87) this.e.i.get(size);
                    xoaVar.g0 = s87Var != null && this.e.m(s87Var.e1());
                    xoaVar.setReorder(true);
                    xoaVar.k(this == this.f ? ds0Var.e : ds0Var.d, s87Var, false);
                    pla plaVar = ds0Var.a0;
                    if (!plaVar.H.F1 || s87Var == null) {
                        xoaVar.i(false, false);
                        return;
                    } else {
                        xoaVar.i(plaVar.c(s87Var), true);
                        return;
                    }
                }
                vbb vbbVar = (vbb) arrayList.get(i);
                xoaVar.g0 = false;
                s87 s87Var2 = vbbVar.L;
                if (s87Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = vbbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = vbbVar.f;
                    bs0 bs0Var = new bs0(this.e.c, tL_storyItem);
                    vbbVar.L = bs0Var;
                    bs0Var.m = vbbVar;
                    s87Var2 = bs0Var;
                }
                xoaVar.k(this == this.f ? ds0Var.e : ds0Var.d, s87Var2, false);
                xoaVar.e0 = true;
                xoaVar.setReorder(false);
                xoaVar.i(false, false);
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        pla plaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ns2(viewGroup.getContext(), plaVar.c);
        }
        xoa xoaVar = new xoa(this.c, this.h, plaVar.b);
        xoaVar.x0 = true;
        xoaVar.setGradientView(null);
        xoaVar.e0 = true;
        return new vb9(xoaVar);
    }

    @Override // tb9
    public final void I() {
    }
}
