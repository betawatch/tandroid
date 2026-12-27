// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q0e extends FrameLayout implements ypd {
    public final vg0 a;
    public final TextView b;
    public TLRPC.TL_forumTopic c;
    public boolean d;

    public q0e(Context context) {
        super(context);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        TextView textView = new TextView(context);
        this.b = textView;
        jl4.w(textView, fqd.A6, null, 1, 16.0f);
        if (oo6.a0) {
            addView(vg0Var, hyg.d(30, 30.0f, 21, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, hyg.d(-1, -2.0f, 21, 12.0f, 0.0f, 56.0f, 0.0f));
        } else {
            addView(vg0Var, hyg.d(30, 30.0f, 16, 12.0f, 0.0f, 12.0f, 0.0f));
            addView(textView, hyg.d(-1, -2.0f, 16, 56.0f, 0.0f, 12.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            int M = an.M(56.0f);
            if (oo6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, fqd.h0);
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, fqd.h0);
            }
        }
    }

    public TLRPC.TL_forumTopic getTopic() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }

    public void setTopic(TLRPC.TL_forumTopic tL_forumTopic) {
        this.c = tL_forumTopic;
        boolean isEmpty = TextUtils.isEmpty(tL_forumTopic.searchQuery);
        String str = tL_forumTopic.title;
        TextView textView = this.b;
        if (isEmpty) {
            textView.setText(an.E2(str));
        } else {
            textView.setText(an.y1(an.E2(str), tL_forumTopic.searchQuery, null));
        }
        vg0 vg0Var = this.a;
        ix4.p(vg0Var, tL_forumTopic, false, false, null);
        if (vg0Var == null || vg0Var.getImageReceiver() == null || !(vg0Var.getImageReceiver().s() instanceof hx4)) {
            return;
        }
        ((hx4) vg0Var.getImageReceiver().s()).a(fqd.v0(null, fqd.W8, false));
    }

    @Override // ypd
    public final void updateColors() {
        vg0 vg0Var = this.a;
        if (vg0Var != null) {
            try {
                if (vg0Var.getImageReceiver() == null || !(vg0Var.getImageReceiver().s() instanceof hx4)) {
                    return;
                }
                ((hx4) vg0Var.getImageReceiver().s()).a(fqd.v0(null, fqd.W8, false));
                vg0Var.invalidate();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
