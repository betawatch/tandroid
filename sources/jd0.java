// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jd0 extends FrameLayout {
    public final id0 a;
    public boolean b;
    public boolean c;
    public gfc d;

    public jd0(Activity activity, kqb kqbVar) {
        super(activity);
        id0 id0Var = new id0(this, activity);
        this.a = id0Var;
        id0Var.setHapticFeedbackEnabled(true);
        id0Var.setImageResource(R.drawable.smiles_tab_clear);
        nrb.s(id0Var, pqb.Jf, kqbVar, PorterDuff.Mode.MULTIPLY);
        id0Var.setScaleType(ImageView.ScaleType.CENTER);
        id0Var.setContentDescription(sc6.M0(2131754916, null));
        id0Var.setFocusable(true);
        id0Var.setOnClickListener(new x00((byte) 1));
        addView(id0Var, que.e(36, 36, 17));
        int w0 = pqb.w0(null, pqb.i6, false);
        int M = gl.M(36.0f);
        int i = pqb.d6;
        hf0 h0 = pqb.h0(M, kqbVar != null ? kqbVar.h(i) : pqb.w0(null, i, false), w0);
        jrb M2 = nrb.M(i);
        id0Var.setBackground(h0);
        nrb.j(id0Var, h0, M2, null, kqbVar);
        id0Var.setOutlineProvider(new mp9(18));
        id0Var.setElevation(gl.M(1.0f));
        id0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(gfc gfcVar) {
        this.d = gfcVar;
    }
}
