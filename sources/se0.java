// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class se0 extends FrameLayout {
    public final re0 a;
    public boolean b;
    public boolean c;
    public cqc d;

    public se0(Activity activity, k0c k0cVar) {
        super(activity);
        re0 re0Var = new re0(this, activity);
        this.a = re0Var;
        re0Var.setHapticFeedbackEnabled(true);
        re0Var.setImageResource(R.drawable.smiles_tab_clear);
        r1c.s(re0Var, p0c.Df, k0cVar, PorterDuff.Mode.MULTIPLY);
        re0Var.setScaleType(ImageView.ScaleType.CENTER);
        re0Var.setContentDescription(wi6.M0(2131754916, null));
        re0Var.setFocusable(true);
        re0Var.setOnClickListener(new f20((byte) 1));
        addView(re0Var, o6f.e(36, 36, 17));
        int v0 = p0c.v0(null, p0c.c6, false);
        int M = bm.M(36.0f);
        int i = p0c.X5;
        tx9 g0 = p0c.g0(M, k0cVar != null ? k0cVar.h(i) : p0c.v0(null, i, false), v0);
        n1c M2 = r1c.M(i);
        re0Var.setBackground(g0);
        r1c.j(re0Var, g0, M2, null, k0cVar);
        re0Var.setOutlineProvider(new xx9(18));
        re0Var.setElevation(bm.M(1.0f));
        re0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(cqc cqcVar) {
        this.d = cqcVar;
    }
}
