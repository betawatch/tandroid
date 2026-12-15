// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class dy4 extends FrameLayout implements qv7 {
    public static final lu6 m0 = new lu6();
    public final TextView E;
    public final Drawable F;
    public final c72 G;
    public final t7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final o61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final gn T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public vmc a0;
    public final s83 b;
    public xmc b0;
    public final Paint c;
    public final ArrayList c0;
    public final cv d;
    public boolean d0;
    public final js0 e;
    public boolean e0;
    public final xx4 f;
    public lu6 f0;
    public List g0;
    public final FrameLayout h;
    public final eq h0;
    public final py4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final gg9 n;
    public final ux4 r;
    public final zcb s;
    public final g46 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy4(int i, Context context, s83 s83Var, lu6 lu6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        lu6 lu6Var2 = lu6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new gn(this, 0L, 350L, f73.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new eq((byte) 4);
        this.i0 = new py4(new WeakReference(this), new lm4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = s83Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(-0.4f), TLObject.FLAG_27);
        cv cvVar = new cv(this, context, s83Var, (byte) 23);
        this.d = cvVar;
        cvVar.setItemSelectorColorProvider(new lm4((byte) 21));
        xx4 xx4Var = new xx4(this);
        this.f = xx4Var;
        cvVar.setAdapter(xx4Var);
        js0 js0Var = new js0(this, (byte) 3);
        this.e = js0Var;
        cvVar.setLayoutManager(js0Var);
        cvVar.setFastScrollEnabled(1);
        cvVar.setFastScrollVisible(true);
        cvVar.getFastScroll().setAlpha(0.0f);
        byte b = 6;
        js0Var.O = new is1(this, b);
        cvVar.i(new js1(b));
        final byte b2 = 0;
        cvVar.setClipToPadding(false);
        addView(cvVar, l3f.e(-1, -1, uv7.D1));
        cvVar.setOnItemClickListener(new uf9(this) { // from class: qx4
            public final /* synthetic */ dy4 b;

            {
                this.b = this;
            }

            @Override // uf9
            public final void c(int i2, View view) {
                vmc vmcVar;
                byte b3 = b2;
                dy4 dy4Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList2 = dy4Var.k0;
                        ArrayList arrayList3 = dy4Var.c0;
                        if (i2 >= 2 && dy4Var.a0 != null && (view instanceof zx4)) {
                            zx4 zx4Var = (zx4) view;
                            int i3 = i2 - 2;
                            if (!dy4Var.d0) {
                                if (dy4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        iib iibVar = (iib) arrayList3.get(i3);
                                        dy4Var.a0.a(iibVar, iibVar.K ? dy4.e(zx4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                dy4Var.f(dy4.m0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < dy4Var.g0.size()) {
                                wu6 wu6Var = (wu6) dy4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !dy4Var.R) {
                                    vmc vmcVar2 = dy4Var.a0;
                                    if (wu6Var.b && !wu6Var.d()) {
                                        r1 = dy4.e(zx4Var);
                                    }
                                    vmcVar2.a(wu6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(wu6Var)) {
                                        arrayList2.remove(wu6Var);
                                    } else if (arrayList2.size() + 1 > dy4Var.S) {
                                        int i4 = -dy4Var.O;
                                        dy4Var.O = i4;
                                        bm.D3(i4, zx4Var, null);
                                        gy0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(wu6Var);
                                    }
                                    bm.Y3(dy4Var.d);
                                    dy4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        ux4 ux4Var = dy4Var.r;
                        t7 t7Var = dy4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < ux4Var.c.size() && (vmcVar = dy4Var.a0) != null) {
                            vmcVar.a(ux4Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        cvVar.setOnItemLongClickListener(new hx3(this, (byte) 25));
        cvVar.setOnScrollListener(new tx4(this, b2));
        a aVar = new a(context, s83Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, l3f.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ui2(this, (byte) 19));
        s6 x = aVar.x();
        c72 c72Var = new c72(this, context, x, s83Var, (byte) 1);
        this.G = c72Var;
        c72Var.setSubMenuOpenSide(1);
        aVar.addView(c72Var, 0, l3f.d(-2, -1.0f, 51, bm.R1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b3 = 2;
        c72Var.setOnClickListener(new View.OnClickListener(this) { // from class: ox4
            public final /* synthetic */ dy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                dy4 dy4Var = this.b;
                switch (b4) {
                    case 0:
                        if (dy4Var.J.getAlpha() >= 0.25f) {
                            dy4Var.g(true);
                            break;
                        }
                        break;
                    case 1:
                        dy4Var.g(false);
                        break;
                    case 2:
                        dy4Var.G.U(null, null);
                        break;
                    default:
                        if (dy4Var.J.getAlpha() >= 0.25f) {
                            dy4Var.g(false);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(bm.M(4.0f));
        textView.setPadding(0, bm.m, bm.M(10.0f), 0);
        c72Var.addView(textView, l3f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, l3f.e(-1, -1, uv7.D1));
        gg9 gg9Var = new gg9(context, s83Var);
        this.n = gg9Var;
        gg9Var.setLayoutManager(new dc5(3));
        ux4 ux4Var = new ux4(this);
        this.r = ux4Var;
        gg9Var.setAdapter(ux4Var);
        byte b4 = 1;
        gg9Var.setOnScrollListener(new tx4(this, b4));
        gg9Var.setClipToPadding(true);
        float f2 = 10.0f;
        gg9Var.i(new js1((byte) 5));
        frameLayout.addView(gg9Var, l3f.e(-1, -1, uv7.D1));
        do2 do2Var = new do2(context, s83Var, b4);
        do2Var.setViewType(2);
        do2Var.setAlpha(0.0f);
        do2Var.setVisibility(8);
        frameLayout.addView(do2Var, l3f.e(-1, -1, uv7.D1));
        zcb zcbVar = new zcb(context, do2Var, 11, s83Var);
        this.s = zcbVar;
        zcbVar.d.setTextSize(1, 16.0f);
        izb.X(zcbVar.d, gyb.s6, s83Var);
        zcbVar.d.setTypeface(null);
        zcbVar.d.setText(ki6.M0(2131745400, null));
        this.w = new g46(this, false, new bi3(this, (byte) 11));
        frameLayout.addView(zcbVar, l3f.e(-1, -1, uv7.D1));
        gg9Var.setEmptyView(zcbVar);
        t7 a = x.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new ln0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ki6.M0(2131745401, null));
        final byte b5 = 1;
        gg9Var.setOnItemClickListener(new uf9(this) { // from class: qx4
            public final /* synthetic */ dy4 b;

            {
                this.b = this;
            }

            @Override // uf9
            public final void c(int i2, View view) {
                vmc vmcVar;
                byte b32 = b5;
                dy4 dy4Var = this.b;
                switch (b32) {
                    case 0:
                        ArrayList arrayList2 = dy4Var.k0;
                        ArrayList arrayList3 = dy4Var.c0;
                        if (i2 >= 2 && dy4Var.a0 != null && (view instanceof zx4)) {
                            zx4 zx4Var = (zx4) view;
                            int i3 = i2 - 2;
                            if (!dy4Var.d0) {
                                if (dy4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        iib iibVar = (iib) arrayList3.get(i3);
                                        dy4Var.a0.a(iibVar, iibVar.K ? dy4.e(zx4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                dy4Var.f(dy4.m0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < dy4Var.g0.size()) {
                                wu6 wu6Var = (wu6) dy4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !dy4Var.R) {
                                    vmc vmcVar2 = dy4Var.a0;
                                    if (wu6Var.b && !wu6Var.d()) {
                                        r1 = dy4.e(zx4Var);
                                    }
                                    vmcVar2.a(wu6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(wu6Var)) {
                                        arrayList2.remove(wu6Var);
                                    } else if (arrayList2.size() + 1 > dy4Var.S) {
                                        int i4 = -dy4Var.O;
                                        dy4Var.O = i4;
                                        bm.D3(i4, zx4Var, null);
                                        gy0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(wu6Var);
                                    }
                                    bm.Y3(dy4Var.d);
                                    dy4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        ux4 ux4Var2 = dy4Var.r;
                        t7 t7Var = dy4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < ux4Var2.c.size() && (vmcVar = dy4Var.a0) != null) {
                            vmcVar.a(ux4Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = oj7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                iib iibVar = (iib) obj;
                if (!iibVar.g && !iibVar.w) {
                    this.c0.add(iibVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            izb.h(gyb.b5, s83Var, linearLayout);
            linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(bm.n > 0 ? 0.0f : f2) + bm.n);
            addView(linearLayout, l3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(bm.M(32.0f));
            linearLayout.setVisibility(8);
            o61 o61Var = new o61(s83Var, context, true);
            o61Var.setRoundRadius(24);
            this.K = o61Var;
            o61Var.i(ki6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(o61Var, l3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b6 = 3;
                o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: ox4
                    public final /* synthetic */ dy4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b6;
                        dy4 dy4Var = this.b;
                        switch (b42) {
                            case 0:
                                if (dy4Var.J.getAlpha() >= 0.25f) {
                                    dy4Var.g(true);
                                    break;
                                }
                                break;
                            case 1:
                                dy4Var.g(false);
                                break;
                            case 2:
                                dy4Var.G.U(null, null);
                                break;
                            default:
                                if (dy4Var.J.getAlpha() >= 0.25f) {
                                    dy4Var.g(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            o61 o61Var2 = new o61(s83Var, context, z3);
            o61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            final byte b7 = 0;
            ip2 ip2Var = new ip2(R.drawable.mini_collage, 0);
            float f3 = -bm.M(1.33f);
            float M = bm.M(0.66f);
            ip2Var.r = f3;
            ip2Var.s = M;
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131744339, null));
            o61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(o61Var2, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            o61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ox4
                public final /* synthetic */ dy4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b7;
                    dy4 dy4Var = this.b;
                    switch (b42) {
                        case 0:
                            if (dy4Var.J.getAlpha() >= 0.25f) {
                                dy4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            dy4Var.g(false);
                            break;
                        case 2:
                            dy4Var.G.U(null, null);
                            break;
                        default:
                            if (dy4Var.J.getAlpha() >= 0.25f) {
                                dy4Var.g(false);
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            this.J = null;
            this.K = null;
            ImageView imageView = new ImageView(context);
            this.I = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.floating_check);
            int M2 = bm.M(56.0f);
            int i3 = gyb.xi;
            ShapeDrawable H = gyb.H(M2, gyb.u0(i3, s83Var));
            ezb M3 = izb.M(i3);
            imageView.setBackground(H);
            izb.j(imageView, H, M3, null, s83Var);
            v9f.b(imageView, 0.1f, 1.5f);
            addView(imageView, l3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b8 = 1;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ox4
                public final /* synthetic */ dy4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b8;
                    dy4 dy4Var = this.b;
                    switch (b42) {
                        case 0:
                            if (dy4Var.J.getAlpha() >= 0.25f) {
                                dy4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            dy4Var.g(false);
                            break;
                        case 2:
                            dy4Var.G.U(null, null);
                            break;
                        default:
                            if (dy4Var.J.getAlpha() >= 0.25f) {
                                dy4Var.g(false);
                                break;
                            }
                            break;
                    }
                }
            });
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.7f);
            imageView.setScaleY(0.7f);
        }
        this.h0.q(sy4.n != null ? sy4.n.d : null, new lm4((byte) 20));
        if (lu6Var2 != null && lu6Var2 != m0) {
            lu6Var2 = this.h0.f(lu6Var2);
        }
        i();
        if (lu6Var2 == null || (lu6Var2 == m0 && this.c0.size() <= 0)) {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                lu6Var2 = (lu6) this.h0.f;
                this.f0 = lu6Var2;
            } else {
                lu6Var2 = (lu6) this.j0.get(0);
                this.f0 = lu6Var2;
            }
        } else {
            this.f0 = lu6Var2;
        }
        this.g0 = b(lu6Var2);
        j();
        lu6 lu6Var3 = this.f0;
        if (lu6Var3 == ((lu6) this.h0.f)) {
            this.E.setText(ki6.M0(2131752197, null));
            return;
        }
        lu6 lu6Var4 = m0;
        TextView textView2 = this.E;
        if (lu6Var3 == lu6Var4) {
            textView2.setText(ki6.M0(2131744236, null));
        } else {
            textView2.setText(lu6Var3.c);
        }
    }

    public static void d(dy4 dy4Var, oy4 oy4Var) {
        eq eqVar = dy4Var.h0;
        ArrayList arrayList = dy4Var.k0;
        if (eqVar.q(oy4Var, new lm4((byte) 18))) {
            dy4Var.i();
            lu6 lu6Var = dy4Var.f0;
            if (lu6Var == null) {
                ArrayList arrayList2 = dy4Var.j0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    lu6Var = (lu6) eqVar.f;
                    dy4Var.f0 = lu6Var;
                } else {
                    lu6Var = (lu6) dy4Var.j0.get(0);
                    dy4Var.f0 = lu6Var;
                }
            } else if (lu6Var != m0) {
                lu6Var = eqVar.f(lu6Var);
                if (lu6Var == null) {
                    lu6Var = (lu6) eqVar.f;
                }
                dy4Var.f0 = lu6Var;
            }
            dy4Var.g0 = dy4Var.b(lu6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof wu6) && ((pd3) eqVar.a).G((wu6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            dy4Var.j();
            xx4 xx4Var = dy4Var.f;
            if (xx4Var != null) {
                xx4Var.f();
            }
        }
    }

    public static Bitmap e(zx4 zx4Var) {
        Bitmap bitmap;
        if (zx4Var == null || (bitmap = zx4Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.E(6.0f, bitmap);
    }

    public final List b(lu6 lu6Var) {
        if (lu6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = lu6Var.e;
        kx4 kx4Var = lu6Var.f;
        boolean z = this.M;
        int i = 0;
        if (kx4Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                wu6 wu6Var = (wu6) abstractList.get(i);
                if (!z || !wu6Var.b) {
                    arrayList.add(wu6Var);
                }
                i++;
            }
            return arrayList;
        }
        if (!z) {
            return abstractList;
        }
        nx4[] nx4VarArr = kx4Var.e;
        nx4[] nx4VarArr2 = new nx4[nx4VarArr.length];
        int length = nx4VarArr.length;
        int i2 = 0;
        while (i < length) {
            nx4 nx4Var = nx4VarArr[i];
            if (!nx4Var.c) {
                nx4VarArr2[i2] = nx4Var;
                i2++;
            }
            i++;
        }
        pd3 pd3Var = (pd3) this.h0.a;
        if (i2 != nx4VarArr.length) {
            nx4VarArr = (nx4[]) Arrays.copyOf(nx4VarArr2, i2);
        }
        return new fy4(nx4VarArr, pd3Var);
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.D5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = oj7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    iib iibVar = (iib) obj;
                    if (!iibVar.g && !iibVar.w) {
                        arrayList.add(iibVar);
                    }
                }
            }
            i();
            j();
            xx4 xx4Var = this.f;
            if (xx4Var != null) {
                xx4Var.f();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float h = h();
        boolean z = h <= ((float) o40.d(32.0f, a.getCurrentActionBarHeight() + bm.m, 0));
        float d = this.T.d(z);
        float U1 = bm.U1(h, 0.0f, d);
        if (z != this.x) {
            this.x = z;
            c(z);
            this.d.getFastScroll().animate().alpha(this.x ? 1.0f : 0.0f).start();
        }
        a aVar = this.y;
        if (aVar != null) {
            aVar.setAlpha(d);
            int i = d <= 0.0f ? 8 : 0;
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        b6 b6Var = this.l0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - d);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, U1, getWidth(), bm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, U1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(lu6 lu6Var, boolean z) {
        this.f0 = lu6Var;
        this.g0 = b(lu6Var);
        this.k0.clear();
        j();
        lu6 lu6Var2 = this.f0;
        lu6 lu6Var3 = (lu6) this.h0.f;
        TextView textView = this.E;
        if (lu6Var2 == lu6Var3) {
            textView.setText(ki6.M0(2131752197, null));
        } else if (lu6Var2 == m0) {
            textView.setText(ki6.M0(2131744236, null));
        } else {
            textView.setText(lu6Var2.c);
        }
        this.f.f();
        js0 js0Var = this.e;
        if (!z) {
            js0Var.g1(1, bm.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        sb6 sb6Var = new sb6(getContext(), 2);
        sb6Var.a = 1;
        sb6Var.p = bm.M(16.0f) + (-a.getCurrentActionBarHeight());
        js0Var.v0(sb6Var);
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        zx4 zx4Var;
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = this.k0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.a0.a((wu6) arrayList.get(0), null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            cv cvVar = this.d;
            if (i >= size) {
                this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                arrayList.clear();
                bm.Y3(cvVar);
                k();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            wu6 wu6Var = (wu6) obj;
            if (!wu6Var.b || wu6Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= cvVar.getChildCount()) {
                        zx4Var = null;
                        break;
                    }
                    View childAt = cvVar.getChildAt(i2);
                    if (childAt instanceof zx4) {
                        zx4Var = (zx4) childAt;
                        if (zx4Var.T == wu6Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = e(zx4Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public int getPadding() {
        return (int) (bm.q.y * 0.35f);
    }

    public lu6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        return ki6.M0(this.M ? 2131754421 : 2131752080, null);
    }

    public final int h() {
        int padding;
        cv cvVar = this.d;
        if (cvVar == null || cvVar.getChildCount() <= 0) {
            padding = getPadding();
        } else {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
                View childAt = cvVar.getChildAt(i2);
                if (RecyclerView.T(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        }
        return cvVar == null ? padding : bm.X1(cvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        wc wcVar;
        c72 c72Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new px4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        lu6 lu6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, lu6Var);
        }
        boolean isEmpty2 = this.j0.isEmpty();
        TextView textView = this.E;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.F, (Drawable) null);
        int size = this.j0.size();
        for (int i = 0; i < size; i++) {
            lu6 lu6Var2 = (lu6) this.j0.get(i);
            s83 s83Var = this.b;
            if (lu6Var2 == lu6Var) {
                wcVar = new wc(getContext(), lu6Var2.d, ki6.N0("StoryDraftsAlbum"), arrayList3.size(), s83Var);
            } else {
                List b = b(lu6Var2);
                if (!b.isEmpty()) {
                    wcVar = new wc(getContext(), lu6Var2.d, lu6Var2.c, b.size(), s83Var);
                }
            }
            c72Var.getPopupLayout().addView(wcVar);
            wcVar.setOnClickListener(new eh3(this, lu6Var2, (byte) 19));
        }
    }

    public final void j() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.j0;
        boolean z = true;
        boolean z2 = arrayList2 != null && !arrayList2.isEmpty() && this.j0.get(0) == this.f0 && this.c0.size() > 2;
        this.d0 = z2;
        if (z2 || (this.f0 != m0 && ((arrayList = this.j0) == null || arrayList.isEmpty() || this.j0.get(0) != this.f0))) {
            z = false;
        }
        this.e0 = z;
    }

    public final void k() {
        ArrayList arrayList = this.k0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        ImageView imageView = this.I;
        if (imageView != null) {
            ft8.u(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -bm.n : bm.M(8.0f)), f73.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            o61 o61Var = this.K;
            if (o61Var != null) {
                o61Var.i(ki6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(bm.n > 0 ? 0.0f : 10.0f) + bm.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? bm.M(32.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).setListener(new gj4((byte) 3, this, z)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        sy4 a = sy4.a();
        ArrayList arrayList = a.c;
        py4 py4Var = this.i0;
        if (!arrayList.contains(py4Var)) {
            arrayList.add(py4Var);
        }
        oy4 oy4Var = a.d;
        if (oy4Var != null) {
            d(this, oy4Var);
        }
        uv7.f(this.a).b(this, uv7.D5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sy4.a().c(this.i0);
        uv7.f(this.a).n(this, uv7.D5);
        zx4.f0.clear();
        zx4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = zx4.d0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((ur3) arrayList.get(i)).cleanupQueue();
                ((ur3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + bm.m;
        cv cvVar = this.d;
        cvVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = bm.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
        int M3 = bm.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            M = bm.M((bm.n > 0 ? 0 : 10) + uv7.y1);
        }
        cvVar.setPadding(M2, currentActionBarHeight2, M3, M + bm.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-bm.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(bm.n > 0 ? 0.0f : 10.0f) + bm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + bm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = bm.n;
        int i3 = bm.m;
        int M4 = bm.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i3, M4, 0);
        if (!bm.R1()) {
            Point point = bm.q;
            if (point.x > point.y) {
                f = 18.0f;
                textView.setTextSize(f);
                super.onMeasure(i, i2);
            }
        }
        f = 20.0f;
        textView.setTextSize(f);
        super.onMeasure(i, i2);
    }

    public void setMaxCount(int i) {
        this.S = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.R != z) {
            this.R = z;
            bm.Y3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(vmc vmcVar) {
        this.a0 = vmcVar;
    }

    public void setOnSelectMultipleListener(xmc xmcVar) {
        this.b0 = xmcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
