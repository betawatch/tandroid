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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mib extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public wc6 H;
    public hp9 I;
    public final int a;
    public final iib b;
    public final u1 c;
    public final p91 d;
    public final ImageView e;
    public final kib f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final bc7 x;
    public final bc7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public mib(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        s83 s83Var = new s83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        iib iibVar = new iib((byte) 0, context, this);
        this.b = iibVar;
        iibVar.setOnClickListener(new mra(this, (byte) 16));
        u1 u1Var = new u1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b = 1;
        u1Var.setOrientation(1);
        iibVar.addView(u1Var, h3f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        jib jibVar = new jib(this, context);
        jibVar.setWillNotDraw(false);
        u1Var.addView(jibVar, h3f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        jibVar.addView(frameLayout, h3f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131744190, null));
        textView.setTextColor(-1);
        zu2.r(textView, 1, 18.0f);
        TextView l = ct8.l(frameLayout, textView, h3f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(hi6.M0(2131744191, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, h3f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        p91 p91Var = new p91(this, context);
        this.d = p91Var;
        jibVar.addView(p91Var, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        p91Var.addView(imageView, h3f.e(-1, -1, rv7.D1));
        kib kibVar = new kib(this, context, bm.p);
        this.f = kibVar;
        p91Var.addView(kibVar, h3f.e(-2, -2, 17));
        s06 I = s06.I(iibVar, s83Var, iibVar);
        bc7 bc7Var = new bc7(getContext(), R.raw.position_below, hi6.M0(2131744201, null), R.raw.position_above, hi6.M0(2131744200, null), s83Var);
        this.x = bc7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        bc7Var.setOnClickListener(new View.OnClickListener(this) { // from class: hib
            public final /* synthetic */ mib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                mib mibVar = this.b;
                switch (b2) {
                    case 0:
                        wc6 wc6Var = mibVar.H;
                        boolean z = wc6Var.f;
                        wc6Var.f = !z;
                        mibVar.x.a(z, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        break;
                    default:
                        wc6 wc6Var2 = mibVar.H;
                        boolean z2 = wc6Var2.e;
                        wc6Var2.e = !z2;
                        mibVar.y.a(z2, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        break;
                }
            }
        });
        I.q(bc7Var);
        bc7 bc7Var2 = new bc7(context, R.raw.media_shrink, hi6.M0(2131748617, null), R.raw.media_enlarge, hi6.M0(2131748616, null), s83Var);
        this.y = bc7Var2;
        bc7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hib
            public final /* synthetic */ mib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                mib mibVar = this.b;
                switch (b2) {
                    case 0:
                        wc6 wc6Var = mibVar.H;
                        boolean z = wc6Var.f;
                        wc6Var.f = !z;
                        mibVar.x.a(z, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        break;
                    default:
                        wc6 wc6Var2 = mibVar.H;
                        boolean z2 = wc6Var2.e;
                        wc6Var2.e = !z2;
                        mibVar.y.a(z2, true);
                        mibVar.f.b(i2, mibVar.H, true);
                        break;
                }
            }
        });
        I.q(bc7Var2);
        I.k();
        I.b(R.drawable.msg_select, hi6.M0(2131754203, null), new gib(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, hi6.M0(2131751320, null), new gib(this, (byte) 3), true);
        u1Var.addView(I.H, h3f.p(-2, -2, 0.0f, 85));
        iibVar.setFitsSystemWindows(true);
        iibVar.setOnApplyWindowInsetsListener(new lib(this));
    }

    public final void a(boolean z, gib gibVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new daa(this, (byte) 27));
        this.F.addListener(new nx((Object) this, z, (Object) gibVar, (byte) 13));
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
        hp9 hp9Var = this.I;
        if (hp9Var != null) {
            hp9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new gib(this, (byte) 1));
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
        iib iibVar = this.b;
        setContentView(iibVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = rv7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        iibVar.setSystemUiVisibility(256);
        bm.m3(iibVar, !cyb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            bm.m2(new hp9(this, (byte) 17), 14.0f);
            a(true, null);
        }
    }
}
