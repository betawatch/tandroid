// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ok9 extends FrameLayout implements xxb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final yjc f;
    public final sp0 h;
    public nk9 n;
    public FrameLayout r;
    public o61 s;
    public final /* synthetic */ pk9 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok9(pk9 pk9Var, Context context) {
        super(context);
        this.w = pk9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, j3f.e(-1, -1, sv7.D1));
        int i = pk9.r1;
        sp0 sp0Var = new sp0(context, pk9Var.H0);
        TextView textView = (TextView) sp0Var.b;
        this.h = sp0Var;
        sp0Var.e = new mk9(this, (byte) 0);
        if (pk9Var.k1) {
            textView.setText(ii6.M0(2131745874, null));
        } else if (pk9Var.l1) {
            textView.setText(ii6.M0(2131745835, null));
        } else {
            textView.setText(ii6.M0(2131745883, null));
        }
        ((pe0) sp0Var.d).a(eyb.u0(eyb.A6, pk9Var.H0));
        gzb.h(eyb.b5, pk9Var.H0, sp0Var);
        addView(sp0Var, j3f.e(-1, -2, 55));
        yjc yjcVar = new yjc(context, pk9Var.a, 0, true, new gr8(this, (byte) 9), new y78(this, (byte) 29), null, pk9Var.H0);
        this.f = yjcVar;
        yjcVar.setClipToPadding(false);
        yjcVar.g3.j1(true);
        yjcVar.setOnScrollListener(new ap7(this, (byte) 13));
        frameLayout.addView(yjcVar, j3f.c(-1.0f, -1));
    }

    public final void a(int i) {
        this.a = i;
        this.h.a(i != 0);
        yjc yjcVar = this.f;
        if (yjcVar != null) {
            yjcVar.h3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.h3.O(false);
        if (this.n != null) {
            bm.g3(new mk9(this, (byte) 1), 120L);
        }
    }

    @Override // xxb
    public final void updateColors() {
        pe0 pe0Var;
        try {
            sp0 sp0Var = this.h;
            if (sp0Var == null || (pe0Var = (pe0) sp0Var.d) == null) {
                return;
            }
            int i = eyb.A6;
            pk9 pk9Var = this.w;
            int i2 = pk9.r1;
            pe0Var.a(eyb.u0(i, pk9Var.H0));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
