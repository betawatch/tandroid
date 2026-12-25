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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aj6 extends e {
    public m4c H;
    public tr5 I;
    public vi6 J;
    public m4c K;
    public FrameLayout L;
    public u5c M;
    public tfa N;
    public vi6 O;
    public m4c P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public zi6 W;
    public ef X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public m5b c;
    public m5b d;
    public TLRPC.TL_chatInviteExported e;
    public xi6 f;
    public m4c h;
    public a4c n;
    public yi6 r;
    public TextView s;
    public m4c w;
    public TextView x;
    public tr5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public aj6(int i, long j) {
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
        hashSet.add(Integer.valueOf(d7c.zi));
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.F6));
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
            this.simpleActionBar.setTitle(uo6.M0(2131747906, null));
        } else if (z) {
            this.simpleActionBar.setTitle(uo6.M0(2131751200, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, b2));
        this.simpleActionBar.E(1, uo6.M0(!z ? 2131751676 : 2131745508, null), null, null);
        ui6 ui6Var = new ui6(this, context);
        tfa tfaVar = new tfa(context, ui6Var, this.resourceProvider, true);
        this.N = tfaVar;
        tfaVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        yb1 yb1Var = new yb1((byte) 4, context, this);
        this.fragmentView = yb1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        k93 k93Var = k93.h;
        layoutTransition.setInterpolator(2, k93Var);
        layoutTransition.setInterpolator(0, k93Var);
        layoutTransition.setInterpolator(4, k93Var);
        layoutTransition.setInterpolator(1, k93Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, k93Var);
        ui6Var.setLayoutTransition(layoutTransition);
        ui6Var.setOrientation(1);
        ui6Var.setPadding(cn.M(12.0f), cn.M(4.0f), cn.M(12.0f), cn.M(91.0f));
        this.N.addView(ui6Var);
        tr5 tr5Var = new tr5(context);
        this.y = tr5Var;
        tr5Var.setText(uo6.M0(2131748621, null));
        ui6Var.addView(this.y);
        m5b m5bVar = new m5b(context, null);
        this.d = m5bVar;
        ui6Var.addView(m5bVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(uo6.M0(2131743588, null));
        this.x.setOnClickListener(new o46(this, context, (byte) 7));
        this.d.setCallback(new qi6(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = jz6.f(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, uo6.G(1, "Hours", new Object[0]), uo6.G(1, "Days", new Object[0]), uo6.G(1, "Weeks", new Object[0]), uo6.M0(2131747771, null));
        ui6Var.addView(this.x, eff.o(-1, 50));
        m4c m4cVar = new m4c(12, this.resourceProvider, context);
        this.H = m4cVar;
        m4cVar.setText(uo6.M0(2131743589, null));
        ui6Var.addView(this.H);
        tr5 tr5Var2 = new tr5(context);
        this.I = tr5Var2;
        tr5Var2.setText(uo6.M0(2131748619, null));
        ui6Var.addView(this.I);
        m5b m5bVar2 = new m5b(context, null);
        this.c = m5bVar2;
        m5bVar2.setCallback(new qi6(this, b3));
        j0();
        ui6Var.addView(this.c);
        vi6 vi6Var = new vi6(context, (byte) 0);
        this.J = vi6Var;
        vi6Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(uo6.M0(2131743069, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new wi6(this, (byte) 0));
        ui6Var.addView(this.J, eff.o(-1, 50));
        m4c m4cVar2 = new m4c(12, this.resourceProvider, context);
        this.K = m4cVar2;
        m4cVar2.setText(uo6.M0(2131743070, null));
        ui6Var.addView(this.K);
        cq7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        boolean z2 = (!fh2.t0(O0) || O0.join_request || O0.join_to_send) ? false : true;
        xi6 xi6Var = new xi6(context);
        this.f = xi6Var;
        int i2 = d7c.X5;
        f8c.h(i2, null, xi6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(uo6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        ui6Var.addView(this.f, eff.o(-1, 56));
        m4c m4cVar3 = new m4c(12, this.resourceProvider, context);
        this.h = m4cVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(uo6.M0(2131754134, null));
        } else {
            m4cVar3.setText(uo6.M0(2131754155, null));
        }
        ui6Var.addView(this.h);
        if (O0 == null || O0.username == null) {
            TLRPC.ChatFull P0 = cq7.w1(this.currentAccount).P0(j);
            if ((this.e == null && fh2.V(cq7.w1(this.currentAccount).O0(Long.valueOf(j))) && P0 != null && P0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                a4c a4cVar = new a4c(context);
                this.n = a4cVar;
                f8c.h(i2, null, a4cVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(uo6.M0(2131745721, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new o46(this, new Runnable[1], (byte) 8));
                ui6Var.addView(this.n, eff.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                f8c.X(this.s, d7c.u6, null);
                yi6 yi6Var = new yi6(this, context, uo6.M0(getConnectionsManager().isTestBackend() ? 2131745715 : 2131745716, null), this.resourceProvider);
                this.r = yi6Var;
                yi6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                f8c.h(i2, getResourceProvider(), this.r);
                yi6 yi6Var2 = this.r;
                yi6Var2.getClass();
                yi6Var2.d(new cb2(yi6Var2, b));
                this.r.addView(this.s, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                yi6 yi6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                yi6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(yi6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                yi6Var3.addView(imageView, eff.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                s04 s04Var = yi6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s04Var.getLayoutParams();
                layoutParams.leftMargin = cn.M(24.0f);
                s04Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(cn.M(-1.0f));
                imageView.setTranslationX(cn.M(1.0f));
                ui6Var.addView(this.r, eff.o(-1, 48));
                this.r.setVisibility(8);
                m4c m4cVar4 = new m4c(12, this.resourceProvider, context);
                this.w = m4cVar4;
                if (this.e != null) {
                    m4cVar4.setText(uo6.M0(2131745719, null));
                } else {
                    m4cVar4.setText(cn.c4(uo6.M0(2131745720, null), new ti6(this, (byte) 0)));
                }
                ui6Var.addView(this.w, eff.o(-1, -2));
                vi6 vi6Var2 = new vi6(context, (byte) 1);
                this.O = vi6Var2;
                vi6Var2.addTextChangedListener(new wi6(this, (byte) 1));
                this.O.setCursorVisible(false);
                this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.O.setGravity(16);
                this.O.setHint(uo6.M0(2131748535, null));
                vi6 vi6Var3 = this.O;
                int i3 = d7c.s6;
                f8c.D(vi6Var3, i3, null);
                this.O.setLines(1);
                this.O.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
                this.O.setSingleLine();
                vi6 vi6Var4 = this.O;
                int i4 = d7c.A6;
                f8c.X(vi6Var4, i4, null);
                this.O.setTextSize(1, 16.0f);
                ui6Var.addView(this.O, eff.o(-1, 50));
                m4c m4cVar5 = new m4c(12, this.resourceProvider, context);
                this.P = m4cVar5;
                m4cVar5.setText(uo6.M0(2131748536, null));
                ui6Var.addView(this.P);
                if (z) {
                    u5c u5cVar = new u5c(context);
                    this.M = u5cVar;
                    f8c.h(i2, null, u5cVar);
                    this.M.b(uo6.M0(2131745584, null), false);
                    f8c.X(this.M.getTextView(), d7c.j7, null);
                    this.M.setOnClickListener(new w75(this, (byte) 24));
                    ui6Var.addView(this.M);
                }
                yb1Var.addView(this.N, eff.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                f8c.h(d7c.U6, getResourceProvider(), frameLayout);
                new pa6(yb1Var, false, new zo0((byte) 16));
                yb1Var.addView(this.L, eff.e(-1, -2, 80));
                f8c.h(i2, null, this.y);
                f8c.h(i2, null, this.d);
                f8c.h(i2, null, this.x);
                f8c.h(i2, null, this.I);
                f8c.h(i2, null, this.c);
                f8c.h(i2, null, this.J);
                f8c.h(i2, null, this.O);
                f8c.X(this.J, i4, null);
                f8c.D(this.J, i3, null);
                f8c.X(this.x, i4, null);
                f8c.D(this.x, i3, null);
                this.J.setCursorVisible(false);
                k0(this.e);
                yb1Var.setClipChildren(false);
                this.N.setClipChildren(false);
                ui6Var.setClipChildren(false);
                return yb1Var;
            }
        }
        f = -1.0f;
        vi6 vi6Var22 = new vi6(context, (byte) 1);
        this.O = vi6Var22;
        vi6Var22.addTextChangedListener(new wi6(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(uo6.M0(2131748535, null));
        vi6 vi6Var32 = this.O;
        int i32 = d7c.s6;
        f8c.D(vi6Var32, i32, null);
        this.O.setLines(1);
        this.O.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        this.O.setSingleLine();
        vi6 vi6Var42 = this.O;
        int i42 = d7c.A6;
        f8c.X(vi6Var42, i42, null);
        this.O.setTextSize(1, 16.0f);
        ui6Var.addView(this.O, eff.o(-1, 50));
        m4c m4cVar52 = new m4c(12, this.resourceProvider, context);
        this.P = m4cVar52;
        m4cVar52.setText(uo6.M0(2131748536, null));
        ui6Var.addView(this.P);
        if (z) {
        }
        yb1Var.addView(this.N, eff.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        f8c.h(d7c.U6, getResourceProvider(), frameLayout2);
        new pa6(yb1Var, false, new zo0((byte) 16));
        yb1Var.addView(this.L, eff.e(-1, -2, 80));
        f8c.h(i2, null, this.y);
        f8c.h(i2, null, this.d);
        f8c.h(i2, null, this.x);
        f8c.h(i2, null, this.I);
        f8c.h(i2, null, this.c);
        f8c.h(i2, null, this.J);
        f8c.h(i2, null, this.O);
        f8c.X(this.J, i42, null);
        f8c.D(this.J, i32, null);
        f8c.X(this.x, i42, null);
        f8c.D(this.x, i32, null);
        this.J.setCursorVisible(false);
        k0(this.e);
        yb1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        ui6Var.setClipChildren(false);
        return yb1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tfa getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(uo6.s(j, false));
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
            i2 = jz6.f(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = uo6.M0(2131747771, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = uo6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = uo6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = uo6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = uo6.M0(2131748170, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = uo6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = uo6.D0().B0().format(1000 * j);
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
            i3 = jz6.f(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = uo6.M0(2131747771, null);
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
                this.c.b(3, null, "1", "10", "100", uo6.M0(2131747771, null));
                return;
            }
            i = jz6.f(iArr[i], i, 1, arrayList);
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
        xi6 xi6Var = this.f;
        if (xi6Var != null) {
            f8c.h(d7c.X5, null, xi6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        l0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            s24.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        a4c a4cVar = this.n;
        if (a4cVar != null) {
            a4cVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            xi6 xi6Var2 = this.f;
            if (xi6Var2 != null) {
                xi6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            m4c m4cVar = this.h;
            if (m4cVar != null) {
                m4cVar.setText(uo6.M0(2131754154, null));
            }
        }
        yi6 yi6Var = this.r;
        if (yi6Var != null) {
            yi6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
