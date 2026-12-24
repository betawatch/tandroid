// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pia extends FrameLayout implements e8c {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ xja J;
    public final /* synthetic */ xja K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final sp3 d;
    public final View e;
    public final jea f;
    public final g10 h;
    public mja n;
    public float r;
    public ValueAnimator s;
    public hy9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pia(xja xjaVar, Context context, boolean z) {
        super(context);
        h8c h8cVar = xjaVar.d1;
        this.K = xjaVar;
        this.J = xjaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            n9c.h(l8c.A8, h8cVar, this);
        }
        int M = cn.M(18.0f);
        int i = l8c.tf;
        Drawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        frameLayout.setBackground(Z);
        n9c.j(frameLayout, Z, M2, null, h8cVar);
        frameLayout.setClipToOutline(true);
        float M3 = cn.M(18.0f);
        tk tkVar = d5d.a;
        frameLayout.setOutlineProvider(new b5d(0, M3));
        addView(frameLayout, mgf.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        jea jeaVar = new jea();
        this.f = jeaVar;
        jeaVar.c(0, false, false);
        int i2 = l8c.vf;
        jeaVar.a(l8c.u0(i2, h8cVar));
        imageView.setImageDrawable(jeaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: jja
            public final /* synthetic */ pia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                pia piaVar = this.b;
                switch (b3) {
                    case 0:
                        g10 g10Var = piaVar.h;
                        if (piaVar.f.k == 1) {
                            g10Var.setText("");
                            piaVar.J.u(null, true, false);
                            mja mjaVar = piaVar.n;
                            if (mjaVar != null) {
                                mjaVar.Q1(null);
                                piaVar.n.R1(true, true);
                                piaVar.n.O1();
                            }
                            g10Var.clearAnimation();
                            g10Var.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            piaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        xja xjaVar2 = piaVar.J;
                        if (!xjaVar2.s()) {
                            xjaVar2.o();
                            piaVar.h.requestFocus();
                            xjaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        g10 g10Var2 = piaVar.h;
                        g10Var2.setText("");
                        piaVar.J.u(null, true, false);
                        mja mjaVar2 = piaVar.n;
                        if (mjaVar2 != null) {
                            mjaVar2.Q1(null);
                            piaVar.n.R1(true, true);
                        }
                        g10Var2.clearAnimation();
                        g10Var2.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        piaVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, mgf.e(36, 36, 51));
        sp3 sp3Var = new sp3(this, context, z);
        this.d = sp3Var;
        frameLayout.addView(sp3Var, mgf.d(-1, -1.0f, j38.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        g10 g10Var = new g10(this, context, h8cVar, (byte) 3);
        this.h = g10Var;
        g10Var.addTextChangedListener(new os6(this, (byte) 13));
        g10Var.setBackground(null);
        g10Var.setPadding(0, 0, cn.M(4.0f), 0);
        g10Var.setTextSize(1, 16.0f);
        g10Var.setHint(xo6.M0(2131745395, null));
        n9c.D(g10Var, i2, h8cVar);
        n9c.X(g10Var, l8c.A6, h8cVar);
        g10Var.setImeOptions(268435459);
        n9c.l(g10Var, 30, l8c.vi, h8cVar);
        g10Var.setCursorSize(cn.M(20.0f));
        g10Var.setGravity(19);
        g10Var.setCursorWidth(1.5f);
        g10Var.setMaxLines(1);
        g10Var.setSingleLine(true);
        g10Var.setLines(1);
        g10Var.setTranslationY(cn.M(-1.0f));
        sp3Var.addView(g10Var, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = y50.e(context, R.drawable.gradient_right);
            n9c.x(this, e, i, h8cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            sp3Var.addView(view, mgf.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: jja
            public final /* synthetic */ pia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                pia piaVar = this.b;
                switch (b3) {
                    case 0:
                        g10 g10Var2 = piaVar.h;
                        if (piaVar.f.k == 1) {
                            g10Var2.setText("");
                            piaVar.J.u(null, true, false);
                            mja mjaVar = piaVar.n;
                            if (mjaVar != null) {
                                mjaVar.Q1(null);
                                piaVar.n.R1(true, true);
                                piaVar.n.O1();
                            }
                            g10Var2.clearAnimation();
                            g10Var2.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            piaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        xja xjaVar2 = piaVar.J;
                        if (!xjaVar2.s()) {
                            xjaVar2.o();
                            piaVar.h.requestFocus();
                            xjaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        g10 g10Var22 = piaVar.h;
                        g10Var22.setText("");
                        piaVar.J.u(null, true, false);
                        mja mjaVar2 = piaVar.n;
                        if (mjaVar2 != null) {
                            mjaVar2.Q1(null);
                            piaVar.n.R1(true, true);
                        }
                        g10Var22.clearAnimation();
                        g10Var22.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        piaVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 1, cn.M(15.0f));
        j9c M4 = n9c.M(i3);
        imageView2.setBackground(d0);
        n9c.j(imageView2, d0, null, M4, h8cVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: jja
            public final /* synthetic */ pia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                pia piaVar = this.b;
                switch (b32) {
                    case 0:
                        g10 g10Var2 = piaVar.h;
                        if (piaVar.f.k == 1) {
                            g10Var2.setText("");
                            piaVar.J.u(null, true, false);
                            mja mjaVar = piaVar.n;
                            if (mjaVar != null) {
                                mjaVar.Q1(null);
                                piaVar.n.R1(true, true);
                                piaVar.n.O1();
                            }
                            g10Var2.clearAnimation();
                            g10Var2.animate().translationX(0.0f).setInterpolator(m93.h).start();
                            piaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        xja xjaVar2 = piaVar.J;
                        if (!xjaVar2.s()) {
                            xjaVar2.o();
                            piaVar.h.requestFocus();
                            xjaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        g10 g10Var22 = piaVar.h;
                        g10Var22.setText("");
                        piaVar.J.u(null, true, false);
                        mja mjaVar2 = piaVar.n;
                        if (mjaVar2 != null) {
                            mjaVar2.Q1(null);
                            piaVar.n.R1(true, true);
                        }
                        g10Var22.clearAnimation();
                        g10Var22.animate().translationX(0.0f).setInterpolator(m93.h).start();
                        piaVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, mgf.e(36, 36, 53));
        if (cv5.d) {
            return;
        }
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        xja xjaVar = this.J;
        int i = xjaVar.d0;
        if (this.n != null || getContext() == null) {
            return;
        }
        int i2 = 2;
        final byte b = 1;
        if (i == 1 || i == 11 || i == 2 || i == 0 || i == 12 || i == 4 || i == 10 || i == 9 || i == 14) {
            final byte b2 = 0;
            if (i != 0) {
                if (i != 4) {
                    if (i != 12) {
                        i2 = 0;
                    }
                }
                mja mjaVar = new mja(this, getContext(), i2, xjaVar.d1);
                this.n = mjaVar;
                mjaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                mja mjaVar2 = this.n;
                g10 g10Var = this.h;
                mjaVar2.setDontOccupyWidth((int) g10Var.getPaint().measureText(((Object) g10Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new kyc(this) { // from class: kja
                    public final /* synthetic */ pia b;

                    {
                        this.b = this;
                    }

                    @Override // kyc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        pia piaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                piaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                piaVar.b(num.intValue() > 0);
                                piaVar.d(false);
                                break;
                            default:
                                fmb fmbVar = (fmb) obj;
                                fmb selectedCategory = piaVar.n.getSelectedCategory();
                                xja xjaVar2 = piaVar.J;
                                if (selectedCategory != fmbVar) {
                                    xjaVar2.u(fmbVar.a, false, false);
                                    piaVar.n.Q1(fmbVar);
                                    break;
                                } else {
                                    xjaVar2.u(null, false, false);
                                    piaVar.n.Q1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new kyc(this) { // from class: kja
                    public final /* synthetic */ pia b;

                    {
                        this.b = this;
                    }

                    @Override // kyc
                    public final void a(Object obj) {
                        byte b3 = b;
                        pia piaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                piaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                piaVar.b(num.intValue() > 0);
                                piaVar.d(false);
                                break;
                            default:
                                fmb fmbVar = (fmb) obj;
                                fmb selectedCategory = piaVar.n.getSelectedCategory();
                                xja xjaVar2 = piaVar.J;
                                if (selectedCategory != fmbVar) {
                                    xjaVar2.u(fmbVar.a, false, false);
                                    piaVar.n.Q1(fmbVar);
                                    break;
                                } else {
                                    xjaVar2.u(null, false, false);
                                    piaVar.n.Q1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, mgf.d(-1, -1.0f, j38.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            mja mjaVar3 = new mja(this, getContext(), i2, xjaVar.d1);
            this.n = mjaVar3;
            mjaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            mja mjaVar22 = this.n;
            g10 g10Var2 = this.h;
            mjaVar22.setDontOccupyWidth((int) g10Var2.getPaint().measureText(((Object) g10Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new kyc(this) { // from class: kja
                public final /* synthetic */ pia b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b3 = b2;
                    pia piaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            piaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            piaVar.b(num.intValue() > 0);
                            piaVar.d(false);
                            break;
                        default:
                            fmb fmbVar = (fmb) obj;
                            fmb selectedCategory = piaVar.n.getSelectedCategory();
                            xja xjaVar2 = piaVar.J;
                            if (selectedCategory != fmbVar) {
                                xjaVar2.u(fmbVar.a, false, false);
                                piaVar.n.Q1(fmbVar);
                                break;
                            } else {
                                xjaVar2.u(null, false, false);
                                piaVar.n.Q1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new kyc(this) { // from class: kja
                public final /* synthetic */ pia b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b3 = b;
                    pia piaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            piaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            piaVar.b(num.intValue() > 0);
                            piaVar.d(false);
                            break;
                        default:
                            fmb fmbVar = (fmb) obj;
                            fmb selectedCategory = piaVar.n.getSelectedCategory();
                            xja xjaVar2 = piaVar.J;
                            if (selectedCategory != fmbVar) {
                                xjaVar2.u(fmbVar.a, false, false);
                                piaVar.n.Q1(fmbVar);
                                break;
                            } else {
                                xjaVar2.u(null, false, false);
                                piaVar.n.Q1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, mgf.d(-1, -1.0f, j38.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.y8));
    }

    public final void b(boolean z) {
        if (z == this.x) {
            return;
        }
        this.x = z;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new mia(this, (byte) 1));
        this.s.setDuration(120L);
        this.s.setInterpolator(m93.h);
        this.s.start();
    }

    public final void c(boolean z) {
        hy9 hy9Var = this.w;
        if (!z) {
            if (hy9Var != null) {
                cn.r(hy9Var);
                this.w = null;
            }
            cn.T3(this.c, false, true);
            return;
        }
        if (hy9Var == null) {
            hy9 hy9Var2 = new hy9(this, (byte) 28);
            this.w = hy9Var2;
            cn.h3(hy9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        mja mjaVar;
        mja mjaVar2;
        jea jeaVar = this.f;
        byte b = jeaVar.k;
        g10 g10Var = this.h;
        if (b != 2 || ((g10Var.length() == 0 && ((mjaVar2 = this.n) == null || mjaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (g10Var.length() > 0 || ((mjaVar = this.n) != null && mjaVar.z3 > 0.5f && (mjaVar.u3 || mjaVar.getSelectedCategory() != null))) ? 1 : 0;
            jeaVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? xo6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xja xjaVar = this.K;
        p89 p89Var = xjaVar.k0;
        pia piaVar = xjaVar.j0;
        yia yiaVar = xjaVar.b0;
        if (yiaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = p89Var.getX() + piaVar.getX();
            float y = p89Var.getY() + piaVar.getY();
            lb2 lb2Var = (lb2) yiaVar;
            ga3 ga3Var = (ga3) lb2Var.b;
            fa3 fa3Var = ga3Var.a;
            bm9 bm9Var = (bm9) lb2Var.c;
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            bm9Var.getDelegate().H(canvas, rectF, 0.0f, fa3Var.getX() + x, (ga3Var.z == 1 ? fa3Var.getY() - cn.m : fa3Var.getY() + ga3Var.c.getY()) + y, j38.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(52.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            if (this.K.b0 != null) {
                invalidate();
            }
        }
    }

    @Override // e8c
    public final void updateColors() {
        FrameLayout frameLayout;
        h8c h8cVar = this.J.d1;
        try {
            jea jeaVar = this.f;
            if (jeaVar != null) {
                jeaVar.a(l8c.u0(l8c.vf, h8cVar));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int q1 = l8c.q1(0.06f, l8c.u0(l8c.y8, h8cVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (q1 != this.I) {
                    l8c.B1(q1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = q1;
            }
        }
        ShapeDrawable Z = l8c.Z(cn.M(18.0f), q1);
        this.H = Z;
        frameLayout.setBackground(Z);
        this.I = q1;
    }
}
