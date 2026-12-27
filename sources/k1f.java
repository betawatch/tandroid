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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class k1f extends yde {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public asb Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public z71 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public zg9 h0;
    public lb5 n;
    public boolean r;
    public oda x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final d03 M = new d03(this, 7);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final ze9 Y = new ze9(this, 1);

    public static void l0(View view, boolean z, boolean z2) {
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
            view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(d93.h).withEndAction(new vc8((byte) 26, (Object) view, z)).start();
        } else {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static boolean m0(TLRPC.User user) {
        return (user == null || user.bot || user.self || zfe.z(user) || zfe.C(user.id)) ? false : true;
    }

    public static String t0(String str) {
        Uri y1 = pxe.y1(str);
        if ("ton".equalsIgnoreCase(y1.getScheme())) {
            if ("transfer".equalsIgnoreCase(y1.getAuthority()) && y1.getPathSegments().size() == 1) {
                String str2 = y1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        }
        if (!pxe.F0(y1)) {
            return null;
        }
        String z1 = pxe.z1(y1);
        if (z1 != null) {
            return "@".concat(z1);
        }
        String queryParameter = y1.getQueryParameter("to");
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

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        zaVar.j3.r = false;
        zaVar.l(new ncb(this, (byte) 18));
        asb asbVar = new asb((byte) 9, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        qsd.X(n7Var, ord.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        msd K = qsd.K(0.72f, ord.B6);
        qsd.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(qo6.M0(2131742641, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        asbVar.addView(this.R, tzg.d(-1, -1.0f, e38.D1, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(qo6.M0(2131742478, null));
        TextView textView2 = this.S;
        int i = ord.h6;
        qsd.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(an.o());
        this.S.setGravity(17);
        this.S.setSingleLine(true);
        this.S.setMinWidth(an.M(58.0f));
        this.S.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        int q1 = ord.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = an.M(16.0f);
        int q12 = ord.q1(0.18f, getThemedColor(i));
        qsd.R(textView3, ord.h0(M, M, M, M, q1, q12, q12), qsd.K(0.1f, i), qsd.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new f1f(this, (byte) 2));
        m6h.b(this.S, 0.04f, 1.2f);
        asbVar.addView(this.S, tzg.d(-2, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new w0f(this, 1 == true ? 1 : 0));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(R.drawable.scan_qr);
        qsd.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        qsd.R(this.T, ord.d0(ord.q1(0.12f, getThemedColor(i)), 1, -1), null, qsd.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(qo6.M0(2131742449, null));
        this.T.setOnClickListener(new f1f(this, (byte) 3));
        asbVar.addView(this.T, tzg.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        s0(false);
        this.Q = asbVar;
        oda odaVar = new oda(true);
        this.x = odaVar;
        odaVar.a = new tee((Object) this, (byte) (1 == true ? 1 : 0));
        getNotificationCenter().b(this.M, e38.U0);
        q57.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        at7.b0(i2).a.b(new av(i2, 0, (Object) new i1f(this), (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(an.M(14.0f), an.M(10.0f), an.M(14.0f), an.M(10.0f));
        int themedColor = getThemedColor(ord.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, themedColor), themedColor, themedColor}));
        z71 z71Var = new z71(getResourceProvider(), context, true);
        z71Var.setRoundRadius(24);
        this.d0 = z71Var;
        z71Var.setText(qo6.M0(2131742597, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new f1f(this, 1 == true ? 1 : 0));
        z71 z71Var2 = this.d0;
        if (z71Var2 != null) {
            z71Var2.setEnabled(this.y != null);
        }
        this.Z.addView(this.d0, tzg.e(-1, 48, e38.D1));
        ((FrameLayout) this.fragmentView).addView(this.Z, tzg.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        float f;
        ArrayList arrayList2;
        byte b;
        if (this.Q != null) {
            arrayList.add(lce.F(an.M(4.0f)));
            wdeVar.V();
            arrayList.add(lce.v(qo6.M0(2131742462, null)));
            asb asbVar = this.Q;
            lce lceVar = new lce(-1);
            lceVar.c = asbVar;
            lceVar.A = 50;
            arrayList.add(lceVar);
            wdeVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f2 = 12.0f;
            byte b2 = 0;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(ord.d0(getThemedColor(ord.c6), 2, -1));
                    boolean z = qo6.a0;
                    int i = z ? 5 : 3;
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = ord.I(an.M(46.0f), getThemedColor(ord.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new kr2(I, getParentActivity().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
                    frameLayout.addView(imageView, tzg.d(46, 46.0f, i | 16, z ? 0.0f : 11.0f, 0.0f, z ? 11.0f : 0.0f, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    kl4.u(16.0f, 2131742541, 1, textView, null);
                    qsd.X(textView, ord.A6, getResourceProvider());
                    textView.setTypeface(an.o());
                    textView.setSingleLine();
                    textView.setGravity(i);
                    frameLayout.addView(textView, tzg.d(-1, 24.0f, 48, z ? 16.0f : 72.0f, 8.0f, z ? 72.0f : 16.0f, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    qsd.X(this.L, ord.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i);
                    frameLayout.addView(this.L, tzg.d(-1, 22.0f, 48, z ? 16.0f : 72.0f, 32.0f, z ? 72.0f : 16.0f, 0.0f));
                    frameLayout.setOnClickListener(new f1f(this, b2));
                    this.K = frameLayout;
                }
                TextView textView3 = this.J;
                String str = this.H;
                if (str == null) {
                    str = qo6.M0(2131742541, null);
                }
                textView3.setText(str);
                this.L.setText(this.y);
                arrayList.add(lce.F(an.M(12.0f)));
                wdeVar.V();
                FrameLayout frameLayout2 = this.K;
                lce lceVar2 = new lce(-1);
                lceVar2.c = frameLayout2;
                lceVar2.A = 60;
                arrayList.add(lceVar2);
                wdeVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = q57.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    float f3 = f2;
                    TLRPC.User b22 = getMessagesController().b2(Long.valueOf(((t9c) obj).peer.user_id));
                    if (m0(b22) && hashSet.add(Long.valueOf(b22.id))) {
                        arrayList2.add(b22);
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
                    arrayList.add(lce.F(an.M(f)));
                    wdeVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(lce.v(qo6.M0(2131745934, null)));
                    }
                }
                lce x = lce.x(user2);
                if (TextUtils.isEmpty(lowerCase)) {
                    b = b2;
                } else {
                    x.m = an.s0(user2.first_name, user2.last_name, trim);
                    String p = zfe.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = an.s0(w50.i("@", p), null, "@".concat(trim));
                    }
                    b = b2;
                    x.G = new mn7((Object) user2, (Object) x.m, (Object) x.n, (byte) 22);
                }
                arrayList.add(x);
                i4++;
                b2 = b;
            }
            byte b3 = b2;
            if (this.P) {
                if (i4 == 0) {
                    arrayList.add(lce.F(an.M(f)));
                    wdeVar.V();
                }
                int i6 = this.H != null ? 1 : 3;
                for (int i7 = b3; i7 < i6; i7++) {
                    arrayList.add(lce.q((-1) - i7, 18));
                }
            }
            if (i4 > 0 || this.P) {
                wdeVar.U();
            }
            if (this.P || i4 > 0 || TextUtils.isEmpty(lowerCase)) {
                return;
            }
            String M0 = qo6.M0(2131745363, null);
            Object[] objArr = new Object[1];
            objArr[b3] = lowerCase;
            arrayList.add(b52.i(qo6.a0(null, null, 2131742447, objArr), M0));
        }
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(this.e == null ? 2131742442 : 2131742340, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yde
    public final void j0(lce lceVar, View view) {
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            at7.b0(i).a.b(new xo0(i, user.id, (byte) 2));
            an.x1(this.R);
            u0(null, user);
        }
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    public final void n0(String str) {
        String t0 = t0(str);
        if (this.isFinished || this.R == null || t0 == null) {
            return;
        }
        if (t0.startsWith("@")) {
            int i = this.currentAccount;
            kq7.w1(i).e2().a(t0.substring(1), null, new dt0(i, (Object) new g1f(this, (byte) 1), (byte) 6));
            return;
        }
        this.R.setText(t0);
        n7 n7Var = this.R;
        n7Var.setSelection(n7Var.length());
        an.x1(this.R);
        u0(t0, null);
    }

    public final void o0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        dt0 dt0Var = new dt0((Object) this, i, (byte) 7);
        gjd gjdVar = new gjd();
        gjdVar.endpoint = "/api/v3/dns/records";
        gjdVar.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(gjdVar, new oc((byte) 0), new vi2((Object) str, (Object) dt0Var, (byte) 22), kq7.w1(i2).x3, 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zg9 zg9Var = this.h0;
        if (zg9Var == null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        zg9Var.e();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.r = true;
        zg9 zg9Var = this.h0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.h0);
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
        getNotificationCenter().n(this.M, e38.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            an.r(runnable);
        }
        lb5 lb5Var = this.n;
        if (lb5Var != null) {
            lb5Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final w9f onInsetsInternal(View view, w9f w9fVar) {
        this.f0 = w9fVar.a.f(8).d;
        return super.onInsetsInternal(view, w9fVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        zg9 zg9Var = this.h0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.h0);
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
            q0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
        alertDialog$Builder.j(qo6.M0(2131746865, null), new i1f(this));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        int i2 = ord.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ord.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            ze9 ze9Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(ze9Var);
            this.X.addPrimaryClipChangedListener(ze9Var);
        }
        s0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(ord.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{ord.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                ord.B1(getThemedColor(ord.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        an.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        w0();
    }

    public final void p0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction == null || !c.b(this.f, cVar.A())) {
            this.h = false;
            x51 b0 = x51.b0(this);
            if (str2 == null) {
                str2 = qo6.M0(2131742615, null);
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
        pxe.V0(getParentActivity(), this.currentAccount, wallettransaction, new yy1(this, cVar, user, str, (byte) 2), new sib(this, (byte) 17), null, null, getResourceProvider());
    }

    public final void q0() {
        if (getParentActivity() == null || this.h0 != null || this.T == null) {
            return;
        }
        an.x1(this.R);
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.h0 = zg9.k(this, this.T, new vb((byte) 15), new g1f(this, (byte) 0), new h1f(this, (byte) 0));
        }
    }

    public final void r0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (TextUtils.isEmpty(str) || this.y != null || this.H != null) {
            za zaVar = this.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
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
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(dialog.id));
                if (m0(b2) && (((r = zfe.r(b2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = zfe.p(b2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                    if (hashSet.add(Long.valueOf(b2.id))) {
                        arrayList.add(b2);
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
                if (m0(user) && hashSet.add(Long.valueOf(user.id))) {
                    arrayList.add(user);
                }
            }
        }
        za zaVar2 = this.a;
        if (zaVar2 != null) {
            zaVar2.j3.O(true);
        }
    }

    public final void s0(boolean z) {
        if (this.r || this.R == null || this.T == null) {
            return;
        }
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            this.W = clipboardManager.hasPrimaryClip();
        } else {
            this.W = false;
        }
        x0(z);
    }

    public final void u0(String str, TLRPC.User user) {
        c1f c1fVar;
        if (this.e == null) {
            if (user != null) {
                c1fVar = new c1f(user);
            } else {
                c1f c1fVar2 = new c1f(str);
                c1fVar2.I0(TextUtils.equals(str, this.y) ? this.H : null);
                c1fVar = c1fVar2;
            }
            presentFragment(c1fVar);
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.d0.setLoading(true);
        c F = c.F(this.currentAccount);
        mn7 mn7Var = new mn7((Object) this, (Object) F, (Object) user, (byte) 21);
        if (user != null) {
            F.q0(user, new en7(this, mn7Var, (byte) 22));
        } else {
            mn7Var.a(str);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.F(this.currentAccount).A();
    }

    public final void w0() {
        int max = Math.max(0, this.f0 - this.e0);
        za zaVar = this.a;
        if (zaVar != null) {
            wi0.i(zaVar, getSimpleGlassTopInset(), this.e0, a.getCurrentActionBarHeight(), an.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(an.M(14.0f), an.M(10.0f), an.M(14.0f), an.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = an.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(d93.h).start();
                this.g0 = max;
            }
        }
    }

    public final void x0(boolean z) {
        int M;
        if (this.T != null) {
            boolean z2 = this.R.length() == 0;
            boolean z3 = z2 && this.W;
            if (this.U != z3 || !z) {
                this.U = z3;
                l0(this.S, z3, z);
            }
            if (this.V != z2 || !z) {
                this.V = z2;
                l0(this.T, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.R.getLayoutParams();
            if (this.U) {
                this.S.measure(0, 0);
                M = this.S.getMeasuredWidth() + an.M(70.0f);
            } else {
                M = an.M(this.V ? 60.0f : 8.0f);
            }
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
