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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class r0d extends mfc {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public aeb N;
    public l7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public a61 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public t49 e0;
    public String f;
    public boolean h;
    public ul4 n;
    public boolean r;
    public b1a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final kx2 J = new kx2(this, 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final t29 V = new t29(this, (byte) 1);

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
            view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(j63.h).withEndAction(new q88((byte) 29, (Object) view, z)).start();
        } else {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static boolean e0(TLRPC.User user) {
        return (user == null || user.bot || user.self || lhc.z(user) || lhc.C(user.id)) ? false : true;
    }

    public static String l0(String str) {
        Uri n1 = xwc.n1(str);
        if ("ton".equalsIgnoreCase(n1.getScheme())) {
            if ("transfer".equalsIgnoreCase(n1.getAuthority()) && n1.getPathSegments().size() == 1) {
                String str2 = n1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        }
        if (!xwc.x0(n1)) {
            return null;
        }
        String o1 = xwc.o1(n1);
        if (o1 != null) {
            return "@".concat(o1);
        }
        String queryParameter = n1.getQueryParameter("to");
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

    @Override // mfc
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        float f;
        ArrayList arrayList2;
        if (this.N != null) {
            arrayList.add(bec.E(ol.M(4.0f)));
            kfcVar.V();
            arrayList.add(bec.v(of6.M0(2131742657, null)));
            aeb aebVar = this.N;
            bec becVar = new bec(-1);
            becVar.c = aebVar;
            becVar.A = 50;
            arrayList.add(becVar);
            kfcVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f2 = 12.0f;
            byte b = 0;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(wtb.f0(getThemedColor(wtb.i6), 2, -1));
                    boolean z = of6.a0;
                    int i = z ? 5 : 3;
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = wtb.K(ol.M(46.0f), getThemedColor(wtb.Fi));
                    this.Y = K;
                    imageView.setImageDrawable(new po2(K, getParentActivity().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
                    frameLayout.addView(imageView, sye.d(46, 46.0f, i | 16, z ? 0.0f : 11.0f, 0.0f, z ? 11.0f : 0.0f, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    ig4.u(16.0f, 2131742735, 1, textView, null);
                    uub.X(textView, wtb.G6, getResourceProvider());
                    textView.setTypeface(ol.o());
                    textView.setSingleLine();
                    textView.setGravity(i);
                    frameLayout.addView(textView, sye.d(-1, 24.0f, 48, z ? 16.0f : 72.0f, 8.0f, z ? 72.0f : 16.0f, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    uub.X(this.I, wtb.y6, getResourceProvider());
                    this.I.setSingleLine();
                    this.I.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.I.setGravity(i);
                    frameLayout.addView(this.I, sye.d(-1, 22.0f, 48, z ? 16.0f : 72.0f, 32.0f, z ? 72.0f : 16.0f, 0.0f));
                    frameLayout.setOnClickListener(new m0d(this, b));
                    this.H = frameLayout;
                }
                TextView textView3 = this.G;
                String str = this.E;
                if (str == null) {
                    str = of6.M0(2131742735, null);
                }
                textView3.setText(str);
                this.I.setText(this.y);
                arrayList.add(bec.E(ol.M(12.0f)));
                kfcVar.V();
                FrameLayout frameLayout2 = this.H;
                bec becVar2 = new bec(-1);
                becVar2.c = frameLayout2;
                becVar2.A = 60;
                arrayList.add(becVar2);
                kfcVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = gw6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    float f3 = f2;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (e0(X1) && hashSet.add(Long.valueOf(X1.id))) {
                        arrayList2.add(X1);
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
                    arrayList.add(bec.E(ol.M(f)));
                    kfcVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        cq1.o(2131746084, null, arrayList);
                    }
                }
                bec x = bec.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = ol.s0(user2.first_name, user2.last_name, trim);
                    String p = lhc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = ol.s0(z00.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new br7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i4++;
            }
            if (this.M) {
                if (i4 == 0) {
                    arrayList.add(bec.E(ol.M(f)));
                    kfcVar.V();
                }
                int i6 = this.E != null ? 1 : 3;
                for (int i7 = 0; i7 < i6; i7++) {
                    arrayList.add(bec.q((-1) - i7, 18));
                }
            }
            if (i4 > 0 || this.M) {
                kfcVar.U();
            }
            if (this.M || i4 > 0 || TextUtils.isEmpty(lowerCase)) {
                return;
            }
            arrayList.add(e32.i(of6.a0(null, null, 2131742642, lowerCase), of6.M0(2131745516, null)));
        }
    }

    @Override // mfc
    public final CharSequence a0() {
        return of6.M0(this.e == null ? 2131742637 : 2131742538, null);
    }

    @Override // mfc
    public final void b0(bec becVar, View view) {
        Object obj = becVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            oj7.a0(i).a.c(new xm0(i, user.id, (byte) 2));
            ol.u1(this.O);
            m0(null, user);
        }
    }

    @Override // mfc
    public final boolean c0(bec becVar, View view) {
        return false;
    }

    @Override // mfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setPadding(0, 0, 0, ol.M(68.0f));
        this.a.setClipToPadding(false);
        wa waVar = this.a;
        waVar.g3.r = false;
        waVar.j(new p6b(this, (byte) 13));
        aeb aebVar = new aeb((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.O = l7Var;
        uub.X(l7Var, wtb.G6, getResourceProvider());
        l7 l7Var2 = this.O;
        qub K = uub.K(0.72f, wtb.H6);
        uub.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(of6.M0(2131742834, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        aebVar.addView(this.O, sye.d(-1, -1.0f, ds7.D1, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(of6.M0(2131742672, null));
        TextView textView2 = this.P;
        int i = wtb.n6;
        uub.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(ol.o());
        this.P.setGravity(17);
        int p1 = wtb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = ol.M(16.0f);
        int p12 = wtb.p1(0.18f, getThemedColor(i));
        uub.R(textView3, wtb.i0(M, M, M, M, p1, p12, p12), uub.K(0.1f, i), uub.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new m0d(this, (byte) 2));
        d5f.b(this.P, 0.04f, 1.2f);
        aebVar.addView(this.P, sye.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new ol6(this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(R.drawable.scan_qr);
        uub.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        uub.R(this.Q, wtb.f0(wtb.p1(0.12f, getThemedColor(i)), 1, -1), null, uub.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(of6.M0(2131742644, null));
        this.Q.setOnClickListener(new m0d(this, (byte) 3));
        aebVar.addView(this.Q, sye.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        k0(false);
        this.N = aebVar;
        b1a b1aVar = new b1a(true);
        this.x = b1aVar;
        b1aVar.a = new u59(this, (byte) 19);
        getNotificationCenter().b(this.J, ds7.S0);
        gw6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        oj7.a0(i2).a.c(new nt(i2, 0, (Object) new p0d(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(ol.M(14.0f), ol.M(10.0f), ol.M(14.0f), ol.M(10.0f));
        int themedColor = getThemedColor(wtb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, themedColor), themedColor, themedColor}));
        a61 a61Var = new a61(getResourceProvider(), context, true);
        a61Var.setRoundRadius(24);
        this.a0 = a61Var;
        a61Var.setText(of6.M0(2131742791, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new m0d(this, 1 == true ? 1 : 0));
        a61 a61Var2 = this.a0;
        if (a61Var2 != null) {
            a61Var2.setEnabled(this.y != null);
        }
        this.W.addView(this.a0, sye.e(-1, 48, ds7.D1));
        ((FrameLayout) this.fragmentView).addView(this.W, sye.e(-1, 68, 87));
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
            yg7.s1(i).a2().a(l0.substring(1), null, new gr0(i, new n0d(this, (byte) 1), (byte) 6));
            return;
        }
        this.O.setText(l0);
        l7 l7Var = this.O;
        l7Var.setSelection(l7Var.length());
        ol.u1(this.O);
        m0(l0, null);
    }

    public final void g0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        gr0 gr0Var = new gr0(this, i, (byte) 7);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new pc((byte) 0), new gg2((Object) str, (Object) gr0Var, (byte) 21), yg7.s1(i2).s3, 0);
    }

    public final void h0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.a0.setLoading(false);
        if (wallettransaction == null || !c.b(this.f, cVar.y())) {
            this.h = false;
            b41 b0 = b41.b0(this);
            if (str2 == null) {
                str2 = of6.M0(2131742809, null);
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
        xwc.L0(getParentActivity(), this.currentAccount, wallettransaction, new dx1(this, cVar, user, str, (byte) 2), new z9b(this, (byte) 14), null, null, getResourceProvider());
    }

    public final void i0() {
        if (getParentActivity() == null || this.e0 != null || this.Q == null) {
            return;
        }
        ol.u1(this.O);
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.e0 = t49.k(this, this.Q, new sb((byte) 15), new n0d(this, (byte) 0), new o0d(this, (byte) 0));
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
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(dialog.id));
                if (e0(X1) && (((r = lhc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = lhc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                    if (hashSet.add(Long.valueOf(X1.id))) {
                        arrayList.add(X1);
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
        j0d j0dVar;
        if (this.e == null) {
            if (user != null) {
                j0dVar = new j0d(user);
            } else {
                j0d j0dVar2 = new j0d(str);
                j0dVar2.A0(TextUtils.equals(str, this.y) ? this.E : null);
                j0dVar = j0dVar2;
            }
            presentFragment(j0dVar);
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.a0.setLoading(true);
        c D = c.D(this.currentAccount);
        br7 br7Var = new br7(this, D, user, false, (byte) 17);
        if (user != null) {
            D.n0(user, new le7(this, br7Var, (byte) 20));
        } else {
            br7Var.a(str);
        }
    }

    public final void n0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void o0() {
        int max = Math.max(0, this.c0 - this.b0);
        wa waVar = this.a;
        if (waVar != null) {
            waVar.setPadding(0, 0, 0, ol.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(ol.M(14.0f), ol.M(10.0f), ol.M(14.0f), ol.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = ol.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(j63.h).start();
                this.d0 = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        t49 t49Var = this.e0;
        if (t49Var == null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        t49Var.e();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.r = true;
        t49 t49Var = this.e0;
        if (t49Var != null) {
            t49Var.g();
            ol.C2(this.e0);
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
        getNotificationCenter().n(this.J, ds7.S0);
        Runnable runnable = this.L;
        if (runnable != null) {
            ol.r(runnable);
        }
        ul4 ul4Var = this.n;
        if (ul4Var != null) {
            ul4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final d9d onInsetsInternal(View view, d9d d9dVar) {
        this.c0 = d9dVar.a.f(8).d;
        return super.onInsetsInternal(view, d9dVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        t49 t49Var = this.e0;
        if (t49Var != null) {
            t49Var.g();
            ol.C2(this.e0);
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
        alertDialog$Builder.a.U = ol.T2(of6.M0(2131746217, null));
        alertDialog$Builder.j(of6.M0(2131747014, null), new p0d(this));
        alertDialog$Builder.g(of6.M0(2131751729, null), null);
        int i2 = wtb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, wtb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            t29 t29Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(t29Var);
            this.U.addPrimaryClipChangedListener(t29Var);
        }
        k0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(wtb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{wtb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                wtb.A1(getThemedColor(wtb.Fi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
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
            int M = ol.M(this.R ? 128.0f : this.S ? 60.0f : 8.0f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }
}
