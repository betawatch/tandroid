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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jfa extends e implements ss7, gr5, gn6, ka4 {
    public ju5 H;
    public cfa I;
    public nd0 J;
    public wf0 K;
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
    public r7g V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final zn0 a;
    public float a0;
    public ca1 b;
    public float b0;
    public pgf c;
    public float c0;
    public woa d;
    public float d0;
    public woa e;
    public float e0;
    public bfa f;
    public final ArrayList f0;
    public int g0;
    public hr5 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public rf5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public jfa(Bundle bundle) {
        super(bundle);
        this.a = new zn0(0, this, t43.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    @Override // gr5
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1((e) this, k1cVar, k1cVar2, dbdVar, photoSize2, photoSize, d, str, (byte) 6));
    }

    @Override // gn6
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // gr5
    public final void M(float f) {
        rf5 rf5Var = this.r;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(f);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            f0();
        }
    }

    @Override // gr5
    public final void V(boolean z, boolean z2) {
        rf5 rf5Var = this.r;
        if (rf5Var == null) {
            return;
        }
        rf5Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ca1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.j0 = true;
        this.simpleActionBar.setTitle(rf6.M0(2131745018, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 20));
        this.simpleActionBar.setBackground(null);
        voa E = this.simpleActionBar.E();
        woa a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new n30(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        woa a2 = E.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(rf6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, rf6.M0(2131748349, null));
        bfa bfaVar = new bfa(this, this, context);
        this.f = bfaVar;
        bfaVar.H();
        pgf pgfVar = new pgf(this, new un8(this, (byte) 23), new afa(this), new afa(this));
        this.c = pgfVar;
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        pgf pgfVar2 = this.c;
        pgfVar2.j3.r = false;
        pgfVar2.z1();
        this.c.setSectionsDrawBackground(true);
        xh0.i(this.c, 0, 0, pm.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new q87(this, (byte) 29));
        this.b.addView(this.c, g2i.e(-1, -1, ws7.D1));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, g2i.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, g2i.e(-1, -2, 55));
        hr5 hr5Var = new hr5(0, true, true);
        this.h = hr5Var;
        hr5Var.L = true;
        hr5Var.a = this;
        hr5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        ju5 ju5Var = new ju5((byte) 28, context, this);
        this.H = ju5Var;
        this.x.addView(ju5Var, g2i.d(ws7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new zea(this, (byte) 5));
        u8i.a(this.H);
        this.x.addOnLayoutChangeListener(new ml1(this, (byte) 10));
        this.I = new cfa(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, g2i.e(90, 90, 51));
        ca1 ca1Var = this.b;
        ca1Var.addView(this.I, ca1Var.indexOfChild(this.c) + 1, g2i.c(-1.0f, -1));
        this.J = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.K = wf0Var;
        wf0Var.setRoundRadius(pm.M(90.0f));
        this.y.addView(this.K, g2i.c(-1.0f, -1));
        rf5 rf5Var = new rf5(this, context);
        this.r = rf5Var;
        rf5Var.setSize(pm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, g2i.c(-1.0f, -1));
        u0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = pm.M(32.0f);
        int i = ave.U6;
        ShapeDrawable I = ave.I(M, getThemedColor(i));
        xve M2 = bwe.M(i);
        wue resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        bwe.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = pm.M(30.0f);
        int i2 = ave.xi;
        ShapeDrawable I2 = ave.I(M3, getThemedColor(i2));
        xve M4 = bwe.M(i2);
        wue resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        bwe.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(R.drawable.filled_premium_camera);
        this.M.addView(this.N, g2i.e(22, 22, 17));
        this.L.addView(this.M, g2i.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        ca1 ca1Var2 = this.b;
        ca1Var2.addView(this.L, ca1Var2.indexOfChild(this.I) + 1, g2i.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(pm.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = qp8.m(this.x, this.O, g2i.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = qp8.m(this.x, this.P, g2i.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        bwe.X(this.Q, ave.v6, getResourceProvider());
        this.Q.setPadding(pm.M(21.0f), pm.M(10.0f), pm.M(21.0f), pm.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = ave.c6;
        bwe.R(textView3, ave.d0(getThemedColor(i3), 2, -1), null, bwe.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new zea(this, (byte) 6));
        this.S = new View(context);
        v0(true, false);
        this.c.j3.O(false);
        t0(getUserConfig().f());
        x0();
        f0();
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
        v0(true, false);
        ca1 ca1Var3 = this.b;
        afa afaVar = new afa(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ca1Var3, afaVar);
        ca1 ca1Var4 = this.b;
        this.fragmentView = ca1Var4;
        return ca1Var4;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pgf pgfVar;
        if (i == ws7.E3) {
            t0(getUserConfig().f());
            pgf pgfVar2 = this.c;
            if (pgfVar2 != null) {
                pgfVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            t0(getUserConfig().f());
            return;
        }
        if (i != ws7.i4) {
            if (i != ws7.k4) {
                if ((i == ws7.u1 || i == ws7.W3) && (pgfVar = this.c) != null) {
                    pgfVar.j3.O(true);
                    return;
                }
                return;
            }
        } else if (!this.isPaused) {
            h85.e(this.currentAccount).k(false);
        }
        pgf pgfVar3 = this.c;
        if (pgfVar3 != null) {
            pgfVar3.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // gr5
    public final boolean e() {
        return true;
    }

    public final void f0() {
        poa poaVar;
        boolean z;
        if (!this.R || (z = (poaVar = this.simpleActionBar).Q) == this.j0) {
            return;
        }
        this.j0 = z;
        poaVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(rf6.M0(z ? 2131754874 : 2131746031, null));
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(ArrayList arrayList) {
        byte b;
        int i;
        byte b2 = 0;
        int i2 = 0;
        if (this.d.x()) {
            arrayList.add(aff.F(a.getCurrentActionBarHeight()));
            bfa bfaVar = this.f;
            ArrayList arrayList2 = bfaVar.d;
            ArrayList arrayList3 = bfaVar.w;
            if (bfaVar.x) {
                ArrayList arrayList4 = bfaVar.r;
                int size = arrayList4.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    CharSequence charSequence = (CharSequence) bfaVar.n.get(i3);
                    int i6 = sfa.b;
                    aff M = aff.M(sfa.class);
                    M.m = charSequence;
                    M.H = (fx8) obj;
                    arrayList.add(M);
                    i3 = i5;
                }
                if (bfaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(aff.s(rf6.M0(2131745005, null)));
                ArrayList arrayList5 = bfaVar.s;
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    int i7 = i3 + 1;
                    CharSequence charSequence2 = (CharSequence) bfaVar.n.get(i3);
                    int i8 = sfa.b;
                    aff M2 = aff.M(sfa.class);
                    M2.m = charSequence2;
                    M2.H = (tf7) obj2;
                    arrayList.add(M2);
                    i3 = i7;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(aff.s(rf6.M0(2131744992, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof fx8) {
                        fx8 fx8Var = (fx8) obj3;
                        String str = fx8Var.a;
                        int i10 = sfa.b;
                        aff M3 = aff.M(sfa.class);
                        M3.m = str;
                        M3.H = fx8Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof tf7) {
                        tf7 tf7Var = (tf7) obj3;
                        String str2 = tf7Var.a;
                        int i11 = sfa.b;
                        aff M4 = aff.M(sfa.class);
                        M4.m = str2;
                        M4.H = tf7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(aff.s(rf6.M0(2131745005, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                tf7 tf7Var2 = (tf7) arrayList2.get(b2);
                String str3 = tf7Var2.a;
                int i12 = sfa.b;
                aff M5 = aff.M(sfa.class);
                M5.m = str3;
                M5.H = tf7Var2;
                arrayList.add(M5);
                b2++;
            }
            return;
        }
        arrayList.add(aff.n(this.x, ws7.R2));
        this.f0.clear();
        int i13 = 0;
        while (true) {
            b = 4;
            if (i13 >= 4) {
                break;
            }
            if (zhf.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
            i13++;
        }
        Collections.sort(this.f0, new mx9((byte) 8));
        Set set = getMessagesController().A3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(hfa.i(rf6.M0(2131749185, null), rf6.M0(2131749186, null), null, null, rf6.M0(2131749187, null), new zea(this, b2)));
            arrayList.add(aff.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(hfa.i(rf6.a0(null, null, 2131752079, loa.m(new StringBuilder("+"), getUserConfig().f().phone, oc8.g())), pm.S2(rf6.M0(2131752078, null), -1, 0, new yea(this, b3), null), rf6.M0(2131752076, null), new zea(this, b3), zxa.l2(rf6.M0(2131752074, null)), new zea(this, (byte) 2)));
            arrayList.add(aff.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(hfa.i(rf6.M0(2131742112, null), rf6.M0(2131742111, null), rf6.M0(2131742110, null), new zea(this, (byte) 3), rf6.M0(2131742109, null), new zea(this, b)));
            arrayList.add(aff.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(aff.v(rf6.M0(2131745015, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = dfa.b;
                aff M6 = aff.M(dfa.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(aff.E(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().r4.D0.f) {
            long f = h85.e(this.currentAccount).f();
            int i16 = ave.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = rf6.M0(2131742601, null);
            int i17 = rre.d0;
            i = 1790679020;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(zhf.w0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = rre.b(M0);
            }
            arrayList.add(ffa.i(25, 0, 0, i16, charSequence3, null, f > 0 ? c.v(f, false) : null));
            arrayList.add(aff.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(ffa.i(1, -14899731, -15431455, R.drawable.settings_account, rf6.M0(2131745017, null), rf6.M0(2131745016, null), null));
        arrayList.add(ffa.i(2, -1007845, -1996271, R.drawable.settings_chat, rf6.M0(2131745013, null), rf6.M0(2131745012, null), null));
        arrayList.add(ffa.i(3, -11154873, -14175180, R.drawable.settings_privacy, rf6.M0(2131744994, null), rf6.M0(2131744993, null), null));
        arrayList.add(ffa.i(5, -765355, -2148011, R.drawable.settings_sounds, rf6.M0(2131744998, null), rf6.M0(2131744997, null), null));
        arrayList.add(ffa.i(6, -11565578, -13276952, R.drawable.settings_data, rf6.M0(2131745011, null), rf6.M0(2131745010, null), null));
        arrayList.add(ffa.i(7, -14899731, -15497247, R.drawable.settings_folders, rf6.M0(2131745004, null), rf6.M0(2131745003, null), null));
        arrayList.add(ffa.i(8, -13451058, -14836538, R.drawable.settings_devices, rf6.M0(2131745008, null), rf6.M0(2131745007, null), null));
        arrayList.add(ffa.i(9, -881871, -1940716, R.drawable.settings_power, rf6.M0(2131744996, null), rf6.M0(2131744995, null), null));
        arrayList.add(ffa.i(10, -3903756, -6335009, R.drawable.settings_language, rf6.M0(2131745001, null), rf6.j0(), null));
        arrayList.add(aff.E(null));
        if (!z && getMessagesController().r4.D0.f) {
            long f2 = h85.e(this.currentAccount).f();
            int i18 = ave.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = rf6.M0(2131742601, null);
            int i19 = rre.d0;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(zhf.w0).getCurrentTime() - i <= 2419200) {
                charSequence4 = rre.b(M02);
            }
            arrayList.add(ffa.i(25, 0, 0, i18, charSequence4, null, f2 > 0 ? c.v(f2, false) : null));
            arrayList.add(aff.E(null));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(ffa.i(11, -4826625, -10388225, R.drawable.settings_premium, rf6.M0(2131743644, null), null, null));
        }
        if (getMessagesController().n5()) {
            l0b v = l0b.v(this.currentAccount, false);
            arrayList.add(ffa.i(12, -1071598, -1608430, R.drawable.settings_stars, rf6.M0(2131743628, null), null, (!v.e || v.m().amount <= 0) ? "" : n2b.P0(v.m(), 0.85f, ' ')));
        }
        l0b v2 = l0b.v(this.currentAccount, true);
        xxc m = v2.m();
        if (v2.e && zbi.c(m)) {
            arrayList.add(ffa.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, rf6.M0(2131749174, null), null, n2b.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(ffa.i(15, -765355, -2148011, R.drawable.settings_dollar_circle, rf6.M0(2131743665, null), null, null));
        }
        if (!getMessagesController().S3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(ffa.i(29, -14899731, -15431455, R.drawable.settings_business, rre.b(rf6.M0(2131742448, null)), null, null));
            }
            arrayList.add(ffa.i(16, -816335, -1940716, R.drawable.settings_gift, rf6.M0(2131745162, null), null, null));
        }
        if (((aff) c50.g(1, arrayList)).a != 7) {
            arrayList.add(aff.E(null));
        }
        arrayList.add(aff.v(rf6.M0(2131745002, null)));
        arrayList.add(ffa.i(17, -1007845, -1996271, R.drawable.settings_ask, rf6.M0(2131753939, null), null, null));
        arrayList.add(ffa.i(18, -14965523, -15431455, R.drawable.settings_faq, rf6.M0(2131743655, null), null, null));
        arrayList.add(ffa.i(23, -3903756, -6335009, R.drawable.settings_features, rf6.M0(2131743652, null), null, null));
        arrayList.add(ffa.i(19, -11154873, -14175180, R.drawable.settings_policy, rf6.M0(2131746316, null), null, null));
        if (n21.a) {
            arrayList.add(aff.E(null));
            arrayList.add(aff.v(rf6.M0(2131745009, null)));
            arrayList.add(ffa.i(20, -11154873, -14175180, 0, rf6.M0(2131751536, null), null, null));
            arrayList.add(ffa.i(21, -11154873, -14175180, 0, rf6.M0(2131751537, null), null, null));
            arrayList.add(ffa.i(22, -765355, -2148011, 0, rf6.M0(2131751573, null), null, null));
        }
        arrayList.add(aff.m(this.Q));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    @Override // gn6
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void j0() {
        gg7.w1(this.currentAccount).k0(null);
    }

    public final /* synthetic */ void k0() {
        s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(zhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = zhf.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        hr5 hr5Var = this.h;
        q9d q9dVar = b2.photo;
        hr5Var.n((q9dVar == null || q9dVar.photo_big == null || (q9dVar instanceof s9d)) ? false : true, new yea(this, (byte) 0), new j5((byte) 6), 0);
    }

    public final void l0(jxb jxbVar, TLObject tLObject, String str) {
        this.i0 = -1;
        if (jxbVar == null) {
            s8d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    getMessagesController().n4(b2, false, false);
                }
            } else {
                getUserConfig().v(b2);
            }
            jsd jsdVar = (jsd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
            TLRPC.PhotoSize y = le4.y(arrayList, ws7.f2, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(arrayList, 800, false, null, false);
            dbd z = jsdVar.photo.video_sizes.isEmpty() ? null : le4.z(1000, jsdVar.photo.video_sizes);
            r9d r9dVar = new r9d();
            b2.photo = r9dVar;
            r9dVar.photo_id = jsdVar.photo.id;
            if (y != null) {
                r9dVar.photo_small = y.location;
            }
            if (y2 != null) {
                r9dVar.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                le4.I(this.currentAccount);
                File M = le4.M(y, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String l = loa.l(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sq5.z().P(l, loa.l(sb2, y.location.local_id, "@90_90"), tq5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                le4.I(this.currentAccount);
                new File(str).renameTo(le4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                le4.I(this.currentAccount);
                File M2 = le4.M(y2, null, true, true);
                le4.I(this.currentAccount);
                le4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            t8d c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = jsdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
            t0(b2);
        }
        this.s = null;
        this.w = null;
        u0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(gg7.A5));
        getNotificationCenter().k(ws7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void m0(k1c k1cVar, k1c k1cVar2, dbd dbdVar, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (k1cVar == null && k1cVar2 == null && dbdVar == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.n(tq5.e(fileLocation), "90_90", this.J, null);
            u0(true, false);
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
            cle cleVar = new cle();
            if (k1cVar != null) {
                cleVar.file = k1cVar;
                cleVar.flags |= 1;
            }
            if (k1cVar2 != null) {
                cleVar.video = k1cVar2;
                int i = cleVar.flags;
                cleVar.video_start_ts = d;
                cleVar.flags = i | 6;
            }
            if (dbdVar != null) {
                cleVar.video_emoji_markup = dbdVar;
                cleVar.flags |= 16;
            }
            this.i0 = getConnectionsManager().sendRequest(cleVar, new pa7(this, str, (byte) 28));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void n0(mkb mkbVar) {
        mkbVar.side_menu_disclaimer_needed = false;
        mkbVar.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, mkbVar, null, true);
        cw6 e0 = cw6.e0(this.currentAccount);
        ukb ukbVar = e0.b;
        if (ukbVar != null) {
            e0.getMessagesStorage().a.b(new bb7((Object) e0, (Object) ukbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void o0(mkb mkbVar) {
        pfe pfeVar = new pfe();
        pfeVar.bot = gg7.w1(this.currentAccount).s1(mkbVar.bot_id);
        pfeVar.enabled = true;
        pfeVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(pfeVar, new pa7(this, mkbVar, (byte) 27), 66);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        poa poaVar = this.simpleActionBar;
        if (!poaVar.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        poaVar.y(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        r7g r7gVar = this.V;
        if (r7gVar != null) {
            r7gVar.a();
            this.V = null;
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar2 = new r7g(notificationCenter, this);
        r7gVar2.b(2);
        r7gVar2.b(ws7.E3);
        r7gVar2.b(ws7.i4);
        r7gVar2.b(ws7.k4);
        r7gVar2.b(ws7.u1);
        r7gVar2.b(ws7.W3);
        this.V = r7gVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        this.h0 = this.R ? pm.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        r7g r7gVar = this.V;
        if (r7gVar != null) {
            r7gVar.a();
            this.V = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        h85.e(this.currentAccount).k(false);
        kgf kgfVar = this.c.j3;
        if (kgfVar != null) {
            kgfVar.O(false);
        }
    }

    public final void p0(aff affVar) {
        Object obj = affVar.H;
        if (obj instanceof qkb) {
            mkb mkbVar = (mkb) obj;
            if (mkbVar.inactive || mkbVar.side_menu_disclaimer_needed) {
                qqf.c(getParentActivity(), new li9(this, mkbVar, (byte) 9), null);
                return;
            } else {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, mkbVar, null, true);
            }
        }
        if (affVar.J(dfa.class)) {
            int i = affVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
                return;
            }
            return;
        }
        if (affVar.J(sfa.class)) {
            Object obj2 = affVar.H;
            if (obj2 instanceof fx8) {
                fx8 fx8Var = (fx8) obj2;
                fo5 parentLayout = getParentLayout();
                fx8Var.b.run();
                pm.k3(parentLayout, fx8Var.c);
            } else if (obj2 instanceof tf7) {
                ws7.f(this.currentAccount).k(ws7.e1, this.f.I, ((tf7) obj2).c);
            }
            Object obj3 = affVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (affVar.d) {
            case 1:
                r0(new UserInfoActivity());
                break;
            case 2:
                r0(new ThemeActivity(0));
                break;
            case 3:
                r0(new PrivacySettingsActivity());
                break;
            case 5:
                r0(new NotificationsSettingsActivity());
                break;
            case 6:
                r0(new DataSettingsActivity());
                break;
            case 7:
                r0(new FiltersSetupActivity());
                break;
            case 8:
                r0(new SessionsActivity(0));
                break;
            case 9:
                r0(new ac6());
                break;
            case 10:
                r0(new LanguageSelectActivity());
                break;
            case 11:
                r0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                r0(new n2b());
                break;
            case 13:
                r0(new zoe());
                break;
            case 15:
                r0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                i15.c1(false, gl0.a(zhf.w0).b());
                break;
            case 17:
                showDialog(sk.R(this, this.resourceProvider));
                break;
            case 18:
                j4h.u(getParentActivity(), rf6.M0(2131743653, null));
                break;
            case 19:
                j4h.u(getParentActivity(), rf6.M0(2131746314, null));
                break;
            case 20:
                ProfileActivity.J3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.J3(getParentActivity(), true);
                break;
            case 22:
                qe4.a();
                break;
            case 23:
                if (!gg7.w1(this.currentAccount).B2()) {
                    j4h.u(getParentActivity(), rf6.M0(2131743651, null));
                    break;
                } else {
                    rzg.b(this.currentAccount);
                    break;
                }
            case 25:
                r0(new wzf());
                break;
            case 29:
                int i2 = this.currentAccount;
                ArrayList arrayList = uh9.T;
                l0b.v(i2, false).U();
                uh9 uh9Var = new uh9(i2, zhf.h(i2).e());
                uh9Var.e = true;
                r0(uh9Var);
                break;
        }
    }

    public final boolean q0(aff affVar, View view) {
        Object obj = affVar.H;
        if (obj instanceof qkb) {
            cy0.l(this.currentAccount, ((mkb) obj).bot_id, new yea(this, (byte) 2));
            return true;
        }
        if (affVar.J(sfa.class)) {
            Object obj2 = affVar.H;
            String str = obj2 instanceof fx8 ? ((fx8) obj2).h : obj2 instanceof tf7 ? ((tf7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                wx5 K = wx5.K(this, view);
                K.b(R.drawable.msg_link2, rf6.M0(2131751685, null), new s2a((Object) this, (Object) str, (byte) 12), false);
                K.Z(this.c.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void r0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (!pm.S1() || (launchActivity = LaunchActivity.N1) == null || (actionBarLayout = launchActivity.u0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.k(false, false);
        }
        co5 co5Var = new co5(eVar);
        co5Var.c = true;
        co5Var.g = true;
        actionBarLayout.R(co5Var);
    }

    public final void s0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void t0(s8d s8dVar) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.p(s8dVar);
        this.K.g(s8dVar, this.J);
        this.O.setText(iif.r(s8dVar));
        StringBuilder sb = new StringBuilder();
        if (s8dVar != null) {
            sb.append(oc8.g().f("+" + s8dVar.phone));
        }
        String p = iif.p(s8dVar);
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
            str2 = rf6.a0(null, null, 2131743623, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void u0(boolean z, boolean z2) {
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
        if (z) {
            rf5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<rf5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(rf5Var2, (Property<rf5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new ij4(this, z, (byte) 29));
        this.n.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // gn6
    public final void v() {
        this.c.E0(0);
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
    public final void v0(boolean z, boolean z2) {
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
                    s0(z3 ? 1.0f : 0.0f);
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.simpleActionBar.getTitlesAlpha(), z3 ? 1.0f : 0.0f);
                this.Y = ofFloat;
                ofFloat.addUpdateListener(new f2a(this, (byte) 8));
                this.Y.setInterpolator(t43.h);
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

    public final void w0() {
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
        cfa cfaVar = this.I;
        float f3 = -pm.M(16.0f);
        gs7 gs7Var = cfaVar.n;
        if (gs7Var != null && gs7Var.c) {
            f3 = gs7Var.e.centerY();
        }
        float a = o3i.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.c0 = height;
        this.d0 = paddingTop;
        this.e0 = f3;
        float M = pm.M(90.0f);
        float scaleX = this.H.getScaleX() * (pm.V1(pm.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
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
        this.L.setAlpha(o3i.a(pm.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.L.setScaleX(scaleX);
        this.L.setScaleY(scaleX);
        this.L.setTranslationX((pm.M(60.0f) * scaleX) + width);
        this.L.setTranslationY((pm.M(60.0f) * scaleX) + f5);
        this.I.setHideProgress(1.0f - a);
    }

    public final void x0() {
        this.O.setTextColor(getThemedColor(ave.A6));
        this.P.setTextColor(getThemedColor(ave.s6));
        this.d.W();
        int themedColor = getThemedColor(ave.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // gn6
    public final void K() {
    }

    @Override // gr5
    public final void b0() {
    }

    public jfa() {
        this(null);
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
