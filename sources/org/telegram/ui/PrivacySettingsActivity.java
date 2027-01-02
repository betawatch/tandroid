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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements fq7 {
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
    public a89 b;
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
    public oed d;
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
        csb csbVar;
        csb csbVar2;
        ArrayList v = wu2.r(l5Var.a).v(i);
        int i3 = l5Var.a;
        iwb iwbVar = wu2.r(i3).b0;
        if (v == null || v.size() == 0) {
            return i == 3 ? md6.M0(2131747283, null) : md6.M0(2131748652, null);
        }
        char c = 65535;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        Boolean bool = null;
        for (int i6 = 0; i6 < v.size(); i6++) {
            hpc hpcVar = (hpc) v.get(i6);
            if (hpcVar instanceof kpc) {
                kpc kpcVar = (kpc) hpcVar;
                int size = kpcVar.chats.size();
                for (int i7 = 0; i7 < size; i7++) {
                    jlb O0 = rd7.w1(i3).O0(kpcVar.chats.get(i7));
                    if (O0 != null) {
                        i4 += O0.participants_count;
                    }
                }
            } else if (hpcVar instanceof rpc) {
                rpc rpcVar = (rpc) hpcVar;
                int size2 = rpcVar.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    jlb O02 = rd7.w1(i3).O0(rpcVar.chats.get(i8));
                    if (O02 != null) {
                        i5 += O02.participants_count;
                    }
                }
            } else if (hpcVar instanceof opc) {
                i4 += ((opc) hpcVar).users.size();
            } else if (hpcVar instanceof tpc) {
                i5 += ((tpc) hpcVar).users.size();
            } else if (hpcVar instanceof npc) {
                z = true;
            } else if (hpcVar instanceof jpc) {
                bool = Boolean.TRUE;
            } else if (hpcVar instanceof qpc) {
                bool = Boolean.FALSE;
            } else if (c == 65535) {
                c = hpcVar instanceof ipc ? (char) 0 : hpcVar instanceof ppc ? (char) 1 : (char) 2;
            }
        }
        if (i == 12 && iwbVar != null && (csbVar2 = iwbVar.disallowed_stargifts) != null && csbVar2.disallow_unique_stargifts && csbVar2.disallow_unlimited_stargifts && csbVar2.disallow_limited_stargifts && !csbVar2.disallow_premium_gifts) {
            return md6.M0(2131746293, null);
        }
        if (i == 12 && iwbVar != null && (csbVar = iwbVar.disallowed_stargifts) != null && csbVar.disallow_unique_stargifts && csbVar.disallow_unlimited_stargifts && csbVar.disallow_limited_stargifts && csbVar.disallow_premium_gifts) {
            return md6.M0(2131746294, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : md6.M0(2131746292, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? md6.M0(2131747283, null) : md6.a0(null, null, 2131747282, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? md6.M0(2131748650, null) : (bool == null || !bool.booleanValue()) ? md6.M0(2131748652, null) : md6.M0(2131746292, null);
                    }
                    return md6.a0(null, null, z ? 2131748649 : 2131748651, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? md6.M0(2131747290, "P2PContacts") : md6.a0(null, null, 2131747289, Integer.valueOf(i5)) : i5 != 0 ? md6.a0(null, null, 2131747288, Integer.valueOf(i5), Integer.valueOf(i4)) : md6.a0(null, null, 2131747287, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? md6.M0(2131748661, null) : (bool == null || !bool.booleanValue()) ? md6.M0(2131748665, null) : md6.M0(2131746378, null);
                    }
                    return md6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748660 : 2131748664 : 2131746377, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return md6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748659 : 2131748663 : 2131746376, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return md6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748658 : 2131748662 : 2131746375, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? md6.M0(2131747285, str) : md6.a0(str, str, 2131747284, Integer.valueOf(i5));
        }
        int i9 = 2131748654;
        int i10 = 2131748655;
        if (i != 12) {
            return i5 == 0 ? md6.M0(2131748655, null) : md6.a0(null, null, 2131748654, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746296;
            }
            return md6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746295;
        }
        return md6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            dn dnVar = new dn(pm.M(18.0f), pm.M(18.0f), kn8.d().f);
            dnVar.setBounds(0, 0, pm.M(18.0f), pm.M(18.0f));
            this.g0.setSpan(new ImageSpan(dnVar, 2), 0, this.g0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.g0);
    }

    public final void J0() {
        TwoStepVerificationActivity.l0(this.d);
        if (!getUserConfig().b0 && this.d.has_secure_values) {
            getUserConfig().b0 = true;
            getUserConfig().u(false);
            N0(true);
            return;
        }
        oed oedVar = this.d;
        if (oedVar != null) {
            int i = this.emailLoginRow;
            String str = oedVar.login_email_pattern;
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
                    presentFragment(new s80());
                    return;
                }
                return;
            }
            if (i == this.blockedRow) {
                presentFragment(new up8());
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
                    String M0 = md6.M0(2131751517, "DeleteAccountTitle");
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    String[] strArr = {md6.G(1, "Months", new Object[0]), md6.G(3, "Months", new Object[0]), md6.G(6, "Months", new Object[0]), md6.G(12, "Months", new Object[0]), md6.G(18, "Months", new Object[0]), md6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        u39 u39Var = new u39(getParentActivity(), null);
                        u39Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                        u39Var.setTag(Integer.valueOf(i3));
                        u39Var.a(eve.v0(null, eve.a7, false), eve.v0(null, eve.y5, false));
                        u39Var.b(strArr[i3], b == i3);
                        linearLayout.addView(u39Var);
                        u39Var.setOnClickListener(new iv5(this, alertDialog$Builder, (byte) 27));
                        i3++;
                    }
                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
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
                oed oedVar = this.d;
                if (oedVar == null || (str = oedVar.login_email_pattern) == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                int indexOf = this.d.login_email_pattern.indexOf(42);
                int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ute uteVar = new ute();
                    uteVar.a |= 256;
                    uteVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    uteVar.c = i4;
                    valueOf.setSpan(new vte(uteVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = valueOf;
                bfVar2.X = md6.M0(2131751124, null);
                alertDialog$Builder2.j(md6.M0(2131752491, null), new sp8(this, b));
                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                oed oedVar2 = this.d;
                if (oedVar2 != null) {
                    if (!TwoStepVerificationActivity.h0(oedVar2, false)) {
                        sk.u0(getParentActivity(), md6.M0(2131743171, "UpdateAppAlert"), true);
                    }
                    oed oedVar3 = this.d;
                    if (!oedVar3.has_password) {
                        presentFragment(new mef(TextUtils.isEmpty(oedVar3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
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
                if (Build.VERSION.SDK_INT < 28 || !i21.i) {
                    return;
                }
                ArrayList arrayList = this.e;
                if (arrayList == null || arrayList.size() <= 0) {
                    PasskeysActivity.l0(this.currentAccount, this.resourceProvider, context, true);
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
                rd7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                if (view instanceof ase) {
                    ((ase) view).setChecked(getMessagesController().E2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = md6.M0(2131743645, "SyncContactsDeleteTitle");
                    bf bfVar3 = alertDialog$Builder3.a;
                    bfVar3.V = M02;
                    bfVar3.X = pm.X2(md6.M0(2131743646, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(md6.M0(2131752532, "Cancel"), null);
                    alertDialog$Builder3.j(md6.M0(2131751521, "Delete"), new sp8(this, r7));
                    showDialog(bfVar3);
                    TextView textView = (TextView) bfVar3.d(-1);
                    if (textView != null) {
                        fwe.X(textView, eve.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                ase aseVar = (ase) view;
                if (!this.Z) {
                    this.Z = true;
                    aseVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = md6.M0(2131743760, "SuggestContactsTitle");
                bf bfVar4 = alertDialog$Builder4.a;
                bfVar4.V = M03;
                bfVar4.X = md6.M0(2131743762, "SuggestContactsAlert");
                alertDialog$Builder4.j(md6.M0(2131747914, "MuteDisable"), new n78((Object) this, (Object) aseVar, (byte) 16));
                alertDialog$Builder4.g(md6.M0(2131752532, "Cancel"), null);
                showDialog(bfVar4);
                TextView textView2 = (TextView) bfVar4.d(-1);
                if (textView2 != null) {
                    fwe.X(textView2, eve.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.a0;
                this.a0 = z;
                ((ase) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.X;
                this.X = z2;
                if (view instanceof ase) {
                    ((ase) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                sk.p0(getParentActivity(), this.currentAccount, new rp8(this, b2), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.K) {
                    presentFragment(new i48(5, 0L, "", "", (String) null, (String) null, (String) null, (wdd) null, (oed) null));
                    return;
                } else {
                    if (i == this.L) {
                        presentFragment(new gq0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = md6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
            bf bfVar5 = alertDialog$Builder5.a;
            bfVar5.V = M04;
            bfVar5.X = md6.M0(2131746328, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? md6.M0(2131746379, "PrivacyClearShipping") : md6.M0(2131746380, "PrivacyClearPayment");
                this.d0[i5] = true;
                gg2 gg2Var = new gg2(1, 21, null, getParentActivity(), false);
                gg2Var.setTag(Integer.valueOf(i5));
                gg2Var.setBackgroundDrawable(eve.L0(false));
                gg2Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                linearLayout2.addView(gg2Var, f2i.o(-1, 50));
                gg2Var.e(M05, null, true, false, false);
                gg2Var.setTextColor(eve.v0(null, eve.d5, false));
                gg2Var.setOnClickListener(new cl8(this, (byte) 7));
                i5++;
            }
            alertDialog$Builder5.j(md6.M0(2131752022, "ClearButton"), new sp8(this, b2));
            alertDialog$Builder5.g(md6.M0(2131752532, "Cancel"), null);
            showDialog(bfVar5);
            showDialog(bfVar5);
            TextView textView3 = (TextView) bfVar5.d(-1);
            if (textView3 != null) {
                fwe.X(textView3, eve.k7, null);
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
        getConnectionsManager().sendRequest(new ywd(), new df5(this, (byte) 19), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.N.f && Build.VERSION.SDK_INT >= 28 && i21.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        oed oedVar = this.d;
        if (oedVar == null ? !yda.i1 : oedVar.login_email_pattern == null) {
            this.emailLoginRow = -1;
        } else {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (oedVar != null) {
            boolean z2 = oedVar.login_email_pattern != null;
            if (yda.i1 != z2) {
                yda.i1 = z2;
                yda.z();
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
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131746304, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 6));
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.a = new st((byte) 24, context, (Object) this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new nt((byte) 13, i, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, (byte) 19));
        fq0.c(getParentActivity(), this.currentAccount, new w57(this, (byte) 20));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        st stVar;
        if (i == jq7.m0) {
            iwb iwbVar = getContactsController().b0;
            if (iwbVar != null) {
                this.a0 = iwbVar.archive_and_mute_new_noncontact_peers;
                this.b0 = iwbVar.new_noncontact_peers_require_premium;
                this.c0 = (iwbVar.flags & 32) != 0;
            }
            st stVar2 = this.a;
            if (stVar2 != null) {
                stVar2.f();
            }
        } else if (i == jq7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == jq7.s0) {
            if (objArr.length > 0) {
                this.d = (oed) objArr[0];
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
        if (i != jq7.B5 || (stVar = this.a) == null) {
            return;
        }
        stVar.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 16, new Class[]{tte.class, bh5.class, ase.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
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
        iwb iwbVar = getContactsController().b0;
        if (iwbVar != null) {
            this.a0 = iwbVar.archive_and_mute_new_noncontact_peers;
            this.b0 = iwbVar.new_noncontact_peers_require_premium;
            this.c0 = (iwbVar.flags & 32) != 0;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new jwd((byte) 8), new mc(b), new uk8(this, (byte) 4));
        getNotificationCenter().b(this, jq7.m0);
        getNotificationCenter().b(this, jq7.i0);
        getNotificationCenter().b(this, jq7.s0);
        getNotificationCenter().b(this, jq7.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new sp8(this, (byte) 2);
        sessionsActivity.x0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new sp8(this, (byte) 3);
        sessionsActivity2.x0(false);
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
        getNotificationCenter().n(this, jq7.m0);
        getNotificationCenter().n(this, jq7.i0);
        getNotificationCenter().n(this, jq7.s0);
        getNotificationCenter().n(this, jq7.B5);
        boolean z2 = true;
        if (this.W != this.X) {
            yhf userConfig = getUserConfig();
            boolean z3 = this.X;
            userConfig.Y = z3;
            if (z3 && wu2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), md6.M0(2131743648, "SyncContactsAdded"), 0).show();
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
            v5e v5eVar = new v5e();
            v5eVar.enabled = this.Z;
            getConnectionsManager().sendRequest(v5eVar, new gf1(b));
            z = true;
        }
        iwb iwbVar = getContactsController().b0;
        if (iwbVar != null) {
            boolean z5 = iwbVar.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.a0;
            if (z5 != z6) {
                iwbVar.archive_and_mute_new_noncontact_peers = z6;
                qyd qydVar = new qyd();
                iwb iwbVar2 = getContactsController().b0;
                qydVar.settings = iwbVar2;
                if (iwbVar2 == null) {
                    iwbVar2 = new jwb();
                    qydVar.settings = iwbVar2;
                }
                iwbVar2.archive_and_mute_new_noncontact_peers = this.a0;
                getConnectionsManager().sendRequest(qydVar, new gf1(b));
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
