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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s27 extends LinearLayout implements xue {
    public ShapeDrawable a;
    public final ave b;
    public final vf0 c;
    public final md0 d;
    public final TextView e;
    public final TextView f;

    public s27(ave aveVar, Context context, boolean z) {
        super(context);
        this.d = new md0((ave) null);
        this.b = aveVar;
        setOrientation(0);
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(28.0f));
        addView(vf0Var, f2i.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = eve.A6;
        fwe.X(textView, i, aveVar);
        linearLayout.addView(textView, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        fwe.Y(textView2, z ? fwe.K(0.5f, i) : fwe.M(eve.t6), aveVar);
        linearLayout.addView(textView2, f2i.o(-1, -2));
    }

    public final void a(int i, String str, jlb jlbVar) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        vf0 vf0Var = this.c;
        if (i == 0) {
            ShapeDrawable Z = eve.Z(pm.M(28.0f), eve.u0(eve.xi, this.b));
            this.a = Z;
            mm2 mm2Var = new mm2(Z, getContext().getResources().getDrawable(R.drawable.menu_hashtag).mutate());
            mm2Var.s = pm.M(-0.66f);
            mm2Var.w = 0;
            int M = pm.M(20.0f);
            int M2 = pm.M(20.0f);
            mm2Var.e = M;
            mm2Var.f = M2;
            vf0Var.setImageDrawable(mm2Var);
            textView2.setText(md6.a0(null, null, 2131748986, str));
            textView.setText(md6.M0(2131748987, null));
            return;
        }
        md0 md0Var = this.d;
        md0Var.o(jlbVar);
        vf0Var.h(jlbVar, md0Var);
        StringBuilder l = b50.l(str, "@");
        l.append(lc2.K(false, jlbVar));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.a0(null, null, 2131748984, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        dg4 dg4Var = new dg4(8);
        dg4Var.f = eve.v0(null, eve.uk, false);
        dg4Var.n = false;
        spannableStringBuilder.setSpan(dg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(md6.M0(2131748985, null));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xue
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.a;
            if (shapeDrawable != null) {
                eve.B1(eve.u0(eve.xi, this.b), shapeDrawable);
                vf0 vf0Var = this.c;
                if (vf0Var != null) {
                    vf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
