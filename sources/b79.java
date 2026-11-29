// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b79 extends FrameLayout {
    public final um a;
    public final /* synthetic */ c79 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b79(c79 c79Var, Context context) {
        super(context);
        this.b = c79Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.G6, c79Var.getResourceProvider());
        textView.setText(nd6.M0(2131751283, null));
        addView(textView, dve.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new um(hm.L(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        c79 c79Var = this.b;
        i = ((e) c79Var).currentAccount;
        String S = iu6.d0(i).S();
        um umVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                umVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) c79Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            umVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        um umVar = this.a;
        umVar.setBounds((width - umVar.s) - hm.L(21.0f), (getHeight() - umVar.s) / 2, getWidth() - hm.L(21.0f), (getHeight() + umVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
    }
}
