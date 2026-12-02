// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f31 extends b21 implements xsb {
    public final atb a;
    public Runnable b;
    public Runnable c;
    public h31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public f31(atb atbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = atbVar;
        int i = etb.xj;
        int i2 = atbVar != null ? atbVar.i(i) : etb.w0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(etb.f0((i2 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            et2.s(textView, 1, 14.0f);
            zo8.x(textView, i, atbVar, null, 2131743527);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (ue6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            j8f.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, vxe.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            cub.s(imageView, i, atbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(etb.f0((i2 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            j8f.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, vxe.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 24));
    }

    @Override // g21
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // g21
    public final void d(h31 h31Var) {
        this.d = h31Var;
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
            h31 h31Var = this.d;
            if (h31Var != null) {
                h31Var.b();
            }
        }
    }

    @Override // xsb
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = etb.xj;
            atb atbVar = this.a;
            int i2 = ((atbVar != null ? atbVar.i(i) : etb.w0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                etb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                etb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public f31(atb atbVar, Context context, boolean z) {
        this(atbVar, context, z, !z);
    }
}
