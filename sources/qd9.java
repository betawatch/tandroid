// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qd9 extends FrameLayout {
    public final om a;
    public final /* synthetic */ rd9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd9(rd9 rd9Var, Context context) {
        super(context);
        this.b = rd9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        izb.X(textView, gyb.A6, rd9Var.getResourceProvider());
        textView.setText(ki6.M0(2131751309, null));
        addView(textView, l3f.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new om(bm.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        rd9 rd9Var = this.b;
        i = ((e) rd9Var).currentAccount;
        String S = sy6.d0(i).S();
        om omVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                omVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) rd9Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            omVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        om omVar = this.a;
        omVar.setBounds((width - omVar.s) - bm.M(21.0f), (getHeight() - omVar.s) / 2, getWidth() - bm.M(21.0f), (getHeight() + omVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }
}
