// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class a9a extends Dialog {
    public final int E;
    public final int F;
    public final int G;
    public final int[] H;
    public boolean I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ e9a Q;
    public final n8a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final t8a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final u76 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public vy0 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9a(e9a e9aVar, Context context, t8a t8aVar, View view, n8a n8aVar, ewb ewbVar) {
        super(context);
        boolean z;
        vs5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = e9aVar;
        Rect rect = new Rect();
        this.c = rect;
        Rect rect2 = new Rect();
        this.d = rect2;
        Rect rect3 = new Rect();
        this.e = rect3;
        int[] iArr = new int[2];
        this.H = iArr;
        this.I = false;
        this.P = false;
        this.a = n8aVar;
        this.f = t8aVar;
        this.h = view;
        final t7a t7aVar = (t7a) this;
        u76 u76Var = new u76((byte) 21, context, t7aVar);
        this.s = u76Var;
        setContentView(u76Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new ly8((byte) 5, context, t7aVar), b1f.t(ru7.p2, ru7.p2, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, ewbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, b1f.t(-2, -2, 17, 0, 0, 0, 0));
        final byte b2 = 0;
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, jh6.M0(2131745182, null), false, ewbVar).setOnClickListener(new View.OnClickListener() { // from class: v8a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                t7a t7aVar2 = t7aVar;
                switch (b3) {
                    case 0:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b3 = 1;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, jh6.M0(2131745180, null), false, ewbVar).setOnClickListener(new View.OnClickListener() { // from class: v8a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                t7a t7aVar2 = t7aVar;
                switch (b32) {
                    case 0:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b4 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, jh6.M0(2131745179, null), false, ewbVar).setOnClickListener(new View.OnClickListener() { // from class: v8a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                t7a t7aVar2 = t7aVar;
                switch (b32) {
                    case 0:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b5 = 3;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, jh6.M0(2131745181, null), false, ewbVar).setOnClickListener(new View.OnClickListener() { // from class: v8a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                t7a t7aVar2 = t7aVar;
                switch (b32) {
                    case 0:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        t7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, jh6.M0(2131745177, null), false, ewbVar).setOnClickListener(new gx8(t7aVar, context, (byte) 9));
        u76Var.addView(linearLayout, b1f.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            u76Var.setOnApplyWindowInsetsListener(new st(t7aVar));
            attributes.flags |= 1024;
            z = true;
            u76Var.setFitsSystemWindows(true);
            u76Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        n8aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(u76Var);
        imageReceiver.m0(7);
        TLRPC.Document document = n8aVar.d;
        if (document == null) {
            Drawable drawable = n8aVar.F;
            if (drawable instanceof pm) {
                document = ((pm) drawable).e;
            }
        }
        if (document != null) {
            pob d = ur3.d(document.thumbs, jwb.m6, 0.2f, false);
            TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = vs5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && ca7.L2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = vs5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, vs5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((n8aVar.F instanceof pm) && (ca7.C4(document2) || ((pm) n8aVar.F).c())) {
                if (!ca7.C4(document2)) {
                    pm pmVar = (pm) n8aVar.F;
                    SparseArray sparseArray = pm.r;
                    if (pmVar == null || !pmVar.k()) {
                        colorFilter = jwb.n0(ewbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = e9aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        n8aVar.getLocationOnScreen(iArr);
        rect.left = n8aVar.getPaddingLeft() + iArr[0];
        rect.top = n8aVar.getPaddingTop() + iArr[1];
        rect.right = (n8aVar.getWidth() + iArr[0]) - n8aVar.getPaddingRight();
        rect.bottom = (n8aVar.getHeight() + iArr[1]) - n8aVar.getPaddingBottom();
        am.Z1(rect, rect2, this.J, rect3);
        view.getLocationOnScreen(iArr);
        this.E = iArr[0];
        int i = iArr[1];
        this.F = i;
        this.G = view.getHeight() + i;
    }

    public static /* synthetic */ WindowInsets e(View view, WindowInsets windowInsets) {
        view.requestLayout();
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            if (this.N == z) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.N = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new e39(this, (byte) 29));
        this.O.addListener(new z8a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(r63.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(r63.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, x8a x8aVar, final x8a x8aVar2, final boolean z2) {
        n8a n8aVar = this.a;
        if (n8aVar == null) {
            if (x8aVar != null) {
                x8aVar.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            if (this.K == z) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.K = z;
        if (z) {
            n8aVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z ? 1.0f : 0.0f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w8a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                x8a x8aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                a9a a9aVar = a9a.this;
                a9aVar.J = floatValue;
                am.Z1(a9aVar.c, a9aVar.d, floatValue, a9aVar.e);
                a9aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    a9aVar.w.setAlpha(a9aVar.J);
                }
                if (a9aVar.J < 0.025f && !z3) {
                    if (z2) {
                        a9aVar.a.b = false;
                        a9aVar.Q.i0.invalidate();
                    }
                    ru7.e().k(ru7.m1, 4);
                }
                if (a9aVar.J >= 0.5f || z3 || (x8aVar3 = x8aVar2) == null) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                x8aVar3.run();
            }
        });
        this.L.addListener(new y8a(this, z, x8aVar2, zArr, z2, x8aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(r63.h);
        this.L.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Integer num) {
        boolean z;
        t8a t8aVar;
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        byte b2 = 0;
        Rect rect = this.c;
        if (num != null) {
            u7a u7aVar = ((t7a) this).T;
            e9a e9aVar = u7aVar.e;
            if (e9aVar.p1 != null && u7aVar.d != null) {
                rect.set(e9aVar.q1);
                z = true;
                this.y = z;
                int[] iArr = this.H;
                if (z) {
                    n8a n8aVar = this.a;
                    n8aVar.getLocationOnScreen(iArr);
                    rect.left = n8aVar.getPaddingLeft() + iArr[0];
                    rect.top = n8aVar.getPaddingTop() + iArr[1];
                    rect.right = (n8aVar.getWidth() + iArr[0]) - n8aVar.getPaddingRight();
                    rect.bottom = (n8aVar.getHeight() + iArr[1]) - n8aVar.getPaddingBottom();
                } else {
                    this.h.getLocationOnScreen(iArr);
                    rect.offset(iArr[0], iArr[1]);
                }
                if (num != null && (t8aVar = this.f) != null) {
                    t8aVar.run();
                }
                b(false, new x8a(this, num, b2), new x8a(this, num, b), !z);
                a(false);
            }
        }
        z = false;
        this.y = z;
        int[] iArr2 = this.H;
        if (z) {
        }
        if (num != null) {
            t8aVar.run();
        }
        b(false, new x8a(this, num, b2), new x8a(this, num, b), !z);
        a(false);
    }

    public final void d(Integer num) {
        t8a t8aVar;
        t7a t7aVar = (t7a) this;
        if (num != null && (t8aVar = t7aVar.T.e.V1) != null) {
            t8aVar.run();
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.P) {
            return;
        }
        c(null);
        this.P = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (dispatchTouchEvent || motionEvent.getAction() != 0) {
            return dispatchTouchEvent;
        }
        dismiss();
        return false;
    }

    public final void f() {
        Activity activity;
        Context context = getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        int measuredWidth = (int) (decorView.getMeasuredWidth() / 12.0f);
        int measuredHeight = (int) (decorView.getMeasuredHeight() / 12.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.083333336f, 0.083333336f);
        canvas.drawColor(jwb.x0(null, jwb.d6, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.N().getLastFragment().getVisibleDialog() != null) {
                launchActivity.N().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
            }
        }
        View view = this.h;
        if (view != null) {
            view.getLocationOnScreen(this.H);
            canvas.save();
            canvas.translate(r2[0], r2[1]);
            view.draw(canvas);
            canvas.restore();
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / ru7.J2));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        ru7.e().k(ru7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
