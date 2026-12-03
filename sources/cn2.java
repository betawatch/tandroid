// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cn2 extends FrameLayout {
    public final un a;
    public final View b;
    public final stb c;

    public cn2(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        un unVar = new un(context, false, false, false);
        this.a = unVar;
        int i = xtb.G6;
        vub.U(unVar, i, stbVar);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(pf6.a0 ? 5 : 3);
        unVar.setImportantForAccessibility(2);
        unVar.setOnWidthUpdatedListener(new be2(this, (byte) 9));
        addView(unVar, tye.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        vub.x(this, mutate, i, stbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, tye.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + ol.M(1.0f);
        boolean z = pf6.a0;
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
        stb stbVar = this.c;
        int v0 = xtb.v0(i, stbVar);
        vub.U(this.a, i, stbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
