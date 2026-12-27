// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tp2 extends FrameLayout {
    public final ip a;
    public final View b;
    public final bqd c;

    public tp2(Context context, bqd bqdVar) {
        super(context);
        this.c = bqdVar;
        ip ipVar = new ip(context, false, false, false);
        this.a = ipVar;
        int i = fqd.A6;
        hrd.U(ipVar, i, bqdVar);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(oo6.a0 ? 5 : 3);
        ipVar.setImportantForAccessibility(2);
        ipVar.setOnWidthUpdatedListener(new wc2(this, (byte) 11));
        addView(ipVar, hyg.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        hrd.x(this, mutate, i, bqdVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, hyg.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + an.M(1.0f);
        boolean z = oo6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        bqd bqdVar = this.c;
        int u0 = fqd.u0(i, bqdVar);
        hrd.U(this.a, i, bqdVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
