// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class cu0 extends co9 {
    public final Context c;
    public gpb e;
    public qv2 f;
    public boolean n;
    public final /* synthetic */ du0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public cu0(du0 du0Var, Context context) {
        this.r = du0Var;
        this.c = context;
        M();
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // co9
    public final String F(int i) {
        fi7 fi7Var;
        TL_stories.StoryItem storyItem;
        gpb gpbVar = this.e;
        if (gpbVar == null || i < 0 || i >= gpbVar.i.size() || (fi7Var = (fi7) this.e.i.get(i)) == null || (storyItem = fi7Var.l) == null) {
            return null;
        }
        return xo6.e0(storyItem.date, true);
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        int measuredHeight = uo9Var.getChildAt(0).getMeasuredHeight();
        du0 du0Var = this.r;
        int i = measuredHeight + du0Var.f.b;
        int i2 = du0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop();
        if (i == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / i)) * i2;
            iArr[1] = ((int) f2) % i;
        }
    }

    public final boolean L(int i) {
        TLRPC.User a2;
        cza czaVar = this.r.J;
        return this.e != null && (a2 = pq7.v1(czaVar.b).a2(Long.valueOf(czaVar.d))) != null && a2.bot && a2.bot_has_main_app && a2.bot_can_edit;
    }

    public final void M() {
        if (this.e != null) {
            du0 du0Var = this.r;
            if ((!du0Var.H || (du0Var.y && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    int max = Math.max(1, b());
                    du0Var.b = max;
                    du0Var.y = max == 1;
                } else if (du0Var.y || du0Var.b == 1) {
                    du0Var.y = false;
                    du0Var.b = Utilities.j(yxa.q1, 6, 2);
                }
                gi5 gi5Var = du0Var.h;
                if (gi5Var != null) {
                    gi5Var.c();
                }
                du0Var.d.x1(du0Var.b);
                du0Var.H = true;
            }
        }
    }

    @Override // zo9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // zo9
    public final int d(int i) {
        return 19;
    }

    @Override // zo9
    public final int e() {
        return b();
    }

    @Override // zo9
    public void f() {
        gpb gpbVar = this.e;
        boolean B = j19.B(gpbVar);
        du0 du0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = pq7.v1(this.e.c).R1().E(du0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    tpb tpbVar = (tpb) E.get(i);
                    bsb bsbVar = tpbVar.c;
                    if (bsbVar != null && !bsbVar.g && TextUtils.equals(bsbVar.K0, gpbVar.E)) {
                        arrayList.add(tpbVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = du0.K;
        du0Var.c();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        if (this.e != null) {
            View view = vp9Var.a;
            if (view instanceof d2b) {
                d2b d2bVar = (d2b) view;
                d2bVar.h0 = true;
                ArrayList arrayList = this.d;
                du0 du0Var = this.r;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        d2bVar.j0 = false;
                        d2bVar.k(du0Var.b, null, false);
                        d2bVar.h0 = true;
                        return;
                    }
                    fi7 fi7Var = (fi7) this.e.i.get(size);
                    d2bVar.j0 = fi7Var != null && this.e.m(fi7Var.i1());
                    d2bVar.setReorder(true);
                    d2bVar.k(du0Var.b, fi7Var, false);
                    cza czaVar = du0Var.J;
                    if (!czaVar.L.r1 || fi7Var == null) {
                        d2bVar.j(false, false);
                        return;
                    } else {
                        d2bVar.j(czaVar.c(fi7Var), true);
                        return;
                    }
                }
                tpb tpbVar = (tpb) arrayList.get(i);
                d2bVar.j0 = false;
                fi7 fi7Var2 = tpbVar.O;
                if (fi7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = tpbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = tpbVar.f;
                    bu0 bu0Var = new bu0(this.e.c, tL_storyItem);
                    tpbVar.O = bu0Var;
                    bu0Var.m = tpbVar;
                    fi7Var2 = bu0Var;
                }
                d2bVar.k(du0Var.b, fi7Var2, false);
                d2bVar.h0 = true;
                d2bVar.setReorder(false);
                d2bVar.j(false, false);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        cza czaVar = this.r.J;
        if (this.f == null) {
            this.f = new qv2(viewGroup.getContext(), czaVar.c);
        }
        d2b d2bVar = new d2b(this.c, this.f, czaVar.b);
        d2bVar.setSpaced(true);
        d2bVar.A0 = true;
        d2bVar.setGradientView(null);
        d2bVar.h0 = true;
        return new eo9(d2bVar);
    }

    @Override // co9
    public final void I() {
    }
}
