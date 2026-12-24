// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bn8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en8 b;
    public final /* synthetic */ cb3 c;
    public final /* synthetic */ lwb d;

    public /* synthetic */ bn8(en8 en8Var, lwb lwbVar, cb3 cb3Var) {
        this.a = (byte) 2;
        this.b = en8Var;
        this.d = lwbVar;
        this.c = cb3Var;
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
        cb3 cb3Var = this.c;
        lwb lwbVar = this.d;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                jn8 jn8Var = en8Var.x;
                en8 en8Var2 = jn8Var.X0;
                in8 in8Var = jn8Var.s1;
                if (en8Var2 != null) {
                    en8Var2.a();
                }
                wtb wtbVar = new wtb(jn8Var.getContext(), 86400, cb3Var);
                wtbVar.L0();
                wtbVar.M0(pq7.v1(jn8Var.g2).m1(jn8Var.f1));
                wtbVar.E1 = true;
                View[] viewPages = wtbVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof rtb) {
                    rtb rtbVar = (rtb) view4;
                    rtbVar.b(rtbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof rtb) {
                    rtb rtbVar2 = (rtb) view5;
                    rtbVar2.b(rtbVar2.a);
                }
                wtbVar.A0(false);
                wtbVar.J0(1);
                wtbVar.H0(false);
                fn6 fn6Var = lwbVar.E0;
                if (fn6Var != null) {
                    TLRPC.GroupCall groupCall = fn6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = in8Var.a();
                        TL_stories.StoryItem storyItem = in8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        fn6 fn6Var2 = lwbVar.E0;
                        int m = fn6Var2 != null ? 0 : (int) fn6Var2.m();
                        wtbVar.u1 = z;
                        wtbVar.v1 = a;
                        wtbVar.w1 = z2;
                        wtbVar.A1 = m;
                        View[] viewPages2 = wtbVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof rtb) {
                            rtb rtbVar3 = (rtb) view2;
                            rtbVar3.b(rtbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof rtb) {
                            rtb rtbVar4 = (rtb) view3;
                            rtbVar4.b(rtbVar4.a);
                        }
                        wtbVar.M1 = new ol8(en8Var, wtbVar, (byte) 2);
                        wtbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = in8Var.a();
                TL_stories.StoryItem storyItem2 = in8Var.a;
                if (storyItem2 == null) {
                }
                fn6 fn6Var22 = lwbVar.E0;
                if (fn6Var22 != null) {
                }
                wtbVar.u1 = z;
                wtbVar.v1 = a2;
                wtbVar.w1 = z2;
                wtbVar.A1 = m;
                View[] viewPages22 = wtbVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof rtb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof rtb) {
                }
                wtbVar.M1 = new ol8(en8Var, wtbVar, (byte) 2);
                wtbVar.show();
            case 1:
                jn8 jn8Var2 = en8Var.x;
                en8 en8Var3 = jn8Var2.X0;
                if (en8Var3 != null) {
                    en8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cb3Var, jn8Var2.getContext());
                String M0 = xo6.M0(2131748453, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131748454, null);
                alertDialog$Builder.j(xo6.M0(2131748455, null), new ol8(en8Var, lwbVar, (byte) 3));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                jn8 jn8Var3 = en8Var.x;
                lwbVar.n1 = true;
                lwbVar.U();
                int i = jn8Var3.g2;
                Context context = jn8Var3.getContext();
                TL_stories.StoryItem storyItem3 = jn8Var3.s1.a;
                qm8 qm8Var = jn8Var3.G0;
                cb3 cb3Var2 = this.c;
                d61 d61Var = new d61(qm8Var, cb3Var2);
                sj7 sj7Var = new sj7(lwbVar, (byte) 13);
                int i2 = gt9.u1;
                gt9.z0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), d61Var, cb3Var2, new byte[0], null, sj7Var);
                en8 en8Var4 = jn8Var3.X0;
                if (en8Var4 != null) {
                    en8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bn8(en8 en8Var, cb3 cb3Var, lwb lwbVar, byte b) {
        this.a = b;
        this.b = en8Var;
        this.c = cb3Var;
        this.d = lwbVar;
    }
}
