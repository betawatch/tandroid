// default package

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kt1 extends hd7 {
    public final /* synthetic */ zv1 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt1(zv1 zv1Var, Context context, zv1 zv1Var2, sm0 sm0Var, jc7 jc7Var, TLRPC.User user, TLRPC.Chat chat, int i, dd7 dd7Var, int i2, boolean z) {
        super(context, zv1Var2, sm0Var, jc7Var, user, chat, i, dd7Var, i2, z);
        this.I = zv1Var;
    }

    @Override // hd7
    public final void b() {
        fc7 fc7Var;
        ov1 ov1Var;
        zv1 zv1Var = this.I;
        ov1 ov1Var2 = zv1Var.E5;
        if (ov1Var2 == null || (fc7Var = ov1Var2.a) == null || !((ov1Var = zv1Var.y5.d) == null || ov1Var.a == null || fc7Var.i1() == zv1Var.y5.d.a.i1())) {
            zv1Var.E5 = zv1Var.y5.d;
        }
    }

    @Override // hd7
    public final void c(boolean z) {
        int i;
        boolean z2;
        hc7 hc7Var;
        a(false);
        zv1 zv1Var = this.I;
        jc7 jc7Var = zv1Var.y5;
        if (jc7Var != null) {
            if (!z) {
                zv1Var.F5 = true;
            }
            hc7 hc7Var2 = jc7Var.b;
            if (hc7Var2 != null) {
                int size = hc7Var2.e.size();
                i = 0;
                z2 = false;
                for (int i2 = 0; i2 < size; i2++) {
                    fc7 fc7Var = (fc7) zv1Var.y5.b.e.get(i2);
                    if (fc7Var.M4()) {
                        i = 3;
                    } else if (fc7Var.c4()) {
                        if (i != 2) {
                            i = fc7Var.i4() ? 2 : 1;
                        }
                    } else if (fc7Var.J3()) {
                        z2 = true;
                    }
                    zv1Var.p6[0].put(fc7Var.i1(), fc7Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            boolean z3 = (z || (hc7Var = zv1Var.y5.a) == null || hc7Var.e.isEmpty() || zv1Var.y5.d != null) ? false : true;
            j.putBoolean("reply_to", z3);
            if (z3) {
                zv1Var.Va(j, (fc7) zv1Var.y5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            hc7 hc7Var3 = zv1Var.y5.b;
            j.putInt("messagesCount", hc7Var3 != null ? hc7Var3.e.size() : 0);
            j.putBoolean("canSelectTopics", true);
            om3 om3Var = new om3(j);
            om3Var.E2 = zv1Var;
            zv1Var.presentFragment(om3Var);
        }
    }
}
