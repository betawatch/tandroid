// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class re0 extends FrameLayout {
    public final qe0 a;
    public boolean b;
    public boolean c;
    public glc d;

    public re0(Activity activity, iwb iwbVar) {
        super(activity);
        qe0 qe0Var = new qe0(this, activity);
        this.a = qe0Var;
        qe0Var.setHapticFeedbackEnabled(true);
        qe0Var.setImageResource(R.drawable.smiles_tab_clear);
        lxb.s(qe0Var, nwb.Jf, iwbVar, PorterDuff.Mode.MULTIPLY);
        qe0Var.setScaleType(ImageView.ScaleType.CENTER);
        qe0Var.setContentDescription(kh6.M0(2131754916, null));
        qe0Var.setFocusable(true);
        qe0Var.setOnClickListener(new g20((byte) 1));
        addView(qe0Var, k1f.e(36, 36, 17));
        int x0 = nwb.x0(null, nwb.i6, false);
        int M = bm.M(36.0f);
        int i = nwb.d6;
        pg0 h0 = nwb.h0(M, iwbVar != null ? iwbVar.j(i) : nwb.x0(null, i, false), x0);
        hxb M2 = lxb.M(i);
        qe0Var.setBackground(h0);
        lxb.j(qe0Var, h0, M2, null, iwbVar);
        qe0Var.setOutlineProvider(new zu9(18));
        qe0Var.setElevation(bm.M(1.0f));
        qe0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(glc glcVar) {
        this.d = glcVar;
    }
}
