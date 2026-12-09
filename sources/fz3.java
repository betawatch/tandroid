// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fz3 extends FrameLayout implements fwb {
    public final iwb a;
    public final FrameLayout b;
    public final ImageView c;
    public final b4a d;
    public final n7 e;
    public final int f;
    public ez3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public zkc x;

    public fz3(Context context, iwb iwbVar) {
        super(context);
        this.f = -1;
        this.a = iwbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = bm.M(18.0f);
        int i = nwb.Af;
        Drawable b0 = nwb.b0(M, nwb.w0(i, iwbVar));
        hxb M2 = lxb.M(i);
        frameLayout.setBackground(b0);
        lxb.j(frameLayout, b0, M2, null, iwbVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new sj((byte) 3));
        addView(frameLayout, k1f.d(-1, 36.0f, dv7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, k1f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        b4a b4aVar = new b4a();
        this.d = b4aVar;
        final byte b2 = 0;
        b4aVar.c(0, false, false);
        int i2 = nwb.Bf;
        b4aVar.a(nwb.w0(i2, iwbVar));
        imageView.setImageDrawable(b4aVar);
        frameLayout.addView(imageView, k1f.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        lxb.D(n7Var, i2, iwbVar);
        lxb.X(n7Var, nwb.G6, iwbVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(kh6.M0(2131745500, null));
        int i3 = nwb.Bi;
        lxb.l(n7Var, 30, i3, iwbVar);
        lxb.l(n7Var, 36, i3, iwbVar);
        n7Var.setCursorSize(bm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(bm.M(-2.0f));
        frameLayout2.addView(n7Var, k1f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(iwbVar));
        int i4 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i4, iwbVar), 1, bm.M(15.0f));
        hxb M3 = lxb.M(i4);
        imageView2.setBackground(f0);
        lxb.j(imageView2, f0, null, M3, iwbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: cz3
            public final /* synthetic */ fz3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                fz3 fz3Var = this.b;
                switch (b3) {
                    case 0:
                        fz3Var.b();
                        break;
                    default:
                        byte b4 = fz3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                fz3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            fz3Var.b();
                            ez3 ez3Var = fz3Var.h;
                            if (ez3Var != null) {
                                ez3Var.N1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, k1f.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: cz3
            public final /* synthetic */ fz3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                fz3 fz3Var = this.b;
                switch (b3) {
                    case 0:
                        fz3Var.b();
                        break;
                    default:
                        byte b4 = fz3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                fz3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            fz3Var.b();
                            ez3 ez3Var = fz3Var.h;
                            if (ez3Var != null) {
                                ez3Var.N1();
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
            ez3 ez3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (ez3Var != null) {
                frameLayout.removeView(ez3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            ez3 ez3Var2 = new ez3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = ez3Var2;
            n7 n7Var = this.e;
            ez3Var2.setDontOccupyWidth(bm.M(16.0f) + ((int) n7Var.getPaint().measureText(((Object) n7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new glc(this) { // from class: dz3
                public final /* synthetic */ fz3 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b3 = b;
                    fz3 fz3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = fz3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            fz3Var.d(false);
                            break;
                        default:
                            bbb bbbVar = (bbb) obj;
                            ez3 ez3Var3 = fz3Var.h;
                            if (ez3Var3 != null) {
                                bbb selectedCategory = ez3Var3.getSelectedCategory();
                                ez3 ez3Var4 = fz3Var.h;
                                if (selectedCategory != bbbVar) {
                                    ez3Var4.P1(bbbVar);
                                    String str = bbbVar.a;
                                    int categoryIndex = fz3Var.h.getCategoryIndex();
                                    zkc zkcVar = fz3Var.x;
                                    if (zkcVar != null) {
                                        zkcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    ez3Var4.P1(null);
                                    zkc zkcVar2 = fz3Var.x;
                                    if (zkcVar2 != null) {
                                        zkcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new glc(this) { // from class: dz3
                public final /* synthetic */ fz3 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b3 = b2;
                    fz3 fz3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = fz3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            fz3Var.d(false);
                            break;
                        default:
                            bbb bbbVar = (bbb) obj;
                            ez3 ez3Var3 = fz3Var.h;
                            if (ez3Var3 != null) {
                                bbb selectedCategory = ez3Var3.getSelectedCategory();
                                ez3 ez3Var4 = fz3Var.h;
                                if (selectedCategory != bbbVar) {
                                    ez3Var4.P1(bbbVar);
                                    String str = bbbVar.a;
                                    int categoryIndex = fz3Var.h.getCategoryIndex();
                                    zkc zkcVar = fz3Var.x;
                                    if (zkcVar != null) {
                                        zkcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    ez3Var4.P1(null);
                                    zkc zkcVar2 = fz3Var.x;
                                    if (zkcVar2 != null) {
                                        zkcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), k1f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        zkc zkcVar = this.x;
        if (zkcVar != null) {
            zkcVar.a(null, -1);
        }
        ez3 ez3Var = this.h;
        if (ez3Var != null) {
            ez3Var.P1(null);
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
        ez3 ez3Var;
        ez3 ez3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (!z2 || ((n7Var.length() == 0 && ((ez3Var2 = this.h) == null || ez3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((n7Var.length() > 0 || ((ez3Var = this.h) != null && ez3Var.x3 > 0.5f && ((ez3Var != null && ez3Var.s3) || ez3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // fwb
    public final void updateColors() {
        try {
            b4a b4aVar = this.d;
            iwb iwbVar = this.a;
            if (b4aVar != null) {
                b4aVar.a(nwb.w0(nwb.Bf, iwbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = nwb.Bi;
                n7Var.setCursorColor(nwb.w0(i, iwbVar));
                n7Var.setHandlesColor(nwb.w0(i, iwbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
