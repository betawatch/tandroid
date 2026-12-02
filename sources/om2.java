// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class om2 extends FrameLayout {
    public final hn a;
    public final View b;
    public final atb c;

    public om2(Context context, atb atbVar) {
        super(context);
        this.c = atbVar;
        hn hnVar = new hn(context, false, false, false);
        this.a = hnVar;
        int i = etb.G6;
        cub.U(hnVar, i, atbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(ue6.a0 ? 5 : 3);
        hnVar.setImportantForAccessibility(2);
        hnVar.setOnWidthUpdatedListener(new od2(this, (byte) 9));
        addView(hnVar, vxe.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        cub.x(this, mutate, i, atbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, vxe.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + gl.M(1.0f);
        boolean z = ue6.a0;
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
        atb atbVar = this.c;
        int v0 = etb.v0(i, atbVar);
        cub.U(this.a, i, atbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}
