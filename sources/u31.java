// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u31 extends s21 implements xue {
    public final ave a;
    public Runnable b;
    public Runnable c;
    public w31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public u31(ave aveVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = aveVar;
        int i = eve.pj;
        int h = aveVar != null ? aveVar.h(i) : eve.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(eve.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            sr2.s(textView, 1, 14.0f);
            qm8.y(textView, i, aveVar, null, 2131743236);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (md6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            cfi.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, f2i.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            fwe.s(imageView, i, aveVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(eve.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            cfi.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, f2i.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
    }

    @Override // x21
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // x21
    public final void d(w31 w31Var) {
        this.d = w31Var;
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
            w31 w31Var = this.d;
            if (w31Var != null) {
                w31Var.b();
            }
        }
    }

    @Override // xue
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = eve.pj;
            ave aveVar = this.a;
            int h = ((aveVar != null ? aveVar.h(i) : eve.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                eve.G1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                eve.G1(drawable2, h, true);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public u31(ave aveVar, Context context, boolean z) {
        this(aveVar, context, z, !z);
    }
}
