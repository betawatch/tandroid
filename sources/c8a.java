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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c8a extends FrameLayout implements fwb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ m9a G;
    public final /* synthetic */ m9a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final nl3 d;
    public final View e;
    public final b4a f;
    public final a00 h;
    public a9a n;
    public float r;
    public ValueAnimator s;
    public ku9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8a(m9a m9aVar, Context context, boolean z) {
        super(context);
        iwb iwbVar = m9aVar.a1;
        this.H = m9aVar;
        this.G = m9aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            lxb.h(nwb.G8, iwbVar, this);
        }
        int M = bm.M(18.0f);
        int i = nwb.zf;
        Drawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        frameLayout.setBackground(b0);
        lxb.j(frameLayout, b0, M2, null, iwbVar);
        frameLayout.setClipToOutline(true);
        float M3 = bm.M(18.0f);
        sj sjVar = qqc.a;
        frameLayout.setOutlineProvider(new oqc(0, M3));
        addView(frameLayout, k1f.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        b4a b4aVar = new b4a();
        this.f = b4aVar;
        b4aVar.c(0, false, false);
        int i2 = nwb.Bf;
        b4aVar.a(nwb.w0(i2, iwbVar));
        imageView.setImageDrawable(b4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ c8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                c8a c8aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var = c8aVar.h;
                        if (c8aVar.f.k == 1) {
                            a00Var.setText("");
                            c8aVar.G.v(null, true, false);
                            a9a a9aVar = c8aVar.n;
                            if (a9aVar != null) {
                                a9aVar.P1(null);
                                c8aVar.n.Q1(true, true);
                                c8aVar.n.N1();
                            }
                            a00Var.clearAnimation();
                            a00Var.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            c8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        m9a m9aVar2 = c8aVar.G;
                        if (!m9aVar2.t()) {
                            m9aVar2.p();
                            c8aVar.h.requestFocus();
                            m9aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var2 = c8aVar.h;
                        a00Var2.setText("");
                        c8aVar.G.v(null, true, false);
                        a9a a9aVar2 = c8aVar.n;
                        if (a9aVar2 != null) {
                            a9aVar2.P1(null);
                            c8aVar.n.Q1(true, true);
                        }
                        a00Var2.clearAnimation();
                        a00Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        c8aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, k1f.e(36, 36, 51));
        nl3 nl3Var = new nl3(this, context, z);
        this.d = nl3Var;
        frameLayout.addView(nl3Var, k1f.d(-1, -1.0f, dv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        a00 a00Var = new a00(this, context, iwbVar, (byte) 3);
        this.h = a00Var;
        a00Var.addTextChangedListener(new sl6(this, (byte) 12));
        a00Var.setBackground(null);
        a00Var.setPadding(0, 0, bm.M(4.0f), 0);
        a00Var.setTextSize(1, 16.0f);
        a00Var.setHint(kh6.M0(2131745500, null));
        lxb.D(a00Var, i2, iwbVar);
        lxb.X(a00Var, nwb.G6, iwbVar);
        a00Var.setImeOptions(268435459);
        lxb.l(a00Var, 30, nwb.Bi, iwbVar);
        a00Var.setCursorSize(bm.M(20.0f));
        a00Var.setGravity(19);
        a00Var.setCursorWidth(1.5f);
        a00Var.setMaxLines(1);
        a00Var.setSingleLine(true);
        a00Var.setLines(1);
        a00Var.setTranslationY(bm.M(-1.0f));
        nl3Var.addView(a00Var, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = k10.e(context, R.drawable.gradient_right);
            lxb.x(this, e, i, iwbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            nl3Var.addView(view, k1f.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ c8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                c8a c8aVar = this.b;
                switch (b3) {
                    case 0:
                        a00 a00Var2 = c8aVar.h;
                        if (c8aVar.f.k == 1) {
                            a00Var2.setText("");
                            c8aVar.G.v(null, true, false);
                            a9a a9aVar = c8aVar.n;
                            if (a9aVar != null) {
                                a9aVar.P1(null);
                                c8aVar.n.Q1(true, true);
                                c8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            c8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        m9a m9aVar2 = c8aVar.G;
                        if (!m9aVar2.t()) {
                            m9aVar2.p();
                            c8aVar.h.requestFocus();
                            m9aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = c8aVar.h;
                        a00Var22.setText("");
                        c8aVar.G.v(null, true, false);
                        a9a a9aVar2 = c8aVar.n;
                        if (a9aVar2 != null) {
                            a9aVar2.P1(null);
                            c8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        c8aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i3, iwbVar), 1, bm.M(15.0f));
        hxb M4 = lxb.M(i3);
        imageView2.setBackground(f0);
        lxb.j(imageView2, f0, null, M4, iwbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ c8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                c8a c8aVar = this.b;
                switch (b32) {
                    case 0:
                        a00 a00Var2 = c8aVar.h;
                        if (c8aVar.f.k == 1) {
                            a00Var2.setText("");
                            c8aVar.G.v(null, true, false);
                            a9a a9aVar = c8aVar.n;
                            if (a9aVar != null) {
                                a9aVar.P1(null);
                                c8aVar.n.Q1(true, true);
                                c8aVar.n.N1();
                            }
                            a00Var2.clearAnimation();
                            a00Var2.animate().translationX(0.0f).setInterpolator(t63.h).start();
                            c8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        m9a m9aVar2 = c8aVar.G;
                        if (!m9aVar2.t()) {
                            m9aVar2.p();
                            c8aVar.h.requestFocus();
                            m9aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        a00 a00Var22 = c8aVar.h;
                        a00Var22.setText("");
                        c8aVar.G.v(null, true, false);
                        a9a a9aVar2 = c8aVar.n;
                        if (a9aVar2 != null) {
                            a9aVar2.P1(null);
                            c8aVar.n.Q1(true, true);
                        }
                        a00Var22.clearAnimation();
                        a00Var22.animate().translationX(0.0f).setInterpolator(t63.h).start();
                        c8aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, k1f.e(36, 36, 53));
        if (eo5.d) {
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
        m9a m9aVar = this.G;
        int i = m9aVar.a0;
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
                a9a a9aVar = new a9a(this, getContext(), i2, m9aVar.a1);
                this.n = a9aVar;
                a9aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                a9a a9aVar2 = this.n;
                a00 a00Var = this.h;
                a9aVar2.setDontOccupyWidth((int) a00Var.getPaint().measureText(((Object) a00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new glc(this) { // from class: x8a
                    public final /* synthetic */ c8a b;

                    {
                        this.b = this;
                    }

                    @Override // glc
                    public final void a(Object obj) {
                        byte b3 = b2;
                        c8a c8aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                c8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                c8aVar.b(num.intValue() > 0);
                                c8aVar.d(false);
                                break;
                            default:
                                bbb bbbVar = (bbb) obj;
                                bbb selectedCategory = c8aVar.n.getSelectedCategory();
                                m9a m9aVar2 = c8aVar.G;
                                if (selectedCategory != bbbVar) {
                                    m9aVar2.v(bbbVar.a, false, false);
                                    c8aVar.n.P1(bbbVar);
                                    break;
                                } else {
                                    m9aVar2.v(null, false, false);
                                    c8aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new glc(this) { // from class: x8a
                    public final /* synthetic */ c8a b;

                    {
                        this.b = this;
                    }

                    @Override // glc
                    public final void a(Object obj) {
                        byte b3 = b;
                        c8a c8aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                c8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                c8aVar.b(num.intValue() > 0);
                                c8aVar.d(false);
                                break;
                            default:
                                bbb bbbVar = (bbb) obj;
                                bbb selectedCategory = c8aVar.n.getSelectedCategory();
                                m9a m9aVar2 = c8aVar.G;
                                if (selectedCategory != bbbVar) {
                                    m9aVar2.v(bbbVar.a, false, false);
                                    c8aVar.n.P1(bbbVar);
                                    break;
                                } else {
                                    m9aVar2.v(null, false, false);
                                    c8aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, k1f.d(-1, -1.0f, dv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            a9a a9aVar3 = new a9a(this, getContext(), i2, m9aVar.a1);
            this.n = a9aVar3;
            a9aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            a9a a9aVar22 = this.n;
            a00 a00Var2 = this.h;
            a9aVar22.setDontOccupyWidth((int) a00Var2.getPaint().measureText(((Object) a00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new glc(this) { // from class: x8a
                public final /* synthetic */ c8a b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b3 = b2;
                    c8a c8aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            c8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            c8aVar.b(num.intValue() > 0);
                            c8aVar.d(false);
                            break;
                        default:
                            bbb bbbVar = (bbb) obj;
                            bbb selectedCategory = c8aVar.n.getSelectedCategory();
                            m9a m9aVar2 = c8aVar.G;
                            if (selectedCategory != bbbVar) {
                                m9aVar2.v(bbbVar.a, false, false);
                                c8aVar.n.P1(bbbVar);
                                break;
                            } else {
                                m9aVar2.v(null, false, false);
                                c8aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new glc(this) { // from class: x8a
                public final /* synthetic */ c8a b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b3 = b;
                    c8a c8aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            c8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            c8aVar.b(num.intValue() > 0);
                            c8aVar.d(false);
                            break;
                        default:
                            bbb bbbVar = (bbb) obj;
                            bbb selectedCategory = c8aVar.n.getSelectedCategory();
                            m9a m9aVar2 = c8aVar.G;
                            if (selectedCategory != bbbVar) {
                                m9aVar2.v(bbbVar.a, false, false);
                                c8aVar.n.P1(bbbVar);
                                break;
                            } else {
                                m9aVar2.v(null, false, false);
                                c8aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, k1f.d(-1, -1.0f, dv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.E8));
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
        ofFloat.addUpdateListener(new y8a(this, (byte) 0));
        this.s.setDuration(120L);
        this.s.setInterpolator(t63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        ku9 ku9Var = this.w;
        if (!z) {
            if (ku9Var != null) {
                bm.r(ku9Var);
                this.w = null;
            }
            bm.S3(this.c, false, true);
            return;
        }
        if (ku9Var == null) {
            ku9 ku9Var2 = new ku9(this, (byte) 21);
            this.w = ku9Var2;
            bm.g3(ku9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        a9a a9aVar;
        a9a a9aVar2;
        b4a b4aVar = this.f;
        byte b = b4aVar.k;
        a00 a00Var = this.h;
        if (b != 2 || ((a00Var.length() == 0 && ((a9aVar2 = this.n) == null || a9aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (a00Var.length() > 0 || ((a9aVar = this.n) != null && a9aVar.x3 > 0.5f && (a9aVar.s3 || a9aVar.getSelectedCategory() != null))) ? 1 : 0;
            b4aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? kh6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        m9a m9aVar = this.H;
        mz8 mz8Var = m9aVar.h0;
        c8a c8aVar = m9aVar.g0;
        l8a l8aVar = m9aVar.V;
        if (l8aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = mz8Var.getX() + c8aVar.getX();
            float y = mz8Var.getY() + c8aVar.getY();
            n92 n92Var = (n92) l8aVar;
            n73 n73Var = (n73) n92Var.b;
            m73 m73Var = n73Var.a;
            nc9 nc9Var = (nc9) n92Var.c;
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            nc9Var.getDelegate().r(canvas, rectF, 0.0f, m73Var.getX() + x, (n73Var.z == 1 ? m73Var.getY() - bm.m : m73Var.getY() + n73Var.c.getY()) + y, dv7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (eo5.b(this)) {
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

    @Override // fwb
    public final void updateColors() {
        FrameLayout frameLayout;
        iwb iwbVar = this.G.a1;
        try {
            b4a b4aVar = this.f;
            if (b4aVar != null) {
                b4aVar.a(nwb.w0(nwb.Bf, iwbVar));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int r1 = nwb.r1(0.06f, nwb.w0(nwb.E8, iwbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (r1 != this.F) {
                    nwb.C1(r1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = r1;
            }
        }
        ShapeDrawable b0 = nwb.b0(bm.M(18.0f), r1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = r1;
    }
}
