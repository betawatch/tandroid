// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class k91 extends FrameLayout implements ypd {
    public final me a;
    public final hp b;
    public final hp c;

    public k91(Context context) {
        super(context);
        me meVar = new me((byte) 6, context, this);
        this.a = meVar;
        int i = fqd.xi;
        meVar.setBackground(xpd.f(i, 24.0f));
        meVar.setImportantForAccessibility(1);
        y4h.b(meVar, 0.02f, 1.2f);
        if (oo6.a0) {
            TextView textView = new TextView(context);
            textView.setText(oo6.M0(2131752021, null));
            textView.setGravity(17);
            rw2.t(textView, 1, 14.0f);
            hrd.X(textView, fqd.Bi, null);
            meVar.addView(textView, hyg.e(-2, -1, 17));
        }
        hp hpVar = new hp(true, true, true);
        this.b = hpVar;
        c93 c93Var = c93.h;
        hpVar.n(0.25f, 300L, c93Var);
        hpVar.setCallback(meVar);
        hpVar.w(an.M(14.0f));
        hpVar.t(oo6.M0(2131752021, null), true, true);
        hpVar.b = 5;
        hpVar.x(an.o());
        int i2 = fqd.Bi;
        hpVar.u(fqd.v0(null, i2, false));
        hp hpVar2 = new hp(true, true, true);
        this.c = hpVar2;
        hpVar2.n(0.25f, 300L, c93Var);
        hpVar2.setCallback(meVar);
        hpVar2.w(an.M(14.0f));
        hpVar2.x(an.o());
        hpVar2.u(fqd.s(fqd.v0(null, i, false), fqd.q1(0.7f, fqd.v0(null, i2, false))));
        hpVar2.t("", true, true);
        meVar.setContentDescription(TextUtils.concat(hpVar.i, "\t", hpVar2.i));
        addView(meVar, hyg.d(-1, 48.0f, q28.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? oo6.M0(2131752021, null) : oo6.M0(2131751973, null);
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

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.xi));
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

    @Override // ypd
    public final void updateColors() {
        try {
            hp hpVar = this.b;
            if (hpVar != null) {
                hpVar.u(fqd.v0(null, fqd.Bi, false));
            }
            hp hpVar2 = this.c;
            if (hpVar2 != null) {
                hpVar2.u(fqd.s(fqd.v0(null, fqd.xi, false), fqd.q1(0.7f, fqd.v0(null, fqd.Bi, false))));
            }
            me meVar = this.a;
            if (meVar != null) {
                meVar.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
