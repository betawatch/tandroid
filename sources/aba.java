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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class aba extends FrameLayout implements h0c {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ jca G;
    public final /* synthetic */ jca H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final zl3 d;
    public final View e;
    public final z6a f;
    public final b00 h;
    public xba n;
    public float r;
    public ValueAnimator s;
    public gx9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aba(jca jcaVar, Context context, boolean z) {
        super(context);
        k0c k0cVar = jcaVar.a1;
        this.H = jcaVar;
        this.G = jcaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            r1c.h(p0c.A8, k0cVar, this);
        }
        int M = bm.M(18.0f);
        int i = p0c.tf;
        Drawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        frameLayout.setBackground(Z);
        r1c.j(frameLayout, Z, M2, null, k0cVar);
        frameLayout.setClipToOutline(true);
        float M3 = bm.M(18.0f);
        sj sjVar = svc.a;
        frameLayout.setOutlineProvider(new qvc(0, M3));
        addView(frameLayout, n6f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        z6a z6aVar = new z6a();
        this.f = z6aVar;
        z6aVar.c(0, false, false);
        int i2 = p0c.vf;
        z6aVar.a(p0c.u0(i2, k0cVar));
        imageView.setImageDrawable(z6aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: uba
            public final /* synthetic */ aba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                aba abaVar = this.b;
                switch (b3) {
                    case 0:
                        b00 b00Var = abaVar.h;
                        if (abaVar.f.k == 1) {
                            b00Var.setText("");
                            abaVar.G.u(null, true, false);
                            xba xbaVar = abaVar.n;
                            if (xbaVar != null) {
                                xbaVar.Q1(null);
                                abaVar.n.R1(true, true);
                                abaVar.n.O1();
                            }
                            b00Var.clearAnimation();
                            b00Var.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            abaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        jca jcaVar2 = abaVar.G;
                        if (!jcaVar2.s()) {
                            jcaVar2.o();
                            abaVar.h.requestFocus();
                            jcaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        b00 b00Var2 = abaVar.h;
                        b00Var2.setText("");
                        abaVar.G.u(null, true, false);
                        xba xbaVar2 = abaVar.n;
                        if (xbaVar2 != null) {
                            xbaVar2.Q1(null);
                            abaVar.n.R1(true, true);
                        }
                        b00Var2.clearAnimation();
                        b00Var2.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        abaVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, n6f.e(36, 36, 51));
        zl3 zl3Var = new zl3(this, context, z);
        this.d = zl3Var;
        frameLayout.addView(zl3Var, n6f.d(-1, -1.0f, xw7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        b00 b00Var = new b00(this, context, k0cVar, (byte) 3);
        this.h = b00Var;
        b00Var.addTextChangedListener(new fn6(this, (byte) 12));
        b00Var.setBackground(null);
        b00Var.setPadding(0, 0, bm.M(4.0f), 0);
        b00Var.setTextSize(1, 16.0f);
        b00Var.setHint(wi6.M0(2131745426, null));
        r1c.D(b00Var, i2, k0cVar);
        r1c.X(b00Var, p0c.A6, k0cVar);
        b00Var.setImeOptions(268435459);
        r1c.l(b00Var, 30, p0c.vi, k0cVar);
        b00Var.setCursorSize(bm.M(20.0f));
        b00Var.setGravity(19);
        b00Var.setCursorWidth(1.5f);
        b00Var.setMaxLines(1);
        b00Var.setSingleLine(true);
        b00Var.setLines(1);
        b00Var.setTranslationY(bm.M(-1.0f));
        zl3Var.addView(b00Var, n6f.d(-1, -1.0f, xw7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, R.drawable.gradient_right);
            r1c.x(this, e, i, k0cVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            zl3Var.addView(view, n6f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: uba
            public final /* synthetic */ aba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                aba abaVar = this.b;
                switch (b3) {
                    case 0:
                        b00 b00Var2 = abaVar.h;
                        if (abaVar.f.k == 1) {
                            b00Var2.setText("");
                            abaVar.G.u(null, true, false);
                            xba xbaVar = abaVar.n;
                            if (xbaVar != null) {
                                xbaVar.Q1(null);
                                abaVar.n.R1(true, true);
                                abaVar.n.O1();
                            }
                            b00Var2.clearAnimation();
                            b00Var2.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            abaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        jca jcaVar2 = abaVar.G;
                        if (!jcaVar2.s()) {
                            jcaVar2.o();
                            abaVar.h.requestFocus();
                            jcaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        b00 b00Var22 = abaVar.h;
                        b00Var22.setText("");
                        abaVar.G.u(null, true, false);
                        xba xbaVar2 = abaVar.n;
                        if (xbaVar2 != null) {
                            xbaVar2.Q1(null);
                            abaVar.n.R1(true, true);
                        }
                        b00Var22.clearAnimation();
                        b00Var22.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        abaVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i3, k0cVar), 1, bm.M(15.0f));
        n1c M4 = r1c.M(i3);
        imageView2.setBackground(d0);
        r1c.j(imageView2, d0, null, M4, k0cVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: uba
            public final /* synthetic */ aba b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                aba abaVar = this.b;
                switch (b32) {
                    case 0:
                        b00 b00Var2 = abaVar.h;
                        if (abaVar.f.k == 1) {
                            b00Var2.setText("");
                            abaVar.G.u(null, true, false);
                            xba xbaVar = abaVar.n;
                            if (xbaVar != null) {
                                xbaVar.Q1(null);
                                abaVar.n.R1(true, true);
                                abaVar.n.O1();
                            }
                            b00Var2.clearAnimation();
                            b00Var2.animate().translationX(0.0f).setInterpolator(a73.h).start();
                            abaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        jca jcaVar2 = abaVar.G;
                        if (!jcaVar2.s()) {
                            jcaVar2.o();
                            abaVar.h.requestFocus();
                            jcaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        b00 b00Var22 = abaVar.h;
                        b00Var22.setText("");
                        abaVar.G.u(null, true, false);
                        xba xbaVar2 = abaVar.n;
                        if (xbaVar2 != null) {
                            xbaVar2.Q1(null);
                            abaVar.n.R1(true, true);
                        }
                        b00Var22.clearAnimation();
                        b00Var22.animate().translationX(0.0f).setInterpolator(a73.h).start();
                        abaVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, n6f.e(36, 36, 53));
        if (op5.d) {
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
        jca jcaVar = this.G;
        int i = jcaVar.a0;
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
                xba xbaVar = new xba(this, getContext(), i2, jcaVar.a1);
                this.n = xbaVar;
                xbaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                xba xbaVar2 = this.n;
                b00 b00Var = this.h;
                xbaVar2.setDontOccupyWidth((int) b00Var.getPaint().measureText(((Object) b00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new cqc(this) { // from class: vba
                    public final /* synthetic */ aba b;

                    {
                        this.b = this;
                    }

                    @Override // cqc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        aba abaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                abaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                abaVar.b(num.intValue() > 0);
                                abaVar.d(false);
                                break;
                            default:
                                keb kebVar = (keb) obj;
                                keb selectedCategory = abaVar.n.getSelectedCategory();
                                jca jcaVar2 = abaVar.G;
                                if (selectedCategory != kebVar) {
                                    jcaVar2.u(kebVar.a, false, false);
                                    abaVar.n.Q1(kebVar);
                                    break;
                                } else {
                                    jcaVar2.u(null, false, false);
                                    abaVar.n.Q1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new cqc(this) { // from class: vba
                    public final /* synthetic */ aba b;

                    {
                        this.b = this;
                    }

                    @Override // cqc
                    public final void a(Object obj) {
                        byte b3 = b;
                        aba abaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                abaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                abaVar.b(num.intValue() > 0);
                                abaVar.d(false);
                                break;
                            default:
                                keb kebVar = (keb) obj;
                                keb selectedCategory = abaVar.n.getSelectedCategory();
                                jca jcaVar2 = abaVar.G;
                                if (selectedCategory != kebVar) {
                                    jcaVar2.u(kebVar.a, false, false);
                                    abaVar.n.Q1(kebVar);
                                    break;
                                } else {
                                    jcaVar2.u(null, false, false);
                                    abaVar.n.Q1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, n6f.d(-1, -1.0f, xw7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            xba xbaVar3 = new xba(this, getContext(), i2, jcaVar.a1);
            this.n = xbaVar3;
            xbaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            xba xbaVar22 = this.n;
            b00 b00Var2 = this.h;
            xbaVar22.setDontOccupyWidth((int) b00Var2.getPaint().measureText(((Object) b00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new cqc(this) { // from class: vba
                public final /* synthetic */ aba b;

                {
                    this.b = this;
                }

                @Override // cqc
                public final void a(Object obj) {
                    byte b3 = b2;
                    aba abaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            abaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            abaVar.b(num.intValue() > 0);
                            abaVar.d(false);
                            break;
                        default:
                            keb kebVar = (keb) obj;
                            keb selectedCategory = abaVar.n.getSelectedCategory();
                            jca jcaVar2 = abaVar.G;
                            if (selectedCategory != kebVar) {
                                jcaVar2.u(kebVar.a, false, false);
                                abaVar.n.Q1(kebVar);
                                break;
                            } else {
                                jcaVar2.u(null, false, false);
                                abaVar.n.Q1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new cqc(this) { // from class: vba
                public final /* synthetic */ aba b;

                {
                    this.b = this;
                }

                @Override // cqc
                public final void a(Object obj) {
                    byte b3 = b;
                    aba abaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            abaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            abaVar.b(num.intValue() > 0);
                            abaVar.d(false);
                            break;
                        default:
                            keb kebVar = (keb) obj;
                            keb selectedCategory = abaVar.n.getSelectedCategory();
                            jca jcaVar2 = abaVar.G;
                            if (selectedCategory != kebVar) {
                                jcaVar2.u(kebVar.a, false, false);
                                abaVar.n.Q1(kebVar);
                                break;
                            } else {
                                jcaVar2.u(null, false, false);
                                abaVar.n.Q1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, n6f.d(-1, -1.0f, xw7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.y8));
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
        ofFloat.addUpdateListener(new s39(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(a73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        gx9 gx9Var = this.w;
        if (!z) {
            if (gx9Var != null) {
                bm.r(gx9Var);
                this.w = null;
            }
            bm.T3(this.c, false, true);
            return;
        }
        if (gx9Var == null) {
            gx9 gx9Var2 = new gx9(this, (byte) 21);
            this.w = gx9Var2;
            bm.h3(gx9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        xba xbaVar;
        xba xbaVar2;
        z6a z6aVar = this.f;
        byte b = z6aVar.k;
        b00 b00Var = this.h;
        if (b != 2 || ((b00Var.length() == 0 && ((xbaVar2 = this.n) == null || xbaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (b00Var.length() > 0 || ((xbaVar = this.n) != null && xbaVar.w3 > 0.5f && (xbaVar.r3 || xbaVar.getSelectedCategory() != null))) ? 1 : 0;
            z6aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? wi6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jca jcaVar = this.H;
        y19 y19Var = jcaVar.h0;
        aba abaVar = jcaVar.g0;
        jba jbaVar = jcaVar.V;
        if (jbaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = y19Var.getX() + abaVar.getX();
            float y = y19Var.getY() + abaVar.getY();
            g92 g92Var = (g92) jbaVar;
            u73 u73Var = (u73) g92Var.b;
            t73 t73Var = u73Var.a;
            hf9 hf9Var = (hf9) g92Var.c;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            hf9Var.getDelegate().w(canvas, rectF, 0.0f, t73Var.getX() + x, (u73Var.z == 1 ? t73Var.getY() - bm.m : t73Var.getY() + u73Var.c.getY()) + y, xw7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (op5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(52.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            if (this.H.V != null) {
                invalidate();
            }
        }
    }

    @Override // h0c
    public final void updateColors() {
        FrameLayout frameLayout;
        k0c k0cVar = this.G.a1;
        try {
            z6a z6aVar = this.f;
            if (z6aVar != null) {
                z6aVar.a(p0c.u0(p0c.vf, k0cVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    p0c.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable Z = p0c.Z(bm.M(18.0f), p1);
        this.E = Z;
        frameLayout.setBackground(Z);
        this.F = p1;
    }
}
