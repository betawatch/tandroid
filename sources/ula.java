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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ula extends e implements ax7, pu5, xq6, lc4 {
    public tx5 H;
    public nla I;
    public sd0 J;
    public cg0 K;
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
    public zia V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final fo0 a;
    public float a0;
    public qa1 b;
    public float b0;
    public l8f c;
    public float c0;
    public nva d;
    public float d0;
    public nva e;
    public float e0;
    public mla f;
    public final ArrayList f0;
    public int g0;
    public qu5 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public qi5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public ula(Bundle bundle) {
        super(bundle);
        this.a = new fo0(0, this, i63.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override // pu5
    public final boolean B() {
        return false;
    }

    @Override // xq6
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            i0();
        }
    }

    @Override // pu5
    public final void N(float f) {
        qi5 qi5Var = this.r;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(f);
    }

    @Override // pu5
    public final void W(boolean z, boolean z2) {
        qi5 qi5Var = this.r;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new qa1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.j0 = true;
        this.simpleActionBar.setTitle(fj6.M0(2131745018, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 18));
        this.simpleActionBar.setBackground(null);
        mva E = this.simpleActionBar.E();
        nva a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new s30(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        nva a2 = E.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(fj6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, fj6.M0(2131748349, null));
        mla mlaVar = new mla(this, this, context);
        this.f = mlaVar;
        mlaVar.H();
        l8f l8fVar = new l8f(this, new ps8(this, (byte) 23), new lla(this), new lla(this));
        this.c = l8fVar;
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        l8f l8fVar2 = this.c;
        l8fVar2.j3.r = false;
        l8fVar2.z1();
        this.c.setSectionsDrawBackground(true);
        di0.i(this.c, 0, 0, nm.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new xd7(this, (byte) 28));
        this.b.addView(this.c, euh.e(-1, -1, ex7.D1));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, euh.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, euh.e(-1, -2, 55));
        qu5 qu5Var = new qu5(0, true, true);
        this.h = qu5Var;
        qu5Var.L = true;
        qu5Var.a = this;
        qu5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        tx5 tx5Var = new tx5((byte) 27, context, this);
        this.H = tx5Var;
        this.x.addView(tx5Var, euh.d(ex7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new kla(this, (byte) 5));
        u0i.a(this.H);
        this.x.addOnLayoutChangeListener(new fm1(this, (byte) 10));
        this.I = new nla(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, euh.e(90, 90, 51));
        qa1 qa1Var = this.b;
        qa1Var.addView(this.I, qa1Var.indexOfChild(this.c) + 1, euh.c(-1.0f, -1));
        this.J = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.K = cg0Var;
        cg0Var.setRoundRadius(nm.M(90.0f));
        this.y.addView(this.K, euh.c(-1.0f, -1));
        qi5 qi5Var = new qi5(this, context);
        this.r = qi5Var;
        qi5Var.setSize(nm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, euh.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = nm.M(32.0f);
        int i = yle.U6;
        ShapeDrawable I = yle.I(M, getThemedColor(i));
        wme M2 = ane.M(i);
        ule resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        ane.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = nm.M(30.0f);
        int i2 = yle.xi;
        ShapeDrawable I2 = yle.I(M3, getThemedColor(i2));
        wme M4 = ane.M(i2);
        ule resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        ane.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(R.drawable.filled_premium_camera);
        this.M.addView(this.N, euh.e(22, 22, 17));
        this.L.addView(this.M, euh.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        qa1 qa1Var2 = this.b;
        qa1Var2.addView(this.L, qa1Var2.indexOfChild(this.I) + 1, euh.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(nm.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = nu8.m(this.x, this.O, euh.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = nu8.m(this.x, this.P, euh.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        ane.X(this.Q, yle.v6, getResourceProvider());
        this.Q.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), nm.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = yle.c6;
        ane.R(textView3, yle.d0(getThemedColor(i3), 2, -1), null, ane.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new kla(this, (byte) 6));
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
        qa1 qa1Var3 = this.b;
        lla llaVar = new lla(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(qa1Var3, llaVar);
        qa1 qa1Var4 = this.b;
        this.fragmentView = qa1Var4;
        return qa1Var4;
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l8f l8fVar;
        if (i == ex7.E3) {
            u0(getUserConfig().f());
            l8f l8fVar2 = this.c;
            if (l8fVar2 != null) {
                l8fVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            u0(getUserConfig().f());
            return;
        }
        if (i != ex7.i4) {
            if (i != ex7.k4) {
                if ((i == ex7.u1 || i == ex7.W3) && (l8fVar = this.c) != null) {
                    l8fVar.j3.O(true);
                    return;
                }
                return;
            }
        } else if (!this.isPaused) {
            bb5.e(this.currentAccount).k(false);
        }
        l8f l8fVar3 = this.c;
        if (l8fVar3 != null) {
            l8fVar3.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void i0() {
        gva gvaVar;
        boolean z;
        if (!this.R || (z = (gvaVar = this.simpleActionBar).Q) == this.j0) {
            return;
        }
        this.j0 = z;
        gvaVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(fj6.M0(z ? 2131754874 : 2131746031, null));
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
            arrayList.add(v6f.F(a.getCurrentActionBarHeight()));
            mla mlaVar = this.f;
            ArrayList arrayList2 = mlaVar.d;
            ArrayList arrayList3 = mlaVar.w;
            if (mlaVar.x) {
                ArrayList arrayList4 = mlaVar.r;
                int size = arrayList4.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    CharSequence charSequence = (CharSequence) mlaVar.n.get(i3);
                    int i6 = dma.b;
                    v6f M = v6f.M(dma.class);
                    M.m = charSequence;
                    M.H = (i29) obj;
                    arrayList.add(M);
                    i3 = i5;
                }
                if (mlaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(v6f.s(fj6.M0(2131745005, null)));
                ArrayList arrayList5 = mlaVar.s;
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    int i7 = i3 + 1;
                    CharSequence charSequence2 = (CharSequence) mlaVar.n.get(i3);
                    int i8 = dma.b;
                    v6f M2 = v6f.M(dma.class);
                    M2.m = charSequence2;
                    M2.H = (zj7) obj2;
                    arrayList.add(M2);
                    i3 = i7;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(v6f.s(fj6.M0(2131744992, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof i29) {
                        i29 i29Var = (i29) obj3;
                        String str = i29Var.a;
                        int i10 = dma.b;
                        v6f M3 = v6f.M(dma.class);
                        M3.m = str;
                        M3.H = i29Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof zj7) {
                        zj7 zj7Var = (zj7) obj3;
                        String str2 = zj7Var.a;
                        int i11 = dma.b;
                        v6f M4 = v6f.M(dma.class);
                        M4.m = str2;
                        M4.H = zj7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(v6f.s(fj6.M0(2131745005, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                zj7 zj7Var2 = (zj7) arrayList2.get(b2);
                String str3 = zj7Var2.a;
                int i12 = dma.b;
                v6f M5 = v6f.M(dma.class);
                M5.m = str3;
                M5.H = zj7Var2;
                arrayList.add(M5);
                b2++;
            }
            return;
        }
        arrayList.add(v6f.n(this.x, ex7.R2));
        this.f0.clear();
        int i13 = 0;
        while (true) {
            b = 4;
            if (i13 >= 4) {
                break;
            }
            if (t9f.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
            i13++;
        }
        Collections.sort(this.f0, new k3a((byte) 8));
        Set set = getMessagesController().A3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(sla.i(fj6.M0(2131749185, null), fj6.M0(2131749186, null), null, null, fj6.M0(2131749187, null), new kla(this, b2)));
            arrayList.add(v6f.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(sla.i(fj6.a0(null, null, 2131752079, mob.l(new StringBuilder("+"), getUserConfig().f().phone, kh8.g())), nm.S2(fj6.M0(2131752078, null), -1, 0, new jla(this, b3), null), fj6.M0(2131752076, null), new kla(this, b3), v4b.k2(fj6.M0(2131752074, null)), new kla(this, (byte) 2)));
            arrayList.add(v6f.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(sla.i(fj6.M0(2131742114, null), fj6.M0(2131742113, null), fj6.M0(2131742112, null), new kla(this, (byte) 3), fj6.M0(2131742111, null), new kla(this, b)));
            arrayList.add(v6f.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(v6f.v(fj6.M0(2131745015, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = ola.b;
                v6f M6 = v6f.M(ola.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(v6f.E(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().r4.D0.f) {
            long f = bb5.e(this.currentAccount).f();
            int i16 = yle.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = fj6.M0(2131742603, null);
            int i17 = pie.d0;
            i = 1790679020;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(t9f.w0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = pie.b(M0);
            }
            arrayList.add(qla.i(25, 0, 0, i16, charSequence3, null, f > 0 ? c.v(f, false) : null));
            arrayList.add(v6f.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(qla.i(1, -14899731, -15431455, R.drawable.settings_account, fj6.M0(2131745017, null), fj6.M0(2131745016, null), null));
        arrayList.add(qla.i(2, -1007845, -1996271, R.drawable.settings_chat, fj6.M0(2131745013, null), fj6.M0(2131745012, null), null));
        arrayList.add(qla.i(3, -11154873, -14175180, R.drawable.settings_privacy, fj6.M0(2131744994, null), fj6.M0(2131744993, null), null));
        arrayList.add(qla.i(5, -765355, -2148011, R.drawable.settings_sounds, fj6.M0(2131744998, null), fj6.M0(2131744997, null), null));
        arrayList.add(qla.i(6, -11565578, -13276952, R.drawable.settings_data, fj6.M0(2131745011, null), fj6.M0(2131745010, null), null));
        arrayList.add(qla.i(7, -14899731, -15497247, R.drawable.settings_folders, fj6.M0(2131745004, null), fj6.M0(2131745003, null), null));
        arrayList.add(qla.i(8, -13451058, -14836538, R.drawable.settings_devices, fj6.M0(2131745008, null), fj6.M0(2131745007, null), null));
        arrayList.add(qla.i(9, -881871, -1940716, R.drawable.settings_power, fj6.M0(2131744996, null), fj6.M0(2131744995, null), null));
        arrayList.add(qla.i(10, -3903756, -6335009, R.drawable.settings_language, fj6.M0(2131745001, null), fj6.j0(), null));
        arrayList.add(v6f.E(null));
        if (!z && getMessagesController().r4.D0.f) {
            long f2 = bb5.e(this.currentAccount).f();
            int i18 = yle.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = fj6.M0(2131742603, null);
            int i19 = pie.d0;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(t9f.w0).getCurrentTime() - i <= 2419200) {
                charSequence4 = pie.b(M02);
            }
            arrayList.add(qla.i(25, 0, 0, i18, charSequence4, null, f2 > 0 ? c.v(f2, false) : null));
            arrayList.add(v6f.E(null));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(qla.i(11, -4826625, -10388225, R.drawable.settings_premium, fj6.M0(2131743646, null), null, null));
        }
        if (getMessagesController().n5()) {
            h7b v = h7b.v(this.currentAccount, false);
            arrayList.add(qla.i(12, -1071598, -1608430, R.drawable.settings_stars, fj6.M0(2131743630, null), null, (!v.e || v.m().amount <= 0) ? "" : l9b.P0(v.m(), 0.85f, ' ')));
        }
        h7b v2 = h7b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(qla.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, fj6.M0(2131749174, null), null, l9b.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(qla.i(15, -765355, -2148011, R.drawable.settings_dollar_circle, fj6.M0(2131743667, null), null, null));
        }
        if (!getMessagesController().S3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(qla.i(29, -14899731, -15431455, R.drawable.settings_business, pie.b(fj6.M0(2131742450, null)), null, null));
            }
            arrayList.add(qla.i(16, -816335, -1940716, R.drawable.settings_gift, fj6.M0(2131745162, null), null, null));
        }
        if (((v6f) h50.g(1, arrayList)).a != 7) {
            arrayList.add(v6f.E(null));
        }
        arrayList.add(v6f.v(fj6.M0(2131745002, null)));
        arrayList.add(qla.i(17, -1007845, -1996271, R.drawable.settings_ask, fj6.M0(2131753939, null), null, null));
        arrayList.add(qla.i(18, -14965523, -15431455, R.drawable.settings_faq, fj6.M0(2131743657, null), null, null));
        arrayList.add(qla.i(23, -3903756, -6335009, R.drawable.settings_features, fj6.M0(2131743654, null), null, null));
        arrayList.add(qla.i(19, -11154873, -14175180, R.drawable.settings_policy, fj6.M0(2131746316, null), null, null));
        if (z21.a) {
            arrayList.add(v6f.E(null));
            arrayList.add(v6f.v(fj6.M0(2131745009, null)));
            arrayList.add(qla.i(20, -11154873, -14175180, 0, fj6.M0(2131751536, null), null, null));
            arrayList.add(qla.i(21, -11154873, -14175180, 0, fj6.M0(2131751537, null), null, null));
            arrayList.add(qla.i(22, -765355, -2148011, 0, fj6.M0(2131751573, null), null, null));
        }
        arrayList.add(v6f.m(this.Q));
    }

    @Override // xq6
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void k0() {
        mk7.w1(this.currentAccount).k0(null);
    }

    public final /* synthetic */ void l0() {
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = t9f.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        qu5 qu5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        qu5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new jla(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.i0 = -1;
        if (tL_error == null) {
            k2d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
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
            pjd pjdVar = (pjd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = pjdVar.photo.sizes;
            TLRPC.PhotoSize y = pg4.y(arrayList, ex7.f2, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = pjdVar.photo.video_sizes.isEmpty() ? null : pg4.z(1000, pjdVar.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = pjdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                pg4.I(this.currentAccount);
                File M = pg4.M(y, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = mob.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                zt5.z().P(k, mob.k(sb2, y.location.local_id, "@90_90"), au5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                pg4.I(this.currentAccount);
                new File(str).renameTo(pg4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                pg4.I(this.currentAccount);
                File M2 = pg4.M(y2, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            l2d c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = pjdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
            u0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(mk7.A5));
        getNotificationCenter().k(ex7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void n0(g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (g6cVar == null && g6cVar2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(au5.e(fileLocation), "90_90", this.J, null);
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
            bce bceVar = new bce();
            if (g6cVar != null) {
                bceVar.file = g6cVar;
                bceVar.flags |= 1;
            }
            if (g6cVar2 != null) {
                bceVar.video = g6cVar2;
                int i = bceVar.flags;
                bceVar.video_start_ts = d;
                bceVar.flags = i | 6;
            }
            if (videoSize != null) {
                bceVar.video_emoji_markup = videoSize;
                bceVar.flags |= 16;
            }
            this.i0 = getConnectionsManager().sendRequest(bceVar, new se7(this, str, (byte) 27));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void o0(wrb wrbVar) {
        wrbVar.side_menu_disclaimer_needed = false;
        wrbVar.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, wrbVar, null, true);
        zz6 e0 = zz6.e0(this.currentAccount);
        esb esbVar = e0.b;
        if (esbVar != null) {
            e0.getMessagesStorage().a.b(new ef7((Object) e0, (Object) esbVar, e0.a, e0.e, (byte) 8));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        gva gvaVar = this.simpleActionBar;
        if (!gvaVar.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        gvaVar.y(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        zia ziaVar = this.V;
        if (ziaVar != null) {
            ziaVar.a();
            this.V = null;
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar2 = new zia(notificationCenter, this);
        ziaVar2.b(2);
        ziaVar2.b(ex7.E3);
        ziaVar2.b(ex7.i4);
        ziaVar2.b(ex7.k4);
        ziaVar2.b(ex7.u1);
        ziaVar2.b(ex7.W3);
        this.V = ziaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        this.h0 = this.R ? nm.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zia ziaVar = this.V;
        if (ziaVar != null) {
            ziaVar.a();
            this.V = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bb5.e(this.currentAccount).k(false);
        f8f f8fVar = this.c.j3;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override // pu5
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1((e) this, g6cVar, g6cVar2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    public final void p0(wrb wrbVar) {
        o6e o6eVar = new o6e();
        o6eVar.bot = mk7.w1(this.currentAccount).s1(wrbVar.bot_id);
        o6eVar.enabled = true;
        o6eVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(o6eVar, new se7(this, wrbVar, (byte) 28), 66);
    }

    public final void q0(v6f v6fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof asb) {
            wrb wrbVar = (wrb) obj;
            if (wrbVar.inactive || wrbVar.side_menu_disclaimer_needed) {
                cc7.S(getParentActivity(), new yn9(this, wrbVar, (byte) 9), null);
                return;
            } else {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, wrbVar, null, true);
            }
        }
        if (v6fVar.J(ola.class)) {
            int i = v6fVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
                return;
            }
            return;
        }
        if (v6fVar.J(dma.class)) {
            Object obj2 = v6fVar.H;
            if (obj2 instanceof i29) {
                i29 i29Var = (i29) obj2;
                lr5 parentLayout = getParentLayout();
                i29Var.b.run();
                nm.k3(parentLayout, i29Var.c);
            } else if (obj2 instanceof zj7) {
                ex7.f(this.currentAccount).k(ex7.e1, this.f.I, ((zj7) obj2).c);
            }
            Object obj3 = v6fVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (v6fVar.d) {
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
                s0(new of6());
                break;
            case 10:
                s0(new LanguageSelectActivity());
                break;
            case 11:
                s0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                s0(new l9b());
                break;
            case 13:
                s0(new wfe());
                break;
            case 15:
                s0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                a45.c1(false, ml0.a(t9f.w0).b());
                break;
            case 17:
                showDialog(qk.R(this, this.resourceProvider));
                break;
            case 18:
                f21.u(getParentActivity(), fj6.M0(2131743655, null));
                break;
            case 19:
                f21.u(getParentActivity(), fj6.M0(2131746314, null));
                break;
            case 20:
                ProfileActivity.J3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.J3(getParentActivity(), true);
                break;
            case 22:
                ug4.a();
                break;
            case 23:
                if (!mk7.w1(this.currentAccount).B2()) {
                    f21.u(getParentActivity(), fj6.M0(2131743653, null));
                    break;
                } else {
                    csg.b(this.currentAccount);
                    break;
                }
            case 25:
                s0(new wrf());
                break;
            case 29:
                int i2 = this.currentAccount;
                ArrayList arrayList = hn9.T;
                h7b.v(i2, false).U();
                hn9 hn9Var = new hn9(i2, t9f.h(i2).e());
                hn9Var.e = true;
                s0(hn9Var);
                break;
        }
    }

    public final boolean r0(v6f v6fVar, View view) {
        Object obj = v6fVar.H;
        if (obj instanceof asb) {
            ny0.l(this.currentAccount, ((wrb) obj).bot_id, new jla(this, (byte) 2));
            return true;
        }
        if (v6fVar.J(dma.class)) {
            Object obj2 = v6fVar.H;
            String str = obj2 instanceof i29 ? ((i29) obj2).h : obj2 instanceof zj7 ? ((zj7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                h16 K = h16.K(this, view);
                K.b(R.drawable.msg_link2, fj6.M0(2131751685, null), new t8a((Object) this, (Object) str, (byte) 12), false);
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
        if (!nm.S1() || (launchActivity = LaunchActivity.N1) == null || (actionBarLayout = launchActivity.u0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.k(false, false);
        }
        ir5 ir5Var = new ir5(eVar);
        ir5Var.c = true;
        ir5Var.g = true;
        actionBarLayout.R(ir5Var);
    }

    public final void t0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void u0(k2d k2dVar) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.p(k2dVar);
        this.K.g(k2dVar, this.J);
        this.O.setText(faf.r(k2dVar));
        StringBuilder sb = new StringBuilder();
        if (k2dVar != null) {
            sb.append(kh8.g().f("+" + k2dVar.phone));
        }
        String p = faf.p(k2dVar);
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
            str2 = fj6.a0(null, null, 2131743625, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            ug4.g(e, true);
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
            qi5 qi5Var = this.r;
            if (z) {
                qi5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                qi5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        qi5 qi5Var2 = this.r;
        if (z) {
            qi5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<qi5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(qi5Var2, (Property<qi5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new wl4(this, z, (byte) 29));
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
                ofFloat.addUpdateListener(new f8a(this, (byte) 8));
                this.Y.setInterpolator(i63.h);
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
        nla nlaVar = this.I;
        float f3 = -nm.M(16.0f);
        ow7 ow7Var = nlaVar.n;
        if (ow7Var != null && ow7Var.c) {
            f3 = ow7Var.e.centerY();
        }
        float a = mvh.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.c0 = height;
        this.d0 = paddingTop;
        this.e0 = f3;
        float M = nm.M(90.0f);
        float scaleX = this.H.getScaleX() * (nm.V1(nm.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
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
        this.L.setAlpha(mvh.a(nm.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.L.setScaleX(scaleX);
        this.L.setScaleY(scaleX);
        this.L.setTranslationX((nm.M(60.0f) * scaleX) + width);
        this.L.setTranslationY((nm.M(60.0f) * scaleX) + f5);
        this.I.setHideProgress(1.0f - a);
    }

    @Override // xq6
    public final void y() {
        this.c.E0(0);
    }

    public final void y0() {
        this.O.setTextColor(getThemedColor(yle.A6));
        this.P.setTextColor(getThemedColor(yle.s6));
        this.d.W();
        int themedColor = getThemedColor(yle.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // xq6
    public final void L() {
    }

    @Override // pu5
    public final void c0() {
    }

    public ula() {
        this(null);
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
