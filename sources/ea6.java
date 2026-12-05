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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ea6 extends e {
    public tsb E;
    public pj5 F;
    public z96 G;
    public tsb H;
    public FrameLayout I;
    public bub J;
    public g5a K;
    public z96 L;
    public tsb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public da6 T;
    public qd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public eua c;
    public eua d;
    public TLRPC.TL_chatInviteExported e;
    public ba6 f;
    public tsb h;
    public hsb n;
    public ca6 r;
    public TextView s;
    public tsb w;
    public TextView x;
    public pj5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ea6(int i, long j) {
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
        this.x.setText(ag6.s(j, false));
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
            i2 = tg4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = ag6.M0(2131747880, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = ag6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = ag6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = ag6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = ag6.M0(2131748274, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = ag6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = ag6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.Hi));
        hashSet.add(Integer.valueOf(lvb.Fi));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.L6));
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
            i3 = tg4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = ag6.M0(2131747880, null);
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
                this.c.b(3, null, "1", "10", "100", ag6.M0(2131747880, null));
                return;
            }
            i = tg4.g(iArr[i], i, 1, arrayList);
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
            this.simpleActionBar.setTitle(ag6.M0(2131748015, null));
        } else if (z) {
            this.simpleActionBar.setTitle(ag6.M0(2131751234, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, b2));
        this.simpleActionBar.C(1, ag6.M0(!z ? 2131751710 : 2131745618, null), null, null);
        y96 y96Var = new y96(this, context);
        g5a g5aVar = new g5a(context, y96Var, this.resourceProvider, true);
        this.K = g5aVar;
        g5aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        x91 x91Var = new x91((byte) 4, context, this);
        this.fragmentView = x91Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        j63 j63Var = j63.h;
        layoutTransition.setInterpolator(2, j63Var);
        layoutTransition.setInterpolator(0, j63Var);
        layoutTransition.setInterpolator(4, j63Var);
        layoutTransition.setInterpolator(1, j63Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, j63Var);
        y96Var.setLayoutTransition(layoutTransition);
        y96Var.setOrientation(1);
        y96Var.setPadding(pl.M(12.0f), pl.M(4.0f), pl.M(12.0f), pl.M(91.0f));
        this.K.addView(y96Var);
        pj5 pj5Var = new pj5(context);
        this.y = pj5Var;
        pj5Var.setText(ag6.M0(2131748725, null));
        y96Var.addView(this.y);
        eua euaVar = new eua(context, null);
        this.d = euaVar;
        y96Var.addView(euaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(ag6.M0(2131743733, null));
        this.x.setOnClickListener(new cy5(this, context, (byte) 5));
        this.d.setCallback(new u96(this, b2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i >= iArr.length) {
                break;
            }
            i = tg4.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, ag6.G(1, "Hours", new Object[0]), ag6.G(1, "Days", new Object[0]), ag6.G(1, "Weeks", new Object[0]), ag6.M0(2131747880, null));
        y96Var.addView(this.x, j0f.o(-1, 50));
        tsb tsbVar = new tsb(12, this.resourceProvider, context);
        this.E = tsbVar;
        tsbVar.setText(ag6.M0(2131743734, null));
        y96Var.addView(this.E);
        pj5 pj5Var2 = new pj5(context);
        this.F = pj5Var2;
        pj5Var2.setText(ag6.M0(2131748723, null));
        y96Var.addView(this.F);
        eua euaVar2 = new eua(context, null);
        this.c = euaVar2;
        euaVar2.setCallback(new u96(this, b3));
        c0();
        y96Var.addView(this.c);
        z96 z96Var = new z96(context, (byte) 0);
        this.G = z96Var;
        z96Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(ag6.M0(2131743216, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new aa6(this, (byte) 0));
        y96Var.addView(this.G, j0f.o(-1, 50));
        tsb tsbVar2 = new tsb(12, this.resourceProvider, context);
        this.H = tsbVar2;
        tsbVar2.setText(ag6.M0(2131743217, null));
        y96Var.addView(this.H);
        kh7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        boolean z2 = (!ne2.t0(M0) || M0.join_request || M0.join_to_send) ? false : true;
        ba6 ba6Var = new ba6(context);
        this.f = ba6Var;
        int i2 = lvb.d6;
        jwb.h(i2, null, ba6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(ag6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new w6((byte) 4, this, z2));
        y96Var.addView(this.f, j0f.o(-1, 56));
        tsb tsbVar3 = new tsb(12, this.resourceProvider, context);
        this.h = tsbVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(ag6.M0(2131754166, null));
        } else {
            tsbVar3.setText(ag6.M0(2131754187, null));
        }
        y96Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = kh7.s1(this.currentAccount).N0(j);
            if ((this.e == null && ne2.V(kh7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                hsb hsbVar = new hsb(context);
                this.n = hsbVar;
                jwb.h(i2, null, hsbVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(ag6.M0(2131745831, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new cy5(this, new Runnable[1], (byte) 6));
                y96Var.addView(this.n, j0f.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                jwb.X(this.s, lvb.A6, null);
                ca6 ca6Var = new ca6(this, context, ag6.M0(getConnectionsManager().isTestBackend() ? 2131745825 : 2131745826, null), this.resourceProvider);
                this.r = ca6Var;
                ca6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                jwb.h(i2, getResourceProvider(), this.r);
                ca6 ca6Var2 = this.r;
                ca6Var2.getClass();
                x82 x82Var = new x82(ca6Var2, b);
                cw3 cw3Var = ca6Var2.d;
                cw3Var.setImeOptions(6);
                cw3Var.setOnEditorActionListener(new xy1(x82Var, (byte) 2));
                this.r.addView(this.s, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                ca6 ca6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                ca6Var3.getClass();
                ImageView imageView = new ImageView(ca6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                ca6Var3.addView(imageView, j0f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                cw3 cw3Var2 = ca6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cw3Var2.getLayoutParams();
                layoutParams.leftMargin = pl.M(24.0f);
                cw3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(pl.M(-1.0f));
                imageView.setTranslationX(pl.M(1.0f));
                y96Var.addView(this.r, j0f.o(-1, 48));
                this.r.setVisibility(8);
                tsb tsbVar4 = new tsb(12, this.resourceProvider, context);
                this.w = tsbVar4;
                if (this.e != null) {
                    tsbVar4.setText(ag6.M0(2131745829, null));
                } else {
                    tsbVar4.setText(pl.Z3(ag6.M0(2131745830, null), new x96(this, (byte) 0)));
                }
                y96Var.addView(this.w, j0f.o(-1, -2));
            }
        }
        z96 z96Var2 = new z96(context, (byte) 1);
        this.L = z96Var2;
        z96Var2.addTextChangedListener(new aa6(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(ag6.M0(2131748639, null));
        z96 z96Var3 = this.L;
        int i3 = lvb.y6;
        jwb.D(z96Var3, i3, null);
        this.L.setLines(1);
        this.L.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.L.setSingleLine();
        z96 z96Var4 = this.L;
        int i4 = lvb.G6;
        jwb.X(z96Var4, i4, null);
        this.L.setTextSize(1, 16.0f);
        y96Var.addView(this.L, j0f.o(-1, 50));
        tsb tsbVar5 = new tsb(12, this.resourceProvider, context);
        this.M = tsbVar5;
        tsbVar5.setText(ag6.M0(2131748640, null));
        y96Var.addView(this.M);
        if (z) {
            bub bubVar = new bub(context);
            this.J = bubVar;
            jwb.h(i2, null, bubVar);
            this.J.b(ag6.M0(2131745694, null), false);
            jwb.X(this.J.getTextView(), lvb.p7, null);
            this.J.setOnClickListener(new ve5(this, (byte) 18));
            y96Var.addView(this.J);
        }
        x91Var.addView(this.K, j0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        jwb.h(lvb.a7, getResourceProvider(), frameLayout);
        new x16(x91Var, false, new zm0((byte) 17));
        x91Var.addView(this.I, j0f.e(-1, -2, 80));
        jwb.h(i2, null, this.y);
        jwb.h(i2, null, this.d);
        jwb.h(i2, null, this.x);
        jwb.h(i2, null, this.F);
        jwb.h(i2, null, this.c);
        jwb.h(i2, null, this.G);
        jwb.h(i2, null, this.L);
        jwb.X(this.G, i4, null);
        jwb.D(this.G, i3, null);
        jwb.X(this.x, i4, null);
        jwb.D(this.x, i3, null);
        this.G.setCursorVisible(false);
        d0(this.e);
        x91Var.setClipChildren(false);
        this.K.setClipChildren(false);
        y96Var.setClipChildren(false);
        return x91Var;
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
        ba6 ba6Var = this.f;
        if (ba6Var != null) {
            jwb.h(lvb.d6, null, ba6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        e0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            ux3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
            this.L.setText(spannableStringBuilder);
        }
        hsb hsbVar = this.n;
        if (hsbVar != null) {
            hsbVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            ba6 ba6Var2 = this.f;
            if (ba6Var2 != null) {
                ba6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            tsb tsbVar = this.h;
            if (tsbVar != null) {
                tsbVar.setText(ag6.M0(2131754186, null));
            }
        }
        ca6 ca6Var = this.r;
        if (ca6Var != null) {
            ca6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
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
    public final g5a getScrollViewForSimpleGlass() {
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
