// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class at0 extends se9 {
    public final Context c;
    public qdb e;
    public ts2 f;
    public boolean n;
    public final /* synthetic */ bt0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public at0(bt0 bt0Var, Context context) {
        this.r = bt0Var;
        this.c = context;
        M();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // se9
    public final String F(int i) {
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        qdb qdbVar = this.e;
        if (qdbVar == null || i < 0 || i >= qdbVar.i.size() || (xa7Var = (xa7) this.e.i.get(i)) == null || (storyItem = xa7Var.l) == null) {
            return null;
        }
        return ki6.e0(storyItem.date, true);
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        int measuredHeight = kf9Var.getChildAt(0).getMeasuredHeight();
        bt0 bt0Var = this.r;
        int i = measuredHeight + bt0Var.f.b;
        int i2 = bt0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop();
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
        qzc b2;
        koa koaVar = this.r.J;
        return this.e != null && (b2 = gj7.w1(koaVar.b).b2(Long.valueOf(koaVar.d))) != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
    }

    public final void M() {
        if (this.e != null) {
            bt0 bt0Var = this.r;
            if ((!bt0Var.H || (bt0Var.y && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    int max = Math.max(1, b());
                    bt0Var.b = max;
                    bt0Var.y = max == 1;
                } else if (bt0Var.y || bt0Var.b == 1) {
                    bt0Var.y = false;
                    bt0Var.b = Utilities.j(fna.q1, 6, 2);
                }
                td5 td5Var = bt0Var.h;
                if (td5Var != null) {
                    td5Var.c();
                }
                bt0Var.d.x1(bt0Var.b);
                bt0Var.H = true;
            }
        }
    }

    @Override // of9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // of9
    public final int d(int i) {
        return 19;
    }

    @Override // of9
    public final int e() {
        return b();
    }

    @Override // of9
    public void f() {
        qdb qdbVar = this.e;
        boolean B = vs8.B(qdbVar);
        bt0 bt0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = gj7.w1(this.e.c).S1().E(bt0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    ceb cebVar = (ceb) E.get(i);
                    kgb kgbVar = cebVar.c;
                    if (kgbVar != null && !kgbVar.g && TextUtils.equals(kgbVar.K0, qdbVar.E)) {
                        arrayList.add(cebVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = bt0.K;
        bt0Var.c();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (this.e != null) {
            View view = kg9Var.a;
            if (view instanceof xqa) {
                xqa xqaVar = (xqa) view;
                xqaVar.h0 = true;
                ArrayList arrayList = this.d;
                bt0 bt0Var = this.r;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        xqaVar.j0 = false;
                        xqaVar.k(bt0Var.b, null, false);
                        xqaVar.h0 = true;
                        return;
                    }
                    xa7 xa7Var = (xa7) this.e.i.get(size);
                    xqaVar.j0 = xa7Var != null && this.e.m(xa7Var.j1());
                    xqaVar.setReorder(true);
                    xqaVar.k(bt0Var.b, xa7Var, false);
                    koa koaVar = bt0Var.J;
                    if (!koaVar.L.r1 || xa7Var == null) {
                        xqaVar.j(false, false);
                        return;
                    } else {
                        xqaVar.j(koaVar.c(xa7Var), true);
                        return;
                    }
                }
                ceb cebVar = (ceb) arrayList.get(i);
                xqaVar.j0 = false;
                xa7 xa7Var2 = cebVar.O;
                if (xa7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = cebVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = cebVar.f;
                    zs0 zs0Var = new zs0(this.e.c, tL_storyItem);
                    cebVar.O = zs0Var;
                    zs0Var.m = cebVar;
                    xa7Var2 = zs0Var;
                }
                xqaVar.k(bt0Var.b, xa7Var2, false);
                xqaVar.h0 = true;
                xqaVar.setReorder(false);
                xqaVar.j(false, false);
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        koa koaVar = this.r.J;
        if (this.f == null) {
            this.f = new ts2(viewGroup.getContext(), koaVar.c);
        }
        xqa xqaVar = new xqa(this.c, this.f, koaVar.b);
        xqaVar.setSpaced(true);
        xqaVar.A0 = true;
        xqaVar.setGradientView(null);
        xqaVar.h0 = true;
        return new ue9(xqaVar);
    }

    @Override // se9
    public final void I() {
    }
}
