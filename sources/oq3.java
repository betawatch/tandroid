// default package

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oq3 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final LimitPreviewView c;

    public oq3(Context context, ave aveVar) {
        super(context);
        setOrientation(1);
        setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        TextView textView = new TextView(context);
        this.a = textView;
        sr2.s(textView, 1, 15.0f);
        fwe.X(textView, eve.A6, aveVar);
        addView(textView, f2i.q(-1, -2, 0.0f, 0, 16, 0, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        fwe.X(textView2, eve.s6, aveVar);
        textView2.setTextSize(1, 14.0f);
        addView(textView2, f2i.q(-1, -2, 0.0f, 0, 16, 1, 16, 0));
        LimitPreviewView limitPreviewView = new LimitPreviewView(context, 0, 10, 20, aveVar);
        this.c = limitPreviewView;
        addView(limitPreviewView, f2i.q(-1, -2, 0.0f, 0, 0, 8, 0, 21));
    }

    public final void a(nq3 nq3Var) {
        this.a.setText(nq3Var.a);
        this.b.setText(nq3Var.b);
        LimitPreviewView limitPreviewView = this.c;
        limitPreviewView.w.setText(String.format("%d", Integer.valueOf(nq3Var.d)));
        limitPreviewView.x.setText(String.format("%d", Integer.valueOf(nq3Var.c)));
    }
}
