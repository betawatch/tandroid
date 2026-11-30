// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j91 extends FrameLayout implements qrb {
    public final qy8 a;
    public final jz8 b;
    public TLRPC.Chat c;

    public j91(Context context) {
        super(context);
        String M0 = xd6.M0(2131743086, null);
        jz8 jz8Var = new jz8(context);
        this.b = jz8Var;
        int ceil = (int) Math.ceil(jz8Var.getPaint().measureText(M0));
        qy8 qy8Var = new qy8(context, null);
        this.a = qy8Var;
        qy8Var.O0 = true;
        qy8Var.G0 = true;
        qy8Var.setPadding(xd6.a0 ? hl.M(44.0f) + ceil : 0, 0, xd6.a0 ? 0 : hl.M(44.0f) + ceil, 0);
        int i = -hl.M(4.0f);
        qy8Var.c0 = 0;
        qy8Var.d0 = i;
        addView(qy8Var, rwe.c(-1.0f, -1));
        jz8Var.setText(M0);
        jz8Var.setTextSize(1, 14.0f);
        vsb.X(jz8Var, xrb.Ji, null);
        jz8Var.setProgressColor(xrb.w0(null, xrb.Ei, false));
        int i2 = xrb.Yl;
        int w0 = xrb.w0(null, i2, false);
        xrb.w0(null, xrb.Hi, false);
        jz8Var.setBackground(prb.e(w0, 16.0f));
        Drawable background = jz8Var.getBackground();
        rsb M = vsb.M(i2);
        jz8Var.setBackground(background);
        vsb.j(jz8Var, background, M, null, null);
        jz8Var.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        addView(jz8Var, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.b.setProgressColor(xrb.w0(null, xrb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
