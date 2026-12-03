// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class ds0 extends ub9 {
    public final Context c;
    public kbb e;
    public ds0 f;
    public os2 h;
    public boolean r;
    public final /* synthetic */ es0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public ds0(es0 es0Var, Context context) {
        this.s = es0Var;
        this.c = context;
        M();
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // ub9
    public final String F(int i) {
        u87 u87Var;
        TL_stories.StoryItem storyItem;
        kbb kbbVar = this.e;
        if (kbbVar == null || i < 0 || i >= kbbVar.i.size() || (u87Var = (u87) this.e.i.get(i)) == null || (storyItem = u87Var.l) == null) {
            return null;
        }
        return qf6.e0(storyItem.date, true);
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        ds0 ds0Var = this.f;
        es0 es0Var = this.s;
        int i = this == ds0Var ? es0Var.e : es0Var.d;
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
        rla rlaVar = this.s.a0;
        return this.e != null && (X1 = ah7.s1(rlaVar.b).X1(Long.valueOf(rlaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            es0 es0Var = this.s;
            if ((!es0Var.J || (es0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    es0Var.d = max;
                    es0Var.I = max == 1;
                } else if (es0Var.I || (max = es0Var.d) == 1) {
                    es0Var.I = false;
                    max = Math.max(2, mka.p1);
                    es0Var.d = max;
                }
                es0Var.h.x1(max);
                es0Var.J = true;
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
        es0 es0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ah7.s1(this.e.c).O1().E(es0Var.a0.d);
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
        ds0 ds0Var = this.f;
        if (ds0Var != null) {
            ds0Var.f();
        }
        if (this != es0Var.x) {
            M();
            es0Var.c();
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (this.e != null) {
            View view = pd9Var.a;
            if (view instanceof yoa) {
                yoa yoaVar = (yoa) view;
                yoaVar.e0 = true;
                es0 es0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        yoaVar.g0 = false;
                        yoaVar.k(this == this.f ? es0Var.e : es0Var.d, null, false);
                        yoaVar.e0 = true;
                        return;
                    }
                    u87 u87Var = (u87) this.e.i.get(size);
                    yoaVar.g0 = u87Var != null && this.e.m(u87Var.f1());
                    yoaVar.setReorder(true);
                    yoaVar.k(this == this.f ? es0Var.e : es0Var.d, u87Var, false);
                    rla rlaVar = es0Var.a0;
                    if (!rlaVar.H.F1 || u87Var == null) {
                        yoaVar.i(false, false);
                        return;
                    } else {
                        yoaVar.i(rlaVar.c(u87Var), true);
                        return;
                    }
                }
                wbb wbbVar = (wbb) arrayList.get(i);
                yoaVar.g0 = false;
                u87 u87Var2 = wbbVar.L;
                if (u87Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = wbbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = wbbVar.f;
                    cs0 cs0Var = new cs0(this.e.c, tL_storyItem);
                    wbbVar.L = cs0Var;
                    cs0Var.m = wbbVar;
                    u87Var2 = cs0Var;
                }
                yoaVar.k(this == this.f ? es0Var.e : es0Var.d, u87Var2, false);
                yoaVar.e0 = true;
                yoaVar.setReorder(false);
                yoaVar.i(false, false);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        rla rlaVar = this.s.a0;
        if (this.h == null) {
            this.h = new os2(viewGroup.getContext(), rlaVar.c);
        }
        yoa yoaVar = new yoa(this.c, this.h, rlaVar.b);
        yoaVar.x0 = true;
        yoaVar.setGradientView(null);
        yoaVar.e0 = true;
        return new wb9(yoaVar);
    }

    @Override // ub9
    public final void I() {
    }
}
