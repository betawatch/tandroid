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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iaa extends FrameLayout implements rle {
    public ShapeDrawable H;
    public int I;
    public final /* synthetic */ qba J;
    public final /* synthetic */ qba K;
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final mm3 d;
    public final View e;
    public final c6a f;
    public final p00 h;
    public fba n;
    public float r;
    public ValueAnimator s;
    public l8a w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iaa(qba qbaVar, Context context, boolean z) {
        super(context);
        ule uleVar = qbaVar.d1;
        this.K = qbaVar;
        this.J = qbaVar;
        final byte b = 0;
        this.x = false;
        final byte b2 = 1;
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        if (z) {
            ane.h(yle.A8, uleVar, this);
        }
        int M = nm.M(18.0f);
        int i = yle.tf;
        Drawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        frameLayout.setBackground(Z);
        ane.j(frameLayout, Z, M2, null, uleVar);
        frameLayout.setClipToOutline(true);
        float M3 = nm.M(18.0f);
        hk hkVar = uif.a;
        frameLayout.setOutlineProvider(new sif(0, M3));
        addView(frameLayout, euh.d(-1, 36.0f, 55, 8.0f, 12.0f, 8.0f, 8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        c6a c6aVar = new c6a();
        this.f = c6aVar;
        c6aVar.c(0, false, false);
        int i2 = yle.vf;
        c6aVar.a(yle.u0(i2, uleVar));
        imageView.setImageDrawable(c6aVar);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: cba
            public final /* synthetic */ iaa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                iaa iaaVar = this.b;
                switch (b3) {
                    case 0:
                        p00 p00Var = iaaVar.h;
                        if (iaaVar.f.k == 1) {
                            p00Var.setText("");
                            iaaVar.J.u(null, true, false);
                            fba fbaVar = iaaVar.n;
                            if (fbaVar != null) {
                                fbaVar.R1(null);
                                iaaVar.n.S1(true, true);
                                iaaVar.n.P1();
                            }
                            p00Var.clearAnimation();
                            p00Var.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            iaaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        qba qbaVar2 = iaaVar.J;
                        if (!qbaVar2.s()) {
                            qbaVar2.o();
                            iaaVar.h.requestFocus();
                            qbaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        p00 p00Var2 = iaaVar.h;
                        p00Var2.setText("");
                        iaaVar.J.u(null, true, false);
                        fba fbaVar2 = iaaVar.n;
                        if (fbaVar2 != null) {
                            fbaVar2.R1(null);
                            iaaVar.n.S1(true, true);
                        }
                        p00Var2.clearAnimation();
                        p00Var2.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        iaaVar.b(false);
                        break;
                }
            }
        });
        imageView.setClickable(false);
        imageView.setImportantForAccessibility(2);
        frameLayout.addView(imageView, euh.e(36, 36, 51));
        mm3 mm3Var = new mm3(this, context, z);
        this.d = mm3Var;
        frameLayout.addView(mm3Var, euh.d(-1, -1.0f, ex7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        p00 p00Var = new p00(this, context, uleVar, (byte) 3);
        this.h = p00Var;
        p00Var.addTextChangedListener(new i25(this, (byte) 19));
        p00Var.setBackground(null);
        p00Var.setPadding(0, 0, nm.M(4.0f), 0);
        p00Var.setTextSize(1, 16.0f);
        p00Var.setHint(fj6.M0(2131745365, null));
        ane.D(p00Var, i2, uleVar);
        ane.X(p00Var, yle.A6, uleVar);
        p00Var.setImeOptions(268435459);
        ane.l(p00Var, 30, yle.vi, uleVar);
        p00Var.setCursorSize(nm.M(20.0f));
        p00Var.setGravity(19);
        p00Var.setCursorWidth(1.5f);
        p00Var.setMaxLines(1);
        p00Var.setSingleLine(true);
        p00Var.setLines(1);
        p00Var.setTranslationY(nm.M(-1.0f));
        mm3Var.addView(p00Var, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 32.0f, 0.0f));
        if (z) {
            View view = new View(context);
            this.e = view;
            Drawable e = h50.e(context, R.drawable.gradient_right);
            ane.x(this, e, i, uleVar, PorterDuff.Mode.MULTIPLY);
            view.setBackground(e);
            view.setAlpha(0.0f);
            mm3Var.addView(view, euh.e(18, -1, 3));
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: cba
            public final /* synthetic */ iaa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                iaa iaaVar = this.b;
                switch (b3) {
                    case 0:
                        p00 p00Var2 = iaaVar.h;
                        if (iaaVar.f.k == 1) {
                            p00Var2.setText("");
                            iaaVar.J.u(null, true, false);
                            fba fbaVar = iaaVar.n;
                            if (fbaVar != null) {
                                fbaVar.R1(null);
                                iaaVar.n.S1(true, true);
                                iaaVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            iaaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        qba qbaVar2 = iaaVar.J;
                        if (!qbaVar2.s()) {
                            qbaVar2.o();
                            iaaVar.h.requestFocus();
                            qbaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        p00 p00Var22 = iaaVar.h;
                        p00Var22.setText("");
                        iaaVar.J.u(null, true, false);
                        fba fbaVar2 = iaaVar.n;
                        if (fbaVar2 != null) {
                            fbaVar2.R1(null);
                            iaaVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        iaaVar.b(false);
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(this));
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i3, uleVar), 1, nm.M(15.0f));
        wme M4 = ane.M(i3);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M4, uleVar);
        imageView2.setAlpha(0.0f);
        final byte b3 = 2;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: cba
            public final /* synthetic */ iaa b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b3;
                iaa iaaVar = this.b;
                switch (b32) {
                    case 0:
                        p00 p00Var2 = iaaVar.h;
                        if (iaaVar.f.k == 1) {
                            p00Var2.setText("");
                            iaaVar.J.u(null, true, false);
                            fba fbaVar = iaaVar.n;
                            if (fbaVar != null) {
                                fbaVar.R1(null);
                                iaaVar.n.S1(true, true);
                                iaaVar.n.P1();
                            }
                            p00Var2.clearAnimation();
                            p00Var2.animate().translationX(0.0f).setInterpolator(i63.h).start();
                            iaaVar.b(false);
                            break;
                        }
                        break;
                    case 1:
                        qba qbaVar2 = iaaVar.J;
                        if (!qbaVar2.s()) {
                            qbaVar2.o();
                            iaaVar.h.requestFocus();
                            qbaVar2.t(0, 0);
                            break;
                        }
                        break;
                    default:
                        p00 p00Var22 = iaaVar.h;
                        p00Var22.setText("");
                        iaaVar.J.u(null, true, false);
                        fba fbaVar2 = iaaVar.n;
                        if (fbaVar2 != null) {
                            fbaVar2.R1(null);
                            iaaVar.n.S1(true, true);
                        }
                        p00Var22.clearAnimation();
                        p00Var22.animate().translationX(0.0f).setInterpolator(i63.h).start();
                        iaaVar.b(false);
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, euh.e(36, 36, 53));
        if (gp5.d) {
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
        qba qbaVar = this.J;
        int i = qbaVar.d0;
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
                fba fbaVar = new fba(this, getContext(), i2, qbaVar.d1);
                this.n = fbaVar;
                fbaVar.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
                fba fbaVar2 = this.n;
                p00 p00Var = this.h;
                fbaVar2.setDontOccupyWidth((int) p00Var.getPaint().measureText(((Object) p00Var.getHint()) + ""));
                this.n.setOnScrollIntoOccupiedWidth(new ubf(this) { // from class: dba
                    public final /* synthetic */ iaa b;

                    {
                        this.b = this;
                    }

                    @Override // ubf
                    public final void a(Object obj) {
                        byte b3 = b2;
                        iaa iaaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                iaaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                iaaVar.b(num.intValue() > 0);
                                iaaVar.d(false);
                                break;
                            default:
                                jcb jcbVar = (jcb) obj;
                                jcb selectedCategory = iaaVar.n.getSelectedCategory();
                                qba qbaVar2 = iaaVar.J;
                                if (selectedCategory != jcbVar) {
                                    qbaVar2.u(jcbVar.a, false, false);
                                    iaaVar.n.R1(jcbVar);
                                    break;
                                } else {
                                    qbaVar2.u(null, false, false);
                                    iaaVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.n.setOnCategoryClick(new ubf(this) { // from class: dba
                    public final /* synthetic */ iaa b;

                    {
                        this.b = this;
                    }

                    @Override // ubf
                    public final void a(Object obj) {
                        byte b3 = b;
                        iaa iaaVar = this.b;
                        switch (b3) {
                            case 0:
                                Integer num = (Integer) obj;
                                iaaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                                iaaVar.b(num.intValue() > 0);
                                iaaVar.d(false);
                                break;
                            default:
                                jcb jcbVar = (jcb) obj;
                                jcb selectedCategory = iaaVar.n.getSelectedCategory();
                                qba qbaVar2 = iaaVar.J;
                                if (selectedCategory != jcbVar) {
                                    qbaVar2.u(jcbVar.a, false, false);
                                    iaaVar.n.R1(jcbVar);
                                    break;
                                } else {
                                    qbaVar2.u(null, false, false);
                                    iaaVar.n.R1(null);
                                    break;
                                }
                        }
                    }
                });
                this.a.addView(this.n, euh.d(-1, -1.0f, ex7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
            }
            i2 = 1;
            fba fbaVar3 = new fba(this, getContext(), i2, qbaVar.d1);
            this.n = fbaVar3;
            fbaVar3.setShownButtonsAtStart(i != 4 ? 6.5f : 4.5f);
            fba fbaVar22 = this.n;
            p00 p00Var2 = this.h;
            fbaVar22.setDontOccupyWidth((int) p00Var2.getPaint().measureText(((Object) p00Var2.getHint()) + ""));
            this.n.setOnScrollIntoOccupiedWidth(new ubf(this) { // from class: dba
                public final /* synthetic */ iaa b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b2;
                    iaa iaaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            iaaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            iaaVar.b(num.intValue() > 0);
                            iaaVar.d(false);
                            break;
                        default:
                            jcb jcbVar = (jcb) obj;
                            jcb selectedCategory = iaaVar.n.getSelectedCategory();
                            qba qbaVar2 = iaaVar.J;
                            if (selectedCategory != jcbVar) {
                                qbaVar2.u(jcbVar.a, false, false);
                                iaaVar.n.R1(jcbVar);
                                break;
                            } else {
                                qbaVar2.u(null, false, false);
                                iaaVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.n.setOnCategoryClick(new ubf(this) { // from class: dba
                public final /* synthetic */ iaa b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b;
                    iaa iaaVar = this.b;
                    switch (b3) {
                        case 0:
                            Integer num = (Integer) obj;
                            iaaVar.h.setTranslationX(-Math.max(0, num.intValue()));
                            iaaVar.b(num.intValue() > 0);
                            iaaVar.d(false);
                            break;
                        default:
                            jcb jcbVar = (jcb) obj;
                            jcb selectedCategory = iaaVar.n.getSelectedCategory();
                            qba qbaVar2 = iaaVar.J;
                            if (selectedCategory != jcbVar) {
                                qbaVar2.u(jcbVar.a, false, false);
                                iaaVar.n.R1(jcbVar);
                                break;
                            } else {
                                qbaVar2.u(null, false, false);
                                iaaVar.n.R1(null);
                                break;
                            }
                    }
                }
            });
            this.a.addView(this.n, euh.d(-1, -1.0f, ex7.D1, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.y8));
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
        ofFloat.addUpdateListener(new f8a(this, (byte) 2));
        this.s.setDuration(120L);
        this.s.setInterpolator(i63.h);
        this.s.start();
    }

    public final void c(boolean z) {
        l8a l8aVar = this.w;
        if (!z) {
            if (l8aVar != null) {
                nm.r(l8aVar);
                this.w = null;
            }
            nm.U3(this.c, false, true);
            return;
        }
        if (l8aVar == null) {
            l8a l8aVar2 = new l8a(this, (byte) 3);
            this.w = l8aVar2;
            nm.i3(l8aVar2, 340L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void d(boolean z) {
        fba fbaVar;
        fba fbaVar2;
        c6a c6aVar = this.f;
        byte b = c6aVar.k;
        p00 p00Var = this.h;
        if (b != 2 || ((p00Var.length() == 0 && ((fbaVar2 = this.n) == null || fbaVar2.getSelectedCategory() == null)) || z)) {
            ?? r6 = (p00Var.length() > 0 || ((fbaVar = this.n) != null && fbaVar.z3 > 0.5f && (fbaVar.u3 || fbaVar.getSelectedCategory() != null))) ? 1 : 0;
            c6aVar.b(r6);
            ImageView imageView = this.b;
            imageView.setClickable(r6);
            imageView.setContentDescription(r6 != 0 ? fj6.M0(2131754874, null) : null);
            imageView.setImportantForAccessibility(r6 != 0 ? 1 : 2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qba qbaVar = this.K;
        sn8 sn8Var = qbaVar.k0;
        iaa iaaVar = qbaVar.j0;
        raa raaVar = qbaVar.b0;
        if (raaVar != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float x = sn8Var.getX() + iaaVar.getX();
            float y = sn8Var.getY() + iaaVar.getY();
            f92 f92Var = (f92) raaVar;
            c73 c73Var = (c73) f92Var.b;
            b73 b73Var = c73Var.a;
            ne9 ne9Var = (ne9) f92Var.c;
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
            ne9Var.getDelegate().a0(canvas, rectF, 0.0f, b73Var.getX() + x, (c73Var.z == 1 ? b73Var.getY() - nm.m : b73Var.getY() + c73Var.c.getY()) + y, ex7.d4, true);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (gp5.b(this)) {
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

    @Override // rle
    public final void updateColors() {
        FrameLayout frameLayout;
        ule uleVar = this.J.d1;
        try {
            c6a c6aVar = this.f;
            if (c6aVar != null) {
                c6aVar.a(yle.u0(yle.vf, uleVar));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (!this.y || (frameLayout = this.a) == null) {
            return;
        }
        int q1 = yle.q1(0.06f, yle.u0(yle.y8, uleVar));
        if (this.H != null) {
            Drawable background = frameLayout.getBackground();
            ShapeDrawable shapeDrawable = this.H;
            if (background == shapeDrawable) {
                if (q1 != this.I) {
                    yle.B1(q1, shapeDrawable);
                    frameLayout.invalidate();
                }
                this.I = q1;
            }
        }
        ShapeDrawable Z = yle.Z(nm.M(18.0f), q1);
        this.H = Z;
        frameLayout.setBackground(Z);
        this.I = q1;
    }
}
