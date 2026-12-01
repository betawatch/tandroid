// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class qr0 extends bb9 {
    public final Context c;
    public qab e;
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

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bb9
    public final String F(int i) {
        a87 a87Var;
        TL_stories.StoryItem storyItem;
        qab qabVar = this.e;
        if (qabVar == null || i < 0 || i >= qabVar.i.size() || (a87Var = (a87) this.e.i.get(i)) == null || (storyItem = a87Var.l) == null) {
            return null;
        }
        return ve6.e0(storyItem.date, true);
    }

    @Override // bb9
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        int measuredHeight = tb9Var.getChildAt(0).getMeasuredHeight();
        qr0 qr0Var = this.f;
        rr0 rr0Var = this.s;
        int i = this == qr0Var ? rr0Var.e : rr0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop();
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
        ala alaVar = this.s.a0;
        return this.e != null && (X1 = fg7.s1(alaVar.b).X1(Long.valueOf(alaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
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
                    max = Math.max(2, vja.q1);
                    rr0Var.d = max;
                }
                rr0Var.h.x1(max);
                rr0Var.J = true;
            }
        }
    }

    @Override // bc9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // bc9
    public final int d(int i) {
        return 19;
    }

    @Override // bc9
    public final int e() {
        return b();
    }

    @Override // bc9
    public void f() {
        qab qabVar = this.e;
        boolean A = yo8.A(qabVar);
        rr0 rr0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = fg7.s1(this.e.c).O1().E(rr0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    cbb cbbVar = (cbb) E.get(i);
                    cdb cdbVar = cbbVar.c;
                    if (cdbVar != null && !cdbVar.g && TextUtils.equals(cdbVar.K0, qabVar.E)) {
                        arrayList.add(cbbVar);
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

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        if (this.e != null) {
            View view = yc9Var.a;
            if (view instanceof ioa) {
                ioa ioaVar = (ioa) view;
                ioaVar.e0 = true;
                rr0 rr0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        ioaVar.g0 = false;
                        ioaVar.k(this == this.f ? rr0Var.e : rr0Var.d, null, false);
                        ioaVar.e0 = true;
                        return;
                    }
                    a87 a87Var = (a87) this.e.i.get(size);
                    ioaVar.g0 = a87Var != null && this.e.m(a87Var.e1());
                    ioaVar.setReorder(true);
                    ioaVar.k(this == this.f ? rr0Var.e : rr0Var.d, a87Var, false);
                    ala alaVar = rr0Var.a0;
                    if (!alaVar.H.F1 || a87Var == null) {
                        ioaVar.i(false, false);
                        return;
                    } else {
                        ioaVar.i(alaVar.c(a87Var), true);
                        return;
                    }
                }
                cbb cbbVar = (cbb) arrayList.get(i);
                ioaVar.g0 = false;
                a87 a87Var2 = cbbVar.L;
                if (a87Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = cbbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = cbbVar.f;
                    pr0 pr0Var = new pr0(this.e.c, tL_storyItem);
                    cbbVar.L = pr0Var;
                    pr0Var.m = cbbVar;
                    a87Var2 = pr0Var;
                }
                ioaVar.k(this == this.f ? rr0Var.e : rr0Var.d, a87Var2, false);
                ioaVar.e0 = true;
                ioaVar.setReorder(false);
                ioaVar.i(false, false);
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ala alaVar = this.s.a0;
        if (this.h == null) {
            this.h = new as2(viewGroup.getContext(), alaVar.c);
        }
        ioa ioaVar = new ioa(this.c, this.h, alaVar.b);
        ioaVar.x0 = true;
        ioaVar.setGradientView(null);
        ioaVar.e0 = true;
        return new db9(ioaVar);
    }

    @Override // bb9
    public final void I() {
    }
}
