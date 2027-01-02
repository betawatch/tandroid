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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b6b extends Dialog {
    public float H;
    public ValueAnimator I;
    public boolean J;
    public o76 K;
    public tg9 L;
    public final int a;
    public final nia b;
    public final t1 c;
    public final a10 d;
    public final ImageView e;
    public final z5b f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final j67 x;
    public final j67 y;

    /* JADX WARN: Multi-variable type inference failed */
    public b6b(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        e53 e53Var = new e53();
        this.h = new Rect();
        this.J = false;
        this.a = i;
        nia niaVar = new nia((byte) 6, context, this);
        this.b = niaVar;
        niaVar.setOnClickListener(new baa(this, (byte) 20));
        t1 t1Var = new t1((byte) 15, context, false);
        this.c = t1Var;
        final byte b = 1;
        t1Var.setOrientation(1);
        niaVar.addView(t1Var, f2i.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        y5b y5bVar = new y5b(this, context);
        y5bVar.setWillNotDraw(false);
        t1Var.addView(y5bVar, f2i.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        y5bVar.addView(frameLayout, f2i.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131744012, null));
        textView.setTextColor(-1);
        sr2.s(textView, 1, 18.0f);
        TextView m = qm8.m(frameLayout, textView, f2i.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        m.setText(md6.M0(2131744013, null));
        m.setTextColor(-8421505);
        m.setTextSize(1, 14.0f);
        frameLayout.addView(m, f2i.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        a10 a10Var = new a10(this, context);
        this.d = a10Var;
        y5bVar.addView(a10Var, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        a10Var.addView(imageView, f2i.e(-1, -1, jq7.D1));
        z5b z5bVar = new z5b(this, context, pm.p);
        this.f = z5bVar;
        a10Var.addView(z5bVar, f2i.e(-2, -2, 17));
        uv5 I = uv5.I(niaVar, e53Var, niaVar);
        j67 j67Var = new j67(getContext(), R.raw.position_below, md6.M0(2131744023, null), R.raw.position_above, md6.M0(2131744022, null), e53Var);
        this.x = j67Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        j67Var.setOnClickListener(new View.OnClickListener(this) { // from class: x5b
            public final /* synthetic */ b6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                int i2 = i;
                b6b b6bVar = this.b;
                switch (b2) {
                    case 0:
                        o76 o76Var = b6bVar.K;
                        boolean z = o76Var.f;
                        o76Var.f = !z;
                        b6bVar.x.a(z, true);
                        b6bVar.f.b(i2, b6bVar.K, true);
                        break;
                    default:
                        o76 o76Var2 = b6bVar.K;
                        boolean z2 = o76Var2.e;
                        o76Var2.e = !z2;
                        b6bVar.y.a(z2, true);
                        b6bVar.f.b(i2, b6bVar.K, true);
                        break;
                }
            }
        });
        I.q(j67Var);
        j67 j67Var2 = new j67(context, R.raw.media_shrink, md6.M0(2131748535, null), R.raw.media_enlarge, md6.M0(2131748534, null), e53Var);
        this.y = j67Var2;
        j67Var2.setOnClickListener(new View.OnClickListener(this) { // from class: x5b
            public final /* synthetic */ b6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                int i2 = i;
                b6b b6bVar = this.b;
                switch (b2) {
                    case 0:
                        o76 o76Var = b6bVar.K;
                        boolean z = o76Var.f;
                        o76Var.f = !z;
                        b6bVar.x.a(z, true);
                        b6bVar.f.b(i2, b6bVar.K, true);
                        break;
                    default:
                        o76 o76Var2 = b6bVar.K;
                        boolean z2 = o76Var2.e;
                        o76Var2.e = !z2;
                        b6bVar.y.a(z2, true);
                        b6bVar.f.b(i2, b6bVar.K, true);
                        break;
                }
            }
        });
        I.q(j67Var2);
        I.k();
        I.b(R.drawable.msg_select, md6.M0(2131754171, null), new v5b(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, md6.M0(2131751284, null), new v5b(this, (byte) 3), true);
        t1Var.addView(I.H, f2i.p(-2, -2, 0.0f, 85));
        niaVar.setFitsSystemWindows(true);
        niaVar.setOnApplyWindowInsetsListener(new a6b(this));
    }

    public final void a(boolean z, v5b v5bVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new w5b(this, (byte) 0));
        this.I.addListener(new ux((Object) this, z, (Object) v5bVar, (byte) 13));
        this.I.setInterpolator(q33.h);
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
        tg9 tg9Var = this.L;
        if (tg9Var != null) {
            tg9Var.a(this.K);
            this.L = null;
        }
        this.J = true;
        a(false, new v5b(this, (byte) 1));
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
        nia niaVar = this.b;
        setContentView(niaVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = jq7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        niaVar.setSystemUiVisibility(256);
        pm.o3(niaVar, !eve.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
            pm.n2(new tg9(this, (byte) 19), 14.0f);
            a(true, null);
        }
    }
}
