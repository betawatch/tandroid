// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class lqa extends iqa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ oqa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public odb s;
    public final int w;
    public final jqa x;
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
    public lqa(oqa oqaVar, Context context, int i, boolean z) {
        super(oqaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = oqaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = oqaVar.y1;
        long j = oqaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        odb odbVar = null;
        if (!TextUtils.isEmpty(oqaVar.getStoriesHashtag())) {
            odb odbVar2 = oqaVar.Z1;
            if (odbVar2 == null) {
                odbVar2 = new jdb(currentAccount, TextUtils.isEmpty(oqaVar.getStoriesHashtagUsername()) ? null : oqaVar.getStoriesHashtagUsername(), oqaVar.getStoriesHashtag());
                oqaVar.Z1 = odbVar2;
            }
            odbVar = odbVar2;
            this.s = odbVar;
        } else if (oqaVar.getStoriesArea() != null) {
            odb odbVar3 = oqaVar.Z1;
            if (odbVar3 == null) {
                odbVar3 = new jdb(currentAccount, oqaVar.getStoriesArea());
                oqaVar.Z1 = odbVar3;
            }
            odbVar = odbVar3;
            this.s = odbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = qh7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                odbVar = eVar.getMessagesController().O1().z(0, i, oqaVar.m1, true);
                this.s = odbVar;
            } else {
                vdb O1 = eVar.getMessagesController().O1();
                long j2 = oqaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    odbVar = O1.z(i2, -1, j2, true);
                    this.s = odbVar;
                }
                i2 = i3;
                odbVar = O1.z(i2, -1, j2, true);
                this.s = odbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (odbVar != null) {
            this.w = odbVar.o();
            this.x = new jqa(this, eVar.getMessagesController().O1(), oqaVar.m1, this.s.c);
        }
        N();
    }

    @Override // iqa, be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // iqa, kd9
    public final String F(int i) {
        k97 k97Var;
        TL_stories.StoryItem storyItem;
        odb odbVar = this.s;
        if (odbVar == null || i < 0 || i >= odbVar.i.size() || (k97Var = (k97) this.s.i.get(i)) == null || (storyItem = k97Var.l) == null) {
            return null;
        }
        return fg6.e0(storyItem.date, true);
    }

    @Override // iqa, kd9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        odb odbVar;
        if (this.h || (odbVar = this.s) == null) {
            return false;
        }
        if (odbVar instanceof idb) {
            oqa oqaVar = this.G;
            TLRPC.User X1 = qh7.s1(oqaVar.y1.getCurrentAccount()).X1(Long.valueOf(oqaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= odbVar.i.size()) {
            return false;
        }
        k97 k97Var = (k97) this.s.i.get(i);
        odb odbVar2 = this.s;
        if (odbVar2.f > 0) {
            return true;
        }
        return odbVar2.m(k97Var.f1());
    }

    public final void N() {
        jpa jpaVar;
        jpa jpaVar2;
        jpa jpaVar3;
        jpa jpaVar4;
        odb odbVar = this.s;
        if (odbVar == null || this.h) {
            return;
        }
        oqa oqaVar = this.G;
        boolean z = oqaVar.o1;
        jpa[] jpaVarArr = oqaVar.n0;
        int[] iArr = oqaVar.p1;
        if ((!z || (oqaVar.n1 && odbVar.g() > 1)) && this.s.g() > 0 && !oqaVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (jpaVarArr != null && (jpaVar3 = jpaVarArr[0]) != null && (jpaVar4 = jpaVarArr[1]) != null && jpaVar3.h != null && jpaVar4.h != null) {
                    oqaVar.E1(false);
                }
                oqaVar.n1 = iArr[1] == 1;
            } else if (oqaVar.n1) {
                oqaVar.n1 = false;
                iArr[1] = Math.max(2, fma.p1);
                if (jpaVarArr != null && (jpaVar = jpaVarArr[0]) != null && (jpaVar2 = jpaVarArr[1]) != null && jpaVar.h != null && jpaVar2.h != null) {
                    oqaVar.E1(false);
                }
            }
            oqaVar.o1 = true;
        }
    }

    public final int O() {
        oqa oqaVar = this.G;
        voa voaVar = oqaVar.K;
        int[] iArr = oqaVar.p1;
        return this == voaVar ? iArr[0] : oqaVar.C1(this) != -1 ? iArr[1] : oqaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((k97) this.s.i.get(i)).f1()));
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

    @Override // iqa, ie9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // iqa, ie9
    public final int d(int i) {
        return 19;
    }

    @Override // iqa, ie9
    public final int e() {
        return b();
    }

    @Override // ie9
    public void f() {
        if (this.s != null) {
            oqa oqaVar = this.G;
            if (oqaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = qh7.s1(this.s.c).O1().E(oqaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // iqa, ie9
    public final void t(ef9 ef9Var, int i) {
        if (this.s == null || ef9Var.f != 19) {
            return;
        }
        View view = ef9Var.a;
        if (view instanceof sqa) {
            sqa sqaVar = (sqa) view;
            sqaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    sqaVar.g0 = false;
                    sqaVar.k(O(), null, false);
                    sqaVar.e0 = true;
                    return;
                }
                k97 k97Var = (k97) this.s.i.get(size);
                sqaVar.g0 = k97Var != null && this.s.m(k97Var.f1());
                oqa oqaVar = this.G;
                sqaVar.setReorder(oqaVar.o0() || sqaVar.g0);
                sqaVar.h = oqaVar.u0();
                sqaVar.k(O(), k97Var, false);
                if (!oqaVar.F1 || k97Var == null) {
                    sqaVar.i(false, false);
                } else {
                    sqaVar.i(oqaVar.c1[(k97.B0(k97Var.k) > oqaVar.m1 ? 1 : (k97.B0(k97Var.k) == oqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(k97Var.f1()) >= 0, true);
                }
                sqaVar.l(this.y, false);
                return;
            }
            udb udbVar = (udb) arrayList.get(i);
            sqaVar.g0 = false;
            k97 k97Var2 = udbVar.L;
            if (k97Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = udbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = udbVar.f;
                kqa kqaVar = new kqa(this.s.c, tL_storyItem);
                udbVar.L = kqaVar;
                kqaVar.m = udbVar;
                k97Var2 = kqaVar;
            }
            sqaVar.k(O(), k97Var2, false);
            sqaVar.e0 = true;
            sqaVar.setReorder(false);
            sqaVar.i(false, false);
        }
    }

    @Override // iqa, ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ef9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof sqa) {
            ((sqa) view).e0 = true;
        }
        return x;
    }

    @Override // iqa
    public final int L(int i) {
        return i;
    }

    public lqa(oqa oqaVar, Context context, boolean z) {
        this(oqaVar, context, 0, z);
    }
}
