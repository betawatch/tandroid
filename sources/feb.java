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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class feb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public fa6 H;
    public bn9 I;
    public final int a;
    public final beb b;
    public final u1 c;
    public final b91 d;
    public final ImageView e;
    public final deb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final v97 x;
    public final v97 y;

    /* JADX WARN: Multi-variable type inference failed */
    public feb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        x73 x73Var = new x73();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        beb bebVar = new beb((byte) 0, context, this);
        this.b = bebVar;
        byte b = 11;
        bebVar.setOnClickListener(new gya(this, b));
        u1 u1Var = new u1(b, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b2 = 1;
        u1Var.setOrientation(1);
        bebVar.addView(u1Var, sye.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        ceb cebVar = new ceb(this, context);
        cebVar.setWillNotDraw(false);
        u1Var.addView(cebVar, sye.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        cebVar.addView(frameLayout, sye.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131744270, null));
        textView.setTextColor(-1);
        zt2.s(textView, 1, 18.0f);
        TextView l = op8.l(frameLayout, textView, sye.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(qf6.M0(2131744271, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, sye.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        b91 b91Var = new b91(this, context);
        this.d = b91Var;
        cebVar.addView(b91Var, sye.d(-1, -1.0f, es7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        b91Var.addView(imageView, sye.e(-1, -1, es7.D1));
        deb debVar = new deb(this, context, pl.p);
        this.f = debVar;
        b91Var.addView(debVar, sye.e(-2, -2, 17));
        dy5 I = dy5.I(bebVar, x73Var, bebVar);
        v97 v97Var = new v97(getContext(), R.raw.position_below, qf6.M0(2131744281, null), R.raw.position_above, qf6.M0(2131744280, null), x73Var);
        this.x = v97Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        v97Var.setOnClickListener(new View.OnClickListener(this) { // from class: aeb
            public final /* synthetic */ feb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = objArr;
                int i2 = i;
                feb febVar = this.b;
                switch (b3) {
                    case 0:
                        fa6 fa6Var = febVar.H;
                        boolean z = fa6Var.f;
                        fa6Var.f = !z;
                        febVar.x.a(z, true);
                        febVar.f.b(i2, febVar.H, true);
                        break;
                    default:
                        fa6 fa6Var2 = febVar.H;
                        boolean z2 = fa6Var2.e;
                        fa6Var2.e = !z2;
                        febVar.y.a(z2, true);
                        febVar.f.b(i2, febVar.H, true);
                        break;
                }
            }
        });
        I.q(v97Var);
        v97 v97Var2 = new v97(context, R.raw.media_shrink, qf6.M0(2131748642, null), R.raw.media_enlarge, qf6.M0(2131748641, null), x73Var);
        this.y = v97Var2;
        v97Var2.setOnClickListener(new View.OnClickListener(this) { // from class: aeb
            public final /* synthetic */ feb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                int i2 = i;
                feb febVar = this.b;
                switch (b3) {
                    case 0:
                        fa6 fa6Var = febVar.H;
                        boolean z = fa6Var.f;
                        fa6Var.f = !z;
                        febVar.x.a(z, true);
                        febVar.f.b(i2, febVar.H, true);
                        break;
                    default:
                        fa6 fa6Var2 = febVar.H;
                        boolean z2 = fa6Var2.e;
                        fa6Var2.e = !z2;
                        febVar.y.a(z2, true);
                        febVar.f.b(i2, febVar.H, true);
                        break;
                }
            }
        });
        I.q(v97Var2);
        I.k();
        I.b(R.drawable.msg_select, qf6.M0(2131754203, null), new zdb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, qf6.M0(2131751318, null), new zdb(this, (byte) 3), true);
        u1Var.addView(I.F, sye.p(-2, -2, 0.0f, 85));
        bebVar.setFitsSystemWindows(true);
        bebVar.setOnApplyWindowInsetsListener(new eeb(this));
    }

    public final void a(boolean z, zdb zdbVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new dja(this, (byte) 20));
        this.F.addListener(new dx((Object) this, z, (Object) zdbVar, (byte) 13));
        this.F.setInterpolator(k63.h);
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
        bn9 bn9Var = this.I;
        if (bn9Var != null) {
            bn9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new zdb(this, (byte) 1));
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
        beb bebVar = this.b;
        setContentView(bebVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = es7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        bebVar.setSystemUiVisibility(256);
        pl.l3(bebVar, !wtb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            super.show();
            pl.l2(new bn9(this, (byte) 15), 14.0f);
            a(true, null);
        }
    }
}
