// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l22 extends n22 {
    public TLRPC.User b;
    public TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ w22 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l22(w22 w22Var, Context context) {
        super(context);
        this.d = w22Var;
        setWillNotDraw(false);
        setFocusable(true);
        setFocusableInTouchMode(true);
        stb stbVar = w22Var.a;
        e35 e35Var = new e35(context);
        e35Var.d = stbVar;
        e35Var.U = true;
        TextView textView = e35Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        e35Var.b.setVisibility(8);
        e35Var.b(false);
        af0 af0Var = new af0(context);
        e35Var.c = af0Var;
        e35Var.addView(af0Var, tye.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        e35Var.x = xtb.v0(xtb.Tl, stbVar);
        e35Var.s = xtb.v0(xtb.Rl, stbVar);
        e35Var.w = xtb.v0(xtb.Sl, stbVar);
        e35Var.a();
        this.a = e35Var;
        e35Var.getBackupImageView().a.h1 = new on0((byte) 29);
        addView(this.a, tye.c(-1.0f, -1));
    }

    public final void a(boolean z) {
        boolean z2 = this.c != null && (-this.b.id) == this.d.f2;
        this.a.f(z2, z);
        l79 y = this.a.getBackupImageView().getImageReceiver().y();
        if (!z) {
            if (y != null) {
                y.stop();
                y.O(false, 0.0f);
                return;
            }
            return;
        }
        if (!z2 || y == null) {
            return;
        }
        y.F(0);
        y.K(-1);
        y.O(false, 0.0f);
        y.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
    }
}
