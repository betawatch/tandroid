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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class t3d extends FrameLayout {
    public final m3d A0;
    public boolean B0;
    public int E;
    public final TextPaint F;
    public int G;
    public float H;
    public final u1 I;
    public final u1 J;
    public final ImageView K;
    public final eg0 L;
    public final ImageView M;
    public final de0 N;
    public final eg0 O;
    public final ImageView P;
    public final q3d Q;
    public final eg0 R;
    public final ImageView S;
    public final eg0 T;
    public boolean U;
    public float V;
    public final vt0 W;
    public final RectF a;
    public boolean a0;
    public final lg0[] b;
    public float b0;
    public float c;
    public final vt0 c0;
    public final float[] d;
    public int d0;
    public final boolean[] e;
    public final k86 e0;
    public final Paint[] f;
    public boolean f0;
    public pic g0;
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
    public final no3 s0;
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
    public t3d(Activity activity) {
        super(activity);
        this.a = new RectF();
        this.b = new lg0[2];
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
        this.G = ol.M(56.0f);
        this.H = 1.0f;
        this.V = 0.0f;
        this.b0 = 0.0f;
        this.h0 = -1;
        this.s0 = new no3((byte) 8);
        final iu iuVar = (iu) this;
        this.A0 = new m3d(iuVar, b);
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        this.B0 = false;
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(18.33f));
        for (int i = 0; i < 2; i++) {
            this.f[i] = new Paint(1);
            this.h[i] = new Paint(1);
            this.n[i] = new Paint(1);
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        addView(frameLayout, sye.e(-1, 56, 87));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        addView(frameLayout2, sye.e(-1, 56, 87));
        u1 u1Var = new u1((byte) 12, activity, z);
        this.I = u1Var;
        u1Var.setOrientation(0);
        addView(u1Var, sye.e(-2, 56, 83));
        ImageView imageView = new ImageView(activity);
        this.M = imageView;
        imageView.setContentDescription(of6.M0(2131754874, null));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        de0 de0Var = new de0(false);
        this.N = de0Var;
        de0Var.k = 200.0f;
        de0Var.c(false, 1.0f);
        imageView.setImageDrawable(de0Var);
        eg0 f0 = wtb.f0(1090519039, 1, -1);
        this.O = f0;
        imageView.setBackground(f0);
        u1Var.addView(imageView, sye.o(54, 56));
        u1 u1Var2 = new u1((byte) 13, activity, objArr4 == true ? 1 : 0);
        this.J = u1Var2;
        u1Var2.setOrientation(0);
        addView(u1Var2, sye.e(-2, 56, 85));
        ImageView imageView2 = new ImageView(activity);
        this.P = imageView2;
        imageView2.setScaleType(scaleType);
        q3d q3dVar = new q3d(iuVar);
        this.Q = q3dVar;
        imageView2.setImageDrawable(q3dVar);
        q3dVar.a();
        eg0 f02 = wtb.f0(1090519039, 1, -1);
        this.R = f02;
        imageView2.setBackground(f02);
        u1Var2.addView(imageView2, sye.o(54, 56));
        ImageView imageView3 = new ImageView(activity);
        this.S = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_other);
        imageView3.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.SRC_IN));
        final Object[] objArr5 = objArr3 == true ? 1 : 0;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: o3d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr5;
                iu iuVar2 = iuVar;
                switch (b2) {
                    case 0:
                        if (iuVar2.getParent() instanceof ViewGroup) {
                            y22 y22Var = new y22(iuVar2, (byte) 12);
                            by5 I = by5.I((ViewGroup) iuVar2.getParent(), null, iuVar2.S);
                            I.s = (short) 0;
                            I.V(iuVar2.n0, iuVar2.o0);
                            I.d0(0.0f, -ol.M(52.0f));
                            I.d0 = ds7.d3;
                            int v = wtb.v(iuVar2.m0, wtb.p1(0.1f, iuVar2.n0));
                            I.w0 = Integer.valueOf(v);
                            int i2 = 0;
                            while (i2 < I.F.getChildCount()) {
                                View childAt = i2 == I.F.getChildCount() - 1 ? I.I : I.F.getChildAt(i2);
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                                        if (childAt2 instanceof a8) {
                                            ((a8) childAt2).setSelectorColor(v);
                                        }
                                    }
                                } else if (childAt instanceof a8) {
                                    ((a8) childAt).setSelectorColor(v);
                                }
                                i2++;
                            }
                            if (ol.B(iuVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = iuVar2.h0;
                            if (i4 == 0) {
                                I.b(R.drawable.msg_openin, of6.M0(2131747510, null), (Runnable) y22Var.a(3), false);
                                I.b(R.drawable.msg_search, of6.M0(2131745551, null), (Runnable) y22Var.a(1), false);
                                I.l(R.drawable.msg_share, of6.M0(2131745174, null), (Runnable) y22Var.a(2), !iuVar2.r0);
                                I.b(R.drawable.msg_settings_old, of6.M0(2131745210, null), (Runnable) y22Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!iuVar2.q0) {
                                    I.b(R.drawable.msg_openin, of6.M0(2131747510, null), (Runnable) y22Var.a(3), false);
                                    I.k();
                                }
                                if (iuVar2.p0) {
                                    I.b(R.drawable.msg_arrow_forward, of6.M0(2131742465, null), (Runnable) y22Var.a(9), false);
                                }
                                g4d instantViewLoader = iuVar2.getInstantViewLoader();
                                byte b3 = 7;
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    byte b4 = 10;
                                    I.b(R.drawable.menu_instant_view, of6.M0(2131747502, null), (Runnable) y22Var.a(10), false);
                                    a8 B = I.B();
                                    B.setEnabled(instantViewLoader.b() != null);
                                    B.setAlpha(B.isEnabled() ? 1.0f : 0.5f);
                                    pzc pzcVar = new pzc(B, instantViewLoader, b3);
                                    instantViewLoader.m.add(pzcVar);
                                    I.p = new pzc(instantViewLoader, pzcVar, b4);
                                }
                                I.b(R.drawable.msg_reset, of6.M0(2131746054, null), (Runnable) y22Var.a(5), false);
                                I.b(R.drawable.msg_search, of6.M0(2131745551, null), (Runnable) y22Var.a(1), false);
                                I.b(R.drawable.msg_saved, of6.M0(2131742486, null), (Runnable) y22Var.a(6), false);
                                I.b(R.drawable.msg_share, of6.M0(2131745174, null), (Runnable) y22Var.a(2), false);
                                I.k();
                                if (!x0e.a(null).isEmpty()) {
                                    I.b(R.drawable.menu_views_recent, of6.M0(2131742464, null), (Runnable) y22Var.a(8), false);
                                }
                                I.b(R.drawable.menu_browser_bookmarks, of6.M0(2131742483, null), (Runnable) y22Var.a(7), false);
                                I.b(R.drawable.msg_settings_old, of6.M0(2131745210, null), (Runnable) y22Var.a(4), false);
                            }
                            I.p = new gya(iuVar2);
                            I.c0();
                            break;
                        }
                        break;
                    default:
                        iuVar2.W.setText("");
                        break;
                }
            }
        });
        eg0 f03 = wtb.f0(1090519039, 1, -1);
        this.T = f03;
        imageView3.setBackground(f03);
        imageView3.setContentDescription(of6.M0(2131754834, "AccDescrMoreOptions"));
        u1Var2.addView(imageView3, sye.o(54, 56));
        vt0 vt0Var = new vt0((Context) activity, (byte) 6);
        this.W = vt0Var;
        vt0Var.setVisibility(8);
        vt0Var.setAlpha(0.0f);
        vt0Var.setTextSize(1, 18.0f);
        vt0Var.setSingleLine(true);
        vt0Var.setHint(of6.M0(2131745551, null));
        vt0Var.setBackgroundResource(0);
        vt0Var.setCursorWidth(1.5f);
        vt0Var.setGravity(ds7.w1);
        vt0Var.setClipToPadding(true);
        vt0Var.setPadding(ol.M(58.0f), 0, ol.M(112.0f), 0);
        vt0Var.setTranslationY(-ol.M(0.66f));
        vt0Var.setInputType(vt0Var.getInputType() | TLObject.FLAG_19);
        vt0Var.setImeOptions(33554435);
        vt0Var.setTextIsSelectable(false);
        final Object[] objArr6 = objArr2 == true ? 1 : 0;
        vt0Var.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p3d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b2 = objArr6;
                iu iuVar2 = iuVar;
                switch (b2) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            ol.u1(iuVar2.W);
                            break;
                        }
                        break;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = iuVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(iuVar2.c0.getText().toString());
                            }
                            iuVar2.k(false);
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        vt0Var.addTextChangedListener(new r3d(iuVar, objArr == true ? 1 : 0));
        frameLayout.addView(vt0Var, sye.e(-1, -1, ds7.D1));
        vt0 vt0Var2 = new vt0((Context) activity, (byte) 7);
        this.c0 = vt0Var2;
        vt0Var2.setVisibility(8);
        vt0Var2.setAlpha(0.0f);
        vt0Var2.setTextSize(1, 15.66f);
        vt0Var2.setSingleLine(true);
        this.d0 = lka.l0;
        vt0Var2.setHint(of6.a0(null, null, 2131754344, l1a.a().a));
        vt0Var2.setBackgroundResource(0);
        vt0Var2.setCursorWidth(1.5f);
        vt0Var2.setGravity(ds7.w1);
        vt0Var2.setInputType(vt0Var2.getInputType() | TLObject.FLAG_19);
        vt0Var2.setImeOptions(33554434);
        vt0Var2.setTextIsSelectable(false);
        vt0Var2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p3d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                byte b2 = b;
                iu iuVar2 = iuVar;
                switch (b2) {
                    case 0:
                        if (keyEvent != null && ((keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 84) || (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66))) {
                            ol.u1(iuVar2.W);
                            break;
                        }
                        break;
                    default:
                        if (i2 == 2) {
                            y0 y0Var = iuVar2.w0;
                            if (y0Var != null) {
                                y0Var.a(iuVar2.c0.getText().toString());
                            }
                            iuVar2.k(false);
                            break;
                        }
                        break;
                }
                return false;
            }
        });
        frameLayout2.addView(vt0Var2, sye.d(-1, -1.0f, ds7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView4 = new ImageView(activity);
        this.K = imageView4;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_close_white);
        eg0 f04 = wtb.f0(1090519039, 1, -1);
        this.L = f04;
        imageView4.setBackground(f04);
        imageView4.setVisibility(8);
        imageView4.setAlpha(0.0f);
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: o3d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                iu iuVar2 = iuVar;
                switch (b2) {
                    case 0:
                        if (iuVar2.getParent() instanceof ViewGroup) {
                            y22 y22Var = new y22(iuVar2, (byte) 12);
                            by5 I = by5.I((ViewGroup) iuVar2.getParent(), null, iuVar2.S);
                            I.s = (short) 0;
                            I.V(iuVar2.n0, iuVar2.o0);
                            I.d0(0.0f, -ol.M(52.0f));
                            I.d0 = ds7.d3;
                            int v = wtb.v(iuVar2.m0, wtb.p1(0.1f, iuVar2.n0));
                            I.w0 = Integer.valueOf(v);
                            int i2 = 0;
                            while (i2 < I.F.getChildCount()) {
                                View childAt = i2 == I.F.getChildCount() - 1 ? I.I : I.F.getChildAt(i2);
                                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                                        if (childAt2 instanceof a8) {
                                            ((a8) childAt2).setSelectorColor(v);
                                        }
                                    }
                                } else if (childAt instanceof a8) {
                                    ((a8) childAt).setSelectorColor(v);
                                }
                                i2++;
                            }
                            if (ol.B(iuVar2.m0) > 0.721f) {
                                I.S(-1);
                                I.W(-986896);
                            } else {
                                I.S(-14737633);
                                I.W(-15592942);
                            }
                            int i4 = iuVar2.h0;
                            if (i4 == 0) {
                                I.b(R.drawable.msg_openin, of6.M0(2131747510, null), (Runnable) y22Var.a(3), false);
                                I.b(R.drawable.msg_search, of6.M0(2131745551, null), (Runnable) y22Var.a(1), false);
                                I.l(R.drawable.msg_share, of6.M0(2131745174, null), (Runnable) y22Var.a(2), !iuVar2.r0);
                                I.b(R.drawable.msg_settings_old, of6.M0(2131745210, null), (Runnable) y22Var.a(4), false);
                            } else if (i4 == 1) {
                                if (!iuVar2.q0) {
                                    I.b(R.drawable.msg_openin, of6.M0(2131747510, null), (Runnable) y22Var.a(3), false);
                                    I.k();
                                }
                                if (iuVar2.p0) {
                                    I.b(R.drawable.msg_arrow_forward, of6.M0(2131742465, null), (Runnable) y22Var.a(9), false);
                                }
                                g4d instantViewLoader = iuVar2.getInstantViewLoader();
                                byte b3 = 7;
                                if (instantViewLoader != null && (((!instantViewLoader.g || !instantViewLoader.i) && instantViewLoader.h == null && instantViewLoader.j == null && !instantViewLoader.c) || instantViewLoader.b() != null)) {
                                    byte b4 = 10;
                                    I.b(R.drawable.menu_instant_view, of6.M0(2131747502, null), (Runnable) y22Var.a(10), false);
                                    a8 B = I.B();
                                    B.setEnabled(instantViewLoader.b() != null);
                                    B.setAlpha(B.isEnabled() ? 1.0f : 0.5f);
                                    pzc pzcVar = new pzc(B, instantViewLoader, b3);
                                    instantViewLoader.m.add(pzcVar);
                                    I.p = new pzc(instantViewLoader, pzcVar, b4);
                                }
                                I.b(R.drawable.msg_reset, of6.M0(2131746054, null), (Runnable) y22Var.a(5), false);
                                I.b(R.drawable.msg_search, of6.M0(2131745551, null), (Runnable) y22Var.a(1), false);
                                I.b(R.drawable.msg_saved, of6.M0(2131742486, null), (Runnable) y22Var.a(6), false);
                                I.b(R.drawable.msg_share, of6.M0(2131745174, null), (Runnable) y22Var.a(2), false);
                                I.k();
                                if (!x0e.a(null).isEmpty()) {
                                    I.b(R.drawable.menu_views_recent, of6.M0(2131742464, null), (Runnable) y22Var.a(8), false);
                                }
                                I.b(R.drawable.menu_browser_bookmarks, of6.M0(2131742483, null), (Runnable) y22Var.a(7), false);
                                I.b(R.drawable.msg_settings_old, of6.M0(2131745210, null), (Runnable) y22Var.a(4), false);
                            }
                            I.p = new gya(iuVar2);
                            I.c0();
                            break;
                        }
                        break;
                    default:
                        iuVar2.W.setText("");
                        break;
                }
            }
        });
        addView(imageView4, sye.e(54, 56, 85));
        k86 k86Var = new k86(activity);
        this.e0 = k86Var;
        k86Var.setPivotX(0.0f);
        k86Var.setPivotY(ol.M(2.0f));
        addView(k86Var, sye.e(-1, 2, 87));
        setWillNotDraw(false);
        this.b[0] = new lg0(iuVar);
        this.b[1] = new lg0(iuVar);
        int i2 = wtb.Gl;
        d(wtb.w0(null, i2, false), false);
        setMenuColors(wtb.w0(null, i2, false));
    }

    public final void a(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float max = Math.max(ol.M(0.66f), 1);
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
            int p1 = wtb.p1((f3 - f6) * f3, 1610612736);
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
        float f = ol.B(i2) <= 0.721f ? 1.0f : 0.0f;
        int f2 = lo2.f(f, -16777216, -1);
        this.h[i].setColor(wtb.v(i2, wtb.p1(ol.S1(0.07f, 0.2f, f), f2)));
        this.n[i].setColor(wtb.v(i2, wtb.p1(ol.S1(0.14f, 0.24f, f), f2)));
        lg0[] lg0VarArr = this.b;
        ((tn) lg0VarArr[i].d).u(f2);
        lg0VarArr[i].a = wtb.v(i2, wtb.p1(0.6f, f2));
        lg0 lg0Var = lg0VarArr[i];
        ((tn) lg0Var.e).u(lo2.f(((tm) lg0VarArr[i].f).c, lg0Var.a, wtb.w0(null, wtb.q7, false)));
        invalidate();
    }

    public final void c(final int i, float f, boolean z) {
        boolean[] zArr = this.e;
        byte b = 2;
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
            final float f2 = ol.B(i2) <= 0.721f ? 1.0f : 0.0f;
            final float f3 = ol.B(i) > 0.721f ? 0.0f : 1.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.l0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n3d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    t3d t3dVar = t3d.this;
                    t3dVar.c(lo2.f(floatValue, t3dVar.i0, i), ol.S1(f2, f3, floatValue), false);
                }
            });
            this.l0.addListener(new wi4(this, i, f3, b));
            this.l0.start();
            return;
        }
        zArr[2] = true;
        if (f < 0.0f) {
            f = ol.B(i) <= 0.721f ? 1.0f : 0.0f;
        }
        int f4 = lo2.f(f, -16777216, -1);
        this.x = f4;
        wtb.p1(0.55f, f4);
        this.j0 = i;
        this.y = lo2.f(f, -1, -16777216);
        int f5 = lo2.f(1.0f - f, -1, -16777216);
        this.E = f5;
        int i3 = this.y;
        o oVar = ((iu) this).C0;
        fb fbVar = oVar.j0;
        if (fbVar != null) {
            fbVar.c(i3, f5);
        }
        this.s.setColor(this.y);
        this.w.setColor(wtb.v(this.y, wtb.p1(ol.S1(0.07f, 0.2f, f), this.x)));
        int p1 = wtb.p1(0.6f, this.E);
        vt0 vt0Var = this.c0;
        vt0Var.setHintTextColor(p1);
        vt0Var.setTextColor(this.E);
        vt0Var.setCursorColor(this.E);
        vt0Var.setHandlesColor(this.E);
        this.e0.setProgressColor(wtb.w0(null, wtb.Il, false));
        int f6 = lo2.f(this.b0, this.x, this.E);
        de0 de0Var = this.N;
        de0Var.a(f6);
        de0Var.b(lo2.f(this.b0, this.x, this.E));
        int i4 = this.x;
        q3d q3dVar = this.Q;
        q3dVar.b.setColor(i4);
        q3dVar.invalidateSelf();
        int i5 = this.x;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.S.setColorFilter(new PorterDuffColorFilter(i5, mode));
        this.P.setColorFilter(new PorterDuffColorFilter(this.x, mode));
        this.K.setColorFilter(new PorterDuffColorFilter(this.x, mode));
        int v = wtb.v(i, wtb.p1(0.22f, this.x));
        this.k0 = v;
        wtb.F1(this.O, v, true);
        wtb.F1(this.R, this.k0, true);
        wtb.F1(this.T, this.k0, true);
        wtb.F1(this.L, this.k0, true);
        int p12 = wtb.p1(0.6f, this.x);
        vt0 vt0Var2 = this.W;
        vt0Var2.setHintTextColor(p12);
        vt0Var2.setTextColor(this.x);
        vt0Var2.setCursorColor(this.x);
        vt0Var2.setHandlesColor(this.x);
        ex exVar = oVar.L;
        if (exVar != null) {
            exVar.u();
        }
        invalidate();
    }

    public final void d(int i, boolean z) {
        c(i, -1.0f, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a((this.f0 ? ol.m : 0) + this.G, 1.0f, canvas, this.t0);
        float right = this.I.getRight();
        float left = this.J.getLeft();
        boolean z = this.f0;
        float f = z ? ol.m : 0;
        float f2 = (z ? ol.m : 0) + this.G;
        float f3 = this.c;
        lg0[] lg0VarArr = this.b;
        if (f3 < 1.0f) {
            canvas.save();
            float width = (getWidth() * this.c) - (Utilities.l(this.c * 2.0f) * ol.M(30.0f));
            canvas.translate(right + width, f);
            lg0VarArr[0].a(canvas, (left - right) - width, f2 - f, (1.0f - this.V) * (1.0f - this.c));
            canvas.restore();
        }
        if (this.c > 0.0f) {
            float width2 = getWidth() * this.c;
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, width2, getHeight());
            canvas.translate(right, f);
            canvas.translate((1.0f - this.c) * ol.M(-12.0f), 0.0f);
            float S1 = ol.S1(1.0f, 0.5f, 1.0f - this.c);
            float f4 = f2 - f;
            canvas.scale(S1, S1, 0.0f, f4 / 2.0f);
            lg0VarArr[1].a(canvas, left - right, f4, (1.0f - this.b0) * (1.0f - this.V) * this.c);
            canvas.restore();
        }
        float f5 = this.b0;
        RectF rectF = this.a;
        if (f5 > 0.0f) {
            Paint paint = this.s;
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * this.b0));
            canvas.drawRect(0.0f, 0.0f, getWidth(), (this.f0 ? ol.m : 0) + this.G, paint);
            paint.setAlpha(alpha);
            float f6 = (f + f2) / 2.0f;
            float M = ol.M(42.0f) / 2.0f;
            rectF.set(ol.M(6.0f), f6 - M, ol.S1(left, getWidth() - ol.M(6.0f), this.b0), f6 + M);
            Paint paint2 = this.w;
            int alpha2 = paint2.getAlpha();
            paint2.setAlpha((int) (alpha2 * this.b0));
            canvas.drawRoundRect(rectF, ol.M(50.0f), ol.M(50.0f), paint2);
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
        kw0 webView;
        int action = motionEvent.getAction();
        m3d m3dVar = this.A0;
        if (action == 0) {
            this.B0 = false;
            ol.r(m3dVar);
            if (motionEvent.getX() > this.I.getRight() && motionEvent.getX() < this.J.getLeft() && !this.U && !this.a0) {
                this.y0 = motionEvent.getX();
                motionEvent.getY();
                this.z0 = System.currentTimeMillis();
                ol.e3(m3dVar, (long) (ViewConfiguration.getLongPressTimeout() * 0.8f));
            }
        } else if (motionEvent.getAction() == 2 && System.currentTimeMillis() - this.z0 > ViewConfiguration.getLongPressTimeout() * 0.8f) {
            ol.r(m3dVar);
            this.B0 = true;
            float x = (motionEvent.getX() - this.y0) / (getWidth() * 0.8f);
            m mVar = ((iu) this).C0.v0[0];
            float l = Utilities.l(mVar.getProgress() + x);
            if (!mVar.b() && mVar.e() && (webView = mVar.f.getWebView()) != null) {
                webView.setScrollProgress(l);
                mVar.M.d0();
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ol.r(m3dVar);
            this.z0 = 0L;
        }
        this.y0 = motionEvent.getX();
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i, boolean z) {
        lg0 lg0Var = this.b[i];
        if (lg0Var.b != z) {
            lg0Var.b = z;
            ((tm) lg0Var.f).e(true, z ? 1.0f : 0.0f);
            invalidate();
        }
    }

    public final void f(int i, String str) {
        lg0[] lg0VarArr = this.b;
        CharSequence charSequence = ((tn) lg0VarArr[i].e).i;
        if (charSequence == null || !TextUtils.equals(charSequence.toString(), str)) {
            ((tn) lg0VarArr[i].e).t(sx3.m(str, ((tn) lg0VarArr[i].e).a.getFontMetricsInt(), false, null, 0), false, true);
        }
    }

    public final void g(int i, String str, boolean z) {
        lg0[] lg0VarArr = this.b;
        CharSequence charSequence = ((tn) lg0VarArr[i].d).i;
        if (charSequence == null || !TextUtils.equals(charSequence.toString(), str)) {
            ((tn) lg0VarArr[i].d).t(sx3.m(str, ((tn) lg0VarArr[i].d).a.getFontMetricsInt(), false, null, 0), z, true);
        }
    }

    public int getBackgroundColor() {
        return this.j0;
    }

    public g4d getInstantViewLoader() {
        return null;
    }

    public int getTextColor() {
        return this.x;
    }

    public String getTitle() {
        CharSequence charSequence = ((tn) this.b[0].d).i;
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
        vt0 vt0Var = this.W;
        boolean z2 = false;
        vt0Var.setVisibility(0);
        this.N.c(true, (this.v0 || z) ? 0.0f : 1.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V, z ? 1.0f : 0.0f);
        this.u0 = ofFloat;
        ofFloat.addUpdateListener(new s2c(this, (byte) 24));
        this.u0.addListener(new s6a((byte) 17, this, z));
        this.u0.setInterpolator(j63.h);
        this.u0.setDuration(320L);
        this.u0.start();
        boolean z3 = !z;
        ol.Q3(this.P, z3, true);
        ol.Q3(this.S, z3, true);
        if (vt0Var.length() > 0 && this.U) {
            z2 = true;
        }
        ol.Q3(this.K, z2, true);
    }

    public final void i() {
        lg0[] lg0VarArr = this.b;
        lg0 lg0Var = lg0VarArr[0];
        lg0VarArr[0] = lg0VarArr[1];
        lg0VarArr[1] = lg0Var;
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
        super.onMeasure(i, np8.E(56.0f, this.f0 ? ol.m : 0, TLObject.FLAG_30));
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
            float pow = (float) Math.pow(i / ol.M(56.0f), 0.5d);
            this.H = pow;
            u1 u1Var = this.I;
            u1Var.setScaleX(pow);
            u1Var.setScaleY(this.H);
            u1Var.setTranslationX((1.0f - this.H) * ol.M(42.0f));
            u1Var.setTranslationY((1.0f - this.H) * ol.M(-12.0f));
            float f = this.H;
            u1 u1Var2 = this.J;
            u1Var2.setScaleX(f);
            u1Var2.setScaleY(this.H);
            u1Var2.setTranslationX((1.0f - this.H) * (-ol.M(42.0f)));
            u1Var2.setTranslationY((1.0f - this.H) * ol.M(-12.0f));
            this.e0.setTranslationY(this.G - ol.M(56.0f));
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
        boolean z = dnd.c(dnd.b(i))[0] < 0.5d;
        this.m0 = z ? -16777216 : -1;
        int i2 = z ? -1 : -16777216;
        this.n0 = i2;
        this.o0 = wtb.p1(0.6f, i2);
    }

    public void setMenuListener(pic picVar) {
        this.g0 = picVar;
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
