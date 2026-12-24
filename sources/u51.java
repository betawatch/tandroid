// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u51 extends q41 implements e8c {
    public final h8c a;
    public Runnable b;
    public Runnable c;
    public w51 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public u51(h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = h8cVar;
        int i = l8c.pj;
        int h = h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(l8c.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            ax2.t(textView, 1, 14.0f);
            j19.y(textView, i, h8cVar, null, 2131743331);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (xo6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            jrf.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, mgf.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            n9c.s(imageView, i, h8cVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(l8c.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            jrf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, mgf.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
    }

    @Override // v41
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // v41
    public final void d(w51 w51Var) {
        this.d = w51Var;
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
            w51 w51Var = this.d;
            if (w51Var != null) {
                w51Var.b();
            }
        }
    }

    @Override // e8c
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = l8c.pj;
            h8c h8cVar = this.a;
            int h = ((h8cVar != null ? h8cVar.h(i) : l8c.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                l8c.G1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                l8c.G1(drawable2, h, true);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public u51(h8c h8cVar, Context context, boolean z) {
        this(h8cVar, context, z, !z);
    }
}
