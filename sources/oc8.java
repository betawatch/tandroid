// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oc8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc8 b;
    public final /* synthetic */ w73 c;
    public final /* synthetic */ ujb d;

    public /* synthetic */ oc8(rc8 rc8Var, ujb ujbVar, w73 w73Var) {
        this.a = (byte) 2;
        this.b = rc8Var;
        this.d = ujbVar;
        this.c = w73Var;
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
        w73 w73Var = this.c;
        ujb ujbVar = this.d;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                wc8 wc8Var = rc8Var.x;
                rc8 rc8Var2 = wc8Var.n1;
                vc8 vc8Var = wc8Var.I1;
                if (rc8Var2 != null) {
                    rc8Var2.a();
                }
                fhb fhbVar = new fhb(wc8Var.getContext(), 86400, w73Var);
                fhbVar.K0();
                fhbVar.L0(kh7.s1(wc8Var.w2).j1(wc8Var.v1));
                fhbVar.B1 = true;
                View[] viewPages = fhbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof ahb) {
                    ahb ahbVar = (ahb) view4;
                    ahbVar.b(ahbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof ahb) {
                    ahb ahbVar2 = (ahb) view5;
                    ahbVar2.b(ahbVar2.a);
                }
                fhbVar.z0(false);
                fhbVar.I0(1);
                fhbVar.G0(false);
                ie6 ie6Var = ujbVar.B0;
                if (ie6Var != null) {
                    TLRPC.GroupCall groupCall = ie6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = vc8Var.a();
                        TL_stories.StoryItem storyItem = vc8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        ie6 ie6Var2 = ujbVar.B0;
                        int m = ie6Var2 != null ? 0 : (int) ie6Var2.m();
                        fhbVar.r1 = z;
                        fhbVar.s1 = a;
                        fhbVar.t1 = z2;
                        fhbVar.x1 = m;
                        View[] viewPages2 = fhbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof ahb) {
                            ahb ahbVar3 = (ahb) view2;
                            ahbVar3.b(ahbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof ahb) {
                            ahb ahbVar4 = (ahb) view3;
                            ahbVar4.b(ahbVar4.a);
                        }
                        fhbVar.J1 = new cr6(rc8Var, fhbVar, (byte) 28);
                        fhbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = vc8Var.a();
                TL_stories.StoryItem storyItem2 = vc8Var.a;
                if (storyItem2 == null) {
                }
                ie6 ie6Var22 = ujbVar.B0;
                if (ie6Var22 != null) {
                }
                fhbVar.r1 = z;
                fhbVar.s1 = a2;
                fhbVar.t1 = z2;
                fhbVar.x1 = m;
                View[] viewPages22 = fhbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof ahb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof ahb) {
                }
                fhbVar.J1 = new cr6(rc8Var, fhbVar, (byte) 28);
                fhbVar.show();
            case 1:
                wc8 wc8Var2 = rc8Var.x;
                rc8 rc8Var3 = wc8Var2.n1;
                if (rc8Var3 != null) {
                    rc8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w73Var, wc8Var2.getContext());
                String M0 = ag6.M0(2131748560, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131748561, null);
                alertDialog$Builder.j(ag6.M0(2131748562, null), new cr6(rc8Var, ujbVar, (byte) 29));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                wc8 wc8Var3 = rc8Var.x;
                ujbVar.k1 = true;
                ujbVar.U();
                int i = wc8Var3.w2;
                Context context = wc8Var3.getContext();
                TL_stories.StoryItem storyItem3 = wc8Var3.I1.a;
                dc8 dc8Var = wc8Var3.W0;
                w73 w73Var2 = this.c;
                c41 c41Var = new c41(dc8Var, w73Var2);
                wm7 wm7Var = new wm7(ujbVar, (byte) 12);
                int i2 = di9.r1;
                di9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), c41Var, w73Var2, new byte[0], null, wm7Var);
                rc8 rc8Var4 = wc8Var3.n1;
                if (rc8Var4 != null) {
                    rc8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oc8(rc8 rc8Var, w73 w73Var, ujb ujbVar, byte b) {
        this.a = b;
        this.b = rc8Var;
        this.c = w73Var;
        this.d = ujbVar;
    }
}
