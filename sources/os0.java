// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class os0 extends of9 {
    public final Context c;
    public rfb e;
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

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // of9
    public final String F(int i) {
        db7 db7Var;
        TL_stories.StoryItem storyItem;
        rfb rfbVar = this.e;
        if (rfbVar == null || i < 0 || i >= rfbVar.i.size() || (db7Var = (db7) this.e.i.get(i)) == null || (storyItem = db7Var.l) == null) {
            return null;
        }
        return ki6.e0(storyItem.date, true);
    }

    @Override // of9
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        int i = this == os0Var ? ps0Var.e : ps0Var.d;
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop();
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
        npa npaVar = this.s.a0;
        return this.e != null && (X1 = oj7.s1(npaVar.b).X1(Long.valueOf(npaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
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
                    max = Math.max(2, joa.q1);
                    ps0Var.d = max;
                }
                ps0Var.h.x1(max);
                ps0Var.J = true;
            }
        }
    }

    @Override // lg9
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // lg9
    public final int d(int i) {
        return 19;
    }

    @Override // lg9
    public final int e() {
        return b();
    }

    @Override // lg9
    public void f() {
        rfb rfbVar = this.e;
        boolean B = ft8.B(rfbVar);
        ps0 ps0Var = this.s;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = oj7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    dgb dgbVar = (dgb) E.get(i);
                    iib iibVar = dgbVar.c;
                    if (iibVar != null && !iibVar.g && TextUtils.equals(iibVar.K0, rfbVar.E)) {
                        arrayList.add(dgbVar);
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

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        if (this.e != null) {
            View view = hh9Var.a;
            if (view instanceof wsa) {
                wsa wsaVar = (wsa) view;
                wsaVar.e0 = true;
                ps0 ps0Var = this.s;
                ArrayList arrayList = this.d;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        wsaVar.g0 = false;
                        wsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, null, false);
                        wsaVar.e0 = true;
                        return;
                    }
                    db7 db7Var = (db7) this.e.i.get(size);
                    wsaVar.g0 = db7Var != null && this.e.m(db7Var.f1());
                    wsaVar.setReorder(true);
                    wsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, db7Var, false);
                    npa npaVar = ps0Var.a0;
                    if (!npaVar.H.F1 || db7Var == null) {
                        wsaVar.i(false, false);
                        return;
                    } else {
                        wsaVar.i(npaVar.c(db7Var), true);
                        return;
                    }
                }
                dgb dgbVar = (dgb) arrayList.get(i);
                wsaVar.g0 = false;
                db7 db7Var2 = dgbVar.L;
                if (db7Var2 == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = dgbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = dgbVar.f;
                    ns0 ns0Var = new ns0(this.e.c, tL_storyItem);
                    dgbVar.L = ns0Var;
                    ns0Var.m = dgbVar;
                    db7Var2 = ns0Var;
                }
                wsaVar.k(this == this.f ? ps0Var.e : ps0Var.d, db7Var2, false);
                wsaVar.e0 = true;
                wsaVar.setReorder(false);
                wsaVar.i(false, false);
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        npa npaVar = this.s.a0;
        if (this.h == null) {
            this.h = new it2(viewGroup.getContext(), npaVar.c);
        }
        wsa wsaVar = new wsa(this.c, this.h, npaVar.b);
        wsaVar.x0 = true;
        wsaVar.setGradientView(null);
        wsaVar.e0 = true;
        return new qf9(wsaVar);
    }

    @Override // of9
    public final void I() {
    }
}
