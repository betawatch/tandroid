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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gha extends e implements as7, tr5, fn6, ta4 {
    public b66 E;
    public zga F;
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
    public hea S;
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
    public qfc c;
    public final ArrayList c0;
    public ira d;
    public int d0;
    public ira e;
    public int e0;
    public yga f;
    public int f0;
    public boolean g0;
    public ur5 h;
    public AnimatorSet n;
    public rf5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public gha(Bundle bundle) {
        super(bundle);
        this.a = new dn0(0, this, k63.h, 350L, false);
        this.R = 0;
        this.Y = -1.0f;
        this.c0 = new ArrayList();
        this.f0 = -1;
        this.g0 = true;
    }

    @Override // fn6
    public final c35 A() {
        return getBaseSimpleGlass().f();
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            a0();
        }
    }

    @Override // tr5
    public final void J(float f) {
        rf5 rf5Var = this.r;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(f);
    }

    @Override // tr5
    public final void P(boolean z, boolean z2) {
        rf5 rf5Var = this.r;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(0.0f);
    }

    @Override // tr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new aj1((tr5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void a0() {
        bra braVar;
        boolean z;
        if (!this.O || (z = (braVar = this.simpleActionBar).N) == this.g0) {
            return;
        }
        this.g0 = z;
        braVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(qf6.M0(z ? 2131754874 : 2131746214, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(ArrayList arrayList) {
        byte b;
        byte b2 = 0;
        int i = 0;
        if (this.d.x()) {
            arrayList.add(cec.E(a.getCurrentActionBarHeight()));
            yga ygaVar = this.f;
            ArrayList arrayList2 = ygaVar.d;
            ArrayList arrayList3 = ygaVar.w;
            if (ygaVar.x) {
                ArrayList arrayList4 = ygaVar.r;
                int size = arrayList4.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    CharSequence charSequence = (CharSequence) ygaVar.n.get(i2);
                    int i5 = pha.b;
                    cec L = cec.L(pha.class);
                    L.m = charSequence;
                    L.H = (px8) obj;
                    arrayList.add(L);
                    i2 = i4;
                }
                if (ygaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(cec.s(qf6.M0(2131745194, null)));
                ArrayList arrayList5 = ygaVar.s;
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    int i6 = i2 + 1;
                    CharSequence charSequence2 = (CharSequence) ygaVar.n.get(i2);
                    int i7 = pha.b;
                    cec L2 = cec.L(pha.class);
                    L2.m = charSequence2;
                    L2.H = (ng7) obj2;
                    arrayList.add(L2);
                    i2 = i6;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(cec.s(qf6.M0(2131745181, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof px8) {
                        px8 px8Var = (px8) obj3;
                        String str = px8Var.a;
                        int i9 = pha.b;
                        cec L3 = cec.L(pha.class);
                        L3.m = str;
                        L3.H = px8Var;
                        arrayList.add(L3);
                    } else if (obj3 instanceof ng7) {
                        ng7 ng7Var = (ng7) obj3;
                        String str2 = ng7Var.a;
                        int i10 = pha.b;
                        cec L4 = cec.L(pha.class);
                        L4.m = str2;
                        L4.H = ng7Var;
                        arrayList.add(L4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(cec.s(qf6.M0(2131745194, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                ng7 ng7Var2 = (ng7) arrayList2.get(b2);
                String str3 = ng7Var2.a;
                int i11 = pha.b;
                cec L5 = cec.L(pha.class);
                L5.m = str3;
                L5.H = ng7Var2;
                arrayList.add(L5);
                b2++;
            }
            return;
        }
        arrayList.add(cec.n(this.x, es7.R2));
        this.c0.clear();
        int i12 = 0;
        while (true) {
            b = 4;
            if (i12 >= 4) {
                break;
            }
            if (ygc.h(i12).o() && this.currentAccount != i12) {
                this.c0.add(Integer.valueOf(i12));
            }
            i12++;
        }
        Collections.sort(this.c0, new pq7((byte) 26));
        Set set = getMessagesController().x3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(eha.i(qf6.M0(2131749289, null), qf6.M0(2131749290, null), null, null, qf6.M0(2131749291, null), new wga(this, b2)));
            arrayList.add(cec.D(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(eha.i(qf6.a0(null, null, 2131752113, zzb.k(new StringBuilder("+"), getUserConfig().f().phone, fc8.g())), pl.P2(qf6.M0(2131752112, null), -1, 0, new vga(this, b3), null), qf6.M0(2131752110, null), new wga(this, b3), q0b.f2(qf6.M0(2131752108, null)), new wga(this, (byte) 2)));
            arrayList.add(cec.D(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(eha.i(qf6.M0(2131742344, null), qf6.M0(2131742343, null), qf6.M0(2131742342, null), new wga(this, (byte) 3), qf6.M0(2131742341, null), new wga(this, b)));
            arrayList.add(cec.D(null));
        }
        if (this.c0.size() > 0) {
            arrayList.add(cec.v(qf6.M0(2131745204, null)));
            for (int i13 = 0; i13 < this.c0.size(); i13++) {
                int intValue = ((Integer) this.c0.get(i13)).intValue();
                int i14 = aha.b;
                cec L6 = cec.L(aha.class);
                L6.d = i13;
                L6.A = intValue;
                arrayList.add(L6);
            }
            arrayList.add(cec.D(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().n4.w0.f) {
            c D = c.D(this.currentAccount);
            int i15 = wtb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = qf6.M0(2131742828, null);
            int i16 = qqb.W;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(ygc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = qqb.b(M0);
            }
            arrayList.add(cha.i(25, 0, 0, i15, charSequence3, null, D.A() > 0 ? c.s(D.A(), false) : null));
            arrayList.add(cec.D(null));
        }
        arrayList.add(cha.i(1, -14899731, -15431455, R.drawable.settings_account, qf6.M0(2131745206, null), qf6.M0(2131745205, null), null));
        arrayList.add(cha.i(2, -1007845, -1996271, R.drawable.settings_chat, qf6.M0(2131745202, null), qf6.M0(2131745201, null), null));
        arrayList.add(cha.i(3, -11154873, -14175180, R.drawable.settings_privacy, qf6.M0(2131745183, null), qf6.M0(2131745182, null), null));
        arrayList.add(cha.i(5, -765355, -2148011, R.drawable.settings_sounds, qf6.M0(2131745187, null), qf6.M0(2131745186, null), null));
        arrayList.add(cha.i(6, -11565578, -13276952, R.drawable.settings_data, qf6.M0(2131745200, null), qf6.M0(2131745199, null), null));
        arrayList.add(cha.i(7, -14899731, -15497247, R.drawable.settings_folders, qf6.M0(2131745193, null), qf6.M0(2131745192, null), null));
        arrayList.add(cha.i(8, -13451058, -14836538, R.drawable.settings_devices, qf6.M0(2131745197, null), qf6.M0(2131745196, null), null));
        arrayList.add(cha.i(9, -881871, -1940716, R.drawable.settings_power, qf6.M0(2131745185, null), qf6.M0(2131745184, null), null));
        arrayList.add(cha.i(10, -3903756, -6335009, R.drawable.settings_language, qf6.M0(2131745190, null), qf6.j0(), null));
        arrayList.add(cec.D(null));
        if (!z && getMessagesController().n4.w0.f) {
            c D2 = c.D(this.currentAccount);
            int i17 = wtb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = qf6.M0(2131742828, null);
            int i18 = qqb.W;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(ygc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence4 = qqb.b(M02);
            }
            arrayList.add(cha.i(25, 0, 0, i17, charSequence4, null, D2.A() > 0 ? c.s(D2.A(), false) : null));
            arrayList.add(cec.D(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(cha.i(11, -4826625, -10388225, R.drawable.settings_premium, qf6.M0(2131743867, null), null, null));
        }
        if (getMessagesController().j5()) {
            c3b v = c3b.v(this.currentAccount, false);
            arrayList.add(cha.i(12, -1071598, -1608430, R.drawable.settings_stars, qf6.M0(2131743851, null), null, (!v.e || v.m().amount <= 0) ? "" : f5b.H0(v.m(), 0.85f, ' ')));
        }
        c3b v2 = c3b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(cha.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, qf6.M0(2131749278, null), null, f5b.H0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(cha.i(15, -765355, -2148011, R.drawable.settings_business, qf6.M0(2131743888, null), null, null));
        }
        if (!getMessagesController().O3()) {
            arrayList.add(cha.i(16, -816335, -1940716, R.drawable.settings_gift, qf6.M0(2131745351, null), null, null));
        }
        if (((cec) a10.g(1, arrayList)).a != 7) {
            arrayList.add(cec.D(null));
        }
        arrayList.add(cec.v(qf6.M0(2131745191, null)));
        arrayList.add(cha.i(17, -1007845, -1996271, R.drawable.settings_ask, qf6.M0(2131753971, null), null, null));
        arrayList.add(cha.i(18, -14965523, -15431455, R.drawable.settings_faq, qf6.M0(2131743878, null), null, null));
        arrayList.add(cha.i(23, -3903756, -6335009, R.drawable.settings_features, qf6.M0(2131743875, null), null, null));
        arrayList.add(cha.i(19, -11154873, -14175180, R.drawable.settings_policy, qf6.M0(2131746499, null), null, null));
        gn0 gn0Var = kod.a;
        gn0Var.a();
        if (gn0Var.d) {
            arrayList.add(cec.D(null));
            arrayList.add(cec.v(qf6.M0(2131745195, null)));
            arrayList.add(cha.i(24, -765355, -2148011, 0, qf6.M0(2131745696, null), null, null));
            arrayList.add(cha.i(26, -11154873, -14175180, 0, qf6.M0(2131753904, null), null, null));
            arrayList.add(cha.i(27, -12743701, -13996071, 0, qf6.M0(2131749076, null), null, null));
        }
        if (e21.a) {
            arrayList.add(cec.D(null));
            arrayList.add(cec.v(qf6.M0(2131745198, null)));
            arrayList.add(cha.i(20, -11154873, -14175180, 0, qf6.M0(2131751570, null), null, null));
            arrayList.add(cha.i(21, -11154873, -14175180, 0, qf6.M0(2131751571, null), null, null));
            arrayList.add(cha.i(22, -765355, -2148011, 0, qf6.M0(2131751607, null), null, null));
        }
        arrayList.add(cec.m(this.N));
    }

    public final /* synthetic */ void c0() {
        ah7.s1(this.currentAccount).j0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new x91((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.g0 = true;
        this.simpleActionBar.setTitle(qf6.M0(2131745207, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        hra C = this.simpleActionBar.C();
        ira a = C.a(0, R.drawable.outline_header_search);
        a.N();
        byte b = 22;
        a.E0 = new p20(this, b);
        this.d = a;
        a.setSearchFieldHint(qf6.M0(2131745548, null));
        ira a2 = C.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(qf6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, qf6.M0(2131748486, null));
        yga ygaVar = new yga(this, this, context);
        this.f = ygaVar;
        ygaVar.H();
        qfc qfcVar = new qfc(this, new rn8(this, b), new xga(this), new xga(this));
        this.c = qfcVar;
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        qfc qfcVar2 = this.c;
        qfcVar2.g3.r = false;
        qfcVar2.y1();
        this.c.setSectionsDrawBackground(true);
        dh0.i(this.c, 0, 0, pl.M(12.0f), this.e0);
        this.c.setClipToPadding(false);
        this.c.j(new mu7(this, b));
        this.b.addView(this.c, sye.e(-1, -1, es7.D1));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, sye.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, sye.e(-1, -2, 55));
        ur5 ur5Var = new ur5(0, true, true);
        this.h = ur5Var;
        ur5Var.I = true;
        ur5Var.a = this;
        ur5Var.b = this;
        this.x = new FrameLayout(context);
        b66 b66Var = new b66((byte) 23, context, this);
        this.E = b66Var;
        this.x.addView(b66Var, sye.d(es7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new wga(this, (byte) 5));
        d5f.a(this.E);
        this.x.addOnLayoutChangeListener(new rl1(this, (byte) 9));
        this.F = new zga(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, sye.e(90, 90, 51));
        x91 x91Var = this.b;
        x91Var.addView(this.F, x91Var.indexOfChild(this.c) + 1, sye.c(-1.0f, -1));
        this.G = new pc0((stb) null);
        bf0 bf0Var = new bf0(context);
        this.H = bf0Var;
        bf0Var.setRoundRadius(pl.M(90.0f));
        this.y.addView(this.H, sye.c(-1.0f, -1));
        rf5 rf5Var = new rf5(this, context);
        this.r = rf5Var;
        rf5Var.setSize(pl.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, sye.c(-1.0f, -1));
        n0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int M = pl.M(32.0f);
        int i = wtb.a7;
        ShapeDrawable K = wtb.K(M, getThemedColor(i));
        qub M2 = uub.M(i);
        stb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        uub.j(frameLayout2, K, M2, null, resourceProvider);
        this.I.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int M3 = pl.M(30.0f);
        int i2 = wtb.Fi;
        ShapeDrawable K2 = wtb.K(M3, getThemedColor(i2));
        qub M4 = uub.M(i2);
        stb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        uub.j(frameLayout3, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(R.drawable.filled_premium_camera);
        this.J.addView(this.K, sye.e(22, 22, 17));
        this.I.addView(this.J, sye.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        x91 x91Var2 = this.b;
        x91Var2.addView(this.I, x91Var2.indexOfChild(this.F) + 1, sye.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(pl.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = op8.l(this.x, this.L, sye.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = op8.l(this.x, this.M, sye.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        uub.X(this.N, wtb.B6, getResourceProvider());
        this.N.setPadding(pl.M(21.0f), pl.M(10.0f), pl.M(21.0f), pl.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = wtb.i6;
        uub.R(textView3, wtb.f0(getThemedColor(i3), 2, -1), null, uub.M(i3), getResourceProvider());
        this.N.setOnClickListener(new wga(this, (byte) 6));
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
        xga xgaVar = new xga(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(x91Var3, xgaVar);
        x91 x91Var4 = this.b;
        this.fragmentView = x91Var4;
        return x91Var4;
    }

    @Override // tr5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0() {
        TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ygc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        ur5 ur5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        ur5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new vga(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qfc qfcVar;
        if (i == es7.z3) {
            m0(getUserConfig().f());
            qfc qfcVar2 = this.c;
            if (qfcVar2 != null) {
                qfcVar2.g3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            m0(getUserConfig().f());
        } else {
            if (i != es7.s1 || (qfcVar = this.c) == null) {
                return;
            }
            qfcVar.g3.O(true);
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
            TLRPC.PhotoSize x = qe4.x(arrayList, es7.f2, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : qe4.y(1000, tL_photos_photo.photo.video_sizes);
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
                qe4.H(this.currentAccount);
                File L = qe4.L(x, null, true, true);
                qe4.H(this.currentAccount);
                qe4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = ep9.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                dr5.z().P(k, ep9.k(sb2, x.location.local_id, "@90_90"), er5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                qe4.H(this.currentAccount);
                new File(str).renameTo(qe4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                qe4.H(this.currentAccount);
                File L2 = qe4.L(x2, null, true, true);
                qe4.H(this.currentAccount);
                qe4.L(this.w, null, true, true).renameTo(L2);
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
        getNotificationCenter().k(2, Integer.valueOf(ah7.u5));
        getNotificationCenter().k(es7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final /* synthetic */ void f0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(er5.e(fileLocation), "90_90", this.G, null);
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
            this.f0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new rp7(this, str, (byte) 26));
        }
        this.simpleActionBar.C().requestLayout();
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        iw6 d0 = iw6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new ub7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    @Override // tr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // tr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final /* synthetic */ void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ah7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new rp7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    public final void i0(cec cecVar) {
        Object obj = cecVar.H;
        byte b = 1;
        Bundle bundle = null;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
                w3d.a(getParentActivity(), new pw9(this, tL_attachMenuBot, (byte) 5), null);
                return;
            } else {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            }
        }
        if (cecVar.I(aha.class)) {
            int i = cecVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
                return;
            }
            return;
        }
        byte b2 = 0;
        if (cecVar.I(pha.class)) {
            Object obj2 = cecVar.H;
            if (obj2 instanceof px8) {
                px8 px8Var = (px8) obj2;
                so5 parentLayout = getParentLayout();
                px8Var.b.run();
                pl.h3(parentLayout, px8Var.c);
            } else if (obj2 instanceof ng7) {
                es7.f(this.currentAccount).k(es7.c1, this.f.F, ((ng7) obj2).c);
            }
            Object obj3 = cecVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (cecVar.d) {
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
                k0(new pc6());
                break;
            case 10:
                k0(new LanguageSelectActivity());
                break;
            case 11:
                k0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                k0(new f5b());
                break;
            case 13:
                k0(new pnb());
                break;
            case 15:
                k0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                l05.a1(false, ok0.a(ygc.t0).b());
                break;
            case 17:
                showDialog(rj.R(this, this.resourceProvider));
                break;
            case 18:
                l11.u(getParentActivity(), qf6.M0(2131743876, null));
                break;
            case 19:
                l11.u(getParentActivity(), qf6.M0(2131746497, null));
                break;
            case 20:
                ProfileActivity.m3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.m3(getParentActivity(), true);
                break;
            case 22:
                ve4.a();
                break;
            case 23:
                if (!ah7.s1(this.currentAccount).x2()) {
                    l11.u(getParentActivity(), qf6.M0(2131743874, null));
                    break;
                } else {
                    i5.b(this.currentAccount);
                    break;
                }
            case 24:
                presentFragment(new uu9(bundle, b2));
                break;
            case 25:
                k0(new ywc());
                break;
            case 26:
                presentFragment(new uu9(bundle, b));
                break;
            case 27:
                ij5 ij5Var = new ij5();
                ij5Var.e = true;
                presentFragment(ij5Var);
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

    @Override // fn6
    public final c35 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(cec cecVar, View view) {
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            vx0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new vga(this, (byte) 2));
            return true;
        }
        if (cecVar.I(pha.class)) {
            Object obj2 = cecVar.H;
            String str = obj2 instanceof px8 ? ((px8) obj2).h : obj2 instanceof ng7 ? ((ng7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                dy5 K = dy5.K(this, view);
                K.b(R.drawable.msg_link2, qf6.M0(2131751719, null), new kca((Object) this, (Object) str, (byte) 5), false);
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
        po5 po5Var = new po5(eVar);
        po5Var.c = true;
        po5Var.g = true;
        actionBarLayout.R(po5Var);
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
        this.L.setText(mhc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(fc8.g().f("+" + user.phone));
        }
        String p = mhc.p(user);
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
            str2 = qf6.a0(null, null, 2131743846, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            ve4.g(e, true);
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
            rf5 rf5Var = this.r;
            if (z) {
                rf5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                rf5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        rf5 rf5Var2 = this.r;
        byte b = 1;
        if (z) {
            rf5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<rf5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(rf5Var2, (Property<rf5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new t6a(b, this, z));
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
                ofFloat.addUpdateListener(new p89(this, (byte) 28));
                this.V.setInterpolator(k63.h);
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
        bra braVar = this.simpleActionBar;
        if (!braVar.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        braVar.w(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        hea heaVar = this.S;
        if (heaVar != null) {
            heaVar.a();
            this.S = null;
        }
        es7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar2 = new hea(notificationCenter, this);
        heaVar2.b(2);
        heaVar2.b(es7.z3);
        heaVar2.b(es7.s1);
        this.S = heaVar2;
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
        hea heaVar = this.S;
        if (heaVar != null) {
            heaVar.a();
            this.S = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        lfc lfcVar = this.c.g3;
        if (lfcVar != null) {
            lfcVar.O(false);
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
        zga zgaVar = this.F;
        float f3 = -pl.M(16.0f);
        pr7 pr7Var = zgaVar.n;
        if (pr7Var != null && pr7Var.c) {
            f3 = pr7Var.e.centerY();
        }
        float a = yze.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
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
        this.I.setAlpha(yze.a(pl.z1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.I.setScaleX(scaleX);
        this.I.setScaleY(scaleX);
        this.I.setTranslationX((pl.M(60.0f) * scaleX) + width);
        this.I.setTranslationY((pl.M(60.0f) * scaleX) + f5);
        this.F.setHideProgress(1.0f - a);
    }

    public final void q0() {
        this.L.setTextColor(getThemedColor(wtb.G6));
        this.M.setTextColor(getThemedColor(wtb.y6));
        this.d.V();
        int themedColor = getThemedColor(wtb.d6);
        if (this.P.getBackground() == null || themedColor != this.T) {
            this.T = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.p1(0.0f, themedColor), themedColor}));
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

    @Override // fn6
    public final void v() {
        this.c.C0(0);
    }

    @Override // tr5
    public final boolean x() {
        return false;
    }

    @Override // fn6
    public final void H() {
    }

    @Override // tr5
    public final void U() {
    }

    public gha() {
        this(null);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
