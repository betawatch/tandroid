// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class df0 extends FrameLayout {
    public final cf0 a;
    public boolean b;
    public boolean c;
    public yvc d;

    public df0(Activity activity, f6c f6cVar) {
        super(activity);
        cf0 cf0Var = new cf0(this, activity);
        this.a = cf0Var;
        cf0Var.setHapticFeedbackEnabled(true);
        cf0Var.setImageResource(R.drawable.smiles_tab_clear);
        m7c.s(cf0Var, j6c.Df, f6cVar, PorterDuff.Mode.MULTIPLY);
        cf0Var.setScaleType(ImageView.ScaleType.CENTER);
        cf0Var.setContentDescription(on6.M0(2131754916, null));
        cf0Var.setFocusable(true);
        cf0Var.setOnClickListener(new p20((byte) 1));
        addView(cf0Var, zdf.e(36, 36, 17));
        int v0 = j6c.v0(null, j6c.c6, false);
        int M = cm.M(36.0f);
        int i = j6c.X5;
        w2a f0 = j6c.f0(M, f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false), v0);
        i7c M2 = m7c.M(i);
        cf0Var.setBackground(f0);
        m7c.j(cf0Var, f0, M2, null, f6cVar);
        cf0Var.setOutlineProvider(new a3a(18));
        cf0Var.setElevation(cm.M(1.0f));
        cf0Var.setClipToOutline(true);
        setClickable(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(42.0f), TLObject.FLAG_30));
    }

    public void setOnBackspace(yvc yvcVar) {
        this.d = yvcVar;
    }
}
