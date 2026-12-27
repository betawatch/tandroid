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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class frb extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public ej6 K;
    public sw9 L;
    public final int a;
    public final brb b;
    public final t1 c;
    public final ya1 d;
    public final ImageView e;
    public final drb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final ii7 x;
    public final ii7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public frb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        ta3 ta3Var = new ta3();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        brb brbVar = new brb((byte) 0, context, this);
        this.b = brbVar;
        brbVar.setOnClickListener(new nsa(this, (byte) 20));
        t1 t1Var = new t1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = t1Var;
        final byte b = 1;
        t1Var.setOrientation(1);
        brbVar.addView(t1Var, hyg.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        crb crbVar = new crb(this, context);
        crbVar.setWillNotDraw(false);
        t1Var.addView(crbVar, hyg.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        crbVar.addView(frameLayout, hyg.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131744083, null));
        textView.setTextColor(-1);
        rw2.t(textView, 1, 18.0f);
        TextView m = g09.m(frameLayout, textView, hyg.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(oo6.M0(2131744084, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, hyg.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        ya1 ya1Var = new ya1(this, context);
        this.d = ya1Var;
        crbVar.addView(ya1Var, hyg.d(-1, -1.0f, q28.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ya1Var.addView(imageView, hyg.e(-1, -1, q28.D1));
        drb drbVar = new drb(this, context, an.p);
        this.f = drbVar;
        ya1Var.addView(drbVar, hyg.e(-2, -2, 17));
        w66 I = w66.I(brbVar, ta3Var, brbVar);
        ii7 ii7Var = new ii7(getContext(), R.raw.position_below, oo6.M0(2131744094, null), R.raw.position_above, oo6.M0(2131744093, null), ta3Var);
        this.x = ii7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        ii7Var.setOnClickListener(new View.OnClickListener(this) { // from class: arb
            public final /* synthetic */ frb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                frb frbVar = this.b;
                switch (b2) {
                    case 0:
                        ej6 ej6Var = frbVar.K;
                        boolean z = ej6Var.f;
                        ej6Var.f = !z;
                        frbVar.x.a(z, true);
                        frbVar.f.b(i2, frbVar.K, true);
                        break;
                    default:
                        ej6 ej6Var2 = frbVar.K;
                        boolean z2 = ej6Var2.e;
                        ej6Var2.e = !z2;
                        frbVar.y.a(z2, true);
                        frbVar.f.b(i2, frbVar.K, true);
                        break;
                }
            }
        });
        I.q(ii7Var);
        ii7 ii7Var2 = new ii7(context, R.raw.media_shrink, oo6.M0(2131748538, null), R.raw.media_enlarge, oo6.M0(2131748537, null), ta3Var);
        this.y = ii7Var2;
        ii7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: arb
            public final /* synthetic */ frb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                frb frbVar = this.b;
                switch (b2) {
                    case 0:
                        ej6 ej6Var = frbVar.K;
                        boolean z = ej6Var.f;
                        ej6Var.f = !z;
                        frbVar.x.a(z, true);
                        frbVar.f.b(i2, frbVar.K, true);
                        break;
                    default:
                        ej6 ej6Var2 = frbVar.K;
                        boolean z2 = ej6Var2.e;
                        ej6Var2.e = !z2;
                        frbVar.y.a(z2, true);
                        frbVar.f.b(i2, frbVar.K, true);
                        break;
                }
            }
        });
        I.q(ii7Var2);
        I.k();
        I.b(R.drawable.msg_select, oo6.M0(2131754171, null), new yqb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, oo6.M0(2131751284, null), new yqb(this, (byte) 3), true);
        t1Var.addView(I.H, hyg.p(-2, -2, 0.0f, 85));
        brbVar.setFitsSystemWindows(true);
        brbVar.setOnApplyWindowInsetsListener(new erb(this));
    }

    public final void a(boolean z, yqb yqbVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new zqb(this, (byte) 0));
        this.I.addListener(new oy((Object) this, z, (Object) yqbVar, (byte) 13));
        this.I.setInterpolator(c93.h);
        this.I.setDuration(z ? 420L : 320L);
        this.I.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (this.J) {
            return;
        }
        sw9 sw9Var = this.L;
        if (sw9Var != null) {
            sw9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new yqb(this, (byte) 1));
        this.b.invalidate();
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return !this.J;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        brb brbVar = this.b;
        setContentView(brbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = q28.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        brbVar.setSystemUiVisibility(256);
        an.o3(brbVar, !fqd.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            an.n2(new sw9(this, (byte) 19), 14.0f);
            a(true, null);
        }
    }
}
