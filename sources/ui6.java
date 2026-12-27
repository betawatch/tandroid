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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ui6 extends e {
    public ond H;
    public mr5 I;
    public pi6 J;
    public ond K;
    public FrameLayout L;
    public wod M;
    public mfa N;
    public pi6 O;
    public ond P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public ti6 W;
    public df X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public f5b c;
    public f5b d;
    public TLRPC.TL_chatInviteExported e;
    public ri6 f;
    public ond h;
    public cnd n;
    public si6 r;
    public TextView s;
    public ond w;
    public TextView x;
    public mr5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ui6(int i, long j) {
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
        hashSet.add(Integer.valueOf(fqd.zi));
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.F6));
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
            this.simpleActionBar.setTitle(oo6.M0(2131747906, null));
        } else if (z) {
            this.simpleActionBar.setTitle(oo6.M0(2131751200, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, b2));
        this.simpleActionBar.D(1, oo6.M0(!z ? 2131751676 : 2131745508, null), null, null);
        oi6 oi6Var = new oi6(this, context);
        mfa mfaVar = new mfa(context, oi6Var, this.resourceProvider, true);
        this.N = mfaVar;
        mfaVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        tb1 tb1Var = new tb1((byte) 4, context, this);
        this.fragmentView = tb1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        c93 c93Var = c93.h;
        layoutTransition.setInterpolator(2, c93Var);
        layoutTransition.setInterpolator(0, c93Var);
        layoutTransition.setInterpolator(4, c93Var);
        layoutTransition.setInterpolator(1, c93Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, c93Var);
        oi6Var.setLayoutTransition(layoutTransition);
        oi6Var.setOrientation(1);
        oi6Var.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(91.0f));
        this.N.addView(oi6Var);
        mr5 mr5Var = new mr5(context);
        this.y = mr5Var;
        mr5Var.setText(oo6.M0(2131748621, null));
        oi6Var.addView(this.y);
        f5b f5bVar = new f5b(context, null);
        this.d = f5bVar;
        oi6Var.addView(f5bVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(oo6.M0(2131743588, null));
        this.x.setOnClickListener(new h46(this, context, (byte) 7));
        this.d.setCallback(new ki6(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = cz6.f(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, oo6.G(1, "Hours", new Object[0]), oo6.G(1, "Days", new Object[0]), oo6.G(1, "Weeks", new Object[0]), oo6.M0(2131747771, null));
        oi6Var.addView(this.x, hyg.o(-1, 50));
        ond ondVar = new ond(12, this.resourceProvider, context);
        this.H = ondVar;
        ondVar.setText(oo6.M0(2131743589, null));
        oi6Var.addView(this.H);
        mr5 mr5Var2 = new mr5(context);
        this.I = mr5Var2;
        mr5Var2.setText(oo6.M0(2131748619, null));
        oi6Var.addView(this.I);
        f5b f5bVar2 = new f5b(context, null);
        this.c = f5bVar2;
        f5bVar2.setCallback(new ki6(this, b3));
        k0();
        oi6Var.addView(this.c);
        pi6 pi6Var = new pi6(context, (byte) 0);
        this.J = pi6Var;
        pi6Var.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(oo6.M0(2131743069, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new qi6(this, (byte) 0));
        oi6Var.addView(this.J, hyg.o(-1, 50));
        ond ondVar2 = new ond(12, this.resourceProvider, context);
        this.K = ondVar2;
        ondVar2.setText(oo6.M0(2131743070, null));
        oi6Var.addView(this.K);
        wp7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        boolean z2 = (!xg2.t0(O0) || O0.join_request || O0.join_to_send) ? false : true;
        ri6 ri6Var = new ri6(context);
        this.f = ri6Var;
        int i2 = fqd.X5;
        hrd.h(i2, null, ri6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(oo6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        oi6Var.addView(this.f, hyg.o(-1, 56));
        ond ondVar3 = new ond(12, this.resourceProvider, context);
        this.h = ondVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(oo6.M0(2131754134, null));
        } else {
            ondVar3.setText(oo6.M0(2131754155, null));
        }
        oi6Var.addView(this.h);
        if (O0 == null || O0.username == null) {
            TLRPC.ChatFull P0 = wp7.w1(this.currentAccount).P0(j);
            if ((this.e == null && xg2.V(wp7.w1(this.currentAccount).O0(Long.valueOf(j))) && P0 != null && P0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                cnd cndVar = new cnd(context);
                this.n = cndVar;
                hrd.h(i2, null, cndVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(oo6.M0(2131745721, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new h46(this, new Runnable[1], (byte) 8));
                oi6Var.addView(this.n, hyg.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                hrd.X(this.s, fqd.u6, null);
                si6 si6Var = new si6(this, context, oo6.M0(getConnectionsManager().isTestBackend() ? 2131745715 : 2131745716, null), this.resourceProvider);
                this.r = si6Var;
                si6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                hrd.h(i2, getResourceProvider(), this.r);
                si6 si6Var2 = this.r;
                si6Var2.getClass();
                si6Var2.d(new wa2(si6Var2, b));
                this.r.addView(this.s, hyg.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                si6 si6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                si6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(si6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                si6Var3.addView(imageView, hyg.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                o04 o04Var = si6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o04Var.getLayoutParams();
                layoutParams.leftMargin = an.M(24.0f);
                o04Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(an.M(-1.0f));
                imageView.setTranslationX(an.M(1.0f));
                oi6Var.addView(this.r, hyg.o(-1, 48));
                this.r.setVisibility(8);
                ond ondVar4 = new ond(12, this.resourceProvider, context);
                this.w = ondVar4;
                if (this.e != null) {
                    ondVar4.setText(oo6.M0(2131745719, null));
                } else {
                    ondVar4.setText(an.d4(oo6.M0(2131745720, null), new ni6(this, (byte) 0)));
                }
                oi6Var.addView(this.w, hyg.o(-1, -2));
                pi6 pi6Var2 = new pi6(context, (byte) 1);
                this.O = pi6Var2;
                pi6Var2.addTextChangedListener(new qi6(this, (byte) 1));
                this.O.setCursorVisible(false);
                this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.O.setGravity(16);
                this.O.setHint(oo6.M0(2131748535, null));
                pi6 pi6Var3 = this.O;
                int i3 = fqd.s6;
                hrd.D(pi6Var3, i3, null);
                this.O.setLines(1);
                this.O.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                this.O.setSingleLine();
                pi6 pi6Var4 = this.O;
                int i4 = fqd.A6;
                hrd.X(pi6Var4, i4, null);
                this.O.setTextSize(1, 16.0f);
                oi6Var.addView(this.O, hyg.o(-1, 50));
                ond ondVar5 = new ond(12, this.resourceProvider, context);
                this.P = ondVar5;
                ondVar5.setText(oo6.M0(2131748536, null));
                oi6Var.addView(this.P);
                if (z) {
                    wod wodVar = new wod(context);
                    this.M = wodVar;
                    hrd.h(i2, null, wodVar);
                    this.M.b(oo6.M0(2131745584, null), false);
                    hrd.X(this.M.getTextView(), fqd.j7, null);
                    this.M.setOnClickListener(new s75(this, (byte) 24));
                    oi6Var.addView(this.M);
                }
                tb1Var.addView(this.N, hyg.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                hrd.h(fqd.U6, getResourceProvider(), frameLayout);
                new ia6(tb1Var, false, new wo0((byte) 16));
                tb1Var.addView(this.L, hyg.e(-1, -2, 80));
                hrd.h(i2, null, this.y);
                hrd.h(i2, null, this.d);
                hrd.h(i2, null, this.x);
                hrd.h(i2, null, this.I);
                hrd.h(i2, null, this.c);
                hrd.h(i2, null, this.J);
                hrd.h(i2, null, this.O);
                hrd.X(this.J, i4, null);
                hrd.D(this.J, i3, null);
                hrd.X(this.x, i4, null);
                hrd.D(this.x, i3, null);
                this.J.setCursorVisible(false);
                l0(this.e);
                tb1Var.setClipChildren(false);
                this.N.setClipChildren(false);
                oi6Var.setClipChildren(false);
                return tb1Var;
            }
        }
        f = -1.0f;
        pi6 pi6Var22 = new pi6(context, (byte) 1);
        this.O = pi6Var22;
        pi6Var22.addTextChangedListener(new qi6(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(oo6.M0(2131748535, null));
        pi6 pi6Var32 = this.O;
        int i32 = fqd.s6;
        hrd.D(pi6Var32, i32, null);
        this.O.setLines(1);
        this.O.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.O.setSingleLine();
        pi6 pi6Var42 = this.O;
        int i42 = fqd.A6;
        hrd.X(pi6Var42, i42, null);
        this.O.setTextSize(1, 16.0f);
        oi6Var.addView(this.O, hyg.o(-1, 50));
        ond ondVar52 = new ond(12, this.resourceProvider, context);
        this.P = ondVar52;
        ondVar52.setText(oo6.M0(2131748536, null));
        oi6Var.addView(this.P);
        if (z) {
        }
        tb1Var.addView(this.N, hyg.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        hrd.h(fqd.U6, getResourceProvider(), frameLayout2);
        new ia6(tb1Var, false, new wo0((byte) 16));
        tb1Var.addView(this.L, hyg.e(-1, -2, 80));
        hrd.h(i2, null, this.y);
        hrd.h(i2, null, this.d);
        hrd.h(i2, null, this.x);
        hrd.h(i2, null, this.I);
        hrd.h(i2, null, this.c);
        hrd.h(i2, null, this.J);
        hrd.h(i2, null, this.O);
        hrd.X(this.J, i42, null);
        hrd.D(this.J, i32, null);
        hrd.X(this.x, i42, null);
        hrd.D(this.x, i32, null);
        this.J.setCursorVisible(false);
        l0(this.e);
        tb1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        oi6Var.setClipChildren(false);
        return tb1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mfa getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void i0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(oo6.s(j, false));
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
            i2 = cz6.f(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = oo6.M0(2131747771, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = oo6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = oo6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = oo6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = oo6.M0(2131748170, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = oo6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = oo6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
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
            i3 = cz6.f(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = oo6.M0(2131747771, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    public final void k0() {
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.V;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", oo6.M0(2131747771, null));
                return;
            }
            i = cz6.f(iArr[i], i, 1, arrayList);
        }
    }

    public final void l0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.e = tL_chatInviteExported;
        if (this.fragmentView == null || tL_chatInviteExported == null) {
            return;
        }
        int i = tL_chatInviteExported.expire_date;
        if (i > 0) {
            i0(i);
            this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.Z = 0;
        }
        int i2 = tL_chatInviteExported.usage_limit;
        if (i2 > 0) {
            j0(i2);
            this.J.setText(Integer.toString(tL_chatInviteExported.usage_limit));
        }
        ri6 ri6Var = this.f;
        if (ri6Var != null) {
            hrd.h(fqd.X5, null, ri6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        m0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            o24.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        cnd cndVar = this.n;
        if (cndVar != null) {
            cndVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            ri6 ri6Var2 = this.f;
            if (ri6Var2 != null) {
                ri6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            ond ondVar = this.h;
            if (ondVar != null) {
                ondVar.setText(oo6.M0(2131754154, null));
            }
        }
        si6 si6Var = this.r;
        if (si6Var != null) {
            si6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
            this.r.d.setClickable(false);
            this.r.d.setFocusable(false);
            this.r.d.setFocusableInTouchMode(false);
            this.r.d.setLongClickable(false);
        }
    }

    public final void m0(boolean z) {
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
