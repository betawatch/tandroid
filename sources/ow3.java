// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ow3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public ow3(Context context, bqd bqdVar) {
        super(context);
        setOrientation(1);
        setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        rw2.t(textView, 1, 15.0f);
        hrd.X(textView, fqd.A6, bqdVar);
        addView(textView, hyg.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        hrd.X(textView2, fqd.s6, bqdVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, hyg.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, bqdVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, hyg.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(nw3 nw3Var) {
        this.a.setText(nw3Var.a);
        this.b.setText(nw3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(nw3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(nw3Var.c)));
    }
}
