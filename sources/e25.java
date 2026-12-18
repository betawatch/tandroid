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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class e25 extends FrameLayout implements r18 {
    public static final f07 p0 = new f07();
    public final TextView H;
    public final Drawable I;
    public final f82 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final f71 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final hn W;
    public final int a;
    public boolean a0;
    public final y93 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final ev d;
    public rvc d0;
    public final z42 e;
    public tvc e0;
    public final y15 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public f07 i0;
    public List j0;
    public final fq k0;
    public final q25 l0;
    public ArrayList m0;
    public final bn9 n;
    public final ArrayList n0;
    public b6 o0;
    public final w15 r;
    public final rkb s;
    public final k96 w;
    public boolean x;
    public final a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e25(int i, Context context, y93 y93Var, f07 f07Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        f07 f07Var2 = f07Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new hn(this, 0L, 350L, i83.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new fq((byte) 4);
        this.l0 = new q25(new WeakReference(this), new cq4((byte) 22));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = y93Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(cm.M(2.33f), 0.0f, cm.M(-0.4f), TLObject.FLAG_27);
        ev evVar = new ev(this, context, y93Var, (byte) 22);
        this.d = evVar;
        evVar.setItemSelectorColorProvider(new cq4((byte) 24));
        y15 y15Var = new y15(this);
        this.f = y15Var;
        evVar.setAdapter(y15Var);
        z42 z42Var = new z42(this);
        this.e = z42Var;
        evVar.setLayoutManager(z42Var);
        evVar.setFastScrollEnabled(1);
        evVar.setFastScrollVisible(true);
        evVar.getFastScroll().setAlpha(0.0f);
        z42Var.O = new ws0(this, (byte) 7);
        evVar.i(new bt1((byte) 6));
        final byte b = 0;
        evVar.setClipToPadding(false);
        addView(evVar, zdf.e(-1, -1, v18.D1));
        evVar.setOnItemClickListener(new pm9(this) { // from class: t15
            public final /* synthetic */ e25 b;

            {
                this.b = this;
            }

            @Override // pm9
            public final void d(int i2, View view) {
                rvc rvcVar;
                byte b2 = b;
                e25 e25Var = this.b;
                switch (b2) {
                    case 0:
                        ArrayList arrayList2 = e25Var.n0;
                        ArrayList arrayList3 = e25Var.f0;
                        if (i2 >= 2 && e25Var.d0 != null && (view instanceof a25)) {
                            a25 a25Var = (a25) view;
                            int i3 = i2 - 2;
                            if (!e25Var.g0) {
                                if (e25Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        aqb aqbVar = (aqb) arrayList3.get(i3);
                                        e25Var.d0.a(aqbVar, aqbVar.K ? e25.e(a25Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                e25Var.f(e25.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < e25Var.j0.size()) {
                                p07 p07Var = (p07) e25Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !e25Var.U) {
                                    rvc rvcVar2 = e25Var.d0;
                                    if (p07Var.b && !p07Var.d()) {
                                        r1 = e25.e(a25Var);
                                    }
                                    rvcVar2.a(p07Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(p07Var)) {
                                        arrayList2.remove(p07Var);
                                    } else if (arrayList2.size() + 1 > e25Var.V) {
                                        int i4 = -e25Var.R;
                                        e25Var.R = i4;
                                        cm.D3(i4, a25Var, null);
                                        uy0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(p07Var);
                                    }
                                    cm.Y3(e25Var.d);
                                    e25Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        w15 w15Var = e25Var.r;
                        t7 t7Var = e25Var.K;
                        if (t7Var != null) {
                            cm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < w15Var.c.size() && (rvcVar = e25Var.d0) != null) {
                            rvcVar.a(w15Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        evVar.setOnItemLongClickListener(new b04(this, (byte) 25));
        evVar.setOnScrollListener(new v15(this, b));
        a aVar = new a(context, y93Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.I(436207615, false);
        aVar.J(-1, false);
        aVar.J(-1, true);
        addView(aVar, zdf.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new xj2(this, (byte) 19));
        s6 w = aVar.w();
        f82 f82Var = new f82(this, context, w, y93Var, (byte) 1);
        this.J = f82Var;
        f82Var.setSubMenuOpenSide(1);
        aVar.addView(f82Var, 0, zdf.d(-2, -1.0f, 51, cm.R1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        final byte b2 = 2;
        f82Var.setOnClickListener(new View.OnClickListener(this) { // from class: r15
            public final /* synthetic */ e25 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                e25 e25Var = this.b;
                switch (b3) {
                    case 0:
                        if (e25Var.M.getAlpha() >= 0.25f) {
                            e25Var.g(true);
                            break;
                        }
                        break;
                    case 1:
                        e25Var.g(false);
                        break;
                    case 2:
                        e25Var.J.U(null, null);
                        break;
                    default:
                        if (e25Var.M.getAlpha() >= 0.25f) {
                            e25Var.g(false);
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
        textView.setTypeface(cm.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(cm.M(4.0f));
        textView.setPadding(0, cm.m, cm.M(10.0f), 0);
        f82Var.addView(textView, zdf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, zdf.e(-1, -1, v18.D1));
        bn9 bn9Var = new bn9(context, y93Var);
        this.n = bn9Var;
        float f2 = 10.0f;
        bn9Var.setLayoutManager(new tg5(3));
        w15 w15Var = new w15(this);
        this.r = w15Var;
        bn9Var.setAdapter(w15Var);
        byte b3 = 1;
        bn9Var.setOnScrollListener(new v15(this, b3));
        bn9Var.setClipToPadding(true);
        bn9Var.i(new bt1((byte) 5));
        frameLayout.addView(bn9Var, zdf.e(-1, -1, v18.D1));
        gp2 gp2Var = new gp2(context, y93Var, b3);
        gp2Var.setViewType(2);
        gp2Var.setAlpha(0.0f);
        gp2Var.setVisibility(8);
        frameLayout.addView(gp2Var, zdf.e(-1, -1, v18.D1));
        rkb rkbVar = new rkb(context, gp2Var, 11, y93Var);
        this.s = rkbVar;
        rkbVar.d.setTextSize(1, 16.0f);
        m7c.X(rkbVar.d, j6c.s6, y93Var);
        rkbVar.d.setTypeface(null);
        rkbVar.d.setText(on6.M0(2131745364, null));
        this.w = new k96(this, false, new gp3(this, (byte) 10));
        frameLayout.addView(rkbVar, zdf.e(-1, -1, v18.D1));
        bn9Var.setEmptyView(rkbVar);
        t7 a = w.a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new co0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(on6.M0(2131745365, null));
        final byte b4 = 1;
        bn9Var.setOnItemClickListener(new pm9(this) { // from class: t15
            public final /* synthetic */ e25 b;

            {
                this.b = this;
            }

            @Override // pm9
            public final void d(int i2, View view) {
                rvc rvcVar;
                byte b22 = b4;
                e25 e25Var = this.b;
                switch (b22) {
                    case 0:
                        ArrayList arrayList2 = e25Var.n0;
                        ArrayList arrayList3 = e25Var.f0;
                        if (i2 >= 2 && e25Var.d0 != null && (view instanceof a25)) {
                            a25 a25Var = (a25) view;
                            int i3 = i2 - 2;
                            if (!e25Var.g0) {
                                if (e25Var.h0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        aqb aqbVar = (aqb) arrayList3.get(i3);
                                        e25Var.d0.a(aqbVar, aqbVar.K ? e25.e(a25Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                e25Var.f(e25.p0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < e25Var.j0.size()) {
                                p07 p07Var = (p07) e25Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !e25Var.U) {
                                    rvc rvcVar2 = e25Var.d0;
                                    if (p07Var.b && !p07Var.d()) {
                                        r1 = e25.e(a25Var);
                                    }
                                    rvcVar2.a(p07Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(p07Var)) {
                                        arrayList2.remove(p07Var);
                                    } else if (arrayList2.size() + 1 > e25Var.V) {
                                        int i4 = -e25Var.R;
                                        e25Var.R = i4;
                                        cm.D3(i4, a25Var, null);
                                        uy0.H.a();
                                        break;
                                    } else {
                                        arrayList2.add(p07Var);
                                    }
                                    cm.Y3(e25Var.d);
                                    e25Var.k();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        w15 w15Var2 = e25Var.r;
                        t7 t7Var = e25Var.K;
                        if (t7Var != null) {
                            cm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < w15Var2.c.size() && (rvcVar = e25Var.d0) != null) {
                            rvcVar.a(w15Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = ep7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                aqb aqbVar = (aqb) obj;
                if (!aqbVar.g && !aqbVar.w) {
                    this.f0.add(aqbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            m7c.h(j6c.b5, y93Var, linearLayout);
            linearLayout.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(cm.n > 0 ? 0.0f : f2) + cm.n);
            addView(linearLayout, zdf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(cm.M(32.0f));
            linearLayout.setVisibility(8);
            f71 f71Var = new f71(y93Var, context, true);
            f71Var.setRoundRadius(24);
            this.N = f71Var;
            f71Var.i(on6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(f71Var, zdf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                final byte b5 = 3;
                f71Var.setOnClickListener(new View.OnClickListener(this) { // from class: r15
                    public final /* synthetic */ e25 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b5;
                        e25 e25Var = this.b;
                        switch (b32) {
                            case 0:
                                if (e25Var.M.getAlpha() >= 0.25f) {
                                    e25Var.g(true);
                                    break;
                                }
                                break;
                            case 1:
                                e25Var.g(false);
                                break;
                            case 2:
                                e25Var.J.U(null, null);
                                break;
                            default:
                                if (e25Var.M.getAlpha() >= 0.25f) {
                                    e25Var.g(false);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
            f71 f71Var2 = new f71(y93Var, context, z3);
            f71Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            final byte b6 = 0;
            mq2 mq2Var = new mq2(R.drawable.mini_collage, 0);
            float f3 = -cm.M(1.33f);
            float M = cm.M(0.66f);
            mq2Var.r = f3;
            mq2Var.s = M;
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131744303, null));
            f71Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(f71Var2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            f71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: r15
                public final /* synthetic */ e25 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b6;
                    e25 e25Var = this.b;
                    switch (b32) {
                        case 0:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            e25Var.g(false);
                            break;
                        case 2:
                            e25Var.J.U(null, null);
                            break;
                        default:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(false);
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
            int M2 = cm.M(56.0f);
            int i3 = j6c.xi;
            ShapeDrawable H = j6c.H(M2, j6c.u0(i3, y93Var));
            i7c M3 = m7c.M(i3);
            imageView.setBackground(H);
            m7c.j(imageView, H, M3, null, y93Var);
            nkf.b(imageView, 0.1f, 1.5f);
            addView(imageView, zdf.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b7 = 1;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: r15
                public final /* synthetic */ e25 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b7;
                    e25 e25Var = this.b;
                    switch (b32) {
                        case 0:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(true);
                                break;
                            }
                            break;
                        case 1:
                            e25Var.g(false);
                            break;
                        case 2:
                            e25Var.J.U(null, null);
                            break;
                        default:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(false);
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
        this.k0.q(t25.n != null ? t25.n.d : null, new cq4((byte) 23));
        if (f07Var2 != null && f07Var2 != p0) {
            f07Var2 = this.k0.f(f07Var2);
        }
        i();
        if (f07Var2 == null || (f07Var2 == p0 && this.f0.size() <= 0)) {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                f07Var2 = (f07) this.k0.f;
                this.i0 = f07Var2;
            } else {
                f07Var2 = (f07) this.m0.get(0);
                this.i0 = f07Var2;
            }
        } else {
            this.i0 = f07Var2;
        }
        this.j0 = b(f07Var2);
        j();
        f07 f07Var3 = this.i0;
        if (f07Var3 == ((f07) this.k0.f)) {
            this.H.setText(on6.M0(2131752197, null));
            return;
        }
        f07 f07Var4 = p0;
        TextView textView2 = this.H;
        if (f07Var3 == f07Var4) {
            textView2.setText(on6.M0(2131744200, null));
        } else {
            textView2.setText(f07Var3.c);
        }
    }

    public static void d(e25 e25Var, p25 p25Var) {
        fq fqVar = e25Var.k0;
        ArrayList arrayList = e25Var.n0;
        if (fqVar.q(p25Var, new cq4((byte) 21))) {
            e25Var.i();
            f07 f07Var = e25Var.i0;
            if (f07Var == null) {
                ArrayList arrayList2 = e25Var.m0;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    f07Var = (f07) fqVar.f;
                    e25Var.i0 = f07Var;
                } else {
                    f07Var = (f07) e25Var.m0.get(0);
                    e25Var.i0 = f07Var;
                }
            } else if (f07Var != p0) {
                f07Var = fqVar.f(f07Var);
                if (f07Var == null) {
                    f07Var = (f07) fqVar.f;
                }
                e25Var.i0 = f07Var;
            }
            e25Var.j0 = e25Var.b(f07Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof p07) && ((br4) fqVar.a).C((p07) obj) == null) {
                    arrayList.remove(size);
                }
            }
            e25Var.j();
            y15 y15Var = e25Var.f;
            if (y15Var != null) {
                y15Var.f();
            }
        }
    }

    public static Bitmap e(a25 a25Var) {
        Bitmap bitmap;
        if (a25Var == null || (bitmap = a25Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.E(6.0f, bitmap);
    }

    public final List b(f07 f07Var) {
        if (f07Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = f07Var.e;
        n15 n15Var = f07Var.f;
        boolean z = this.P;
        int i = 0;
        if (n15Var == null) {
            ArrayList arrayList = new ArrayList();
            while (i < abstractList.size()) {
                p07 p07Var = (p07) abstractList.get(i);
                if (!z || !p07Var.b) {
                    arrayList.add(p07Var);
                }
                i++;
            }
            return arrayList;
        }
        if (!z) {
            return abstractList;
        }
        q15[] q15VarArr = n15Var.e;
        q15[] q15VarArr2 = new q15[q15VarArr.length];
        int length = q15VarArr.length;
        int i2 = 0;
        while (i < length) {
            q15 q15Var = q15VarArr[i];
            if (!q15Var.c) {
                q15VarArr2[i2] = q15Var;
                i2++;
            }
            i++;
        }
        br4 br4Var = (br4) this.k0.a;
        if (i2 != q15VarArr.length) {
            q15VarArr = (q15[]) Arrays.copyOf(q15VarArr2, i2);
        }
        return new g25(q15VarArr, br4Var);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = ep7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    aqb aqbVar = (aqb) obj;
                    if (!aqbVar.g && !aqbVar.w) {
                        arrayList.add(aqbVar);
                    }
                }
            }
            i();
            j();
            y15 y15Var = this.f;
            if (y15Var != null) {
                y15Var.f();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float h = h();
        boolean z = h <= ((float) y40.d(32.0f, a.getCurrentActionBarHeight() + cm.m, 0));
        float d = this.W.d(z);
        float U1 = cm.U1(h, 0.0f, d);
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
        b6 b6Var = this.o0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - d);
        }
        RectF rectF = cm.P;
        rectF.set(0.0f, U1, getWidth(), cm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, cm.M(14.0f), cm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, U1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(f07 f07Var, boolean z) {
        this.i0 = f07Var;
        this.j0 = b(f07Var);
        this.n0.clear();
        j();
        f07 f07Var2 = this.i0;
        f07 f07Var3 = (f07) this.k0.f;
        TextView textView = this.H;
        if (f07Var2 == f07Var3) {
            textView.setText(on6.M0(2131752197, null));
        } else if (f07Var2 == p0) {
            textView.setText(on6.M0(2131744200, null));
        } else {
            textView.setText(f07Var2.c);
        }
        this.f.f();
        z42 z42Var = this.e;
        if (!z) {
            z42Var.g1(1, cm.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        wg6 wg6Var = new wg6(getContext(), 2);
        wg6Var.a = 1;
        wg6Var.p = cm.M(16.0f) + (-a.getCurrentActionBarHeight());
        z42Var.v0(wg6Var);
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        a25 a25Var;
        if (this.e0 == null) {
            return;
        }
        ArrayList arrayList = this.n0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.d0.a((p07) arrayList.get(0), null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            ev evVar = this.d;
            if (i >= size) {
                this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                arrayList.clear();
                cm.Y3(evVar);
                k();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            p07 p07Var = (p07) obj;
            if (!p07Var.b || p07Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= evVar.getChildCount()) {
                        a25Var = null;
                        break;
                    }
                    View childAt = evVar.getChildAt(i2);
                    if (childAt instanceof a25) {
                        a25Var = (a25) childAt;
                        if (a25Var.W == p07Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = e(a25Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public int getPadding() {
        return (int) (cm.q.y * 0.35f);
    }

    public f07 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        return on6.M0(this.P ? 2131754421 : 2131752080, null);
    }

    public final int h() {
        int padding;
        ev evVar = this.d;
        if (evVar == null || evVar.getChildCount() <= 0) {
            padding = getPadding();
        } else {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            for (int i2 = 0; i2 < evVar.getChildCount(); i2++) {
                View childAt = evVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        }
        return evVar == null ? padding : cm.X1(evVar.getAlpha(), 0, padding);
    }

    public final void i() {
        wc wcVar;
        f82 f82Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = f82Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new s15(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        f07 f07Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, f07Var);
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
            f07 f07Var2 = (f07) this.m0.get(i);
            y93 y93Var = this.b;
            if (f07Var2 == f07Var) {
                wcVar = new wc(getContext(), f07Var2.d, on6.N0("StoryDraftsAlbum"), arrayList3.size(), y93Var);
            } else {
                List b = b(f07Var2);
                if (!b.isEmpty()) {
                    wcVar = new wc(getContext(), f07Var2.d, f07Var2.c, b.size(), y93Var);
                }
            }
            f82Var.getPopupLayout().addView(wcVar);
            wcVar.setOnClickListener(new tj3(this, f07Var2, (byte) 19));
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
            wz8.u(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -cm.n : cm.M(8.0f)), i83.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            f71 f71Var = this.N;
            if (f71Var != null) {
                f71Var.i(on6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(cm.n > 0 ? 0.0f : 10.0f) + cm.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? cm.M(32.0f) : 0.0f).setInterpolator(i83.h).setDuration(320L).setListener(new ro4((byte) 2, this, z)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        t25 a = t25.a();
        ArrayList arrayList = a.c;
        q25 q25Var = this.l0;
        if (!arrayList.contains(q25Var)) {
            arrayList.add(q25Var);
        }
        p25 p25Var = a.d;
        if (p25Var != null) {
            d(this, p25Var);
        }
        v18.f(this.a).b(this, v18.D5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t25.a().c(this.l0);
        v18.f(this.a).n(this, v18.D5);
        a25.i0.clear();
        a25.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = a25.g0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((ju3) arrayList.get(i)).cleanupQueue();
                ((ju3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + cm.m;
        ev evVar = this.d;
        evVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = cm.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + cm.m;
        int M3 = cm.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            M = cm.M((cm.n > 0 ? 0 : 10) + v18.y1);
        }
        evVar.setPadding(M2, currentActionBarHeight2, M3, M + cm.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-cm.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(cm.n > 0 ? 0.0f : 10.0f) + cm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + cm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = cm.n;
        int i3 = cm.m;
        int M4 = cm.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i3, M4, 0);
        if (!cm.R1()) {
            Point point = cm.q;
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
            cm.Y3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(rvc rvcVar) {
        this.d0 = rvcVar;
    }

    public void setOnSelectMultipleListener(tvc tvcVar) {
        this.e0 = tvcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
