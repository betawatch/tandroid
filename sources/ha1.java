// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ha1 extends FrameLayout implements otb {
    public final k09 a;
    public final d19 b;
    public TLRPC.Chat c;

    public ha1(Context context) {
        super(context);
        String M0 = of6.M0(2131743080, null);
        d19 d19Var = new d19(context);
        this.b = d19Var;
        int ceil = (int) Math.ceil(d19Var.getPaint().measureText(M0));
        k09 k09Var = new k09(context, null);
        this.a = k09Var;
        k09Var.O0 = true;
        k09Var.G0 = true;
        k09Var.setPadding(of6.a0 ? ol.M(44.0f) + ceil : 0, 0, of6.a0 ? 0 : ol.M(44.0f) + ceil, 0);
        int i = -ol.M(4.0f);
        k09Var.c0 = 0;
        k09Var.d0 = i;
        addView(k09Var, sye.c(-1.0f, -1));
        d19Var.setText(M0);
        d19Var.setTextSize(1, 14.0f);
        uub.X(d19Var, wtb.Ji, null);
        d19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
        int i2 = wtb.Yl;
        int w0 = wtb.w0(null, i2, false);
        wtb.w0(null, wtb.Hi, false);
        d19Var.setBackground(ntb.e(w0, 16.0f));
        Drawable background = d19Var.getBackground();
        qub M = uub.M(i2);
        d19Var.setBackground(background);
        uub.j(d19Var, background, M, null, null);
        d19Var.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        addView(d19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.b.setProgressColor(wtb.w0(null, wtb.Ei, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
