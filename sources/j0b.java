// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class j0b extends g0b {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ m0b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public onb s;
    public final int w;
    public final h0b x;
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
    public j0b(m0b m0bVar, Context context, int i, boolean z) {
        super(m0bVar, context);
        int i2;
        TLRPC.User X1;
        this.J = m0bVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = m0bVar.i1;
        long j = m0bVar.a1;
        int currentAccount = eVar.getCurrentAccount();
        onb onbVar = null;
        if (!TextUtils.isEmpty(m0bVar.getStoriesHashtag())) {
            onb onbVar2 = m0bVar.I1;
            if (onbVar2 == null) {
                onbVar2 = new jnb(currentAccount, TextUtils.isEmpty(m0bVar.getStoriesHashtagUsername()) ? null : m0bVar.getStoriesHashtagUsername(), m0bVar.getStoriesHashtag());
                m0bVar.I1 = onbVar2;
            }
            onbVar = onbVar2;
            this.s = onbVar;
        } else if (m0bVar.getStoriesArea() != null) {
            onb onbVar3 = m0bVar.I1;
            if (onbVar3 == null) {
                onbVar3 = new jnb(currentAccount, m0bVar.getStoriesArea());
                m0bVar.I1 = onbVar3;
            }
            onbVar = onbVar3;
            this.s = onbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = ep7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                onbVar = eVar.getMessagesController().O1().z(0, i, m0bVar.a1, true);
                this.s = onbVar;
            } else {
                vnb O1 = eVar.getMessagesController().O1();
                long j2 = m0bVar.a1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    onbVar = O1.z(i2, -1, j2, true);
                    this.s = onbVar;
                }
                i2 = i3;
                onbVar = O1.z(i2, -1, j2, true);
                this.s = onbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (onbVar != null) {
            this.w = onbVar.o();
            this.x = new h0b(this, eVar.getMessagesController().O1(), m0bVar.a1, this.s.c);
        }
        N();
    }

    @Override // g0b, an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // g0b, jm9
    public final String F(int i) {
        ug7 ug7Var;
        TL_stories.StoryItem storyItem;
        onb onbVar = this.s;
        if (onbVar == null || i < 0 || i >= onbVar.i.size() || (ug7Var = (ug7) this.s.i.get(i)) == null || (storyItem = ug7Var.l) == null) {
            return null;
        }
        return on6.e0(storyItem.date, true);
    }

    @Override // g0b, jm9
    public final void I() {
        this.J.s1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        onb onbVar;
        if (this.h || (onbVar = this.s) == null) {
            return false;
        }
        if (onbVar instanceof inb) {
            m0b m0bVar = this.J;
            TLRPC.User X1 = ep7.s1(m0bVar.i1.getCurrentAccount()).X1(Long.valueOf(m0bVar.a1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= onbVar.i.size()) {
            return false;
        }
        ug7 ug7Var = (ug7) this.s.i.get(i);
        onb onbVar2 = this.s;
        if (onbVar2.f > 0) {
            return true;
        }
        return onbVar2.m(ug7Var.f1());
    }

    public final void N() {
        hza hzaVar;
        hza hzaVar2;
        hza hzaVar3;
        hza hzaVar4;
        onb onbVar = this.s;
        if (onbVar == null || this.h) {
            return;
        }
        m0b m0bVar = this.J;
        boolean z = m0bVar.c1;
        hza[] hzaVarArr = m0bVar.b0;
        int[] iArr = m0bVar.d1;
        if ((!z || (m0bVar.b1 && onbVar.g() > 1)) && this.s.g() > 0 && !m0bVar.x0()) {
            m0bVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (hzaVarArr != null && (hzaVar3 = hzaVarArr[0]) != null && (hzaVar4 = hzaVarArr[1]) != null && hzaVar3.h != null && hzaVar4.h != null) {
                    m0bVar.C1(false);
                }
                m0bVar.b1 = iArr[1] == 1;
            } else if (m0bVar.b1) {
                m0bVar.b1 = false;
                iArr[1] = Math.max(2, hwa.q1);
                if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null && (hzaVar2 = hzaVarArr[1]) != null && hzaVar.h != null && hzaVar2.h != null) {
                    m0bVar.C1(false);
                }
            }
            m0bVar.c1 = true;
        }
    }

    public final int O() {
        m0b m0bVar = this.J;
        return this == m0bVar.n ? m0bVar.d1[0] : m0bVar.d1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((ug7) this.s.i.get(i)).f1()));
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

    @Override // g0b, gn9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.e0()) ? 0 : this.s.g());
    }

    @Override // g0b, gn9
    public final int d(int i) {
        return 19;
    }

    @Override // g0b, gn9
    public final int e() {
        return b();
    }

    @Override // gn9
    public void f() {
        if (this.s != null) {
            m0b m0bVar = this.J;
            if (m0bVar.n0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ep7.s1(this.s.c).O1().E(m0bVar.a1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // g0b, gn9
    public final void t(co9 co9Var, int i) {
        if (this.s == null || co9Var.f != 19) {
            return;
        }
        View view = co9Var.a;
        if (view instanceof p0b) {
            p0b p0bVar = (p0b) view;
            p0bVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    p0bVar.j0 = false;
                    p0bVar.k(O(), null, false);
                    p0bVar.h0 = true;
                    return;
                }
                ug7 ug7Var = (ug7) this.s.i.get(size);
                p0bVar.j0 = ug7Var != null && this.s.m(ug7Var.f1());
                m0b m0bVar = this.J;
                p0bVar.setReorder(m0bVar.n0() || p0bVar.j0);
                p0bVar.h = m0bVar.v0();
                p0bVar.k(O(), ug7Var, false);
                if (!m0bVar.p1 || ug7Var == null) {
                    p0bVar.j(false, false);
                } else {
                    p0bVar.j(m0bVar.Q0[(ug7.B0(ug7Var.k) > m0bVar.a1 ? 1 : (ug7.B0(ug7Var.k) == m0bVar.a1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ug7Var.f1()) >= 0, true);
                }
                p0bVar.l(this.y, false);
                return;
            }
            unb unbVar = (unb) arrayList.get(i);
            p0bVar.j0 = false;
            ug7 ug7Var2 = unbVar.O;
            if (ug7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = unbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = unbVar.f;
                i0b i0bVar = new i0b(this.s.c, tL_storyItem);
                unbVar.O = i0bVar;
                i0bVar.m = unbVar;
                ug7Var2 = i0bVar;
            }
            p0bVar.k(O(), ug7Var2, false);
            p0bVar.h0 = true;
            p0bVar.setReorder(false);
            p0bVar.j(false, false);
        }
    }

    @Override // g0b, gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        co9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof p0b) {
            ((p0b) view).h0 = true;
        }
        return x;
    }

    @Override // g0b
    public final int L(int i) {
        return i;
    }
}
