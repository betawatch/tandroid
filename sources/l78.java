// default package

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class l78 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ne0 d;

    public l78(Context context) {
        super(context);
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.getImageReceiver().q0(gl.M(8.0f));
        addView(ne0Var, vxe.d(100, 100.0f, ue6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = etb.G6;
        cub.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(gl.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z = ue6.a0;
        addView(textView, vxe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cub.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z2 = ue6.a0;
        addView(textView2, vxe.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        cub.X(textView3, etb.z6, null);
        zo8.w(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((ue6.a0 ? 5 : 3) | 48);
        boolean z3 = ue6.a0;
        addView(textView3, vxe.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, TLRPC.WebDocument webDocument, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (gl.P1()) {
            min = gl.Q0();
        } else {
            Point point = gl.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - gl.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        ne0 ne0Var = this.d;
        if (webDocument == null || !webDocument.mime_type.startsWith("image/")) {
            textView.setLayoutParams(vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            ne0Var.setVisibility(8);
            return;
        }
        boolean z = ue6.a0;
        textView.setLayoutParams(vxe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = ue6.a0;
        textView2.setLayoutParams(vxe.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = ue6.a0;
        textView3.setLayoutParams(vxe.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        ne0Var.setVisibility(0);
        Locale locale = Locale.US;
        ne0Var.getImageReceiver().Z(iq5.p(c3d.c(webDocument)), nf4.n(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(TLRPC.PaymentReceipt paymentReceipt, String str) {
        a(paymentReceipt.title, paymentReceipt.description, paymentReceipt.photo, str, paymentReceipt);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        l78 l78Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), TLObject.FLAG_30);
            l78Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            l78Var = this;
            i3 = i;
            l78Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) l78Var.c.getLayoutParams()).topMargin = gl.M(3.0f) + textView.getMeasuredHeight() + gl.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
