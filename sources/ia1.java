// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ia1 extends FrameLayout implements ptb {
    public final m09 a;
    public final e19 b;
    public TLRPC.Chat c;

    public ia1(Context context) {
        super(context);
        String M0 = qf6.M0(2131743077, null);
        e19 e19Var = new e19(context);
        this.b = e19Var;
        int ceil = (int) Math.ceil(e19Var.getPaint().measureText(M0));
        m09 m09Var = new m09(context, null);
        this.a = m09Var;
        m09Var.O0 = true;
        m09Var.G0 = true;
        m09Var.setPadding(qf6.a0 ? pl.M(44.0f) + ceil : 0, 0, qf6.a0 ? 0 : pl.M(44.0f) + ceil, 0);
        int i = -pl.M(4.0f);
        m09Var.c0 = 0;
        m09Var.d0 = i;
        addView(m09Var, sye.c(-1.0f, -1));
        e19Var.setText(M0);
        e19Var.setTextSize(1, 14.0f);
        uub.X(e19Var, wtb.Ji, null);
        e19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
        int i2 = wtb.Yl;
        int w0 = wtb.w0(null, i2, false);
        wtb.w0(null, wtb.Hi, false);
        e19Var.setBackground(otb.e(w0, 16.0f));
        Drawable background = e19Var.getBackground();
        qub M = uub.M(i2);
        e19Var.setBackground(background);
        uub.j(e19Var, background, M, null, null);
        e19Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(e19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.b.setProgressColor(wtb.w0(null, wtb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
