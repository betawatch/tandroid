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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class b35 extends FrameLayout implements m28 {
    public static final v07 p0 = new v07();
    public final TextView H;
    public final Drawable I;
    public final u82 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final y71 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final go W;
    public final int a;
    public boolean a0;
    public final ta3 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final cw d;
    public xfe d0;
    public final o52 e;
    public zfe e0;
    public final v25 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public v07 i0;
    public List j0;
    public final dr k0;
    public final o35 l0;
    public ArrayList m0;
    public final pn9 n;
    public final ArrayList n0;
    public b6 o0;
    public final t25 r;
    public final ilb s;
    public final ia6 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b35(int i, Context context, ta3 ta3Var, v07 v07Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        v07 v07Var2 = v07Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new go(this, 0L, 350L, c93.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new dr((byte) 5);
        this.l0 = new o35(new WeakReference(this), new zq4((byte) 23));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = ta3Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(an.M(2.33f), 0.0f, an.M(-0.4f), TLObject.FLAG_27);
        cw cwVar = new cw(this, context, ta3Var, (byte) 22);
        this.d = cwVar;
        cwVar.setItemSelectorColorProvider(new zq4((byte) 25));
        v25 v25Var = new v25(this);
        this.f = v25Var;
        cwVar.setAdapter(v25Var);
        o52 o52Var = new o52(this);
        this.e = o52Var;
        cwVar.setLayoutManager(o52Var);
        cwVar.setFastScrollEnabled(1);
        cwVar.setFastScrollVisible(true);
        cwVar.getFastScroll().setAlpha(0.0f);
        o52Var.O = new rt0(this, (byte) 7);
        cwVar.i(new qm3((byte) 5));
        final byte b = 0;
        cwVar.setClipToPadding(false);
        addView(cwVar, hyg.e(-1, -1, q28.D1));
        cwVar.setOnItemClickListener(new dn9(this) { // from class: q25
            public final /* synthetic */ b35 b;

            {
                this.b = this;
            }

            @Override // dn9
            public final void e(int i2, View view) {
                xfe xfeVar;
                byte b2 = b;
                b35 b35Var = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList2 = b35Var.n0;
                        ArrayList arrayList3 = b35Var.f0;
                        if (i2 >= 2 && b35Var.d0 != null && (view instanceof x25)) {
                            x25 x25Var = (x25) view;
                            int i3 = i2 - 2;
                            if (!b35Var.g0) {
                                if (b35Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        vqb vqbVar = (vqb) arrayList3.get(i3);
                                        b35Var.d0.a(vqbVar, vqbVar.K ? b35.e(x25Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                b35Var.f(b35.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < b35Var.j0.size()) {
                                f17 f17Var = (f17) b35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !b35Var.U) {
                                    xfe xfeVar2 = b35Var.d0;
                                    if (f17Var.b && !f17Var.d()) {
                                        r1 = b35.e(x25Var);
                                    }
                                    xfeVar2.a(f17Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(f17Var)) {
                                        arrayList2.remove(f17Var);
                                    } else if (arrayList2.size() + 1 > b35Var.V) {
                                        int i4 = -b35Var.R;
                                        b35Var.R = i4;
                                        an.F3(i4, x25Var, null);
                                        oz0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(f17Var);
                                    }
                                    an.a4(b35Var.d);
                                    b35Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        t25 t25Var = b35Var.r;
                        t7 t7Var = b35Var.K;
                        if (t7Var != null) {
                            an.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < t25Var.c.size() && (xfeVar = b35Var.d0) != null) {
                            xfeVar.a(t25Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        cwVar.setOnItemLongClickListener(new tx3((Object) this, (byte) 28));
        cwVar.setOnScrollListener(new s25(this, b));
        a aVar = new a(context, ta3Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, hyg.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new rk2(this, (byte) 19));
        s6 y = aVar.y();
        u82 u82Var = new u82(this, context, y, ta3Var, (byte) 1);
        this.J = u82Var;
        u82Var.setSubMenuOpenSide(1);
        aVar.addView(u82Var, 0, hyg.d(-2, -1.0f, 51, an.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b2 = 2;
        u82Var.setOnClickListener(new View.OnClickListener(this) { // from class: o25
            public final /* synthetic */ b35 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b35 b35Var = this.b;
                switch (b3) {
                    case 0:
                        if (b35Var.M.getAlpha() >= 0.25f) {
                            b35Var.g(true);
                            break;
                        }
                        break;
                    case 1:
                        b35Var.g(false);
                        break;
                    case 2:
                        b35Var.J.U(null, null);
                        break;
                    default:
                        if (b35Var.M.getAlpha() >= 0.25f) {
                            b35Var.g(false);
                            break;
                        }
                        break;
                }
            }
        });
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(an.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(an.M(4.0f));
        textView.setPadding(0, an.m, an.M(10.0f), 0);
        u82Var.addView(textView, hyg.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        pn9 pn9Var = new pn9(context, ta3Var);
        this.n = pn9Var;
        float f2 = 10.0f;
        pn9Var.setLayoutManager(new ph5(3));
        t25 t25Var = new t25(this);
        this.r = t25Var;
        pn9Var.setAdapter(t25Var);
        byte b3 = 1;
        pn9Var.setOnScrollListener(new s25(this, b3));
        pn9Var.setClipToPadding(true);
        pn9Var.i(new qm3((byte) 4));
        frameLayout.addView(pn9Var, hyg.e(-1, -1, q28.D1));
        zp2 zp2Var = new zp2(context, ta3Var, b3);
        zp2Var.setViewType(2);
        zp2Var.setAlpha(0.0f);
        zp2Var.setVisibility(8);
        frameLayout.addView(zp2Var, hyg.e(-1, -1, q28.D1));
        ilb ilbVar = new ilb(context, zp2Var, 11, ta3Var);
        this.s = ilbVar;
        ilbVar.d.setTextSize(1, 16.0f);
        hrd.X(ilbVar.d, fqd.s6, ta3Var);
        ilbVar.d.setTypeface(null);
        ilbVar.d.setText(oo6.M0(2131745322, null));
        this.w = new ia6(this, false, new dq3(this, (byte) 10));
        frameLayout.addView(ilbVar, hyg.e(-1, -1, q28.D1));
        pn9Var.setEmptyView(ilbVar);
        t7 a = y.a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new yo0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(oo6.M0(2131745323, null));
        final byte b4 = 1;
        pn9Var.setOnItemClickListener(new dn9(this) { // from class: q25
            public final /* synthetic */ b35 b;

            {
                this.b = this;
            }

            @Override // dn9
            public final void e(int i2, View view) {
                xfe xfeVar;
                byte b22 = b4;
                b35 b35Var = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList2 = b35Var.n0;
                        ArrayList arrayList3 = b35Var.f0;
                        if (i2 >= 2 && b35Var.d0 != null && (view instanceof x25)) {
                            x25 x25Var = (x25) view;
                            int i3 = i2 - 2;
                            if (!b35Var.g0) {
                                if (b35Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        vqb vqbVar = (vqb) arrayList3.get(i3);
                                        b35Var.d0.a(vqbVar, vqbVar.K ? b35.e(x25Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                b35Var.f(b35.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < b35Var.j0.size()) {
                                f17 f17Var = (f17) b35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !b35Var.U) {
                                    xfe xfeVar2 = b35Var.d0;
                                    if (f17Var.b && !f17Var.d()) {
                                        r1 = b35.e(x25Var);
                                    }
                                    xfeVar2.a(f17Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(f17Var)) {
                                        arrayList2.remove(f17Var);
                                    } else if (arrayList2.size() + 1 > b35Var.V) {
                                        int i4 = -b35Var.R;
                                        b35Var.R = i4;
                                        an.F3(i4, x25Var, null);
                                        oz0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(f17Var);
                                    }
                                    an.a4(b35Var.d);
                                    b35Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        t25 t25Var2 = b35Var.r;
                        t7 t7Var = b35Var.K;
                        if (t7Var != null) {
                            an.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < t25Var2.c.size() && (xfeVar = b35Var.d0) != null) {
                            xfeVar.a(t25Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = wp7.w1(i).S1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                vqb vqbVar = (vqb) obj;
                if (!vqbVar.g && !vqbVar.w) {
                    this.f0.add(vqbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            hrd.h(fqd.b5, ta3Var, linearLayout);
            linearLayout.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(an.n > 0 ? 0.0f : f2) + an.n);
            addView(linearLayout, hyg.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(an.M(32.0f));
            linearLayout.setVisibility(8);
            y71 y71Var = new y71(ta3Var, context, true);
            y71Var.setRoundRadius(24);
            this.N = y71Var;
            y71Var.i(oo6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(y71Var, hyg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b5 = 3;
                y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: o25
                    public final /* synthetic */ b35 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b5;
                        b35 b35Var = this.b;
                        switch (b32) {
                            case 0:
                                if (b35Var.M.getAlpha() >= 0.25f) {
                                    b35Var.g(true);
                                    break;
                                }
                                break;
                            case 1:
                                b35Var.g(false);
                                break;
                            case 2:
                                b35Var.J.U(null, null);
                                break;
                            default:
                                if (b35Var.M.getAlpha() >= 0.25f) {
                                    b35Var.g(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            y71 y71Var2 = new y71(ta3Var, context, z3);
            y71Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            final byte b6 = 0;
            gr2 gr2Var = new gr2(R.drawable.mini_collage, 0);
            float f3 = -an.M(1.33f);
            float M = an.M(0.66f);
            gr2Var.r = f3;
            gr2Var.s = M;
            spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131744232, null));
            y71Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(y71Var2, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: o25
                public final /* synthetic */ b35 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b6;
                    b35 b35Var = this.b;
                    switch (b32) {
                        case 0:
                            if (b35Var.M.getAlpha() >= 0.25f) {
                                b35Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            b35Var.g(false);
                            break;
                        case 2:
                            b35Var.J.U(null, null);
                            break;
                        default:
                            if (b35Var.M.getAlpha() >= 0.25f) {
                                b35Var.g(false);
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            this.M = null;
            this.N = null;
            ImageView imageView = new ImageView(context);
            this.L = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.floating_check);
            int M2 = an.M(56.0f);
            int i3 = fqd.xi;
            ShapeDrawable I = fqd.I(M2, fqd.u0(i3, ta3Var));
            drd M3 = hrd.M(i3);
            imageView.setBackground(I);
            hrd.j(imageView, I, M3, null, ta3Var);
            y4h.b(imageView, 0.1f, 1.5f);
            addView(imageView, hyg.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b7 = 1;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: o25
                public final /* synthetic */ b35 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b7;
                    b35 b35Var = this.b;
                    switch (b32) {
                        case 0:
                            if (b35Var.M.getAlpha() >= 0.25f) {
                                b35Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            b35Var.g(false);
                            break;
                        case 2:
                            b35Var.J.U(null, null);
                            break;
                        default:
                            if (b35Var.M.getAlpha() >= 0.25f) {
                                b35Var.g(false);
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
        this.k0.q(r35.n != null ? r35.n.d : null, new zq4((byte) 24));
        if (v07Var2 != null && v07Var2 != p0) {
            v07Var2 = this.k0.f(v07Var2);
        }
        i();
        if (v07Var2 == null || (v07Var2 == p0 && this.f0.size() <= 0)) {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                v07Var2 = (v07) this.k0.f;
                this.i0 = v07Var2;
            } else {
                v07Var2 = (v07) this.m0.get(0);
                this.i0 = v07Var2;
            }
        } else {
            this.i0 = v07Var2;
        }
        this.j0 = b(v07Var2);
        j();
        v07 v07Var3 = this.i0;
        if (v07Var3 == ((v07) this.k0.f)) {
            this.H.setText(oo6.M0(2131752162, null));
            return;
        }
        v07 v07Var4 = p0;
        TextView textView2 = this.H;
        if (v07Var3 == v07Var4) {
            textView2.setText(oo6.M0(2131744129, null));
        } else {
            textView2.setText(v07Var3.c);
        }
    }

    public static void d(b35 b35Var, n35 n35Var) {
        dr drVar = b35Var.k0;
        ArrayList arrayList = b35Var.n0;
        if (drVar.q(n35Var, new zq4((byte) 22))) {
            b35Var.i();
            v07 v07Var = b35Var.i0;
            if (v07Var == null) {
                ArrayList arrayList2 = b35Var.m0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    v07Var = (v07) drVar.f;
                    b35Var.i0 = v07Var;
                } else {
                    v07Var = (v07) b35Var.m0.get(0);
                    b35Var.i0 = v07Var;
                }
            } else if (v07Var != p0) {
                v07Var = drVar.f(v07Var);
                if (v07Var == null) {
                    v07Var = (v07) drVar.f;
                }
                b35Var.i0 = v07Var;
            }
            b35Var.j0 = b35Var.b(v07Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof f17) && ((g35) drVar.a).b((f17) obj) == null) {
                    arrayList.remove(size);
                }
            }
            b35Var.j();
            v25 v25Var = b35Var.f;
            if (v25Var != null) {
                v25Var.f();
            }
        }
    }

    public static Bitmap e(x25 x25Var) {
        Bitmap bitmap;
        if (x25Var == null || (bitmap = x25Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.E(6.0f, bitmap);
    }

    public final List b(v07 v07Var) {
        if (v07Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = v07Var.e;
        k25 k25Var = v07Var.f;
        boolean z = this.P;
        int i = 0;
        if (k25Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                f17 f17Var = (f17) abstractList.get(i);
                if (!z || !f17Var.b) {
                    arrayList.add(f17Var);
                }
                i++;
            }
            return arrayList;
        }
        if (!z) {
            return abstractList;
        }
        n25[] n25VarArr = k25Var.e;
        n25[] n25VarArr2 = new n25[n25VarArr.length];
        int length = n25VarArr.length;
        int i2 = 0;
        while (i < length) {
            n25 n25Var = n25VarArr[i];
            if (!n25Var.c) {
                n25VarArr2[i2] = n25Var;
                i2++;
            }
            i++;
        }
        g35 g35Var = (g35) this.k0.a;
        if (i2 != n25VarArr.length) {
            n25VarArr = (n25[]) Arrays.copyOf(n25VarArr2, i2);
        }
        return new d35(n25VarArr, g35Var);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = wp7.w1(this.a).S1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    vqb vqbVar = (vqb) obj;
                    if (!vqbVar.g && !vqbVar.w) {
                        arrayList.add(vqbVar);
                    }
                }
            }
            i();
            j();
            v25 v25Var = this.f;
            if (v25Var != null) {
                v25Var.f();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float h = h();
        boolean z = h <= ((float) w50.d(32.0f, a.getCurrentActionBarHeight() + an.m, 0));
        float e = this.W.e(z);
        float V1 = an.V1(h, 0.0f, e);
        if (z != this.x) {
            this.x = z;
            c(z);
            this.d.getFastScroll().animate().alpha(this.x ? 1.0f : 0.0f).start();
        }
        a aVar = this.y;
        if (aVar != null) {
            aVar.setAlpha(e);
            int i = e <= 0.0f ? 8 : 0;
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        b6 b6Var = this.o0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - e);
        }
        RectF rectF = an.P;
        rectF.set(0.0f, V1, getWidth(), an.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, an.M(14.0f), an.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, V1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(v07 v07Var, boolean z) {
        this.i0 = v07Var;
        this.j0 = b(v07Var);
        this.n0.clear();
        j();
        v07 v07Var2 = this.i0;
        v07 v07Var3 = (v07) this.k0.f;
        TextView textView = this.H;
        if (v07Var2 == v07Var3) {
            textView.setText(oo6.M0(2131752162, null));
        } else if (v07Var2 == p0) {
            textView.setText(oo6.M0(2131744129, null));
        } else {
            textView.setText(v07Var2.c);
        }
        this.f.f();
        o52 o52Var = this.e;
        if (!z) {
            o52Var.g1(1, an.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        xh6 xh6Var = new xh6(getContext(), 2);
        xh6Var.a = 1;
        xh6Var.p = an.M(16.0f) + (-a.getCurrentActionBarHeight());
        o52Var.v0(xh6Var);
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        x25 x25Var;
        if (this.e0 == null) {
            return;
        }
        ArrayList arrayList = this.n0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.d0.a((f17) arrayList.get(0), null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            cw cwVar = this.d;
            if (i >= size) {
                this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                arrayList.clear();
                an.a4(cwVar);
                k();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            f17 f17Var = (f17) obj;
            if (!f17Var.b || f17Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= cwVar.getChildCount()) {
                        x25Var = null;
                        break;
                    }
                    View childAt = cwVar.getChildAt(i2);
                    if (childAt instanceof x25) {
                        x25Var = (x25) childAt;
                        if (x25Var.W == f17Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = e(x25Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public int getPadding() {
        return (int) (an.q.y * 0.35f);
    }

    public v07 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        return oo6.M0(this.P ? 2131754421 : 2131752044, null);
    }

    public final int h() {
        int padding;
        cw cwVar = this.d;
        if (cwVar == null || cwVar.getChildCount() <= 0) {
            padding = getPadding();
        } else {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            for (int i2 = 0; i2 < cwVar.getChildCount(); i2++) {
                View childAt = cwVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        }
        return cwVar == null ? padding : an.Y1(cwVar.getAlpha(), 0, padding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i() {
        xd xdVar;
        u82 u82Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u82Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new p25(arrayList, 0 == true ? 1 : 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        v07 v07Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, v07Var);
        }
        boolean isEmpty2 = this.m0.isEmpty();
        TextView textView = this.H;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.I, (Drawable) null);
        int size = this.m0.size();
        for (int i = 0; i < size; i++) {
            v07 v07Var2 = (v07) this.m0.get(i);
            ta3 ta3Var = this.b;
            if (v07Var2 == v07Var) {
                xdVar = new xd(getContext(), v07Var2.d, oo6.N0("StoryDraftsAlbum"), arrayList3.size(), ta3Var);
            } else {
                List b = b(v07Var2);
                if (!b.isEmpty()) {
                    xdVar = new xd(getContext(), v07Var2.d, v07Var2.c, b.size(), ta3Var);
                }
            }
            u82Var.getPopupLayout().addView(xdVar);
            xdVar.setOnClickListener(new pk3(this, v07Var2, (byte) 19));
        }
    }

    public final void j() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.m0;
        boolean z = true;
        boolean z2 = arrayList2 != null && !arrayList2.isEmpty() && this.m0.get(0) == this.i0 && this.f0.size() > 2;
        this.g0 = z2;
        if (z2 || (this.i0 != p0 && ((arrayList = this.m0) == null || arrayList.isEmpty() || this.m0.get(0) != this.i0))) {
            z = false;
        }
        this.h0 = z;
    }

    public final void k() {
        ArrayList arrayList = this.n0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        ImageView imageView = this.L;
        if (imageView != null) {
            g09.u(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -an.n : an.M(8.0f)), c93.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            y71 y71Var = this.N;
            if (y71Var != null) {
                y71Var.i(oo6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(an.n > 0 ? 0.0f : 10.0f) + an.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? an.M(32.0f) : 0.0f).setInterpolator(c93.h).setDuration(320L).setListener(new op4((byte) 2, this, z)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        r35 a = r35.a();
        ArrayList arrayList = a.c;
        o35 o35Var = this.l0;
        if (!arrayList.contains(o35Var)) {
            arrayList.add(o35Var);
        }
        n35 n35Var = a.d;
        if (n35Var != null) {
            d(this, n35Var);
        }
        q28.f(this.a).b(this, q28.H5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r35.a().c(this.l0);
        q28.f(this.a).n(this, q28.H5);
        x25.i0.clear();
        x25.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = x25.g0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((jv3) arrayList.get(i)).cleanupQueue();
                ((jv3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + an.m;
        cw cwVar = this.d;
        cwVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = an.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + an.m;
        int M3 = an.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            M = an.M((an.n > 0 ? 0 : 10) + q28.y1);
        }
        cwVar.setPadding(M2, currentActionBarHeight2, M3, M + an.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-an.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(an.n > 0 ? 0.0f : 10.0f) + an.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + an.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = an.n;
        int i3 = an.m;
        int M4 = an.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i3, M4, 0);
        if (!an.S1()) {
            Point point = an.q;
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
        this.V = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.U != z) {
            this.U = z;
            an.a4(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(xfe xfeVar) {
        this.d0 = xfeVar;
    }

    public void setOnSelectMultipleListener(zfe zfeVar) {
        this.e0 = zfeVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
