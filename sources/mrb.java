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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mrb extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public kj6 K;
    public yw9 L;
    public final int a;
    public final irb b;
    public final t1 c;
    public final db1 d;
    public final ImageView e;
    public final krb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final ri7 x;
    public final ri7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public mrb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        ab3 ab3Var = new ab3();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        irb irbVar = new irb((byte) 0, context, this);
        this.b = irbVar;
        irbVar.setOnClickListener(new usa(this, (byte) 20));
        t1 t1Var = new t1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = t1Var;
        final byte b = 1;
        t1Var.setOrientation(1);
        irbVar.addView(t1Var, eff.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        jrb jrbVar = new jrb(this, context);
        jrbVar.setWillNotDraw(false);
        t1Var.addView(jrbVar, eff.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        jrbVar.addView(frameLayout, eff.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131744083, null));
        textView.setTextColor(-1);
        yw2.t(textView, 1, 18.0f);
        TextView m = k09.m(frameLayout, textView, eff.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(uo6.M0(2131744084, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, eff.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        db1 db1Var = new db1(this, context);
        this.d = db1Var;
        jrbVar.addView(db1Var, eff.d(-1, -1.0f, v28.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        db1Var.addView(imageView, eff.e(-1, -1, v28.D1));
        krb krbVar = new krb(this, context, cn.p);
        this.f = krbVar;
        db1Var.addView(krbVar, eff.e(-2, -2, 17));
        d76 I = d76.I(irbVar, ab3Var, irbVar);
        ri7 ri7Var = new ri7(getContext(), R.raw.position_below, uo6.M0(2131744094, null), R.raw.position_above, uo6.M0(2131744093, null), ab3Var);
        this.x = ri7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        ri7Var.setOnClickListener(new View.OnClickListener(this) { // from class: hrb
            public final /* synthetic */ mrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                mrb mrbVar = this.b;
                switch (b2) {
                    case 0:
                        kj6 kj6Var = mrbVar.K;
                        boolean z = kj6Var.f;
                        kj6Var.f = !z;
                        mrbVar.x.a(z, true);
                        mrbVar.f.b(i2, mrbVar.K, true);
                        break;
                    default:
                        kj6 kj6Var2 = mrbVar.K;
                        boolean z2 = kj6Var2.e;
                        kj6Var2.e = !z2;
                        mrbVar.y.a(z2, true);
                        mrbVar.f.b(i2, mrbVar.K, true);
                        break;
                }
            }
        });
        I.q(ri7Var);
        ri7 ri7Var2 = new ri7(context, R.raw.media_shrink, uo6.M0(2131748538, null), R.raw.media_enlarge, uo6.M0(2131748537, null), ab3Var);
        this.y = ri7Var2;
        ri7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hrb
            public final /* synthetic */ mrb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                mrb mrbVar = this.b;
                switch (b2) {
                    case 0:
                        kj6 kj6Var = mrbVar.K;
                        boolean z = kj6Var.f;
                        kj6Var.f = !z;
                        mrbVar.x.a(z, true);
                        mrbVar.f.b(i2, mrbVar.K, true);
                        break;
                    default:
                        kj6 kj6Var2 = mrbVar.K;
                        boolean z2 = kj6Var2.e;
                        kj6Var2.e = !z2;
                        mrbVar.y.a(z2, true);
                        mrbVar.f.b(i2, mrbVar.K, true);
                        break;
                }
            }
        });
        I.q(ri7Var2);
        I.k();
        I.b(R.drawable.msg_select, uo6.M0(2131754171, null), new frb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, uo6.M0(2131751284, null), new frb(this, (byte) 3), true);
        t1Var.addView(I.H, eff.p(-2, -2, 0.0f, 85));
        irbVar.setFitsSystemWindows(true);
        irbVar.setOnApplyWindowInsetsListener(new lrb(this));
    }

    public final void a(boolean z, frb frbVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new grb(this, (byte) 0));
        this.I.addListener(new qy((Object) this, z, (Object) frbVar, (byte) 13));
        this.I.setInterpolator(k93.h);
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
        yw9 yw9Var = this.L;
        if (yw9Var != null) {
            yw9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new frb(this, (byte) 1));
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
        irb irbVar = this.b;
        setContentView(irbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = v28.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        irbVar.setSystemUiVisibility(256);
        cn.n3(irbVar, !d7c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            super.show();
            cn.n2(new yw9(this, (byte) 19), 14.0f);
            a(true, null);
        }
    }
}
