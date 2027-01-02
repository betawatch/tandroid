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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j3g extends lgf {
    public String H;
    public int I;
    public TextView J;
    public FrameLayout K;
    public TextView L;
    public int N;
    public Runnable O;
    public boolean P;
    public nia Q;
    public n7 R;
    public TextView S;
    public ImageView T;
    public ClipboardManager X;
    public FrameLayout Z;
    public ImageView a0;
    public ShapeDrawable b0;
    public int c0;
    public e61 d0;
    public bvd e;
    public int e0;
    public String f;
    public int f0;
    public int g0;
    public boolean h;
    public a19 h0;
    public c55 n;
    public boolean r;
    public jv9 x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final yu2 M = new yu2(this, 7);
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public final az8 Y = new az8(this, 1);

    public static void j0(View view, boolean z, boolean z2) {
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
            view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(q33.h).withEndAction(new hu7((Object) view, z, (byte) 27)).start();
        } else {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static boolean k0(w8d w8dVar) {
        return (w8dVar == null || w8dVar.bot || w8dVar.self || hif.z(w8dVar) || hif.C(w8dVar.id)) ? false : true;
    }

    public static String t0(String str) {
        Uri y1 = szf.y1(str);
        if ("ton".equalsIgnoreCase(y1.getScheme())) {
            if ("transfer".equalsIgnoreCase(y1.getAuthority()) && y1.getPathSegments().size() == 1) {
                String str2 = y1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        }
        if (!szf.F0(y1)) {
            return null;
        }
        String z1 = szf.z1(y1);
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

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        za zaVar = this.a;
        zaVar.j3.r = false;
        zaVar.l(new uha(this, (byte) 25));
        nia niaVar = new nia((byte) 15, context, this);
        this.X = (ClipboardManager) context.getSystemService("clipboard");
        n7 n7Var = new n7(context);
        this.R = n7Var;
        fwe.X(n7Var, eve.A6, getResourceProvider());
        n7 n7Var2 = this.R;
        bwe K = fwe.K(0.72f, eve.B6);
        fwe.n(n7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.R.setTextSize(1, 16.0f);
        this.R.setHint(md6.M0(2131742542, null));
        this.R.setSingleLine(true);
        this.R.setBackground(null);
        this.R.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.R.setClipToPadding(true);
        this.R.setCursorWidth(1.5f);
        this.R.setGravity(16);
        this.R.setInputType(524289);
        this.R.setImeOptions(33554437);
        niaVar.addView(this.R, f2i.d(-1, -1.0f, jq7.D1, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setText(md6.M0(2131742379, null));
        TextView textView2 = this.S;
        int i = eve.h6;
        fwe.X(textView2, i, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setTypeface(pm.o());
        this.S.setGravity(17);
        this.S.setSingleLine(true);
        this.S.setMinWidth(pm.M(58.0f));
        this.S.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        int q1 = eve.q1(0.1f, getThemedColor(i));
        TextView textView3 = this.S;
        int M = pm.M(16.0f);
        int q12 = eve.q1(0.18f, getThemedColor(i));
        fwe.R(textView3, eve.h0(M, M, M, M, q1, q12, q12), fwe.K(0.1f, i), fwe.K(0.18f, i), getResourceProvider());
        this.S.setOnClickListener(new f3g(this, (byte) 2));
        bai.b(this.S, 0.04f, 1.2f);
        niaVar.addView(this.S, f2i.d(-2, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.R.addTextChangedListener(new qcb(this, (byte) 11));
        ImageView imageView = new ImageView(context);
        this.T = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.T.setImageResource(R.drawable.scan_qr);
        fwe.s(this.T, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        fwe.R(this.T, eve.d0(eve.q1(0.12f, getThemedColor(i)), 1, -1), null, fwe.K(0.12f, i), getResourceProvider());
        this.T.setContentDescription(md6.M0(2131742350, null));
        this.T.setOnClickListener(new f3g(this, (byte) 3));
        niaVar.addView(this.T, f2i.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        s0(false);
        this.Q = niaVar;
        jv9 jv9Var = new jv9(true);
        this.x = jv9Var;
        jv9Var.a = new pqf((Object) this, (byte) (1 == true ? 1 : 0));
        getNotificationCenter().b(this.M, jq7.U0);
        ut6.e0(this.currentAccount).Q0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        hg7.c0(i2).a.b(new nu(i2, 0, (Object) new e3g(this), (byte) 5));
        FrameLayout frameLayout = new FrameLayout(context);
        this.Z = frameLayout;
        frameLayout.setPadding(pm.M(14.0f), pm.M(10.0f), pm.M(14.0f), pm.M(10.0f));
        int themedColor = getThemedColor(eve.U6);
        this.Z.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, themedColor), themedColor, themedColor}));
        e61 e61Var = new e61(getResourceProvider(), context, true);
        e61Var.setRoundRadius(24);
        this.d0 = e61Var;
        e61Var.setText(md6.M0(2131742498, null));
        this.d0.setEnabled(false);
        this.d0.setOnClickListener(new f3g(this, 1 == true ? 1 : 0));
        e61 e61Var2 = this.d0;
        if (e61Var2 != null) {
            e61Var2.setEnabled(this.y != null);
        }
        this.Z.addView(this.d0, f2i.e(-1, 48, jq7.D1));
        ((FrameLayout) this.fragmentView).addView(this.Z, f2i.e(-1, 68, 87));
        this.a.j3.O(false);
        return this.fragmentView;
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        float f;
        ArrayList arrayList2;
        byte b;
        if (this.Q != null) {
            arrayList.add(zef.F(pm.M(4.0f)));
            jgfVar.V();
            arrayList.add(zef.v(md6.M0(2131742363, null)));
            nia niaVar = this.Q;
            zef zefVar = new zef(-1);
            zefVar.c = niaVar;
            zefVar.A = 50;
            arrayList.add(zefVar);
            jgfVar.U();
            String trim = this.R.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f2 = 12.0f;
            byte b2 = 0;
            if (this.y != null) {
                if (this.K == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(eve.d0(getThemedColor(eve.c6), 2, -1));
                    boolean z = md6.a0;
                    int i = z ? 5 : 3;
                    ImageView imageView = new ImageView(getParentActivity());
                    this.a0 = imageView;
                    ShapeDrawable I = eve.I(pm.M(46.0f), getThemedColor(eve.xi));
                    this.b0 = I;
                    imageView.setImageDrawable(new mm2(I, getParentActivity().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
                    frameLayout.addView(imageView, f2i.d(46, 46.0f, i | 16, z ? 0.0f : 11.0f, 0.0f, z ? 11.0f : 0.0f, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.J = textView;
                    vd4.v(16.0f, 2131742442, 1, textView, null);
                    fwe.X(textView, eve.A6, getResourceProvider());
                    textView.setTypeface(pm.o());
                    textView.setSingleLine();
                    textView.setGravity(i);
                    frameLayout.addView(textView, f2i.d(-1, 24.0f, 48, z ? 16.0f : 72.0f, 8.0f, z ? 72.0f : 16.0f, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.L = textView2;
                    textView2.setTextSize(1, 14.0f);
                    fwe.X(this.L, eve.s6, getResourceProvider());
                    this.L.setSingleLine();
                    this.L.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.L.setGravity(i);
                    frameLayout.addView(this.L, f2i.d(-1, 22.0f, 48, z ? 16.0f : 72.0f, 32.0f, z ? 72.0f : 16.0f, 0.0f));
                    frameLayout.setOnClickListener(new f3g(this, b2));
                    this.K = frameLayout;
                }
                TextView textView3 = this.J;
                String str = this.H;
                if (str == null) {
                    str = md6.M0(2131742442, null);
                }
                textView3.setText(str);
                this.L.setText(this.y);
                arrayList.add(zef.F(pm.M(12.0f)));
                jgfVar.V();
                FrameLayout frameLayout2 = this.K;
                zef zefVar2 = new zef(-1);
                zefVar2.c = frameLayout2;
                zefVar2.A = 60;
                arrayList.add(zefVar2);
                jgfVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = ut6.e0(this.currentAccount).m1;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    float f3 = f2;
                    w8d b22 = getMessagesController().b2(Long.valueOf(((z1d) obj).peer.user_id));
                    if (k0(b22) && hashSet.add(Long.valueOf(b22.id))) {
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
                    w8d w8dVar = (w8d) obj2;
                    if (hashSet.add(Long.valueOf(w8dVar.id))) {
                        arrayList2.add(w8dVar);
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
                w8d w8dVar2 = (w8d) obj3;
                if (i4 == 0) {
                    arrayList.add(zef.F(pm.M(f)));
                    jgfVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        arrayList.add(zef.v(md6.M0(2131745901, null)));
                    }
                }
                zef x = zef.x(w8dVar2);
                if (TextUtils.isEmpty(lowerCase)) {
                    b = b2;
                } else {
                    x.m = pm.s0(w8dVar2.first_name, w8dVar2.last_name, trim);
                    String p = hif.p(w8dVar2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = pm.s0(b50.i("@", p), null, "@".concat(trim));
                    }
                    b = b2;
                    x.G = new rq6((Object) w8dVar2, (Object) x.m, (Object) x.n, (byte) 24);
                }
                arrayList.add(x);
                i4++;
                b2 = b;
            }
            byte b3 = b2;
            if (this.P) {
                if (i4 == 0) {
                    arrayList.add(zef.F(pm.M(f)));
                    jgfVar.V();
                }
                int i6 = this.H != null ? 1 : 3;
                for (int i7 = b3; i7 < i6; i7++) {
                    arrayList.add(zef.q((-1) - i7, 18));
                }
            }
            if (i4 > 0 || this.P) {
                jgfVar.U();
            }
            if (this.P || i4 > 0 || TextUtils.isEmpty(lowerCase)) {
                return;
            }
            String M0 = md6.M0(2131745330, null);
            Object[] objArr = new Object[1];
            objArr[b3] = lowerCase;
            arrayList.add(n12.i(md6.a0(null, null, 2131742348, objArr), M0));
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(this.e == null ? 2131742343 : 2131742241, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        Object obj = zefVar.H;
        if (obj instanceof w8d) {
            w8d w8dVar = (w8d) obj;
            int i = this.currentAccount;
            hg7.c0(i).a.b(new sn0(i, w8dVar.id, (byte) 2));
            pm.x1(this.R);
            u0(w8dVar, null);
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0(String str) {
        String t0 = t0(str);
        if (this.isFinished || this.R == null || t0 == null) {
            return;
        }
        if (t0.startsWith("@")) {
            int i = this.currentAccount;
            rd7.w1(i).e2().Q(t0.substring(1), null, new ur0(i, (Object) new g3g(this, (byte) 1), (byte) 6));
            return;
        }
        this.R.setText(t0);
        n7 n7Var = this.R;
        n7Var.setSelection(n7Var.length());
        pm.x1(this.R);
        u0(null, t0);
    }

    public final void m0(int i, String str) {
        this.O = null;
        int i2 = this.currentAccount;
        ur0 ur0Var = new ur0((Object) this, i, (byte) 7);
        jne jneVar = new jne();
        jneVar.endpoint = "/api/v3/dns/records";
        jneVar.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.I = ConnectionsManager.getInstance(i2).sendRequestTyped(jneVar, new mc((byte) 0), new de2((Object) str, (Object) ur0Var, (byte) 22), rd7.w1(i2).x3, 0);
    }

    public final void n0(c cVar, w8d w8dVar, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.d0.setLoading(false);
        if (wallettransaction == null || !c.b(this.f, cVar.A())) {
            this.h = false;
            d41 b0 = d41.b0(this);
            if (str2 == null) {
                str2 = md6.M0(2131742516, null);
            }
            b0.g0(str2, false);
            return;
        }
        if (w8dVar != null) {
            pcd pcdVar = new pcd();
            pcdVar.user_id = w8dVar.id;
            pcdVar.address = str;
            wallettransaction.peer = pcdVar;
        }
        szf.V0(getParentActivity(), this.currentAccount, wallettransaction, new qv1(this, cVar, w8dVar, str, (byte) 2), new kxa(this, (byte) 17), null, null, getResourceProvider());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a19 a19Var = this.h0;
        if (a19Var == null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        a19Var.e();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.r = true;
        a19 a19Var = this.h0;
        if (a19Var != null) {
            a19Var.g();
            pm.F2(this.h0);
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
        getNotificationCenter().n(this.M, jq7.U0);
        Runnable runnable = this.O;
        if (runnable != null) {
            pm.r(runnable);
        }
        c55 c55Var = this.n;
        if (c55Var != null) {
            c55Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = i4;
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mbg onInsetsInternal(View view, mbg mbgVar) {
        this.f0 = mbgVar.a.f(8).d;
        return super.onInsetsInternal(view, mbgVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.Y);
        }
        a19 a19Var = this.h0;
        if (a19Var != null) {
            a19Var.g();
            pm.F2(this.h0);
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
        alertDialog$Builder.a.X = pm.X2(md6.M0(2131746034, null));
        alertDialog$Builder.j(md6.M0(2131746832, null), new e3g(this));
        alertDialog$Builder.g(md6.M0(2131751695, null), null);
        int i2 = eve.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eve.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.X;
        if (clipboardManager != null) {
            az8 az8Var = this.Y;
            clipboardManager.removePrimaryClipChangedListener(az8Var);
            this.X.addPrimaryClipChangedListener(az8Var);
        }
        s0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(eve.U6)) != this.c0) {
                this.c0 = themedColor;
                ((GradientDrawable) this.Z.getBackground()).setColors(new int[]{eve.q1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.b0;
            if (shapeDrawable != null) {
                eve.B1(getThemedColor(eve.xi), shapeDrawable);
                ImageView imageView = this.a0;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        pm.F2(this.navigationBarFadeView);
        this.navigationBarFadeView = null;
        w0();
    }

    public final void p0() {
        if (getParentActivity() == null || this.h0 != null || this.T == null) {
            return;
        }
        pm.x1(this.R);
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.h0 = a19.k(this, this.T, new vb((byte) 15), new g3g(this, (byte) 0), new h3g(this, (byte) 0));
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
            krb krbVar = (krb) obj;
            if (krbVar != null && krbVar.id > 0) {
                w8d b2 = getMessagesController().b2(Long.valueOf(krbVar.id));
                if (k0(b2) && (((r = hif.r(b2)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = hif.p(b2)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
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
            if (tLObject instanceof w8d) {
                w8d w8dVar = (w8d) tLObject;
                if (k0(w8dVar) && hashSet.add(Long.valueOf(w8dVar.id))) {
                    arrayList.add(w8dVar);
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

    public final void u0(w8d w8dVar, String str) {
        b3g b3gVar;
        if (this.e == null) {
            if (w8dVar != null) {
                b3gVar = new b3g(w8dVar);
            } else {
                b3g b3gVar2 = new b3g(str);
                b3gVar2.I0(TextUtils.equals(str, this.y) ? this.H : null);
                b3gVar = b3gVar2;
            }
            presentFragment(b3gVar);
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.d0.setLoading(true);
        c F = c.F(this.currentAccount);
        rq6 rq6Var = new rq6((Object) this, (Object) F, (Object) w8dVar, (byte) 25);
        if (w8dVar != null) {
            F.p0(w8dVar, new pa7(this, rq6Var, (byte) 23));
        } else {
            rq6Var.a(str);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(bvd bvdVar) {
        this.e = bvdVar;
        this.f = c.F(this.currentAccount).A();
    }

    public final void w0() {
        int max = Math.max(0, this.f0 - this.e0);
        za zaVar = this.a;
        if (zaVar != null) {
            wh0.i(zaVar, getSimpleGlassTopInset(), this.e0, a.getCurrentActionBarHeight(), pm.M(68.0f) + max);
        }
        FrameLayout frameLayout = this.Z;
        if (frameLayout != null) {
            frameLayout.setPadding(pm.M(14.0f), pm.M(10.0f), pm.M(14.0f), pm.M(10.0f) + this.e0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Z.getLayoutParams();
            layoutParams.height = pm.M(68.0f) + this.e0;
            this.Z.setLayoutParams(layoutParams);
            if (this.g0 != max) {
                this.Z.animate().cancel();
                this.Z.animate().translationY(-max).setDuration(320L).setInterpolator(q33.h).start();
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
                j0(this.S, z3, z);
            }
            if (this.V != z2 || !z) {
                this.V = z2;
                j0(this.T, z2, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.R.getLayoutParams();
            if (this.U) {
                this.S.measure(0, 0);
                M = this.S.getMeasuredWidth() + pm.M(70.0f);
            } else {
                M = pm.M(this.V ? 60.0f : 8.0f);
            }
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.R.setLayoutParams(layoutParams);
            }
        }
    }
}
