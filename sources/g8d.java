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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class g8d extends FrameLayout {
    public final a8d A0;
    public boolean B0;
    public int E;
    public final TextPaint F;
    public int G;
    public float H;
    public final u1 I;
    public final u1 J;
    public final ImageView K;
    public final xv9 L;
    public final ImageView M;
    public final pe0 N;
    public final xv9 O;
    public final ImageView P;
    public final e8d Q;
    public final xv9 R;
    public final ImageView S;
    public final xv9 T;
    public boolean U;
    public float V;
    public final gu0 W;
    public final RectF a;
    public boolean a0;
    public final wg0[] b;
    public float b0;
    public float c;
    public final gu0 c0;
    public final float[] d;
    public int d0;
    public final boolean[] e;
    public final eb6 e0;
    public final Paint[] f;
    public boolean f0;
    public zmc g0;
    public final Paint[] h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public ValueAnimator l0;
    public int m0;
    public final Paint[] n;
    public int n0;
    public int o0;
    public boolean p0;
    public boolean q0;
    public final Paint r;
    public boolean r0;
    public final Paint s;
    public final lp3 s0;
    public boolean t0;
    public ValueAnimator u0;
    public boolean v0;
    public final Paint w;
    public y0 w0;
    public int x;
    public ValueAnimator x0;
    public int y;
    public float y0;
    public long z0;

    /* JADX WARN: Multi-variable type inference failed */
    public g8d(Activity activity) {
        super(activity);
        this.a = new RectF();
        this.b = new wg0[2];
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
        this.F = textPaint;
        this.G = bm.M(56.0f);
        this.H = 1.0f;
        this.V = 0.0f;
        this.b0 = 0.0f;
        this.h0 = -1;
        this.s0 = new lp3((byte) 8);
        final tu tuVar = (tu) this;
        this.A0 = new a8d(tuVar, b);
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        this.B0 = false;
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(18.33f));
        for (int i = 0; i < 2; i++) {
            this.f[i] = new Paint(1);
            this.h[i] = new Paint(1);
            this.n[i] = new Paint(1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        addView(frameLayout, j3f.e(-1, 56, 87));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        addView(frameLayout2, j3f.e(-1, 56, 87));
        u1 u1Var = new u1((byte) 12, activity, z);
        this.I = u1Var;
        u1Var.setOrientation(0);
        addView(u1Var, j3f.e(-2, 56, 83));
        ImageView imageView = new ImageView(activity);
        this.M = imageView;
        imageView.setContentDescription(ii6.M0(2131754874, null));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        pe0 pe0Var = new pe0(false);
        this.N = pe0Var;
        pe0Var.k = 200.0f;
        pe0Var.c(false, 1.0f);
        imageView.setImageDrawable(pe0Var);
        xv9 c0 = eyb.c0(1090519039, 1, -1);
        this.O = c0;
        imageView.setBackground(c0);
        u1Var.addView(imageView, j3f.o(54, 56));
        u1 u1Var2 = new u1((byte) 13, activity, objArr3 == true ? 1 : 0);
        this.J = u1Var2;
        u1Var2.setOrientation(0);
        addView(u1Var2, j3f.e(-2, 56, 85));
        ImageView imageView2 = new ImageView(activity);
        this.P = imageView2;
        imageView2.setScaleType(scaleType);
        e8d e8dVar = new e8d(tuVar);
        this.Q = e8dVar;
        imageView2.setImageDrawable(e8dVar);
        e8dVar.a();
        xv9 c02 = eyb.c0(1090519039, 1, -1);
        this.R = c02;
        imageView2.setBackground(c02);
        u1Var2.addView(imageView2, j3f.o(54, 56));
        ImageView imageView3 = new ImageView(activity);
        this.S = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_other);
        imageView3.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN));
        final Object[] objArr4 = objArr2 == true ? 1 : 0;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: c8d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr4;
                tu tuVar2 = tuVar;
                switch (b2) {
                    case 0:
                        if (tuVar2.getParent() instanceof ViewGroup) {
                            d32 d32Var = new d32(tuVar2, (byte) 13);
                            t06 I = t06.I((ViewGroup) tuVar2.getParent(), null, tuVar2.S);
                            I.s = (short) 0;
                            I.V(tuVar2.n0, tuVar2.o0);
                            I.d0(0.0f, -bm.M(52.0f));
                            I.j0 = sv7.d3;
                            int s = eyb.s(tuVar2.m0, eyb.p1(0.1f, tuVar2.n0));
                            I.E0 = Integer.valueOf(s);
                            int i2 = 0;
                            while (i2 < I.H.getChildCount()) {
                                View childAt = i2 == I.H.getChildCount() - 1 ? I.K : I.H.getChildAt(i2);
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                                        if (childAt2 instanceof c8) {
                                            ((c8) childAt2).setSelectorColor(s);
                                        }
                                    }
                                } else if (childAt instanceof c8) {
                                    ((c8) childAt).setSelectorColor(s);
                                }
                                i2++;
                            }
                            if (bm.B(tuVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = tuVar2.h0;
                            if (i4 == 0) {
                                I.b(R.drawable.msg_openin, ii6.M0(2131747438, null), (Runnable) d32Var.a(3), false);
                                I.b(R.drawable.msg_search, ii6.M0(2131745476, null), (Runnable) d32Var.a(1), false);
                                I.l(R.drawable.msg_share, ii6.M0(2131745093, null), (Runnable) d32Var.a(2), !tuVar2.r0);
                                I.b(R.drawable.msg_settings_old, ii6.M0(2131745129, null), (Runnable) d32Var.a(4), false);
                            } else {
                                if (i4 == 1) {
                                    if (!tuVar2.q0) {
                                        I.b(R.drawable.msg_openin, ii6.M0(2131747438, null), (Runnable) d32Var.a(3), false);
                                        I.k();
                                    }
                                    if (tuVar2.p0) {
                                        I.b(R.drawable.msg_arrow_forward, ii6.M0(2131742378, null), (Runnable) d32Var.a(9), false);
                                    }
                                    u8d instantViewLoader = tuVar2.getInstantViewLoader();
                                    if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                        I.b(R.drawable.menu_instant_view, ii6.M0(2131747430, null), (Runnable) d32Var.a(10), false);
                                        c8 B = I.B();
                                        B.setEnabled(instantViewLoader.b() != null);
                                        B.setAlpha(B.isEnabled() ? 1.0f : 0.5f);
                                        iwc iwcVar = new iwc(B, instantViewLoader, (byte) 29);
                                        instantViewLoader.m.add(iwcVar);
                                        I.p = new j8d(instantViewLoader, iwcVar, (byte) 2);
                                    }
                                    I.b(R.drawable.msg_reset, ii6.M0(2131745982, null), (Runnable) d32Var.a(5), false);
                                    I.b(R.drawable.msg_search, ii6.M0(2131745476, null), (Runnable) d32Var.a(1), false);
                                    I.b(R.drawable.msg_saved, ii6.M0(2131742399, null), (Runnable) d32Var.a(6), false);
                                    I.b(R.drawable.msg_share, ii6.M0(2131745093, null), (Runnable) d32Var.a(2), false);
                                    I.k();
                                    if (!i5e.a(null).isEmpty()) {
                                        I.b(R.drawable.menu_views_recent, ii6.M0(2131742377, null), (Runnable) d32Var.a(8), false);
                                    }
                                    I.b(R.drawable.menu_browser_bookmarks, ii6.M0(2131742396, null), (Runnable) d32Var.a(7), false);
                                    I.b(R.drawable.msg_settings_old, ii6.M0(2131745129, null), (Runnable) d32Var.a(4), false);
                                }
                            }
                            I.p = new hxa(tuVar2, (byte) 23);
                            I.c0();
                            break;
                        }
                        break;
                    default:
                        tuVar2.W.setText("");
                        break;
                }
            }
        });
        xv9 c03 = eyb.c0(1090519039, 1, -1);
        this.T = c03;
        imageView3.setBackground(c03);
        imageView3.setContentDescription(ii6.M0(2131754834, "AccDescrMoreOptions"));
        u1Var2.addView(imageView3, j3f.o(54, 56));
        gu0 gu0Var = new gu0((Context) activity, (byte) 6);
        this.W = gu0Var;
        gu0Var.setVisibility(8);
        gu0Var.setAlpha(0.0f);
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setSingleLine(true);
        gu0Var.setHint(ii6.M0(2131745476, null));
        gu0Var.setBackgroundResource(0);
        gu0Var.setCursorWidth(1.5f);
        gu0Var.setGravity(sv7.w1);
        gu0Var.setClipToPadding(true);
        gu0Var.setPadding(bm.M(58.0f), 0, bm.M(112.0f), 0);
        gu0Var.setTranslationY(-bm.M(0.66f));
        gu0Var.setInputType(gu0Var.getInputType() | TLObject.FLAG_19);
        gu0Var.setImeOptions(33554435);
        gu0Var.setTextIsSelectable(false);
        final Object[] objArr5 = objArr == true ? 1 : 0;
        gu0Var.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: d8d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b2 = objArr5;
                tu tuVar2 = tuVar;
                switch (b2) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            bm.w1(tuVar2.W);
                            break;
                        }
                        break;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = tuVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(tuVar2.c0.getText().toString());
                            }
                            tuVar2.k(false);
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        gu0Var.addTextChangedListener(new k5d(tuVar, (byte) 2));
        frameLayout.addView(gu0Var, j3f.e(-1, -1, sv7.D1));
        gu0 gu0Var2 = new gu0((Context) activity, (byte) 7);
        this.c0 = gu0Var2;
        gu0Var2.setVisibility(8);
        gu0Var2.setAlpha(0.0f);
        gu0Var2.setTextSize(1, 15.66f);
        gu0Var2.setSingleLine(true);
        this.d0 = hoa.l0;
        gu0Var2.setHint(ii6.a0(null, null, 2131754344, z4a.a().a));
        gu0Var2.setBackgroundResource(0);
        gu0Var2.setCursorWidth(1.5f);
        gu0Var2.setGravity(sv7.w1);
        gu0Var2.setInputType(gu0Var2.getInputType() | TLObject.FLAG_19);
        gu0Var2.setImeOptions(33554434);
        gu0Var2.setTextIsSelectable(false);
        gu0Var2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: d8d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b2 = b;
                tu tuVar2 = tuVar;
                switch (b2) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            bm.w1(tuVar2.W);
                            break;
                        }
                        break;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = tuVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(tuVar2.c0.getText().toString());
                            }
                            tuVar2.k(false);
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        frameLayout2.addView(gu0Var2, j3f.d(-1, -1.0f, sv7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView4 = new ImageView(activity);
        this.K = imageView4;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_close_white);
        xv9 c04 = eyb.c0(1090519039, 1, -1);
        this.L = c04;
        imageView4.setBackground(c04);
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: c8d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                tu tuVar2 = tuVar;
                switch (b2) {
                    case 0:
                        if (tuVar2.getParent() instanceof ViewGroup) {
                            d32 d32Var = new d32(tuVar2, (byte) 13);
                            t06 I = t06.I((ViewGroup) tuVar2.getParent(), null, tuVar2.S);
                            I.s = (short) 0;
                            I.V(tuVar2.n0, tuVar2.o0);
                            I.d0(0.0f, -bm.M(52.0f));
                            I.j0 = sv7.d3;
                            int s = eyb.s(tuVar2.m0, eyb.p1(0.1f, tuVar2.n0));
                            I.E0 = Integer.valueOf(s);
                            int i2 = 0;
                            while (i2 < I.H.getChildCount()) {
                                View childAt = i2 == I.H.getChildCount() - 1 ? I.K : I.H.getChildAt(i2);
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                                        if (childAt2 instanceof c8) {
                                            ((c8) childAt2).setSelectorColor(s);
                                        }
                                    }
                                } else if (childAt instanceof c8) {
                                    ((c8) childAt).setSelectorColor(s);
                                }
                                i2++;
                            }
                            if (bm.B(tuVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = tuVar2.h0;
                            if (i4 == 0) {
                                I.b(R.drawable.msg_openin, ii6.M0(2131747438, null), (Runnable) d32Var.a(3), false);
                                I.b(R.drawable.msg_search, ii6.M0(2131745476, null), (Runnable) d32Var.a(1), false);
                                I.l(R.drawable.msg_share, ii6.M0(2131745093, null), (Runnable) d32Var.a(2), !tuVar2.r0);
                                I.b(R.drawable.msg_settings_old, ii6.M0(2131745129, null), (Runnable) d32Var.a(4), false);
                            } else {
                                if (i4 == 1) {
                                    if (!tuVar2.q0) {
                                        I.b(R.drawable.msg_openin, ii6.M0(2131747438, null), (Runnable) d32Var.a(3), false);
                                        I.k();
                                    }
                                    if (tuVar2.p0) {
                                        I.b(R.drawable.msg_arrow_forward, ii6.M0(2131742378, null), (Runnable) d32Var.a(9), false);
                                    }
                                    u8d instantViewLoader = tuVar2.getInstantViewLoader();
                                    if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                        I.b(R.drawable.menu_instant_view, ii6.M0(2131747430, null), (Runnable) d32Var.a(10), false);
                                        c8 B = I.B();
                                        B.setEnabled(instantViewLoader.b() != null);
                                        B.setAlpha(B.isEnabled() ? 1.0f : 0.5f);
                                        iwc iwcVar = new iwc(B, instantViewLoader, (byte) 29);
                                        instantViewLoader.m.add(iwcVar);
                                        I.p = new j8d(instantViewLoader, iwcVar, (byte) 2);
                                    }
                                    I.b(R.drawable.msg_reset, ii6.M0(2131745982, null), (Runnable) d32Var.a(5), false);
                                    I.b(R.drawable.msg_search, ii6.M0(2131745476, null), (Runnable) d32Var.a(1), false);
                                    I.b(R.drawable.msg_saved, ii6.M0(2131742399, null), (Runnable) d32Var.a(6), false);
                                    I.b(R.drawable.msg_share, ii6.M0(2131745093, null), (Runnable) d32Var.a(2), false);
                                    I.k();
                                    if (!i5e.a(null).isEmpty()) {
                                        I.b(R.drawable.menu_views_recent, ii6.M0(2131742377, null), (Runnable) d32Var.a(8), false);
                                    }
                                    I.b(R.drawable.menu_browser_bookmarks, ii6.M0(2131742396, null), (Runnable) d32Var.a(7), false);
                                    I.b(R.drawable.msg_settings_old, ii6.M0(2131745129, null), (Runnable) d32Var.a(4), false);
                                }
                            }
                            I.p = new hxa(tuVar2, (byte) 23);
                            I.c0();
                            break;
                        }
                        break;
                    default:
                        tuVar2.W.setText("");
                        break;
                }
            }
        });
        addView(imageView4, j3f.e(54, 56, 85));
        eb6 eb6Var = new eb6(activity);
        this.e0 = eb6Var;
        eb6Var.setPivotX(0.0f);
        eb6Var.setPivotY(bm.M(2.0f));
        addView(eb6Var, j3f.e(-1, 2, 87));
        setWillNotDraw(false);
        this.b[0] = new wg0(tuVar);
        this.b[1] = new wg0(tuVar);
        int i2 = eyb.yl;
        d(eyb.v0(null, i2, false), false);
        setMenuColors(eyb.v0(null, i2, false));
    }

    public final void a(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float max = Math.max(bm.M(0.66f), 1);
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
            paintArr3[1].setAlpha((int) ((1.0f - this.b0) * (1.0f - this.V) * alpha2 * 1.0f));
            canvas.drawRect(rectF, paintArr3[1]);
            paintArr3[1].setAlpha(alpha2);
            if (z) {
                rectF.set(0.0f, f4, width, f4 + max);
                int alpha3 = paintArr2[1].getAlpha();
                paintArr2[1].setAlpha((int) ((1.0f - this.b0) * alpha3 * 1.0f * f2));
                canvas.drawRect(rectF, paintArr2[1]);
                paintArr2[1].setAlpha(alpha3);
            }
        } else {
            f3 = 1.0f;
        }
        float f6 = this.c;
        if (f6 < f3) {
            int p1 = eyb.p1((f3 - f6) * f3, 1610612736);
            Paint paint = this.r;
            paint.setColor(p1);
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
        paintArr3[0].setAlpha((int) ((f3 - this.b0) * (f3 - this.V) * (f3 - Utilities.l(this.c * 4.0f)) * alpha5 * f3));
        canvas.drawRect(rectF, paintArr3[0]);
        paintArr3[0].setAlpha(alpha5);
        if (z) {
            rectF.set(width, f4, getWidth() + width, max + f4);
            int alpha6 = paintArr2[0].getAlpha();
            paintArr2[0].setAlpha((int) ((f3 - this.b0) * alpha6 * f3 * f2));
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
        float f = bm.B(i2) <= 0.721f ? 1.0f : 0.0f;
        int f2 = hp2.f(f, -16777216, -1);
        this.h[i].setColor(eyb.s(i2, eyb.p1(bm.U1(0.07f, 0.2f, f), f2)));
        this.n[i].setColor(eyb.s(i2, eyb.p1(bm.U1(0.14f, 0.24f, f), f2)));
        wg0[] wg0VarArr = this.b;
        ((io) wg0VarArr[i].d).u(f2);
        wg0VarArr[i].a = eyb.s(i2, eyb.p1(0.6f, f2));
        wg0 wg0Var = wg0VarArr[i];
        ((io) wg0Var.e).u(hp2.f(((gn) wg0VarArr[i].f).c, wg0Var.a, eyb.v0(null, eyb.k7, false)));
        invalidate();
    }

    public final void c(final int i, float f, boolean z) {
        boolean[] zArr = this.e;
        if (zArr[2] && this.j0 == i) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimator = this.l0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.j0;
            this.i0 = i2;
            final float f2 = bm.B(i2) <= 0.721f ? 1.0f : 0.0f;
            final float f3 = bm.B(i) > 0.721f ? 0.0f : 1.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.l0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b8d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    g8d g8dVar = g8d.this;
                    g8dVar.c(hp2.f(floatValue, g8dVar.i0, i), bm.U1(f2, f3, floatValue), false);
                }
            });
            this.l0.addListener(new dk4(this, i, f3, (byte) 2));
            this.l0.start();
            return;
        }
        zArr[2] = true;
        if (f < 0.0f) {
            f = bm.B(i) <= 0.721f ? 1.0f : 0.0f;
        }
        int f4 = hp2.f(f, -16777216, -1);
        this.x = f4;
        eyb.p1(0.55f, f4);
        this.j0 = i;
        this.y = hp2.f(f, -1, -16777216);
        int f5 = hp2.f(1.0f - f, -1, -16777216);
        this.E = f5;
        int i3 = this.y;
        o oVar = ((tu) this).C0;
        ib ibVar = oVar.j0;
        if (ibVar != null) {
            ibVar.c(i3, f5);
        }
        this.s.setColor(this.y);
        this.w.setColor(eyb.s(this.y, eyb.p1(bm.U1(0.07f, 0.2f, f), this.x)));
        int p1 = eyb.p1(0.6f, this.E);
        gu0 gu0Var = this.c0;
        gu0Var.setHintTextColor(p1);
        gu0Var.setTextColor(this.E);
        gu0Var.setCursorColor(this.E);
        gu0Var.setHandlesColor(this.E);
        this.e0.setProgressColor(eyb.v0(null, eyb.Al, false));
        int f6 = hp2.f(this.b0, this.x, this.E);
        pe0 pe0Var = this.N;
        pe0Var.a(f6);
        pe0Var.b(hp2.f(this.b0, this.x, this.E));
        int i4 = this.x;
        e8d e8dVar = this.Q;
        e8dVar.b.setColor(i4);
        e8dVar.invalidateSelf();
        int i5 = this.x;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.S.setColorFilter(new PorterDuffColorFilter(i5, mode));
        this.P.setColorFilter(new PorterDuffColorFilter(this.x, mode));
        this.K.setColorFilter(new PorterDuffColorFilter(this.x, mode));
        int s = eyb.s(i, eyb.p1(0.22f, this.x));
        this.k0 = s;
        eyb.F1(this.O, s, true);
        eyb.F1(this.R, this.k0, true);
        eyb.F1(this.T, this.k0, true);
        eyb.F1(this.L, this.k0, true);
        int p12 = eyb.p1(0.6f, this.x);
        gu0 gu0Var2 = this.W;
        gu0Var2.setHintTextColor(p12);
        gu0Var2.setTextColor(this.x);
        gu0Var2.setCursorColor(this.x);
        gu0Var2.setHandlesColor(this.x);
        px pxVar = oVar.L;
        if (pxVar != null) {
            pxVar.u();
        }
        invalidate();
    }

    public final void d(int i, boolean z) {
        c(i, -1.0f, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a((this.f0 ? bm.m : 0) + this.G, 1.0f, canvas, this.t0);
        float right = this.I.getRight();
        float left = this.J.getLeft();
        boolean z = this.f0;
        float f = z ? bm.m : 0;
        float f2 = (z ? bm.m : 0) + this.G;
        float f3 = this.c;
        wg0[] wg0VarArr = this.b;
        if (f3 < 1.0f) {
            canvas.save();
            float width = (getWidth() * this.c) - (Utilities.l(this.c * 2.0f) * bm.M(30.0f));
            canvas.translate(right + width, f);
            wg0VarArr[0].a(canvas, (left - right) - width, f2 - f, (1.0f - this.V) * (1.0f - this.c));
            canvas.restore();
        }
        if (this.c > 0.0f) {
            float width2 = getWidth() * this.c;
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, width2, getHeight());
            canvas.translate(right, f);
            canvas.translate((1.0f - this.c) * bm.M(-12.0f), 0.0f);
            float U1 = bm.U1(1.0f, 0.5f, 1.0f - this.c);
            float f4 = f2 - f;
            canvas.scale(U1, U1, 0.0f, f4 / 2.0f);
            wg0VarArr[1].a(canvas, left - right, f4, (1.0f - this.b0) * (1.0f - this.V) * this.c);
            canvas.restore();
        }
        float f5 = this.b0;
        RectF rectF = this.a;
        if (f5 > 0.0f) {
            Paint paint = this.s;
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * this.b0));
            canvas.drawRect(0.0f, 0.0f, getWidth(), (this.f0 ? bm.m : 0) + this.G, paint);
            paint.setAlpha(alpha);
            float f6 = (f + f2) / 2.0f;
            float M = bm.M(42.0f) / 2.0f;
            rectF.set(bm.M(6.0f), f6 - M, bm.U1(left, getWidth() - bm.M(6.0f), this.b0), f6 + M);
            Paint paint2 = this.w;
            int alpha2 = paint2.getAlpha();
            paint2.setAlpha((int) (alpha2 * this.b0));
            canvas.drawRoundRect(rectF, bm.M(50.0f), bm.M(50.0f), paint2);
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
        uw0 webView;
        int action = motionEvent.getAction();
        a8d a8dVar = this.A0;
        if (action == 0) {
            this.B0 = false;
            bm.r(a8dVar);
            if (motionEvent.getX() > this.I.getRight() && motionEvent.getX() < this.J.getLeft() && !this.U && !this.a0) {
                this.y0 = motionEvent.getX();
                motionEvent.getY();
                this.z0 = System.currentTimeMillis();
                bm.g3(a8dVar, (long) (ViewConfiguration.getLongPressTimeout() * 0.8f));
            }
        } else if (motionEvent.getAction() == 2 && System.currentTimeMillis() - this.z0 > ViewConfiguration.getLongPressTimeout() * 0.8f) {
            bm.r(a8dVar);
            this.B0 = true;
            float x = (motionEvent.getX() - this.y0) / (getWidth() * 0.8f);
            m mVar = ((tu) this).C0.v0[0];
            float l = Utilities.l(mVar.getProgress() + x);
            if (!mVar.b() && mVar.e() && (webView = mVar.f.getWebView()) != null) {
                webView.setScrollProgress(l);
                mVar.M.d0();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bm.r(a8dVar);
            this.z0 = 0L;
        }
        this.y0 = motionEvent.getX();
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i, boolean z) {
        wg0 wg0Var = this.b[i];
        if (wg0Var.b != z) {
            wg0Var.b = z;
            ((gn) wg0Var.f).e(true, z ? 1.0f : 0.0f);
            invalidate();
        }
    }

    public final void f(int i, String str) {
        wg0[] wg0VarArr = this.b;
        CharSequence charSequence = ((io) wg0VarArr[i].e).i;
        if (charSequence == null || !TextUtils.equals(charSequence.toString(), str)) {
            ((io) wg0VarArr[i].e).t(ry3.m(str, ((io) wg0VarArr[i].e).a.getFontMetricsInt(), false, null, 0), false, true);
        }
    }

    public final void g(int i, String str, boolean z) {
        wg0[] wg0VarArr = this.b;
        CharSequence charSequence = ((io) wg0VarArr[i].d).i;
        if (charSequence == null || !TextUtils.equals(charSequence.toString(), str)) {
            ((io) wg0VarArr[i].d).t(ry3.m(str, ((io) wg0VarArr[i].d).a.getFontMetricsInt(), false, null, 0), z, true);
        }
    }

    public int getBackgroundColor() {
        return this.j0;
    }

    public u8d getInstantViewLoader() {
        return null;
    }

    public int getTextColor() {
        return this.x;
    }

    public String getTitle() {
        CharSequence charSequence = ((io) this.b[0].d).i;
        return charSequence == null ? "" : charSequence.toString();
    }

    public final void h(boolean z) {
        if (this.U == z) {
            return;
        }
        ValueAnimator valueAnimator = this.u0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.U = z;
        gu0 gu0Var = this.W;
        boolean z2 = false;
        gu0Var.setVisibility(0);
        this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, z ? 1.0f : 0.0f);
        this.u0 = ofFloat;
        ofFloat.addUpdateListener(new h4d(this, (byte) 3));
        this.u0.addListener(new iaa((byte) 16, this, z));
        this.u0.setInterpolator(f73.h);
        this.u0.setDuration(320L);
        this.u0.start();
        boolean z3 = !z;
        bm.S3(this.P, z3, true);
        bm.S3(this.S, z3, true);
        if (gu0Var.length() > 0 && this.U) {
            z2 = true;
        }
        bm.S3(this.K, z2, true);
    }

    public final void i() {
        wg0[] wg0VarArr = this.b;
        wg0 wg0Var = wg0VarArr[0];
        wg0VarArr[0] = wg0VarArr[1];
        wg0VarArr[1] = wg0Var;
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + (this.f0 ? bm.m : 0), TLObject.FLAG_30));
    }

    public void setBackButton(boolean z) {
        this.v0 = z;
        if (this.U || this.a0) {
            return;
        }
        this.N.c(true, z ? 0.0f : 1.0f);
    }

    public void setBackButtonCached(boolean z) {
        this.v0 = z;
    }

    public void setHasForward(boolean z) {
        this.p0 = z;
    }

    public void setHeight(int i) {
        if (this.G != i) {
            this.G = i;
            float pow = (float) Math.pow(i / bm.M(56.0f), 0.5d);
            this.H = pow;
            u1 u1Var = this.I;
            u1Var.setScaleX(pow);
            u1Var.setScaleY(this.H);
            u1Var.setTranslationX((1.0f - this.H) * bm.M(42.0f));
            u1Var.setTranslationY((1.0f - this.H) * bm.M(-12.0f));
            float f = this.H;
            u1 u1Var2 = this.J;
            u1Var2.setScaleX(f);
            u1Var2.setScaleY(this.H);
            u1Var2.setTranslationX((1.0f - this.H) * (-bm.M(42.0f)));
            u1Var2.setTranslationY((1.0f - this.H) * bm.M(-12.0f));
            this.e0.setTranslationY(this.G - bm.M(56.0f));
            invalidate();
        }
    }

    public void setIsLocal(boolean z) {
        this.r0 = z;
    }

    public void setIsTonsite(boolean z) {
        this.q0 = z;
    }

    public void setMenuColors(int i) {
        boolean z = ord.c(ord.b(i))[0] < 0.5d;
        this.m0 = z ? -16777216 : -1;
        int i2 = z ? -1 : -16777216;
        this.n0 = i2;
        this.o0 = eyb.p1(0.6f, i2);
    }

    public void setMenuListener(zmc zmcVar) {
        this.g0 = zmcVar;
    }

    public void setMenuType(int i) {
        if (this.h0 != i) {
            this.h0 = i;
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
