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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class c35 extends FrameLayout implements a38 {
    public static final j17 p0 = new j17();
    public final TextView H;
    public final Drawable I;
    public final v82 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final z71 N;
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
    public final ua3 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final cw d;
    public jhe d0;
    public final p52 e;
    public lhe e0;
    public final w25 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public j17 i0;
    public List j0;
    public final dr k0;
    public final p35 l0;
    public ArrayList m0;
    public final oo9 n;
    public final ArrayList n0;
    public b6 o0;
    public final u25 r;
    public final hmb s;
    public final ka6 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c35(int i, Context context, ua3 ua3Var, j17 j17Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        j17 j17Var2 = j17Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new go(this, 0L, 350L, d93.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new dr((byte) 5);
        this.l0 = new p35(new WeakReference(this), new ar4((byte) 22));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = ua3Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(an.M(2.33f), 0.0f, an.M(-0.4f), TLObject.FLAG_27);
        cw cwVar = new cw(this, context, ua3Var, (byte) 22);
        this.d = cwVar;
        cwVar.setItemSelectorColorProvider(new ar4((byte) 24));
        w25 w25Var = new w25(this);
        this.f = w25Var;
        cwVar.setAdapter(w25Var);
        p52 p52Var = new p52(this);
        this.e = p52Var;
        cwVar.setLayoutManager(p52Var);
        cwVar.setFastScrollEnabled(1);
        cwVar.setFastScrollVisible(true);
        cwVar.getFastScroll().setAlpha(0.0f);
        p52Var.O = new rt0(this, (byte) 7);
        cwVar.i(new rm3((byte) 5));
        final byte b = 0;
        cwVar.setClipToPadding(false);
        addView(cwVar, tzg.e(-1, -1, e38.D1));
        cwVar.setOnItemClickListener(new co9(this) { // from class: r25
            public final /* synthetic */ c35 b;

            {
                this.b = this;
            }

            @Override // co9
            public final void e(int i2, View view) {
                jhe jheVar;
                byte b2 = b;
                c35 c35Var = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList2 = c35Var.n0;
                        ArrayList arrayList3 = c35Var.f0;
                        if (i2 >= 2 && c35Var.d0 != null && (view instanceof y25)) {
                            y25 y25Var = (y25) view;
                            int i3 = i2 - 2;
                            if (!c35Var.g0) {
                                if (c35Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        urb urbVar = (urb) arrayList3.get(i3);
                                        c35Var.d0.a(urbVar, urbVar.K ? c35.e(y25Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                c35Var.f(c35.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < c35Var.j0.size()) {
                                t17 t17Var = (t17) c35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !c35Var.U) {
                                    jhe jheVar2 = c35Var.d0;
                                    if (t17Var.b && !t17Var.d()) {
                                        r1 = c35.e(y25Var);
                                    }
                                    jheVar2.a(t17Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(t17Var)) {
                                        arrayList2.remove(t17Var);
                                    } else if (arrayList2.size() + 1 > c35Var.V) {
                                        int i4 = -c35Var.R;
                                        c35Var.R = i4;
                                        an.F3(i4, y25Var, null);
                                        oz0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(t17Var);
                                    }
                                    an.a4(c35Var.d);
                                    c35Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        u25 u25Var = c35Var.r;
                        t7 t7Var = c35Var.K;
                        if (t7Var != null) {
                            an.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < u25Var.c.size() && (jheVar = c35Var.d0) != null) {
                            jheVar.a(u25Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        cwVar.setOnItemLongClickListener(new ux3((Object) this, (byte) 28));
        cwVar.setOnScrollListener(new t25(this, b));
        a aVar = new a(context, ua3Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, tzg.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new sk2(this, (byte) 19));
        s6 y = aVar.y();
        v82 v82Var = new v82(this, context, y, ua3Var, (byte) 1);
        this.J = v82Var;
        v82Var.setSubMenuOpenSide(1);
        aVar.addView(v82Var, 0, tzg.d(-2, -1.0f, 51, an.S1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b2 = 2;
        v82Var.setOnClickListener(new View.OnClickListener(this) { // from class: p25
            public final /* synthetic */ c35 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                c35 c35Var = this.b;
                switch (b3) {
                    case 0:
                        if (c35Var.M.getAlpha() >= 0.25f) {
                            c35Var.g(true);
                            break;
                        }
                        break;
                    case 1:
                        c35Var.g(false);
                        break;
                    case 2:
                        c35Var.J.U(null, null);
                        break;
                    default:
                        if (c35Var.M.getAlpha() >= 0.25f) {
                            c35Var.g(false);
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
        v82Var.addView(textView, tzg.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, tzg.e(-1, -1, e38.D1));
        oo9 oo9Var = new oo9(context, ua3Var);
        this.n = oo9Var;
        float f2 = 10.0f;
        oo9Var.setLayoutManager(new rh5(3));
        u25 u25Var = new u25(this);
        this.r = u25Var;
        oo9Var.setAdapter(u25Var);
        byte b3 = 1;
        oo9Var.setOnScrollListener(new t25(this, b3));
        oo9Var.setClipToPadding(true);
        oo9Var.i(new rm3((byte) 4));
        frameLayout.addView(oo9Var, tzg.e(-1, -1, e38.D1));
        aq2 aq2Var = new aq2(context, ua3Var, b3);
        aq2Var.setViewType(2);
        aq2Var.setAlpha(0.0f);
        aq2Var.setVisibility(8);
        frameLayout.addView(aq2Var, tzg.e(-1, -1, e38.D1));
        hmb hmbVar = new hmb(context, aq2Var, 11, ua3Var);
        this.s = hmbVar;
        hmbVar.d.setTextSize(1, 16.0f);
        qsd.X(hmbVar.d, ord.s6, ua3Var);
        hmbVar.d.setTypeface(null);
        hmbVar.d.setText(qo6.M0(2131745322, null));
        this.w = new ka6(this, false, new eq3(this, (byte) 10));
        frameLayout.addView(hmbVar, tzg.e(-1, -1, e38.D1));
        oo9Var.setEmptyView(hmbVar);
        t7 a = y.a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new yo0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(qo6.M0(2131745323, null));
        final byte b4 = 1;
        oo9Var.setOnItemClickListener(new co9(this) { // from class: r25
            public final /* synthetic */ c35 b;

            {
                this.b = this;
            }

            @Override // co9
            public final void e(int i2, View view) {
                jhe jheVar;
                byte b22 = b4;
                c35 c35Var = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList2 = c35Var.n0;
                        ArrayList arrayList3 = c35Var.f0;
                        if (i2 >= 2 && c35Var.d0 != null && (view instanceof y25)) {
                            y25 y25Var = (y25) view;
                            int i3 = i2 - 2;
                            if (!c35Var.g0) {
                                if (c35Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        urb urbVar = (urb) arrayList3.get(i3);
                                        c35Var.d0.a(urbVar, urbVar.K ? c35.e(y25Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                c35Var.f(c35.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < c35Var.j0.size()) {
                                t17 t17Var = (t17) c35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !c35Var.U) {
                                    jhe jheVar2 = c35Var.d0;
                                    if (t17Var.b && !t17Var.d()) {
                                        r1 = c35.e(y25Var);
                                    }
                                    jheVar2.a(t17Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(t17Var)) {
                                        arrayList2.remove(t17Var);
                                    } else if (arrayList2.size() + 1 > c35Var.V) {
                                        int i4 = -c35Var.R;
                                        c35Var.R = i4;
                                        an.F3(i4, y25Var, null);
                                        oz0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(t17Var);
                                    }
                                    an.a4(c35Var.d);
                                    c35Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        u25 u25Var2 = c35Var.r;
                        t7 t7Var = c35Var.K;
                        if (t7Var != null) {
                            an.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < u25Var2.c.size() && (jheVar = c35Var.d0) != null) {
                            jheVar.a(u25Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = kq7.w1(i).S1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                urb urbVar = (urb) obj;
                if (!urbVar.g && !urbVar.w) {
                    this.f0.add(urbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            qsd.h(ord.b5, ua3Var, linearLayout);
            linearLayout.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(an.n > 0 ? 0.0f : f2) + an.n);
            addView(linearLayout, tzg.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(an.M(32.0f));
            linearLayout.setVisibility(8);
            z71 z71Var = new z71(ua3Var, context, true);
            z71Var.setRoundRadius(24);
            this.N = z71Var;
            z71Var.i(qo6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(z71Var, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b5 = 3;
                z71Var.setOnClickListener(new View.OnClickListener(this) { // from class: p25
                    public final /* synthetic */ c35 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b5;
                        c35 c35Var = this.b;
                        switch (b32) {
                            case 0:
                                if (c35Var.M.getAlpha() >= 0.25f) {
                                    c35Var.g(true);
                                    break;
                                }
                                break;
                            case 1:
                                c35Var.g(false);
                                break;
                            case 2:
                                c35Var.J.U(null, null);
                                break;
                            default:
                                if (c35Var.M.getAlpha() >= 0.25f) {
                                    c35Var.g(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            z71 z71Var2 = new z71(ua3Var, context, z3);
            z71Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            final byte b6 = 0;
            hr2 hr2Var = new hr2(R.drawable.mini_collage, 0);
            float f3 = -an.M(1.33f);
            float M = an.M(0.66f);
            hr2Var.r = f3;
            hr2Var.s = M;
            spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131744232, null));
            z71Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(z71Var2, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            z71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: p25
                public final /* synthetic */ c35 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b6;
                    c35 c35Var = this.b;
                    switch (b32) {
                        case 0:
                            if (c35Var.M.getAlpha() >= 0.25f) {
                                c35Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            c35Var.g(false);
                            break;
                        case 2:
                            c35Var.J.U(null, null);
                            break;
                        default:
                            if (c35Var.M.getAlpha() >= 0.25f) {
                                c35Var.g(false);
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
            int i3 = ord.xi;
            ShapeDrawable I = ord.I(M2, ord.u0(i3, ua3Var));
            msd M3 = qsd.M(i3);
            imageView.setBackground(I);
            qsd.j(imageView, I, M3, null, ua3Var);
            m6h.b(imageView, 0.1f, 1.5f);
            addView(imageView, tzg.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b7 = 1;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: p25
                public final /* synthetic */ c35 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b7;
                    c35 c35Var = this.b;
                    switch (b32) {
                        case 0:
                            if (c35Var.M.getAlpha() >= 0.25f) {
                                c35Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            c35Var.g(false);
                            break;
                        case 2:
                            c35Var.J.U(null, null);
                            break;
                        default:
                            if (c35Var.M.getAlpha() >= 0.25f) {
                                c35Var.g(false);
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
        this.k0.q(s35.n != null ? s35.n.d : null, new ar4((byte) 23));
        if (j17Var2 != null && j17Var2 != p0) {
            j17Var2 = this.k0.f(j17Var2);
        }
        i();
        if (j17Var2 == null || (j17Var2 == p0 && this.f0.size() <= 0)) {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                j17Var2 = (j17) this.k0.f;
                this.i0 = j17Var2;
            } else {
                j17Var2 = (j17) this.m0.get(0);
                this.i0 = j17Var2;
            }
        } else {
            this.i0 = j17Var2;
        }
        this.j0 = b(j17Var2);
        j();
        j17 j17Var3 = this.i0;
        if (j17Var3 == ((j17) this.k0.f)) {
            this.H.setText(qo6.M0(2131752162, null));
            return;
        }
        j17 j17Var4 = p0;
        TextView textView2 = this.H;
        if (j17Var3 == j17Var4) {
            textView2.setText(qo6.M0(2131744129, null));
        } else {
            textView2.setText(j17Var3.c);
        }
    }

    public static void d(c35 c35Var, o35 o35Var) {
        dr drVar = c35Var.k0;
        ArrayList arrayList = c35Var.n0;
        if (drVar.q(o35Var, new ar4((byte) 21))) {
            c35Var.i();
            j17 j17Var = c35Var.i0;
            if (j17Var == null) {
                ArrayList arrayList2 = c35Var.m0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    j17Var = (j17) drVar.f;
                    c35Var.i0 = j17Var;
                } else {
                    j17Var = (j17) c35Var.m0.get(0);
                    c35Var.i0 = j17Var;
                }
            } else if (j17Var != p0) {
                j17Var = drVar.f(j17Var);
                if (j17Var == null) {
                    j17Var = (j17) drVar.f;
                }
                c35Var.i0 = j17Var;
            }
            c35Var.j0 = c35Var.b(j17Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof t17) && ((h35) drVar.a).b((t17) obj) == null) {
                    arrayList.remove(size);
                }
            }
            c35Var.j();
            w25 w25Var = c35Var.f;
            if (w25Var != null) {
                w25Var.f();
            }
        }
    }

    public static Bitmap e(y25 y25Var) {
        Bitmap bitmap;
        if (y25Var == null || (bitmap = y25Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.E(6.0f, bitmap);
    }

    public final List b(j17 j17Var) {
        if (j17Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = j17Var.e;
        l25 l25Var = j17Var.f;
        boolean z = this.P;
        int i = 0;
        if (l25Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                t17 t17Var = (t17) abstractList.get(i);
                if (!z || !t17Var.b) {
                    arrayList.add(t17Var);
                }
                i++;
            }
            return arrayList;
        }
        if (!z) {
            return abstractList;
        }
        o25[] o25VarArr = l25Var.e;
        o25[] o25VarArr2 = new o25[o25VarArr.length];
        int length = o25VarArr.length;
        int i2 = 0;
        while (i < length) {
            o25 o25Var = o25VarArr[i];
            if (!o25Var.c) {
                o25VarArr2[i2] = o25Var;
                i2++;
            }
            i++;
        }
        h35 h35Var = (h35) this.k0.a;
        if (i2 != o25VarArr.length) {
            o25VarArr = (o25[]) Arrays.copyOf(o25VarArr2, i2);
        }
        return new e35(o25VarArr, h35Var);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = kq7.w1(this.a).S1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    urb urbVar = (urb) obj;
                    if (!urbVar.g && !urbVar.w) {
                        arrayList.add(urbVar);
                    }
                }
            }
            i();
            j();
            w25 w25Var = this.f;
            if (w25Var != null) {
                w25Var.f();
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

    public final void f(j17 j17Var, boolean z) {
        this.i0 = j17Var;
        this.j0 = b(j17Var);
        this.n0.clear();
        j();
        j17 j17Var2 = this.i0;
        j17 j17Var3 = (j17) this.k0.f;
        TextView textView = this.H;
        if (j17Var2 == j17Var3) {
            textView.setText(qo6.M0(2131752162, null));
        } else if (j17Var2 == p0) {
            textView.setText(qo6.M0(2131744129, null));
        } else {
            textView.setText(j17Var2.c);
        }
        this.f.f();
        p52 p52Var = this.e;
        if (!z) {
            p52Var.g1(1, an.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        zh6 zh6Var = new zh6(getContext(), 2);
        zh6Var.a = 1;
        zh6Var.p = an.M(16.0f) + (-a.getCurrentActionBarHeight());
        p52Var.v0(zh6Var);
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        y25 y25Var;
        if (this.e0 == null) {
            return;
        }
        ArrayList arrayList = this.n0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.d0.a((t17) arrayList.get(0), null);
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
            t17 t17Var = (t17) obj;
            if (!t17Var.b || t17Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= cwVar.getChildCount()) {
                        y25Var = null;
                        break;
                    }
                    View childAt = cwVar.getChildAt(i2);
                    if (childAt instanceof y25) {
                        y25Var = (y25) childAt;
                        if (y25Var.W == t17Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = e(y25Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public int getPadding() {
        return (int) (an.q.y * 0.35f);
    }

    public j17 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        return qo6.M0(this.P ? 2131754421 : 2131752044, null);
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
        v82 v82Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v82Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new q25(arrayList, 0 == true ? 1 : 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        j17 j17Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, j17Var);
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
            j17 j17Var2 = (j17) this.m0.get(i);
            ua3 ua3Var = this.b;
            if (j17Var2 == j17Var) {
                xdVar = new xd(getContext(), j17Var2.d, qo6.N0("StoryDraftsAlbum"), arrayList3.size(), ua3Var);
            } else {
                List b = b(j17Var2);
                if (!b.isEmpty()) {
                    xdVar = new xd(getContext(), j17Var2.d, j17Var2.c, b.size(), ua3Var);
                }
            }
            v82Var.getPopupLayout().addView(xdVar);
            xdVar.setOnClickListener(new qk3(this, j17Var2, (byte) 19));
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
            g19.u(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -an.n : an.M(8.0f)), d93.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            z71 z71Var = this.N;
            if (z71Var != null) {
                z71Var.i(qo6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(an.n > 0 ? 0.0f : 10.0f) + an.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? an.M(32.0f) : 0.0f).setInterpolator(d93.h).setDuration(320L).setListener(new pp4((byte) 2, this, z)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        s35 a = s35.a();
        ArrayList arrayList = a.c;
        p35 p35Var = this.l0;
        if (!arrayList.contains(p35Var)) {
            arrayList.add(p35Var);
        }
        o35 o35Var = a.d;
        if (o35Var != null) {
            d(this, o35Var);
        }
        e38.f(this.a).b(this, e38.H5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s35.a().c(this.l0);
        e38.f(this.a).n(this, e38.H5);
        y25.i0.clear();
        y25.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = y25.g0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((kv3) arrayList.get(i)).cleanupQueue();
                ((kv3) arrayList.get(i)).recycle();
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
            M = an.M((an.n > 0 ? 0 : 10) + e38.y1);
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

    public void setOnSelectListener(jhe jheVar) {
        this.d0 = jheVar;
    }

    public void setOnSelectMultipleListener(lhe lheVar) {
        this.e0 = lheVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
