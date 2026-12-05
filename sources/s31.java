// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s31 extends o21 implements evb {
    public final hvb a;
    public Runnable b;
    public Runnable c;
    public u31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public s31(hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = hvbVar;
        int i = lvb.xj;
        int i2 = hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(lvb.f0((i2 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            zt2.s(textView, 1, 14.0f);
            xq8.x(textView, i, hvbVar, null, 2131743481);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (ag6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            abf.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, j0f.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            jwb.s(imageView, i, hvbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(lvb.f0((i2 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            abf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, j0f.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 24));
    }

    @Override // t21
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable == null || this.f) {
            return;
        }
        runnable.run();
    }

    @Override // t21
    public final void d(u31 u31Var) {
        this.d = u31Var;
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
            u31 u31Var = this.d;
            if (u31Var != null) {
                u31Var.b();
            }
        }
    }

    @Override // evb
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = lvb.xj;
            hvb hvbVar = this.a;
            int i2 = ((hvbVar != null ? hvbVar.i(i) : lvb.w0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                lvb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                lvb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public s31(hvb hvbVar, Context context, boolean z) {
        this(hvbVar, context, z, !z);
    }
}
