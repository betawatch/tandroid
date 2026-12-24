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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cj6 extends e {
    public s5c H;
    public xr5 I;
    public xi6 J;
    public s5c K;
    public FrameLayout L;
    public b7c M;
    public sga N;
    public xi6 O;
    public s5c P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public bj6 W;
    public ef X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public l6b c;
    public l6b d;
    public TLRPC.TL_chatInviteExported e;
    public zi6 f;
    public s5c h;
    public g5c n;
    public aj6 r;
    public TextView s;
    public s5c w;
    public TextView x;
    public xr5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public cj6(int i, long j) {
        super(null);
        this.Q = -3;
        this.S = new ArrayList();
        this.T = new int[]{3600, 86400, 604800};
        this.U = new ArrayList();
        this.V = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.zi));
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.F6));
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
            this.simpleActionBar.setTitle(xo6.M0(2131747903, null));
        } else if (z) {
            this.simpleActionBar.setTitle(xo6.M0(2131751200, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, b2));
        this.simpleActionBar.D(1, xo6.M0(!z ? 2131751676 : 2131745505, null), null, null);
        wi6 wi6Var = new wi6(this, context);
        sga sgaVar = new sga(context, wi6Var, this.resourceProvider, true);
        this.N = sgaVar;
        sgaVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        ac1 ac1Var = new ac1((byte) 4, context, this);
        this.fragmentView = ac1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        m93 m93Var = m93.h;
        layoutTransition.setInterpolator(2, m93Var);
        layoutTransition.setInterpolator(0, m93Var);
        layoutTransition.setInterpolator(4, m93Var);
        layoutTransition.setInterpolator(1, m93Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, m93Var);
        wi6Var.setLayoutTransition(layoutTransition);
        wi6Var.setOrientation(1);
        wi6Var.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(91.0f));
        this.N.addView(wi6Var);
        xr5 xr5Var = new xr5(context);
        this.y = xr5Var;
        xr5Var.setText(xo6.M0(2131748618, null));
        wi6Var.addView(this.y);
        l6b l6bVar = new l6b(context, null);
        this.d = l6bVar;
        wi6Var.addView(l6bVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(xo6.M0(2131743585, null));
        this.x.setOnClickListener(new r46(this, context, (byte) 7));
        this.d.setCallback(new si6(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = yz6.e(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, xo6.G(1, "Hours", new Object[0]), xo6.G(1, "Days", new Object[0]), xo6.G(1, "Weeks", new Object[0]), xo6.M0(2131747768, null));
        wi6Var.addView(this.x, mgf.o(-1, 50));
        s5c s5cVar = new s5c(12, this.resourceProvider, context);
        this.H = s5cVar;
        s5cVar.setText(xo6.M0(2131743586, null));
        wi6Var.addView(this.H);
        xr5 xr5Var2 = new xr5(context);
        this.I = xr5Var2;
        xr5Var2.setText(xo6.M0(2131748616, null));
        wi6Var.addView(this.I);
        l6b l6bVar2 = new l6b(context, null);
        this.c = l6bVar2;
        l6bVar2.setCallback(new si6(this, b3));
        j0();
        wi6Var.addView(this.c);
        xi6 xi6Var = new xi6(context, (byte) 0);
        this.J = xi6Var;
        xi6Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(xo6.M0(2131743066, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new yi6(this, (byte) 0));
        wi6Var.addView(this.J, mgf.o(-1, 50));
        s5c s5cVar2 = new s5c(12, this.resourceProvider, context);
        this.K = s5cVar2;
        s5cVar2.setText(xo6.M0(2131743067, null));
        wi6Var.addView(this.K);
        pq7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        boolean z2 = (!hh2.t0(N0) || N0.join_request || N0.join_to_send) ? false : true;
        zi6 zi6Var = new zi6(context);
        this.f = zi6Var;
        int i2 = l8c.X5;
        n9c.h(i2, null, zi6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(xo6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        wi6Var.addView(this.f, mgf.o(-1, 56));
        s5c s5cVar3 = new s5c(12, this.resourceProvider, context);
        this.h = s5cVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(xo6.M0(2131754134, null));
        } else {
            s5cVar3.setText(xo6.M0(2131754155, null));
        }
        wi6Var.addView(this.h);
        if (N0 == null || N0.username == null) {
            TLRPC.ChatFull O0 = pq7.v1(this.currentAccount).O0(j);
            if ((this.e == null && hh2.V(pq7.v1(this.currentAccount).N0(Long.valueOf(j))) && O0 != null && O0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                g5c g5cVar = new g5c(context);
                this.n = g5cVar;
                n9c.h(i2, null, g5cVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(xo6.M0(2131745718, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new r46(this, new Runnable[1], (byte) 8));
                wi6Var.addView(this.n, mgf.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                n9c.X(this.s, l8c.u6, null);
                aj6 aj6Var = new aj6(this, context, xo6.M0(getConnectionsManager().isTestBackend() ? 2131745712 : 2131745713, null), this.resourceProvider);
                this.r = aj6Var;
                aj6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                n9c.h(i2, getResourceProvider(), this.r);
                aj6 aj6Var2 = this.r;
                aj6Var2.getClass();
                aj6Var2.d(new eb2(aj6Var2, b));
                this.r.addView(this.s, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                aj6 aj6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                aj6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(aj6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                aj6Var3.addView(imageView, mgf.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                u04 u04Var = aj6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u04Var.getLayoutParams();
                layoutParams.leftMargin = cn.M(24.0f);
                u04Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(cn.M(-1.0f));
                imageView.setTranslationX(cn.M(1.0f));
                wi6Var.addView(this.r, mgf.o(-1, 48));
                this.r.setVisibility(8);
                s5c s5cVar4 = new s5c(12, this.resourceProvider, context);
                this.w = s5cVar4;
                if (this.e != null) {
                    s5cVar4.setText(xo6.M0(2131745716, null));
                } else {
                    s5cVar4.setText(cn.c4(xo6.M0(2131745717, null), new vi6(this, (byte) 0)));
                }
                wi6Var.addView(this.w, mgf.o(-1, -2));
                xi6 xi6Var2 = new xi6(context, (byte) 1);
                this.O = xi6Var2;
                xi6Var2.addTextChangedListener(new yi6(this, (byte) 1));
                this.O.setCursorVisible(false);
                this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.O.setGravity(16);
                this.O.setHint(xo6.M0(2131748532, null));
                xi6 xi6Var3 = this.O;
                int i3 = l8c.s6;
                n9c.D(xi6Var3, i3, null);
                this.O.setLines(1);
                this.O.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                this.O.setSingleLine();
                xi6 xi6Var4 = this.O;
                int i4 = l8c.A6;
                n9c.X(xi6Var4, i4, null);
                this.O.setTextSize(1, 16.0f);
                wi6Var.addView(this.O, mgf.o(-1, 50));
                s5c s5cVar5 = new s5c(12, this.resourceProvider, context);
                this.P = s5cVar5;
                s5cVar5.setText(xo6.M0(2131748533, null));
                wi6Var.addView(this.P);
                if (z) {
                    b7c b7cVar = new b7c(context);
                    this.M = b7cVar;
                    n9c.h(i2, null, b7cVar);
                    this.M.b(xo6.M0(2131745581, null), false);
                    n9c.X(this.M.getTextView(), l8c.j7, null);
                    this.M.setOnClickListener(new e95(this, (byte) 23));
                    wi6Var.addView(this.M);
                }
                ac1Var.addView(this.N, mgf.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                n9c.h(l8c.U6, getResourceProvider(), frameLayout);
                new sa6(ac1Var, false, new ap0((byte) 16));
                ac1Var.addView(this.L, mgf.e(-1, -2, 80));
                n9c.h(i2, null, this.y);
                n9c.h(i2, null, this.d);
                n9c.h(i2, null, this.x);
                n9c.h(i2, null, this.I);
                n9c.h(i2, null, this.c);
                n9c.h(i2, null, this.J);
                n9c.h(i2, null, this.O);
                n9c.X(this.J, i4, null);
                n9c.D(this.J, i3, null);
                n9c.X(this.x, i4, null);
                n9c.D(this.x, i3, null);
                this.J.setCursorVisible(false);
                k0(this.e);
                ac1Var.setClipChildren(false);
                this.N.setClipChildren(false);
                wi6Var.setClipChildren(false);
                return ac1Var;
            }
        }
        f = -1.0f;
        xi6 xi6Var22 = new xi6(context, (byte) 1);
        this.O = xi6Var22;
        xi6Var22.addTextChangedListener(new yi6(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(xo6.M0(2131748532, null));
        xi6 xi6Var32 = this.O;
        int i32 = l8c.s6;
        n9c.D(xi6Var32, i32, null);
        this.O.setLines(1);
        this.O.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.O.setSingleLine();
        xi6 xi6Var42 = this.O;
        int i42 = l8c.A6;
        n9c.X(xi6Var42, i42, null);
        this.O.setTextSize(1, 16.0f);
        wi6Var.addView(this.O, mgf.o(-1, 50));
        s5c s5cVar52 = new s5c(12, this.resourceProvider, context);
        this.P = s5cVar52;
        s5cVar52.setText(xo6.M0(2131748533, null));
        wi6Var.addView(this.P);
        if (z) {
        }
        ac1Var.addView(this.N, mgf.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        n9c.h(l8c.U6, getResourceProvider(), frameLayout2);
        new sa6(ac1Var, false, new ap0((byte) 16));
        ac1Var.addView(this.L, mgf.e(-1, -2, 80));
        n9c.h(i2, null, this.y);
        n9c.h(i2, null, this.d);
        n9c.h(i2, null, this.x);
        n9c.h(i2, null, this.I);
        n9c.h(i2, null, this.c);
        n9c.h(i2, null, this.J);
        n9c.h(i2, null, this.O);
        n9c.X(this.J, i42, null);
        n9c.D(this.J, i32, null);
        n9c.X(this.x, i42, null);
        n9c.D(this.x, i32, null);
        this.J.setCursorVisible(false);
        k0(this.e);
        ac1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        wi6Var.setClipChildren(false);
        return ac1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final sga getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(xo6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.T;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = yz6.e(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = xo6.M0(2131747768, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = xo6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = xo6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = xo6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = xo6.M0(2131748167, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = xo6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = xo6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    public final void i0(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.V;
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
            i3 = yz6.e(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = xo6.M0(2131747768, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.V;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", xo6.M0(2131747768, null));
                return;
            }
            i = yz6.e(iArr[i], i, 1, arrayList);
        }
    }

    public final void k0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.e = tL_chatInviteExported;
        if (this.fragmentView == null || tL_chatInviteExported == null) {
            return;
        }
        int i = tL_chatInviteExported.expire_date;
        if (i > 0) {
            h0(i);
            this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.Z = 0;
        }
        int i2 = tL_chatInviteExported.usage_limit;
        if (i2 > 0) {
            i0(i2);
            this.J.setText(Integer.toString(tL_chatInviteExported.usage_limit));
        }
        zi6 zi6Var = this.f;
        if (zi6Var != null) {
            n9c.h(l8c.X5, null, zi6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        l0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            u24.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        g5c g5cVar = this.n;
        if (g5cVar != null) {
            g5cVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            zi6 zi6Var2 = this.f;
            if (zi6Var2 != null) {
                zi6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            s5c s5cVar = this.h;
            if (s5cVar != null) {
                s5cVar.setText(xo6.M0(2131754154, null));
            }
        }
        aj6 aj6Var = this.r;
        if (aj6Var != null) {
            aj6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
            this.r.d.setClickable(false);
            this.r.d.setFocusable(false);
            this.r.d.setFocusableInTouchMode(false);
            this.r.d.setLongClickable(false);
        }
    }

    public final void l0(boolean z) {
        this.I.setVisibility(z ? 0 : 8);
        this.c.setVisibility(z ? 0 : 8);
        this.J.setVisibility(z ? 0 : 8);
        this.K.setVisibility(z ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
