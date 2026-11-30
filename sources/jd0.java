// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jd0 extends FrameLayout {
    public final id0 a;
    public boolean b;
    public boolean c;
    public ngc d;

    public jd0(Activity activity, trb trbVar) {
        super(activity);
        id0 id0Var = new id0(this, activity);
        this.a = id0Var;
        id0Var.setHapticFeedbackEnabled(true);
        id0Var.setImageResource(R.drawable.smiles_tab_clear);
        vsb.s(id0Var, xrb.Jf, trbVar, PorterDuff.Mode.MULTIPLY);
        id0Var.setScaleType(ImageView.ScaleType.CENTER);
        id0Var.setContentDescription(xd6.M0(2131754916, null));
        id0Var.setFocusable(true);
        id0Var.setOnClickListener(new x00((byte) 1));
        addView(id0Var, rwe.e(36, 36, 17));
        int w0 = xrb.w0(null, xrb.i6, false);
        int M = hl.M(36.0f);
        int i = xrb.d6;
        hf0 h0 = xrb.h0(M, trbVar != null ? trbVar.h(i) : xrb.w0(null, i, false), w0);
        rsb M2 = vsb.M(i);
        id0Var.setBackground(h0);
        vsb.j(id0Var, h0, M2, null, trbVar);
        id0Var.setOutlineProvider(new tq9(18));
        id0Var.setElevation(hl.M(1.0f));
        id0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(ngc ngcVar) {
        this.d = ngcVar;
    }
}
