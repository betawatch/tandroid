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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hde extends FrameLayout implements hrd {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final gde d;
    public final gde e;
    public int f;
    public int h;

    public hde(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131743340, null));
        linearLayout.addView(textView, tzg.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(an.O(2.0f), 1.0f);
        linearLayout.addView(textView2, tzg.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), tzg.p(-2, 1, 17.0f, 1));
        gde gdeVar = new gde(activity);
        this.d = gdeVar;
        gdeVar.setPadding(an.M(10.0f), an.M(5.0f), an.M(10.0f), an.M(7.0f));
        gdeVar.setTypeface(an.o());
        gdeVar.setTextSize(1, 14.22f);
        gdeVar.setText(qo6.M0(2131743359, null));
        linearLayout2.addView(gdeVar, tzg.o(-2, 30));
        linearLayout2.addView(new Space(activity), tzg.p(-2, 1, 17.0f, 1));
        gde gdeVar2 = new gde(activity);
        this.e = gdeVar2;
        gdeVar2.setPadding(an.M(10.0f), an.M(5.0f), an.M(10.0f), an.M(7.0f));
        gdeVar2.setTypeface(an.o());
        gdeVar2.setTextSize(1, 14.22f);
        gdeVar2.setText(qo6.M0(2131743349, null));
        linearLayout2.addView(gdeVar2, tzg.o(-2, 30));
        linearLayout2.addView(new Space(activity), tzg.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, tzg.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, tzg.e(-1, -1, e38.D1));
        updateColors();
    }

    public static String a(dde ddeVar) {
        if (ddeVar == null) {
            return "";
        }
        String str = ddeVar.f;
        String valueOf = String.valueOf(ddeVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return w50.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = an.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(an.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        TextView textView;
        gde gdeVar;
        gde gdeVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (gdeVar = this.d) == null || (gdeVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(ord.v0(null, ord.A6, false));
        textView.setTextColor(ord.v0(null, ord.s6, false));
        int i = ord.C6;
        gdeVar.setTextColor(ord.v0(null, i, false));
        int q1 = ord.q1(ord.I.o() ? 0.3f : 0.15f, ord.v0(null, i, false));
        if (gdeVar.getBackground() == null) {
            gdeVar.setBackground(ord.d0(q1, 7, an.M(8.0f)));
        } else if (q1 != this.f) {
            ord.G1(gdeVar.getBackground(), q1, true);
        }
        int i2 = ord.k7;
        gdeVar2.setTextColor(ord.v0(null, i2, false));
        int q12 = ord.q1(ord.I.o() ? 0.3f : 0.15f, ord.v0(null, i2, false));
        if (gdeVar2.getBackground() == null) {
            gdeVar2.setBackground(ord.d0(q12, 7, an.M(8.0f)));
        } else if (q12 != this.h) {
            ord.G1(gdeVar2.getBackground(), q12, true);
        }
        this.f = q1;
        this.h = q12;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
