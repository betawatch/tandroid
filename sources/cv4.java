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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class cv4 extends FrameLayout implements hq7 {
    public static final kq6 m0 = new kq6();
    public final TextView E;
    public final Drawable F;
    public final s52 G;
    public final r7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final d51 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final mm T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public ggc a0;
    public final j63 b;
    public igc b0;
    public final Paint c;
    public final ArrayList c0;
    public final fu d;
    public boolean d0;
    public final ar0 e;
    public boolean e0;
    public final wu4 f;
    public kq6 f0;
    public List g0;
    public final FrameLayout h;
    public final ep h0;
    public final ov4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final ra9 n;
    public final uu4 r;
    public final u6b s;
    public final vz5 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv4(int i, Context context, j63 j63Var, kq6 kq6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        kq6 kq6Var2 = kq6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new mm(this, 0L, 350L, v43.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new ep((byte) 4);
        this.i0 = new ov4(new WeakReference(this), new oj4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = j63Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(hl.M(2.33f), 0.0f, hl.M(-0.4f), TLObject.FLAG_27);
        fu fuVar = new fu(this, context, j63Var, (byte) 22);
        this.d = fuVar;
        fuVar.setItemSelectorColorProvider(new oj4((byte) 21));
        wu4 wu4Var = new wu4(this);
        this.f = wu4Var;
        fuVar.setAdapter(wu4Var);
        ar0 ar0Var = new ar0(this, (byte) 3);
        this.e = ar0Var;
        fuVar.setLayoutManager(ar0Var);
        fuVar.setFastScrollEnabled(1);
        fuVar.setFastScrollVisible(true);
        fuVar.getFastScroll().setAlpha(0.0f);
        byte b = 6;
        ar0Var.O = new cr1(this, b);
        fuVar.i(new dr1(b));
        final byte b2 = 0;
        fuVar.setClipToPadding(false);
        addView(fuVar, rwe.e(-1, -1, lq7.D1));
        fuVar.setOnItemClickListener(new fa9(this) { // from class: ru4
            public final /* synthetic */ cv4 b;

            {
                this.b = this;
            }

            @Override // fa9
            public final void d(int i2, View view) {
                ggc ggcVar;
                byte b3 = b2;
                cv4 cv4Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList2 = cv4Var.k0;
                        ArrayList arrayList3 = cv4Var.c0;
                        if (i2 >= 2 && cv4Var.a0 != null && (view instanceof yu4)) {
                            yu4 yu4Var = (yu4) view;
                            int i3 = i2 - 2;
                            if (!cv4Var.d0) {
                                if (cv4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        zbb zbbVar = (zbb) arrayList3.get(i3);
                                        cv4Var.a0.a(zbbVar, zbbVar.K ? cv4.e(yu4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                cv4Var.f(cv4.m0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < cv4Var.g0.size()) {
                                uq6 uq6Var = (uq6) cv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cv4Var.R) {
                                    ggc ggcVar2 = cv4Var.a0;
                                    if (uq6Var.b && !uq6Var.d()) {
                                        r1 = cv4.e(yu4Var);
                                    }
                                    ggcVar2.a(uq6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(uq6Var)) {
                                        arrayList2.remove(uq6Var);
                                    } else if (arrayList2.size() + 1 > cv4Var.S) {
                                        int i4 = -cv4Var.O;
                                        cv4Var.O = i4;
                                        hl.B3(i4, yu4Var, null);
                                        yw0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(uq6Var);
                                    }
                                    hl.W3(cv4Var.d);
                                    cv4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        uu4 uu4Var = cv4Var.r;
                        r7 r7Var = cv4Var.H;
                        if (r7Var != null) {
                            hl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uu4Var.c.size() && (ggcVar = cv4Var.a0) != null) {
                            ggcVar.a(uu4Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        fuVar.setOnItemLongClickListener(new yu3(this, (byte) 24));
        fuVar.setOnScrollListener(new tu4(this, b2));
        a aVar = new a(context, j63Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.G(436207615, false);
        aVar.H(-1, false);
        aVar.H(-1, true);
        addView(aVar, rwe.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ug2(this, (byte) 19));
        r6 t = aVar.t();
        s52 s52Var = new s52(this, context, t, j63Var, (byte) 2);
        this.G = s52Var;
        s52Var.setSubMenuOpenSide(1);
        aVar.addView(s52Var, 0, rwe.d(-2, -1.0f, 51, hl.P1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b3 = 2;
        s52Var.setOnClickListener(new View.OnClickListener(this) { // from class: pu4
            public final /* synthetic */ cv4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                cv4 cv4Var = this.b;
                switch (b4) {
                    case 0:
                        if (cv4Var.J.getAlpha() >= 0.25f) {
                            cv4Var.g(true);
                            break;
                        }
                        break;
                    case 1:
                        cv4Var.g(false);
                        break;
                    case 2:
                        cv4Var.G.U(null, null);
                        break;
                    default:
                        if (cv4Var.J.getAlpha() >= 0.25f) {
                            cv4Var.g(false);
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
        textView.setTypeface(hl.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(hl.M(4.0f));
        textView.setPadding(0, hl.m, hl.M(10.0f), 0);
        s52Var.addView(textView, rwe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, rwe.e(-1, -1, lq7.D1));
        ra9 ra9Var = new ra9(context, j63Var);
        this.n = ra9Var;
        ra9Var.setLayoutManager(new u75(3));
        uu4 uu4Var = new uu4(this);
        this.r = uu4Var;
        ra9Var.setAdapter(uu4Var);
        byte b4 = 1;
        ra9Var.setOnScrollListener(new tu4(this, b4));
        ra9Var.setClipToPadding(true);
        float f2 = 10.0f;
        ra9Var.i(new dr1((byte) 5));
        frameLayout.addView(ra9Var, rwe.e(-1, -1, lq7.D1));
        bm2 bm2Var = new bm2(context, j63Var, b4);
        bm2Var.setViewType(2);
        bm2Var.setAlpha(0.0f);
        bm2Var.setVisibility(8);
        frameLayout.addView(bm2Var, rwe.e(-1, -1, lq7.D1));
        u6b u6bVar = new u6b(context, bm2Var, 11, j63Var);
        this.s = u6bVar;
        u6bVar.d.setTextSize(1, 16.0f);
        vsb.X(u6bVar.d, xrb.y6, j63Var);
        u6bVar.d.setTypeface(null);
        u6bVar.d.setText(xd6.M0(2131745480, null));
        this.w = new vz5(this, false, new lk3(this, (byte) 10));
        frameLayout.addView(u6bVar, rwe.e(-1, -1, lq7.D1));
        ra9Var.setEmptyView(u6bVar);
        r7 a = t.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new cm0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(xd6.M0(2131745481, null));
        final byte b5 = 1;
        ra9Var.setOnItemClickListener(new fa9(this) { // from class: ru4
            public final /* synthetic */ cv4 b;

            {
                this.b = this;
            }

            @Override // fa9
            public final void d(int i2, View view) {
                ggc ggcVar;
                byte b32 = b5;
                cv4 cv4Var = this.b;
                switch (b32) {
                    case 0:
                        ArrayList arrayList2 = cv4Var.k0;
                        ArrayList arrayList3 = cv4Var.c0;
                        if (i2 >= 2 && cv4Var.a0 != null && (view instanceof yu4)) {
                            yu4 yu4Var = (yu4) view;
                            int i3 = i2 - 2;
                            if (!cv4Var.d0) {
                                if (cv4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        zbb zbbVar = (zbb) arrayList3.get(i3);
                                        cv4Var.a0.a(zbbVar, zbbVar.K ? cv4.e(yu4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                cv4Var.f(cv4.m0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < cv4Var.g0.size()) {
                                uq6 uq6Var = (uq6) cv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cv4Var.R) {
                                    ggc ggcVar2 = cv4Var.a0;
                                    if (uq6Var.b && !uq6Var.d()) {
                                        r1 = cv4.e(yu4Var);
                                    }
                                    ggcVar2.a(uq6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(uq6Var)) {
                                        arrayList2.remove(uq6Var);
                                    } else if (arrayList2.size() + 1 > cv4Var.S) {
                                        int i4 = -cv4Var.O;
                                        cv4Var.O = i4;
                                        hl.B3(i4, yu4Var, null);
                                        yw0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(uq6Var);
                                    }
                                    hl.W3(cv4Var.d);
                                    cv4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        uu4 uu4Var2 = cv4Var.r;
                        r7 r7Var = cv4Var.H;
                        if (r7Var != null) {
                            hl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uu4Var2.c.size() && (ggcVar = cv4Var.a0) != null) {
                            ggcVar.a(uu4Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = ef7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                zbb zbbVar = (zbb) obj;
                if (!zbbVar.g && !zbbVar.w) {
                    this.c0.add(zbbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            vsb.h(xrb.h5, j63Var, linearLayout);
            linearLayout.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(10.0f), hl.M(hl.n > 0 ? 0.0f : f2) + hl.n);
            addView(linearLayout, rwe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(hl.M(32.0f));
            linearLayout.setVisibility(8);
            d51 d51Var = new d51(j63Var, context, true);
            d51Var.setRoundRadius(24);
            this.K = d51Var;
            d51Var.i(xd6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(d51Var, rwe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b6 = 3;
                d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: pu4
                    public final /* synthetic */ cv4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b6;
                        cv4 cv4Var = this.b;
                        switch (b42) {
                            case 0:
                                if (cv4Var.J.getAlpha() >= 0.25f) {
                                    cv4Var.g(true);
                                    break;
                                }
                                break;
                            case 1:
                                cv4Var.g(false);
                                break;
                            case 2:
                                cv4Var.G.U(null, null);
                                break;
                            default:
                                if (cv4Var.J.getAlpha() >= 0.25f) {
                                    cv4Var.g(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            d51 d51Var2 = new d51(j63Var, context, z3);
            d51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            gn2 gn2Var = new gn2(R.drawable.mini_collage, 0);
            float f3 = -hl.M(1.33f);
            float M = hl.M(0.66f);
            gn2Var.r = f3;
            gn2Var.s = M;
            spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131744428, null));
            d51Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(d51Var2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pu4
                public final /* synthetic */ cv4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b2;
                    cv4 cv4Var = this.b;
                    switch (b42) {
                        case 0:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            cv4Var.g(false);
                            break;
                        case 2:
                            cv4Var.G.U(null, null);
                            break;
                        default:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(false);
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
            int M2 = hl.M(56.0f);
            int i3 = xrb.Fi;
            ShapeDrawable K = xrb.K(M2, xrb.v0(i3, j63Var));
            rsb M3 = vsb.M(i3);
            imageView.setBackground(K);
            vsb.j(imageView, K, M3, null, j63Var);
            c3f.b(imageView, 0.1f, 1.5f);
            addView(imageView, rwe.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b7 = 1;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: pu4
                public final /* synthetic */ cv4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b7;
                    cv4 cv4Var = this.b;
                    switch (b42) {
                        case 0:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            cv4Var.g(false);
                            break;
                        case 2:
                            cv4Var.G.U(null, null);
                            break;
                        default:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(false);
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
        this.h0.q(rv4.n != null ? rv4.n.d : null, new oj4((byte) 20));
        if (kq6Var2 != null && kq6Var2 != m0) {
            kq6Var2 = this.h0.f(kq6Var2);
        }
        i();
        if (kq6Var2 == null || (kq6Var2 == m0 && this.c0.size() <= 0)) {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                kq6Var2 = (kq6) this.h0.f;
                this.f0 = kq6Var2;
            } else {
                kq6Var2 = (kq6) this.j0.get(0);
                this.f0 = kq6Var2;
            }
        } else {
            this.f0 = kq6Var2;
        }
        this.g0 = b(kq6Var2);
        j();
        kq6 kq6Var3 = this.f0;
        if (kq6Var3 == ((kq6) this.h0.f)) {
            this.E.setText(xd6.M0(2131752195, null));
            return;
        }
        kq6 kq6Var4 = m0;
        TextView textView2 = this.E;
        if (kq6Var3 == kq6Var4) {
            textView2.setText(xd6.M0(2131744325, null));
        } else {
            textView2.setText(kq6Var3.c);
        }
    }

    public static void d(cv4 cv4Var, nv4 nv4Var) {
        ep epVar = cv4Var.h0;
        ArrayList arrayList = cv4Var.k0;
        if (epVar.q(nv4Var, new oj4((byte) 18))) {
            cv4Var.i();
            kq6 kq6Var = cv4Var.f0;
            if (kq6Var == null) {
                ArrayList arrayList2 = cv4Var.j0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    kq6Var = (kq6) epVar.f;
                    cv4Var.f0 = kq6Var;
                } else {
                    kq6Var = (kq6) cv4Var.j0.get(0);
                    cv4Var.f0 = kq6Var;
                }
            } else if (kq6Var != m0) {
                kq6Var = epVar.f(kq6Var);
                if (kq6Var == null) {
                    kq6Var = (kq6) epVar.f;
                }
                cv4Var.f0 = kq6Var;
            }
            cv4Var.g0 = cv4Var.b(kq6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof uq6) && ((zh4) epVar.a).O((uq6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            cv4Var.j();
            wu4 wu4Var = cv4Var.f;
            if (wu4Var != null) {
                wu4Var.f();
            }
        }
    }

    public static Bitmap e(yu4 yu4Var) {
        Bitmap bitmap;
        if (yu4Var == null || (bitmap = yu4Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.E(6.0f, bitmap);
    }

    public final List b(kq6 kq6Var) {
        if (kq6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = kq6Var.e;
        lu4 lu4Var = kq6Var.f;
        boolean z = this.M;
        int i = 0;
        if (lu4Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                uq6 uq6Var = (uq6) abstractList.get(i);
                if (!z || !uq6Var.b) {
                    arrayList.add(uq6Var);
                }
                i++;
            }
            return arrayList;
        }
        if (!z) {
            return abstractList;
        }
        ou4[] ou4VarArr = lu4Var.e;
        ou4[] ou4VarArr2 = new ou4[ou4VarArr.length];
        int length = ou4VarArr.length;
        int i2 = 0;
        while (i < length) {
            ou4 ou4Var = ou4VarArr[i];
            if (!ou4Var.c) {
                ou4VarArr2[i2] = ou4Var;
                i2++;
            }
            i++;
        }
        zh4 zh4Var = (zh4) this.h0.a;
        if (i2 != ou4VarArr.length) {
            ou4VarArr = (ou4[]) Arrays.copyOf(ou4VarArr2, i2);
        }
        return new ev4(ou4VarArr, zh4Var);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = ef7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    zbb zbbVar = (zbb) obj;
                    if (!zbbVar.g && !zbbVar.w) {
                        arrayList.add(zbbVar);
                    }
                }
            }
            i();
            j();
            wu4 wu4Var = this.f;
            if (wu4Var != null) {
                wu4Var.f();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float h = h();
        boolean z = h <= ((float) b00.d(32.0f, a.getCurrentActionBarHeight() + hl.m, 0));
        float d = this.T.d(z);
        float S1 = hl.S1(h, 0.0f, d);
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
        RectF rectF = hl.P;
        rectF.set(0.0f, S1, getWidth(), hl.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, hl.M(14.0f), hl.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, S1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(kq6 kq6Var, boolean z) {
        this.f0 = kq6Var;
        this.g0 = b(kq6Var);
        this.k0.clear();
        j();
        kq6 kq6Var2 = this.f0;
        kq6 kq6Var3 = (kq6) this.h0.f;
        TextView textView = this.E;
        if (kq6Var2 == kq6Var3) {
            textView.setText(xd6.M0(2131752195, null));
        } else if (kq6Var2 == m0) {
            textView.setText(xd6.M0(2131744325, null));
        } else {
            textView.setText(kq6Var2.c);
        }
        this.f.f();
        ar0 ar0Var = this.e;
        if (!z) {
            ar0Var.g1(1, hl.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        g76 g76Var = new g76(getContext(), 2);
        g76Var.a = 1;
        g76Var.p = hl.M(16.0f) + (-a.getCurrentActionBarHeight());
        ar0Var.v0(g76Var);
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        yu4 yu4Var;
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = this.k0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.a0.a((uq6) arrayList.get(0), null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            fu fuVar = this.d;
            if (i >= size) {
                this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                arrayList.clear();
                hl.W3(fuVar);
                k();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            uq6 uq6Var = (uq6) obj;
            if (!uq6Var.b || uq6Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= fuVar.getChildCount()) {
                        yu4Var = null;
                        break;
                    }
                    View childAt = fuVar.getChildAt(i2);
                    if (childAt instanceof yu4) {
                        yu4Var = (yu4) childAt;
                        if (yu4Var.T == uq6Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = e(yu4Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public int getPadding() {
        return (int) (hl.q.y * 0.35f);
    }

    public kq6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        return xd6.M0(this.M ? 2131754421 : 2131752078, null);
    }

    public final int h() {
        int padding;
        fu fuVar = this.d;
        if (fuVar == null || fuVar.getChildCount() <= 0) {
            padding = getPadding();
        } else {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            for (int i2 = 0; i2 < fuVar.getChildCount(); i2++) {
                View childAt = fuVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        }
        return fuVar == null ? padding : hl.V1(fuVar.getAlpha(), 0, padding);
    }

    public final void i() {
        lc lcVar;
        s52 s52Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new qu4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        kq6 kq6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, kq6Var);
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
            kq6 kq6Var2 = (kq6) this.j0.get(i);
            j63 j63Var = this.b;
            if (kq6Var2 == kq6Var) {
                lcVar = new lc(getContext(), kq6Var2.d, xd6.N0("StoryDraftsAlbum"), arrayList3.size(), j63Var);
            } else {
                List b = b(kq6Var2);
                if (!b.isEmpty()) {
                    lcVar = new lc(getContext(), kq6Var2.d, kq6Var2.c, b.size(), j63Var);
                }
            }
            s52Var.getPopupLayout().addView(lcVar);
            lcVar.setOnClickListener(new ve3(this, kq6Var2, (byte) 18));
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
            tn8.t(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -hl.n : hl.M(8.0f)), v43.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            d51 d51Var = this.K;
            if (d51Var != null) {
                d51Var.i(xd6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(10.0f), hl.M(hl.n > 0 ? 0.0f : 10.0f) + hl.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? hl.M(32.0f) : 0.0f).setInterpolator(v43.h).setDuration(320L).setListener(new jg4((byte) 3, this, z)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        rv4 a = rv4.a();
        ArrayList arrayList = a.c;
        ov4 ov4Var = this.i0;
        if (!arrayList.contains(ov4Var)) {
            arrayList.add(ov4Var);
        }
        nv4 nv4Var = a.d;
        if (nv4Var != null) {
            d(this, nv4Var);
        }
        lq7.f(this.a).b(this, lq7.B5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv4.a().c(this.i0);
        lq7.f(this.a).n(this, lq7.B5);
        yu4.f0.clear();
        yu4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = yu4.d0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((hp3) arrayList.get(i)).cleanupQueue();
                ((hp3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + hl.m;
        fu fuVar = this.d;
        fuVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = hl.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + hl.m;
        int M3 = hl.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            M = hl.M((hl.n > 0 ? 0 : 10) + lq7.y1);
        }
        fuVar.setPadding(M2, currentActionBarHeight2, M3, M + hl.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-hl.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(10.0f), hl.M(hl.n > 0 ? 0.0f : 10.0f) + hl.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + hl.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = hl.n;
        int i3 = hl.m;
        int M4 = hl.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i3, M4, 0);
        if (!hl.P1()) {
            Point point = hl.q;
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
            hl.W3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(ggc ggcVar) {
        this.a0 = ggcVar;
    }

    public void setOnSelectMultipleListener(igc igcVar) {
        this.b0 = igcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
