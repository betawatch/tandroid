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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class tja extends Dialog {
    public final int H;
    public final int I;
    public final int J;
    public final int[] K;
    public boolean L;
    public float M;
    public boolean N;
    public ValueAnimator O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ xja T;
    public final hja a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final nja f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final if6 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public i01 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tja(xja xjaVar, Context context, nja njaVar, View view, hja hjaVar, h8c h8cVar) {
        super(context);
        boolean z;
        xz5 b;
        String str;
        ColorFilter colorFilter;
        this.T = xjaVar;
        Rect rect = new Rect();
        this.c = rect;
        Rect rect2 = new Rect();
        this.d = rect2;
        Rect rect3 = new Rect();
        this.e = rect3;
        int[] iArr = new int[2];
        this.K = iArr;
        this.L = false;
        this.S = false;
        this.a = hjaVar;
        this.f = njaVar;
        this.h = view;
        final nia niaVar = (nia) this;
        if6 if6Var = new if6((byte) 21, context, niaVar);
        this.s = if6Var;
        setContentView(if6Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new x79((byte) 5, context, niaVar), mgf.t(j38.p2, j38.p2, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, h8cVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, mgf.t(-2, -2, 17, 0, 0, 0, 0));
        final byte b2 = 0;
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xo6.M0(2131745085, null), false, h8cVar).setOnClickListener(new View.OnClickListener() { // from class: pja
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                nia niaVar2 = niaVar;
                switch (b3) {
                    case 0:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b3 = 1;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xo6.M0(2131745083, null), false, h8cVar).setOnClickListener(new View.OnClickListener() { // from class: pja
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                nia niaVar2 = niaVar;
                switch (b32) {
                    case 0:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b4 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xo6.M0(2131745082, null), false, h8cVar).setOnClickListener(new View.OnClickListener() { // from class: pja
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                nia niaVar2 = niaVar;
                switch (b32) {
                    case 0:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b5 = 3;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xo6.M0(2131745084, null), false, h8cVar).setOnClickListener(new View.OnClickListener() { // from class: pja
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                nia niaVar2 = niaVar;
                switch (b32) {
                    case 0:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        niaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xo6.M0(2131745080, null), false, h8cVar).setOnClickListener(new s69(niaVar, context, (byte) 9));
        if6Var.addView(linearLayout, mgf.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            if6Var.setOnApplyWindowInsetsListener(new vu(niaVar));
            attributes.flags |= 1024;
            z = true;
            if6Var.setFitsSystemWindows(true);
            if6Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        hjaVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.o0(if6Var);
        imageReceiver.l0(7);
        TLRPC.Document document = hjaVar.d;
        if (document == null) {
            Drawable drawable = hjaVar.H;
            if (drawable instanceof rn) {
                document = ((rn) drawable).e;
            }
        }
        if (document != null) {
            q0c d = hw3.d(document.thumbs, l8c.g6, 0.2f, false);
            TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = xz5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && fi7.U2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = xz5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.X(b, str, xz5.c(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((hjaVar.H instanceof rn) && (fi7.N4(document2) || ((rn) hjaVar.H).c())) {
                if (!fi7.N4(document2)) {
                    rn rnVar = (rn) hjaVar.H;
                    SparseArray sparseArray = rn.r;
                    if (rnVar == null || !rnVar.k()) {
                        colorFilter = l8c.m0(h8cVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = xjaVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        hjaVar.getLocationOnScreen(iArr);
        rect.left = hjaVar.getPaddingLeft() + iArr[0];
        rect.top = hjaVar.getPaddingTop() + iArr[1];
        rect.right = (hjaVar.getWidth() + iArr[0]) - hjaVar.getPaddingRight();
        rect.bottom = (hjaVar.getHeight() + iArr[1]) - hjaVar.getPaddingBottom();
        cn.a2(rect, rect2, this.M, rect3);
        view.getLocationOnScreen(iArr);
        this.H = iArr[0];
        int i = iArr[1];
        this.I = i;
        this.J = view.getHeight() + i;
    }

    public static /* synthetic */ WindowInsets e(View view, WindowInsets windowInsets) {
        view.requestLayout();
        return Build.VERSION.SDK_INT >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            if (this.Q == z) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.Q = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, z ? 1.0f : 0.0f);
        this.R = ofFloat;
        ofFloat.addUpdateListener(new mia(this, (byte) 2));
        this.R.addListener(new yp4((byte) 29, this, z));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(m93.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(m93.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, rja rjaVar, final rja rjaVar2, final boolean z2) {
        hja hjaVar = this.a;
        if (hjaVar == null) {
            if (rjaVar != null) {
                rjaVar.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            if (this.N == z) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.N = z;
        if (z) {
            hjaVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qja
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                rja rjaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                tja tjaVar = tja.this;
                tjaVar.M = floatValue;
                cn.a2(tjaVar.c, tjaVar.d, floatValue, tjaVar.e);
                tjaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    tjaVar.w.setAlpha(tjaVar.M);
                }
                if (tjaVar.M < 0.025f && !z3) {
                    if (z2) {
                        tjaVar.a.b = false;
                        tjaVar.T.l0.invalidate();
                    }
                    j38.e().k(j38.m1, 4);
                }
                if (tjaVar.M >= 0.5f || z3 || (rjaVar3 = rjaVar2) == null) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                rjaVar3.run();
            }
        });
        this.O.addListener(new sja(this, z, rjaVar2, zArr, z2, rjaVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(m93.h);
        this.O.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Integer num) {
        boolean z;
        nja njaVar;
        if (this.L) {
            return;
        }
        byte b = 1;
        this.L = true;
        byte b2 = 0;
        Rect rect = this.c;
        if (num != null) {
            oia oiaVar = ((nia) this).W;
            xja xjaVar = oiaVar.e;
            if (xjaVar.s1 != null && oiaVar.d != null) {
                rect.set(xjaVar.t1);
                z = true;
                this.y = z;
                int[] iArr = this.K;
                if (z) {
                    hja hjaVar = this.a;
                    hjaVar.getLocationOnScreen(iArr);
                    rect.left = hjaVar.getPaddingLeft() + iArr[0];
                    rect.top = hjaVar.getPaddingTop() + iArr[1];
                    rect.right = (hjaVar.getWidth() + iArr[0]) - hjaVar.getPaddingRight();
                    rect.bottom = (hjaVar.getHeight() + iArr[1]) - hjaVar.getPaddingBottom();
                } else {
                    this.h.getLocationOnScreen(iArr);
                    rect.offset(iArr[0], iArr[1]);
                }
                if (num != null && (njaVar = this.f) != null) {
                    njaVar.run();
                }
                b(false, new rja(this, num, b2), new rja(this, num, b), !z);
                a(false);
            }
        }
        z = false;
        this.y = z;
        int[] iArr2 = this.K;
        if (z) {
        }
        if (num != null) {
            njaVar.run();
        }
        b(false, new rja(this, num, b2), new rja(this, num, b), !z);
        a(false);
    }

    public final void d(Integer num) {
        nja njaVar;
        nia niaVar = (nia) this;
        if (num != null && (njaVar = niaVar.W.e.Y1) != null) {
            njaVar.run();
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.S) {
            return;
        }
        c(null);
        this.S = true;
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
        canvas.drawColor(l8c.v0(null, l8c.X5, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.O().getLastFragment().getVisibleDialog() != null) {
                launchActivity.O().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
            }
        }
        View view = this.h;
        if (view != null) {
            view.getLocationOnScreen(this.K);
            canvas.save();
            canvas.translate(r2[0], r2[1]);
            view.draw(canvas);
            canvas.restore();
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / j38.J2));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        j38.e().k(j38.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
