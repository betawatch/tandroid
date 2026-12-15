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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d9a extends FrameLayout implements xxb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ naa G;
    public final /* synthetic */ naa H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final am3 d;
    public final View e;
    public final b5a f;
    public final a00 h;
    public aaa n;
    public float r;
    public ValueAnimator s;
    public jv9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9a(naa naaVar, Context context, boolean z) {
        super(context);
        ayb aybVar = naaVar.a1;
        this.H = naaVar;
        this.G = naaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            gzb.h(eyb.A8, aybVar, this);
        }
        int M = bm.M(18.0f);
        int i = eyb.tf;
        Drawable Y = eyb.Y(M, eyb.u0(i, aybVar));
        czb M2 = gzb.M(i);
        frameLayout.setBackground(Y);
        gzb.j(frameLayout, Y, M2, null, aybVar);
        frameLayout.setClipToOutline(true);
        float M3 = bm.M(18.0f);
        sj sjVar = jsc.a;
        frameLayout.setOutlineProvider(new hsc(0, M3));
        addView(frameLayout, j3f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        b5a b5aVar = new b5a();
        this.f = b5aVar;
        b5aVar.c(0, false, false);
        int i2 = eyb.vf;
        b5aVar.a(eyb.u0(i2, aybVar));
        imageView.setImageDrawable(b5aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: x9a
            public final /* synthetic */ d9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                d9a d9aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var = d9aVar.h;
                        if (d9aVar.f.k == 1) {
                            a00Var.setText("");
                            d9aVar.G.v(null, true, false);
                            aaa aaaVar = d9aVar.n;
                            if (aaaVar != null) {
                                aaaVar.P1(null);
                                d9aVar.n.Q1(true, true);
                                d9aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d9aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        naa naaVar2 = d9aVar.G;
                        if (!naaVar2.t()) {
                            naaVar2.p();
                            d9aVar.h.requestFocus();
                            naaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var2 = d9aVar.h;
                        a00Var2.setText("");
                        d9aVar.G.v(null, true, false);
                        aaa aaaVar2 = d9aVar.n;
                        if (aaaVar2 != null) {
                            aaaVar2.P1(null);
                            d9aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d9aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, j3f.e(36, 36, 51));
        am3 am3Var = new am3(this, context, z);
        this.d = am3Var;
        frameLayout.addView(am3Var, j3f.d(-1, -1.0f, sv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, aybVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new qm6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(ii6.M0(2131745476, null));
        gzb.D(a00Var, i2, aybVar);
        gzb.X(a00Var, eyb.A6, aybVar);
        a00Var.setImeOptions(268435459);
        gzb.l(a00Var, 30, eyb.vi, aybVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        am3Var.addView(a00Var, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, R.drawable.gradient_right);
            gzb.x(this, e, i, aybVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            am3Var.addView(view, j3f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: x9a
            public final /* synthetic */ d9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                d9a d9aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var2 = d9aVar.h;
                        if (d9aVar.f.k == 1) {
                            a00Var2.setText("");
                            d9aVar.G.v(null, true, false);
                            aaa aaaVar = d9aVar.n;
                            if (aaaVar != null) {
                                aaaVar.P1(null);
                                d9aVar.n.Q1(true, true);
                                d9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d9aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        naa naaVar2 = d9aVar.G;
                        if (!naaVar2.t()) {
                            naaVar2.p();
                            d9aVar.h.requestFocus();
                            naaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = d9aVar.h;
                        a00Var22.setText("");
                        d9aVar.G.v(null, true, false);
                        aaa aaaVar2 = d9aVar.n;
                        if (aaaVar2 != null) {
                            aaaVar2.P1(null);
                            d9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d9aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i3, aybVar), 1, bm.M(15.0f));
        czb M4 = gzb.M(i3);
        imageView2.setBackground(c0);
        gzb.j(imageView2, c0, null, M4, aybVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: x9a
            public final /* synthetic */ d9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                d9a d9aVar = this.b;
                switch (b32) {
                    case 0:
                        a00 a00Var2 = d9aVar.h;
                        if (d9aVar.f.k == 1) {
                            a00Var2.setText("");
                            d9aVar.G.v(null, true, false);
                            aaa aaaVar = d9aVar.n;
                            if (aaaVar != null) {
                                aaaVar.P1(null);
                                d9aVar.n.Q1(true, true);
                                d9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            d9aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        naa naaVar2 = d9aVar.G;
                        if (!naaVar2.t()) {
                            naaVar2.p();
                            d9aVar.h.requestFocus();
                            naaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = d9aVar.h;
                        a00Var22.setText("");
                        d9aVar.G.v(null, true, false);
                        aaa aaaVar2 = d9aVar.n;
                        if (aaaVar2 != null) {
                            aaaVar2.P1(null);
                            d9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        d9aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, j3f.e(36, 36, 53));
        if (bp5.d) {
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
        naa naaVar = this.G;
        int i = naaVar.a0;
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
                aaa aaaVar = new aaa(this, getContext(), i2, naaVar.a1);
                this.n = aaaVar;
                aaaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                aaa aaaVar2 = this.n;
                a00 a00Var = this.h;
                aaaVar2.setDontOccupyWidth((int) a00Var.getPaint().measureText(((Object) a00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new zmc(this) { // from class: y9a
                    public final /* synthetic */ d9a b;

                    {
                        this.b = this;
                    }

                    @Override // zmc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        d9a d9aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                d9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                d9aVar.b(num.intValue() > 0);
                                d9aVar.d(false);
                                break;
                            default:
                                ocb ocbVar = (ocb) obj;
                                ocb selectedCategory = d9aVar.n.getSelectedCategory();
                                naa naaVar2 = d9aVar.G;
                                if (selectedCategory != ocbVar) {
                                    naaVar2.v(ocbVar.a, false, false);
                                    d9aVar.n.P1(ocbVar);
                                    break;
                                } else {
                                    naaVar2.v(null, false, false);
                                    d9aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new zmc(this) { // from class: y9a
                    public final /* synthetic */ d9a b;

                    {
                        this.b = this;
                    }

                    @Override // zmc
                    public final void a(Object obj) {
                        byte b3 = b;
                        d9a d9aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                d9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                d9aVar.b(num.intValue() > 0);
                                d9aVar.d(false);
                                break;
                            default:
                                ocb ocbVar = (ocb) obj;
                                ocb selectedCategory = d9aVar.n.getSelectedCategory();
                                naa naaVar2 = d9aVar.G;
                                if (selectedCategory != ocbVar) {
                                    naaVar2.v(ocbVar.a, false, false);
                                    d9aVar.n.P1(ocbVar);
                                    break;
                                } else {
                                    naaVar2.v(null, false, false);
                                    d9aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, j3f.d(-1, -1.0f, sv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            aaa aaaVar3 = new aaa(this, getContext(), i2, naaVar.a1);
            this.n = aaaVar3;
            aaaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            aaa aaaVar22 = this.n;
            a00 a00Var2 = this.h;
            aaaVar22.setDontOccupyWidth((int) a00Var2.getPaint().measureText(((Object) a00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new zmc(this) { // from class: y9a
                public final /* synthetic */ d9a b;

                {
                    this.b = this;
                }

                @Override // zmc
                public final void a(Object obj) {
                    byte b3 = b2;
                    d9a d9aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            d9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            d9aVar.b(num.intValue() > 0);
                            d9aVar.d(false);
                            break;
                        default:
                            ocb ocbVar = (ocb) obj;
                            ocb selectedCategory = d9aVar.n.getSelectedCategory();
                            naa naaVar2 = d9aVar.G;
                            if (selectedCategory != ocbVar) {
                                naaVar2.v(ocbVar.a, false, false);
                                d9aVar.n.P1(ocbVar);
                                break;
                            } else {
                                naaVar2.v(null, false, false);
                                d9aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new zmc(this) { // from class: y9a
                public final /* synthetic */ d9a b;

                {
                    this.b = this;
                }

                @Override // zmc
                public final void a(Object obj) {
                    byte b3 = b;
                    d9a d9aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            d9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            d9aVar.b(num.intValue() > 0);
                            d9aVar.d(false);
                            break;
                        default:
                            ocb ocbVar = (ocb) obj;
                            ocb selectedCategory = d9aVar.n.getSelectedCategory();
                            naa naaVar2 = d9aVar.G;
                            if (selectedCategory != ocbVar) {
                                naaVar2.v(ocbVar.a, false, false);
                                d9aVar.n.P1(ocbVar);
                                break;
                            } else {
                                naaVar2.v(null, false, false);
                                d9aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, j3f.d(-1, -1.0f, sv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.y8));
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
        ofFloat.addUpdateListener(new f29(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(f73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        jv9 jv9Var = this.w;
        if (!z) {
            if (jv9Var != null) {
                bm.r(jv9Var);
                this.w = null;
            }
            bm.S3(this.c, false, true);
            return;
        }
        if (jv9Var == null) {
            jv9 jv9Var2 = new jv9(this, (byte) 22);
            this.w = jv9Var2;
            bm.g3(jv9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        aaa aaaVar;
        aaa aaaVar2;
        b5a b5aVar = this.f;
        byte b = b5aVar.k;
        a00 a00Var = this.h;
        if (b != 2 || ((a00Var.length() == 0 && ((aaaVar2 = this.n) == null || aaaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (a00Var.length() > 0 || ((aaaVar = this.n) != null && aaaVar.x3 > 0.5f && (aaaVar.s3 || aaaVar.getSelectedCategory() != null))) ? 1 : 0;
            b5aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? ii6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        naa naaVar = this.H;
        k09 k09Var = naaVar.h0;
        d9a d9aVar = naaVar.g0;
        m9a m9aVar = naaVar.V;
        if (m9aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = k09Var.getX() + d9aVar.getX();
            float y = k09Var.getY() + d9aVar.getY();
            l92 l92Var = (l92) m9aVar;
            z73 z73Var = (z73) l92Var.b;
            y73 y73Var = z73Var.a;
            kd9 kd9Var = (kd9) l92Var.c;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            kd9Var.getDelegate().t(canvas, rectF, 0.0f, y73Var.getX() + x, (z73Var.z == 1 ? y73Var.getY() - bm.m : y73Var.getY() + z73Var.c.getY()) + y, sv7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (bp5.b(this)) {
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

    @Override // xxb
    public final void updateColors() {
        FrameLayout frameLayout;
        ayb aybVar = this.G.a1;
        try {
            b5a b5aVar = this.f;
            if (b5aVar != null) {
                b5aVar.a(eyb.u0(eyb.vf, aybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = eyb.p1(0.06f, eyb.u0(eyb.y8, aybVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    eyb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable Y = eyb.Y(bm.M(18.0f), p1);
        this.E = Y;
        frameLayout.setBackground(Y);
        this.F = p1;
    }
}
