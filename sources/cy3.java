// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cy3 extends FrameLayout implements vsb {
    public final ysb a;
    public final FrameLayout b;
    public final ImageView c;
    public final x0a d;
    public final l7 e;
    public final int f;
    public by3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public lhc x;

    public cy3(Context context, ysb ysbVar) {
        super(context);
        this.f = -1;
        this.a = ysbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = gl.M(18.0f);
        int i = ctb.Af;
        Drawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        frameLayout.setBackground(b0);
        aub.j(frameLayout, b0, M2, null, ysbVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new xi((byte) 3));
        addView(frameLayout, uxe.d(-1, 36.0f, nr7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, uxe.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        x0a x0aVar = new x0a();
        this.d = x0aVar;
        final byte b2 = 0;
        x0aVar.c(0, false, false);
        int i2 = ctb.Bf;
        x0aVar.a(ctb.v0(i2, ysbVar));
        imageView.setImageDrawable(x0aVar);
        frameLayout.addView(imageView, uxe.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        aub.D(l7Var, i2, ysbVar);
        aub.X(l7Var, ctb.G6, ysbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ve6.M0(2131745556, null));
        int i3 = ctb.Di;
        aub.l(l7Var, 30, i3, ysbVar);
        aub.l(l7Var, 36, i3, ysbVar);
        l7Var.setCursorSize(gl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(gl.M(-2.0f));
        frameLayout2.addView(l7Var, uxe.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(ysbVar));
        int i4 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i4, ysbVar), 1, gl.M(15.0f));
        wtb M3 = aub.M(i4);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M3, ysbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: zx3
            public final /* synthetic */ cy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                cy3 cy3Var = this.b;
                switch (b3) {
                    case 0:
                        cy3Var.b();
                        break;
                    default:
                        byte b4 = cy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                cy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            cy3Var.b();
                            by3 by3Var = cy3Var.h;
                            if (by3Var != null) {
                                by3Var.M1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, uxe.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: zx3
            public final /* synthetic */ cy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                cy3 cy3Var = this.b;
                switch (b3) {
                    case 0:
                        cy3Var.b();
                        break;
                    default:
                        byte b4 = cy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                cy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            cy3Var.b();
                            by3 by3Var = cy3Var.h;
                            if (by3Var != null) {
                                by3Var.M1();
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
            by3 by3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (by3Var != null) {
                frameLayout.removeView(by3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            by3 by3Var2 = new by3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = by3Var2;
            l7 l7Var = this.e;
            by3Var2.setDontOccupyWidth(gl.M(16.0f) + ((int) l7Var.getPaint().measureText(((Object) l7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new shc(this) { // from class: ay3
                public final /* synthetic */ cy3 b;

                {
                    this.b = this;
                }

                @Override // shc
                public final void a(Object obj) {
                    byte b3 = b;
                    cy3 cy3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = cy3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            cy3Var.d(false);
                            break;
                        default:
                            q7b q7bVar = (q7b) obj;
                            by3 by3Var3 = cy3Var.h;
                            if (by3Var3 != null) {
                                q7b selectedCategory = by3Var3.getSelectedCategory();
                                by3 by3Var4 = cy3Var.h;
                                if (selectedCategory != q7bVar) {
                                    by3Var4.O1(q7bVar);
                                    String str = q7bVar.a;
                                    int categoryIndex = cy3Var.h.getCategoryIndex();
                                    lhc lhcVar = cy3Var.x;
                                    if (lhcVar != null) {
                                        lhcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    by3Var4.O1(null);
                                    lhc lhcVar2 = cy3Var.x;
                                    if (lhcVar2 != null) {
                                        lhcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new shc(this) { // from class: ay3
                public final /* synthetic */ cy3 b;

                {
                    this.b = this;
                }

                @Override // shc
                public final void a(Object obj) {
                    byte b3 = b2;
                    cy3 cy3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = cy3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            cy3Var.d(false);
                            break;
                        default:
                            q7b q7bVar = (q7b) obj;
                            by3 by3Var3 = cy3Var.h;
                            if (by3Var3 != null) {
                                q7b selectedCategory = by3Var3.getSelectedCategory();
                                by3 by3Var4 = cy3Var.h;
                                if (selectedCategory != q7bVar) {
                                    by3Var4.O1(q7bVar);
                                    String str = q7bVar.a;
                                    int categoryIndex = cy3Var.h.getCategoryIndex();
                                    lhc lhcVar = cy3Var.x;
                                    if (lhcVar != null) {
                                        lhcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    by3Var4.O1(null);
                                    lhc lhcVar2 = cy3Var.x;
                                    if (lhcVar2 != null) {
                                        lhcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), uxe.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        lhc lhcVar = this.x;
        if (lhcVar != null) {
            lhcVar.a(null, -1);
        }
        by3 by3Var = this.h;
        if (by3Var != null) {
            by3Var.O1(null);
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
        by3 by3Var;
        by3 by3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (!z2 || ((l7Var.length() == 0 && ((by3Var2 = this.h) == null || by3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((l7Var.length() > 0 || ((by3Var = this.h) != null && by3Var.w3 > 0.5f && ((by3Var != null && by3Var.r3) || by3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // vsb
    public final void updateColors() {
        try {
            x0a x0aVar = this.d;
            ysb ysbVar = this.a;
            if (x0aVar != null) {
                x0aVar.a(ctb.v0(ctb.Bf, ysbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = ctb.Di;
                l7Var.setCursorColor(ctb.v0(i, ysbVar));
                l7Var.setHandlesColor(ctb.v0(i, ysbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
