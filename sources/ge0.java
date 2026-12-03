// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ge0 extends FrameLayout {
    public final fe0 a;
    public boolean b;
    public boolean c;
    public qic d;

    public ge0(Activity activity, stb stbVar) {
        super(activity);
        fe0 fe0Var = new fe0(this, activity);
        this.a = fe0Var;
        fe0Var.setHapticFeedbackEnabled(true);
        fe0Var.setImageResource(R.drawable.smiles_tab_clear);
        vub.s(fe0Var, xtb.Jf, stbVar, PorterDuff.Mode.MULTIPLY);
        fe0Var.setScaleType(ImageView.ScaleType.CENTER);
        fe0Var.setContentDescription(pf6.M0(2131754916, null));
        fe0Var.setFocusable(true);
        fe0Var.setOnClickListener(new v10((byte) 1));
        addView(fe0Var, tye.e(36, 36, 17));
        int w0 = xtb.w0(null, xtb.i6, false);
        int M = ol.M(36.0f);
        int i = xtb.d6;
        eg0 h0 = xtb.h0(M, stbVar != null ? stbVar.i(i) : xtb.w0(null, i, false), w0);
        rub M2 = vub.M(i);
        fe0Var.setBackground(h0);
        vub.j(fe0Var, h0, M2, null, stbVar);
        fe0Var.setOutlineProvider(new ns9(18));
        fe0Var.setElevation(ol.M(1.0f));
        fe0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(qic qicVar) {
        this.d = qicVar;
    }
}
