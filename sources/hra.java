// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class hra extends era {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ kra G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public keb s;
    public final int w;
    public final fra x;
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
    public hra(kra kraVar, Context context, int i, boolean z) {
        super(kraVar, context);
        int i2;
        TLRPC.User X1;
        this.G = kraVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = kraVar.y1;
        long j = kraVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        keb kebVar = null;
        if (!TextUtils.isEmpty(kraVar.getStoriesHashtag())) {
            keb kebVar2 = kraVar.Z1;
            if (kebVar2 == null) {
                kebVar2 = new feb(currentAccount, TextUtils.isEmpty(kraVar.getStoriesHashtagUsername()) ? null : kraVar.getStoriesHashtagUsername(), kraVar.getStoriesHashtag());
                kraVar.Z1 = kebVar2;
            }
            kebVar = kebVar2;
            this.s = kebVar;
        } else if (kraVar.getStoriesArea() != null) {
            keb kebVar3 = kraVar.Z1;
            if (kebVar3 == null) {
                kebVar3 = new feb(currentAccount, kraVar.getStoriesArea());
                kraVar.Z1 = kebVar3;
            }
            kebVar = kebVar3;
            this.s = kebVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = xi7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                kebVar = eVar.getMessagesController().O1().z(0, i, kraVar.m1, true);
                this.s = kebVar;
            } else {
                reb O1 = eVar.getMessagesController().O1();
                long j2 = kraVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    kebVar = O1.z(i2, -1, j2, true);
                    this.s = kebVar;
                }
                i2 = i3;
                kebVar = O1.z(i2, -1, j2, true);
                this.s = kebVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (kebVar != null) {
            this.w = kebVar.o();
            this.x = new fra(this, eVar.getMessagesController().O1(), kraVar.m1, this.s.c);
        }
        M();
    }

    @Override // era, gf9
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override // era, pe9
    public final String F(int i) {
        pa7 pa7Var;
        TL_stories.StoryItem storyItem;
        keb kebVar = this.s;
        if (kebVar == null || i < 0 || i >= kebVar.i.size() || (pa7Var = (pa7) this.s.i.get(i)) == null || (storyItem = pa7Var.l) == null) {
            return null;
        }
        return kh6.e0(storyItem.date, true);
    }

    @Override // era, pe9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean L(int i) {
        keb kebVar;
        if (this.h || (kebVar = this.s) == null) {
            return false;
        }
        if (kebVar instanceof eeb) {
            kra kraVar = this.G;
            TLRPC.User X1 = xi7.s1(kraVar.y1.getCurrentAccount()).X1(Long.valueOf(kraVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= kebVar.i.size()) {
            return false;
        }
        pa7 pa7Var = (pa7) this.s.i.get(i);
        keb kebVar2 = this.s;
        if (kebVar2.f > 0) {
            return true;
        }
        return kebVar2.m(pa7Var.f1());
    }

    public final void M() {
        eqa eqaVar;
        eqa eqaVar2;
        eqa eqaVar3;
        eqa eqaVar4;
        keb kebVar = this.s;
        if (kebVar == null || this.h) {
            return;
        }
        kra kraVar = this.G;
        boolean z = kraVar.o1;
        eqa[] eqaVarArr = kraVar.n0;
        int[] iArr = kraVar.p1;
        if ((!z || (kraVar.n1 && kebVar.g() > 1)) && this.s.g() > 0 && !kraVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (eqaVarArr != null && (eqaVar3 = eqaVarArr[0]) != null && (eqaVar4 = eqaVarArr[1]) != null && eqaVar3.h != null && eqaVar4.h != null) {
                    kraVar.E1(false);
                }
                kraVar.n1 = iArr[1] == 1;
            } else if (kraVar.n1) {
                kraVar.n1 = false;
                iArr[1] = Math.max(2, bna.p1);
                if (eqaVarArr != null && (eqaVar = eqaVarArr[0]) != null && (eqaVar2 = eqaVarArr[1]) != null && eqaVar.h != null && eqaVar2.h != null) {
                    kraVar.E1(false);
                }
            }
            kraVar.o1 = true;
        }
    }

    public final int N() {
        kra kraVar = this.G;
        qpa qpaVar = kraVar.K;
        int[] iArr = kraVar.p1;
        return this == qpaVar ? iArr[0] : kraVar.C1(this) != -1 ? iArr[1] : kraVar.t1;
    }

    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((pa7) this.s.i.get(i)).f1()));
            }
        }
        return arrayList;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int N = N();
        this.s.p(Math.min(100, Math.max(1, N / 2) * N * N), false);
    }

    @Override // era, mf9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // era, mf9
    public final int d(int i) {
        return 19;
    }

    @Override // era, mf9
    public final int e() {
        return b();
    }

    @Override // mf9
    public void f() {
        if (this.s != null) {
            kra kraVar = this.G;
            if (kraVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = xi7.s1(this.s.c).O1().E(kraVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        M();
    }

    @Override // era, mf9
    public final void t(ig9 ig9Var, int i) {
        if (this.s == null || ig9Var.f != 19) {
            return;
        }
        View view = ig9Var.a;
        if (view instanceof ora) {
            ora oraVar = (ora) view;
            oraVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    oraVar.g0 = false;
                    oraVar.k(N(), null, false);
                    oraVar.e0 = true;
                    return;
                }
                pa7 pa7Var = (pa7) this.s.i.get(size);
                oraVar.g0 = pa7Var != null && this.s.m(pa7Var.f1());
                kra kraVar = this.G;
                oraVar.setReorder(kraVar.o0() || oraVar.g0);
                oraVar.h = kraVar.u0();
                oraVar.k(N(), pa7Var, false);
                if (!kraVar.F1 || pa7Var == null) {
                    oraVar.i(false, false);
                } else {
                    oraVar.i(kraVar.c1[(pa7.B0(pa7Var.k) > kraVar.m1 ? 1 : (pa7.B0(pa7Var.k) == kraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(pa7Var.f1()) >= 0, true);
                }
                oraVar.l(this.y, false);
                return;
            }
            qeb qebVar = (qeb) arrayList.get(i);
            oraVar.g0 = false;
            pa7 pa7Var2 = qebVar.L;
            if (pa7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = qebVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = qebVar.f;
                gra graVar = new gra(this.s.c, tL_storyItem);
                qebVar.L = graVar;
                graVar.m = qebVar;
                pa7Var2 = graVar;
            }
            oraVar.k(N(), pa7Var2, false);
            oraVar.e0 = true;
            oraVar.setReorder(false);
            oraVar.i(false, false);
        }
    }

    @Override // era, mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        ig9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof ora) {
            ((ora) view).e0 = true;
        }
        return x;
    }

    public hra(kra kraVar, Context context, boolean z) {
        this(kraVar, context, 0, z);
    }
}
