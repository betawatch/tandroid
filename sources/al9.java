// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class al9 extends FrameLayout {
    public final nn a;
    public final /* synthetic */ bl9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al9(bl9 bl9Var, Context context) {
        super(context);
        this.b = bl9Var;
        TextView k = dd9.k(context, 1, 16.0f);
        hrd.X(k, fqd.A6, bl9Var.getResourceProvider());
        k.setText(oo6.M0(2131751273, null));
        addView(k, hyg.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new nn(an.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        bl9 bl9Var = this.b;
        i = ((e) bl9Var).currentAccount;
        String T = c57.e0(i).T();
        nn nnVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                nnVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) bl9Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i2).r.get(T);
        if (tL_availableReaction != null) {
            nnVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        nn nnVar = this.a;
        nnVar.setBounds((width - nnVar.s) - an.M(21.0f), (getHeight() - nnVar.s) / 2, getWidth() - an.M(21.0f), (getHeight() + nnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }
}
