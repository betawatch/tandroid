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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i96 extends e {
    public hse H;
    public xi5 I;
    public e96 J;
    public hse K;
    public FrameLayout L;
    public pte M;
    public l2a N;
    public e96 O;
    public hse P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public ej4 W;
    public bf X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public fqa c;
    public fqa d;
    public kxb e;
    public g96 f;
    public hse h;
    public vre n;
    public h96 r;
    public TextView s;
    public hse w;
    public TextView x;
    public xi5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public i96(int i, long j) {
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
        hashSet.add(Integer.valueOf(ave.zi));
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.F6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        kxb kxbVar;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        if (!z) {
            this.simpleActionBar.setTitle(rf6.M0(2131747873, null));
        } else if (z) {
            this.simpleActionBar.setTitle(rf6.M0(2131751200, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, b2));
        this.simpleActionBar.D(1, rf6.M0(!z ? 2131751676 : 2131745475, null), null, null);
        d96 d96Var = new d96(this, context);
        l2a l2aVar = new l2a(context, d96Var, this.resourceProvider, true);
        this.N = l2aVar;
        l2aVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        ca1 ca1Var = new ca1((byte) 4, context, this);
        this.fragmentView = ca1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        t43 t43Var = t43.h;
        layoutTransition.setInterpolator(2, t43Var);
        layoutTransition.setInterpolator(0, t43Var);
        layoutTransition.setInterpolator(4, t43Var);
        layoutTransition.setInterpolator(1, t43Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, t43Var);
        d96Var.setLayoutTransition(layoutTransition);
        d96Var.setOrientation(1);
        d96Var.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(91.0f));
        this.N.addView(d96Var);
        xi5 xi5Var = new xi5(context);
        this.y = xi5Var;
        xi5Var.setText(rf6.M0(2131748618, null));
        d96Var.addView(this.y);
        fqa fqaVar = new fqa(context, null);
        this.d = fqaVar;
        d96Var.addView(fqaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(rf6.M0(2131743552, null));
        this.x.setOnClickListener(new kx5(this, context, (byte) 6));
        this.d.setCallback(new z86(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = zo6.h(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, rf6.G(1, "Hours", new Object[0]), rf6.G(1, "Days", new Object[0]), rf6.G(1, "Weeks", new Object[0]), rf6.M0(2131747738, null));
        d96Var.addView(this.x, g2i.o(-1, 50));
        hse hseVar = new hse(12, this.resourceProvider, context);
        this.H = hseVar;
        hseVar.setText(rf6.M0(2131743553, null));
        d96Var.addView(this.H);
        xi5 xi5Var2 = new xi5(context);
        this.I = xi5Var2;
        xi5Var2.setText(rf6.M0(2131748616, null));
        d96Var.addView(this.I);
        fqa fqaVar2 = new fqa(context, null);
        this.c = fqaVar2;
        fqaVar2.setCallback(new z86(this, b3));
        j0();
        d96Var.addView(this.c);
        e96 e96Var = new e96(context, (byte) 0);
        this.J = e96Var;
        e96Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(rf6.M0(2131743033, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new f96(this, (byte) 0));
        d96Var.addView(this.J, g2i.o(-1, 50));
        hse hseVar2 = new hse(12, this.resourceProvider, context);
        this.K = hseVar2;
        hseVar2.setText(rf6.M0(2131743034, null));
        d96Var.addView(this.K);
        gg7 messagesController = getMessagesController();
        long j = this.b;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        boolean z2 = (!gd2.t0(O0) || O0.join_request || O0.join_to_send) ? false : true;
        g96 g96Var = new g96(context);
        this.f = g96Var;
        int i2 = ave.X5;
        bwe.h(i2, null, g96Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(rf6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new y6(this, z2, (byte) 4));
        d96Var.addView(this.f, g2i.o(-1, 56));
        hse hseVar3 = new hse(12, this.resourceProvider, context);
        this.h = hseVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(rf6.M0(2131754134, null));
        } else {
            hseVar3.setText(rf6.M0(2131754155, null));
        }
        d96Var.addView(this.h);
        if (O0 == null || O0.username == null) {
            lqb P0 = gg7.w1(this.currentAccount).P0(j);
            if ((this.e == null && gd2.V(gg7.w1(this.currentAccount).O0(Long.valueOf(j))) && P0 != null && P0.paid_media_allowed) || ((kxbVar = this.e) != null && kxbVar.subscription_pricing != null)) {
                vre vreVar = new vre(context);
                this.n = vreVar;
                bwe.h(i2, null, vreVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(rf6.M0(2131745688, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new kx5(this, new Runnable[1], (byte) 7));
                d96Var.addView(this.n, g2i.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                bwe.X(this.s, ave.u6, null);
                h96 h96Var = new h96(this, context, rf6.M0(getConnectionsManager().isTestBackend() ? 2131745682 : 2131745683, null), this.resourceProvider);
                this.r = h96Var;
                h96Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                bwe.h(i2, getResourceProvider(), this.r);
                h96 h96Var2 = this.r;
                h96Var2.getClass();
                h96Var2.d(new r72(h96Var2, b));
                this.r.addView(this.s, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                h96 h96Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                h96Var3.getClass();
                ImageView imageView = new ImageView(h96Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                h96Var3.addView(imageView, g2i.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                yv3 yv3Var = h96Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yv3Var.getLayoutParams();
                layoutParams.leftMargin = pm.M(24.0f);
                yv3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(pm.M(-1.0f));
                imageView.setTranslationX(pm.M(1.0f));
                d96Var.addView(this.r, g2i.o(-1, 48));
                this.r.setVisibility(8);
                hse hseVar4 = new hse(12, this.resourceProvider, context);
                this.w = hseVar4;
                if (this.e != null) {
                    hseVar4.setText(rf6.M0(2131745686, null));
                } else {
                    hseVar4.setText(pm.d4(rf6.M0(2131745687, null), new c96(this, (byte) 0)));
                }
                d96Var.addView(this.w, g2i.o(-1, -2));
            }
        }
        e96 e96Var2 = new e96(context, (byte) 1);
        this.O = e96Var2;
        e96Var2.addTextChangedListener(new f96(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(rf6.M0(2131748532, null));
        e96 e96Var3 = this.O;
        int i3 = ave.s6;
        bwe.D(e96Var3, i3, null);
        this.O.setLines(1);
        this.O.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.O.setSingleLine();
        e96 e96Var4 = this.O;
        int i4 = ave.A6;
        bwe.X(e96Var4, i4, null);
        this.O.setTextSize(1, 16.0f);
        d96Var.addView(this.O, g2i.o(-1, 50));
        hse hseVar5 = new hse(12, this.resourceProvider, context);
        this.P = hseVar5;
        hseVar5.setText(rf6.M0(2131748533, null));
        d96Var.addView(this.P);
        if (z) {
            pte pteVar = new pte(context);
            this.M = pteVar;
            bwe.h(i2, null, pteVar);
            this.M.b(rf6.M0(2131745551, null), false);
            bwe.X(this.M.getTextView(), ave.j7, null);
            this.M.setOnClickListener(new c15(this, (byte) 24));
            d96Var.addView(this.M);
        }
        ca1Var.addView(this.N, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        bwe.h(ave.U6, getResourceProvider(), frameLayout);
        new d16(ca1Var, false, new un0((byte) 16));
        ca1Var.addView(this.L, g2i.e(-1, -2, 80));
        bwe.h(i2, null, this.y);
        bwe.h(i2, null, this.d);
        bwe.h(i2, null, this.x);
        bwe.h(i2, null, this.I);
        bwe.h(i2, null, this.c);
        bwe.h(i2, null, this.J);
        bwe.h(i2, null, this.O);
        bwe.X(this.J, i4, null);
        bwe.D(this.J, i3, null);
        bwe.X(this.x, i4, null);
        bwe.D(this.x, i3, null);
        this.J.setCursorVisible(false);
        k0(this.e);
        ca1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        d96Var.setClipChildren(false);
        return ca1Var;
    }

    public final void f0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(rf6.s(j, false));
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
            i2 = zo6.h(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = rf6.M0(2131747738, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = rf6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = rf6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = rf6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = rf6.M0(2131748137, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = rf6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = rf6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l2a getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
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
            i3 = zo6.h(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = rf6.M0(2131747738, null);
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
                this.c.b(3, null, "1", "10", "100", rf6.M0(2131747738, null));
                return;
            }
            i = zo6.h(iArr[i], i, 1, arrayList);
        }
    }

    public final void k0(kxb kxbVar) {
        this.e = kxbVar;
        if (this.fragmentView == null || kxbVar == null) {
            return;
        }
        int i = kxbVar.expire_date;
        if (i > 0) {
            f0(i);
            this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.Z = 0;
        }
        int i2 = kxbVar.usage_limit;
        if (i2 > 0) {
            i0(i2);
            this.J.setText(Integer.toString(kxbVar.usage_limit));
        }
        g96 g96Var = this.f;
        if (g96Var != null) {
            bwe.h(ave.X5, null, g96Var);
            this.f.setChecked(kxbVar.request_needed);
        }
        l0(!kxbVar.request_needed);
        if (!TextUtils.isEmpty(kxbVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kxbVar.title);
            wx3.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        vre vreVar = this.n;
        if (vreVar != null) {
            vreVar.setChecked(kxbVar.subscription_pricing != null);
        }
        if (kxbVar.subscription_pricing != null) {
            g96 g96Var2 = this.f;
            if (g96Var2 != null) {
                g96Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            hse hseVar = this.h;
            if (hseVar != null) {
                hseVar.setText(rf6.M0(2131754154, null));
            }
        }
        h96 h96Var = this.r;
        if (h96Var != null) {
            h96Var.setVisibility(kxbVar.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(kxbVar.subscription_pricing.amount));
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
