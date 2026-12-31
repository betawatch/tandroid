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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kbb extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public r96 K;
    public pk9 L;
    public final int a;
    public final kna b;
    public final t1 c;
    public final b10 d;
    public final ImageView e;
    public final ibb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final x87 x;
    public final x87 y;

    /* JADX WARN: Multi-variable type inference failed */
    public kbb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        j63 j63Var = new j63();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        kna knaVar = new kna((byte) 6, context, this);
        this.b = knaVar;
        knaVar.setOnClickListener(new nea(this, (byte) 20));
        t1 t1Var = new t1((byte) 14, context, false);
        this.c = t1Var;
        final byte b = 1;
        t1Var.setOrientation(1);
        knaVar.addView(t1Var, g2i.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        hbb hbbVar = new hbb(this, context);
        hbbVar.setWillNotDraw(false);
        t1Var.addView(hbbVar, g2i.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        hbbVar.addView(frameLayout, g2i.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131744047, null));
        textView.setTextColor(-1);
        os2.t(textView, 1, 18.0f);
        TextView m = qp8.m(frameLayout, textView, g2i.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(rf6.M0(2131744048, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, g2i.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        b10 b10Var = new b10(this, context);
        this.d = b10Var;
        hbbVar.addView(b10Var, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        b10Var.addView(imageView, g2i.e(-1, -1, ws7.D1));
        ibb ibbVar = new ibb(this, context, pm.p);
        this.f = ibbVar;
        b10Var.addView(ibbVar, g2i.e(-2, -2, 17));
        wx5 I = wx5.I(knaVar, j63Var, knaVar);
        x87 x87Var = new x87(getContext(), R.raw.position_below, rf6.M0(2131744058, null), R.raw.position_above, rf6.M0(2131744057, null), j63Var);
        this.x = x87Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        x87Var.setOnClickListener(new View.OnClickListener(this) { // from class: gbb
            public final /* synthetic */ kbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                kbb kbbVar = this.b;
                switch (b2) {
                    case 0:
                        r96 r96Var = kbbVar.K;
                        boolean z = r96Var.f;
                        r96Var.f = !z;
                        kbbVar.x.a(z, true);
                        kbbVar.f.b(i2, kbbVar.K, true);
                        break;
                    default:
                        r96 r96Var2 = kbbVar.K;
                        boolean z2 = r96Var2.e;
                        r96Var2.e = !z2;
                        kbbVar.y.a(z2, true);
                        kbbVar.f.b(i2, kbbVar.K, true);
                        break;
                }
            }
        });
        I.q(x87Var);
        x87 x87Var2 = new x87(context, R.raw.media_shrink, rf6.M0(2131748535, null), R.raw.media_enlarge, rf6.M0(2131748534, null), j63Var);
        this.y = x87Var2;
        x87Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gbb
            public final /* synthetic */ kbb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                kbb kbbVar = this.b;
                switch (b2) {
                    case 0:
                        r96 r96Var = kbbVar.K;
                        boolean z = r96Var.f;
                        r96Var.f = !z;
                        kbbVar.x.a(z, true);
                        kbbVar.f.b(i2, kbbVar.K, true);
                        break;
                    default:
                        r96 r96Var2 = kbbVar.K;
                        boolean z2 = r96Var2.e;
                        r96Var2.e = !z2;
                        kbbVar.y.a(z2, true);
                        kbbVar.f.b(i2, kbbVar.K, true);
                        break;
                }
            }
        });
        I.q(x87Var2);
        I.k();
        I.b(R.drawable.msg_select, rf6.M0(2131754171, null), new ebb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, rf6.M0(2131751284, null), new ebb(this, (byte) 3), true);
        t1Var.addView(I.H, g2i.p(-2, -2, 0.0f, 85));
        knaVar.setFitsSystemWindows(true);
        knaVar.setOnApplyWindowInsetsListener(new jbb(this));
    }

    public final void a(boolean z, ebb ebbVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new fbb(this, (byte) 0));
        this.I.addListener(new ux((Object) this, z, (Object) ebbVar, (byte) 13));
        this.I.setInterpolator(t43.h);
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
        pk9 pk9Var = this.L;
        if (pk9Var != null) {
            pk9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new ebb(this, (byte) 1));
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
        kna knaVar = this.b;
        setContentView(knaVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ws7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        knaVar.setSystemUiVisibility(256);
        pm.o3(knaVar, !ave.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
            pm.n2(new pk9(this, (byte) 19), 14.0f);
            a(true, null);
        }
    }
}
