// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e88 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h88 b;
    public final /* synthetic */ g63 c;
    public final /* synthetic */ cfb d;

    public /* synthetic */ e88(h88 h88Var, cfb cfbVar, g63 g63Var) {
        this.a = (byte) 2;
        this.b = h88Var;
        this.d = cfbVar;
        this.c = g63Var;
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
        g63 g63Var = this.c;
        cfb cfbVar = this.d;
        h88 h88Var = this.b;
        switch (b) {
            case 0:
                m88 m88Var = h88Var.x;
                h88 h88Var2 = m88Var.d1;
                l88 l88Var = m88Var.y1;
                if (h88Var2 != null) {
                    h88Var2.a();
                }
                ocb ocbVar = new ocb(m88Var.getContext(), 86400, g63Var);
                ocbVar.Q0();
                ocbVar.R0(ce7.s1(m88Var.m2).j1(m88Var.l1));
                ocbVar.F1 = true;
                View[] viewPages = ocbVar.l1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof jcb) {
                    jcb jcbVar = (jcb) view4;
                    jcbVar.b(jcbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof jcb) {
                    jcb jcbVar2 = (jcb) view5;
                    jcbVar2.b(jcbVar2.a);
                }
                ocbVar.F0(false);
                ocbVar.O0(1);
                ocbVar.M0(false);
                ab6 ab6Var = cfbVar.B0;
                if (ab6Var != null) {
                    TLRPC.GroupCall groupCall = ab6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = l88Var.a();
                        TL_stories.StoryItem storyItem = l88Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        ab6 ab6Var2 = cfbVar.B0;
                        int m = ab6Var2 != null ? 0 : (int) ab6Var2.m();
                        ocbVar.v1 = z;
                        ocbVar.w1 = a;
                        ocbVar.x1 = z2;
                        ocbVar.B1 = m;
                        View[] viewPages2 = ocbVar.l1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof jcb) {
                            jcb jcbVar3 = (jcb) view2;
                            jcbVar3.b(jcbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof jcb) {
                            jcb jcbVar4 = (jcb) view3;
                            jcbVar4.b(jcbVar4.a);
                        }
                        ocbVar.N1 = new wn6(h88Var, ocbVar, (byte) 28);
                        ocbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = l88Var.a();
                TL_stories.StoryItem storyItem2 = l88Var.a;
                if (storyItem2 == null) {
                }
                ab6 ab6Var22 = cfbVar.B0;
                if (ab6Var22 != null) {
                }
                ocbVar.v1 = z;
                ocbVar.w1 = a2;
                ocbVar.x1 = z2;
                ocbVar.B1 = m;
                View[] viewPages22 = ocbVar.l1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof jcb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof jcb) {
                }
                ocbVar.N1 = new wn6(h88Var, ocbVar, (byte) 28);
                ocbVar.show();
            case 1:
                m88 m88Var2 = h88Var.x;
                h88 h88Var3 = m88Var2.d1;
                if (h88Var3 != null) {
                    h88Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g63Var, m88Var2.getContext());
                String M0 = sc6.M0(2131748563, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131748564, null);
                alertDialog$Builder.j(sc6.M0(2131748565, null), new wn6(h88Var, cfbVar, (byte) 29));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                m88 m88Var3 = h88Var.x;
                cfbVar.k1 = true;
                cfbVar.U();
                int i = m88Var3.m2;
                Context context = m88Var3.getContext();
                TL_stories.StoryItem storyItem3 = m88Var3.y1.a;
                s78 s78Var = m88Var3.M0;
                g63 g63Var2 = this.c;
                e31 e31Var = new e31(s78Var, g63Var2);
                sj7 sj7Var = new sj7(cfbVar, (byte) 13);
                int i2 = xd9.v1;
                xd9.E0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), e31Var, g63Var2, new byte[0], null, sj7Var);
                h88 h88Var4 = m88Var3.d1;
                if (h88Var4 != null) {
                    h88Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e88(h88 h88Var, g63 g63Var, cfb cfbVar, byte b) {
        this.a = b;
        this.b = h88Var;
        this.c = g63Var;
        this.d = cfbVar;
    }
}
