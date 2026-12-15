// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class a81 extends FrameLayout implements oxb {
    public final kd a;
    public final io b;
    public final io c;

    public a81(Context context) {
        super(context);
        kd kdVar = new kd((byte) 6, context, this);
        this.a = kdVar;
        int i = vxb.xi;
        kdVar.setBackground(nxb.f(i, 24.0f));
        kdVar.setImportantForAccessibility(1);
        h9f.b(kdVar, 0.02f, 1.2f);
        if (fi6.a0) {
            TextView textView = new TextView(context);
            textView.setText(fi6.M0(2131752057, null));
            textView.setGravity(17);
            zu2.r(textView, 1, 14.0f);
            xyb.X(textView, vxb.Bi, null);
            kdVar.addView(textView, x2f.e(-2, -1, 17));
        }
        io ioVar = new io(true, true, true);
        this.b = ioVar;
        f73 f73Var = f73.h;
        ioVar.n(0.25f, 300L, f73Var);
        ioVar.setCallback(kdVar);
        ioVar.w(bm.M(14.0f));
        ioVar.t(fi6.M0(2131752057, null), true, true);
        ioVar.b = 5;
        ioVar.x(bm.o());
        int i2 = vxb.Bi;
        ioVar.u(vxb.v0(null, i2, false));
        io ioVar2 = new io(true, true, true);
        this.c = ioVar2;
        ioVar2.n(0.25f, 300L, f73Var);
        ioVar2.setCallback(kdVar);
        ioVar2.w(bm.M(14.0f));
        ioVar2.x(bm.o());
        ioVar2.u(vxb.s(vxb.v0(null, i, false), vxb.p1(0.7f, vxb.v0(null, i2, false))));
        ioVar2.t("", true, true);
        kdVar.setContentDescription(TextUtils.concat(ioVar.i, "\t", ioVar2.i));
        addView(kdVar, x2f.d(-1, 48.0f, ov7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
    }

    public final void a(long j, boolean z) {
        String M0 = z ? fi6.M0(2131752057, null) : fi6.M0(2131752009, null);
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

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.xi));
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

    @Override // oxb
    public final void updateColors() {
        try {
            io ioVar = this.b;
            if (ioVar != null) {
                ioVar.u(vxb.v0(null, vxb.Bi, false));
            }
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(vxb.s(vxb.v0(null, vxb.xi, false), vxb.p1(0.7f, vxb.v0(null, vxb.Bi, false))));
            }
            kd kdVar = this.a;
            if (kdVar != null) {
                kdVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
