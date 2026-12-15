// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c41 extends y21 implements vxb {
    public final yxb a;
    public Runnable b;
    public Runnable c;
    public e41 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public c41(yxb yxbVar, Context context, boolean z, boolean z2) {
        super(context);
        float f;
        this.a = yxbVar;
        int i = cyb.pj;
        int i2 = yxbVar != null ? yxbVar.i(i) : cyb.v0(null, i, false);
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(cyb.c0((i2 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            zu2.r(textView, 1, 14.0f);
            ct8.y(textView, i, yxbVar, null, 2131743443);
            textView.setGravity(16);
            float f2 = z2 ? 34.0f : 12.0f;
            if (hi6.a0) {
                f = 12.0f;
            } else {
                f = f2;
                f2 = 12.0f;
            }
            wdf.a(textView, f, 8.0f, f2, 8.0f);
            addView(textView, h3f.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.chats_undo);
            ezb.s(imageView, i, yxbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(cyb.c0((i2 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            wdf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, h3f.h(56.0f, 48.0f, 16));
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

    @Override // vxb
    public final void updateColors() {
        Drawable drawable;
        try {
            int i = cyb.pj;
            yxb yxbVar = this.a;
            int i2 = ((yxbVar != null ? yxbVar.i(i) : cyb.v0(null, i, false)) & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                cyb.F1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                cyb.F1(drawable2, i2, true);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public c41(yxb yxbVar, Context context, boolean z) {
        this(yxbVar, context, z, !z);
    }
}
