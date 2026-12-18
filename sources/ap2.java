// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ap2 extends FrameLayout {
    public final ko a;
    public final View b;
    public final f6c c;

    public ap2(Context context, f6c f6cVar) {
        super(context);
        this.c = f6cVar;
        ko koVar = new ko(context, false, false, false);
        this.a = koVar;
        int i = j6c.A6;
        m7c.U(koVar, i, f6cVar);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setGravity(on6.a0 ? 5 : 3);
        koVar.setImportantForAccessibility(2);
        koVar.setOnWidthUpdatedListener(new og2(this, (byte) 8));
        addView(koVar, zdf.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        m7c.x(this, mutate, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, zdf.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + cm.M(1.0f);
        boolean z = on6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        f6c f6cVar = this.c;
        int u0 = j6c.u0(i, f6cVar);
        m7c.U(this.a, i, f6cVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
