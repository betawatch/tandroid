// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class ksa extends hsa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ nsa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public rfb s;
    public final int w;
    public final isa x;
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
    public ksa(nsa nsaVar, Context context, int i, boolean z) {
        super(nsaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = nsaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = nsaVar.y1;
        long j = nsaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        rfb rfbVar = null;
        if (!TextUtils.isEmpty(nsaVar.getStoriesHashtag())) {
            rfb rfbVar2 = nsaVar.Z1;
            if (rfbVar2 == null) {
                rfbVar2 = new mfb(currentAccount, TextUtils.isEmpty(nsaVar.getStoriesHashtagUsername()) ? null : nsaVar.getStoriesHashtagUsername(), nsaVar.getStoriesHashtag());
                nsaVar.Z1 = rfbVar2;
            }
            rfbVar = rfbVar2;
            this.s = rfbVar;
        } else if (nsaVar.getStoriesArea() != null) {
            rfb rfbVar3 = nsaVar.Z1;
            if (rfbVar3 == null) {
                rfbVar3 = new mfb(currentAccount, nsaVar.getStoriesArea());
                nsaVar.Z1 = rfbVar3;
            }
            rfbVar = rfbVar3;
            this.s = rfbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = ij7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                rfbVar = eVar.getMessagesController().O1().z(0, i, nsaVar.m1, true);
                this.s = rfbVar;
            } else {
                yfb O1 = eVar.getMessagesController().O1();
                long j2 = nsaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    rfbVar = O1.z(i2, -1, j2, true);
                    this.s = rfbVar;
                }
                i2 = i3;
                rfbVar = O1.z(i2, -1, j2, true);
                this.s = rfbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (rfbVar != null) {
            this.w = rfbVar.o();
            this.x = new isa(this, eVar.getMessagesController().O1(), nsaVar.m1, this.s.c);
        }
        N();
    }

    @Override // hsa, zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // hsa, if9
    public final String F(int i) {
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        rfb rfbVar = this.s;
        if (rfbVar == null || i < 0 || i >= rfbVar.i.size() || (xa7Var = (xa7) this.s.i.get(i)) == null || (storyItem = xa7Var.l) == null) {
            return null;
        }
        return fi6.e0(storyItem.date, true);
    }

    @Override // hsa, if9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        rfb rfbVar;
        if (this.h || (rfbVar = this.s) == null) {
            return false;
        }
        if (rfbVar instanceof lfb) {
            nsa nsaVar = this.G;
            TLRPC.User X1 = ij7.s1(nsaVar.y1.getCurrentAccount()).X1(Long.valueOf(nsaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= rfbVar.i.size()) {
            return false;
        }
        xa7 xa7Var = (xa7) this.s.i.get(i);
        rfb rfbVar2 = this.s;
        if (rfbVar2.f > 0) {
            return true;
        }
        return rfbVar2.m(xa7Var.f1());
    }

    public final void N() {
        gra graVar;
        gra graVar2;
        gra graVar3;
        gra graVar4;
        rfb rfbVar = this.s;
        if (rfbVar == null || this.h) {
            return;
        }
        nsa nsaVar = this.G;
        boolean z = nsaVar.o1;
        gra[] graVarArr = nsaVar.n0;
        int[] iArr = nsaVar.p1;
        if ((!z || (nsaVar.n1 && rfbVar.g() > 1)) && this.s.g() > 0 && !nsaVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (graVarArr != null && (graVar3 = graVarArr[0]) != null && (graVar4 = graVarArr[1]) != null && graVar3.h != null && graVar4.h != null) {
                    nsaVar.E1(false);
                }
                nsaVar.n1 = iArr[1] == 1;
            } else if (nsaVar.n1) {
                nsaVar.n1 = false;
                iArr[1] = Math.max(2, doa.q1);
                if (graVarArr != null && (graVar = graVarArr[0]) != null && (graVar2 = graVarArr[1]) != null && graVar.h != null && graVar2.h != null) {
                    nsaVar.E1(false);
                }
            }
            nsaVar.o1 = true;
        }
    }

    public final int O() {
        nsa nsaVar = this.G;
        sqa sqaVar = nsaVar.K;
        int[] iArr = nsaVar.p1;
        return this == sqaVar ? iArr[0] : nsaVar.C1(this) != -1 ? iArr[1] : nsaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((xa7) this.s.i.get(i)).f1()));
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

    @Override // hsa, fg9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // hsa, fg9
    public final int d(int i) {
        return 19;
    }

    @Override // hsa, fg9
    public final int e() {
        return b();
    }

    @Override // fg9
    public void f() {
        if (this.s != null) {
            nsa nsaVar = this.G;
            if (nsaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ij7.s1(this.s.c).O1().E(nsaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // hsa, fg9
    public final void t(bh9 bh9Var, int i) {
        if (this.s == null || bh9Var.f != 19) {
            return;
        }
        View view = bh9Var.a;
        if (view instanceof qsa) {
            qsa qsaVar = (qsa) view;
            qsaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    qsaVar.g0 = false;
                    qsaVar.k(O(), null, false);
                    qsaVar.e0 = true;
                    return;
                }
                xa7 xa7Var = (xa7) this.s.i.get(size);
                qsaVar.g0 = xa7Var != null && this.s.m(xa7Var.f1());
                nsa nsaVar = this.G;
                qsaVar.setReorder(nsaVar.o0() || qsaVar.g0);
                qsaVar.h = nsaVar.u0();
                qsaVar.k(O(), xa7Var, false);
                if (!nsaVar.F1 || xa7Var == null) {
                    qsaVar.i(false, false);
                } else {
                    qsaVar.i(nsaVar.c1[(xa7.B0(xa7Var.k) > nsaVar.m1 ? 1 : (xa7.B0(xa7Var.k) == nsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.f1()) >= 0, true);
                }
                qsaVar.l(this.y, false);
                return;
            }
            xfb xfbVar = (xfb) arrayList.get(i);
            qsaVar.g0 = false;
            xa7 xa7Var2 = xfbVar.L;
            if (xa7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = xfbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = xfbVar.f;
                jsa jsaVar = new jsa(this.s.c, tL_storyItem);
                xfbVar.L = jsaVar;
                jsaVar.m = xfbVar;
                xa7Var2 = jsaVar;
            }
            qsaVar.k(O(), xa7Var2, false);
            qsaVar.e0 = true;
            qsaVar.setReorder(false);
            qsaVar.i(false, false);
        }
    }

    @Override // hsa, fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        bh9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof qsa) {
            ((qsa) view).e0 = true;
        }
        return x;
    }

    @Override // hsa
    public final int L(int i) {
        return i;
    }

    public ksa(nsa nsaVar, Context context, boolean z) {
        this(nsaVar, context, 0, z);
    }
}
