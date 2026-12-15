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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pc6 extends e {
    public qvb E;
    public yl5 F;
    public kc6 G;
    public qvb H;
    public FrameLayout I;
    public ywb J;
    public m7a K;
    public kc6 L;
    public qvb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public oc6 T;
    public de U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public swa c;
    public swa d;
    public TLRPC.TL_chatInviteExported e;
    public mc6 f;
    public qvb h;
    public evb n;
    public nc6 r;
    public TextView s;
    public qvb w;
    public TextView x;
    public yl5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public pc6(int i, long j) {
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
        hashSet.add(Integer.valueOf(gyb.zi));
        hashSet.add(Integer.valueOf(gyb.xi));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.F6));
    }

    public final void b0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(ki6.s(j, false));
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
            i2 = jo4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = ki6.M0(2131747848, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = ki6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = ki6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = ki6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = ki6.M0(2131748249, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = ki6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = ki6.D0().B0().format(1000 * j);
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
            i3 = jo4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = ki6.M0(2131747848, null);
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
            this.simpleActionBar.setTitle(ki6.M0(2131747983, null));
        } else if (z) {
            this.simpleActionBar.setTitle(ki6.M0(2131751236, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, b2));
        this.simpleActionBar.C(1, ki6.M0(!z ? 2131751712 : 2131745586, null), null, null);
        jc6 jc6Var = new jc6(this, context);
        m7a m7aVar = new m7a(context, jc6Var, this.resourceProvider, true);
        this.K = m7aVar;
        m7aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        ka1 ka1Var = new ka1((byte) 4, context, this);
        this.fragmentView = ka1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        f73 f73Var = f73.h;
        layoutTransition.setInterpolator(2, f73Var);
        layoutTransition.setInterpolator(0, f73Var);
        layoutTransition.setInterpolator(4, f73Var);
        layoutTransition.setInterpolator(1, f73Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, f73Var);
        jc6Var.setLayoutTransition(layoutTransition);
        jc6Var.setOrientation(1);
        jc6Var.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(91.0f));
        this.K.addView(jc6Var);
        yl5 yl5Var = new yl5(context);
        this.y = yl5Var;
        yl5Var.setText(ki6.M0(2131748700, null));
        jc6Var.addView(this.y);
        swa swaVar = new swa(context, null);
        this.d = swaVar;
        jc6Var.addView(swaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(ki6.M0(2131743695, null));
        this.x.setOnClickListener(new hy5(this, context, (byte) 7));
        this.d.setCallback(new fc6(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = jo4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, ki6.G(1, "Hours", new Object[0]), ki6.G(1, "Days", new Object[0]), ki6.G(1, "Weeks", new Object[0]), ki6.M0(2131747848, null));
        jc6Var.addView(this.x, l3f.o(-1, 50));
        qvb qvbVar = new qvb(12, this.resourceProvider, context);
        this.E = qvbVar;
        qvbVar.setText(ki6.M0(2131743696, null));
        jc6Var.addView(this.E);
        yl5 yl5Var2 = new yl5(context);
        this.F = yl5Var2;
        yl5Var2.setText(ki6.M0(2131748698, null));
        jc6Var.addView(this.F);
        swa swaVar2 = new swa(context, null);
        this.c = swaVar2;
        swaVar2.setCallback(new fc6(this, b3));
        d0();
        jc6Var.addView(this.c);
        kc6 kc6Var = new kc6(context, (byte) 0);
        this.G = kc6Var;
        kc6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(ki6.M0(2131743178, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new lc6(this, (byte) 0));
        jc6Var.addView(this.G, l3f.o(-1, 50));
        qvb qvbVar2 = new qvb(12, this.resourceProvider, context);
        this.H = qvbVar2;
        qvbVar2.setText(ki6.M0(2131743179, null));
        jc6Var.addView(this.H);
        oj7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!bf2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        mc6 mc6Var = new mc6(context);
        this.f = mc6Var;
        int i2 = gyb.X5;
        izb.h(i2, null, mc6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(ki6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        jc6Var.addView(this.f, l3f.o(-1, 56));
        qvb qvbVar3 = new qvb(12, this.resourceProvider, context);
        this.h = qvbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(ki6.M0(2131754166, null));
        } else {
            qvbVar3.setText(ki6.M0(2131754187, null));
        }
        jc6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = oj7.s1(this.currentAccount).N0(j);
            if ((this.e == null && bf2.V(oj7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                evb evbVar = new evb(context);
                this.n = evbVar;
                izb.h(i2, null, evbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(ki6.M0(2131745799, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new hy5(this, new Runnable[1], (byte) 8));
                jc6Var.addView(this.n, l3f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                izb.X(this.s, gyb.u6, null);
                nc6 nc6Var = new nc6(this, context, ki6.M0(getConnectionsManager().isTestBackend() ? 2131745793 : 2131745794, null), this.resourceProvider);
                this.r = nc6Var;
                nc6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                izb.h(i2, getResourceProvider(), this.r);
                nc6 nc6Var2 = this.r;
                nc6Var2.getClass();
                nc6Var2.d(new e92(nc6Var2, b));
                this.r.addView(this.s, l3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                nc6 nc6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                nc6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(nc6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                nc6Var3.addView(imageView, l3f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                zw3 zw3Var = nc6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zw3Var.getLayoutParams();
                layoutParams.leftMargin = bm.M(24.0f);
                zw3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(bm.M(-1.0f));
                imageView.setTranslationX(bm.M(1.0f));
                jc6Var.addView(this.r, l3f.o(-1, 48));
                this.r.setVisibility(8);
                qvb qvbVar4 = new qvb(12, this.resourceProvider, context);
                this.w = qvbVar4;
                if (this.e != null) {
                    qvbVar4.setText(ki6.M0(2131745797, null));
                } else {
                    qvbVar4.setText(bm.a4(ki6.M0(2131745798, null), new ic6(this, (byte) 0)));
                }
                jc6Var.addView(this.w, l3f.o(-1, -2));
                kc6 kc6Var2 = new kc6(context, (byte) 1);
                this.L = kc6Var2;
                kc6Var2.addTextChangedListener(new lc6(this, (byte) 1));
                this.L.setCursorVisible(false);
                this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.L.setGravity(16);
                this.L.setHint(ki6.M0(2131748614, null));
                kc6 kc6Var3 = this.L;
                int i3 = gyb.s6;
                izb.D(kc6Var3, i3, null);
                this.L.setLines(1);
                this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                this.L.setSingleLine();
                kc6 kc6Var4 = this.L;
                int i4 = gyb.A6;
                izb.X(kc6Var4, i4, null);
                this.L.setTextSize(1, 16.0f);
                jc6Var.addView(this.L, l3f.o(-1, 50));
                qvb qvbVar5 = new qvb(12, this.resourceProvider, context);
                this.M = qvbVar5;
                qvbVar5.setText(ki6.M0(2131748615, null));
                jc6Var.addView(this.M);
                if (z) {
                    ywb ywbVar = new ywb(context);
                    this.J = ywbVar;
                    izb.h(i2, null, ywbVar);
                    this.J.b(ki6.M0(2131745662, null), false);
                    izb.X(this.J.getTextView(), gyb.j7, null);
                    this.J.setOnClickListener(new tg5(this, (byte) 21));
                    jc6Var.addView(this.J);
                }
                ka1Var.addView(this.K, l3f.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.I = frameLayout;
                izb.h(gyb.U6, getResourceProvider(), frameLayout);
                new g46(ka1Var, false, new jn0((byte) 16));
                ka1Var.addView(this.I, l3f.e(-1, -2, 80));
                izb.h(i2, null, this.y);
                izb.h(i2, null, this.d);
                izb.h(i2, null, this.x);
                izb.h(i2, null, this.F);
                izb.h(i2, null, this.c);
                izb.h(i2, null, this.G);
                izb.h(i2, null, this.L);
                izb.X(this.G, i4, null);
                izb.D(this.G, i3, null);
                izb.X(this.x, i4, null);
                izb.D(this.x, i3, null);
                this.G.setCursorVisible(false);
                e0(this.e);
                ka1Var.setClipChildren(false);
                this.K.setClipChildren(false);
                jc6Var.setClipChildren(false);
                return ka1Var;
            }
        }
        f = -1.0f;
        kc6 kc6Var22 = new kc6(context, (byte) 1);
        this.L = kc6Var22;
        kc6Var22.addTextChangedListener(new lc6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(ki6.M0(2131748614, null));
        kc6 kc6Var32 = this.L;
        int i32 = gyb.s6;
        izb.D(kc6Var32, i32, null);
        this.L.setLines(1);
        this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.L.setSingleLine();
        kc6 kc6Var42 = this.L;
        int i42 = gyb.A6;
        izb.X(kc6Var42, i42, null);
        this.L.setTextSize(1, 16.0f);
        jc6Var.addView(this.L, l3f.o(-1, 50));
        qvb qvbVar52 = new qvb(12, this.resourceProvider, context);
        this.M = qvbVar52;
        qvbVar52.setText(ki6.M0(2131748615, null));
        jc6Var.addView(this.M);
        if (z) {
        }
        ka1Var.addView(this.K, l3f.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        izb.h(gyb.U6, getResourceProvider(), frameLayout2);
        new g46(ka1Var, false, new jn0((byte) 16));
        ka1Var.addView(this.I, l3f.e(-1, -2, 80));
        izb.h(i2, null, this.y);
        izb.h(i2, null, this.d);
        izb.h(i2, null, this.x);
        izb.h(i2, null, this.F);
        izb.h(i2, null, this.c);
        izb.h(i2, null, this.G);
        izb.h(i2, null, this.L);
        izb.X(this.G, i42, null);
        izb.D(this.G, i32, null);
        izb.X(this.x, i42, null);
        izb.D(this.x, i32, null);
        this.G.setCursorVisible(false);
        e0(this.e);
        ka1Var.setClipChildren(false);
        this.K.setClipChildren(false);
        jc6Var.setClipChildren(false);
        return ka1Var;
    }

    public final void d0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", ki6.M0(2131747848, null));
                return;
            }
            i = jo4.g(iArr[i], i, 1, arrayList);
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
        mc6 mc6Var = this.f;
        if (mc6Var != null) {
            izb.h(gyb.X5, null, mc6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        f0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            ry3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        evb evbVar = this.n;
        if (evbVar != null) {
            evbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            mc6 mc6Var2 = this.f;
            if (mc6Var2 != null) {
                mc6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            qvb qvbVar = this.h;
            if (qvbVar != null) {
                qvbVar.setText(ki6.M0(2131754186, null));
            }
        }
        nc6 nc6Var = this.r;
        if (nc6Var != null) {
            nc6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
    public final m7a getScrollViewForSimpleGlass() {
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
