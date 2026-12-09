// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ns0 extends pe9 {
    public final Context c;
    public eeb e;
    public ns0 f;
    public xs2 h;
    public boolean r;
    public final /* synthetic */ os0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public ns0(os0 os0Var, Context context) {
        this.s = os0Var;
        this.c = context;
        M();
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // pe9
    public final String F(int i) {
        pa7 pa7Var;
        TL_stories.StoryItem storyItem;
        eeb eebVar = this.e;
        if (eebVar == null || i < 0 || i >= eebVar.i.size() || (pa7Var = (pa7) this.e.i.get(i)) == null || (storyItem = pa7Var.l) == null) {
            return null;
        }
        return kh6.e0(storyItem.date, true);
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
        ns0 ns0Var = this.f;
        os0 os0Var = this.s;
        int i = this == ns0Var ? os0Var.e : os0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop();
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
        foa foaVar = this.s.a0;
        return this.e != null && (X1 = xi7.s1(foaVar.b).X1(Long.valueOf(foaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            os0 os0Var = this.s;
            if ((!os0Var.J || (os0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    os0Var.d = max;
                    os0Var.I = max == 1;
                } else if (os0Var.I || (max = os0Var.d) == 1) {
                    os0Var.I = false;
                    max = Math.max(2, bna.p1);
                    os0Var.d = max;
                }
                os0Var.h.x1(max);
                os0Var.J = true;
            }
        }
    }

    @Override // mf9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // mf9
    public final int d(int i) {
        return 19;
    }

    @Override // mf9
    public final int e() {
        return b();
    }

    @Override // mf9
    public void f() {
        eeb eebVar = this.e;
        boolean A = js8.A(eebVar);
        os0 os0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = xi7.s1(this.e.c).O1().E(os0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    qeb qebVar = (qeb) E.get(i);
                    pgb pgbVar = qebVar.c;
                    if (pgbVar != null && !pgbVar.g && TextUtils.equals(pgbVar.K0, eebVar.E)) {
                        arrayList.add(qebVar);
                    }
                }
            }
        }
        super.f();
        ns0 ns0Var = this.f;
        if (ns0Var != null) {
            ns0Var.f();
        }
        if (this != os0Var.x) {
            M();
            os0Var.c();
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        if (this.e != null) {
            View view = ig9Var.a;
            if (view instanceof ora) {
                ora oraVar = (ora) view;
                oraVar.e0 = true;
                os0 os0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        oraVar.g0 = false;
                        oraVar.k(this == this.f ? os0Var.e : os0Var.d, null, false);
                        oraVar.e0 = true;
                        return;
                    }
                    pa7 pa7Var = (pa7) this.e.i.get(size);
                    oraVar.g0 = pa7Var != null && this.e.m(pa7Var.f1());
                    oraVar.setReorder(true);
                    oraVar.k(this == this.f ? os0Var.e : os0Var.d, pa7Var, false);
                    foa foaVar = os0Var.a0;
                    if (!foaVar.H.F1 || pa7Var == null) {
                        oraVar.i(false, false);
                        return;
                    } else {
                        oraVar.i(foaVar.c(pa7Var), true);
                        return;
                    }
                }
                qeb qebVar = (qeb) arrayList.get(i);
                oraVar.g0 = false;
                pa7 pa7Var2 = qebVar.L;
                if (pa7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = qebVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = qebVar.f;
                    ms0 ms0Var = new ms0(this.e.c, tL_storyItem);
                    qebVar.L = ms0Var;
                    ms0Var.m = qebVar;
                    pa7Var2 = ms0Var;
                }
                oraVar.k(this == this.f ? os0Var.e : os0Var.d, pa7Var2, false);
                oraVar.e0 = true;
                oraVar.setReorder(false);
                oraVar.i(false, false);
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        foa foaVar = this.s.a0;
        if (this.h == null) {
            this.h = new xs2(viewGroup.getContext(), foaVar.c);
        }
        ora oraVar = new ora(this.c, this.h, foaVar.b);
        oraVar.x0 = true;
        oraVar.setGradientView(null);
        oraVar.e0 = true;
        return new re9(oraVar);
    }

    @Override // pe9
    public final void I() {
    }
}
