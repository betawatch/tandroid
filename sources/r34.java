// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r34 extends FrameLayout implements hrd {
    public final krd a;
    public final FrameLayout b;
    public final ImageView c;
    public final bea d;
    public final n7 e;
    public final int f;
    public q34 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public jhe x;

    public r34(Context context, krd krdVar) {
        super(context);
        this.f = -1;
        this.a = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = an.M(18.0f);
        int i = ord.uf;
        Drawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        frameLayout.setBackground(Z);
        qsd.j(frameLayout, Z, M2, null, krdVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new sk((byte) 3));
        addView(frameLayout, tzg.d(-1, 36.0f, e38.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, tzg.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        bea beaVar = new bea();
        this.d = beaVar;
        final byte b2 = 0;
        beaVar.c(0, false, false);
        int i2 = ord.vf;
        beaVar.a(ord.u0(i2, krdVar));
        imageView.setImageDrawable(beaVar);
        frameLayout.addView(imageView, tzg.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        qsd.D(n7Var, i2, krdVar);
        qsd.X(n7Var, ord.A6, krdVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(qo6.M0(2131745398, null));
        int i3 = ord.vi;
        qsd.l(n7Var, 30, i3, krdVar);
        qsd.l(n7Var, 36, i3, krdVar);
        n7Var.setCursorSize(an.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(an.M(-2.0f));
        frameLayout2.addView(n7Var, tzg.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(krdVar));
        int i4 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i4, krdVar), 1, an.M(15.0f));
        msd M3 = qsd.M(i4);
        imageView2.setBackground(d0);
        qsd.j(imageView2, d0, null, M3, krdVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: o34
            public final /* synthetic */ r34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                r34 r34Var = this.b;
                switch (b3) {
                    case 0:
                        r34Var.b();
                        break;
                    default:
                        byte b4 = r34Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                r34Var.e.requestFocus();
                                break;
                            }
                        } else {
                            r34Var.b();
                            q34 q34Var = r34Var.h;
                            if (q34Var != null) {
                                q34Var.P1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, tzg.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: o34
            public final /* synthetic */ r34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                r34 r34Var = this.b;
                switch (b3) {
                    case 0:
                        r34Var.b();
                        break;
                    default:
                        byte b4 = r34Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                r34Var.e.requestFocus();
                                break;
                            }
                        } else {
                            r34Var.b();
                            q34 q34Var = r34Var.h;
                            if (q34Var != null) {
                                q34Var.P1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
    }

    public final void a(int i, boolean z) {
        if (this.f != i || this.h == null) {
            q34 q34Var = this.h;
            FrameLayout frameLayout = this.b;
            if (q34Var != null) {
                frameLayout.removeView(q34Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            q34 q34Var2 = new q34(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = q34Var2;
            n7 n7Var = this.e;
            q34Var2.setDontOccupyWidth(an.M(16.0f) + ((int) n7Var.getPaint().measureText(((Object) n7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new qhe(this) { // from class: p34
                public final /* synthetic */ r34 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b3 = b;
                    r34 r34Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = r34Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            r34Var.d(false);
                            break;
                        default:
                            ylb ylbVar = (ylb) obj;
                            q34 q34Var3 = r34Var.h;
                            if (q34Var3 != null) {
                                ylb selectedCategory = q34Var3.getSelectedCategory();
                                q34 q34Var4 = r34Var.h;
                                if (selectedCategory != ylbVar) {
                                    q34Var4.R1(ylbVar);
                                    String str = ylbVar.a;
                                    int categoryIndex = r34Var.h.getCategoryIndex();
                                    jhe jheVar = r34Var.x;
                                    if (jheVar != null) {
                                        jheVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    q34Var4.R1(null);
                                    jhe jheVar2 = r34Var.x;
                                    if (jheVar2 != null) {
                                        jheVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new qhe(this) { // from class: p34
                public final /* synthetic */ r34 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b3 = b2;
                    r34 r34Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = r34Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            r34Var.d(false);
                            break;
                        default:
                            ylb ylbVar = (ylb) obj;
                            q34 q34Var3 = r34Var.h;
                            if (q34Var3 != null) {
                                ylb selectedCategory = q34Var3.getSelectedCategory();
                                q34 q34Var4 = r34Var.h;
                                if (selectedCategory != ylbVar) {
                                    q34Var4.R1(ylbVar);
                                    String str = ylbVar.a;
                                    int categoryIndex = r34Var.h.getCategoryIndex();
                                    jhe jheVar = r34Var.x;
                                    if (jheVar != null) {
                                        jheVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    q34Var4.R1(null);
                                    jhe jheVar2 = r34Var.x;
                                    if (jheVar2 != null) {
                                        jheVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), tzg.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        jhe jheVar = this.x;
        if (jheVar != null) {
            jheVar.a(null, -1);
        }
        q34 q34Var = this.h;
        if (q34Var != null) {
            q34Var.R1(null);
        }
    }

    public final void c(boolean z) {
        this.w = z;
        if (z) {
            this.d.b(2);
        } else {
            d(true);
        }
    }

    public final void d(boolean z) {
        q34 q34Var;
        q34 q34Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (!z2 || ((n7Var.length() == 0 && ((q34Var2 = this.h) == null || q34Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((n7Var.length() > 0 || ((q34Var = this.h) != null && q34Var.z3 > 0.5f && ((q34Var != null && q34Var.u3) || q34Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        try {
            bea beaVar = this.d;
            krd krdVar = this.a;
            if (beaVar != null) {
                beaVar.a(ord.u0(ord.vf, krdVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = ord.vi;
                n7Var.setCursorColor(ord.u0(i, krdVar));
                n7Var.setHandlesColor(ord.u0(i, krdVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
