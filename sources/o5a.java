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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o5a extends FrameLayout implements otb {
    public ShapeDrawable E;
    public int F;
    public final /* synthetic */ x6a G;
    public final /* synthetic */ x6a H;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final dl3 d;
    public final View e;
    public final n1a f;
    public final oz h;
    public l6a n;
    public float r;
    public ValueAnimator s;
    public e1a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5a(x6a x6aVar, Context context, boolean z) {
        super(context);
        rtb rtbVar = x6aVar.a1;
        this.H = x6aVar;
        this.G = x6aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            uub.h(wtb.G8, rtbVar, this);
        }
        int M = ol.M(18.0f);
        int i = wtb.zf;
        Drawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        frameLayout.setBackground(b0);
        uub.j(frameLayout, b0, M2, null, rtbVar);
        frameLayout.setClipToOutline(true);
        float M3 = ol.M(18.0f);
        fj fjVar = znc.a;
        frameLayout.setOutlineProvider(new xnc(0, M3));
        addView(frameLayout, sye.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        n1a n1aVar = new n1a();
        this.f = n1aVar;
        n1aVar.c(0, false, false);
        int i2 = wtb.Bf;
        n1aVar.a(wtb.v0(i2, rtbVar));
        imageView.setImageDrawable(n1aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: i6a
            public final /* synthetic */ o5a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                o5a o5aVar = this.b;
                switch (b3) {
                    case 0:
                        oz ozVar = o5aVar.h;
                        if (o5aVar.f.k == 1) {
                            ozVar.setText("");
                            o5aVar.G.v(null, true, false);
                            l6a l6aVar = o5aVar.n;
                            if (l6aVar != null) {
                                l6aVar.P1(null);
                                o5aVar.n.Q1(true, true);
                                o5aVar.n.N1();
                            }
                            ozVar.clearAnimation();
                            ozVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            o5aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        x6a x6aVar2 = o5aVar.G;
                        if (!x6aVar2.t()) {
                            x6aVar2.p();
                            o5aVar.h.requestFocus();
                            x6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        oz ozVar2 = o5aVar.h;
                        ozVar2.setText("");
                        o5aVar.G.v(null, true, false);
                        l6a l6aVar2 = o5aVar.n;
                        if (l6aVar2 != null) {
                            l6aVar2.P1(null);
                            o5aVar.n.Q1(true, true);
                        }
                        ozVar2.clearAnimation();
                        ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        o5aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, sye.e(36, 36, 51));
        dl3 dl3Var = new dl3(this, context, z);
        this.d = dl3Var;
        frameLayout.addView(dl3Var, sye.d(-1, -1.0f, ds7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        oz ozVar = new oz(this, context, rtbVar, (byte) 3);
        this.h = ozVar;
        ozVar.addTextChangedListener(new ol6(this, (byte) 10));
        ozVar.setBackground(null);
        ozVar.setPadding(0, 0, ol.M(4.0f), 0);
        ozVar.setTextSize(1, 16.0f);
        ozVar.setHint(of6.M0(2131745551, null));
        uub.D(ozVar, i2, rtbVar);
        uub.X(ozVar, wtb.G6, rtbVar);
        ozVar.setImeOptions(268435459);
        uub.l(ozVar, 30, wtb.Di, rtbVar);
        ozVar.setCursorSize(ol.M(20.0f));
        ozVar.setGravity(19);
        ozVar.setCursorWidth(1.5f);
        ozVar.setMaxLines(1);
        ozVar.setSingleLine(true);
        ozVar.setLines(1);
        ozVar.setTranslationY(ol.M(-1.0f));
        dl3Var.addView(ozVar, sye.d(-1, -1.0f, ds7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = z00.e(context, R.drawable.gradient_right);
            uub.x(this, e, i, rtbVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            dl3Var.addView(view, sye.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: i6a
            public final /* synthetic */ o5a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                o5a o5aVar = this.b;
                switch (b3) {
                    case 0:
                        oz ozVar2 = o5aVar.h;
                        if (o5aVar.f.k == 1) {
                            ozVar2.setText("");
                            o5aVar.G.v(null, true, false);
                            l6a l6aVar = o5aVar.n;
                            if (l6aVar != null) {
                                l6aVar.P1(null);
                                o5aVar.n.Q1(true, true);
                                o5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            o5aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        x6a x6aVar2 = o5aVar.G;
                        if (!x6aVar2.t()) {
                            x6aVar2.p();
                            o5aVar.h.requestFocus();
                            x6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        oz ozVar22 = o5aVar.h;
                        ozVar22.setText("");
                        o5aVar.G.v(null, true, false);
                        l6a l6aVar2 = o5aVar.n;
                        if (l6aVar2 != null) {
                            l6aVar2.P1(null);
                            o5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        o5aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i3, rtbVar), 1, ol.M(15.0f));
        qub M4 = uub.M(i3);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M4, rtbVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: i6a
            public final /* synthetic */ o5a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                o5a o5aVar = this.b;
                switch (b32) {
                    case 0:
                        oz ozVar2 = o5aVar.h;
                        if (o5aVar.f.k == 1) {
                            ozVar2.setText("");
                            o5aVar.G.v(null, true, false);
                            l6a l6aVar = o5aVar.n;
                            if (l6aVar != null) {
                                l6aVar.P1(null);
                                o5aVar.n.Q1(true, true);
                                o5aVar.n.N1();
                            }
                            ozVar2.clearAnimation();
                            ozVar2.animate().translationX(0.0f).setInterpolator(j63.h).start();
                            o5aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        x6a x6aVar2 = o5aVar.G;
                        if (!x6aVar2.t()) {
                            x6aVar2.p();
                            o5aVar.h.requestFocus();
                            x6aVar2.u(0, 0);
                            break;
                        }
                        break;
                    default:
                        oz ozVar22 = o5aVar.h;
                        ozVar22.setText("");
                        o5aVar.G.v(null, true, false);
                        l6a l6aVar2 = o5aVar.n;
                        if (l6aVar2 != null) {
                            l6aVar2.P1(null);
                            o5aVar.n.Q1(true, true);
                        }
                        ozVar22.clearAnimation();
                        ozVar22.animate().translationX(0.0f).setInterpolator(j63.h).start();
                        o5aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, sye.e(36, 36, 53));
        if (lm5.d) {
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
        x6a x6aVar = this.G;
        int i = x6aVar.a0;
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
                l6a l6aVar = new l6a(this, getContext(), i2, x6aVar.a1);
                this.n = l6aVar;
                l6aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                l6a l6aVar2 = this.n;
                oz ozVar = this.h;
                l6aVar2.setDontOccupyWidth((int) ozVar.getPaint().measureText(((Object) ozVar.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new pic(this) { // from class: j6a
                    public final /* synthetic */ o5a b;

                    {
                        this.b = this;
                    }

                    @Override // pic
                    public final void a(Object obj) {
                        byte b3 = b2;
                        o5a o5aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                o5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                o5aVar.b(num.intValue() > 0);
                                o5aVar.d(false);
                                break;
                            default:
                                j8b j8bVar = (j8b) obj;
                                j8b selectedCategory = o5aVar.n.getSelectedCategory();
                                x6a x6aVar2 = o5aVar.G;
                                if (selectedCategory != j8bVar) {
                                    x6aVar2.v(j8bVar.a, false, false);
                                    o5aVar.n.P1(j8bVar);
                                    break;
                                } else {
                                    x6aVar2.v(null, false, false);
                                    o5aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new pic(this) { // from class: j6a
                    public final /* synthetic */ o5a b;

                    {
                        this.b = this;
                    }

                    @Override // pic
                    public final void a(Object obj) {
                        byte b3 = b;
                        o5a o5aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                o5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                o5aVar.b(num.intValue() > 0);
                                o5aVar.d(false);
                                break;
                            default:
                                j8b j8bVar = (j8b) obj;
                                j8b selectedCategory = o5aVar.n.getSelectedCategory();
                                x6a x6aVar2 = o5aVar.G;
                                if (selectedCategory != j8bVar) {
                                    x6aVar2.v(j8bVar.a, false, false);
                                    o5aVar.n.P1(j8bVar);
                                    break;
                                } else {
                                    x6aVar2.v(null, false, false);
                                    o5aVar.n.P1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, sye.d(-1, -1.0f, ds7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            l6a l6aVar3 = new l6a(this, getContext(), i2, x6aVar.a1);
            this.n = l6aVar3;
            l6aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            l6a l6aVar22 = this.n;
            oz ozVar2 = this.h;
            l6aVar22.setDontOccupyWidth((int) ozVar2.getPaint().measureText(((Object) ozVar2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new pic(this) { // from class: j6a
                public final /* synthetic */ o5a b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b3 = b2;
                    o5a o5aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            o5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            o5aVar.b(num.intValue() > 0);
                            o5aVar.d(false);
                            break;
                        default:
                            j8b j8bVar = (j8b) obj;
                            j8b selectedCategory = o5aVar.n.getSelectedCategory();
                            x6a x6aVar2 = o5aVar.G;
                            if (selectedCategory != j8bVar) {
                                x6aVar2.v(j8bVar.a, false, false);
                                o5aVar.n.P1(j8bVar);
                                break;
                            } else {
                                x6aVar2.v(null, false, false);
                                o5aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new pic(this) { // from class: j6a
                public final /* synthetic */ o5a b;

                {
                    this.b = this;
                }

                @Override // pic
                public final void a(Object obj) {
                    byte b3 = b;
                    o5a o5aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            o5aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            o5aVar.b(num.intValue() > 0);
                            o5aVar.d(false);
                            break;
                        default:
                            j8b j8bVar = (j8b) obj;
                            j8b selectedCategory = o5aVar.n.getSelectedCategory();
                            x6a x6aVar2 = o5aVar.G;
                            if (selectedCategory != j8bVar) {
                                x6aVar2.v(j8bVar.a, false, false);
                                o5aVar.n.P1(j8bVar);
                                break;
                            } else {
                                x6aVar2.v(null, false, false);
                                o5aVar.n.P1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, sye.d(-1, -1.0f, ds7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.E8));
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
        ofFloat.addUpdateListener(new o89(this, (byte) 22));
        this.s.setDuration(120L);
        this.s.setInterpolator(j63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        e1a e1aVar = this.w;
        if (!z) {
            if (e1aVar != null) {
                ol.r(e1aVar);
                this.w = null;
            }
            ol.Q3(this.c, false, true);
            return;
        }
        if (e1aVar == null) {
            e1a e1aVar2 = new e1a(this, (byte) 10);
            this.w = e1aVar2;
            ol.e3(e1aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        l6a l6aVar;
        l6a l6aVar2;
        n1a n1aVar = this.f;
        byte b = n1aVar.k;
        oz ozVar = this.h;
        if (b != 2 || ((ozVar.length() == 0 && ((l6aVar2 = this.n) == null || l6aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (ozVar.length() > 0 || ((l6aVar = this.n) != null && l6aVar.w3 > 0.5f && (l6aVar.r3 || l6aVar.getSelectedCategory() != null))) ? 1 : 0;
            n1aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? of6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        x6a x6aVar = this.H;
        rw8 rw8Var = x6aVar.h0;
        o5a o5aVar = x6aVar.g0;
        x5a x5aVar = x6aVar.V;
        if (x5aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = rw8Var.getX() + o5aVar.getX();
            float y = rw8Var.getY() + o5aVar.getY();
            e92 e92Var = (e92) x5aVar;
            d73 d73Var = (d73) e92Var.b;
            c73 c73Var = d73Var.a;
            q99 q99Var = (q99) e92Var.c;
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            q99Var.getDelegate().p(canvas, rectF, 0.0f, c73Var.getX() + x, (d73Var.z == 1 ? c73Var.getY() - ol.m : c73Var.getY() + d73Var.c.getY()) + y, ds7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lm5.b(this)) {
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

    @Override // otb
    public final void updateColors() {
        FrameLayout frameLayout;
        rtb rtbVar = this.G.a1;
        try {
            n1a n1aVar = this.f;
            if (n1aVar != null) {
                n1aVar.a(wtb.v0(wtb.Bf, rtbVar));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int p1 = wtb.p1(0.06f, wtb.v0(wtb.E8, rtbVar));
        if (this.E != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.E;
            if (background == shapeDrawable) {
                if (p1 != this.F) {
                    wtb.A1(p1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.F = p1;
            }
        }
        ShapeDrawable b0 = wtb.b0(ol.M(18.0f), p1);
        this.E = b0;
        frameLayout.setBackground(b0);
        this.F = p1;
    }
}
