// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class he0 extends FrameLayout {
    public final ge0 a;
    public boolean b;
    public boolean c;
    public fkc d;

    public he0(Activity activity, hvb hvbVar) {
        super(activity);
        ge0 ge0Var = new ge0(this, activity);
        this.a = ge0Var;
        ge0Var.setHapticFeedbackEnabled(true);
        ge0Var.setImageResource(R.drawable.smiles_tab_clear);
        jwb.s(ge0Var, lvb.Jf, hvbVar, PorterDuff.Mode.MULTIPLY);
        ge0Var.setScaleType(ImageView.ScaleType.CENTER);
        ge0Var.setContentDescription(ag6.M0(2131754916, null));
        ge0Var.setFocusable(true);
        ge0Var.setOnClickListener(new w10((byte) 1));
        addView(ge0Var, j0f.e(36, 36, 17));
        int w0 = lvb.w0(null, lvb.i6, false);
        int M = pl.M(36.0f);
        int i = lvb.d6;
        fg0 h0 = lvb.h0(M, hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false), w0);
        fwb M2 = jwb.M(i);
        ge0Var.setBackground(h0);
        jwb.j(ge0Var, h0, M2, null, hvbVar);
        ge0Var.setOutlineProvider(new st9(18));
        ge0Var.setElevation(pl.M(1.0f));
        ge0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(fkc fkcVar) {
        this.d = fkcVar;
    }
}
