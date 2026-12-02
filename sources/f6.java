// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class f6 extends FrameLayout implements gg9 {
    public final stb a;
    public final qk4 b;
    public final hg9 c;

    public f6(Context context, stb stbVar, qk4 qk4Var) {
        super(context);
        this.c = new hg9(this, j63.h, 350L);
        this.a = stbVar;
        this.b = qk4Var;
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean z2;
        CharSequence charSequence2;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        hg9 hg9Var = this.c;
        if (isEmpty) {
            hg9Var.a.m(null, true);
            return;
        }
        int indexOf = TextUtils.indexOf(charSequence, "...");
        qk4 qk4Var = this.b;
        if (indexOf >= 0) {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            qk4Var.M(valueOf, indexOf);
            z2 = true;
            charSequence2 = valueOf;
        } else {
            z2 = false;
            charSequence2 = charSequence;
        }
        e6 e6Var = new e6(this, getContext());
        int i = xtb.Xl;
        stb stbVar = this.a;
        vub.X(e6Var, i, stbVar);
        vub.G(e6Var, i, stbVar);
        e6Var.setTextSize(1, 14.0f);
        e6Var.setAlpha(0.0f);
        e6Var.setText(charSequence2);
        if (z2) {
            qk4Var.e(e6Var);
        }
        addView(e6Var, tye.c(-2.0f, -2));
        hg9Var.h(e6Var, true);
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wa6 wa6Var = (wa6) it.next();
            e6 e6Var = (e6) wa6Var.a;
            int i = xtb.Xl;
            stb stbVar = this.a;
            e6Var.setTextColor(xtb.v0(i, stbVar));
            ((e6) wa6Var.a).setLinkTextColor(xtb.v0(i, stbVar));
        }
    }

    public void e(hg9 hg9Var) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            wa6 wa6Var = (wa6) it.next();
            float c = wa6Var.c();
            Object obj = wa6Var.a;
            float S1 = ol.S1(0.85f, 1.0f, c);
            e6 e6Var = (e6) obj;
            e6Var.setAlpha(c);
            e6Var.setScaleX(S1);
            e6Var.setScaleY(S1);
            e6Var.setTranslationY(ol.V1(c, ol.M(!wa6Var.h ? 9.0f : -9.0f), 0));
        }
    }

    public float getTotalVisibility() {
        return this.c.a.d.c.a;
    }

    @Override // gg9
    public final void d() {
    }
}
