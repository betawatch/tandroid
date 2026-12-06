// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dgb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public ua6 H;
    public ax9 I;
    public final int a;
    public final zfb b;
    public final u1 c;
    public final g91 d;
    public final ImageView e;
    public final bgb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final la7 x;
    public final la7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public dgb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        b83 b83Var = new b83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        zfb zfbVar = new zfb((byte) 0, context, this);
        this.b = zfbVar;
        zfbVar.setOnClickListener(new mya(this, (byte) 12));
        u1 u1Var = new u1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b = 1;
        u1Var.setOrientation(1);
        zfbVar.addView(u1Var, n0f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        agb agbVar = new agb(this, context);
        agbVar.setWillNotDraw(false);
        u1Var.addView(agbVar, n0f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        agbVar.addView(frameLayout, n0f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131744229, null));
        textView.setTextColor(-1);
        gu2.s(textView, 1, 18.0f);
        TextView l = er8.l(frameLayout, textView, n0f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(fg6.M0(2131744230, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, n0f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        g91 g91Var = new g91(this, context);
        this.d = g91Var;
        agbVar.addView(g91Var, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        g91Var.addView(imageView, n0f.e(-1, -1, yt7.D1));
        bgb bgbVar = new bgb(this, context, ul.p);
        this.f = bgbVar;
        g91Var.addView(bgbVar, n0f.e(-2, -2, 17));
        sy5 I = sy5.I(zfbVar, b83Var, zfbVar);
        la7 la7Var = new la7(getContext(), R.raw.position_below, fg6.M0(2131744240, null), R.raw.position_above, fg6.M0(2131744239, null), b83Var);
        this.x = la7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        la7Var.setOnClickListener(new View.OnClickListener(this) { // from class: yfb
            public final /* synthetic */ dgb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                dgb dgbVar = this.b;
                switch (b2) {
                    case 0:
                        ua6 ua6Var = dgbVar.H;
                        boolean z = ua6Var.f;
                        ua6Var.f = !z;
                        dgbVar.x.a(z, true);
                        dgbVar.f.b(i2, dgbVar.H, true);
                        break;
                    default:
                        ua6 ua6Var2 = dgbVar.H;
                        boolean z2 = ua6Var2.e;
                        ua6Var2.e = !z2;
                        dgbVar.y.a(z2, true);
                        dgbVar.f.b(i2, dgbVar.H, true);
                        break;
                }
            }
        });
        I.q(la7Var);
        la7 la7Var2 = new la7(context, R.raw.media_shrink, fg6.M0(2131748643, null), R.raw.media_enlarge, fg6.M0(2131748642, null), b83Var);
        this.y = la7Var2;
        la7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: yfb
            public final /* synthetic */ dgb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                dgb dgbVar = this.b;
                switch (b2) {
                    case 0:
                        ua6 ua6Var = dgbVar.H;
                        boolean z = ua6Var.f;
                        ua6Var.f = !z;
                        dgbVar.x.a(z, true);
                        dgbVar.f.b(i2, dgbVar.H, true);
                        break;
                    default:
                        ua6 ua6Var2 = dgbVar.H;
                        boolean z2 = ua6Var2.e;
                        ua6Var2.e = !z2;
                        dgbVar.y.a(z2, true);
                        dgbVar.f.b(i2, dgbVar.H, true);
                        break;
                }
            }
        });
        I.q(la7Var2);
        I.k();
        I.b(R.drawable.msg_select, fg6.M0(2131754203, null), new xfb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, fg6.M0(2131751319, null), new xfb(this, (byte) 3), true);
        u1Var.addView(I.H, n0f.p(-2, -2, 0.0f, 85));
        zfbVar.setFitsSystemWindows(true);
        zfbVar.setOnApplyWindowInsetsListener(new cgb(this));
    }

    public final void a(boolean z, xfb xfbVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new dba(this, (byte) 24));
        this.F.addListener(new ix((Object) this, z, (Object) xfbVar, (byte) 13));
        this.F.setInterpolator(n63.h);
        this.F.setDuration(z ? 420L : 320L);
        this.F.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.G) {
            return;
        }
        ax9 ax9Var = this.I;
        if (ax9Var != null) {
            ax9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new xfb(this, (byte) 1));
        this.b.invalidate();
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.G;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        zfb zfbVar = this.b;
        setContentView(zfbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = yt7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        zfbVar.setSystemUiVisibility(256);
        ul.l3(zfbVar, !svb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ul.M1(getContext())) {
            super.show();
            ul.l2(new ax9(this, (byte) 14), 14.0f);
            a(true, null);
        }
    }
}
