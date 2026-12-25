// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class usc extends FrameLayout implements w6c {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final tsc d;
    public final tsc e;
    public int f;
    public int h;

    public usc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setText(uo6.M0(2131743340, null));
        linearLayout.addView(textView, eff.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(cn.O(2.0f), 1.0f);
        linearLayout.addView(textView2, eff.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), eff.p(-2, 1, 17.0f, 1));
        tsc tscVar = new tsc(activity);
        this.d = tscVar;
        tscVar.setPadding(cn.M(10.0f), cn.M(5.0f), cn.M(10.0f), cn.M(7.0f));
        tscVar.setTypeface(cn.o());
        tscVar.setTextSize(1, 14.22f);
        tscVar.setText(uo6.M0(2131743359, null));
        linearLayout2.addView(tscVar, eff.o(-2, 30));
        linearLayout2.addView(new Space(activity), eff.p(-2, 1, 17.0f, 1));
        tsc tscVar2 = new tsc(activity);
        this.e = tscVar2;
        tscVar2.setPadding(cn.M(10.0f), cn.M(5.0f), cn.M(10.0f), cn.M(7.0f));
        tscVar2.setTypeface(cn.o());
        tscVar2.setTextSize(1, 14.22f);
        tscVar2.setText(uo6.M0(2131743349, null));
        linearLayout2.addView(tscVar2, eff.o(-2, 30));
        linearLayout2.addView(new Space(activity), eff.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, eff.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, eff.e(-1, -1, v28.D1));
        updateColors();
    }

    public static String a(qsc qscVar) {
        if (qscVar == null) {
            return "";
        }
        String str = qscVar.f;
        String valueOf = String.valueOf(qscVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return y50.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = cn.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(cn.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        TextView textView;
        tsc tscVar;
        tsc tscVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (tscVar = this.d) == null || (tscVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(d7c.v0(null, d7c.A6, false));
        textView.setTextColor(d7c.v0(null, d7c.s6, false));
        int i = d7c.C6;
        tscVar.setTextColor(d7c.v0(null, i, false));
        int q1 = d7c.q1(d7c.I.o() ? 0.3f : 0.15f, d7c.v0(null, i, false));
        if (tscVar.getBackground() == null) {
            tscVar.setBackground(d7c.d0(q1, 7, cn.M(8.0f)));
        } else if (q1 != this.f) {
            d7c.G1(tscVar.getBackground(), q1, true);
        }
        int i2 = d7c.k7;
        tscVar2.setTextColor(d7c.v0(null, i2, false));
        int q12 = d7c.q1(d7c.I.o() ? 0.3f : 0.15f, d7c.v0(null, i2, false));
        if (tscVar2.getBackground() == null) {
            tscVar2.setBackground(d7c.d0(q12, 7, cn.M(8.0f)));
        } else if (q12 != this.h) {
            d7c.G1(tscVar2.getBackground(), q12, true);
        }
        this.f = q1;
        this.h = q12;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
