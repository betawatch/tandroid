// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class lg8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og8 b;
    public final /* synthetic */ y73 c;
    public final /* synthetic */ lmb d;

    public /* synthetic */ lg8(og8 og8Var, lmb lmbVar, y73 y73Var) {
        this.a = (byte) 2;
        this.b = og8Var;
        this.d = lmbVar;
        this.c = y73Var;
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
        y73 y73Var = this.c;
        lmb lmbVar = this.d;
        og8 og8Var = this.b;
        switch (b) {
            case 0:
                tg8 tg8Var = og8Var.x;
                og8 og8Var2 = tg8Var.X0;
                sg8 sg8Var = tg8Var.s1;
                if (og8Var2 != null) {
                    og8Var2.a();
                }
                xjb xjbVar = new xjb(tg8Var.getContext(), 86400, y73Var);
                xjbVar.L0();
                xjbVar.M0(mk7.w1(tg8Var.g2).n1(tg8Var.f1));
                xjbVar.E1 = true;
                View[] viewPages = xjbVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof sjb) {
                    sjb sjbVar = (sjb) view4;
                    sjbVar.b(sjbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof sjb) {
                    sjb sjbVar2 = (sjb) view5;
                    sjbVar2.b(sjbVar2.a);
                }
                xjbVar.A0(false);
                xjbVar.J0(1);
                xjbVar.H0(false);
                wg6 wg6Var = lmbVar.E0;
                if (wg6Var != null) {
                    r3c r3cVar = wg6Var.s;
                    if (r3cVar == null ? true : r3cVar.messages_enabled) {
                        z = true;
                        boolean a = sg8Var.a();
                        TL_stories.StoryItem storyItem = sg8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        wg6 wg6Var2 = lmbVar.E0;
                        int m = wg6Var2 != null ? 0 : (int) wg6Var2.m();
                        xjbVar.u1 = z;
                        xjbVar.v1 = a;
                        xjbVar.w1 = z2;
                        xjbVar.A1 = m;
                        View[] viewPages2 = xjbVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof sjb) {
                            sjb sjbVar3 = (sjb) view2;
                            sjbVar3.b(sjbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof sjb) {
                            sjb sjbVar4 = (sjb) view3;
                            sjbVar4.b(sjbVar4.a);
                        }
                        xjbVar.M1 = new ve8(og8Var, xjbVar, (byte) 4);
                        xjbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = sg8Var.a();
                TL_stories.StoryItem storyItem2 = sg8Var.a;
                if (storyItem2 == null) {
                }
                wg6 wg6Var22 = lmbVar.E0;
                if (wg6Var22 != null) {
                }
                xjbVar.u1 = z;
                xjbVar.v1 = a2;
                xjbVar.w1 = z2;
                xjbVar.A1 = m;
                View[] viewPages22 = xjbVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof sjb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof sjb) {
                }
                xjbVar.M1 = new ve8(og8Var, xjbVar, (byte) 4);
                xjbVar.show();
            case 1:
                tg8 tg8Var2 = og8Var.x;
                og8 og8Var3 = tg8Var2.X0;
                if (og8Var3 != null) {
                    og8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y73Var, tg8Var2.getContext());
                String M0 = fj6.M0(2131748453, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131748454, null);
                alertDialog$Builder.j(fj6.M0(2131748455, null), new ve8(og8Var, lmbVar, (byte) 5));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                tg8 tg8Var3 = og8Var.x;
                lmbVar.n1 = true;
                lmbVar.U();
                int i = tg8Var3.g2;
                Context context = tg8Var3.getContext();
                TL_stories.StoryItem storyItem3 = tg8Var3.s1.a;
                ag8 ag8Var = tg8Var3.G0;
                y73 y73Var2 = this.c;
                v41 v41Var = new v41(ag8Var, y73Var2);
                mc7 mc7Var = new mc7(lmbVar, (byte) 14);
                int i2 = ml9.u1;
                ml9.z0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), v41Var, y73Var2, new byte[0], null, mc7Var);
                og8 og8Var4 = tg8Var3.X0;
                if (og8Var4 != null) {
                    og8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lg8(og8 og8Var, y73 y73Var, lmb lmbVar, byte b) {
        this.a = b;
        this.b = og8Var;
        this.c = y73Var;
        this.d = lmbVar;
    }
}
