// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bs3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public bs3(Context context, hvb hvbVar) {
        super(context);
        setOrientation(1);
        setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        zt2.s(textView, 1, 15.0f);
        jwb.X(textView, lvb.G6, hvbVar);
        addView(textView, j0f.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        jwb.X(textView2, lvb.y6, hvbVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, j0f.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, hvbVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, j0f.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(as3 as3Var) {
        this.a.setText(as3Var.a);
        this.b.setText(as3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(as3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(as3Var.c)));
    }
}
