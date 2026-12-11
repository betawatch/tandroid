// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class rd8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud8 b;
    public final /* synthetic */ e83 c;
    public final /* synthetic */ ukb d;

    public /* synthetic */ rd8(ud8 ud8Var, ukb ukbVar, e83 e83Var) {
        this.a = (byte) 2;
        this.b = ud8Var;
        this.d = ukbVar;
        this.c = e83Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011a  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        View view2;
        View view3;
        byte b = this.a;
        e83 e83Var = this.c;
        ukb ukbVar = this.d;
        ud8 ud8Var = this.b;
        switch (b) {
            case 0:
                zd8 zd8Var = ud8Var.x;
                ud8 ud8Var2 = zd8Var.T0;
                yd8 yd8Var = zd8Var.o1;
                if (ud8Var2 != null) {
                    ud8Var2.a();
                }
                eib eibVar = new eib(zd8Var.getContext(), 86400, e83Var);
                eibVar.K0();
                eibVar.L0(li7.s1(zd8Var.c2).j1(zd8Var.b1));
                eibVar.B1 = true;
                View[] viewPages = eibVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof zhb) {
                    zhb zhbVar = (zhb) view4;
                    zhbVar.b(zhbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof zhb) {
                    zhb zhbVar2 = (zhb) view5;
                    zhbVar2.b(zhbVar2.a);
                }
                eibVar.z0(false);
                eibVar.I0(1);
                eibVar.G0(false);
                rf6 rf6Var = ukbVar.B0;
                if (rf6Var != null) {
                    TLRPC.GroupCall groupCall = rf6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = yd8Var.a();
                        TL_stories.StoryItem storyItem = yd8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        rf6 rf6Var2 = ukbVar.B0;
                        int m = rf6Var2 != null ? 0 : (int) rf6Var2.m();
                        eibVar.r1 = z;
                        eibVar.s1 = a;
                        eibVar.t1 = z2;
                        eibVar.x1 = m;
                        View[] viewPages2 = eibVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof zhb) {
                            zhb zhbVar3 = (zhb) view2;
                            zhbVar3.b(zhbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof zhb) {
                            zhb zhbVar4 = (zhb) view3;
                            zhbVar4.b(zhbVar4.a);
                        }
                        eibVar.J1 = new ms6(ud8Var, eibVar, (byte) 29);
                        eibVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = yd8Var.a();
                TL_stories.StoryItem storyItem2 = yd8Var.a;
                if (storyItem2 == null) {
                }
                rf6 rf6Var22 = ukbVar.B0;
                if (rf6Var22 != null) {
                }
                eibVar.r1 = z;
                eibVar.s1 = a2;
                eibVar.t1 = z2;
                eibVar.x1 = m;
                View[] viewPages22 = eibVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof zhb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof zhb) {
                }
                eibVar.J1 = new ms6(ud8Var, eibVar, (byte) 29);
                eibVar.show();
            case 1:
                zd8 zd8Var2 = ud8Var.x;
                ud8 ud8Var3 = zd8Var2.T0;
                if (ud8Var3 != null) {
                    ud8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e83Var, zd8Var2.getContext());
                String M0 = jh6.M0(2131748544, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131748545, null);
                alertDialog$Builder.j(jh6.M0(2131748546, null), new ld8(ud8Var, ukbVar, (byte) 0));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                zd8 zd8Var3 = ud8Var.x;
                ukbVar.k1 = true;
                ukbVar.U();
                int i = zd8Var3.c2;
                Context context = zd8Var3.getContext();
                TL_stories.StoryItem storyItem3 = zd8Var3.o1.a;
                fd8 fd8Var = zd8Var3.C0;
                e83 e83Var2 = this.c;
                m41 m41Var = new m41(fd8Var, e83Var2);
                vn7 vn7Var = new vn7(ukbVar, (byte) 12);
                int i2 = kj9.r1;
                kj9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), m41Var, e83Var2, new byte[0], null, vn7Var);
                ud8 ud8Var4 = zd8Var3.T0;
                if (ud8Var4 != null) {
                    ud8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rd8(ud8 ud8Var, e83 e83Var, ukb ukbVar, byte b) {
        this.a = b;
        this.b = ud8Var;
        this.c = e83Var;
        this.d = ukbVar;
    }
}
