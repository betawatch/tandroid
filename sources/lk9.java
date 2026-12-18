// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lk9 extends FrameLayout {
    public final pm a;
    public final /* synthetic */ mk9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk9(mk9 mk9Var, Context context) {
        super(context);
        this.b = mk9Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.A6, mk9Var.getResourceProvider());
        textView.setText(on6.M0(2131751309, null));
        addView(textView, zdf.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new pm(cm.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        mk9 mk9Var = this.b;
        i = ((e) mk9Var).currentAccount;
        String S = l47.d0(i).S();
        pm pmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                pmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) mk9Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i2).r.get(S);
        if (tL_availableReaction != null) {
            pmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        pm pmVar = this.a;
        pmVar.setBounds((width - pmVar.s) - cm.M(21.0f), (getHeight() - pmVar.s) / 2, getWidth() - cm.M(21.0f), (getHeight() + pmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
    }
}
