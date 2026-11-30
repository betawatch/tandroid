// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ul2 extends FrameLayout {
    public final hn a;
    public final View b;
    public final kqb c;

    public ul2(Context context, kqb kqbVar) {
        super(context);
        this.c = kqbVar;
        hn hnVar = new hn(context, false, false, false);
        this.a = hnVar;
        int i = pqb.G6;
        nrb.U(hnVar, i, kqbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(sc6.a0 ? 5 : 3);
        hnVar.setImportantForAccessibility(2);
        hnVar.setOnWidthUpdatedListener(new ee2(this, (byte) 7));
        addView(hnVar, que.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        nrb.x(this, mutate, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, que.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + gl.M(1.0f);
        boolean z = sc6.a0;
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
        kqb kqbVar = this.c;
        int v0 = pqb.v0(i, kqbVar);
        nrb.U(this.a, i, kqbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
