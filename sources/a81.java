// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class a81 extends FrameLayout implements zxb {
    public final kd a;
    public final io b;
    public final io c;

    public a81(Context context) {
        super(context);
        kd kdVar = new kd((byte) 6, context, this);
        this.a = kdVar;
        int i = gyb.xi;
        kdVar.setBackground(yxb.f(i, 24.0f));
        kdVar.setImportantForAccessibility(1);
        v9f.b(kdVar, 0.02f, 1.2f);
        if (ki6.a0) {
            TextView textView = new TextView(context);
            textView.setText(ki6.M0(2131752057, null));
            textView.setGravity(17);
            zu2.r(textView, 1, 14.0f);
            izb.X(textView, gyb.Bi, null);
            kdVar.addView(textView, l3f.e(-2, -1, 17));
        }
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        f73 f73Var = f73.h;
        ioVar.n(0.25f, 300L, f73Var);
        ioVar.setCallback(kdVar);
        ioVar.w(bm.M(14.0f));
        ioVar.t(ki6.M0(2131752057, null), true, true);
        ioVar.b = 5;
        ioVar.x(bm.o());
        int i2 = gyb.Bi;
        ioVar.u(gyb.v0(null, i2, false));
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.25f, 300L, f73Var);
        ioVar2.setCallback(kdVar);
        ioVar2.w(bm.M(14.0f));
        ioVar2.x(bm.o());
        ioVar2.u(gyb.s(gyb.v0(null, i, false), gyb.p1(0.7f, gyb.v0(null, i2, false))));
        ioVar2.t("", true, true);
        kdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
        addView(kdVar, l3f.d(-1, 48.0f, uv7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? ki6.M0(2131752057, null) : ki6.M0(2131752009, null);
        io ioVar = this.b;
        ioVar.t(M0, true, true);
        String j0 = j <= 0 ? "" : bm.j0(j, false, false);
        io ioVar2 = this.c;
        ioVar2.t(j0, true, true);
        setDisabled(j <= 0);
        kd kdVar = this.a;
        kdVar.invalidate();
        kdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.xi));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDisabled(boolean z) {
        kd kdVar = this.a;
        kdVar.animate().cancel();
        kdVar.animate().alpha(z ? 0.65f : 1.0f).start();
        kdVar.setClickable(!z);
    }

    @Override // zxb
    public final void updateColors() {
        try {
            io ioVar = this.b;
            if (ioVar != null) {
                ioVar.u(gyb.v0(null, gyb.Bi, false));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(gyb.s(gyb.v0(null, gyb.xi, false), gyb.p1(0.7f, gyb.v0(null, gyb.Bi, false))));
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                kdVar.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
