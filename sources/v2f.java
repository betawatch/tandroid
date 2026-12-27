// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class v2f extends FrameLayout {
    public ValueAnimator A0;
    public float B0;
    public long C0;
    public final p2f D0;
    public boolean E0;
    public int H;
    public final TextPaint I;
    public int J;
    public float K;
    public final t1 L;
    public final t1 M;
    public final ImageView N;
    public final f3a O;
    public final ImageView P;
    public final yf0 Q;
    public final f3a R;
    public final ImageView S;
    public final t2f T;
    public final f3a U;
    public final ImageView V;
    public final f3a W;
    public final RectF a;
    public boolean a0;
    public final fi0[] b;
    public float b0;
    public float c;
    public final ad c0;
    public final float[] d;
    public boolean d0;
    public final boolean[] e;
    public float e0;
    public final Paint[] f;
    public final ad f0;
    public int g0;
    public final Paint[] h;
    public final kh6 h0;
    public boolean i0;
    public ege j0;
    public int k0;
    public int l0;
    public int m0;
    public final Paint[] n;
    public int n0;
    public ValueAnimator o0;
    public int p0;
    public int q0;
    public final Paint r;
    public int r0;
    public final Paint s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public final s63 v0;
    public final Paint w;
    public boolean w0;
    public int x;
    public ValueAnimator x0;
    public int y;
    public boolean y0;
    public x0 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public v2f(Activity activity) {
        super(activity);
        this.a = new RectF();
        this.b = new fi0[2];
        this.c = 0.0f;
        this.d = new float[2];
        this.e = new boolean[3];
        this.f = new Paint[2];
        this.h = new Paint[2];
        this.n = new Paint[2];
        final byte b = 1;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.w = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.J = an.M(56.0f);
        this.K = 1.0f;
        this.b0 = 0.0f;
        this.e0 = 0.0f;
        this.k0 = -1;
        byte b2 = 13;
        this.v0 = new s63((byte) 13);
        final tv tvVar = (tv) this;
        this.D0 = new p2f(tvVar, b);
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        this.E0 = false;
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(18.33f));
        for (int i = 0; i < 2; i++) {
            this.f[i] = new Paint(1);
            this.h[i] = new Paint(1);
            this.n[i] = new Paint(1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        addView(frameLayout, hyg.e(-1, 56, 87));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        addView(frameLayout2, hyg.e(-1, 56, 87));
        t1 t1Var = new t1((byte) 12, activity, z);
        this.L = t1Var;
        t1Var.setOrientation(0);
        addView(t1Var, hyg.e(-2, 56, 83));
        ImageView imageView = new ImageView(activity);
        this.P = imageView;
        imageView.setContentDescription(oo6.M0(2131754874, null));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        yf0 yf0Var = new yf0(false);
        this.Q = yf0Var;
        yf0Var.k = 200.0f;
        yf0Var.c(false, 1.0f);
        imageView.setImageDrawable(yf0Var);
        f3a d0 = fqd.d0(1090519039, 1, -1);
        this.R = d0;
        imageView.setBackground(d0);
        t1Var.addView(imageView, hyg.o(54, 56));
        t1 t1Var2 = new t1(b2, activity, objArr3 == true ? 1 : 0);
        this.M = t1Var2;
        t1Var2.setOrientation(0);
        addView(t1Var2, hyg.e(-2, 56, 85));
        ImageView imageView2 = new ImageView(activity);
        this.S = imageView2;
        imageView2.setScaleType(scaleType);
        t2f t2fVar = new t2f(tvVar);
        this.T = t2fVar;
        imageView2.setImageDrawable(t2fVar);
        t2fVar.a();
        f3a d02 = fqd.d0(1090519039, 1, -1);
        this.U = d02;
        imageView2.setBackground(d02);
        t1Var2.addView(imageView2, hyg.o(54, 56));
        ImageView imageView3 = new ImageView(activity);
        this.V = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_other);
        imageView3.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN));
        final Object[] objArr4 = objArr2 == true ? 1 : 0;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: r2f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = objArr4;
                tv tvVar2 = tvVar;
                switch (b3) {
                    case 0:
                        if (tvVar2.getParent() instanceof ViewGroup) {
                            u42 u42Var = new u42(tvVar2, (byte) 13);
                            w66 I = w66.I((ViewGroup) tvVar2.getParent(), null, tvVar2.V);
                            I.s = (short) 0;
                            I.V(tvVar2.q0, tvVar2.r0);
                            I.d0(0.0f, -an.M(52.0f));
                            I.j0 = q28.d3;
                            int s = fqd.s(tvVar2.p0, fqd.q1(0.1f, tvVar2.q0));
                            I.E0 = Integer.valueOf(s);
                            int i2 = 0;
                            while (i2 < I.H.getChildCount()) {
                                View childAt = i2 == I.H.getChildCount() - 1 ? I.K : I.H.getChildAt(i2);
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
                                        if (childAt2 instanceof c8) {
                                            ((c8) childAt2).setSelectorColor(s);
                                        }
                                    }
                                } else if (childAt instanceof c8) {
                                    ((c8) childAt).setSelectorColor(s);
                                }
                                i2++;
                            }
                            if (an.B(tvVar2.p0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = tvVar2.k0;
                            if (i4 == 0) {
                                I.b(R.drawable.msg_openin, oo6.M0(2131747361, null), (Runnable) u42Var.a(3), false);
                                I.b(R.drawable.msg_search, oo6.M0(2131745398, null), (Runnable) u42Var.a(1), false);
                                I.l(R.drawable.msg_share, oo6.M0(2131745015, null), (Runnable) u42Var.a(2), !tvVar2.u0);
                                I.b(R.drawable.msg_settings_old, oo6.M0(2131745051, null), (Runnable) u42Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!tvVar2.t0) {
                                    I.b(R.drawable.msg_openin, oo6.M0(2131747361, null), (Runnable) u42Var.a(3), false);
                                    I.k();
                                }
                                if (tvVar2.s0) {
                                    I.b(R.drawable.msg_arrow_forward, oo6.M0(2131742267, null), (Runnable) u42Var.a(9), false);
                                }
                                i3f instantViewLoader = tvVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(R.drawable.menu_instant_view, oo6.M0(2131747353, null), (Runnable) u42Var.a(10), false);
                                    c8 B = I.B();
                                    B.setEnabled(instantViewLoader.b() != null);
                                    B.setAlpha(B.isEnabled() ? 1.0f : 0.5f);
                                    pse pseVar = new pse(B, instantViewLoader, (byte) 28);
                                    instantViewLoader.m.add(pseVar);
                                    I.p = new h3f(instantViewLoader, pseVar, (byte) 1);
                                }
                                I.b(R.drawable.msg_reset, oo6.M0(2131745904, null), (Runnable) u42Var.a(5), false);
                                I.b(R.drawable.msg_search, oo6.M0(2131745398, null), (Runnable) u42Var.a(1), false);
                                I.b(R.drawable.msg_saved, oo6.M0(2131742288, null), (Runnable) u42Var.a(6), false);
                                I.b(R.drawable.msg_share, oo6.M0(2131745015, null), (Runnable) u42Var.a(2), false);
                                I.k();
                                if (!p0g.a(null).isEmpty()) {
                                    I.b(R.drawable.menu_views_recent, oo6.M0(2131742266, null), (Runnable) u42Var.a(8), false);
                                }
                                I.b(R.drawable.menu_browser_bookmarks, oo6.M0(2131742285, null), (Runnable) u42Var.a(7), false);
                                I.b(R.drawable.msg_settings_old, oo6.M0(2131745051, null), (Runnable) u42Var.a(4), false);
                            }
                            I.p = new xab(tvVar2);
                            I.c0();
                            break;
                        }
                        break;
                    default:
                        tvVar2.c0.setText("");
                        break;
                }
            }
        });
        f3a d03 = fqd.d0(1090519039, 1, -1);
        this.W = d03;
        imageView3.setBackground(d03);
        imageView3.setContentDescription(oo6.M0(2131754834, "AccDescrMoreOptions"));
        t1Var2.addView(imageView3, hyg.o(54, 56));
        ad adVar = new ad((Context) activity, (byte) 7);
        this.c0 = adVar;
        adVar.setVisibility(8);
        adVar.setAlpha(0.0f);
        adVar.setTextSize(1, 18.0f);
        adVar.setSingleLine(true);
        adVar.setHint(oo6.M0(2131745398, null));
        adVar.setBackgroundResource(0);
        adVar.setCursorWidth(1.5f);
        adVar.setGravity(q28.w1);
        adVar.setClipToPadding(true);
        adVar.setPadding(an.M(58.0f), 0, an.M(112.0f), 0);
        adVar.setTranslationY(-an.M(0.66f));
        adVar.setInputType(adVar.getInputType() | TLObject.FLAG_19);
        adVar.setImeOptions(33554435);
        adVar.setTextIsSelectable(false);
        final Object[] objArr5 = objArr == true ? 1 : 0;
        adVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: s2f
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b3 = objArr5;
                tv tvVar2 = tvVar;
                switch (b3) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            an.x1(tvVar2.c0);
                            break;
                        }
                        break;
                    default:
                        if (i2 == 2) {
                            x0 x0Var = tvVar2.z0;
                            if (x0Var != null) {
                                x0Var.a(tvVar2.f0.getText().toString());
                            }
                            tvVar2.k(false);
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        adVar.addTextChangedListener(new hze(tvVar, (byte) 4));
        frameLayout.addView(adVar, hyg.e(-1, -1, q28.D1));
        ad adVar2 = new ad((Context) activity, (byte) 8);
        this.f0 = adVar2;
        adVar2.setVisibility(8);
        adVar2.setAlpha(0.0f);
        adVar2.setTextSize(1, 15.66f);
        adVar2.setSingleLine(true);
        this.g0 = pwa.k0;
        adVar2.setHint(oo6.a0(null, null, 2131754344, ada.a().a));
        adVar2.setBackgroundResource(0);
        adVar2.setCursorWidth(1.5f);
        adVar2.setGravity(q28.w1);
        adVar2.setInputType(adVar2.getInputType() | TLObject.FLAG_19);
        adVar2.setImeOptions(33554434);
        adVar2.setTextIsSelectable(false);
        adVar2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: s2f
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                tv tvVar2 = tvVar;
                switch (b3) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            an.x1(tvVar2.c0);
                            break;
                        }
                        break;
                    default:
                        if (i2 == 2) {
                            x0 x0Var = tvVar2.z0;
                            if (x0Var != null) {
                                x0Var.a(tvVar2.f0.getText().toString());
                            }
                            tvVar2.k(false);
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        frameLayout2.addView(adVar2, hyg.d(-1, -1.0f, q28.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView4 = new ImageView(activity);
        this.N = imageView4;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_close_white);
        f3a d04 = fqd.d0(1090519039, 1, -1);
        this.O = d04;
        imageView4.setBackground(d04);
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: r2f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                tv tvVar2 = tvVar;
                switch (b3) {
                    case 0:
                        if (tvVar2.getParent() instanceof ViewGroup) {
                            u42 u42Var = new u42(tvVar2, (byte) 13);
                            w66 I = w66.I((ViewGroup) tvVar2.getParent(), null, tvVar2.V);
                            I.s = (short) 0;
                            I.V(tvVar2.q0, tvVar2.r0);
                            I.d0(0.0f, -an.M(52.0f));
                            I.j0 = q28.d3;
                            int s = fqd.s(tvVar2.p0, fqd.q1(0.1f, tvVar2.q0));
                            I.E0 = Integer.valueOf(s);
                            int i2 = 0;
                            while (i2 < I.H.getChildCount()) {
                                View childAt = i2 == I.H.getChildCount() - 1 ? I.K : I.H.getChildAt(i2);
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
                                        if (childAt2 instanceof c8) {
                                            ((c8) childAt2).setSelectorColor(s);
                                        }
                                    }
                                } else if (childAt instanceof c8) {
                                    ((c8) childAt).setSelectorColor(s);
                                }
                                i2++;
                            }
                            if (an.B(tvVar2.p0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = tvVar2.k0;
                            if (i4 == 0) {
                                I.b(R.drawable.msg_openin, oo6.M0(2131747361, null), (Runnable) u42Var.a(3), false);
                                I.b(R.drawable.msg_search, oo6.M0(2131745398, null), (Runnable) u42Var.a(1), false);
                                I.l(R.drawable.msg_share, oo6.M0(2131745015, null), (Runnable) u42Var.a(2), !tvVar2.u0);
                                I.b(R.drawable.msg_settings_old, oo6.M0(2131745051, null), (Runnable) u42Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!tvVar2.t0) {
                                    I.b(R.drawable.msg_openin, oo6.M0(2131747361, null), (Runnable) u42Var.a(3), false);
                                    I.k();
                                }
                                if (tvVar2.s0) {
                                    I.b(R.drawable.msg_arrow_forward, oo6.M0(2131742267, null), (Runnable) u42Var.a(9), false);
                                }
                                i3f instantViewLoader = tvVar2.getInstantViewLoader();
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    I.b(R.drawable.menu_instant_view, oo6.M0(2131747353, null), (Runnable) u42Var.a(10), false);
                                    c8 B = I.B();
                                    B.setEnabled(instantViewLoader.b() != null);
                                    B.setAlpha(B.isEnabled() ? 1.0f : 0.5f);
                                    pse pseVar = new pse(B, instantViewLoader, (byte) 28);
                                    instantViewLoader.m.add(pseVar);
                                    I.p = new h3f(instantViewLoader, pseVar, (byte) 1);
                                }
                                I.b(R.drawable.msg_reset, oo6.M0(2131745904, null), (Runnable) u42Var.a(5), false);
                                I.b(R.drawable.msg_search, oo6.M0(2131745398, null), (Runnable) u42Var.a(1), false);
                                I.b(R.drawable.msg_saved, oo6.M0(2131742288, null), (Runnable) u42Var.a(6), false);
                                I.b(R.drawable.msg_share, oo6.M0(2131745015, null), (Runnable) u42Var.a(2), false);
                                I.k();
                                if (!p0g.a(null).isEmpty()) {
                                    I.b(R.drawable.menu_views_recent, oo6.M0(2131742266, null), (Runnable) u42Var.a(8), false);
                                }
                                I.b(R.drawable.menu_browser_bookmarks, oo6.M0(2131742285, null), (Runnable) u42Var.a(7), false);
                                I.b(R.drawable.msg_settings_old, oo6.M0(2131745051, null), (Runnable) u42Var.a(4), false);
                            }
                            I.p = new xab(tvVar2);
                            I.c0();
                            break;
                        }
                        break;
                    default:
                        tvVar2.c0.setText("");
                        break;
                }
            }
        });
        addView(imageView4, hyg.e(54, 56, 85));
        kh6 kh6Var = new kh6(activity);
        this.h0 = kh6Var;
        kh6Var.setPivotX(0.0f);
        kh6Var.setPivotY(an.M(2.0f));
        addView(kh6Var, hyg.e(-1, 2, 87));
        setWillNotDraw(false);
        this.b[0] = new fi0(tvVar);
        this.b[1] = new fi0(tvVar);
        int i2 = fqd.yl;
        d(fqd.v0(null, i2, false), false);
        setMenuColors(fqd.v0(null, i2, false));
    }

    public final void a(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float max = Math.max(an.M(0.66f), 1);
        float f4 = f - max;
        float width = getWidth() * this.c;
        float width2 = getWidth();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width2, f);
        Paint[] paintArr = this.f;
        int alpha = paintArr[1].getAlpha();
        paintArr[1].setAlpha((int) (alpha * 1.0f));
        canvas.drawRect(rectF, paintArr[1]);
        paintArr[1].setAlpha(alpha);
        float f5 = this.c;
        float[] fArr = this.d;
        Paint[] paintArr2 = this.n;
        Paint[] paintArr3 = this.h;
        if (f5 > 0.0f) {
            rectF.set(0.0f, 0.0f, fArr[1] * getWidth(), f);
            int alpha2 = paintArr3[1].getAlpha();
            f3 = 1.0f;
            paintArr3[1].setAlpha((int) ((1.0f - this.e0) * (1.0f - this.b0) * alpha2 * 1.0f));
            canvas.drawRect(rectF, paintArr3[1]);
            paintArr3[1].setAlpha(alpha2);
            if (z) {
                rectF.set(0.0f, f4, width, f4 + max);
                int alpha3 = paintArr2[1].getAlpha();
                paintArr2[1].setAlpha((int) ((1.0f - this.e0) * alpha3 * 1.0f * f2));
                canvas.drawRect(rectF, paintArr2[1]);
                paintArr2[1].setAlpha(alpha3);
            }
        } else {
            f3 = 1.0f;
        }
        float f6 = this.c;
        if (f6 < f3) {
            int q1 = fqd.q1((f3 - f6) * f3, 1610612736);
            Paint paint = this.r;
            paint.setColor(q1);
            rectF.set(0.0f, 0.0f, width, f);
            canvas.drawRect(rectF, paint);
            rectF.set(width, 0.0f, getWidth(), f);
            int alpha4 = paintArr[0].getAlpha();
            paintArr[0].setAlpha((int) (alpha4 * f3));
            canvas.drawRect(rectF, paintArr[0]);
            paintArr[0].setAlpha(alpha4);
        }
        rectF.set(width, 0.0f, (fArr[0] * getWidth()) + width, f);
        int alpha5 = paintArr3[0].getAlpha();
        paintArr3[0].setAlpha((int) ((f3 - this.e0) * (f3 - this.b0) * (f3 - Utilities.l(this.c * 4.0f)) * alpha5 * f3));
        canvas.drawRect(rectF, paintArr3[0]);
        paintArr3[0].setAlpha(alpha5);
        if (z) {
            rectF.set(width, f4, getWidth() + width, max + f4);
            int alpha6 = paintArr2[0].getAlpha();
            paintArr2[0].setAlpha((int) ((f3 - this.e0) * alpha6 * f3 * f2));
            canvas.drawRect(rectF, paintArr2[0]);
            paintArr2[0].setAlpha(alpha6);
        }
    }

    public final void b(int i, int i2) {
        boolean[] zArr = this.e;
        boolean z = zArr[i];
        Paint[] paintArr = this.f;
        if (z && paintArr[i].getColor() == i2) {
            return;
        }
        zArr[i] = true;
        paintArr[i].setColor(i2);
        float f = an.B(i2) <= 0.721f ? 1.0f : 0.0f;
        int f2 = fr2.f(f, -16777216, -1);
        this.h[i].setColor(fqd.s(i2, fqd.q1(an.V1(0.07f, 0.2f, f), f2)));
        this.n[i].setColor(fqd.s(i2, fqd.q1(an.V1(0.14f, 0.24f, f), f2)));
        fi0[] fi0VarArr = this.b;
        ((hp) fi0VarArr[i].d).u(f2);
        fi0VarArr[i].a = fqd.s(i2, fqd.q1(0.6f, f2));
        fi0 fi0Var = fi0VarArr[i];
        ((hp) fi0Var.e).u(fr2.f(((go) fi0VarArr[i].f).c, fi0Var.a, fqd.v0(null, fqd.k7, false)));
        invalidate();
    }

    public final void c(final int i, float f, boolean z) {
        boolean[] zArr = this.e;
        byte b = 2;
        if (zArr[2] && this.m0 == i) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.m0;
            this.l0 = i2;
            final float f2 = an.B(i2) <= 0.721f ? 1.0f : 0.0f;
            final float f3 = an.B(i) > 0.721f ? 0.0f : 1.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q2f
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    v2f v2fVar = v2f.this;
                    v2fVar.c(fr2.f(floatValue, v2fVar.l0, i), an.V1(f2, f3, floatValue), false);
                }
            });
            this.o0.addListener(new oo4(this, i, f3, b));
            this.o0.start();
            return;
        }
        zArr[2] = true;
        if (f < 0.0f) {
            f = an.B(i) <= 0.721f ? 1.0f : 0.0f;
        }
        int f4 = fr2.f(f, -16777216, -1);
        this.x = f4;
        fqd.q1(0.55f, f4);
        this.m0 = i;
        this.y = fr2.f(f, -1, -16777216);
        int f5 = fr2.f(1.0f - f, -1, -16777216);
        this.H = f5;
        int i3 = this.y;
        o oVar = ((tv) this).F0;
        ib ibVar = oVar.m0;
        if (ibVar != null) {
            ibVar.c(i3, f5);
        }
        this.s.setColor(this.y);
        this.w.setColor(fqd.s(this.y, fqd.q1(an.V1(0.07f, 0.2f, f), this.x)));
        int q1 = fqd.q1(0.6f, this.H);
        ad adVar = this.f0;
        adVar.setHintTextColor(q1);
        adVar.setTextColor(this.H);
        adVar.setCursorColor(this.H);
        adVar.setHandlesColor(this.H);
        this.h0.setProgressColor(fqd.v0(null, fqd.Al, false));
        int f6 = fr2.f(this.e0, this.x, this.H);
        yf0 yf0Var = this.Q;
        yf0Var.a(f6);
        yf0Var.b(fr2.f(this.e0, this.x, this.H));
        int i4 = this.x;
        t2f t2fVar = this.T;
        t2fVar.b.setColor(i4);
        t2fVar.invalidateSelf();
        int i5 = this.x;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.V.setColorFilter(new PorterDuffColorFilter(i5, mode));
        this.S.setColorFilter(new PorterDuffColorFilter(this.x, mode));
        this.N.setColorFilter(new PorterDuffColorFilter(this.x, mode));
        int s = fqd.s(i, fqd.q1(0.22f, this.x));
        this.n0 = s;
        fqd.G1(this.R, s, true);
        fqd.G1(this.U, this.n0, true);
        fqd.G1(this.W, this.n0, true);
        fqd.G1(this.O, this.n0, true);
        int q12 = fqd.q1(0.6f, this.x);
        ad adVar2 = this.c0;
        adVar2.setHintTextColor(q12);
        adVar2.setTextColor(this.x);
        adVar2.setCursorColor(this.x);
        adVar2.setHandlesColor(this.x);
        qy qyVar = oVar.O;
        if (qyVar != null) {
            qyVar.u();
        }
        invalidate();
    }

    public final void d(int i, boolean z) {
        c(i, -1.0f, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a((this.i0 ? an.m : 0) + this.J, 1.0f, canvas, this.w0);
        float right = this.L.getRight();
        float left = this.M.getLeft();
        boolean z = this.i0;
        float f = z ? an.m : 0;
        float f2 = (z ? an.m : 0) + this.J;
        float f3 = this.c;
        fi0[] fi0VarArr = this.b;
        if (f3 < 1.0f) {
            canvas.save();
            float width = (getWidth() * this.c) - (Utilities.l(this.c * 2.0f) * an.M(30.0f));
            canvas.translate(right + width, f);
            fi0VarArr[0].b(canvas, (left - right) - width, f2 - f, (1.0f - this.b0) * (1.0f - this.c));
            canvas.restore();
        }
        if (this.c > 0.0f) {
            float width2 = getWidth() * this.c;
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, width2, getHeight());
            canvas.translate(right, f);
            canvas.translate((1.0f - this.c) * an.M(-12.0f), 0.0f);
            float V1 = an.V1(1.0f, 0.5f, 1.0f - this.c);
            float f4 = f2 - f;
            canvas.scale(V1, V1, 0.0f, f4 / 2.0f);
            fi0VarArr[1].b(canvas, left - right, f4, (1.0f - this.e0) * (1.0f - this.b0) * this.c);
            canvas.restore();
        }
        float f5 = this.e0;
        RectF rectF = this.a;
        if (f5 > 0.0f) {
            Paint paint = this.s;
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * this.e0));
            canvas.drawRect(0.0f, 0.0f, getWidth(), (this.i0 ? an.m : 0) + this.J, paint);
            paint.setAlpha(alpha);
            float f6 = (f + f2) / 2.0f;
            float M = an.M(42.0f) / 2.0f;
            rectF.set(an.M(6.0f), f6 - M, an.V1(left, getWidth() - an.M(6.0f), this.e0), f6 + M);
            Paint paint2 = this.w;
            int alpha2 = paint2.getAlpha();
            paint2.setAlpha((int) (alpha2 * this.e0));
            canvas.drawRoundRect(rectF, an.M(50.0f), an.M(50.0f), paint2);
            paint2.setAlpha(alpha2);
        }
        rectF.set(0.0f, f, getWidth(), f2);
        canvas.save();
        canvas.clipRect(rectF);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cy0 webView;
        int action = motionEvent.getAction();
        p2f p2fVar = this.D0;
        if (action == 0) {
            this.E0 = false;
            an.r(p2fVar);
            if (motionEvent.getX() > this.L.getRight() && motionEvent.getX() < this.M.getLeft() && !this.a0 && !this.d0) {
                this.B0 = motionEvent.getX();
                motionEvent.getY();
                this.C0 = System.currentTimeMillis();
                an.i3(p2fVar, (long) (ViewConfiguration.getLongPressTimeout() * 0.8f));
            }
        } else if (motionEvent.getAction() == 2 && System.currentTimeMillis() - this.C0 > ViewConfiguration.getLongPressTimeout() * 0.8f) {
            an.r(p2fVar);
            this.E0 = true;
            float x = (motionEvent.getX() - this.B0) / (getWidth() * 0.8f);
            m mVar = ((tv) this).F0.y0[0];
            float l = Utilities.l(mVar.getProgress() + x);
            if (!mVar.b() && mVar.e() && (webView = mVar.f.getWebView()) != null) {
                webView.setScrollProgress(l);
                mVar.P.d0();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            an.r(p2fVar);
            this.C0 = 0L;
        }
        this.B0 = motionEvent.getX();
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i, boolean z) {
        fi0 fi0Var = this.b[i];
        if (fi0Var.b != z) {
            fi0Var.b = z;
            ((go) fi0Var.f).f(true, z ? 1.0f : 0.0f);
            invalidate();
        }
    }

    public final void f(int i, String str) {
        fi0[] fi0VarArr = this.b;
        CharSequence charSequence = ((hp) fi0VarArr[i].e).i;
        if (charSequence == null || !TextUtils.equals(charSequence.toString(), str)) {
            ((hp) fi0VarArr[i].e).t(o24.m(str, ((hp) fi0VarArr[i].e).a.getFontMetricsInt(), false, null, 0), false, true);
        }
    }

    public final void g(int i, String str, boolean z) {
        fi0[] fi0VarArr = this.b;
        CharSequence charSequence = ((hp) fi0VarArr[i].d).i;
        if (charSequence == null || !TextUtils.equals(charSequence.toString(), str)) {
            ((hp) fi0VarArr[i].d).t(o24.m(str, ((hp) fi0VarArr[i].d).a.getFontMetricsInt(), false, null, 0), z, true);
        }
    }

    public int getBackgroundColor() {
        return this.m0;
    }

    public i3f getInstantViewLoader() {
        return null;
    }

    public int getTextColor() {
        return this.x;
    }

    public String getTitle() {
        CharSequence charSequence = ((hp) this.b[0].d).i;
        return charSequence == null ? "" : charSequence.toString();
    }

    public final void h(boolean z) {
        if (this.a0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.a0 = z;
        ad adVar = this.c0;
        boolean z2 = false;
        adVar.setVisibility(0);
        this.Q.c(true, (this.y0 || z) ? 0.0f : 1.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, z ? 1.0f : 0.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new rxe(this, (byte) 6));
        this.x0.addListener(new tya((byte) 14, this, z));
        this.x0.setInterpolator(c93.h);
        this.x0.setDuration(320L);
        this.x0.start();
        boolean z3 = !z;
        an.U3(this.S, z3, true);
        an.U3(this.V, z3, true);
        if (adVar.length() > 0 && this.a0) {
            z2 = true;
        }
        an.U3(this.N, z2, true);
    }

    public final void i() {
        fi0[] fi0VarArr = this.b;
        fi0 fi0Var = fi0VarArr[0];
        fi0VarArr[0] = fi0VarArr[1];
        fi0VarArr[1] = fi0Var;
        float[] fArr = this.d;
        float f = fArr[0];
        fArr[0] = fArr[1];
        fArr[1] = f;
        Paint[] paintArr = this.f;
        int color = paintArr[0].getColor();
        b(0, paintArr[1].getColor());
        b(1, color);
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f) + (this.i0 ? an.m : 0), TLObject.FLAG_30));
    }

    public void setBackButton(boolean z) {
        this.y0 = z;
        if (this.a0 || this.d0) {
            return;
        }
        this.Q.c(true, z ? 0.0f : 1.0f);
    }

    public void setBackButtonCached(boolean z) {
        this.y0 = z;
    }

    public void setHasForward(boolean z) {
        this.s0 = z;
    }

    public void setHeight(int i) {
        if (this.J != i) {
            this.J = i;
            float pow = (float) Math.pow(i / an.M(56.0f), 0.5d);
            this.K = pow;
            t1 t1Var = this.L;
            t1Var.setScaleX(pow);
            t1Var.setScaleY(this.K);
            t1Var.setTranslationX((1.0f - this.K) * an.M(42.0f));
            t1Var.setTranslationY((1.0f - this.K) * an.M(-12.0f));
            float f = this.K;
            t1 t1Var2 = this.M;
            t1Var2.setScaleX(f);
            t1Var2.setScaleY(this.K);
            t1Var2.setTranslationX((1.0f - this.K) * (-an.M(42.0f)));
            t1Var2.setTranslationY((1.0f - this.K) * an.M(-12.0f));
            this.h0.setTranslationY(this.J - an.M(56.0f));
            invalidate();
        }
    }

    public void setIsLocal(boolean z) {
        this.u0 = z;
    }

    public void setIsTonsite(boolean z) {
        this.t0 = z;
    }

    public void setMenuColors(int i) {
        boolean z = lmf.c(lmf.b(i))[0] < 0.5d;
        this.p0 = z ? -16777216 : -1;
        int i2 = z ? -1 : -16777216;
        this.q0 = i2;
        this.r0 = fqd.q1(0.6f, i2);
    }

    public void setMenuListener(ege egeVar) {
        this.j0 = egeVar;
    }

    public void setMenuType(int i) {
        if (this.k0 != i) {
            this.k0 = i;
        }
    }

    public void setProgress(float f) {
        this.d[0] = f;
        invalidate();
    }

    public void setTransitionProgress(float f) {
        this.c = f;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return true;
    }

    public void setIsLoaded(boolean z) {
    }
}
