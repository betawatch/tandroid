// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class os0 extends mf9 {
    public final Context c;
    public pfb e;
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

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // mf9
    public final String F(int i) {
        bb7 bb7Var;
        TL_stories.StoryItem storyItem;
        pfb pfbVar = this.e;
        if (pfbVar == null || i < 0 || i >= pfbVar.i.size() || (bb7Var = (bb7) this.e.i.get(i)) == null || (storyItem = bb7Var.l) == null) {
            return null;
        }
        return ii6.e0(storyItem.date, true);
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int measuredHeight = eg9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        int i = this == os0Var ? ps0Var.e : ps0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop();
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
        lpa lpaVar = this.s.a0;
        return this.e != null && (X1 = mj7.s1(lpaVar.b).X1(Long.valueOf(lpaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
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
                    max = Math.max(2, hoa.q1);
                    ps0Var.d = max;
                }
                ps0Var.h.x1(max);
                ps0Var.J = true;
            }
        }
    }

    @Override // jg9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // jg9
    public final int d(int i) {
        return 19;
    }

    @Override // jg9
    public final int e() {
        return b();
    }

    @Override // jg9
    public void f() {
        pfb pfbVar = this.e;
        boolean B = dt8.B(pfbVar);
        ps0 ps0Var = this.s;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = mj7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    bgb bgbVar = (bgb) E.get(i);
                    gib gibVar = bgbVar.c;
                    if (gibVar != null && !gibVar.g && TextUtils.equals(gibVar.K0, pfbVar.E)) {
                        arrayList.add(bgbVar);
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

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        if (this.e != null) {
            View view = fh9Var.a;
            if (view instanceof usa) {
                usa usaVar = (usa) view;
                usaVar.e0 = true;
                ps0 ps0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        usaVar.g0 = false;
                        usaVar.k(this == this.f ? ps0Var.e : ps0Var.d, null, false);
                        usaVar.e0 = true;
                        return;
                    }
                    bb7 bb7Var = (bb7) this.e.i.get(size);
                    usaVar.g0 = bb7Var != null && this.e.m(bb7Var.f1());
                    usaVar.setReorder(true);
                    usaVar.k(this == this.f ? ps0Var.e : ps0Var.d, bb7Var, false);
                    lpa lpaVar = ps0Var.a0;
                    if (!lpaVar.H.F1 || bb7Var == null) {
                        usaVar.i(false, false);
                        return;
                    } else {
                        usaVar.i(lpaVar.c(bb7Var), true);
                        return;
                    }
                }
                bgb bgbVar = (bgb) arrayList.get(i);
                usaVar.g0 = false;
                bb7 bb7Var2 = bgbVar.L;
                if (bb7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = bgbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = bgbVar.f;
                    ns0 ns0Var = new ns0(this.e.c, tL_storyItem);
                    bgbVar.L = ns0Var;
                    ns0Var.m = bgbVar;
                    bb7Var2 = ns0Var;
                }
                usaVar.k(this == this.f ? ps0Var.e : ps0Var.d, bb7Var2, false);
                usaVar.e0 = true;
                usaVar.setReorder(false);
                usaVar.i(false, false);
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        lpa lpaVar = this.s.a0;
        if (this.h == null) {
            this.h = new it2(viewGroup.getContext(), lpaVar.c);
        }
        usa usaVar = new usa(this.c, this.h, lpaVar.b);
        usaVar.x0 = true;
        usaVar.setGradientView(null);
        usaVar.e0 = true;
        return new of9(usaVar);
    }

    @Override // mf9
    public final void I() {
    }
}
