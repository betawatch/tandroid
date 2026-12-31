// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class pb8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb8 b;
    public final /* synthetic */ j63 c;
    public final /* synthetic */ efb d;

    public /* synthetic */ pb8(sb8 sb8Var, efb efbVar, j63 j63Var) {
        this.a = (byte) 2;
        this.b = sb8Var;
        this.d = efbVar;
        this.c = j63Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0119  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        View view2;
        View view3;
        byte b = this.a;
        j63 j63Var = this.c;
        efb efbVar = this.d;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                xb8 xb8Var = sb8Var.x;
                sb8 sb8Var2 = xb8Var.X0;
                wb8 wb8Var = xb8Var.s1;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                }
                tcb tcbVar = new tcb(xb8Var.getContext(), 86400, j63Var);
                tcbVar.L0();
                tcbVar.M0(gg7.w1(xb8Var.g2).n1(xb8Var.f1));
                tcbVar.E1 = true;
                View[] viewPages = tcbVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof ncb) {
                    ncb ncbVar = (ncb) view4;
                    ncbVar.b(ncbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof ncb) {
                    ncb ncbVar2 = (ncb) view5;
                    ncbVar2.b(ncbVar2.a);
                }
                tcbVar.z0(false);
                tcbVar.J0(1);
                tcbVar.H0(false);
                id6 id6Var = efbVar.E0;
                if (id6Var != null) {
                    tyb tybVar = id6Var.s;
                    if (tybVar == null ? true : tybVar.messages_enabled) {
                        z = true;
                        boolean a = wb8Var.a();
                        e0d e0dVar = wb8Var.a;
                        boolean z2 = e0dVar == null && e0dVar.pinned;
                        id6 id6Var2 = efbVar.E0;
                        int m = id6Var2 != null ? 0 : (int) id6Var2.m();
                        tcbVar.u1 = z;
                        tcbVar.v1 = a;
                        tcbVar.w1 = z2;
                        tcbVar.A1 = m;
                        View[] viewPages2 = tcbVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof ncb) {
                            ncb ncbVar3 = (ncb) view2;
                            ncbVar3.b(ncbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof ncb) {
                            ncb ncbVar4 = (ncb) view3;
                            ncbVar4.b(ncbVar4.a);
                        }
                        tcbVar.M1 = new ga8(sb8Var, tcbVar, (byte) 3);
                        tcbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = wb8Var.a();
                e0d e0dVar2 = wb8Var.a;
                if (e0dVar2 == null) {
                }
                id6 id6Var22 = efbVar.E0;
                if (id6Var22 != null) {
                }
                tcbVar.u1 = z;
                tcbVar.v1 = a2;
                tcbVar.w1 = z2;
                tcbVar.A1 = m;
                View[] viewPages22 = tcbVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof ncb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof ncb) {
                }
                tcbVar.M1 = new ga8(sb8Var, tcbVar, (byte) 3);
                tcbVar.show();
            case 1:
                xb8 xb8Var2 = sb8Var.x;
                sb8 sb8Var3 = xb8Var2.X0;
                if (sb8Var3 != null) {
                    sb8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j63Var, xb8Var2.getContext());
                String M0 = rf6.M0(2131748453, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131748454, null);
                alertDialog$Builder.j(rf6.M0(2131748455, null), new ga8(sb8Var, efbVar, (byte) 4));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                xb8 xb8Var3 = sb8Var.x;
                efbVar.n1 = true;
                efbVar.U();
                int i = xb8Var3.g2;
                Context context = xb8Var3.getContext();
                e0d e0dVar3 = xb8Var3.s1.a;
                eb8 eb8Var = xb8Var3.G0;
                j63 j63Var2 = this.c;
                j41 j41Var = new j41(eb8Var, j63Var2);
                i87 i87Var = new i87(efbVar, (byte) 14);
                int i2 = bg9.u1;
                bg9.y0(i, context, e0dVar3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(e0dVar3.id))), j41Var, j63Var2, new byte[0], null, i87Var);
                sb8 sb8Var4 = xb8Var3.X0;
                if (sb8Var4 != null) {
                    sb8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pb8(sb8 sb8Var, j63 j63Var, efb efbVar, byte b) {
        this.a = b;
        this.b = sb8Var;
        this.c = j63Var;
        this.d = efbVar;
    }
}
