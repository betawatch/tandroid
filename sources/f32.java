// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f32 extends FrameLayout implements rle {
    public final ule a;
    public final TextView b;
    public final TextView c;

    public f32(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        setPadding(0, nm.M(42.0f), 0, nm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.r(-1, -2, 17));
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new ic9(R.raw.utyan_empty, nm.M(120.0f), nm.M(120.0f)));
        linearLayout.addView(cg0Var, euh.t(ex7.E1, ex7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, euh.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.b.setTextColor(yle.u0(i, uleVar));
        this.c.setTextColor(yle.u0(yle.s6, uleVar));
    }
}
