// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r88 b;
    public final /* synthetic */ f73 c;
    public final /* synthetic */ lfb d;

    public /* synthetic */ o88(r88 r88Var, lfb lfbVar, f73 f73Var) {
        this.a = (byte) 2;
        this.b = r88Var;
        this.d = lfbVar;
        this.c = f73Var;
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
        f73 f73Var = this.c;
        lfb lfbVar = this.d;
        r88 r88Var = this.b;
        switch (b) {
            case 0:
                x88 x88Var = r88Var.x;
                r88 r88Var2 = x88Var.j1;
                w88 w88Var = x88Var.E1;
                if (r88Var2 != null) {
                    r88Var2.a();
                }
                wcb wcbVar = new wcb(x88Var.getContext(), 86400, f73Var);
                wcbVar.Q0();
                wcbVar.R0(ye7.t1(x88Var.s2).k1(x88Var.r1));
                wcbVar.F1 = true;
                View[] viewPages = wcbVar.l1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof rcb) {
                    rcb rcbVar = (rcb) view4;
                    rcbVar.b(rcbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof rcb) {
                    rcb rcbVar2 = (rcb) view5;
                    rcbVar2.b(rcbVar2.a);
                }
                wcbVar.F0(false);
                wcbVar.O0(1);
                wcbVar.M0(false);
                wb6 wb6Var = lfbVar.B0;
                if (wb6Var != null) {
                    TLRPC.GroupCall groupCall = wb6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = w88Var.a();
                        TL_stories.StoryItem storyItem = w88Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        wb6 wb6Var2 = lfbVar.B0;
                        int m = wb6Var2 != null ? 0 : (int) wb6Var2.m();
                        wcbVar.v1 = z;
                        wcbVar.w1 = a;
                        wcbVar.x1 = z2;
                        wcbVar.B1 = m;
                        View[] viewPages2 = wcbVar.l1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof rcb) {
                            rcb rcbVar3 = (rcb) view2;
                            rcbVar3.b(rcbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof rcb) {
                            rcb rcbVar4 = (rcb) view3;
                            rcbVar4.b(rcbVar4.a);
                        }
                        wcbVar.N1 = new qo6(r88Var, wcbVar, (byte) 28);
                        wcbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = w88Var.a();
                TL_stories.StoryItem storyItem2 = w88Var.a;
                if (storyItem2 == null) {
                }
                wb6 wb6Var22 = lfbVar.B0;
                if (wb6Var22 != null) {
                }
                wcbVar.v1 = z;
                wcbVar.w1 = a2;
                wcbVar.x1 = z2;
                wcbVar.B1 = m;
                View[] viewPages22 = wcbVar.l1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof rcb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof rcb) {
                }
                wcbVar.N1 = new qo6(r88Var, wcbVar, (byte) 28);
                wcbVar.show();
            case 1:
                x88 x88Var2 = r88Var.x;
                r88 r88Var3 = x88Var2.j1;
                if (r88Var3 != null) {
                    r88Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f73Var, x88Var2.getContext());
                String M0 = nd6.M0(2131748539, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131748540, null);
                alertDialog$Builder.j(nd6.M0(2131748541, null), new qo6(r88Var, lfbVar, (byte) 29));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                x88 x88Var3 = r88Var.x;
                lfbVar.k1 = true;
                lfbVar.U();
                int i = x88Var3.s2;
                Context context = x88Var3.getContext();
                TL_stories.StoryItem storyItem3 = x88Var3.E1.a;
                c88 c88Var = x88Var3.S0;
                f73 f73Var2 = this.c;
                d41 d41Var = new d41(c88Var, f73Var2);
                nk7 nk7Var = new nk7(lfbVar, (byte) 13);
                int i2 = he9.v1;
                he9.E0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), d41Var, f73Var2, new byte[0], null, nk7Var);
                r88 r88Var4 = x88Var3.j1;
                if (r88Var4 != null) {
                    r88Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o88(r88 r88Var, f73 f73Var, lfb lfbVar, byte b) {
        this.a = b;
        this.b = r88Var;
        this.c = f73Var;
        this.d = lfbVar;
    }
}
