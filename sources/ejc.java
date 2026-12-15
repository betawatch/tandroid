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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ejc extends FrameLayout implements xxb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final djc d;
    public final djc e;
    public int f;
    public int h;

    public ejc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(ii6.M0(2131743449, null));
        linearLayout.addView(textView, j3f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(bm.O(2.0f), 1.0f);
        linearLayout.addView(textView2, j3f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), j3f.p(-2, 1, 17.0f, 1));
        djc djcVar = new djc(activity);
        this.d = djcVar;
        djcVar.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        djcVar.setTypeface(bm.o());
        djcVar.setTextSize(1, 14.22f);
        djcVar.setText(ii6.M0(2131743468, null));
        linearLayout2.addView(djcVar, j3f.o(-2, 30));
        linearLayout2.addView(new Space(activity), j3f.p(-2, 1, 17.0f, 1));
        djc djcVar2 = new djc(activity);
        this.e = djcVar2;
        djcVar2.setPadding(bm.M(10.0f), bm.M(5.0f), bm.M(10.0f), bm.M(7.0f));
        djcVar2.setTypeface(bm.o());
        djcVar2.setTextSize(1, 14.22f);
        djcVar2.setText(ii6.M0(2131743458, null));
        linearLayout2.addView(djcVar2, j3f.o(-2, 30));
        linearLayout2.addView(new Space(activity), j3f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, j3f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, j3f.e(-1, -1, sv7.D1));
        updateColors();
    }

    public static String a(ajc ajcVar) {
        if (ajcVar == null) {
            return "";
        }
        String str = ajcVar.f;
        String valueOf = String.valueOf(ajcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return o40.j(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = bm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // xxb
    public final void updateColors() {
        TextView textView;
        djc djcVar;
        djc djcVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (djcVar = this.d) == null || (djcVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(eyb.v0(null, eyb.A6, false));
        textView.setTextColor(eyb.v0(null, eyb.s6, false));
        int i = eyb.C6;
        djcVar.setTextColor(eyb.v0(null, i, false));
        int p1 = eyb.p1(eyb.I.o() ? 0.3f : 0.15f, eyb.v0(null, i, false));
        if (djcVar.getBackground() == null) {
            djcVar.setBackground(eyb.c0(p1, 7, bm.M(8.0f)));
        } else if (p1 != this.f) {
            eyb.F1(djcVar.getBackground(), p1, true);
        }
        int i2 = eyb.k7;
        djcVar2.setTextColor(eyb.v0(null, i2, false));
        int p12 = eyb.p1(eyb.I.o() ? 0.3f : 0.15f, eyb.v0(null, i2, false));
        if (djcVar2.getBackground() == null) {
            djcVar2.setBackground(eyb.c0(p12, 7, bm.M(8.0f)));
        } else if (p12 != this.h) {
            eyb.F1(djcVar2.getBackground(), p12, true);
        }
        this.f = p1;
        this.h = p12;
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
