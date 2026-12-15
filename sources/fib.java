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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fib extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public uc6 H;
    public kq9 I;
    public final int a;
    public final bib b;
    public final u1 c;
    public final p91 d;
    public final ImageView e;
    public final dib f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final xb7 x;
    public final xb7 y;

    /* JADX WARN: Multi-variable type inference failed */
    public fib(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        s83 s83Var = new s83();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        bib bibVar = new bib((byte) 0, context, this);
        this.b = bibVar;
        bibVar.setOnClickListener(new jra(this, (byte) 16));
        u1 u1Var = new u1((byte) 11, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b = 1;
        u1Var.setOrientation(1);
        bibVar.addView(u1Var, x2f.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        cib cibVar = new cib(this, context);
        cibVar.setWillNotDraw(false);
        u1Var.addView(cibVar, x2f.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        cibVar.addView(frameLayout, x2f.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131744190, null));
        textView.setTextColor(-1);
        zu2.r(textView, 1, 18.0f);
        TextView l = zs8.l(frameLayout, textView, x2f.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(fi6.M0(2131744191, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, x2f.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        p91 p91Var = new p91(this, context);
        this.d = p91Var;
        cibVar.addView(p91Var, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        p91Var.addView(imageView, x2f.e(-1, -1, ov7.D1));
        dib dibVar = new dib(this, context, bm.p);
        this.f = dibVar;
        p91Var.addView(dibVar, x2f.e(-2, -2, 17));
        q06 I = q06.I(bibVar, s83Var, bibVar);
        xb7 xb7Var = new xb7(getContext(), R.raw.position_below, fi6.M0(2131744201, null), R.raw.position_above, fi6.M0(2131744200, null), s83Var);
        this.x = xb7Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        xb7Var.setOnClickListener(new View.OnClickListener(this) { // from class: aib
            public final /* synthetic */ fib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                fib fibVar = this.b;
                switch (b2) {
                    case 0:
                        uc6 uc6Var = fibVar.H;
                        boolean z = uc6Var.f;
                        uc6Var.f = !z;
                        fibVar.x.a(z, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        break;
                    default:
                        uc6 uc6Var2 = fibVar.H;
                        boolean z2 = uc6Var2.e;
                        uc6Var2.e = !z2;
                        fibVar.y.a(z2, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        break;
                }
            }
        });
        I.q(xb7Var);
        xb7 xb7Var2 = new xb7(context, R.raw.media_shrink, fi6.M0(2131748617, null), R.raw.media_enlarge, fi6.M0(2131748616, null), s83Var);
        this.y = xb7Var2;
        xb7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: aib
            public final /* synthetic */ fib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                fib fibVar = this.b;
                switch (b2) {
                    case 0:
                        uc6 uc6Var = fibVar.H;
                        boolean z = uc6Var.f;
                        uc6Var.f = !z;
                        fibVar.x.a(z, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        break;
                    default:
                        uc6 uc6Var2 = fibVar.H;
                        boolean z2 = uc6Var2.e;
                        uc6Var2.e = !z2;
                        fibVar.y.a(z2, true);
                        fibVar.f.b(i2, fibVar.H, true);
                        break;
                }
            }
        });
        I.q(xb7Var2);
        I.k();
        I.b(R.drawable.msg_select, fi6.M0(2131754203, null), new zhb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, fi6.M0(2131751320, null), new zhb(this, (byte) 3), true);
        u1Var.addView(I.H, x2f.p(-2, -2, 0.0f, 85));
        bibVar.setFitsSystemWindows(true);
        bibVar.setOnApplyWindowInsetsListener(new eib(this));
    }

    public final void a(boolean z, zhb zhbVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new aaa(this, (byte) 27));
        this.F.addListener(new nx((Object) this, z, (Object) zhbVar, (byte) 13));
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
        kq9 kq9Var = this.I;
        if (kq9Var != null) {
            kq9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new zhb(this, (byte) 1));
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
        bib bibVar = this.b;
        setContentView(bibVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ov7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        bibVar.setSystemUiVisibility(256);
        bm.m3(bibVar, !vxb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            super.show();
            bm.m2(new kq9(this, (byte) 16), 14.0f);
            a(true, null);
        }
    }
}
