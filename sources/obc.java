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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class obc extends FrameLayout implements hqb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final nbc d;
    public final nbc e;
    public int f;
    public int h;

    public obc(Activity activity) {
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
        textView.setText(sc6.M0(2131743538, null));
        linearLayout.addView(textView, que.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(gl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, que.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), que.p(-2, 1, 17.0f, 1));
        nbc nbcVar = new nbc(activity);
        this.d = nbcVar;
        nbcVar.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        nbcVar.setTypeface(gl.o());
        nbcVar.setTextSize(1, 14.22f);
        nbcVar.setText(sc6.M0(2131743557, null));
        linearLayout2.addView(nbcVar, que.o(-2, 30));
        linearLayout2.addView(new Space(activity), que.p(-2, 1, 17.0f, 1));
        nbc nbcVar2 = new nbc(activity);
        this.e = nbcVar2;
        nbcVar2.setPadding(gl.M(10.0f), gl.M(5.0f), gl.M(10.0f), gl.M(7.0f));
        nbcVar2.setTypeface(gl.o());
        nbcVar2.setTextSize(1, 14.22f);
        nbcVar2.setText(sc6.M0(2131743547, null));
        linearLayout2.addView(nbcVar2, que.o(-2, 30));
        linearLayout2.addView(new Space(activity), que.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, que.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, que.e(-1, -1, ep7.D1));
        updateColors();
    }

    public static String a(lbc lbcVar) {
        if (lbcVar == null) {
            return "";
        }
        String str = lbcVar.f;
        String valueOf = String.valueOf(lbcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return b00.i(valueOf, str);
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

    @Override // hqb
    public final void updateColors() {
        TextView textView;
        nbc nbcVar;
        nbc nbcVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (nbcVar = this.d) == null || (nbcVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(pqb.w0(null, pqb.G6, false));
        textView.setTextColor(pqb.w0(null, pqb.y6, false));
        int i = pqb.I6;
        nbcVar.setTextColor(pqb.w0(null, i, false));
        int p1 = pqb.p1(pqb.I.o() ? 0.3f : 0.15f, pqb.w0(null, i, false));
        if (nbcVar.getBackground() == null) {
            nbcVar.setBackground(pqb.f0(p1, 7, gl.M(8.0f)));
        } else if (p1 != this.f) {
            pqb.F1(nbcVar.getBackground(), p1, true);
        }
        int i2 = pqb.q7;
        nbcVar2.setTextColor(pqb.w0(null, i2, false));
        int p12 = pqb.p1(pqb.I.o() ? 0.3f : 0.15f, pqb.w0(null, i2, false));
        if (nbcVar2.getBackground() == null) {
            nbcVar2.setBackground(pqb.f0(p12, 7, gl.M(8.0f)));
        } else if (p12 != this.h) {
            pqb.F1(nbcVar2.getBackground(), p12, true);
        }
        this.f = p1;
        this.h = p12;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
