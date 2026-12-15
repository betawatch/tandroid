// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class se0 extends FrameLayout {
    public final re0 a;
    public boolean b;
    public boolean c;
    public xmc d;

    public se0(Activity activity, yxb yxbVar) {
        super(activity);
        re0 re0Var = new re0(this, activity);
        this.a = re0Var;
        re0Var.setHapticFeedbackEnabled(true);
        re0Var.setImageResource(R.drawable.smiles_tab_clear);
        ezb.s(re0Var, cyb.Df, yxbVar, PorterDuff.Mode.MULTIPLY);
        re0Var.setScaleType(ImageView.ScaleType.CENTER);
        re0Var.setContentDescription(hi6.M0(2131754916, null));
        re0Var.setFocusable(true);
        re0Var.setOnClickListener(new f20((byte) 1));
        addView(re0Var, h3f.e(36, 36, 17));
        int v0 = cyb.v0(null, cyb.c6, false);
        int M = bm.M(36.0f);
        int i = cyb.X5;
        wv9 f0 = cyb.f0(M, yxbVar != null ? yxbVar.i(i) : cyb.v0(null, i, false), v0);
        azb M2 = ezb.M(i);
        re0Var.setBackground(f0);
        ezb.j(re0Var, f0, M2, null, yxbVar);
        re0Var.setOutlineProvider(new aw9(18));
        re0Var.setElevation(bm.M(1.0f));
        re0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(xmc xmcVar) {
        this.d = xmcVar;
    }
}
