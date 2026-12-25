// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s51 extends o41 implements w6c {
    public final z6c a;
    public Runnable b;
    public Runnable c;
    public u51 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public s51(z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = z6cVar;
        int i = d7c.pj;
        int h = z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(d7c.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            yw2.t(textView, 1, 14.0f);
            k09.y(textView, i, z6cVar, null, 2131743334);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (uo6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            cqf.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, eff.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            f8c.s(imageView, i, z6cVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(d7c.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            cqf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, eff.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
    }

    @Override // t41
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // t41
    public final void d(u51 u51Var) {
        this.d = u51Var;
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
            u51 u51Var = this.d;
            if (u51Var != null) {
                u51Var.b();
            }
        }
    }

    @Override // w6c
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = d7c.pj;
            z6c z6cVar = this.a;
            int h = ((z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                d7c.G1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                d7c.G1(drawable2, h, true);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public s51(z6c z6cVar, Context context, boolean z) {
        this(z6cVar, context, z, !z);
    }
}
