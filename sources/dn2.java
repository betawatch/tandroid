// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dn2 extends FrameLayout {
    public final vn a;
    public final View b;
    public final stb c;

    public dn2(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        vn vnVar = new vn(context, false, false, false);
        this.a = vnVar;
        int i = wtb.G6;
        uub.U(vnVar, i, stbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(qf6.a0 ? 5 : 3);
        vnVar.setImportantForAccessibility(2);
        vnVar.setOnWidthUpdatedListener(new ce2(this, (byte) 9));
        addView(vnVar, sye.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        uub.x(this, mutate, i, stbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, sye.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + pl.M(1.0f);
        boolean z = qf6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        stb stbVar = this.c;
        int v0 = wtb.v0(i, stbVar);
        uub.U(this.a, i, stbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
