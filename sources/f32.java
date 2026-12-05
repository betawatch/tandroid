// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f32 extends FrameLayout implements evb {
    public final hvb a;
    public final TextView b;
    public final TextView c;

    public f32(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        setPadding(0, pl.M(42.0f), 0, pl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.r(-1, -2, 17));
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageDrawable(new u89(R.raw.utyan_empty, pl.M(120.0f), pl.M(120.0f)));
        linearLayout.addView(bf0Var, j0f.t(rt7.E1, rt7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        TextView m = xq8.m(linearLayout, textView, j0f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, j0f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.y6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // evb
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.b.setTextColor(lvb.v0(i, hvbVar));
        this.c.setTextColor(lvb.v0(lvb.y6, hvbVar));
    }
}
