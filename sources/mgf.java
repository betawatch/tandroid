// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class mgf extends e {
    public za a;
    public pt0 b;
    public int c;
    public int d;

    public mgf() {
        super(null);
        this.c = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public View createView(Context context) {
        u4f u4fVar = new u4f(this, (byte) 4);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setBackButtonDrawable(new ze0(false));
            this.simpleActionBar.setTitle(f0());
            this.simpleActionBar.setActionBarMenuOnItemClick(u4fVar);
        } else {
            this.actionBar.setBackButtonDrawable(new ze0(false));
            this.actionBar.setAllowOverlayTitle(true);
            this.actionBar.setTitle(f0());
            this.actionBar.setActionBarMenuOnItemClick(u4fVar);
        }
        this.b = new pt0(context, null, (byte) 4);
        if (!useSimpleActionBar()) {
            bwe.h(ave.U6, null, this.b);
        }
        za zaVar = new za((e) this, (e) this, (rjf) new j2b(this, (byte) 11), (wjf) new lgf(this), (xjf) new lgf(this), (byte) 5);
        this.a = zaVar;
        this.b.addView(zaVar, g2i.c(-1.0f, -1));
        pt0 pt0Var = this.b;
        this.fragmentView = pt0Var;
        return pt0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r0.f(r10.public_key) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0024, code lost:
    
        if (r8.f() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0.f(r10.public_key) == false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e0(ArrayList arrayList, kgf kgfVar) {
        List<u75> list;
        c F = c.F(this.currentAccount);
        acd acdVar = F.e;
        boolean z = true;
        if (acdVar instanceof bcd) {
            bcd bcdVar = (bcd) acdVar;
            if (!bcdVar.can_export_phrase) {
                l85 l85Var = F.c;
                if (l85Var != null) {
                }
            }
            arrayList.add(aff.v(rf6.M0(2131742419, null)));
            aff e = aff.e(1, rf6.M0(2131742421, null));
            e.r = true;
            arrayList.add(e);
            arrayList.add(aff.E(rf6.M0(2131742416, null)));
            acd acdVar2 = F.e;
            if (!(!(acdVar2 instanceof bcd) ? false : ((bcd) acdVar2).backup_enabled)) {
                if (acdVar2 instanceof bcd) {
                    bcd bcdVar2 = (bcd) acdVar2;
                    if (bcdVar2.can_enable_backup) {
                        l85 l85Var2 = F.c;
                        if (l85Var2 != null) {
                        }
                    }
                }
                aff e2 = aff.e(4, rf6.M0(2131742546, null));
                e2.s = true;
                arrayList.add(e2);
                list = F.L;
                if (list.isEmpty()) {
                    for (u75 u75Var : list) {
                        if (u75Var.e) {
                            boolean z2 = n21.a;
                        } else {
                            if (z) {
                                arrayList.add(aff.E(null));
                                arrayList.add(aff.v(rf6.M0(2131742435, null)));
                                z = false;
                            }
                            String str = u75Var.a;
                            long j = u75Var.c;
                            int i = u75Var.b;
                            boolean z3 = u75Var.e;
                            int i2 = h2g.b;
                            aff M = aff.M(h2g.class);
                            M.m = str;
                            M.C = j;
                            M.A = i;
                            M.r = z3;
                            arrayList.add(M);
                        }
                    }
                    if (z) {
                        return;
                    }
                    arrayList.add(aff.E(rf6.M0(2131742434, null)));
                    return;
                }
                return;
            }
            arrayList.add(aff.v(rf6.M0(2131742532, null)));
            acd acdVar3 = F.e;
            if (!(acdVar3 instanceof bcd) ? false : ((bcd) acdVar3).backup_enabled) {
                aff e3 = aff.e(3, rf6.M0(2131742541, null));
                e3.s = true;
                arrayList.add(e3);
                arrayList.add(aff.E(rf6.M0(2131742594, null)));
            } else {
                aff e4 = aff.e(2, rf6.M0(2131742533, null));
                e4.r = true;
                arrayList.add(e4);
                arrayList.add(aff.E(rf6.M0(2131742597, null)));
            }
            aff e22 = aff.e(4, rf6.M0(2131742546, null));
            e22.s = true;
            arrayList.add(e22);
            list = F.L;
            if (list.isEmpty()) {
            }
        }
    }

    public CharSequence f0() {
        return rf6.M0(2131752668, null);
    }

    public boolean j0(aff affVar, View view) {
        return false;
    }

    public void i0(aff affVar, View view) {
    }
}
