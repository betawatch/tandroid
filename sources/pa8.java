// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pa8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa8 b;
    public final /* synthetic */ d73 c;
    public final /* synthetic */ ohb d;

    public /* synthetic */ pa8(sa8 sa8Var, ohb ohbVar, d73 d73Var) {
        this.a = (byte) 2;
        this.b = sa8Var;
        this.d = ohbVar;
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
        ohb ohbVar = this.d;
        sa8 sa8Var = this.b;
        switch (b) {
            case 0:
                ya8 ya8Var = sa8Var.x;
                sa8 sa8Var2 = ya8Var.j1;
                xa8 xa8Var = ya8Var.E1;
                if (sa8Var2 != null) {
                    sa8Var2.a();
                }
                zeb zebVar = new zeb(ya8Var.getContext(), 86400, d73Var);
                zebVar.K0();
                zebVar.L0(fg7.s1(ya8Var.s2).j1(ya8Var.r1));
                zebVar.B1 = true;
                View[] viewPages = zebVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof ueb) {
                    ueb uebVar = (ueb) view4;
                    uebVar.b(uebVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof ueb) {
                    ueb uebVar2 = (ueb) view5;
                    uebVar2.b(uebVar2.a);
                }
                zebVar.z0(false);
                zebVar.I0(1);
                zebVar.G0(false);
                cd6 cd6Var = ohbVar.B0;
                if (cd6Var != null) {
                    TLRPC.GroupCall groupCall = cd6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = xa8Var.a();
                        TL_stories.StoryItem storyItem = xa8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        cd6 cd6Var2 = ohbVar.B0;
                        int m = cd6Var2 != null ? 0 : (int) cd6Var2.m();
                        zebVar.r1 = z;
                        zebVar.s1 = a;
                        zebVar.t1 = z2;
                        zebVar.x1 = m;
                        View[] viewPages2 = zebVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof ueb) {
                            ueb uebVar3 = (ueb) view2;
                            uebVar3.b(uebVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof ueb) {
                            ueb uebVar4 = (ueb) view3;
                            uebVar4.b(uebVar4.a);
                        }
                        zebVar.J1 = new wp6(sa8Var, zebVar, (byte) 28);
                        zebVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = xa8Var.a();
                TL_stories.StoryItem storyItem2 = xa8Var.a;
                if (storyItem2 == null) {
                }
                cd6 cd6Var22 = ohbVar.B0;
                if (cd6Var22 != null) {
                }
                zebVar.r1 = z;
                zebVar.s1 = a2;
                zebVar.t1 = z2;
                zebVar.x1 = m;
                View[] viewPages22 = zebVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof ueb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof ueb) {
                }
                zebVar.J1 = new wp6(sa8Var, zebVar, (byte) 28);
                zebVar.show();
            case 1:
                ya8 ya8Var2 = sa8Var.x;
                sa8 sa8Var3 = ya8Var2.j1;
                if (sa8Var3 != null) {
                    sa8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d73Var, ya8Var2.getContext());
                String M0 = ue6.M0(2131748563, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131748564, null);
                alertDialog$Builder.j(ue6.M0(2131748565, null), new wp6(sa8Var, ohbVar, (byte) 29));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                ya8 ya8Var3 = sa8Var.x;
                ohbVar.k1 = true;
                ohbVar.U();
                int i = ya8Var3.s2;
                Context context = ya8Var3.getContext();
                TL_stories.StoryItem storyItem3 = ya8Var3.E1.a;
                da8 da8Var = ya8Var3.S0;
                d73 d73Var2 = this.c;
                p31 p31Var = new p31(da8Var, d73Var2);
                vl7 vl7Var = new vl7(ohbVar, (byte) 13);
                int i2 = ig9.r1;
                ig9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), p31Var, d73Var2, new byte[0], null, vl7Var);
                sa8 sa8Var4 = ya8Var3.j1;
                if (sa8Var4 != null) {
                    sa8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pa8(sa8 sa8Var, d73 d73Var, ohb ohbVar, byte b) {
        this.a = b;
        this.b = sa8Var;
        this.c = d73Var;
        this.d = ohbVar;
    }
}
