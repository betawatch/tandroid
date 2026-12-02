// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class m71 extends FrameLayout implements ptb {
    public final gd a;
    public final tn b;
    public final tn c;

    public m71(Context context) {
        super(context);
        gd gdVar = new gd((byte) 6, context, this);
        this.a = gdVar;
        int i = xtb.Fi;
        gdVar.setBackground(otb.f(i, 24.0f));
        gdVar.setImportantForAccessibility(1);
        e5f.b(gdVar, 0.02f, 1.2f);
        if (pf6.a0) {
            TextView textView = new TextView(context);
            textView.setText(pf6.M0(2131752055, null));
            textView.setGravity(17);
            wt2.t(textView, 1, 14.0f);
            vub.X(textView, xtb.Ji, null);
            gdVar.addView(textView, tye.e(-2, -1, 17));
        }
        tn tnVar = new tn(true, true, true);
        this.b = tnVar;
        j63 j63Var = j63.h;
        tnVar.n(0.25f, 300L, j63Var);
        tnVar.setCallback(gdVar);
        tnVar.w(ol.M(14.0f));
        tnVar.t(pf6.M0(2131752055, null), true, true);
        tnVar.b = 5;
        tnVar.x(ol.o());
        int i2 = xtb.Ji;
        tnVar.u(xtb.w0(null, i2, false));
        tn tnVar2 = new tn(true, true, true);
        this.c = tnVar2;
        tnVar2.n(0.25f, 300L, j63Var);
        tnVar2.setCallback(gdVar);
        tnVar2.w(ol.M(14.0f));
        tnVar2.x(ol.o());
        tnVar2.u(xtb.v(xtb.w0(null, i, false), xtb.p1(0.7f, xtb.w0(null, i2, false))));
        tnVar2.t("", true, true);
        gdVar.setContentDescription(TextUtils.concat(tnVar.i, "\t", tnVar2.i));
        addView(gdVar, tye.d(-1, 48.0f, es7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? pf6.M0(2131752055, null) : pf6.M0(2131752007, null);
        tn tnVar = this.b;
        tnVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : ol.j0(j, false, false);
        tn tnVar2 = this.c;
        tnVar2.t(j0, true, true);
        setDisabled(j <= 0);
        gd gdVar = this.a;
        gdVar.invalidate();
        gdVar.setContentDescription(TextUtils.concat(tnVar.i, "\t", tnVar2.i));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Fi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        gd gdVar = this.a;
        gdVar.animate().cancel();
        gdVar.animate().alpha(z ? 0.65f : 1.0f).start();
        gdVar.setClickable(!z);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            tn tnVar = this.b;
            if (tnVar != null) {
                tnVar.u(xtb.w0(null, xtb.Ji, false));
            }
            tn tnVar2 = this.c;
            if (tnVar2 != null) {
                tnVar2.u(xtb.v(xtb.w0(null, xtb.Fi, false), xtb.p1(0.7f, xtb.w0(null, xtb.Ji, false))));
            }
            gd gdVar = this.a;
            if (gdVar != null) {
                gdVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
