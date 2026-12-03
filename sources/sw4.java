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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public abstract class sw4 extends FrameLayout implements as7 {
    public static final bs6 m0 = new bs6();
    public final TextView E;
    public final Drawable F;
    public final x62 G;
    public final r7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final a61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final tm T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public jic a0;
    public final w73 b;
    public lic b0;
    public final Paint c;
    public final ArrayList c0;
    public final ru d;
    public boolean d0;
    public final xr0 e;
    public boolean e0;
    public final mw4 f;
    public bs6 f0;
    public List g0;
    public final FrameLayout h;
    public final qp h0;
    public final fx4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final mc9 n;
    public final kw4 r;
    public final t8b s;
    public final n16 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw4(int i, Context context, w73 w73Var, bs6 bs6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        bs6 bs6Var2 = bs6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new tm(this, 0L, 350L, j63.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new qp((byte) 4);
        this.i0 = new fx4(new WeakReference(this), new el4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = w73Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(ol.M(2.33f), 0.0f, ol.M(-0.4f), TLObject.FLAG_27);
        ru ruVar = new ru(this, context, w73Var, (byte) 22);
        this.d = ruVar;
        ruVar.setItemSelectorColorProvider(new el4((byte) 21));
        mw4 mw4Var = new mw4(this);
        this.f = mw4Var;
        ruVar.setAdapter(mw4Var);
        xr0 xr0Var = new xr0(this, (byte) 3);
        this.e = xr0Var;
        ruVar.setLayoutManager(xr0Var);
        ruVar.setFastScrollEnabled(1);
        ruVar.setFastScrollVisible(true);
        ruVar.getFastScroll().setAlpha(0.0f);
        byte b = 6;
        xr0Var.O = new as1(this, b);
        ruVar.i(new bs1(b));
        final byte b2 = 0;
        ruVar.setClipToPadding(false);
        addView(ruVar, tye.e(-1, -1, es7.D1));
        ruVar.setOnItemClickListener(new ac9(this) { // from class: hw4
            public final /* synthetic */ sw4 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i2, View view) {
                jic jicVar;
                byte b3 = b2;
                sw4 sw4Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList2 = sw4Var.k0;
                        ArrayList arrayList3 = sw4Var.c0;
                        if (i2 >= 2 && sw4Var.a0 != null && (view instanceof ow4)) {
                            ow4 ow4Var = (ow4) view;
                            int i3 = i2 - 2;
                            if (!sw4Var.d0) {
                                if (sw4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        wdb wdbVar = (wdb) arrayList3.get(i3);
                                        sw4Var.a0.a(wdbVar, wdbVar.K ? sw4.e(ow4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                sw4Var.f(sw4.m0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < sw4Var.g0.size()) {
                                ls6 ls6Var = (ls6) sw4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !sw4Var.R) {
                                    jic jicVar2 = sw4Var.a0;
                                    if (ls6Var.b && !ls6Var.d()) {
                                        r1 = sw4.e(ow4Var);
                                    }
                                    jicVar2.a(ls6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(ls6Var)) {
                                        arrayList2.remove(ls6Var);
                                    } else if (arrayList2.size() + 1 > sw4Var.S) {
                                        int i4 = -sw4Var.O;
                                        sw4Var.O = i4;
                                        ol.B3(i4, ow4Var, null);
                                        vx0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(ls6Var);
                                    }
                                    ol.W3(sw4Var.d);
                                    sw4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        kw4 kw4Var = sw4Var.r;
                        r7 r7Var = sw4Var.H;
                        if (r7Var != null) {
                            ol.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < kw4Var.c.size() && (jicVar = sw4Var.a0) != null) {
                            jicVar.a(kw4Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        ruVar.setOnItemLongClickListener(new iw3(this, (byte) 25));
        ruVar.setOnScrollListener(new jw4(this, b2));
        a aVar = new a(context, w73Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, tye.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ep2(this, (byte) 18));
        r6 w = aVar.w();
        x62 x62Var = new x62(this, context, w, w73Var, (byte) 1);
        this.G = x62Var;
        x62Var.setSubMenuOpenSide(1);
        aVar.addView(x62Var, 0, tye.d(-2, -1.0f, 51, ol.P1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b3 = 2;
        x62Var.setOnClickListener(new View.OnClickListener(this) { // from class: fw4
            public final /* synthetic */ sw4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                sw4 sw4Var = this.b;
                switch (b4) {
                    case 0:
                        if (sw4Var.J.getAlpha() >= 0.25f) {
                            sw4Var.g(true);
                            break;
                        }
                        break;
                    case 1:
                        sw4Var.g(false);
                        break;
                    case 2:
                        sw4Var.G.U(null, null);
                        break;
                    default:
                        if (sw4Var.J.getAlpha() >= 0.25f) {
                            sw4Var.g(false);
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
        textView.setTypeface(ol.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(ol.M(4.0f));
        textView.setPadding(0, ol.m, ol.M(10.0f), 0);
        x62Var.addView(textView, tye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, tye.e(-1, -1, es7.D1));
        mc9 mc9Var = new mc9(context, w73Var);
        this.n = mc9Var;
        mc9Var.setLayoutManager(new m95(3));
        kw4 kw4Var = new kw4(this);
        this.r = kw4Var;
        mc9Var.setAdapter(kw4Var);
        byte b4 = 1;
        mc9Var.setOnScrollListener(new jw4(this, b4));
        mc9Var.setClipToPadding(true);
        float f2 = 10.0f;
        mc9Var.i(new bs1((byte) 5));
        frameLayout.addView(mc9Var, tye.e(-1, -1, es7.D1));
        in2 in2Var = new in2(context, w73Var, b4);
        in2Var.setViewType(2);
        in2Var.setAlpha(0.0f);
        in2Var.setVisibility(8);
        frameLayout.addView(in2Var, tye.e(-1, -1, es7.D1));
        t8b t8bVar = new t8b(context, in2Var, 11, w73Var);
        this.s = t8bVar;
        t8bVar.d.setTextSize(1, 16.0f);
        vub.X(t8bVar.d, xtb.y6, w73Var);
        t8bVar.d.setTypeface(null);
        t8bVar.d.setText(pf6.M0(2131745475, null));
        this.w = new n16(this, false, new wl3(this, (byte) 10));
        frameLayout.addView(t8bVar, tye.e(-1, -1, es7.D1));
        mc9Var.setEmptyView(t8bVar);
        r7 a = w.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new zm0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(pf6.M0(2131745476, null));
        final byte b5 = 1;
        mc9Var.setOnItemClickListener(new ac9(this) { // from class: hw4
            public final /* synthetic */ sw4 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i2, View view) {
                jic jicVar;
                byte b32 = b5;
                sw4 sw4Var = this.b;
                switch (b32) {
                    case 0:
                        ArrayList arrayList2 = sw4Var.k0;
                        ArrayList arrayList3 = sw4Var.c0;
                        if (i2 >= 2 && sw4Var.a0 != null && (view instanceof ow4)) {
                            ow4 ow4Var = (ow4) view;
                            int i3 = i2 - 2;
                            if (!sw4Var.d0) {
                                if (sw4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        wdb wdbVar = (wdb) arrayList3.get(i3);
                                        sw4Var.a0.a(wdbVar, wdbVar.K ? sw4.e(ow4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                sw4Var.f(sw4.m0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < sw4Var.g0.size()) {
                                ls6 ls6Var = (ls6) sw4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !sw4Var.R) {
                                    jic jicVar2 = sw4Var.a0;
                                    if (ls6Var.b && !ls6Var.d()) {
                                        r1 = sw4.e(ow4Var);
                                    }
                                    jicVar2.a(ls6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(ls6Var)) {
                                        arrayList2.remove(ls6Var);
                                    } else if (arrayList2.size() + 1 > sw4Var.S) {
                                        int i4 = -sw4Var.O;
                                        sw4Var.O = i4;
                                        ol.B3(i4, ow4Var, null);
                                        vx0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(ls6Var);
                                    }
                                    ol.W3(sw4Var.d);
                                    sw4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        kw4 kw4Var2 = sw4Var.r;
                        r7 r7Var = sw4Var.H;
                        if (r7Var != null) {
                            ol.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < kw4Var2.c.size() && (jicVar = sw4Var.a0) != null) {
                            jicVar.a(kw4Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = zg7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                wdb wdbVar = (wdb) obj;
                if (!wdbVar.g && !wdbVar.w) {
                    this.c0.add(wdbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            vub.h(xtb.h5, w73Var, linearLayout);
            linearLayout.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(ol.n > 0 ? 0.0f : f2) + ol.n);
            addView(linearLayout, tye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(ol.M(32.0f));
            linearLayout.setVisibility(8);
            a61 a61Var = new a61(w73Var, context, true);
            a61Var.setRoundRadius(24);
            this.K = a61Var;
            a61Var.i(pf6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(a61Var, tye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b6 = 3;
                a61Var.setOnClickListener(new View.OnClickListener(this) { // from class: fw4
                    public final /* synthetic */ sw4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b6;
                        sw4 sw4Var = this.b;
                        switch (b42) {
                            case 0:
                                if (sw4Var.J.getAlpha() >= 0.25f) {
                                    sw4Var.g(true);
                                    break;
                                }
                                break;
                            case 1:
                                sw4Var.g(false);
                                break;
                            case 2:
                                sw4Var.G.U(null, null);
                                break;
                            default:
                                if (sw4Var.J.getAlpha() >= 0.25f) {
                                    sw4Var.g(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            a61 a61Var2 = new a61(w73Var, context, z3);
            a61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            mo2 mo2Var = new mo2(R.drawable.mini_collage, 0);
            float f3 = -ol.M(1.33f);
            float M = ol.M(0.66f);
            mo2Var.r = f3;
            mo2Var.s = M;
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) pf6.M0(2131744422, null));
            a61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(a61Var2, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            a61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: fw4
                public final /* synthetic */ sw4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b2;
                    sw4 sw4Var = this.b;
                    switch (b42) {
                        case 0:
                            if (sw4Var.J.getAlpha() >= 0.25f) {
                                sw4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            sw4Var.g(false);
                            break;
                        case 2:
                            sw4Var.G.U(null, null);
                            break;
                        default:
                            if (sw4Var.J.getAlpha() >= 0.25f) {
                                sw4Var.g(false);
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
            int M2 = ol.M(56.0f);
            int i3 = xtb.Fi;
            ShapeDrawable K = xtb.K(M2, xtb.v0(i3, w73Var));
            rub M3 = vub.M(i3);
            imageView.setBackground(K);
            vub.j(imageView, K, M3, null, w73Var);
            e5f.b(imageView, 0.1f, 1.5f);
            addView(imageView, tye.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b7 = 1;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: fw4
                public final /* synthetic */ sw4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b7;
                    sw4 sw4Var = this.b;
                    switch (b42) {
                        case 0:
                            if (sw4Var.J.getAlpha() >= 0.25f) {
                                sw4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            sw4Var.g(false);
                            break;
                        case 2:
                            sw4Var.G.U(null, null);
                            break;
                        default:
                            if (sw4Var.J.getAlpha() >= 0.25f) {
                                sw4Var.g(false);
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
        this.h0.q(ix4.n != null ? ix4.n.d : null, new el4((byte) 20));
        if (bs6Var2 != null && bs6Var2 != m0) {
            bs6Var2 = this.h0.f(bs6Var2);
        }
        i();
        if (bs6Var2 == null || (bs6Var2 == m0 && this.c0.size() <= 0)) {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                bs6Var2 = (bs6) this.h0.f;
                this.f0 = bs6Var2;
            } else {
                bs6Var2 = (bs6) this.j0.get(0);
                this.f0 = bs6Var2;
            }
        } else {
            this.f0 = bs6Var2;
        }
        this.g0 = b(bs6Var2);
        j();
        bs6 bs6Var3 = this.f0;
        if (bs6Var3 == ((bs6) this.h0.f)) {
            this.E.setText(pf6.M0(2131752195, null));
            return;
        }
        bs6 bs6Var4 = m0;
        TextView textView2 = this.E;
        if (bs6Var3 == bs6Var4) {
            textView2.setText(pf6.M0(2131744319, null));
        } else {
            textView2.setText(bs6Var3.c);
        }
    }

    public static void d(sw4 sw4Var, ex4 ex4Var) {
        qp qpVar = sw4Var.h0;
        ArrayList arrayList = sw4Var.k0;
        if (qpVar.q(ex4Var, new el4((byte) 18))) {
            sw4Var.i();
            bs6 bs6Var = sw4Var.f0;
            if (bs6Var == null) {
                ArrayList arrayList2 = sw4Var.j0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    bs6Var = (bs6) qpVar.f;
                    sw4Var.f0 = bs6Var;
                } else {
                    bs6Var = (bs6) sw4Var.j0.get(0);
                    sw4Var.f0 = bs6Var;
                }
            } else if (bs6Var != m0) {
                bs6Var = qpVar.f(bs6Var);
                if (bs6Var == null) {
                    bs6Var = (bs6) qpVar.f;
                }
                sw4Var.f0 = bs6Var;
            }
            sw4Var.g0 = sw4Var.b(bs6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof ls6) && ((xw4) qpVar.a).b((ls6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            sw4Var.j();
            mw4 mw4Var = sw4Var.f;
            if (mw4Var != null) {
                mw4Var.f();
            }
        }
    }

    public static Bitmap e(ow4 ow4Var) {
        Bitmap bitmap;
        if (ow4Var == null || (bitmap = ow4Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.E(6.0f, bitmap);
    }

    public final List b(bs6 bs6Var) {
        if (bs6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = bs6Var.e;
        bw4 bw4Var = bs6Var.f;
        boolean z = this.M;
        int i = 0;
        if (bw4Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                ls6 ls6Var = (ls6) abstractList.get(i);
                if (!z || !ls6Var.b) {
                    arrayList.add(ls6Var);
                }
                i++;
            }
            return arrayList;
        }
        if (!z) {
            return abstractList;
        }
        ew4[] ew4VarArr = bw4Var.e;
        ew4[] ew4VarArr2 = new ew4[ew4VarArr.length];
        int length = ew4VarArr.length;
        int i2 = 0;
        while (i < length) {
            ew4 ew4Var = ew4VarArr[i];
            if (!ew4Var.c) {
                ew4VarArr2[i2] = ew4Var;
                i2++;
            }
            i++;
        }
        xw4 xw4Var = (xw4) this.h0.a;
        if (i2 != ew4VarArr.length) {
            ew4VarArr = (ew4[]) Arrays.copyOf(ew4VarArr2, i2);
        }
        return new uw4(ew4VarArr, xw4Var);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = zg7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    wdb wdbVar = (wdb) obj;
                    if (!wdbVar.g && !wdbVar.w) {
                        arrayList.add(wdbVar);
                    }
                }
            }
            i();
            j();
            mw4 mw4Var = this.f;
            if (mw4Var != null) {
                mw4Var.f();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float h = h();
        boolean z = h <= ((float) z00.d(32.0f, a.getCurrentActionBarHeight() + ol.m, 0));
        float d = this.T.d(z);
        float S1 = ol.S1(h, 0.0f, d);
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
        RectF rectF = ol.P;
        rectF.set(0.0f, S1, getWidth(), ol.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, ol.M(14.0f), ol.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, S1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(bs6 bs6Var, boolean z) {
        this.f0 = bs6Var;
        this.g0 = b(bs6Var);
        this.k0.clear();
        j();
        bs6 bs6Var2 = this.f0;
        bs6 bs6Var3 = (bs6) this.h0.f;
        TextView textView = this.E;
        if (bs6Var2 == bs6Var3) {
            textView.setText(pf6.M0(2131752195, null));
        } else if (bs6Var2 == m0) {
            textView.setText(pf6.M0(2131744319, null));
        } else {
            textView.setText(bs6Var2.c);
        }
        this.f.f();
        xr0 xr0Var = this.e;
        if (!z) {
            xr0Var.g1(1, ol.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        x86 x86Var = new x86(getContext(), 2);
        x86Var.a = 1;
        x86Var.p = ol.M(16.0f) + (-a.getCurrentActionBarHeight());
        xr0Var.v0(x86Var);
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        ow4 ow4Var;
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = this.k0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.a0.a((ls6) arrayList.get(0), null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            ru ruVar = this.d;
            if (i >= size) {
                this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                arrayList.clear();
                ol.W3(ruVar);
                k();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            ls6 ls6Var = (ls6) obj;
            if (!ls6Var.b || ls6Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= ruVar.getChildCount()) {
                        ow4Var = null;
                        break;
                    }
                    View childAt = ruVar.getChildAt(i2);
                    if (childAt instanceof ow4) {
                        ow4Var = (ow4) childAt;
                        if (ow4Var.T == ls6Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = e(ow4Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public int getPadding() {
        return (int) (ol.q.y * 0.35f);
    }

    public bs6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        return pf6.M0(this.M ? 2131754421 : 2131752078, null);
    }

    public final int h() {
        int padding;
        ru ruVar = this.d;
        if (ruVar == null || ruVar.getChildCount() <= 0) {
            padding = getPadding();
        } else {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            for (int i2 = 0; i2 < ruVar.getChildCount(); i2++) {
                View childAt = ruVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        }
        return ruVar == null ? padding : ol.V1(ruVar.getAlpha(), 0, padding);
    }

    public final void i() {
        sc scVar;
        x62 x62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new gw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        bs6 bs6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, bs6Var);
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
            bs6 bs6Var2 = (bs6) this.j0.get(i);
            w73 w73Var = this.b;
            if (bs6Var2 == bs6Var) {
                scVar = new sc(getContext(), bs6Var2.d, pf6.N0("StoryDraftsAlbum"), arrayList3.size(), w73Var);
            } else {
                List b = b(bs6Var2);
                if (!b.isEmpty()) {
                    scVar = new sc(getContext(), bs6Var2.d, bs6Var2.c, b.size(), w73Var);
                }
            }
            x62Var.getPopupLayout().addView(scVar);
            scVar.setOnClickListener(new ig3(this, bs6Var2, (byte) 18));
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
            op8.t(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -ol.n : ol.M(8.0f)), j63.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            a61 a61Var = this.K;
            if (a61Var != null) {
                a61Var.i(pf6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(ol.n > 0 ? 0.0f : 10.0f) + ol.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? ol.M(32.0f) : 0.0f).setInterpolator(j63.h).setDuration(320L).setListener(new ai4((byte) 3, this, z)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ix4 a = ix4.a();
        ArrayList arrayList = a.c;
        fx4 fx4Var = this.i0;
        if (!arrayList.contains(fx4Var)) {
            arrayList.add(fx4Var);
        }
        ex4 ex4Var = a.d;
        if (ex4Var != null) {
            d(this, ex4Var);
        }
        es7.f(this.a).b(this, es7.B5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ix4.a().c(this.i0);
        es7.f(this.a).n(this, es7.B5);
        ow4.f0.clear();
        ow4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = ow4.d0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((vq3) arrayList.get(i)).cleanupQueue();
                ((vq3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + ol.m;
        ru ruVar = this.d;
        ruVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = ol.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + ol.m;
        int M3 = ol.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            M = ol.M((ol.n > 0 ? 0 : 10) + es7.y1);
        }
        ruVar.setPadding(M2, currentActionBarHeight2, M3, M + ol.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-ol.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(ol.n > 0 ? 0.0f : 10.0f) + ol.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + ol.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = ol.n;
        int i3 = ol.m;
        int M4 = ol.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i3, M4, 0);
        if (!ol.P1()) {
            Point point = ol.q;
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
            ol.W3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(jic jicVar) {
        this.a0 = jicVar;
    }

    public void setOnSelectMultipleListener(lic licVar) {
        this.b0 = licVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
