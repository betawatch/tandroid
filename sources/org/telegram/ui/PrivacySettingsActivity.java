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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements ss7 {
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
    public st a;
    public boolean a0;
    private int autoDeleteMesages;
    public rb9 b;
    public boolean b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public bf c;
    public boolean c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public led d;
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

    public static String I0(l5 l5Var, int i) {
        String str;
        int i2;
        ivb ivbVar;
        ivb ivbVar2;
        ArrayList v = uv2.r(l5Var.a).v(i);
        int i3 = l5Var.a;
        qyb qybVar = uv2.r(i3).b0;
        if (v == null || v.size() == 0) {
            return i == 3 ? rf6.M0(2131747283, null) : rf6.M0(2131748652, null);
        }
        char c = 65535;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        Boolean bool = null;
        for (int i6 = 0; i6 < v.size(); i6++) {
            ypc ypcVar = (ypc) v.get(i6);
            if (ypcVar instanceof bqc) {
                bqc bqcVar = (bqc) ypcVar;
                int size = bqcVar.chats.size();
                for (int i7 = 0; i7 < size; i7++) {
                    iqb O0 = gg7.w1(i3).O0(bqcVar.chats.get(i7));
                    if (O0 != null) {
                        i4 += O0.participants_count;
                    }
                }
            } else if (ypcVar instanceof iqc) {
                iqc iqcVar = (iqc) ypcVar;
                int size2 = iqcVar.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    iqb O02 = gg7.w1(i3).O0(iqcVar.chats.get(i8));
                    if (O02 != null) {
                        i5 += O02.participants_count;
                    }
                }
            } else if (ypcVar instanceof fqc) {
                i4 += ((fqc) ypcVar).users.size();
            } else if (ypcVar instanceof kqc) {
                i5 += ((kqc) ypcVar).users.size();
            } else if (ypcVar instanceof eqc) {
                z = true;
            } else if (ypcVar instanceof aqc) {
                bool = Boolean.TRUE;
            } else if (ypcVar instanceof hqc) {
                bool = Boolean.FALSE;
            } else if (c == 65535) {
                c = ypcVar instanceof zpc ? (char) 0 : ypcVar instanceof gqc ? (char) 1 : (char) 2;
            }
        }
        if (i == 12 && qybVar != null && (ivbVar2 = qybVar.disallowed_stargifts) != null && ivbVar2.disallow_unique_stargifts && ivbVar2.disallow_unlimited_stargifts && ivbVar2.disallow_limited_stargifts && !ivbVar2.disallow_premium_gifts) {
            return rf6.M0(2131746293, null);
        }
        if (i == 12 && qybVar != null && (ivbVar = qybVar.disallowed_stargifts) != null && ivbVar.disallow_unique_stargifts && ivbVar.disallow_unlimited_stargifts && ivbVar.disallow_limited_stargifts && ivbVar.disallow_premium_gifts) {
            return rf6.M0(2131746294, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : rf6.M0(2131746292, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? rf6.M0(2131747283, null) : rf6.a0(null, null, 2131747282, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? rf6.M0(2131748650, null) : (bool == null || !bool.booleanValue()) ? rf6.M0(2131748652, null) : rf6.M0(2131746292, null);
                    }
                    return rf6.a0(null, null, z ? 2131748649 : 2131748651, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? rf6.M0(2131747290, "P2PContacts") : rf6.a0(null, null, 2131747289, Integer.valueOf(i5)) : i5 != 0 ? rf6.a0(null, null, 2131747288, Integer.valueOf(i5), Integer.valueOf(i4)) : rf6.a0(null, null, 2131747287, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? rf6.M0(2131748661, null) : (bool == null || !bool.booleanValue()) ? rf6.M0(2131748665, null) : rf6.M0(2131746378, null);
                    }
                    return rf6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748660 : 2131748664 : 2131746377, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return rf6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748659 : 2131748663 : 2131746376, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return rf6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748658 : 2131748662 : 2131746375, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? rf6.M0(2131747285, str) : rf6.a0(str, str, 2131747284, Integer.valueOf(i5));
        }
        int i9 = 2131748654;
        int i10 = 2131748655;
        if (i != 12) {
            return i5 == 0 ? rf6.M0(2131748655, null) : rf6.a0(null, null, 2131748654, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746296;
            }
            return rf6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746295;
        }
        return rf6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            dn dnVar = new dn(pm.M(18.0f), pm.M(18.0f), kq8.d().f);
            dnVar.setBounds(0, 0, pm.M(18.0f), pm.M(18.0f));
            this.g0.setSpan(new ImageSpan(dnVar, 2), 0, this.g0.length(), 17);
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
        led ledVar = this.d;
        if (ledVar != null) {
            int i = this.emailLoginRow;
            String str = ledVar.login_email_pattern;
            boolean z = str != null && i == -1;
            boolean z2 = str == null && i != -1;
            if (z || z2) {
                N0(false);
                st stVar = this.a;
                if (stVar != null) {
                    if (z) {
                        stVar.i(this.emailLoginRow);
                    } else {
                        stVar.s(i);
                    }
                }
            }
        }
        st stVar2 = this.a;
        if (stVar2 != null) {
            stVar2.g(this.passwordRow);
        }
    }

    public final void K0(Context context, View view, int i) {
        String str;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().t0 >= 0) {
                    presentFragment(new t80());
                    return;
                }
                return;
            }
            if (i == this.blockedRow) {
                presentFragment(new xs8());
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
            byte b = 4;
            byte b2 = 0;
            if (i == this.deleteAccountRow) {
                if (getParentActivity() != null) {
                    int i2 = getContactsController().L;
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
                    String M0 = rf6.M0(2131751517, "DeleteAccountTitle");
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    String[] strArr = {rf6.G(1, "Months", new Object[0]), rf6.G(3, "Months", new Object[0]), rf6.G(6, "Months", new Object[0]), rf6.G(12, "Months", new Object[0]), rf6.G(18, "Months", new Object[0]), rf6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        i79 i79Var = new i79(getParentActivity(), null);
                        i79Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        i79Var.setTag(Integer.valueOf(i3));
                        i79Var.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                        i79Var.b(strArr[i3], b == i3);
                        linearLayout.addView(i79Var);
                        i79Var.setOnClickListener(new kx5(this, alertDialog$Builder, (byte) 27));
                        i3++;
                    }
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar);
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
                led ledVar = this.d;
                if (ledVar == null || (str = ledVar.login_email_pattern) == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                int indexOf = this.d.login_email_pattern.indexOf(42);
                int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    qte qteVar = new qte();
                    qteVar.a |= 256;
                    qteVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    qteVar.c = i4;
                    valueOf.setSpan(new rte(qteVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = valueOf;
                bfVar2.X = rf6.M0(2131751124, null);
                alertDialog$Builder2.j(rf6.M0(2131752491, null), new vs8(this, b));
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                led ledVar2 = this.d;
                if (ledVar2 != null) {
                    if (!TwoStepVerificationActivity.i0(ledVar2, false)) {
                        sk.u0(getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                    }
                    led ledVar3 = this.d;
                    if (!ledVar3.has_password) {
                        presentFragment(new nef(TextUtils.isEmpty(ledVar3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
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
                if (Build.VERSION.SDK_INT < 28 || !n21.i) {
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
                gg7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                if (view instanceof vre) {
                    ((vre) view).setChecked(getMessagesController().E2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = rf6.M0(2131743707, "SyncContactsDeleteTitle");
                    bf bfVar3 = alertDialog$Builder3.a;
                    bfVar3.V = M02;
                    bfVar3.X = pm.X2(rf6.M0(2131743708, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), null);
                    alertDialog$Builder3.j(rf6.M0(2131751521, "Delete"), new vs8(this, r7));
                    showDialog(bfVar3);
                    TextView textView = (TextView) bfVar3.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                vre vreVar = (vre) view;
                if (!this.Z) {
                    this.Z = true;
                    vreVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = rf6.M0(2131743822, "SuggestContactsTitle");
                bf bfVar4 = alertDialog$Builder4.a;
                bfVar4.V = M03;
                bfVar4.X = rf6.M0(2131743824, "SuggestContactsAlert");
                alertDialog$Builder4.j(rf6.M0(2131747914, "MuteDisable"), new ga8((Object) this, (Object) vreVar, (byte) 16));
                alertDialog$Builder4.g(rf6.M0(2131752532, "Cancel"), null);
                showDialog(bfVar4);
                TextView textView2 = (TextView) bfVar4.d(-1);
                if (textView2 != null) {
                    bwe.X(textView2, ave.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.a0;
                this.a0 = z;
                ((vre) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.X;
                this.X = z2;
                if (view instanceof vre) {
                    ((vre) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                sk.p0(getParentActivity(), this.currentAccount, new us8(this, b2), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.K) {
                    presentFragment(new x68(5, 0L, "", "", (String) null, (String) null, (String) null, (tdd) null, (led) null));
                    return;
                } else {
                    if (i == this.L) {
                        presentFragment(new jq0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = rf6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
            bf bfVar5 = alertDialog$Builder5.a;
            bfVar5.V = M04;
            bfVar5.X = rf6.M0(2131746328, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? rf6.M0(2131746379, "PrivacyClearShipping") : rf6.M0(2131746380, "PrivacyClearPayment");
                this.d0[i5] = true;
                bh2 bh2Var = new bh2(1, 21, null, getParentActivity(), false);
                bh2Var.setTag(Integer.valueOf(i5));
                bh2Var.setBackgroundDrawable(ave.L0(false));
                bh2Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                linearLayout2.addView(bh2Var, g2i.o(-1, 50));
                bh2Var.e(M05, null, true, false, false);
                bh2Var.setTextColor(ave.v0(null, ave.d5, false));
                bh2Var.setOnClickListener(new bo8(this, (byte) 7));
                i5++;
            }
            alertDialog$Builder5.j(rf6.M0(2131752022, "ClearButton"), new vs8(this, b2));
            alertDialog$Builder5.g(rf6.M0(2131752532, "Cancel"), null);
            showDialog(bfVar5);
            showDialog(bfVar5);
            TextView textView3 = (TextView) bfVar5.d(-1);
            if (textView3 != null) {
                bwe.X(textView3, ave.k7, null);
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
        getConnectionsManager().sendRequest(new twd(), new zg5(this, (byte) 19), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.N.f && Build.VERSION.SDK_INT >= 28 && n21.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        led ledVar = this.d;
        if (ledVar == null ? !oia.i1 : ledVar.login_email_pattern == null) {
            this.emailLoginRow = -1;
        } else {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (ledVar != null) {
            boolean z2 = ledVar.login_email_pattern != null;
            if (oia.i1 != z2) {
                oia.i1 = z2;
                oia.z();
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
        if (!getMessagesController().R3() || getUserConfig().p()) {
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
        if (getMessagesController().r4.d1.f || getUserConfig().p()) {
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
        st stVar = this.a;
        if (stVar == null || !z) {
            return;
        }
        stVar.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131746304, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 4));
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new st((byte) 24, context, (Object) this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new nt((byte) 13, i, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 19));
        iq0.c(getParentActivity(), this.currentAccount, new i87(this, (byte) 20));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        st stVar;
        if (i == ws7.m0) {
            qyb qybVar = getContactsController().b0;
            if (qybVar != null) {
                this.a0 = qybVar.archive_and_mute_new_noncontact_peers;
                this.b0 = qybVar.new_noncontact_peers_require_premium;
                this.c0 = (qybVar.flags & 32) != 0;
            }
            st stVar2 = this.a;
            if (stVar2 != null) {
                stVar2.f();
            }
        } else if (i == ws7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == ws7.s0) {
            if (objArr.length > 0) {
                this.d = (led) objArr[0];
                st stVar3 = this.a;
                if (stVar3 != null) {
                    stVar3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i != ws7.B5 || (stVar = this.a) == null) {
            return;
        }
        stVar.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, xi5.class, vre.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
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
        qyb qybVar = getContactsController().b0;
        if (qybVar != null) {
            this.a0 = qybVar.archive_and_mute_new_noncontact_peers;
            this.b0 = qybVar.new_noncontact_peers_require_premium;
            this.c0 = (qybVar.flags & 32) != 0;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new ewd((byte) 8), new mc(b), new un8(this, (byte) 4));
        getNotificationCenter().b(this, ws7.m0);
        getNotificationCenter().b(this, ws7.i0);
        getNotificationCenter().b(this, ws7.s0);
        getNotificationCenter().b(this, ws7.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new vs8(this, (byte) 2);
        sessionsActivity.w0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new vs8(this, (byte) 3);
        sessionsActivity2.w0(false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFragmentDestroy() {
        boolean z;
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.m0);
        getNotificationCenter().n(this, ws7.i0);
        getNotificationCenter().n(this, ws7.s0);
        getNotificationCenter().n(this, ws7.B5);
        boolean z2 = true;
        if (this.W != this.X) {
            zhf userConfig = getUserConfig();
            boolean z3 = this.X;
            userConfig.Y = z3;
            if (z3 && uv2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), rf6.M0(2131743710, "SyncContactsAdded"), 0).show();
                }
            }
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.Z;
        byte b = 2;
        if (z4 != this.Y) {
            if (!z4) {
                getMediaDataController().I();
            }
            getUserConfig().Z = this.Z;
            q5e q5eVar = new q5e();
            q5eVar.enabled = this.Z;
            getConnectionsManager().sendRequest(q5eVar, new mf1(b));
            z = true;
        }
        qyb qybVar = getContactsController().b0;
        if (qybVar != null) {
            boolean z5 = qybVar.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.a0;
            if (z5 != z6) {
                qybVar.archive_and_mute_new_noncontact_peers = z6;
                lyd lydVar = new lyd();
                qyb qybVar2 = getContactsController().b0;
                lydVar.settings = qybVar2;
                if (qybVar2 == null) {
                    qybVar2 = new ryb();
                    lydVar.settings = qybVar2;
                }
                qybVar2.archive_and_mute_new_noncontact_peers = this.a0;
                getConnectionsManager().sendRequest(lydVar, new mf1(b));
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
        st stVar = this.a;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
