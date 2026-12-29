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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hd8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final cg0 d;

    public hd8(Context context) {
        super(context);
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.getImageReceiver().o0(nm.M(8.0f));
        addView(cg0Var, euh.d(100, 100.0f, fj6.a0 ? 5 : 3, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i = yle.A6;
        ane.X(textView, i, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(nm.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z = fj6.a0;
        addView(textView, euh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        ane.X(textView2, i, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z2 = fj6.a0;
        addView(textView2, euh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        ane.X(textView3, yle.t6, null);
        nu8.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
        boolean z3 = fj6.a0;
        addView(textView3, euh.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 9.0f));
    }

    public final void a(String str, String str2, z4d z4dVar, String str3, Object obj) {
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
        if (z4dVar == null || !z4dVar.mime_type.startsWith("image/")) {
            textView.setLayoutParams(euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, 17.0f, 9.0f, 17.0f, 0.0f));
            textView2.setLayoutParams(euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, 17.0f, 33.0f, 17.0f, 0.0f));
            textView3.setLayoutParams(euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, 17.0f, 90.0f, 17.0f, 9.0f));
            cg0Var.setVisibility(8);
            return;
        }
        boolean z = fj6.a0;
        textView.setLayoutParams(euh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 10.0f : 123.0f, 9.0f, z ? 123.0f : 10.0f, 0.0f));
        boolean z2 = fj6.a0;
        textView2.setLayoutParams(euh.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 10.0f : 123.0f, 33.0f, z2 ? 123.0f : 10.0f, 0.0f));
        boolean z3 = fj6.a0;
        textView3.setLayoutParams(euh.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 10.0f : 123.0f, 90.0f, z3 ? 123.0f : 10.0f, 0.0f));
        cg0Var.setVisibility(0);
        Locale locale = Locale.US;
        cg0Var.getImageReceiver().X(au5.p(wyf.c(z4dVar)), sh4.o(i, i2, "_"), null, null, null, -1L, null, obj, 1);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(whd whdVar, String str) {
        a(whdVar.title, whdVar.description, whdVar.photo, str, whdVar);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hd8 hd8Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_30);
            hd8Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            hd8Var = this;
            i3 = i;
            hd8Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) hd8Var.c.getLayoutParams()).topMargin = nm.M(3.0f) + textView.getMeasuredHeight() + nm.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), TLObject.FLAG_30), i4);
    }
}
