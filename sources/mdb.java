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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mdb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public k96 H;
    public lm9 I;
    public final int a;
    public final idb b;
    public final u1 c;
    public final o81 d;
    public final ImageView e;
    public final kdb f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final a97 x;
    public final a97 y;

    /* JADX WARN: Multi-variable type inference failed */
    public mdb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        d73 d73Var = new d73();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        idb idbVar = new idb((byte) 0, context, this);
        this.b = idbVar;
        byte b = 11;
        idbVar.setOnClickListener(new nxa(this, b));
        u1 u1Var = new u1(b, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b2 = 1;
        u1Var.setOrientation(1);
        idbVar.addView(u1Var, vxe.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        jdb jdbVar = new jdb(this, context);
        jdbVar.setWillNotDraw(false);
        u1Var.addView(jdbVar, vxe.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        jdbVar.addView(frameLayout, vxe.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131744274, null));
        textView.setTextColor(-1);
        et2.s(textView, 1, 18.0f);
        TextView l = zo8.l(frameLayout, textView, vxe.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(ue6.M0(2131744275, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, vxe.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        o81 o81Var = new o81(this, context);
        this.d = o81Var;
        jdbVar.addView(o81Var, vxe.d(-1, -1.0f, or7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        o81Var.addView(imageView, vxe.e(-1, -1, or7.D1));
        kdb kdbVar = new kdb(this, context, gl.p);
        this.f = kdbVar;
        o81Var.addView(kdbVar, vxe.e(-2, -2, 17));
        hx5 I = hx5.I(idbVar, d73Var, idbVar);
        a97 a97Var = new a97(getContext(), R.raw.position_below, ue6.M0(2131744285, null), R.raw.position_above, ue6.M0(2131744284, null), d73Var);
        this.x = a97Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        a97Var.setOnClickListener(new View.OnClickListener(this) { // from class: hdb
            public final /* synthetic */ mdb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = objArr;
                int i2 = i;
                mdb mdbVar = this.b;
                switch (b3) {
                    case 0:
                        k96 k96Var = mdbVar.H;
                        boolean z = k96Var.f;
                        k96Var.f = !z;
                        mdbVar.x.a(z, true);
                        mdbVar.f.b(i2, mdbVar.H, true);
                        break;
                    default:
                        k96 k96Var2 = mdbVar.H;
                        boolean z2 = k96Var2.e;
                        k96Var2.e = !z2;
                        mdbVar.y.a(z2, true);
                        mdbVar.f.b(i2, mdbVar.H, true);
                        break;
                }
            }
        });
        I.q(a97Var);
        a97 a97Var2 = new a97(context, R.raw.media_shrink, ue6.M0(2131748642, null), R.raw.media_enlarge, ue6.M0(2131748641, null), d73Var);
        this.y = a97Var2;
        a97Var2.setOnClickListener(new View.OnClickListener(this) { // from class: hdb
            public final /* synthetic */ mdb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                int i2 = i;
                mdb mdbVar = this.b;
                switch (b3) {
                    case 0:
                        k96 k96Var = mdbVar.H;
                        boolean z = k96Var.f;
                        k96Var.f = !z;
                        mdbVar.x.a(z, true);
                        mdbVar.f.b(i2, mdbVar.H, true);
                        break;
                    default:
                        k96 k96Var2 = mdbVar.H;
                        boolean z2 = k96Var2.e;
                        k96Var2.e = !z2;
                        mdbVar.y.a(z2, true);
                        mdbVar.f.b(i2, mdbVar.H, true);
                        break;
                }
            }
        });
        I.q(a97Var2);
        I.k();
        I.b(R.drawable.msg_select, ue6.M0(2131754203, null), new gdb(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, ue6.M0(2131751318, null), new gdb(this, (byte) 3), true);
        u1Var.addView(I.F, vxe.p(-2, -2, 0.0f, 85));
        idbVar.setFitsSystemWindows(true);
        idbVar.setOnApplyWindowInsetsListener(new ldb(this));
    }

    public final void a(boolean z, gdb gdbVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new nia(this, (byte) 20));
        this.F.addListener(new pw((Object) this, z, (Object) gdbVar, (byte) 13));
        this.F.setInterpolator(q53.h);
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
        lm9 lm9Var = this.I;
        if (lm9Var != null) {
            lm9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new gdb(this, (byte) 1));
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
        idb idbVar = this.b;
        setContentView(idbVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = or7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        idbVar.setSystemUiVisibility(256);
        gl.k3(idbVar, !etb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            super.show();
            gl.k2(new lm9(this, (byte) 15), 14.0f);
            a(true, null);
        }
    }
}
