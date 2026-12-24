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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pkb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public ld6 H;
    public gr9 I;
    public final int a;
    public final bm6 b;
    public final u1 c;
    public final m91 d;
    public final ImageView e;
    public final nkb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final gd7 x;
    public final gd7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public pkb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        n83 n83Var = new n83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        bm6 bm6Var = new bm6((byte) 29, context, this);
        this.b = bm6Var;
        bm6Var.setOnClickListener(new wsa(this, (byte) 18));
        u1 u1Var = new u1((byte) 11, context, false);
        this.c = u1Var;
        final byte b = 1;
        u1Var.setOrientation(1);
        bm6Var.addView(u1Var, n6f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        mkb mkbVar = new mkb(this, context);
        mkbVar.setWillNotDraw(false);
        u1Var.addView(mkbVar, n6f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        mkbVar.addView(frameLayout, n6f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131744111, null));
        textView.setTextColor(-1);
        xu2.r(textView, 1, 18.0f);
        TextView m = vu8.m(frameLayout, textView, n6f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(wi6.M0(2131744112, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, n6f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        m91 m91Var = new m91(this, context);
        this.d = m91Var;
        mkbVar.addView(m91Var, n6f.d(-1, -1.0f, xw7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        m91Var.addView(imageView, n6f.e(-1, -1, xw7.D1));
        nkb nkbVar = new nkb(this, context, bm.p);
        this.f = nkbVar;
        m91Var.addView(nkbVar, n6f.e(-2, -2, 17));
        g16 I = g16.I(bm6Var, n83Var, bm6Var);
        gd7 gd7Var = new gd7(getContext(), R.raw.position_below, wi6.M0(2131744122, null), R.raw.position_above, wi6.M0(2131744121, null), n83Var);
        this.x = gd7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        gd7Var.setOnClickListener(new View.OnClickListener(this) { // from class: lkb
            public final /* synthetic */ pkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                pkb pkbVar = this.b;
                switch (b2) {
                    case 0:
                        ld6 ld6Var = pkbVar.H;
                        boolean z = ld6Var.f;
                        ld6Var.f = !z;
                        pkbVar.x.a(z, true);
                        pkbVar.f.b(i2, pkbVar.H, true);
                        break;
                    default:
                        ld6 ld6Var2 = pkbVar.H;
                        boolean z2 = ld6Var2.e;
                        ld6Var2.e = !z2;
                        pkbVar.y.a(z2, true);
                        pkbVar.f.b(i2, pkbVar.H, true);
                        break;
                }
            }
        });
        I.q(gd7Var);
        gd7 gd7Var2 = new gd7(context, R.raw.media_shrink, wi6.M0(2131748568, null), R.raw.media_enlarge, wi6.M0(2131748567, null), n83Var);
        this.y = gd7Var2;
        gd7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: lkb
            public final /* synthetic */ pkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                pkb pkbVar = this.b;
                switch (b2) {
                    case 0:
                        ld6 ld6Var = pkbVar.H;
                        boolean z = ld6Var.f;
                        ld6Var.f = !z;
                        pkbVar.x.a(z, true);
                        pkbVar.f.b(i2, pkbVar.H, true);
                        break;
                    default:
                        ld6 ld6Var2 = pkbVar.H;
                        boolean z2 = ld6Var2.e;
                        ld6Var2.e = !z2;
                        pkbVar.y.a(z2, true);
                        pkbVar.f.b(i2, pkbVar.H, true);
                        break;
                }
            }
        });
        I.q(gd7Var2);
        I.k();
        I.b(R.drawable.msg_select, wi6.M0(2131754203, null), new kkb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, wi6.M0(2131751317, null), new kkb(this, (byte) 3), true);
        u1Var.addView(I.H, n6f.p(-2, -2, 0.0f, 85));
        bm6Var.setFitsSystemWindows(true);
        bm6Var.setOnApplyWindowInsetsListener(new okb(this));
    }

    public final void a(boolean z, kkb kkbVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new bca(this, (byte) 27));
        this.F.addListener(new nx((Object) this, z, (Object) kkbVar, (byte) 13));
        this.F.setInterpolator(a73.h);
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
        gr9 gr9Var = this.I;
        if (gr9Var != null) {
            gr9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new kkb(this, (byte) 1));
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
        bm6 bm6Var = this.b;
        setContentView(bm6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = xw7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        bm6Var.setSystemUiVisibility(256);
        bm.n3(bm6Var, !p0c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.O1(getContext())) {
            super.show();
            bm.n2(new gr9(this, (byte) 20), 14.0f);
            a(true, null);
        }
    }
}
