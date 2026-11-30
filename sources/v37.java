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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v37 extends LinearLayout implements qrb {
    public ShapeDrawable a;
    public final trb b;
    public final de0 c;
    public final rb0 d;
    public final TextView e;
    public final TextView f;

    public v37(trb trbVar, Context context, boolean z) {
        super(context);
        this.d = new rb0((trb) null);
        this.b = trbVar;
        setOrientation(0);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(28.0f));
        addView(de0Var, rwe.t(28, 28, 19, 12, 0, 12, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.t(-1, -2, 55, 0, 4, 12, 4));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 15.0f);
        int i = xrb.G6;
        vsb.X(textView, i, trbVar);
        linearLayout.addView(textView, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        vsb.Y(textView2, z ? vsb.K(0.5f, i) : vsb.M(xrb.z6), trbVar);
        linearLayout.addView(textView2, rwe.o(-1, -2));
    }

    public final void a(int i, String str, TLRPC.Chat chat) {
        if (str == null) {
            return;
        }
        TextView textView = this.f;
        TextView textView2 = this.e;
        de0 de0Var = this.c;
        if (i == 0) {
            ShapeDrawable b0 = xrb.b0(hl.M(28.0f), xrb.v0(xrb.Fi, this.b));
            this.a = b0;
            jn2 jn2Var = new jn2(b0, getContext().getResources().getDrawable(R.drawable.menu_hashtag).mutate());
            jn2Var.s = hl.M(-0.66f);
            jn2Var.w = 0;
            int M = hl.M(20.0f);
            int M2 = hl.M(20.0f);
            jn2Var.e = M;
            jn2Var.f = M2;
            de0Var.setImageDrawable(jn2Var);
            textView2.setText(xd6.a0(null, null, 2131749090, str));
            textView.setText(xd6.M0(2131749091, null));
            return;
        }
        rb0 rb0Var = this.d;
        rb0Var.p(chat);
        de0Var.g(chat, rb0Var);
        StringBuilder l = b00.l(str, "@");
        l.append(gd2.K(chat, false));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.a0(null, null, 2131749088, l.toString()));
        spannableStringBuilder.append((CharSequence) "  d");
        og4 og4Var = new og4(8);
        og4Var.f = xrb.w0(null, xrb.Ck, false);
        og4Var.n = false;
        spannableStringBuilder.setSpan(og4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        textView2.setText(spannableStringBuilder);
        textView.setText(xd6.M0(2131749089, null));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            ShapeDrawable shapeDrawable = this.a;
            if (shapeDrawable != null) {
                xrb.A1(xrb.v0(xrb.Fi, this.b), shapeDrawable);
                de0 de0Var = this.c;
                if (de0Var != null) {
                    de0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
