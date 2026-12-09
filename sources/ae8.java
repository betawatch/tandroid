// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ae8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de8 b;
    public final /* synthetic */ g83 c;
    public final /* synthetic */ zkb d;

    public /* synthetic */ ae8(de8 de8Var, zkb zkbVar, g83 g83Var) {
        this.a = (byte) 2;
        this.b = de8Var;
        this.d = zkbVar;
        this.c = g83Var;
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
        g83 g83Var = this.c;
        zkb zkbVar = this.d;
        de8 de8Var = this.b;
        switch (b) {
            case 0:
                ie8 ie8Var = de8Var.x;
                de8 de8Var2 = ie8Var.T0;
                he8 he8Var = ie8Var.o1;
                if (de8Var2 != null) {
                    de8Var2.a();
                }
                kib kibVar = new kib(ie8Var.getContext(), 86400, g83Var);
                kibVar.K0();
                kibVar.L0(xi7.s1(ie8Var.c2).j1(ie8Var.b1));
                kibVar.B1 = true;
                View[] viewPages = kibVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof fib) {
                    fib fibVar = (fib) view4;
                    fibVar.b(fibVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof fib) {
                    fib fibVar2 = (fib) view5;
                    fibVar2.b(fibVar2.a);
                }
                kibVar.z0(false);
                kibVar.I0(1);
                kibVar.G0(false);
                sf6 sf6Var = zkbVar.B0;
                if (sf6Var != null) {
                    TLRPC.GroupCall groupCall = sf6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = he8Var.a();
                        TL_stories.StoryItem storyItem = he8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        sf6 sf6Var2 = zkbVar.B0;
                        int m = sf6Var2 != null ? 0 : (int) sf6Var2.m();
                        kibVar.r1 = z;
                        kibVar.s1 = a;
                        kibVar.t1 = z2;
                        kibVar.x1 = m;
                        View[] viewPages2 = kibVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof fib) {
                            fib fibVar3 = (fib) view2;
                            fibVar3.b(fibVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof fib) {
                            fib fibVar4 = (fib) view3;
                            fibVar4.b(fibVar4.a);
                        }
                        kibVar.J1 = new ns6(de8Var, kibVar, (byte) 28);
                        kibVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = he8Var.a();
                TL_stories.StoryItem storyItem2 = he8Var.a;
                if (storyItem2 == null) {
                }
                sf6 sf6Var22 = zkbVar.B0;
                if (sf6Var22 != null) {
                }
                kibVar.r1 = z;
                kibVar.s1 = a2;
                kibVar.t1 = z2;
                kibVar.x1 = m;
                View[] viewPages22 = kibVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof fib) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof fib) {
                }
                kibVar.J1 = new ns6(de8Var, kibVar, (byte) 28);
                kibVar.show();
            case 1:
                ie8 ie8Var2 = de8Var.x;
                de8 de8Var3 = ie8Var2.T0;
                if (de8Var3 != null) {
                    de8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g83Var, ie8Var2.getContext());
                String M0 = kh6.M0(2131748552, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131748553, null);
                alertDialog$Builder.j(kh6.M0(2131748554, null), new ns6(de8Var, zkbVar, (byte) 29));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                ie8 ie8Var3 = de8Var.x;
                zkbVar.k1 = true;
                zkbVar.U();
                int i = ie8Var3.c2;
                Context context = ie8Var3.getContext();
                TL_stories.StoryItem storyItem3 = ie8Var3.o1.a;
                od8 od8Var = ie8Var3.C0;
                g83 g83Var2 = this.c;
                m41 m41Var = new m41(od8Var, g83Var2);
                io7 io7Var = new io7(zkbVar, (byte) 12);
                int i2 = tj9.r1;
                tj9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), m41Var, g83Var2, new byte[0], null, io7Var);
                de8 de8Var4 = ie8Var3.T0;
                if (de8Var4 != null) {
                    de8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ae8(de8 de8Var, g83 g83Var, zkb zkbVar, byte b) {
        this.a = b;
        this.b = de8Var;
        this.c = g83Var;
        this.d = zkbVar;
    }
}
