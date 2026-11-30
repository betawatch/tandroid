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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class abb extends Dialog {
    public float E;
    public ValueAnimator F;
    public boolean G;
    public j76 H;
    public ak9 I;
    public final int a;
    public final wab b;
    public final u1 c;
    public final c81 d;
    public final ImageView e;
    public final yab f;
    public final Rect h;
    public Bitmap n;
    public BitmapShader r;
    public Paint s;
    public Matrix w;
    public final y67 x;
    public final y67 y;

    /* JADX WARN: Multi-variable type inference failed */
    public abb(Context context, final int i) {
        super(context, R.style.TransparentDialog);
        g63 g63Var = new g63();
        this.h = new Rect();
        this.G = false;
        this.a = i;
        wab wabVar = new wab((byte) 0, context, this);
        this.b = wabVar;
        byte b = 11;
        wabVar.setOnClickListener(new ava(this, b));
        u1 u1Var = new u1(b, context, 0 == true ? 1 : 0);
        this.c = u1Var;
        final byte b2 = 1;
        u1Var.setOrientation(1);
        wabVar.addView(u1Var, que.d(-2, -2.0f, 17, 8.0f, 8.0f, 8.0f, 8.0f));
        xab xabVar = new xab(this, context);
        xabVar.setWillNotDraw(false);
        u1Var.addView(xabVar, que.q(-1, -2, 1.0f, 49, 0, 0, 0, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-14737633);
        xabVar.addView(frameLayout, que.e(-1, 56, 55));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131744279, null));
        textView.setTextColor(-1);
        ks2.t(textView, 1, 18.0f);
        TextView l = km8.l(frameLayout, textView, que.d(-1, -2.0f, 55, 18.0f, 8.33f, 18.0f, 0.0f), context);
        l.setText(sc6.M0(2131744280, null));
        l.setTextColor(-8421505);
        l.setTextSize(1, 14.0f);
        frameLayout.addView(l, que.d(-1, -2.0f, 55, 18.0f, 31.0f, 18.0f, 0.0f));
        c81 c81Var = new c81(this, context);
        this.d = c81Var;
        xabVar.addView(c81Var, que.d(-1, -1.0f, ep7.D1, 0.0f, 56.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c81Var.addView(imageView, que.e(-1, -1, ep7.D1));
        yab yabVar = new yab(this, context, gl.p);
        this.f = yabVar;
        c81Var.addView(yabVar, que.e(-2, -2, 17));
        gv5 I = gv5.I(wabVar, g63Var, wabVar);
        y67 y67Var = new y67(getContext(), R.raw.position_below, sc6.M0(2131744290, null), R.raw.position_above, sc6.M0(2131744289, null), g63Var);
        this.x = y67Var;
        final Object[] objArr = 0 == true ? 1 : 0;
        y67Var.setOnClickListener(new View.OnClickListener(this) { // from class: vab
            public final /* synthetic */ abb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = objArr;
                int i2 = i;
                abb abbVar = this.b;
                switch (b3) {
                    case 0:
                        j76 j76Var = abbVar.H;
                        boolean z = j76Var.f;
                        j76Var.f = !z;
                        abbVar.x.a(z, true);
                        abbVar.f.b(i2, abbVar.H, true);
                        break;
                    default:
                        j76 j76Var2 = abbVar.H;
                        boolean z2 = j76Var2.e;
                        j76Var2.e = !z2;
                        abbVar.y.a(z2, true);
                        abbVar.f.b(i2, abbVar.H, true);
                        break;
                }
            }
        });
        I.q(y67Var);
        y67 y67Var2 = new y67(context, R.raw.media_shrink, sc6.M0(2131748645, null), R.raw.media_enlarge, sc6.M0(2131748644, null), g63Var);
        this.y = y67Var2;
        y67Var2.setOnClickListener(new View.OnClickListener(this) { // from class: vab
            public final /* synthetic */ abb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                int i2 = i;
                abb abbVar = this.b;
                switch (b3) {
                    case 0:
                        j76 j76Var = abbVar.H;
                        boolean z = j76Var.f;
                        j76Var.f = !z;
                        abbVar.x.a(z, true);
                        abbVar.f.b(i2, abbVar.H, true);
                        break;
                    default:
                        j76 j76Var2 = abbVar.H;
                        boolean z2 = j76Var2.e;
                        j76Var2.e = !z2;
                        abbVar.y.a(z2, true);
                        abbVar.f.b(i2, abbVar.H, true);
                        break;
                }
            }
        });
        I.q(y67Var2);
        I.k();
        I.b(R.drawable.msg_select, sc6.M0(2131754203, null), new uab(this, (byte) 2), false);
        I.b(R.drawable.msg_delete, sc6.M0(2131751318, null), new uab(this, (byte) 3), true);
        u1Var.addView(I.F, que.p(-2, -2, 0.0f, 85));
        wabVar.setFitsSystemWindows(true);
        wabVar.setOnApplyWindowInsetsListener(new zab(this));
    }

    public final void a(boolean z, uab uabVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, z ? 1.0f : 0.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new hoa(this, (byte) 16));
        this.F.addListener(new qw((Object) this, z, (Object) uabVar, (byte) 13));
        this.F.setInterpolator(t43.h);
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
        ak9 ak9Var = this.I;
        if (ak9Var != null) {
            ak9Var.a(this.H);
            this.I = null;
        }
        this.G = true;
        a(false, new uab(this, (byte) 1));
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
        wab wabVar = this.b;
        setContentView(wabVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ep7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 16;
        attributes.flags = i | (-1945959040);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        wabVar.setSystemUiVisibility(256);
        gl.k3(wabVar, !pqb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            super.show();
            gl.k2(new ak9(this, (byte) 15), 14.0f);
            a(true, null);
        }
    }
}
