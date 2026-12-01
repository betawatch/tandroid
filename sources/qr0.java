// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class qr0 extends cb9 {
    public final Context c;
    public rab e;
    public qr0 f;
    public as2 h;
    public boolean r;
    public final /* synthetic */ rr0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public qr0(rr0 rr0Var, Context context) {
        this.s = rr0Var;
        this.c = context;
        M();
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cb9
    public final String F(int i) {
        z77 z77Var;
        TL_stories.StoryItem storyItem;
        rab rabVar = this.e;
        if (rabVar == null || i < 0 || i >= rabVar.i.size() || (z77Var = (z77) this.e.i.get(i)) == null || (storyItem = z77Var.l) == null) {
            return null;
        }
        return ue6.e0(storyItem.date, true);
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
        qr0 qr0Var = this.f;
        rr0 rr0Var = this.s;
        int i = this == qr0Var ? rr0Var.e : rr0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop();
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
        bla blaVar = this.s.a0;
        return this.e != null && (X1 = fg7.s1(blaVar.b).X1(Long.valueOf(blaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            rr0 rr0Var = this.s;
            if ((!rr0Var.J || (rr0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    rr0Var.d = max;
                    rr0Var.I = max == 1;
                } else if (rr0Var.I || (max = rr0Var.d) == 1) {
                    rr0Var.I = false;
                    max = Math.max(2, wja.q1);
                    rr0Var.d = max;
                }
                rr0Var.h.x1(max);
                rr0Var.J = true;
            }
        }
    }

    @Override // cc9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // cc9
    public final int d(int i) {
        return 19;
    }

    @Override // cc9
    public final int e() {
        return b();
    }

    @Override // cc9
    public void f() {
        rab rabVar = this.e;
        boolean A = zo8.A(rabVar);
        rr0 rr0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = fg7.s1(this.e.c).O1().E(rr0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    dbb dbbVar = (dbb) E.get(i);
                    ddb ddbVar = dbbVar.c;
                    if (ddbVar != null && !ddbVar.g && TextUtils.equals(ddbVar.K0, rabVar.E)) {
                        arrayList.add(dbbVar);
                    }
                }
            }
        }
        super.f();
        qr0 qr0Var = this.f;
        if (qr0Var != null) {
            qr0Var.f();
        }
        if (this != rr0Var.x) {
            M();
            rr0Var.c();
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        if (this.e != null) {
            View view = zc9Var.a;
            if (view instanceof joa) {
                joa joaVar = (joa) view;
                joaVar.e0 = true;
                rr0 rr0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        joaVar.g0 = false;
                        joaVar.k(this == this.f ? rr0Var.e : rr0Var.d, null, false);
                        joaVar.e0 = true;
                        return;
                    }
                    z77 z77Var = (z77) this.e.i.get(size);
                    joaVar.g0 = z77Var != null && this.e.m(z77Var.e1());
                    joaVar.setReorder(true);
                    joaVar.k(this == this.f ? rr0Var.e : rr0Var.d, z77Var, false);
                    bla blaVar = rr0Var.a0;
                    if (!blaVar.H.F1 || z77Var == null) {
                        joaVar.i(false, false);
                        return;
                    } else {
                        joaVar.i(blaVar.c(z77Var), true);
                        return;
                    }
                }
                dbb dbbVar = (dbb) arrayList.get(i);
                joaVar.g0 = false;
                z77 z77Var2 = dbbVar.L;
                if (z77Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = dbbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = dbbVar.f;
                    pr0 pr0Var = new pr0(this.e.c, tL_storyItem);
                    dbbVar.L = pr0Var;
                    pr0Var.m = dbbVar;
                    z77Var2 = pr0Var;
                }
                joaVar.k(this == this.f ? rr0Var.e : rr0Var.d, z77Var2, false);
                joaVar.e0 = true;
                joaVar.setReorder(false);
                joaVar.i(false, false);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        bla blaVar = this.s.a0;
        if (this.h == null) {
            this.h = new as2(viewGroup.getContext(), blaVar.c);
        }
        joa joaVar = new joa(this.c, this.h, blaVar.b);
        joaVar.x0 = true;
        joaVar.setGradientView(null);
        joaVar.e0 = true;
        return new eb9(joaVar);
    }

    @Override // cb9
    public final void I() {
    }
}
