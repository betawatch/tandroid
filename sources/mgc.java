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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mgc extends FrameLayout implements evb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final lgc d;
    public final lgc e;
    public int f;
    public int h;

    public mgc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131743487, null));
        linearLayout.addView(textView, j0f.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(pl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, j0f.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), j0f.p(-2, 1, 17.0f, 1));
        lgc lgcVar = new lgc(activity);
        this.d = lgcVar;
        lgcVar.setPadding(pl.M(10.0f), pl.M(5.0f), pl.M(10.0f), pl.M(7.0f));
        lgcVar.setTypeface(pl.o());
        lgcVar.setTextSize(1, 14.22f);
        lgcVar.setText(ag6.M0(2131743506, null));
        linearLayout2.addView(lgcVar, j0f.o(-2, 30));
        linearLayout2.addView(new Space(activity), j0f.p(-2, 1, 17.0f, 1));
        lgc lgcVar2 = new lgc(activity);
        this.e = lgcVar2;
        lgcVar2.setPadding(pl.M(10.0f), pl.M(5.0f), pl.M(10.0f), pl.M(7.0f));
        lgcVar2.setTypeface(pl.o());
        lgcVar2.setTextSize(1, 14.22f);
        lgcVar2.setText(ag6.M0(2131743496, null));
        linearLayout2.addView(lgcVar2, j0f.o(-2, 30));
        linearLayout2.addView(new Space(activity), j0f.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, j0f.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, j0f.e(-1, -1, rt7.D1));
        updateColors();
    }

    public static String a(jgc jgcVar) {
        if (jgcVar == null) {
            return "";
        }
        String str = jgcVar.f;
        String valueOf = String.valueOf(jgcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return a10.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = pl.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(pl.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // evb
    public final void updateColors() {
        TextView textView;
        lgc lgcVar;
        lgc lgcVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (lgcVar = this.d) == null || (lgcVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(lvb.w0(null, lvb.G6, false));
        textView.setTextColor(lvb.w0(null, lvb.y6, false));
        int i = lvb.I6;
        lgcVar.setTextColor(lvb.w0(null, i, false));
        int p1 = lvb.p1(lvb.I.o() ? 0.3f : 0.15f, lvb.w0(null, i, false));
        if (lgcVar.getBackground() == null) {
            lgcVar.setBackground(lvb.f0(p1, 7, pl.M(8.0f)));
        } else if (p1 != this.f) {
            lvb.F1(lgcVar.getBackground(), p1, true);
        }
        int i2 = lvb.q7;
        lgcVar2.setTextColor(lvb.w0(null, i2, false));
        int p12 = lvb.p1(lvb.I.o() ? 0.3f : 0.15f, lvb.w0(null, i2, false));
        if (lgcVar2.getBackground() == null) {
            lgcVar2.setBackground(lvb.f0(p12, 7, pl.M(8.0f)));
        } else if (p12 != this.h) {
            lvb.F1(lgcVar2.getBackground(), p12, true);
        }
        this.f = p1;
        this.h = p12;
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
