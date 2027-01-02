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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uff extends FrameLayout implements xue {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final tff d;
    public final tff e;
    public int f;
    public int h;

    public uff(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131743242, null));
        linearLayout.addView(textView, f2i.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(pm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, f2i.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), f2i.p(-2, 1, 17.0f, 1));
        tff tffVar = new tff(activity);
        this.d = tffVar;
        tffVar.setPadding(pm.M(10.0f), pm.M(5.0f), pm.M(10.0f), pm.M(7.0f));
        tffVar.setTypeface(pm.o());
        tffVar.setTextSize(1, 14.22f);
        tffVar.setText(md6.M0(2131743261, null));
        linearLayout2.addView(tffVar, f2i.o(-2, 30));
        linearLayout2.addView(new Space(activity), f2i.p(-2, 1, 17.0f, 1));
        tff tffVar2 = new tff(activity);
        this.e = tffVar2;
        tffVar2.setPadding(pm.M(10.0f), pm.M(5.0f), pm.M(10.0f), pm.M(7.0f));
        tffVar2.setTypeface(pm.o());
        tffVar2.setTextSize(1, 14.22f);
        tffVar2.setText(md6.M0(2131743251, null));
        linearLayout2.addView(tffVar2, f2i.o(-2, 30));
        linearLayout2.addView(new Space(activity), f2i.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, f2i.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, f2i.e(-1, -1, jq7.D1));
        updateColors();
    }

    public static String a(rff rffVar) {
        if (rffVar == null) {
            return "";
        }
        String str = rffVar.f;
        String valueOf = String.valueOf(rffVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return b50.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = pm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pm.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        TextView textView;
        tff tffVar;
        tff tffVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (tffVar = this.d) == null || (tffVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(eve.v0(null, eve.A6, false));
        textView.setTextColor(eve.v0(null, eve.s6, false));
        int i = eve.C6;
        tffVar.setTextColor(eve.v0(null, i, false));
        int q1 = eve.q1(eve.I.o() ? 0.3f : 0.15f, eve.v0(null, i, false));
        if (tffVar.getBackground() == null) {
            tffVar.setBackground(eve.d0(q1, 7, pm.M(8.0f)));
        } else if (q1 != this.f) {
            eve.G1(tffVar.getBackground(), q1, true);
        }
        int i2 = eve.k7;
        tffVar2.setTextColor(eve.v0(null, i2, false));
        int q12 = eve.q1(eve.I.o() ? 0.3f : 0.15f, eve.v0(null, i2, false));
        if (tffVar2.getBackground() == null) {
            tffVar2.setBackground(eve.d0(q12, 7, pm.M(8.0f)));
        } else if (q12 != this.h) {
            eve.G1(tffVar2.getBackground(), q12, true);
        }
        this.f = q1;
        this.h = q12;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
