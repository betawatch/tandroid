// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class om2 extends FrameLayout {
    public final hn a;
    public final View b;
    public final ysb c;

    public om2(Context context, ysb ysbVar) {
        super(context);
        this.c = ysbVar;
        hn hnVar = new hn(context, false, false, false);
        this.a = hnVar;
        int i = ctb.G6;
        aub.U(hnVar, i, ysbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(ve6.a0 ? 5 : 3);
        hnVar.setImportantForAccessibility(2);
        hnVar.setOnWidthUpdatedListener(new od2(this, (byte) 9));
        addView(hnVar, uxe.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        aub.x(this, mutate, i, ysbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, uxe.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + gl.M(1.0f);
        boolean z = ve6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        ysb ysbVar = this.c;
        int v0 = ctb.v0(i, ysbVar);
        aub.U(this.a, i, ysbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
