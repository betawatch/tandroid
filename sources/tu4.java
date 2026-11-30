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
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class tu4 extends FrameLayout implements ap7 {
    public static final hp6 k0 = new hp6(-1, null, null);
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
    public final lm T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public zec a0;
    public final g63 b;
    public bfc b0;
    public final Paint c;
    public final ArrayList c0;
    public final fu d;
    public boolean d0;
    public final ar0 e;
    public boolean e0;
    public final nu4 f;
    public hp6 f0;
    public ArrayList g0;
    public final FrameLayout h;
    public ArrayList h0;
    public final ArrayList i0;
    public b6 j0;
    public final l99 n;
    public final lu4 r;
    public final o5b s;
    public final sy5 w;
    public boolean x;
    public final a y;

    public tu4(int i, Context context, g63 g63Var, hp6 hp6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        hp6 hp6Var2;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new lm(this, 0L, 350L, t43.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.i0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = g63Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(gl.M(2.33f), 0.0f, gl.M(-0.4f), TLObject.FLAG_27);
        fu fuVar = new fu(this, context, g63Var, (byte) 22);
        this.d = fuVar;
        fuVar.setItemSelectorColorProvider(new uj4((byte) 16));
        nu4 nu4Var = new nu4(this);
        this.f = nu4Var;
        fuVar.setAdapter(nu4Var);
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
        addView(fuVar, que.e(-1, -1, ep7.D1));
        fuVar.setOnItemClickListener(new z89(this) { // from class: hu4
            public final /* synthetic */ tu4 b;

            {
                this.b = this;
            }

            @Override // z89
            public final void e(int i2, View view) {
                zec zecVar;
                byte b3 = b2;
                tu4 tu4Var = this.b;
                switch (b3) {
                    case 0:
                        ArrayList arrayList2 = tu4Var.i0;
                        ArrayList arrayList3 = tu4Var.c0;
                        if (i2 >= 2 && tu4Var.a0 != null && (view instanceof pu4)) {
                            pu4 pu4Var = (pu4) view;
                            int i3 = i2 - 2;
                            if (!tu4Var.d0) {
                                if (tu4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        rab rabVar = (rab) arrayList3.get(i3);
                                        tu4Var.a0.a(rabVar, rabVar.K ? tu4.d(pu4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                tu4Var.e(tu4.k0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < tu4Var.g0.size()) {
                                rp6 rp6Var = (rp6) tu4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !tu4Var.R) {
                                    zec zecVar2 = tu4Var.a0;
                                    if (rp6Var.b && !rp6Var.d()) {
                                        r1 = tu4.d(pu4Var);
                                    }
                                    zecVar2.a(rp6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(rp6Var)) {
                                        arrayList2.remove(rp6Var);
                                    } else if (arrayList2.size() + 1 > tu4Var.S) {
                                        int i4 = -tu4Var.O;
                                        tu4Var.O = i4;
                                        gl.B3(i4, pu4Var, null);
                                        yw0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(rp6Var);
                                    }
                                    gl.W3(tu4Var.d);
                                    tu4Var.j();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        lu4 lu4Var = tu4Var.r;
                        r7 r7Var = tu4Var.H;
                        if (r7Var != null) {
                            gl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < lu4Var.c.size() && (zecVar = tu4Var.a0) != null) {
                            zecVar.a(lu4Var.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        fuVar.setOnItemLongClickListener(new ou3(this, (byte) 25));
        fuVar.setOnScrollListener(new ku4(this, b2));
        a aVar = new a(context, g63Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.G(436207615, false);
        aVar.H(-1, false);
        aVar.H(-1, true);
        addView(aVar, que.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new tg2(this, (byte) 19));
        r6 u = aVar.u();
        s52 s52Var = new s52(this, context, u, g63Var, (byte) 2);
        this.G = s52Var;
        s52Var.setSubMenuOpenSide(1);
        aVar.addView(s52Var, 0, que.d(-2, -1.0f, 51, gl.P1() ? 64.0f : 56.0f, 0.0f, 40.0f, 0.0f));
        s52Var.setOnClickListener(new View.OnClickListener(this) { // from class: iu4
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
                        tu4Var.G.U(null, null);
                        break;
                    case 1:
                        if (tu4Var.J.getAlpha() >= 0.25f) {
                            tu4Var.f(false);
                            break;
                        }
                        break;
                    case 2:
                        if (tu4Var.J.getAlpha() >= 0.25f) {
                            tu4Var.f(true);
                            break;
                        }
                        break;
                    default:
                        tu4Var.f(false);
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
        textView.setTypeface(gl.o());
        Drawable mutate = context.getResources().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(gl.M(4.0f));
        textView.setPadding(0, gl.m, gl.M(10.0f), 0);
        s52Var.addView(textView, que.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, que.e(-1, -1, ep7.D1));
        l99 l99Var = new l99(context, g63Var);
        this.n = l99Var;
        l99Var.setLayoutManager(new r65(3));
        lu4 lu4Var = new lu4(this);
        this.r = lu4Var;
        l99Var.setAdapter(lu4Var);
        byte b3 = 1;
        l99Var.setOnScrollListener(new ku4(this, b3));
        l99Var.setClipToPadding(true);
        float f2 = 10.0f;
        l99Var.i(new dr1((byte) 5));
        frameLayout.addView(l99Var, que.e(-1, -1, ep7.D1));
        am2 am2Var = new am2(context, g63Var, b3);
        am2Var.setViewType(2);
        am2Var.setAlpha(0.0f);
        am2Var.setVisibility(8);
        frameLayout.addView(am2Var, que.e(-1, -1, ep7.D1));
        o5b o5bVar = new o5b(context, am2Var, 11, g63Var);
        this.s = o5bVar;
        fsa fsaVar = o5bVar.d;
        fsaVar.setTextSize(1, 16.0f);
        nrb.X(fsaVar, pqb.y6, g63Var);
        fsaVar.setTypeface(null);
        fsaVar.setText(sc6.M0(2131745480, null));
        this.w = new sy5(this, false, new ik3(this, (byte) 10));
        frameLayout.addView(o5bVar, que.e(-1, -1, ep7.D1));
        l99Var.setEmptyView(o5bVar);
        r7 a = u.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new cm0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(sc6.M0(2131745481, null));
        final byte b4 = 1;
        l99Var.setOnItemClickListener(new z89(this) { // from class: hu4
            public final /* synthetic */ tu4 b;

            {
                this.b = this;
            }

            @Override // z89
            public final void e(int i2, View view) {
                zec zecVar;
                byte b32 = b4;
                tu4 tu4Var = this.b;
                switch (b32) {
                    case 0:
                        ArrayList arrayList2 = tu4Var.i0;
                        ArrayList arrayList3 = tu4Var.c0;
                        if (i2 >= 2 && tu4Var.a0 != null && (view instanceof pu4)) {
                            pu4 pu4Var = (pu4) view;
                            int i3 = i2 - 2;
                            if (!tu4Var.d0) {
                                if (tu4Var.e0) {
                                    if (i3 >= 0 && i3 < arrayList3.size()) {
                                        rab rabVar = (rab) arrayList3.get(i3);
                                        tu4Var.a0.a(rabVar, rabVar.K ? tu4.d(pu4Var) : null);
                                        break;
                                    } else {
                                        i3 -= arrayList3.size();
                                    }
                                }
                            } else if (i3 == 0) {
                                tu4Var.e(tu4.k0, true);
                                break;
                            } else {
                                i3 = i2 - 3;
                            }
                            if (i3 >= 0 && i3 < tu4Var.g0.size()) {
                                rp6 rp6Var = (rp6) tu4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !tu4Var.R) {
                                    zec zecVar2 = tu4Var.a0;
                                    if (rp6Var.b && !rp6Var.d()) {
                                        r1 = tu4.d(pu4Var);
                                    }
                                    zecVar2.a(rp6Var, r1);
                                    break;
                                } else {
                                    if (arrayList2.contains(rp6Var)) {
                                        arrayList2.remove(rp6Var);
                                    } else if (arrayList2.size() + 1 > tu4Var.S) {
                                        int i4 = -tu4Var.O;
                                        tu4Var.O = i4;
                                        gl.B3(i4, pu4Var, null);
                                        yw0.E.a();
                                        break;
                                    } else {
                                        arrayList2.add(rp6Var);
                                    }
                                    gl.W3(tu4Var.d);
                                    tu4Var.j();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        lu4 lu4Var2 = tu4Var.r;
                        r7 r7Var = tu4Var.H;
                        if (r7Var != null) {
                            gl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < lu4Var2.c.size() && (zecVar = tu4Var.a0) != null) {
                            zecVar.a(lu4Var2.c.get(i2), null);
                            break;
                        }
                        break;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = ce7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                rab rabVar = (rab) obj;
                if (!rabVar.g && !rabVar.w) {
                    this.c0.add(rabVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            nrb.h(pqb.h5, g63Var, linearLayout);
            linearLayout.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(gl.n > 0 ? 0.0f : f2) + gl.n);
            addView(linearLayout, que.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(gl.M(32.0f));
            linearLayout.setVisibility(8);
            final byte b5 = 1;
            d51 d51Var = new d51(g63Var, context, true);
            d51Var.setRoundRadius(24);
            this.K = d51Var;
            d51Var.i(sc6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(d51Var, que.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: iu4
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
                                tu4Var.G.U(null, null);
                                break;
                            case 1:
                                if (tu4Var.J.getAlpha() >= 0.25f) {
                                    tu4Var.f(false);
                                    break;
                                }
                                break;
                            case 2:
                                if (tu4Var.J.getAlpha() >= 0.25f) {
                                    tu4Var.f(true);
                                    break;
                                }
                                break;
                            default:
                                tu4Var.f(false);
                                break;
                        }
                    }
                });
            }
            d51 d51Var2 = new d51(g63Var, context, z3);
            d51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            fn2 fn2Var = new fn2(R.drawable.mini_collage, 0);
            float f3 = -gl.M(1.33f);
            float M = gl.M(0.66f);
            fn2Var.r = f3;
            fn2Var.s = M;
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131744428, null));
            d51Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(d51Var2, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            final byte b6 = 2;
            d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: iu4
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
                            tu4Var.G.U(null, null);
                            break;
                        case 1:
                            if (tu4Var.J.getAlpha() >= 0.25f) {
                                tu4Var.f(false);
                                break;
                            }
                            break;
                        case 2:
                            if (tu4Var.J.getAlpha() >= 0.25f) {
                                tu4Var.f(true);
                                break;
                            }
                            break;
                        default:
                            tu4Var.f(false);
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
            int M2 = gl.M(56.0f);
            int i3 = pqb.Fi;
            ShapeDrawable K = pqb.K(M2, pqb.v0(i3, g63Var));
            jrb M3 = nrb.M(i3);
            imageView.setBackground(K);
            nrb.j(imageView, K, M3, null, g63Var);
            g1f.b(imageView, 0.1f, 1.5f);
            addView(imageView, que.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            final byte b7 = 3;
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: iu4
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
                            tu4Var.G.U(null, null);
                            break;
                        case 1:
                            if (tu4Var.J.getAlpha() >= 0.25f) {
                                tu4Var.f(false);
                                break;
                            }
                            break;
                        case 2:
                            if (tu4Var.J.getAlpha() >= 0.25f) {
                                tu4Var.f(true);
                                break;
                            }
                            break;
                        default:
                            tu4Var.f(false);
                            break;
                    }
                }
            });
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.7f);
            imageView.setScaleY(0.7f);
        }
        h();
        hp6 hp6Var3 = k0;
        if (hp6Var == null || (hp6Var == hp6Var3 && this.c0.size() <= 0)) {
            ArrayList arrayList3 = this.h0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                hp6Var2 = MediaController.a2;
                this.f0 = hp6Var2;
            } else {
                hp6Var2 = (hp6) this.h0.get(0);
                this.f0 = hp6Var2;
            }
        } else {
            this.f0 = hp6Var;
            hp6Var2 = hp6Var;
        }
        this.g0 = b(hp6Var2);
        i();
        hp6 hp6Var4 = this.f0;
        hp6 hp6Var5 = MediaController.a2;
        TextView textView2 = this.E;
        if (hp6Var4 == hp6Var5) {
            textView2.setText(sc6.M0(2131752195, null));
        } else if (hp6Var4 == hp6Var3) {
            textView2.setText(sc6.M0(2131744325, null));
        } else {
            textView2.setText(hp6Var4.c);
        }
    }

    public static Bitmap d(pu4 pu4Var) {
        Bitmap bitmap;
        if (pu4Var == null || (bitmap = pu4Var.a) == null || bitmap.isRecycled()) {
            return null;
        }
        return Utilities.E(6.0f, bitmap);
    }

    public final ArrayList b(hp6 hp6Var) {
        if (hp6Var == null) {
            return new ArrayList();
        }
        ArrayList arrayList = hp6Var.e;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            rp6 rp6Var = (rp6) arrayList.get(i);
            if (!this.M || !rp6Var.b) {
                arrayList2.add(rp6Var);
            }
        }
        return arrayList2;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.r2;
        nu4 nu4Var = this.f;
        int i4 = 0;
        if (i != i3) {
            if (i == ep7.B5) {
                ArrayList arrayList = this.c0;
                arrayList.clear();
                if (!this.M) {
                    ArrayList arrayList2 = ce7.s1(this.a).O1().w.b;
                    int size = arrayList2.size();
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        rab rabVar = (rab) obj;
                        if (!rabVar.g && !rabVar.w) {
                            arrayList.add(rabVar);
                        }
                    }
                }
                h();
                i();
                if (nu4Var != null) {
                    nu4Var.f();
                    return;
                }
                return;
            }
            return;
        }
        h();
        if (this.f0 != null) {
            while (true) {
                if (i4 >= MediaController.c2.size()) {
                    break;
                }
                hp6 hp6Var = (hp6) MediaController.c2.get(i4);
                int i5 = hp6Var.a;
                hp6 hp6Var2 = this.f0;
                if (i5 == hp6Var2.a && hp6Var.b == hp6Var2.b) {
                    this.f0 = hp6Var;
                    break;
                }
                i4++;
            }
        } else {
            ArrayList arrayList3 = this.h0;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                this.f0 = MediaController.a2;
            } else {
                this.f0 = (hp6) this.h0.get(0);
            }
        }
        this.g0 = b(this.f0);
        this.i0.clear();
        i();
        if (nu4Var != null) {
            nu4Var.f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float g = g();
        boolean z = g <= ((float) b00.d(32.0f, a.getCurrentActionBarHeight() + gl.m, 0));
        float d = this.T.d(z);
        float S1 = gl.S1(g, 0.0f, d);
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
        b6 b6Var = this.j0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - d);
        }
        RectF rectF = gl.P;
        rectF.set(0.0f, S1, getWidth(), gl.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, S1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(hp6 hp6Var, boolean z) {
        this.f0 = hp6Var;
        this.g0 = b(hp6Var);
        this.i0.clear();
        i();
        hp6 hp6Var2 = this.f0;
        hp6 hp6Var3 = MediaController.a2;
        TextView textView = this.E;
        if (hp6Var2 == hp6Var3) {
            textView.setText(sc6.M0(2131752195, null));
        } else if (hp6Var2 == k0) {
            textView.setText(sc6.M0(2131744325, null));
        } else {
            textView.setText(hp6Var2.c);
        }
        this.f.f();
        ar0 ar0Var = this.e;
        if (!z) {
            ar0Var.g1(1, gl.M(16.0f) + (-a.getCurrentActionBarHeight()));
            return;
        }
        c66 c66Var = new c66(getContext(), 2);
        c66Var.a = 1;
        c66Var.p = gl.M(16.0f) + (-a.getCurrentActionBarHeight());
        ar0Var.v0(c66Var);
    }

    public final void f(boolean z) {
        Bitmap bitmap;
        pu4 pu4Var;
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = this.i0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.a0.a((rp6) arrayList.get(0), null);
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
                gl.W3(fuVar);
                j();
                return;
            }
            Object obj = arrayList.get(i);
            i++;
            rp6 rp6Var = (rp6) obj;
            if (!rp6Var.b || rp6Var.d()) {
                bitmap = null;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= fuVar.getChildCount()) {
                        pu4Var = null;
                        break;
                    }
                    View childAt = fuVar.getChildAt(i2);
                    if (childAt instanceof pu4) {
                        pu4Var = (pu4) childAt;
                        if (pu4Var.T == rp6Var) {
                            break;
                        }
                    }
                    i2++;
                }
                bitmap = d(pu4Var);
            }
            arrayList2.add(bitmap);
        }
    }

    public final int g() {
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
        return fuVar == null ? padding : gl.V1(fuVar.getAlpha(), 0, padding);
    }

    public int getPadding() {
        return (int) (gl.q.y * 0.35f);
    }

    public hp6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        return sc6.M0(this.M ? 2131754421 : 2131752078, null);
    }

    public final void h() {
        kc kcVar;
        s52 s52Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = MediaController.c2;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.h0 = arrayList2;
        Collections.sort(arrayList2, new i52(arrayList, (byte) 1));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        hp6 hp6Var = k0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.h0;
            arrayList4.add(!arrayList4.isEmpty() ? 1 : 0, hp6Var);
        }
        boolean isEmpty2 = this.h0.isEmpty();
        TextView textView = this.E;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.F, (Drawable) null);
        int size = this.h0.size();
        for (int i = 0; i < size; i++) {
            hp6 hp6Var2 = (hp6) this.h0.get(i);
            g63 g63Var = this.b;
            if (hp6Var2 == hp6Var) {
                kcVar = new kc(getContext(), hp6Var2.d, sc6.N0("StoryDraftsAlbum"), arrayList3.size(), g63Var);
            } else {
                ArrayList b = b(hp6Var2);
                if (!b.isEmpty()) {
                    kcVar = new kc(getContext(), hp6Var2.d, hp6Var2.c, b.size(), g63Var);
                }
            }
            s52Var.getPopupLayout().addView(kcVar);
            kcVar.setOnClickListener(new se3(this, hp6Var2, (byte) 18));
        }
    }

    public final void i() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.h0;
        boolean z = true;
        boolean z2 = arrayList2 != null && !arrayList2.isEmpty() && this.h0.get(0) == this.f0 && this.c0.size() > 2;
        this.d0 = z2;
        if (z2 || (this.f0 != k0 && ((arrayList = this.h0) == null || arrayList.isEmpty() || this.h0.get(0) != this.f0))) {
            z = false;
        }
        this.e0 = z;
    }

    public final void j() {
        ArrayList arrayList = this.i0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        ImageView imageView = this.I;
        if (imageView != null) {
            km8.t(imageView.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.7f).scaleY(isEmpty ? 0.7f : 1.0f).translationY(!isEmpty ? -gl.n : gl.M(8.0f)), t43.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            d51 d51Var = this.K;
            if (d51Var != null) {
                d51Var.i(sc6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            linearLayout.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(gl.n > 0 ? 0.0f : 10.0f) + gl.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                linearLayout.animate().alpha(isEmpty ? 0.0f : 1.0f).translationY(isEmpty ? gl.M(32.0f) : 0.0f).setInterpolator(t43.h).setDuration(320L).setListener(new dg4((byte) 3, this, z)).start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ep7.e().b(this, ep7.r2);
        ep7.f(this.a).b(this, ep7.B5);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.r2);
        ep7.f(this.a).n(this, ep7.B5);
        pu4.f0.clear();
        pu4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = pu4.d0;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((ep3) arrayList.get(i)).cleanupQueue();
                ((ep3) arrayList.get(i)).recycle();
                i++;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + gl.m;
        fu fuVar = this.d;
        fuVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = gl.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + gl.m;
        int M3 = gl.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            M = gl.M((gl.n > 0 ? 0 : 10) + ep7.y1);
        }
        fuVar.setPadding(M2, currentActionBarHeight2, M3, M + gl.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-gl.n);
        }
        if (linearLayout != null) {
            linearLayout.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(gl.n > 0 ? 0.0f : 10.0f) + gl.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + gl.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = gl.n;
        int i3 = gl.m;
        int M4 = gl.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i3, M4, 0);
        if (!gl.P1()) {
            Point point = gl.q;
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
            gl.W3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(zec zecVar) {
        this.a0 = zecVar;
    }

    public void setOnSelectMultipleListener(bfc bfcVar) {
        this.b0 = bfcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
