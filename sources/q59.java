// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q59 extends FrameLayout {
    public final cn a;
    public final /* synthetic */ r59 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q59(r59 r59Var, Context context) {
        super(context);
        this.b = r59Var;
        TextView k = s98.k(context, 1, 16.0f);
        fwe.X(k, eve.A6, r59Var.getResourceProvider());
        k.setText(md6.M0(2131751273, null));
        addView(k, f2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new cn(pm.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        r59 r59Var = this.b;
        i = ((e) r59Var).currentAccount;
        String T = ut6.e0(i).T();
        cn cnVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                cnVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) r59Var).currentAccount;
        tfb tfbVar = (tfb) ut6.e0(i2).r.get(T);
        if (tfbVar != null) {
            cnVar.h(tfbVar.static_icon, z);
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
