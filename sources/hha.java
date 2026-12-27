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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hha extends FrameLayout implements ypd {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ pia J;
    public final /* synthetic */ pia K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final kp3 d;
    public final View e;
    public final cda f;
    public final e10 h;
    public eia n;
    public float r;
    public ValueAnimator s;
    public bx9 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hha(pia piaVar, Context context, boolean z) {
        super(context);
        bqd bqdVar = piaVar.d1;
        this.K = piaVar;
        this.J = piaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            hrd.h(fqd.A8, bqdVar, this);
        }
        int M = an.M(18.0f);
        int i = fqd.tf;
        Drawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        frameLayout.setBackground(Z);
        hrd.j(frameLayout, Z, M2, null, bqdVar);
        frameLayout.setClipToOutline(true);
        float M3 = an.M(18.0f);
        sk skVar = ume.a;
        frameLayout.setOutlineProvider(new sme(0, M3));
        addView(frameLayout, hyg.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        cda cdaVar = new cda();
        this.f = cdaVar;
        cdaVar.c(0, false, false);
        int i2 = fqd.vf;
        cdaVar.a(fqd.u0(i2, bqdVar));
        imageView.setImageDrawable(cdaVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: bia
            public final /* synthetic */ hha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                hha hhaVar = this.b;
                switch (b3) {
                    case 0:
                        e10 e10Var = hhaVar.h;
                        if (hhaVar.f.k == 1) {
                            e10Var.setText("");
                            hhaVar.J.u(null, true, false);
                            eia eiaVar = hhaVar.n;
                            if (eiaVar != null) {
                                eiaVar.R1(null);
                                hhaVar.n.S1(true, true);
                                hhaVar.n.P1();
                            }
                            e10Var.clearAnimation();
                            e10Var.animate().translationX(0.0f).setInterpolator(c93.h).start();
                            hhaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        pia piaVar2 = hhaVar.J;
                        if (!piaVar2.s()) {
                            piaVar2.o();
                            hhaVar.h.requestFocus();
                            piaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        e10 e10Var2 = hhaVar.h;
                        e10Var2.setText("");
                        hhaVar.J.u(null, true, false);
                        eia eiaVar2 = hhaVar.n;
                        if (eiaVar2 != null) {
                            eiaVar2.R1(null);
                            hhaVar.n.S1(true, true);
                        }
                        e10Var2.clearAnimation();
                        e10Var2.animate().translationX(0.0f).setInterpolator(c93.h).start();
                        hhaVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, hyg.e(36, 36, 51));
        kp3 kp3Var = new kp3(this, context, z);
        this.d = kp3Var;
        frameLayout.addView(kp3Var, hyg.d(-1, -1.0f, q28.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        e10 e10Var = new e10(this, context, bqdVar, (byte) 3);
        this.h = e10Var;
        e10Var.addTextChangedListener(new gs6(this, (byte) 14));
        e10Var.setBackground(null);
        e10Var.setPadding(0, 0, an.M(4.0f), 0);
        e10Var.setTextSize(1, 16.0f);
        e10Var.setHint(oo6.M0(2131745398, null));
        hrd.D(e10Var, i2, bqdVar);
        hrd.X(e10Var, fqd.A6, bqdVar);
        e10Var.setImeOptions(268435459);
        hrd.l(e10Var, 30, fqd.vi, bqdVar);
        e10Var.setCursorSize(an.M(20.0f));
        e10Var.setGravity(19);
        e10Var.setCursorWidth(1.5f);
        e10Var.setMaxLines(1);
        e10Var.setSingleLine(true);
        e10Var.setLines(1);
        e10Var.setTranslationY(an.M(-1.0f));
        kp3Var.addView(e10Var, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = w50.e(context, R.drawable.gradient_right);
            hrd.x(this, e, i, bqdVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            kp3Var.addView(view, hyg.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: bia
            public final /* synthetic */ hha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                hha hhaVar = this.b;
                switch (b3) {
                    case 0:
                        e10 e10Var2 = hhaVar.h;
                        if (hhaVar.f.k == 1) {
                            e10Var2.setText("");
                            hhaVar.J.u(null, true, false);
                            eia eiaVar = hhaVar.n;
                            if (eiaVar != null) {
                                eiaVar.R1(null);
                                hhaVar.n.S1(true, true);
                                hhaVar.n.P1();
                            }
                            e10Var2.clearAnimation();
                            e10Var2.animate().translationX(0.0f).setInterpolator(c93.h).start();
                            hhaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        pia piaVar2 = hhaVar.J;
                        if (!piaVar2.s()) {
                            piaVar2.o();
                            hhaVar.h.requestFocus();
                            piaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        e10 e10Var22 = hhaVar.h;
                        e10Var22.setText("");
                        hhaVar.J.u(null, true, false);
                        eia eiaVar2 = hhaVar.n;
                        if (eiaVar2 != null) {
                            eiaVar2.R1(null);
                            hhaVar.n.S1(true, true);
                        }
                        e10Var22.clearAnimation();
                        e10Var22.animate().translationX(0.0f).setInterpolator(c93.h).start();
                        hhaVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(this));
        int i3 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i3, bqdVar), 1, an.M(15.0f));
        drd M4 = hrd.M(i3);
        imageView2.setBackground(d0);
        hrd.j(imageView2, d0, null, M4, bqdVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: bia
            public final /* synthetic */ hha b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                hha hhaVar = this.b;
                switch (b32) {
                    case 0:
                        e10 e10Var2 = hhaVar.h;
                        if (hhaVar.f.k == 1) {
                            e10Var2.setText("");
                            hhaVar.J.u(null, true, false);
                            eia eiaVar = hhaVar.n;
                            if (eiaVar != null) {
                                eiaVar.R1(null);
                                hhaVar.n.S1(true, true);
                                hhaVar.n.P1();
                            }
                            e10Var2.clearAnimation();
                            e10Var2.animate().translationX(0.0f).setInterpolator(c93.h).start();
                            hhaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        pia piaVar2 = hhaVar.J;
                        if (!piaVar2.s()) {
                            piaVar2.o();
                            hhaVar.h.requestFocus();
                            piaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        e10 e10Var22 = hhaVar.h;
                        e10Var22.setText("");
                        hhaVar.J.u(null, true, false);
                        eia eiaVar2 = hhaVar.n;
                        if (eiaVar2 != null) {
                            eiaVar2.R1(null);
                            hhaVar.n.S1(true, true);
                        }
                        e10Var22.clearAnimation();
                        e10Var22.animate().translationX(0.0f).setInterpolator(c93.h).start();
                        hhaVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, hyg.e(36, 36, 53));
        if (ru5.d) {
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
        pia piaVar = this.J;
        int i = piaVar.d0;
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
                eia eiaVar = new eia(this, getContext(), i2, piaVar.d1);
                this.n = eiaVar;
                eiaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                eia eiaVar2 = this.n;
                e10 e10Var = this.h;
                eiaVar2.setDontOccupyWidth((int) e10Var.getPaint().measureText(((Object) e10Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new ege(this) { // from class: cia
                    public final /* synthetic */ hha b;

                    {
                        this.b = this;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b3 = b2;
                        hha hhaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                hhaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                hhaVar.b(num.intValue() > 0);
                                hhaVar.d(false);
                                break;
                            default:
                                zkb zkbVar = (zkb) obj;
                                zkb selectedCategory = hhaVar.n.getSelectedCategory();
                                pia piaVar2 = hhaVar.J;
                                if (selectedCategory != zkbVar) {
                                    piaVar2.u(zkbVar.a, false, false);
                                    hhaVar.n.R1(zkbVar);
                                    break;
                                } else {
                                    piaVar2.u(null, false, false);
                                    hhaVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new ege(this) { // from class: cia
                    public final /* synthetic */ hha b;

                    {
                        this.b = this;
                    }

                    @Override // ege
                    public final void a(Object obj) {
                        byte b3 = b;
                        hha hhaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                hhaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                hhaVar.b(num.intValue() > 0);
                                hhaVar.d(false);
                                break;
                            default:
                                zkb zkbVar = (zkb) obj;
                                zkb selectedCategory = hhaVar.n.getSelectedCategory();
                                pia piaVar2 = hhaVar.J;
                                if (selectedCategory != zkbVar) {
                                    piaVar2.u(zkbVar.a, false, false);
                                    hhaVar.n.R1(zkbVar);
                                    break;
                                } else {
                                    piaVar2.u(null, false, false);
                                    hhaVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, hyg.d(-1, -1.0f, q28.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            eia eiaVar3 = new eia(this, getContext(), i2, piaVar.d1);
            this.n = eiaVar3;
            eiaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            eia eiaVar22 = this.n;
            e10 e10Var2 = this.h;
            eiaVar22.setDontOccupyWidth((int) e10Var2.getPaint().measureText(((Object) e10Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new ege(this) { // from class: cia
                public final /* synthetic */ hha b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b3 = b2;
                    hha hhaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            hhaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            hhaVar.b(num.intValue() > 0);
                            hhaVar.d(false);
                            break;
                        default:
                            zkb zkbVar = (zkb) obj;
                            zkb selectedCategory = hhaVar.n.getSelectedCategory();
                            pia piaVar2 = hhaVar.J;
                            if (selectedCategory != zkbVar) {
                                piaVar2.u(zkbVar.a, false, false);
                                hhaVar.n.R1(zkbVar);
                                break;
                            } else {
                                piaVar2.u(null, false, false);
                                hhaVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new ege(this) { // from class: cia
                public final /* synthetic */ hha b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b3 = b;
                    hha hhaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            hhaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            hhaVar.b(num.intValue() > 0);
                            hhaVar.d(false);
                            break;
                        default:
                            zkb zkbVar = (zkb) obj;
                            zkb selectedCategory = hhaVar.n.getSelectedCategory();
                            pia piaVar2 = hhaVar.J;
                            if (selectedCategory != zkbVar) {
                                piaVar2.u(zkbVar.a, false, false);
                                hhaVar.n.R1(zkbVar);
                                break;
                            } else {
                                piaVar2.u(null, false, false);
                                hhaVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, hyg.d(-1, -1.0f, q28.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.y8));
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
        ofFloat.addUpdateListener(new gfa(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(c93.h);
        this.s.start();
    }

    public final void c(boolean z) {
        bx9 bx9Var = this.w;
        if (!z) {
            if (bx9Var != null) {
                an.r(bx9Var);
                this.w = null;
            }
            an.U3(this.c, false, true);
            return;
        }
        if (bx9Var == null) {
            bx9 bx9Var2 = new bx9(this, (byte) 28);
            this.w = bx9Var2;
            an.i3(bx9Var2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        eia eiaVar;
        eia eiaVar2;
        cda cdaVar = this.f;
        byte b = cdaVar.k;
        e10 e10Var = this.h;
        if (b != 2 || ((e10Var.length() == 0 && ((eiaVar2 = this.n) == null || eiaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (e10Var.length() > 0 || ((eiaVar = this.n) != null && eiaVar.z3 > 0.5f && (eiaVar.u3 || eiaVar.getSelectedCategory() != null))) ? 1 : 0;
            cdaVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? oo6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pia piaVar = this.K;
        l69 l69Var = piaVar.k0;
        hha hhaVar = piaVar.j0;
        qha qhaVar = piaVar.b0;
        if (qhaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = l69Var.getX() + hhaVar.getX();
            float y = l69Var.getY() + hhaVar.getY();
            db2 db2Var = (db2) qhaVar;
            w93 w93Var = (w93) db2Var.b;
            v93 v93Var = w93Var.a;
            wk9 wk9Var = (wk9) db2Var.c;
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            wk9Var.getDelegate().r0(canvas, rectF, 0.0f, v93Var.getX() + x, (w93Var.z == 1 ? v93Var.getY() - an.m : v93Var.getY() + w93Var.c.getY()) + y, q28.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ru5.b(this)) {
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

    @Override // ypd
    public final void updateColors() {
        FrameLayout frameLayout;
        bqd bqdVar = this.J.d1;
        try {
            cda cdaVar = this.f;
            if (cdaVar != null) {
                cdaVar.a(fqd.u0(fqd.vf, bqdVar));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int q1 = fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (q1 != this.I) {
                    fqd.B1(q1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = q1;
            }
        }
        ShapeDrawable Z = fqd.Z(an.M(18.0f), q1);
        this.H = Z;
        frameLayout.setBackground(Z);
        this.I = q1;
    }
}
