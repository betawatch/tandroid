// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ic9 extends FrameLayout {
    public final nm a;
    public final /* synthetic */ jc9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic9(jc9 jc9Var, Context context) {
        super(context);
        this.b = jc9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.G6, jc9Var.getResourceProvider());
        textView.setText(jh6.M0(2131751309, null));
        addView(textView, b1f.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new nm(am.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        jc9 jc9Var = this.b;
        i = ((e) jc9Var).currentAccount;
        String S = rx6.d0(i).S();
        nm nmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                nmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) jc9Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            nmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        nm nmVar = this.a;
        nmVar.setBounds((width - nmVar.s) - am.M(21.0f), (getHeight() - nmVar.s) / 2, getWidth() - am.M(21.0f), (getHeight() + nmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
    }
}
