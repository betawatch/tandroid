// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ng8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg8 b;
    public final /* synthetic */ n83 c;
    public final /* synthetic */ qob d;

    public /* synthetic */ ng8(qg8 qg8Var, qob qobVar, n83 n83Var) {
        this.a = (byte) 2;
        this.b = qg8Var;
        this.d = qobVar;
        this.c = n83Var;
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
        n83 n83Var = this.c;
        qob qobVar = this.d;
        qg8 qg8Var = this.b;
        switch (b) {
            case 0:
                vg8 vg8Var = qg8Var.x;
                qg8 qg8Var2 = vg8Var.U0;
                ug8 ug8Var = vg8Var.p1;
                if (qg8Var2 != null) {
                    qg8Var2.a();
                }
                bmb bmbVar = new bmb(vg8Var.getContext(), 86400, n83Var);
                bmbVar.L0();
                bmbVar.M0(pk7.u1(vg8Var.d2).l1(vg8Var.c1));
                bmbVar.B1 = true;
                View[] viewPages = bmbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof vlb) {
                    vlb vlbVar = (vlb) view4;
                    vlbVar.b(vlbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof vlb) {
                    vlb vlbVar2 = (vlb) view5;
                    vlbVar2.b(vlbVar2.a);
                }
                bmbVar.A0(false);
                bmbVar.J0(1);
                bmbVar.H0(false);
                eh6 eh6Var = qobVar.B0;
                if (eh6Var != null) {
                    TLRPC.GroupCall groupCall = eh6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = ug8Var.a();
                        TL_stories.StoryItem storyItem = ug8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        eh6 eh6Var2 = qobVar.B0;
                        int m = eh6Var2 != null ? 0 : (int) eh6Var2.m();
                        bmbVar.r1 = z;
                        bmbVar.s1 = a;
                        bmbVar.t1 = z2;
                        bmbVar.x1 = m;
                        View[] viewPages2 = bmbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof vlb) {
                            vlb vlbVar3 = (vlb) view2;
                            vlbVar3.b(vlbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof vlb) {
                            vlb vlbVar4 = (vlb) view3;
                            vlbVar4.b(vlbVar4.a);
                        }
                        bmbVar.J1 = new if8(qg8Var, bmbVar, (byte) 1);
                        bmbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = ug8Var.a();
                TL_stories.StoryItem storyItem2 = ug8Var.a;
                if (storyItem2 == null) {
                }
                eh6 eh6Var22 = qobVar.B0;
                if (eh6Var22 != null) {
                }
                bmbVar.r1 = z;
                bmbVar.s1 = a2;
                bmbVar.t1 = z2;
                bmbVar.x1 = m;
                View[] viewPages22 = bmbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof vlb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof vlb) {
                }
                bmbVar.J1 = new if8(qg8Var, bmbVar, (byte) 1);
                bmbVar.show();
            case 1:
                vg8 vg8Var2 = qg8Var.x;
                qg8 qg8Var3 = vg8Var2.U0;
                if (qg8Var3 != null) {
                    qg8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n83Var, vg8Var2.getContext());
                String M0 = wi6.M0(2131748486, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131748487, null);
                alertDialog$Builder.j(wi6.M0(2131748488, null), new if8(qg8Var, qobVar, (byte) 2));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                vg8 vg8Var3 = qg8Var.x;
                qobVar.k1 = true;
                qobVar.U();
                int i = vg8Var3.d2;
                Context context = vg8Var3.getContext();
                TL_stories.StoryItem storyItem3 = vg8Var3.p1.a;
                cg8 cg8Var = vg8Var3.D0;
                n83 n83Var2 = this.c;
                j41 j41Var = new j41(cg8Var, n83Var2);
                qc7 qc7Var = new qc7(qobVar, (byte) 14);
                int i2 = mm9.r1;
                mm9.z0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), j41Var, n83Var2, new byte[0], null, qc7Var);
                qg8 qg8Var4 = vg8Var3.U0;
                if (qg8Var4 != null) {
                    qg8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ng8(qg8 qg8Var, n83 n83Var, qob qobVar, byte b) {
        this.a = b;
        this.b = qg8Var;
        this.c = n83Var;
        this.d = qobVar;
    }
}
