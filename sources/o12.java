// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o12 extends FrameLayout implements xue {
    public final ave a;
    public final TextView b;
    public final TextView c;

    public o12(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
        setPadding(0, pm.M(42.0f), 0, pm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.r(-1, -2, 17));
        vf0 vf0Var = new vf0(context);
        vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(120.0f), pm.M(120.0f)));
        linearLayout.addView(vf0Var, f2i.t(jq7.E1, jq7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        TextView i = dja.i(linearLayout, textView, f2i.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = i;
        i.setTextSize(1, 14.0f);
        i.setGravity(17);
        linearLayout.addView(i, f2i.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.b.setTextColor(eve.u0(i, aveVar));
        this.c.setTextColor(eve.u0(eve.s6, aveVar));
    }
}
