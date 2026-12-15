// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class os0 extends if9 {
    public final Context c;
    public lfb e;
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

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // if9
    public final String F(int i) {
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        lfb lfbVar = this.e;
        if (lfbVar == null || i < 0 || i >= lfbVar.i.size() || (xa7Var = (xa7) this.e.i.get(i)) == null || (storyItem = xa7Var.l) == null) {
            return null;
        }
        return fi6.e0(storyItem.date, true);
    }

    @Override // if9
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        int measuredHeight = ag9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        int i = this == os0Var ? ps0Var.e : ps0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop();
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
        hpa hpaVar = this.s.a0;
        return this.e != null && (X1 = ij7.s1(hpaVar.b).X1(Long.valueOf(hpaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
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
                    max = Math.max(2, doa.q1);
                    ps0Var.d = max;
                }
                ps0Var.h.x1(max);
                ps0Var.J = true;
            }
        }
    }

    @Override // fg9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // fg9
    public final int d(int i) {
        return 19;
    }

    @Override // fg9
    public final int e() {
        return b();
    }

    @Override // fg9
    public void f() {
        lfb lfbVar = this.e;
        boolean B = zs8.B(lfbVar);
        ps0 ps0Var = this.s;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ij7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    xfb xfbVar = (xfb) E.get(i);
                    whb whbVar = xfbVar.c;
                    if (whbVar != null && !whbVar.g && TextUtils.equals(whbVar.K0, lfbVar.E)) {
                        arrayList.add(xfbVar);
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

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        if (this.e != null) {
            View view = bh9Var.a;
            if (view instanceof qsa) {
                qsa qsaVar = (qsa) view;
                qsaVar.e0 = true;
                ps0 ps0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        qsaVar.g0 = false;
                        qsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, null, false);
                        qsaVar.e0 = true;
                        return;
                    }
                    xa7 xa7Var = (xa7) this.e.i.get(size);
                    qsaVar.g0 = xa7Var != null && this.e.m(xa7Var.f1());
                    qsaVar.setReorder(true);
                    qsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, xa7Var, false);
                    hpa hpaVar = ps0Var.a0;
                    if (!hpaVar.H.F1 || xa7Var == null) {
                        qsaVar.i(false, false);
                        return;
                    } else {
                        qsaVar.i(hpaVar.c(xa7Var), true);
                        return;
                    }
                }
                xfb xfbVar = (xfb) arrayList.get(i);
                qsaVar.g0 = false;
                xa7 xa7Var2 = xfbVar.L;
                if (xa7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = xfbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = xfbVar.f;
                    ns0 ns0Var = new ns0(this.e.c, tL_storyItem);
                    xfbVar.L = ns0Var;
                    ns0Var.m = xfbVar;
                    xa7Var2 = ns0Var;
                }
                qsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, xa7Var2, false);
                qsaVar.e0 = true;
                qsaVar.setReorder(false);
                qsaVar.i(false, false);
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        hpa hpaVar = this.s.a0;
        if (this.h == null) {
            this.h = new it2(viewGroup.getContext(), hpaVar.c);
        }
        qsa qsaVar = new qsa(this.c, this.h, hpaVar.b);
        qsaVar.x0 = true;
        qsaVar.setGradientView(null);
        qsaVar.e0 = true;
        return new kf9(qsaVar);
    }

    @Override // if9
    public final void I() {
    }
}
