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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i7a extends FrameLayout implements kvb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ r8a G;
    public final /* synthetic */ r8a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final jl3 d;
    public final View e;
    public final f3a f;
    public final uz h;
    public f8a n;
    public float r;
    public ValueAnimator s;
    public lx9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7a(r8a r8aVar, Context context, boolean z) {
        super(context);
        nvb nvbVar = r8aVar.a1;
        this.H = r8aVar;
        this.G = r8aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            qwb.h(svb.G8, nvbVar, this);
        }
        int M = ul.M(18.0f);
        int i = svb.zf;
        Drawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        frameLayout.setBackground(b0);
        qwb.j(frameLayout, b0, M2, null, nvbVar);
        frameLayout.setClipToOutline(true);
        float M3 = ul.M(18.0f);
        mj mjVar = wpc.a;
        frameLayout.setOutlineProvider(new upc(0, M3));
        addView(frameLayout, n0f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        f3a f3aVar = new f3a();
        this.f = f3aVar;
        f3aVar.c(0, false, false);
        int i2 = svb.Bf;
        f3aVar.a(svb.w0(i2, nvbVar));
        imageView.setImageDrawable(f3aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c8a
            public final /* synthetic */ i7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                i7a i7aVar = this.b;
                switch (b3) {
                    case 0:
                        uz uzVar = i7aVar.h;
                        if (i7aVar.f.k == 1) {
                            uzVar.setText("");
                            i7aVar.G.v(null, true, false);
                            f8a f8aVar = i7aVar.n;
                            if (f8aVar != null) {
                                f8aVar.P1(null);
                                i7aVar.n.Q1(true, true);
                                i7aVar.n.N1();
                            }
                            uzVar.clearAnimation();
                            uzVar.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            i7aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        r8a r8aVar2 = i7aVar.G;
                        if (!r8aVar2.t()) {
                            r8aVar2.p();
                            i7aVar.h.requestFocus();
                            r8aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        uz uzVar2 = i7aVar.h;
                        uzVar2.setText("");
                        i7aVar.G.v(null, true, false);
                        f8a f8aVar2 = i7aVar.n;
                        if (f8aVar2 != null) {
                            f8aVar2.P1(null);
                            i7aVar.n.Q1(true, true);
                        }
                        uzVar2.clearAnimation();
                        uzVar2.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        i7aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, n0f.e(36, 36, 51));
        jl3 jl3Var = new jl3(this, context, z);
        this.d = jl3Var;
        frameLayout.addView(jl3Var, n0f.d(-1, -1.0f, yt7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        uz uzVar = new uz(this, context, nvbVar, (byte) 3);
        this.h = uzVar;
        uzVar.addTextChangedListener(new fm6(this, (byte) 10));
        uzVar.setBackground(null);
        uzVar.setPadding(0, 0, ul.M(4.0f), 0);
        uzVar.setTextSize(1, 16.0f);
        uzVar.setHint(fg6.M0(2131745509, null));
        qwb.D(uzVar, i2, nvbVar);
        qwb.X(uzVar, svb.G6, nvbVar);
        uzVar.setImeOptions(268435459);
        qwb.l(uzVar, 30, svb.Bi, nvbVar);
        uzVar.setCursorSize(ul.M(20.0f));
        uzVar.setGravity(19);
        uzVar.setCursorWidth(1.5f);
        uzVar.setMaxLines(1);
        uzVar.setSingleLine(true);
        uzVar.setLines(1);
        uzVar.setTranslationY(ul.M(-1.0f));
        jl3Var.addView(uzVar, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = f10.e(context, R.drawable.gradient_right);
            qwb.x(this, e, i, nvbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            jl3Var.addView(view, n0f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: c8a
            public final /* synthetic */ i7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                i7a i7aVar = this.b;
                switch (b3) {
                    case 0:
                        uz uzVar2 = i7aVar.h;
                        if (i7aVar.f.k == 1) {
                            uzVar2.setText("");
                            i7aVar.G.v(null, true, false);
                            f8a f8aVar = i7aVar.n;
                            if (f8aVar != null) {
                                f8aVar.P1(null);
                                i7aVar.n.Q1(true, true);
                                i7aVar.n.N1();
                            }
                            uzVar2.clearAnimation();
                            uzVar2.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            i7aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        r8a r8aVar2 = i7aVar.G;
                        if (!r8aVar2.t()) {
                            r8aVar2.p();
                            i7aVar.h.requestFocus();
                            r8aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        uz uzVar22 = i7aVar.h;
                        uzVar22.setText("");
                        i7aVar.G.v(null, true, false);
                        f8a f8aVar2 = i7aVar.n;
                        if (f8aVar2 != null) {
                            f8aVar2.P1(null);
                            i7aVar.n.Q1(true, true);
                        }
                        uzVar22.clearAnimation();
                        uzVar22.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        i7aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i3, nvbVar), 1, ul.M(15.0f));
        mwb M4 = qwb.M(i3);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M4, nvbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: c8a
            public final /* synthetic */ i7a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                i7a i7aVar = this.b;
                switch (b32) {
                    case 0:
                        uz uzVar2 = i7aVar.h;
                        if (i7aVar.f.k == 1) {
                            uzVar2.setText("");
                            i7aVar.G.v(null, true, false);
                            f8a f8aVar = i7aVar.n;
                            if (f8aVar != null) {
                                f8aVar.P1(null);
                                i7aVar.n.Q1(true, true);
                                i7aVar.n.N1();
                            }
                            uzVar2.clearAnimation();
                            uzVar2.animate().translationX(0.0f).setInterpolator(n63.h).start();
                            i7aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        r8a r8aVar2 = i7aVar.G;
                        if (!r8aVar2.t()) {
                            r8aVar2.p();
                            i7aVar.h.requestFocus();
                            r8aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        uz uzVar22 = i7aVar.h;
                        uzVar22.setText("");
                        i7aVar.G.v(null, true, false);
                        f8a f8aVar2 = i7aVar.n;
                        if (f8aVar2 != null) {
                            f8aVar2.P1(null);
                            i7aVar.n.Q1(true, true);
                        }
                        uzVar22.clearAnimation();
                        uzVar22.animate().translationX(0.0f).setInterpolator(n63.h).start();
                        i7aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, n0f.e(36, 36, 53));
        if (an5.d) {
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
        r8a r8aVar = this.G;
        int i = r8aVar.a0;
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
                f8a f8aVar = new f8a(this, getContext(), i2, r8aVar.a1);
                this.n = f8aVar;
                f8aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                f8a f8aVar2 = this.n;
                uz uzVar = this.h;
                f8aVar2.setDontOccupyWidth((int) uzVar.getPaint().measureText(((Object) uzVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new mkc(this) { // from class: d8a
                    public final /* synthetic */ i7a b;

                    {
                        this.b = this;
                    }

                    @Override // mkc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        i7a i7aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                i7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                i7aVar.b(num.intValue() > 0);
                                i7aVar.d(false);
                                break;
                            default:
                                gab gabVar = (gab) obj;
                                gab selectedCategory = i7aVar.n.getSelectedCategory();
                                r8a r8aVar2 = i7aVar.G;
                                if (selectedCategory != gabVar) {
                                    r8aVar2.v(gabVar.a, false, false);
                                    i7aVar.n.P1(gabVar);
                                    break;
                                } else {
                                    r8aVar2.v(null, false, false);
                                    i7aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new mkc(this) { // from class: d8a
                    public final /* synthetic */ i7a b;

                    {
                        this.b = this;
                    }

                    @Override // mkc
                    public final void a(Object obj) {
                        byte b3 = b;
                        i7a i7aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                i7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                i7aVar.b(num.intValue() > 0);
                                i7aVar.d(false);
                                break;
                            default:
                                gab gabVar = (gab) obj;
                                gab selectedCategory = i7aVar.n.getSelectedCategory();
                                r8a r8aVar2 = i7aVar.G;
                                if (selectedCategory != gabVar) {
                                    r8aVar2.v(gabVar.a, false, false);
                                    i7aVar.n.P1(gabVar);
                                    break;
                                } else {
                                    r8aVar2.v(null, false, false);
                                    i7aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, n0f.d(-1, -1.0f, yt7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            f8a f8aVar3 = new f8a(this, getContext(), i2, r8aVar.a1);
            this.n = f8aVar3;
            f8aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            f8a f8aVar22 = this.n;
            uz uzVar2 = this.h;
            f8aVar22.setDontOccupyWidth((int) uzVar2.getPaint().measureText(((Object) uzVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new mkc(this) { // from class: d8a
                public final /* synthetic */ i7a b;

                {
                    this.b = this;
                }

                @Override // mkc
                public final void a(Object obj) {
                    byte b3 = b2;
                    i7a i7aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            i7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            i7aVar.b(num.intValue() > 0);
                            i7aVar.d(false);
                            break;
                        default:
                            gab gabVar = (gab) obj;
                            gab selectedCategory = i7aVar.n.getSelectedCategory();
                            r8a r8aVar2 = i7aVar.G;
                            if (selectedCategory != gabVar) {
                                r8aVar2.v(gabVar.a, false, false);
                                i7aVar.n.P1(gabVar);
                                break;
                            } else {
                                r8aVar2.v(null, false, false);
                                i7aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new mkc(this) { // from class: d8a
                public final /* synthetic */ i7a b;

                {
                    this.b = this;
                }

                @Override // mkc
                public final void a(Object obj) {
                    byte b3 = b;
                    i7a i7aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            i7aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            i7aVar.b(num.intValue() > 0);
                            i7aVar.d(false);
                            break;
                        default:
                            gab gabVar = (gab) obj;
                            gab selectedCategory = i7aVar.n.getSelectedCategory();
                            r8a r8aVar2 = i7aVar.G;
                            if (selectedCategory != gabVar) {
                                r8aVar2.v(gabVar.a, false, false);
                                i7aVar.n.P1(gabVar);
                                break;
                            } else {
                                r8aVar2.v(null, false, false);
                                i7aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, n0f.d(-1, -1.0f, yt7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.E8));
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
        ofFloat.addUpdateListener(new n49(this, (byte) 26));
        this.s.setDuration(120L);
        this.s.setInterpolator(n63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        lx9 lx9Var = this.w;
        if (!z) {
            if (lx9Var != null) {
                ul.r(lx9Var);
                this.w = null;
            }
            ul.R3(this.c, false, true);
            return;
        }
        if (lx9Var == null) {
            lx9 lx9Var2 = new lx9(this, (byte) 15);
            this.w = lx9Var2;
            ul.f3(lx9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        f8a f8aVar;
        f8a f8aVar2;
        f3a f3aVar = this.f;
        byte b = f3aVar.k;
        uz uzVar = this.h;
        if (b != 2 || ((uzVar.length() == 0 && ((f8aVar2 = this.n) == null || f8aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (uzVar.length() > 0 || ((f8aVar = this.n) != null && f8aVar.x3 > 0.5f && (f8aVar.s3 || f8aVar.getSelectedCategory() != null))) ? 1 : 0;
            f3aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? fg6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        r8a r8aVar = this.H;
        gy8 gy8Var = r8aVar.h0;
        i7a i7aVar = r8aVar.g0;
        r7a r7aVar = r8aVar.V;
        if (r7aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = gy8Var.getX() + i7aVar.getX();
            float y = gy8Var.getY() + i7aVar.getY();
            j92 j92Var = (j92) r7aVar;
            h73 h73Var = (h73) j92Var.b;
            g73 g73Var = h73Var.a;
            ib9 ib9Var = (ib9) j92Var.c;
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            ib9Var.getDelegate().v(canvas, rectF, 0.0f, g73Var.getX() + x, (h73Var.z == 1 ? g73Var.getY() - ul.m : g73Var.getY() + h73Var.c.getY()) + y, yt7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (an5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(52.0f), TLObject.FLAG_30));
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

    @Override // kvb
    public final void updateColors() {
        FrameLayout frameLayout;
        nvb nvbVar = this.G.a1;
        try {
            f3a f3aVar = this.f;
            if (f3aVar != null) {
                f3aVar.a(svb.w0(svb.Bf, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int r1 = svb.r1(0.06f, svb.w0(svb.E8, nvbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (r1 != this.F) {
                    svb.C1(r1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = r1;
            }
        }
        ShapeDrawable b0 = svb.b0(ul.M(18.0f), r1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = r1;
    }
}
