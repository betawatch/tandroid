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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nfd extends msc {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public ylb Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public f71 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public jf9 h0;
    public cp4 n;
    public boolean r;
    public ica x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final iz2 M = new iz2(this, 6);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final kd9 Y = new kd9(this, (byte) 1);

    public static void k0(View view, boolean z, boolean z2) {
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
            view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(i83.h).withEndAction(new lb8((byte) 26, (Object) view, z)).start();
        } else {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static boolean l0(TLRPC.User user) {
        return (user == null || user.bot || user.self || muc.z(user) || muc.C(user.id)) ? false : true;
    }

    public static String s0(String str) {
        Uri v1 = vbd.v1(str);
        if ("ton".equalsIgnoreCase(v1.getScheme())) {
            if ("transfer".equalsIgnoreCase(v1.getAuthority()) && v1.getPathSegments().size() == 1) {
                String str2 = v1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        }
        if (!vbd.F0(v1)) {
            return null;
        }
        String w1 = vbd.w1(v1);
        if (w1 != null) {
            return "@".concat(w1);
        }
        String queryParameter = v1.getQueryParameter("to");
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

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setPadding(0, 0, 0, cm.M(68.0f));
        this.a.setClipToPadding(false);
        za zaVar = this.a;
        zaVar.k3.r = false;
        zaVar.l(new kgb(this, (byte) 16));
        ylb ylbVar = new ylb((byte) 10, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        m7c.X(n7Var, j6c.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        i7c K = m7c.K(0.72f, j6c.B6);
        m7c.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(on6.M0(2131742714, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        ylbVar.addView(this.R, zdf.d(-1, -1.0f, v18.D1, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(on6.M0(2131742551, null));
        TextView textView2 = this.S;
        int i = j6c.h6;
        m7c.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(cm.o());
        this.S.setGravity(17);
        int p1 = j6c.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = cm.M(16.0f);
        int p12 = j6c.p1(0.18f, getThemedColor(i));
        m7c.R(textView3, j6c.g0(M, M, M, M, p1, p12, p12), m7c.K(0.1f, i), m7c.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new ifd(this, (byte) 2));
        nkf.b(this.S, 0.04f, 1.2f);
        ylbVar.addView(this.S, zdf.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new xr6(this, (byte) 29));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(R.drawable.scan_qr);
        m7c.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        m7c.R(this.T, j6c.c0(j6c.p1(0.12f, getThemedColor(i)), 1, -1), null, m7c.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(on6.M0(2131742522, null));
        this.T.setOnClickListener(new ifd(this, (byte) 3));
        ylbVar.addView(this.T, zdf.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        r0(false);
        this.Q = ylbVar;
        ica icaVar = new ica(true);
        this.x = icaVar;
        icaVar.a = new zzb((Object) this, (byte) 5);
        getNotificationCenter().b(this.M, v18.U0);
        l47.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        sr7.a0(i2).a.b(new cu(i2, 0, (Object) new lfd(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(cm.M(14.0f), cm.M(10.0f), cm.M(14.0f), cm.M(10.0f));
        int themedColor = getThemedColor(j6c.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, themedColor), themedColor, themedColor}));
        f71 f71Var = new f71(getResourceProvider(), context, true);
        f71Var.setRoundRadius(24);
        this.d0 = f71Var;
        f71Var.setText(on6.M0(2131742670, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new ifd(this, 1 == true ? 1 : 0));
        f71 f71Var2 = this.d0;
        if (f71Var2 != null) {
            f71Var2.setEnabled(this.y != null);
        }
        this.Z.addView(this.d0, zdf.e(-1, 48, v18.D1));
        ((FrameLayout) this.fragmentView).addView(this.Z, zdf.e(-1, 68, 87));
        v0();
        this.a.k3.O(false);
        return this.fragmentView;
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        float f;
        ArrayList arrayList2;
        if (this.Q != null) {
            arrayList.add(zqc.F(cm.M(4.0f)));
            kscVar.V();
            arrayList.add(zqc.v(on6.M0(2131742535, null)));
            ylb ylbVar = this.Q;
            zqc zqcVar = new zqc(-1);
            zqcVar.c = ylbVar;
            zqcVar.A = 50;
            arrayList.add(zqcVar);
            kscVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f2 = 12.0f;
            byte b = 0;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(j6c.c0(getThemedColor(j6c.c6), 2, -1));
                    boolean z = on6.a0;
                    int i = z ? 5 : 3;
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable H = j6c.H(cm.M(46.0f), getThemedColor(j6c.xi));
                    this.b0 = H;
                    imageView.setImageDrawable(new pq2(H, getParentActivity().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
                    frameLayout.addView(imageView, zdf.d(46, 46.0f, i | 16, z ? 0.0f : 11.0f, 0.0f, z ? 11.0f : 0.0f, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    nk4.u(16.0f, 2131742614, 1, textView, null);
                    m7c.X(textView, j6c.A6, getResourceProvider());
                    textView.setTypeface(cm.o());
                    textView.setSingleLine();
                    textView.setGravity(i);
                    frameLayout.addView(textView, zdf.d(-1, 24.0f, 48, z ? 16.0f : 72.0f, 8.0f, z ? 72.0f : 16.0f, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    m7c.X(this.L, j6c.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i);
                    frameLayout.addView(this.L, zdf.d(-1, 22.0f, 48, z ? 16.0f : 72.0f, 32.0f, z ? 72.0f : 16.0f, 0.0f));
                    frameLayout.setOnClickListener(new ifd(this, b));
                    this.K = frameLayout;
                }
                TextView textView3 = this.J;
                String str = this.H;
                if (str == null) {
                    str = on6.M0(2131742614, null);
                }
                textView3.setText(str);
                this.L.setText(this.y);
                arrayList.add(zqc.F(cm.M(12.0f)));
                kscVar.V();
                FrameLayout frameLayout2 = this.K;
                zqc zqcVar2 = new zqc(-1);
                zqcVar2.c = frameLayout2;
                zqcVar2.A = 60;
                arrayList.add(zqcVar2);
                kscVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = l47.d0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    float f3 = f2;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (l0(X1) && hashSet.add(Long.valueOf(X1.id))) {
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
                    arrayList.add(zqc.F(cm.M(f)));
                    kscVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(zqc.v(on6.M0(2131745976, null)));
                    }
                }
                zqc x = zqc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = cm.s0(user2.first_name, user2.last_name, trim);
                    String p = muc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = cm.s0(y40.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new a08(user2, x.m, x.n);
                }
                arrayList.add(x);
                i4++;
            }
            if (this.P) {
                if (i4 == 0) {
                    arrayList.add(zqc.F(cm.M(f)));
                    kscVar.V();
                }
                int i6 = this.H != null ? 1 : 3;
                for (int i7 = 0; i7 < i6; i7++) {
                    arrayList.add(zqc.q((-1) - i7, 18));
                }
            }
            if (i4 > 0 || this.P) {
                kscVar.U();
            }
            if (this.P || i4 > 0 || TextUtils.isEmpty(lowerCase)) {
                return;
            }
            arrayList.add(l42.i(on6.a0(null, null, 2131742520, lowerCase), on6.M0(2131745405, null)));
        }
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(this.e == null ? 2131742515 : 2131742413, null);
    }

    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            sr7.a0(i).a.b(new bo0(i, user.id, (byte) 2));
            cm.w1(this.R);
            t0(null, user);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    public final void m0(String str) {
        String s0 = s0(str);
        if (this.isFinished || this.R == null || s0 == null) {
            return;
        }
        if (s0.startsWith("@")) {
            int i = this.currentAccount;
            ep7.s1(i).a2().a(s0.substring(1), null, new is0(i, new jfd(this, (byte) 1), (byte) 7));
            return;
        }
        this.R.setText(s0);
        n7 n7Var = this.R;
        n7Var.setSelection(n7Var.length());
        cm.w1(this.R);
        t0(s0, null);
    }

    public final void n0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        is0 is0Var = new is0(this, i, (byte) 8);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new tc((byte) 0), new ai2((Object) str, (Object) is0Var, (byte) 20), ep7.s1(i2).x3, 0);
    }

    public final void o0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction == null || !c.b(this.f, cVar.y())) {
            this.h = false;
            d51 b0 = d51.b0(this);
            if (str2 == null) {
                str2 = on6.M0(2131742688, null);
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
        vbd.T0(getParentActivity(), this.currentAccount, wallettransaction, new ey1(this, cVar, user, str, (byte) 2), new bhb(this, (byte) 17), null, null, getResourceProvider());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jf9 jf9Var = this.h0;
        if (jf9Var == null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        jf9Var.e();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.r = true;
        jf9 jf9Var = this.h0;
        if (jf9Var != null) {
            jf9Var.g();
            cm.E2(this.h0);
            this.h0 = null;
        }
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        TextView textView = this.S;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.T;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.M, v18.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            cm.r(runnable);
        }
        cp4 cp4Var = this.n;
        if (cp4Var != null) {
            cp4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        v0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cod onInsetsInternal(View view, cod codVar) {
        this.f0 = codVar.a.f(8).d;
        return super.onInsetsInternal(view, codVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        jf9 jf9Var = this.h0;
        if (jf9Var != null) {
            jf9Var.g();
            cm.E2(this.h0);
            this.h0 = null;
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
            p0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = cm.V2(on6.M0(2131746109, null));
        alertDialog$Builder.j(on6.M0(2131746906, null), new lfd(this));
        alertDialog$Builder.g(on6.M0(2131751731, null), null);
        int i2 = j6c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, j6c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            kd9 kd9Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(kd9Var);
            this.X.addPrimaryClipChangedListener(kd9Var);
        }
        r0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(j6c.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{j6c.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                j6c.A1(getThemedColor(j6c.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0() {
        if (getParentActivity() == null || this.h0 != null || this.T == null) {
            return;
        }
        cm.w1(this.R);
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.h0 = jf9.k(this, this.T, new vb((byte) 15), new jfd(this, (byte) 0), new kfd(this, (byte) 0));
        }
    }

    public final void q0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (TextUtils.isEmpty(str) || this.y != null || this.H != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.k3.O(true);
                return;
            }
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = getMessagesController().N;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null && dialog.id > 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(dialog.id));
                if (l0(X1) && (((r = muc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = muc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
                if (l0(user) && hashSet.add(Long.valueOf(user.id))) {
                    arrayList.add(user);
                }
            }
        }
        za zaVar2 = this.a;
        if (zaVar2 != null) {
            zaVar2.k3.O(true);
        }
    }

    public final void r0(boolean z) {
        if (this.r || this.R == null || this.T == null) {
            return;
        }
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            this.W = clipboardManager.hasPrimaryClip();
        } else {
            this.W = false;
        }
        w0(z);
    }

    public final void t0(String str, TLRPC.User user) {
        ffd ffdVar;
        if (this.e == null) {
            if (user != null) {
                ffdVar = new ffd(user);
            } else {
                ffd ffdVar2 = new ffd(str);
                ffdVar2.I0(TextUtils.equals(str, this.y) ? this.H : null);
                ffdVar = ffdVar2;
            }
            presentFragment(ffdVar);
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.d0.setLoading(true);
        c D = c.D(this.currentAccount);
        a08 a08Var = new a08(this, D, user, false, (byte) 17);
        if (user != null) {
            D.n0(user, new tm7(this, a08Var, (byte) 20));
        } else {
            a08Var.a(str);
        }
    }

    public final void u0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void v0() {
        int max = Math.max(0, this.f0 - this.e0);
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.setPadding(0, 0, 0, cm.M(68.0f) + this.e0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(cm.M(14.0f), cm.M(10.0f), cm.M(14.0f), cm.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = cm.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(i83.h).start();
                this.g0 = max;
            }
        }
    }

    public final void w0(boolean z) {
        if (this.T != null) {
            boolean z2 = false;
            boolean z3 = this.R.length() == 0;
            if (z3 && this.W) {
                z2 = true;
            }
            if (this.U != z2 || !z) {
                this.U = z2;
                k0(this.S, z2, z);
            }
            if (this.V != z3 || !z) {
                this.V = z3;
                k0(this.T, z3, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.R.getLayoutParams();
            int M = cm.M(this.U ? 128.0f : this.V ? 60.0f : 8.0f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
