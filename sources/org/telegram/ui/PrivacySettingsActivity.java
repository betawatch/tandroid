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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class PrivacySettingsActivity extends org.telegram.ui.ActionBar.e implements uv7 {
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
    public m82 a;
    public boolean a0;
    private int autoDeleteMesages;
    public kf9 b;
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
    public p3d d;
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
        lyb lybVar;
        lyb lybVar2;
        ArrayList v = hx2.r(j5Var.a).v(i);
        int i3 = j5Var.a;
        x0c x0cVar = hx2.r(i3).b0;
        if (v == null || v.size() == 0) {
            return i == 3 ? ki6.M0(2131747316, null) : ki6.M0(2131748655, null);
        }
        char c = 65535;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        Boolean bool = null;
        for (int i6 = 0; i6 < v.size(); i6++) {
            kkc kkcVar = (kkc) v.get(i6);
            if (kkcVar instanceof nkc) {
                nkc nkcVar = (nkc) kkcVar;
                int size = nkcVar.chats.size();
                for (int i7 = 0; i7 < size; i7++) {
                    tub O0 = gj7.w1(i3).O0(nkcVar.chats.get(i7));
                    if (O0 != null) {
                        i4 += O0.participants_count;
                    }
                }
            } else if (kkcVar instanceof ukc) {
                ukc ukcVar = (ukc) kkcVar;
                int size2 = ukcVar.chats.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    tub O02 = gj7.w1(i3).O0(ukcVar.chats.get(i8));
                    if (O02 != null) {
                        i5 += O02.participants_count;
                    }
                }
            } else if (kkcVar instanceof rkc) {
                i4 += ((rkc) kkcVar).users.size();
            } else if (kkcVar instanceof wkc) {
                i5 += ((wkc) kkcVar).users.size();
            } else if (kkcVar instanceof qkc) {
                z = true;
            } else if (kkcVar instanceof mkc) {
                bool = Boolean.TRUE;
            } else if (kkcVar instanceof tkc) {
                bool = Boolean.FALSE;
            } else if (c == 65535) {
                c = kkcVar instanceof lkc ? (char) 0 : kkcVar instanceof skc ? (char) 1 : (char) 2;
            }
        }
        if (i == 12 && x0cVar != null && (lybVar2 = x0cVar.disallowed_stargifts) != null && lybVar2.disallow_unique_stargifts && lybVar2.disallow_unlimited_stargifts && lybVar2.disallow_limited_stargifts && !lybVar2.disallow_premium_gifts) {
            return ki6.M0(2131746326, null);
        }
        if (i == 12 && x0cVar != null && (lybVar = x0cVar.disallowed_stargifts) != null && lybVar.disallow_unique_stargifts && lybVar.disallow_unlimited_stargifts && lybVar.disallow_limited_stargifts && lybVar.disallow_premium_gifts) {
            return ki6.M0(2131746327, null);
        }
        if (c == 0) {
            str = null;
            i2 = 3;
        } else {
            if (c != 65535 || i5 <= 0) {
                if (c != 2 && (c != 65535 || i5 <= 0 || i4 <= 0)) {
                    if (c != 1 && i4 <= 0) {
                        return (bool == null || !bool.booleanValue()) ? "unknown" : ki6.M0(2131746325, null);
                    }
                    if (i == 3) {
                        return i4 == 0 ? ki6.M0(2131747316, null) : ki6.a0(null, null, 2131747315, Integer.valueOf(i4));
                    }
                    if (i4 == 0) {
                        return z ? ki6.M0(2131748653, null) : (bool == null || !bool.booleanValue()) ? ki6.M0(2131748655, null) : ki6.M0(2131746325, null);
                    }
                    return ki6.a0(null, null, z ? 2131748652 : 2131748654, Integer.valueOf(i4));
                }
                if (i == 3) {
                    return i4 == 0 ? i5 == 0 ? ki6.M0(2131747323, "P2PContacts") : ki6.a0(null, null, 2131747322, Integer.valueOf(i5)) : i5 != 0 ? ki6.a0(null, null, 2131747321, Integer.valueOf(i5), Integer.valueOf(i4)) : ki6.a0(null, null, 2131747320, Integer.valueOf(i4));
                }
                if (i4 == 0) {
                    if (i5 == 0) {
                        return z ? ki6.M0(2131748664, null) : (bool == null || !bool.booleanValue()) ? ki6.M0(2131748668, null) : ki6.M0(2131746411, null);
                    }
                    return ki6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748663 : 2131748667 : 2131746410, Integer.valueOf(i5));
                }
                if (i5 != 0) {
                    return ki6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748662 : 2131748666 : 2131746409, Integer.valueOf(i5), Integer.valueOf(i4));
                }
                return ki6.a0(null, null, (bool == null || !bool.booleanValue()) ? z ? 2131748661 : 2131748665 : 2131746408, Integer.valueOf(i4));
            }
            i2 = 3;
            str = null;
        }
        if (i == i2) {
            return i5 == 0 ? ki6.M0(2131747318, str) : ki6.a0(str, str, 2131747317, Integer.valueOf(i5));
        }
        int i9 = 2131748657;
        int i10 = 2131748658;
        if (i != 12) {
            return i5 == 0 ? ki6.M0(2131748658, null) : ki6.a0(null, null, 2131748657, Integer.valueOf(i5));
        }
        if (i5 == 0) {
            if (bool != null && !bool.booleanValue()) {
                i10 = 2131746329;
            }
            return ki6.M0(i10, null);
        }
        if (bool != null && !bool.booleanValue()) {
            i9 = 2131746328;
        }
        return ki6.a0(null, null, i9, Integer.valueOf(i5));
    }

    public final SpannableStringBuilder H0(String str) {
        if (this.g0 == null) {
            this.g0 = new SpannableString("★");
            bn bnVar = new bn(nm.M(18.0f), nm.M(18.0f), pt8.d().f);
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
        p3d p3dVar = this.d;
        if (p3dVar != null) {
            int i = this.emailLoginRow;
            String str = p3dVar.login_email_pattern;
            boolean z = str != null && i == -1;
            boolean z2 = str == null && i != -1;
            if (z || z2) {
                N0(false);
                m82 m82Var = this.a;
                if (m82Var != null) {
                    if (z) {
                        m82Var.i(this.emailLoginRow);
                    } else {
                        m82Var.s(i);
                    }
                }
            }
        }
        m82 m82Var2 = this.a;
        if (m82Var2 != null) {
            m82Var2.g(this.passwordRow);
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
                presentFragment(new gw8());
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
                    String M0 = ki6.M0(2131751517, "DeleteAccountTitle");
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    String[] strArr = {ki6.G(1, "Months", new Object[0]), ki6.G(3, "Months", new Object[0]), ki6.G(6, "Months", new Object[0]), ki6.G(12, "Months", new Object[0]), ki6.G(18, "Months", new Object[0]), ki6.G(24, "Months", new Object[0])};
                    LinearLayout linearLayout = new LinearLayout(getParentActivity());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    int i3 = 0;
                    while (i3 < 6) {
                        xa9 xa9Var = new xa9(getParentActivity(), null);
                        float f2 = f;
                        xa9Var.setPadding(nm.M(f), 0, nm.M(f2), 0);
                        xa9Var.setTag(Integer.valueOf(i3));
                        xa9Var.a(aje.v0(null, aje.a7, false), aje.v0(null, aje.y5, false));
                        xa9Var.b(strArr[i3], b2 == i3);
                        linearLayout.addView(xa9Var);
                        xa9Var.setOnClickListener(new vy5(this, alertDialog$Builder, b));
                        i3++;
                        f = f2;
                    }
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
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
                p3d p3dVar = this.d;
                if (p3dVar == null || (str = p3dVar.login_email_pattern) == null) {
                    return;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                int indexOf = this.d.login_email_pattern.indexOf(42);
                int lastIndexOf = this.d.login_email_pattern.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    she sheVar = new she();
                    sheVar.a |= 256;
                    sheVar.b = indexOf;
                    int i4 = lastIndexOf + 1;
                    sheVar.c = i4;
                    valueOf.setSpan(new the(sheVar, 0), indexOf, i4, 0);
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = valueOf;
                zeVar2.X = ki6.M0(2131751124, null);
                alertDialog$Builder2.j(ki6.M0(2131752491, null), new dw8(this, b2));
                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder2.o();
                return;
            }
            if (i == this.passwordRow) {
                p3d p3dVar2 = this.d;
                if (p3dVar2 != null) {
                    if (!TwoStepVerificationActivity.j0(p3dVar2, false)) {
                        qk.u0(getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                    }
                    p3d p3dVar3 = this.d;
                    if (!p3dVar3.has_password) {
                        presentFragment(new q2f(TextUtils.isEmpty(p3dVar3.email_unconfirmed_pattern) ? (byte) 6 : (byte) 5, this.d));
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
                if (Build.VERSION.SDK_INT < 28 || !y21.i) {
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
                gj7.g1().edit().putInt("secretWebpage2", getMessagesController().E2).commit();
                if (view instanceof xfe) {
                    ((xfe) view).setChecked(getMessagesController().E2 == 1);
                    return;
                }
                return;
            }
            if (i == this.contactsDeleteRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    String M02 = ki6.M0(2131743743, "SyncContactsDeleteTitle");
                    ze zeVar3 = alertDialog$Builder3.a;
                    zeVar3.V = M02;
                    zeVar3.X = nm.X2(ki6.M0(2131743744, "SyncContactsDeleteText"));
                    alertDialog$Builder3.g(ki6.M0(2131752532, "Cancel"), null);
                    alertDialog$Builder3.j(ki6.M0(2131751521, "Delete"), new dw8(this, r8));
                    showDialog(zeVar3);
                    TextView textView = (TextView) zeVar3.d(-1);
                    if (textView != null) {
                        cke.X(textView, aje.k7, null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == this.contactsSuggestRow) {
                xfe xfeVar = (xfe) view;
                if (!this.Z) {
                    this.Z = true;
                    xfeVar.setChecked(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(getParentActivity());
                String M03 = ki6.M0(2131743858, "SuggestContactsTitle");
                ze zeVar4 = alertDialog$Builder4.a;
                zeVar4.V = M03;
                zeVar4.X = ki6.M0(2131743860, "SuggestContactsAlert");
                alertDialog$Builder4.j(ki6.M0(2131747947, "MuteDisable"), new ed8((Object) this, (Object) xfeVar, (byte) 16));
                alertDialog$Builder4.g(ki6.M0(2131752532, "Cancel"), null);
                showDialog(zeVar4);
                TextView textView2 = (TextView) zeVar4.d(-1);
                if (textView2 != null) {
                    cke.X(textView2, aje.k7, null);
                    return;
                }
                return;
            }
            if (i == this.newChatsRow) {
                boolean z = !this.a0;
                this.a0 = z;
                ((xfe) view).setChecked(z);
                return;
            }
            if (i == this.contactsSyncRow) {
                boolean z2 = !this.X;
                this.X = z2;
                if (view instanceof xfe) {
                    ((xfe) view).setChecked(z2);
                    return;
                }
                return;
            }
            if (i == this.secretMapRow) {
                qk.p0(getParentActivity(), this.currentAccount, new cw8(this, b3), false, null);
                return;
            }
            if (i != this.paymentsClearRow) {
                if (i == this.K) {
                    presentFragment(new u98(5, 0L, "", "", (String) null, (String) null, (String) null, (x2d) null, (p3d) null));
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
            String M04 = ki6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
            ze zeVar5 = alertDialog$Builder5.a;
            zeVar5.V = M04;
            zeVar5.X = ki6.M0(2131746361, "PrivacyPaymentsClearAlertText");
            LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
            linearLayout2.setOrientation(1);
            alertDialog$Builder5.n(linearLayout2);
            int i5 = 0;
            while (i5 < 2) {
                String M05 = i5 == 0 ? ki6.M0(2131746412, "PrivacyClearShipping") : ki6.M0(2131746413, "PrivacyClearPayment");
                this.d0[i5] = true;
                ni2 ni2Var = new ni2(1, 21, null, getParentActivity(), false);
                ni2Var.setTag(Integer.valueOf(i5));
                ni2Var.setBackgroundDrawable(aje.L0(false));
                ni2Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                linearLayout2.addView(ni2Var, nqh.o(-1, 50));
                ni2Var.e(M05, null, true, false, false);
                ni2Var.setTextColor(aje.v0(null, aje.d5, false));
                ni2Var.setOnClickListener(new fr8(this, (byte) 7));
                i5++;
            }
            alertDialog$Builder5.j(ki6.M0(2131752022, "ClearButton"), new dw8(this, b3));
            alertDialog$Builder5.g(ki6.M0(2131752532, "Cancel"), null);
            showDialog(zeVar5);
            showDialog(zeVar5);
            TextView textView3 = (TextView) zeVar5.d(-1);
            if (textView3 != null) {
                cke.X(textView3, aje.k7, null);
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
        getConnectionsManager().sendRequest(new wkd(), new wj5(this, (byte) 19), 10);
    }

    public final void N0(boolean z) {
        int i;
        this.passkeysRow = -1;
        this.passwordRow = 1;
        this.autoDeleteMesages = 2;
        this.S = 4;
        this.passcodeRow = 3;
        if (getMessagesController().r4.M.f && Build.VERSION.SDK_INT >= 28 && y21.i) {
            int i2 = this.S;
            this.S = i2 + 1;
            this.passkeysRow = i2;
        }
        p3d p3dVar = this.d;
        if (p3dVar == null ? !fna.i1 : p3dVar.login_email_pattern == null) {
            this.emailLoginRow = -1;
        } else {
            int i3 = this.S;
            this.S = i3 + 1;
            this.emailLoginRow = i3;
        }
        int i4 = this.S;
        this.S = i4 + 1;
        this.blockedRow = i4;
        if (p3dVar != null) {
            boolean z2 = p3dVar.login_email_pattern != null;
            if (fna.i1 != z2) {
                fna.i1 = z2;
                fna.z();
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
        if (!getMessagesController().T3() || getUserConfig().p()) {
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
        if (getMessagesController().r4.b1.f || getUserConfig().p()) {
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
        m82 m82Var = this.a;
        if (m82Var == null || !z) {
            return;
        }
        m82Var.f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131746337, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, b));
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        byte b2 = 19;
        this.a = new m82(this, context, b2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new lt((byte) 13, b, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setLayoutAnimation(null);
        this.b.setItemAnimator(null);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new k0(this, context, b2));
        qq0.c(getParentActivity(), this.currentAccount, new gb7(this, (byte) 20));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m82 m82Var;
        if (i == yv7.m0) {
            x0c x0cVar = getContactsController().b0;
            if (x0cVar != null) {
                this.a0 = x0cVar.archive_and_mute_new_noncontact_peers;
                this.b0 = x0cVar.new_noncontact_peers_require_premium;
                this.c0 = (x0cVar.flags & 32) != 0;
            }
            m82 m82Var2 = this.a;
            if (m82Var2 != null) {
                m82Var2.f();
            }
        } else if (i == yv7.i0) {
            this.a.g(this.blockedRow);
        } else if (i == yv7.s0) {
            if (objArr.length > 0) {
                this.d = (p3d) objArr[0];
                m82 m82Var3 = this.a;
                if (m82Var3 != null) {
                    m82Var3.g(this.passwordRow);
                }
            } else {
                this.d = null;
                M0();
                N0(true);
            }
        }
        if (i != yv7.B5 || (m82Var = this.a) == null) {
            return;
        }
        m82Var.g(this.autoDeleteMesages);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 16, new Class[]{rhe.class, zl5.class, xfe.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.b, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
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
        x0c x0cVar = getContactsController().b0;
        if (x0cVar != null) {
            this.a0 = x0cVar.archive_and_mute_new_noncontact_peers;
            this.b0 = x0cVar.new_noncontact_peers_require_premium;
            this.c0 = (x0cVar.flags & 32) != 0;
        }
        N0(true);
        M0();
        getConnectionsManager().sendRequestTyped(new hkd((byte) 8), new lc(b), new xq8(this, (byte) 4));
        getNotificationCenter().b(this, yv7.m0);
        getNotificationCenter().b(this, yv7.i0);
        getNotificationCenter().b(this, yv7.s0);
        getNotificationCenter().b(this, yv7.B5);
        getUserConfig().s();
        SessionsActivity sessionsActivity = new SessionsActivity(0);
        this.e0 = sessionsActivity;
        sessionsActivity.b0 = new dw8(this, (byte) 2);
        sessionsActivity.x0(false);
        SessionsActivity sessionsActivity2 = new SessionsActivity(1);
        this.f0 = sessionsActivity2;
        sessionsActivity2.b0 = new dw8(this, (byte) 3);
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
        getNotificationCenter().n(this, yv7.m0);
        getNotificationCenter().n(this, yv7.i0);
        getNotificationCenter().n(this, yv7.s0);
        getNotificationCenter().n(this, yv7.B5);
        boolean z2 = true;
        if (this.W != this.X) {
            b6f userConfig = getUserConfig();
            boolean z3 = this.X;
            userConfig.Y = z3;
            if (z3 && hx2.w()) {
                getContactsController().l();
                if (getParentActivity() != null) {
                    Toast.makeText(getParentActivity(), ki6.M0(2131743746, "SyncContactsAdded"), 0).show();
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
            ttd ttdVar = new ttd();
            ttdVar.enabled = this.Z;
            getConnectionsManager().sendRequest(ttdVar, new ag1(b));
            z = true;
        }
        x0c x0cVar = getContactsController().b0;
        if (x0cVar != null) {
            boolean z5 = x0cVar.archive_and_mute_new_noncontact_peers;
            boolean z6 = this.a0;
            if (z5 != z6) {
                x0cVar.archive_and_mute_new_noncontact_peers = z6;
                omd omdVar = new omd();
                x0c x0cVar2 = getContactsController().b0;
                omdVar.settings = x0cVar2;
                if (x0cVar2 == null) {
                    x0cVar2 = new y0c();
                    omdVar.settings = x0cVar2;
                }
                x0cVar2.archive_and_mute_new_noncontact_peers = this.a0;
                getConnectionsManager().sendRequest(omdVar, new ag1(b));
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
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
