package org.telegram.ui;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPasskeys;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.tlgen.TLMethod_contacts_toggleTopPeers;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public final ArrayList Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public fy8 a;
    public final boolean[] a0;
    private int autoDeleteMesages;
    public bi9 b;
    public SessionsActivity b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public de c;
    public SessionsActivity c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public TL_account.Password d;
    public SpannableString d0;
    private int deleteAccountRow;
    public ArrayList e;
    private int emailLoginRow;
    public int f;
    private int forwardsRow;
    private int giftsRow;
    public int h;
    private int lastSeenRow;
    private int musicRow;
    public int n;
    private int newChatsRow;
    private int noncontactsRow;
    private int passcodeRow;
    private int passkeysRow;
    private int passwordRow;
    private int paymentsClearRow;
    private int phoneNumberRow;
    private int profilePhotoRow;
    public int r;
    public int s;
    private int secretMapRow;
    private int secretWebpageRow;
    private int voicesRow;
    public int w;
    private int webSessionsRow;
    public int x;
    public int y;

    public PrivacySettingsActivity() {
        super(null);
        this.Q = new ArrayList();
        this.a0 = new boolean[2];
    }

    public static String B0(k5 k5Var, int i) {
        String str;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        ArrayList v = yx2.r(k5Var.a).v(i);
        int i3 = k5Var.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = yx2.r(i3).Y;
        if (v == null || v.size() == 0) {
            return i == 3 ? wi6.M0(2131747344, null) : wi6.M0(2131748685, null);
        }
        char c = 65535;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        Boolean bool = null;
        for (int i6 = 0; i6 < v.size(); i6++) {
            TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) v.get(i6);
            if (privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants) {
                TLRPC.TL_privacyValueAllowChatParticipants tL_privacyValueAllowChatParticipants = (TLRPC.TL_privacyValueAllowChatParticipants) privacyRule;
                int size = tL_privacyValueAllowChatParticipants.chats.size();
                for (int i7 = 0; i7 < size; i7++) {
                    TLRPC.Chat M0 = pk7.u1(i3).M0(tL_privacyValueAllowChatParticipants.chats.get(i7));
                    if (M0 != null) {
                        i4 += M0.participants_count;
                    }
                }
            } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    TLRPC.Chat M02 = pk7.u1(i3).M0(tL_privacyValueDisallowChatParticipants.chats.get(i8));
                    if (M02 != null) {
                        i5 += M02.participants_count;
                    }
                }
            } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowUsers) {
                i4 += ((TLRPC.TL_privacyValueAllowUsers) privacyRule).users.size();
            } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers) {
                i5 += ((TLRPC.TL_privacyValueDisallowUsers) privacyRule).users.size();
            } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowPremium) {
                z = true;
            } else if (privacyRule instanceof TLRPC.TL_privacyValueAllowBots) {
                bool = Boolean.TRUE;
            } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowBots) {
                bool = Boolean.FALSE;
            } else if (c == 65535) {
                c = privacyRule instanceof TLRPC.TL_privacyValueAllowAll ? (char) 0 : privacyRule instanceof TLRPC.TL_privacyValueDisallowAll ? (char) 1 : (char) 2;
            }
        }
        if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings2 = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings2.disallow_unique_stargifts && disallowedGiftsSettings2.disallow_unlimited_stargifts && disallowedGiftsSettings2.disallow_limited_stargifts && !disallowedGiftsSettings2.disallow_premium_gifts) {
            return wi6.M0(2131746354, null);
        }
        if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_premium_gifts) {
            return wi6.M0(2131746355, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : wi6.M0(2131746353, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? wi6.M0(2131747344, null) : wi6.a0(null, null, 2131747343, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? wi6.M0(2131748683, null) : (bool == null || !bool.booleanValue()) ? wi6.M0(2131748685, null) : wi6.M0(2131746353, null);
                    }
                    return wi6.a0(null, null, z ? 2131748682 : 2131748684, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? wi6.M0(2131747351, "P2PContacts") : wi6.a0(null, null, 2131747350, Integer.valueOf(i5)) : i5 != 0 ? wi6.a0(null, null, 2131747349, Integer.valueOf(i5), Integer.valueOf(i4)) : wi6.a0(null, null, 2131747348, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? wi6.M0(2131748694, null) : (bool == null || !bool.booleanValue()) ? wi6.M0(2131748698, null) : wi6.M0(2131746439, null);
                    }
                    return wi6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748693 : 2131748697 : 2131746438, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return wi6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748692 : 2131748696 : 2131746437, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return wi6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748691 : 2131748695 : 2131746436, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? wi6.M0(2131747346, str) : wi6.a0(str, str, 2131747345, Integer.valueOf(i5));
        }
        int i9 = 2131748687;
        int i10 = 2131748688;
        if (i != 12) {
            return i5 == 0 ? wi6.M0(2131748688, null) : wi6.a0(null, null, 2131748687, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746357;
            }
            return wi6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746356;
        }
        return wi6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder A0(String str) {
        if (this.d0 == null) {
            this.d0 = new SpannableString("★");
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), pv8.d().f);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            this.d0.setSpan(new ImageSpan(pmVar, 2), 0, this.d0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.d0);
    }

    public final void C0() {
        TwoStepVerificationActivity.f0(this.d);
        if (!getUserConfig().Y && this.d.has_secure_values) {
            getUserConfig().Y = true;
            getUserConfig().u(false);
            G0(true);
            return;
        }
        TL_account.Password password = this.d;
        if (password != null) {
            int i = this.emailLoginRow;
            String str = password.login_email_pattern;
            boolean z = str != null && i == -1;
            boolean z2 = str == null && i != -1;
            if (z || z2) {
                G0(false);
                fy8 fy8Var = this.a;
                if (fy8Var != null) {
                    if (z) {
                        fy8Var.i(this.emailLoginRow);
                    } else {
                        fy8Var.s(i);
                    }
                }
            }
        }
        fy8 fy8Var2 = this.a;
        if (fy8Var2 != null) {
            fy8Var2.g(this.passwordRow);
        }
    }

    public final void D0(Context context, View view, int i) {
        String str;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().q0 >= 0) {
                    presentFragment(new f80());
                    return;
                }
                return;
            }
            if (i == this.blockedRow) {
                presentFragment(new iy8());
                return;
            }
            if (i == this.s) {
                this.b0.resetFragment();
                presentFragment(this.b0);
                return;
            }
            if (i == this.webSessionsRow) {
                this.c0.resetFragment();
                presentFragment(this.c0);
                return;
            }
            byte b = 28;
            byte b2 = 4;
            float f = 4.0f;
            byte b3 = 0;
            if (i == this.deleteAccountRow) {
                if (getParentActivity() != null) {
                    int i2 = getContactsController().I;
                    if (i2 <= 31) {
                        b2 = 0;
                    } else if (i2 <= 93) {
                        b2 = 1;
                    } else if (i2 <= 182) {
                        b2 = 2;
                    } else if (i2 != 548) {
                        b2 = i2 == 730 ? (byte) 5 : (byte) 3;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = wi6.M0(2131751550, "DeleteAccountTitle");
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    String[] strArr = {wi6.G(1, "Months", new Object[0]), wi6.G(3, "Months", new Object[0]), wi6.G(6, "Months", new Object[0]), wi6.G(12, "Months", new Object[0]), wi6.G(18, "Months", new Object[0]), wi6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        kd9 kd9Var = new kd9(getParentActivity(), null);
                        float f2 = f;
                        kd9Var.setPadding(bm.M(f), 0, bm.M(f2), 0);
                        kd9Var.setTag(Integer.valueOf(i3));
                        kd9Var.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                        kd9Var.b(strArr[i3], b2 == i3);
                        linearLayout.addView(kd9Var);
                        kd9Var.setOnClickListener(new sy5(this, alertDialog$Builder, b));
                        i3++;
                        f = f2;
                    }
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    showDialog(deVar);
                    return;
                }
                return;
            }
            if (i == this.lastSeenRow) {
                presentFragment(new PrivacyControlActivity(0, false));
                return;
            }
            if (i == this.phoneNumberRow) {
                presentFragment(new PrivacyControlActivity(6, false));
                return;
            }
            if (i == this.n) {
                presentFragment(new PrivacyControlActivity(1, false));
                return;
            }
            if (i == this.callsRow) {
                presentFragment(new PrivacyControlActivity(2, false));
                return;
            }
            if (i == this.profilePhotoRow) {
                presentFragment(new PrivacyControlActivity(4, false));
                return;
            }
            if (i == this.bioRow) {
                presentFragment(new PrivacyControlActivity(9, false));
                return;
            }
            byte b4 = 14;
            if (i == this.musicRow) {
                presentFragment(new PrivacyControlActivity(14, false));
                return;
            }
            if (i == this.birthdayRow) {
                presentFragment(new PrivacyControlActivity(11, false));
                return;
            }
            if (i == this.giftsRow) {
                presentFragment(new PrivacyControlActivity(12, false));
                return;
            }
            if (i == this.forwardsRow) {
                presentFragment(new PrivacyControlActivity(5, false));
                return;
            }
            if (i == this.voicesRow) {
                presentFragment(new PrivacyControlActivity(8, false));
                return;
            }
            if (i == this.noncontactsRow) {
                presentFragment(new PrivacyControlActivity(10, false));
                return;
            }
            if (i == this.emailLoginRow) {
                TL_account.Password password = this.d;
                if (password == null || (str = password.login_email_pattern) == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                int indexOf = this.d.login_email_pattern.indexOf(42);
                int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    gzb gzbVar = new gzb();
                    gzbVar.a |= 256;
                    gzbVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    gzbVar.c = i4;
                    valueOf.setSpan(new hzb(gzbVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = valueOf;
                deVar2.U = wi6.M0(2131751157, null);
                alertDialog$Builder2.j(wi6.M0(2131752523, null), new dy8(this, b2));
                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                TL_account.Password password2 = this.d;
                if (password2 != null) {
                    if (!TwoStepVerificationActivity.b0(password2, false)) {
                        dk.u0(getParentActivity(), wi6.M0(2131743297, "UpdateAppAlert"), true);
                    }
                    TL_account.Password password3 = this.d;
                    if (!password3.has_password) {
                        presentFragment(new lkc(TextUtils.isEmpty(password3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
                        return;
                    }
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    twoStepVerificationActivity.E = this.d;
                    twoStepVerificationActivity.F = false;
                    presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            }
            if (i == this.passkeysRow) {
                if (Build.VERSION.SDK_INT < 28 || !l21.i) {
                    return;
                }
                ArrayList arrayList = this.e;
                if (arrayList == null || arrayList.size() <= 0) {
                    PasskeysActivity.f0(this.currentAccount, this.resourceProvider, context, true);
                    return;
                } else {
                    presentFragment(new PasskeysActivity(this.e));
                    return;
                }
            }
            if (i == this.passcodeRow) {
                presentFragment(PasscodeActivity.n0());
                return;
            }
            if (i == this.secretWebpageRow) {
                if (getMessagesController().B2 == 1) {
                    getMessagesController().B2 = 0;
                } else {
                    getMessagesController().B2 = 1;
                }
                pk7.e1().edit().putInt("secretWebpage2", getMessagesController().B2).commit();
                if (view instanceof kxb) {
                    ((kxb) view).setChecked(getMessagesController().B2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = wi6.M0(2131743771, "SyncContactsDeleteTitle");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M02;
                    deVar3.U = bm.W2(wi6.M0(2131743772, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(wi6.M0(2131752564, "Cancel"), null);
                    alertDialog$Builder3.j(wi6.M0(2131751554, "Delete"), new dy8(this, r8));
                    showDialog(deVar3);
                    TextView textView = (TextView) deVar3.d(-1);
                    if (textView != null) {
                        r1c.X(textView, p0c.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                kxb kxbVar = (kxb) view;
                if (!this.W) {
                    this.W = true;
                    kxbVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = wi6.M0(2131743886, "SuggestContactsTitle");
                de deVar4 = alertDialog$Builder4.a;
                deVar4.S = M03;
                deVar4.U = wi6.M0(2131743888, "SuggestContactsAlert");
                alertDialog$Builder4.j(wi6.M0(2131747975, "MuteDisable"), new if8(this, kxbVar, b4));
                alertDialog$Builder4.g(wi6.M0(2131752564, "Cancel"), null);
                showDialog(deVar4);
                TextView textView2 = (TextView) deVar4.d(-1);
                if (textView2 != null) {
                    r1c.X(textView2, p0c.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.X;
                this.X = z;
                ((kxb) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.U;
                this.U = z2;
                if (view instanceof kxb) {
                    ((kxb) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                dk.p0(getParentActivity(), this.currentAccount, new cy8(this, b3), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.H) {
                    presentFragment(new jb8(5, 0L, "", "", (String) null, (String) null, (String) null, (TL_account.authorizationForm) null, (TL_account.Password) null));
                    return;
                } else {
                    if (i == this.I) {
                        presentFragment(new cq0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = wi6.M0(2131746388, "PrivacyPaymentsClearAlertTitle");
            de deVar5 = alertDialog$Builder5.a;
            deVar5.S = M04;
            deVar5.U = wi6.M0(2131746389, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? wi6.M0(2131746440, "PrivacyClearShipping") : wi6.M0(2131746441, "PrivacyClearPayment");
                this.a0[i5] = true;
                dj2 dj2Var = new dj2(1, 21, null, getParentActivity(), false);
                dj2Var.setTag(Integer.valueOf(i5));
                dj2Var.setBackgroundDrawable(p0c.L0(false));
                dj2Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                linearLayout2.addView(dj2Var, n6f.o(-1, 50));
                dj2Var.e(M05, null, true, false, false);
                dj2Var.setTextColor(p0c.v0(null, p0c.d5, false));
                dj2Var.setOnClickListener(new aw8(this, r8));
                i5++;
            }
            alertDialog$Builder5.j(wi6.M0(2131752055, "ClearButton"), new dy8(this, b3));
            alertDialog$Builder5.g(wi6.M0(2131752564, "Cancel"), null);
            showDialog(deVar5);
            showDialog(deVar5);
            TextView textView3 = (TextView) deVar5.d(-1);
            if (textView3 != null) {
                r1c.X(textView3, p0c.k7, null);
            }
        }
    }

    public final void E0() {
        if (this.a != null) {
            int i0 = this.c0.i0();
            if (this.webSessionsRow >= 0 || i0 <= 0) {
                return;
            }
            G0(true);
        }
    }

    public final void F0() {
        getConnectionsManager().sendRequest(new TLMethod_account_getPassword(), new ef5(this, (byte) 20), 10);
    }

    public final void G0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.P = 4;
        this.passcodeRow = 3;
        if (getMessagesController().n4.N.f && Build.VERSION.SDK_INT >= 28 && l21.i) {
            int i2 = this.P;
            this.P = i2 + 1;
            this.passkeysRow = i2;
        }
        TL_account.Password password = this.d;
        if (password == null ? !hqa.j1 : password.login_email_pattern == null) {
            this.emailLoginRow = -1;
        } else {
            int i3 = this.P;
            this.P = i3 + 1;
            this.emailLoginRow = i3;
        }
        int i4 = this.P;
        this.P = i4 + 1;
        this.blockedRow = i4;
        if (password != null) {
            boolean z2 = password.login_email_pattern != null;
            if (hqa.j1 != z2) {
                hqa.j1 = z2;
                hqa.z();
            }
        }
        int i5 = this.P;
        this.s = i5;
        this.w = i5 + 1;
        this.f = i5 + 2;
        this.phoneNumberRow = i5 + 3;
        this.lastSeenRow = i5 + 4;
        this.profilePhotoRow = i5 + 5;
        this.forwardsRow = i5 + 6;
        this.P = i5 + 8;
        this.callsRow = i5 + 7;
        this.r = -1;
        if (!getMessagesController().P3() || getUserConfig().p()) {
            int i6 = this.P;
            this.voicesRow = i6;
            this.P = i6 + 2;
            this.noncontactsRow = i6 + 1;
        } else {
            this.voicesRow = -1;
            this.noncontactsRow = -1;
        }
        int i7 = this.P;
        this.birthdayRow = i7;
        this.giftsRow = i7 + 1;
        this.bioRow = i7 + 2;
        this.musicRow = i7 + 3;
        this.n = i7 + 4;
        this.P = i7 + 6;
        this.h = i7 + 5;
        if (getMessagesController().n4.a1.f || getUserConfig().p()) {
            int i8 = this.P;
            this.x = i8;
            this.newChatsRow = i8 + 1;
            this.P = i8 + 3;
            this.y = i8 + 2;
        } else {
            this.x = -1;
            this.newChatsRow = -1;
            this.y = -1;
        }
        int i9 = this.P;
        this.E = i9;
        this.deleteAccountRow = i9 + 1;
        this.F = i9 + 2;
        this.P = i9 + 4;
        this.G = i9 + 3;
        if (getUserConfig().Y) {
            int i10 = this.P;
            this.P = i10 + 1;
            this.H = i10;
        } else {
            this.H = -1;
        }
        int i11 = this.P;
        this.P = i11 + 1;
        this.paymentsClearRow = i11;
        if (this.Q.isEmpty()) {
            this.I = -1;
        } else {
            int i12 = this.P;
            this.P = i12 + 1;
            this.I = i12;
        }
        SessionsActivity sessionsActivity = this.c0;
        if (sessionsActivity == null || sessionsActivity.i0() <= 0) {
            this.webSessionsRow = -1;
            this.J = -1;
            int i13 = this.P;
            i = i13 + 1;
            this.P = i;
            this.K = i13;
        } else {
            int i14 = this.P;
            int i15 = i14 + 1;
            this.webSessionsRow = i14;
            i = i14 + 2;
            this.P = i;
            this.J = i15;
            this.K = -1;
        }
        this.L = i;
        this.contactsDeleteRow = i + 1;
        this.contactsSyncRow = i + 2;
        this.contactsSuggestRow = i + 3;
        this.M = i + 4;
        this.N = i + 5;
        this.secretMapRow = i + 6;
        this.secretWebpageRow = i + 7;
        this.P = i + 9;
        this.O = i + 8;
        fy8 fy8Var = this.a;
        if (fy8Var == null || !z) {
            return;
        }
        fy8Var.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131746365, null));
        Object[] objArr = 0;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 0));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new fy8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ys((byte) 13, i, objArr == true ? 1 : 0));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, n6f.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 19));
        bq0.c(getParentActivity(), this.currentAccount, new qc7(this, (byte) 20));
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fy8 fy8Var;
        if (i == xw7.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
            if (globalPrivacySettings != null) {
                this.X = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                this.Y = globalPrivacySettings.new_noncontact_peers_require_premium;
                this.Z = (globalPrivacySettings.flags & 32) != 0;
            }
            fy8 fy8Var2 = this.a;
            if (fy8Var2 != null) {
                fy8Var2.f();
            }
        } else if (i == xw7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == xw7.s0) {
            if (objArr.length > 0) {
                this.d = (TL_account.Password) objArr[0];
                fy8 fy8Var3 = this.a;
                if (fy8Var3 != null) {
                    fy8Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                F0();
                G0(true);
            }
        }
        if (i != xw7.A5 || (fy8Var = this.a) == null) {
            return;
        }
        fy8Var.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{fzb.class, jm5.class, kxb.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        byte b = 0;
        getContactsController().D(false);
        getMessagesController().F0(true);
        boolean z = getUserConfig().V;
        this.U = z;
        this.T = z;
        boolean z2 = getUserConfig().W;
        this.W = z2;
        this.V = z2;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        if (globalPrivacySettings != null) {
            this.X = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            this.Y = globalPrivacySettings.new_noncontact_peers_require_premium;
            this.Z = (globalPrivacySettings.flags & 32) != 0;
        }
        G0(true);
        F0();
        getConnectionsManager().sendRequestTyped(new TLMethod_account_getPasskeys(), new tc(b), new ys8(this, (byte) 4));
        getNotificationCenter().b(this, xw7.m0);
        getNotificationCenter().b(this, xw7.i0);
        getNotificationCenter().b(this, xw7.s0);
        getNotificationCenter().b(this, xw7.A5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.b0 = sessionsActivity;
        sessionsActivity.Y = new dy8(this, (byte) 2);
        sessionsActivity.q0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.c0 = sessionsActivity2;
        sessionsActivity2.Y = new dy8(this, (byte) 3);
        sessionsActivity2.q0(false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFragmentDestroy() {
        boolean z;
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.m0);
        getNotificationCenter().n(this, xw7.i0);
        getNotificationCenter().n(this, xw7.s0);
        getNotificationCenter().n(this, xw7.A5);
        boolean z2 = true;
        byte b = 0;
        if (this.T != this.U) {
            znc userConfig = getUserConfig();
            boolean z3 = this.U;
            userConfig.V = z3;
            if (z3 && yx2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), wi6.M0(2131743774, "SyncContactsAdded"), 0).show();
                }
            }
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.W;
        if (z4 != this.V) {
            if (!z4) {
                getMediaDataController().I();
            }
            getUserConfig().W = this.W;
            TLMethod_contacts_toggleTopPeers tLMethod_contacts_toggleTopPeers = new TLMethod_contacts_toggleTopPeers();
            tLMethod_contacts_toggleTopPeers.enabled = this.W;
            getConnectionsManager().sendRequest(tLMethod_contacts_toggleTopPeers, new eh2(b));
            z = true;
        }
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        if (globalPrivacySettings != null) {
            boolean z5 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.X;
            if (z5 != z6) {
                globalPrivacySettings.archive_and_mute_new_noncontact_peers = z6;
                TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings2 = getContactsController().Y;
                tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings2;
                if (globalPrivacySettings2 == null) {
                    globalPrivacySettings2 = new TLRPC.TL_globalPrivacySettings();
                    tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings2;
                }
                globalPrivacySettings2.archive_and_mute_new_noncontact_peers = this.X;
                getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings, new eh2(b));
                if (z2) {
                    return;
                }
                getUserConfig().u(false);
                return;
            }
        }
        z2 = z;
        if (z2) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fy8 fy8Var = this.a;
        if (fy8Var != null) {
            fy8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
