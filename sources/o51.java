// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o51 extends k41 implements hrd {
    public final krd a;
    public Runnable b;
    public Runnable c;
    public q51 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public o51(krd krdVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = krdVar;
        int i = ord.pj;
        int h = krdVar != null ? krdVar.h(i) : ord.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(ord.d0((h & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            sw2.t(textView, 1, 14.0f);
            g19.y(textView, i, krdVar, null, 2131743334);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (qo6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            vah.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, tzg.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(ord.d0((h & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            vah.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, tzg.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new j1(this, (byte) 26));
    }

    @Override // p41
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // p41
    public final void d(q51 q51Var) {
        this.d = q51Var;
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
            q51 q51Var = this.d;
            if (q51Var != null) {
                q51Var.b();
            }
        }
    }

    @Override // hrd
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = ord.pj;
            krd krdVar = this.a;
            int h = ((krdVar != null ? krdVar.h(i) : ord.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                ord.G1(drawable, h, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                ord.G1(drawable2, h, true);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public o51(krd krdVar, Context context, boolean z) {
        this(krdVar, context, z, !z);
    }
}
