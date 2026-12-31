// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cf0 extends FrameLayout {
    public final bf0 a;
    public boolean b;
    public boolean c;
    public yjf d;

    public cf0(Activity activity, wue wueVar) {
        super(activity);
        bf0 bf0Var = new bf0(this, activity);
        this.a = bf0Var;
        bf0Var.setHapticFeedbackEnabled(true);
        bf0Var.setImageResource(R.drawable.smiles_tab_clear);
        bwe.s(bf0Var, ave.Df, wueVar, PorterDuff.Mode.MULTIPLY);
        bf0Var.setScaleType(ImageView.ScaleType.CENTER);
        bf0Var.setContentDescription(rf6.M0(2131754916, null));
        bf0Var.setFocusable(true);
        bf0Var.setOnClickListener(new u20((byte) 1));
        addView(bf0Var, g2i.e(36, 36, 17));
        int v0 = ave.v0(null, ave.c6, false);
        int M = pm.M(36.0f);
        int i = ave.X5;
        rq9 g0 = ave.g0(M, wueVar != null ? wueVar.h(i) : ave.v0(null, i, false), v0);
        xve M2 = bwe.M(i);
        bf0Var.setBackground(g0);
        bwe.j(bf0Var, g0, M2, null, wueVar);
        bf0Var.setOutlineProvider(new vq9(18));
        bf0Var.setElevation(pm.M(1.0f));
        bf0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(yjf yjfVar) {
        this.d = yjfVar;
    }
}
