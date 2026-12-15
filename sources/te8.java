// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class te8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we8 b;
    public final /* synthetic */ s83 c;
    public final /* synthetic */ gmb d;

    public /* synthetic */ te8(we8 we8Var, gmb gmbVar, s83 s83Var) {
        this.a = (byte) 2;
        this.b = we8Var;
        this.d = gmbVar;
        this.c = s83Var;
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
        s83 s83Var = this.c;
        gmb gmbVar = this.d;
        we8 we8Var = this.b;
        switch (b) {
            case 0:
                bf8 bf8Var = we8Var.x;
                we8 we8Var2 = bf8Var.U0;
                af8 af8Var = bf8Var.p1;
                if (we8Var2 != null) {
                    we8Var2.a();
                }
                rjb rjbVar = new rjb(bf8Var.getContext(), 86400, s83Var);
                rjbVar.K0();
                rjbVar.L0(ij7.s1(bf8Var.d2).j1(bf8Var.c1));
                rjbVar.B1 = true;
                View[] viewPages = rjbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof ljb) {
                    ljb ljbVar = (ljb) view4;
                    ljbVar.b(ljbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof ljb) {
                    ljb ljbVar2 = (ljb) view5;
                    ljbVar2.b(ljbVar2.a);
                }
                rjbVar.z0(false);
                rjbVar.I0(1);
                rjbVar.G0(false);
                ng6 ng6Var = gmbVar.B0;
                if (ng6Var != null) {
                    TLRPC.GroupCall groupCall = ng6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = af8Var.a();
                        TL_stories.StoryItem storyItem = af8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        ng6 ng6Var2 = gmbVar.B0;
                        int m = ng6Var2 != null ? 0 : (int) ng6Var2.m();
                        rjbVar.r1 = z;
                        rjbVar.s1 = a;
                        rjbVar.t1 = z2;
                        rjbVar.x1 = m;
                        View[] viewPages2 = rjbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof ljb) {
                            ljb ljbVar3 = (ljb) view2;
                            ljbVar3.b(ljbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof ljb) {
                            ljb ljbVar4 = (ljb) view3;
                            ljbVar4.b(ljbVar4.a);
                        }
                        rjbVar.J1 = new me8(we8Var, rjbVar, (byte) 0);
                        rjbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = af8Var.a();
                TL_stories.StoryItem storyItem2 = af8Var.a;
                if (storyItem2 == null) {
                }
                ng6 ng6Var22 = gmbVar.B0;
                if (ng6Var22 != null) {
                }
                rjbVar.r1 = z;
                rjbVar.s1 = a2;
                rjbVar.t1 = z2;
                rjbVar.x1 = m;
                View[] viewPages22 = rjbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof ljb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof ljb) {
                }
                rjbVar.J1 = new me8(we8Var, rjbVar, (byte) 0);
                rjbVar.show();
            case 1:
                bf8 bf8Var2 = we8Var.x;
                we8 we8Var3 = bf8Var2.U0;
                if (we8Var3 != null) {
                    we8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s83Var, bf8Var2.getContext());
                String M0 = fi6.M0(2131748535, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131748536, null);
                alertDialog$Builder.j(fi6.M0(2131748537, null), new me8(we8Var, gmbVar, (byte) 1));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                bf8 bf8Var3 = we8Var.x;
                gmbVar.k1 = true;
                gmbVar.U();
                int i = bf8Var3.d2;
                Context context = bf8Var3.getContext();
                TL_stories.StoryItem storyItem3 = bf8Var3.p1.a;
                he8 he8Var = bf8Var3.D0;
                s83 s83Var2 = this.c;
                m41 m41Var = new m41(he8Var, s83Var2);
                lc7 lc7Var = new lc7(gmbVar, (byte) 13);
                int i2 = lk9.r1;
                lk9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), m41Var, s83Var2, new byte[0], null, lc7Var);
                we8 we8Var4 = bf8Var3.U0;
                if (we8Var4 != null) {
                    we8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ te8(we8 we8Var, s83 s83Var, gmb gmbVar, byte b) {
        this.a = b;
        this.b = we8Var;
        this.c = s83Var;
        this.d = gmbVar;
    }
}
