// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class a71 extends FrameLayout implements xsb {
    public final yc a;
    public final gn b;
    public final gn c;

    public a71(Context context) {
        super(context);
        yc ycVar = new yc((byte) 6, context, this);
        this.a = ycVar;
        int i = etb.Fi;
        ycVar.setBackground(wsb.f(i, 24.0f));
        ycVar.setImportantForAccessibility(1);
        g4f.b(ycVar, 0.02f, 1.2f);
        if (ue6.a0) {
            TextView textView = new TextView(context);
            textView.setText(ue6.M0(2131752055, null));
            textView.setGravity(17);
            et2.s(textView, 1, 14.0f);
            cub.X(textView, etb.Ji, null);
            ycVar.addView(textView, vxe.e(-2, -1, 17));
        }
        gn gnVar = new gn(true, true, true);
        this.b = gnVar;
        q53 q53Var = q53.h;
        gnVar.n(0.25f, 300L, q53Var);
        gnVar.setCallback(ycVar);
        gnVar.w(gl.M(14.0f));
        gnVar.t(ue6.M0(2131752055, null), true, true);
        gnVar.b = 5;
        gnVar.x(gl.o());
        int i2 = etb.Ji;
        gnVar.u(etb.w0(null, i2, false));
        gn gnVar2 = new gn(true, true, true);
        this.c = gnVar2;
        gnVar2.n(0.25f, 300L, q53Var);
        gnVar2.setCallback(ycVar);
        gnVar2.w(gl.M(14.0f));
        gnVar2.x(gl.o());
        gnVar2.u(etb.v(etb.w0(null, i, false), etb.p1(0.7f, etb.w0(null, i2, false))));
        gnVar2.t("", true, true);
        ycVar.setContentDescription(TextUtils.concat(gnVar.i, "\t", gnVar2.i));
        addView(ycVar, vxe.d(-1, 48.0f, or7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? ue6.M0(2131752055, null) : ue6.M0(2131752007, null);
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

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Fi));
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

    @Override // xsb
    public final void updateColors() {
        try {
            gn gnVar = this.b;
            if (gnVar != null) {
                gnVar.u(etb.w0(null, etb.Ji, false));
            }
            gn gnVar2 = this.c;
            if (gnVar2 != null) {
                gnVar2.u(etb.v(etb.w0(null, etb.Fi, false), etb.p1(0.7f, etb.w0(null, etb.Ji, false))));
            }
            yc ycVar = this.a;
            if (ycVar != null) {
                ycVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
