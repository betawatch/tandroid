// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fb8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib8 b;
    public final /* synthetic */ x73 c;
    public final /* synthetic */ hib d;

    public /* synthetic */ fb8(ib8 ib8Var, hib hibVar, x73 x73Var) {
        this.a = (byte) 2;
        this.b = ib8Var;
        this.d = hibVar;
        this.c = x73Var;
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
        x73 x73Var = this.c;
        hib hibVar = this.d;
        ib8 ib8Var = this.b;
        switch (b) {
            case 0:
                ob8 ob8Var = ib8Var.x;
                ib8 ib8Var2 = ob8Var.n1;
                nb8 nb8Var = ob8Var.I1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                }
                sfb sfbVar = new sfb(ob8Var.getContext(), 86400, x73Var);
                sfbVar.K0();
                sfbVar.L0(ah7.s1(ob8Var.w2).j1(ob8Var.v1));
                sfbVar.B1 = true;
                View[] viewPages = sfbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof nfb) {
                    nfb nfbVar = (nfb) view4;
                    nfbVar.b(nfbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof nfb) {
                    nfb nfbVar2 = (nfb) view5;
                    nfbVar2.b(nfbVar2.a);
                }
                sfbVar.z0(false);
                sfbVar.I0(1);
                sfbVar.G0(false);
                yd6 yd6Var = hibVar.B0;
                if (yd6Var != null) {
                    TLRPC.GroupCall groupCall = yd6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = nb8Var.a();
                        TL_stories.StoryItem storyItem = nb8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        yd6 yd6Var2 = hibVar.B0;
                        int m = yd6Var2 != null ? 0 : (int) yd6Var2.m();
                        sfbVar.r1 = z;
                        sfbVar.s1 = a;
                        sfbVar.t1 = z2;
                        sfbVar.x1 = m;
                        View[] viewPages2 = sfbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof nfb) {
                            nfb nfbVar3 = (nfb) view2;
                            nfbVar3.b(nfbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof nfb) {
                            nfb nfbVar4 = (nfb) view3;
                            nfbVar4.b(nfbVar4.a);
                        }
                        sfbVar.J1 = new rq6(ib8Var, sfbVar, (byte) 28);
                        sfbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = nb8Var.a();
                TL_stories.StoryItem storyItem2 = nb8Var.a;
                if (storyItem2 == null) {
                }
                yd6 yd6Var22 = hibVar.B0;
                if (yd6Var22 != null) {
                }
                sfbVar.r1 = z;
                sfbVar.s1 = a2;
                sfbVar.t1 = z2;
                sfbVar.x1 = m;
                View[] viewPages22 = sfbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof nfb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof nfb) {
                }
                sfbVar.J1 = new rq6(ib8Var, sfbVar, (byte) 28);
                sfbVar.show();
            case 1:
                ob8 ob8Var2 = ib8Var.x;
                ib8 ib8Var3 = ob8Var2.n1;
                if (ib8Var3 != null) {
                    ib8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x73Var, ob8Var2.getContext());
                String M0 = qf6.M0(2131748560, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131748561, null);
                alertDialog$Builder.j(qf6.M0(2131748562, null), new rq6(ib8Var, hibVar, (byte) 29));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                ob8 ob8Var3 = ib8Var.x;
                hibVar.k1 = true;
                hibVar.U();
                int i = ob8Var3.w2;
                Context context = ob8Var3.getContext();
                TL_stories.StoryItem storyItem3 = ob8Var3.I1.a;
                ta8 ta8Var = ob8Var3.W0;
                x73 x73Var2 = this.c;
                c41 c41Var = new c41(ta8Var, x73Var2);
                lm7 lm7Var = new lm7(hibVar, (byte) 13);
                int i2 = yg9.r1;
                yg9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), c41Var, x73Var2, new byte[0], null, lm7Var);
                ib8 ib8Var4 = ob8Var3.n1;
                if (ib8Var4 != null) {
                    ib8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fb8(ib8 ib8Var, x73 x73Var, hib hibVar, byte b) {
        this.a = b;
        this.b = ib8Var;
        this.c = x73Var;
        this.d = hibVar;
    }
}
