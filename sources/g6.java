// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class g6 extends FrameLayout implements wh9 {
    public final nvb a;
    public final dl4 b;
    public final xh9 c;

    public g6(Context context, nvb nvbVar, dl4 dl4Var) {
        super(context);
        this.c = new xh9(this, n63.h, 350L);
        this.a = nvbVar;
        this.b = dl4Var;
    }

    public final void b(CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence charSequence2;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        xh9 xh9Var = this.c;
        if (isEmpty) {
            xh9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        dl4 dl4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            dl4Var.M(valueOf, indexOf);
            z2 = true;
            charSequence2 = valueOf;
        } else {
            z2 = false;
            charSequence2 = charSequence;
        }
        f6 f6Var = new f6(this, getContext());
        int i = svb.Vl;
        nvb nvbVar = this.a;
        qwb.X(f6Var, i, nvbVar);
        qwb.G(f6Var, i, nvbVar);
        f6Var.setTextSize(1, 14.0f);
        f6Var.setAlpha(0.0f);
        f6Var.setText(charSequence2);
        if (z2) {
            dl4Var.c(f6Var);
        }
        addView(f6Var, n0f.c(-2.0f, -2));
        xh9Var.h(f6Var, true);
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mb6 mb6Var = (mb6) it.next();
            f6 f6Var = (f6) mb6Var.a;
            int i = svb.Vl;
            nvb nvbVar = this.a;
            f6Var.setTextColor(svb.w0(i, nvbVar));
            ((f6) mb6Var.a).setLinkTextColor(svb.w0(i, nvbVar));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    public void h(xh9 xh9Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            mb6 mb6Var = (mb6) it.next();
            float c = mb6Var.c();
            Object obj = mb6Var.a;
            float T1 = ul.T1(0.85f, 1.0f, c);
            f6 f6Var = (f6) obj;
            f6Var.setAlpha(c);
            f6Var.setScaleX(T1);
            f6Var.setScaleY(T1);
            f6Var.setTranslationY(ul.W1(c, ul.M(!mb6Var.h ? 9.0f : -9.0f), 0));
        }
    }

    @Override // wh9
    public final void a() {
    }
}
