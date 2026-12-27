// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ee7 extends LinearLayout implements ypd {
    public ShapeDrawable a;
    public final bqd b;
    public final vg0 c;
    public final je0 d;
    public final TextView e;
    public final TextView f;

    public ee7(bqd bqdVar, Context context, boolean z) {
        super(context);
        this.d = new je0((bqd) null);
        this.b = bqdVar;
        setOrientation(0);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(28.0f));
        addView(vg0Var, hyg.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = fqd.A6;
        hrd.X(textView, i, bqdVar);
        linearLayout.addView(textView, hyg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        hrd.Y(textView2, z ? hrd.K(0.5f, i) : hrd.M(fqd.t6), bqdVar);
        linearLayout.addView(textView2, hyg.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        vg0 vg0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = fqd.Z(an.M(28.0f), fqd.u0(fqd.xi, this.b));
            this.a = Z;
            jr2 jr2Var = new jr2(Z, getContext().getResources().getDrawable(R.drawable.menu_hashtag).mutate());
            jr2Var.s = an.M(-0.66f);
            jr2Var.w = 0;
            int M = an.M(20.0f);
            int M2 = an.M(20.0f);
            jr2Var.e = M;
            jr2Var.f = M2;
            vg0Var.setImageDrawable(jr2Var);
            textView2.setText(oo6.a0(null, null, 2131748986, str));
            textView.setText(oo6.M0(2131748987, null));
            return;
        }
        je0 je0Var = this.d;
        je0Var.p(chat);
        vg0Var.g(chat, je0Var);
        StringBuilder l = w50.l(str, "@");
        l.append(xg2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.a0(null, null, 2131748984, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        wn4 wn4Var = new wn4(8);
        wn4Var.f = fqd.v0(null, fqd.uk, false);
        wn4Var.n = false;
        spannableStringBuilder.setSpan(wn4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(oo6.M0(2131748985, null));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.a;
            if (shapeDrawable != null) {
                fqd.B1(fqd.u0(fqd.xi, this.b), shapeDrawable);
                vg0 vg0Var = this.c;
                if (vg0Var != null) {
                    vg0Var.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
