// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bf0 extends FrameLayout {
    public final af0 a;
    public boolean b;
    public boolean c;
    public xjf d;

    public bf0(Activity activity, ave aveVar) {
        super(activity);
        af0 af0Var = new af0(this, activity);
        this.a = af0Var;
        af0Var.setHapticFeedbackEnabled(true);
        af0Var.setImageResource(R.drawable.smiles_tab_clear);
        fwe.s(af0Var, eve.Df, aveVar, PorterDuff.Mode.MULTIPLY);
        af0Var.setScaleType(ImageView.ScaleType.CENTER);
        af0Var.setContentDescription(md6.M0(2131754916, null));
        af0Var.setFocusable(true);
        af0Var.setOnClickListener(new t20((byte) 1));
        addView(af0Var, f2i.e(36, 36, 17));
        int v0 = eve.v0(null, eve.c6, false);
        int M = pm.M(36.0f);
        int i = eve.X5;
        km9 g0 = eve.g0(M, aveVar != null ? aveVar.h(i) : eve.v0(null, i, false), v0);
        bwe M2 = fwe.M(i);
        af0Var.setBackground(g0);
        fwe.j(af0Var, g0, M2, null, aveVar);
        af0Var.setOutlineProvider(new om9(18));
        af0Var.setElevation(pm.M(1.0f));
        af0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(xjf xjfVar) {
        this.d = xjfVar;
    }
}
