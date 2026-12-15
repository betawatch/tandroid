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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements kv7 {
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
    public jw8 a;
    public final boolean[] a0;
    private int autoDeleteMesages;
    public ag9 b;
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
        ArrayList v = by2.r(k5Var.a).v(i);
        int i3 = k5Var.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = by2.r(i3).Y;
        if (v == null || v.size() == 0) {
            return i == 3 ? fi6.M0(2131747393, null) : fi6.M0(2131748734, null);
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
                    TLRPC.Chat M0 = ij7.s1(i3).M0(tL_privacyValueAllowChatParticipants.chats.get(i7));
                    if (M0 != null) {
                        i4 += M0.participants_count;
                    }
                }
            } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    TLRPC.Chat M02 = ij7.s1(i3).M0(tL_privacyValueDisallowChatParticipants.chats.get(i8));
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
            return fi6.M0(2131746404, null);
        }
        if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_premium_gifts) {
            return fi6.M0(2131746405, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : fi6.M0(2131746403, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? fi6.M0(2131747393, null) : fi6.a0(null, null, 2131747392, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? fi6.M0(2131748732, null) : (bool == null || !bool.booleanValue()) ? fi6.M0(2131748734, null) : fi6.M0(2131746403, null);
                    }
                    return fi6.a0(null, null, z ? 2131748731 : 2131748733, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? fi6.M0(2131747400, "P2PContacts") : fi6.a0(null, null, 2131747399, Integer.valueOf(i5)) : i5 != 0 ? fi6.a0(null, null, 2131747398, Integer.valueOf(i5), Integer.valueOf(i4)) : fi6.a0(null, null, 2131747397, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? fi6.M0(2131748743, null) : (bool == null || !bool.booleanValue()) ? fi6.M0(2131748747, null) : fi6.M0(2131746489, null);
                    }
                    return fi6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748742 : 2131748746 : 2131746488, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return fi6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748741 : 2131748745 : 2131746487, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return fi6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748740 : 2131748744 : 2131746486, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? fi6.M0(2131747395, str) : fi6.a0(str, str, 2131747394, Integer.valueOf(i5));
        }
        int i9 = 2131748736;
        int i10 = 2131748737;
        if (i != 12) {
            return i5 == 0 ? fi6.M0(2131748737, null) : fi6.a0(null, null, 2131748736, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746407;
            }
            return fi6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746406;
        }
        return fi6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder A0(String str) {
        if (this.d0 == null) {
            this.d0 = new SpannableString("★");
            pm pmVar = new pm(bm.M(18.0f), bm.M(18.0f), st8.d().f);
            pmVar.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            this.d0.setSpan(new ImageSpan(pmVar, 2), 0, this.d0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.d0);
    }

    public final void C0() {
        TwoStepVerificationActivity.g0(this.d);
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
                jw8 jw8Var = this.a;
                if (jw8Var != null) {
                    if (z) {
                        jw8Var.i(this.emailLoginRow);
                    } else {
                        jw8Var.s(i);
                    }
                }
            }
        }
        jw8 jw8Var2 = this.a;
        if (jw8Var2 != null) {
            jw8Var2.g(this.passwordRow);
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
                presentFragment(new nw8());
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
                    String M0 = fi6.M0(2131751553, "DeleteAccountTitle");
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    String[] strArr = {fi6.G(1, "Months", new Object[0]), fi6.G(3, "Months", new Object[0]), fi6.G(6, "Months", new Object[0]), fi6.G(12, "Months", new Object[0]), fi6.G(18, "Months", new Object[0]), fi6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        ib9 ib9Var = new ib9(getParentActivity(), null);
                        float f2 = f;
                        ib9Var.setPadding(bm.M(f), 0, bm.M(f2), 0);
                        ib9Var.setTag(Integer.valueOf(i3));
                        ib9Var.a(vxb.v0(null, vxb.a7, false), vxb.v0(null, vxb.y5, false));
                        ib9Var.b(strArr[i3], b2 == i3);
                        linearLayout.addView(ib9Var);
                        ib9Var.setOnClickListener(new cy5(this, alertDialog$Builder, b));
                        i3++;
                        f = f2;
                    }
                    alertDialog$Builder.g(fi6.M0(2131752564, null), null);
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
                    owb owbVar = new owb();
                    owbVar.a |= 256;
                    owbVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    owbVar.c = i4;
                    valueOf.setSpan(new pwb(owbVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = valueOf;
                deVar2.U = fi6.M0(2131751160, null);
                alertDialog$Builder2.j(fi6.M0(2131752523, null), new iw8(this, b2));
                alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                TL_account.Password password2 = this.d;
                if (password2 != null) {
                    if (!TwoStepVerificationActivity.c0(password2, false)) {
                        dk.u0(getParentActivity(), fi6.M0(2131743378, "UpdateAppAlert"), true);
                    }
                    TL_account.Password password3 = this.d;
                    if (!password3.has_password) {
                        presentFragment(new mhc(TextUtils.isEmpty(password3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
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
                if (Build.VERSION.SDK_INT < 28 || !o21.i) {
                    return;
                }
                ArrayList arrayList = this.e;
                if (arrayList == null || arrayList.size() <= 0) {
                    PasskeysActivity.g0(this.currentAccount, this.resourceProvider, context, true);
                    return;
                } else {
                    presentFragment(new PasskeysActivity(this.e));
                    return;
                }
            }
            if (i == this.passcodeRow) {
                presentFragment(PasscodeActivity.o0());
                return;
            }
            if (i == this.secretWebpageRow) {
                if (getMessagesController().B2 == 1) {
                    getMessagesController().B2 = 0;
                } else {
                    getMessagesController().B2 = 1;
                }
                ij7.e1().edit().putInt("secretWebpage2", getMessagesController().B2).commit();
                if (view instanceof tub) {
                    ((tub) view).setChecked(getMessagesController().B2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = fi6.M0(2131743850, "SyncContactsDeleteTitle");
                    de deVar3 = alertDialog$Builder3.a;
                    deVar3.S = M02;
                    deVar3.U = bm.V2(fi6.M0(2131743851, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(fi6.M0(2131752564, "Cancel"), null);
                    alertDialog$Builder3.j(fi6.M0(2131751557, "Delete"), new iw8(this, r8));
                    showDialog(deVar3);
                    TextView textView = (TextView) deVar3.d(-1);
                    if (textView != null) {
                        xyb.X(textView, vxb.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                tub tubVar = (tub) view;
                if (!this.W) {
                    this.W = true;
                    tubVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = fi6.M0(2131743965, "SuggestContactsTitle");
                de deVar4 = alertDialog$Builder4.a;
                deVar4.S = M03;
                deVar4.U = fi6.M0(2131743967, "SuggestContactsAlert");
                alertDialog$Builder4.j(fi6.M0(2131748024, "MuteDisable"), new me8((Object) this, (Object) tubVar, (byte) 13));
                alertDialog$Builder4.g(fi6.M0(2131752564, "Cancel"), null);
                showDialog(deVar4);
                TextView textView2 = (TextView) deVar4.d(-1);
                if (textView2 != null) {
                    xyb.X(textView2, vxb.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.X;
                this.X = z;
                ((tub) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.U;
                this.U = z2;
                if (view instanceof tub) {
                    ((tub) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                dk.p0(getParentActivity(), this.currentAccount, new hw8(this, b3), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.H) {
                    presentFragment(new o98(5, 0L, "", "", (String) null, (String) null, (String) null, (TL_account.authorizationForm) null, (TL_account.Password) null));
                    return;
                } else {
                    if (i == this.I) {
                        presentFragment(new eq0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = fi6.M0(2131746438, "PrivacyPaymentsClearAlertTitle");
            de deVar5 = alertDialog$Builder5.a;
            deVar5.S = M04;
            deVar5.U = fi6.M0(2131746439, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? fi6.M0(2131746490, "PrivacyClearShipping") : fi6.M0(2131746491, "PrivacyClearPayment");
                this.a0[i5] = true;
                dj2 dj2Var = new dj2(getParentActivity(), 1, 21, false, null);
                dj2Var.setTag(Integer.valueOf(i5));
                dj2Var.setBackgroundDrawable(vxb.K0(false));
                dj2Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                linearLayout2.addView(dj2Var, x2f.o(-1, 50));
                dj2Var.e(M05, null, true, false, false);
                dj2Var.setTextColor(vxb.v0(null, vxb.d5, false));
                dj2Var.setOnClickListener(new mu8(this, b2));
                i5++;
            }
            alertDialog$Builder5.j(fi6.M0(2131752058, "ClearButton"), new iw8(this, b3));
            alertDialog$Builder5.g(fi6.M0(2131752564, "Cancel"), null);
            showDialog(deVar5);
            showDialog(deVar5);
            TextView textView3 = (TextView) deVar5.d(-1);
            if (textView3 != null) {
                xyb.X(textView3, vxb.k7, null);
            }
        }
    }

    public final void E0() {
        if (this.a != null) {
            int j0 = this.c0.j0();
            if (this.webSessionsRow >= 0 || j0 <= 0) {
                return;
            }
            G0(true);
        }
    }

    public final void F0() {
        getConnectionsManager().sendRequest(new TL_account.getPassword(), new p75(this, (byte) 22), 10);
    }

    public final void G0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.P = 4;
        this.passcodeRow = 3;
        if (getMessagesController().n4.I.f && Build.VERSION.SDK_INT >= 28 && o21.i) {
            int i2 = this.P;
            this.P = i2 + 1;
            this.passkeysRow = i2;
        }
        TL_account.Password password = this.d;
        if (password == null ? !doa.i1 : password.login_email_pattern == null) {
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
            if (doa.i1 != z2) {
                doa.i1 = z2;
                doa.x();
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
        if (!getMessagesController().N3() || getUserConfig().p()) {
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
        if (getMessagesController().n4.U0.f || getUserConfig().p()) {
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
        if (sessionsActivity == null || sessionsActivity.j0() <= 0) {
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
        jw8 jw8Var = this.a;
        if (jw8Var == null || !z) {
            return;
        }
        jw8Var.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.C6));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fi6.M0(2131746415, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 29));
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new jw8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.b = ag9Var;
        ag9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ys((byte) 13, i, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        byte b = 19;
        this.b.setOnItemClickListener(new l0(this, context, b));
        dq0.c(getParentActivity(), this.currentAccount, new lc7(this, b));
        return this.fragmentView;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jw8 jw8Var;
        if (i == ov7.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
            if (globalPrivacySettings != null) {
                this.X = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                this.Y = globalPrivacySettings.new_noncontact_peers_require_premium;
                this.Z = (globalPrivacySettings.flags & 32) != 0;
            }
            jw8 jw8Var2 = this.a;
            if (jw8Var2 != null) {
                jw8Var2.f();
            }
        } else if (i == ov7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == ov7.s0) {
            if (objArr.length > 0) {
                this.d = (TL_account.Password) objArr[0];
                jw8 jw8Var3 = this.a;
                if (jw8Var3 != null) {
                    jw8Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                F0();
                G0(true);
            }
        }
        if (i != ov7.x5 || (jw8Var = this.a) == null) {
            return;
        }
        jw8Var.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 16, new Class[]{nwb.class, tl5.class, tub.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.G6));
        arrayList.add(new zyb(this.b, 0, new Class[]{tub.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, vxb.H6));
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
        getConnectionsManager().sendRequestTyped(new TL_account.getPasskeys(), new tc(b), new cr8(this, (byte) 4));
        getNotificationCenter().b(this, ov7.m0);
        getNotificationCenter().b(this, ov7.i0);
        getNotificationCenter().b(this, ov7.s0);
        getNotificationCenter().b(this, ov7.x5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.b0 = sessionsActivity;
        sessionsActivity.Y = new iw8(this, (byte) 2);
        sessionsActivity.q0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.c0 = sessionsActivity2;
        sessionsActivity2.Y = new iw8(this, (byte) 3);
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
        getNotificationCenter().n(this, ov7.m0);
        getNotificationCenter().n(this, ov7.i0);
        getNotificationCenter().n(this, ov7.s0);
        getNotificationCenter().n(this, ov7.x5);
        boolean z2 = true;
        byte b = 0;
        if (this.T != this.U) {
            wkc userConfig = getUserConfig();
            boolean z3 = this.U;
            userConfig.V = z3;
            if (z3 && by2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), fi6.M0(2131743853, "SyncContactsAdded"), 0).show();
                }
            }
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.W;
        if (z4 != this.V) {
            if (!z4) {
                getMediaDataController().H();
            }
            getUserConfig().W = this.W;
            TLRPC.TL_contacts_toggleTopPeers tL_contacts_toggleTopPeers = new TLRPC.TL_contacts_toggleTopPeers();
            tL_contacts_toggleTopPeers.enabled = this.W;
            getConnectionsManager().sendRequest(tL_contacts_toggleTopPeers, new eh2(b));
            z = true;
        }
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        if (globalPrivacySettings != null) {
            boolean z5 = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.X;
            if (z5 != z6) {
                globalPrivacySettings.archive_and_mute_new_noncontact_peers = z6;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
                TLRPC.GlobalPrivacySettings globalPrivacySettings2 = getContactsController().Y;
                setglobalprivacysettings.settings = globalPrivacySettings2;
                if (globalPrivacySettings2 == null) {
                    globalPrivacySettings2 = new TLRPC.TL_globalPrivacySettings();
                    setglobalprivacysettings.settings = globalPrivacySettings2;
                }
                globalPrivacySettings2.archive_and_mute_new_noncontact_peers = this.X;
                getConnectionsManager().sendRequest(setglobalprivacysettings, new eh2(b));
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
        jw8 jw8Var = this.a;
        if (jw8Var != null) {
            jw8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
