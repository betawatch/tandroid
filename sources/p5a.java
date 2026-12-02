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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class p5a extends FrameLayout implements ptb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ y6a G;
    public final /* synthetic */ y6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final dl3 d;
    public final View e;
    public final o1a f;
    public final oz h;
    public m6a n;
    public float r;
    public ValueAnimator s;
    public f1a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5a(y6a y6aVar, Context context, boolean z) {
        super(context);
        stb stbVar = y6aVar.a1;
        this.H = y6aVar;
        this.G = y6aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            vub.h(xtb.G8, stbVar, this);
        }
        int M = ol.M(18.0f);
        int i = xtb.zf;
        Drawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        frameLayout.setBackground(b0);
        vub.j(frameLayout, b0, M2, null, stbVar);
        frameLayout.setClipToOutline(true);
        float M3 = ol.M(18.0f);
        fj fjVar = aoc.a;
        frameLayout.setOutlineProvider(new ync(0, M3));
        addView(frameLayout, tye.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        o1a o1aVar = new o1a();
        this.f = o1aVar;
        o1aVar.c(0, false, false);
        int i2 = xtb.Bf;
        o1aVar.a(xtb.v0(i2, stbVar));
        imageView.setImageDrawable(o1aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j6a
            public final /* synthetic */ p5a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                p5a p5aVar = this.b;
                switch (b3) {
                    case 0:
                        oz ozVar = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            ozVar.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            ozVar.clearAnimation();
                            ozVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            p5aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        y6a y6aVar2 = p5aVar.G;
                        if (!y6aVar2.t()) {
                            y6aVar2.p();
                            p5aVar.h.requestFocus();
                            y6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        oz ozVar2 = p5aVar.h;
                        ozVar2.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        ozVar2.clearAnimation();
                        ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        p5aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, tye.e(36, 36, 51));
        dl3 dl3Var = new dl3(this, context, z);
        this.d = dl3Var;
        frameLayout.addView(dl3Var, tye.d(-1, -1.0f, es7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        oz ozVar = new oz(this, context, stbVar, (byte) 3);
        this.h = ozVar;
        ozVar.addTextChangedListener(new pl6(this, (byte) 10));
        ozVar.setBackground(null);
        ozVar.setPadding(0, 0, ol.M(4.0f), 0);
        ozVar.setTextSize(1, 16.0f);
        ozVar.setHint(pf6.M0(2131745551, null));
        vub.D(ozVar, i2, stbVar);
        vub.X(ozVar, xtb.G6, stbVar);
        ozVar.setImeOptions(268435459);
        vub.l(ozVar, 30, xtb.Di, stbVar);
        ozVar.setCursorSize(ol.M(20.0f));
        ozVar.setGravity(19);
        ozVar.setCursorWidth(1.5f);
        ozVar.setMaxLines(1);
        ozVar.setSingleLine(true);
        ozVar.setLines(1);
        ozVar.setTranslationY(ol.M(-1.0f));
        dl3Var.addView(ozVar, tye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = z00.e(context, R.drawable.gradient_right);
            vub.x(this, e, i, stbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            dl3Var.addView(view, tye.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: j6a
            public final /* synthetic */ p5a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                p5a p5aVar = this.b;
                switch (b3) {
                    case 0:
                        oz ozVar2 = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            ozVar2.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            p5aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        y6a y6aVar2 = p5aVar.G;
                        if (!y6aVar2.t()) {
                            y6aVar2.p();
                            p5aVar.h.requestFocus();
                            y6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        oz ozVar22 = p5aVar.h;
                        ozVar22.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        p5aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i3, stbVar), 1, ol.M(15.0f));
        rub M4 = vub.M(i3);
        imageView2.setBackground(f0);
        vub.j(imageView2, f0, null, M4, stbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: j6a
            public final /* synthetic */ p5a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                p5a p5aVar = this.b;
                switch (b32) {
                    case 0:
                        oz ozVar2 = p5aVar.h;
                        if (p5aVar.f.k == 1) {
                            ozVar2.setText("");
                            p5aVar.G.v(null, true, false);
                            m6a m6aVar = p5aVar.n;
                            if (m6aVar != null) {
                                m6aVar.P1(null);
                                p5aVar.n.Q1(true, true);
                                p5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            p5aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        y6a y6aVar2 = p5aVar.G;
                        if (!y6aVar2.t()) {
                            y6aVar2.p();
                            p5aVar.h.requestFocus();
                            y6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        oz ozVar22 = p5aVar.h;
                        ozVar22.setText("");
                        p5aVar.G.v(null, true, false);
                        m6a m6aVar2 = p5aVar.n;
                        if (m6aVar2 != null) {
                            m6aVar2.P1(null);
                            p5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        p5aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, tye.e(36, 36, 53));
        if (mm5.d) {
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
        y6a y6aVar = this.G;
        int i = y6aVar.a0;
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
                m6a m6aVar = new m6a(this, getContext(), i2, y6aVar.a1);
                this.n = m6aVar;
                m6aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                m6a m6aVar2 = this.n;
                oz ozVar = this.h;
                m6aVar2.setDontOccupyWidth((int) ozVar.getPaint().measureText(((Object) ozVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new qic(this) { // from class: k6a
                    public final /* synthetic */ p5a b;

                    {
                        this.b = this;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b3 = b2;
                        p5a p5aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                p5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                p5aVar.b(num.intValue() > 0);
                                p5aVar.d(false);
                                break;
                            default:
                                k8b k8bVar = (k8b) obj;
                                k8b selectedCategory = p5aVar.n.getSelectedCategory();
                                y6a y6aVar2 = p5aVar.G;
                                if (selectedCategory != k8bVar) {
                                    y6aVar2.v(k8bVar.a, false, false);
                                    p5aVar.n.P1(k8bVar);
                                    break;
                                } else {
                                    y6aVar2.v(null, false, false);
                                    p5aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new qic(this) { // from class: k6a
                    public final /* synthetic */ p5a b;

                    {
                        this.b = this;
                    }

                    @Override // qic
                    public final void a(Object obj) {
                        byte b3 = b;
                        p5a p5aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                p5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                p5aVar.b(num.intValue() > 0);
                                p5aVar.d(false);
                                break;
                            default:
                                k8b k8bVar = (k8b) obj;
                                k8b selectedCategory = p5aVar.n.getSelectedCategory();
                                y6a y6aVar2 = p5aVar.G;
                                if (selectedCategory != k8bVar) {
                                    y6aVar2.v(k8bVar.a, false, false);
                                    p5aVar.n.P1(k8bVar);
                                    break;
                                } else {
                                    y6aVar2.v(null, false, false);
                                    p5aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, tye.d(-1, -1.0f, es7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            m6a m6aVar3 = new m6a(this, getContext(), i2, y6aVar.a1);
            this.n = m6aVar3;
            m6aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            m6a m6aVar22 = this.n;
            oz ozVar2 = this.h;
            m6aVar22.setDontOccupyWidth((int) ozVar2.getPaint().measureText(((Object) ozVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new qic(this) { // from class: k6a
                public final /* synthetic */ p5a b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b3 = b2;
                    p5a p5aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            p5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            p5aVar.b(num.intValue() > 0);
                            p5aVar.d(false);
                            break;
                        default:
                            k8b k8bVar = (k8b) obj;
                            k8b selectedCategory = p5aVar.n.getSelectedCategory();
                            y6a y6aVar2 = p5aVar.G;
                            if (selectedCategory != k8bVar) {
                                y6aVar2.v(k8bVar.a, false, false);
                                p5aVar.n.P1(k8bVar);
                                break;
                            } else {
                                y6aVar2.v(null, false, false);
                                p5aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new qic(this) { // from class: k6a
                public final /* synthetic */ p5a b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b3 = b;
                    p5a p5aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            p5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            p5aVar.b(num.intValue() > 0);
                            p5aVar.d(false);
                            break;
                        default:
                            k8b k8bVar = (k8b) obj;
                            k8b selectedCategory = p5aVar.n.getSelectedCategory();
                            y6a y6aVar2 = p5aVar.G;
                            if (selectedCategory != k8bVar) {
                                y6aVar2.v(k8bVar.a, false, false);
                                p5aVar.n.P1(k8bVar);
                                break;
                            } else {
                                y6aVar2.v(null, false, false);
                                p5aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, tye.d(-1, -1.0f, es7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.E8));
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
        ofFloat.addUpdateListener(new p89(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(j63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        f1a f1aVar = this.w;
        if (!z) {
            if (f1aVar != null) {
                ol.r(f1aVar);
                this.w = null;
            }
            ol.Q3(this.c, false, true);
            return;
        }
        if (f1aVar == null) {
            f1a f1aVar2 = new f1a(this, (byte) 10);
            this.w = f1aVar2;
            ol.e3(f1aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        m6a m6aVar;
        m6a m6aVar2;
        o1a o1aVar = this.f;
        byte b = o1aVar.k;
        oz ozVar = this.h;
        if (b != 2 || ((ozVar.length() == 0 && ((m6aVar2 = this.n) == null || m6aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (ozVar.length() > 0 || ((m6aVar = this.n) != null && m6aVar.w3 > 0.5f && (m6aVar.r3 || m6aVar.getSelectedCategory() != null))) ? 1 : 0;
            o1aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? pf6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        y6a y6aVar = this.H;
        sw8 sw8Var = y6aVar.h0;
        p5a p5aVar = y6aVar.g0;
        y5a y5aVar = y6aVar.V;
        if (y5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = sw8Var.getX() + p5aVar.getX();
            float y = sw8Var.getY() + p5aVar.getY();
            e92 e92Var = (e92) y5aVar;
            d73 d73Var = (d73) e92Var.b;
            c73 c73Var = d73Var.a;
            r99 r99Var = (r99) e92Var.c;
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            r99Var.getDelegate().p(canvas, rectF, 0.0f, c73Var.getX() + x, (d73Var.z == 1 ? c73Var.getY() - ol.m : c73Var.getY() + d73Var.c.getY()) + y, es7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (mm5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(52.0f), TLObject.FLAG_30));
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

    @Override // ptb
    public final void updateColors() {
        FrameLayout frameLayout;
        stb stbVar = this.G.a1;
        try {
            o1a o1aVar = this.f;
            if (o1aVar != null) {
                o1aVar.a(xtb.v0(xtb.Bf, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = xtb.p1(0.06f, xtb.v0(xtb.E8, stbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    xtb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable b0 = xtb.b0(ol.M(18.0f), p1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = p1;
    }
}
