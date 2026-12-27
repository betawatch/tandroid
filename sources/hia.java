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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hia extends FrameLayout implements hrd {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ pja J;
    public final /* synthetic */ pja K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final lp3 d;
    public final View e;
    public final bea f;
    public final e10 h;
    public eja n;
    public float r;
    public ValueAnimator s;
    public ay9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hia(pja pjaVar, Context context, boolean z) {
        super(context);
        krd krdVar = pjaVar.d1;
        this.K = pjaVar;
        this.J = pjaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            qsd.h(ord.A8, krdVar, this);
        }
        int M = an.M(18.0f);
        int i = ord.tf;
        Drawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        frameLayout.setBackground(Z);
        qsd.j(frameLayout, Z, M2, null, krdVar);
        frameLayout.setClipToOutline(true);
        float M3 = an.M(18.0f);
        sk skVar = joe.a;
        frameLayout.setOutlineProvider(new hoe(0, M3));
        addView(frameLayout, tzg.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        bea beaVar = new bea();
        this.f = beaVar;
        beaVar.c(0, false, false);
        int i2 = ord.vf;
        beaVar.a(ord.u0(i2, krdVar));
        imageView.setImageDrawable(beaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: bja
            public final /* synthetic */ hia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                hia hiaVar = this.b;
                switch (b3) {
                    case 0:
                        e10 e10Var = hiaVar.h;
                        if (hiaVar.f.k == 1) {
                            e10Var.setText("");
                            hiaVar.J.u(null, true, false);
                            eja ejaVar = hiaVar.n;
                            if (ejaVar != null) {
                                ejaVar.R1(null);
                                hiaVar.n.S1(true, true);
                                hiaVar.n.P1();
                            }
                            e10Var.clearAnimation();
                            e10Var.animate().translationX(0.0f).setInterpolator(d93.h).start();
                            hiaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        pja pjaVar2 = hiaVar.J;
                        if (!pjaVar2.s()) {
                            pjaVar2.o();
                            hiaVar.h.requestFocus();
                            pjaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        e10 e10Var2 = hiaVar.h;
                        e10Var2.setText("");
                        hiaVar.J.u(null, true, false);
                        eja ejaVar2 = hiaVar.n;
                        if (ejaVar2 != null) {
                            ejaVar2.R1(null);
                            hiaVar.n.S1(true, true);
                        }
                        e10Var2.clearAnimation();
                        e10Var2.animate().translationX(0.0f).setInterpolator(d93.h).start();
                        hiaVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, tzg.e(36, 36, 51));
        lp3 lp3Var = new lp3(this, context, z);
        this.d = lp3Var;
        frameLayout.addView(lp3Var, tzg.d(-1, -1.0f, e38.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        e10 e10Var = new e10(this, context, krdVar, (byte) 3);
        this.h = e10Var;
        e10Var.addTextChangedListener(new is6(this, (byte) 14));
        e10Var.setBackground(null);
        e10Var.setPadding(0, 0, an.M(4.0f), 0);
        e10Var.setTextSize(1, 16.0f);
        e10Var.setHint(qo6.M0(2131745398, null));
        qsd.D(e10Var, i2, krdVar);
        qsd.X(e10Var, ord.A6, krdVar);
        e10Var.setImeOptions(268435459);
        qsd.l(e10Var, 30, ord.vi, krdVar);
        e10Var.setCursorSize(an.M(20.0f));
        e10Var.setGravity(19);
        e10Var.setCursorWidth(1.5f);
        e10Var.setMaxLines(1);
        e10Var.setSingleLine(true);
        e10Var.setLines(1);
        e10Var.setTranslationY(an.M(-1.0f));
        lp3Var.addView(e10Var, tzg.d(-1, -1.0f, e38.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = w50.e(context, R.drawable.gradient_right);
            qsd.x(this, e, i, krdVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            lp3Var.addView(view, tzg.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: bja
            public final /* synthetic */ hia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                hia hiaVar = this.b;
                switch (b3) {
                    case 0:
                        e10 e10Var2 = hiaVar.h;
                        if (hiaVar.f.k == 1) {
                            e10Var2.setText("");
                            hiaVar.J.u(null, true, false);
                            eja ejaVar = hiaVar.n;
                            if (ejaVar != null) {
                                ejaVar.R1(null);
                                hiaVar.n.S1(true, true);
                                hiaVar.n.P1();
                            }
                            e10Var2.clearAnimation();
                            e10Var2.animate().translationX(0.0f).setInterpolator(d93.h).start();
                            hiaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        pja pjaVar2 = hiaVar.J;
                        if (!pjaVar2.s()) {
                            pjaVar2.o();
                            hiaVar.h.requestFocus();
                            pjaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        e10 e10Var22 = hiaVar.h;
                        e10Var22.setText("");
                        hiaVar.J.u(null, true, false);
                        eja ejaVar2 = hiaVar.n;
                        if (ejaVar2 != null) {
                            ejaVar2.R1(null);
                            hiaVar.n.S1(true, true);
                        }
                        e10Var22.clearAnimation();
                        e10Var22.animate().translationX(0.0f).setInterpolator(d93.h).start();
                        hiaVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i3, krdVar), 1, an.M(15.0f));
        msd M4 = qsd.M(i3);
        imageView2.setBackground(d0);
        qsd.j(imageView2, d0, null, M4, krdVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: bja
            public final /* synthetic */ hia b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                hia hiaVar = this.b;
                switch (b32) {
                    case 0:
                        e10 e10Var2 = hiaVar.h;
                        if (hiaVar.f.k == 1) {
                            e10Var2.setText("");
                            hiaVar.J.u(null, true, false);
                            eja ejaVar = hiaVar.n;
                            if (ejaVar != null) {
                                ejaVar.R1(null);
                                hiaVar.n.S1(true, true);
                                hiaVar.n.P1();
                            }
                            e10Var2.clearAnimation();
                            e10Var2.animate().translationX(0.0f).setInterpolator(d93.h).start();
                            hiaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        pja pjaVar2 = hiaVar.J;
                        if (!pjaVar2.s()) {
                            pjaVar2.o();
                            hiaVar.h.requestFocus();
                            pjaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        e10 e10Var22 = hiaVar.h;
                        e10Var22.setText("");
                        hiaVar.J.u(null, true, false);
                        eja ejaVar2 = hiaVar.n;
                        if (ejaVar2 != null) {
                            ejaVar2.R1(null);
                            hiaVar.n.S1(true, true);
                        }
                        e10Var22.clearAnimation();
                        e10Var22.animate().translationX(0.0f).setInterpolator(d93.h).start();
                        hiaVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, tzg.e(36, 36, 53));
        if (tu5.d) {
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
        pja pjaVar = this.J;
        int i = pjaVar.d0;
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
                eja ejaVar = new eja(this, getContext(), i2, pjaVar.d1);
                this.n = ejaVar;
                ejaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                eja ejaVar2 = this.n;
                e10 e10Var = this.h;
                ejaVar2.setDontOccupyWidth((int) e10Var.getPaint().measureText(((Object) e10Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new qhe(this) { // from class: cja
                    public final /* synthetic */ hia b;

                    {
                        this.b = this;
                    }

                    @Override // qhe
                    public final void a(Object obj) {
                        byte b3 = b2;
                        hia hiaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                hiaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                hiaVar.b(num.intValue() > 0);
                                hiaVar.d(false);
                                break;
                            default:
                                ylb ylbVar = (ylb) obj;
                                ylb selectedCategory = hiaVar.n.getSelectedCategory();
                                pja pjaVar2 = hiaVar.J;
                                if (selectedCategory != ylbVar) {
                                    pjaVar2.u(ylbVar.a, false, false);
                                    hiaVar.n.R1(ylbVar);
                                    break;
                                } else {
                                    pjaVar2.u(null, false, false);
                                    hiaVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new qhe(this) { // from class: cja
                    public final /* synthetic */ hia b;

                    {
                        this.b = this;
                    }

                    @Override // qhe
                    public final void a(Object obj) {
                        byte b3 = b;
                        hia hiaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                hiaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                hiaVar.b(num.intValue() > 0);
                                hiaVar.d(false);
                                break;
                            default:
                                ylb ylbVar = (ylb) obj;
                                ylb selectedCategory = hiaVar.n.getSelectedCategory();
                                pja pjaVar2 = hiaVar.J;
                                if (selectedCategory != ylbVar) {
                                    pjaVar2.u(ylbVar.a, false, false);
                                    hiaVar.n.R1(ylbVar);
                                    break;
                                } else {
                                    pjaVar2.u(null, false, false);
                                    hiaVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, tzg.d(-1, -1.0f, e38.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            eja ejaVar3 = new eja(this, getContext(), i2, pjaVar.d1);
            this.n = ejaVar3;
            ejaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            eja ejaVar22 = this.n;
            e10 e10Var2 = this.h;
            ejaVar22.setDontOccupyWidth((int) e10Var2.getPaint().measureText(((Object) e10Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new qhe(this) { // from class: cja
                public final /* synthetic */ hia b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b3 = b2;
                    hia hiaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            hiaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            hiaVar.b(num.intValue() > 0);
                            hiaVar.d(false);
                            break;
                        default:
                            ylb ylbVar = (ylb) obj;
                            ylb selectedCategory = hiaVar.n.getSelectedCategory();
                            pja pjaVar2 = hiaVar.J;
                            if (selectedCategory != ylbVar) {
                                pjaVar2.u(ylbVar.a, false, false);
                                hiaVar.n.R1(ylbVar);
                                break;
                            } else {
                                pjaVar2.u(null, false, false);
                                hiaVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new qhe(this) { // from class: cja
                public final /* synthetic */ hia b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b3 = b;
                    hia hiaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            hiaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            hiaVar.b(num.intValue() > 0);
                            hiaVar.d(false);
                            break;
                        default:
                            ylb ylbVar = (ylb) obj;
                            ylb selectedCategory = hiaVar.n.getSelectedCategory();
                            pja pjaVar2 = hiaVar.J;
                            if (selectedCategory != ylbVar) {
                                pjaVar2.u(ylbVar.a, false, false);
                                hiaVar.n.R1(ylbVar);
                                break;
                            } else {
                                pjaVar2.u(null, false, false);
                                hiaVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, tzg.d(-1, -1.0f, e38.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.y8));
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
        ofFloat.addUpdateListener(new fga(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(d93.h);
        this.s.start();
    }

    public final void c(boolean z) {
        ay9 ay9Var = this.w;
        if (!z) {
            if (ay9Var != null) {
                an.r(ay9Var);
                this.w = null;
            }
            an.U3(this.c, false, true);
            return;
        }
        if (ay9Var == null) {
            ay9 ay9Var2 = new ay9(this, (byte) 28);
            this.w = ay9Var2;
            an.i3(ay9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        eja ejaVar;
        eja ejaVar2;
        bea beaVar = this.f;
        byte b = beaVar.k;
        e10 e10Var = this.h;
        if (b != 2 || ((e10Var.length() == 0 && ((ejaVar2 = this.n) == null || ejaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (e10Var.length() > 0 || ((ejaVar = this.n) != null && ejaVar.z3 > 0.5f && (ejaVar.u3 || ejaVar.getSelectedCategory() != null))) ? 1 : 0;
            beaVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? qo6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pja pjaVar = this.K;
        k79 k79Var = pjaVar.k0;
        hia hiaVar = pjaVar.j0;
        qia qiaVar = pjaVar.b0;
        if (qiaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = k79Var.getX() + hiaVar.getX();
            float y = k79Var.getY() + hiaVar.getY();
            eb2 eb2Var = (eb2) qiaVar;
            x93 x93Var = (x93) eb2Var.b;
            w93 w93Var = x93Var.a;
            vl9 vl9Var = (vl9) eb2Var.c;
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            vl9Var.getDelegate().s0(canvas, rectF, 0.0f, w93Var.getX() + x, (x93Var.z == 1 ? w93Var.getY() - an.m : w93Var.getY() + x93Var.c.getY()) + y, e38.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(52.0f), TLObject.FLAG_30));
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

    @Override // hrd
    public final void updateColors() {
        FrameLayout frameLayout;
        krd krdVar = this.J.d1;
        try {
            bea beaVar = this.f;
            if (beaVar != null) {
                beaVar.a(ord.u0(ord.vf, krdVar));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int q1 = ord.q1(0.06f, ord.u0(ord.y8, krdVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (q1 != this.I) {
                    ord.B1(q1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = q1;
            }
        }
        ShapeDrawable Z = ord.Z(an.M(18.0f), q1);
        this.H = Z;
        frameLayout.setBackground(Z);
        this.I = q1;
    }
}
