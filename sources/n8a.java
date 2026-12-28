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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n8a extends FrameLayout implements tie {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ v9a J;
    public final /* synthetic */ v9a K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final lm3 d;
    public final View e;
    public final h4a f;
    public final p00 h;
    public k9a n;
    public float r;
    public ValueAnimator s;
    public i7a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8a(v9a v9aVar, Context context, boolean z) {
        super(context);
        wie wieVar = v9aVar.d1;
        this.K = v9aVar;
        this.J = v9aVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            cke.h(aje.A8, wieVar, this);
        }
        int M = nm.M(18.0f);
        int i = aje.tf;
        Drawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        frameLayout.setBackground(Z);
        cke.j(frameLayout, Z, M2, null, wieVar);
        frameLayout.setClipToOutline(true);
        float M3 = nm.M(18.0f);
        hk hkVar = xef.a;
        frameLayout.setOutlineProvider(new vef(0, M3));
        addView(frameLayout, nqh.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        h4a h4aVar = new h4a();
        this.f = h4aVar;
        h4aVar.c(0, false, false);
        int i2 = aje.vf;
        h4aVar.a(aje.u0(i2, wieVar));
        imageView.setImageDrawable(h4aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: h9a
            public final /* synthetic */ n8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                n8a n8aVar = this.b;
                switch (b3) {
                    case 0:
                        p00 p00Var = n8aVar.h;
                        if (n8aVar.f.k == 1) {
                            p00Var.setText("");
                            n8aVar.J.u(null, true, false);
                            k9a k9aVar = n8aVar.n;
                            if (k9aVar != null) {
                                k9aVar.R1(null);
                                n8aVar.n.S1(true, true);
                                n8aVar.n.P1();
                            }
                            p00Var.clearAnimation();
                            p00Var.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            n8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        v9a v9aVar2 = n8aVar.J;
                        if (!v9aVar2.s()) {
                            v9aVar2.o();
                            n8aVar.h.requestFocus();
                            v9aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        p00 p00Var2 = n8aVar.h;
                        p00Var2.setText("");
                        n8aVar.J.u(null, true, false);
                        k9a k9aVar2 = n8aVar.n;
                        if (k9aVar2 != null) {
                            k9aVar2.R1(null);
                            n8aVar.n.S1(true, true);
                        }
                        p00Var2.clearAnimation();
                        p00Var2.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        n8aVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, nqh.e(36, 36, 51));
        lm3 lm3Var = new lm3(this, context, z);
        this.d = lm3Var;
        frameLayout.addView(lm3Var, nqh.d(-1, -1.0f, yv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        p00 p00Var = new p00(this, context, wieVar, (byte) 3);
        this.h = p00Var;
        p00Var.addTextChangedListener(new h25(this, (byte) 19));
        p00Var.setBackground(null);
        p00Var.setPadding(0, 0, nm.M(4.0f), 0);
        p00Var.setTextSize(1, 16.0f);
        p00Var.setHint(ki6.M0(2131745398, null));
        cke.D(p00Var, i2, wieVar);
        cke.X(p00Var, aje.A6, wieVar);
        p00Var.setImeOptions(268435459);
        cke.l(p00Var, 30, aje.vi, wieVar);
        p00Var.setCursorSize(nm.M(20.0f));
        p00Var.setGravity(19);
        p00Var.setCursorWidth(1.5f);
        p00Var.setMaxLines(1);
        p00Var.setSingleLine(true);
        p00Var.setLines(1);
        p00Var.setTranslationY(nm.M(-1.0f));
        lm3Var.addView(p00Var, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = h50.e(context, R.drawable.gradient_right);
            cke.x(this, e, i, wieVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            lm3Var.addView(view, nqh.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: h9a
            public final /* synthetic */ n8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                n8a n8aVar = this.b;
                switch (b3) {
                    case 0:
                        p00 p00Var2 = n8aVar.h;
                        if (n8aVar.f.k == 1) {
                            p00Var2.setText("");
                            n8aVar.J.u(null, true, false);
                            k9a k9aVar = n8aVar.n;
                            if (k9aVar != null) {
                                k9aVar.R1(null);
                                n8aVar.n.S1(true, true);
                                n8aVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            n8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        v9a v9aVar2 = n8aVar.J;
                        if (!v9aVar2.s()) {
                            v9aVar2.o();
                            n8aVar.h.requestFocus();
                            v9aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        p00 p00Var22 = n8aVar.h;
                        p00Var22.setText("");
                        n8aVar.J.u(null, true, false);
                        k9a k9aVar2 = n8aVar.n;
                        if (k9aVar2 != null) {
                            k9aVar2.R1(null);
                            n8aVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        n8aVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i3, wieVar), 1, nm.M(15.0f));
        yje M4 = cke.M(i3);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M4, wieVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: h9a
            public final /* synthetic */ n8a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                n8a n8aVar = this.b;
                switch (b32) {
                    case 0:
                        p00 p00Var2 = n8aVar.h;
                        if (n8aVar.f.k == 1) {
                            p00Var2.setText("");
                            n8aVar.J.u(null, true, false);
                            k9a k9aVar = n8aVar.n;
                            if (k9aVar != null) {
                                k9aVar.R1(null);
                                n8aVar.n.S1(true, true);
                                n8aVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(h63.h).start();
                            n8aVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        v9a v9aVar2 = n8aVar.J;
                        if (!v9aVar2.s()) {
                            v9aVar2.o();
                            n8aVar.h.requestFocus();
                            v9aVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        p00 p00Var22 = n8aVar.h;
                        p00Var22.setText("");
                        n8aVar.J.u(null, true, false);
                        k9a k9aVar2 = n8aVar.n;
                        if (k9aVar2 != null) {
                            k9aVar2.R1(null);
                            n8aVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(h63.h).start();
                        n8aVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, nqh.e(36, 36, 53));
        if (ep5.d) {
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
        v9a v9aVar = this.J;
        int i = v9aVar.d0;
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
                k9a k9aVar = new k9a(this, getContext(), i2, v9aVar.d1);
                this.n = k9aVar;
                k9aVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                k9a k9aVar2 = this.n;
                p00 p00Var = this.h;
                k9aVar2.setDontOccupyWidth((int) p00Var.getPaint().measureText(((Object) p00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new d8f(this) { // from class: i9a
                    public final /* synthetic */ n8a b;

                    {
                        this.b = this;
                    }

                    @Override // d8f
                    public final void a(Object obj) {
                        byte b3 = b2;
                        n8a n8aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                n8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                n8aVar.b(num.intValue() > 0);
                                n8aVar.d(false);
                                break;
                            default:
                                qab qabVar = (qab) obj;
                                qab selectedCategory = n8aVar.n.getSelectedCategory();
                                v9a v9aVar2 = n8aVar.J;
                                if (selectedCategory != qabVar) {
                                    v9aVar2.u(qabVar.a, false, false);
                                    n8aVar.n.R1(qabVar);
                                    break;
                                } else {
                                    v9aVar2.u(null, false, false);
                                    n8aVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new d8f(this) { // from class: i9a
                    public final /* synthetic */ n8a b;

                    {
                        this.b = this;
                    }

                    @Override // d8f
                    public final void a(Object obj) {
                        byte b3 = b;
                        n8a n8aVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                n8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                n8aVar.b(num.intValue() > 0);
                                n8aVar.d(false);
                                break;
                            default:
                                qab qabVar = (qab) obj;
                                qab selectedCategory = n8aVar.n.getSelectedCategory();
                                v9a v9aVar2 = n8aVar.J;
                                if (selectedCategory != qabVar) {
                                    v9aVar2.u(qabVar.a, false, false);
                                    n8aVar.n.R1(qabVar);
                                    break;
                                } else {
                                    v9aVar2.u(null, false, false);
                                    n8aVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, nqh.d(-1, -1.0f, yv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            k9a k9aVar3 = new k9a(this, getContext(), i2, v9aVar.d1);
            this.n = k9aVar3;
            k9aVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            k9a k9aVar22 = this.n;
            p00 p00Var2 = this.h;
            k9aVar22.setDontOccupyWidth((int) p00Var2.getPaint().measureText(((Object) p00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new d8f(this) { // from class: i9a
                public final /* synthetic */ n8a b;

                {
                    this.b = this;
                }

                @Override // d8f
                public final void a(Object obj) {
                    byte b3 = b2;
                    n8a n8aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            n8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            n8aVar.b(num.intValue() > 0);
                            n8aVar.d(false);
                            break;
                        default:
                            qab qabVar = (qab) obj;
                            qab selectedCategory = n8aVar.n.getSelectedCategory();
                            v9a v9aVar2 = n8aVar.J;
                            if (selectedCategory != qabVar) {
                                v9aVar2.u(qabVar.a, false, false);
                                n8aVar.n.R1(qabVar);
                                break;
                            } else {
                                v9aVar2.u(null, false, false);
                                n8aVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new d8f(this) { // from class: i9a
                public final /* synthetic */ n8a b;

                {
                    this.b = this;
                }

                @Override // d8f
                public final void a(Object obj) {
                    byte b3 = b;
                    n8a n8aVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            n8aVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            n8aVar.b(num.intValue() > 0);
                            n8aVar.d(false);
                            break;
                        default:
                            qab qabVar = (qab) obj;
                            qab selectedCategory = n8aVar.n.getSelectedCategory();
                            v9a v9aVar2 = n8aVar.J;
                            if (selectedCategory != qabVar) {
                                v9aVar2.u(qabVar.a, false, false);
                                n8aVar.n.R1(qabVar);
                                break;
                            } else {
                                v9aVar2.u(null, false, false);
                                n8aVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, nqh.d(-1, -1.0f, yv7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.y8));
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
        ofFloat.addUpdateListener(new k6a(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(h63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        i7a i7aVar = this.w;
        if (!z) {
            if (i7aVar != null) {
                nm.r(i7aVar);
                this.w = null;
            }
            nm.U3(this.c, false, true);
            return;
        }
        if (i7aVar == null) {
            i7a i7aVar2 = new i7a(this, (byte) 1);
            this.w = i7aVar2;
            nm.i3(i7aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        k9a k9aVar;
        k9a k9aVar2;
        h4a h4aVar = this.f;
        byte b = h4aVar.k;
        p00 p00Var = this.h;
        if (b != 2 || ((p00Var.length() == 0 && ((k9aVar2 = this.n) == null || k9aVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (p00Var.length() > 0 || ((k9aVar = this.n) != null && k9aVar.z3 > 0.5f && (k9aVar.u3 || k9aVar.getSelectedCategory() != null))) ? 1 : 0;
            h4aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? ki6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v9a v9aVar = this.K;
        am8 am8Var = v9aVar.k0;
        n8a n8aVar = v9aVar.j0;
        w8a w8aVar = v9aVar.b0;
        if (w8aVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = am8Var.getX() + n8aVar.getX();
            float y = am8Var.getY() + n8aVar.getY();
            e92 e92Var = (e92) w8aVar;
            b73 b73Var = (b73) e92Var.b;
            a73 a73Var = b73Var.a;
            vc9 vc9Var = (vc9) e92Var.c;
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            vc9Var.getDelegate().Z(canvas, rectF, 0.0f, a73Var.getX() + x, (b73Var.z == 1 ? a73Var.getY() - nm.m : a73Var.getY() + b73Var.c.getY()) + y, yv7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ep5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(52.0f), TLObject.FLAG_30));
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

    @Override // tie
    public final void updateColors() {
        FrameLayout frameLayout;
        wie wieVar = this.J.d1;
        try {
            h4a h4aVar = this.f;
            if (h4aVar != null) {
                h4aVar.a(aje.u0(aje.vf, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int q1 = aje.q1(0.06f, aje.u0(aje.y8, wieVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (q1 != this.I) {
                    aje.B1(q1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = q1;
            }
        }
        ShapeDrawable Z = aje.Z(nm.M(18.0f), q1);
        this.H = Z;
        frameLayout.setBackground(Z);
        this.I = q1;
    }
}
