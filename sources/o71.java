// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class o71 extends FrameLayout implements tqb {
    public final zd a;
    public final io b;
    public final io c;

    public o71(Context context) {
        super(context);
        zd zdVar = new zd((byte) 6, context, this);
        this.a = zdVar;
        int i = brb.Fi;
        zdVar.setBackground(sqb.f(i, 24.0f));
        zdVar.setImportantForAccessibility(1);
        s1f.b(zdVar, 0.02f, 1.2f);
        if (nd6.a0) {
            TextView textView = new TextView(context);
            textView.setText(nd6.M0(2131752031, null));
            textView.setGravity(17);
            ht2.t(textView, 1, 14.0f);
            asb.X(textView, brb.Ji, null);
            zdVar.addView(textView, dve.e(-2, -1, 17));
        }
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        r53 r53Var = r53.h;
        ioVar.n(0.25f, 300L, r53Var);
        ioVar.setCallback(zdVar);
        ioVar.w(hm.L(14.0f));
        ioVar.t(nd6.M0(2131752031, null), true, true);
        ioVar.b = 5;
        ioVar.x(hm.o());
        int i2 = brb.Ji;
        ioVar.u(brb.w0(null, i2, false));
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.25f, 300L, r53Var);
        ioVar2.setCallback(zdVar);
        ioVar2.w(hm.L(14.0f));
        ioVar2.x(hm.o());
        ioVar2.u(brb.v(brb.w0(null, i, false), brb.p1(0.7f, brb.w0(null, i2, false))));
        ioVar2.t("", true, true);
        zdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
        addView(zdVar, dve.d(-1, 48.0f, op7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? nd6.M0(2131752031, null) : nd6.M0(2131751983, null);
        io ioVar = this.b;
        ioVar.t(M0, true, true);
        String i0 = j <= 0 ? "" : hm.i0(j, false, false);
        io ioVar2 = this.c;
        ioVar2.t(i0, true, true);
        setDisabled(j <= 0);
        zd zdVar = this.a;
        zdVar.invalidate();
        zdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Fi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        zd zdVar = this.a;
        zdVar.animate().cancel();
        zdVar.animate().alpha(z ? 0.65f : 1.0f).start();
        zdVar.setClickable(!z);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            io ioVar = this.b;
            if (ioVar != null) {
                ioVar.u(brb.w0(null, brb.Ji, false));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(brb.v(brb.w0(null, brb.Fi, false), brb.p1(0.7f, brb.w0(null, brb.Ji, false))));
            }
            zd zdVar = this.a;
            if (zdVar != null) {
                zdVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
