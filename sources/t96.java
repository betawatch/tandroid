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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class t96 extends e {
    public grb E;
    public gj5 F;
    public o96 G;
    public grb H;
    public FrameLayout I;
    public osb J;
    public y3a K;
    public o96 L;
    public grb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public s96 T;
    public pd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public ssa c;
    public ssa d;
    public TLRPC.TL_chatInviteExported e;
    public q96 f;
    public grb h;
    public uqb n;
    public r96 r;
    public TextView s;
    public grb w;
    public TextView x;
    public gj5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public t96(int i, long j) {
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
        this.x.setText(pf6.s(j, false));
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
            i2 = jg4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = pf6.M0(2131747920, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = pf6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = pf6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = pf6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = pf6.M0(2131748274, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = pf6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = pf6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.Hi));
        hashSet.add(Integer.valueOf(xtb.Fi));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.L6));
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
            i3 = jg4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = pf6.M0(2131747920, null);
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
                this.c.b(3, null, "1", "10", "100", pf6.M0(2131747920, null));
                return;
            }
            i = jg4.g(iArr[i], i, 1, arrayList);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        if (!z) {
            this.simpleActionBar.setTitle(pf6.M0(2131748015, null));
        } else if (z) {
            this.simpleActionBar.setTitle(pf6.M0(2131751234, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new yv5(this, b2));
        this.simpleActionBar.B(1, pf6.M0(!z ? 2131751710 : 2131745661, null), null, null);
        n96 n96Var = new n96(this, context);
        y3a y3aVar = new y3a(context, n96Var, this.resourceProvider, true);
        this.K = y3aVar;
        y3aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        byte b3 = 4;
        w91 w91Var = new w91(b3, context, this);
        this.fragmentView = w91Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        j63 j63Var = j63.h;
        layoutTransition.setInterpolator(2, j63Var);
        layoutTransition.setInterpolator(0, j63Var);
        layoutTransition.setInterpolator(4, j63Var);
        layoutTransition.setInterpolator(1, j63Var);
        byte b4 = 3;
        layoutTransition.setInterpolator(3, j63Var);
        n96Var.setLayoutTransition(layoutTransition);
        n96Var.setOrientation(1);
        n96Var.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), ol.M(91.0f));
        this.K.addView(n96Var);
        gj5 gj5Var = new gj5(context);
        this.y = gj5Var;
        gj5Var.setText(pf6.M0(2131748725, null));
        n96Var.addView(this.y);
        ssa ssaVar = new ssa(context, null);
        this.d = ssaVar;
        n96Var.addView(ssaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(pf6.M0(2131743778, null));
        this.x.setOnClickListener(new rz5(this, context, b3));
        this.d.setCallback(new j96(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = jg4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, pf6.G(1, "Hours", new Object[0]), pf6.G(1, "Days", new Object[0]), pf6.G(1, "Weeks", new Object[0]), pf6.M0(2131747920, null));
        n96Var.addView(this.x, tye.o(-1, 50));
        grb grbVar = new grb(12, this.resourceProvider, context);
        this.E = grbVar;
        grbVar.setText(pf6.M0(2131743779, null));
        n96Var.addView(this.E);
        gj5 gj5Var2 = new gj5(context);
        this.F = gj5Var2;
        gj5Var2.setText(pf6.M0(2131748723, null));
        n96Var.addView(this.F);
        ssa ssaVar2 = new ssa(context, null);
        this.c = ssaVar2;
        ssaVar2.setCallback(new j96(this, b4));
        c0();
        n96Var.addView(this.c);
        o96 o96Var = new o96(context, (byte) 0);
        this.G = o96Var;
        o96Var.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(pf6.M0(2131743261, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new p96(this, (byte) 0));
        n96Var.addView(this.G, tye.o(-1, 50));
        grb grbVar2 = new grb(12, this.resourceProvider, context);
        this.H = grbVar2;
        grbVar2.setText(pf6.M0(2131743262, null));
        n96Var.addView(this.H);
        zg7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!ne2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        q96 q96Var = new q96(context);
        this.f = q96Var;
        int i2 = xtb.d6;
        vub.h(i2, null, q96Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(pf6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z2));
        n96Var.addView(this.f, tye.o(-1, 56));
        grb grbVar3 = new grb(12, this.resourceProvider, context);
        this.h = grbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(pf6.M0(2131754166, null));
        } else {
            grbVar3.setText(pf6.M0(2131754187, null));
        }
        n96Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = zg7.s1(this.currentAccount).N0(j);
            if ((this.e == null && ne2.V(zg7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                uqb uqbVar = new uqb(context);
                this.n = uqbVar;
                vub.h(i2, null, uqbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(pf6.M0(2131745873, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new rz5(this, new Runnable[1], (byte) 5));
                n96Var.addView(this.n, tye.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                vub.X(this.s, xtb.A6, null);
                r96 r96Var = new r96(this, context, pf6.M0(getConnectionsManager().isTestBackend() ? 2131745867 : 2131745868, null), this.resourceProvider);
                this.r = r96Var;
                r96Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                vub.h(i2, getResourceProvider(), this.r);
                r96 r96Var2 = this.r;
                r96Var2.getClass();
                x82 x82Var = new x82(r96Var2, b);
                aw3 aw3Var = r96Var2.d;
                aw3Var.setImeOptions(6);
                aw3Var.setOnEditorActionListener(new xy1(x82Var, (byte) 2));
                this.r.addView(this.s, tye.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                r96 r96Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                r96Var3.getClass();
                ImageView imageView = new ImageView(r96Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                r96Var3.addView(imageView, tye.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                aw3 aw3Var2 = r96Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aw3Var2.getLayoutParams();
                layoutParams.leftMargin = ol.M(24.0f);
                aw3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(ol.M(-1.0f));
                imageView.setTranslationX(ol.M(1.0f));
                n96Var.addView(this.r, tye.o(-1, 48));
                this.r.setVisibility(8);
                grb grbVar4 = new grb(12, this.resourceProvider, context);
                this.w = grbVar4;
                if (this.e != null) {
                    grbVar4.setText(pf6.M0(2131745871, null));
                } else {
                    grbVar4.setText(ol.Y3(pf6.M0(2131745872, null), new m96(this, (byte) 0)));
                }
                n96Var.addView(this.w, tye.o(-1, -2));
            }
        }
        o96 o96Var2 = new o96(context, (byte) 1);
        this.L = o96Var2;
        o96Var2.addTextChangedListener(new p96(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(pf6.M0(2131748639, null));
        o96 o96Var3 = this.L;
        int i3 = xtb.y6;
        vub.D(o96Var3, i3, null);
        this.L.setLines(1);
        this.L.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.L.setSingleLine();
        o96 o96Var4 = this.L;
        int i4 = xtb.G6;
        vub.X(o96Var4, i4, null);
        this.L.setTextSize(1, 16.0f);
        n96Var.addView(this.L, tye.o(-1, 50));
        grb grbVar5 = new grb(12, this.resourceProvider, context);
        this.M = grbVar5;
        grbVar5.setText(pf6.M0(2131748640, null));
        n96Var.addView(this.M);
        if (z) {
            osb osbVar = new osb(context);
            this.J = osbVar;
            vub.h(i2, null, osbVar);
            this.J.b(pf6.M0(2131745737, null), false);
            vub.X(this.J.getTextView(), xtb.p7, null);
            this.J.setOnClickListener(new ne5(this, (byte) 18));
            n96Var.addView(this.J);
        }
        w91Var.addView(this.K, tye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        vub.h(xtb.a7, getResourceProvider(), frameLayout);
        new n16(w91Var, false, new ym0((byte) 17));
        w91Var.addView(this.I, tye.e(-1, -2, 80));
        vub.h(i2, null, this.y);
        vub.h(i2, null, this.d);
        vub.h(i2, null, this.x);
        vub.h(i2, null, this.F);
        vub.h(i2, null, this.c);
        vub.h(i2, null, this.G);
        vub.h(i2, null, this.L);
        vub.X(this.G, i4, null);
        vub.D(this.G, i3, null);
        vub.X(this.x, i4, null);
        vub.D(this.x, i3, null);
        this.G.setCursorVisible(false);
        d0(this.e);
        w91Var.setClipChildren(false);
        this.K.setClipChildren(false);
        n96Var.setClipChildren(false);
        return w91Var;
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
        q96 q96Var = this.f;
        if (q96Var != null) {
            vub.h(xtb.d6, null, q96Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        e0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            sx3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        uqb uqbVar = this.n;
        if (uqbVar != null) {
            uqbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            q96 q96Var2 = this.f;
            if (q96Var2 != null) {
                q96Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            grb grbVar = this.h;
            if (grbVar != null) {
                grbVar.setText(pf6.M0(2131754186, null));
            }
        }
        r96 r96Var = this.r;
        if (r96Var != null) {
            r96Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
    public final y3a getScrollViewForSimpleGlass() {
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
