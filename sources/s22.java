// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class s22 extends FrameLayout implements xsb {
    public final atb a;
    public final TextView b;
    public final TextView c;

    public s22(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        setPadding(0, gl.M(42.0f), 0, gl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, vxe.r(-1, -2, 17));
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageDrawable(new t69(R.raw.utyan_empty, gl.M(120.0f), gl.M(120.0f)));
        linearLayout.addView(ne0Var, vxe.t(or7.E1, or7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, vxe.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.y6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xsb
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        this.b.setTextColor(etb.v0(i, atbVar));
        this.c.setTextColor(etb.v0(etb.y6, atbVar));
    }
}
