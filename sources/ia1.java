// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ia1 extends FrameLayout implements evb {
    public final t19 a;
    public final l29 b;
    public TLRPC.Chat c;

    public ia1(Context context) {
        super(context);
        String M0 = ag6.M0(2131743035, null);
        l29 l29Var = new l29(context);
        this.b = l29Var;
        int ceil = (int) Math.ceil(l29Var.getPaint().measureText(M0));
        t19 t19Var = new t19(context, null);
        this.a = t19Var;
        t19Var.O0 = true;
        t19Var.G0 = true;
        t19Var.setPadding(ag6.a0 ? pl.M(44.0f) + ceil : 0, 0, ag6.a0 ? 0 : pl.M(44.0f) + ceil, 0);
        int i = -pl.M(4.0f);
        t19Var.c0 = 0;
        t19Var.d0 = i;
        addView(t19Var, j0f.c(-1.0f, -1));
        l29Var.setText(M0);
        l29Var.setTextSize(1, 14.0f);
        jwb.X(l29Var, lvb.Ji, null);
        l29Var.setProgressColor(lvb.w0(null, lvb.Ei, false));
        int i2 = lvb.Yl;
        int w0 = lvb.w0(null, i2, false);
        lvb.w0(null, lvb.Hi, false);
        l29Var.setBackground(dvb.e(w0, 16.0f));
        Drawable background = l29Var.getBackground();
        fwb M = jwb.M(i2);
        l29Var.setBackground(background);
        jwb.j(l29Var, background, M, null, null);
        l29Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(l29Var, j0f.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.b.setProgressColor(lvb.w0(null, lvb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
