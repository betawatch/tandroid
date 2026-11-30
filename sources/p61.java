// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class p61 extends FrameLayout implements hqb {
    public final yc a;
    public final gn b;
    public final gn c;

    public p61(Context context) {
        super(context);
        yc ycVar = new yc((byte) 6, context, this);
        this.a = ycVar;
        int i = pqb.Fi;
        ycVar.setBackground(gqb.f(i, 24.0f));
        ycVar.setImportantForAccessibility(1);
        g1f.b(ycVar, 0.02f, 1.2f);
        if (sc6.a0) {
            TextView textView = new TextView(context);
            textView.setText(sc6.M0(2131752055, null));
            textView.setGravity(17);
            ks2.t(textView, 1, 14.0f);
            nrb.X(textView, pqb.Ji, null);
            ycVar.addView(textView, que.e(-2, -1, 17));
        }
        gn gnVar = new gn(true, true, true);
        this.b = gnVar;
        t43 t43Var = t43.h;
        gnVar.n(0.25f, 300L, t43Var);
        gnVar.setCallback(ycVar);
        gnVar.w(gl.M(14.0f));
        gnVar.t(sc6.M0(2131752055, null), true, true);
        gnVar.b = 5;
        gnVar.x(gl.o());
        int i2 = pqb.Ji;
        gnVar.u(pqb.w0(null, i2, false));
        gn gnVar2 = new gn(true, true, true);
        this.c = gnVar2;
        gnVar2.n(0.25f, 300L, t43Var);
        gnVar2.setCallback(ycVar);
        gnVar2.w(gl.M(14.0f));
        gnVar2.x(gl.o());
        gnVar2.u(pqb.v(pqb.w0(null, i, false), pqb.p1(0.7f, pqb.w0(null, i2, false))));
        gnVar2.t("", true, true);
        ycVar.setContentDescription(TextUtils.concat(gnVar.i, "\t", gnVar2.i));
        addView(ycVar, que.d(-1, 48.0f, ep7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? sc6.M0(2131752055, null) : sc6.M0(2131752007, null);
        gn gnVar = this.b;
        gnVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : gl.j0(j, false, false);
        gn gnVar2 = this.c;
        gnVar2.t(j0, true, true);
        setDisabled(j <= 0);
        yc ycVar = this.a;
        ycVar.invalidate();
        ycVar.setContentDescription(TextUtils.concat(gnVar.i, "\t", gnVar2.i));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Fi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        yc ycVar = this.a;
        ycVar.animate().cancel();
        ycVar.animate().alpha(z ? 0.65f : 1.0f).start();
        ycVar.setClickable(!z);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            gn gnVar = this.b;
            if (gnVar != null) {
                gnVar.u(pqb.w0(null, pqb.Ji, false));
            }
            gn gnVar2 = this.c;
            if (gnVar2 != null) {
                gnVar2.u(pqb.v(pqb.w0(null, pqb.Fi, false), pqb.p1(0.7f, pqb.w0(null, pqb.Ji, false))));
            }
            yc ycVar = this.a;
            if (ycVar != null) {
                ycVar.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
