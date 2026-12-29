// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m41 extends j31 implements rle {
    public final ule a;
    public Runnable b;
    public Runnable c;
    public o41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public m41(ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = uleVar;
        int i = yle.pj;
        int h = uleVar != null ? uleVar.h(i) : yle.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(yle.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            eu2.t(textView, 1, 14.0f);
            nu8.y(textView, i, uleVar, null, 2131743300);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (fj6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            l5i.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, euh.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            ane.s(imageView, i, uleVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(yle.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            l5i.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, euh.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
    }

    @Override // o31
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // o31
    public final void d(o41 o41Var) {
        this.d = o41Var;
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
            o41 o41Var = this.d;
            if (o41Var != null) {
                o41Var.b();
            }
        }
    }

    @Override // rle
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = yle.pj;
            ule uleVar = this.a;
            int h = ((uleVar != null ? uleVar.h(i) : yle.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                yle.G1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                yle.G1(drawable2, h, true);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public m41(ule uleVar, Context context, boolean z) {
        this(uleVar, context, z, !z);
    }
}
