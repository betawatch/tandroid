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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f9a extends FrameLayout implements zxb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ paa G;
    public final /* synthetic */ paa H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final am3 d;
    public final View e;
    public final d5a f;
    public final a00 h;
    public caa n;
    public float r;
    public ValueAnimator s;
    public du9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9a(paa paaVar, Context context, boolean z) {
        super(context);
        cyb cybVar = paaVar.a1;
        this.H = paaVar;
        this.G = paaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            izb.h(gyb.A8, cybVar, this);
        }
        int M = bm.M(18.0f);
        int i = gyb.tf;
        Drawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        frameLayout.setBackground(Y);
        izb.j(frameLayout, Y, M2, null, cybVar);
        frameLayout.setClipToOutline(true);
        float M3 = bm.M(18.0f);
        sj sjVar = lsc.a;
        frameLayout.setOutlineProvider(new jsc(0, M3));
        addView(frameLayout, l3f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        d5a d5aVar = new d5a();
        this.f = d5aVar;
        d5aVar.c(0, false, false);
        int i2 = gyb.vf;
        d5aVar.a(gyb.u0(i2, cybVar));
        imageView.setImageDrawable(d5aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: z9a
            public final /* synthetic */ f9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                f9a f9aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var = f9aVar.h;
                        if (f9aVar.f.k == 1) {
                            a00Var.setText("");
                            f9aVar.G.v(null, true, false);
                            caa caaVar = f9aVar.n;
                            if (caaVar != null) {
                                caaVar.P1(null);
                                f9aVar.n.Q1(true, true);
                                f9aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            f9aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        paa paaVar2 = f9aVar.G;
                        if (!paaVar2.t()) {
                            paaVar2.p();
                            f9aVar.h.requestFocus();
                            paaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var2 = f9aVar.h;
                        a00Var2.setText("");
                        f9aVar.G.v(null, true, false);
                        caa caaVar2 = f9aVar.n;
                        if (caaVar2 != null) {
                            caaVar2.P1(null);
                            f9aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        f9aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, l3f.e(36, 36, 51));
        am3 am3Var = new am3(this, context, z);
        this.d = am3Var;
        frameLayout.addView(am3Var, l3f.d(-1, -1.0f, uv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, cybVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new sm6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(ki6.M0(2131745476, null));
        izb.D(a00Var, i2, cybVar);
        izb.X(a00Var, gyb.A6, cybVar);
        a00Var.setImeOptions(268435459);
        izb.l(a00Var, 30, gyb.vi, cybVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        am3Var.addView(a00Var, l3f.d(-1, -1.0f, uv7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = o40.e(context, R.drawable.gradient_right);
            izb.x(this, e, i, cybVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            am3Var.addView(view, l3f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: z9a
            public final /* synthetic */ f9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                f9a f9aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var2 = f9aVar.h;
                        if (f9aVar.f.k == 1) {
                            a00Var2.setText("");
                            f9aVar.G.v(null, true, false);
                            caa caaVar = f9aVar.n;
                            if (caaVar != null) {
                                caaVar.P1(null);
                                f9aVar.n.Q1(true, true);
                                f9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            f9aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        paa paaVar2 = f9aVar.G;
                        if (!paaVar2.t()) {
                            paaVar2.p();
                            f9aVar.h.requestFocus();
                            paaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = f9aVar.h;
                        a00Var22.setText("");
                        f9aVar.G.v(null, true, false);
                        caa caaVar2 = f9aVar.n;
                        if (caaVar2 != null) {
                            caaVar2.P1(null);
                            f9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        f9aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i3, cybVar), 1, bm.M(15.0f));
        ezb M4 = izb.M(i3);
        imageView2.setBackground(c0);
        izb.j(imageView2, c0, null, M4, cybVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: z9a
            public final /* synthetic */ f9a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                f9a f9aVar = this.b;
                switch (b32) {
                    case 0:
                        a00 a00Var2 = f9aVar.h;
                        if (f9aVar.f.k == 1) {
                            a00Var2.setText("");
                            f9aVar.G.v(null, true, false);
                            caa caaVar = f9aVar.n;
                            if (caaVar != null) {
                                caaVar.P1(null);
                                f9aVar.n.Q1(true, true);
                                f9aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(f73.h).start();
                            f9aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        paa paaVar2 = f9aVar.G;
                        if (!paaVar2.t()) {
                            paaVar2.p();
                            f9aVar.h.requestFocus();
                            paaVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = f9aVar.h;
                        a00Var22.setText("");
                        f9aVar.G.v(null, true, false);
                        caa caaVar2 = f9aVar.n;
                        if (caaVar2 != null) {
                            caaVar2.P1(null);
                            f9aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(f73.h).start();
                        f9aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, l3f.e(36, 36, 53));
        if (dp5.d) {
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
        paa paaVar = this.G;
        int i = paaVar.a0;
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
                caa caaVar = new caa(this, getContext(), i2, paaVar.a1);
                this.n = caaVar;
                caaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                caa caaVar2 = this.n;
                a00 a00Var = this.h;
                caaVar2.setDontOccupyWidth((int) a00Var.getPaint().measureText(((Object) a00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new cnc(this) { // from class: aaa
                    public final /* synthetic */ f9a b;

                    {
                        this.b = this;
                    }

                    @Override // cnc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        f9a f9aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                f9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                f9aVar.b(num.intValue() > 0);
                                f9aVar.d(false);
                                break;
                            default:
                                qcb qcbVar = (qcb) obj;
                                qcb selectedCategory = f9aVar.n.getSelectedCategory();
                                paa paaVar2 = f9aVar.G;
                                if (selectedCategory != qcbVar) {
                                    paaVar2.v(qcbVar.a, false, false);
                                    f9aVar.n.P1(qcbVar);
                                    break;
                                } else {
                                    paaVar2.v(null, false, false);
                                    f9aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new cnc(this) { // from class: aaa
                    public final /* synthetic */ f9a b;

                    {
                        this.b = this;
                    }

                    @Override // cnc
                    public final void a(Object obj) {
                        byte b3 = b;
                        f9a f9aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                f9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                f9aVar.b(num.intValue() > 0);
                                f9aVar.d(false);
                                break;
                            default:
                                qcb qcbVar = (qcb) obj;
                                qcb selectedCategory = f9aVar.n.getSelectedCategory();
                                paa paaVar2 = f9aVar.G;
                                if (selectedCategory != qcbVar) {
                                    paaVar2.v(qcbVar.a, false, false);
                                    f9aVar.n.P1(qcbVar);
                                    break;
                                } else {
                                    paaVar2.v(null, false, false);
                                    f9aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, l3f.d(-1, -1.0f, uv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            caa caaVar3 = new caa(this, getContext(), i2, paaVar.a1);
            this.n = caaVar3;
            caaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            caa caaVar22 = this.n;
            a00 a00Var2 = this.h;
            caaVar22.setDontOccupyWidth((int) a00Var2.getPaint().measureText(((Object) a00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new cnc(this) { // from class: aaa
                public final /* synthetic */ f9a b;

                {
                    this.b = this;
                }

                @Override // cnc
                public final void a(Object obj) {
                    byte b3 = b2;
                    f9a f9aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            f9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            f9aVar.b(num.intValue() > 0);
                            f9aVar.d(false);
                            break;
                        default:
                            qcb qcbVar = (qcb) obj;
                            qcb selectedCategory = f9aVar.n.getSelectedCategory();
                            paa paaVar2 = f9aVar.G;
                            if (selectedCategory != qcbVar) {
                                paaVar2.v(qcbVar.a, false, false);
                                f9aVar.n.P1(qcbVar);
                                break;
                            } else {
                                paaVar2.v(null, false, false);
                                f9aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new cnc(this) { // from class: aaa
                public final /* synthetic */ f9a b;

                {
                    this.b = this;
                }

                @Override // cnc
                public final void a(Object obj) {
                    byte b3 = b;
                    f9a f9aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            f9aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            f9aVar.b(num.intValue() > 0);
                            f9aVar.d(false);
                            break;
                        default:
                            qcb qcbVar = (qcb) obj;
                            qcb selectedCategory = f9aVar.n.getSelectedCategory();
                            paa paaVar2 = f9aVar.G;
                            if (selectedCategory != qcbVar) {
                                paaVar2.v(qcbVar.a, false, false);
                                f9aVar.n.P1(qcbVar);
                                break;
                            } else {
                                paaVar2.v(null, false, false);
                                f9aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, l3f.d(-1, -1.0f, uv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.y8));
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
        ofFloat.addUpdateListener(new h29(this, (byte) 29));
        this.s.setDuration(120L);
        this.s.setInterpolator(f73.h);
        this.s.start();
    }

    public final void c(boolean z) {
        du9 du9Var = this.w;
        if (!z) {
            if (du9Var != null) {
                bm.r(du9Var);
                this.w = null;
            }
            bm.S3(this.c, false, true);
            return;
        }
        if (du9Var == null) {
            du9 du9Var2 = new du9(this, (byte) 23);
            this.w = du9Var2;
            bm.g3(du9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        caa caaVar;
        caa caaVar2;
        d5a d5aVar = this.f;
        byte b = d5aVar.k;
        a00 a00Var = this.h;
        if (b != 2 || ((a00Var.length() == 0 && ((caaVar2 = this.n) == null || caaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (a00Var.length() > 0 || ((caaVar = this.n) != null && caaVar.x3 > 0.5f && (caaVar.s3 || caaVar.getSelectedCategory() != null))) ? 1 : 0;
            d5aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? ki6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        paa paaVar = this.H;
        m09 m09Var = paaVar.h0;
        f9a f9aVar = paaVar.g0;
        o9a o9aVar = paaVar.V;
        if (o9aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = m09Var.getX() + f9aVar.getX();
            float y = m09Var.getY() + f9aVar.getY();
            l92 l92Var = (l92) o9aVar;
            z73 z73Var = (z73) l92Var.b;
            y73 y73Var = z73Var.a;
            md9 md9Var = (md9) l92Var.c;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            md9Var.getDelegate().t(canvas, rectF, 0.0f, y73Var.getX() + x, (z73Var.z == 1 ? y73Var.getY() - bm.m : y73Var.getY() + z73Var.c.getY()) + y, uv7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (dp5.b(this)) {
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

    @Override // zxb
    public final void updateColors() {
        FrameLayout frameLayout;
        cyb cybVar = this.G.a1;
        try {
            d5a d5aVar = this.f;
            if (d5aVar != null) {
                d5aVar.a(gyb.u0(gyb.vf, cybVar));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = gyb.p1(0.06f, gyb.u0(gyb.y8, cybVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    gyb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable Y = gyb.Y(bm.M(18.0f), p1);
        this.E = Y;
        frameLayout.setBackground(Y);
        this.F = p1;
    }
}
