// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nia extends e implements nt7, as5, pn6, sa4 {
    public k66 E;
    public gia F;
    public pc0 G;
    public bf0 H;
    public FrameLayout I;
    public FrameLayout J;
    public ImageView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public boolean O;
    public View P;
    public View Q;
    public int R;
    public ofa S;
    public int T;
    public boolean U;
    public ValueAnimator V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final dn0 a;
    public float a0;
    public x91 b;
    public float b0;
    public fhc c;
    public final ArrayList c0;
    public usa d;
    public int d0;
    public usa e;
    public int e0;
    public fia f;
    public int f0;
    public boolean g0;
    public bs5 h;
    public AnimatorSet n;
    public yf5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public nia(Bundle bundle) {
        super(bundle);
        this.a = new dn0(0, this, j63.h, 350L, false);
        this.R = 0;
        this.Y = -1.0f;
        this.c0 = new ArrayList();
        this.f0 = -1;
        this.g0 = true;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            a0();
        }
    }

    @Override // pn6
    public final k35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // as5
    public final void I(float f) {
        yf5 yf5Var = this.r;
        if (yf5Var == null) {
            return;
        }
        yf5Var.setProgress(f);
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
        yf5 yf5Var = this.r;
        if (yf5Var == null) {
            return;
        }
        yf5Var.setProgress(0.0f);
    }

    @Override // as5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1((as5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void a0() {
        nsa nsaVar;
        boolean z;
        if (!this.O || (z = (nsaVar = this.simpleActionBar).N) == this.g0) {
            return;
        }
        this.g0 = z;
        nsaVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(ag6.M0(z ? 2131754874 : 2131746174, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(ArrayList arrayList) {
        byte b;
        byte b2 = 0;
        int i = 0;
        if (this.d.x()) {
            arrayList.add(rfc.E(a.getCurrentActionBarHeight()));
            fia fiaVar = this.f;
            ArrayList arrayList2 = fiaVar.d;
            ArrayList arrayList3 = fiaVar.w;
            if (fiaVar.x) {
                ArrayList arrayList4 = fiaVar.r;
                int size = arrayList4.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    CharSequence charSequence = (CharSequence) fiaVar.n.get(i2);
                    int i5 = wia.b;
                    rfc L = rfc.L(wia.class);
                    L.m = charSequence;
                    L.H = (wy8) obj;
                    arrayList.add(L);
                    i2 = i4;
                }
                if (fiaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(rfc.s(ag6.M0(2131745154, null)));
                ArrayList arrayList5 = fiaVar.s;
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    int i6 = i2 + 1;
                    CharSequence charSequence2 = (CharSequence) fiaVar.n.get(i2);
                    int i7 = wia.b;
                    rfc L2 = rfc.L(wia.class);
                    L2.m = charSequence2;
                    L2.H = (xg7) obj2;
                    arrayList.add(L2);
                    i2 = i6;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(rfc.s(ag6.M0(2131745141, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof wy8) {
                        wy8 wy8Var = (wy8) obj3;
                        String str = wy8Var.a;
                        int i9 = wia.b;
                        rfc L3 = rfc.L(wia.class);
                        L3.m = str;
                        L3.H = wy8Var;
                        arrayList.add(L3);
                    } else if (obj3 instanceof xg7) {
                        xg7 xg7Var = (xg7) obj3;
                        String str2 = xg7Var.a;
                        int i10 = wia.b;
                        rfc L4 = rfc.L(wia.class);
                        L4.m = str2;
                        L4.H = xg7Var;
                        arrayList.add(L4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(rfc.s(ag6.M0(2131745154, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                xg7 xg7Var2 = (xg7) arrayList2.get(b2);
                String str3 = xg7Var2.a;
                int i11 = wia.b;
                rfc L5 = rfc.L(wia.class);
                L5.m = str3;
                L5.H = xg7Var2;
                arrayList.add(L5);
                b2++;
            }
            return;
        }
        arrayList.add(rfc.n(this.x, rt7.R2));
        this.c0.clear();
        int i12 = 0;
        while (true) {
            b = 4;
            if (i12 >= 4) {
                break;
            }
            if (nic.h(i12).o() && this.currentAccount != i12) {
                this.c0.add(Integer.valueOf(i12));
            }
            i12++;
        }
        Collections.sort(this.c0, new cr7((byte) 26));
        Set set = getMessagesController().x3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(lia.i(ag6.M0(2131749289, null), ag6.M0(2131749290, null), null, null, ag6.M0(2131749291, null), new dia(this, b2)));
            arrayList.add(rfc.D(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(lia.i(ag6.a0(null, null, 2131752113, wub.l(new StringBuilder("+"), getUserConfig().f().phone, nd8.g())), pl.P2(ag6.M0(2131752112, null), -1, 0, new cia(this, b3), null), ag6.M0(2131752110, null), new dia(this, b3), d2b.f2(ag6.M0(2131752108, null)), new dia(this, (byte) 2)));
            arrayList.add(rfc.D(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(lia.i(ag6.M0(2131742302, null), ag6.M0(2131742301, null), ag6.M0(2131742300, null), new dia(this, (byte) 3), ag6.M0(2131742299, null), new dia(this, b)));
            arrayList.add(rfc.D(null));
        }
        if (this.c0.size() > 0) {
            cq1.p(2131745164, null, arrayList);
            for (int i13 = 0; i13 < this.c0.size(); i13++) {
                int intValue = ((Integer) this.c0.get(i13)).intValue();
                int i14 = hia.b;
                rfc L6 = rfc.L(hia.class);
                L6.d = i13;
                L6.A = intValue;
                arrayList.add(L6);
            }
            arrayList.add(rfc.D(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().n4.x0.f) {
            c D = c.D(this.currentAccount);
            int i15 = lvb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = ag6.M0(2131742786, null);
            int i16 = dsb.W;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(nic.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = dsb.b(M0);
            }
            arrayList.add(jia.i(25, 0, 0, i15, charSequence3, null, D.A() > 0 ? c.s(D.A(), false) : null));
            arrayList.add(rfc.D(null));
        }
        arrayList.add(jia.i(1, -14899731, -15431455, R.drawable.settings_account, ag6.M0(2131745166, null), ag6.M0(2131745165, null), null));
        arrayList.add(jia.i(2, -1007845, -1996271, R.drawable.settings_chat, ag6.M0(2131745162, null), ag6.M0(2131745161, null), null));
        arrayList.add(jia.i(3, -11154873, -14175180, R.drawable.settings_privacy, ag6.M0(2131745143, null), ag6.M0(2131745142, null), null));
        arrayList.add(jia.i(5, -765355, -2148011, R.drawable.settings_sounds, ag6.M0(2131745147, null), ag6.M0(2131745146, null), null));
        arrayList.add(jia.i(6, -11565578, -13276952, R.drawable.settings_data, ag6.M0(2131745160, null), ag6.M0(2131745159, null), null));
        arrayList.add(jia.i(7, -14899731, -15497247, R.drawable.settings_folders, ag6.M0(2131745153, null), ag6.M0(2131745152, null), null));
        arrayList.add(jia.i(8, -13451058, -14836538, R.drawable.settings_devices, ag6.M0(2131745157, null), ag6.M0(2131745156, null), null));
        arrayList.add(jia.i(9, -881871, -1940716, R.drawable.settings_power, ag6.M0(2131745145, null), ag6.M0(2131745144, null), null));
        arrayList.add(jia.i(10, -3903756, -6335009, R.drawable.settings_language, ag6.M0(2131745150, null), ag6.j0(), null));
        arrayList.add(rfc.D(null));
        if (!z && getMessagesController().n4.x0.f) {
            c D2 = c.D(this.currentAccount);
            int i17 = lvb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = ag6.M0(2131742786, null);
            int i18 = dsb.W;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(nic.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence4 = dsb.b(M02);
            }
            arrayList.add(jia.i(25, 0, 0, i17, charSequence4, null, D2.A() > 0 ? c.s(D2.A(), false) : null));
            arrayList.add(rfc.D(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(jia.i(11, -4826625, -10388225, R.drawable.settings_premium, ag6.M0(2131743825, null), null, null));
        }
        if (getMessagesController().j5()) {
            o4b v = o4b.v(this.currentAccount, false);
            arrayList.add(jia.i(12, -1071598, -1608430, R.drawable.settings_stars, ag6.M0(2131743809, null), null, (!v.e || v.m().amount <= 0) ? "" : t6b.H0(v.m(), 0.85f, ' ')));
        }
        o4b v2 = o4b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(jia.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, ag6.M0(2131749278, null), null, t6b.H0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(jia.i(15, -765355, -2148011, R.drawable.settings_business, ag6.M0(2131743846, null), null, null));
        }
        if (!getMessagesController().O3()) {
            arrayList.add(jia.i(16, -816335, -1940716, R.drawable.settings_gift, ag6.M0(2131745311, null), null, null));
        }
        if (((rfc) a10.g(1, arrayList)).a != 7) {
            arrayList.add(rfc.D(null));
        }
        arrayList.add(rfc.v(ag6.M0(2131745151, null)));
        arrayList.add(jia.i(17, -1007845, -1996271, R.drawable.settings_ask, ag6.M0(2131753971, null), null, null));
        arrayList.add(jia.i(18, -14965523, -15431455, R.drawable.settings_faq, ag6.M0(2131743836, null), null, null));
        arrayList.add(jia.i(23, -3903756, -6335009, R.drawable.settings_features, ag6.M0(2131743833, null), null, null));
        arrayList.add(jia.i(19, -11154873, -14175180, R.drawable.settings_policy, ag6.M0(2131746459, null), null, null));
        gn0 gn0Var = aqd.a;
        gn0Var.a();
        if (gn0Var.d) {
            arrayList.add(rfc.D(null));
            arrayList.add(rfc.v(ag6.M0(2131745155, null)));
            arrayList.add(jia.i(24, -765355, -2148011, 0, ag6.M0(2131745656, null), null, null));
            arrayList.add(jia.i(26, -11154873, -14175180, 0, ag6.M0(2131753904, null), null, null));
            arrayList.add(jia.i(27, -12743701, -13996071, 0, ag6.M0(2131749076, null), null, null));
        }
        if (e21.a) {
            arrayList.add(rfc.D(null));
            arrayList.add(rfc.v(ag6.M0(2131745158, null)));
            arrayList.add(jia.i(20, -11154873, -14175180, 0, ag6.M0(2131751570, null), null, null));
            arrayList.add(jia.i(21, -11154873, -14175180, 0, ag6.M0(2131751571, null), null, null));
            arrayList.add(jia.i(22, -765355, -2148011, 0, ag6.M0(2131751607, null), null, null));
        }
        arrayList.add(rfc.m(this.N));
    }

    public final /* synthetic */ void c0() {
        kh7.s1(this.currentAccount).j0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new x91((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.g0 = true;
        this.simpleActionBar.setTitle(ag6.M0(2131745167, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        tsa D = this.simpleActionBar.D();
        usa a = D.a(0, R.drawable.outline_header_search);
        a.N();
        byte b = 23;
        a.E0 = new p20(this, b);
        this.d = a;
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        usa a2 = D.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(ag6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, ag6.M0(2131748486, null));
        fia fiaVar = new fia(this, this, context);
        this.f = fiaVar;
        fiaVar.H();
        fhc fhcVar = new fhc(this, new zo8(this, b), new eia(this), new eia(this));
        this.c = fhcVar;
        fhcVar.setCaptureSectionsDecoratorAllowed(true);
        fhc fhcVar2 = this.c;
        fhcVar2.g3.r = false;
        fhcVar2.x1();
        this.c.setSectionsDrawBackground(true);
        dh0.i(this.c, 0, 0, pl.M(12.0f), this.e0);
        this.c.setClipToPadding(false);
        this.c.j(new qr7(this, b));
        this.b.addView(this.c, j0f.e(-1, -1, rt7.D1));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, j0f.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, j0f.e(-1, -2, 55));
        bs5 bs5Var = new bs5(0, true, true);
        this.h = bs5Var;
        bs5Var.I = true;
        bs5Var.a = this;
        bs5Var.b = this;
        this.x = new FrameLayout(context);
        k66 k66Var = new k66(b, context, this);
        this.E = k66Var;
        this.x.addView(k66Var, j0f.d(rt7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new dia(this, (byte) 5));
        x6f.a(this.E);
        this.x.addOnLayoutChangeListener(new ql1(this, (byte) 9));
        this.F = new gia(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, j0f.e(90, 90, 51));
        x91 x91Var = this.b;
        x91Var.addView(this.F, x91Var.indexOfChild(this.c) + 1, j0f.c(-1.0f, -1));
        this.G = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.H = bf0Var;
        bf0Var.setRoundRadius(pl.M(90.0f));
        this.y.addView(this.H, j0f.c(-1.0f, -1));
        yf5 yf5Var = new yf5(this, context);
        this.r = yf5Var;
        yf5Var.setSize(pl.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, j0f.c(-1.0f, -1));
        n0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int M = pl.M(32.0f);
        int i = lvb.a7;
        ShapeDrawable K = lvb.K(M, getThemedColor(i));
        fwb M2 = jwb.M(i);
        hvb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        jwb.j(frameLayout2, K, M2, null, resourceProvider);
        this.I.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int M3 = pl.M(30.0f);
        int i2 = lvb.Fi;
        ShapeDrawable K2 = lvb.K(M3, getThemedColor(i2));
        fwb M4 = jwb.M(i2);
        hvb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        jwb.j(frameLayout3, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(R.drawable.filled_premium_camera);
        this.J.addView(this.K, j0f.e(22, 22, 17));
        this.I.addView(this.J, j0f.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        x91 x91Var2 = this.b;
        x91Var2.addView(this.I, x91Var2.indexOfChild(this.F) + 1, j0f.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(pl.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = xq8.l(this.x, this.L, j0f.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = xq8.l(this.x, this.M, j0f.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        jwb.X(this.N, lvb.B6, getResourceProvider());
        this.N.setPadding(pl.M(21.0f), pl.M(10.0f), pl.M(21.0f), pl.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = lvb.i6;
        jwb.R(textView3, lvb.f0(getThemedColor(i3), 2, -1), null, jwb.M(i3), getResourceProvider());
        this.N.setOnClickListener(new dia(this, (byte) 6));
        this.P = new View(context);
        o0(true, false);
        this.c.g3.O(false);
        m0(getUserConfig().f());
        q0();
        a0();
        this.simpleActionBar.setBackground(null);
        int i4 = this.mSystemInsets.b;
        if (this.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i4;
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                this.Q.setLayoutParams(layoutParams);
            }
        }
        o0(true, false);
        x91 x91Var3 = this.b;
        eia eiaVar = new eia(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(x91Var3, eiaVar);
        x91 x91Var4 = this.b;
        this.fragmentView = x91Var4;
        return x91Var4;
    }

    @Override // as5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0() {
        TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(nic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = nic.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        bs5 bs5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        bs5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new cia(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fhc fhcVar;
        if (i == rt7.B3) {
            m0(getUserConfig().f());
            fhc fhcVar2 = this.c;
            if (fhcVar2 != null) {
                fhcVar2.g3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            m0(getUserConfig().f());
        } else {
            if (i != rt7.u1 || (fhcVar = this.c) == null) {
                return;
            }
            fhcVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.f0 = -1;
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                } else {
                    getMessagesController().j4(X1, false, false);
                }
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = ze4.x(arrayList, rt7.f2, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ze4.y(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && this.s != null) {
                ze4.H(this.currentAccount);
                File L = ze4.L(x, null, true, true);
                ze4.H(this.currentAccount);
                ze4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = io9.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                kr5.z().P(k, io9.k(sb2, x.location.local_id, "@90_90"), lr5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                ze4.H(this.currentAccount);
                new File(str).renameTo(ze4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                ze4.H(this.currentAccount);
                File L2 = ze4.L(x2, null, true, true);
                ze4.H(this.currentAccount);
                ze4.L(this.w, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().o1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().m2(Y1, false);
            }
            m0(X1);
        }
        this.s = null;
        this.w = null;
        n0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(kh7.u5));
        getNotificationCenter().k(rt7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final /* synthetic */ void f0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(lr5.e(fileLocation), "90_90", this.G, null);
            n0(true, false);
        } else {
            if (this.s == null) {
                return;
            }
            TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tL_photos_uploadProfilePhoto.file = inputFile;
                tL_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_photos_uploadProfilePhoto.video = inputFile2;
                int i = tL_photos_uploadProfilePhoto.flags;
                tL_photos_uploadProfilePhoto.video_start_ts = d;
                tL_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tL_photos_uploadProfilePhoto.flags |= 16;
            }
            this.f0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new cq7(this, str, (byte) 26));
        }
        this.simpleActionBar.D().requestLayout();
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        sw6 d0 = sw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new fc7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final /* synthetic */ void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = kh7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new cq7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    public final void i0(rfc rfcVar) {
        Object obj = rfcVar.H;
        byte b = 1;
        Bundle bundle = null;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
                l5d.a(getParentActivity(), new xx9(this, tL_attachMenuBot, (byte) 5), null);
                return;
            } else {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            }
        }
        if (rfcVar.I(hia.class)) {
            int i = rfcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
                return;
            }
            return;
        }
        byte b2 = 0;
        if (rfcVar.I(wia.class)) {
            Object obj2 = rfcVar.H;
            if (obj2 instanceof wy8) {
                wy8 wy8Var = (wy8) obj2;
                zo5 parentLayout = getParentLayout();
                wy8Var.b.run();
                pl.h3(parentLayout, wy8Var.c);
            } else if (obj2 instanceof xg7) {
                rt7.f(this.currentAccount).k(rt7.e1, this.f.F, ((xg7) obj2).c);
            }
            Object obj3 = rfcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (rfcVar.d) {
            case 1:
                k0(new UserInfoActivity());
                break;
            case 2:
                k0(new ThemeActivity(0));
                break;
            case 3:
                k0(new PrivacySettingsActivity());
                break;
            case 5:
                k0(new NotificationsSettingsActivity());
                break;
            case 6:
                k0(new DataSettingsActivity());
                break;
            case 7:
                k0(new FiltersSetupActivity());
                break;
            case 8:
                k0(new SessionsActivity(0));
                break;
            case 9:
                k0(new zc6());
                break;
            case 10:
                k0(new LanguageSelectActivity());
                break;
            case 11:
                k0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                k0(new t6b());
                break;
            case 13:
                k0(new cpb());
                break;
            case 15:
                k0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                t05.a1(false, ok0.a(nic.t0).b());
                break;
            case 17:
                showDialog(rj.R(this, this.resourceProvider));
                break;
            case 18:
                l11.u(getParentActivity(), ag6.M0(2131743834, null));
                break;
            case 19:
                l11.u(getParentActivity(), ag6.M0(2131746457, null));
                break;
            case 20:
                ProfileActivity.m3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.m3(getParentActivity(), true);
                break;
            case 22:
                ef4.a();
                break;
            case 23:
                if (!kh7.s1(this.currentAccount).x2()) {
                    l11.u(getParentActivity(), ag6.M0(2131743832, null));
                    break;
                } else {
                    i5.b(this.currentAccount);
                    break;
                }
            case 24:
                presentFragment(new bw9(bundle, b2));
                break;
            case 25:
                k0(new pyc());
                break;
            case 26:
                presentFragment(new bw9(bundle, b));
                break;
            case 27:
                qj5 qj5Var = new qj5();
                qj5Var.e = true;
                presentFragment(qj5Var);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    @Override // pn6
    public final k35 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(rfc rfcVar, View view) {
        Object obj = rfcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            vx0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new cia(this, (byte) 2));
            return true;
        }
        if (rfcVar.I(wia.class)) {
            Object obj2 = rfcVar.H;
            String str = obj2 instanceof wy8 ? ((wy8) obj2).h : obj2 instanceof xg7 ? ((xg7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                ny5 K = ny5.K(this, view);
                K.b(R.drawable.msg_link2, ag6.M0(2131751719, null), new r3a((Object) this, (Object) str, (byte) 15), false);
                K.Z(this.c.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void k0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (!pl.Q1() || (launchActivity = LaunchActivity.H1) == null || (actionBarLayout = launchActivity.r0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.j(false, false);
        }
        wo5 wo5Var = new wo5(eVar);
        wo5Var.c = true;
        wo5Var.g = true;
        actionBarLayout.R(wo5Var);
    }

    public final void l0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.Q;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void m0(TLRPC.User user) {
        String str;
        if (this.H == null || this.f0 != -1) {
            return;
        }
        this.G.q(user);
        this.H.g(user, this.G);
        this.L.setText(bjc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(nd8.g().f("+" + user.phone));
        }
        String p = bjc.p(user);
        if (p != null) {
            sb.append(" • @");
            sb.append(p);
        }
        this.M.setText(sb);
        TextView textView = this.N;
        String str2 = null;
        try {
            PackageInfo packageInfo = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0);
            int i = packageInfo.versionCode;
            int i2 = i / 10;
            int i3 = i % 10;
            if (i3 == 1 || i3 == 2) {
                str = "store bundled " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            } else {
                org.telegram.messenger.a.t();
                str = "universal " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            }
            Locale locale = Locale.US;
            str2 = ag6.a0(null, null, 2131743804, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            ef4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void n0(boolean z, boolean z2) {
        if (this.r == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        if (!z2) {
            yf5 yf5Var = this.r;
            if (z) {
                yf5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                yf5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        yf5 yf5Var2 = this.r;
        byte b = 1;
        if (z) {
            yf5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<yf5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(yf5Var2, (Property<yf5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new b8a(b, this, z));
        this.n.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0036, code lost:
    
        if ((r0.getY() + r0.getHeight()) >= r4.simpleActionBar.getHeight()) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(boolean z, boolean z2) {
        boolean z3;
        ValueAnimator valueAnimator;
        if (!this.d.x()) {
            if (this.c.getChildCount() > 0) {
                View childAt = this.c.getChildAt(0);
                this.c.getClass();
                if (RecyclerView.S(childAt) <= 0) {
                }
            }
            z3 = false;
            if (this.U == z3 || z) {
                this.U = z3;
                valueAnimator = this.V;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.V = null;
                }
                if (z2) {
                    l0(z3 ? 1.0f : 0.0f);
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.simpleActionBar.getTitlesAlpha(), z3 ? 1.0f : 0.0f);
                this.V = ofFloat;
                ofFloat.addUpdateListener(new saa(this, (byte) 2));
                this.V.setInterpolator(j63.h);
                this.V.setDuration(420L);
                this.V.start();
                return;
            }
            return;
        }
        z3 = true;
        if (this.U == z3) {
        }
        this.U = z3;
        valueAnimator = this.V;
        if (valueAnimator != null) {
        }
        if (z2) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nsa nsaVar = this.simpleActionBar;
        if (!nsaVar.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nsaVar.w(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ofa ofaVar = this.S;
        if (ofaVar != null) {
            ofaVar.a();
            this.S = null;
        }
        rt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        ofa ofaVar2 = new ofa(notificationCenter, this);
        ofaVar2.b(2);
        ofaVar2.b(rt7.B3);
        ofaVar2.b(rt7.u1);
        this.S = ofaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.O = bundle.getBoolean("hasMainTabs", false);
        }
        this.e0 = this.O ? pl.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ofa ofaVar = this.S;
        if (ofaVar != null) {
            ofaVar.a();
            this.S = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ahc ahcVar = this.c.g3;
        if (ahcVar != null) {
            ahcVar.O(false);
        }
    }

    public final void p0() {
        if (this.F == null || this.y == null) {
            return;
        }
        float height = this.E.getHeight() / 2.0f;
        View view = this.E;
        float f = 1.0f;
        while (view != null && view != this.fragmentView && (view.getParent() instanceof View)) {
            height += view.getY();
            f *= view.getAlpha();
            view = (View) view.getParent();
        }
        if (view != this.fragmentView || !this.E.isAttachedToWindow() || this.E.getHeight() == 0) {
            if (this.Y != 0.0f) {
                this.Y = 0.0f;
                this.F.setHideProgress(1.0f);
                this.I.setAlpha(0.0f);
                return;
            }
            return;
        }
        float f2 = 0.0f;
        for (View view2 = this.x; view2 != null && view2 != this.c && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
            f2 += view2.getY();
        }
        float paddingTop = (height - f2) + this.c.getPaddingTop();
        gia giaVar = this.F;
        float f3 = -pl.M(16.0f);
        ct7 ct7Var = giaVar.n;
        if (ct7Var != null && ct7Var.c) {
            f3 = ct7Var.e.centerY();
        }
        float a = p1f.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.Z = height;
        this.a0 = paddingTop;
        this.b0 = f3;
        float M = pl.M(90.0f);
        float scaleX = this.E.getScaleX() * (pl.T1(pl.M(this.F.getHiddenAvatarSizeDp()), M, a) / M);
        float f4 = (M * scaleX) / 2.0f;
        float width = (this.F.getWidth() / 2.0f) - f4;
        if (max == this.W && scaleX == this.X && a == this.Y && f == this.F.getAlpha() && width == this.y.getTranslationX()) {
            return;
        }
        this.W = max;
        this.X = scaleX;
        this.Y = a;
        this.F.setAlpha(f);
        this.y.setScaleX(scaleX);
        this.y.setScaleY(scaleX);
        this.y.setTranslationX(width);
        float f5 = max - f4;
        this.y.setTranslationY(f5);
        this.I.setAlpha(p1f.a(pl.z1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.I.setScaleX(scaleX);
        this.I.setScaleY(scaleX);
        this.I.setTranslationX((pl.M(60.0f) * scaleX) + width);
        this.I.setTranslationY((pl.M(60.0f) * scaleX) + f5);
        this.F.setHideProgress(1.0f - a);
    }

    public final void q0() {
        this.L.setTextColor(getThemedColor(lvb.G6));
        this.M.setTextColor(getThemedColor(lvb.y6));
        this.d.V();
        int themedColor = getThemedColor(lvb.d6);
        if (this.P.getBackground() == null || themedColor != this.T) {
            this.T = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // pn6
    public final void v() {
        this.c.C0(0);
    }

    @Override // as5
    public final boolean x() {
        return false;
    }

    @Override // pn6
    public final void G() {
    }

    @Override // as5
    public final void U() {
    }

    public nia() {
        this(null);
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
