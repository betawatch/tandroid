// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class f6 extends FrameLayout implements le9 {
    public final trb a;
    public final zi4 b;
    public final me9 c;

    public f6(Context context, trb trbVar, zi4 zi4Var) {
        super(context);
        this.c = new me9(this, v43.h, 350L);
        this.a = trbVar;
        this.b = zi4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence charSequence2;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        me9 me9Var = this.c;
        if (isEmpty) {
            me9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        zi4 zi4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            zi4Var.M(valueOf, indexOf);
            z2 = true;
            charSequence2 = valueOf;
        } else {
            z2 = false;
            charSequence2 = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = xrb.Xl;
        trb trbVar = this.a;
        vsb.X(e6Var, i, trbVar);
        vsb.G(e6Var, i, trbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(charSequence2);
        if (z2) {
            zi4Var.c(e6Var);
        }
        addView(e6Var, rwe.c(-2.0f, -2));
        me9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            e96 e96Var = (e96) it.next();
            e6 e6Var = (e6) e96Var.a;
            int i = xrb.Xl;
            trb trbVar = this.a;
            e6Var.setTextColor(xrb.v0(i, trbVar));
            ((e6) e96Var.a).setLinkTextColor(xrb.v0(i, trbVar));
        }
    }

    public void e(me9 me9Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            e96 e96Var = (e96) it.next();
            float c = e96Var.c();
            Object obj = e96Var.a;
            float S1 = hl.S1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(S1);
            e6Var.setScaleY(S1);
            e6Var.setTranslationY(hl.V1(c, hl.M(!e96Var.h ? 9.0f : -9.0f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override // le9
    public final void c() {
    }
}
