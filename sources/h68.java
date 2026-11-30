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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h68 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final de0 d;

    public h68(Context context) {
        super(context);
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.getImageReceiver().q0(hl.M(8.0f));
        addView(de0Var, rwe.d(100, 100.0f, xd6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = xrb.G6;
        vsb.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(hl.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z = xd6.a0;
        addView(textView, rwe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        vsb.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z2 = xd6.a0;
        addView(textView2, rwe.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        vsb.X(textView3, xrb.z6, null);
        tn8.w(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((xd6.a0 ? 5 : 3) | 48);
        boolean z3 = xd6.a0;
        addView(textView3, rwe.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, TLRPC.WebDocument webDocument, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (hl.P1()) {
            min = hl.Q0();
        } else {
            Point point = hl.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - hl.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        de0 de0Var = this.d;
        if (webDocument == null || !webDocument.mime_type.startsWith("image/")) {
            textView.setLayoutParams(rwe.d(-1, -2.0f, (xd6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(rwe.d(-1, -2.0f, (xd6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(rwe.d(-1, -2.0f, (xd6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            de0Var.setVisibility(8);
            return;
        }
        boolean z = xd6.a0;
        textView.setLayoutParams(rwe.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = xd6.a0;
        textView2.setLayoutParams(rwe.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = xd6.a0;
        textView3.setLayoutParams(rwe.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        de0Var.setVisibility(0);
        Locale locale = Locale.US;
        de0Var.getImageReceiver().Z(mp5.p(y1d.c(webDocument)), se4.n(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(TLRPC.PaymentReceipt paymentReceipt, String str) {
        a(paymentReceipt.title, paymentReceipt.description, paymentReceipt.photo, str, paymentReceipt);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        h68 h68Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(hl.M(120.0f), TLObject.FLAG_30);
            h68Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            h68Var = this;
            i3 = i;
            h68Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) h68Var.c.getLayoutParams()).topMargin = hl.M(3.0f) + textView.getMeasuredHeight() + hl.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
