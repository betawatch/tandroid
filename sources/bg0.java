// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bg0 extends FrameLayout {
    public final ag0 a;
    public boolean b;
    public boolean c;
    public qhe d;

    public bg0(Activity activity, krd krdVar) {
        super(activity);
        ag0 ag0Var = new ag0(this, activity);
        this.a = ag0Var;
        ag0Var.setHapticFeedbackEnabled(true);
        ag0Var.setImageResource(R.drawable.smiles_tab_clear);
        qsd.s(ag0Var, ord.Df, krdVar, PorterDuff.Mode.MULTIPLY);
        ag0Var.setScaleType(ImageView.ScaleType.CENTER);
        ag0Var.setContentDescription(qo6.M0(2131754916, null));
        ag0Var.setFocusable(true);
        ag0Var.setOnClickListener(new o30((byte) 1));
        addView(ag0Var, tzg.e(36, 36, 17));
        int v0 = ord.v0(null, ord.c6, false);
        int M = an.M(36.0f);
        int i = ord.X5;
        e4a g0 = ord.g0(M, krdVar != null ? krdVar.h(i) : ord.v0(null, i, false), v0);
        msd M2 = qsd.M(i);
        ag0Var.setBackground(g0);
        qsd.j(ag0Var, g0, M2, null, krdVar);
        ag0Var.setOutlineProvider(new i4a(18));
        ag0Var.setElevation(an.M(1.0f));
        ag0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(qhe qheVar) {
        this.d = qheVar;
    }
}
