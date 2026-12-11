// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c41 extends y21 implements bwb {
    public final ewb a;
    public Runnable b;
    public Runnable c;
    public e41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public c41(ewb ewbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = ewbVar;
        int i = jwb.vj;
        int j = ewbVar != null ? ewbVar.j(i) : jwb.x0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(jwb.f0((j & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            ku2.s(textView, 1, 14.0f);
            zr8.x(textView, i, ewbVar, null, 2131743459);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (jh6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            sbf.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, b1f.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            hxb.s(imageView, i, ewbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(jwb.f0((j & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            sbf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, b1f.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 25));
    }

    @Override // d31
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // d31
    public final void d(e41 e41Var) {
        this.d = e41Var;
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
            e41 e41Var = this.d;
            if (e41Var != null) {
                e41Var.b();
            }
        }
    }

    @Override // bwb
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = jwb.vj;
            ewb ewbVar = this.a;
            int j = ((ewbVar != null ? ewbVar.j(i) : jwb.x0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                jwb.H1(drawable, j, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                jwb.H1(drawable2, j, true);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public c41(ewb ewbVar, Context context, boolean z) {
        this(ewbVar, context, z, !z);
    }
}
