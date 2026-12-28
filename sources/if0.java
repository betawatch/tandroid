// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class if0 extends FrameLayout {
    public final hf0 a;
    public boolean b;
    public boolean c;
    public d8f d;

    public if0(Activity activity, wie wieVar) {
        super(activity);
        hf0 hf0Var = new hf0(this, activity);
        this.a = hf0Var;
        hf0Var.setHapticFeedbackEnabled(true);
        hf0Var.setImageResource(R.drawable.smiles_tab_clear);
        cke.s(hf0Var, aje.Df, wieVar, PorterDuff.Mode.MULTIPLY);
        hf0Var.setScaleType(ImageView.ScaleType.CENTER);
        hf0Var.setContentDescription(ki6.M0(2131754916, null));
        hf0Var.setFocusable(true);
        hf0Var.setOnClickListener(new z20((byte) 1));
        addView(hf0Var, nqh.e(36, 36, 17));
        int v0 = aje.v0(null, aje.c6, false);
        int M = nm.M(36.0f);
        int i = aje.X5;
        wu9 g0 = aje.g0(M, wieVar != null ? wieVar.h(i) : aje.v0(null, i, false), v0);
        yje M2 = cke.M(i);
        hf0Var.setBackground(g0);
        cke.j(hf0Var, g0, M2, null, wieVar);
        hf0Var.setOutlineProvider(new av9(18));
        hf0Var.setElevation(nm.M(1.0f));
        hf0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(d8f d8fVar) {
        this.d = d8fVar;
    }
}
