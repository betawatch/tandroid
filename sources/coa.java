// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class coa extends zna {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ foa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public xab s;
    public final int w;
    public final aoa x;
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
    public coa(foa foaVar, Context context, int i, boolean z) {
        super(foaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = foaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = foaVar.y1;
        long j = foaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        xab xabVar = null;
        if (!TextUtils.isEmpty(foaVar.getStoriesHashtag())) {
            xab xabVar2 = foaVar.X1;
            if (xabVar2 == null) {
                xabVar2 = new sab(currentAccount, TextUtils.isEmpty(foaVar.getStoriesHashtagUsername()) ? null : foaVar.getStoriesHashtagUsername(), foaVar.getStoriesHashtag());
                foaVar.X1 = xabVar2;
            }
            xabVar = xabVar2;
            this.s = xabVar;
        } else if (foaVar.getStoriesArea() != null) {
            xab xabVar3 = foaVar.X1;
            if (xabVar3 == null) {
                xabVar3 = new sab(currentAccount, foaVar.getStoriesArea());
                foaVar.X1 = xabVar3;
            }
            xabVar = xabVar3;
            this.s = xabVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = fg7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                xabVar = eVar.getMessagesController().O1().z(0, i, foaVar.m1, true);
                this.s = xabVar;
            } else {
                ebb O1 = eVar.getMessagesController().O1();
                long j2 = foaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    xabVar = O1.z(i2, -1, j2, true);
                    this.s = xabVar;
                }
                i2 = i3;
                xabVar = O1.z(i2, -1, j2, true);
                this.s = xabVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (xabVar != null) {
            this.w = xabVar.o();
            this.x = new aoa(this, eVar.getMessagesController().O1(), foaVar.m1, this.s.c);
        }
        N();
    }

    @Override // zna, tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // zna, cb9
    public final String F(int i) {
        z77 z77Var;
        TL_stories.StoryItem storyItem;
        xab xabVar = this.s;
        if (xabVar == null || i < 0 || i >= xabVar.i.size() || (z77Var = (z77) this.s.i.get(i)) == null || (storyItem = z77Var.l) == null) {
            return null;
        }
        return ue6.e0(storyItem.date, true);
    }

    @Override // zna, cb9
    public final void I() {
        this.G.n1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        xab xabVar;
        if (this.h || (xabVar = this.s) == null) {
            return false;
        }
        if (xabVar instanceof rab) {
            foa foaVar = this.G;
            TLRPC.User X1 = fg7.s1(foaVar.y1.getCurrentAccount()).X1(Long.valueOf(foaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= xabVar.i.size()) {
            return false;
        }
        z77 z77Var = (z77) this.s.i.get(i);
        xab xabVar2 = this.s;
        if (xabVar2.f > 0) {
            return true;
        }
        return xabVar2.m(z77Var.e1());
    }

    public final void N() {
        zma zmaVar;
        zma zmaVar2;
        zma zmaVar3;
        zma zmaVar4;
        xab xabVar = this.s;
        if (xabVar == null || this.h) {
            return;
        }
        foa foaVar = this.G;
        boolean z = foaVar.o1;
        zma[] zmaVarArr = foaVar.n0;
        int[] iArr = foaVar.p1;
        if ((!z || (foaVar.n1 && xabVar.g() > 1)) && this.s.g() > 0 && !foaVar.s0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (zmaVarArr != null && (zmaVar3 = zmaVarArr[0]) != null && (zmaVar4 = zmaVarArr[1]) != null && zmaVar3.h != null && zmaVar4.h != null) {
                    foaVar.z1(false);
                }
                foaVar.n1 = iArr[1] == 1;
            } else if (foaVar.n1) {
                foaVar.n1 = false;
                iArr[1] = Math.max(2, wja.q1);
                if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (zmaVar2 = zmaVarArr[1]) != null && zmaVar.h != null && zmaVar2.h != null) {
                    foaVar.z1(false);
                }
            }
            foaVar.o1 = true;
        }
    }

    public final int O() {
        foa foaVar = this.G;
        lma lmaVar = foaVar.K;
        int[] iArr = foaVar.p1;
        return this == lmaVar ? iArr[0] : foaVar.x1(this) != -1 ? iArr[1] : foaVar.t1;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // zna, cc9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.d0()) ? 0 : this.s.g());
    }

    @Override // zna, cc9
    public final int d(int i) {
        return 19;
    }

    @Override // zna, cc9
    public final int e() {
        return b();
    }

    @Override // cc9
    public void f() {
        if (this.s != null) {
            foa foaVar = this.G;
            if (foaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = fg7.s1(this.s.c).O1().E(foaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // zna, cc9
    public final void t(zc9 zc9Var, int i) {
        if (this.s == null || zc9Var.f != 19) {
            return;
        }
        View view = zc9Var.a;
        if (view instanceof joa) {
            joa joaVar = (joa) view;
            joaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    joaVar.g0 = false;
                    joaVar.k(O(), null, false);
                    joaVar.e0 = true;
                    return;
                }
                z77 z77Var = (z77) this.s.i.get(size);
                joaVar.g0 = z77Var != null && this.s.m(z77Var.e1());
                foa foaVar = this.G;
                joaVar.setReorder(foaVar.l0() || joaVar.g0);
                joaVar.h = foaVar.q0();
                joaVar.k(O(), z77Var, false);
                if (!foaVar.F1 || z77Var == null) {
                    joaVar.i(false, false);
                } else {
                    joaVar.i(foaVar.c1[(z77.B0(z77Var.k) > foaVar.m1 ? 1 : (z77.B0(z77Var.k) == foaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.e1()) >= 0, true);
                }
                joaVar.l(this.y, false);
                return;
            }
            dbb dbbVar = (dbb) arrayList.get(i);
            joaVar.g0 = false;
            z77 z77Var2 = dbbVar.L;
            if (z77Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = dbbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = dbbVar.f;
                boa boaVar = new boa(this.s.c, tL_storyItem);
                dbbVar.L = boaVar;
                boaVar.m = dbbVar;
                z77Var2 = boaVar;
            }
            joaVar.k(O(), z77Var2, false);
            joaVar.e0 = true;
            joaVar.setReorder(false);
            joaVar.i(false, false);
        }
    }

    @Override // zna, cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        zc9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof joa) {
            ((joa) view).e0 = true;
        }
        return x;
    }

    @Override // zna
    public final int L(int i) {
        return i;
    }

    public coa(foa foaVar, Context context, boolean z) {
        this(foaVar, context, 0, z);
    }
}
