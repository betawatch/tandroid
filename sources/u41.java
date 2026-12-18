// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u41 extends q31 implements c6c {
    public final f6c a;
    public Runnable b;
    public Runnable c;
    public w41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public u41(f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = f6cVar;
        int i = j6c.pj;
        int i2 = f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(j6c.c0((i2 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            xv2.t(textView, 1, 14.0f);
            wz8.y(textView, i, f6cVar, null, 2131743407);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (on6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            wof.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, zdf.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(j6c.c0((i2 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            wof.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, zdf.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 25));
    }

    @Override // v31
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // v31
    public final void d(w41 w41Var) {
        this.d = w41Var;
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
            w41 w41Var = this.d;
            if (w41Var != null) {
                w41Var.b();
            }
        }
    }

    @Override // c6c
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = j6c.pj;
            f6c f6cVar = this.a;
            int i2 = ((f6cVar != null ? f6cVar.i(i) : j6c.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                j6c.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                j6c.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public u41(f6c f6cVar, Context context, boolean z) {
        this(f6cVar, context, z, !z);
    }
}
