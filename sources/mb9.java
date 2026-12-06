// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mb9 extends FrameLayout {
    public final hm a;
    public final /* synthetic */ nb9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb9(nb9 nb9Var, Context context) {
        super(context);
        this.b = nb9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.G6, nb9Var.getResourceProvider());
        textView.setText(fg6.M0(2131751308, null));
        addView(textView, n0f.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new hm(ul.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        nb9 nb9Var = this.b;
        i = ((e) nb9Var).currentAccount;
        String S = yw6.d0(i).S();
        hm hmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                hmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) nb9Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            hmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        hm hmVar = this.a;
        hmVar.setBounds((width - hmVar.s) - ul.M(21.0f), (getHeight() - hmVar.s) / 2, getWidth() - ul.M(21.0f), (getHeight() + hmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
    }
}
