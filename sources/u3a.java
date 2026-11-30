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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class u3a extends Dialog {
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
    public final /* synthetic */ y3a Q;
    public final h3a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final n3a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final f36 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public nx0 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3a(y3a y3aVar, Context context, n3a n3aVar, View view, h3a h3aVar, kqb kqbVar) {
        super(context);
        boolean z;
        io5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = y3aVar;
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
        this.a = h3aVar;
        this.f = n3aVar;
        this.h = view;
        final n2a n2aVar = (n2a) this;
        f36 f36Var = new f36((byte) 21, context, n2aVar);
        this.s = f36Var;
        setContentView(f36Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new vs8((byte) 4, context, n2aVar), que.t(ep7.p2, ep7.p2, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 0, kqbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, que.t(-2, -2, 17, 0, 0, 0, 0));
        final byte b2 = 0;
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, sc6.M0(2131745252, null), false, kqbVar).setOnClickListener(new View.OnClickListener() { // from class: p3a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                n2a n2aVar2 = n2aVar;
                switch (b3) {
                    case 0:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b3 = 1;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, sc6.M0(2131745250, null), false, kqbVar).setOnClickListener(new View.OnClickListener() { // from class: p3a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                n2a n2aVar2 = n2aVar;
                switch (b32) {
                    case 0:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b4 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, sc6.M0(2131745249, null), false, kqbVar).setOnClickListener(new View.OnClickListener() { // from class: p3a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b4;
                n2a n2aVar2 = n2aVar;
                switch (b32) {
                    case 0:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        final byte b5 = 3;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, sc6.M0(2131745251, null), false, kqbVar).setOnClickListener(new View.OnClickListener() { // from class: p3a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b5;
                n2a n2aVar2 = n2aVar;
                switch (b32) {
                    case 0:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        break;
                    case 1:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        break;
                    case 2:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        break;
                    default:
                        n2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        break;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, sc6.M0(2131745247, null), false, kqbVar).setOnClickListener(new sz8(n2aVar, context, (byte) 7));
        f36Var.addView(linearLayout, que.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.DialogNoAnimation);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            f36Var.setOnApplyWindowInsetsListener(new ts(n2aVar));
            attributes.flags |= 1024;
            z = true;
            f36Var.setFitsSystemWindows(true);
            f36Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        h3aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(f36Var);
        imageReceiver.m0(7);
        TLRPC.Document document = h3aVar.d;
        if (document == null) {
            Drawable drawable = h3aVar.F;
            if (drawable instanceof vl) {
                document = ((vl) drawable).e;
            }
        }
        if (document != null) {
            wib d = vp3.d(document.thumbs, pqb.m6, 0.2f, false);
            TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = io5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && y57.K2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = io5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, io5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((h3aVar.F instanceof vl) && (y57.B4(document2) || ((vl) h3aVar.F).c())) {
                if (!y57.B4(document2)) {
                    vl vlVar = (vl) h3aVar.F;
                    SparseArray sparseArray = vl.r;
                    if (vlVar == null || !vlVar.k()) {
                        colorFilter = pqb.n0(kqbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = y3aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        h3aVar.getLocationOnScreen(iArr);
        rect.left = h3aVar.getPaddingLeft() + iArr[0];
        rect.top = h3aVar.getPaddingTop() + iArr[1];
        rect.right = (h3aVar.getWidth() + iArr[0]) - h3aVar.getPaddingRight();
        rect.bottom = (h3aVar.getHeight() + iArr[1]) - h3aVar.getPaddingBottom();
        gl.X1(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new k69(this, (byte) 19));
        this.O.addListener(new t3a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(t43.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(t43.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, r3a r3aVar, final r3a r3aVar2, final boolean z2) {
        h3a h3aVar = this.a;
        if (h3aVar == null) {
            if (r3aVar != null) {
                r3aVar.run();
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
            h3aVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z ? 1.0f : 0.0f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q3a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                r3a r3aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                u3a u3aVar = u3a.this;
                u3aVar.J = floatValue;
                gl.X1(u3aVar.c, u3aVar.d, floatValue, u3aVar.e);
                u3aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    u3aVar.w.setAlpha(u3aVar.J);
                }
                if (u3aVar.J < 0.025f && !z3) {
                    if (z2) {
                        u3aVar.a.b = false;
                        u3aVar.Q.i0.invalidate();
                    }
                    ep7.e().k(ep7.k1, 4);
                }
                if (u3aVar.J >= 0.5f || z3 || (r3aVar3 = r3aVar2) == null) {
                    return;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                r3aVar3.run();
            }
        });
        this.L.addListener(new s3a(this, z, r3aVar2, zArr, z2, r3aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(t43.h);
        this.L.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Integer num) {
        boolean z;
        n3a n3aVar;
        if (this.I) {
            return;
        }
        byte b = 1;
        this.I = true;
        byte b2 = 0;
        Rect rect = this.c;
        if (num != null) {
            o2a o2aVar = ((n2a) this).T;
            y3a y3aVar = o2aVar.e;
            if (y3aVar.p1 != null && o2aVar.d != null) {
                rect.set(y3aVar.q1);
                z = true;
                this.y = z;
                int[] iArr = this.H;
                if (z) {
                    h3a h3aVar = this.a;
                    h3aVar.getLocationOnScreen(iArr);
                    rect.left = h3aVar.getPaddingLeft() + iArr[0];
                    rect.top = h3aVar.getPaddingTop() + iArr[1];
                    rect.right = (h3aVar.getWidth() + iArr[0]) - h3aVar.getPaddingRight();
                    rect.bottom = (h3aVar.getHeight() + iArr[1]) - h3aVar.getPaddingBottom();
                } else {
                    this.h.getLocationOnScreen(iArr);
                    rect.offset(iArr[0], iArr[1]);
                }
                if (num != null && (n3aVar = this.f) != null) {
                    n3aVar.run();
                }
                b(false, new r3a(this, num, b2), new r3a(this, num, b), !z);
                a(false);
            }
        }
        z = false;
        this.y = z;
        int[] iArr2 = this.H;
        if (z) {
        }
        if (num != null) {
            n3aVar.run();
        }
        b(false, new r3a(this, num, b2), new r3a(this, num, b), !z);
        a(false);
    }

    public final void d(Integer num) {
        n3a n3aVar;
        n2a n2aVar = (n2a) this;
        if (num != null && (n3aVar = n2aVar.T.e.V1) != null) {
            n3aVar.run();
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
        canvas.drawColor(pqb.w0(null, pqb.d6, false));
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
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / ep7.J2));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        ep7.e().k(ep7.j1, 4);
        b(true, null, null, true);
        a(true);
    }
}
