// default package

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rlf {
    public String a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h = new e53();
    public Serializable i = new ArrayList();
    public Serializable j = new ArrayList();
    public Object k = new t9f(this, 16);

    public rlf(ContextThemeWrapper contextThemeWrapper, ol8 ol8Var, rc8 rc8Var) {
        this.f = contextThemeWrapper;
        this.g = rc8Var;
        mv5 mv5Var = new mv5(this, contextThemeWrapper);
        this.b = mv5Var;
        mv5Var.setFitItems(true);
        c8 c = t7.c(false, false, mv5Var, R.drawable.msg_arrow_back, md6.M0(2131753710, null), false, null);
        c.setOnClickListener(new t80(ol8Var, (byte) 4));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        FrameLayout frameLayout = new FrameLayout(contextThemeWrapper);
        frameLayout.setMinimumWidth(pm.M(196.0f));
        frameLayout.setBackgroundColor(-15198184);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, pm.M(8.0f));
        if (md6.a0) {
            layoutParams.gravity = 5;
        }
        mv5Var.a(frameLayout, layoutParams);
        LinearLayout linearLayout = new LinearLayout(contextThemeWrapper);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        mv5Var.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(contextThemeWrapper);
        this.d = linearLayout2;
        linearLayout2.setOrientation(1);
        gj3 gj3Var = new gj3(contextThemeWrapper, (byte) 7);
        this.e = gj3Var;
        gj3Var.setVerticalScrollBarEnabled(false);
        gj3Var.setNestedScrollingEnabled(true);
        gj3Var.addView(linearLayout2);
    }

    public static SpannableStringBuilder b(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("s ");
        jm2 jm2Var = new jm2(R.drawable.msg_mini_arrow_mediabold, 0);
        jm2Var.w = 90.0f;
        float M = pm.M(1.0f);
        jm2Var.r = 0.0f;
        jm2Var.s = M;
        jm2Var.K = 0.85f;
        spannableString.setSpan(jm2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append(pm.j0(j, false, false));
        return spannableStringBuilder;
    }

    public final c8 a(LinearLayout linearLayout, String str) {
        c8 c8Var = new c8(2, (e53) this.h, (ContextThemeWrapper) this.f, false, false);
        c8Var.k(str, 0, null);
        c8Var.setMinimumWidth(pm.M(196.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, pm.M(48.0f));
        if (md6.a0) {
            layoutParams.gravity = 5;
        }
        linearLayout.addView(c8Var, layoutParams);
        return c8Var;
    }

    public final void c() {
        ArrayList arrayList = (ArrayList) this.i;
        if (this.a != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                c8 c8Var = (c8) arrayList.get(i);
                String[] o = xc6.o(this.a, (String) ((ArrayList) this.j).get(i));
                CharSequence charSequence = null;
                if (xc6.d(o)) {
                    long[] p = xc6.p(o);
                    long j = p[1];
                    if (j > 0) {
                        charSequence = md6.a0(null, null, 2131744089, pm.j0(Math.min(p[0], j), false, false), pm.j0(p[1], false, false));
                    }
                } else if (!xc6.b(o)) {
                    long m = xc6.m(o);
                    if (m > 0) {
                        charSequence = b(m);
                    }
                }
                c8Var.setSubtext(charSequence);
                TextView textView = c8Var.b;
                if (textView != null) {
                    textView.setPadding(0, 0, 0, 0);
                    c8Var.setSubtextColor(-1711276033);
                }
            }
        }
    }
}
