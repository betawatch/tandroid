// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class rxc extends pcc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public ebb N;
    public l7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public c61 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public y19 e0;
    public String f;
    public boolean h;
    public qi4 n;
    public boolean r;
    public ky9 x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final tw2 J = new tw2(this, 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final zz8 V = new zz8(this, (byte) 1);

    public static void d0(View view, boolean z, boolean z2) {
        float f;
        float f2;
        view.animate().cancel();
        view.setEnabled(z);
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 0.5f;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(r53.h).withEndAction(new z58((byte) 29, (Object) view, z)).start();
        } else {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static boolean e0(TLRPC.User user) {
        return (user == null || user.bot || user.self || nec.z(user) || nec.C(user.id)) ? false : true;
    }

    public static String l0(String str) {
        Uri h1 = ytc.h1(str);
        if ("ton".equalsIgnoreCase(h1.getScheme())) {
            if ("transfer".equalsIgnoreCase(h1.getAuthority()) && h1.getPathSegments().size() == 1) {
                String str2 = h1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        }
        if (!ytc.x0(h1)) {
            return null;
        }
        String i1 = ytc.i1(h1);
        if (i1 != null) {
            return "@".concat(i1);
        }
        String queryParameter = h1.getQueryParameter("to");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        if (!queryParameter.startsWith("@") && !queryParameter.matches("[a-zA-Z0-9_]{1,32}")) {
            if (WalletEngine2.isValidRecipientAddress(queryParameter)) {
                return queryParameter;
            }
            return null;
        }
        if (queryParameter.startsWith("@")) {
            queryParameter = queryParameter.substring(1);
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return "@".concat(queryParameter);
    }

    @Override // pcc
    public final void Z(ArrayList arrayList, ncc nccVar) {
        float f;
        ArrayList arrayList2;
        byte b;
        if (this.N != null) {
            arrayList.add(ebc.D(hm.L(4.0f)));
            nccVar.V();
            arrayList.add(ebc.u(nd6.M0(2131742639, null)));
            ebb ebbVar = this.N;
            ebc ebcVar = new ebc(-1);
            ebcVar.c = ebbVar;
            ebcVar.A = 50;
            arrayList.add(ebcVar);
            nccVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f2 = 12.0f;
            byte b2 = 0;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(brb.f0(getThemedColor(brb.i6), 2, -1));
                    boolean z = nd6.a0;
                    int i = z ? 5 : 3;
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = brb.K(hm.L(46.0f), getThemedColor(brb.Fi));
                    this.Y = K;
                    imageView.setImageDrawable(new go2(K, getParentActivity().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
                    frameLayout.addView(imageView, dve.d(46, 46.0f, i | 16, z ? 0.0f : 11.0f, 0.0f, z ? 11.0f : 0.0f, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    te4.u(16.0f, 2131742717, 1, textView, null);
                    asb.X(textView, brb.G6, getResourceProvider());
                    textView.setTypeface(hm.o());
                    textView.setSingleLine();
                    textView.setGravity(i);
                    frameLayout.addView(textView, dve.d(-1, 24.0f, 48, z ? 16.0f : 72.0f, 8.0f, z ? 72.0f : 16.0f, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    asb.X(this.I, brb.y6, getResourceProvider());
                    this.I.setSingleLine();
                    this.I.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.I.setGravity(i);
                    frameLayout.addView(this.I, dve.d(-1, 22.0f, 48, z ? 16.0f : 72.0f, 32.0f, z ? 72.0f : 16.0f, 0.0f));
                    frameLayout.setOnClickListener(new mxc(this, b2));
                    this.H = frameLayout;
                }
                TextView textView3 = this.G;
                String str = this.E;
                if (str == null) {
                    str = nd6.M0(2131742717, null);
                }
                textView3.setText(str);
                this.I.setText(this.y);
                arrayList.add(ebc.D(hm.L(12.0f)));
                nccVar.V();
                FrameLayout frameLayout2 = this.H;
                ebc ebcVar2 = new ebc(-1);
                ebcVar2.c = frameLayout2;
                ebcVar2.A = 60;
                arrayList.add(ebcVar2);
                nccVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = iu6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    float f3 = f2;
                    TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (e0(Y1) && hashSet.add(Long.valueOf(Y1.id))) {
                        arrayList2.add(Y1);
                    }
                    f2 = f3;
                }
                f = f2;
                ArrayList arrayList4 = this.s;
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList4.get(i3);
                    i3++;
                    TLRPC.User user = (TLRPC.User) obj2;
                    if (hashSet.add(Long.valueOf(user.id))) {
                        arrayList2.add(user);
                    }
                }
            } else {
                f = 12.0f;
                arrayList2 = this.w;
            }
            int size3 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                TLRPC.User user2 = (TLRPC.User) obj3;
                if (i4 == 0) {
                    arrayList.add(ebc.D(hm.L(f)));
                    nccVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        bq1.o(2131746065, null, arrayList);
                    }
                }
                ebc w = ebc.w(user2);
                if (TextUtils.isEmpty(lowerCase)) {
                    b = b2;
                } else {
                    w.m = hm.r0(user2.first_name, user2.last_name, trim);
                    String p = nec.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        w.n = hm.r0(b10.i("@", p), null, "@".concat(trim));
                    }
                    b = b2;
                    w.G = new e88((Object) user2, (Object) w.m, (Object) w.n, (byte) 16);
                }
                arrayList.add(w);
                i4++;
                b2 = b;
            }
            byte b3 = b2;
            if (this.M) {
                if (i4 == 0) {
                    arrayList.add(ebc.D(hm.L(f)));
                    nccVar.V();
                }
                int i6 = this.E != null ? 1 : 3;
                for (int i7 = b3; i7 < i6; i7++) {
                    arrayList.add(ebc.q((-1) - i7, 18));
                }
            }
            if (i4 > 0 || this.M) {
                nccVar.U();
            }
            if (this.M || i4 > 0 || TextUtils.isEmpty(lowerCase)) {
                return;
            }
            String M0 = nd6.M0(2131745497, null);
            Object[] objArr = new Object[1];
            objArr[b3] = lowerCase;
            arrayList.add(w22.i(nd6.a0(null, null, 2131742624, objArr), M0));
        }
    }

    @Override // pcc
    public final CharSequence a0() {
        return nd6.M0(this.e == null ? 2131742619 : 2131742579, null);
    }

    @Override // pcc
    public final void b0(ebc ebcVar, View view) {
        Object obj = ebcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            nh7.a0(i).a.c(new an0(i, user.id, (byte) 2));
            hm.t1(this.O);
            m0(null, user);
        }
    }

    @Override // pcc
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override // pcc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.t1();
        this.a.setPadding(0, 0, 0, hm.L(68.0f));
        this.a.setClipToPadding(false);
        wa waVar = this.a;
        waVar.g3.r = false;
        waVar.j(new c7b(this, (byte) 12));
        ebb ebbVar = new ebb((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.O = l7Var;
        asb.X(l7Var, brb.G6, getResourceProvider());
        l7 l7Var2 = this.O;
        wrb K = asb.K(0.72f, brb.H6);
        asb.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(nd6.M0(2131742816, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        ebbVar.addView(this.O, dve.d(-1, -1.0f, op7.D1, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(nd6.M0(2131742654, null));
        TextView textView2 = this.P;
        int i = brb.n6;
        asb.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(hm.o());
        this.P.setGravity(17);
        int p1 = brb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int L = hm.L(16.0f);
        int p12 = brb.p1(0.18f, getThemedColor(i));
        asb.R(textView3, brb.i0(L, L, L, L, p1, p12, p12), asb.K(0.1f, i), asb.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new mxc(this, (byte) 2));
        s1f.b(this.P, 0.04f, 1.2f);
        ebbVar.addView(this.P, dve.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new ti6(this, (byte) 28));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(R.drawable.scan_qr);
        asb.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        asb.R(this.Q, brb.f0(brb.p1(0.12f, getThemedColor(i)), 1, -1), null, asb.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(nd6.M0(2131742626, null));
        this.Q.setOnClickListener(new mxc(this, (byte) 3));
        ebbVar.addView(this.Q, dve.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        k0(false);
        this.N = ebbVar;
        ky9 ky9Var = new ky9(true);
        this.x = ky9Var;
        ky9Var.a = new e29(this, (byte) 20);
        getNotificationCenter().b(this.J, op7.S0);
        iu6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        nh7.a0(i2).a.c(new bu(i2, 0, (Object) new pxc(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(hm.L(14.0f), hm.L(10.0f), hm.L(14.0f), hm.L(10.0f));
        int themedColor = getThemedColor(brb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, themedColor), themedColor, themedColor}));
        c61 c61Var = new c61(getResourceProvider(), context, true);
        c61Var.setRoundRadius(24);
        this.a0 = c61Var;
        c61Var.setText(nd6.M0(2131742773, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new mxc(this, 1 == true ? 1 : 0));
        c61 c61Var2 = this.a0;
        if (c61Var2 != null) {
            c61Var2.setEnabled(this.y != null);
        }
        this.W.addView(this.a0, dve.e(-1, 48, op7.D1));
        ((FrameLayout) this.fragmentView).addView(this.W, dve.e(-1, 68, 87));
        o0();
        this.a.g3.O(false);
        return this.fragmentView;
    }

    public final void f0(String str) {
        String l0 = l0(str);
        if (this.isFinished || this.O == null || l0 == null) {
            return;
        }
        if (l0.startsWith("@")) {
            int i = this.currentAccount;
            ye7.t1(i).b2().a(l0.substring(1), null, new jr0(i, new nxc(this, (byte) 1), (byte) 6));
            return;
        }
        this.O.setText(l0);
        l7 l7Var = this.O;
        l7Var.setSelection(l7Var.length());
        hm.t1(this.O);
        m0(l0, null);
    }

    public final void g0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        jr0 jr0Var = new jr0(this, i, (byte) 7);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new lc((byte) 0), new wf2((Object) str, (Object) jr0Var, (byte) 23), ye7.t1(i2).s3, 0);
    }

    public final void h0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.a0.setLoading(false);
        if (wallettransaction == null || !c.b(this.f, cVar.x())) {
            this.h = false;
            d41 b0 = d41.b0(this);
            if (str2 == null) {
                str2 = nd6.M0(2131742791, null);
            }
            b0.f0(str2, false);
            return;
        }
        if (user != null) {
            TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
            wallettransactionpeeruser.user_id = user.id;
            wallettransactionpeeruser.address = str;
            wallettransaction.peer = wallettransactionpeeruser;
        }
        ytc.I0(getParentActivity(), this.currentAccount, wallettransaction, new ex1(this, cVar, user, str, (byte) 2), new jbb(this, (byte) 13), null, null, getResourceProvider());
    }

    public final void i0() {
        if (getParentActivity() == null || this.e0 != null || this.Q == null) {
            return;
        }
        hm.t1(this.O);
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.e0 = y19.k(this, this.Q, new sb((byte) 15), new nxc(this, (byte) 0), new oxc(this, (byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (TextUtils.isEmpty(str) || this.y != null || this.E != null) {
            wa waVar = this.a;
            if (waVar != null) {
                waVar.g3.O(true);
                return;
            }
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = getMessagesController().K;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null && dialog.id > 0) {
                TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(dialog.id));
                if (e0(Y1) && (((r = nec.r(Y1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = nec.p(Y1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                    if (hashSet.add(Long.valueOf(Y1.id))) {
                        arrayList.add(Y1);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.x.e;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            TLObject tLObject = (TLObject) obj2;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (e0(user) && hashSet.add(Long.valueOf(user.id))) {
                    arrayList.add(user);
                }
            }
        }
        wa waVar2 = this.a;
        if (waVar2 != null) {
            waVar2.g3.O(true);
        }
    }

    public final void k0(boolean z) {
        if (this.r || this.O == null || this.Q == null) {
            return;
        }
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            this.T = clipboardManager.hasPrimaryClip();
        } else {
            this.T = false;
        }
        p0(z);
    }

    public final void m0(String str, TLRPC.User user) {
        jxc jxcVar;
        if (this.e == null) {
            if (user != null) {
                jxcVar = new jxc(user);
            } else {
                jxc jxcVar2 = new jxc(str);
                jxcVar2.A0(TextUtils.equals(str, this.y) ? this.E : null);
                jxcVar = jxcVar2;
            }
            presentFragment(jxcVar);
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.a0.setLoading(true);
        c C = c.C(this.currentAccount);
        e88 e88Var = new e88((Object) this, (Object) C, (Object) user, (byte) 15);
        if (user != null) {
            C.k0(user, new yb7(this, e88Var, (byte) 21));
        } else {
            e88Var.a(str);
        }
    }

    public final void n0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.C(this.currentAccount).x();
    }

    public final void o0() {
        int max = Math.max(0, this.c0 - this.b0);
        wa waVar = this.a;
        if (waVar != null) {
            waVar.setPadding(0, 0, 0, hm.L(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(hm.L(14.0f), hm.L(10.0f), hm.L(14.0f), hm.L(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = hm.L(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(r53.h).start();
                this.d0 = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        y19 y19Var = this.e0;
        if (y19Var == null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        y19Var.e();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.r = true;
        y19 y19Var = this.e0;
        if (y19Var != null) {
            y19Var.g();
            hm.B2(this.e0);
            this.e0 = null;
        }
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        TextView textView = this.P;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.Q;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.F != 0) {
            getConnectionsManager().cancelRequest(this.F, true);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.J, op7.S0);
        Runnable runnable = this.L;
        if (runnable != null) {
            hm.r(runnable);
        }
        qi4 qi4Var = this.n;
        if (qi4Var != null) {
            qi4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final t5d onInsetsInternal(View view, t5d t5dVar) {
        this.c0 = t5dVar.a.f(8).d;
        return super.onInsetsInternal(view, t5dVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        y19 y19Var = this.e0;
        if (y19Var != null) {
            y19Var.g();
            hm.B2(this.e0);
            this.e0 = null;
        }
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            i0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = hm.S2(nd6.M0(2131746198, null));
        alertDialog$Builder.j(nd6.M0(2131746995, null), new pxc(this));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        int i2 = brb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, brb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            zz8 zz8Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(zz8Var);
            this.U.addPrimaryClipChangedListener(zz8Var);
        }
        k0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(brb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{brb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                brb.A1(getThemedColor(brb.Fi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        if (this.Q != null) {
            boolean z2 = false;
            boolean z3 = this.O.length() == 0;
            if (z3 && this.T) {
                z2 = true;
            }
            if (this.R != z2 || !z) {
                this.R = z2;
                d0(this.P, z2, z);
            }
            if (this.S != z3 || !z) {
                this.S = z3;
                d0(this.Q, z3, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
            int L = hm.L(this.R ? 128.0f : this.S ? 60.0f : 8.0f);
            if (layoutParams.rightMargin != L) {
                layoutParams.rightMargin = L;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }
}
