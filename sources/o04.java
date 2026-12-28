// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o04 extends FrameLayout implements tie {
    public final wie a;
    public final FrameLayout b;
    public final ImageView c;
    public final h4a d;
    public final l7 e;
    public final int f;
    public n04 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public w7f x;

    public o04(Context context, wie wieVar) {
        super(context);
        this.f = -1;
        this.a = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = nm.M(18.0f);
        int i = aje.uf;
        Drawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        frameLayout.setBackground(Z);
        cke.j(frameLayout, Z, M2, null, wieVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new hk((byte) 3));
        addView(frameLayout, nqh.d(-1, 36.0f, yv7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, nqh.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        h4a h4aVar = new h4a();
        this.d = h4aVar;
        final byte b2 = 0;
        h4aVar.c(0, false, false);
        int i2 = aje.vf;
        h4aVar.a(aje.u0(i2, wieVar));
        imageView.setImageDrawable(h4aVar);
        frameLayout.addView(imageView, nqh.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        cke.D(l7Var, i2, wieVar);
        cke.X(l7Var, aje.A6, wieVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ki6.M0(2131745398, null));
        int i3 = aje.vi;
        cke.l(l7Var, 30, i3, wieVar);
        cke.l(l7Var, 36, i3, wieVar);
        l7Var.setCursorSize(nm.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(nm.M(-2.0f));
        frameLayout2.addView(l7Var, nqh.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new u(this, (byte) 24));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(wieVar));
        int i4 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i4, wieVar), 1, nm.M(15.0f));
        yje M3 = cke.M(i4);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M3, wieVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: l04
            public final /* synthetic */ o04 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                o04 o04Var = this.b;
                switch (b3) {
                    case 0:
                        o04Var.b();
                        break;
                    default:
                        byte b4 = o04Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                o04Var.e.requestFocus();
                                break;
                            }
                        } else {
                            o04Var.b();
                            n04 n04Var = o04Var.h;
                            if (n04Var != null) {
                                n04Var.P1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, nqh.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: l04
            public final /* synthetic */ o04 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                o04 o04Var = this.b;
                switch (b3) {
                    case 0:
                        o04Var.b();
                        break;
                    default:
                        byte b4 = o04Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                o04Var.e.requestFocus();
                                break;
                            }
                        } else {
                            o04Var.b();
                            n04 n04Var = o04Var.h;
                            if (n04Var != null) {
                                n04Var.P1();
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
            n04 n04Var = this.h;
            FrameLayout frameLayout = this.b;
            if (n04Var != null) {
                frameLayout.removeView(n04Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            n04 n04Var2 = new n04(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = n04Var2;
            l7 l7Var = this.e;
            n04Var2.setDontOccupyWidth(nm.M(16.0f) + ((int) l7Var.getPaint().measureText(((Object) l7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new d8f(this) { // from class: m04
                public final /* synthetic */ o04 b;

                {
                    this.b = this;
                }

                @Override // d8f
                public final void a(Object obj) {
                    byte b3 = b;
                    o04 o04Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = o04Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            o04Var.d(false);
                            break;
                        default:
                            qab qabVar = (qab) obj;
                            n04 n04Var3 = o04Var.h;
                            if (n04Var3 != null) {
                                qab selectedCategory = n04Var3.getSelectedCategory();
                                n04 n04Var4 = o04Var.h;
                                if (selectedCategory != qabVar) {
                                    n04Var4.R1(qabVar);
                                    String str = qabVar.a;
                                    int categoryIndex = o04Var.h.getCategoryIndex();
                                    w7f w7fVar = o04Var.x;
                                    if (w7fVar != null) {
                                        w7fVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    n04Var4.R1(null);
                                    w7f w7fVar2 = o04Var.x;
                                    if (w7fVar2 != null) {
                                        w7fVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new d8f(this) { // from class: m04
                public final /* synthetic */ o04 b;

                {
                    this.b = this;
                }

                @Override // d8f
                public final void a(Object obj) {
                    byte b3 = b2;
                    o04 o04Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = o04Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            o04Var.d(false);
                            break;
                        default:
                            qab qabVar = (qab) obj;
                            n04 n04Var3 = o04Var.h;
                            if (n04Var3 != null) {
                                qab selectedCategory = n04Var3.getSelectedCategory();
                                n04 n04Var4 = o04Var.h;
                                if (selectedCategory != qabVar) {
                                    n04Var4.R1(qabVar);
                                    String str = qabVar.a;
                                    int categoryIndex = o04Var.h.getCategoryIndex();
                                    w7f w7fVar = o04Var.x;
                                    if (w7fVar != null) {
                                        w7fVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    n04Var4.R1(null);
                                    w7f w7fVar2 = o04Var.x;
                                    if (w7fVar2 != null) {
                                        w7fVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), nqh.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        w7f w7fVar = this.x;
        if (w7fVar != null) {
            w7fVar.a(null, -1);
        }
        n04 n04Var = this.h;
        if (n04Var != null) {
            n04Var.R1(null);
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
        n04 n04Var;
        n04 n04Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (!z2 || ((l7Var.length() == 0 && ((n04Var2 = this.h) == null || n04Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((l7Var.length() > 0 || ((n04Var = this.h) != null && n04Var.z3 > 0.5f && ((n04Var != null && n04Var.u3) || n04Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        try {
            h4a h4aVar = this.d;
            wie wieVar = this.a;
            if (h4aVar != null) {
                h4aVar.a(aje.u0(aje.vf, wieVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = aje.vi;
                l7Var.setCursorColor(aje.u0(i, wieVar));
                l7Var.setHandlesColor(aje.u0(i, wieVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
