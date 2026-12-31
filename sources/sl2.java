// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sl2 extends FrameLayout {
    public final xo a;
    public final View b;
    public final wue c;

    public sl2(Context context, wue wueVar) {
        super(context);
        this.c = wueVar;
        xo xoVar = new xo(context, false, false, false);
        this.a = xoVar;
        int i = ave.A6;
        bwe.U(xoVar, i, wueVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(rf6.a0 ? 5 : 3);
        xoVar.setImportantForAccessibility(2);
        xoVar.setOnWidthUpdatedListener(new p92(this, (byte) 11));
        addView(xoVar, g2i.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        bwe.x(this, mutate, i, wueVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, g2i.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + pm.M(1.0f);
        boolean z = rf6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        wue wueVar = this.c;
        int u0 = ave.u0(i, wueVar);
        bwe.U(this.a, i, wueVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
