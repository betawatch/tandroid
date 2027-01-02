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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class tu4 extends FrameLayout implements fq7 {
    public static final mp6 p0 = new mp6();
    public final TextView H;
    public final Drawable I;
    public final f52 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final e61 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final un W;
    public final int a;
    public boolean a0;
    public final e53 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final pv d;
    public qjf d0;
    public final b22 e;
    public sjf e0;
    public final nu4 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public mp6 i0;
    public List j0;
    public final sq k0;
    public final fv4 l0;
    public ArrayList m0;
    public final a89 n;
    public final ArrayList n0;
    public c6 o0;
    public final lu4 r;
    public final r0b s;
    public final bz5 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu4(int i, Context context, e53 e53Var, mp6 mp6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        mp6 mp6Var2 = mp6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new un(this, 0L, 350L, q33.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new sq((byte) 6);
        this.l0 = new fv4(new WeakReference(this), new zi4((byte) 22));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = e53Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(pm.M(2.33f), 0.0f, pm.M(-0.4f), TLObject.FLAG_27);
        pv pvVar = new pv(this, context, e53Var, (byte) 22);
        this.d = pvVar;
        pvVar.setItemSelectorColorProvider(new zi4((byte) 24));
        nu4 nu4Var = new nu4(this);
        this.f = nu4Var;
        pvVar.setAdapter(nu4Var);
        b22 b22Var = new b22(this);
        this.e = b22Var;
        pvVar.setLayoutManager(b22Var);
        pvVar.setFastScrollEnabled(1);
        pvVar.setFastScrollVisible(true);
        pvVar.getFastScroll().setAlpha(0.0f);
        b22Var.O = new rv(this, (byte) 9);
        pvVar.i(new ah3((byte) 5));
        final byte b = 0;
        pvVar.setClipToPadding(false);
        addView(pvVar, f2i.e(-1, -1, jq7.D1));
        pvVar.setOnItemClickListener(new o79(this) { // from class: iu4
            public final /* synthetic */ tu4 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i2, View view) {
                qjf qjfVar;
                byte b2 = b;
                tu4 tu4Var = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList2 = tu4Var.n0;
                        ArrayList arrayList3 = tu4Var.f0;
                        if (i2 >= 2 && tu4Var.d0 != null && (view instanceof pu4)) {
                            pu4 pu4Var = (pu4) view;
                            int i3 = i2 - 2;
                            if (!tu4Var.g0) {
                                if (tu4Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        s5b s5bVar = (s5b) arrayList3.get(i3);
                                        tu4Var.d0.a(s5bVar, s5bVar.K ? tu4.e(pu4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                tu4Var.f(tu4.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < tu4Var.j0.size()) {
                                vp6 vp6Var = (vp6) tu4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !tu4Var.U) {
                                    qjf qjfVar2 = tu4Var.d0;
                                    if (vp6Var.b && !vp6Var.d()) {
                                        r1 = tu4.e(pu4Var);
                                    }
                                    qjfVar2.a(vp6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(vp6Var)) {
                                        arrayList2.remove(vp6Var);
                                    } else if (arrayList2.size() + 1 > tu4Var.V) {
                                        int i4 = -tu4Var.R;
                                        tu4Var.R = i4;
                                        pm.F3(i4, pu4Var, null);
                                        yx0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(vp6Var);
                                    }
                                    pm.a4(tu4Var.d);
                                    tu4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        lu4 lu4Var = tu4Var.r;
                        t7 t7Var = tu4Var.K;
                        if (t7Var != null) {
                            pm.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < lu4Var.c.size() && (qjfVar = tu4Var.d0) != null) {
                            qjfVar.a(lu4Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        pvVar.setOnItemLongClickListener(new ur3((Object) this, (byte) 28));
        pvVar.setOnScrollListener(new ku4(this, b));
        a aVar = new a(context, e53Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.L(436207615, false);
        aVar.M(-1, false);
        aVar.M(-1, true);
        addView(aVar, f2i.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new yf2(this, (byte) 20));
        t6 y = aVar.y();
        f52 f52Var = new f52(this, context, y, e53Var, (byte) 1);
        this.J = f52Var;
        f52Var.setSubMenuOpenSide(1);
        aVar.addView(f52Var, 0, f2i.d(-2, -1.0f, 51, pm.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b2 = 2;
        f52Var.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
            public final /* synthetic */ tu4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tu4 tu4Var = this.b;
                switch (b3) {
                    case 0:
                        if (tu4Var.M.getAlpha() >= 0.25f) {
                            tu4Var.g(true);
                            break;
                        }
                        break;
                    case 1:
                        tu4Var.g(false);
                        break;
                    case 2:
                        tu4Var.J.V(null, null);
                        break;
                    default:
                        if (tu4Var.M.getAlpha() >= 0.25f) {
                            tu4Var.g(false);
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
        textView.setTypeface(pm.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(pm.M(4.0f));
        textView.setPadding(0, pm.m, pm.M(10.0f), 0);
        f52Var.addView(textView, f2i.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        a89 a89Var = new a89(context, e53Var);
        this.n = a89Var;
        float f2 = 10.0f;
        a89Var.setLayoutManager(new z85(3));
        lu4 lu4Var = new lu4(this);
        this.r = lu4Var;
        a89Var.setAdapter(lu4Var);
        byte b3 = 1;
        a89Var.setOnScrollListener(new ku4(this, b3));
        a89Var.setClipToPadding(true);
        a89Var.i(new ah3((byte) 4));
        frameLayout.addView(a89Var, f2i.e(-1, -1, jq7.D1));
        cl2 cl2Var = new cl2(context, e53Var, b3);
        cl2Var.setViewType(2);
        cl2Var.setAlpha(0.0f);
        cl2Var.setVisibility(8);
        frameLayout.addView(cl2Var, f2i.e(-1, -1, jq7.D1));
        r0b r0bVar = new r0b(context, cl2Var, 11, e53Var);
        this.s = r0bVar;
        r0bVar.d.setTextSize(1, 16.0f);
        fwe.X(r0bVar.d, eve.s6, e53Var);
        r0bVar.d.setTypeface(null);
        r0bVar.d.setText(md6.M0(2131745289, null));
        this.w = new bz5(this, false, new ik3(this, (byte) 10));
        frameLayout.addView(r0bVar, f2i.e(-1, -1, jq7.D1));
        a89Var.setEmptyView(r0bVar);
        t7 a = y.a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new tn0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(md6.M0(2131745290, null));
        final byte b4 = 1;
        a89Var.setOnItemClickListener(new o79(this) { // from class: iu4
            public final /* synthetic */ tu4 b;

            {
                this.b = this;
            }

            @Override // o79
            public final void f(int i2, View view) {
                qjf qjfVar;
                byte b22 = b4;
                tu4 tu4Var = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList2 = tu4Var.n0;
                        ArrayList arrayList3 = tu4Var.f0;
                        if (i2 >= 2 && tu4Var.d0 != null && (view instanceof pu4)) {
                            pu4 pu4Var = (pu4) view;
                            int i3 = i2 - 2;
                            if (!tu4Var.g0) {
                                if (tu4Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        s5b s5bVar = (s5b) arrayList3.get(i3);
                                        tu4Var.d0.a(s5bVar, s5bVar.K ? tu4.e(pu4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                tu4Var.f(tu4.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < tu4Var.j0.size()) {
                                vp6 vp6Var = (vp6) tu4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !tu4Var.U) {
                                    qjf qjfVar2 = tu4Var.d0;
                                    if (vp6Var.b && !vp6Var.d()) {
                                        r1 = tu4.e(pu4Var);
                                    }
                                    qjfVar2.a(vp6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(vp6Var)) {
                                        arrayList2.remove(vp6Var);
                                    } else if (arrayList2.size() + 1 > tu4Var.V) {
                                        int i4 = -tu4Var.R;
                                        tu4Var.R = i4;
                                        pm.F3(i4, pu4Var, null);
                                        yx0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(vp6Var);
                                    }
                                    pm.a4(tu4Var.d);
                                    tu4Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        lu4 lu4Var2 = tu4Var.r;
                        t7 t7Var = tu4Var.K;
                        if (t7Var != null) {
                            pm.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < lu4Var2.c.size() && (qjfVar = tu4Var.d0) != null) {
                            qjfVar.a(lu4Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = rd7.w1(i).S1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                s5b s5bVar = (s5b) obj;
                if (!s5bVar.g && !s5bVar.w) {
                    this.f0.add(s5bVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            fwe.h(eve.b5, e53Var, linearLayout);
            linearLayout.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(pm.n > 0 ? 0.0f : f2) + pm.n);
            addView(linearLayout, f2i.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(pm.M(32.0f));
            linearLayout.setVisibility(8);
            e61 e61Var = new e61(e53Var, context, true);
            e61Var.setRoundRadius(24);
            this.N = e61Var;
            e61Var.i(md6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(e61Var, f2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b5 = 3;
                e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
                    public final /* synthetic */ tu4 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b5;
                        tu4 tu4Var = this.b;
                        switch (b32) {
                            case 0:
                                if (tu4Var.M.getAlpha() >= 0.25f) {
                                    tu4Var.g(true);
                                    break;
                                }
                                break;
                            case 1:
                                tu4Var.g(false);
                                break;
                            case 2:
                                tu4Var.J.V(null, null);
                                break;
                            default:
                                if (tu4Var.M.getAlpha() >= 0.25f) {
                                    tu4Var.g(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            e61 e61Var2 = new e61(e53Var, context, z3);
            e61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            final byte b6 = 0;
            jm2 jm2Var = new jm2(R.drawable.mini_collage, 0);
            float f3 = -pm.M(1.33f);
            float M = pm.M(0.66f);
            jm2Var.r = f3;
            jm2Var.s = M;
            spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131744162, null));
            e61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(e61Var2, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
                public final /* synthetic */ tu4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b6;
                    tu4 tu4Var = this.b;
                    switch (b32) {
                        case 0:
                            if (tu4Var.M.getAlpha() >= 0.25f) {
                                tu4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            tu4Var.g(false);
                            break;
                        case 2:
                            tu4Var.J.V(null, null);
                            break;
                        default:
                            if (tu4Var.M.getAlpha() >= 0.25f) {
                                tu4Var.g(false);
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
            int M2 = pm.M(56.0f);
            int i3 = eve.xi;
            ShapeDrawable I = eve.I(M2, eve.u0(i3, e53Var));
            bwe M3 = fwe.M(i3);
            imageView.setBackground(I);
            fwe.j(imageView, I, M3, null, e53Var);
            bai.b(imageView, 0.1f, 1.5f);
            addView(imageView, f2i.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b7 = 1;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
                public final /* synthetic */ tu4 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b7;
                    tu4 tu4Var = this.b;
                    switch (b32) {
                        case 0:
                            if (tu4Var.M.getAlpha() >= 0.25f) {
                                tu4Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            tu4Var.g(false);
                            break;
                        case 2:
                            tu4Var.J.V(null, null);
                            break;
                        default:
                            if (tu4Var.M.getAlpha() >= 0.25f) {
                                tu4Var.g(false);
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
        this.k0.t(iv4.n != null ? iv4.n.d : null, new zi4((byte) 23));
        if (mp6Var2 != null && mp6Var2 != p0) {
            mp6Var2 = this.k0.i(mp6Var2);
        }
        i();
        if (mp6Var2 == null || (mp6Var2 == p0 && this.f0.size() <= 0)) {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                mp6Var2 = (mp6) this.k0.f;
                this.i0 = mp6Var2;
            } else {
                mp6Var2 = (mp6) this.m0.get(0);
                this.i0 = mp6Var2;
            }
        } else {
            this.i0 = mp6Var2;
        }
        this.j0 = b(mp6Var2);
        j();
        mp6 mp6Var3 = this.i0;
        if (mp6Var3 == ((mp6) this.k0.f)) {
            this.H.setText(md6.M0(2131752162, null));
            return;
        }
        mp6 mp6Var4 = p0;
        TextView textView2 = this.H;
        if (mp6Var3 == mp6Var4) {
            textView2.setText(md6.M0(2131744058, null));
        } else {
            textView2.setText(mp6Var3.c);
        }
    }

    public static void d(tu4 tu4Var, ev4 ev4Var) {
        sq sqVar = tu4Var.k0;
        ArrayList arrayList = tu4Var.n0;
        if (sqVar.t(ev4Var, new zi4((byte) 21))) {
            tu4Var.i();
            mp6 mp6Var = tu4Var.i0;
            if (mp6Var == null) {
                ArrayList arrayList2 = tu4Var.m0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    mp6Var = (mp6) sqVar.f;
                    tu4Var.i0 = mp6Var;
                } else {
                    mp6Var = (mp6) tu4Var.m0.get(0);
                    tu4Var.i0 = mp6Var;
                }
            } else if (mp6Var != p0) {
                mp6Var = sqVar.i(mp6Var);
                if (mp6Var == null) {
                    mp6Var = (mp6) sqVar.f;
                }
                tu4Var.i0 = mp6Var;
            }
            tu4Var.j0 = tu4Var.b(mp6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof vp6) && ((kg4) sqVar.a).c0((vp6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            tu4Var.j();
            nu4 nu4Var = tu4Var.f;
            if (nu4Var != null) {
                nu4Var.f();
            }
        }
    }

    public static Bitmap e(pu4 pu4Var) {
        Bitmap bitmap;
        if (pu4Var == null || (bitmap = pu4Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.F(6.0f, bitmap);
    }

    public final List b(mp6 mp6Var) {
        if (mp6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = mp6Var.e;
        cu4 cu4Var = mp6Var.f;
        boolean z = this.P;
        int i = 0;
        if (cu4Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                vp6 vp6Var = (vp6) abstractList.get(i);
                if (!z || !vp6Var.b) {
                    arrayList.add(vp6Var);
                }
                i++;
            }
            return arrayList;
        }
        if (!z) {
            return abstractList;
        }
        fu4[] fu4VarArr = cu4Var.e;
        fu4[] fu4VarArr2 = new fu4[fu4VarArr.length];
        int length = fu4VarArr.length;
        int i2 = 0;
        while (i < length) {
            fu4 fu4Var = fu4VarArr[i];
            if (!fu4Var.c) {
                fu4VarArr2[i2] = fu4Var;
                i2++;
            }
            i++;
        }
        kg4 kg4Var = (kg4) this.k0.a;
        if (i2 != fu4VarArr.length) {
            fu4VarArr = (fu4[]) Arrays.copyOf(fu4VarArr2, i2);
        }
        return new vu4(fu4VarArr, kg4Var);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = rd7.w1(this.a).S1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    s5b s5bVar = (s5b) obj;
                    if (!s5bVar.g && !s5bVar.w) {
                        arrayList.add(s5bVar);
                    }
                }
            }
            i();
            j();
            nu4 nu4Var = this.f;
            if (nu4Var != null) {
                nu4Var.f();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float h = h();
        boolean z = h <= ((float) b50.d(32.0f, a.getCurrentActionBarHeight() + pm.m, 0));
        float e = this.W.e(z);
        float V1 = pm.V1(h, 0.0f, e);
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
        c6 c6Var = this.o0;
        if (c6Var != null) {
            c6Var.setAlpha(1.0f - e);
        }
        RectF rectF = pm.P;
        rectF.set(0.0f, V1, getWidth(), pm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, V1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(mp6 mp6Var, boolean z) {
        this.i0 = mp6Var;
        this.j0 = b(mp6Var);
        this.n0.clear();
        j();
        mp6 mp6Var2 = this.i0;
        mp6 mp6Var3 = (mp6) this.k0.f;
        TextView textView = this.H;
        if (mp6Var2 == mp6Var3) {
            textView.setText(md6.M0(2131752162, null));
        } else if (mp6Var2 == p0) {
            textView.setText(md6.M0(2131744058, null));
        } else {
            textView.setText(mp6Var2.c);
        }
        this.f.f();
        b22 b22Var = this.e;
        if (!z) {
            b22Var.g1(1, pm.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        j66 j66Var = new j66(getContext(), 2);
        j66Var.a = 1;
        j66Var.p = pm.M(16.0f) + (-a.getCurrentActionBarHeight());
        b22Var.v0(j66Var);
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        pu4 pu4Var;
        if (this.e0 == null) {
            return;
        }
        ArrayList arrayList = this.n0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.d0.a((vp6) arrayList.get(0), null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            pv pvVar = this.d;
            if (i >= size) {
                this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                arrayList.clear();
                pm.a4(pvVar);
                k();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            vp6 vp6Var = (vp6) obj;
            if (!vp6Var.b || vp6Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= pvVar.getChildCount()) {
                        pu4Var = null;
                        break;
                    }
                    View childAt = pvVar.getChildAt(i2);
                    if (childAt instanceof pu4) {
                        pu4Var = (pu4) childAt;
                        if (pu4Var.W == vp6Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = e(pu4Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public int getPadding() {
        return (int) (pm.q.y * 0.35f);
    }

    public mp6 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        return md6.M0(this.P ? 2131754421 : 2131752044, null);
    }

    public final int h() {
        int padding;
        pv pvVar = this.d;
        if (pvVar == null || pvVar.getChildCount() <= 0) {
            padding = getPadding();
        } else {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            for (int i2 = 0; i2 < pvVar.getChildCount(); i2++) {
                View childAt = pvVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        }
        return pvVar == null ? padding : pm.Y1(pvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        vd vdVar;
        f52 f52Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = f52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new hu4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        mp6 mp6Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, mp6Var);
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
            mp6 mp6Var2 = (mp6) this.m0.get(i);
            e53 e53Var = this.b;
            if (mp6Var2 == mp6Var) {
                vdVar = new vd(getContext(), mp6Var2.d, md6.N0("StoryDraftsAlbum"), arrayList3.size(), e53Var);
            } else {
                List b = b(mp6Var2);
                if (!b.isEmpty()) {
                    vdVar = new vd(getContext(), mp6Var2.d, mp6Var2.c, b.size(), e53Var);
                }
            }
            f52Var.getPopupLayout().addView(vdVar);
            vdVar.setOnClickListener(new sf3(this, mp6Var2, (byte) 18));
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
            qm8.u(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -pm.n : pm.M(8.0f)), q33.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            e61 e61Var = this.N;
            if (e61Var != null) {
                e61Var.i(md6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(pm.n > 0 ? 0.0f : 10.0f) + pm.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? pm.M(32.0f) : 0.0f).setInterpolator(q33.h).setDuration(320L).setListener(new ph4(this, z, (byte) 2)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        iv4 a = iv4.a();
        ArrayList arrayList = a.c;
        fv4 fv4Var = this.l0;
        if (!arrayList.contains(fv4Var)) {
            arrayList.add(fv4Var);
        }
        ev4 ev4Var = a.d;
        if (ev4Var != null) {
            d(this, ev4Var);
        }
        jq7.f(this.a).b(this, jq7.H5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        iv4.a().c(this.l0);
        jq7.f(this.a).n(this, jq7.H5);
        pu4.i0.clear();
        pu4.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = pu4.g0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((lp3) arrayList.get(i)).cleanupQueue();
                ((lp3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + pm.m;
        pv pvVar = this.d;
        pvVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = pm.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + pm.m;
        int M3 = pm.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            M = pm.M((pm.n > 0 ? 0 : 10) + jq7.y1);
        }
        pvVar.setPadding(M2, currentActionBarHeight2, M3, M + pm.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-pm.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(pm.n > 0 ? 0.0f : 10.0f) + pm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + pm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = pm.n;
        int i3 = pm.m;
        int M4 = pm.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i3, M4, 0);
        if (!pm.S1()) {
            Point point = pm.q;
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
            pm.a4(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(qjf qjfVar) {
        this.d0 = qjfVar;
    }

    public void setOnSelectMultipleListener(sjf sjfVar) {
        this.e0 = sjfVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
