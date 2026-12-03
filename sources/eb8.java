// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eb8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb8 b;
    public final /* synthetic */ w73 c;
    public final /* synthetic */ gib d;

    public /* synthetic */ eb8(hb8 hb8Var, gib gibVar, w73 w73Var) {
        this.a = (byte) 2;
        this.b = hb8Var;
        this.d = gibVar;
        this.c = w73Var;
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
        w73 w73Var = this.c;
        gib gibVar = this.d;
        hb8 hb8Var = this.b;
        switch (b) {
            case 0:
                nb8 nb8Var = hb8Var.x;
                hb8 hb8Var2 = nb8Var.n1;
                mb8 mb8Var = nb8Var.I1;
                if (hb8Var2 != null) {
                    hb8Var2.a();
                }
                rfb rfbVar = new rfb(nb8Var.getContext(), 86400, w73Var);
                rfbVar.K0();
                rfbVar.L0(yg7.s1(nb8Var.w2).j1(nb8Var.v1));
                rfbVar.B1 = true;
                View[] viewPages = rfbVar.h1.getViewPages();
                View view4 = viewPages[0];
                if (view4 instanceof mfb) {
                    mfb mfbVar = (mfb) view4;
                    mfbVar.b(mfbVar.a);
                }
                View view5 = viewPages[1];
                if (view5 instanceof mfb) {
                    mfb mfbVar2 = (mfb) view5;
                    mfbVar2.b(mfbVar2.a);
                }
                rfbVar.z0(false);
                rfbVar.I0(1);
                rfbVar.G0(false);
                wd6 wd6Var = gibVar.B0;
                if (wd6Var != null) {
                    TLRPC.GroupCall groupCall = wd6Var.s;
                    if (groupCall == null ? true : groupCall.messages_enabled) {
                        z = true;
                        boolean a = mb8Var.a();
                        TL_stories.StoryItem storyItem = mb8Var.a;
                        boolean z2 = storyItem == null && storyItem.pinned;
                        wd6 wd6Var2 = gibVar.B0;
                        int m = wd6Var2 != null ? 0 : (int) wd6Var2.m();
                        rfbVar.r1 = z;
                        rfbVar.s1 = a;
                        rfbVar.t1 = z2;
                        rfbVar.x1 = m;
                        View[] viewPages2 = rfbVar.h1.getViewPages();
                        view2 = viewPages2[0];
                        if (view2 instanceof mfb) {
                            mfb mfbVar3 = (mfb) view2;
                            mfbVar3.b(mfbVar3.a);
                        }
                        view3 = viewPages2[1];
                        if (view3 instanceof mfb) {
                            mfb mfbVar4 = (mfb) view3;
                            mfbVar4.b(mfbVar4.a);
                        }
                        rfbVar.J1 = new pq6(hb8Var, rfbVar, (byte) 28);
                        rfbVar.show();
                        break;
                    }
                }
                z = false;
                boolean a2 = mb8Var.a();
                TL_stories.StoryItem storyItem2 = mb8Var.a;
                if (storyItem2 == null) {
                }
                wd6 wd6Var22 = gibVar.B0;
                if (wd6Var22 != null) {
                }
                rfbVar.r1 = z;
                rfbVar.s1 = a2;
                rfbVar.t1 = z2;
                rfbVar.x1 = m;
                View[] viewPages22 = rfbVar.h1.getViewPages();
                view2 = viewPages22[0];
                if (view2 instanceof mfb) {
                }
                view3 = viewPages22[1];
                if (view3 instanceof mfb) {
                }
                rfbVar.J1 = new pq6(hb8Var, rfbVar, (byte) 28);
                rfbVar.show();
            case 1:
                nb8 nb8Var2 = hb8Var.x;
                hb8 hb8Var3 = nb8Var2.n1;
                if (hb8Var3 != null) {
                    hb8Var3.a();
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w73Var, nb8Var2.getContext());
                String M0 = of6.M0(2131748560, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131748561, null);
                alertDialog$Builder.j(of6.M0(2131748562, null), new pq6(hb8Var, gibVar, (byte) 29));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                break;
            default:
                nb8 nb8Var3 = hb8Var.x;
                gibVar.k1 = true;
                gibVar.U();
                int i = nb8Var3.w2;
                Context context = nb8Var3.getContext();
                TL_stories.StoryItem storyItem3 = nb8Var3.I1.a;
                sa8 sa8Var = nb8Var3.W0;
                w73 w73Var2 = this.c;
                b41 b41Var = new b41(sa8Var, w73Var2);
                km7 km7Var = new km7(gibVar, (byte) 13);
                int i2 = xg9.r1;
                xg9.y0(i, context, storyItem3.dialogId, true, false, new ArrayList(Collections.singleton(Integer.valueOf(storyItem3.id))), b41Var, w73Var2, new byte[0], null, km7Var);
                hb8 hb8Var4 = nb8Var3.n1;
                if (hb8Var4 != null) {
                    hb8Var4.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ eb8(hb8 hb8Var, w73 w73Var, gib gibVar, byte b) {
        this.a = b;
        this.b = hb8Var;
        this.c = w73Var;
        this.d = gibVar;
    }
}
