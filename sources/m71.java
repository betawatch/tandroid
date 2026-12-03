// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class m71 extends FrameLayout implements otb {
    public final gd a;
    public final tn b;
    public final tn c;

    public m71(Context context) {
        super(context);
        gd gdVar = new gd((byte) 6, context, this);
        this.a = gdVar;
        int i = wtb.Fi;
        gdVar.setBackground(ntb.f(i, 24.0f));
        gdVar.setImportantForAccessibility(1);
        d5f.b(gdVar, 0.02f, 1.2f);
        if (of6.a0) {
            TextView textView = new TextView(context);
            textView.setText(of6.M0(2131752055, null));
            textView.setGravity(17);
            wt2.t(textView, 1, 14.0f);
            uub.X(textView, wtb.Ji, null);
            gdVar.addView(textView, sye.e(-2, -1, 17));
        }
        tn tnVar = new tn(true, true, true);
        this.b = tnVar;
        j63 j63Var = j63.h;
        tnVar.n(0.25f, 300L, j63Var);
        tnVar.setCallback(gdVar);
        tnVar.w(ol.M(14.0f));
        tnVar.t(of6.M0(2131752055, null), true, true);
        tnVar.b = 5;
        tnVar.x(ol.o());
        int i2 = wtb.Ji;
        tnVar.u(wtb.w0(null, i2, false));
        tn tnVar2 = new tn(true, true, true);
        this.c = tnVar2;
        tnVar2.n(0.25f, 300L, j63Var);
        tnVar2.setCallback(gdVar);
        tnVar2.w(ol.M(14.0f));
        tnVar2.x(ol.o());
        tnVar2.u(wtb.v(wtb.w0(null, i, false), wtb.p1(0.7f, wtb.w0(null, i2, false))));
        tnVar2.t("", true, true);
        gdVar.setContentDescription(TextUtils.concat(tnVar.i, "\t", tnVar2.i));
        addView(gdVar, sye.d(-1, 48.0f, ds7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? of6.M0(2131752055, null) : of6.M0(2131752007, null);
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

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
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

    @Override // otb
    public final void updateColors() {
        try {
            tn tnVar = this.b;
            if (tnVar != null) {
                tnVar.u(wtb.w0(null, wtb.Ji, false));
            }
            tn tnVar2 = this.c;
            if (tnVar2 != null) {
                tnVar2.u(wtb.v(wtb.w0(null, wtb.Fi, false), wtb.p1(0.7f, wtb.w0(null, wtb.Ji, false))));
            }
            gd gdVar = this.a;
            if (gdVar != null) {
                gdVar.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
