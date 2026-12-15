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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ob8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final mf0 d;

    public ob8(Context context) {
        super(context);
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.getImageReceiver().q0(bm.M(8.0f));
        addView(mf0Var, x2f.d(100, 100.0f, fi6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = vxb.A6;
        xyb.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(bm.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((fi6.a0 ? 5 : 3) | 48);
        boolean z = fi6.a0;
        addView(textView, x2f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        xyb.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((fi6.a0 ? 5 : 3) | 48);
        boolean z2 = fi6.a0;
        addView(textView2, x2f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        xyb.X(textView3, vxb.t6, null);
        zs8.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((fi6.a0 ? 5 : 3) | 48);
        boolean z3 = fi6.a0;
        addView(textView3, x2f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, TLRPC.WebDocument webDocument, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (bm.R1()) {
            min = bm.R0();
        } else {
            Point point = bm.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - bm.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        mf0 mf0Var = this.d;
        if (webDocument == null || !webDocument.mime_type.startsWith("image/")) {
            textView.setLayoutParams(x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(x2f.d(-1, -2.0f, (fi6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            mf0Var.setVisibility(8);
            return;
        }
        boolean z = fi6.a0;
        textView.setLayoutParams(x2f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = fi6.a0;
        textView2.setLayoutParams(x2f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = fi6.a0;
        textView3.setLayoutParams(x2f.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        mf0Var.setVisibility(0);
        Locale locale = Locale.US;
        mf0Var.getImageReceiver().Z(qt5.p(b8d.c(webDocument)), go4.m(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(TLRPC.PaymentReceipt paymentReceipt, String str) {
        a(paymentReceipt.title, paymentReceipt.description, paymentReceipt.photo, str, paymentReceipt);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ob8 ob8Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_30);
            ob8Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            ob8Var = this;
            i3 = i;
            ob8Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) ob8Var.c.getLayoutParams()).topMargin = bm.M(3.0f) + textView.getMeasuredHeight() + bm.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
