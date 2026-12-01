// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class boa extends yna {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ eoa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public wab s;
    public final int w;
    public final zna x;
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
    public boa(eoa eoaVar, Context context, int i, boolean z) {
        super(eoaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = eoaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = eoaVar.y1;
        long j = eoaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        wab wabVar = null;
        if (!TextUtils.isEmpty(eoaVar.getStoriesHashtag())) {
            wab wabVar2 = eoaVar.X1;
            if (wabVar2 == null) {
                wabVar2 = new rab(currentAccount, TextUtils.isEmpty(eoaVar.getStoriesHashtagUsername()) ? null : eoaVar.getStoriesHashtagUsername(), eoaVar.getStoriesHashtag());
                eoaVar.X1 = wabVar2;
            }
            wabVar = wabVar2;
            this.s = wabVar;
        } else if (eoaVar.getStoriesArea() != null) {
            wab wabVar3 = eoaVar.X1;
            if (wabVar3 == null) {
                wabVar3 = new rab(currentAccount, eoaVar.getStoriesArea());
                eoaVar.X1 = wabVar3;
            }
            wabVar = wabVar3;
            this.s = wabVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = fg7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                wabVar = eVar.getMessagesController().O1().z(0, i, eoaVar.m1, true);
                this.s = wabVar;
            } else {
                dbb O1 = eVar.getMessagesController().O1();
                long j2 = eoaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    wabVar = O1.z(i2, -1, j2, true);
                    this.s = wabVar;
                }
                i2 = i3;
                wabVar = O1.z(i2, -1, j2, true);
                this.s = wabVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (wabVar != null) {
            this.w = wabVar.o();
            this.x = new zna(this, eVar.getMessagesController().O1(), eoaVar.m1, this.s.c);
        }
        N();
    }

    @Override // yna, sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // yna, bb9
    public final String F(int i) {
        a87 a87Var;
        TL_stories.StoryItem storyItem;
        wab wabVar = this.s;
        if (wabVar == null || i < 0 || i >= wabVar.i.size() || (a87Var = (a87) this.s.i.get(i)) == null || (storyItem = a87Var.l) == null) {
            return null;
        }
        return ve6.e0(storyItem.date, true);
    }

    @Override // yna, bb9
    public final void I() {
        this.G.n1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        wab wabVar;
        if (this.h || (wabVar = this.s) == null) {
            return false;
        }
        if (wabVar instanceof qab) {
            eoa eoaVar = this.G;
            TLRPC.User X1 = fg7.s1(eoaVar.y1.getCurrentAccount()).X1(Long.valueOf(eoaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= wabVar.i.size()) {
            return false;
        }
        a87 a87Var = (a87) this.s.i.get(i);
        wab wabVar2 = this.s;
        if (wabVar2.f > 0) {
            return true;
        }
        return wabVar2.m(a87Var.e1());
    }

    public final void N() {
        zma zmaVar;
        zma zmaVar2;
        zma zmaVar3;
        zma zmaVar4;
        wab wabVar = this.s;
        if (wabVar == null || this.h) {
            return;
        }
        eoa eoaVar = this.G;
        boolean z = eoaVar.o1;
        zma[] zmaVarArr = eoaVar.n0;
        int[] iArr = eoaVar.p1;
        if ((!z || (eoaVar.n1 && wabVar.g() > 1)) && this.s.g() > 0 && !eoaVar.s0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (zmaVarArr != null && (zmaVar3 = zmaVarArr[0]) != null && (zmaVar4 = zmaVarArr[1]) != null && zmaVar3.h != null && zmaVar4.h != null) {
                    eoaVar.z1(false);
                }
                eoaVar.n1 = iArr[1] == 1;
            } else if (eoaVar.n1) {
                eoaVar.n1 = false;
                iArr[1] = Math.max(2, vja.q1);
                if (zmaVarArr != null && (zmaVar = zmaVarArr[0]) != null && (zmaVar2 = zmaVarArr[1]) != null && zmaVar.h != null && zmaVar2.h != null) {
                    eoaVar.z1(false);
                }
            }
            eoaVar.o1 = true;
        }
    }

    public final int O() {
        eoa eoaVar = this.G;
        lma lmaVar = eoaVar.K;
        int[] iArr = eoaVar.p1;
        return this == lmaVar ? iArr[0] : eoaVar.x1(this) != -1 ? iArr[1] : eoaVar.t1;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // yna, bc9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.d0()) ? 0 : this.s.g());
    }

    @Override // yna, bc9
    public final int d(int i) {
        return 19;
    }

    @Override // yna, bc9
    public final int e() {
        return b();
    }

    @Override // bc9
    public void f() {
        if (this.s != null) {
            eoa eoaVar = this.G;
            if (eoaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = fg7.s1(this.s.c).O1().E(eoaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // yna, bc9
    public final void t(yc9 yc9Var, int i) {
        if (this.s == null || yc9Var.f != 19) {
            return;
        }
        View view = yc9Var.a;
        if (view instanceof ioa) {
            ioa ioaVar = (ioa) view;
            ioaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    ioaVar.g0 = false;
                    ioaVar.k(O(), null, false);
                    ioaVar.e0 = true;
                    return;
                }
                a87 a87Var = (a87) this.s.i.get(size);
                ioaVar.g0 = a87Var != null && this.s.m(a87Var.e1());
                eoa eoaVar = this.G;
                ioaVar.setReorder(eoaVar.l0() || ioaVar.g0);
                ioaVar.h = eoaVar.q0();
                ioaVar.k(O(), a87Var, false);
                if (!eoaVar.F1 || a87Var == null) {
                    ioaVar.i(false, false);
                } else {
                    ioaVar.i(eoaVar.c1[(a87.B0(a87Var.k) > eoaVar.m1 ? 1 : (a87.B0(a87Var.k) == eoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a87Var.e1()) >= 0, true);
                }
                ioaVar.l(this.y, false);
                return;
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
                aoa aoaVar = new aoa(this.s.c, tL_storyItem);
                cbbVar.L = aoaVar;
                aoaVar.m = cbbVar;
                a87Var2 = aoaVar;
            }
            ioaVar.k(O(), a87Var2, false);
            ioaVar.e0 = true;
            ioaVar.setReorder(false);
            ioaVar.i(false, false);
        }
    }

    @Override // yna, bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        yc9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof ioa) {
            ((ioa) view).e0 = true;
        }
        return x;
    }

    @Override // yna
    public final int L(int i) {
        return i;
    }

    public boa(eoa eoaVar, Context context, boolean z) {
        this(eoaVar, context, 0, z);
    }
}
