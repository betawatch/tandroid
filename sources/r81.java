// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class r81 extends FrameLayout implements c6c {
    public final ld a;
    public final jo b;
    public final jo c;

    public r81(Context context) {
        super(context);
        ld ldVar = new ld((byte) 6, context, this);
        this.a = ldVar;
        int i = j6c.xi;
        ldVar.setBackground(b6c.f(i, 24.0f));
        ldVar.setImportantForAccessibility(1);
        nkf.b(ldVar, 0.02f, 1.2f);
        if (on6.a0) {
            TextView textView = new TextView(context);
            textView.setText(on6.M0(2131752057, null));
            textView.setGravity(17);
            xv2.t(textView, 1, 14.0f);
            m7c.X(textView, j6c.Bi, null);
            ldVar.addView(textView, zdf.e(-2, -1, 17));
        }
        jo joVar = new jo(true, true, true);
        this.b = joVar;
        i83 i83Var = i83.h;
        joVar.n(0.25f, 300L, i83Var);
        joVar.setCallback(ldVar);
        joVar.w(cm.M(14.0f));
        joVar.t(on6.M0(2131752057, null), true, true);
        joVar.b = 5;
        joVar.x(cm.o());
        int i2 = j6c.Bi;
        joVar.u(j6c.v0(null, i2, false));
        jo joVar2 = new jo(true, true, true);
        this.c = joVar2;
        joVar2.n(0.25f, 300L, i83Var);
        joVar2.setCallback(ldVar);
        joVar2.w(cm.M(14.0f));
        joVar2.x(cm.o());
        joVar2.u(j6c.s(j6c.v0(null, i, false), j6c.p1(0.7f, j6c.v0(null, i2, false))));
        joVar2.t("", true, true);
        ldVar.setContentDescription(TextUtils.concat(joVar.i, "\t", joVar2.i));
        addView(ldVar, zdf.d(-1, 48.0f, v18.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? on6.M0(2131752057, null) : on6.M0(2131752009, null);
        jo joVar = this.b;
        joVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : cm.j0(j, false, false);
        jo joVar2 = this.c;
        joVar2.t(j0, true, true);
        setDisabled(j <= 0);
        ld ldVar = this.a;
        ldVar.invalidate();
        ldVar.setContentDescription(TextUtils.concat(joVar.i, "\t", joVar2.i));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        ld ldVar = this.a;
        ldVar.animate().cancel();
        ldVar.animate().alpha(z ? 0.65f : 1.0f).start();
        ldVar.setClickable(!z);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            jo joVar = this.b;
            if (joVar != null) {
                joVar.u(j6c.v0(null, j6c.Bi, false));
            }
            jo joVar2 = this.c;
            if (joVar2 != null) {
                joVar2.u(j6c.s(j6c.v0(null, j6c.xi, false), j6c.p1(0.7f, j6c.v0(null, j6c.Bi, false))));
            }
            ld ldVar = this.a;
            if (ldVar != null) {
                ldVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
