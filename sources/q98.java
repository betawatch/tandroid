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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q98 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final gf0 d;

    public q98(Context context) {
        super(context);
        gf0 gf0Var = new gf0(context);
        this.d = gf0Var;
        gf0Var.getImageReceiver().q0(ul.M(8.0f));
        addView(gf0Var, n0f.d(100, 100.0f, fg6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = svb.G6;
        qwb.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(ul.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z = fg6.a0;
        addView(textView, n0f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        qwb.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z2 = fg6.a0;
        addView(textView2, n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        qwb.X(textView3, svb.z6, null);
        er8.w(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((fg6.a0 ? 5 : 3) | 48);
        boolean z3 = fg6.a0;
        addView(textView3, n0f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, TLRPC.WebDocument webDocument, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (ul.Q1()) {
            min = ul.Q0();
        } else {
            Point point = ul.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - ul.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        gf0 gf0Var = this.d;
        if (webDocument == null || !webDocument.mime_type.startsWith("image/")) {
            textView.setLayoutParams(n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            gf0Var.setVisibility(8);
            return;
        }
        boolean z = fg6.a0;
        textView.setLayoutParams(n0f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = fg6.a0;
        textView2.setLayoutParams(n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = fg6.a0;
        textView3.setLayoutParams(n0f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        gf0Var.setVisibility(0);
        Locale locale = Locale.US;
        gf0Var.getImageReceiver().Z(sr5.p(x5d.c(webDocument)), xg4.m(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(TLRPC.PaymentReceipt paymentReceipt, String str) {
        a(paymentReceipt.title, paymentReceipt.description, paymentReceipt.photo, str, paymentReceipt);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        q98 q98Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(ul.M(120.0f), TLObject.FLAG_30);
            q98Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            q98Var = this;
            i3 = i;
            q98Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) q98Var.c.getLayoutParams()).topMargin = ul.M(3.0f) + textView.getMeasuredHeight() + ul.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
