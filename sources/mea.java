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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mea extends e implements kp7, tp5, el6, v94 {
    public a46 E;
    public fea F;
    public rc0 G;
    public df0 H;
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
    public nba S;
    public int T;
    public boolean U;
    public ValueAnimator V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final fn0 a;
    public float a0;
    public y91 b;
    public float b0;
    public scc c;
    public final ArrayList c0;
    public moa d;
    public int d0;
    public moa e;
    public int e0;
    public eea f;
    public int f0;
    public boolean g0;
    public up5 h;
    public AnimatorSet n;
    public pd5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public mea(Bundle bundle) {
        super(bundle);
        this.a = new fn0(0, this, r53.h, 350L, false);
        this.R = 0;
        this.Y = -1.0f;
        this.c0 = new ArrayList();
        this.f0 = -1;
        this.g0 = true;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            a0();
        }
    }

    @Override // tp5
    public final void H(float f) {
        pd5 pd5Var = this.r;
        if (pd5Var == null) {
            return;
        }
        pd5Var.setProgress(f);
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
        pd5 pd5Var = this.r;
        if (pd5Var == null) {
            return;
        }
        pd5Var.setProgress(0.0f);
    }

    @Override // tp5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1((tp5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void a0() {
        eoa eoaVar;
        boolean z;
        if (!this.O || (z = (eoaVar = this.simpleActionBar).L) == this.g0) {
            return;
        }
        this.g0 = z;
        eoaVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(nd6.M0(z ? 2131754874 : 2131746195, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(ArrayList arrayList) {
        byte b;
        byte b2 = 0;
        int i = 0;
        if (this.d.x()) {
            arrayList.add(ebc.D(a.getCurrentActionBarHeight()));
            eea eeaVar = this.f;
            ArrayList arrayList2 = eeaVar.d;
            ArrayList arrayList3 = eeaVar.w;
            if (eeaVar.x) {
                ArrayList arrayList4 = eeaVar.r;
                int size = arrayList4.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    CharSequence charSequence = (CharSequence) eeaVar.n.get(i2);
                    int i5 = vea.b;
                    ebc K = ebc.K(vea.class);
                    K.m = charSequence;
                    K.H = (tu8) obj;
                    arrayList.add(K);
                    i2 = i4;
                }
                if (eeaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(ebc.r(nd6.M0(2131745178, null)));
                ArrayList arrayList5 = eeaVar.s;
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    int i6 = i2 + 1;
                    CharSequence charSequence2 = (CharSequence) eeaVar.n.get(i2);
                    int i7 = vea.b;
                    ebc K2 = ebc.K(vea.class);
                    K2.m = charSequence2;
                    K2.H = (le7) obj2;
                    arrayList.add(K2);
                    i2 = i6;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(ebc.r(nd6.M0(2131745165, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof tu8) {
                        tu8 tu8Var = (tu8) obj3;
                        String str = tu8Var.a;
                        int i9 = vea.b;
                        ebc K3 = ebc.K(vea.class);
                        K3.m = str;
                        K3.H = tu8Var;
                        arrayList.add(K3);
                    } else if (obj3 instanceof le7) {
                        le7 le7Var = (le7) obj3;
                        String str2 = le7Var.a;
                        int i10 = vea.b;
                        ebc K4 = ebc.K(vea.class);
                        K4.m = str2;
                        K4.H = le7Var;
                        arrayList.add(K4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(ebc.r(nd6.M0(2131745178, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                le7 le7Var2 = (le7) arrayList2.get(b2);
                String str3 = le7Var2.a;
                int i11 = vea.b;
                ebc K5 = ebc.K(vea.class);
                K5.m = str3;
                K5.H = le7Var2;
                arrayList.add(K5);
                b2++;
            }
            return;
        }
        arrayList.add(ebc.n(this.x, op7.R2));
        this.c0.clear();
        int i12 = 0;
        while (true) {
            b = 4;
            if (i12 >= 4) {
                break;
            }
            if (aec.h(i12).o() && this.currentAccount != i12) {
                this.c0.add(Integer.valueOf(i12));
            }
            i12++;
        }
        Collections.sort(this.c0, new jo7((byte) 26));
        Set set = getMessagesController().v3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(kea.i(nd6.M0(2131749265, null), nd6.M0(2131749266, null), null, null, nd6.M0(2131749267, null), new cea(this, b2)));
            arrayList.add(ebc.C(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(kea.i(nd6.a0(null, null, 2131752089, yqb.k(new StringBuilder("+"), getUserConfig().f().phone, o98.f())), hm.N2(nd6.M0(2131752088, null), -1, 0, new bea(this, b3), null), nd6.M0(2131752086, null), new cea(this, b3), sxa.l2(nd6.M0(2131752084, null)), new cea(this, (byte) 2)));
            arrayList.add(ebc.C(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(kea.i(nd6.M0(2131742402, null), nd6.M0(2131742401, null), nd6.M0(2131742400, null), new cea(this, (byte) 3), nd6.M0(2131742399, null), new cea(this, b)));
            arrayList.add(ebc.C(null));
        }
        if (this.c0.size() > 0) {
            bq1.o(2131745188, null, arrayList);
            for (int i13 = 0; i13 < this.c0.size(); i13++) {
                int intValue = ((Integer) this.c0.get(i13)).intValue();
                int i14 = gea.b;
                ebc K6 = ebc.K(gea.class);
                K6.d = i13;
                K6.A = intValue;
                arrayList.add(K6);
            }
            arrayList.add(ebc.C(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().m4.v0.f) {
            c C = c.C(this.currentAccount);
            int i15 = brb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = nd6.M0(2131742813, null);
            int i16 = tnb.W;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(aec.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = tnb.b(M0);
            }
            arrayList.add(iea.i(25, 0, 0, i15, charSequence3, null, C.z() > 0 ? c.s(C.z(), false) : null));
            arrayList.add(ebc.C(null));
        }
        arrayList.add(iea.i(1, -14899731, -15431455, R.drawable.settings_account, nd6.M0(2131745190, null), nd6.M0(2131745189, null), null));
        arrayList.add(iea.i(2, -1007845, -1996271, R.drawable.settings_chat, nd6.M0(2131745186, null), nd6.M0(2131745185, null), null));
        arrayList.add(iea.i(3, -11154873, -14175180, R.drawable.settings_privacy, nd6.M0(2131745167, null), nd6.M0(2131745166, null), null));
        arrayList.add(iea.i(5, -765355, -2148011, R.drawable.settings_sounds, nd6.M0(2131745171, null), nd6.M0(2131745170, null), null));
        arrayList.add(iea.i(6, -11565578, -13276952, R.drawable.settings_data, nd6.M0(2131745184, null), nd6.M0(2131745183, null), null));
        arrayList.add(iea.i(7, -14899731, -15497247, R.drawable.settings_folders, nd6.M0(2131745177, null), nd6.M0(2131745176, null), null));
        arrayList.add(iea.i(8, -13451058, -14836538, R.drawable.settings_devices, nd6.M0(2131745181, null), nd6.M0(2131745180, null), null));
        arrayList.add(iea.i(9, -881871, -1940716, R.drawable.settings_power, nd6.M0(2131745169, null), nd6.M0(2131745168, null), null));
        arrayList.add(iea.i(10, -3903756, -6335009, R.drawable.settings_language, nd6.M0(2131745174, null), nd6.j0(), null));
        arrayList.add(ebc.C(null));
        if (!z && getMessagesController().m4.v0.f) {
            c C2 = c.C(this.currentAccount);
            int i17 = brb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = nd6.M0(2131742813, null);
            int i18 = tnb.W;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(aec.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence4 = tnb.b(M02);
            }
            arrayList.add(iea.i(25, 0, 0, i17, charSequence4, null, C2.z() > 0 ? c.s(C2.z(), false) : null));
            arrayList.add(ebc.C(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(iea.i(11, -4826625, -10388225, R.drawable.settings_premium, nd6.M0(2131743852, null), null, null));
        }
        if (getMessagesController().j5()) {
            e0b v = e0b.v(this.currentAccount, false);
            arrayList.add(iea.i(12, -1071598, -1608430, R.drawable.settings_stars, nd6.M0(2131743836, null), null, (!v.e || v.m().amount <= 0) ? "" : h2b.H0(v.m(), 0.85f, ' ')));
        }
        e0b v2 = e0b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(iea.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, nd6.M0(2131749254, null), null, h2b.H0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(iea.i(15, -765355, -2148011, R.drawable.settings_business, nd6.M0(2131743873, null), null, null));
        }
        if (!getMessagesController().O3()) {
            arrayList.add(iea.i(16, -816335, -1940716, R.drawable.settings_gift, nd6.M0(2131745335, null), null, null));
        }
        if (((ebc) b10.g(1, arrayList)).a != 7) {
            arrayList.add(ebc.C(null));
        }
        arrayList.add(ebc.u(nd6.M0(2131745175, null)));
        arrayList.add(iea.i(17, -1007845, -1996271, R.drawable.settings_ask, nd6.M0(2131753947, null), null, null));
        arrayList.add(iea.i(18, -14965523, -15431455, R.drawable.settings_faq, nd6.M0(2131743863, null), null, null));
        arrayList.add(iea.i(23, -3903756, -6335009, R.drawable.settings_features, nd6.M0(2131743860, null), null, null));
        arrayList.add(iea.i(19, -11154873, -14175180, R.drawable.settings_policy, nd6.M0(2131746480, null), null, null));
        in0 in0Var = zkd.a;
        in0Var.a();
        if (in0Var.e) {
            arrayList.add(ebc.C(null));
            arrayList.add(ebc.u(nd6.M0(2131745179, null)));
            arrayList.add(iea.i(24, -765355, -2148011, 0, nd6.M0(2131745680, null), null, null));
            arrayList.add(iea.i(26, -11154873, -14175180, 0, nd6.M0(2131753880, null), null, null));
            arrayList.add(iea.i(27, -12743701, -13996071, 0, nd6.M0(2131749052, null), null, null));
        }
        if (f21.a) {
            arrayList.add(ebc.C(null));
            arrayList.add(ebc.u(nd6.M0(2131745182, null)));
            arrayList.add(iea.i(20, -11154873, -14175180, 0, nd6.M0(2131751546, null), null, null));
            arrayList.add(iea.i(21, -11154873, -14175180, 0, nd6.M0(2131751547, null), null, null));
            arrayList.add(iea.i(22, -765355, -2148011, 0, nd6.M0(2131751583, null), null, null));
        }
        arrayList.add(ebc.m(this.N));
    }

    public final /* synthetic */ void c0() {
        ye7.t1(this.currentAccount).j0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new y91((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.g0 = true;
        this.simpleActionBar.setTitle(nd6.M0(2131745191, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 15));
        this.simpleActionBar.setBackground(null);
        loa v = this.simpleActionBar.v();
        moa a = v.a(0, R.drawable.outline_header_search);
        a.N();
        a.C0 = new q20(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        moa a2 = v.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(nd6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, nd6.M0(2131748465, null));
        eea eeaVar = new eea(this, this, context);
        this.f = eeaVar;
        eeaVar.G();
        byte b = 21;
        scc sccVar = new scc(this, new tl8(this, b), new dea(this), new dea(this));
        this.c = sccVar;
        sccVar.setCaptureSectionsDecoratorAllowed(true);
        scc sccVar2 = this.c;
        sccVar2.g3.r = false;
        sccVar2.t1();
        this.c.setSectionsDrawBackground(true);
        fh0.g(this.c, 0, 0, hm.L(12.0f), this.e0);
        this.c.setClipToPadding(false);
        this.c.j(new ur7(this, b));
        this.b.addView(this.c, dve.e(-1, -1, op7.D1));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().a(this.Q));
        this.b.addView(this.Q, dve.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, dve.e(-1, -2, 55));
        up5 up5Var = new up5(0, true, true);
        this.h = up5Var;
        up5Var.I = true;
        up5Var.a = this;
        up5Var.b = this;
        this.x = new FrameLayout(context);
        a46 a46Var = new a46((byte) 23, context, this);
        this.E = a46Var;
        this.x.addView(a46Var, dve.d(op7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new cea(this, (byte) 5));
        s1f.a(this.E);
        byte b2 = 6;
        this.x.addOnLayoutChangeListener(new pl1(this, b2));
        this.F = new fea(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, dve.e(90, 90, 51));
        y91 y91Var = this.b;
        y91Var.addView(this.F, y91Var.indexOfChild(this.c) + 1, dve.c(-1.0f, -1));
        this.G = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.H = df0Var;
        df0Var.setRoundRadius(hm.L(90.0f));
        this.y.addView(this.H, dve.c(-1.0f, -1));
        pd5 pd5Var = new pd5(this, context);
        this.r = pd5Var;
        pd5Var.setSize(hm.L(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, dve.c(-1.0f, -1));
        n0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int L = hm.L(32.0f);
        int i = brb.a7;
        ShapeDrawable K = brb.K(L, getThemedColor(i));
        wrb M = asb.M(i);
        wqb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        asb.j(frameLayout2, K, M, null, resourceProvider);
        this.I.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int L2 = hm.L(30.0f);
        int i2 = brb.Fi;
        ShapeDrawable K2 = brb.K(L2, getThemedColor(i2));
        wrb M2 = asb.M(i2);
        wqb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        asb.j(frameLayout3, K2, M2, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(R.drawable.filled_premium_camera);
        this.J.addView(this.K, dve.e(22, 22, 17));
        this.I.addView(this.J, dve.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        y91 y91Var2 = this.b;
        y91Var2.addView(this.I, y91Var2.indexOfChild(this.F) + 1, dve.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(hm.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = um8.l(this.x, this.L, dve.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = um8.l(this.x, this.M, dve.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        asb.X(this.N, brb.B6, getResourceProvider());
        this.N.setPadding(hm.L(21.0f), hm.L(10.0f), hm.L(21.0f), hm.L(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = brb.i6;
        asb.R(textView3, brb.f0(getThemedColor(i3), 2, -1), null, asb.M(i3), getResourceProvider());
        this.N.setOnClickListener(new cea(this, b2));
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
        y91 y91Var3 = this.b;
        dea deaVar = new dea(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(y91Var3, deaVar);
        y91 y91Var4 = this.b;
        this.fragmentView = y91Var4;
        return y91Var4;
    }

    public final /* synthetic */ void d0() {
        TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(aec.h(this.currentAccount).e()));
        if (Y1 == null) {
            Y1 = aec.h(this.currentAccount).f();
        }
        if (Y1 == null) {
            return;
        }
        up5 up5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
        up5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new bea(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        scc sccVar;
        if (i == op7.z3) {
            m0(getUserConfig().f());
            scc sccVar2 = this.c;
            if (sccVar2 != null) {
                sccVar2.g3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            m0(getUserConfig().f());
        } else {
            if (i != op7.s1 || (sccVar = this.c) == null) {
                return;
            }
            sccVar.g3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.f0 = -1;
        if (tL_error == null) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(getUserConfig().e()));
            if (Y1 == null) {
                Y1 = getUserConfig().f();
                if (Y1 == null) {
                    return;
                } else {
                    getMessagesController().j4(Y1, false, false);
                }
            } else {
                getUserConfig().v(Y1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize w = ad4.w(arrayList, op7.f2, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(arrayList, 800, false, null, false);
            TLRPC.VideoSize x = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ad4.x(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            Y1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (w != null) {
                tL_userProfilePhoto.photo_small = w.location;
            }
            if (w2 != null) {
                tL_userProfilePhoto.photo_big = w2.location;
            }
            if (w != null && this.s != null) {
                ad4.G(this.currentAccount);
                File J = ad4.J(w, null, true, true);
                ad4.G(this.currentAccount);
                ad4.J(this.s, null, true, true).renameTo(J);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String l = mk9.l(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(w.location.volume_id);
                sb2.append("_");
                dp5.z().O(l, mk9.l(sb2, w.location.local_id, "@90_90"), ep5.m(this.currentAccount, 1, Y1));
            }
            if (x != null && str != null) {
                ad4.G(this.currentAccount);
                new File(str).renameTo(ad4.J(x, "mp4", true, true));
            } else if (w2 != null && this.w != null) {
                ad4.G(this.currentAccount);
                File J2 = ad4.J(w2, null, true, true);
                ad4.G(this.currentAccount);
                ad4.J(this.w, null, true, true).renameTo(J2);
            }
            getMessagesController().V0(Y1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Y1);
            getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
            if (Z1 != null) {
                Z1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().l2(Z1, false);
            }
            m0(Y1);
        }
        this.s = null;
        this.w = null;
        n0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ye7.t5));
        getNotificationCenter().k(op7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    @Override // tp5
    public final boolean f() {
        return true;
    }

    public final /* synthetic */ void f0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(ep5.e(fileLocation), "90_90", this.G, null);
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
            this.f0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new un7(this, str, (byte) 26));
        }
        this.simpleActionBar.v().requestLayout();
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        iu6 d0 = iu6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new u97((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.c;
    }

    public final /* synthetic */ void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ye7.t1(this.currentAccount).p1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new un7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    public final void i0(ebc ebcVar) {
        Object obj = ebcVar.H;
        byte b = 1;
        Bundle bundle = null;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
                m0d.a(getParentActivity(), new xt9(this, tL_attachMenuBot, (byte) 5), null);
                return;
            } else {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            }
        }
        if (ebcVar.H(gea.class)) {
            int i = ebcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
                return;
            }
            return;
        }
        byte b2 = 0;
        if (ebcVar.H(vea.class)) {
            Object obj2 = ebcVar.H;
            if (obj2 instanceof tu8) {
                tu8 tu8Var = (tu8) obj2;
                qm5 parentLayout = getParentLayout();
                tu8Var.b.run();
                hm.f3(parentLayout, tu8Var.c);
            } else if (obj2 instanceof le7) {
                op7.f(this.currentAccount).k(op7.c1, this.f.F, ((le7) obj2).c);
            }
            Object obj3 = ebcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (ebcVar.d) {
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
                k0(new oa6());
                break;
            case 10:
                k0(new LanguageSelectActivity());
                break;
            case 11:
                k0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                k0(new h2b());
                break;
            case 13:
                k0(new tkb());
                break;
            case 15:
                k0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                uy4.g1(false, pk0.a(aec.t0).b());
                break;
            case 17:
                showDialog(jk.R(this, this.resourceProvider));
                break;
            case 18:
                m11.u(getParentActivity(), nd6.M0(2131743861, null));
                break;
            case 19:
                m11.u(getParentActivity(), nd6.M0(2131746478, null));
                break;
            case 20:
                ProfileActivity.p3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.p3(getParentActivity(), true);
                break;
            case 22:
                fd4.a();
                break;
            case 23:
                if (!ye7.t1(this.currentAccount).y2()) {
                    m11.u(getParentActivity(), nd6.M0(2131743859, null));
                    break;
                } else {
                    i5.b(this.currentAccount);
                    break;
                }
            case 24:
                presentFragment(new cs9(bundle, b2));
                break;
            case 25:
                k0(new ytc());
                break;
            case 26:
                presentFragment(new cs9(bundle, b));
                break;
            case 27:
                gh5 gh5Var = new gh5();
                gh5Var.e = true;
                presentFragment(gh5Var);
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

    @Override // el6
    public final k15 j() {
        return getBaseSimpleGlass().c();
    }

    public final boolean j0(ebc ebcVar, View view) {
        Object obj = ebcVar.H;
        byte b = 1;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            wx0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new bea(this, (byte) 2));
            return true;
        }
        if (ebcVar.H(vea.class)) {
            Object obj2 = ebcVar.H;
            String str = obj2 instanceof tu8 ? ((tu8) obj2).h : obj2 instanceof le7 ? ((le7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                bw5 I = bw5.I(this, view);
                I.b(R.drawable.msg_link2, nd6.M0(2131751695, null), new naa(this, str, b), false);
                I.X(this.c.X0(view, false));
                I.a0();
                return true;
            }
        }
        return false;
    }

    public final void k0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (!hm.O1() || (launchActivity = LaunchActivity.H1) == null || (actionBarLayout = launchActivity.r0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.j(false, false);
        }
        nm5 nm5Var = new nm5(eVar);
        nm5Var.c = true;
        nm5Var.g = true;
        actionBarLayout.R(nm5Var);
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
        this.L.setText(nec.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(o98.f().e("+" + user.phone));
        }
        String p = nec.p(user);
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
            str2 = nd6.a0(null, null, 2131743831, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            fd4.g(e, true);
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
            pd5 pd5Var = this.r;
            if (z) {
                pd5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                pd5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        pd5 pd5Var2 = this.r;
        byte b = 1;
        if (z) {
            pd5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<pd5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(pd5Var2, (Property<pd5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new b4a(b, this, z));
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
                ofFloat.addUpdateListener(new o69(this, (byte) 26));
                this.V.setInterpolator(r53.h);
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
        eoa eoaVar = this.simpleActionBar;
        if (!eoaVar.L) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        eoaVar.p(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nba nbaVar = this.S;
        if (nbaVar != null) {
            nbaVar.a();
            this.S = null;
        }
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar2 = new nba(notificationCenter, this);
        nbaVar2.b(2);
        nbaVar2.b(op7.z3);
        nbaVar2.b(op7.s1);
        this.S = nbaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.O = bundle.getBoolean("hasMainTabs", false);
        }
        this.e0 = this.O ? hm.L(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nba nbaVar = this.S;
        if (nbaVar != null) {
            nbaVar.a();
            this.S = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ncc nccVar = this.c.g3;
        if (nccVar != null) {
            nccVar.O(false);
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
        fea feaVar = this.F;
        float f3 = -hm.L(16.0f);
        zo7 zo7Var = feaVar.n;
        if (zo7Var != null && zo7Var.c) {
            f3 = zo7Var.e.centerY();
        }
        float a = owe.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.Z = height;
        this.a0 = paddingTop;
        this.b0 = f3;
        float L = hm.L(90.0f);
        float scaleX = this.E.getScaleX() * (hm.R1(hm.L(this.F.getHiddenAvatarSizeDp()), L, a) / L);
        float f4 = (L * scaleX) / 2.0f;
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
        this.I.setAlpha(owe.a(hm.x1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.I.setScaleX(scaleX);
        this.I.setScaleY(scaleX);
        this.I.setTranslationX((hm.L(60.0f) * scaleX) + width);
        this.I.setTranslationY((hm.L(60.0f) * scaleX) + f5);
        this.F.setHideProgress(1.0f - a);
    }

    public final void q0() {
        this.L.setTextColor(getThemedColor(brb.G6));
        this.M.setTextColor(getThemedColor(brb.y6));
        this.d.V();
        int themedColor = getThemedColor(brb.d6);
        if (this.P.getBackground() == null || themedColor != this.T) {
            this.T = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // el6
    public final void u() {
        this.c.A0(0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    @Override // el6
    public final k15 z() {
        return getBaseSimpleGlass().d();
    }

    @Override // el6
    public final void F() {
    }

    @Override // tp5
    public final void T() {
    }

    public mea() {
        this(null);
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
