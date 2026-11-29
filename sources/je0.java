// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class je0 extends FrameLayout {
    public final ie0 a;
    public boolean b;
    public boolean c;
    public rfc d;

    public je0(Activity activity, wqb wqbVar) {
        super(activity);
        ie0 ie0Var = new ie0(this, activity);
        this.a = ie0Var;
        ie0Var.setHapticFeedbackEnabled(true);
        ie0Var.setImageResource(R.drawable.smiles_tab_clear);
        asb.s(ie0Var, brb.Jf, wqbVar, PorterDuff.Mode.MULTIPLY);
        ie0Var.setScaleType(ImageView.ScaleType.CENTER);
        ie0Var.setContentDescription(nd6.M0(2131754916, null));
        ie0Var.setFocusable(true);
        ie0Var.setOnClickListener(new x10((byte) 1));
        addView(ie0Var, dve.e(36, 36, 17));
        int w0 = brb.w0(null, brb.i6, false);
        int L = hm.L(36.0f);
        int i = brb.d6;
        hg0 h0 = brb.h0(L, wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false), w0);
        wrb M = asb.M(i);
        ie0Var.setBackground(h0);
        asb.j(ie0Var, h0, M, null, wqbVar);
        ie0Var.setOutlineProvider(new vp9(18));
        ie0Var.setElevation(hm.L(1.0f));
        ie0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(rfc rfcVar) {
        this.d = rfcVar;
    }
}
