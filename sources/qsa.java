// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class qsa extends nsa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ tsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public xfb s;
    public final int w;
    public final osa x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        r19.s = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qsa(tsa tsaVar, Context context, int i, boolean z) {
        super(tsaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = tsaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = tsaVar.y1;
        long j = tsaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        xfb xfbVar = null;
        if (!TextUtils.isEmpty(tsaVar.getStoriesHashtag())) {
            xfb xfbVar2 = tsaVar.Z1;
            if (xfbVar2 == null) {
                xfbVar2 = new sfb(currentAccount, TextUtils.isEmpty(tsaVar.getStoriesHashtagUsername()) ? null : tsaVar.getStoriesHashtagUsername(), tsaVar.getStoriesHashtag());
                tsaVar.Z1 = xfbVar2;
            }
            xfbVar = xfbVar2;
            this.s = xfbVar;
        } else if (tsaVar.getStoriesArea() != null) {
            xfb xfbVar3 = tsaVar.Z1;
            if (xfbVar3 == null) {
                xfbVar3 = new sfb(currentAccount, tsaVar.getStoriesArea());
                tsaVar.Z1 = xfbVar3;
            }
            xfbVar = xfbVar3;
            this.s = xfbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = oj7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                xfbVar = eVar.getMessagesController().O1().z(0, i, tsaVar.m1, true);
                this.s = xfbVar;
            } else {
                egb O1 = eVar.getMessagesController().O1();
                long j2 = tsaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    xfbVar = O1.z(i2, -1, j2, true);
                    this.s = xfbVar;
                }
                i2 = i3;
                xfbVar = O1.z(i2, -1, j2, true);
                this.s = xfbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (xfbVar != null) {
            this.w = xfbVar.o();
            this.x = new osa(this, eVar.getMessagesController().O1(), tsaVar.m1, this.s.c);
        }
        N();
    }

    @Override // nsa, fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // nsa, of9
    public final String F(int i) {
        db7 db7Var;
        TL_stories.StoryItem storyItem;
        xfb xfbVar = this.s;
        if (xfbVar == null || i < 0 || i >= xfbVar.i.size() || (db7Var = (db7) this.s.i.get(i)) == null || (storyItem = db7Var.l) == null) {
            return null;
        }
        return ki6.e0(storyItem.date, true);
    }

    @Override // nsa, of9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        xfb xfbVar;
        if (this.h || (xfbVar = this.s) == null) {
            return false;
        }
        if (xfbVar instanceof rfb) {
            tsa tsaVar = this.G;
            TLRPC.User X1 = oj7.s1(tsaVar.y1.getCurrentAccount()).X1(Long.valueOf(tsaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= xfbVar.i.size()) {
            return false;
        }
        db7 db7Var = (db7) this.s.i.get(i);
        xfb xfbVar2 = this.s;
        if (xfbVar2.f > 0) {
            return true;
        }
        return xfbVar2.m(db7Var.f1());
    }

    public final void N() {
        nra nraVar;
        nra nraVar2;
        nra nraVar3;
        nra nraVar4;
        xfb xfbVar = this.s;
        if (xfbVar == null || this.h) {
            return;
        }
        tsa tsaVar = this.G;
        boolean z = tsaVar.o1;
        nra[] nraVarArr = tsaVar.n0;
        int[] iArr = tsaVar.p1;
        if ((!z || (tsaVar.n1 && xfbVar.g() > 1)) && this.s.g() > 0 && !tsaVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (nraVarArr != null && (nraVar3 = nraVarArr[0]) != null && (nraVar4 = nraVarArr[1]) != null && nraVar3.h != null && nraVar4.h != null) {
                    tsaVar.E1(false);
                }
                tsaVar.n1 = iArr[1] == 1;
            } else if (tsaVar.n1) {
                tsaVar.n1 = false;
                iArr[1] = Math.max(2, joa.q1);
                if (nraVarArr != null && (nraVar = nraVarArr[0]) != null && (nraVar2 = nraVarArr[1]) != null && nraVar.h != null && nraVar2.h != null) {
                    tsaVar.E1(false);
                }
            }
            tsaVar.o1 = true;
        }
    }

    public final int O() {
        tsa tsaVar = this.G;
        yqa yqaVar = tsaVar.K;
        int[] iArr = tsaVar.p1;
        return this == yqaVar ? iArr[0] : tsaVar.C1(this) != -1 ? iArr[1] : tsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((db7) this.s.i.get(i)).f1()));
            }
        }
        return arrayList;
    }

    public final void Q() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // nsa, lg9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // nsa, lg9
    public final int d(int i) {
        return 19;
    }

    @Override // nsa, lg9
    public final int e() {
        return b();
    }

    @Override // lg9
    public void f() {
        if (this.s != null) {
            tsa tsaVar = this.G;
            if (tsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = oj7.s1(this.s.c).O1().E(tsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // nsa, lg9
    public final void t(hh9 hh9Var, int i) {
        if (this.s == null || hh9Var.f != 19) {
            return;
        }
        View view = hh9Var.a;
        if (view instanceof wsa) {
            wsa wsaVar = (wsa) view;
            wsaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    wsaVar.g0 = false;
                    wsaVar.k(O(), null, false);
                    wsaVar.e0 = true;
                    return;
                }
                db7 db7Var = (db7) this.s.i.get(size);
                wsaVar.g0 = db7Var != null && this.s.m(db7Var.f1());
                tsa tsaVar = this.G;
                wsaVar.setReorder(tsaVar.o0() || wsaVar.g0);
                wsaVar.h = tsaVar.u0();
                wsaVar.k(O(), db7Var, false);
                if (!tsaVar.F1 || db7Var == null) {
                    wsaVar.i(false, false);
                } else {
                    wsaVar.i(tsaVar.c1[(db7.B0(db7Var.k) > tsaVar.m1 ? 1 : (db7.B0(db7Var.k) == tsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(db7Var.f1()) >= 0, true);
                }
                wsaVar.l(this.y, false);
                return;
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
                psa psaVar = new psa(this.s.c, tL_storyItem);
                dgbVar.L = psaVar;
                psaVar.m = dgbVar;
                db7Var2 = psaVar;
            }
            wsaVar.k(O(), db7Var2, false);
            wsaVar.e0 = true;
            wsaVar.setReorder(false);
            wsaVar.i(false, false);
        }
    }

    @Override // nsa, lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        hh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof wsa) {
            ((wsa) view).e0 = true;
        }
        return x;
    }

    @Override // nsa
    public final int L(int i) {
        return i;
    }

    public qsa(tsa tsaVar, Context context, boolean z) {
        this(tsaVar, context, 0, z);
    }
}
