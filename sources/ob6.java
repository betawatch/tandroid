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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ob6 extends e {
    public rtb E;
    public yk5 F;
    public jb6 G;
    public rtb H;
    public FrameLayout I;
    public avb J;
    public c6a K;
    public jb6 L;
    public rtb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public nb6 T;
    public ce U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public eva c;
    public eva d;
    public TLRPC.TL_chatInviteExported e;
    public lb6 f;
    public rtb h;
    public ftb n;
    public mb6 r;
    public TextView s;
    public rtb w;
    public TextView x;
    public yk5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ob6(int i, long j) {
        super(null);
        this.N = -3;
        this.P = new ArrayList();
        this.Q = new int[]{3600, 86400, 604800};
        this.R = new ArrayList();
        this.S = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.Fi));
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.L6));
    }

    public final void b0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(jh6.s(j, false));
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
            i2 = ah4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = jh6.M0(2131747864, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = jh6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = jh6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = jh6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = jh6.M0(2131748258, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = jh6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = jh6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    public final void c0(int i) {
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
            i3 = ah4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = jh6.M0(2131747864, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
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
            this.simpleActionBar.setTitle(jh6.M0(2131747999, null));
        } else if (z) {
            this.simpleActionBar.setTitle(jh6.M0(2131751236, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, b2));
        this.simpleActionBar.C(1, jh6.M0(!z ? 2131751712 : 2131745602, null), null, null);
        ib6 ib6Var = new ib6(this, context);
        c6a c6aVar = new c6a(context, ib6Var, this.resourceProvider, true);
        this.K = c6aVar;
        c6aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        ha1 ha1Var = new ha1((byte) 4, context, this);
        this.fragmentView = ha1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        r63 r63Var = r63.h;
        layoutTransition.setInterpolator(2, r63Var);
        layoutTransition.setInterpolator(0, r63Var);
        layoutTransition.setInterpolator(4, r63Var);
        layoutTransition.setInterpolator(1, r63Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, r63Var);
        ib6Var.setLayoutTransition(layoutTransition);
        ib6Var.setOrientation(1);
        ib6Var.setPadding(am.M(12.0f), am.M(4.0f), am.M(12.0f), am.M(91.0f));
        this.K.addView(ib6Var);
        yk5 yk5Var = new yk5(context);
        this.y = yk5Var;
        yk5Var.setText(jh6.M0(2131748709, null));
        ib6Var.addView(this.y);
        eva evaVar = new eva(context, null);
        this.d = evaVar;
        ib6Var.addView(evaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(jh6.M0(2131743711, null));
        this.x.setOnClickListener(new gx5(this, context, (byte) 7));
        this.d.setCallback(new eb6(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = ah4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, jh6.G(1, "Hours", new Object[0]), jh6.G(1, "Days", new Object[0]), jh6.G(1, "Weeks", new Object[0]), jh6.M0(2131747864, null));
        ib6Var.addView(this.x, b1f.o(-1, 50));
        rtb rtbVar = new rtb(12, this.resourceProvider, context);
        this.E = rtbVar;
        rtbVar.setText(jh6.M0(2131743712, null));
        ib6Var.addView(this.E);
        yk5 yk5Var2 = new yk5(context);
        this.F = yk5Var2;
        yk5Var2.setText(jh6.M0(2131748707, null));
        ib6Var.addView(this.F);
        eva evaVar2 = new eva(context, null);
        this.c = evaVar2;
        evaVar2.setCallback(new eb6(this, b3));
        d0();
        ib6Var.addView(this.c);
        jb6 jb6Var = new jb6(context, (byte) 0);
        this.G = jb6Var;
        jb6Var.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(jh6.M0(2131743194, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new kb6(this, (byte) 0));
        ib6Var.addView(this.G, b1f.o(-1, 50));
        rtb rtbVar2 = new rtb(12, this.resourceProvider, context);
        this.H = rtbVar2;
        rtbVar2.setText(jh6.M0(2131743195, null));
        ib6Var.addView(this.H);
        li7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!ve2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        lb6 lb6Var = new lb6(context);
        this.f = lb6Var;
        int i2 = jwb.d6;
        hxb.h(i2, null, lb6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(jh6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        ib6Var.addView(this.f, b1f.o(-1, 56));
        rtb rtbVar3 = new rtb(12, this.resourceProvider, context);
        this.h = rtbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(jh6.M0(2131754166, null));
        } else {
            rtbVar3.setText(jh6.M0(2131754187, null));
        }
        ib6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = li7.s1(this.currentAccount).N0(j);
            if ((this.e == null && ve2.V(li7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                ftb ftbVar = new ftb(context);
                this.n = ftbVar;
                hxb.h(i2, null, ftbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(jh6.M0(2131745815, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new gx5(this, new Runnable[1], (byte) 8));
                ib6Var.addView(this.n, b1f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                hxb.X(this.s, jwb.A6, null);
                mb6 mb6Var = new mb6(this, context, jh6.M0(getConnectionsManager().isTestBackend() ? 2131745809 : 2131745810, null), this.resourceProvider);
                this.r = mb6Var;
                mb6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                hxb.h(i2, getResourceProvider(), this.r);
                mb6 mb6Var2 = this.r;
                mb6Var2.getClass();
                mb6Var2.d(new e92(mb6Var2, b));
                this.r.addView(this.s, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                mb6 mb6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                mb6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(mb6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                mb6Var3.addView(imageView, b1f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                iw3 iw3Var = mb6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iw3Var.getLayoutParams();
                layoutParams.leftMargin = am.M(24.0f);
                iw3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(am.M(-1.0f));
                imageView.setTranslationX(am.M(1.0f));
                ib6Var.addView(this.r, b1f.o(-1, 48));
                this.r.setVisibility(8);
                rtb rtbVar4 = new rtb(12, this.resourceProvider, context);
                this.w = rtbVar4;
                if (this.e != null) {
                    rtbVar4.setText(jh6.M0(2131745813, null));
                } else {
                    rtbVar4.setText(am.a4(jh6.M0(2131745814, null), new hb6(this, (byte) 0)));
                }
                ib6Var.addView(this.w, b1f.o(-1, -2));
                jb6 jb6Var2 = new jb6(context, (byte) 1);
                this.L = jb6Var2;
                jb6Var2.addTextChangedListener(new kb6(this, (byte) 1));
                this.L.setCursorVisible(false);
                this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.L.setGravity(16);
                this.L.setHint(jh6.M0(2131748623, null));
                jb6 jb6Var3 = this.L;
                int i3 = jwb.y6;
                hxb.D(jb6Var3, i3, null);
                this.L.setLines(1);
                this.L.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
                this.L.setSingleLine();
                jb6 jb6Var4 = this.L;
                int i4 = jwb.G6;
                hxb.X(jb6Var4, i4, null);
                this.L.setTextSize(1, 16.0f);
                ib6Var.addView(this.L, b1f.o(-1, 50));
                rtb rtbVar5 = new rtb(12, this.resourceProvider, context);
                this.M = rtbVar5;
                rtbVar5.setText(jh6.M0(2131748624, null));
                ib6Var.addView(this.M);
                if (z) {
                    avb avbVar = new avb(context);
                    this.J = avbVar;
                    hxb.h(i2, null, avbVar);
                    this.J.b(jh6.M0(2131745678, null), false);
                    hxb.X(this.J.getTextView(), jwb.p7, null);
                    this.J.setOnClickListener(new tf5(this, (byte) 21));
                    ib6Var.addView(this.J);
                }
                ha1Var.addView(this.K, b1f.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.I = frameLayout;
                hxb.h(jwb.a7, getResourceProvider(), frameLayout);
                new f36(ha1Var, false, new jn0((byte) 16));
                ha1Var.addView(this.I, b1f.e(-1, -2, 80));
                hxb.h(i2, null, this.y);
                hxb.h(i2, null, this.d);
                hxb.h(i2, null, this.x);
                hxb.h(i2, null, this.F);
                hxb.h(i2, null, this.c);
                hxb.h(i2, null, this.G);
                hxb.h(i2, null, this.L);
                hxb.X(this.G, i4, null);
                hxb.D(this.G, i3, null);
                hxb.X(this.x, i4, null);
                hxb.D(this.x, i3, null);
                this.G.setCursorVisible(false);
                e0(this.e);
                ha1Var.setClipChildren(false);
                this.K.setClipChildren(false);
                ib6Var.setClipChildren(false);
                return ha1Var;
            }
        }
        f = -1.0f;
        jb6 jb6Var22 = new jb6(context, (byte) 1);
        this.L = jb6Var22;
        jb6Var22.addTextChangedListener(new kb6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(jh6.M0(2131748623, null));
        jb6 jb6Var32 = this.L;
        int i32 = jwb.y6;
        hxb.D(jb6Var32, i32, null);
        this.L.setLines(1);
        this.L.setPadding(am.M(22.0f), 0, am.M(22.0f), 0);
        this.L.setSingleLine();
        jb6 jb6Var42 = this.L;
        int i42 = jwb.G6;
        hxb.X(jb6Var42, i42, null);
        this.L.setTextSize(1, 16.0f);
        ib6Var.addView(this.L, b1f.o(-1, 50));
        rtb rtbVar52 = new rtb(12, this.resourceProvider, context);
        this.M = rtbVar52;
        rtbVar52.setText(jh6.M0(2131748624, null));
        ib6Var.addView(this.M);
        if (z) {
        }
        ha1Var.addView(this.K, b1f.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        hxb.h(jwb.a7, getResourceProvider(), frameLayout2);
        new f36(ha1Var, false, new jn0((byte) 16));
        ha1Var.addView(this.I, b1f.e(-1, -2, 80));
        hxb.h(i2, null, this.y);
        hxb.h(i2, null, this.d);
        hxb.h(i2, null, this.x);
        hxb.h(i2, null, this.F);
        hxb.h(i2, null, this.c);
        hxb.h(i2, null, this.G);
        hxb.h(i2, null, this.L);
        hxb.X(this.G, i42, null);
        hxb.D(this.G, i32, null);
        hxb.X(this.x, i42, null);
        hxb.D(this.x, i32, null);
        this.G.setCursorVisible(false);
        e0(this.e);
        ha1Var.setClipChildren(false);
        this.K.setClipChildren(false);
        ib6Var.setClipChildren(false);
        return ha1Var;
    }

    public final void d0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", jh6.M0(2131747864, null));
                return;
            }
            i = ah4.g(iArr[i], i, 1, arrayList);
        }
    }

    public final void e0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.e = tL_chatInviteExported;
        if (this.fragmentView == null || tL_chatInviteExported == null) {
            return;
        }
        int i = tL_chatInviteExported.expire_date;
        if (i > 0) {
            b0(i);
            this.W = ((Integer) this.P.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.W = 0;
        }
        int i2 = tL_chatInviteExported.usage_limit;
        if (i2 > 0) {
            c0(i2);
            this.G.setText(Integer.toString(tL_chatInviteExported.usage_limit));
        }
        lb6 lb6Var = this.f;
        if (lb6Var != null) {
            hxb.h(jwb.d6, null, lb6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        f0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            ay3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        ftb ftbVar = this.n;
        if (ftbVar != null) {
            ftbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            lb6 lb6Var2 = this.f;
            if (lb6Var2 != null) {
                lb6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            rtb rtbVar = this.h;
            if (rtbVar != null) {
                rtbVar.setText(jh6.M0(2131754186, null));
            }
        }
        mb6 mb6Var = this.r;
        if (mb6Var != null) {
            mb6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
            this.r.d.setClickable(false);
            this.r.d.setFocusable(false);
            this.r.d.setFocusableInTouchMode(false);
            this.r.d.setLongClickable(false);
        }
    }

    public final void f0(boolean z) {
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
    public final c6a getScrollViewForSimpleGlass() {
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
