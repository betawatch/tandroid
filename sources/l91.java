// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class l91 extends FrameLayout implements hrd {
    public final me a;
    public final hp b;
    public final hp c;

    public l91(Context context) {
        super(context);
        me meVar = new me((byte) 6, context, this);
        this.a = meVar;
        int i = ord.xi;
        meVar.setBackground(grd.f(i, 24.0f));
        meVar.setImportantForAccessibility(1);
        m6h.b(meVar, 0.02f, 1.2f);
        if (qo6.a0) {
            TextView textView = new TextView(context);
            textView.setText(qo6.M0(2131752021, null));
            textView.setGravity(17);
            sw2.t(textView, 1, 14.0f);
            qsd.X(textView, ord.Bi, null);
            meVar.addView(textView, tzg.e(-2, -1, 17));
        }
        hp hpVar = new hp(true, true, true);
        this.b = hpVar;
        d93 d93Var = d93.h;
        hpVar.n(0.25f, 300L, d93Var);
        hpVar.setCallback(meVar);
        hpVar.w(an.M(14.0f));
        hpVar.t(qo6.M0(2131752021, null), true, true);
        hpVar.b = 5;
        hpVar.x(an.o());
        int i2 = ord.Bi;
        hpVar.u(ord.v0(null, i2, false));
        hp hpVar2 = new hp(true, true, true);
        this.c = hpVar2;
        hpVar2.n(0.25f, 300L, d93Var);
        hpVar2.setCallback(meVar);
        hpVar2.w(an.M(14.0f));
        hpVar2.x(an.o());
        hpVar2.u(ord.s(ord.v0(null, i, false), ord.q1(0.7f, ord.v0(null, i2, false))));
        hpVar2.t("", true, true);
        meVar.setContentDescription(TextUtils.concat(hpVar.i, "\t", hpVar2.i));
        addView(meVar, tzg.d(-1, 48.0f, e38.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? qo6.M0(2131752021, null) : qo6.M0(2131751973, null);
        hp hpVar = this.b;
        hpVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : an.j0(j, false, false);
        hp hpVar2 = this.c;
        hpVar2.t(j0, true, true);
        setDisabled(j <= 0);
        me meVar = this.a;
        meVar.invalidate();
        meVar.setContentDescription(TextUtils.concat(hpVar.i, "\t", hpVar2.i));
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        me meVar = this.a;
        meVar.animate().cancel();
        meVar.animate().alpha(z ? 0.65f : 1.0f).start();
        meVar.setClickable(!z);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            hp hpVar = this.b;
            if (hpVar != null) {
                hpVar.u(ord.v0(null, ord.Bi, false));
            }
            hp hpVar2 = this.c;
            if (hpVar2 != null) {
                hpVar2.u(ord.s(ord.v0(null, ord.xi, false), ord.q1(0.7f, ord.v0(null, ord.Bi, false))));
            }
            me meVar = this.a;
            if (meVar != null) {
                meVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
