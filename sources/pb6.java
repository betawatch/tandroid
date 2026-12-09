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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pb6 extends e {
    public wtb E;
    public zk5 F;
    public kb6 G;
    public wtb H;
    public FrameLayout I;
    public evb J;
    public k6a K;
    public kb6 L;
    public wtb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public ob6 T;
    public de U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public kva c;
    public kva d;
    public TLRPC.TL_chatInviteExported e;
    public mb6 f;
    public wtb h;
    public ktb n;
    public nb6 r;
    public TextView s;
    public wtb w;
    public TextView x;
    public zk5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public pb6(int i, long j) {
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
        this.x.setText(kh6.s(j, false));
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
            i2 = bh4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = kh6.M0(2131747872, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = kh6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = kh6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = kh6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = kh6.M0(2131748266, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = kh6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = kh6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.Fi));
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.L6));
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
            i3 = bh4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = kh6.M0(2131747872, null);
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
                this.c.b(3, null, "1", "10", "100", kh6.M0(2131747872, null));
                return;
            }
            i = bh4.g(iArr[i], i, 1, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x04b9  */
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
            this.simpleActionBar.setTitle(kh6.M0(2131748007, null));
        } else if (z) {
            this.simpleActionBar.setTitle(kh6.M0(2131751235, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, b2));
        this.simpleActionBar.C(1, kh6.M0(!z ? 2131751711 : 2131745610, null), null, null);
        jb6 jb6Var = new jb6(this, context);
        k6a k6aVar = new k6a(context, jb6Var, this.resourceProvider, true);
        this.K = k6aVar;
        k6aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        ha1 ha1Var = new ha1((byte) 4, context, this);
        this.fragmentView = ha1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        t63 t63Var = t63.h;
        layoutTransition.setInterpolator(2, t63Var);
        layoutTransition.setInterpolator(0, t63Var);
        layoutTransition.setInterpolator(4, t63Var);
        layoutTransition.setInterpolator(1, t63Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, t63Var);
        jb6Var.setLayoutTransition(layoutTransition);
        jb6Var.setOrientation(1);
        jb6Var.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(91.0f));
        this.K.addView(jb6Var);
        zk5 zk5Var = new zk5(context);
        this.y = zk5Var;
        zk5Var.setText(kh6.M0(2131748717, null));
        jb6Var.addView(this.y);
        kva kvaVar = new kva(context, null);
        this.d = kvaVar;
        jb6Var.addView(kvaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(kh6.M0(2131743725, null));
        this.x.setOnClickListener(new ix5(this, context, (byte) 7));
        this.d.setCallback(new fb6(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = bh4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, kh6.G(1, "Hours", new Object[0]), kh6.G(1, "Days", new Object[0]), kh6.G(1, "Weeks", new Object[0]), kh6.M0(2131747872, null));
        jb6Var.addView(this.x, k1f.o(-1, 50));
        wtb wtbVar = new wtb(12, this.resourceProvider, context);
        this.E = wtbVar;
        wtbVar.setText(kh6.M0(2131743726, null));
        jb6Var.addView(this.E);
        zk5 zk5Var2 = new zk5(context);
        this.F = zk5Var2;
        zk5Var2.setText(kh6.M0(2131748715, null));
        jb6Var.addView(this.F);
        kva kvaVar2 = new kva(context, null);
        this.c = kvaVar2;
        kvaVar2.setCallback(new fb6(this, b3));
        c0();
        jb6Var.addView(this.c);
        kb6 kb6Var = new kb6(context, (byte) 0);
        this.G = kb6Var;
        kb6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(kh6.M0(2131743208, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new lb6(this, (byte) 0));
        jb6Var.addView(this.G, k1f.o(-1, 50));
        wtb wtbVar2 = new wtb(12, this.resourceProvider, context);
        this.H = wtbVar2;
        wtbVar2.setText(kh6.M0(2131743209, null));
        jb6Var.addView(this.H);
        xi7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!we2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        mb6 mb6Var = new mb6(context);
        this.f = mb6Var;
        int i2 = nwb.d6;
        lxb.h(i2, null, mb6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(kh6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        jb6Var.addView(this.f, k1f.o(-1, 56));
        wtb wtbVar3 = new wtb(12, this.resourceProvider, context);
        this.h = wtbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(kh6.M0(2131754166, null));
        } else {
            wtbVar3.setText(kh6.M0(2131754187, null));
        }
        jb6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = xi7.s1(this.currentAccount).N0(j);
            if ((this.e == null && we2.V(xi7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                ktb ktbVar = new ktb(context);
                this.n = ktbVar;
                lxb.h(i2, null, ktbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(kh6.M0(2131745823, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new ix5(this, new Runnable[1], (byte) 8));
                jb6Var.addView(this.n, k1f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                lxb.X(this.s, nwb.A6, null);
                nb6 nb6Var = new nb6(this, context, kh6.M0(getConnectionsManager().isTestBackend() ? 2131745817 : 2131745818, null), this.resourceProvider);
                this.r = nb6Var;
                nb6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                lxb.h(i2, getResourceProvider(), this.r);
                nb6 nb6Var2 = this.r;
                nb6Var2.getClass();
                g92 g92Var = new g92(nb6Var2, b);
                kw3 kw3Var = nb6Var2.d;
                kw3Var.setImeOptions(6);
                f = -1.0f;
                kw3Var.setOnEditorActionListener(new gz1(g92Var, (byte) 2));
                this.r.addView(this.s, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                nb6 nb6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                nb6Var3.getClass();
                ImageView imageView = new ImageView(nb6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                nb6Var3.addView(imageView, k1f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                kw3 kw3Var2 = nb6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kw3Var2.getLayoutParams();
                layoutParams.leftMargin = bm.M(24.0f);
                kw3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(bm.M(-1.0f));
                imageView.setTranslationX(bm.M(1.0f));
                jb6Var.addView(this.r, k1f.o(-1, 48));
                this.r.setVisibility(8);
                wtb wtbVar4 = new wtb(12, this.resourceProvider, context);
                this.w = wtbVar4;
                if (this.e != null) {
                    wtbVar4.setText(kh6.M0(2131745821, null));
                } else {
                    wtbVar4.setText(bm.a4(kh6.M0(2131745822, null), new ib6(this, (byte) 0)));
                }
                jb6Var.addView(this.w, k1f.o(-1, -2));
                kb6 kb6Var2 = new kb6(context, (byte) 1);
                this.L = kb6Var2;
                kb6Var2.addTextChangedListener(new lb6(this, (byte) 1));
                this.L.setCursorVisible(false);
                this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.L.setGravity(16);
                this.L.setHint(kh6.M0(2131748631, null));
                kb6 kb6Var3 = this.L;
                int i3 = nwb.y6;
                lxb.D(kb6Var3, i3, null);
                this.L.setLines(1);
                this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                this.L.setSingleLine();
                kb6 kb6Var4 = this.L;
                int i4 = nwb.G6;
                lxb.X(kb6Var4, i4, null);
                this.L.setTextSize(1, 16.0f);
                jb6Var.addView(this.L, k1f.o(-1, 50));
                wtb wtbVar5 = new wtb(12, this.resourceProvider, context);
                this.M = wtbVar5;
                wtbVar5.setText(kh6.M0(2131748632, null));
                jb6Var.addView(this.M);
                if (z) {
                    evb evbVar = new evb(context);
                    this.J = evbVar;
                    lxb.h(i2, null, evbVar);
                    this.J.b(kh6.M0(2131745686, null), false);
                    lxb.X(this.J.getTextView(), nwb.p7, null);
                    this.J.setOnClickListener(new tf5(this, (byte) 20));
                    jb6Var.addView(this.J);
                }
                ha1Var.addView(this.K, k1f.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.I = frameLayout;
                lxb.h(nwb.a7, getResourceProvider(), frameLayout);
                new h36(ha1Var, false, new jn0((byte) 17));
                ha1Var.addView(this.I, k1f.e(-1, -2, 80));
                lxb.h(i2, null, this.y);
                lxb.h(i2, null, this.d);
                lxb.h(i2, null, this.x);
                lxb.h(i2, null, this.F);
                lxb.h(i2, null, this.c);
                lxb.h(i2, null, this.G);
                lxb.h(i2, null, this.L);
                lxb.X(this.G, i4, null);
                lxb.D(this.G, i3, null);
                lxb.X(this.x, i4, null);
                lxb.D(this.x, i3, null);
                this.G.setCursorVisible(false);
                d0(this.e);
                ha1Var.setClipChildren(false);
                this.K.setClipChildren(false);
                jb6Var.setClipChildren(false);
                return ha1Var;
            }
        }
        f = -1.0f;
        kb6 kb6Var22 = new kb6(context, (byte) 1);
        this.L = kb6Var22;
        kb6Var22.addTextChangedListener(new lb6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(kh6.M0(2131748631, null));
        kb6 kb6Var32 = this.L;
        int i32 = nwb.y6;
        lxb.D(kb6Var32, i32, null);
        this.L.setLines(1);
        this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.L.setSingleLine();
        kb6 kb6Var42 = this.L;
        int i42 = nwb.G6;
        lxb.X(kb6Var42, i42, null);
        this.L.setTextSize(1, 16.0f);
        jb6Var.addView(this.L, k1f.o(-1, 50));
        wtb wtbVar52 = new wtb(12, this.resourceProvider, context);
        this.M = wtbVar52;
        wtbVar52.setText(kh6.M0(2131748632, null));
        jb6Var.addView(this.M);
        if (z) {
        }
        ha1Var.addView(this.K, k1f.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        lxb.h(nwb.a7, getResourceProvider(), frameLayout2);
        new h36(ha1Var, false, new jn0((byte) 17));
        ha1Var.addView(this.I, k1f.e(-1, -2, 80));
        lxb.h(i2, null, this.y);
        lxb.h(i2, null, this.d);
        lxb.h(i2, null, this.x);
        lxb.h(i2, null, this.F);
        lxb.h(i2, null, this.c);
        lxb.h(i2, null, this.G);
        lxb.h(i2, null, this.L);
        lxb.X(this.G, i42, null);
        lxb.D(this.G, i32, null);
        lxb.X(this.x, i42, null);
        lxb.D(this.x, i32, null);
        this.G.setCursorVisible(false);
        d0(this.e);
        ha1Var.setClipChildren(false);
        this.K.setClipChildren(false);
        jb6Var.setClipChildren(false);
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
        mb6 mb6Var = this.f;
        if (mb6Var != null) {
            lxb.h(nwb.d6, null, mb6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        e0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            dy3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        ktb ktbVar = this.n;
        if (ktbVar != null) {
            ktbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            mb6 mb6Var2 = this.f;
            if (mb6Var2 != null) {
                mb6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            wtb wtbVar = this.h;
            if (wtbVar != null) {
                wtbVar.setText(kh6.M0(2131754186, null));
            }
        }
        nb6 nb6Var = this.r;
        if (nb6Var != null) {
            nb6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
    public final k6a getScrollViewForSimpleGlass() {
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
