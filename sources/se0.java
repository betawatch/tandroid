// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class se0 extends FrameLayout {
    public final re0 a;
    public boolean b;
    public boolean c;
    public zmc d;

    public se0(Activity activity, ayb aybVar) {
        super(activity);
        re0 re0Var = new re0(this, activity);
        this.a = re0Var;
        re0Var.setHapticFeedbackEnabled(true);
        re0Var.setImageResource(R.drawable.smiles_tab_clear);
        gzb.s(re0Var, eyb.Df, aybVar, PorterDuff.Mode.MULTIPLY);
        re0Var.setScaleType(ImageView.ScaleType.CENTER);
        re0Var.setContentDescription(ii6.M0(2131754916, null));
        re0Var.setFocusable(true);
        re0Var.setOnClickListener(new f20((byte) 1));
        addView(re0Var, j3f.e(36, 36, 17));
        int v0 = eyb.v0(null, eyb.c6, false);
        int M = bm.M(36.0f);
        int i = eyb.X5;
        xv9 f0 = eyb.f0(M, aybVar != null ? aybVar.i(i) : eyb.v0(null, i, false), v0);
        czb M2 = gzb.M(i);
        re0Var.setBackground(f0);
        gzb.j(re0Var, f0, M2, null, aybVar);
        re0Var.setOutlineProvider(new bw9(18));
        re0Var.setElevation(bm.M(1.0f));
        re0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(zmc zmcVar) {
        this.d = zmcVar;
    }
}
