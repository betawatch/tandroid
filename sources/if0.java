// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class if0 extends FrameLayout {
    public final hf0 a;
    public boolean b;
    public boolean c;
    public ubf d;

    public if0(Activity activity, ule uleVar) {
        super(activity);
        hf0 hf0Var = new hf0(this, activity);
        this.a = hf0Var;
        hf0Var.setHapticFeedbackEnabled(true);
        hf0Var.setImageResource(R.drawable.smiles_tab_clear);
        ane.s(hf0Var, yle.Df, uleVar, PorterDuff.Mode.MULTIPLY);
        hf0Var.setScaleType(ImageView.ScaleType.CENTER);
        hf0Var.setContentDescription(fj6.M0(2131754916, null));
        hf0Var.setFocusable(true);
        hf0Var.setOnClickListener(new z20((byte) 1));
        addView(hf0Var, euh.e(36, 36, 17));
        int v0 = yle.v0(null, yle.c6, false);
        int M = nm.M(36.0f);
        int i = yle.X5;
        qw9 g0 = yle.g0(M, uleVar != null ? uleVar.h(i) : yle.v0(null, i, false), v0);
        wme M2 = ane.M(i);
        hf0Var.setBackground(g0);
        ane.j(hf0Var, g0, M2, null, uleVar);
        hf0Var.setOutlineProvider(new uw9(18));
        hf0Var.setElevation(nm.M(1.0f));
        hf0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(ubf ubfVar) {
        this.d = ubfVar;
    }
}
