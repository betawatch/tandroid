// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class h6 extends FrameLayout implements rb9 {
    public final ave a;
    public final mi4 b;
    public final sb9 c;

    public h6(Context context, ave aveVar, mi4 mi4Var) {
        super(context);
        this.c = new sb9(this, q33.h, 350L);
        this.a = aveVar;
        this.b = mi4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence charSequence2;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        sb9 sb9Var = this.c;
        if (isEmpty) {
            sb9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        mi4 mi4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            mi4Var.s0(valueOf, indexOf);
            z2 = true;
            charSequence2 = valueOf;
        } else {
            z2 = false;
            charSequence2 = charSequence;
        }
        g6 g6Var = new g6(this, getContext());
        int i = eve.Pl;
        ave aveVar = this.a;
        fwe.X(g6Var, i, aveVar);
        fwe.G(g6Var, i, aveVar);
        g6Var.setTextSize(1, 14.0f);
        g6Var.setAlpha(0.0f);
        g6Var.setText(charSequence2);
        if (z2) {
            mi4Var.c(g6Var);
        }
        addView(g6Var, f2i.c(-2.0f, -2));
        sb9Var.c(g6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            g86 g86Var = (g86) it.next();
            g6 g6Var = (g6) g86Var.a;
            int i = eve.Pl;
            ave aveVar = this.a;
            g6Var.setTextColor(eve.u0(i, aveVar));
            ((g6) g86Var.a).setLinkTextColor(eve.u0(i, aveVar));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    public void h(sb9 sb9Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            g86 g86Var = (g86) it.next();
            float c = g86Var.c();
            Object obj = g86Var.a;
            float V1 = pm.V1(0.85f, 1.0f, c);
            g6 g6Var = (g6) obj;
            g6Var.setAlpha(c);
            g6Var.setScaleX(V1);
            g6Var.setScaleY(V1);
            g6Var.setTranslationY(pm.Y1(c, pm.M(!g86Var.h ? 9.0f : -9.0f), 0));
        }
    }

    @Override // rb9
    public final void c() {
    }
}
