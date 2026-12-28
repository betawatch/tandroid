// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l41 extends i31 implements tie {
    public final wie a;
    public Runnable b;
    public Runnable c;
    public n41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public l41(wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = wieVar;
        int i = aje.pj;
        int h = wieVar != null ? wieVar.h(i) : aje.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(aje.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            du2.t(textView, 1, 14.0f);
            vs8.y(textView, i, wieVar, null, 2131743334);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (ki6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            t1i.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, nqh.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            cke.s(imageView, i, wieVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(aje.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            t1i.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, nqh.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
    }

    @Override // n31
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // n31
    public final void d(n41 n41Var) {
        this.d = n41Var;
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
            n41 n41Var = this.d;
            if (n41Var != null) {
                n41Var.b();
            }
        }
    }

    @Override // tie
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = aje.pj;
            wie wieVar = this.a;
            int h = ((wieVar != null ? wieVar.h(i) : aje.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                aje.G1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                aje.G1(drawable2, h, true);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public l41(wie wieVar, Context context, boolean z) {
        this(wieVar, context, z, !z);
    }
}
