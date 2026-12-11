// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class re0 extends FrameLayout {
    public final qe0 a;
    public boolean b;
    public boolean c;
    public xkc d;

    public re0(Activity activity, ewb ewbVar) {
        super(activity);
        qe0 qe0Var = new qe0(this, activity);
        this.a = qe0Var;
        qe0Var.setHapticFeedbackEnabled(true);
        qe0Var.setImageResource(R.drawable.smiles_tab_clear);
        hxb.s(qe0Var, jwb.Jf, ewbVar, PorterDuff.Mode.MULTIPLY);
        qe0Var.setScaleType(ImageView.ScaleType.CENTER);
        qe0Var.setContentDescription(jh6.M0(2131754916, null));
        qe0Var.setFocusable(true);
        qe0Var.setOnClickListener(new f20((byte) 1));
        addView(qe0Var, b1f.e(36, 36, 17));
        int x0 = jwb.x0(null, jwb.i6, false);
        int M = am.M(36.0f);
        int i = jwb.d6;
        pg0 h0 = jwb.h0(M, ewbVar != null ? ewbVar.j(i) : jwb.x0(null, i, false), x0);
        dxb M2 = hxb.M(i);
        qe0Var.setBackground(h0);
        hxb.j(qe0Var, h0, M2, null, ewbVar);
        qe0Var.setOutlineProvider(new qu9(18));
        qe0Var.setElevation(am.M(1.0f));
        qe0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(xkc xkcVar) {
        this.d = xkcVar;
    }
}
