// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q34 extends FrameLayout implements ypd {
    public final bqd a;
    public final FrameLayout b;
    public final ImageView c;
    public final cda d;
    public final n7 e;
    public final int f;
    public p34 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public xfe x;

    public q34(Context context, bqd bqdVar) {
        super(context);
        this.f = -1;
        this.a = bqdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = an.M(18.0f);
        int i = fqd.uf;
        Drawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        frameLayout.setBackground(Z);
        hrd.j(frameLayout, Z, M2, null, bqdVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new sk((byte) 3));
        addView(frameLayout, hyg.d(-1, 36.0f, q28.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, hyg.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        cda cdaVar = new cda();
        this.d = cdaVar;
        final byte b2 = 0;
        cdaVar.c(0, false, false);
        int i2 = fqd.vf;
        cdaVar.a(fqd.u0(i2, bqdVar));
        imageView.setImageDrawable(cdaVar);
        frameLayout.addView(imageView, hyg.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        hrd.D(n7Var, i2, bqdVar);
        hrd.X(n7Var, fqd.A6, bqdVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(oo6.M0(2131745398, null));
        int i3 = fqd.vi;
        hrd.l(n7Var, 30, i3, bqdVar);
        hrd.l(n7Var, 36, i3, bqdVar);
        n7Var.setCursorSize(an.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(an.M(-2.0f));
        frameLayout2.addView(n7Var, hyg.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(bqdVar));
        int i4 = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i4, bqdVar), 1, an.M(15.0f));
        drd M3 = hrd.M(i4);
        imageView2.setBackground(d0);
        hrd.j(imageView2, d0, null, M3, bqdVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: n34
            public final /* synthetic */ q34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                q34 q34Var = this.b;
                switch (b3) {
                    case 0:
                        q34Var.b();
                        break;
                    default:
                        byte b4 = q34Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                q34Var.e.requestFocus();
                                break;
                            }
                        } else {
                            q34Var.b();
                            p34 p34Var = q34Var.h;
                            if (p34Var != null) {
                                p34Var.P1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, hyg.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: n34
            public final /* synthetic */ q34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                q34 q34Var = this.b;
                switch (b3) {
                    case 0:
                        q34Var.b();
                        break;
                    default:
                        byte b4 = q34Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                q34Var.e.requestFocus();
                                break;
                            }
                        } else {
                            q34Var.b();
                            p34 p34Var = q34Var.h;
                            if (p34Var != null) {
                                p34Var.P1();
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
            p34 p34Var = this.h;
            FrameLayout frameLayout = this.b;
            if (p34Var != null) {
                frameLayout.removeView(p34Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            p34 p34Var2 = new p34(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = p34Var2;
            n7 n7Var = this.e;
            p34Var2.setDontOccupyWidth(an.M(16.0f) + ((int) n7Var.getPaint().measureText(((Object) n7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new ege(this) { // from class: o34
                public final /* synthetic */ q34 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b3 = b;
                    q34 q34Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = q34Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            q34Var.d(false);
                            break;
                        default:
                            zkb zkbVar = (zkb) obj;
                            p34 p34Var3 = q34Var.h;
                            if (p34Var3 != null) {
                                zkb selectedCategory = p34Var3.getSelectedCategory();
                                p34 p34Var4 = q34Var.h;
                                if (selectedCategory != zkbVar) {
                                    p34Var4.R1(zkbVar);
                                    String str = zkbVar.a;
                                    int categoryIndex = q34Var.h.getCategoryIndex();
                                    xfe xfeVar = q34Var.x;
                                    if (xfeVar != null) {
                                        xfeVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    p34Var4.R1(null);
                                    xfe xfeVar2 = q34Var.x;
                                    if (xfeVar2 != null) {
                                        xfeVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new ege(this) { // from class: o34
                public final /* synthetic */ q34 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b3 = b2;
                    q34 q34Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = q34Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            q34Var.d(false);
                            break;
                        default:
                            zkb zkbVar = (zkb) obj;
                            p34 p34Var3 = q34Var.h;
                            if (p34Var3 != null) {
                                zkb selectedCategory = p34Var3.getSelectedCategory();
                                p34 p34Var4 = q34Var.h;
                                if (selectedCategory != zkbVar) {
                                    p34Var4.R1(zkbVar);
                                    String str = zkbVar.a;
                                    int categoryIndex = q34Var.h.getCategoryIndex();
                                    xfe xfeVar = q34Var.x;
                                    if (xfeVar != null) {
                                        xfeVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    p34Var4.R1(null);
                                    xfe xfeVar2 = q34Var.x;
                                    if (xfeVar2 != null) {
                                        xfeVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), hyg.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        xfe xfeVar = this.x;
        if (xfeVar != null) {
            xfeVar.a(null, -1);
        }
        p34 p34Var = this.h;
        if (p34Var != null) {
            p34Var.R1(null);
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
        p34 p34Var;
        p34 p34Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (!z2 || ((n7Var.length() == 0 && ((p34Var2 = this.h) == null || p34Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((n7Var.length() > 0 || ((p34Var = this.h) != null && p34Var.z3 > 0.5f && ((p34Var != null && p34Var.u3) || p34Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            cda cdaVar = this.d;
            bqd bqdVar = this.a;
            if (cdaVar != null) {
                cdaVar.a(fqd.u0(fqd.vf, bqdVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = fqd.vi;
                n7Var.setCursorColor(fqd.u0(i, bqdVar));
                n7Var.setHandlesColor(fqd.u0(i, bqdVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
