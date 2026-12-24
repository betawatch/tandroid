// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dg0 extends FrameLayout {
    public final cg0 a;
    public boolean b;
    public boolean c;
    public kyc d;

    public dg0(Activity activity, h8c h8cVar) {
        super(activity);
        cg0 cg0Var = new cg0(this, activity);
        this.a = cg0Var;
        cg0Var.setHapticFeedbackEnabled(true);
        cg0Var.setImageResource(R.drawable.smiles_tab_clear);
        n9c.s(cg0Var, l8c.Df, h8cVar, PorterDuff.Mode.MULTIPLY);
        cg0Var.setScaleType(ImageView.ScaleType.CENTER);
        cg0Var.setContentDescription(xo6.M0(2131754916, null));
        cg0Var.setFocusable(true);
        cg0Var.setOnClickListener(new q30((byte) 1));
        addView(cg0Var, mgf.e(36, 36, 17));
        int v0 = l8c.v0(null, l8c.c6, false);
        int M = cn.M(36.0f);
        int i = l8c.X5;
        l4a g0 = l8c.g0(M, h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false), v0);
        j9c M2 = n9c.M(i);
        cg0Var.setBackground(g0);
        n9c.j(cg0Var, g0, M2, null, h8cVar);
        cg0Var.setOutlineProvider(new p4a(18));
        cg0Var.setElevation(cn.M(1.0f));
        cg0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(kyc kycVar) {
        this.d = kycVar;
    }
}
