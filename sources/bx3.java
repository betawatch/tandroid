// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bx3 extends FrameLayout implements hqb {
    public final kqb a;
    public final FrameLayout b;
    public final ImageView c;
    public final ny9 d;
    public final l7 e;
    public final int f;
    public ax3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public zec x;

    public bx3(Context context, kqb kqbVar) {
        super(context);
        this.f = -1;
        this.a = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = gl.M(18.0f);
        int i = pqb.Af;
        Drawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        frameLayout.setBackground(b0);
        nrb.j(frameLayout, b0, M2, null, kqbVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new xi((byte) 3));
        addView(frameLayout, que.d(-1, 36.0f, ep7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, que.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ny9 ny9Var = new ny9();
        this.d = ny9Var;
        final byte b2 = 0;
        ny9Var.c(0, false, false);
        int i2 = pqb.Bf;
        ny9Var.a(pqb.v0(i2, kqbVar));
        imageView.setImageDrawable(ny9Var);
        frameLayout.addView(imageView, que.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        nrb.D(l7Var, i2, kqbVar);
        nrb.X(l7Var, pqb.G6, kqbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(sc6.M0(2131745556, null));
        int i3 = pqb.Di;
        nrb.l(l7Var, 30, i3, kqbVar);
        nrb.l(l7Var, 36, i3, kqbVar);
        l7Var.setCursorSize(gl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(gl.M(-2.0f));
        frameLayout2.addView(l7Var, que.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(kqbVar));
        int i4 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i4, kqbVar), 1, gl.M(15.0f));
        jrb M3 = nrb.M(i4);
        imageView2.setBackground(f0);
        nrb.j(imageView2, f0, null, M3, kqbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: yw3
            public final /* synthetic */ bx3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                bx3 bx3Var = this.b;
                switch (b3) {
                    case 0:
                        bx3Var.b();
                        break;
                    default:
                        byte b4 = bx3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                bx3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            bx3Var.b();
                            ax3 ax3Var = bx3Var.h;
                            if (ax3Var != null) {
                                ax3Var.J1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, que.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yw3
            public final /* synthetic */ bx3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                bx3 bx3Var = this.b;
                switch (b3) {
                    case 0:
                        bx3Var.b();
                        break;
                    default:
                        byte b4 = bx3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                bx3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            bx3Var.b();
                            ax3 ax3Var = bx3Var.h;
                            if (ax3Var != null) {
                                ax3Var.J1();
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
            ax3 ax3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (ax3Var != null) {
                frameLayout.removeView(ax3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            ax3 ax3Var2 = new ax3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = ax3Var2;
            l7 l7Var = this.e;
            ax3Var2.setDontOccupyWidth(gl.M(16.0f) + ((int) l7Var.getPaint().measureText(((Object) l7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new gfc(this) { // from class: zw3
                public final /* synthetic */ bx3 b;

                {
                    this.b = this;
                }

                @Override // gfc
                public final void a(Object obj) {
                    byte b3 = b;
                    bx3 bx3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = bx3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            bx3Var.d(false);
                            break;
                        default:
                            f5b f5bVar = (f5b) obj;
                            ax3 ax3Var3 = bx3Var.h;
                            if (ax3Var3 != null) {
                                f5b selectedCategory = ax3Var3.getSelectedCategory();
                                ax3 ax3Var4 = bx3Var.h;
                                if (selectedCategory != f5bVar) {
                                    ax3Var4.L1(f5bVar);
                                    String str = f5bVar.a;
                                    int categoryIndex = bx3Var.h.getCategoryIndex();
                                    zec zecVar = bx3Var.x;
                                    if (zecVar != null) {
                                        zecVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    ax3Var4.L1(null);
                                    zec zecVar2 = bx3Var.x;
                                    if (zecVar2 != null) {
                                        zecVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new gfc(this) { // from class: zw3
                public final /* synthetic */ bx3 b;

                {
                    this.b = this;
                }

                @Override // gfc
                public final void a(Object obj) {
                    byte b3 = b2;
                    bx3 bx3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = bx3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            bx3Var.d(false);
                            break;
                        default:
                            f5b f5bVar = (f5b) obj;
                            ax3 ax3Var3 = bx3Var.h;
                            if (ax3Var3 != null) {
                                f5b selectedCategory = ax3Var3.getSelectedCategory();
                                ax3 ax3Var4 = bx3Var.h;
                                if (selectedCategory != f5bVar) {
                                    ax3Var4.L1(f5bVar);
                                    String str = f5bVar.a;
                                    int categoryIndex = bx3Var.h.getCategoryIndex();
                                    zec zecVar = bx3Var.x;
                                    if (zecVar != null) {
                                        zecVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    ax3Var4.L1(null);
                                    zec zecVar2 = bx3Var.x;
                                    if (zecVar2 != null) {
                                        zecVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), que.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        zec zecVar = this.x;
        if (zecVar != null) {
            zecVar.a(null, -1);
        }
        ax3 ax3Var = this.h;
        if (ax3Var != null) {
            ax3Var.L1(null);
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
        ax3 ax3Var;
        ax3 ax3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (!z2 || ((l7Var.length() == 0 && ((ax3Var2 = this.h) == null || ax3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((l7Var.length() > 0 || ((ax3Var = this.h) != null && ax3Var.w3 > 0.5f && ((ax3Var != null && ax3Var.r3) || ax3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        try {
            ny9 ny9Var = this.d;
            kqb kqbVar = this.a;
            if (ny9Var != null) {
                ny9Var.a(pqb.v0(pqb.Bf, kqbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = pqb.Di;
                l7Var.setCursorColor(pqb.v0(i, kqbVar));
                l7Var.setHandlesColor(pqb.v0(i, kqbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
