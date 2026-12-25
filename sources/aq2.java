// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aq2 extends FrameLayout {
    public final kp a;
    public final View b;
    public final z6c c;

    public aq2(Context context, z6c z6cVar) {
        super(context);
        this.c = z6cVar;
        kp kpVar = new kp(context, false, false, false);
        this.a = kpVar;
        int i = d7c.A6;
        f8c.U(kpVar, i, z6cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(uo6.a0 ? 5 : 3);
        kpVar.setImportantForAccessibility(2);
        kpVar.setOnWidthUpdatedListener(new dd2(this, (byte) 11));
        addView(kpVar, eff.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        f8c.x(this, mutate, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, eff.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + cn.M(1.0f);
        boolean z = uo6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        z6c z6cVar = this.c;
        int u0 = d7c.u0(i, z6cVar);
        f8c.U(this.a, i, z6cVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}
