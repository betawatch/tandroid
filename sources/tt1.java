// default package

import android.animation.Animator;
import android.os.Bundle;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tt1 extends bte {
    public wu1 w0;

    @Override // mte
    public final void H(int i, int i2, z77 z77Var) {
        a aVar;
        a aVar2;
        u77 d7;
        wu1 wu1Var = this.w0;
        if (wu1Var != null) {
            int min = Math.min(i2, wu1Var.getMessagesController().r4.f2.f() + i);
            if (z77Var.h1() != 0 && (d7 = this.w0.d7(z77Var.h1())) != null && !d7.i) {
                z77Var = d7.h;
            }
            if (z77Var != null) {
                nu1 b = nu1.b(i, min, z77Var);
                if (b.i != null) {
                    xr1 xr1Var = this.w0.e0;
                    if (xr1Var != null && xr1Var.getVisibility() == 0) {
                        aVar = ((e) this.w0).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) this.w0).actionBar;
                            if (aVar2.D()) {
                                this.w0.S5(false);
                            }
                        }
                        this.w0.vc(z77Var, b);
                        xr1 xr1Var2 = this.w0.e0;
                        if (xr1Var2 != null) {
                            xr1Var2.v1();
                            return;
                        }
                        return;
                    }
                    wu1 wu1Var2 = this.w0;
                    wu1Var2.I5 = b;
                    wu1Var2.K5 = z77Var;
                    wu1Var2.C5 = new d87(wu1Var2.h != null, wu1Var2.i8(), gd2.p0(this.w0.e));
                    wu1 wu1Var3 = this.w0;
                    wu1Var3.C5.f(wu1Var3.K5, wu1Var3.d7(z77Var.h1()), this.w0.a(), this.w0.I5);
                    Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
                    l.putBoolean("quote", true);
                    l.putInt("messagesCount", 1);
                    l.putBoolean("canSelectTopics", true);
                    jl3 jl3Var = new jl3(l);
                    wu1 wu1Var4 = this.w0;
                    jl3Var.H2 = wu1Var4;
                    wu1Var4.presentFragment(jl3Var);
                }
            }
        }
    }

    @Override // mte
    public final boolean a() {
        wu1 wu1Var;
        wu1 wu1Var2 = this.w0;
        if ((wu1Var2 != null && wu1Var2.a() == 489000) || (wu1Var = this.w0) == null) {
            return true;
        }
        if (!nth.B(wu1Var.a()) && this.w0.i8()) {
            return false;
        }
        hte hteVar = this.W;
        return hteVar == null || ((hc2) hteVar).getMessageObject() == null || ((hc2) this.W).getMessageObject().k == null || !((hc2) this.W).getMessageObject().k.noforwards;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        if (android.text.TextUtils.equals(r3.message, r3.voiceTranscription) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (r3.D9.q0 == false) goto L50;
     */
    @Override // mte
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        hte hteVar;
        wu1 wu1Var;
        iqb iqbVar;
        wu1 wu1Var2 = this.w0;
        if (wu1Var2 == null || wu1Var2.a() != 489000) {
            wu1 wu1Var3 = this.w0;
            boolean z = (wu1Var3 != null && wu1Var3.i8()) || !((hteVar = this.W) == null || ((hc2) hteVar).getMessageObject() == null || ((hc2) this.W).getMessageObject().k == null || !((hc2) this.W).getMessageObject().k.noforwards);
            if (!this.s0 && (wu1Var = this.w0) != null && wu1Var.h == null) {
                hte hteVar2 = this.W;
                if (hteVar2 != null) {
                    if (((hc2) hteVar2).getMessageObject() != null && ((hc2) this.W).getMessageObject().D != 23) {
                        if (((hc2) this.W).getMessageObject().h5()) {
                            z77 messageObject = ((hc2) this.W).getMessageObject();
                            if (z77.K2(messageObject.k) && !messageObject.M2 && messageObject.h5()) {
                                fac facVar = messageObject.k;
                            }
                        }
                        if (!((hc2) this.W).getMessageObject().N3() && (((hc2) this.W).getMessageObject().z2 == null || kp9.c(((hc2) this.W).getMessageObject()))) {
                            wu1Var = this.w0;
                        }
                    }
                }
                if (!wu1Var.getMessagesController().o4.F(this.w0.q6) && !iif.C(this.w0.q6) && (!z || (iqbVar = this.w0.e) == null || gd2.B(iqbVar))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d0(wu1 wu1Var) {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.p0;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                e(false);
                this.C = null;
                this.w0 = wu1Var;
                return;
            }
            ((Animator) sparseArray.get(sparseArray.keyAt(i))).cancel();
            i++;
        }
    }

    @Override // mte
    public final int n() {
        wu1 wu1Var = this.w0;
        if (wu1Var == null) {
            return 0;
        }
        return wu1Var.kb;
    }

    @Override // mte
    public final int o() {
        wu1 wu1Var = this.w0;
        if (wu1Var == null) {
            return 0;
        }
        return (int) wu1Var.Y9;
    }

    @Override // mte
    public final wue p() {
        wu1 wu1Var = this.w0;
        if (wu1Var != null) {
            return wu1Var.Na;
        }
        return null;
    }

    @Override // mte
    public final int s(int i) {
        return ave.u0(i, this.w0.Na);
    }
}
