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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jta extends e implements m28, b06, iw6, zf4 {
    public ye6 H;
    public cta I;
    public je0 J;
    public vg0 K;
    public FrameLayout L;
    public FrameLayout M;
    public ImageView N;
    public TextView O;
    public TextView P;
    public TextView Q;
    public boolean R;
    public View S;
    public View T;
    public int U;
    public e4f V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final bp0 a;
    public float a0;
    public tb1 b;
    public float b0;
    public qce c;
    public float c0;
    public v3b d;
    public float d0;
    public v3b e;
    public float e0;
    public bta f;
    public final ArrayList f0;
    public int g0;
    public c06 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public xn5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public jta(Bundle bundle) {
        super(bundle);
        this.a = new bp0(0, this, c93.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // iw6
    public final eb5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // b06
    public final void L(float f) {
        xn5 xn5Var = this.r;
        if (xn5Var == null) {
            return;
        }
        xn5Var.setProgress(f);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            i0();
        }
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
        xn5 xn5Var = this.r;
        if (xn5Var == null) {
            return;
        }
        xn5Var.setProgress(0.0f);
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new zk1((e) this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new tb1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.j0 = true;
        this.simpleActionBar.setTitle(oo6.M0(2131745051, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        u3b E = this.simpleActionBar.E();
        v3b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        v3b a2 = E.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(oo6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, oo6.M0(2131748382, null));
        bta btaVar = new bta(this, this, context);
        this.f = btaVar;
        btaVar.H();
        byte b = 23;
        qce qceVar = new qce(this, new hy8(this, b), new ata(this), new ata(this));
        this.c = qceVar;
        qceVar.setCaptureSectionsDecoratorAllowed(true);
        qce qceVar2 = this.c;
        qceVar2.j3.r = false;
        qceVar2.z1();
        this.c.setSectionsDrawBackground(true);
        wi0.i(this.c, 0, 0, an.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new nj7(this, (byte) 25));
        this.b.addView(this.c, hyg.e(-1, -1, q28.D1));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, hyg.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, hyg.e(-1, -2, 55));
        c06 c06Var = new c06(0, true, true);
        this.h = c06Var;
        c06Var.L = true;
        c06Var.a = this;
        c06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        ye6 ye6Var = new ye6(b, context, this);
        this.H = ye6Var;
        this.x.addView(ye6Var, hyg.d(q28.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new zsa(this, (byte) 5));
        y4h.a(this.H);
        this.x.addOnLayoutChangeListener(new on1(this, (byte) 10));
        this.I = new cta(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, hyg.e(90, 90, 51));
        tb1 tb1Var = this.b;
        tb1Var.addView(this.I, tb1Var.indexOfChild(this.c) + 1, hyg.c(-1.0f, -1));
        this.J = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.K = vg0Var;
        vg0Var.setRoundRadius(an.M(90.0f));
        this.y.addView(this.K, hyg.c(-1.0f, -1));
        xn5 xn5Var = new xn5(this, context);
        this.r = xn5Var;
        xn5Var.setSize(an.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, hyg.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = an.M(32.0f);
        int i = fqd.U6;
        ShapeDrawable I = fqd.I(M, getThemedColor(i));
        drd M2 = hrd.M(i);
        bqd resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        hrd.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = an.M(30.0f);
        int i2 = fqd.xi;
        ShapeDrawable I2 = fqd.I(M3, getThemedColor(i2));
        drd M4 = hrd.M(i2);
        bqd resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        hrd.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(R.drawable.filled_premium_camera);
        this.M.addView(this.N, hyg.e(22, 22, 17));
        this.L.addView(this.M, hyg.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        tb1 tb1Var2 = this.b;
        tb1Var2.addView(this.L, tb1Var2.indexOfChild(this.I) + 1, hyg.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(an.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = g09.m(this.x, this.O, hyg.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = g09.m(this.x, this.P, hyg.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        hrd.X(this.Q, fqd.v6, getResourceProvider());
        this.Q.setPadding(an.M(21.0f), an.M(10.0f), an.M(21.0f), an.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = fqd.c6;
        hrd.R(textView3, fqd.d0(getThemedColor(i3), 2, -1), null, hrd.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new zsa(this, (byte) 6));
        this.S = new View(context);
        w0(true, false);
        this.c.j3.O(false);
        u0(getUserConfig().f());
        y0();
        i0();
        this.simpleActionBar.setBackground(null);
        int i4 = this.mSystemInsets.b;
        if (this.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i4;
            ViewGroup.LayoutParams layoutParams = this.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                this.T.setLayoutParams(layoutParams);
            }
        }
        w0(true, false);
        tb1 tb1Var3 = this.b;
        ata ataVar = new ata(this);
        WeakHashMap weakHashMap = dme.a;
        vle.i(tb1Var3, ataVar);
        tb1 tb1Var4 = this.b;
        this.fragmentView = tb1Var4;
        return tb1Var4;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qce qceVar;
        if (i == q28.E3) {
            u0(getUserConfig().f());
            qce qceVar2 = this.c;
            if (qceVar2 != null) {
                qceVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            u0(getUserConfig().f());
            return;
        }
        if (i != q28.i4) {
            if (i != q28.k4) {
                if ((i == q28.u1 || i == q28.W3) && (qceVar = this.c) != null) {
                    qceVar.j3.O(true);
                    return;
                }
                return;
            }
        } else if (!this.isPaused) {
            bf5.e(this.currentAccount).k(false);
        }
        qce qceVar3 = this.c;
        if (qceVar3 != null) {
            qceVar3.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void i0() {
        o3b o3bVar;
        boolean z;
        if (!this.R || (z = (o3bVar = this.simpleActionBar).Q) == this.j0) {
            return;
        }
        this.j0 = z;
        o3bVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(oo6.M0(z ? 2131754874 : 2131746064, null));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(ArrayList arrayList) {
        byte b;
        int i;
        byte b2 = 0;
        int i2 = 0;
        if (this.d.x()) {
            arrayList.add(zae.F(a.getCurrentActionBarHeight()));
            bta btaVar = this.f;
            ArrayList arrayList2 = btaVar.d;
            ArrayList arrayList3 = btaVar.w;
            if (btaVar.x) {
                ArrayList arrayList4 = btaVar.r;
                int size = arrayList4.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    CharSequence charSequence = (CharSequence) btaVar.n.get(i3);
                    int i6 = sta.b;
                    zae M = zae.M(sta.class);
                    M.m = charSequence;
                    M.H = (m89) obj;
                    arrayList.add(M);
                    i3 = i5;
                }
                if (btaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(zae.s(oo6.M0(2131745038, null)));
                ArrayList arrayList5 = btaVar.s;
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    int i7 = i3 + 1;
                    CharSequence charSequence2 = (CharSequence) btaVar.n.get(i3);
                    int i8 = sta.b;
                    zae M2 = zae.M(sta.class);
                    M2.m = charSequence2;
                    M2.H = (jp7) obj2;
                    arrayList.add(M2);
                    i3 = i7;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(zae.s(oo6.M0(2131745025, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof m89) {
                        m89 m89Var = (m89) obj3;
                        String str = m89Var.a;
                        int i10 = sta.b;
                        zae M3 = zae.M(sta.class);
                        M3.m = str;
                        M3.H = m89Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof jp7) {
                        jp7 jp7Var = (jp7) obj3;
                        String str2 = jp7Var.a;
                        int i11 = sta.b;
                        zae M4 = zae.M(sta.class);
                        M4.m = str2;
                        M4.H = jp7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(zae.s(oo6.M0(2131745038, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                jp7 jp7Var2 = (jp7) arrayList2.get(b2);
                String str3 = jp7Var2.a;
                int i12 = sta.b;
                zae M5 = zae.M(sta.class);
                M5.m = str3;
                M5.H = jp7Var2;
                arrayList.add(M5);
                b2++;
            }
            return;
        }
        arrayList.add(zae.n(this.x, q28.R2));
        this.f0.clear();
        int i13 = 0;
        while (true) {
            b = 4;
            if (i13 >= 4) {
                break;
            }
            if (aee.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
            i13++;
        }
        Collections.sort(this.f0, new sea(b));
        Set set = getMessagesController().A3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(hta.i(oo6.M0(2131749185, null), oo6.M0(2131749186, null), null, null, oo6.M0(2131749187, null), new zsa(this, b2)));
            arrayList.add(zae.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(hta.i(oo6.a0(null, null, 2131752079, uwb.k(new StringBuilder("+"), getUserConfig().f().phone, wm8.g())), an.S2(oo6.M0(2131752078, null), -1, 0, new ysa(this, b3), null), oo6.M0(2131752076, null), new zsa(this, b3), hdb.k2(oo6.M0(2131752074, null)), new zsa(this, (byte) 2)));
            arrayList.add(zae.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(hta.i(oo6.M0(2131742149, null), oo6.M0(2131742148, null), oo6.M0(2131742147, null), new zsa(this, (byte) 3), oo6.M0(2131742146, null), new zsa(this, b)));
            arrayList.add(zae.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(zae.v(oo6.M0(2131745048, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = dta.b;
                zae M6 = zae.M(dta.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(zae.E(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().r4.C0.f) {
            long f = bf5.e(this.currentAccount).f();
            int i16 = fqd.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = oo6.M0(2131742638, null);
            int i17 = ymd.d0;
            i = 1790679020;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(aee.w0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = ymd.b(M0);
            }
            arrayList.add(fta.i(25, 0, 0, i16, charSequence3, null, f > 0 ? c.v(f, false) : null));
            arrayList.add(zae.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(fta.i(1, -14899731, -15431455, R.drawable.settings_account, oo6.M0(2131745050, null), oo6.M0(2131745049, null), null));
        arrayList.add(fta.i(2, -1007845, -1996271, R.drawable.settings_chat, oo6.M0(2131745046, null), oo6.M0(2131745045, null), null));
        arrayList.add(fta.i(3, -11154873, -14175180, R.drawable.settings_privacy, oo6.M0(2131745027, null), oo6.M0(2131745026, null), null));
        arrayList.add(fta.i(5, -765355, -2148011, R.drawable.settings_sounds, oo6.M0(2131745031, null), oo6.M0(2131745030, null), null));
        arrayList.add(fta.i(6, -11565578, -13276952, R.drawable.settings_data, oo6.M0(2131745044, null), oo6.M0(2131745043, null), null));
        arrayList.add(fta.i(7, -14899731, -15497247, R.drawable.settings_folders, oo6.M0(2131745037, null), oo6.M0(2131745036, null), null));
        arrayList.add(fta.i(8, -13451058, -14836538, R.drawable.settings_devices, oo6.M0(2131745041, null), oo6.M0(2131745040, null), null));
        arrayList.add(fta.i(9, -881871, -1940716, R.drawable.settings_power, oo6.M0(2131745029, null), oo6.M0(2131745028, null), null));
        arrayList.add(fta.i(10, -3903756, -6335009, R.drawable.settings_language, oo6.M0(2131745034, null), oo6.j0(), null));
        arrayList.add(zae.E(null));
        if (!z && getMessagesController().r4.C0.f) {
            long f2 = bf5.e(this.currentAccount).f();
            int i18 = fqd.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = oo6.M0(2131742638, null);
            int i19 = ymd.d0;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(aee.w0).getCurrentTime() - i <= 2419200) {
                charSequence4 = ymd.b(M02);
            }
            arrayList.add(fta.i(25, 0, 0, i18, charSequence4, null, f2 > 0 ? c.v(f2, false) : null));
            arrayList.add(zae.E(null));
        }
        if (!getMessagesController().T3()) {
            arrayList.add(fta.i(11, -4826625, -10388225, R.drawable.settings_premium, oo6.M0(2131743680, null), null, null));
        }
        if (getMessagesController().p5()) {
            tfb v = tfb.v(this.currentAccount, false);
            arrayList.add(fta.i(12, -1071598, -1608430, R.drawable.settings_stars, oo6.M0(2131743664, null), null, (!v.e || v.m().amount <= 0) ? "" : xhb.P0(v.m(), 0.85f, ' ')));
        }
        tfb v2 = tfb.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(fta.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, oo6.M0(2131749174, null), null, xhb.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().T3()) {
            arrayList.add(fta.i(15, -765355, -2148011, R.drawable.settings_dollar_circle, oo6.M0(2131743701, null), null, null));
        }
        if (!getMessagesController().U3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(fta.i(29, -14899731, -15431455, R.drawable.settings_business, ymd.b(oo6.M0(2131742485, null)), null, null));
            }
            arrayList.add(fta.i(16, -816335, -1940716, R.drawable.settings_gift, oo6.M0(2131745195, null), null, null));
        }
        if (((zae) w50.g(1, arrayList)).a != 7) {
            arrayList.add(zae.E(null));
        }
        arrayList.add(zae.v(oo6.M0(2131745035, null)));
        arrayList.add(fta.i(17, -1007845, -1996271, R.drawable.settings_ask, oo6.M0(2131753939, null), null, null));
        arrayList.add(fta.i(18, -14965523, -15431455, R.drawable.settings_faq, oo6.M0(2131743691, null), null, null));
        arrayList.add(fta.i(23, -3903756, -6335009, R.drawable.settings_features, oo6.M0(2131743688, null), null, null));
        arrayList.add(fta.i(19, -11154873, -14175180, R.drawable.settings_policy, oo6.M0(2131746349, null), null, null));
        if (z31.a) {
            arrayList.add(zae.E(null));
            arrayList.add(zae.v(oo6.M0(2131745042, null)));
            arrayList.add(fta.i(20, -11154873, -14175180, 0, oo6.M0(2131751536, null), null, null));
            arrayList.add(fta.i(21, -11154873, -14175180, 0, oo6.M0(2131751537, null), null, null));
            arrayList.add(fta.i(22, -765355, -2148011, 0, oo6.M0(2131751573, null), null, null));
        }
        arrayList.add(zae.m(this.Q));
    }

    @Override // iw6
    public final eb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void k0() {
        wp7.w1(this.currentAccount).k0(null);
    }

    public final /* synthetic */ void l0() {
        TLRPC.User b2 = wp7.w1(this.currentAccount).b2(Long.valueOf(aee.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = aee.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        c06 c06Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        c06Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new ysa(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.i0 = -1;
        if (tL_error == null) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    getMessagesController().p4(b2, false, false);
                }
            } else {
                getUserConfig().v(b2);
            }
            doc docVar = (doc) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = docVar.photo.sizes;
            TLRPC.PhotoSize y = gk4.y(arrayList, q28.f2, false, null, false);
            TLRPC.PhotoSize y2 = gk4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = docVar.photo.video_sizes.isEmpty() ? null : gk4.z(1000, docVar.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = docVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                gk4.I(this.currentAccount);
                File M = gk4.M(y, null, true, true);
                gk4.I(this.currentAccount);
                gk4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String j = uwb.j(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                lz5.z().P(j, uwb.j(sb2, y.location.local_id, "@90_90"), mz5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                gk4.I(this.currentAccount);
                new File(str).renameTo(gk4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                gk4.I(this.currentAccount);
                File M2 = gk4.M(y2, null, true, true);
                gk4.I(this.currentAccount);
                gk4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().r1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = docVar.photo;
                getMessagesStorage().q2(c2, false);
            }
            u0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(wp7.A5));
        getNotificationCenter().k(q28.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void n0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(mz5.e(fileLocation), "90_90", this.J, null);
            v0(true, false);
        } else {
            if (this.s == null) {
                return;
            }
            if (photoSize != null) {
                this.s = photoSize.location;
            }
            if (photoSize2 != null) {
                this.w = photoSize2.location;
            }
            wfd wfdVar = new wfd();
            if (inputFile != null) {
                wfdVar.file = inputFile;
                wfdVar.flags |= 1;
            }
            if (inputFile2 != null) {
                wfdVar.video = inputFile2;
                int i = wfdVar.flags;
                wfdVar.video_start_ts = d;
                wfdVar.flags = i | 6;
            }
            if (videoSize != null) {
                wfdVar.video_emoji_markup = videoSize;
                wfdVar.flags |= 16;
            }
            this.i0 = getConnectionsManager().sendRequest(wfdVar, new tn7(this, str, (byte) 26));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void o0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
        c57 e0 = c57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new kk7((Object) e0, (Object) tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        o3b o3bVar = this.simpleActionBar;
        if (!o3bVar.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        o3bVar.y(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e4f e4fVar = this.V;
        if (e4fVar != null) {
            e4fVar.a();
            this.V = null;
        }
        q28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        e4f e4fVar2 = new e4f(notificationCenter, this);
        e4fVar2.b(2);
        e4fVar2.b(q28.E3);
        e4fVar2.b(q28.i4);
        e4fVar2.b(q28.k4);
        e4fVar2.b(q28.u1);
        e4fVar2.b(q28.W3);
        this.V = e4fVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        this.h0 = this.R ? an.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e4f e4fVar = this.V;
        if (e4fVar != null) {
            e4fVar.a();
            this.V = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bf5.e(this.currentAccount).k(false);
        kce kceVar = this.c.j3;
        if (kceVar != null) {
            kceVar.O(false);
        }
    }

    public final void p0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        jad jadVar = new jad();
        jadVar.bot = wp7.w1(this.currentAccount).s1(tL_attachMenuBot.bot_id);
        jadVar.enabled = true;
        jadVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jadVar, new tn7(this, tL_attachMenuBot, (byte) 27), 66);
    }

    public final void q0(zae zaeVar) {
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
                w2f.a(getParentActivity(), new qt9(this, tL_attachMenuBot, (byte) 10), null);
                return;
            } else {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
            }
        }
        if (zaeVar.J(dta.class)) {
            int i = zaeVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
                return;
            }
            return;
        }
        if (zaeVar.J(sta.class)) {
            Object obj2 = zaeVar.H;
            if (obj2 instanceof m89) {
                m89 m89Var = (m89) obj2;
                ww5 parentLayout = getParentLayout();
                m89Var.b.run();
                an.k3(parentLayout, m89Var.c);
            } else if (obj2 instanceof jp7) {
                q28.f(this.currentAccount).k(q28.e1, this.f.I, ((jp7) obj2).c);
            }
            Object obj3 = zaeVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (zaeVar.d) {
            case 1:
                s0(new UserInfoActivity());
                break;
            case 2:
                s0(new ThemeActivity(0));
                break;
            case 3:
                s0(new PrivacySettingsActivity());
                break;
            case 5:
                s0(new NotificationsSettingsActivity());
                break;
            case 6:
                s0(new DataSettingsActivity());
                break;
            case 7:
                s0(new FiltersSetupActivity());
                break;
            case 8:
                s0(new SessionsActivity(0));
                break;
            case 9:
                s0(new ol6());
                break;
            case 10:
                s0(new LanguageSelectActivity());
                break;
            case 11:
                s0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                s0(new xhb());
                break;
            case 13:
                s0(new zjd());
                break;
            case 15:
                s0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                a85.c1(false, hm0.a(aee.w0).b());
                break;
            case 17:
                showDialog(dl.R(this, this.resourceProvider));
                break;
            case 18:
                f31.u(getParentActivity(), oo6.M0(2131743689, null));
                break;
            case 19:
                f31.u(getParentActivity(), oo6.M0(2131746347, null));
                break;
            case 20:
                ProfileActivity.J3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.J3(getParentActivity(), true);
                break;
            case 22:
                lk4.a();
                break;
            case 23:
                if (!wp7.w1(this.currentAccount).B2()) {
                    f31.u(getParentActivity(), oo6.M0(2131743687, null));
                    break;
                } else {
                    i5.b(this.currentAccount);
                    break;
                }
            case 25:
                s0(new bwe());
                break;
            case 29:
                int i2 = this.currentAccount;
                ArrayList arrayList = vt9.V;
                tfb.v(i2, false).U();
                vt9 vt9Var = new vt9(i2, aee.h(i2).e());
                vt9Var.e = true;
                s0(vt9Var);
                break;
        }
    }

    public final boolean r0(zae zaeVar, View view) {
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            nz0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new ysa(this, (byte) 2));
            return true;
        }
        if (zaeVar.J(sta.class)) {
            Object obj2 = zaeVar.H;
            String str = obj2 instanceof m89 ? ((m89) obj2).h : obj2 instanceof jp7 ? ((jp7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                w66 K = w66.K(this, view);
                K.b(R.drawable.msg_link2, oo6.M0(2131751685, null), new oma((Object) this, (Object) str, (byte) 7), false);
                K.Z(this.c.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void s0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (!an.S1() || (launchActivity = LaunchActivity.N1) == null || (actionBarLayout = launchActivity.u0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.k(false, false);
        }
        tw5 tw5Var = new tw5(eVar);
        tw5Var.c = true;
        tw5Var.g = true;
        actionBarLayout.R(tw5Var);
    }

    public final void t0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void u0(TLRPC.User user) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.q(user);
        this.K.g(user, this.J);
        this.O.setText(nee.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(wm8.g().f("+" + user.phone));
        }
        String p = nee.p(user);
        if (p != null) {
            sb.append(" • @");
            sb.append(p);
        }
        this.P.setText(sb);
        TextView textView = this.Q;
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
            str2 = oo6.a0(null, null, 2131743659, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            lk4.g(e, true);
        }
        textView.setText(str2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, boolean z2) {
        if (this.r == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        if (!z2) {
            xn5 xn5Var = this.r;
            if (z) {
                xn5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                xn5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        xn5 xn5Var2 = this.r;
        if (z) {
            xn5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<xn5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(xn5Var2, (Property<xn5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new op4((byte) 29, this, z));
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
    public final void w0(boolean z, boolean z2) {
        boolean z3;
        ValueAnimator valueAnimator;
        if (!this.d.x()) {
            if (this.c.getChildCount() > 0) {
                View childAt = this.c.getChildAt(0);
                this.c.getClass();
                if (RecyclerView.U(childAt) <= 0) {
                }
            }
            z3 = false;
            if (this.X == z3 || z) {
                this.X = z3;
                valueAnimator = this.Y;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Y = null;
                }
                if (z2) {
                    t0(z3 ? 1.0f : 0.0f);
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.simpleActionBar.getTitlesAlpha(), z3 ? 1.0f : 0.0f);
                this.Y = ofFloat;
                ofFloat.addUpdateListener(new gfa(this, (byte) 8));
                this.Y.setInterpolator(c93.h);
                this.Y.setDuration(420L);
                this.Y.start();
                return;
            }
            return;
        }
        z3 = true;
        if (this.X == z3) {
        }
        this.X = z3;
        valueAnimator = this.Y;
        if (valueAnimator != null) {
        }
        if (z2) {
        }
    }

    @Override // iw6
    public final void x() {
        this.c.E0(0);
    }

    public final void x0() {
        if (this.I == null || this.y == null) {
            return;
        }
        float height = this.H.getHeight() / 2.0f;
        View view = this.H;
        float f = 1.0f;
        while (view != null && view != this.fragmentView && (view.getParent() instanceof View)) {
            height += view.getY();
            f *= view.getAlpha();
            view = (View) view.getParent();
        }
        if (view != this.fragmentView || !this.H.isAttachedToWindow() || this.H.getHeight() == 0) {
            if (this.b0 != 0.0f) {
                this.b0 = 0.0f;
                this.I.setHideProgress(1.0f);
                this.L.setAlpha(0.0f);
                return;
            }
            return;
        }
        float f2 = 0.0f;
        for (View view2 = this.x; view2 != null && view2 != this.c && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
            f2 += view2.getY();
        }
        float paddingTop = (height - f2) + this.c.getPaddingTop();
        cta ctaVar = this.I;
        float f3 = -an.M(16.0f);
        z18 z18Var = ctaVar.n;
        if (z18Var != null && z18Var.c) {
            f3 = z18Var.e.centerY();
        }
        float a = lzg.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.c0 = height;
        this.d0 = paddingTop;
        this.e0 = f3;
        float M = an.M(90.0f);
        float scaleX = this.H.getScaleX() * (an.V1(an.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
        float f4 = (M * scaleX) / 2.0f;
        float width = (this.I.getWidth() / 2.0f) - f4;
        if (max == this.Z && scaleX == this.a0 && a == this.b0 && f == this.I.getAlpha() && width == this.y.getTranslationX()) {
            return;
        }
        this.Z = max;
        this.a0 = scaleX;
        this.b0 = a;
        this.I.setAlpha(f);
        this.y.setScaleX(scaleX);
        this.y.setScaleY(scaleX);
        this.y.setTranslationX(width);
        float f5 = max - f4;
        this.y.setTranslationY(f5);
        this.L.setAlpha(lzg.a(an.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.L.setScaleX(scaleX);
        this.L.setScaleY(scaleX);
        this.L.setTranslationX((an.M(60.0f) * scaleX) + width);
        this.L.setTranslationY((an.M(60.0f) * scaleX) + f5);
        this.I.setHideProgress(1.0f - a);
    }

    public final void y0() {
        this.O.setTextColor(getThemedColor(fqd.A6));
        this.P.setTextColor(getThemedColor(fqd.s6));
        this.d.V();
        int themedColor = getThemedColor(fqd.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // iw6
    public final void J() {
    }

    @Override // b06
    public final void a0() {
    }

    public jta() {
        this(null);
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
