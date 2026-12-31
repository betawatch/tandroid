// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class f99 extends FrameLayout {
    public final cn a;
    public final /* synthetic */ g99 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f99(g99 g99Var, Context context) {
        super(context);
        this.b = g99Var;
        TextView k = dd8.k(context, 1, 16.0f);
        bwe.X(k, ave.A6, g99Var.getResourceProvider());
        k.setText(rf6.M0(2131751273, null));
        addView(k, g2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new cn(pm.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        g99 g99Var = this.b;
        i = ((e) g99Var).currentAccount;
        String T = cw6.e0(i).T();
        cn cnVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                cnVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) g99Var).currentAccount;
        blb blbVar = (blb) cw6.e0(i2).r.get(T);
        if (blbVar != null) {
            cnVar.i(blbVar.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        cn cnVar = this.a;
        cnVar.setBounds((width - cnVar.s) - pm.M(21.0f), (getHeight() - cnVar.s) / 2, getWidth() - pm.M(21.0f), (getHeight() + cnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }
}
