// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hg9 extends FrameLayout implements vsb {
    public int a;
    public TLRPC.TL_channels_sponsoredMessageReportResultChooseOption b;
    public TLRPC.TL_reportResultChooseOption c;
    public TLRPC.TL_reportResultAddComment d;
    public final FrameLayout e;
    public final tec f;
    public final uo0 h;
    public gg9 n;
    public FrameLayout r;
    public o51 s;
    public final /* synthetic */ ig9 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg9(ig9 ig9Var, Context context) {
        super(context);
        this.w = ig9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        byte b = 0;
        frameLayout.setPadding(0, gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, uxe.e(-1, -1, nr7.D1));
        int i = ig9.r1;
        uo0 uo0Var = new uo0(context, ig9Var.H0);
        TextView textView = (TextView) uo0Var.b;
        this.h = uo0Var;
        uo0Var.e = new eg9(this, b);
        if (ig9Var.k1) {
            textView.setText(ve6.M0(2131745953, null));
        } else if (ig9Var.l1) {
            textView.setText(ve6.M0(2131745914, null));
        } else {
            textView.setText(ve6.M0(2131745962, null));
        }
        ((qd0) uo0Var.d).a(ctb.v0(ctb.G6, ig9Var.H0));
        aub.h(ctb.h5, ig9Var.H0, uo0Var);
        addView(uo0Var, uxe.e(-1, -2, 55));
        tec tecVar = new tec(context, ig9Var.a, 0, true, new bn8(this, (byte) 8), new fg9(this, b), null, ig9Var.H0);
        this.f = tecVar;
        tecVar.setClipToPadding(false);
        tecVar.f3.j1(true);
        tecVar.setOnScrollListener(new vt7(this, (byte) 11));
        frameLayout.addView(tecVar, uxe.c(-1.0f, -1));
    }

    public final void a(int i) {
        this.a = i;
        this.h.a(i != 0);
        tec tecVar = this.f;
        if (tecVar != null) {
            tecVar.g3.O(true);
        }
    }

    public final void b(TLRPC.TL_reportResultAddComment tL_reportResultAddComment) {
        this.b = null;
        this.c = null;
        this.d = tL_reportResultAddComment;
        this.f.g3.O(false);
        if (this.n != null) {
            gl.e3(new eg9(this, (byte) 1), 120L);
        }
    }

    @Override // vsb
    public final void updateColors() {
        qd0 qd0Var;
        try {
            uo0 uo0Var = this.h;
            if (uo0Var == null || (qd0Var = (qd0) uo0Var.d) == null) {
                return;
            }
            int i = ctb.G6;
            ig9 ig9Var = this.w;
            int i2 = ig9.r1;
            qd0Var.a(ctb.v0(i, ig9Var.H0));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
