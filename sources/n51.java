// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n51 extends j41 implements ypd {
    public final bqd a;
    public Runnable b;
    public Runnable c;
    public p51 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public n51(bqd bqdVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = bqdVar;
        int i = fqd.pj;
        int h = bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(fqd.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            rw2.t(textView, 1, 14.0f);
            g09.y(textView, i, bqdVar, null, 2131743334);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (oo6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            i9h.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, hyg.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            hrd.s(imageView, i, bqdVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(fqd.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            i9h.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, hyg.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
    }

    @Override // o41
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // o41
    public final void d(p51 p51Var) {
        this.d = p51Var;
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
            p51 p51Var = this.d;
            if (p51Var != null) {
                p51Var.b();
            }
        }
    }

    @Override // ypd
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = fqd.pj;
            bqd bqdVar = this.a;
            int h = ((bqdVar != null ? bqdVar.h(i) : fqd.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                fqd.G1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                fqd.G1(drawable2, h, true);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public n51(bqd bqdVar, Context context, boolean z) {
        this(bqdVar, context, z, !z);
    }
}
