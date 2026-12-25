// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em8 b;
    public final /* synthetic */ ab3 c;
    public final /* synthetic */ nvb d;

    public /* synthetic */ bm8(em8 em8Var, nvb nvbVar, ab3 ab3Var) {
        this.a = (byte) 2;
        this.b = em8Var;
        this.d = nvbVar;
        this.c = ab3Var;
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
        ab3 ab3Var = this.c;
        nvb nvbVar = this.d;
        em8 em8Var = this.b;
        switch (b) {
            case 0:
                jm8 jm8Var = em8Var.x;
                em8 em8Var2 = jm8Var.X0;
                im8 im8Var = jm8Var.s1;
                if (em8Var2 != null) {
                    em8Var2.a();
                }
                ysb ysbVar = new ysb(jm8Var.getContext(), 86400, ab3Var);
                ysbVar.L0();
                ysbVar.M0(cq7.w1(jm8Var.g2).n1(jm8Var.f1));
                ysbVar.E1 = true;
                View[] viewPages = ysbVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof ssb) {
                    ssb ssbVar = (ssb) view4;
                    ssbVar.b(ssbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof ssb) {
                    ssb ssbVar2 = (ssb) view5;
                    ssbVar2.b(ssbVar2.a);
                }
                ysbVar.A0(false);
                ysbVar.J0(1);
                ysbVar.H0(false);
                cn6 cn6Var = nvbVar.E0;
                if (cn6Var != null) {
                    TLRPC.GroupCall groupCall = cn6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = im8Var.a();
                        TL_stories.StoryItem storyItem = im8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        cn6 cn6Var2 = nvbVar.E0;
                        int m = cn6Var2 != null ? 0 : (int) cn6Var2.m();
                        ysbVar.u1 = z;
                        ysbVar.v1 = a;
                        ysbVar.w1 = z2;
                        ysbVar.A1 = m;
                        View[] viewPages2 = ysbVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof ssb) {
                            ssb ssbVar3 = (ssb) view2;
                            ssbVar3.b(ssbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof ssb) {
                            ssb ssbVar4 = (ssb) view3;
                            ssbVar4.b(ssbVar4.a);
                        }
                        ysbVar.M1 = new nk8(em8Var, ysbVar, (byte) 2);
                        ysbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = im8Var.a();
                TL_stories.StoryItem storyItem2 = im8Var.a;
                if (storyItem2 == null) {
                }
                cn6 cn6Var22 = nvbVar.E0;
                if (cn6Var22 != null) {
                }
                ysbVar.u1 = z;
                ysbVar.v1 = a2;
                ysbVar.w1 = z2;
                ysbVar.A1 = m;
                View[] viewPages22 = ysbVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof ssb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof ssb) {
                }
                ysbVar.M1 = new nk8(em8Var, ysbVar, (byte) 2);
                ysbVar.show();
            case 1:
                jm8 jm8Var2 = em8Var.x;
                em8 em8Var3 = jm8Var2.X0;
                if (em8Var3 != null) {
                    em8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ab3Var, jm8Var2.getContext());
                String M0 = uo6.M0(2131748456, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131748457, null);
                alertDialog$Builder.j(uo6.M0(2131748458, null), new nk8(em8Var, nvbVar, (byte) 3));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                jm8 jm8Var3 = em8Var.x;
                nvbVar.n1 = true;
                nvbVar.U();
                int i = jm8Var3.g2;
                Context context = jm8Var3.getContext();
                TL_stories.StoryItem storyItem3 = jm8Var3.s1.a;
                ql8 ql8Var = jm8Var3.G0;
                ab3 ab3Var2 = this.c;
                b61 b61Var = new b61(ql8Var, ab3Var2);
                bi7 bi7Var = new bi7(nvbVar, (byte) 14);
                int i2 = gs9.u1;
                gs9.z0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), b61Var, ab3Var2, new byte[0], null, bi7Var);
                em8 em8Var4 = jm8Var3.X0;
                if (em8Var4 != null) {
                    em8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bm8(em8 em8Var, ab3 ab3Var, nvb nvbVar, byte b) {
        this.a = b;
        this.b = em8Var;
        this.c = ab3Var;
        this.d = nvbVar;
    }
}
