// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ja1 extends FrameLayout implements tqb {
    public final rx8 a;
    public final jy8 b;
    public TLRPC.Chat c;

    public ja1(Context context) {
        super(context);
        String M0 = nd6.M0(2131743062, null);
        jy8 jy8Var = new jy8(context);
        this.b = jy8Var;
        int ceil = (int) Math.ceil(jy8Var.getPaint().measureText(M0));
        rx8 rx8Var = new rx8(context, null);
        this.a = rx8Var;
        rx8Var.O0 = true;
        rx8Var.G0 = true;
        rx8Var.setPadding(nd6.a0 ? hm.L(44.0f) + ceil : 0, 0, nd6.a0 ? 0 : hm.L(44.0f) + ceil, 0);
        int i = -hm.L(4.0f);
        rx8Var.c0 = 0;
        rx8Var.d0 = i;
        addView(rx8Var, dve.c(-1.0f, -1));
        jy8Var.setText(M0);
        jy8Var.setTextSize(1, 14.0f);
        asb.X(jy8Var, brb.Ji, null);
        jy8Var.setProgressColor(brb.w0(null, brb.Ei, false));
        int i2 = brb.Yl;
        int w0 = brb.w0(null, i2, false);
        brb.w0(null, brb.Hi, false);
        jy8Var.setBackground(sqb.e(w0, 16.0f));
        Drawable background = jy8Var.getBackground();
        wrb M = asb.M(i2);
        jy8Var.setBackground(background);
        asb.j(jy8Var, background, M, null, null);
        jy8Var.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        addView(jy8Var, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.b.setProgressColor(brb.w0(null, brb.Ei, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
