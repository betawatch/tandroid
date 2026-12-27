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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class esb extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public gj6 K;
    public rx9 L;
    public final int a;
    public final asb b;
    public final t1 c;
    public final za1 d;
    public final ImageView e;
    public final csb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final wi7 x;
    public final wi7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public esb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        ua3 ua3Var = new ua3();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        asb asbVar = new asb((byte) 0, context, this);
        this.b = asbVar;
        asbVar.setOnClickListener(new nta(this, (byte) 20));
        t1 t1Var = new t1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = t1Var;
        final byte b = 1;
        t1Var.setOrientation(1);
        asbVar.addView(t1Var, tzg.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        bsb bsbVar = new bsb(this, context);
        bsbVar.setWillNotDraw(false);
        t1Var.addView(bsbVar, tzg.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        bsbVar.addView(frameLayout, tzg.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131744083, null));
        textView.setTextColor(-1);
        sw2.t(textView, 1, 18.0f);
        TextView m = g19.m(frameLayout, textView, tzg.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(qo6.M0(2131744084, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, tzg.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        za1 za1Var = new za1(this, context);
        this.d = za1Var;
        bsbVar.addView(za1Var, tzg.d(-1, -1.0f, e38.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        za1Var.addView(imageView, tzg.e(-1, -1, e38.D1));
        csb csbVar = new csb(this, context, an.p);
        this.f = csbVar;
        za1Var.addView(csbVar, tzg.e(-2, -2, 17));
        y66 I = y66.I(asbVar, ua3Var, asbVar);
        wi7 wi7Var = new wi7(getContext(), R.raw.position_below, qo6.M0(2131744094, null), R.raw.position_above, qo6.M0(2131744093, null), ua3Var);
        this.x = wi7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        wi7Var.setOnClickListener(new View.OnClickListener(this) { // from class: zrb
            public final /* synthetic */ esb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                esb esbVar = this.b;
                switch (b2) {
                    case 0:
                        gj6 gj6Var = esbVar.K;
                        boolean z = gj6Var.f;
                        gj6Var.f = !z;
                        esbVar.x.a(z, true);
                        esbVar.f.b(i2, esbVar.K, true);
                        break;
                    default:
                        gj6 gj6Var2 = esbVar.K;
                        boolean z2 = gj6Var2.e;
                        gj6Var2.e = !z2;
                        esbVar.y.a(z2, true);
                        esbVar.f.b(i2, esbVar.K, true);
                        break;
                }
            }
        });
        I.q(wi7Var);
        wi7 wi7Var2 = new wi7(context, R.raw.media_shrink, qo6.M0(2131748538, null), R.raw.media_enlarge, qo6.M0(2131748537, null), ua3Var);
        this.y = wi7Var2;
        wi7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: zrb
            public final /* synthetic */ esb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                esb esbVar = this.b;
                switch (b2) {
                    case 0:
                        gj6 gj6Var = esbVar.K;
                        boolean z = gj6Var.f;
                        gj6Var.f = !z;
                        esbVar.x.a(z, true);
                        esbVar.f.b(i2, esbVar.K, true);
                        break;
                    default:
                        gj6 gj6Var2 = esbVar.K;
                        boolean z2 = gj6Var2.e;
                        gj6Var2.e = !z2;
                        esbVar.y.a(z2, true);
                        esbVar.f.b(i2, esbVar.K, true);
                        break;
                }
            }
        });
        I.q(wi7Var2);
        I.k();
        I.b(R.drawable.msg_select, qo6.M0(2131754171, null), new xrb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, qo6.M0(2131751284, null), new xrb(this, (byte) 3), true);
        t1Var.addView(I.H, tzg.p(-2, -2, 0.0f, 85));
        asbVar.setFitsSystemWindows(true);
        asbVar.setOnApplyWindowInsetsListener(new dsb(this));
    }

    public final void a(boolean z, xrb xrbVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new yrb(this, (byte) 0));
        this.I.addListener(new oy((Object) this, z, (Object) xrbVar, (byte) 13));
        this.I.setInterpolator(d93.h);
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
        rx9 rx9Var = this.L;
        if (rx9Var != null) {
            rx9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new xrb(this, (byte) 1));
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
        asb asbVar = this.b;
        setContentView(asbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = e38.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        asbVar.setSystemUiVisibility(256);
        an.o3(asbVar, !ord.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            an.n2(new rx9(this, (byte) 19), 14.0f);
            a(true, null);
        }
    }
}
