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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mc6 extends e {
    public mvb E;
    public vl5 F;
    public hc6 G;
    public mvb H;
    public FrameLayout I;
    public uwb J;
    public j7a K;
    public hc6 L;
    public mvb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public lc6 T;
    public de U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public pwa c;
    public pwa d;
    public TLRPC.TL_chatInviteExported e;
    public jc6 f;
    public mvb h;
    public avb n;
    public kc6 r;
    public TextView s;
    public mvb w;
    public TextView x;
    public vl5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public mc6(int i, long j) {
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
        hashSet.add(Integer.valueOf(cyb.zi));
        hashSet.add(Integer.valueOf(cyb.xi));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.F6));
    }

    public final void b0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(hi6.s(j, false));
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
            i2 = io4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = hi6.M0(2131747848, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = hi6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = hi6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = hi6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = hi6.M0(2131748249, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = hi6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = hi6.D0().B0().format(1000 * j);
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
            i3 = io4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = hi6.M0(2131747848, null);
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
            this.simpleActionBar.setTitle(hi6.M0(2131747983, null));
        } else if (z) {
            this.simpleActionBar.setTitle(hi6.M0(2131751236, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, b2));
        this.simpleActionBar.C(1, hi6.M0(!z ? 2131751712 : 2131745586, null), null, null);
        gc6 gc6Var = new gc6(this, context);
        j7a j7aVar = new j7a(context, gc6Var, this.resourceProvider, true);
        this.K = j7aVar;
        j7aVar.setDrawBackground(true);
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
        gc6Var.setLayoutTransition(layoutTransition);
        gc6Var.setOrientation(1);
        gc6Var.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(91.0f));
        this.K.addView(gc6Var);
        vl5 vl5Var = new vl5(context);
        this.y = vl5Var;
        vl5Var.setText(hi6.M0(2131748700, null));
        gc6Var.addView(this.y);
        pwa pwaVar = new pwa(context, null);
        this.d = pwaVar;
        gc6Var.addView(pwaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(hi6.M0(2131743695, null));
        this.x.setOnClickListener(new ey5(this, context, (byte) 7));
        this.d.setCallback(new cc6(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = io4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, hi6.G(1, "Hours", new Object[0]), hi6.G(1, "Days", new Object[0]), hi6.G(1, "Weeks", new Object[0]), hi6.M0(2131747848, null));
        gc6Var.addView(this.x, h3f.o(-1, 50));
        mvb mvbVar = new mvb(12, this.resourceProvider, context);
        this.E = mvbVar;
        mvbVar.setText(hi6.M0(2131743696, null));
        gc6Var.addView(this.E);
        vl5 vl5Var2 = new vl5(context);
        this.F = vl5Var2;
        vl5Var2.setText(hi6.M0(2131748698, null));
        gc6Var.addView(this.F);
        pwa pwaVar2 = new pwa(context, null);
        this.c = pwaVar2;
        pwaVar2.setCallback(new cc6(this, b3));
        d0();
        gc6Var.addView(this.c);
        hc6 hc6Var = new hc6(context, (byte) 0);
        this.G = hc6Var;
        hc6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(hi6.M0(2131743178, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new ic6(this, (byte) 0));
        gc6Var.addView(this.G, h3f.o(-1, 50));
        mvb mvbVar2 = new mvb(12, this.resourceProvider, context);
        this.H = mvbVar2;
        mvbVar2.setText(hi6.M0(2131743179, null));
        gc6Var.addView(this.H);
        lj7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!bf2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        jc6 jc6Var = new jc6(context);
        this.f = jc6Var;
        int i2 = cyb.X5;
        ezb.h(i2, null, jc6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(hi6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        gc6Var.addView(this.f, h3f.o(-1, 56));
        mvb mvbVar3 = new mvb(12, this.resourceProvider, context);
        this.h = mvbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(hi6.M0(2131754166, null));
        } else {
            mvbVar3.setText(hi6.M0(2131754187, null));
        }
        gc6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = lj7.s1(this.currentAccount).N0(j);
            if ((this.e == null && bf2.V(lj7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                avb avbVar = new avb(context);
                this.n = avbVar;
                ezb.h(i2, null, avbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(hi6.M0(2131745799, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new ey5(this, new Runnable[1], (byte) 8));
                gc6Var.addView(this.n, h3f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                ezb.X(this.s, cyb.u6, null);
                kc6 kc6Var = new kc6(this, context, hi6.M0(getConnectionsManager().isTestBackend() ? 2131745793 : 2131745794, null), this.resourceProvider);
                this.r = kc6Var;
                kc6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                ezb.h(i2, getResourceProvider(), this.r);
                kc6 kc6Var2 = this.r;
                kc6Var2.getClass();
                kc6Var2.d(new e92(kc6Var2, b));
                this.r.addView(this.s, h3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                kc6 kc6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                kc6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(kc6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                kc6Var3.addView(imageView, h3f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                yw3 yw3Var = kc6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yw3Var.getLayoutParams();
                layoutParams.leftMargin = bm.M(24.0f);
                yw3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(bm.M(-1.0f));
                imageView.setTranslationX(bm.M(1.0f));
                gc6Var.addView(this.r, h3f.o(-1, 48));
                this.r.setVisibility(8);
                mvb mvbVar4 = new mvb(12, this.resourceProvider, context);
                this.w = mvbVar4;
                if (this.e != null) {
                    mvbVar4.setText(hi6.M0(2131745797, null));
                } else {
                    mvbVar4.setText(bm.a4(hi6.M0(2131745798, null), new fc6(this, (byte) 0)));
                }
                gc6Var.addView(this.w, h3f.o(-1, -2));
                hc6 hc6Var2 = new hc6(context, (byte) 1);
                this.L = hc6Var2;
                hc6Var2.addTextChangedListener(new ic6(this, (byte) 1));
                this.L.setCursorVisible(false);
                this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.L.setGravity(16);
                this.L.setHint(hi6.M0(2131748614, null));
                hc6 hc6Var3 = this.L;
                int i3 = cyb.s6;
                ezb.D(hc6Var3, i3, null);
                this.L.setLines(1);
                this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                this.L.setSingleLine();
                hc6 hc6Var4 = this.L;
                int i4 = cyb.A6;
                ezb.X(hc6Var4, i4, null);
                this.L.setTextSize(1, 16.0f);
                gc6Var.addView(this.L, h3f.o(-1, 50));
                mvb mvbVar5 = new mvb(12, this.resourceProvider, context);
                this.M = mvbVar5;
                mvbVar5.setText(hi6.M0(2131748615, null));
                gc6Var.addView(this.M);
                if (z) {
                    uwb uwbVar = new uwb(context);
                    this.J = uwbVar;
                    ezb.h(i2, null, uwbVar);
                    this.J.b(hi6.M0(2131745662, null), false);
                    ezb.X(this.J.getTextView(), cyb.j7, null);
                    this.J.setOnClickListener(new qg5(this, (byte) 21));
                    gc6Var.addView(this.J);
                }
                ka1Var.addView(this.K, h3f.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.I = frameLayout;
                ezb.h(cyb.U6, getResourceProvider(), frameLayout);
                new d46(ka1Var, false, new jn0((byte) 16));
                ka1Var.addView(this.I, h3f.e(-1, -2, 80));
                ezb.h(i2, null, this.y);
                ezb.h(i2, null, this.d);
                ezb.h(i2, null, this.x);
                ezb.h(i2, null, this.F);
                ezb.h(i2, null, this.c);
                ezb.h(i2, null, this.G);
                ezb.h(i2, null, this.L);
                ezb.X(this.G, i4, null);
                ezb.D(this.G, i3, null);
                ezb.X(this.x, i4, null);
                ezb.D(this.x, i3, null);
                this.G.setCursorVisible(false);
                e0(this.e);
                ka1Var.setClipChildren(false);
                this.K.setClipChildren(false);
                gc6Var.setClipChildren(false);
                return ka1Var;
            }
        }
        f = -1.0f;
        hc6 hc6Var22 = new hc6(context, (byte) 1);
        this.L = hc6Var22;
        hc6Var22.addTextChangedListener(new ic6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(hi6.M0(2131748614, null));
        hc6 hc6Var32 = this.L;
        int i32 = cyb.s6;
        ezb.D(hc6Var32, i32, null);
        this.L.setLines(1);
        this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.L.setSingleLine();
        hc6 hc6Var42 = this.L;
        int i42 = cyb.A6;
        ezb.X(hc6Var42, i42, null);
        this.L.setTextSize(1, 16.0f);
        gc6Var.addView(this.L, h3f.o(-1, 50));
        mvb mvbVar52 = new mvb(12, this.resourceProvider, context);
        this.M = mvbVar52;
        mvbVar52.setText(hi6.M0(2131748615, null));
        gc6Var.addView(this.M);
        if (z) {
        }
        ka1Var.addView(this.K, h3f.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        ezb.h(cyb.U6, getResourceProvider(), frameLayout2);
        new d46(ka1Var, false, new jn0((byte) 16));
        ka1Var.addView(this.I, h3f.e(-1, -2, 80));
        ezb.h(i2, null, this.y);
        ezb.h(i2, null, this.d);
        ezb.h(i2, null, this.x);
        ezb.h(i2, null, this.F);
        ezb.h(i2, null, this.c);
        ezb.h(i2, null, this.G);
        ezb.h(i2, null, this.L);
        ezb.X(this.G, i42, null);
        ezb.D(this.G, i32, null);
        ezb.X(this.x, i42, null);
        ezb.D(this.x, i32, null);
        this.G.setCursorVisible(false);
        e0(this.e);
        ka1Var.setClipChildren(false);
        this.K.setClipChildren(false);
        gc6Var.setClipChildren(false);
        return ka1Var;
    }

    public final void d0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", hi6.M0(2131747848, null));
                return;
            }
            i = io4.g(iArr[i], i, 1, arrayList);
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
        jc6 jc6Var = this.f;
        if (jc6Var != null) {
            ezb.h(cyb.X5, null, jc6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        f0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            qy3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        avb avbVar = this.n;
        if (avbVar != null) {
            avbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            jc6 jc6Var2 = this.f;
            if (jc6Var2 != null) {
                jc6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            mvb mvbVar = this.h;
            if (mvbVar != null) {
                mvbVar.setText(hi6.M0(2131754186, null));
            }
        }
        kc6 kc6Var = this.r;
        if (kc6Var != null) {
            kc6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
    public final j7a getScrollViewForSimpleGlass() {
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
