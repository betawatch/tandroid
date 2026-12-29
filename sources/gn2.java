// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gn2 extends FrameLayout {
    public final vo a;
    public final View b;
    public final ule c;

    public gn2(Context context, ule uleVar) {
        super(context);
        this.c = uleVar;
        vo voVar = new vo(context, false, false, false);
        this.a = voVar;
        int i = yle.A6;
        ane.U(voVar, i, uleVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(fj6.a0 ? 5 : 3);
        voVar.setImportantForAccessibility(2);
        voVar.setOnWidthUpdatedListener(new wa2(this, (byte) 11));
        addView(voVar, euh.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        ane.x(this, mutate, i, uleVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, euh.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + nm.M(1.0f);
        boolean z = fj6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        ule uleVar = this.c;
        int u0 = yle.u0(i, uleVar);
        ane.U(this.a, i, uleVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
