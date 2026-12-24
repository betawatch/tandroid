// default package

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bd6 extends e {
    public wxb E;
    public jm5 F;
    public wc6 G;
    public wxb H;
    public FrameLayout I;
    public fzb J;
    public h9a K;
    public wc6 L;
    public wxb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public ad6 T;
    public de U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public rya c;
    public rya d;
    public TLRPC.TL_chatInviteExported e;
    public yc6 f;
    public wxb h;
    public kxb n;
    public zc6 r;
    public TextView s;
    public wxb w;
    public TextView x;
    public jm5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public bd6(int i, long j) {
        super(null);
        this.N = -3;
        this.P = new ArrayList();
        this.Q = new int[]{3600, 86400, 604800};
        this.R = new ArrayList();
        this.S = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    public final void a0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(wi6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.Q;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = ho4.g(iArr[i2], i2, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(currentTime));
            i3 = iArr.length;
        }
        int size = arrayList.size();
        int i4 = size + 1;
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 == size) {
                strArr[i5] = wi6.M0(2131747799, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = wi6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = wi6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = wi6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = wi6.M0(2131748200, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = wi6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = wi6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.zi));
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.F6));
    }

    public final void b0(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.S;
            if (i3 >= iArr.length) {
                break;
            }
            if (!z && i <= (i2 = iArr[i3])) {
                if (i != i2) {
                    arrayList.add(Integer.valueOf(i));
                }
                i4 = i3;
                z = true;
            }
            i3 = ho4.g(iArr[i3], i3, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(i));
            i4 = iArr.length;
        }
        int size = arrayList.size();
        int i5 = size + 1;
        String[] strArr = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 == size) {
                strArr[i6] = wi6.M0(2131747799, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    public final void c0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", wi6.M0(2131747799, null));
                return;
            }
            i = ho4.g(iArr[i], i, 1, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x04ad  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        float f;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        if (!z) {
            this.simpleActionBar.setTitle(wi6.M0(2131747934, null));
        } else if (z) {
            this.simpleActionBar.setTitle(wi6.M0(2131751233, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, b2));
        this.simpleActionBar.C(1, wi6.M0(!z ? 2131751709 : 2131745536, null), null, null);
        vc6 vc6Var = new vc6(this, context);
        h9a h9aVar = new h9a(context, vc6Var, this.resourceProvider, true);
        this.K = h9aVar;
        h9aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        ha1 ha1Var = new ha1((byte) 4, context, this);
        this.fragmentView = ha1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        a73 a73Var = a73.h;
        layoutTransition.setInterpolator(2, a73Var);
        layoutTransition.setInterpolator(0, a73Var);
        layoutTransition.setInterpolator(4, a73Var);
        layoutTransition.setInterpolator(1, a73Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, a73Var);
        vc6Var.setLayoutTransition(layoutTransition);
        vc6Var.setOrientation(1);
        vc6Var.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(91.0f));
        this.K.addView(vc6Var);
        jm5 jm5Var = new jm5(context);
        this.y = jm5Var;
        jm5Var.setText(wi6.M0(2131748651, null));
        vc6Var.addView(this.y);
        rya ryaVar = new rya(context, null);
        this.d = ryaVar;
        vc6Var.addView(ryaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(wi6.M0(2131743616, null));
        this.x.setOnClickListener(new sy5(this, context, (byte) 7));
        this.d.setCallback(new rc6(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = ho4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, wi6.G(1, "Hours", new Object[0]), wi6.G(1, "Days", new Object[0]), wi6.G(1, "Weeks", new Object[0]), wi6.M0(2131747799, null));
        vc6Var.addView(this.x, n6f.o(-1, 50));
        wxb wxbVar = new wxb(12, this.resourceProvider, context);
        this.E = wxbVar;
        wxbVar.setText(wi6.M0(2131743617, null));
        vc6Var.addView(this.E);
        jm5 jm5Var2 = new jm5(context);
        this.F = jm5Var2;
        jm5Var2.setText(wi6.M0(2131748649, null));
        vc6Var.addView(this.F);
        rya ryaVar2 = new rya(context, null);
        this.c = ryaVar2;
        ryaVar2.setCallback(new rc6(this, b3));
        c0();
        vc6Var.addView(this.c);
        wc6 wc6Var = new wc6(context, (byte) 0);
        this.G = wc6Var;
        wc6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(wi6.M0(2131743097, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new xc6(this, (byte) 0));
        vc6Var.addView(this.G, n6f.o(-1, 50));
        wxb wxbVar2 = new wxb(12, this.resourceProvider, context);
        this.H = wxbVar2;
        wxbVar2.setText(wi6.M0(2131743098, null));
        vc6Var.addView(this.H);
        pk7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!bf2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        yc6 yc6Var = new yc6(context);
        this.f = yc6Var;
        int i2 = p0c.X5;
        r1c.h(i2, null, yc6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(wi6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        vc6Var.addView(this.f, n6f.o(-1, 56));
        wxb wxbVar3 = new wxb(12, this.resourceProvider, context);
        this.h = wxbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(wi6.M0(2131754166, null));
        } else {
            wxbVar3.setText(wi6.M0(2131754187, null));
        }
        vc6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = pk7.u1(this.currentAccount).N0(j);
            if ((this.e == null && bf2.V(pk7.u1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                kxb kxbVar = new kxb(context);
                this.n = kxbVar;
                r1c.h(i2, null, kxbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(wi6.M0(2131745749, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new sy5(this, new Runnable[1], (byte) 8));
                vc6Var.addView(this.n, n6f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                r1c.X(this.s, p0c.u6, null);
                zc6 zc6Var = new zc6(this, context, wi6.M0(getConnectionsManager().isTestBackend() ? 2131745743 : 2131745744, null), this.resourceProvider);
                this.r = zc6Var;
                zc6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                r1c.h(i2, getResourceProvider(), this.r);
                zc6 zc6Var2 = this.r;
                zc6Var2.getClass();
                zc6Var2.d(new z82(zc6Var2, b));
                this.r.addView(this.s, n6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                zc6 zc6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                zc6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(zc6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                zc6Var3.addView(imageView, n6f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                ax3 ax3Var = zc6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ax3Var.getLayoutParams();
                layoutParams.leftMargin = bm.M(24.0f);
                ax3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(bm.M(-1.0f));
                imageView.setTranslationX(bm.M(1.0f));
                vc6Var.addView(this.r, n6f.o(-1, 48));
                this.r.setVisibility(8);
                wxb wxbVar4 = new wxb(12, this.resourceProvider, context);
                this.w = wxbVar4;
                if (this.e != null) {
                    wxbVar4.setText(wi6.M0(2131745747, null));
                } else {
                    wxbVar4.setText(bm.c4(wi6.M0(2131745748, null), new uc6(this, (byte) 0)));
                }
                vc6Var.addView(this.w, n6f.o(-1, -2));
                wc6 wc6Var2 = new wc6(context, (byte) 1);
                this.L = wc6Var2;
                wc6Var2.addTextChangedListener(new xc6(this, (byte) 1));
                this.L.setCursorVisible(false);
                this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.L.setGravity(16);
                this.L.setHint(wi6.M0(2131748565, null));
                wc6 wc6Var3 = this.L;
                int i3 = p0c.s6;
                r1c.D(wc6Var3, i3, null);
                this.L.setLines(1);
                this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                this.L.setSingleLine();
                wc6 wc6Var4 = this.L;
                int i4 = p0c.A6;
                r1c.X(wc6Var4, i4, null);
                this.L.setTextSize(1, 16.0f);
                vc6Var.addView(this.L, n6f.o(-1, 50));
                wxb wxbVar5 = new wxb(12, this.resourceProvider, context);
                this.M = wxbVar5;
                wxbVar5.setText(wi6.M0(2131748566, null));
                vc6Var.addView(this.M);
                if (z) {
                    fzb fzbVar = new fzb(context);
                    this.J = fzbVar;
                    r1c.h(i2, null, fzbVar);
                    this.J.b(wi6.M0(2131745612, null), false);
                    r1c.X(this.J.getTextView(), p0c.j7, null);
                    this.J.setOnClickListener(new uf5(this, (byte) 22));
                    vc6Var.addView(this.J);
                }
                ha1Var.addView(this.K, n6f.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.I = frameLayout;
                r1c.h(p0c.U6, getResourceProvider(), frameLayout);
                new r46(ha1Var, false, new hn0((byte) 16));
                ha1Var.addView(this.I, n6f.e(-1, -2, 80));
                r1c.h(i2, null, this.y);
                r1c.h(i2, null, this.d);
                r1c.h(i2, null, this.x);
                r1c.h(i2, null, this.F);
                r1c.h(i2, null, this.c);
                r1c.h(i2, null, this.G);
                r1c.h(i2, null, this.L);
                r1c.X(this.G, i4, null);
                r1c.D(this.G, i3, null);
                r1c.X(this.x, i4, null);
                r1c.D(this.x, i3, null);
                this.G.setCursorVisible(false);
                d0(this.e);
                ha1Var.setClipChildren(false);
                this.K.setClipChildren(false);
                vc6Var.setClipChildren(false);
                return ha1Var;
            }
        }
        f = -1.0f;
        wc6 wc6Var22 = new wc6(context, (byte) 1);
        this.L = wc6Var22;
        wc6Var22.addTextChangedListener(new xc6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(wi6.M0(2131748565, null));
        wc6 wc6Var32 = this.L;
        int i32 = p0c.s6;
        r1c.D(wc6Var32, i32, null);
        this.L.setLines(1);
        this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.L.setSingleLine();
        wc6 wc6Var42 = this.L;
        int i42 = p0c.A6;
        r1c.X(wc6Var42, i42, null);
        this.L.setTextSize(1, 16.0f);
        vc6Var.addView(this.L, n6f.o(-1, 50));
        wxb wxbVar52 = new wxb(12, this.resourceProvider, context);
        this.M = wxbVar52;
        wxbVar52.setText(wi6.M0(2131748566, null));
        vc6Var.addView(this.M);
        if (z) {
        }
        ha1Var.addView(this.K, n6f.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        r1c.h(p0c.U6, getResourceProvider(), frameLayout2);
        new r46(ha1Var, false, new hn0((byte) 16));
        ha1Var.addView(this.I, n6f.e(-1, -2, 80));
        r1c.h(i2, null, this.y);
        r1c.h(i2, null, this.d);
        r1c.h(i2, null, this.x);
        r1c.h(i2, null, this.F);
        r1c.h(i2, null, this.c);
        r1c.h(i2, null, this.G);
        r1c.h(i2, null, this.L);
        r1c.X(this.G, i42, null);
        r1c.D(this.G, i32, null);
        r1c.X(this.x, i42, null);
        r1c.D(this.x, i32, null);
        this.G.setCursorVisible(false);
        d0(this.e);
        ha1Var.setClipChildren(false);
        this.K.setClipChildren(false);
        vc6Var.setClipChildren(false);
        return ha1Var;
    }

    public final void d0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.e = tL_chatInviteExported;
        if (this.fragmentView == null || tL_chatInviteExported == null) {
            return;
        }
        int i = tL_chatInviteExported.expire_date;
        if (i > 0) {
            a0(i);
            this.W = ((Integer) this.P.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.W = 0;
        }
        int i2 = tL_chatInviteExported.usage_limit;
        if (i2 > 0) {
            b0(i2);
            this.G.setText(Integer.toString(tL_chatInviteExported.usage_limit));
        }
        yc6 yc6Var = this.f;
        if (yc6Var != null) {
            r1c.h(p0c.X5, null, yc6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        e0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            sy3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        kxb kxbVar = this.n;
        if (kxbVar != null) {
            kxbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            yc6 yc6Var2 = this.f;
            if (yc6Var2 != null) {
                yc6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            wxb wxbVar = this.h;
            if (wxbVar != null) {
                wxbVar.setText(wi6.M0(2131754186, null));
            }
        }
        zc6 zc6Var = this.r;
        if (zc6Var != null) {
            zc6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
            this.r.d.setClickable(false);
            this.r.d.setFocusable(false);
            this.r.d.setFocusableInTouchMode(false);
            this.r.d.setLongClickable(false);
        }
    }

    public final void e0(boolean z) {
        this.F.setVisibility(z ? 0 : 8);
        this.c.setVisibility(z ? 0 : 8);
        this.G.setVisibility(z ? 0 : 8);
        this.H.setVisibility(z ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h9a getScrollViewForSimpleGlass() {
        return this.K;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
