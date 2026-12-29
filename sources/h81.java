// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class h81 extends FrameLayout implements rle {
    public final ie a;
    public final uo b;
    public final uo c;

    public h81(Context context) {
        super(context);
        ie ieVar = new ie((byte) 7, context, this);
        this.a = ieVar;
        int i = yle.xi;
        ieVar.setBackground(qle.f(i, 24.0f));
        ieVar.setImportantForAccessibility(1);
        u0i.b(ieVar, 0.02f, 1.2f);
        if (fj6.a0) {
            TextView textView = new TextView(context);
            textView.setText(fj6.M0(2131752021, null));
            textView.setGravity(17);
            eu2.t(textView, 1, 14.0f);
            ane.X(textView, yle.Bi, null);
            ieVar.addView(textView, euh.e(-2, -1, 17));
        }
        uo uoVar = new uo(true, true, true);
        this.b = uoVar;
        i63 i63Var = i63.h;
        uoVar.n(0.25f, 300L, i63Var);
        uoVar.setCallback(ieVar);
        uoVar.w(nm.M(14.0f));
        uoVar.t(fj6.M0(2131752021, null), true, true);
        uoVar.b = 5;
        uoVar.x(nm.o());
        int i2 = yle.Bi;
        uoVar.u(yle.v0(null, i2, false));
        uo uoVar2 = new uo(true, true, true);
        this.c = uoVar2;
        uoVar2.n(0.25f, 300L, i63Var);
        uoVar2.setCallback(ieVar);
        uoVar2.w(nm.M(14.0f));
        uoVar2.x(nm.o());
        uoVar2.u(yle.s(yle.v0(null, i, false), yle.q1(0.7f, yle.v0(null, i2, false))));
        uoVar2.t("", true, true);
        ieVar.setContentDescription(TextUtils.concat(uoVar.i, "\t", uoVar2.i));
        addView(ieVar, euh.d(-1, 48.0f, ex7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? fj6.M0(2131752021, null) : fj6.M0(2131751973, null);
        uo uoVar = this.b;
        uoVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : nm.j0(j, false, false);
        uo uoVar2 = this.c;
        uoVar2.t(j0, true, true);
        setDisabled(j <= 0);
        ie ieVar = this.a;
        ieVar.invalidate();
        ieVar.setContentDescription(TextUtils.concat(uoVar.i, "\t", uoVar2.i));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        ie ieVar = this.a;
        ieVar.animate().cancel();
        ieVar.animate().alpha(z ? 0.65f : 1.0f).start();
        ieVar.setClickable(!z);
    }

    @Override // rle
    public final void updateColors() {
        try {
            uo uoVar = this.b;
            if (uoVar != null) {
                uoVar.u(yle.v0(null, yle.Bi, false));
            }
            uo uoVar2 = this.c;
            if (uoVar2 != null) {
                uoVar2.u(yle.s(yle.v0(null, yle.xi, false), yle.q1(0.7f, yle.v0(null, yle.Bi, false))));
            }
            ie ieVar = this.a;
            if (ieVar != null) {
                ieVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
