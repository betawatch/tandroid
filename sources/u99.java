// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u99 extends FrameLayout {
    public final bm a;
    public final /* synthetic */ v99 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u99(v99 v99Var, Context context) {
        super(context);
        this.b = v99Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.G6, v99Var.getResourceProvider());
        textView.setText(of6.M0(2131751307, null));
        addView(textView, sye.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new bm(ol.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        v99 v99Var = this.b;
        i = ((e) v99Var).currentAccount;
        String S = gw6.d0(i).S();
        bm bmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                bmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) v99Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            bmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        bm bmVar = this.a;
        bmVar.setBounds((width - bmVar.s) - ol.M(21.0f), (getHeight() - bmVar.s) / 2, getWidth() - ol.M(21.0f), (getHeight() + bmVar.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        b();
        this.a.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }
}
