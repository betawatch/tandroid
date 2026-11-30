// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class fr0 extends t89 {
    public final Context c;
    public f8b e;
    public fr0 f;
    public ce4 h;
    public boolean r;
    public final /* synthetic */ gr0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public fr0(gr0 gr0Var, Context context) {
        this.s = gr0Var;
        this.c = context;
        M();
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // t89
    public final String F(int i) {
        y57 y57Var;
        TL_stories.StoryItem storyItem;
        f8b f8bVar = this.e;
        if (f8bVar == null || i < 0 || i >= f8bVar.i.size() || (y57Var = (y57) this.e.i.get(i)) == null || (storyItem = y57Var.l) == null) {
            return null;
        }
        return sc6.e0(storyItem.date, true);
    }

    @Override // t89
    public final void G(l99 l99Var, float f, int[] iArr) {
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        fr0 fr0Var = this.f;
        gr0 gr0Var = this.s;
        int i = this == fr0Var ? gr0Var.e : gr0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = l99Var.getMeasuredHeight() - l99Var.getPaddingTop();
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
        oia oiaVar = this.s.a0;
        return this.e != null && (X1 = ce7.s1(oiaVar.b).X1(Long.valueOf(oiaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            gr0 gr0Var = this.s;
            if ((!gr0Var.J || (gr0Var.I && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    max = Math.max(1, b());
                    gr0Var.d = max;
                    gr0Var.I = max == 1;
                } else if (gr0Var.I || (max = gr0Var.d) == 1) {
                    gr0Var.I = false;
                    max = Math.max(2, kha.q1);
                    gr0Var.d = max;
                }
                gr0Var.h.x1(max);
                gr0Var.J = true;
            }
        }
    }

    @Override // r99
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // r99
    public final int d(int i) {
        return 19;
    }

    @Override // r99
    public final int e() {
        return b();
    }

    @Override // r99
    public void f() {
        f8b f8bVar = this.e;
        boolean A = km8.A(f8bVar);
        gr0 gr0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ce7.s1(this.e.c).O1().E(gr0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    r8b r8bVar = (r8b) E.get(i);
                    rab rabVar = r8bVar.c;
                    if (rabVar != null && !rabVar.g && TextUtils.equals(rabVar.K0, f8bVar.E)) {
                        arrayList.add(r8bVar);
                    }
                }
            }
        }
        super.f();
        fr0 fr0Var = this.f;
        if (fr0Var != null) {
            fr0Var.f();
        }
        if (this != gr0Var.x) {
            M();
            gr0Var.c();
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        if (this.e != null) {
            View view = na9Var.a;
            if (view instanceof vla) {
                vla vlaVar = (vla) view;
                vlaVar.e0 = true;
                gr0 gr0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        vlaVar.g0 = false;
                        vlaVar.k(this == this.f ? gr0Var.e : gr0Var.d, null, false);
                        vlaVar.e0 = true;
                        return;
                    }
                    y57 y57Var = (y57) this.e.i.get(size);
                    vlaVar.g0 = y57Var != null && this.e.m(y57Var.e1());
                    vlaVar.setReorder(true);
                    vlaVar.k(this == this.f ? gr0Var.e : gr0Var.d, y57Var, false);
                    oia oiaVar = gr0Var.a0;
                    if (!oiaVar.H.F1 || y57Var == null) {
                        vlaVar.i(false, false);
                        return;
                    } else {
                        vlaVar.i(oiaVar.c(y57Var), true);
                        return;
                    }
                }
                r8b r8bVar = (r8b) arrayList.get(i);
                vlaVar.g0 = false;
                y57 y57Var2 = r8bVar.L;
                if (y57Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = r8bVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = r8bVar.f;
                    er0 er0Var = new er0(this.e.c, tL_storyItem);
                    r8bVar.L = er0Var;
                    er0Var.m = r8bVar;
                    y57Var2 = er0Var;
                }
                vlaVar.k(this == this.f ? gr0Var.e : gr0Var.d, y57Var2, false);
                vlaVar.e0 = true;
                vlaVar.setReorder(false);
                vlaVar.i(false, false);
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        oia oiaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ce4(viewGroup.getContext(), oiaVar.c);
        }
        vla vlaVar = new vla(this.c, this.h, oiaVar.b);
        vlaVar.x0 = true;
        vlaVar.setGradientView(null);
        vlaVar.e0 = true;
        return new v89(vlaVar);
    }

    @Override // t89
    public final void I() {
    }
}
