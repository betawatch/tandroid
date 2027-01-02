// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d5f extends FrameLayout implements xue {
    public final vf0 a;
    public final TextView b;
    public xvb c;
    public boolean d;

    public d5f(Context context) {
        super(context);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        vd4.x(textView, eve.A6, null, 1, 16.0f);
        if (md6.a0) {
            addView(vf0Var, f2i.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, f2i.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
        } else {
            addView(vf0Var, f2i.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, f2i.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = pm.M(56.0f);
            if (md6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, eve.h0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.h0);
            }
        }
    }

    public xvb getTopic() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }

    public void setTopic(xvb xvbVar) {
        this.c = xvbVar;
        boolean isEmpty = TextUtils.isEmpty(xvbVar.searchQuery);
        String str = xvbVar.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(pm.E2(str));
        } else {
            textView.setText(pm.y1(pm.E2(str), xvbVar.searchQuery, null));
        }
        vf0 vf0Var = this.a;
        dp4.p(vf0Var, xvbVar, false, false, null);
        if (vf0Var == null || vf0Var.getImageReceiver() == null || !(vf0Var.getImageReceiver().s() instanceof cp4)) {
            return;
        }
        ((cp4) vf0Var.getImageReceiver().s()).a(eve.v0(null, eve.W8, false));
    }

    @Override // xue
    public final void updateColors() {
        vf0 vf0Var = this.a;
        if (vf0Var != null) {
            try {
                if (vf0Var.getImageReceiver() == null || !(vf0Var.getImageReceiver().s() instanceof cp4)) {
                    return;
                }
                ((cp4) vf0Var.getImageReceiver().s()).a(eve.v0(null, eve.W8, false));
                vf0Var.invalidate();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
