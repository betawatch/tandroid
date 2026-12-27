// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bg0 extends FrameLayout {
    public final ag0 a;
    public boolean b;
    public boolean c;
    public ege d;

    public bg0(Activity activity, bqd bqdVar) {
        super(activity);
        ag0 ag0Var = new ag0(this, activity);
        this.a = ag0Var;
        ag0Var.setHapticFeedbackEnabled(true);
        ag0Var.setImageResource(R.drawable.smiles_tab_clear);
        hrd.s(ag0Var, fqd.Df, bqdVar, PorterDuff.Mode.MULTIPLY);
        ag0Var.setScaleType(ImageView.ScaleType.CENTER);
        ag0Var.setContentDescription(oo6.M0(2131754916, null));
        ag0Var.setFocusable(true);
        ag0Var.setOnClickListener(new o30((byte) 1));
        addView(ag0Var, hyg.e(36, 36, 17));
        int v0 = fqd.v0(null, fqd.c6, false);
        int M = an.M(36.0f);
        int i = fqd.X5;
        f3a g0 = fqd.g0(M, bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false), v0);
        drd M2 = hrd.M(i);
        ag0Var.setBackground(g0);
        hrd.j(ag0Var, g0, M2, null, bqdVar);
        ag0Var.setOutlineProvider(new j3a(18));
        ag0Var.setElevation(an.M(1.0f));
        ag0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(ege egeVar) {
        this.d = egeVar;
    }
}
