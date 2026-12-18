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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements r18 {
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
    public i39 a;
    public boolean a0;
    private int autoDeleteMesages;
    public bn9 b;
    public boolean b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public ee c;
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
        ArrayList v = gz2.r(k5Var.a).v(i);
        int i3 = k5Var.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = gz2.r(i3).b0;
        if (v == null || v.size() == 0) {
            return i == 3 ? on6.M0(2131747357, null) : on6.M0(2131748698, null);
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
                    TLRPC.Chat M0 = ep7.s1(i3).M0(tL_privacyValueAllowChatParticipants.chats.get(i7));
                    if (M0 != null) {
                        i4 += M0.participants_count;
                    }
                }
            } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    TLRPC.Chat M02 = ep7.s1(i3).M0(tL_privacyValueDisallowChatParticipants.chats.get(i8));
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
            return on6.M0(2131746368, null);
        }
        if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_premium_gifts) {
            return on6.M0(2131746369, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : on6.M0(2131746367, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? on6.M0(2131747357, null) : on6.a0(null, null, 2131747356, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? on6.M0(2131748696, null) : (bool == null || !bool.booleanValue()) ? on6.M0(2131748698, null) : on6.M0(2131746367, null);
                    }
                    return on6.a0(null, null, z ? 2131748695 : 2131748697, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? on6.M0(2131747364, "P2PContacts") : on6.a0(null, null, 2131747363, Integer.valueOf(i5)) : i5 != 0 ? on6.a0(null, null, 2131747362, Integer.valueOf(i5), Integer.valueOf(i4)) : on6.a0(null, null, 2131747361, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? on6.M0(2131748707, null) : (bool == null || !bool.booleanValue()) ? on6.M0(2131748711, null) : on6.M0(2131746453, null);
                    }
                    return on6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748706 : 2131748710 : 2131746452, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return on6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748705 : 2131748709 : 2131746451, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return on6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748704 : 2131748708 : 2131746450, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? on6.M0(2131747359, str) : on6.a0(str, str, 2131747358, Integer.valueOf(i5));
        }
        int i9 = 2131748700;
        int i10 = 2131748701;
        if (i != 12) {
            return i5 == 0 ? on6.M0(2131748701, null) : on6.a0(null, null, 2131748700, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746371;
            }
            return on6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746370;
        }
        return on6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            qm qmVar = new qm(cm.M(18.0f), cm.M(18.0f), q09.d().f);
            qmVar.setBounds(0, 0, cm.M(18.0f), cm.M(18.0f));
            this.g0.setSpan(new ImageSpan(qmVar, 2), 0, this.g0.length(), 17);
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
                i39 i39Var = this.a;
                if (i39Var != null) {
                    if (z) {
                        i39Var.i(this.emailLoginRow);
                    } else {
                        i39Var.s(i);
                    }
                }
            }
        }
        i39 i39Var2 = this.a;
        if (i39Var2 != null) {
            i39Var2.g(this.passwordRow);
        }
    }

    public final void K0(Context context, View view, int i) {
        String str;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().t0 >= 0) {
                    presentFragment(new q80());
                    return;
                }
                return;
            }
            if (i == this.blockedRow) {
                presentFragment(new m39());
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
                    String M0 = on6.M0(2131751553, "DeleteAccountTitle");
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    String[] strArr = {on6.G(1, "Months", new Object[0]), on6.G(3, "Months", new Object[0]), on6.G(6, "Months", new Object[0]), on6.G(12, "Months", new Object[0]), on6.G(18, "Months", new Object[0]), on6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        ji9 ji9Var = new ji9(getParentActivity(), null);
                        float f2 = f;
                        ji9Var.setPadding(cm.M(f), 0, cm.M(f2), 0);
                        ji9Var.setTag(Integer.valueOf(i3));
                        ji9Var.a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                        ji9Var.b(strArr[i3], b2 == i3);
                        linearLayout.addView(ji9Var);
                        ji9Var.setOnClickListener(new k36(this, alertDialog$Builder, b));
                        i3++;
                        f = f2;
                    }
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    showDialog(eeVar);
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
                    a5c a5cVar = new a5c();
                    a5cVar.a |= 256;
                    a5cVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    a5cVar.c = i4;
                    valueOf.setSpan(new b5c(a5cVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.V = valueOf;
                eeVar2.X = on6.M0(2131751160, null);
                alertDialog$Builder2.j(on6.M0(2131752523, null), new g39(this, b2));
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                TL_account.Password password2 = this.d;
                if (password2 != null) {
                    if (!TwoStepVerificationActivity.i0(password2, false)) {
                        ek.u0(getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                    }
                    TL_account.Password password3 = this.d;
                    if (!password3.has_password) {
                        presentFragment(new mqc(TextUtils.isEmpty(password3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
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
                if (Build.VERSION.SDK_INT < 28 || !g31.i) {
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
                presentFragment(PasscodeActivity.u0());
                return;
            }
            if (i == this.secretWebpageRow) {
                if (getMessagesController().E2 == 1) {
                    getMessagesController().E2 = 0;
                } else {
                    getMessagesController().E2 = 1;
                }
                ep7.e1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                if (view instanceof f3c) {
                    ((f3c) view).setChecked(getMessagesController().E2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = on6.M0(2131743814, "SyncContactsDeleteTitle");
                    ee eeVar3 = alertDialog$Builder3.a;
                    eeVar3.V = M02;
                    eeVar3.X = cm.V2(on6.M0(2131743815, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(on6.M0(2131752564, "Cancel"), null);
                    alertDialog$Builder3.j(on6.M0(2131751557, "Delete"), new g39(this, r8));
                    showDialog(eeVar3);
                    TextView textView = (TextView) eeVar3.d(-1);
                    if (textView != null) {
                        m7c.X(textView, j6c.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                f3c f3cVar = (f3c) view;
                if (!this.Z) {
                    this.Z = true;
                    f3cVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = on6.M0(2131743929, "SuggestContactsTitle");
                ee eeVar4 = alertDialog$Builder4.a;
                eeVar4.V = M03;
                eeVar4.X = on6.M0(2131743931, "SuggestContactsAlert");
                alertDialog$Builder4.j(on6.M0(2131747988, "MuteDisable"), new kk8(this, f3cVar, b4));
                alertDialog$Builder4.g(on6.M0(2131752564, "Cancel"), null);
                showDialog(eeVar4);
                TextView textView2 = (TextView) eeVar4.d(-1);
                if (textView2 != null) {
                    m7c.X(textView2, j6c.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.a0;
                this.a0 = z;
                ((f3c) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.X;
                this.X = z2;
                if (view instanceof f3c) {
                    ((f3c) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                ek.p0(getParentActivity(), this.currentAccount, new f39(this, b3), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.K) {
                    presentFragment(new lg8(5, 0L, "", "", (String) null, (String) null, (String) null, (TL_account.authorizationForm) null, (TL_account.Password) null));
                    return;
                } else {
                    if (i == this.L) {
                        presentFragment(new uq0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = on6.M0(2131746402, "PrivacyPaymentsClearAlertTitle");
            ee eeVar5 = alertDialog$Builder5.a;
            eeVar5.V = M04;
            eeVar5.X = on6.M0(2131746403, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? on6.M0(2131746454, "PrivacyClearShipping") : on6.M0(2131746455, "PrivacyClearPayment");
                this.d0[i5] = true;
                gk2 gk2Var = new gk2(getParentActivity(), 1, 21, false, null);
                gk2Var.setTag(Integer.valueOf(i5));
                gk2Var.setBackgroundDrawable(j6c.K0(false));
                gk2Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                linearLayout2.addView(gk2Var, zdf.o(-1, 50));
                gk2Var.e(M05, null, true, false, false);
                gk2Var.setTextColor(j6c.v0(null, j6c.d5, false));
                gk2Var.setOnClickListener(new b19(this, r8));
                i5++;
            }
            alertDialog$Builder5.j(on6.M0(2131752058, "ClearButton"), new g39(this, b3));
            alertDialog$Builder5.g(on6.M0(2131752564, "Cancel"), null);
            showDialog(eeVar5);
            showDialog(eeVar5);
            TextView textView3 = (TextView) eeVar5.d(-1);
            if (textView3 != null) {
                m7c.X(textView3, j6c.k7, null);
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
        getConnectionsManager().sendRequest(new TL_account.getPassword(), new ic5(this, (byte) 22), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().q4.J.f && Build.VERSION.SDK_INT >= 28 && g31.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        TL_account.Password password = this.d;
        if (password == null ? !hwa.i1 : password.login_email_pattern == null) {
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
            if (hwa.i1 != z2) {
                hwa.i1 = z2;
                hwa.x();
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
        if (!getMessagesController().N3() || getUserConfig().p()) {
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
        if (getMessagesController().q4.V0.f || getUserConfig().p()) {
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
        i39 i39Var = this.a;
        if (i39Var == null || !z) {
            return;
        }
        i39Var.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131746379, null));
        Object[] objArr = 0;
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 0));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new i39(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new zs((byte) 13, i, objArr == true ? 1 : 0));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        byte b = 19;
        this.b.setOnItemClickListener(new k0(this, context, b));
        tq0.c(getParentActivity(), this.currentAccount, new hi7(this, b));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        i39 i39Var;
        if (i == v18.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
            if (globalPrivacySettings != null) {
                this.a0 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                this.b0 = globalPrivacySettings.new_noncontact_peers_require_premium;
                this.c0 = (globalPrivacySettings.flags & 32) != 0;
            }
            i39 i39Var2 = this.a;
            if (i39Var2 != null) {
                i39Var2.f();
            }
        } else if (i == v18.i0) {
            this.a.g(this.blockedRow);
        } else if (i == v18.s0) {
            if (objArr.length > 0) {
                this.d = (TL_account.Password) objArr[0];
                i39 i39Var3 = this.a;
                if (i39Var3 != null) {
                    i39Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i != v18.x5 || (i39Var = this.a) == null) {
            return;
        }
        i39Var.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{z4c.class, qq5.class, f3c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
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
        getConnectionsManager().sendRequestTyped(new TL_account.getPasskeys(), new tc(b), new zx8(this, (byte) 4));
        getNotificationCenter().b(this, v18.m0);
        getNotificationCenter().b(this, v18.i0);
        getNotificationCenter().b(this, v18.s0);
        getNotificationCenter().b(this, v18.x5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new g39(this, (byte) 2);
        sessionsActivity.w0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new g39(this, (byte) 3);
        sessionsActivity2.w0(false);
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
        getNotificationCenter().n(this, v18.m0);
        getNotificationCenter().n(this, v18.i0);
        getNotificationCenter().n(this, v18.s0);
        getNotificationCenter().n(this, v18.x5);
        boolean z2 = true;
        byte b = 0;
        if (this.W != this.X) {
            ztc userConfig = getUserConfig();
            boolean z3 = this.X;
            userConfig.Y = z3;
            if (z3 && gz2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), on6.M0(2131743817, "SyncContactsAdded"), 0).show();
                }
            }
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.Z;
        if (z4 != this.Y) {
            if (!z4) {
                getMediaDataController().H();
            }
            getUserConfig().Z = this.Z;
            TLRPC.TL_contacts_toggleTopPeers tL_contacts_toggleTopPeers = new TLRPC.TL_contacts_toggleTopPeers();
            tL_contacts_toggleTopPeers.enabled = this.Z;
            getConnectionsManager().sendRequest(tL_contacts_toggleTopPeers, new hi2(b));
            z = true;
        }
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        if (globalPrivacySettings != null) {
            boolean z5 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.a0;
            if (z5 != z6) {
                globalPrivacySettings.archive_and_mute_new_noncontact_peers = z6;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings2 = getContactsController().b0;
                setglobalprivacysettings.settings = globalPrivacySettings2;
                if (globalPrivacySettings2 == null) {
                    globalPrivacySettings2 = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings2;
                }
                globalPrivacySettings2.archive_and_mute_new_noncontact_peers = this.a0;
                getConnectionsManager().sendRequest(setglobalprivacysettings, new hi2(b));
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
        i39 i39Var = this.a;
        if (i39Var != null) {
            i39Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
