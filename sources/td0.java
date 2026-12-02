// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class td0 extends FrameLayout {
    public final sd0 a;
    public boolean b;
    public boolean c;
    public vhc d;

    public td0(Activity activity, atb atbVar) {
        super(activity);
        sd0 sd0Var = new sd0(this, activity);
        this.a = sd0Var;
        sd0Var.setHapticFeedbackEnabled(true);
        sd0Var.setImageResource(R.drawable.smiles_tab_clear);
        cub.s(sd0Var, etb.Jf, atbVar, PorterDuff.Mode.MULTIPLY);
        sd0Var.setScaleType(ImageView.ScaleType.CENTER);
        sd0Var.setContentDescription(ue6.M0(2131754916, null));
        sd0Var.setFocusable(true);
        sd0Var.setOnClickListener(new i10((byte) 1));
        addView(sd0Var, vxe.e(36, 36, 17));
        int w0 = etb.w0(null, etb.i6, false);
        int M = gl.M(36.0f);
        int i = etb.d6;
        rf0 h0 = etb.h0(M, atbVar != null ? atbVar.i(i) : etb.w0(null, i, false), w0);
        ytb M2 = cub.M(i);
        sd0Var.setBackground(h0);
        cub.j(sd0Var, h0, M2, null, atbVar);
        sd0Var.setOutlineProvider(new xr9(18));
        sd0Var.setElevation(gl.M(1.0f));
        sd0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(vhc vhcVar) {
        this.d = vhcVar;
    }
}
