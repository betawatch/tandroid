// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class g81 extends FrameLayout implements tie {
    public final ie a;
    public final uo b;
    public final uo c;

    public g81(Context context) {
        super(context);
        ie ieVar = new ie((byte) 7, context, this);
        this.a = ieVar;
        int i = aje.xi;
        ieVar.setBackground(sie.f(i, 24.0f));
        ieVar.setImportantForAccessibility(1);
        cxh.b(ieVar, 0.02f, 1.2f);
        if (ki6.a0) {
            TextView textView = new TextView(context);
            textView.setText(ki6.M0(2131752021, null));
            textView.setGravity(17);
            du2.t(textView, 1, 14.0f);
            cke.X(textView, aje.Bi, null);
            ieVar.addView(textView, nqh.e(-2, -1, 17));
        }
        uo uoVar = new uo(true, true, true);
        this.b = uoVar;
        h63 h63Var = h63.h;
        uoVar.n(0.25f, 300L, h63Var);
        uoVar.setCallback(ieVar);
        uoVar.w(nm.M(14.0f));
        uoVar.t(ki6.M0(2131752021, null), true, true);
        uoVar.b = 5;
        uoVar.x(nm.o());
        int i2 = aje.Bi;
        uoVar.u(aje.v0(null, i2, false));
        uo uoVar2 = new uo(true, true, true);
        this.c = uoVar2;
        uoVar2.n(0.25f, 300L, h63Var);
        uoVar2.setCallback(ieVar);
        uoVar2.w(nm.M(14.0f));
        uoVar2.x(nm.o());
        uoVar2.u(aje.s(aje.v0(null, i, false), aje.q1(0.7f, aje.v0(null, i2, false))));
        uoVar2.t("", true, true);
        ieVar.setContentDescription(TextUtils.concat(uoVar.i, "\t", uoVar2.i));
        addView(ieVar, nqh.d(-1, 48.0f, yv7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? ki6.M0(2131752021, null) : ki6.M0(2131751973, null);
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

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.xi));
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

    @Override // tie
    public final void updateColors() {
        try {
            uo uoVar = this.b;
            if (uoVar != null) {
                uoVar.u(aje.v0(null, aje.Bi, false));
            }
            uo uoVar2 = this.c;
            if (uoVar2 != null) {
                uoVar2.u(aje.s(aje.v0(null, aje.xi, false), aje.q1(0.7f, aje.v0(null, aje.Bi, false))));
            }
            ie ieVar = this.a;
            if (ieVar != null) {
                ieVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
