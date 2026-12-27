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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class lia extends Dialog {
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
    public final /* synthetic */ pia T;
    public final zha a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final fia f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final ye6 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public d01 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lia(pia piaVar, Context context, fia fiaVar, View view, zha zhaVar, bqd bqdVar) {
        super(context);
        boolean z;
        mz5 b;
        String str;
        ColorFilter colorFilter;
        this.T = piaVar;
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
        this.a = zhaVar;
        this.f = fiaVar;
        this.h = view;
        final fha fhaVar = (fha) this;
        ye6 ye6Var = new ye6((byte) 21, context, fhaVar);
        this.s = ye6Var;
        setContentView(ye6Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new v69((byte) 5, context, fhaVar), hyg.t(q28.p2, q28.p2, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, bqdVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, hyg.t(-2, -2, 17, 0, 0, 0, 0));
        final byte b2 = 0;
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, oo6.M0(2131745088, null), false, bqdVar).setOnClickListener(new View.OnClickListener() { // from class: hia
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                fha fhaVar2 = fhaVar;
                switch (b3) {
                    case 0:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b3 = 1;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, oo6.M0(2131745086, null), false, bqdVar).setOnClickListener(new View.OnClickListener() { // from class: hia
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                fha fhaVar2 = fhaVar;
                switch (b32) {
                    case 0:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b4 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, oo6.M0(2131745085, null), false, bqdVar).setOnClickListener(new View.OnClickListener() { // from class: hia
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                fha fhaVar2 = fhaVar;
                switch (b32) {
                    case 0:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b5 = 3;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, oo6.M0(2131745087, null), false, bqdVar).setOnClickListener(new View.OnClickListener() { // from class: hia
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                fha fhaVar2 = fhaVar;
                switch (b32) {
                    case 0:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        fhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, oo6.M0(2131745083, null), false, bqdVar).setOnClickListener(new o59(fhaVar, context, (byte) 9));
        ye6Var.addView(linearLayout, hyg.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            ye6Var.setOnApplyWindowInsetsListener(new tu(fhaVar));
            attributes.flags |= 1024;
            z = true;
            ye6Var.setFitsSystemWindows(true);
            ye6Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        zhaVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.o0(ye6Var);
        imageReceiver.l0(7);
        TLRPC.Document document = zhaVar.d;
        if (document == null) {
            Drawable drawable = zhaVar.H;
            if (drawable instanceof pn) {
                document = ((pn) drawable).e;
            }
        }
        if (document != null) {
            czb d = aw3.d(document.thumbs, fqd.g6, 0.2f, false);
            TLRPC.PhotoSize y = gk4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = mz5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && hh7.U2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = mz5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.X(b, str, mz5.c(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((zhaVar.H instanceof pn) && (hh7.N4(document2) || ((pn) zhaVar.H).c())) {
                if (!hh7.N4(document2)) {
                    pn pnVar = (pn) zhaVar.H;
                    SparseArray sparseArray = pn.r;
                    if (pnVar == null || !pnVar.k()) {
                        colorFilter = fqd.m0(bqdVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = piaVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        zhaVar.getLocationOnScreen(iArr);
        rect.left = zhaVar.getPaddingLeft() + iArr[0];
        rect.top = zhaVar.getPaddingTop() + iArr[1];
        rect.right = (zhaVar.getWidth() + iArr[0]) - zhaVar.getPaddingRight();
        rect.bottom = (zhaVar.getHeight() + iArr[1]) - zhaVar.getPaddingBottom();
        an.a2(rect, rect2, this.M, rect3);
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
        ofFloat.addUpdateListener(new gfa(this, (byte) 3));
        this.R.addListener(new op4((byte) 28, this, z));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(c93.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(c93.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, jia jiaVar, final jia jiaVar2, final boolean z2) {
        zha zhaVar = this.a;
        if (zhaVar == null) {
            if (jiaVar != null) {
                jiaVar.run();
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
            zhaVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z ? 1.0f : 0.0f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: iia
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                jia jiaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                lia liaVar = lia.this;
                liaVar.M = floatValue;
                an.a2(liaVar.c, liaVar.d, floatValue, liaVar.e);
                liaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    liaVar.w.setAlpha(liaVar.M);
                }
                if (liaVar.M < 0.025f && !z3) {
                    if (z2) {
                        liaVar.a.b = false;
                        liaVar.T.l0.invalidate();
                    }
                    q28.e().k(q28.m1, 4);
                }
                if (liaVar.M >= 0.5f || z3 || (jiaVar3 = jiaVar2) == null) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                jiaVar3.run();
            }
        });
        this.O.addListener(new kia(this, z, jiaVar2, zArr, z2, jiaVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(c93.h);
        this.O.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Integer num) {
        boolean z;
        fia fiaVar;
        if (this.L) {
            return;
        }
        byte b = 1;
        this.L = true;
        byte b2 = 0;
        Rect rect = this.c;
        if (num != null) {
            gha ghaVar = ((fha) this).W;
            pia piaVar = ghaVar.e;
            if (piaVar.s1 != null && ghaVar.d != null) {
                rect.set(piaVar.t1);
                z = true;
                this.y = z;
                int[] iArr = this.K;
                if (z) {
                    zha zhaVar = this.a;
                    zhaVar.getLocationOnScreen(iArr);
                    rect.left = zhaVar.getPaddingLeft() + iArr[0];
                    rect.top = zhaVar.getPaddingTop() + iArr[1];
                    rect.right = (zhaVar.getWidth() + iArr[0]) - zhaVar.getPaddingRight();
                    rect.bottom = (zhaVar.getHeight() + iArr[1]) - zhaVar.getPaddingBottom();
                } else {
                    this.h.getLocationOnScreen(iArr);
                    rect.offset(iArr[0], iArr[1]);
                }
                if (num != null && (fiaVar = this.f) != null) {
                    fiaVar.run();
                }
                b(false, new jia(this, num, b2), new jia(this, num, b), !z);
                a(false);
            }
        }
        z = false;
        this.y = z;
        int[] iArr2 = this.K;
        if (z) {
        }
        if (num != null) {
            fiaVar.run();
        }
        b(false, new jia(this, num, b2), new jia(this, num, b), !z);
        a(false);
    }

    public final void d(Integer num) {
        fia fiaVar;
        fha fhaVar = (fha) this;
        if (num != null && (fiaVar = fhaVar.W.e.Y1) != null) {
            fiaVar.run();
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
        canvas.drawColor(fqd.v0(null, fqd.X5, false));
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
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / q28.J2));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        q28.e().k(q28.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
