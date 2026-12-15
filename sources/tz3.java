// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tz3 extends FrameLayout implements vxb {
    public final yxb a;
    public final FrameLayout b;
    public final ImageView c;
    public final a5a d;
    public final n7 e;
    public final int f;
    public sz3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public qmc x;

    public tz3(Context context, yxb yxbVar) {
        super(context);
        this.f = -1;
        this.a = yxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = bm.M(18.0f);
        int i = cyb.uf;
        Drawable Y = cyb.Y(M, cyb.u0(i, yxbVar));
        azb M2 = ezb.M(i);
        frameLayout.setBackground(Y);
        ezb.j(frameLayout, Y, M2, null, yxbVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new sj((byte) 3));
        addView(frameLayout, h3f.d(-1, 36.0f, rv7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, h3f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        a5a a5aVar = new a5a();
        this.d = a5aVar;
        final byte b2 = 0;
        a5aVar.c(0, false, false);
        int i2 = cyb.vf;
        a5aVar.a(cyb.u0(i2, yxbVar));
        imageView.setImageDrawable(a5aVar);
        frameLayout.addView(imageView, h3f.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        ezb.D(n7Var, i2, yxbVar);
        ezb.X(n7Var, cyb.A6, yxbVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(hi6.M0(2131745476, null));
        int i3 = cyb.vi;
        ezb.l(n7Var, 30, i3, yxbVar);
        ezb.l(n7Var, 36, i3, yxbVar);
        n7Var.setCursorSize(bm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(bm.M(-2.0f));
        frameLayout2.addView(n7Var, h3f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 19));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(yxbVar));
        int i4 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i4, yxbVar), 1, bm.M(15.0f));
        azb M3 = ezb.M(i4);
        imageView2.setBackground(c0);
        ezb.j(imageView2, c0, null, M3, yxbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: qz3
            public final /* synthetic */ tz3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tz3 tz3Var = this.b;
                switch (b3) {
                    case 0:
                        tz3Var.b();
                        break;
                    default:
                        byte b4 = tz3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                tz3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            tz3Var.b();
                            sz3 sz3Var = tz3Var.h;
                            if (sz3Var != null) {
                                sz3Var.N1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, h3f.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: qz3
            public final /* synthetic */ tz3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                tz3 tz3Var = this.b;
                switch (b3) {
                    case 0:
                        tz3Var.b();
                        break;
                    default:
                        byte b4 = tz3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                tz3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            tz3Var.b();
                            sz3 sz3Var = tz3Var.h;
                            if (sz3Var != null) {
                                sz3Var.N1();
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
            sz3 sz3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (sz3Var != null) {
                frameLayout.removeView(sz3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            sz3 sz3Var2 = new sz3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = sz3Var2;
            n7 n7Var = this.e;
            sz3Var2.setDontOccupyWidth(bm.M(16.0f) + ((int) n7Var.getPaint().measureText(((Object) n7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new xmc(this) { // from class: rz3
                public final /* synthetic */ tz3 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b3 = b;
                    tz3 tz3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = tz3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            tz3Var.d(false);
                            break;
                        default:
                            ncb ncbVar = (ncb) obj;
                            sz3 sz3Var3 = tz3Var.h;
                            if (sz3Var3 != null) {
                                ncb selectedCategory = sz3Var3.getSelectedCategory();
                                sz3 sz3Var4 = tz3Var.h;
                                if (selectedCategory != ncbVar) {
                                    sz3Var4.P1(ncbVar);
                                    String str = ncbVar.a;
                                    int categoryIndex = tz3Var.h.getCategoryIndex();
                                    qmc qmcVar = tz3Var.x;
                                    if (qmcVar != null) {
                                        qmcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    sz3Var4.P1(null);
                                    qmc qmcVar2 = tz3Var.x;
                                    if (qmcVar2 != null) {
                                        qmcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new xmc(this) { // from class: rz3
                public final /* synthetic */ tz3 b;

                {
                    this.b = this;
                }

                @Override // xmc
                public final void a(Object obj) {
                    byte b3 = b2;
                    tz3 tz3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = tz3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            tz3Var.d(false);
                            break;
                        default:
                            ncb ncbVar = (ncb) obj;
                            sz3 sz3Var3 = tz3Var.h;
                            if (sz3Var3 != null) {
                                ncb selectedCategory = sz3Var3.getSelectedCategory();
                                sz3 sz3Var4 = tz3Var.h;
                                if (selectedCategory != ncbVar) {
                                    sz3Var4.P1(ncbVar);
                                    String str = ncbVar.a;
                                    int categoryIndex = tz3Var.h.getCategoryIndex();
                                    qmc qmcVar = tz3Var.x;
                                    if (qmcVar != null) {
                                        qmcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    sz3Var4.P1(null);
                                    qmc qmcVar2 = tz3Var.x;
                                    if (qmcVar2 != null) {
                                        qmcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), h3f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        qmc qmcVar = this.x;
        if (qmcVar != null) {
            qmcVar.a(null, -1);
        }
        sz3 sz3Var = this.h;
        if (sz3Var != null) {
            sz3Var.P1(null);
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
        sz3 sz3Var;
        sz3 sz3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (!z2 || ((n7Var.length() == 0 && ((sz3Var2 = this.h) == null || sz3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((n7Var.length() > 0 || ((sz3Var = this.h) != null && sz3Var.x3 > 0.5f && ((sz3Var != null && sz3Var.s3) || sz3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // vxb
    public final void updateColors() {
        try {
            a5a a5aVar = this.d;
            yxb yxbVar = this.a;
            if (a5aVar != null) {
                a5aVar.a(cyb.u0(cyb.vf, yxbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = cyb.vi;
                n7Var.setCursorColor(cyb.u0(i, yxbVar));
                n7Var.setHandlesColor(cyb.u0(i, yxbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
