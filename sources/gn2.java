// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gn2 extends FrameLayout {
    public final ao a;
    public final View b;
    public final nvb c;

    public gn2(Context context, nvb nvbVar) {
        super(context);
        this.c = nvbVar;
        ao aoVar = new ao(context, false, false, false);
        this.a = aoVar;
        int i = svb.G6;
        qwb.U(aoVar, i, nvbVar);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setGravity(fg6.a0 ? 5 : 3);
        aoVar.setImportantForAccessibility(2);
        aoVar.setOnWidthUpdatedListener(new ge2(this, (byte) 9));
        addView(aoVar, n0f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        qwb.x(this, mutate, i, nvbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, n0f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + ul.M(1.0f);
        boolean z = fg6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        nvb nvbVar = this.c;
        int w0 = svb.w0(i, nvbVar);
        qwb.U(this.a, i, nvbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
    }
}
