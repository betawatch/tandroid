// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class td0 extends FrameLayout {
    public final sd0 a;
    public boolean b;
    public boolean c;
    public shc d;

    public td0(Activity activity, ysb ysbVar) {
        super(activity);
        sd0 sd0Var = new sd0(this, activity);
        this.a = sd0Var;
        sd0Var.setHapticFeedbackEnabled(true);
        sd0Var.setImageResource(R.drawable.smiles_tab_clear);
        aub.s(sd0Var, ctb.Jf, ysbVar, PorterDuff.Mode.MULTIPLY);
        sd0Var.setScaleType(ImageView.ScaleType.CENTER);
        sd0Var.setContentDescription(ve6.M0(2131754916, null));
        sd0Var.setFocusable(true);
        sd0Var.setOnClickListener(new i10((byte) 1));
        addView(sd0Var, uxe.e(36, 36, 17));
        int w0 = ctb.w0(null, ctb.i6, false);
        int M = gl.M(36.0f);
        int i = ctb.d6;
        rf0 h0 = ctb.h0(M, ysbVar != null ? ysbVar.i(i) : ctb.w0(null, i, false), w0);
        wtb M2 = aub.M(i);
        sd0Var.setBackground(h0);
        aub.j(sd0Var, h0, M2, null, ysbVar);
        sd0Var.setOutlineProvider(new vr9(18));
        sd0Var.setElevation(gl.M(1.0f));
        sd0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(shc shcVar) {
        this.d = shcVar;
    }
}
