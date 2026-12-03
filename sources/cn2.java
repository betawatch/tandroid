// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cn2 extends FrameLayout {
    public final un a;
    public final View b;
    public final rtb c;

    public cn2(Context context, rtb rtbVar) {
        super(context);
        this.c = rtbVar;
        un unVar = new un(context, false, false, false);
        this.a = unVar;
        int i = wtb.G6;
        uub.U(unVar, i, rtbVar);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(of6.a0 ? 5 : 3);
        unVar.setImportantForAccessibility(2);
        unVar.setOnWidthUpdatedListener(new be2(this, (byte) 9));
        addView(unVar, sye.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        uub.x(this, mutate, i, rtbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, sye.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + ol.M(1.0f);
        boolean z = of6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        rtb rtbVar = this.c;
        int v0 = wtb.v0(i, rtbVar);
        uub.U(this.a, i, rtbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
