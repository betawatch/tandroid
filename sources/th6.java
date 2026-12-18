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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class th6 extends e {
    public r3c H;
    public qq5 I;
    public oh6 J;
    public r3c K;
    public FrameLayout L;
    public z4c M;
    public cfa N;
    public oh6 O;
    public r3c P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public sh6 W;
    public ee X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public o4b c;
    public o4b d;
    public TLRPC.TL_chatInviteExported e;
    public qh6 f;
    public r3c h;
    public f3c n;
    public rh6 r;
    public TextView s;
    public r3c w;
    public TextView x;
    public qq5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public th6(int i, long j) {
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
        hashSet.add(Integer.valueOf(j6c.zi));
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.F6));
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
            this.simpleActionBar.setTitle(on6.M0(2131747947, null));
        } else if (z) {
            this.simpleActionBar.setTitle(on6.M0(2131751236, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, b2));
        this.simpleActionBar.B(1, on6.M0(!z ? 2131751712 : 2131745550, null), null, null);
        nh6 nh6Var = new nh6(this, context);
        cfa cfaVar = new cfa(context, nh6Var, this.resourceProvider, true);
        this.N = cfaVar;
        cfaVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        bb1 bb1Var = new bb1((byte) 4, context, this);
        this.fragmentView = bb1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        i83 i83Var = i83.h;
        layoutTransition.setInterpolator(2, i83Var);
        layoutTransition.setInterpolator(0, i83Var);
        layoutTransition.setInterpolator(4, i83Var);
        layoutTransition.setInterpolator(1, i83Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, i83Var);
        nh6Var.setLayoutTransition(layoutTransition);
        nh6Var.setOrientation(1);
        nh6Var.setPadding(cm.M(12.0f), cm.M(4.0f), cm.M(12.0f), cm.M(91.0f));
        this.N.addView(nh6Var);
        qq5 qq5Var = new qq5(context);
        this.y = qq5Var;
        qq5Var.setText(on6.M0(2131748664, null));
        nh6Var.addView(this.y);
        o4b o4bVar = new o4b(context, null);
        this.d = o4bVar;
        nh6Var.addView(o4bVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(on6.M0(2131743659, null));
        this.x.setOnClickListener(new k36(this, context, (byte) 7));
        this.d.setCallback(new jh6(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = ny6.e(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, on6.G(1, "Hours", new Object[0]), on6.G(1, "Days", new Object[0]), on6.G(1, "Weeks", new Object[0]), on6.M0(2131747812, null));
        nh6Var.addView(this.x, zdf.o(-1, 50));
        r3c r3cVar = new r3c(12, this.resourceProvider, context);
        this.H = r3cVar;
        r3cVar.setText(on6.M0(2131743660, null));
        nh6Var.addView(this.H);
        qq5 qq5Var2 = new qq5(context);
        this.I = qq5Var2;
        qq5Var2.setText(on6.M0(2131748662, null));
        nh6Var.addView(this.I);
        o4b o4bVar2 = new o4b(context, null);
        this.c = o4bVar2;
        o4bVar2.setCallback(new jh6(this, b3));
        j0();
        nh6Var.addView(this.c);
        oh6 oh6Var = new oh6(context, (byte) 0);
        this.J = oh6Var;
        oh6Var.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(on6.M0(2131743142, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new ph6(this, (byte) 0));
        nh6Var.addView(this.J, zdf.o(-1, 50));
        r3c r3cVar2 = new r3c(12, this.resourceProvider, context);
        this.K = r3cVar2;
        r3cVar2.setText(on6.M0(2131743143, null));
        nh6Var.addView(this.K);
        ep7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!dg2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        qh6 qh6Var = new qh6(context);
        this.f = qh6Var;
        int i2 = j6c.X5;
        m7c.h(i2, null, qh6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(on6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        nh6Var.addView(this.f, zdf.o(-1, 56));
        r3c r3cVar3 = new r3c(12, this.resourceProvider, context);
        this.h = r3cVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(on6.M0(2131754166, null));
        } else {
            r3cVar3.setText(on6.M0(2131754187, null));
        }
        nh6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = ep7.s1(this.currentAccount).N0(j);
            if ((this.e == null && dg2.V(ep7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                f3c f3cVar = new f3c(context);
                this.n = f3cVar;
                m7c.h(i2, null, f3cVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(on6.M0(2131745763, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new k36(this, new Runnable[1], (byte) 8));
                nh6Var.addView(this.n, zdf.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                m7c.X(this.s, j6c.u6, null);
                rh6 rh6Var = new rh6(this, context, on6.M0(getConnectionsManager().isTestBackend() ? 2131745757 : 2131745758, null), this.resourceProvider);
                this.r = rh6Var;
                rh6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                m7c.h(i2, getResourceProvider(), this.r);
                rh6 rh6Var2 = this.r;
                rh6Var2.getClass();
                rh6Var2.d(new ha2(rh6Var2, b));
                this.r.addView(this.s, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                rh6 rh6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                rh6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(rh6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                rh6Var3.addView(imageView, zdf.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                mz3 mz3Var = rh6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mz3Var.getLayoutParams();
                layoutParams.leftMargin = cm.M(24.0f);
                mz3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(cm.M(-1.0f));
                imageView.setTranslationX(cm.M(1.0f));
                nh6Var.addView(this.r, zdf.o(-1, 48));
                this.r.setVisibility(8);
                r3c r3cVar4 = new r3c(12, this.resourceProvider, context);
                this.w = r3cVar4;
                if (this.e != null) {
                    r3cVar4.setText(on6.M0(2131745761, null));
                } else {
                    r3cVar4.setText(cm.a4(on6.M0(2131745762, null), new mh6(this, (byte) 0)));
                }
                nh6Var.addView(this.w, zdf.o(-1, -2));
                oh6 oh6Var2 = new oh6(context, (byte) 1);
                this.O = oh6Var2;
                oh6Var2.addTextChangedListener(new ph6(this, (byte) 1));
                this.O.setCursorVisible(false);
                this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.O.setGravity(16);
                this.O.setHint(on6.M0(2131748578, null));
                oh6 oh6Var3 = this.O;
                int i3 = j6c.s6;
                m7c.D(oh6Var3, i3, null);
                this.O.setLines(1);
                this.O.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
                this.O.setSingleLine();
                oh6 oh6Var4 = this.O;
                int i4 = j6c.A6;
                m7c.X(oh6Var4, i4, null);
                this.O.setTextSize(1, 16.0f);
                nh6Var.addView(this.O, zdf.o(-1, 50));
                r3c r3cVar5 = new r3c(12, this.resourceProvider, context);
                this.P = r3cVar5;
                r3cVar5.setText(on6.M0(2131748579, null));
                nh6Var.addView(this.P);
                if (z) {
                    z4c z4cVar = new z4c(context);
                    this.M = z4cVar;
                    m7c.h(i2, null, z4cVar);
                    this.M.b(on6.M0(2131745626, null), false);
                    m7c.X(this.M.getTextView(), j6c.j7, null);
                    this.M.setOnClickListener(new ck5(this, (byte) 22));
                    nh6Var.addView(this.M);
                }
                bb1Var.addView(this.N, zdf.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                m7c.h(j6c.U6, getResourceProvider(), frameLayout);
                new k96(bb1Var, false, new ao0((byte) 16));
                bb1Var.addView(this.L, zdf.e(-1, -2, 80));
                m7c.h(i2, null, this.y);
                m7c.h(i2, null, this.d);
                m7c.h(i2, null, this.x);
                m7c.h(i2, null, this.I);
                m7c.h(i2, null, this.c);
                m7c.h(i2, null, this.J);
                m7c.h(i2, null, this.O);
                m7c.X(this.J, i4, null);
                m7c.D(this.J, i3, null);
                m7c.X(this.x, i4, null);
                m7c.D(this.x, i3, null);
                this.J.setCursorVisible(false);
                k0(this.e);
                bb1Var.setClipChildren(false);
                this.N.setClipChildren(false);
                nh6Var.setClipChildren(false);
                return bb1Var;
            }
        }
        f = -1.0f;
        oh6 oh6Var22 = new oh6(context, (byte) 1);
        this.O = oh6Var22;
        oh6Var22.addTextChangedListener(new ph6(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(on6.M0(2131748578, null));
        oh6 oh6Var32 = this.O;
        int i32 = j6c.s6;
        m7c.D(oh6Var32, i32, null);
        this.O.setLines(1);
        this.O.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
        this.O.setSingleLine();
        oh6 oh6Var42 = this.O;
        int i42 = j6c.A6;
        m7c.X(oh6Var42, i42, null);
        this.O.setTextSize(1, 16.0f);
        nh6Var.addView(this.O, zdf.o(-1, 50));
        r3c r3cVar52 = new r3c(12, this.resourceProvider, context);
        this.P = r3cVar52;
        r3cVar52.setText(on6.M0(2131748579, null));
        nh6Var.addView(this.P);
        if (z) {
        }
        bb1Var.addView(this.N, zdf.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        m7c.h(j6c.U6, getResourceProvider(), frameLayout2);
        new k96(bb1Var, false, new ao0((byte) 16));
        bb1Var.addView(this.L, zdf.e(-1, -2, 80));
        m7c.h(i2, null, this.y);
        m7c.h(i2, null, this.d);
        m7c.h(i2, null, this.x);
        m7c.h(i2, null, this.I);
        m7c.h(i2, null, this.c);
        m7c.h(i2, null, this.J);
        m7c.h(i2, null, this.O);
        m7c.X(this.J, i42, null);
        m7c.D(this.J, i32, null);
        m7c.X(this.x, i42, null);
        m7c.D(this.x, i32, null);
        this.J.setCursorVisible(false);
        k0(this.e);
        bb1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        nh6Var.setClipChildren(false);
        return bb1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cfa getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(on6.s(j, false));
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
            i2 = ny6.e(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = on6.M0(2131747812, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = on6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = on6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = on6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = on6.M0(2131748213, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = on6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = on6.D0().B0().format(1000 * j);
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
            i3 = ny6.e(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = on6.M0(2131747812, null);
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
                this.c.b(3, null, "1", "10", "100", on6.M0(2131747812, null));
                return;
            }
            i = ny6.e(iArr[i], i, 1, arrayList);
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
        qh6 qh6Var = this.f;
        if (qh6Var != null) {
            m7c.h(j6c.X5, null, qh6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        l0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            m14.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        f3c f3cVar = this.n;
        if (f3cVar != null) {
            f3cVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            qh6 qh6Var2 = this.f;
            if (qh6Var2 != null) {
                qh6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            r3c r3cVar = this.h;
            if (r3cVar != null) {
                r3cVar.setText(on6.M0(2131754186, null));
            }
        }
        rh6 rh6Var = this.r;
        if (rh6Var != null) {
            rh6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
