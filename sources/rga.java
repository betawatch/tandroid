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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rga extends e implements kr7, xq5, km6, y94 {
    public f56 E;
    public kga F;
    public bc0 G;
    public ne0 H;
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
    public sda S;
    public int T;
    public boolean U;
    public ValueAnimator V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final qm0 a;
    public float a0;
    public k91 b;
    public float b0;
    public vec c;
    public final ArrayList c0;
    public sqa d;
    public int d0;
    public sqa e;
    public int e0;
    public jga f;
    public int f0;
    public boolean g0;
    public yq5 h;
    public AnimatorSet n;
    public ve5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public rga(Bundle bundle) {
        super(bundle);
        this.a = new qm0(0, this, q53.h, 350L, false);
        this.R = 0;
        this.Y = -1.0f;
        this.c0 = new ArrayList();
        this.f0 = -1;
        this.g0 = true;
    }

    @Override // km6
    public final g25 A() {
        return getBaseSimpleGlass().f();
    }

    @Override // xq5
    public final void I(float f) {
        ve5 ve5Var = this.r;
        if (ve5Var == null) {
            return;
        }
        ve5Var.setProgress(f);
    }

    @Override // xq5
    public final void P(boolean z, boolean z2) {
        ve5 ve5Var = this.r;
        if (ve5Var == null) {
            return;
        }
        ve5Var.setProgress(0.0f);
    }

    @Override // xq5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1((xq5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void a0() {
        lqa lqaVar;
        boolean z;
        if (!this.O || (z = (lqaVar = this.simpleActionBar).N) == this.g0) {
            return;
        }
        this.g0 = z;
        lqaVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(ue6.M0(z ? 2131754874 : 2131746214, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(ArrayList arrayList) {
        byte b;
        byte b2 = 0;
        int i = 0;
        if (this.d.x()) {
            arrayList.add(hdc.E(a.getCurrentActionBarHeight()));
            jga jgaVar = this.f;
            ArrayList arrayList2 = jgaVar.d;
            ArrayList arrayList3 = jgaVar.w;
            if (jgaVar.x) {
                ArrayList arrayList4 = jgaVar.r;
                int size = arrayList4.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    CharSequence charSequence = (CharSequence) jgaVar.n.get(i2);
                    int i5 = aha.b;
                    hdc L = hdc.L(aha.class);
                    L.m = charSequence;
                    L.H = (xw8) obj;
                    arrayList.add(L);
                    i2 = i4;
                }
                if (jgaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(hdc.s(ue6.M0(2131745197, null)));
                ArrayList arrayList5 = jgaVar.s;
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    int i6 = i2 + 1;
                    CharSequence charSequence2 = (CharSequence) jgaVar.n.get(i2);
                    int i7 = aha.b;
                    hdc L2 = hdc.L(aha.class);
                    L2.m = charSequence2;
                    L2.H = (sf7) obj2;
                    arrayList.add(L2);
                    i2 = i6;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(hdc.s(ue6.M0(2131745184, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof xw8) {
                        xw8 xw8Var = (xw8) obj3;
                        String str = xw8Var.a;
                        int i9 = aha.b;
                        hdc L3 = hdc.L(aha.class);
                        L3.m = str;
                        L3.H = xw8Var;
                        arrayList.add(L3);
                    } else if (obj3 instanceof sf7) {
                        sf7 sf7Var = (sf7) obj3;
                        String str2 = sf7Var.a;
                        int i10 = aha.b;
                        hdc L4 = hdc.L(aha.class);
                        L4.m = str2;
                        L4.H = sf7Var;
                        arrayList.add(L4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(hdc.s(ue6.M0(2131745197, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                sf7 sf7Var2 = (sf7) arrayList2.get(b2);
                String str3 = sf7Var2.a;
                int i11 = aha.b;
                hdc L5 = hdc.L(aha.class);
                L5.m = str3;
                L5.H = sf7Var2;
                arrayList.add(L5);
                b2++;
            }
            return;
        }
        arrayList.add(hdc.n(this.x, or7.R2));
        this.c0.clear();
        int i12 = 0;
        while (true) {
            b = 4;
            if (i12 >= 4) {
                break;
            }
            if (dgc.h(i12).o() && this.currentAccount != i12) {
                this.c0.add(Integer.valueOf(i12));
            }
            i12++;
        }
        Collections.sort(this.c0, new zp7((byte) 26));
        Set set = getMessagesController().v3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(pga.i(ue6.M0(2131749289, null), ue6.M0(2131749290, null), null, null, ue6.M0(2131749291, null), new hga(this, b2)));
            arrayList.add(hdc.D(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(pga.i(ue6.a0(null, null, 2131752113, psb.l(new StringBuilder("+"), getUserConfig().f().phone, pb8.f())), gl.O2(ue6.M0(2131752112, null), -1, 0, new gga(this, b3), null), ue6.M0(2131752110, null), new hga(this, b3), xza.f2(ue6.M0(2131752108, null)), new hga(this, (byte) 2)));
            arrayList.add(hdc.D(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(pga.i(ue6.M0(2131742348, null), ue6.M0(2131742347, null), ue6.M0(2131742346, null), new hga(this, (byte) 3), ue6.M0(2131742345, null), new hga(this, b)));
            arrayList.add(hdc.D(null));
        }
        if (this.c0.size() > 0) {
            pp1.o(2131745207, null, arrayList);
            for (int i13 = 0; i13 < this.c0.size(); i13++) {
                int intValue = ((Integer) this.c0.get(i13)).intValue();
                int i14 = lga.b;
                hdc L6 = hdc.L(lga.class);
                L6.d = i13;
                L6.A = intValue;
                arrayList.add(L6);
            }
            arrayList.add(hdc.D(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().l4.v0.f) {
            c D = c.D(this.currentAccount);
            int i15 = etb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = ue6.M0(2131742832, null);
            int i16 = xpb.W;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(dgc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = xpb.b(M0);
            }
            arrayList.add(nga.i(25, 0, 0, i15, charSequence3, null, D.A() > 0 ? c.s(D.A(), false) : null));
            arrayList.add(hdc.D(null));
        }
        arrayList.add(nga.i(1, -14899731, -15431455, R.drawable.settings_account, ue6.M0(2131745209, null), ue6.M0(2131745208, null), null));
        arrayList.add(nga.i(2, -1007845, -1996271, R.drawable.settings_chat, ue6.M0(2131745205, null), ue6.M0(2131745204, null), null));
        arrayList.add(nga.i(3, -11154873, -14175180, R.drawable.settings_privacy, ue6.M0(2131745186, null), ue6.M0(2131745185, null), null));
        arrayList.add(nga.i(5, -765355, -2148011, R.drawable.settings_sounds, ue6.M0(2131745190, null), ue6.M0(2131745189, null), null));
        arrayList.add(nga.i(6, -11565578, -13276952, R.drawable.settings_data, ue6.M0(2131745203, null), ue6.M0(2131745202, null), null));
        arrayList.add(nga.i(7, -14899731, -15497247, R.drawable.settings_folders, ue6.M0(2131745196, null), ue6.M0(2131745195, null), null));
        arrayList.add(nga.i(8, -13451058, -14836538, R.drawable.settings_devices, ue6.M0(2131745200, null), ue6.M0(2131745199, null), null));
        arrayList.add(nga.i(9, -881871, -1940716, R.drawable.settings_power, ue6.M0(2131745188, null), ue6.M0(2131745187, null), null));
        arrayList.add(nga.i(10, -3903756, -6335009, R.drawable.settings_language, ue6.M0(2131745193, null), ue6.j0(), null));
        arrayList.add(hdc.D(null));
        if (!z && getMessagesController().l4.v0.f) {
            c D2 = c.D(this.currentAccount);
            int i17 = etb.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = ue6.M0(2131742832, null);
            int i18 = xpb.W;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(dgc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence4 = xpb.b(M02);
            }
            arrayList.add(nga.i(25, 0, 0, i17, charSequence4, null, D2.A() > 0 ? c.s(D2.A(), false) : null));
            arrayList.add(hdc.D(null));
        }
        if (!getMessagesController().M3()) {
            arrayList.add(nga.i(11, -4826625, -10388225, R.drawable.settings_premium, ue6.M0(2131743871, null), null, null));
        }
        if (getMessagesController().i5()) {
            j2b v = j2b.v(this.currentAccount, false);
            arrayList.add(nga.i(12, -1071598, -1608430, R.drawable.settings_stars, ue6.M0(2131743855, null), null, (!v.e || v.m().amount <= 0) ? "" : m4b.H0(v.m(), 0.85f, ' ')));
        }
        j2b v2 = j2b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(nga.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, ue6.M0(2131749278, null), null, m4b.H0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().M3()) {
            arrayList.add(nga.i(15, -765355, -2148011, R.drawable.settings_business, ue6.M0(2131743892, null), null, null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(nga.i(16, -816335, -1940716, R.drawable.settings_gift, ue6.M0(2131745354, null), null, null));
        }
        if (((hdc) m00.g(1, arrayList)).a != 7) {
            arrayList.add(hdc.D(null));
        }
        arrayList.add(hdc.v(ue6.M0(2131745194, null)));
        arrayList.add(nga.i(17, -1007845, -1996271, R.drawable.settings_ask, ue6.M0(2131753971, null), null, null));
        arrayList.add(nga.i(18, -14965523, -15431455, R.drawable.settings_faq, ue6.M0(2131743882, null), null, null));
        arrayList.add(nga.i(23, -3903756, -6335009, R.drawable.settings_features, ue6.M0(2131743879, null), null, null));
        arrayList.add(nga.i(19, -11154873, -14175180, R.drawable.settings_policy, ue6.M0(2131746499, null), null, null));
        tm0 tm0Var = lnd.a;
        tm0Var.a();
        if (tm0Var.e) {
            arrayList.add(hdc.D(null));
            arrayList.add(hdc.v(ue6.M0(2131745198, null)));
            arrayList.add(nga.i(24, -765355, -2148011, 0, ue6.M0(2131745699, null), null, null));
            arrayList.add(nga.i(26, -11154873, -14175180, 0, ue6.M0(2131753904, null), null, null));
            arrayList.add(nga.i(27, -12743701, -13996071, 0, ue6.M0(2131749076, null), null, null));
        }
        if (r11.a) {
            arrayList.add(hdc.D(null));
            arrayList.add(hdc.v(ue6.M0(2131745201, null)));
            arrayList.add(nga.i(20, -11154873, -14175180, 0, ue6.M0(2131751570, null), null, null));
            arrayList.add(nga.i(21, -11154873, -14175180, 0, ue6.M0(2131751571, null), null, null));
            arrayList.add(nga.i(22, -765355, -2148011, 0, ue6.M0(2131751607, null), null, null));
        }
        arrayList.add(hdc.m(this.N));
    }

    public final /* synthetic */ void c0() {
        fg7.s1(this.currentAccount).j0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        byte b = 8;
        this.b = new k91(b, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.g0 = true;
        this.simpleActionBar.setTitle(ue6.M0(2131745210, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        rqa F = this.simpleActionBar.F();
        sqa a = F.a(0, R.drawable.outline_header_search);
        a.N();
        byte b2 = 22;
        a.E0 = new b20(this, b2);
        this.d = a;
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        sqa a2 = F.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(ue6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, ue6.M0(2131748486, null));
        jga jgaVar = new jga(this, this, context);
        this.f = jgaVar;
        jgaVar.G();
        vec vecVar = new vec(this, new cn8(this, b2), new iga(this), new iga(this));
        this.c = vecVar;
        vecVar.setCaptureSectionsDecoratorAllowed(true);
        vec vecVar2 = this.c;
        vecVar2.g3.r = false;
        vecVar2.x1();
        this.c.setSectionsDrawBackground(true);
        pg0.i(this.c, 0, 0, gl.M(12.0f), this.e0);
        this.c.setClipToPadding(false);
        this.c.j(new wt7(this, b2));
        this.b.addView(this.c, vxe.e(-1, -1, or7.D1));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, vxe.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, vxe.e(-1, -2, 55));
        yq5 yq5Var = new yq5(0, true, true);
        this.h = yq5Var;
        yq5Var.I = true;
        yq5Var.a = this;
        yq5Var.b = this;
        this.x = new FrameLayout(context);
        f56 f56Var = new f56((byte) 23, context, this);
        this.E = f56Var;
        this.x.addView(f56Var, vxe.d(or7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new hga(this, (byte) 5));
        g4f.a(this.E);
        this.x.addOnLayoutChangeListener(new dl1(this, b));
        this.F = new kga(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, vxe.e(90, 90, 51));
        k91 k91Var = this.b;
        k91Var.addView(this.F, k91Var.indexOfChild(this.c) + 1, vxe.c(-1.0f, -1));
        this.G = new bc0((atb) null);
        ne0 ne0Var = new ne0(context);
        this.H = ne0Var;
        ne0Var.setRoundRadius(gl.M(90.0f));
        this.y.addView(this.H, vxe.c(-1.0f, -1));
        ve5 ve5Var = new ve5(this, context);
        this.r = ve5Var;
        ve5Var.setSize(gl.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, vxe.c(-1.0f, -1));
        n0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int M = gl.M(32.0f);
        int i = etb.a7;
        ShapeDrawable K = etb.K(M, getThemedColor(i));
        ytb M2 = cub.M(i);
        atb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        cub.j(frameLayout2, K, M2, null, resourceProvider);
        this.I.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int M3 = gl.M(30.0f);
        int i2 = etb.Fi;
        ShapeDrawable K2 = etb.K(M3, getThemedColor(i2));
        ytb M4 = cub.M(i2);
        atb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        cub.j(frameLayout3, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(R.drawable.filled_premium_camera);
        this.J.addView(this.K, vxe.e(22, 22, 17));
        this.I.addView(this.J, vxe.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        k91 k91Var2 = this.b;
        k91Var2.addView(this.I, k91Var2.indexOfChild(this.F) + 1, vxe.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(gl.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = zo8.l(this.x, this.L, vxe.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = zo8.l(this.x, this.M, vxe.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        cub.X(this.N, etb.B6, getResourceProvider());
        this.N.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), gl.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = etb.i6;
        cub.R(textView3, etb.f0(getThemedColor(i3), 2, -1), null, cub.M(i3), getResourceProvider());
        this.N.setOnClickListener(new hga(this, (byte) 6));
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
        k91 k91Var3 = this.b;
        iga igaVar = new iga(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(k91Var3, igaVar);
        k91 k91Var4 = this.b;
        this.fragmentView = k91Var4;
        return k91Var4;
    }

    @Override // xq5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0() {
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(dgc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = dgc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        yq5 yq5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        yq5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new gga(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vec vecVar;
        if (i == or7.z3) {
            m0(getUserConfig().f());
            vec vecVar2 = this.c;
            if (vecVar2 != null) {
                vecVar2.g3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            m0(getUserConfig().f());
        } else {
            if (i != or7.s1 || (vecVar = this.c) == null) {
                return;
            }
            vecVar.g3.O(true);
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
                    getMessagesController().i4(X1, false, false);
                }
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = ud4.x(arrayList, or7.f2, false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(arrayList, 800, false, null, false);
            TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : ud4.y(1000, tL_photos_photo.photo.video_sizes);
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
                ud4.H(this.currentAccount);
                File L = ud4.L(x, null, true, true);
                ud4.H(this.currentAccount);
                ud4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = nm9.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                hq5.z().O(k, nm9.k(sb2, x.location.local_id, "@90_90"), iq5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                ud4.H(this.currentAccount);
                new File(str).renameTo(ud4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                ud4.H(this.currentAccount);
                File L2 = ud4.L(x2, null, true, true);
                ud4.H(this.currentAccount);
                ud4.L(this.w, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().l2(Y1, false);
            }
            m0(X1);
        }
        this.s = null;
        this.w = null;
        n0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(fg7.s5));
        getNotificationCenter().k(or7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    public final /* synthetic */ void f0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(iq5.e(fileLocation), "90_90", this.G, null);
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
            this.f0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new bp7(this, str, (byte) 26));
        }
        this.simpleActionBar.F().requestLayout();
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        nv6 d0 = nv6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new bb7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    @Override // xq5
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override // xq5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final /* synthetic */ void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = fg7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new bp7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    public final void i0(hdc hdcVar) {
        Object obj = hdcVar.H;
        byte b = 1;
        Bundle bundle = null;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (tL_attachMenuBot.inactive || tL_attachMenuBot.side_menu_disclaimer_needed) {
                x2d.a(getParentActivity(), new zv9(this, tL_attachMenuBot, (byte) 5), null);
                return;
            } else {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            }
        }
        if (hdcVar.I(lga.class)) {
            int i = hdcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
                return;
            }
            return;
        }
        byte b2 = 0;
        if (hdcVar.I(aha.class)) {
            Object obj2 = hdcVar.H;
            if (obj2 instanceof xw8) {
                xw8 xw8Var = (xw8) obj2;
                wn5 parentLayout = getParentLayout();
                xw8Var.b.run();
                gl.g3(parentLayout, xw8Var.c);
            } else if (obj2 instanceof sf7) {
                or7.f(this.currentAccount).k(or7.c1, this.f.F, ((sf7) obj2).c);
            }
            Object obj3 = hdcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (hdcVar.d) {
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
                k0(new ub6());
                break;
            case 10:
                k0(new LanguageSelectActivity());
                break;
            case 11:
                k0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                k0(new m4b());
                break;
            case 13:
                k0(new wmb());
                break;
            case 15:
                k0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                pz4.a1(false, ak0.a(dgc.t0).b());
                break;
            case 17:
                showDialog(ij.R(this, this.resourceProvider));
                break;
            case 18:
                y01.u(getParentActivity(), ue6.M0(2131743880, null));
                break;
            case 19:
                y01.u(getParentActivity(), ue6.M0(2131746497, null));
                break;
            case 20:
                ProfileActivity.m3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.m3(getParentActivity(), true);
                break;
            case 22:
                zd4.a();
                break;
            case 23:
                if (!fg7.s1(this.currentAccount).x2()) {
                    y01.u(getParentActivity(), ue6.M0(2131743878, null));
                    break;
                } else {
                    i5.b(this.currentAccount);
                    break;
                }
            case 24:
                presentFragment(new eu9(bundle, b2));
                break;
            case 25:
                k0(new dwc());
                break;
            case 26:
                presentFragment(new eu9(bundle, b));
                break;
            case 27:
                mi5 mi5Var = new mi5();
                mi5Var.e = true;
                presentFragment(mi5Var);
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

    @Override // km6
    public final g25 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(hdc hdcVar, View view) {
        Object obj = hdcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            ix0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new gga(this, (byte) 2));
            return true;
        }
        if (hdcVar.I(aha.class)) {
            Object obj2 = hdcVar.H;
            String str = obj2 instanceof xw8 ? ((xw8) obj2).h : obj2 instanceof sf7 ? ((sf7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                hx5 K = hx5.K(this, view);
                K.b(R.drawable.msg_link2, ue6.M0(2131751719, null), new vba((Object) this, (Object) str, (byte) 5), false);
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
        if (!gl.P1() || (launchActivity = LaunchActivity.H1) == null || (actionBarLayout = launchActivity.r0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.j(false, false);
        }
        tn5 tn5Var = new tn5(eVar);
        tn5Var.c = true;
        tn5Var.g = true;
        actionBarLayout.R(tn5Var);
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
        this.L.setText(rgc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(pb8.f().e("+" + user.phone));
        }
        String p = rgc.p(user);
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
            str2 = ue6.a0(null, null, 2131743850, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            zd4.g(e, true);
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
            ve5 ve5Var = this.r;
            if (z) {
                ve5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                ve5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        ve5 ve5Var2 = this.r;
        byte b = 1;
        if (z) {
            ve5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<ve5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ve5Var2, (Property<ve5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new d6a(b, this, z));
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
                ofFloat.addUpdateListener(new x79(this, (byte) 28));
                this.V.setInterpolator(q53.h);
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
        lqa lqaVar = this.simpleActionBar;
        if (!lqaVar.N) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        lqaVar.x(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        sda sdaVar = this.S;
        if (sdaVar != null) {
            sdaVar.a();
            this.S = null;
        }
        or7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        sda sdaVar2 = new sda(notificationCenter, this);
        sdaVar2.b(2);
        sdaVar2.b(or7.z3);
        sdaVar2.b(or7.s1);
        this.S = sdaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.O = bundle.getBoolean("hasMainTabs", false);
        }
        this.e0 = this.O ? gl.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sda sdaVar = this.S;
        if (sdaVar != null) {
            sdaVar.a();
            this.S = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qec qecVar = this.c.g3;
        if (qecVar != null) {
            qecVar.O(false);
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
        kga kgaVar = this.F;
        float f3 = -gl.M(16.0f);
        zq7 zq7Var = kgaVar.n;
        if (zq7Var != null && zq7Var.c) {
            f3 = zq7Var.e.centerY();
        }
        float a = bze.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.Z = height;
        this.a0 = paddingTop;
        this.b0 = f3;
        float M = gl.M(90.0f);
        float scaleX = this.E.getScaleX() * (gl.S1(gl.M(this.F.getHiddenAvatarSizeDp()), M, a) / M);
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
        this.I.setAlpha(bze.a(gl.y1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.I.setScaleX(scaleX);
        this.I.setScaleY(scaleX);
        this.I.setTranslationX((gl.M(60.0f) * scaleX) + width);
        this.I.setTranslationY((gl.M(60.0f) * scaleX) + f5);
        this.F.setHideProgress(1.0f - a);
    }

    public final void q0() {
        this.L.setTextColor(getThemedColor(etb.G6));
        this.M.setTextColor(getThemedColor(etb.y6));
        this.d.V();
        int themedColor = getThemedColor(etb.d6);
        if (this.P.getBackground() == null || themedColor != this.T) {
            this.T = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // km6
    public final void u() {
        this.c.C0(0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            a0();
        }
    }

    @Override // xq5
    public final boolean x() {
        return false;
    }

    @Override // km6
    public final void G() {
    }

    @Override // xq5
    public final void U() {
    }

    public rga() {
        this(null);
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
