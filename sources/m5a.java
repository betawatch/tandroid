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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class m5a extends Dialog {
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
    public final /* synthetic */ q5a T;
    public final z4a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final g5a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final ju5 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public sy0 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5a(q5a q5aVar, Context context, g5a g5aVar, View view, z4a z4aVar, wue wueVar) {
        super(context);
        boolean z;
        tq5 c;
        String str;
        ColorFilter colorFilter;
        this.T = q5aVar;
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
        this.a = z4aVar;
        this.f = g5aVar;
        this.h = view;
        final f4a f4aVar = (f4a) this;
        ju5 ju5Var = new ju5((byte) 25, context, f4aVar);
        this.s = ju5Var;
        setContentView(ju5Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new ti8((byte) 8, context, f4aVar), g2i.t(ws7.p2, ws7.p2, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, wueVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, g2i.t(-2, -2, 17, 0, 0, 0, 0));
        final byte b = 0;
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, rf6.M0(2131745055, null), false, wueVar).setOnClickListener(new View.OnClickListener() { // from class: i5a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b2 = b;
                f4a f4aVar2 = f4aVar;
                switch (b2) {
                    case 0:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b2 = 1;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, rf6.M0(2131745053, null), false, wueVar).setOnClickListener(new View.OnClickListener() { // from class: i5a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b2;
                f4a f4aVar2 = f4aVar;
                switch (b22) {
                    case 0:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, rf6.M0(2131745052, null), false, wueVar).setOnClickListener(new View.OnClickListener() { // from class: i5a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b3;
                f4a f4aVar2 = f4aVar;
                switch (b22) {
                    case 0:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b4 = 3;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, rf6.M0(2131745054, null), false, wueVar).setOnClickListener(new View.OnClickListener() { // from class: i5a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b22 = b4;
                f4a f4aVar2 = f4aVar;
                switch (b22) {
                    case 0:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        f4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, rf6.M0(2131745050, null), false, wueVar).setOnClickListener(new su8(f4aVar, context, (byte) 8));
        ju5Var.addView(linearLayout, g2i.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            ju5Var.setOnApplyWindowInsetsListener(new gu(f4aVar));
            attributes.flags |= 1024;
            z = true;
            ju5Var.setFitsSystemWindows(true);
            ju5Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        z4aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.n0(ju5Var);
        imageReceiver.k0(7);
        TLRPC.Document document = z4aVar.d;
        if (document == null) {
            Drawable drawable = z4aVar.H;
            if (drawable instanceof en) {
                document = ((en) drawable).e;
            }
        }
        if (document != null) {
            ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
            TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                c = tq5.c(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && z77.W2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                c = tq5.c(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.W(c, str, tq5.d(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((z4aVar.H instanceof en) && (z77.P4(document2) || ((en) z4aVar.H).c())) {
                if (!z77.P4(document2)) {
                    en enVar = (en) z4aVar.H;
                    SparseArray sparseArray = en.r;
                    if (enVar == null || !enVar.k()) {
                        colorFilter = ave.m0(wueVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = q5aVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        z4aVar.getLocationOnScreen(iArr);
        rect.left = z4aVar.getPaddingLeft() + iArr[0];
        rect.top = z4aVar.getPaddingTop() + iArr[1];
        rect.right = (z4aVar.getWidth() + iArr[0]) - z4aVar.getPaddingRight();
        rect.bottom = (z4aVar.getHeight() + iArr[1]) - z4aVar.getPaddingBottom();
        pm.a2(rect, rect2, this.M, rect3);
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
        ofFloat.addUpdateListener(new f2a(this, (byte) 3));
        this.R.addListener(new ij4(this, z, (byte) 28));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(t43.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(t43.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, k5a k5aVar, final k5a k5aVar2, final boolean z2) {
        z4a z4aVar = this.a;
        if (z4aVar == null) {
            if (k5aVar != null) {
                k5aVar.run();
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
            z4aVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j5a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                k5a k5aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                m5a m5aVar = m5a.this;
                m5aVar.M = floatValue;
                pm.a2(m5aVar.c, m5aVar.d, floatValue, m5aVar.e);
                m5aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    m5aVar.w.setAlpha(m5aVar.M);
                }
                if (m5aVar.M < 0.025f && !z3) {
                    if (z2) {
                        m5aVar.a.b = false;
                        m5aVar.T.l0.invalidate();
                    }
                    ws7.e().k(ws7.m1, 4);
                }
                if (m5aVar.M >= 0.5f || z3 || (k5aVar3 = k5aVar2) == null) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                k5aVar3.run();
            }
        });
        this.O.addListener(new l5a(this, z, k5aVar2, zArr, z2, k5aVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(t43.h);
        this.O.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Integer num) {
        boolean z;
        g5a g5aVar;
        if (this.L) {
            return;
        }
        byte b = 1;
        this.L = true;
        byte b2 = 0;
        Rect rect = this.c;
        if (num != null) {
            g4a g4aVar = ((f4a) this).W;
            q5a q5aVar = g4aVar.e;
            if (q5aVar.s1 != null && g4aVar.d != null) {
                rect.set(q5aVar.t1);
                z = true;
                this.y = z;
                int[] iArr = this.K;
                if (z) {
                    z4a z4aVar = this.a;
                    z4aVar.getLocationOnScreen(iArr);
                    rect.left = z4aVar.getPaddingLeft() + iArr[0];
                    rect.top = z4aVar.getPaddingTop() + iArr[1];
                    rect.right = (z4aVar.getWidth() + iArr[0]) - z4aVar.getPaddingRight();
                    rect.bottom = (z4aVar.getHeight() + iArr[1]) - z4aVar.getPaddingBottom();
                } else {
                    this.h.getLocationOnScreen(iArr);
                    rect.offset(iArr[0], iArr[1]);
                }
                if (num != null && (g5aVar = this.f) != null) {
                    g5aVar.run();
                }
                b(false, new k5a(this, num, b2), new k5a(this, num, b), !z);
                a(false);
            }
        }
        z = false;
        this.y = z;
        int[] iArr2 = this.K;
        if (z) {
        }
        if (num != null) {
            g5aVar.run();
        }
        b(false, new k5a(this, num, b2), new k5a(this, num, b), !z);
        a(false);
    }

    public final void d(Integer num) {
        g5a g5aVar;
        f4a f4aVar = (f4a) this;
        if (num != null && (g5aVar = f4aVar.W.e.Y1) != null) {
            g5aVar.run();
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
        canvas.drawColor(ave.v0(null, ave.X5, false));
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
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / ws7.J2));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        ws7.e().k(ws7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
