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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements r28 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public v39 a;
    public boolean a0;
    private int autoDeleteMesages;
    public un9 b;
    public boolean b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public ef c;
    public boolean c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public TL_account.Password d;
    public final boolean[] d0;
    private int deleteAccountRow;
    public ArrayList e;
    public SessionsActivity e0;
    private int emailLoginRow;
    public int f;
    public SessionsActivity f0;
    private int forwardsRow;
    public SpannableString g0;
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
        this.T = new ArrayList();
        this.d0 = new boolean[2];
    }

    public static String I0(k5 k5Var, int i) {
        String str;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        ArrayList v = h03.r(k5Var.a).v(i);
        int i3 = k5Var.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = h03.r(i3).b0;
        if (v == null || v.size() == 0) {
            return i == 3 ? uo6.M0(2131747316, null) : uo6.M0(2131748655, null);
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
                    TLRPC.Chat O0 = cq7.w1(i3).O0(tL_privacyValueAllowChatParticipants.chats.get(i7));
                    if (O0 != null) {
                        i4 += O0.participants_count;
                    }
                }
            } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    TLRPC.Chat O02 = cq7.w1(i3).O0(tL_privacyValueDisallowChatParticipants.chats.get(i8));
                    if (O02 != null) {
                        i5 += O02.participants_count;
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
            return uo6.M0(2131746326, null);
        }
        if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_premium_gifts) {
            return uo6.M0(2131746327, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : uo6.M0(2131746325, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? uo6.M0(2131747316, null) : uo6.a0(null, null, 2131747315, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? uo6.M0(2131748653, null) : (bool == null || !bool.booleanValue()) ? uo6.M0(2131748655, null) : uo6.M0(2131746325, null);
                    }
                    return uo6.a0(null, null, z ? 2131748652 : 2131748654, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? uo6.M0(2131747323, "P2PContacts") : uo6.a0(null, null, 2131747322, Integer.valueOf(i5)) : i5 != 0 ? uo6.a0(null, null, 2131747321, Integer.valueOf(i5), Integer.valueOf(i4)) : uo6.a0(null, null, 2131747320, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? uo6.M0(2131748664, null) : (bool == null || !bool.booleanValue()) ? uo6.M0(2131748668, null) : uo6.M0(2131746411, null);
                    }
                    return uo6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748663 : 2131748667 : 2131746410, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return uo6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748662 : 2131748666 : 2131746409, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return uo6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748661 : 2131748665 : 2131746408, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? uo6.M0(2131747318, str) : uo6.a0(str, str, 2131747317, Integer.valueOf(i5));
        }
        int i9 = 2131748657;
        int i10 = 2131748658;
        if (i != 12) {
            return i5 == 0 ? uo6.M0(2131748658, null) : uo6.a0(null, null, 2131748657, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746329;
            }
            return uo6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746328;
        }
        return uo6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            qn qnVar = new qn(cn.M(18.0f), cn.M(18.0f), e19.d().f);
            qnVar.setBounds(0, 0, cn.M(18.0f), cn.M(18.0f));
            this.g0.setSpan(new ImageSpan(qnVar, 2), 0, this.g0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.g0);
    }

    public final void J0() {
        TwoStepVerificationActivity.m0(this.d);
        if (!getUserConfig().b0 && this.d.has_secure_values) {
            getUserConfig().b0 = true;
            getUserConfig().u(false);
            N0(true);
            return;
        }
        TL_account.Password password = this.d;
        if (password != null) {
            int i = this.emailLoginRow;
            String str = password.login_email_pattern;
            boolean z = str != null && i == -1;
            boolean z2 = str == null && i != -1;
            if (z || z2) {
                N0(false);
                v39 v39Var = this.a;
                if (v39Var != null) {
                    if (z) {
                        v39Var.i(this.emailLoginRow);
                    } else {
                        v39Var.s(i);
                    }
                }
            }
        }
        v39 v39Var2 = this.a;
        if (v39Var2 != null) {
            v39Var2.g(this.passwordRow);
        }
    }

    public final void K0(Context context, View view, int i) {
        String str;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().t0 >= 0) {
                    presentFragment(new q90());
                    return;
                }
                return;
            }
            if (i == this.blockedRow) {
                presentFragment(new a49());
                return;
            }
            if (i == this.s) {
                this.e0.resetFragment();
                presentFragment(this.e0);
                return;
            }
            if (i == this.webSessionsRow) {
                this.f0.resetFragment();
                presentFragment(this.f0);
                return;
            }
            byte b = 28;
            byte b2 = 4;
            float f = 4.0f;
            byte b3 = 0;
            if (i == this.deleteAccountRow) {
                if (getParentActivity() != null) {
                    int i2 = getContactsController().L;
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
                    String M0 = uo6.M0(2131751517, "DeleteAccountTitle");
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    String[] strArr = {uo6.G(1, "Months", new Object[0]), uo6.G(3, "Months", new Object[0]), uo6.G(6, "Months", new Object[0]), uo6.G(12, "Months", new Object[0]), uo6.G(18, "Months", new Object[0]), uo6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        dj9 dj9Var = new dj9(getParentActivity(), null);
                        float f2 = f;
                        dj9Var.setPadding(cn.M(f), 0, cn.M(f2), 0);
                        dj9Var.setTag(Integer.valueOf(i3));
                        dj9Var.a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                        dj9Var.b(strArr[i3], b2 == i3);
                        linearLayout.addView(dj9Var);
                        dj9Var.setOnClickListener(new o46(this, alertDialog$Builder, b));
                        i3++;
                        f = f2;
                    }
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    showDialog(efVar);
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
                    v5c v5cVar = new v5c();
                    v5cVar.a |= 256;
                    v5cVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    v5cVar.c = i4;
                    valueOf.setSpan(new w5c(v5cVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = valueOf;
                efVar2.X = uo6.M0(2131751124, null);
                alertDialog$Builder2.j(uo6.M0(2131752491, null), new u39(this, b2));
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                TL_account.Password password2 = this.d;
                if (password2 != null) {
                    if (!TwoStepVerificationActivity.i0(password2, false)) {
                        el.u0(getParentActivity(), uo6.M0(2131743269, "UpdateAppAlert"), true);
                    }
                    TL_account.Password password3 = this.d;
                    if (!password3.has_password) {
                        presentFragment(new lrc(TextUtils.isEmpty(password3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
                        return;
                    }
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    twoStepVerificationActivity.H = this.d;
                    twoStepVerificationActivity.I = false;
                    presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            }
            if (i == this.passkeysRow) {
                if (Build.VERSION.SDK_INT < 28 || !e41.i) {
                    return;
                }
                ArrayList arrayList = this.e;
                if (arrayList == null || arrayList.size() <= 0) {
                    PasskeysActivity.m0(this.currentAccount, this.resourceProvider, context, true);
                    return;
                } else {
                    presentFragment(new PasskeysActivity(this.e));
                    return;
                }
            }
            if (i == this.passcodeRow) {
                presentFragment(PasscodeActivity.v0());
                return;
            }
            if (i == this.secretWebpageRow) {
                if (getMessagesController().E2 == 1) {
                    getMessagesController().E2 = 0;
                } else {
                    getMessagesController().E2 = 1;
                }
                cq7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                if (view instanceof a4c) {
                    ((a4c) view).setChecked(getMessagesController().E2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = uo6.M0(2131743743, "SyncContactsDeleteTitle");
                    ef efVar3 = alertDialog$Builder3.a;
                    efVar3.V = M02;
                    efVar3.X = cn.W2(uo6.M0(2131743744, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(uo6.M0(2131752532, "Cancel"), null);
                    alertDialog$Builder3.j(uo6.M0(2131751521, "Delete"), new u39(this, r8));
                    showDialog(efVar3);
                    TextView textView = (TextView) efVar3.d(-1);
                    if (textView != null) {
                        f8c.X(textView, d7c.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                a4c a4cVar = (a4c) view;
                if (!this.Z) {
                    this.Z = true;
                    a4cVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = uo6.M0(2131743858, "SuggestContactsTitle");
                ef efVar4 = alertDialog$Builder4.a;
                efVar4.V = M03;
                efVar4.X = uo6.M0(2131743860, "SuggestContactsAlert");
                alertDialog$Builder4.j(uo6.M0(2131747947, "MuteDisable"), new nk8((Object) this, (Object) a4cVar, (byte) 15));
                alertDialog$Builder4.g(uo6.M0(2131752532, "Cancel"), null);
                showDialog(efVar4);
                TextView textView2 = (TextView) efVar4.d(-1);
                if (textView2 != null) {
                    f8c.X(textView2, d7c.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.a0;
                this.a0 = z;
                ((a4c) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.X;
                this.X = z2;
                if (view instanceof a4c) {
                    ((a4c) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                el.p0(getParentActivity(), this.currentAccount, new t39(this, b3), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.K) {
                    presentFragment(new wg8(5, 0L, "", "", (String) null, (String) null, (String) null, (TL_account.authorizationForm) null, (TL_account.Password) null));
                    return;
                } else {
                    if (i == this.L) {
                        presentFragment(new tr0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = uo6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
            ef efVar5 = alertDialog$Builder5.a;
            efVar5.V = M04;
            efVar5.X = uo6.M0(2131746361, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? uo6.M0(2131746412, "PrivacyClearShipping") : uo6.M0(2131746413, "PrivacyClearPayment");
                this.d0[i5] = true;
                hl2 hl2Var = new hl2(1, 21, null, getParentActivity(), false);
                hl2Var.setTag(Integer.valueOf(i5));
                hl2Var.setBackgroundDrawable(d7c.L0(false));
                hl2Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                linearLayout2.addView(hl2Var, eff.o(-1, 50));
                hl2Var.e(M05, null, true, false, false);
                hl2Var.setTextColor(d7c.v0(null, d7c.d5, false));
                hl2Var.setOnClickListener(new uy8(this, (byte) 7));
                i5++;
            }
            alertDialog$Builder5.j(uo6.M0(2131752022, "ClearButton"), new u39(this, b3));
            alertDialog$Builder5.g(uo6.M0(2131752532, "Cancel"), null);
            showDialog(efVar5);
            showDialog(efVar5);
            TextView textView3 = (TextView) efVar5.d(-1);
            if (textView3 != null) {
                f8c.X(textView3, d7c.k7, null);
            }
        }
    }

    public final void L0() {
        if (this.a != null) {
            int p0 = this.f0.p0();
            if (this.webSessionsRow >= 0 || p0 <= 0) {
                return;
            }
            N0(true);
        }
    }

    public final void M0() {
        getConnectionsManager().sendRequest(new TLMethod_account_getPassword(), new qk5(this, (byte) 20), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.N.f && Build.VERSION.SDK_INT >= 28 && e41.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        TL_account.Password password = this.d;
        if (password == null ? !xwa.i1 : password.login_email_pattern == null) {
            this.emailLoginRow = -1;
        } else {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (password != null) {
            boolean z2 = password.login_email_pattern != null;
            if (xwa.i1 != z2) {
                xwa.i1 = z2;
                xwa.z();
            }
        }
        int i5 = this.S;
        this.s = i5;
        this.w = i5 + 1;
        this.f = i5 + 2;
        this.phoneNumberRow = i5 + 3;
        this.lastSeenRow = i5 + 4;
        this.profilePhotoRow = i5 + 5;
        this.forwardsRow = i5 + 6;
        this.S = i5 + 8;
        this.callsRow = i5 + 7;
        this.r = -1;
        if (!getMessagesController().S3() || getUserConfig().p()) {
            int i6 = this.S;
            this.voicesRow = i6;
            this.S = i6 + 2;
            this.noncontactsRow = i6 + 1;
        } else {
            this.voicesRow = -1;
            this.noncontactsRow = -1;
        }
        int i7 = this.S;
        this.birthdayRow = i7;
        this.giftsRow = i7 + 1;
        this.bioRow = i7 + 2;
        this.musicRow = i7 + 3;
        this.n = i7 + 4;
        this.S = i7 + 6;
        this.h = i7 + 5;
        if (getMessagesController().r4.a1.f || getUserConfig().p()) {
            int i8 = this.S;
            this.x = i8;
            this.newChatsRow = i8 + 1;
            this.S = i8 + 3;
            this.y = i8 + 2;
        } else {
            this.x = -1;
            this.newChatsRow = -1;
            this.y = -1;
        }
        int i9 = this.S;
        this.H = i9;
        this.deleteAccountRow = i9 + 1;
        this.I = i9 + 2;
        this.S = i9 + 4;
        this.J = i9 + 3;
        if (getUserConfig().b0) {
            int i10 = this.S;
            this.S = i10 + 1;
            this.K = i10;
        } else {
            this.K = -1;
        }
        int i11 = this.S;
        this.S = i11 + 1;
        this.paymentsClearRow = i11;
        if (this.T.isEmpty()) {
            this.L = -1;
        } else {
            int i12 = this.S;
            this.S = i12 + 1;
            this.L = i12;
        }
        SessionsActivity sessionsActivity = this.f0;
        if (sessionsActivity == null || sessionsActivity.p0() <= 0) {
            this.webSessionsRow = -1;
            this.M = -1;
            int i13 = this.S;
            i = i13 + 1;
            this.S = i;
            this.N = i13;
        } else {
            int i14 = this.S;
            int i15 = i14 + 1;
            this.webSessionsRow = i14;
            i = i14 + 2;
            this.S = i;
            this.M = i15;
            this.N = -1;
        }
        this.O = i;
        this.contactsDeleteRow = i + 1;
        this.contactsSyncRow = i + 2;
        this.contactsSuggestRow = i + 3;
        this.P = i + 4;
        this.Q = i + 5;
        this.secretMapRow = i + 6;
        this.secretWebpageRow = i + 7;
        this.S = i + 9;
        this.R = i + 8;
        v39 v39Var = this.a;
        if (v39Var == null || !z) {
            return;
        }
        v39Var.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(uo6.M0(2131746337, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 29));
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new v39(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new au((byte) 13, i, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 19));
        sr0.c(getParentActivity(), this.currentAccount, new bi7(this, (byte) 20));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        v39 v39Var;
        if (i == v28.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
            if (globalPrivacySettings != null) {
                this.a0 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                this.b0 = globalPrivacySettings.new_noncontact_peers_require_premium;
                this.c0 = (globalPrivacySettings.flags & 32) != 0;
            }
            v39 v39Var2 = this.a;
            if (v39Var2 != null) {
                v39Var2.f();
            }
        } else if (i == v28.i0) {
            this.a.g(this.blockedRow);
        } else if (i == v28.s0) {
            if (objArr.length > 0) {
                this.d = (TL_account.Password) objArr[0];
                v39 v39Var3 = this.a;
                if (v39Var3 != null) {
                    v39Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i != v28.B5 || (v39Var = this.a) == null) {
            return;
        }
        v39Var.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{u5c.class, tr5.class, a4c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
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
        getMessagesController().H0(true);
        boolean z = getUserConfig().Y;
        this.X = z;
        this.W = z;
        boolean z2 = getUserConfig().Z;
        this.Z = z2;
        this.Y = z2;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        if (globalPrivacySettings != null) {
            this.a0 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            this.b0 = globalPrivacySettings.new_noncontact_peers_require_premium;
            this.c0 = (globalPrivacySettings.flags & 32) != 0;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new TLMethod_account_getPasskeys(), new oc(b), new my8(this, (byte) 4));
        getNotificationCenter().b(this, v28.m0);
        getNotificationCenter().b(this, v28.i0);
        getNotificationCenter().b(this, v28.s0);
        getNotificationCenter().b(this, v28.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new u39(this, (byte) 2);
        sessionsActivity.x0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new u39(this, (byte) 3);
        sessionsActivity2.x0(false);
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
        getNotificationCenter().n(this, v28.m0);
        getNotificationCenter().n(this, v28.i0);
        getNotificationCenter().n(this, v28.s0);
        getNotificationCenter().n(this, v28.B5);
        boolean z2 = true;
        byte b = 0;
        if (this.W != this.X) {
            yuc userConfig = getUserConfig();
            boolean z3 = this.X;
            userConfig.Y = z3;
            if (z3 && h03.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), uo6.M0(2131743746, "SyncContactsAdded"), 0).show();
                }
            }
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.Z;
        if (z4 != this.Y) {
            if (!z4) {
                getMediaDataController().I();
            }
            getUserConfig().Z = this.Z;
            TLMethod_contacts_toggleTopPeers tLMethod_contacts_toggleTopPeers = new TLMethod_contacts_toggleTopPeers();
            tLMethod_contacts_toggleTopPeers.enabled = this.Z;
            getConnectionsManager().sendRequest(tLMethod_contacts_toggleTopPeers, new jj2(b));
            z = true;
        }
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        if (globalPrivacySettings != null) {
            boolean z5 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.a0;
            if (z5 != z6) {
                globalPrivacySettings.archive_and_mute_new_noncontact_peers = z6;
                TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings2 = getContactsController().b0;
                tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings2;
                if (globalPrivacySettings2 == null) {
                    globalPrivacySettings2 = new TLRPC.TL_globalPrivacySettings();
                    tLMethod_account_setGlobalPrivacySettings.settings = globalPrivacySettings2;
                }
                globalPrivacySettings2.archive_and_mute_new_noncontact_peers = this.a0;
                getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings, new jj2(b));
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
        v39 v39Var = this.a;
        if (v39Var != null) {
            v39Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
