// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qe9 extends FrameLayout {
    public final an a;
    public final /* synthetic */ re9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe9(re9 re9Var, Context context) {
        super(context);
        this.b = re9Var;
        TextView k = y69.k(context, 1, 16.0f);
        ane.X(k, yle.A6, re9Var.getResourceProvider());
        k.setText(fj6.M0(2131751273, null));
        addView(k, euh.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new an(nm.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        re9 re9Var = this.b;
        i = ((e) re9Var).currentAccount;
        String T = zz6.e0(i).T();
        an anVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                anVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) re9Var).currentAccount;
        lsb lsbVar = (lsb) zz6.e0(i2).r.get(T);
        if (lsbVar != null) {
            anVar.i(lsbVar.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        an anVar = this.a;
        anVar.setBounds((width - anVar.s) - nm.M(21.0f), (getHeight() - anVar.s) / 2, getWidth() - nm.M(21.0f), (getHeight() + anVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }
}
