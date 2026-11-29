// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t31 extends p21 implements tqb {
    public final wqb a;
    public Runnable b;
    public Runnable c;
    public v31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public t31(wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = wqbVar;
        int i = brb.xj;
        int h = wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(brb.f0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            ht2.t(textView, 1, 14.0f);
            um8.x(textView, i, wqbVar, null, 2131743508);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (nd6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            w5f.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, dve.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            asb.s(imageView, i, wqbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(brb.f0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            w5f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, dve.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 25));
    }

    @Override // u21
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // u21
    public final void d(v31 v31Var) {
        this.d = v31Var;
    }

    public final void e(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void f() {
        if (this.d != null) {
            this.f = true;
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
            v31 v31Var = this.d;
            if (v31Var != null) {
                v31Var.b();
            }
        }
    }

    @Override // tqb
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = brb.xj;
            wqb wqbVar = this.a;
            int h = ((wqbVar != null ? wqbVar.h(i) : brb.w0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                brb.F1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                brb.F1(drawable2, h, true);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public t31(wqb wqbVar, Context context, boolean z) {
        this(wqbVar, context, z, !z);
    }
}
