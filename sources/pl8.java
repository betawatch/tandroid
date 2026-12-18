// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl8 b;
    public final /* synthetic */ y93 c;
    public final /* synthetic */ kub d;

    public /* synthetic */ pl8(sl8 sl8Var, kub kubVar, y93 y93Var) {
        this.a = (byte) 2;
        this.b = sl8Var;
        this.d = kubVar;
        this.c = y93Var;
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
        y93 y93Var = this.c;
        kub kubVar = this.d;
        sl8 sl8Var = this.b;
        switch (b) {
            case 0:
                xl8 xl8Var = sl8Var.x;
                sl8 sl8Var2 = xl8Var.X0;
                wl8 wl8Var = xl8Var.s1;
                if (sl8Var2 != null) {
                    sl8Var2.a();
                }
                urb urbVar = new urb(xl8Var.getContext(), 86400, y93Var);
                urbVar.K0();
                urbVar.L0(ep7.s1(xl8Var.g2).j1(xl8Var.f1));
                urbVar.E1 = true;
                View[] viewPages = urbVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof prb) {
                    prb prbVar = (prb) view4;
                    prbVar.b(prbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof prb) {
                    prb prbVar2 = (prb) view5;
                    prbVar2.b(prbVar2.a);
                }
                urbVar.y0(false);
                urbVar.I0(1);
                urbVar.G0(false);
                wl6 wl6Var = kubVar.E0;
                if (wl6Var != null) {
                    TLRPC.GroupCall groupCall = wl6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = wl8Var.a();
                        TL_stories.StoryItem storyItem = wl8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        wl6 wl6Var2 = kubVar.E0;
                        int m = wl6Var2 != null ? 0 : (int) wl6Var2.m();
                        urbVar.u1 = z;
                        urbVar.v1 = a;
                        urbVar.w1 = z2;
                        urbVar.A1 = m;
                        View[] viewPages2 = urbVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof prb) {
                            prb prbVar3 = (prb) view2;
                            prbVar3.b(prbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof prb) {
                            prb prbVar4 = (prb) view3;
                            prbVar4.b(prbVar4.a);
                        }
                        urbVar.M1 = new kk8(sl8Var, urbVar, (byte) 1);
                        urbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = wl8Var.a();
                TL_stories.StoryItem storyItem2 = wl8Var.a;
                if (storyItem2 == null) {
                }
                wl6 wl6Var22 = kubVar.E0;
                if (wl6Var22 != null) {
                }
                urbVar.u1 = z;
                urbVar.v1 = a2;
                urbVar.w1 = z2;
                urbVar.A1 = m;
                View[] viewPages22 = urbVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof prb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof prb) {
                }
                urbVar.M1 = new kk8(sl8Var, urbVar, (byte) 1);
                urbVar.show();
            case 1:
                xl8 xl8Var2 = sl8Var.x;
                sl8 sl8Var3 = xl8Var2.X0;
                if (sl8Var3 != null) {
                    sl8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y93Var, xl8Var2.getContext());
                String M0 = on6.M0(2131748499, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131748500, null);
                alertDialog$Builder.j(on6.M0(2131748501, null), new kk8(sl8Var, kubVar, (byte) 2));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                xl8 xl8Var3 = sl8Var.x;
                kubVar.n1 = true;
                kubVar.U();
                int i = xl8Var3.g2;
                Context context = xl8Var3.getContext();
                TL_stories.StoryItem storyItem3 = xl8Var3.s1.a;
                el8 el8Var = xl8Var3.G0;
                y93 y93Var2 = this.c;
                d51 d51Var = new d51(el8Var, y93Var2);
                hi7 hi7Var = new hi7(kubVar, (byte) 13);
                int i2 = or9.u1;
                or9.x0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), d51Var, y93Var2, new byte[0], null, hi7Var);
                sl8 sl8Var4 = xl8Var3.X0;
                if (sl8Var4 != null) {
                    sl8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pl8(sl8 sl8Var, y93 y93Var, kub kubVar, byte b) {
        this.a = b;
        this.b = sl8Var;
        this.c = y93Var;
        this.d = kubVar;
    }
}
