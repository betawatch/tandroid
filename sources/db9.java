// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class db9 extends FrameLayout {
    public final cm a;
    public final /* synthetic */ eb9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db9(eb9 eb9Var, Context context) {
        super(context);
        this.b = eb9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.G6, eb9Var.getResourceProvider());
        textView.setText(ag6.M0(2131751307, null));
        addView(textView, j0f.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new cm(pl.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        eb9 eb9Var = this.b;
        i = ((e) eb9Var).currentAccount;
        String S = sw6.d0(i).S();
        cm cmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                cmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) eb9Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            cmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        cm cmVar = this.a;
        cmVar.setBounds((width - cmVar.s) - pl.M(21.0f), (getHeight() - cmVar.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + cmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }
}
