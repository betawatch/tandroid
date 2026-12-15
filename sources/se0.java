// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class se0 extends FrameLayout {
    public final re0 a;
    public boolean b;
    public boolean c;
    public cnc d;

    public se0(Activity activity, cyb cybVar) {
        super(activity);
        re0 re0Var = new re0(this, activity);
        this.a = re0Var;
        re0Var.setHapticFeedbackEnabled(true);
        re0Var.setImageResource(R.drawable.smiles_tab_clear);
        izb.s(re0Var, gyb.Df, cybVar, PorterDuff.Mode.MULTIPLY);
        re0Var.setScaleType(ImageView.ScaleType.CENTER);
        re0Var.setContentDescription(ki6.M0(2131754916, null));
        re0Var.setFocusable(true);
        re0Var.setOnClickListener(new f20((byte) 1));
        addView(re0Var, l3f.e(36, 36, 17));
        int v0 = gyb.v0(null, gyb.c6, false);
        int M = bm.M(36.0f);
        int i = gyb.X5;
        zv9 f0 = gyb.f0(M, cybVar != null ? cybVar.i(i) : gyb.v0(null, i, false), v0);
        ezb M2 = izb.M(i);
        re0Var.setBackground(f0);
        izb.j(re0Var, f0, M2, null, cybVar);
        re0Var.setOutlineProvider(new dw9(18));
        re0Var.setElevation(bm.M(1.0f));
        re0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(cnc cncVar) {
        this.d = cncVar;
    }
}
