// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class te8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we8 b;
    public final /* synthetic */ x73 c;
    public final /* synthetic */ qkb d;

    public /* synthetic */ te8(we8 we8Var, qkb qkbVar, x73 x73Var) {
        this.a = (byte) 2;
        this.b = we8Var;
        this.d = qkbVar;
        this.c = x73Var;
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
        x73 x73Var = this.c;
        qkb qkbVar = this.d;
        we8 we8Var = this.b;
        switch (b) {
            case 0:
                bf8 bf8Var = we8Var.x;
                we8 we8Var2 = bf8Var.X0;
                af8 af8Var = bf8Var.s1;
                if (we8Var2 != null) {
                    we8Var2.a();
                }
                cib cibVar = new cib(bf8Var.getContext(), 86400, x73Var);
                cibVar.L0();
                cibVar.M0(gj7.w1(bf8Var.g2).n1(bf8Var.f1));
                cibVar.E1 = true;
                View[] viewPages = cibVar.k1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof xhb) {
                    xhb xhbVar = (xhb) view4;
                    xhbVar.b(xhbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof xhb) {
                    xhb xhbVar2 = (xhb) view5;
                    xhbVar2.b(xhbVar2.a);
                }
                cibVar.A0(false);
                cibVar.J0(1);
                cibVar.H0(false);
                sg6 sg6Var = qkbVar.E0;
                if (sg6Var != null) {
                    a1c a1cVar = sg6Var.s;
                    if (a1cVar == null ? true : a1cVar.messages_enabled) {
                        z = true;
                        boolean a = af8Var.a();
                        TL_stories.StoryItem storyItem = af8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        sg6 sg6Var2 = qkbVar.E0;
                        int m = sg6Var2 != null ? 0 : (int) sg6Var2.m();
                        cibVar.u1 = z;
                        cibVar.v1 = a;
                        cibVar.w1 = z2;
                        cibVar.A1 = m;
                        View[] viewPages2 = cibVar.k1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof xhb) {
                            xhb xhbVar3 = (xhb) view2;
                            xhbVar3.b(xhbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof xhb) {
                            xhb xhbVar4 = (xhb) view3;
                            xhbVar4.b(xhbVar4.a);
                        }
                        cibVar.M1 = new ed8(we8Var, cibVar, (byte) 3);
                        cibVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = af8Var.a();
                TL_stories.StoryItem storyItem2 = af8Var.a;
                if (storyItem2 == null) {
                }
                sg6 sg6Var22 = qkbVar.E0;
                if (sg6Var22 != null) {
                }
                cibVar.u1 = z;
                cibVar.v1 = a2;
                cibVar.w1 = z2;
                cibVar.A1 = m;
                View[] viewPages22 = cibVar.k1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof xhb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof xhb) {
                }
                cibVar.M1 = new ed8(we8Var, cibVar, (byte) 3);
                cibVar.show();
            case 1:
                bf8 bf8Var2 = we8Var.x;
                we8 we8Var3 = bf8Var2.X0;
                if (we8Var3 != null) {
                    we8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, x73Var, bf8Var2.getContext());
                String M0 = ki6.M0(2131748456, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131748457, null);
                alertDialog$Builder.j(ki6.M0(2131748458, null), new ed8(we8Var, qkbVar, (byte) 4));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                bf8 bf8Var3 = we8Var.x;
                qkbVar.n1 = true;
                qkbVar.U();
                int i = bf8Var3.g2;
                Context context = bf8Var3.getContext();
                TL_stories.StoryItem storyItem3 = bf8Var3.s1.a;
                ie8 ie8Var = bf8Var3.G0;
                x73 x73Var2 = this.c;
                u41 u41Var = new u41(ie8Var, x73Var2);
                gb7 gb7Var = new gb7(qkbVar, (byte) 14);
                int i2 = uj9.u1;
                uj9.z0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), u41Var, x73Var2, new byte[0], null, gb7Var);
                we8 we8Var4 = bf8Var3.X0;
                if (we8Var4 != null) {
                    we8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ te8(we8 we8Var, x73 x73Var, qkb qkbVar, byte b) {
        this.a = b;
        this.b = we8Var;
        this.c = x73Var;
        this.d = qkbVar;
    }
}
