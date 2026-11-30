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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements ap7 {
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
    public yp8 a;
    public final boolean[] a0;
    private int autoDeleteMesages;
    public l99 b;
    public SessionsActivity b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public hd c;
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

    public static String z0(k5 k5Var, int i) {
        String str;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        ArrayList v = uv2.r(k5Var.a).v(i);
        int i3 = k5Var.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = uv2.r(i3).Y;
        if (v == null || v.size() == 0) {
            return i == 3 ? sc6.M0(2131747470, null) : sc6.M0(2131748762, null);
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
                    TLRPC.Chat M0 = ce7.s1(i3).M0(tL_privacyValueAllowChatParticipants.chats.get(i7));
                    if (M0 != null) {
                        i4 += M0.participants_count;
                    }
                }
            } else if (privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants) {
                TLRPC.TL_privacyValueDisallowChatParticipants tL_privacyValueDisallowChatParticipants = (TLRPC.TL_privacyValueDisallowChatParticipants) privacyRule;
                int size2 = tL_privacyValueDisallowChatParticipants.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    TLRPC.Chat M02 = ce7.s1(i3).M0(tL_privacyValueDisallowChatParticipants.chats.get(i8));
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
            return sc6.M0(2131746481, null);
        }
        if (i == 12 && globalPrivacySettings != null && (disallowedGiftsSettings = globalPrivacySettings.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_premium_gifts) {
            return sc6.M0(2131746482, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : sc6.M0(2131746480, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? sc6.M0(2131747470, null) : sc6.a0(null, null, 2131747469, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? sc6.M0(2131748760, null) : (bool == null || !bool.booleanValue()) ? sc6.M0(2131748762, null) : sc6.M0(2131746480, null);
                    }
                    return sc6.a0(null, null, z ? 2131748759 : 2131748761, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? sc6.M0(2131747477, "P2PContacts") : sc6.a0(null, null, 2131747476, Integer.valueOf(i5)) : i5 != 0 ? sc6.a0(null, null, 2131747475, Integer.valueOf(i5), Integer.valueOf(i4)) : sc6.a0(null, null, 2131747474, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? sc6.M0(2131748771, null) : (bool == null || !bool.booleanValue()) ? sc6.M0(2131748775, null) : sc6.M0(2131746566, null);
                    }
                    return sc6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748770 : 2131748774 : 2131746565, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return sc6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748769 : 2131748773 : 2131746564, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return sc6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748768 : 2131748772 : 2131746563, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? sc6.M0(2131747472, str) : sc6.a0(str, str, 2131747471, Integer.valueOf(i5));
        }
        int i9 = 2131748764;
        int i10 = 2131748765;
        if (i != 12) {
            return i5 == 0 ? sc6.M0(2131748765, null) : sc6.a0(null, null, 2131748764, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746484;
            }
            return sc6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746483;
        }
        return sc6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final void A0() {
        TwoStepVerificationActivity.d0(this.d);
        if (!getUserConfig().Y && this.d.has_secure_values) {
            getUserConfig().Y = true;
            getUserConfig().u(false);
            E0(true);
            return;
        }
        TL_account.Password password = this.d;
        if (password != null) {
            int i = this.emailLoginRow;
            String str = password.login_email_pattern;
            boolean z = str != null && i == -1;
            boolean z2 = str == null && i != -1;
            if (z || z2) {
                E0(false);
                yp8 yp8Var = this.a;
                if (yp8Var != null) {
                    if (z) {
                        yp8Var.i(this.emailLoginRow);
                    } else {
                        yp8Var.s(i);
                    }
                }
            }
        }
        yp8 yp8Var2 = this.a;
        if (yp8Var2 != null) {
            yp8Var2.g(this.passwordRow);
        }
    }

    public final void B0(Context context, View view, int i) {
        String str;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().q0 >= 0) {
                    presentFragment(new w60());
                    return;
                }
                return;
            }
            if (i == this.blockedRow) {
                presentFragment(new bq8());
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
            byte b = 4;
            byte b2 = 0;
            if (i == this.deleteAccountRow) {
                if (getParentActivity() != null) {
                    int i2 = getContactsController().I;
                    if (i2 <= 31) {
                        b = 0;
                    } else if (i2 <= 93) {
                        b = 1;
                    } else if (i2 <= 182) {
                        b = 2;
                    } else if (i2 != 548) {
                        b = i2 == 730 ? (byte) 5 : (byte) 3;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = sc6.M0(2131751551, "DeleteAccountTitle");
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    String[] strArr = {sc6.G(1, "Months", new Object[0]), sc6.G(3, "Months", new Object[0]), sc6.G(6, "Months", new Object[0]), sc6.G(12, "Months", new Object[0]), sc6.G(18, "Months", new Object[0]), sc6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        r49 r49Var = new r49(getParentActivity(), null);
                        r49Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        r49Var.setTag(Integer.valueOf(i3));
                        r49Var.a(pqb.w0(null, pqb.g7, false), pqb.w0(null, pqb.E5, false));
                        r49Var.b(strArr[i3], b == i3);
                        linearLayout.addView(r49Var);
                        r49Var.setOnClickListener(new vw5(this, alertDialog$Builder, (byte) 25));
                        i3++;
                    }
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    showDialog(hdVar);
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
            byte b3 = 11;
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
                    hpb hpbVar = new hpb();
                    hpbVar.a |= 256;
                    hpbVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    hpbVar.c = i4;
                    valueOf.setSpan(new ipb(hpbVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = valueOf;
                hdVar2.U = sc6.M0(2131751158, null);
                alertDialog$Builder2.j(sc6.M0(2131752521, null), new vp8(this, b));
                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                TL_account.Password password2 = this.d;
                if (password2 != null) {
                    if (!TwoStepVerificationActivity.Z(password2, false)) {
                        ij.u0(getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                    }
                    TL_account.Password password3 = this.d;
                    if (!password3.has_password) {
                        presentFragment(new gac(TextUtils.isEmpty(password3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
                        return;
                    }
                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    twoStepVerificationActivity.J = this.d;
                    twoStepVerificationActivity.K = false;
                    presentFragment(twoStepVerificationActivity);
                    return;
                }
                return;
            }
            if (i == this.passkeysRow) {
                if (Build.VERSION.SDK_INT < 28 || !g11.i) {
                    return;
                }
                ArrayList arrayList = this.e;
                if (arrayList == null || arrayList.size() <= 0) {
                    PasskeysActivity.d0(this.currentAccount, this.resourceProvider, context, true);
                    return;
                } else {
                    presentFragment(new PasskeysActivity(this.e));
                    return;
                }
            }
            if (i == this.passcodeRow) {
                presentFragment(PasscodeActivity.l0());
                return;
            }
            if (i == this.secretWebpageRow) {
                if (getMessagesController().z2 == 1) {
                    getMessagesController().z2 = 0;
                } else {
                    getMessagesController().z2 = 1;
                }
                ce7.e1().edit().putInt("secretWebpage2", getMessagesController().z2).commit();
                if (view instanceof lnb) {
                    ((lnb) view).setChecked(getMessagesController().z2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = sc6.M0(2131743939, "SyncContactsDeleteTitle");
                    hd hdVar3 = alertDialog$Builder3.a;
                    hdVar3.S = M02;
                    hdVar3.U = gl.T2(sc6.M0(2131743940, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(sc6.M0(2131752562, "Cancel"), null);
                    alertDialog$Builder3.j(sc6.M0(2131751555, "Delete"), new vp8(this, r7));
                    showDialog(hdVar3);
                    TextView textView = (TextView) hdVar3.c(-1);
                    if (textView != null) {
                        nrb.X(textView, pqb.q7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                lnb lnbVar = (lnb) view;
                if (!this.W) {
                    this.W = true;
                    lnbVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = sc6.M0(2131744054, "SuggestContactsTitle");
                hd hdVar4 = alertDialog$Builder4.a;
                hdVar4.S = M03;
                hdVar4.U = sc6.M0(2131744056, "SuggestContactsAlert");
                alertDialog$Builder4.j(sc6.M0(2131748059, "MuteDisable"), new ka8(this, lnbVar, b3));
                alertDialog$Builder4.g(sc6.M0(2131752562, "Cancel"), null);
                showDialog(hdVar4);
                TextView textView2 = (TextView) hdVar4.c(-1);
                if (textView2 != null) {
                    nrb.X(textView2, pqb.q7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.X;
                this.X = z;
                ((lnb) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.U;
                this.U = z2;
                if (view instanceof lnb) {
                    ((lnb) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                ij.p0(getParentActivity(), this.currentAccount, new tp8(this, b2), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.H) {
                    presentFragment(new z28(5, 0L, "", "", (String) null, (String) null, (String) null, (TL_account.authorizationForm) null, (TL_account.Password) null));
                    return;
                } else {
                    if (i == this.I) {
                        presentFragment(new vo0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = sc6.M0(2131746515, "PrivacyPaymentsClearAlertTitle");
            hd hdVar5 = alertDialog$Builder5.a;
            hdVar5.S = M04;
            hdVar5.U = sc6.M0(2131746516, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? sc6.M0(2131746567, "PrivacyClearShipping") : sc6.M0(2131746568, "PrivacyClearPayment");
                this.a0[i5] = true;
                bh2 bh2Var = new bh2(getParentActivity(), 1, 21, false, null);
                bh2Var.setTag(Integer.valueOf(i5));
                bh2Var.setBackgroundDrawable(pqb.L0(false));
                bh2Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                linearLayout2.addView(bh2Var, que.o(-1, 50));
                bh2Var.e(M05, null, true, false, false);
                bh2Var.setTextColor(pqb.w0(null, pqb.j5, false));
                bh2Var.setOnClickListener(new up8(this, b2));
                i5++;
            }
            alertDialog$Builder5.j(sc6.M0(2131752056, "ClearButton"), new vp8(this, b2));
            alertDialog$Builder5.g(sc6.M0(2131752562, "Cancel"), null);
            showDialog(hdVar5);
            showDialog(hdVar5);
            TextView textView3 = (TextView) hdVar5.c(-1);
            if (textView3 != null) {
                nrb.X(textView3, pqb.q7, null);
            }
        }
    }

    public final void C0() {
        if (this.a != null) {
            int g0 = this.c0.g0();
            if (this.webSessionsRow >= 0 || g0 <= 0) {
                return;
            }
            E0(true);
        }
    }

    public final void D0() {
        getConnectionsManager().sendRequest(new TL_account.getPassword(), new t25(this, (byte) 21), 10);
    }

    public final void E0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.P = 4;
        this.passcodeRow = 3;
        if (getMessagesController().l4.G.f && Build.VERSION.SDK_INT >= 28 && g11.i) {
            int i2 = this.P;
            this.P = i2 + 1;
            this.passkeysRow = i2;
        }
        TL_account.Password password = this.d;
        if (password == null ? !kha.i1 : password.login_email_pattern == null) {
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
            if (kha.i1 != z2) {
                kha.i1 = z2;
                kha.x();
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
        if (!getMessagesController().M3() || getUserConfig().p()) {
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
        if (getMessagesController().l4.T0.f || getUserConfig().p()) {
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
        if (sessionsActivity == null || sessionsActivity.g0() <= 0) {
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
        yp8 yp8Var = this.a;
        if (yp8Var == null || !z) {
            return;
        }
        yp8Var.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(sc6.M0(2131746492, null));
        Object[] objArr = 0;
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 0));
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new yp8(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new zr((byte) 13, i, objArr == true ? 1 : 0));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        byte b = 19;
        this.b.setOnItemClickListener(new l0(this, context, b));
        uo0.c(getParentActivity(), this.currentAccount, new sj7(this, b));
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yp8 yp8Var;
        if (i == ep7.k0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
            if (globalPrivacySettings != null) {
                this.X = globalPrivacySettings.archive_and_mute_new_noncontact_peers;
                this.Y = globalPrivacySettings.new_noncontact_peers_require_premium;
                this.Z = (globalPrivacySettings.flags & 32) != 0;
            }
            yp8 yp8Var2 = this.a;
            if (yp8Var2 != null) {
                yp8Var2.f();
            }
        } else if (i == ep7.g0) {
            this.a.g(this.blockedRow);
        } else if (i == ep7.q0) {
            if (objArr.length > 0) {
                this.d = (TL_account.Password) objArr[0];
                yp8 yp8Var3 = this.a;
                if (yp8Var3 != null) {
                    yp8Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                D0();
                E0(true);
            }
        }
        if (i != ep7.v5 || (yp8Var = this.a) == null) {
            return;
        }
        yp8Var.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 16, new Class[]{gpb.class, kg5.class, lnb.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.b, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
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
        E0(true);
        D0();
        byte b2 = 2;
        getConnectionsManager().sendRequestTyped(new TL_account.getPasskeys(), new hc(b), new jl8(this, b2));
        getNotificationCenter().b(this, ep7.k0);
        getNotificationCenter().b(this, ep7.g0);
        getNotificationCenter().b(this, ep7.q0);
        getNotificationCenter().b(this, ep7.v5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.b0 = sessionsActivity;
        sessionsActivity.Y = new vp8(this, b2);
        sessionsActivity.n0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.c0 = sessionsActivity2;
        sessionsActivity2.Y = new vp8(this, (byte) 3);
        sessionsActivity2.n0(false);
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
        getNotificationCenter().n(this, ep7.k0);
        getNotificationCenter().n(this, ep7.g0);
        getNotificationCenter().n(this, ep7.q0);
        getNotificationCenter().n(this, ep7.v5);
        boolean z2 = true;
        byte b = 0;
        if (this.T != this.U) {
            pdc userConfig = getUserConfig();
            boolean z3 = this.U;
            userConfig.V = z3;
            if (z3 && uv2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), sc6.M0(2131743942, "SyncContactsAdded"), 0).show();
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
            getConnectionsManager().sendRequest(tL_contacts_toggleTopPeers, new gf2(b));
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
                getConnectionsManager().sendRequest(setglobalprivacysettings, new gf2(b));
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
        yp8 yp8Var = this.a;
        if (yp8Var != null) {
            yp8Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final SpannableStringBuilder y0(String str) {
        if (this.d0 == null) {
            this.d0 = new SpannableString("★");
            ul ulVar = new ul(gl.M(18.0f), gl.M(18.0f), en8.d().f);
            ulVar.setBounds(0, 0, gl.M(18.0f), gl.M(18.0f));
            this.d0.setSpan(new ImageSpan(ulVar, 2), 0, this.d0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.d0);
    }
}
