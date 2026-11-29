// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class f6 extends FrameLayout implements od9 {
    public final wqb a;
    public final bj4 b;
    public final pd9 c;

    public f6(Context context, wqb wqbVar, bj4 bj4Var) {
        super(context);
        this.c = new pd9(this, r53.h, 350L);
        this.a = wqbVar;
        this.b = bj4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence charSequence2;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        pd9 pd9Var = this.c;
        if (isEmpty) {
            pd9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        bj4 bj4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            bj4Var.M(valueOf, indexOf);
            z2 = true;
            charSequence2 = valueOf;
        } else {
            z2 = false;
            charSequence2 = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = brb.Xl;
        wqb wqbVar = this.a;
        asb.X(e6Var, i, wqbVar);
        asb.G(e6Var, i, wqbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(charSequence2);
        if (z2) {
            bj4Var.c(e6Var);
        }
        addView(e6Var, dve.c(-2.0f, -2));
        pd9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            w86 w86Var = (w86) it.next();
            e6 e6Var = (e6) w86Var.a;
            int i = brb.Xl;
            wqb wqbVar = this.a;
            e6Var.setTextColor(brb.v0(i, wqbVar));
            ((e6) w86Var.a).setLinkTextColor(brb.v0(i, wqbVar));
        }
    }

    public void f(pd9 pd9Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            w86 w86Var = (w86) it.next();
            float c = w86Var.c();
            Object obj = w86Var.a;
            float R1 = hm.R1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(R1);
            e6Var.setScaleY(R1);
            e6Var.setTranslationY(hm.U1(c, hm.L(!w86Var.h ? 9.0f : -9.0f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override // od9
    public final void c() {
    }
}
