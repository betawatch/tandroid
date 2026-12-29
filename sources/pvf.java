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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pvf extends i8f {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public c3b Q;
    public l7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public w61 d0;
    public TL_wallet.nftItem e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public t99 h0;
    public s45 n;
    public boolean r;
    public q5a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final lx2 M = new lx2(this, 7);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final s79 Y = new s79(this, 1);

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
            view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(i63.h).withEndAction(new f18((Object) view, z, (byte) 27)).start();
        } else {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static boolean m0(k2d k2dVar) {
        return (k2dVar == null || k2dVar.bot || k2dVar.self || faf.z(k2dVar) || faf.C(k2dVar.id)) ? false : true;
    }

    public static String t0(String str) {
        Uri y1 = wrf.y1(str);
        if ("ton".equalsIgnoreCase(y1.getScheme())) {
            if ("transfer".equalsIgnoreCase(y1.getAuthority()) && y1.getPathSegments().size() == 1) {
                String str2 = y1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        }
        if (!wrf.F0(y1)) {
            return null;
        }
        String z1 = wrf.z1(y1);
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

    @Override // i8f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        xa xaVar = this.a;
        byte b = 0;
        xaVar.j3.r = false;
        xaVar.l(new aua(this, (byte) 24));
        c3b c3bVar = new c3b((byte) 13, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.R = l7Var;
        ane.X(l7Var, yle.A6, getResourceProvider());
        l7 l7Var2 = this.R;
        wme K = ane.K(0.72f, yle.B6);
        ane.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(fj6.M0(2131742606, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        c3bVar.addView(this.R, euh.d(-1, -1.0f, ex7.D1, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(fj6.M0(2131742443, null));
        TextView textView2 = this.S;
        int i = yle.h6;
        ane.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(nm.o());
        this.S.setGravity(17);
        this.S.setSingleLine(true);
        this.S.setMinWidth(nm.M(58.0f));
        this.S.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        int q1 = yle.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = nm.M(16.0f);
        int q12 = yle.q1(0.18f, getThemedColor(i));
        ane.R(textView3, yle.h0(M, M, M, M, q1, q12, q12), ane.K(0.1f, i), ane.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new kvf(this, (byte) 2));
        u0i.b(this.S, 0.04f, 1.2f);
        c3bVar.addView(this.S, euh.d(-2, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new w5f(this, (byte) 6));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(R.drawable.scan_qr);
        ane.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        ane.R(this.T, yle.d0(yle.q1(0.12f, getThemedColor(i)), 1, -1), null, ane.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(fj6.M0(2131742414, null));
        this.T.setOnClickListener(new kvf(this, (byte) 3));
        c3bVar.addView(this.T, euh.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        s0(false);
        this.Q = c3bVar;
        q5a q5aVar = new q5a(true);
        this.x = q5aVar;
        q5aVar.a = new ovf(this, b);
        getNotificationCenter().b(this.M, ex7.U0);
        zz6.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        cn7.c0(i2).a.b(new mu(i2, (int) b, (Object) new jvf(this), (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(nm.M(14.0f), nm.M(10.0f), nm.M(14.0f), nm.M(10.0f));
        int themedColor = getThemedColor(yle.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, themedColor), themedColor, themedColor}));
        w61 w61Var = new w61(getResourceProvider(), context, true);
        w61Var.setRoundRadius(24);
        this.d0 = w61Var;
        w61Var.setText(fj6.M0(2131742562, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new kvf(this, 1 == true ? 1 : 0));
        w61 w61Var2 = this.d0;
        if (w61Var2 != null) {
            w61Var2.setEnabled(this.y != null);
        }
        this.Z.addView(this.d0, euh.e(-1, 48, ex7.D1));
        ((FrameLayout) this.fragmentView).addView(this.Z, euh.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // i8f
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        float f;
        ArrayList arrayList2;
        byte b;
        if (this.Q != null) {
            arrayList.add(v6f.F(nm.M(4.0f)));
            f8fVar.V();
            arrayList.add(v6f.v(fj6.M0(2131742427, null)));
            c3b c3bVar = this.Q;
            v6f v6fVar = new v6f(-1);
            v6fVar.c = c3bVar;
            v6fVar.A = 50;
            arrayList.add(v6fVar);
            f8fVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f2 = 12.0f;
            byte b2 = 0;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(yle.d0(getThemedColor(yle.c6), 2, -1));
                    boolean z = fj6.a0;
                    int i = z ? 5 : 3;
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = yle.I(nm.M(46.0f), getThemedColor(yle.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new wo2(I, getParentActivity().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
                    frameLayout.addView(imageView, euh.d(46, 46.0f, i | 16, z ? 0.0f : 11.0f, 0.0f, z ? 11.0f : 0.0f, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    sh4.u(16.0f, 2131742506, 1, textView, null);
                    ane.X(textView, yle.A6, getResourceProvider());
                    textView.setTypeface(nm.o());
                    textView.setSingleLine();
                    textView.setGravity(i);
                    frameLayout.addView(textView, euh.d(-1, 24.0f, 48, z ? 16.0f : 72.0f, 8.0f, z ? 72.0f : 16.0f, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    ane.X(this.L, yle.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i);
                    frameLayout.addView(this.L, euh.d(-1, 22.0f, 48, z ? 16.0f : 72.0f, 32.0f, z ? 72.0f : 16.0f, 0.0f));
                    frameLayout.setOnClickListener(new kvf(this, b2));
                    this.K = frameLayout;
                }
                TextView textView3 = this.J;
                String str = this.H;
                if (str == null) {
                    str = fj6.M0(2131742506, null);
                }
                textView3.setText(str);
                this.L.setText(this.y);
                arrayList.add(v6f.F(nm.M(12.0f)));
                f8fVar.V();
                FrameLayout frameLayout2 = this.K;
                v6f v6fVar2 = new v6f(-1);
                v6fVar2.c = frameLayout2;
                v6fVar2.A = 60;
                arrayList.add(v6fVar2);
                f8fVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = zz6.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    float f3 = f2;
                    k2d b22 = getMessagesController().b2(Long.valueOf(((mvc) obj).peer.user_id));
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
                    k2d k2dVar = (k2d) obj2;
                    if (hashSet.add(Long.valueOf(k2dVar.id))) {
                        arrayList2.add(k2dVar);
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
                k2d k2dVar2 = (k2d) obj3;
                if (i4 == 0) {
                    arrayList.add(v6f.F(nm.M(f)));
                    f8fVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(v6f.v(fj6.M0(2131745901, null)));
                    }
                }
                v6f x = v6f.x(k2dVar2);
                if (TextUtils.isEmpty(lowerCase)) {
                    b = b2;
                } else {
                    x.m = nm.s0(k2dVar2.first_name, k2dVar2.last_name, trim);
                    String p = faf.p(k2dVar2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = nm.s0(h50.i("@", p), null, "@".concat(trim));
                    }
                    b = b2;
                    x.G = new wy6((Object) k2dVar2, (Object) x.m, (Object) x.n, (byte) 24);
                }
                arrayList.add(x);
                i4++;
                b2 = b;
            }
            byte b3 = b2;
            if (this.P) {
                if (i4 == 0) {
                    arrayList.add(v6f.F(nm.M(f)));
                    f8fVar.V();
                }
                int i6 = this.H != null ? 1 : 3;
                for (int i7 = b3; i7 < i6; i7++) {
                    arrayList.add(v6f.q((-1) - i7, 18));
                }
            }
            if (i4 > 0 || this.P) {
                f8fVar.U();
            }
            if (this.P || i4 > 0 || TextUtils.isEmpty(lowerCase)) {
                return;
            }
            String M0 = fj6.M0(2131745330, null);
            Object[] objArr = new Object[1];
            objArr[b3] = lowerCase;
            arrayList.add(e32.i(fj6.a0(null, null, 2131742412, objArr), M0));
        }
    }

    @Override // i8f
    public final CharSequence i0() {
        return fj6.M0(this.e == null ? 2131742407 : 2131742305, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // i8f
    public final void j0(v6f v6fVar, View view) {
        Object obj = v6fVar.H;
        if (obj instanceof k2d) {
            k2d k2dVar = (k2d) obj;
            int i = this.currentAccount;
            cn7.c0(i).a.b(new bo0(i, k2dVar.id, (byte) 2));
            nm.x1(this.R);
            u0(k2dVar, null);
        }
    }

    @Override // i8f
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    public final void n0(String str) {
        String t0 = t0(str);
        if (this.isFinished || this.R == null || t0 == null) {
            return;
        }
        if (t0.startsWith("@")) {
            int i = this.currentAccount;
            mk7.w1(i).e2().a(t0.substring(1), null, new fs0(i, (Object) new lvf(this, (byte) 1), (byte) 6));
            return;
        }
        this.R.setText(t0);
        l7 l7Var = this.R;
        l7Var.setSelection(l7Var.length());
        nm.x1(this.R);
        u0(null, t0);
    }

    public final void o0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        fs0 fs0Var = new fs0((Object) this, i, (byte) 7);
        aee aeeVar = new aee();
        aeeVar.endpoint = "/api/v3/dns/records";
        aeeVar.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(aeeVar, new lc((byte) 0), new kg2((Object) str, (Object) fs0Var, (byte) 22), mk7.w1(i2).x3, 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        t99 t99Var = this.h0;
        if (t99Var == null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        t99Var.e();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.r = true;
        t99 t99Var = this.h0;
        if (t99Var != null) {
            t99Var.g();
            nm.F2(this.h0);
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
        getNotificationCenter().n(this.M, ex7.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            nm.r(runnable);
        }
        s45 s45Var = this.n;
        if (s45Var != null) {
            s45Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final b4g onInsetsInternal(View view, b4g b4gVar) {
        this.f0 = b4gVar.a.f(8).d;
        return super.onInsetsInternal(view, b4gVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        t99 t99Var = this.h0;
        if (t99Var != null) {
            t99Var.g();
            nm.F2(this.h0);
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
        alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746034, null));
        alertDialog$Builder.j(fj6.M0(2131746832, null), new jvf(this));
        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
        int i2 = yle.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, yle.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            s79 s79Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(s79Var);
            this.X.addPrimaryClipChangedListener(s79Var);
        }
        s0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(yle.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{yle.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                yle.B1(getThemedColor(yle.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        nm.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        w0();
    }

    public final void p0(c cVar, k2d k2dVar, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction == null || !c.b(this.f, cVar.A())) {
            this.h = false;
            v41 b0 = v41.b0(this);
            if (str2 == null) {
                str2 = fj6.M0(2131742580, null);
            }
            b0.f0(str2, false);
            return;
        }
        if (k2dVar != null) {
            TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
            wallettransactionpeeruser.user_id = k2dVar.id;
            wallettransactionpeeruser.address = str;
            wallettransaction.peer = wallettransactionpeeruser;
        }
        wrf.V0(getParentActivity(), this.currentAccount, wallettransaction, new ex1(this, cVar, k2dVar, str, (byte) 2), new h9b(this, (byte) 17), null, null, getResourceProvider());
    }

    public final void q0() {
        if (getParentActivity() == null || this.h0 != null || this.T == null) {
            return;
        }
        nm.x1(this.R);
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.h0 = t99.k(this, this.T, new tb((byte) 15), new lvf(this, (byte) 0), new mvf(this, (byte) 0));
        }
    }

    public final void r0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (TextUtils.isEmpty(str) || this.y != null || this.H != null) {
            xa xaVar = this.a;
            if (xaVar != null) {
                xaVar.j3.O(true);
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
            g0c g0cVar = (g0c) obj;
            if (g0cVar != null && g0cVar.id > 0) {
                k2d b2 = getMessagesController().b2(Long.valueOf(g0cVar.id));
                if (m0(b2) && (((r = faf.r(b2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = faf.p(b2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
            if (tLObject instanceof k2d) {
                k2d k2dVar = (k2d) tLObject;
                if (m0(k2dVar) && hashSet.add(Long.valueOf(k2dVar.id))) {
                    arrayList.add(k2dVar);
                }
            }
        }
        xa xaVar2 = this.a;
        if (xaVar2 != null) {
            xaVar2.j3.O(true);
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

    public final void u0(k2d k2dVar, String str) {
        gvf gvfVar;
        if (this.e == null) {
            if (k2dVar != null) {
                gvfVar = new gvf(k2dVar);
            } else {
                gvf gvfVar2 = new gvf(str);
                gvfVar2.I0(TextUtils.equals(str, this.y) ? this.H : null);
                gvfVar = gvfVar2;
            }
            presentFragment(gvfVar);
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.d0.setLoading(true);
        c F = c.F(this.currentAccount);
        wy6 wy6Var = new wy6((Object) this, (Object) F, (Object) k2dVar, (byte) 25);
        if (k2dVar != null) {
            F.p0(k2dVar, new fh7(this, wy6Var, (byte) 23));
        } else {
            wy6Var.a(str);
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
        xa xaVar = this.a;
        if (xaVar != null) {
            di0.i(xaVar, getSimpleGlassTopInset(), this.e0, a.getCurrentActionBarHeight(), nm.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(nm.M(14.0f), nm.M(10.0f), nm.M(14.0f), nm.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = nm.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(i63.h).start();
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
                M = this.S.getMeasuredWidth() + nm.M(70.0f);
            } else {
                M = nm.M(this.V ? 60.0f : 8.0f);
            }
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
