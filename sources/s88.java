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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s88 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final wf0 d;

    public s88(Context context) {
        super(context);
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.getImageReceiver().o0(pm.M(8.0f));
        addView(wf0Var, g2i.d(100, 100.0f, rf6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = ave.A6;
        bwe.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(pm.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z = rf6.a0;
        addView(textView, g2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        bwe.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z2 = rf6.a0;
        addView(textView2, g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        bwe.X(textView3, ave.t6, null);
        qp8.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z3 = rf6.a0;
        addView(textView3, g2i.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, ocd ocdVar, String str3, Object obj) {
        int min;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (pm.S1()) {
            min = pm.S0();
        } else {
            Point point = pm.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - pm.M(2.0f));
        int i = (int) (640.0f / M);
        int i2 = (int) (360.0f / M);
        wf0 wf0Var = this.d;
        if (ocdVar == null || !ocdVar.mime_type.startsWith("image/")) {
            textView.setLayoutParams(g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            wf0Var.setVisibility(8);
            return;
        }
        boolean z = rf6.a0;
        textView.setLayoutParams(g2i.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = rf6.a0;
        textView2.setLayoutParams(g2i.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = rf6.a0;
        textView3.setLayoutParams(g2i.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        wf0Var.setVisibility(0);
        Locale locale = Locale.US;
        wf0Var.getImageReceiver().X(tq5.p(o6g.c(ocdVar)), of4.p(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(lqd lqdVar, String str) {
        a(lqdVar.title, lqdVar.description, lqdVar.photo, str, lqdVar);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        s88 s88Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(pm.M(120.0f), TLObject.FLAG_30);
            s88Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            s88Var = this;
            i3 = i;
            s88Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) s88Var.c.getLayoutParams()).topMargin = pm.M(3.0f) + textView.getMeasuredHeight() + pm.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
