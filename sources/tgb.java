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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tgb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public yb6 H;
    public ox9 I;
    public final int a;
    public final pgb b;
    public final u1 c;
    public final m91 d;
    public final ImageView e;
    public final rgb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final db7 x;
    public final db7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public tgb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        e83 e83Var = new e83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        pgb pgbVar = new pgb((byte) 0, context, this);
        this.b = pgbVar;
        pgbVar.setOnClickListener(new opa(this, (byte) 17));
        u1 u1Var = new u1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b = 1;
        u1Var.setOrientation(1);
        pgbVar.addView(u1Var, b1f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        qgb qgbVar = new qgb(this, context);
        qgbVar.setWillNotDraw(false);
        u1Var.addView(qgbVar, b1f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        qgbVar.addView(frameLayout, b1f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131744206, null));
        textView.setTextColor(-1);
        ku2.s(textView, 1, 18.0f);
        TextView l = zr8.l(frameLayout, textView, b1f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(jh6.M0(2131744207, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, b1f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        m91 m91Var = new m91(this, context);
        this.d = m91Var;
        qgbVar.addView(m91Var, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        m91Var.addView(imageView, b1f.e(-1, -1, ru7.D1));
        rgb rgbVar = new rgb(this, context, am.p);
        this.f = rgbVar;
        m91Var.addView(rgbVar, b1f.e(-2, -2, 17));
        uz5 I = uz5.I(pgbVar, e83Var, pgbVar);
        db7 db7Var = new db7(getContext(), R.raw.position_below, jh6.M0(2131744217, null), R.raw.position_above, jh6.M0(2131744216, null), e83Var);
        this.x = db7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        db7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ogb
            public final /* synthetic */ tgb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                tgb tgbVar = this.b;
                switch (b2) {
                    case 0:
                        yb6 yb6Var = tgbVar.H;
                        boolean z = yb6Var.f;
                        yb6Var.f = !z;
                        tgbVar.x.a(z, true);
                        tgbVar.f.b(i2, tgbVar.H, true);
                        break;
                    default:
                        yb6 yb6Var2 = tgbVar.H;
                        boolean z2 = yb6Var2.e;
                        yb6Var2.e = !z2;
                        tgbVar.y.a(z2, true);
                        tgbVar.f.b(i2, tgbVar.H, true);
                        break;
                }
            }
        });
        I.q(db7Var);
        db7 db7Var2 = new db7(context, R.raw.media_shrink, jh6.M0(2131748626, null), R.raw.media_enlarge, jh6.M0(2131748625, null), e83Var);
        this.y = db7Var2;
        db7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ogb
            public final /* synthetic */ tgb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                tgb tgbVar = this.b;
                switch (b2) {
                    case 0:
                        yb6 yb6Var = tgbVar.H;
                        boolean z = yb6Var.f;
                        yb6Var.f = !z;
                        tgbVar.x.a(z, true);
                        tgbVar.f.b(i2, tgbVar.H, true);
                        break;
                    default:
                        yb6 yb6Var2 = tgbVar.H;
                        boolean z2 = yb6Var2.e;
                        yb6Var2.e = !z2;
                        tgbVar.y.a(z2, true);
                        tgbVar.f.b(i2, tgbVar.H, true);
                        break;
                }
            }
        });
        I.q(db7Var2);
        I.k();
        I.b(R.drawable.msg_select, jh6.M0(2131754203, null), new ngb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, jh6.M0(2131751320, null), new ngb(this, (byte) 3), true);
        u1Var.addView(I.H, b1f.p(-2, -2, 0.0f, 85));
        pgbVar.setFitsSystemWindows(true);
        pgbVar.setOnApplyWindowInsetsListener(new sgb(this));
    }

    public final void a(boolean z, ngb ngbVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new oaa(this, (byte) 26));
        this.F.addListener(new mx((Object) this, z, (Object) ngbVar, (byte) 13));
        this.F.setInterpolator(r63.h);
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
        ox9 ox9Var = this.I;
        if (ox9Var != null) {
            ox9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new ngb(this, (byte) 1));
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
        pgb pgbVar = this.b;
        setContentView(pgbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ru7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        pgbVar.setSystemUiVisibility(256);
        am.m3(pgbVar, !jwb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (am.N1(getContext())) {
            super.show();
            am.m2(new ox9(this, (byte) 15), 14.0f);
            a(true, null);
        }
    }
}
