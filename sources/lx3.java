// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lx3 extends FrameLayout implements xue {
    public final ave a;
    public final FrameLayout b;
    public final ImageView c;
    public final uv9 d;
    public final n7 e;
    public final int f;
    public kx3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public qjf x;

    public lx3(Context context, ave aveVar) {
        super(context);
        this.f = -1;
        this.a = aveVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = pm.M(18.0f);
        int i = eve.uf;
        Drawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        frameLayout.setBackground(Z);
        fwe.j(frameLayout, Z, M2, null, aveVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new jk((byte) 3));
        addView(frameLayout, f2i.d(-1, 36.0f, jq7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, f2i.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uv9 uv9Var = new uv9();
        this.d = uv9Var;
        final byte b2 = 0;
        uv9Var.c(0, false, false);
        int i2 = eve.vf;
        uv9Var.a(eve.u0(i2, aveVar));
        imageView.setImageDrawable(uv9Var);
        frameLayout.addView(imageView, f2i.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        fwe.D(n7Var, i2, aveVar);
        fwe.X(n7Var, eve.A6, aveVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(md6.M0(2131745365, null));
        int i3 = eve.vi;
        fwe.l(n7Var, 30, i3, aveVar);
        fwe.l(n7Var, 36, i3, aveVar);
        n7Var.setCursorSize(pm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(pm.M(-2.0f));
        frameLayout2.addView(n7Var, f2i.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new u(this, (byte) 25));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(aveVar));
        int i4 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i4, aveVar), 1, pm.M(15.0f));
        bwe M3 = fwe.M(i4);
        imageView2.setBackground(d0);
        fwe.j(imageView2, d0, null, M3, aveVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ix3
            public final /* synthetic */ lx3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                lx3 lx3Var = this.b;
                switch (b3) {
                    case 0:
                        lx3Var.b();
                        break;
                    default:
                        byte b4 = lx3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                lx3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            lx3Var.b();
                            kx3 kx3Var = lx3Var.h;
                            if (kx3Var != null) {
                                kx3Var.P1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, f2i.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ix3
            public final /* synthetic */ lx3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                lx3 lx3Var = this.b;
                switch (b3) {
                    case 0:
                        lx3Var.b();
                        break;
                    default:
                        byte b4 = lx3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                lx3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            lx3Var.b();
                            kx3 kx3Var = lx3Var.h;
                            if (kx3Var != null) {
                                kx3Var.P1();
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
            kx3 kx3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (kx3Var != null) {
                frameLayout.removeView(kx3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            kx3 kx3Var2 = new kx3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = kx3Var2;
            n7 n7Var = this.e;
            kx3Var2.setDontOccupyWidth(pm.M(16.0f) + ((int) n7Var.getPaint().measureText(((Object) n7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new xjf(this) { // from class: jx3
                public final /* synthetic */ lx3 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b3 = b;
                    lx3 lx3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = lx3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            lx3Var.d(false);
                            break;
                        default:
                            j0b j0bVar = (j0b) obj;
                            kx3 kx3Var3 = lx3Var.h;
                            if (kx3Var3 != null) {
                                j0b selectedCategory = kx3Var3.getSelectedCategory();
                                kx3 kx3Var4 = lx3Var.h;
                                if (selectedCategory != j0bVar) {
                                    kx3Var4.R1(j0bVar);
                                    String str = j0bVar.a;
                                    int categoryIndex = lx3Var.h.getCategoryIndex();
                                    qjf qjfVar = lx3Var.x;
                                    if (qjfVar != null) {
                                        qjfVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    kx3Var4.R1(null);
                                    qjf qjfVar2 = lx3Var.x;
                                    if (qjfVar2 != null) {
                                        qjfVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new xjf(this) { // from class: jx3
                public final /* synthetic */ lx3 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b3 = b2;
                    lx3 lx3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = lx3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            lx3Var.d(false);
                            break;
                        default:
                            j0b j0bVar = (j0b) obj;
                            kx3 kx3Var3 = lx3Var.h;
                            if (kx3Var3 != null) {
                                j0b selectedCategory = kx3Var3.getSelectedCategory();
                                kx3 kx3Var4 = lx3Var.h;
                                if (selectedCategory != j0bVar) {
                                    kx3Var4.R1(j0bVar);
                                    String str = j0bVar.a;
                                    int categoryIndex = lx3Var.h.getCategoryIndex();
                                    qjf qjfVar = lx3Var.x;
                                    if (qjfVar != null) {
                                        qjfVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    kx3Var4.R1(null);
                                    qjf qjfVar2 = lx3Var.x;
                                    if (qjfVar2 != null) {
                                        qjfVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), f2i.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        qjf qjfVar = this.x;
        if (qjfVar != null) {
            qjfVar.a(null, -1);
        }
        kx3 kx3Var = this.h;
        if (kx3Var != null) {
            kx3Var.R1(null);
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
        kx3 kx3Var;
        kx3 kx3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (!z2 || ((n7Var.length() == 0 && ((kx3Var2 = this.h) == null || kx3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((n7Var.length() > 0 || ((kx3Var = this.h) != null && kx3Var.z3 > 0.5f && ((kx3Var != null && kx3Var.u3) || kx3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        try {
            uv9 uv9Var = this.d;
            ave aveVar = this.a;
            if (uv9Var != null) {
                uv9Var.a(eve.u0(eve.vf, aveVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = eve.vi;
                n7Var.setCursorColor(eve.u0(i, aveVar));
                n7Var.setHandlesColor(eve.u0(i, aveVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
