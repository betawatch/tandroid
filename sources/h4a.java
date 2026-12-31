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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h4a extends FrameLayout implements tue {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ q5a J;
    public final /* synthetic */ q5a K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final wk3 d;
    public final View e;
    public final e0a f;
    public final l00 h;
    public f5a n;
    public float r;
    public ValueAnimator s;
    public d5a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4a(q5a q5aVar, Context context, boolean z) {
        super(context);
        wue wueVar = q5aVar.d1;
        this.K = q5aVar;
        this.J = q5aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            bwe.h(ave.A8, wueVar, this);
        }
        int M = pm.M(18.0f);
        int i = ave.tf;
        Drawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        frameLayout.setBackground(Z);
        bwe.j(frameLayout, Z, M2, null, wueVar);
        frameLayout.setClipToOutline(true);
        float M3 = pm.M(18.0f);
        jk jkVar = yqf.a;
        frameLayout.setOutlineProvider(new wqf(0, M3));
        addView(frameLayout, g2i.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        e0a e0aVar = new e0a();
        this.f = e0aVar;
        e0aVar.c(0, false, false);
        int i2 = ave.vf;
        e0aVar.a(ave.u0(i2, wueVar));
        imageView.setImageDrawable(e0aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: b5a
            public final /* synthetic */ h4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                h4a h4aVar = this.b;
                switch (b3) {
                    case 0:
                        l00 l00Var = h4aVar.h;
                        if (h4aVar.f.k == 1) {
                            l00Var.setText("");
                            h4aVar.J.u(null, true, false);
                            f5a f5aVar = h4aVar.n;
                            if (f5aVar != null) {
                                f5aVar.R1(null);
                                h4aVar.n.S1(true, true);
                                h4aVar.n.P1();
                            }
                            l00Var.clearAnimation();
                            l00Var.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            h4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        q5a q5aVar2 = h4aVar.J;
                        if (!q5aVar2.s()) {
                            q5aVar2.o();
                            h4aVar.h.requestFocus();
                            q5aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        l00 l00Var2 = h4aVar.h;
                        l00Var2.setText("");
                        h4aVar.J.u(null, true, false);
                        f5a f5aVar2 = h4aVar.n;
                        if (f5aVar2 != null) {
                            f5aVar2.R1(null);
                            h4aVar.n.S1(true, true);
                        }
                        l00Var2.clearAnimation();
                        l00Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        h4aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, g2i.e(36, 36, 51));
        wk3 wk3Var = new wk3(this, context, z);
        this.d = wk3Var;
        frameLayout.addView(wk3Var, g2i.d(-1, -1.0f, ws7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        l00 l00Var = new l00(this, context, wueVar, (byte) 3);
        this.h = l00Var;
        l00Var.addTextChangedListener(new ez4(this, (byte) 24));
        l00Var.setBackground(null);
        l00Var.setPadding(0, 0, pm.M(4.0f), 0);
        l00Var.setTextSize(1, 16.0f);
        l00Var.setHint(rf6.M0(2131745365, null));
        bwe.D(l00Var, i2, wueVar);
        bwe.X(l00Var, ave.A6, wueVar);
        l00Var.setImeOptions(268435459);
        bwe.l(l00Var, 30, ave.vi, wueVar);
        l00Var.setCursorSize(pm.M(20.0f));
        l00Var.setGravity(19);
        l00Var.setCursorWidth(1.5f);
        l00Var.setMaxLines(1);
        l00Var.setSingleLine(true);
        l00Var.setLines(1);
        l00Var.setTranslationY(pm.M(-1.0f));
        wk3Var.addView(l00Var, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = c50.e(context, R.drawable.gradient_right);
            bwe.x(this, e, i, wueVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            wk3Var.addView(view, g2i.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: b5a
            public final /* synthetic */ h4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                h4a h4aVar = this.b;
                switch (b3) {
                    case 0:
                        l00 l00Var2 = h4aVar.h;
                        if (h4aVar.f.k == 1) {
                            l00Var2.setText("");
                            h4aVar.J.u(null, true, false);
                            f5a f5aVar = h4aVar.n;
                            if (f5aVar != null) {
                                f5aVar.R1(null);
                                h4aVar.n.S1(true, true);
                                h4aVar.n.P1();
                            }
                            l00Var2.clearAnimation();
                            l00Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            h4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        q5a q5aVar2 = h4aVar.J;
                        if (!q5aVar2.s()) {
                            q5aVar2.o();
                            h4aVar.h.requestFocus();
                            q5aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        l00 l00Var22 = h4aVar.h;
                        l00Var22.setText("");
                        h4aVar.J.u(null, true, false);
                        f5a f5aVar2 = h4aVar.n;
                        if (f5aVar2 != null) {
                            f5aVar2.R1(null);
                            h4aVar.n.S1(true, true);
                        }
                        l00Var22.clearAnimation();
                        l00Var22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        h4aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i3, wueVar), 1, pm.M(15.0f));
        xve M4 = bwe.M(i3);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M4, wueVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: b5a
            public final /* synthetic */ h4a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                h4a h4aVar = this.b;
                switch (b32) {
                    case 0:
                        l00 l00Var2 = h4aVar.h;
                        if (h4aVar.f.k == 1) {
                            l00Var2.setText("");
                            h4aVar.J.u(null, true, false);
                            f5a f5aVar = h4aVar.n;
                            if (f5aVar != null) {
                                f5aVar.R1(null);
                                h4aVar.n.S1(true, true);
                                h4aVar.n.P1();
                            }
                            l00Var2.clearAnimation();
                            l00Var2.animate().translationX(0.0f).setInterpolator(t43.h).start();
                            h4aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        q5a q5aVar2 = h4aVar.J;
                        if (!q5aVar2.s()) {
                            q5aVar2.o();
                            h4aVar.h.requestFocus();
                            q5aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        l00 l00Var22 = h4aVar.h;
                        l00Var22.setText("");
                        h4aVar.J.u(null, true, false);
                        f5a f5aVar2 = h4aVar.n;
                        if (f5aVar2 != null) {
                            f5aVar2.R1(null);
                            h4aVar.n.S1(true, true);
                        }
                        l00Var22.clearAnimation();
                        l00Var22.animate().translationX(0.0f).setInterpolator(t43.h).start();
                        h4aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, g2i.e(36, 36, 53));
        if (cm5.d) {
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
        q5a q5aVar = this.J;
        int i = q5aVar.d0;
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
                f5a f5aVar = new f5a(this, getContext(), i2, q5aVar.d1);
                this.n = f5aVar;
                f5aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                f5a f5aVar2 = this.n;
                l00 l00Var = this.h;
                f5aVar2.setDontOccupyWidth((int) l00Var.getPaint().measureText(((Object) l00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new yjf(this) { // from class: c5a
                    public final /* synthetic */ h4a b;

                    {
                        this.b = this;
                    }

                    @Override // yjf
                    public final void a(Object obj) {
                        byte b3 = b2;
                        h4a h4aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                h4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                h4aVar.b(num.intValue() > 0);
                                h4aVar.d(false);
                                break;
                            default:
                                j5b j5bVar = (j5b) obj;
                                j5b selectedCategory = h4aVar.n.getSelectedCategory();
                                q5a q5aVar2 = h4aVar.J;
                                if (selectedCategory != j5bVar) {
                                    q5aVar2.u(j5bVar.a, false, false);
                                    h4aVar.n.R1(j5bVar);
                                    break;
                                } else {
                                    q5aVar2.u(null, false, false);
                                    h4aVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new yjf(this) { // from class: c5a
                    public final /* synthetic */ h4a b;

                    {
                        this.b = this;
                    }

                    @Override // yjf
                    public final void a(Object obj) {
                        byte b3 = b;
                        h4a h4aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                h4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                h4aVar.b(num.intValue() > 0);
                                h4aVar.d(false);
                                break;
                            default:
                                j5b j5bVar = (j5b) obj;
                                j5b selectedCategory = h4aVar.n.getSelectedCategory();
                                q5a q5aVar2 = h4aVar.J;
                                if (selectedCategory != j5bVar) {
                                    q5aVar2.u(j5bVar.a, false, false);
                                    h4aVar.n.R1(j5bVar);
                                    break;
                                } else {
                                    q5aVar2.u(null, false, false);
                                    h4aVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, g2i.d(-1, -1.0f, ws7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            f5a f5aVar3 = new f5a(this, getContext(), i2, q5aVar.d1);
            this.n = f5aVar3;
            f5aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            f5a f5aVar22 = this.n;
            l00 l00Var2 = this.h;
            f5aVar22.setDontOccupyWidth((int) l00Var2.getPaint().measureText(((Object) l00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new yjf(this) { // from class: c5a
                public final /* synthetic */ h4a b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b3 = b2;
                    h4a h4aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            h4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            h4aVar.b(num.intValue() > 0);
                            h4aVar.d(false);
                            break;
                        default:
                            j5b j5bVar = (j5b) obj;
                            j5b selectedCategory = h4aVar.n.getSelectedCategory();
                            q5a q5aVar2 = h4aVar.J;
                            if (selectedCategory != j5bVar) {
                                q5aVar2.u(j5bVar.a, false, false);
                                h4aVar.n.R1(j5bVar);
                                break;
                            } else {
                                q5aVar2.u(null, false, false);
                                h4aVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new yjf(this) { // from class: c5a
                public final /* synthetic */ h4a b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b3 = b;
                    h4a h4aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            h4aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            h4aVar.b(num.intValue() > 0);
                            h4aVar.d(false);
                            break;
                        default:
                            j5b j5bVar = (j5b) obj;
                            j5b selectedCategory = h4aVar.n.getSelectedCategory();
                            q5a q5aVar2 = h4aVar.J;
                            if (selectedCategory != j5bVar) {
                                q5aVar2.u(j5bVar.a, false, false);
                                h4aVar.n.R1(j5bVar);
                                break;
                            } else {
                                q5aVar2.u(null, false, false);
                                h4aVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, g2i.d(-1, -1.0f, ws7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.y8));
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
        ofFloat.addUpdateListener(new f2a(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(t43.h);
        this.s.start();
    }

    public final void c(boolean z) {
        d5a d5aVar = this.w;
        if (!z) {
            if (d5aVar != null) {
                pm.r(d5aVar);
                this.w = null;
            }
            pm.U3(this.c, false, true);
            return;
        }
        if (d5aVar == null) {
            d5a d5aVar2 = new d5a(this, (byte) 0);
            this.w = d5aVar2;
            pm.i3(d5aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        f5a f5aVar;
        f5a f5aVar2;
        e0a e0aVar = this.f;
        byte b = e0aVar.k;
        l00 l00Var = this.h;
        if (b != 2 || ((l00Var.length() == 0 && ((f5aVar2 = this.n) == null || f5aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (l00Var.length() > 0 || ((f5aVar = this.n) != null && f5aVar.z3 > 0.5f && (f5aVar.u3 || f5aVar.getSelectedCategory() != null))) ? 1 : 0;
            e0aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? rf6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        q5a q5aVar = this.K;
        yi8 yi8Var = q5aVar.k0;
        h4a h4aVar = q5aVar.j0;
        q4a q4aVar = q5aVar.b0;
        if (q4aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = yi8Var.getX() + h4aVar.getX();
            float y = yi8Var.getY() + h4aVar.getY();
            y72 y72Var = (y72) q4aVar;
            n53 n53Var = (n53) y72Var.b;
            m53 m53Var = n53Var.a;
            c99 c99Var = (c99) y72Var.c;
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            c99Var.getDelegate().o1(canvas, rectF, 0.0f, m53Var.getX() + x, (n53Var.z == 1 ? m53Var.getY() - pm.m : m53Var.getY() + n53Var.c.getY()) + y, ws7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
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

    @Override // tue
    public final void updateColors() {
        FrameLayout frameLayout;
        wue wueVar = this.J.d1;
        try {
            e0a e0aVar = this.f;
            if (e0aVar != null) {
                e0aVar.a(ave.u0(ave.vf, wueVar));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int q1 = ave.q1(0.06f, ave.u0(ave.y8, wueVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (q1 != this.I) {
                    ave.B1(q1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = q1;
            }
        }
        ShapeDrawable Z = ave.Z(pm.M(18.0f), q1);
        this.H = Z;
        frameLayout.setBackground(Z);
        this.I = q1;
    }
}
