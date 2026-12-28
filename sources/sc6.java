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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sc6 extends e {
    public jge H;
    public zl5 I;
    public nc6 J;
    public jge K;
    public FrameLayout L;
    public rhe M;
    public q6a N;
    public nc6 O;
    public jge P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public rc6 W;
    public ze X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public cva c;
    public cva d;
    public xzb e;
    public pc6 f;
    public jge h;
    public xfe n;
    public qc6 r;
    public TextView s;
    public jge w;
    public TextView x;
    public zl5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public sc6(int i, long j) {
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
        hashSet.add(Integer.valueOf(aje.zi));
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.F6));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x04ad  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        xzb xzbVar;
        float f;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        if (!z) {
            this.simpleActionBar.setTitle(ki6.M0(2131747906, null));
        } else if (z) {
            this.simpleActionBar.setTitle(ki6.M0(2131751200, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, b2));
        this.simpleActionBar.D(1, ki6.M0(!z ? 2131751676 : 2131745508, null), null, null);
        mc6 mc6Var = new mc6(this, context);
        q6a q6aVar = new q6a(context, mc6Var, this.resourceProvider, true);
        this.N = q6aVar;
        q6aVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        pa1 pa1Var = new pa1((byte) 4, context, this);
        this.fragmentView = pa1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        h63 h63Var = h63.h;
        layoutTransition.setInterpolator(2, h63Var);
        layoutTransition.setInterpolator(0, h63Var);
        layoutTransition.setInterpolator(4, h63Var);
        layoutTransition.setInterpolator(1, h63Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, h63Var);
        mc6Var.setLayoutTransition(layoutTransition);
        mc6Var.setOrientation(1);
        mc6Var.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(91.0f));
        this.N.addView(mc6Var);
        zl5 zl5Var = new zl5(context);
        this.y = zl5Var;
        zl5Var.setText(ki6.M0(2131748621, null));
        mc6Var.addView(this.y);
        cva cvaVar = new cva(context, null);
        this.d = cvaVar;
        mc6Var.addView(cvaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(ki6.M0(2131743588, null));
        this.x.setOnClickListener(new vy5(this, context, (byte) 7));
        this.d.setCallback(new ic6(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = ss6.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, ki6.G(1, "Hours", new Object[0]), ki6.G(1, "Days", new Object[0]), ki6.G(1, "Weeks", new Object[0]), ki6.M0(2131747771, null));
        mc6Var.addView(this.x, nqh.o(-1, 50));
        jge jgeVar = new jge(12, this.resourceProvider, context);
        this.H = jgeVar;
        jgeVar.setText(ki6.M0(2131743589, null));
        mc6Var.addView(this.H);
        zl5 zl5Var2 = new zl5(context);
        this.I = zl5Var2;
        zl5Var2.setText(ki6.M0(2131748619, null));
        mc6Var.addView(this.I);
        cva cvaVar2 = new cva(context, null);
        this.c = cvaVar2;
        cvaVar2.setCallback(new ic6(this, b3));
        k0();
        mc6Var.addView(this.c);
        nc6 nc6Var = new nc6(context, (byte) 0);
        this.J = nc6Var;
        nc6Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(ki6.M0(2131743069, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new oc6(this, (byte) 0));
        mc6Var.addView(this.J, nqh.o(-1, 50));
        jge jgeVar2 = new jge(12, this.resourceProvider, context);
        this.K = jgeVar2;
        jgeVar2.setText(ki6.M0(2131743070, null));
        mc6Var.addView(this.K);
        gj7 messagesController = getMessagesController();
        long j = this.b;
        tub O0 = messagesController.O0(Long.valueOf(j));
        boolean z2 = (!pe2.t0(O0) || O0.join_request || O0.join_to_send) ? false : true;
        pc6 pc6Var = new pc6(context);
        this.f = pc6Var;
        int i2 = aje.X5;
        cke.h(i2, null, pc6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(ki6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new w6(this, z2, (byte) 4));
        mc6Var.addView(this.f, nqh.o(-1, 56));
        jge jgeVar3 = new jge(12, this.resourceProvider, context);
        this.h = jgeVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(ki6.M0(2131754134, null));
        } else {
            jgeVar3.setText(ki6.M0(2131754155, null));
        }
        mc6Var.addView(this.h);
        if (O0 == null || O0.username == null) {
            vub P0 = gj7.w1(this.currentAccount).P0(j);
            if ((this.e == null && pe2.V(gj7.w1(this.currentAccount).O0(Long.valueOf(j))) && P0 != null && P0.paid_media_allowed) || ((xzbVar = this.e) != null && xzbVar.subscription_pricing != null)) {
                xfe xfeVar = new xfe(context);
                this.n = xfeVar;
                cke.h(i2, null, xfeVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(ki6.M0(2131745721, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new vy5(this, new Runnable[1], (byte) 8));
                mc6Var.addView(this.n, nqh.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                cke.X(this.s, aje.u6, null);
                qc6 qc6Var = new qc6(this, context, ki6.M0(getConnectionsManager().isTestBackend() ? 2131745715 : 2131745716, null), this.resourceProvider);
                this.r = qc6Var;
                qc6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                cke.h(i2, getResourceProvider(), this.r);
                qc6 qc6Var2 = this.r;
                qc6Var2.getClass();
                qc6Var2.d(new x82(qc6Var2, b));
                this.r.addView(this.s, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                qc6 qc6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                qc6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(qc6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                qc6Var3.addView(imageView, nqh.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                ox3 ox3Var = qc6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ox3Var.getLayoutParams();
                layoutParams.leftMargin = nm.M(24.0f);
                ox3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(nm.M(-1.0f));
                imageView.setTranslationX(nm.M(1.0f));
                mc6Var.addView(this.r, nqh.o(-1, 48));
                this.r.setVisibility(8);
                jge jgeVar4 = new jge(12, this.resourceProvider, context);
                this.w = jgeVar4;
                if (this.e != null) {
                    jgeVar4.setText(ki6.M0(2131745719, null));
                } else {
                    jgeVar4.setText(nm.d4(ki6.M0(2131745720, null), new lc6(this, (byte) 0)));
                }
                mc6Var.addView(this.w, nqh.o(-1, -2));
                nc6 nc6Var2 = new nc6(context, (byte) 1);
                this.O = nc6Var2;
                nc6Var2.addTextChangedListener(new oc6(this, (byte) 1));
                this.O.setCursorVisible(false);
                this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.O.setGravity(16);
                this.O.setHint(ki6.M0(2131748535, null));
                nc6 nc6Var3 = this.O;
                int i3 = aje.s6;
                cke.D(nc6Var3, i3, null);
                this.O.setLines(1);
                this.O.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                this.O.setSingleLine();
                nc6 nc6Var4 = this.O;
                int i4 = aje.A6;
                cke.X(nc6Var4, i4, null);
                this.O.setTextSize(1, 16.0f);
                mc6Var.addView(this.O, nqh.o(-1, 50));
                jge jgeVar5 = new jge(12, this.resourceProvider, context);
                this.P = jgeVar5;
                jgeVar5.setText(ki6.M0(2131748536, null));
                mc6Var.addView(this.P);
                if (z) {
                    rhe rheVar = new rhe(context);
                    this.M = rheVar;
                    cke.h(i2, null, rheVar);
                    this.M.b(ki6.M0(2131745584, null), false);
                    cke.X(this.M.getTextView(), aje.j7, null);
                    this.M.setOnClickListener(new s35(this, (byte) 24));
                    mc6Var.addView(this.M);
                }
                pa1Var.addView(this.N, nqh.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                cke.h(aje.U6, getResourceProvider(), frameLayout);
                new n46(pa1Var, false, new ao0((byte) 16));
                pa1Var.addView(this.L, nqh.e(-1, -2, 80));
                cke.h(i2, null, this.y);
                cke.h(i2, null, this.d);
                cke.h(i2, null, this.x);
                cke.h(i2, null, this.I);
                cke.h(i2, null, this.c);
                cke.h(i2, null, this.J);
                cke.h(i2, null, this.O);
                cke.X(this.J, i4, null);
                cke.D(this.J, i3, null);
                cke.X(this.x, i4, null);
                cke.D(this.x, i3, null);
                this.J.setCursorVisible(false);
                l0(this.e);
                pa1Var.setClipChildren(false);
                this.N.setClipChildren(false);
                mc6Var.setClipChildren(false);
                return pa1Var;
            }
        }
        f = -1.0f;
        nc6 nc6Var22 = new nc6(context, (byte) 1);
        this.O = nc6Var22;
        nc6Var22.addTextChangedListener(new oc6(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(ki6.M0(2131748535, null));
        nc6 nc6Var32 = this.O;
        int i32 = aje.s6;
        cke.D(nc6Var32, i32, null);
        this.O.setLines(1);
        this.O.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.O.setSingleLine();
        nc6 nc6Var42 = this.O;
        int i42 = aje.A6;
        cke.X(nc6Var42, i42, null);
        this.O.setTextSize(1, 16.0f);
        mc6Var.addView(this.O, nqh.o(-1, 50));
        jge jgeVar52 = new jge(12, this.resourceProvider, context);
        this.P = jgeVar52;
        jgeVar52.setText(ki6.M0(2131748536, null));
        mc6Var.addView(this.P);
        if (z) {
        }
        pa1Var.addView(this.N, nqh.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        cke.h(aje.U6, getResourceProvider(), frameLayout2);
        new n46(pa1Var, false, new ao0((byte) 16));
        pa1Var.addView(this.L, nqh.e(-1, -2, 80));
        cke.h(i2, null, this.y);
        cke.h(i2, null, this.d);
        cke.h(i2, null, this.x);
        cke.h(i2, null, this.I);
        cke.h(i2, null, this.c);
        cke.h(i2, null, this.J);
        cke.h(i2, null, this.O);
        cke.X(this.J, i42, null);
        cke.D(this.J, i32, null);
        cke.X(this.x, i42, null);
        cke.D(this.x, i32, null);
        this.J.setCursorVisible(false);
        l0(this.e);
        pa1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        mc6Var.setClipChildren(false);
        return pa1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q6a getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void i0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(ki6.s(j, false));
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
            i2 = ss6.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = ki6.M0(2131747771, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = ki6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = ki6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = ki6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = ki6.M0(2131748170, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = ki6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = ki6.D0().B0().format(1000 * j);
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
            i3 = ss6.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = ki6.M0(2131747771, null);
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
                this.c.b(3, null, "1", "10", "100", ki6.M0(2131747771, null));
                return;
            }
            i = ss6.g(iArr[i], i, 1, arrayList);
        }
    }

    public final void l0(xzb xzbVar) {
        this.e = xzbVar;
        if (this.fragmentView == null || xzbVar == null) {
            return;
        }
        int i = xzbVar.expire_date;
        if (i > 0) {
            i0(i);
            this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.Z = 0;
        }
        int i2 = xzbVar.usage_limit;
        if (i2 > 0) {
            j0(i2);
            this.J.setText(Integer.toString(xzbVar.usage_limit));
        }
        pc6 pc6Var = this.f;
        if (pc6Var != null) {
            cke.h(aje.X5, null, pc6Var);
            this.f.setChecked(xzbVar.request_needed);
        }
        m0(!xzbVar.request_needed);
        if (!TextUtils.isEmpty(xzbVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xzbVar.title);
            nz3.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        xfe xfeVar = this.n;
        if (xfeVar != null) {
            xfeVar.setChecked(xzbVar.subscription_pricing != null);
        }
        if (xzbVar.subscription_pricing != null) {
            pc6 pc6Var2 = this.f;
            if (pc6Var2 != null) {
                pc6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            jge jgeVar = this.h;
            if (jgeVar != null) {
                jgeVar.setText(ki6.M0(2131754154, null));
            }
        }
        qc6 qc6Var = this.r;
        if (qc6Var != null) {
            qc6Var.setVisibility(xzbVar.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(xzbVar.subscription_pricing.amount));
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
