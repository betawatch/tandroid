// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class rla extends pla {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ tla J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public l8b s;
    public final int w;
    public final qla x;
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
    public rla(tla tlaVar, Context context, int i, boolean z) {
        super(tlaVar, context);
        int i2;
        s8d b2;
        this.J = tlaVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = tlaVar.k1;
        long j = tlaVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        l8b l8bVar = null;
        if (!TextUtils.isEmpty(tlaVar.getStoriesHashtag())) {
            l8b l8bVar2 = tlaVar.K1;
            if (l8bVar2 == null) {
                l8bVar2 = new g8b(currentAccount, TextUtils.isEmpty(tlaVar.getStoriesHashtagUsername()) ? null : tlaVar.getStoriesHashtagUsername(), tlaVar.getStoriesHashtag());
                tlaVar.K1 = l8bVar2;
            }
            l8bVar = l8bVar2;
            this.s = l8bVar;
        } else if (tlaVar.getStoriesArea() != null) {
            l8b l8bVar3 = tlaVar.K1;
            if (l8bVar3 == null) {
                l8bVar3 = new g8b(currentAccount, tlaVar.getStoriesArea());
                tlaVar.K1 = l8bVar3;
            }
            l8bVar = l8bVar3;
            this.s = l8bVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (b2 = gg7.w1(currentAccount).b2(Long.valueOf(j))) != null && b2.bot;
            if (i <= 0) {
                l8bVar = eVar.getMessagesController().S1().z(0, i, tlaVar.c1, true);
                this.s = l8bVar;
            } else {
                t8b S1 = eVar.getMessagesController().S1();
                long j2 = tlaVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    l8bVar = S1.z(i2, -1, j2, true);
                    this.s = l8bVar;
                }
                i2 = i3;
                l8bVar = S1.z(i2, -1, j2, true);
                this.s = l8bVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (l8bVar != null) {
            this.w = l8bVar.o();
            this.x = new qla(this, eVar.getMessagesController().S1(), tlaVar.c1, this.s.c);
        }
        N();
    }

    @Override // pla, qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // pla, za9
    public final String F(int i) {
        z77 z77Var;
        e0d e0dVar;
        l8b l8bVar = this.s;
        if (l8bVar == null || i < 0 || i >= l8bVar.i.size() || (z77Var = (z77) this.s.i.get(i)) == null || (e0dVar = z77Var.l) == null) {
            return null;
        }
        return rf6.e0(e0dVar.date, true);
    }

    @Override // pla, za9
    public final void I() {
        this.J.u1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        l8b l8bVar;
        if (this.h || (l8bVar = this.s) == null) {
            return false;
        }
        if (l8bVar instanceof f8b) {
            tla tlaVar = this.J;
            s8d b2 = gg7.w1(tlaVar.k1.getCurrentAccount()).b2(Long.valueOf(tlaVar.c1));
            return b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
        }
        if (i < 0 || i >= l8bVar.i.size()) {
            return false;
        }
        z77 z77Var = (z77) this.s.i.get(i);
        l8b l8bVar2 = this.s;
        if (l8bVar2.f > 0) {
            return true;
        }
        return l8bVar2.m(z77Var.j1());
    }

    public final void N() {
        wka wkaVar;
        wka wkaVar2;
        wka wkaVar3;
        wka wkaVar4;
        l8b l8bVar = this.s;
        if (l8bVar == null || this.h) {
            return;
        }
        tla tlaVar = this.J;
        boolean z = tlaVar.e1;
        wka[] wkaVarArr = tlaVar.b0;
        int[] iArr = tlaVar.f1;
        if ((!z || (tlaVar.d1 && l8bVar.g() > 1)) && this.s.g() > 0 && !tlaVar.z0()) {
            tlaVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (wkaVarArr != null && (wkaVar3 = wkaVarArr[0]) != null && (wkaVar4 = wkaVarArr[1]) != null && wkaVar3.h != null && wkaVar4.h != null) {
                    tlaVar.E1(false);
                }
                tlaVar.d1 = iArr[1] == 1;
            } else if (tlaVar.d1) {
                tlaVar.d1 = false;
                iArr[1] = Math.max(2, oia.q1);
                if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null && (wkaVar2 = wkaVarArr[1]) != null && wkaVar.h != null && wkaVar2.h != null) {
                    tlaVar.E1(false);
                }
            }
            tlaVar.e1 = true;
        }
    }

    public final int O() {
        tla tlaVar = this.J;
        return this == tlaVar.n ? tlaVar.f1[0] : tlaVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((z77) this.s.i.get(i)).j1()));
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

    @Override // pla, vb9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.g0()) ? 0 : this.s.g());
    }

    @Override // pla, vb9
    public final int d(int i) {
        return 19;
    }

    @Override // pla, vb9
    public final int e() {
        return b();
    }

    @Override // vb9
    public void f() {
        if (this.s != null) {
            tla tlaVar = this.J;
            if (tlaVar.p0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = gg7.w1(this.s.c).S1().E(tlaVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // pla, vb9
    public final void t(rc9 rc9Var, int i) {
        if (this.s == null || rc9Var.f != 19) {
            return;
        }
        View view = rc9Var.a;
        if (view instanceof wla) {
            wla wlaVar = (wla) view;
            wlaVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    wlaVar.j0 = false;
                    wlaVar.k(O(), null, false);
                    wlaVar.h0 = true;
                    return;
                }
                z77 z77Var = (z77) this.s.i.get(size);
                wlaVar.j0 = z77Var != null && this.s.m(z77Var.j1());
                tla tlaVar = this.J;
                wlaVar.setReorder(tlaVar.p0() || wlaVar.j0);
                wlaVar.h = tlaVar.x0();
                wlaVar.k(O(), z77Var, false);
                if (!tlaVar.r1 || z77Var == null) {
                    wlaVar.j(false, false);
                } else {
                    wlaVar.j(tlaVar.S0[(z77.E0(z77Var.k) > tlaVar.c1 ? 1 : (z77.E0(z77Var.k) == tlaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.j1()) >= 0, true);
                }
                wlaVar.l(this.y, false);
                return;
            }
            s8b s8bVar = (s8b) arrayList.get(i);
            wlaVar.j0 = false;
            z77 z77Var2 = s8bVar.O;
            if (z77Var2 == null) {
                f0d f0dVar = new f0d();
                long j = s8bVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                f0dVar.messageId = i2;
                f0dVar.id = i2;
                f0dVar.attachPath = s8bVar.f;
                ps0 ps0Var = new ps0(this.s.c, f0dVar, (byte) 9);
                s8bVar.O = ps0Var;
                ps0Var.m = s8bVar;
                z77Var2 = ps0Var;
            }
            wlaVar.k(O(), z77Var2, false);
            wlaVar.h0 = true;
            wlaVar.setReorder(false);
            wlaVar.j(false, false);
        }
    }

    @Override // pla, vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        rc9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof wla) {
            ((wla) view).h0 = true;
        }
        return x;
    }

    @Override // pla
    public final int L(int i) {
        return i;
    }
}
