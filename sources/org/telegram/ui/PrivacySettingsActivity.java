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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements ax7 {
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
    public n82 a;
    public boolean a0;
    private int autoDeleteMesages;
    public ch9 b;
    public boolean b0;
    private int bioRow;
    private int birthdayRow;
    private int blockedRow;
    public ze c;
    public boolean c0;
    private int callsRow;
    private int contactsDeleteRow;
    private int contactsSuggestRow;
    private int contactsSyncRow;
    public j6d d;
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

    public static String I0(j5 j5Var, int i) {
        String str;
        int i2;
        t0c t0cVar;
        t0c t0cVar2;
        ArrayList v = jx2.r(j5Var.a).v(i);
        int i3 = j5Var.a;
        o3c o3cVar = jx2.r(i3).b0;
        if (v == null || v.size() == 0) {
            return i == 3 ? fj6.M0(2131747283, null) : fj6.M0(2131748652, null);
        }
        char c = 65535;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        Boolean bool = null;
        for (int i6 = 0; i6 < v.size(); i6++) {
            cnc cncVar = (cnc) v.get(i6);
            if (cncVar instanceof fnc) {
                fnc fncVar = (fnc) cncVar;
                int size = fncVar.chats.size();
                for (int i7 = 0; i7 < size; i7++) {
                    bxb O0 = mk7.w1(i3).O0(fncVar.chats.get(i7));
                    if (O0 != null) {
                        i4 += O0.participants_count;
                    }
                }
            } else if (cncVar instanceof mnc) {
                mnc mncVar = (mnc) cncVar;
                int size2 = mncVar.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    bxb O02 = mk7.w1(i3).O0(mncVar.chats.get(i8));
                    if (O02 != null) {
                        i5 += O02.participants_count;
                    }
                }
            } else if (cncVar instanceof jnc) {
                i4 += ((jnc) cncVar).users.size();
            } else if (cncVar instanceof onc) {
                i5 += ((onc) cncVar).users.size();
            } else if (cncVar instanceof inc) {
                z = true;
            } else if (cncVar instanceof enc) {
                bool = Boolean.TRUE;
            } else if (cncVar instanceof lnc) {
                bool = Boolean.FALSE;
            } else if (c == 65535) {
                c = cncVar instanceof dnc ? (char) 0 : cncVar instanceof knc ? (char) 1 : (char) 2;
            }
        }
        if (i == 12 && o3cVar != null && (t0cVar2 = o3cVar.disallowed_stargifts) != null && t0cVar2.disallow_unique_stargifts && t0cVar2.disallow_unlimited_stargifts && t0cVar2.disallow_limited_stargifts && !t0cVar2.disallow_premium_gifts) {
            return fj6.M0(2131746293, null);
        }
        if (i == 12 && o3cVar != null && (t0cVar = o3cVar.disallowed_stargifts) != null && t0cVar.disallow_unique_stargifts && t0cVar.disallow_unlimited_stargifts && t0cVar.disallow_limited_stargifts && t0cVar.disallow_premium_gifts) {
            return fj6.M0(2131746294, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : fj6.M0(2131746292, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? fj6.M0(2131747283, null) : fj6.a0(null, null, 2131747282, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? fj6.M0(2131748650, null) : (bool == null || !bool.booleanValue()) ? fj6.M0(2131748652, null) : fj6.M0(2131746292, null);
                    }
                    return fj6.a0(null, null, z ? 2131748649 : 2131748651, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? fj6.M0(2131747290, "P2PContacts") : fj6.a0(null, null, 2131747289, Integer.valueOf(i5)) : i5 != 0 ? fj6.a0(null, null, 2131747288, Integer.valueOf(i5), Integer.valueOf(i4)) : fj6.a0(null, null, 2131747287, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? fj6.M0(2131748661, null) : (bool == null || !bool.booleanValue()) ? fj6.M0(2131748665, null) : fj6.M0(2131746378, null);
                    }
                    return fj6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748660 : 2131748664 : 2131746377, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return fj6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748659 : 2131748663 : 2131746376, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return fj6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748658 : 2131748662 : 2131746375, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? fj6.M0(2131747285, str) : fj6.a0(str, str, 2131747284, Integer.valueOf(i5));
        }
        int i9 = 2131748654;
        int i10 = 2131748655;
        if (i != 12) {
            return i5 == 0 ? fj6.M0(2131748655, null) : fj6.a0(null, null, 2131748654, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746296;
            }
            return fj6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746295;
        }
        return fj6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            bn bnVar = new bn(nm.M(18.0f), nm.M(18.0f), hv8.d().f);
            bnVar.setBounds(0, 0, nm.M(18.0f), nm.M(18.0f));
            this.g0.setSpan(new ImageSpan(bnVar, 2), 0, this.g0.length(), 17);
        }
        return new SpannableStringBuilder(str).append((CharSequence) " \u2009").append((CharSequence) this.g0);
    }

    public final void J0() {
        TwoStepVerificationActivity.n0(this.d);
        if (!getUserConfig().b0 && this.d.has_secure_values) {
            getUserConfig().b0 = true;
            getUserConfig().u(false);
            N0(true);
            return;
        }
        j6d j6dVar = this.d;
        if (j6dVar != null) {
            int i = this.emailLoginRow;
            String str = j6dVar.login_email_pattern;
            boolean z = str != null && i == -1;
            boolean z2 = str == null && i != -1;
            if (z || z2) {
                N0(false);
                n82 n82Var = this.a;
                if (n82Var != null) {
                    if (z) {
                        n82Var.i(this.emailLoginRow);
                    } else {
                        n82Var.s(i);
                    }
                }
            }
        }
        n82 n82Var2 = this.a;
        if (n82Var2 != null) {
            n82Var2.g(this.passwordRow);
        }
    }

    public final void K0(Context context, View view, int i) {
        String str;
        if (view.isEnabled()) {
            if (i == this.autoDeleteMesages) {
                if (getUserConfig().t0 >= 0) {
                    presentFragment(new y80());
                    return;
                }
                return;
            }
            if (i == this.blockedRow) {
                presentFragment(new xx8());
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
                    String M0 = fj6.M0(2131751517, "DeleteAccountTitle");
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    String[] strArr = {fj6.G(1, "Months", new Object[0]), fj6.G(3, "Months", new Object[0]), fj6.G(6, "Months", new Object[0]), fj6.G(12, "Months", new Object[0]), fj6.G(18, "Months", new Object[0]), fj6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        qc9 qc9Var = new qc9(getParentActivity(), null);
                        float f2 = f;
                        qc9Var.setPadding(nm.M(f), 0, nm.M(f2), 0);
                        qc9Var.setTag(Integer.valueOf(i3));
                        qc9Var.a(yle.v0(null, yle.a7, false), yle.v0(null, yle.y5, false));
                        qc9Var.b(strArr[i3], b2 == i3);
                        linearLayout.addView(qc9Var);
                        qc9Var.setOnClickListener(new wy5(this, alertDialog$Builder, b));
                        i3++;
                        f = f2;
                    }
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    showDialog(zeVar);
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
                j6d j6dVar = this.d;
                if (j6dVar == null || (str = j6dVar.login_email_pattern) == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                int indexOf = this.d.login_email_pattern.indexOf(42);
                int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    oke okeVar = new oke();
                    okeVar.a |= 256;
                    okeVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    okeVar.c = i4;
                    valueOf.setSpan(new pke(okeVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = valueOf;
                zeVar2.X = fj6.M0(2131751124, null);
                alertDialog$Builder2.j(fj6.M0(2131752491, null), new vx8(this, b2));
                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                j6d j6dVar2 = this.d;
                if (j6dVar2 != null) {
                    if (!TwoStepVerificationActivity.j0(j6dVar2, false)) {
                        qk.u0(getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                    }
                    j6d j6dVar3 = this.d;
                    if (!j6dVar3.has_password) {
                        presentFragment(new i6f(TextUtils.isEmpty(j6dVar3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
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
                if (Build.VERSION.SDK_INT < 28 || !z21.i) {
                    return;
                }
                ArrayList arrayList = this.e;
                if (arrayList == null || arrayList.size() <= 0) {
                    PasskeysActivity.n0(this.currentAccount, this.resourceProvider, context, true);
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
                mk7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                if (view instanceof tie) {
                    ((tie) view).setChecked(getMessagesController().E2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = fj6.M0(2131743709, "SyncContactsDeleteTitle");
                    ze zeVar3 = alertDialog$Builder3.a;
                    zeVar3.V = M02;
                    zeVar3.X = nm.X2(fj6.M0(2131743710, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(fj6.M0(2131752532, "Cancel"), null);
                    alertDialog$Builder3.j(fj6.M0(2131751521, "Delete"), new vx8(this, r8));
                    showDialog(zeVar3);
                    TextView textView = (TextView) zeVar3.d(-1);
                    if (textView != null) {
                        ane.X(textView, yle.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                tie tieVar = (tie) view;
                if (!this.Z) {
                    this.Z = true;
                    tieVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = fj6.M0(2131743824, "SuggestContactsTitle");
                ze zeVar4 = alertDialog$Builder4.a;
                zeVar4.V = M03;
                zeVar4.X = fj6.M0(2131743826, "SuggestContactsAlert");
                alertDialog$Builder4.j(fj6.M0(2131747914, "MuteDisable"), new ve8((Object) this, (Object) tieVar, (byte) 17));
                alertDialog$Builder4.g(fj6.M0(2131752532, "Cancel"), null);
                showDialog(zeVar4);
                TextView textView2 = (TextView) zeVar4.d(-1);
                if (textView2 != null) {
                    ane.X(textView2, yle.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.a0;
                this.a0 = z;
                ((tie) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.X;
                this.X = z2;
                if (view instanceof tie) {
                    ((tie) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                qk.p0(getParentActivity(), this.currentAccount, new ux8(this, b3), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.K) {
                    presentFragment(new mb8(5, 0L, "", "", (String) null, (String) null, (String) null, (r5d) null, (j6d) null));
                    return;
                } else {
                    if (i == this.L) {
                        presentFragment(new rq0());
                        return;
                    }
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
            String M04 = fj6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
            ze zeVar5 = alertDialog$Builder5.a;
            zeVar5.V = M04;
            zeVar5.X = fj6.M0(2131746328, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? fj6.M0(2131746379, "PrivacyClearShipping") : fj6.M0(2131746380, "PrivacyClearPayment");
                this.d0[i5] = true;
                oi2 oi2Var = new oi2(1, 21, null, getParentActivity(), false);
                oi2Var.setTag(Integer.valueOf(i5));
                oi2Var.setBackgroundDrawable(yle.L0(false));
                oi2Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                linearLayout2.addView(oi2Var, euh.o(-1, 50));
                oi2Var.e(M05, null, true, false, false);
                oi2Var.setTextColor(yle.v0(null, yle.d5, false));
                oi2Var.setOnClickListener(new xs8(this, (byte) 7));
                i5++;
            }
            alertDialog$Builder5.j(fj6.M0(2131752022, "ClearButton"), new vx8(this, b3));
            alertDialog$Builder5.g(fj6.M0(2131752532, "Cancel"), null);
            showDialog(zeVar5);
            showDialog(zeVar5);
            TextView textView3 = (TextView) zeVar5.d(-1);
            if (textView3 != null) {
                ane.X(textView3, yle.k7, null);
            }
        }
    }

    public final void L0() {
        if (this.a != null) {
            int q0 = this.f0.q0();
            if (this.webSessionsRow >= 0 || q0 <= 0) {
                return;
            }
            N0(true);
        }
    }

    public final void M0() {
        getConnectionsManager().sendRequest(new rnd(), new yj5(this, (byte) 19), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.N.f && Build.VERSION.SDK_INT >= 28 && z21.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        j6d j6dVar = this.d;
        if (j6dVar == null ? !apa.i1 : j6dVar.login_email_pattern == null) {
            this.emailLoginRow = -1;
        } else {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (j6dVar != null) {
            boolean z2 = j6dVar.login_email_pattern != null;
            if (apa.i1 != z2) {
                apa.i1 = z2;
                apa.z();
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
        if (sessionsActivity == null || sessionsActivity.q0() <= 0) {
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
        n82 n82Var = this.a;
        if (n82Var == null || !z) {
            return;
        }
        n82Var.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131746304, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 2));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        byte b = 19;
        this.a = new n82(this, context, b);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new lt((byte) 13, i, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, b));
        qq0.c(getParentActivity(), this.currentAccount, new mc7(this, (byte) 20));
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n82 n82Var;
        if (i == ex7.m0) {
            o3c o3cVar = getContactsController().b0;
            if (o3cVar != null) {
                this.a0 = o3cVar.archive_and_mute_new_noncontact_peers;
                this.b0 = o3cVar.new_noncontact_peers_require_premium;
                this.c0 = (o3cVar.flags & 32) != 0;
            }
            n82 n82Var2 = this.a;
            if (n82Var2 != null) {
                n82Var2.f();
            }
        } else if (i == ex7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == ex7.s0) {
            if (objArr.length > 0) {
                this.d = (j6d) objArr[0];
                n82 n82Var3 = this.a;
                if (n82Var3 != null) {
                    n82Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i != ex7.B5 || (n82Var = this.a) == null) {
            return;
        }
        n82Var.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, bm5.class, tie.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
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
        o3c o3cVar = getContactsController().b0;
        if (o3cVar != null) {
            this.a0 = o3cVar.archive_and_mute_new_noncontact_peers;
            this.b0 = o3cVar.new_noncontact_peers_require_premium;
            this.c0 = (o3cVar.flags & 32) != 0;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new cnd((byte) 8), new lc(b), new ps8(this, (byte) 4));
        getNotificationCenter().b(this, ex7.m0);
        getNotificationCenter().b(this, ex7.i0);
        getNotificationCenter().b(this, ex7.s0);
        getNotificationCenter().b(this, ex7.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new vx8(this, (byte) 2);
        sessionsActivity.x0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new vx8(this, (byte) 3);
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
        getNotificationCenter().n(this, ex7.m0);
        getNotificationCenter().n(this, ex7.i0);
        getNotificationCenter().n(this, ex7.s0);
        getNotificationCenter().n(this, ex7.B5);
        boolean z2 = true;
        if (this.W != this.X) {
            t9f userConfig = getUserConfig();
            boolean z3 = this.X;
            userConfig.Y = z3;
            if (z3 && jx2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), fj6.M0(2131743712, "SyncContactsAdded"), 0).show();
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
            owd owdVar = new owd();
            owdVar.enabled = this.Z;
            getConnectionsManager().sendRequest(owdVar, new bg1(b));
            z = true;
        }
        o3c o3cVar = getContactsController().b0;
        if (o3cVar != null) {
            boolean z5 = o3cVar.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.a0;
            if (z5 != z6) {
                o3cVar.archive_and_mute_new_noncontact_peers = z6;
                jpd jpdVar = new jpd();
                o3c o3cVar2 = getContactsController().b0;
                jpdVar.settings = o3cVar2;
                if (o3cVar2 == null) {
                    o3cVar2 = new p3c();
                    jpdVar.settings = o3cVar2;
                }
                o3cVar2.archive_and_mute_new_noncontact_peers = this.a0;
                getConnectionsManager().sendRequest(jpdVar, new bg1(b));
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
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
