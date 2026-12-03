// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class he0 extends FrameLayout {
    public final ge0 a;
    public boolean b;
    public boolean c;
    public qic d;

    public he0(Activity activity, stb stbVar) {
        super(activity);
        ge0 ge0Var = new ge0(this, activity);
        this.a = ge0Var;
        ge0Var.setHapticFeedbackEnabled(true);
        ge0Var.setImageResource(R.drawable.smiles_tab_clear);
        uub.s(ge0Var, wtb.Jf, stbVar, PorterDuff.Mode.MULTIPLY);
        ge0Var.setScaleType(ImageView.ScaleType.CENTER);
        ge0Var.setContentDescription(qf6.M0(2131754916, null));
        ge0Var.setFocusable(true);
        ge0Var.setOnClickListener(new w10((byte) 1));
        addView(ge0Var, sye.e(36, 36, 17));
        int w0 = wtb.w0(null, wtb.i6, false);
        int M = pl.M(36.0f);
        int i = wtb.d6;
        fg0 h0 = wtb.h0(M, stbVar != null ? stbVar.i(i) : wtb.w0(null, i, false), w0);
        qub M2 = uub.M(i);
        ge0Var.setBackground(h0);
        uub.j(ge0Var, h0, M2, null, stbVar);
        ge0Var.setOutlineProvider(new ns9(18));
        ge0Var.setElevation(pl.M(1.0f));
        ge0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(qic qicVar) {
        this.d = qicVar;
    }
}
