// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class g6 extends FrameLayout implements ir9 {
    public final bqd a;
    public final lq4 b;
    public final jr9 c;

    public g6(Context context, bqd bqdVar, lq4 lq4Var) {
        super(context);
        this.c = new jr9(this, c93.h, 350L);
        this.a = bqdVar;
        this.b = lq4Var;
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence charSequence2;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        jr9 jr9Var = this.c;
        if (isEmpty) {
            jr9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        lq4 lq4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            lq4Var.K(valueOf, indexOf);
            z2 = true;
            charSequence2 = valueOf;
        } else {
            z2 = false;
            charSequence2 = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = fqd.Pl;
        bqd bqdVar = this.a;
        hrd.X(f6Var, i, bqdVar);
        hrd.G(f6Var, i, bqdVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(charSequence2);
        if (z2) {
            lq4Var.c(f6Var);
        }
        addView(f6Var, hyg.c(-2.0f, -2));
        jr9Var.c(f6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wj6 wj6Var = (wj6) it.next();
            f6 f6Var = (f6) wj6Var.a;
            int i = fqd.Pl;
            bqd bqdVar = this.a;
            f6Var.setTextColor(fqd.u0(i, bqdVar));
            ((f6) wj6Var.a).setLinkTextColor(fqd.u0(i, bqdVar));
        }
    }

    public void g(jr9 jr9Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wj6 wj6Var = (wj6) it.next();
            float c = wj6Var.c();
            Object obj = wj6Var.a;
            float V1 = an.V1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(V1);
            f6Var.setScaleY(V1);
            f6Var.setTranslationY(an.Y1(c, an.M(!wj6Var.h ? 9.0f : -9.0f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override // ir9
    public final void a() {
    }
}
