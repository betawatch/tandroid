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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class laa extends Dialog {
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
    public final /* synthetic */ paa Q;
    public final x9a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final daa f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final v86 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public vy0 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public laa(paa paaVar, Context context, daa daaVar, View view, x9a x9aVar, cyb cybVar) {
        super(context);
        boolean z;
        vt5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = paaVar;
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
        this.a = x9aVar;
        this.f = daaVar;
        this.h = view;
        final d9a d9aVar = (d9a) this;
        v86 v86Var = new v86((byte) 21, context, d9aVar);
        this.s = v86Var;
        setContentView(v86Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new sz8((byte) 5, context, d9aVar), l3f.t(uv7.p2, uv7.p2, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, cybVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, l3f.t(-2, -2, 17, 0, 0, 0, 0));
        final byte b2 = 0;
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745166, null), false, cybVar).setOnClickListener(new View.OnClickListener() { // from class: faa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                d9a d9aVar2 = d9aVar;
                switch (b3) {
                    case 0:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b3 = 1;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745164, null), false, cybVar).setOnClickListener(new View.OnClickListener() { // from class: faa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                d9a d9aVar2 = d9aVar;
                switch (b32) {
                    case 0:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b4 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745163, null), false, cybVar).setOnClickListener(new View.OnClickListener() { // from class: faa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                d9a d9aVar2 = d9aVar;
                switch (b32) {
                    case 0:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b5 = 3;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745165, null), false, cybVar).setOnClickListener(new View.OnClickListener() { // from class: faa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                d9a d9aVar2 = d9aVar;
                switch (b32) {
                    case 0:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        d9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745161, null), false, cybVar).setOnClickListener(new ny8(d9aVar, context, (byte) 9));
        v86Var.addView(linearLayout, l3f.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            v86Var.setOnApplyWindowInsetsListener(new tt(d9aVar));
            attributes.flags |= 1024;
            z = true;
            v86Var.setFitsSystemWindows(true);
            v86Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        x9aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(v86Var);
        imageReceiver.m0(7);
        TLRPC.Document document = x9aVar.d;
        if (document == null) {
            Drawable drawable = x9aVar.F;
            if (drawable instanceof qm) {
                document = ((qm) drawable).e;
            }
        }
        if (document != null) {
            nqb d = ls3.d(document.thumbs, gyb.g6, 0.2f, false);
            TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = vt5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && db7.M2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = vt5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, vt5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((x9aVar.F instanceof qm) && (db7.D4(document2) || ((qm) x9aVar.F).c())) {
                if (!db7.D4(document2)) {
                    qm qmVar = (qm) x9aVar.F;
                    SparseArray sparseArray = qm.r;
                    if (qmVar == null || !qmVar.k()) {
                        colorFilter = gyb.l0(cybVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = paaVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        x9aVar.getLocationOnScreen(iArr);
        rect.left = x9aVar.getPaddingLeft() + iArr[0];
        rect.top = x9aVar.getPaddingTop() + iArr[1];
        rect.right = (x9aVar.getWidth() + iArr[0]) - x9aVar.getPaddingRight();
        rect.bottom = (x9aVar.getHeight() + iArr[1]) - x9aVar.getPaddingBottom();
        bm.Z1(rect, rect2, this.J, rect3);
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
        byte b = 0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new gaa(this, b));
        this.O.addListener(new kaa(b, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(f73.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(f73.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, iaa iaaVar, final iaa iaaVar2, final boolean z2) {
        x9a x9aVar = this.a;
        if (x9aVar == null) {
            if (iaaVar != null) {
                iaaVar.run();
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
            x9aVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z ? 1.0f : 0.0f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: haa
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                iaa iaaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                laa laaVar = laa.this;
                laaVar.J = floatValue;
                bm.Z1(laaVar.c, laaVar.d, floatValue, laaVar.e);
                laaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    laaVar.w.setAlpha(laaVar.J);
                }
                if (laaVar.J < 0.025f && !z3) {
                    if (z2) {
                        laaVar.a.b = false;
                        laaVar.Q.i0.invalidate();
                    }
                    uv7.e().k(uv7.m1, 4);
                }
                if (laaVar.J >= 0.5f || z3 || (iaaVar3 = iaaVar2) == null) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                iaaVar3.run();
            }
        });
        this.L.addListener(new jaa(this, z, iaaVar2, zArr, z2, iaaVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(f73.h);
        this.L.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Integer num) {
        boolean z;
        daa daaVar;
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        byte b2 = 0;
        Rect rect = this.c;
        if (num != null) {
            e9a e9aVar = ((d9a) this).T;
            paa paaVar = e9aVar.e;
            if (paaVar.p1 != null && e9aVar.d != null) {
                rect.set(paaVar.q1);
                z = true;
                this.y = z;
                int[] iArr = this.H;
                if (z) {
                    x9a x9aVar = this.a;
                    x9aVar.getLocationOnScreen(iArr);
                    rect.left = x9aVar.getPaddingLeft() + iArr[0];
                    rect.top = x9aVar.getPaddingTop() + iArr[1];
                    rect.right = (x9aVar.getWidth() + iArr[0]) - x9aVar.getPaddingRight();
                    rect.bottom = (x9aVar.getHeight() + iArr[1]) - x9aVar.getPaddingBottom();
                } else {
                    this.h.getLocationOnScreen(iArr);
                    rect.offset(iArr[0], iArr[1]);
                }
                if (num != null && (daaVar = this.f) != null) {
                    daaVar.run();
                }
                b(false, new iaa(this, num, b2), new iaa(this, num, b), !z);
                a(false);
            }
        }
        z = false;
        this.y = z;
        int[] iArr2 = this.H;
        if (z) {
        }
        if (num != null) {
            daaVar.run();
        }
        b(false, new iaa(this, num, b2), new iaa(this, num, b), !z);
        a(false);
    }

    public final void d(Integer num) {
        daa daaVar;
        d9a d9aVar = (d9a) this;
        if (num != null && (daaVar = d9aVar.T.e.V1) != null) {
            daaVar.run();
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
        canvas.drawColor(gyb.v0(null, gyb.X5, false));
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
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / uv7.J2));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        uv7.e().k(uv7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
