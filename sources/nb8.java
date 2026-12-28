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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nb8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final cg0 d;

    public nb8(Context context) {
        super(context);
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.getImageReceiver().o0(nm.M(8.0f));
        addView(cg0Var, nqh.d(100, 100.0f, ki6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = aje.A6;
        cke.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(nm.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z = ki6.a0;
        addView(textView, nqh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cke.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z2 = ki6.a0;
        addView(textView2, nqh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        cke.X(textView3, aje.t6, null);
        vs8.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
        boolean z3 = ki6.a0;
        addView(textView3, nqh.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, f2d f2dVar, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (nm.S1()) {
            min = nm.S0();
        } else {
            Point point = nm.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - nm.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        cg0 cg0Var = this.d;
        if (f2dVar == null || !f2dVar.mime_type.startsWith("image/")) {
            textView.setLayoutParams(nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            cg0Var.setVisibility(8);
            return;
        }
        boolean z = ki6.a0;
        textView.setLayoutParams(nqh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = ki6.a0;
        textView2.setLayoutParams(nqh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = ki6.a0;
        textView3.setLayoutParams(nqh.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        cg0Var.setVisibility(0);
        Locale locale = Locale.US;
        cg0Var.getImageReceiver().X(yt5.p(zuf.c(f2dVar)), rh4.o(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(cfd cfdVar, String str) {
        a(cfdVar.title, cfdVar.description, cfdVar.photo, str, cfdVar);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        nb8 nb8Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_30);
            nb8Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            nb8Var = this;
            i3 = i;
            nb8Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) nb8Var.c.getLayoutParams()).topMargin = nm.M(3.0f) + textView.getMeasuredHeight() + nm.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
