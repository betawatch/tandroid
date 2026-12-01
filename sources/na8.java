// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class na8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra8 b;
    public final /* synthetic */ d73 c;
    public final /* synthetic */ nhb d;

    public /* synthetic */ na8(ra8 ra8Var, nhb nhbVar, d73 d73Var) {
        this.a = (byte) 2;
        this.b = ra8Var;
        this.d = nhbVar;
        this.c = d73Var;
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
        d73 d73Var = this.c;
        nhb nhbVar = this.d;
        ra8 ra8Var = this.b;
        switch (b) {
            case 0:
                xa8 xa8Var = ra8Var.x;
                ra8 ra8Var2 = xa8Var.j1;
                wa8 wa8Var = xa8Var.E1;
                if (ra8Var2 != null) {
                    ra8Var2.a();
                }
                yeb yebVar = new yeb(xa8Var.getContext(), 86400, d73Var);
                yebVar.K0();
                yebVar.L0(fg7.s1(xa8Var.s2).j1(xa8Var.r1));
                yebVar.B1 = true;
                View[] viewPages = yebVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof teb) {
                    teb tebVar = (teb) view4;
                    tebVar.b(tebVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof teb) {
                    teb tebVar2 = (teb) view5;
                    tebVar2.b(tebVar2.a);
                }
                yebVar.z0(false);
                yebVar.I0(1);
                yebVar.G0(false);
                dd6 dd6Var = nhbVar.B0;
                if (dd6Var != null) {
                    TLRPC.GroupCall groupCall = dd6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = wa8Var.a();
                        TL_stories.StoryItem storyItem = wa8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        dd6 dd6Var2 = nhbVar.B0;
                        int m = dd6Var2 != null ? 0 : (int) dd6Var2.m();
                        yebVar.r1 = z;
                        yebVar.s1 = a;
                        yebVar.t1 = z2;
                        yebVar.x1 = m;
                        View[] viewPages2 = yebVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof teb) {
                            teb tebVar3 = (teb) view2;
                            tebVar3.b(tebVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof teb) {
                            teb tebVar4 = (teb) view3;
                            tebVar4.b(tebVar4.a);
                        }
                        yebVar.J1 = new xp6(ra8Var, yebVar, (byte) 28);
                        yebVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = wa8Var.a();
                TL_stories.StoryItem storyItem2 = wa8Var.a;
                if (storyItem2 == null) {
                }
                dd6 dd6Var22 = nhbVar.B0;
                if (dd6Var22 != null) {
                }
                yebVar.r1 = z;
                yebVar.s1 = a2;
                yebVar.t1 = z2;
                yebVar.x1 = m;
                View[] viewPages22 = yebVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof teb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof teb) {
                }
                yebVar.J1 = new xp6(ra8Var, yebVar, (byte) 28);
                yebVar.show();
            case 1:
                xa8 xa8Var2 = ra8Var.x;
                ra8 ra8Var3 = xa8Var2.j1;
                if (ra8Var3 != null) {
                    ra8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d73Var, xa8Var2.getContext());
                String M0 = ve6.M0(2131748563, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131748564, null);
                alertDialog$Builder.j(ve6.M0(2131748565, null), new xp6(ra8Var, nhbVar, (byte) 29));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                xa8 xa8Var3 = ra8Var.x;
                nhbVar.k1 = true;
                nhbVar.U();
                int i = xa8Var3.s2;
                Context context = xa8Var3.getContext();
                TL_stories.StoryItem storyItem3 = xa8Var3.E1.a;
                ca8 ca8Var = xa8Var3.S0;
                d73 d73Var2 = this.c;
                p31 p31Var = new p31(ca8Var, d73Var2);
                vl7 vl7Var = new vl7(nhbVar, (byte) 13);
                int i2 = ig9.r1;
                ig9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), p31Var, d73Var2, new byte[0], null, vl7Var);
                ra8 ra8Var4 = xa8Var3.j1;
                if (ra8Var4 != null) {
                    ra8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ na8(ra8 ra8Var, d73 d73Var, nhb nhbVar, byte b) {
        this.a = b;
        this.b = ra8Var;
        this.c = d73Var;
        this.d = nhbVar;
    }
}
