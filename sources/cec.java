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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cec extends FrameLayout implements xsb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final bec d;
    public final bec e;
    public int f;
    public int h;

    public cec(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(2131743536, null));
        linearLayout.addView(textView, vxe.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(gl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, vxe.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), vxe.p(-2, 1, 17.0f, 1));
        bec becVar = new bec(activity);
        this.d = becVar;
        becVar.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        becVar.setTypeface(gl.o());
        becVar.setTextSize(1, 14.22f);
        becVar.setText(ue6.M0(2131743555, null));
        linearLayout2.addView(becVar, vxe.o(-2, 30));
        linearLayout2.addView(new Space(activity), vxe.p(-2, 1, 17.0f, 1));
        bec becVar2 = new bec(activity);
        this.e = becVar2;
        becVar2.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        becVar2.setTypeface(gl.o());
        becVar2.setTextSize(1, 14.22f);
        becVar2.setText(ue6.M0(2131743545, null));
        linearLayout2.addView(becVar2, vxe.o(-2, 30));
        linearLayout2.addView(new Space(activity), vxe.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, vxe.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, vxe.e(-1, -1, or7.D1));
        updateColors();
    }

    public static String a(zdc zdcVar) {
        if (zdcVar == null) {
            return "";
        }
        String str = zdcVar.f;
        String valueOf = String.valueOf(zdcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return m00.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = gl.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        TextView textView;
        bec becVar;
        bec becVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (becVar = this.d) == null || (becVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(etb.w0(null, etb.G6, false));
        textView.setTextColor(etb.w0(null, etb.y6, false));
        int i = etb.I6;
        becVar.setTextColor(etb.w0(null, i, false));
        int p1 = etb.p1(etb.I.o() ? 0.3f : 0.15f, etb.w0(null, i, false));
        if (becVar.getBackground() == null) {
            becVar.setBackground(etb.f0(p1, 7, gl.M(8.0f)));
        } else if (p1 != this.f) {
            etb.F1(becVar.getBackground(), p1, true);
        }
        int i2 = etb.q7;
        becVar2.setTextColor(etb.w0(null, i2, false));
        int p12 = etb.p1(etb.I.o() ? 0.3f : 0.15f, etb.w0(null, i2, false));
        if (becVar2.getBackground() == null) {
            becVar2.setBackground(etb.f0(p12, 7, gl.M(8.0f)));
        } else if (p12 != this.h) {
            etb.F1(becVar2.getBackground(), p12, true);
        }
        this.f = p1;
        this.h = p12;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
