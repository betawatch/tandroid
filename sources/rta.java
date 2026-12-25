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
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rta extends e implements r28, h06, ow6, fg4 {
    public ff6 H;
    public jta I;
    public le0 J;
    public yg0 K;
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
    public qqa V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final ep0 a;
    public float a0;
    public yb1 b;
    public float b0;
    public ptc c;
    public float c0;
    public c4b d;
    public float d0;
    public c4b e;
    public float e0;
    public ita f;
    public final ArrayList f0;
    public int g0;
    public i06 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public eo5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public rta(Bundle bundle) {
        super(bundle);
        this.a = new ep0(0, this, k93.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override // h06
    public final boolean C() {
        return false;
    }

    @Override // ow6
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // h06
    public final void M(float f) {
        eo5 eo5Var = this.r;
        if (eo5Var == null) {
            return;
        }
        eo5Var.setProgress(f);
    }

    @Override // h06
    public final void U(boolean z, boolean z2) {
        eo5 eo5Var = this.r;
        if (eo5Var == null) {
            return;
        }
        eo5Var.setProgress(0.0f);
    }

    @Override // h06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1((e) this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new yb1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.j0 = true;
        this.simpleActionBar.setTitle(uo6.M0(2131745051, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        b4b F = this.simpleActionBar.F();
        c4b a = F.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new j40(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        c4b a2 = F.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(uo6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, uo6.M0(2131748382, null));
        ita itaVar = new ita(this, this, context);
        this.f = itaVar;
        itaVar.H();
        byte b = 23;
        ptc ptcVar = new ptc(this, new my8(this, b), new hta(this), new hta(this));
        this.c = ptcVar;
        ptcVar.setCaptureSectionsDecoratorAllowed(true);
        ptc ptcVar2 = this.c;
        ptcVar2.j3.r = false;
        ptcVar2.z1();
        this.c.setSectionsDrawBackground(true);
        zi0.i(this.c, 0, 0, cn.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new wj7(this, (byte) 25));
        this.b.addView(this.c, eff.e(-1, -1, v28.D1));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, eff.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, eff.e(-1, -2, 55));
        i06 i06Var = new i06(0, true, true);
        this.h = i06Var;
        i06Var.L = true;
        i06Var.a = this;
        i06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        ff6 ff6Var = new ff6(b, context, this);
        this.H = ff6Var;
        this.x.addView(ff6Var, eff.d(v28.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new gta(this, (byte) 5));
        slf.a(this.H);
        this.x.addOnLayoutChangeListener(new tn1(this, (byte) 10));
        this.I = new jta(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, eff.e(90, 90, 51));
        yb1 yb1Var = this.b;
        yb1Var.addView(this.I, yb1Var.indexOfChild(this.c) + 1, eff.c(-1.0f, -1));
        this.J = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.K = yg0Var;
        yg0Var.setRoundRadius(cn.M(90.0f));
        this.y.addView(this.K, eff.c(-1.0f, -1));
        eo5 eo5Var = new eo5(this, context);
        this.r = eo5Var;
        eo5Var.setSize(cn.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, eff.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = cn.M(32.0f);
        int i = d7c.U6;
        ShapeDrawable I = d7c.I(M, getThemedColor(i));
        b8c M2 = f8c.M(i);
        z6c resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        f8c.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = cn.M(30.0f);
        int i2 = d7c.xi;
        ShapeDrawable I2 = d7c.I(M3, getThemedColor(i2));
        b8c M4 = f8c.M(i2);
        z6c resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        f8c.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(R.drawable.filled_premium_camera);
        this.M.addView(this.N, eff.e(22, 22, 17));
        this.L.addView(this.M, eff.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        yb1 yb1Var2 = this.b;
        yb1Var2.addView(this.L, yb1Var2.indexOfChild(this.I) + 1, eff.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(cn.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = k09.m(this.x, this.O, eff.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = k09.m(this.x, this.P, eff.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        f8c.X(this.Q, d7c.v6, getResourceProvider());
        this.Q.setPadding(cn.M(21.0f), cn.M(10.0f), cn.M(21.0f), cn.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = d7c.c6;
        f8c.R(textView3, d7c.d0(getThemedColor(i3), 2, -1), null, f8c.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new gta(this, (byte) 6));
        this.S = new View(context);
        w0(true, false);
        this.c.j3.O(false);
        t0(getUserConfig().f());
        y0();
        h0();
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
        yb1 yb1Var3 = this.b;
        hta htaVar = new hta(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(yb1Var3, htaVar);
        yb1 yb1Var4 = this.b;
        this.fragmentView = yb1Var4;
        return yb1Var4;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ptc ptcVar;
        if (i == v28.E3) {
            t0(getUserConfig().f());
            ptc ptcVar2 = this.c;
            if (ptcVar2 != null) {
                ptcVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            t0(getUserConfig().f());
            return;
        }
        if (i != v28.i4) {
            if (i != v28.k4) {
                if ((i == v28.u1 || i == v28.W3) && (ptcVar = this.c) != null) {
                    ptcVar.j3.O(true);
                    return;
                }
                return;
            }
        } else if (!this.isPaused) {
            hf5.e(this.currentAccount).j(false);
        }
        ptc ptcVar3 = this.c;
        if (ptcVar3 != null) {
            ptcVar3.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // h06
    public final boolean f() {
        return true;
    }

    @Override // h06
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override // h06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0() {
        v3b v3bVar;
        boolean z;
        if (!this.R || (z = (v3bVar = this.simpleActionBar).Q) == this.j0) {
            return;
        }
        this.j0 = z;
        v3bVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(uo6.M0(z ? 2131754874 : 2131746064, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(ArrayList arrayList) {
        byte b;
        int i;
        byte b2 = 0;
        int i2 = 0;
        if (this.d.x()) {
            arrayList.add(yrc.F(a.getCurrentActionBarHeight()));
            ita itaVar = this.f;
            ArrayList arrayList2 = itaVar.d;
            ArrayList arrayList3 = itaVar.w;
            if (itaVar.x) {
                ArrayList arrayList4 = itaVar.r;
                int size = arrayList4.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    CharSequence charSequence = (CharSequence) itaVar.n.get(i3);
                    int i6 = aua.b;
                    yrc M = yrc.M(aua.class);
                    M.m = charSequence;
                    M.H = (q89) obj;
                    arrayList.add(M);
                    i3 = i5;
                }
                if (itaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(yrc.s(uo6.M0(2131745038, null)));
                ArrayList arrayList5 = itaVar.s;
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    int i7 = i3 + 1;
                    CharSequence charSequence2 = (CharSequence) itaVar.n.get(i3);
                    int i8 = aua.b;
                    yrc M2 = yrc.M(aua.class);
                    M2.m = charSequence2;
                    M2.H = (pp7) obj2;
                    arrayList.add(M2);
                    i3 = i7;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(yrc.s(uo6.M0(2131745025, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof q89) {
                        q89 q89Var = (q89) obj3;
                        String str = q89Var.a;
                        int i10 = aua.b;
                        yrc M3 = yrc.M(aua.class);
                        M3.m = str;
                        M3.H = q89Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof pp7) {
                        pp7 pp7Var = (pp7) obj3;
                        String str2 = pp7Var.a;
                        int i11 = aua.b;
                        yrc M4 = yrc.M(aua.class);
                        M4.m = str2;
                        M4.H = pp7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(yrc.s(uo6.M0(2131745038, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                pp7 pp7Var2 = (pp7) arrayList2.get(b2);
                String str3 = pp7Var2.a;
                int i12 = aua.b;
                yrc M5 = yrc.M(aua.class);
                M5.m = str3;
                M5.H = pp7Var2;
                arrayList.add(M5);
                b2++;
            }
            return;
        }
        arrayList.add(yrc.n(this.x, v28.R2));
        this.f0.clear();
        int i13 = 0;
        while (true) {
            b = 4;
            if (i13 >= 4) {
                break;
            }
            if (yuc.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
            i13++;
        }
        Collections.sort(this.f0, new zea(b));
        Set set = getMessagesController().A3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(pta.i(uo6.M0(2131749185, null), uo6.M0(2131749186, null), null, null, uo6.M0(2131749187, null), new gta(this, b2)));
            arrayList.add(yrc.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(pta.i(uo6.a0(null, null, 2131752079, bxb.k(new StringBuilder("+"), getUserConfig().f().phone, an8.g())), cn.R2(uo6.M0(2131752078, null), -1, 0, new fta(this, b3), null), uo6.M0(2131752076, null), new gta(this, b3), ndb.k2(uo6.M0(2131752074, null)), new gta(this, (byte) 2)));
            arrayList.add(yrc.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(pta.i(uo6.M0(2131742149, null), uo6.M0(2131742148, null), uo6.M0(2131742147, null), new gta(this, (byte) 3), uo6.M0(2131742146, null), new gta(this, b)));
            arrayList.add(yrc.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(yrc.v(uo6.M0(2131745048, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = lta.b;
                yrc M6 = yrc.M(lta.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(yrc.E(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().r4.B0.f) {
            long f = hf5.e(this.currentAccount).f();
            int i16 = d7c.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = uo6.M0(2131742638, null);
            int i17 = w3c.d0;
            i = 1790679020;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(yuc.w0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = w3c.b(M0);
            }
            arrayList.add(nta.i(25, 0, 0, i16, charSequence3, null, f > 0 ? c.v(f, false) : null));
            arrayList.add(yrc.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(nta.i(1, -14899731, -15431455, R.drawable.settings_account, uo6.M0(2131745050, null), uo6.M0(2131745049, null), null));
        arrayList.add(nta.i(2, -1007845, -1996271, R.drawable.settings_chat, uo6.M0(2131745046, null), uo6.M0(2131745045, null), null));
        arrayList.add(nta.i(3, -11154873, -14175180, R.drawable.settings_privacy, uo6.M0(2131745027, null), uo6.M0(2131745026, null), null));
        arrayList.add(nta.i(5, -765355, -2148011, R.drawable.settings_sounds, uo6.M0(2131745031, null), uo6.M0(2131745030, null), null));
        arrayList.add(nta.i(6, -11565578, -13276952, R.drawable.settings_data, uo6.M0(2131745044, null), uo6.M0(2131745043, null), null));
        arrayList.add(nta.i(7, -14899731, -15497247, R.drawable.settings_folders, uo6.M0(2131745037, null), uo6.M0(2131745036, null), null));
        arrayList.add(nta.i(8, -13451058, -14836538, R.drawable.settings_devices, uo6.M0(2131745041, null), uo6.M0(2131745040, null), null));
        arrayList.add(nta.i(9, -881871, -1940716, R.drawable.settings_power, uo6.M0(2131745029, null), uo6.M0(2131745028, null), null));
        arrayList.add(nta.i(10, -3903756, -6335009, R.drawable.settings_language, uo6.M0(2131745034, null), uo6.j0(), null));
        arrayList.add(yrc.E(null));
        if (!z && getMessagesController().r4.B0.f) {
            long f2 = hf5.e(this.currentAccount).f();
            int i18 = d7c.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = uo6.M0(2131742638, null);
            int i19 = w3c.d0;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(yuc.w0).getCurrentTime() - i <= 2419200) {
                charSequence4 = w3c.b(M02);
            }
            arrayList.add(nta.i(25, 0, 0, i18, charSequence4, null, f2 > 0 ? c.v(f2, false) : null));
            arrayList.add(yrc.E(null));
        }
        if (!getMessagesController().S3()) {
            arrayList.add(nta.i(11, -4826625, -10388225, R.drawable.settings_premium, uo6.M0(2131743680, null), null, null));
        }
        if (getMessagesController().o5()) {
            zfb v = zfb.v(this.currentAccount, false);
            arrayList.add(nta.i(12, -1071598, -1608430, R.drawable.settings_stars, uo6.M0(2131743664, null), null, (!v.e || v.m().amount <= 0) ? "" : eib.P0(v.m(), 0.85f, ' ')));
        }
        zfb v2 = zfb.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(nta.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, uo6.M0(2131749174, null), null, eib.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().S3()) {
            arrayList.add(nta.i(15, -765355, -2148011, R.drawable.settings_dollar_circle, uo6.M0(2131743701, null), null, null));
        }
        if (!getMessagesController().T3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(nta.i(29, -14899731, -15431455, R.drawable.settings_business, w3c.b(uo6.M0(2131742485, null)), null, null));
            }
            arrayList.add(nta.i(16, -816335, -1940716, R.drawable.settings_gift, uo6.M0(2131745195, null), null, null));
        }
        if (((yrc) y50.g(1, arrayList)).a != 7) {
            arrayList.add(yrc.E(null));
        }
        arrayList.add(yrc.v(uo6.M0(2131745035, null)));
        arrayList.add(nta.i(17, -1007845, -1996271, R.drawable.settings_ask, uo6.M0(2131753939, null), null, null));
        arrayList.add(nta.i(18, -14965523, -15431455, R.drawable.settings_faq, uo6.M0(2131743691, null), null, null));
        arrayList.add(nta.i(23, -3903756, -6335009, R.drawable.settings_features, uo6.M0(2131743688, null), null, null));
        arrayList.add(nta.i(19, -11154873, -14175180, R.drawable.settings_policy, uo6.M0(2131746349, null), null, null));
        if (e41.a) {
            arrayList.add(yrc.E(null));
            arrayList.add(yrc.v(uo6.M0(2131745042, null)));
            arrayList.add(nta.i(20, -11154873, -14175180, 0, uo6.M0(2131751536, null), null, null));
            arrayList.add(nta.i(21, -11154873, -14175180, 0, uo6.M0(2131751537, null), null, null));
            arrayList.add(nta.i(22, -765355, -2148011, 0, uo6.M0(2131751573, null), null, null));
        }
        arrayList.add(yrc.m(this.Q));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    public final /* synthetic */ void j0() {
        cq7.w1(this.currentAccount).k0(null);
    }

    @Override // ow6
    public final jb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void k0() {
        TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(yuc.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yuc.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        i06 i06Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        i06Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new fta(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.i0 = -1;
        if (tL_error == null) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    getMessagesController().o4(b2, false, false);
                }
            } else {
                getUserConfig().v(b2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = mk4.y(arrayList, v28.f2, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = tL_photos_photo.photo.video_sizes.isEmpty() ? null : mk4.z(1000, tL_photos_photo.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                mk4.I(this.currentAccount);
                File M = mk4.M(y, null, true, true);
                mk4.I(this.currentAccount);
                mk4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String j = bxb.j(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sz5.z().P(j, bxb.j(sb2, y.location.local_id, "@90_90"), tz5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                mk4.I(this.currentAccount);
                new File(str).renameTo(mk4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                mk4.I(this.currentAccount);
                File M2 = mk4.M(y2, null, true, true);
                mk4.I(this.currentAccount);
                mk4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(c2, false);
            }
            t0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(cq7.A5));
        getNotificationCenter().k(v28.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final /* synthetic */ void m0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(tz5.e(fileLocation), "90_90", this.J, null);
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
            TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tLMethod_photos_uploadProfilePhoto.file = inputFile;
                tLMethod_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tLMethod_photos_uploadProfilePhoto.video = inputFile2;
                int i = tLMethod_photos_uploadProfilePhoto.flags;
                tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                tLMethod_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tLMethod_photos_uploadProfilePhoto.flags |= 16;
            }
            this.i0 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new ao7(this, str, (byte) 26));
        }
        this.simpleActionBar.F().requestLayout();
    }

    public final void n0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
        i57 e0 = i57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new vk7((Object) e0, (Object) tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final /* synthetic */ void o0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = cq7.w1(this.currentAccount).s1(tL_attachMenuBot.bot_id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ao7(this, tL_attachMenuBot, (byte) 27), 66);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        v3b v3bVar = this.simpleActionBar;
        if (!v3bVar.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        v3bVar.z(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qqa qqaVar = this.V;
        if (qqaVar != null) {
            qqaVar.a();
            this.V = null;
        }
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar2 = new qqa(notificationCenter, this);
        qqaVar2.b(2);
        qqaVar2.b(v28.E3);
        qqaVar2.b(v28.i4);
        qqaVar2.b(v28.k4);
        qqaVar2.b(v28.u1);
        qqaVar2.b(v28.W3);
        this.V = qqaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        this.h0 = this.R ? cn.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qqa qqaVar = this.V;
        if (qqaVar != null) {
            qqaVar.a();
            this.V = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hf5.e(this.currentAccount).j(false);
        jtc jtcVar = this.c.j3;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
    }

    public final void p0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
                vjd.a(getParentActivity(), new ut9(this, tL_attachMenuBot, (byte) 10), null);
                return;
            } else {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
            }
        }
        if (yrcVar.J(lta.class)) {
            int i = yrcVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
                return;
            }
            return;
        }
        if (yrcVar.J(aua.class)) {
            Object obj2 = yrcVar.H;
            if (obj2 instanceof q89) {
                q89 q89Var = (q89) obj2;
                dx5 parentLayout = getParentLayout();
                q89Var.b.run();
                cn.j3(parentLayout, q89Var.c);
            } else if (obj2 instanceof pp7) {
                v28.f(this.currentAccount).k(v28.e1, this.f.I, ((pp7) obj2).c);
            }
            Object obj3 = yrcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (yrcVar.d) {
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
                r0(new ul6());
                break;
            case 10:
                r0(new LanguageSelectActivity());
                break;
            case 11:
                r0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                r0(new eib());
                break;
            case 13:
                r0(new x0c());
                break;
            case 15:
                r0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                e85.c1(false, km0.a(yuc.w0).b());
                break;
            case 17:
                showDialog(el.R(this, this.resourceProvider));
                break;
            case 18:
                k31.u(getParentActivity(), uo6.M0(2131743689, null));
                break;
            case 19:
                k31.u(getParentActivity(), uo6.M0(2131746347, null));
                break;
            case 20:
                ProfileActivity.J3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.J3(getParentActivity(), true);
                break;
            case 22:
                rk4.a();
                break;
            case 23:
                if (!cq7.w1(this.currentAccount).B2()) {
                    k31.u(getParentActivity(), uo6.M0(2131743687, null));
                    break;
                } else {
                    i5.b(this.currentAccount);
                    break;
                }
            case 25:
                r0(new ycd());
                break;
            case 29:
                int i2 = this.currentAccount;
                ArrayList arrayList = zt9.V;
                zfb.v(i2, false).U();
                zt9 zt9Var = new zt9(i2, yuc.h(i2).e());
                zt9Var.e = true;
                r0(zt9Var);
                break;
        }
    }

    public final boolean q0(yrc yrcVar, View view) {
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            rz0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new fta(this, (byte) 2));
            return true;
        }
        if (yrcVar.J(aua.class)) {
            Object obj2 = yrcVar.H;
            String str = obj2 instanceof q89 ? ((q89) obj2).h : obj2 instanceof pp7 ? ((pp7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                d76 K = d76.K(this, view);
                K.b(R.drawable.msg_link2, uo6.M0(2131751685, null), new yka((Object) this, (Object) str, (byte) 8), false);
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
        if (!cn.S1() || (launchActivity = LaunchActivity.N1) == null || (actionBarLayout = launchActivity.u0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.k(false, false);
        }
        ax5 ax5Var = new ax5(eVar);
        ax5Var.c = true;
        ax5Var.g = true;
        actionBarLayout.R(ax5Var);
    }

    public final void s0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void t0(TLRPC.User user) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.q(user);
        this.K.g(user, this.J);
        this.O.setText(lvc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(an8.g().f("+" + user.phone));
        }
        String p = lvc.p(user);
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
            str2 = uo6.a0(null, null, 2131743659, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            rk4.g(e, true);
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
        byte b = 0;
        if (!z2) {
            eo5 eo5Var = this.r;
            if (z) {
                eo5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                eo5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        eo5 eo5Var2 = this.r;
        if (z) {
            eo5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<eo5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(eo5Var2, (Property<eo5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new kta(b, this, z));
        this.n.start();
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            h0();
        }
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
                    s0(z3 ? 1.0f : 0.0f);
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.simpleActionBar.getTitlesAlpha(), z3 ? 1.0f : 0.0f);
                this.Y = ofFloat;
                ofFloat.addUpdateListener(new nfa(this, (byte) 8));
                this.Y.setInterpolator(k93.h);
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
        jta jtaVar = this.I;
        float f3 = -cn.M(16.0f);
        f28 f28Var = jtaVar.n;
        if (f28Var != null && f28Var.c) {
            f3 = f28Var.e.centerY();
        }
        float a = igf.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.c0 = height;
        this.d0 = paddingTop;
        this.e0 = f3;
        float M = cn.M(90.0f);
        float scaleX = this.H.getScaleX() * (cn.V1(cn.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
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
        this.L.setAlpha(igf.a(cn.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.L.setScaleX(scaleX);
        this.L.setScaleY(scaleX);
        this.L.setTranslationX((cn.M(60.0f) * scaleX) + width);
        this.L.setTranslationY((cn.M(60.0f) * scaleX) + f5);
        this.I.setHideProgress(1.0f - a);
    }

    @Override // ow6
    public final void y() {
        this.c.E0(0);
    }

    public final void y0() {
        this.O.setTextColor(getThemedColor(d7c.A6));
        this.P.setTextColor(getThemedColor(d7c.s6));
        this.d.V();
        int themedColor = getThemedColor(d7c.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // ow6
    public final void K() {
    }

    @Override // h06
    public final void a0() {
    }

    public rta() {
        this(null);
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
