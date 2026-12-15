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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kc6 extends e {
    public fvb E;
    public tl5 F;
    public fc6 G;
    public fvb H;
    public FrameLayout I;
    public nwb J;
    public g7a K;
    public fc6 L;
    public fvb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public jc6 T;
    public de U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public mwa c;
    public mwa d;
    public TLRPC.TL_chatInviteExported e;
    public hc6 f;
    public fvb h;
    public tub n;
    public ic6 r;
    public TextView s;
    public fvb w;
    public TextView x;
    public tl5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public kc6(int i, long j) {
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
        hashSet.add(Integer.valueOf(vxb.zi));
        hashSet.add(Integer.valueOf(vxb.xi));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.F6));
    }

    public final void b0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(fi6.s(j, false));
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
            i2 = go4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = fi6.M0(2131747848, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = fi6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = fi6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = fi6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = fi6.M0(2131748249, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = fi6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = fi6.D0().B0().format(1000 * j);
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
            i3 = go4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = fi6.M0(2131747848, null);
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
            this.simpleActionBar.setTitle(fi6.M0(2131747983, null));
        } else if (z) {
            this.simpleActionBar.setTitle(fi6.M0(2131751236, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, b2));
        this.simpleActionBar.C(1, fi6.M0(!z ? 2131751712 : 2131745586, null), null, null);
        ec6 ec6Var = new ec6(this, context);
        g7a g7aVar = new g7a(context, ec6Var, this.resourceProvider, true);
        this.K = g7aVar;
        g7aVar.setDrawBackground(true);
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
        ec6Var.setLayoutTransition(layoutTransition);
        ec6Var.setOrientation(1);
        ec6Var.setPadding(bm.M(12.0f), bm.M(4.0f), bm.M(12.0f), bm.M(91.0f));
        this.K.addView(ec6Var);
        tl5 tl5Var = new tl5(context);
        this.y = tl5Var;
        tl5Var.setText(fi6.M0(2131748700, null));
        ec6Var.addView(this.y);
        mwa mwaVar = new mwa(context, null);
        this.d = mwaVar;
        ec6Var.addView(mwaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(fi6.M0(2131743695, null));
        this.x.setOnClickListener(new cy5(this, context, (byte) 7));
        this.d.setCallback(new ac6(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = go4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, fi6.G(1, "Hours", new Object[0]), fi6.G(1, "Days", new Object[0]), fi6.G(1, "Weeks", new Object[0]), fi6.M0(2131747848, null));
        ec6Var.addView(this.x, x2f.o(-1, 50));
        fvb fvbVar = new fvb(12, this.resourceProvider, context);
        this.E = fvbVar;
        fvbVar.setText(fi6.M0(2131743696, null));
        ec6Var.addView(this.E);
        tl5 tl5Var2 = new tl5(context);
        this.F = tl5Var2;
        tl5Var2.setText(fi6.M0(2131748698, null));
        ec6Var.addView(this.F);
        mwa mwaVar2 = new mwa(context, null);
        this.c = mwaVar2;
        mwaVar2.setCallback(new ac6(this, b3));
        d0();
        ec6Var.addView(this.c);
        fc6 fc6Var = new fc6(context, (byte) 0);
        this.G = fc6Var;
        fc6Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(fi6.M0(2131743178, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new gc6(this, (byte) 0));
        ec6Var.addView(this.G, x2f.o(-1, 50));
        fvb fvbVar2 = new fvb(12, this.resourceProvider, context);
        this.H = fvbVar2;
        fvbVar2.setText(fi6.M0(2131743179, null));
        ec6Var.addView(this.H);
        ij7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!bf2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        hc6 hc6Var = new hc6(context);
        this.f = hc6Var;
        int i2 = vxb.X5;
        xyb.h(i2, null, hc6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(fi6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        ec6Var.addView(this.f, x2f.o(-1, 56));
        fvb fvbVar3 = new fvb(12, this.resourceProvider, context);
        this.h = fvbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(fi6.M0(2131754166, null));
        } else {
            fvbVar3.setText(fi6.M0(2131754187, null));
        }
        ec6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = ij7.s1(this.currentAccount).N0(j);
            if ((this.e == null && bf2.V(ij7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                tub tubVar = new tub(context);
                this.n = tubVar;
                xyb.h(i2, null, tubVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(fi6.M0(2131745799, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new cy5(this, new Runnable[1], (byte) 8));
                ec6Var.addView(this.n, x2f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                xyb.X(this.s, vxb.u6, null);
                ic6 ic6Var = new ic6(this, context, fi6.M0(getConnectionsManager().isTestBackend() ? 2131745793 : 2131745794, null), this.resourceProvider);
                this.r = ic6Var;
                ic6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                xyb.h(i2, getResourceProvider(), this.r);
                ic6 ic6Var2 = this.r;
                ic6Var2.getClass();
                ic6Var2.d(new e92(ic6Var2, b));
                this.r.addView(this.s, x2f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                ic6 ic6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                ic6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(ic6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                ic6Var3.addView(imageView, x2f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                ww3 ww3Var = ic6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ww3Var.getLayoutParams();
                layoutParams.leftMargin = bm.M(24.0f);
                ww3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(bm.M(-1.0f));
                imageView.setTranslationX(bm.M(1.0f));
                ec6Var.addView(this.r, x2f.o(-1, 48));
                this.r.setVisibility(8);
                fvb fvbVar4 = new fvb(12, this.resourceProvider, context);
                this.w = fvbVar4;
                if (this.e != null) {
                    fvbVar4.setText(fi6.M0(2131745797, null));
                } else {
                    fvbVar4.setText(bm.a4(fi6.M0(2131745798, null), new dc6(this, (byte) 0)));
                }
                ec6Var.addView(this.w, x2f.o(-1, -2));
                fc6 fc6Var2 = new fc6(context, (byte) 1);
                this.L = fc6Var2;
                fc6Var2.addTextChangedListener(new gc6(this, (byte) 1));
                this.L.setCursorVisible(false);
                this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.L.setGravity(16);
                this.L.setHint(fi6.M0(2131748614, null));
                fc6 fc6Var3 = this.L;
                int i3 = vxb.s6;
                xyb.D(fc6Var3, i3, null);
                this.L.setLines(1);
                this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
                this.L.setSingleLine();
                fc6 fc6Var4 = this.L;
                int i4 = vxb.A6;
                xyb.X(fc6Var4, i4, null);
                this.L.setTextSize(1, 16.0f);
                ec6Var.addView(this.L, x2f.o(-1, 50));
                fvb fvbVar5 = new fvb(12, this.resourceProvider, context);
                this.M = fvbVar5;
                fvbVar5.setText(fi6.M0(2131748615, null));
                ec6Var.addView(this.M);
                if (z) {
                    nwb nwbVar = new nwb(context);
                    this.J = nwbVar;
                    xyb.h(i2, null, nwbVar);
                    this.J.b(fi6.M0(2131745662, null), false);
                    xyb.X(this.J.getTextView(), vxb.j7, null);
                    this.J.setOnClickListener(new og5(this, (byte) 21));
                    ec6Var.addView(this.J);
                }
                ka1Var.addView(this.K, x2f.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.I = frameLayout;
                xyb.h(vxb.U6, getResourceProvider(), frameLayout);
                new b46(ka1Var, false, new jn0((byte) 16));
                ka1Var.addView(this.I, x2f.e(-1, -2, 80));
                xyb.h(i2, null, this.y);
                xyb.h(i2, null, this.d);
                xyb.h(i2, null, this.x);
                xyb.h(i2, null, this.F);
                xyb.h(i2, null, this.c);
                xyb.h(i2, null, this.G);
                xyb.h(i2, null, this.L);
                xyb.X(this.G, i4, null);
                xyb.D(this.G, i3, null);
                xyb.X(this.x, i4, null);
                xyb.D(this.x, i3, null);
                this.G.setCursorVisible(false);
                e0(this.e);
                ka1Var.setClipChildren(false);
                this.K.setClipChildren(false);
                ec6Var.setClipChildren(false);
                return ka1Var;
            }
        }
        f = -1.0f;
        fc6 fc6Var22 = new fc6(context, (byte) 1);
        this.L = fc6Var22;
        fc6Var22.addTextChangedListener(new gc6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(fi6.M0(2131748614, null));
        fc6 fc6Var32 = this.L;
        int i32 = vxb.s6;
        xyb.D(fc6Var32, i32, null);
        this.L.setLines(1);
        this.L.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        this.L.setSingleLine();
        fc6 fc6Var42 = this.L;
        int i42 = vxb.A6;
        xyb.X(fc6Var42, i42, null);
        this.L.setTextSize(1, 16.0f);
        ec6Var.addView(this.L, x2f.o(-1, 50));
        fvb fvbVar52 = new fvb(12, this.resourceProvider, context);
        this.M = fvbVar52;
        fvbVar52.setText(fi6.M0(2131748615, null));
        ec6Var.addView(this.M);
        if (z) {
        }
        ka1Var.addView(this.K, x2f.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        xyb.h(vxb.U6, getResourceProvider(), frameLayout2);
        new b46(ka1Var, false, new jn0((byte) 16));
        ka1Var.addView(this.I, x2f.e(-1, -2, 80));
        xyb.h(i2, null, this.y);
        xyb.h(i2, null, this.d);
        xyb.h(i2, null, this.x);
        xyb.h(i2, null, this.F);
        xyb.h(i2, null, this.c);
        xyb.h(i2, null, this.G);
        xyb.h(i2, null, this.L);
        xyb.X(this.G, i42, null);
        xyb.D(this.G, i32, null);
        xyb.X(this.x, i42, null);
        xyb.D(this.x, i32, null);
        this.G.setCursorVisible(false);
        e0(this.e);
        ka1Var.setClipChildren(false);
        this.K.setClipChildren(false);
        ec6Var.setClipChildren(false);
        return ka1Var;
    }

    public final void d0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", fi6.M0(2131747848, null));
                return;
            }
            i = go4.g(iArr[i], i, 1, arrayList);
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
        hc6 hc6Var = this.f;
        if (hc6Var != null) {
            xyb.h(vxb.X5, null, hc6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        f0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            oy3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        tub tubVar = this.n;
        if (tubVar != null) {
            tubVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            hc6 hc6Var2 = this.f;
            if (hc6Var2 != null) {
                hc6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            fvb fvbVar = this.h;
            if (fvbVar != null) {
                fvbVar.setText(fi6.M0(2131754186, null));
            }
        }
        ic6 ic6Var = this.r;
        if (ic6Var != null) {
            ic6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
    public final g7a getScrollViewForSimpleGlass() {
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
