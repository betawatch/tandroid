// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class me0 extends FrameLayout {
    public final le0 a;
    public boolean b;
    public boolean c;
    public mkc d;

    public me0(Activity activity, nvb nvbVar) {
        super(activity);
        le0 le0Var = new le0(this, activity);
        this.a = le0Var;
        le0Var.setHapticFeedbackEnabled(true);
        le0Var.setImageResource(R.drawable.smiles_tab_clear);
        qwb.s(le0Var, svb.Jf, nvbVar, PorterDuff.Mode.MULTIPLY);
        le0Var.setScaleType(ImageView.ScaleType.CENTER);
        le0Var.setContentDescription(fg6.M0(2131754916, null));
        le0Var.setFocusable(true);
        le0Var.setOnClickListener(new b20((byte) 1));
        addView(le0Var, n0f.e(36, 36, 17));
        int x0 = svb.x0(null, svb.i6, false);
        int M = ul.M(36.0f);
        int i = svb.d6;
        kg0 h0 = svb.h0(M, nvbVar != null ? nvbVar.j(i) : svb.x0(null, i, false), x0);
        mwb M2 = qwb.M(i);
        le0Var.setBackground(h0);
        qwb.j(le0Var, h0, M2, null, nvbVar);
        le0Var.setOutlineProvider(new du9(18));
        le0Var.setElevation(ul.M(1.0f));
        le0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(mkc mkcVar) {
        this.d = mkcVar;
    }
}
