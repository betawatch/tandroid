// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l98 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;
    public final /* synthetic */ j63 c;
    public final /* synthetic */ jgb d;

    public /* synthetic */ l98(o98 o98Var, jgb jgbVar, j63 j63Var) {
        this.a = (byte) 2;
        this.b = o98Var;
        this.d = jgbVar;
        this.c = j63Var;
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
        j63 j63Var = this.c;
        jgb jgbVar = this.d;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                t98 t98Var = o98Var.x;
                o98 o98Var2 = t98Var.j1;
                s98 s98Var = t98Var.E1;
                if (o98Var2 != null) {
                    o98Var2.a();
                }
                udb udbVar = new udb(t98Var.getContext(), 86400, j63Var);
                udbVar.Q0();
                udbVar.R0(ef7.s1(t98Var.s2).j1(t98Var.r1));
                udbVar.F1 = true;
                View[] viewPages = udbVar.l1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof pdb) {
                    pdb pdbVar = (pdb) view4;
                    pdbVar.b(pdbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof pdb) {
                    pdb pdbVar2 = (pdb) view5;
                    pdbVar2.b(pdbVar2.a);
                }
                udbVar.F0(false);
                udbVar.O0(1);
                udbVar.M0(false);
                fc6 fc6Var = jgbVar.B0;
                if (fc6Var != null) {
                    TLRPC.GroupCall groupCall = fc6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = s98Var.a();
                        TL_stories.StoryItem storyItem = s98Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        fc6 fc6Var2 = jgbVar.B0;
                        int m = fc6Var2 != null ? 0 : (int) fc6Var2.m();
                        udbVar.v1 = z;
                        udbVar.w1 = a;
                        udbVar.x1 = z2;
                        udbVar.B1 = m;
                        View[] viewPages2 = udbVar.l1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof pdb) {
                            pdb pdbVar3 = (pdb) view2;
                            pdbVar3.b(pdbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof pdb) {
                            pdb pdbVar4 = (pdb) view3;
                            pdbVar4.b(pdbVar4.a);
                        }
                        udbVar.N1 = new yo6(o98Var, udbVar, (byte) 28);
                        udbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = s98Var.a();
                TL_stories.StoryItem storyItem2 = s98Var.a;
                if (storyItem2 == null) {
                }
                fc6 fc6Var22 = jgbVar.B0;
                if (fc6Var22 != null) {
                }
                udbVar.v1 = z;
                udbVar.w1 = a2;
                udbVar.x1 = z2;
                udbVar.B1 = m;
                View[] viewPages22 = udbVar.l1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof pdb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof pdb) {
                }
                udbVar.N1 = new yo6(o98Var, udbVar, (byte) 28);
                udbVar.show();
            case 1:
                t98 t98Var2 = o98Var.x;
                o98 o98Var3 = t98Var2.j1;
                if (o98Var3 != null) {
                    o98Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j63Var, t98Var2.getContext());
                String M0 = xd6.M0(2131748563, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131748564, null);
                alertDialog$Builder.j(xd6.M0(2131748565, null), new yo6(o98Var, jgbVar, (byte) 29));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                t98 t98Var3 = o98Var.x;
                jgbVar.k1 = true;
                jgbVar.U();
                int i = t98Var3.s2;
                Context context = t98Var3.getContext();
                TL_stories.StoryItem storyItem3 = t98Var3.E1.a;
                z88 z88Var = t98Var3.S0;
                j63 j63Var2 = this.c;
                e31 e31Var = new e31(z88Var, j63Var2);
                uk7 uk7Var = new uk7(jgbVar, (byte) 13);
                int i2 = ef9.v1;
                ef9.E0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), e31Var, j63Var2, new byte[0], null, uk7Var);
                o98 o98Var4 = t98Var3.j1;
                if (o98Var4 != null) {
                    o98Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l98(o98 o98Var, j63 j63Var, jgb jgbVar, byte b) {
        this.a = b;
        this.b = o98Var;
        this.c = j63Var;
        this.d = jgbVar;
    }
}
