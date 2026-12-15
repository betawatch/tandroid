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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rib extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public zc6 H;
    public kp9 I;
    public final int a;
    public final nib b;
    public final u1 c;
    public final p91 d;
    public final ImageView e;
    public final pib f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final ec7 x;
    public final ec7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public rib(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        s83 s83Var = new s83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        nib nibVar = new nib((byte) 0, context, this);
        this.b = nibVar;
        nibVar.setOnClickListener(new pra(this, (byte) 16));
        u1 u1Var = new u1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b = 1;
        u1Var.setOrientation(1);
        nibVar.addView(u1Var, l3f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        oib oibVar = new oib(this, context);
        oibVar.setWillNotDraw(false);
        u1Var.addView(oibVar, l3f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        oibVar.addView(frameLayout, l3f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131744190, null));
        textView.setTextColor(-1);
        zu2.r(textView, 1, 18.0f);
        TextView l = ft8.l(frameLayout, textView, l3f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(ki6.M0(2131744191, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, l3f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        p91 p91Var = new p91(this, context);
        this.d = p91Var;
        oibVar.addView(p91Var, l3f.d(-1, -1.0f, uv7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        p91Var.addView(imageView, l3f.e(-1, -1, uv7.D1));
        pib pibVar = new pib(this, context, bm.p);
        this.f = pibVar;
        p91Var.addView(pibVar, l3f.e(-2, -2, 17));
        v06 I = v06.I(nibVar, s83Var, nibVar);
        ec7 ec7Var = new ec7(getContext(), R.raw.position_below, ki6.M0(2131744201, null), R.raw.position_above, ki6.M0(2131744200, null), s83Var);
        this.x = ec7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        ec7Var.setOnClickListener(new View.OnClickListener(this) { // from class: mib
            public final /* synthetic */ rib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                rib ribVar = this.b;
                switch (b2) {
                    case 0:
                        zc6 zc6Var = ribVar.H;
                        boolean z = zc6Var.f;
                        zc6Var.f = !z;
                        ribVar.x.a(z, true);
                        ribVar.f.b(i2, ribVar.H, true);
                        break;
                    default:
                        zc6 zc6Var2 = ribVar.H;
                        boolean z2 = zc6Var2.e;
                        zc6Var2.e = !z2;
                        ribVar.y.a(z2, true);
                        ribVar.f.b(i2, ribVar.H, true);
                        break;
                }
            }
        });
        I.q(ec7Var);
        ec7 ec7Var2 = new ec7(context, R.raw.media_shrink, ki6.M0(2131748617, null), R.raw.media_enlarge, ki6.M0(2131748616, null), s83Var);
        this.y = ec7Var2;
        ec7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mib
            public final /* synthetic */ rib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                rib ribVar = this.b;
                switch (b2) {
                    case 0:
                        zc6 zc6Var = ribVar.H;
                        boolean z = zc6Var.f;
                        zc6Var.f = !z;
                        ribVar.x.a(z, true);
                        ribVar.f.b(i2, ribVar.H, true);
                        break;
                    default:
                        zc6 zc6Var2 = ribVar.H;
                        boolean z2 = zc6Var2.e;
                        zc6Var2.e = !z2;
                        ribVar.y.a(z2, true);
                        ribVar.f.b(i2, ribVar.H, true);
                        break;
                }
            }
        });
        I.q(ec7Var2);
        I.k();
        I.b(R.drawable.msg_select, ki6.M0(2131754203, null), new lib(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, ki6.M0(2131751320, null), new lib(this, (byte) 3), true);
        u1Var.addView(I.H, l3f.p(-2, -2, 0.0f, 85));
        nibVar.setFitsSystemWindows(true);
        nibVar.setOnApplyWindowInsetsListener(new qib(this));
    }

    public final void a(boolean z, lib libVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new gaa(this, (byte) 27));
        this.F.addListener(new nx((Object) this, z, (Object) libVar, (byte) 13));
        this.F.setInterpolator(f73.h);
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
        kp9 kp9Var = this.I;
        if (kp9Var != null) {
            kp9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new lib(this, (byte) 1));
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
        nib nibVar = this.b;
        setContentView(nibVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = uv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        nibVar.setSystemUiVisibility(256);
        bm.m3(nibVar, !gyb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            bm.m2(new kp9(this, (byte) 17), 14.0f);
            a(true, null);
        }
    }
}
