// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class g6 extends FrameLayout implements qi9 {
    public final ewb a;
    public final hl4 b;
    public final ri9 c;

    public g6(Context context, ewb ewbVar, hl4 hl4Var) {
        super(context);
        this.c = new ri9(this, r63.h, 350L);
        this.a = ewbVar;
        this.b = hl4Var;
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence charSequence2;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        ri9 ri9Var = this.c;
        if (isEmpty) {
            ri9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        hl4 hl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            hl4Var.L(valueOf, indexOf);
            z2 = true;
            charSequence2 = valueOf;
        } else {
            z2 = false;
            charSequence2 = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = jwb.Vl;
        ewb ewbVar = this.a;
        hxb.X(f6Var, i, ewbVar);
        hxb.G(f6Var, i, ewbVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(charSequence2);
        if (z2) {
            hl4Var.c(f6Var);
        }
        addView(f6Var, b1f.c(-2.0f, -2));
        ri9Var.h(f6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            qc6 qc6Var = (qc6) it.next();
            f6 f6Var = (f6) qc6Var.a;
            int i = jwb.Vl;
            ewb ewbVar = this.a;
            f6Var.setTextColor(jwb.w0(i, ewbVar));
            ((f6) qc6Var.a).setLinkTextColor(jwb.w0(i, ewbVar));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    public void h(ri9 ri9Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            qc6 qc6Var = (qc6) it.next();
            float c = qc6Var.c();
            Object obj = qc6Var.a;
            float U1 = am.U1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(U1);
            f6Var.setScaleY(U1);
            f6Var.setTranslationY(am.X1(c, am.M(!qc6Var.h ? 9.0f : -9.0f), 0));
        }
    }

    @Override // qi9
    public final void a() {
    }
}
