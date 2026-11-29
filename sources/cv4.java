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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class cv4 extends FrameLayout implements kp7 {
    public static final bq6 m0 = new bq6();
    public final TextView E;
    public final Drawable F;
    public final o62 G;
    public final r7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final c61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final mn T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public kfc a0;
    public final f73 b;
    public mfc b0;
    public final Paint c;
    public final ArrayList c0;
    public final fv d;
    public boolean d0;
    public final as0 e;
    public boolean e0;
    public final wu4 f;
    public bq6 f0;
    public List g0;
    public final FrameLayout h;
    public final eq h0;
    public final ov4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final u99 n;
    public final uu4 r;
    public final v5b s;
    public final nz5 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv4(int i, Context context, f73 f73Var, bq6 bq6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        bq6 bq6Var2 = bq6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new mn(this, 0L, 350L, r53.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new eq((byte) 4);
        this.i0 = new ov4(new WeakReference(this), new qj4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = f73Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(hm.L(2.33f), 0.0f, hm.L(-0.4f), TLObject.FLAG_27);
        fv fvVar = new fv(this, context, f73Var, (byte) 22);
        this.d = fvVar;
        fvVar.setItemSelectorColorProvider(new qj4((byte) 21));
        wu4 wu4Var = new wu4(this);
        this.f = wu4Var;
        fvVar.setAdapter(wu4Var);
        as0 as0Var = new as0(this, (byte) 3);
        this.e = as0Var;
        fvVar.setLayoutManager(as0Var);
        fvVar.setFastScrollEnabled(1);
        fvVar.setFastScrollVisible(true);
        fvVar.getFastScroll().setAlpha(0.0f);
        byte b = 6;
        as0Var.O = new as1(this, b);
        fvVar.i(new bs1(b));
        final byte b2 = 0;
        fvVar.setClipToPadding(false);
        addView(fvVar, dve.e(-1, -1, op7.D1));
        fvVar.setOnItemClickListener(new i99(this) { // from class: ru4
            public final /* synthetic */ cv4 b;

            {
                this.b = this;
            }

            @Override // i99
            public final void d(int i2, View view) {
                kfc kfcVar;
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
                                        zab zabVar = (zab) arrayList3.get(i3);
                                        cv4Var.a0.a(zabVar, zabVar.K ? cv4.e(yu4Var) : null);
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
                                lq6 lq6Var = (lq6) cv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cv4Var.R) {
                                    kfc kfcVar2 = cv4Var.a0;
                                    if (lq6Var.b && !lq6Var.d()) {
                                        r1 = cv4.e(yu4Var);
                                    }
                                    kfcVar2.a(lq6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(lq6Var)) {
                                        arrayList2.remove(lq6Var);
                                    } else if (arrayList2.size() + 1 > cv4Var.S) {
                                        int i4 = -cv4Var.O;
                                        cv4Var.O = i4;
                                        hm.A3(i4, yu4Var, null);
                                        xx0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(lq6Var);
                                    }
                                    hm.V3(cv4Var.d);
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
                            hm.t1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uu4Var.c.size() && (kfcVar = cv4Var.a0) != null) {
                            kfcVar.a(uu4Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        fvVar.setOnItemLongClickListener(new ks3(this, (byte) 28));
        fvVar.setOnScrollListener(new tu4(this, b2));
        a aVar = new a(context, f73Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.H(436207615, false);
        aVar.I(-1, false);
        aVar.I(-1, true);
        addView(aVar, dve.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new qh2(this, (byte) 19));
        r6 u = aVar.u();
        o62 o62Var = new o62(this, context, u, f73Var, (byte) 2);
        this.G = o62Var;
        o62Var.setSubMenuOpenSide(1);
        aVar.addView(o62Var, 0, dve.d(-2, -1.0f, 51, hm.O1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b3 = 2;
        o62Var.setOnClickListener(new View.OnClickListener(this) { // from class: pu4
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
        textView.setTypeface(hm.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(hm.L(4.0f));
        textView.setPadding(0, hm.m, hm.L(10.0f), 0);
        o62Var.addView(textView, dve.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, dve.e(-1, -1, op7.D1));
        u99 u99Var = new u99(context, f73Var);
        this.n = u99Var;
        u99Var.setLayoutManager(new m75(3));
        uu4 uu4Var = new uu4(this);
        this.r = uu4Var;
        u99Var.setAdapter(uu4Var);
        byte b4 = 1;
        u99Var.setOnScrollListener(new tu4(this, b4));
        u99Var.setClipToPadding(true);
        float f2 = 10.0f;
        u99Var.i(new bs1((byte) 5));
        frameLayout.addView(u99Var, dve.e(-1, -1, op7.D1));
        ym2 ym2Var = new ym2(context, f73Var, b4);
        ym2Var.setViewType(2);
        ym2Var.setAlpha(0.0f);
        ym2Var.setVisibility(8);
        frameLayout.addView(ym2Var, dve.e(-1, -1, op7.D1));
        v5b v5bVar = new v5b(context, ym2Var, 11, f73Var);
        this.s = v5bVar;
        v5bVar.d.setTextSize(1, 16.0f);
        asb.X(v5bVar.d, brb.y6, f73Var);
        v5bVar.d.setTypeface(null);
        v5bVar.d.setText(nd6.M0(2131745456, null));
        this.w = new nz5(this, false, new gl3(this, (byte) 10));
        frameLayout.addView(v5bVar, dve.e(-1, -1, op7.D1));
        u99Var.setEmptyView(v5bVar);
        r7 a = u.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new cn0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(nd6.M0(2131745457, null));
        final byte b5 = 1;
        u99Var.setOnItemClickListener(new i99(this) { // from class: ru4
            public final /* synthetic */ cv4 b;

            {
                this.b = this;
            }

            @Override // i99
            public final void d(int i2, View view) {
                kfc kfcVar;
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
                                        zab zabVar = (zab) arrayList3.get(i3);
                                        cv4Var.a0.a(zabVar, zabVar.K ? cv4.e(yu4Var) : null);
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
                                lq6 lq6Var = (lq6) cv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cv4Var.R) {
                                    kfc kfcVar2 = cv4Var.a0;
                                    if (lq6Var.b && !lq6Var.d()) {
                                        r1 = cv4.e(yu4Var);
                                    }
                                    kfcVar2.a(lq6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(lq6Var)) {
                                        arrayList2.remove(lq6Var);
                                    } else if (arrayList2.size() + 1 > cv4Var.S) {
                                        int i4 = -cv4Var.O;
                                        cv4Var.O = i4;
                                        hm.A3(i4, yu4Var, null);
                                        xx0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(lq6Var);
                                    }
                                    hm.V3(cv4Var.d);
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
                            hm.t1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uu4Var2.c.size() && (kfcVar = cv4Var.a0) != null) {
                            kfcVar.a(uu4Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = ye7.t1(i).P1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                zab zabVar = (zab) obj;
                if (!zabVar.g && !zabVar.w) {
                    this.c0.add(zabVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            asb.h(brb.h5, f73Var, linearLayout);
            linearLayout.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(hm.n > 0 ? 0.0f : f2) + hm.n);
            addView(linearLayout, dve.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(hm.L(32.0f));
            linearLayout.setVisibility(8);
            c61 c61Var = new c61(f73Var, context, true);
            c61Var.setRoundRadius(24);
            this.K = c61Var;
            c61Var.i(nd6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(c61Var, dve.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b6 = 3;
                c61Var.setOnClickListener(new View.OnClickListener(this) { // from class: pu4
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
            c61 c61Var2 = new c61(f73Var, context, z3);
            c61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            do2 do2Var = new do2(R.drawable.mini_collage, 0);
            float f3 = -hm.L(1.33f);
            float L = hm.L(0.66f);
            do2Var.r = f3;
            do2Var.s = L;
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131744404, null));
            c61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(c61Var2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            c61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pu4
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
            int L2 = hm.L(56.0f);
            int i3 = brb.Fi;
            ShapeDrawable K = brb.K(L2, brb.v0(i3, f73Var));
            wrb M = asb.M(i3);
            imageView.setBackground(K);
            asb.j(imageView, K, M, null, f73Var);
            s1f.b(imageView, 0.1f, 1.5f);
            addView(imageView, dve.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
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
        this.h0.q(rv4.n != null ? rv4.n.d : null, new qj4((byte) 20));
        if (bq6Var2 != null && bq6Var2 != m0) {
            bq6Var2 = this.h0.f(bq6Var2);
        }
        i();
        if (bq6Var2 == null || (bq6Var2 == m0 && this.c0.size() <= 0)) {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                bq6Var2 = (bq6) this.h0.f;
                this.f0 = bq6Var2;
            } else {
                bq6Var2 = (bq6) this.j0.get(0);
                this.f0 = bq6Var2;
            }
        } else {
            this.f0 = bq6Var2;
        }
        this.g0 = b(bq6Var2);
        j();
        bq6 bq6Var3 = this.f0;
        if (bq6Var3 == ((bq6) this.h0.f)) {
            this.E.setText(nd6.M0(2131752171, null));
            return;
        }
        bq6 bq6Var4 = m0;
        TextView textView2 = this.E;
        if (bq6Var3 == bq6Var4) {
            textView2.setText(nd6.M0(2131744301, null));
        } else {
            textView2.setText(bq6Var3.c);
        }
    }

    public static void d(cv4 cv4Var, nv4 nv4Var) {
        eq eqVar = cv4Var.h0;
        ArrayList arrayList = cv4Var.k0;
        if (eqVar.q(nv4Var, new qj4((byte) 18))) {
            cv4Var.i();
            bq6 bq6Var = cv4Var.f0;
            if (bq6Var == null) {
                ArrayList arrayList2 = cv4Var.j0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    bq6Var = (bq6) eqVar.f;
                    cv4Var.f0 = bq6Var;
                } else {
                    bq6Var = (bq6) cv4Var.j0.get(0);
                    cv4Var.f0 = bq6Var;
                }
            } else if (bq6Var != m0) {
                bq6Var = eqVar.f(bq6Var);
                if (bq6Var == null) {
                    bq6Var = (bq6) eqVar.f;
                }
                cv4Var.f0 = bq6Var;
            }
            cv4Var.g0 = cv4Var.b(bq6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof lq6) && ((ci4) eqVar.a).O((lq6) obj) == null) {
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

    public final List b(bq6 bq6Var) {
        if (bq6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = bq6Var.e;
        lu4 lu4Var = bq6Var.f;
        boolean z = this.M;
        int i = 0;
        if (lu4Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                lq6 lq6Var = (lq6) abstractList.get(i);
                if (!z || !lq6Var.b) {
                    arrayList.add(lq6Var);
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
        ci4 ci4Var = (ci4) this.h0.a;
        if (i2 != ou4VarArr.length) {
            ou4VarArr = (ou4[]) Arrays.copyOf(ou4VarArr2, i2);
        }
        return new ev4(ou4VarArr, ci4Var);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = ye7.t1(this.a).P1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    zab zabVar = (zab) obj;
                    if (!zabVar.g && !zabVar.w) {
                        arrayList.add(zabVar);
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
        boolean z = h <= ((float) b10.d(32.0f, a.getCurrentActionBarHeight() + hm.m, 0));
        float d = this.T.d(z);
        float R1 = hm.R1(h, 0.0f, d);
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
        RectF rectF = hm.P;
        rectF.set(0.0f, R1, getWidth(), hm.L(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, hm.L(14.0f), hm.L(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, R1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(bq6 bq6Var, boolean z) {
        this.f0 = bq6Var;
        this.g0 = b(bq6Var);
        this.k0.clear();
        j();
        bq6 bq6Var2 = this.f0;
        bq6 bq6Var3 = (bq6) this.h0.f;
        TextView textView = this.E;
        if (bq6Var2 == bq6Var3) {
            textView.setText(nd6.M0(2131752171, null));
        } else if (bq6Var2 == m0) {
            textView.setText(nd6.M0(2131744301, null));
        } else {
            textView.setText(bq6Var2.c);
        }
        this.f.f();
        as0 as0Var = this.e;
        if (!z) {
            as0Var.g1(1, hm.L(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        x66 x66Var = new x66(getContext(), 2);
        x66Var.a = 1;
        x66Var.p = hm.L(16.0f) + (-a.getCurrentActionBarHeight());
        as0Var.v0(x66Var);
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
            this.a0.a((lq6) arrayList.get(0), null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            fv fvVar = this.d;
            if (i >= size) {
                this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                arrayList.clear();
                hm.V3(fvVar);
                k();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            lq6 lq6Var = (lq6) obj;
            if (!lq6Var.b || lq6Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= fvVar.getChildCount()) {
                        yu4Var = null;
                        break;
                    }
                    View childAt = fvVar.getChildAt(i2);
                    if (childAt instanceof yu4) {
                        yu4Var = (yu4) childAt;
                        if (yu4Var.T == lq6Var) {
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
        return (int) (hm.q.y * 0.35f);
    }

    public bq6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        return nd6.M0(this.M ? 2131754421 : 2131752054, null);
    }

    public final int h() {
        int padding;
        fv fvVar = this.d;
        if (fvVar == null || fvVar.getChildCount() <= 0) {
            padding = getPadding();
        } else {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            for (int i2 = 0; i2 < fvVar.getChildCount(); i2++) {
                View childAt = fvVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        }
        return fvVar == null ? padding : hm.U1(fvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        ld ldVar;
        o62 o62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = o62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new qu4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        bq6 bq6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, bq6Var);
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
            bq6 bq6Var2 = (bq6) this.j0.get(i);
            f73 f73Var = this.b;
            if (bq6Var2 == bq6Var) {
                ldVar = new ld(getContext(), bq6Var2.d, nd6.N0("StoryDraftsAlbum"), arrayList3.size(), f73Var);
            } else {
                List b = b(bq6Var2);
                if (!b.isEmpty()) {
                    ldVar = new ld(getContext(), bq6Var2.d, bq6Var2.c, b.size(), f73Var);
                }
            }
            o62Var.getPopupLayout().addView(ldVar);
            ldVar.setOnClickListener(new sf3(this, bq6Var2, (byte) 18));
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
            um8.t(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -hm.n : hm.L(8.0f)), r53.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            c61 c61Var = this.K;
            if (c61Var != null) {
                c61Var.i(nd6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(hm.n > 0 ? 0.0f : 10.0f) + hm.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? hm.L(32.0f) : 0.0f).setInterpolator(r53.h).setDuration(320L).setListener(new kg4((byte) 3, this, z)).start();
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
        op7.f(this.a).b(this, op7.B5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv4.a().c(this.i0);
        op7.f(this.a).n(this, op7.B5);
        yu4.f0.clear();
        yu4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = yu4.d0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((bq3) arrayList.get(i)).cleanupQueue();
                ((bq3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int L;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + hm.m;
        fv fvVar = this.d;
        fvVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int L2 = hm.L(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + hm.m;
        int L3 = hm.L(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            L = 0;
        } else {
            L = hm.L((hm.n > 0 ? 0 : 10) + op7.y1);
        }
        fvVar.setPadding(L2, currentActionBarHeight2, L3, L + hm.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-hm.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(hm.n > 0 ? 0.0f : 10.0f) + hm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + hm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = hm.n;
        int i3 = hm.m;
        int L4 = hm.L(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i3, L4, 0);
        if (!hm.O1()) {
            Point point = hm.q;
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
            hm.V3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(kfc kfcVar) {
        this.a0 = kfcVar;
    }

    public void setOnSelectMultipleListener(mfc mfcVar) {
        this.b0 = mfcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
