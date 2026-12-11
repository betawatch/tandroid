// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class bra extends yqa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ era G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public feb s;
    public final int w;
    public final zqa x;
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
    public bra(era eraVar, Context context, int i, boolean z) {
        super(eraVar, context);
        int i2;
        TLRPC.User X1;
        this.G = eraVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = eraVar.y1;
        long j = eraVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        feb febVar = null;
        if (!TextUtils.isEmpty(eraVar.getStoriesHashtag())) {
            feb febVar2 = eraVar.Z1;
            if (febVar2 == null) {
                febVar2 = new aeb(currentAccount, TextUtils.isEmpty(eraVar.getStoriesHashtagUsername()) ? null : eraVar.getStoriesHashtagUsername(), eraVar.getStoriesHashtag());
                eraVar.Z1 = febVar2;
            }
            febVar = febVar2;
            this.s = febVar;
        } else if (eraVar.getStoriesArea() != null) {
            feb febVar3 = eraVar.Z1;
            if (febVar3 == null) {
                febVar3 = new aeb(currentAccount, eraVar.getStoriesArea());
                eraVar.Z1 = febVar3;
            }
            febVar = febVar3;
            this.s = febVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = li7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                febVar = eVar.getMessagesController().O1().z(0, i, eraVar.m1, true);
                this.s = febVar;
            } else {
                meb O1 = eVar.getMessagesController().O1();
                long j2 = eraVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    febVar = O1.z(i2, -1, j2, true);
                    this.s = febVar;
                }
                i2 = i3;
                febVar = O1.z(i2, -1, j2, true);
                this.s = febVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (febVar != null) {
            this.w = febVar.o();
            this.x = new zqa(this, eVar.getMessagesController().O1(), eraVar.m1, this.s.c);
        }
        N();
    }

    @Override // yqa, xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // yqa, ge9
    public final String F(int i) {
        ca7 ca7Var;
        TL_stories.StoryItem storyItem;
        feb febVar = this.s;
        if (febVar == null || i < 0 || i >= febVar.i.size() || (ca7Var = (ca7) this.s.i.get(i)) == null || (storyItem = ca7Var.l) == null) {
            return null;
        }
        return jh6.e0(storyItem.date, true);
    }

    @Override // yqa, ge9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        feb febVar;
        if (this.h || (febVar = this.s) == null) {
            return false;
        }
        if (febVar instanceof zdb) {
            era eraVar = this.G;
            TLRPC.User X1 = li7.s1(eraVar.y1.getCurrentAccount()).X1(Long.valueOf(eraVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= febVar.i.size()) {
            return false;
        }
        ca7 ca7Var = (ca7) this.s.i.get(i);
        feb febVar2 = this.s;
        if (febVar2.f > 0) {
            return true;
        }
        return febVar2.m(ca7Var.f1());
    }

    public final void N() {
        ypa ypaVar;
        ypa ypaVar2;
        ypa ypaVar3;
        ypa ypaVar4;
        feb febVar = this.s;
        if (febVar == null || this.h) {
            return;
        }
        era eraVar = this.G;
        boolean z = eraVar.o1;
        ypa[] ypaVarArr = eraVar.n0;
        int[] iArr = eraVar.p1;
        if ((!z || (eraVar.n1 && febVar.g() > 1)) && this.s.g() > 0 && !eraVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (ypaVarArr != null && (ypaVar3 = ypaVarArr[0]) != null && (ypaVar4 = ypaVarArr[1]) != null && ypaVar3.h != null && ypaVar4.h != null) {
                    eraVar.E1(false);
                }
                eraVar.n1 = iArr[1] == 1;
            } else if (eraVar.n1) {
                eraVar.n1 = false;
                iArr[1] = Math.max(2, uma.p1);
                if (ypaVarArr != null && (ypaVar = ypaVarArr[0]) != null && (ypaVar2 = ypaVarArr[1]) != null && ypaVar.h != null && ypaVar2.h != null) {
                    eraVar.E1(false);
                }
            }
            eraVar.o1 = true;
        }
    }

    public final int O() {
        era eraVar = this.G;
        jpa jpaVar = eraVar.K;
        int[] iArr = eraVar.p1;
        return this == jpaVar ? iArr[0] : eraVar.C1(this) != -1 ? iArr[1] : eraVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((ca7) this.s.i.get(i)).f1()));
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

    @Override // yqa, df9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // yqa, df9
    public final int d(int i) {
        return 19;
    }

    @Override // yqa, df9
    public final int e() {
        return b();
    }

    @Override // df9
    public void f() {
        if (this.s != null) {
            era eraVar = this.G;
            if (eraVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = li7.s1(this.s.c).O1().E(eraVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // yqa, df9
    public final void t(zf9 zf9Var, int i) {
        if (this.s == null || zf9Var.f != 19) {
            return;
        }
        View view = zf9Var.a;
        if (view instanceof hra) {
            hra hraVar = (hra) view;
            hraVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    hraVar.g0 = false;
                    hraVar.k(O(), null, false);
                    hraVar.e0 = true;
                    return;
                }
                ca7 ca7Var = (ca7) this.s.i.get(size);
                hraVar.g0 = ca7Var != null && this.s.m(ca7Var.f1());
                era eraVar = this.G;
                hraVar.setReorder(eraVar.o0() || hraVar.g0);
                hraVar.h = eraVar.u0();
                hraVar.k(O(), ca7Var, false);
                if (!eraVar.F1 || ca7Var == null) {
                    hraVar.i(false, false);
                } else {
                    hraVar.i(eraVar.c1[(ca7.B0(ca7Var.k) > eraVar.m1 ? 1 : (ca7.B0(ca7Var.k) == eraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ca7Var.f1()) >= 0, true);
                }
                hraVar.l(this.y, false);
                return;
            }
            leb lebVar = (leb) arrayList.get(i);
            hraVar.g0 = false;
            ca7 ca7Var2 = lebVar.L;
            if (ca7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = lebVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = lebVar.f;
                ara araVar = new ara(this.s.c, tL_storyItem);
                lebVar.L = araVar;
                araVar.m = lebVar;
                ca7Var2 = araVar;
            }
            hraVar.k(O(), ca7Var2, false);
            hraVar.e0 = true;
            hraVar.setReorder(false);
            hraVar.i(false, false);
        }
    }

    @Override // yqa, df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        zf9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof hra) {
            ((hra) view).e0 = true;
        }
        return x;
    }

    @Override // yqa
    public final int L(int i) {
        return i;
    }

    public bra(era eraVar, Context context, boolean z) {
        this(eraVar, context, 0, z);
    }
}
