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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ja6 extends e {
    public atb E;
    public vj5 F;
    public ea6 G;
    public atb H;
    public FrameLayout I;
    public iub J;
    public q5a K;
    public ea6 L;
    public atb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public ia6 T;
    public wd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public nua c;
    public nua d;
    public TLRPC.TL_chatInviteExported e;
    public ga6 f;
    public atb h;
    public osb n;
    public ha6 r;
    public TextView s;
    public atb w;
    public TextView x;
    public vj5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ja6(int i, long j) {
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
        this.x.setText(fg6.s(j, false));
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
            i2 = xg4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = fg6.M0(2131747881, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = fg6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = fg6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = fg6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = fg6.M0(2131748275, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = fg6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = fg6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.Fi));
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.L6));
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
            i3 = xg4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = fg6.M0(2131747881, null);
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
                this.c.b(3, null, "1", "10", "100", fg6.M0(2131747881, null));
                return;
            }
            i = xg4.g(iArr[i], i, 1, arrayList);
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
            this.simpleActionBar.setTitle(fg6.M0(2131748016, null));
        } else if (z) {
            this.simpleActionBar.setTitle(fg6.M0(2131751235, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, b2));
        this.simpleActionBar.C(1, fg6.M0(!z ? 2131751711 : 2131745619, null), null, null);
        da6 da6Var = new da6(this, context);
        q5a q5aVar = new q5a(context, da6Var, this.resourceProvider, true);
        this.K = q5aVar;
        q5aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        ca1 ca1Var = new ca1((byte) 4, context, this);
        this.fragmentView = ca1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        n63 n63Var = n63.h;
        layoutTransition.setInterpolator(2, n63Var);
        layoutTransition.setInterpolator(0, n63Var);
        layoutTransition.setInterpolator(4, n63Var);
        layoutTransition.setInterpolator(1, n63Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, n63Var);
        da6Var.setLayoutTransition(layoutTransition);
        da6Var.setOrientation(1);
        da6Var.setPadding(ul.M(12.0f), ul.M(4.0f), ul.M(12.0f), ul.M(91.0f));
        this.K.addView(da6Var);
        vj5 vj5Var = new vj5(context);
        this.y = vj5Var;
        vj5Var.setText(fg6.M0(2131748726, null));
        da6Var.addView(this.y);
        nua nuaVar = new nua(context, null);
        this.d = nuaVar;
        da6Var.addView(nuaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(fg6.M0(2131743734, null));
        this.x.setOnClickListener(new hy5(this, context, (byte) 5));
        this.d.setCallback(new z96(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = xg4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, fg6.G(1, "Hours", new Object[0]), fg6.G(1, "Days", new Object[0]), fg6.G(1, "Weeks", new Object[0]), fg6.M0(2131747881, null));
        da6Var.addView(this.x, n0f.o(-1, 50));
        atb atbVar = new atb(12, this.resourceProvider, context);
        this.E = atbVar;
        atbVar.setText(fg6.M0(2131743735, null));
        da6Var.addView(this.E);
        vj5 vj5Var2 = new vj5(context);
        this.F = vj5Var2;
        vj5Var2.setText(fg6.M0(2131748724, null));
        da6Var.addView(this.F);
        nua nuaVar2 = new nua(context, null);
        this.c = nuaVar2;
        nuaVar2.setCallback(new z96(this, b3));
        c0();
        da6Var.addView(this.c);
        ea6 ea6Var = new ea6(context, (byte) 0);
        this.G = ea6Var;
        ea6Var.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(fg6.M0(2131743217, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new fa6(this, (byte) 0));
        da6Var.addView(this.G, n0f.o(-1, 50));
        atb atbVar2 = new atb(12, this.resourceProvider, context);
        this.H = atbVar2;
        atbVar2.setText(fg6.M0(2131743218, null));
        da6Var.addView(this.H);
        qh7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!se2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        ga6 ga6Var = new ga6(context);
        this.f = ga6Var;
        int i2 = svb.d6;
        qwb.h(i2, null, ga6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(fg6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        da6Var.addView(this.f, n0f.o(-1, 56));
        atb atbVar3 = new atb(12, this.resourceProvider, context);
        this.h = atbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(fg6.M0(2131754166, null));
        } else {
            atbVar3.setText(fg6.M0(2131754187, null));
        }
        da6Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = qh7.s1(this.currentAccount).N0(j);
            if ((this.e == null && se2.V(qh7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                osb osbVar = new osb(context);
                this.n = osbVar;
                qwb.h(i2, null, osbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(fg6.M0(2131745832, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new hy5(this, new Runnable[1], (byte) 6));
                da6Var.addView(this.n, n0f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                qwb.X(this.s, svb.A6, null);
                ha6 ha6Var = new ha6(this, context, fg6.M0(getConnectionsManager().isTestBackend() ? 2131745826 : 2131745827, null), this.resourceProvider);
                this.r = ha6Var;
                ha6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                qwb.h(i2, getResourceProvider(), this.r);
                ha6 ha6Var2 = this.r;
                ha6Var2.getClass();
                c92 c92Var = new c92(ha6Var2, b);
                gw3 gw3Var = ha6Var2.d;
                gw3Var.setImeOptions(6);
                gw3Var.setOnEditorActionListener(new cz1(c92Var, (byte) 2));
                this.r.addView(this.s, n0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                ha6 ha6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                ha6Var3.getClass();
                ImageView imageView = new ImageView(ha6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                ha6Var3.addView(imageView, n0f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                gw3 gw3Var2 = ha6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gw3Var2.getLayoutParams();
                layoutParams.leftMargin = ul.M(24.0f);
                gw3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(ul.M(-1.0f));
                imageView.setTranslationX(ul.M(1.0f));
                da6Var.addView(this.r, n0f.o(-1, 48));
                this.r.setVisibility(8);
                atb atbVar4 = new atb(12, this.resourceProvider, context);
                this.w = atbVar4;
                if (this.e != null) {
                    atbVar4.setText(fg6.M0(2131745830, null));
                } else {
                    atbVar4.setText(ul.Z3(fg6.M0(2131745831, null), new ca6(this, (byte) 0)));
                }
                da6Var.addView(this.w, n0f.o(-1, -2));
            }
        }
        ea6 ea6Var2 = new ea6(context, (byte) 1);
        this.L = ea6Var2;
        ea6Var2.addTextChangedListener(new fa6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(fg6.M0(2131748640, null));
        ea6 ea6Var3 = this.L;
        int i3 = svb.y6;
        qwb.D(ea6Var3, i3, null);
        this.L.setLines(1);
        this.L.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
        this.L.setSingleLine();
        ea6 ea6Var4 = this.L;
        int i4 = svb.G6;
        qwb.X(ea6Var4, i4, null);
        this.L.setTextSize(1, 16.0f);
        da6Var.addView(this.L, n0f.o(-1, 50));
        atb atbVar5 = new atb(12, this.resourceProvider, context);
        this.M = atbVar5;
        atbVar5.setText(fg6.M0(2131748641, null));
        da6Var.addView(this.M);
        if (z) {
            iub iubVar = new iub(context);
            this.J = iubVar;
            qwb.h(i2, null, iubVar);
            this.J.b(fg6.M0(2131745695, null), false);
            qwb.X(this.J.getTextView(), svb.p7, null);
            this.J.setOnClickListener(new bf5(this, (byte) 18));
            da6Var.addView(this.J);
        }
        ca1Var.addView(this.K, n0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        qwb.h(svb.a7, getResourceProvider(), frameLayout);
        new c26(ca1Var, false, new en0((byte) 17));
        ca1Var.addView(this.I, n0f.e(-1, -2, 80));
        qwb.h(i2, null, this.y);
        qwb.h(i2, null, this.d);
        qwb.h(i2, null, this.x);
        qwb.h(i2, null, this.F);
        qwb.h(i2, null, this.c);
        qwb.h(i2, null, this.G);
        qwb.h(i2, null, this.L);
        qwb.X(this.G, i4, null);
        qwb.D(this.G, i3, null);
        qwb.X(this.x, i4, null);
        qwb.D(this.x, i3, null);
        this.G.setCursorVisible(false);
        d0(this.e);
        ca1Var.setClipChildren(false);
        this.K.setClipChildren(false);
        da6Var.setClipChildren(false);
        return ca1Var;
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
        ga6 ga6Var = this.f;
        if (ga6Var != null) {
            qwb.h(svb.d6, null, ga6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        e0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            yx3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        osb osbVar = this.n;
        if (osbVar != null) {
            osbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            ga6 ga6Var2 = this.f;
            if (ga6Var2 != null) {
                ga6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            atb atbVar = this.h;
            if (atbVar != null) {
                atbVar.setText(fg6.M0(2131754186, null));
            }
        }
        ha6 ha6Var = this.r;
        if (ha6Var != null) {
            ha6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
    public final q5a getScrollViewForSimpleGlass() {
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
