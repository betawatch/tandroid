// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ln2 extends FrameLayout {
    public final io a;
    public final View b;
    public final iwb c;

    public ln2(Context context, iwb iwbVar) {
        super(context);
        this.c = iwbVar;
        io ioVar = new io(context, false, false, false);
        this.a = ioVar;
        int i = nwb.G6;
        lxb.U(ioVar, i, iwbVar);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setGravity(kh6.a0 ? 5 : 3);
        ioVar.setImportantForAccessibility(2);
        ioVar.setOnWidthUpdatedListener(new ab2(this, (byte) 11));
        addView(ioVar, k1f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        lxb.x(this, mutate, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, k1f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + bm.M(1.0f);
        boolean z = kh6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        iwb iwbVar = this.c;
        int w0 = nwb.w0(i, iwbVar);
        lxb.U(this.a, i, iwbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
    }
}
