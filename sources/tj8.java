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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tj8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final vg0 d;

    public tj8(Context context) {
        super(context);
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.getImageReceiver().p0(an.M(8.0f));
        addView(vg0Var, tzg.d(100, 100.0f, qo6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = ord.A6;
        qsd.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(an.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z = qo6.a0;
        addView(textView, tzg.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        qsd.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z2 = qo6.a0;
        addView(textView2, tzg.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        qsd.X(textView3, ord.t6, null);
        g19.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
        boolean z3 = qo6.a0;
        addView(textView3, tzg.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, TLRPC.WebDocument webDocument, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (an.S1()) {
            min = an.S0();
        } else {
            Point point = an.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - an.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        vg0 vg0Var = this.d;
        if (webDocument == null || !webDocument.mime_type.startsWith("image/")) {
            textView.setLayoutParams(tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(tzg.d(-1, -2.0f, (qo6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            vg0Var.setVisibility(8);
            return;
        }
        boolean z = qo6.a0;
        textView.setLayoutParams(tzg.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = qo6.a0;
        textView2.setLayoutParams(tzg.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = qo6.a0;
        textView3.setLayoutParams(tzg.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        vg0Var.setVisibility(0);
        Locale locale = Locale.US;
        vg0Var.getImageReceiver().Y(oz5.p(r4f.c(webDocument)), kl4.o(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(doc docVar, String str) {
        a(docVar.title, docVar.description, docVar.photo, str, docVar);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tj8 tj8Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(an.M(120.0f), TLObject.FLAG_30);
            tj8Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            tj8Var = this;
            i3 = i;
            tj8Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) tj8Var.c.getLayoutParams()).topMargin = an.M(3.0f) + textView.getMeasuredHeight() + an.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
