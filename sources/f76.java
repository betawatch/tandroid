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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f76 extends e {
    public mse H;
    public bh5 I;
    public a76 J;
    public mse K;
    public FrameLayout L;
    public tte M;
    public by9 N;
    public a76 O;
    public mse P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public e76 W;
    public bf X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public jla c;
    public jla d;
    public cvb e;
    public c76 f;
    public mse h;
    public ase n;
    public d76 r;
    public TextView s;
    public mse w;
    public TextView x;
    public bh5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public f76(int i, long j) {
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
        hashSet.add(Integer.valueOf(eve.zi));
        hashSet.add(Integer.valueOf(eve.xi));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.F6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        cvb cvbVar;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        if (!z) {
            this.simpleActionBar.setTitle(md6.M0(2131747873, null));
        } else if (z) {
            this.simpleActionBar.setTitle(md6.M0(2131751200, null));
        }
        byte b2 = 3;
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, b2));
        this.simpleActionBar.D(1, md6.M0(!z ? 2131751676 : 2131745475, null), null, null);
        z66 z66Var = new z66(this, context);
        by9 by9Var = new by9(context, z66Var, this.resourceProvider, true);
        this.N = by9Var;
        by9Var.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        w91 w91Var = new w91((byte) 4, context, this);
        this.fragmentView = w91Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        q33 q33Var = q33.h;
        layoutTransition.setInterpolator(2, q33Var);
        layoutTransition.setInterpolator(0, q33Var);
        layoutTransition.setInterpolator(4, q33Var);
        layoutTransition.setInterpolator(1, q33Var);
        layoutTransition.setInterpolator(3, q33Var);
        z66Var.setLayoutTransition(layoutTransition);
        z66Var.setOrientation(1);
        z66Var.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(91.0f));
        this.N.addView(z66Var);
        bh5 bh5Var = new bh5(context);
        this.y = bh5Var;
        bh5Var.setText(md6.M0(2131748618, null));
        z66Var.addView(this.y);
        jla jlaVar = new jla(context, null);
        this.d = jlaVar;
        z66Var.addView(jlaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(md6.M0(2131743490, null));
        this.x.setOnClickListener(new iv5(this, context, (byte) 6));
        this.d.setCallback(new v66(this, (byte) 2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = tm6.i(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, md6.G(1, "Hours", new Object[0]), md6.G(1, "Days", new Object[0]), md6.G(1, "Weeks", new Object[0]), md6.M0(2131747738, null));
        z66Var.addView(this.x, f2i.o(-1, 50));
        mse mseVar = new mse(12, this.resourceProvider, context);
        this.H = mseVar;
        mseVar.setText(md6.M0(2131743491, null));
        z66Var.addView(this.H);
        bh5 bh5Var2 = new bh5(context);
        this.I = bh5Var2;
        bh5Var2.setText(md6.M0(2131748616, null));
        z66Var.addView(this.I);
        jla jlaVar2 = new jla(context, null);
        this.c = jlaVar2;
        jlaVar2.setCallback(new v66(this, b2));
        i0();
        z66Var.addView(this.c);
        a76 a76Var = new a76(context, (byte) 0);
        this.J = a76Var;
        a76Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(md6.M0(2131742971, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new b76(this, (byte) 0));
        z66Var.addView(this.J, f2i.o(-1, 50));
        mse mseVar2 = new mse(12, this.resourceProvider, context);
        this.K = mseVar2;
        mseVar2.setText(md6.M0(2131742972, null));
        z66Var.addView(this.K);
        rd7 messagesController = getMessagesController();
        long j = this.b;
        jlb O0 = messagesController.O0(Long.valueOf(j));
        boolean z2 = (!lc2.t0(O0) || O0.join_request || O0.join_to_send) ? false : true;
        c76 c76Var = new c76(context);
        this.f = c76Var;
        int i2 = eve.X5;
        fwe.h(i2, null, c76Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(md6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new y6(this, z2, (byte) 4));
        z66Var.addView(this.f, f2i.o(-1, 56));
        mse mseVar3 = new mse(12, this.resourceProvider, context);
        this.h = mseVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(md6.M0(2131754134, null));
        } else {
            mseVar3.setText(md6.M0(2131754155, null));
        }
        z66Var.addView(this.h);
        if (O0 == null || O0.username == null) {
            nlb P0 = rd7.w1(this.currentAccount).P0(j);
            if ((this.e == null && lc2.V(rd7.w1(this.currentAccount).O0(Long.valueOf(j))) && P0 != null && P0.paid_media_allowed) || ((cvbVar = this.e) != null && cvbVar.subscription_pricing != null)) {
                ase aseVar = new ase(context);
                this.n = aseVar;
                fwe.h(i2, null, aseVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(md6.M0(2131745688, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new iv5(this, new Runnable[1], (byte) 7));
                z66Var.addView(this.n, f2i.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                fwe.X(this.s, eve.u6, null);
                d76 d76Var = new d76(this, context, md6.M0(getConnectionsManager().isTestBackend() ? 2131745682 : 2131745683, null), this.resourceProvider);
                this.r = d76Var;
                d76Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                fwe.h(i2, getResourceProvider(), this.r);
                d76 d76Var2 = this.r;
                d76Var2.getClass();
                d76Var2.d(new b72(d76Var2, b));
                this.r.addView(this.s, f2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                d76 d76Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                d76Var3.getClass();
                ImageView imageView = new ImageView(d76Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                d76Var3.addView(imageView, f2i.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                pu3 pu3Var = d76Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pu3Var.getLayoutParams();
                layoutParams.leftMargin = pm.M(24.0f);
                pu3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(pm.M(-1.0f));
                imageView.setTranslationX(pm.M(1.0f));
                z66Var.addView(this.r, f2i.o(-1, 48));
                this.r.setVisibility(8);
                mse mseVar4 = new mse(12, this.resourceProvider, context);
                this.w = mseVar4;
                if (this.e != null) {
                    mseVar4.setText(md6.M0(2131745686, null));
                } else {
                    mseVar4.setText(pm.d4(md6.M0(2131745687, null), new y66(this, (byte) 0)));
                }
                z66Var.addView(this.w, f2i.o(-1, -2));
            }
        }
        a76 a76Var2 = new a76(context, (byte) 1);
        this.O = a76Var2;
        a76Var2.addTextChangedListener(new b76(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(md6.M0(2131748532, null));
        a76 a76Var3 = this.O;
        int i3 = eve.s6;
        fwe.D(a76Var3, i3, null);
        this.O.setLines(1);
        this.O.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.O.setSingleLine();
        a76 a76Var4 = this.O;
        int i4 = eve.A6;
        fwe.X(a76Var4, i4, null);
        this.O.setTextSize(1, 16.0f);
        z66Var.addView(this.O, f2i.o(-1, 50));
        mse mseVar5 = new mse(12, this.resourceProvider, context);
        this.P = mseVar5;
        mseVar5.setText(md6.M0(2131748533, null));
        z66Var.addView(this.P);
        if (z) {
            tte tteVar = new tte(context);
            this.M = tteVar;
            fwe.h(i2, null, tteVar);
            this.M.b(md6.M0(2131745551, null), false);
            fwe.X(this.M.getTextView(), eve.j7, null);
            this.M.setOnClickListener(new gz4(this, (byte) 24));
            z66Var.addView(this.M);
        }
        w91Var.addView(this.N, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        fwe.h(eve.U6, getResourceProvider(), frameLayout);
        new bz5(w91Var, false, new rn0((byte) 16));
        w91Var.addView(this.L, f2i.e(-1, -2, 80));
        fwe.h(i2, null, this.y);
        fwe.h(i2, null, this.d);
        fwe.h(i2, null, this.x);
        fwe.h(i2, null, this.I);
        fwe.h(i2, null, this.c);
        fwe.h(i2, null, this.J);
        fwe.h(i2, null, this.O);
        fwe.X(this.J, i4, null);
        fwe.D(this.J, i3, null);
        fwe.X(this.x, i4, null);
        fwe.D(this.x, i3, null);
        this.J.setCursorVisible(false);
        j0(this.e);
        w91Var.setClipChildren(false);
        this.N.setClipChildren(false);
        z66Var.setClipChildren(false);
        return w91Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    public final void g0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(md6.s(j, false));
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
            i2 = tm6.i(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = md6.M0(2131747738, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = md6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = md6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = md6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = md6.M0(2131748137, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = md6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = md6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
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
            i3 = tm6.i(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = md6.M0(2131747738, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    public final void i0() {
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.V;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", md6.M0(2131747738, null));
                return;
            }
            i = tm6.i(iArr[i], i, 1, arrayList);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(cvb cvbVar) {
        this.e = cvbVar;
        if (this.fragmentView == null || cvbVar == null) {
            return;
        }
        int i = cvbVar.expire_date;
        if (i > 0) {
            g0(i);
            this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.Z = 0;
        }
        int i2 = cvbVar.usage_limit;
        if (i2 > 0) {
            h0(i2);
            this.J.setText(Integer.toString(cvbVar.usage_limit));
        }
        c76 c76Var = this.f;
        if (c76Var != null) {
            fwe.h(eve.X5, null, c76Var);
            this.f.setChecked(cvbVar.request_needed);
        }
        k0(!cvbVar.request_needed);
        if (!TextUtils.isEmpty(cvbVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cvbVar.title);
            lw3.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        ase aseVar = this.n;
        if (aseVar != null) {
            aseVar.setChecked(cvbVar.subscription_pricing != null);
        }
        if (cvbVar.subscription_pricing != null) {
            c76 c76Var2 = this.f;
            if (c76Var2 != null) {
                c76Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            mse mseVar = this.h;
            if (mseVar != null) {
                mseVar.setText(md6.M0(2131754154, null));
            }
        }
        d76 d76Var = this.r;
        if (d76Var != null) {
            d76Var.setVisibility(cvbVar.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(cvbVar.subscription_pricing.amount));
            this.r.d.setClickable(false);
            this.r.d.setFocusable(false);
            this.r.d.setFocusableInTouchMode(false);
            this.r.d.setLongClickable(false);
        }
    }

    public final void k0(boolean z) {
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
