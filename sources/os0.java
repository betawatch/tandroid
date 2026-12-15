// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class os0 extends lf9 {
    public final Context c;
    public ofb e;
    public os0 f;
    public it2 h;
    public boolean r;
    public final /* synthetic */ ps0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public os0(ps0 ps0Var, Context context) {
        this.s = ps0Var;
        this.c = context;
        M();
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // lf9
    public final String F(int i) {
        ab7 ab7Var;
        TL_stories.StoryItem storyItem;
        ofb ofbVar = this.e;
        if (ofbVar == null || i < 0 || i >= ofbVar.i.size() || (ab7Var = (ab7) this.e.i.get(i)) == null || (storyItem = ab7Var.l) == null) {
            return null;
        }
        return hi6.e0(storyItem.date, true);
    }

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int measuredHeight = dg9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        int i = this == os0Var ? ps0Var.e : ps0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop();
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
        kpa kpaVar = this.s.a0;
        return this.e != null && (X1 = lj7.s1(kpaVar.b).X1(Long.valueOf(kpaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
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
                    max = Math.max(2, goa.q1);
                    ps0Var.d = max;
                }
                ps0Var.h.x1(max);
                ps0Var.J = true;
            }
        }
    }

    @Override // ig9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // ig9
    public final int d(int i) {
        return 19;
    }

    @Override // ig9
    public final int e() {
        return b();
    }

    @Override // ig9
    public void f() {
        ofb ofbVar = this.e;
        boolean B = ct8.B(ofbVar);
        ps0 ps0Var = this.s;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = lj7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    agb agbVar = (agb) E.get(i);
                    dib dibVar = agbVar.c;
                    if (dibVar != null && !dibVar.g && TextUtils.equals(dibVar.K0, ofbVar.E)) {
                        arrayList.add(agbVar);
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

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (this.e != null) {
            View view = eh9Var.a;
            if (view instanceof tsa) {
                tsa tsaVar = (tsa) view;
                tsaVar.e0 = true;
                ps0 ps0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        tsaVar.g0 = false;
                        tsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, null, false);
                        tsaVar.e0 = true;
                        return;
                    }
                    ab7 ab7Var = (ab7) this.e.i.get(size);
                    tsaVar.g0 = ab7Var != null && this.e.m(ab7Var.f1());
                    tsaVar.setReorder(true);
                    tsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, ab7Var, false);
                    kpa kpaVar = ps0Var.a0;
                    if (!kpaVar.H.F1 || ab7Var == null) {
                        tsaVar.i(false, false);
                        return;
                    } else {
                        tsaVar.i(kpaVar.c(ab7Var), true);
                        return;
                    }
                }
                agb agbVar = (agb) arrayList.get(i);
                tsaVar.g0 = false;
                ab7 ab7Var2 = agbVar.L;
                if (ab7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = agbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = agbVar.f;
                    ns0 ns0Var = new ns0(this.e.c, tL_storyItem);
                    agbVar.L = ns0Var;
                    ns0Var.m = agbVar;
                    ab7Var2 = ns0Var;
                }
                tsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, ab7Var2, false);
                tsaVar.e0 = true;
                tsaVar.setReorder(false);
                tsaVar.i(false, false);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        kpa kpaVar = this.s.a0;
        if (this.h == null) {
            this.h = new it2(viewGroup.getContext(), kpaVar.c);
        }
        tsa tsaVar = new tsa(this.c, this.h, kpaVar.b);
        tsaVar.x0 = true;
        tsaVar.setGradientView(null);
        tsaVar.e0 = true;
        return new nf9(tsaVar);
    }

    @Override // lf9
    public final void I() {
    }
}
