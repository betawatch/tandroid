// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q49 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a79 a79Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        krd krdVar;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((u49) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((y49) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((sqe) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        a79 a79Var2 = profileActivity.R;
                        if (a79Var2 == null || !a79Var2.E(true)) {
                            if (!profileActivity.M0 && (a79Var = profileActivity.R) != null && a79Var.u0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new hh9(bundle));
                                break;
                            }
                        }
                    } else {
                        aVar = ((e) profileActivity).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) profileActivity).actionBar;
                            d6Var = aVar2.getActionBarMenuOnItemClick();
                        }
                        if (d6Var != null) {
                            d6Var.b(i);
                            break;
                        }
                    }
                } else {
                    a79 a79Var3 = profileActivity.R;
                    if (a79Var3 != null) {
                        uya uyaVar = a79Var3.O;
                        if (uyaVar != null && uyaVar.h()) {
                            uyaVar.j();
                        }
                        xya xyaVar = a79Var3.P;
                        if (xyaVar != null && xyaVar.f) {
                            a79Var3.w1(true);
                            break;
                        }
                    }
                }
                break;
            case 5:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                df9 df9Var = (df9) obj;
                boolean z2 = df9Var.M;
                oxa oxaVar = df9Var.N;
                if (i != -1) {
                    if (i == 1 && df9Var.getParentActivity() != null) {
                        mj6 a = ye9.a();
                        a.o(df9Var.w);
                        String obj2 = df9Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = df9Var.w == 3 ? 0 : Utilities.z(df9Var.a[1].getText().toString()).intValue();
                        String obj3 = df9Var.w == 1 ? df9Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = df9Var.w == 1 ? df9Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = df9Var.w != 1 ? df9Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        oxaVar.a = a.c();
                        SharedPreferences g1 = kq7.g1();
                        SharedPreferences.Editor edit = g1.edit();
                        if (z2) {
                            pxa.a(oxaVar);
                            pxa.x1 = oxaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = g1.getBoolean("proxy_enabled", false);
                            pxa.A();
                        }
                        if (z2 || pxa.x1 == oxaVar) {
                            oxaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, oxaVar.a);
                        }
                        edit.commit();
                        e38.e().k(e38.J4, new Object[0]);
                        df9Var.finishFragment();
                        break;
                    }
                } else {
                    df9Var.finishFragment();
                    break;
                }
                break;
            case 7:
                li9 li9Var = (li9) obj;
                ArrayList arrayList = li9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, li9Var.getResourceProvider(), li9Var.getParentActivity());
                            String G = qo6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = G;
                            dfVar.X = qo6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(qo6.M0(2131745885, null), new ha8(this, (byte) 29));
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            li9Var.showDialog(dfVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) li9Var).currentAccount;
                        oi9 c = pi9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = li9Var.getParentActivity();
                            i3 = ((e) li9Var).currentAccount;
                            krdVar = ((e) li9Var).resourceProvider;
                            li9.p0(parentActivity, i3, null, c, krdVar, new dt0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    li9Var.m0();
                    break;
                } else {
                    li9Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((am9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((uu9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((mv9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((z6a) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                jua juaVar = (jua) obj;
                if (i != -1) {
                    if (i == 2) {
                        juaVar.s0(new av6(null));
                        break;
                    }
                } else if (!juaVar.R) {
                    juaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", juaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    juaVar.presentFragment(new hh9(bundle2));
                    break;
                }
                break;
            case 16:
                ((bxa) obj).onBackPressed();
                break;
            case 17:
                if (i == -1) {
                    ((elb) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.w0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((dzb) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                tud tudVar = (tud) obj;
                if (i != -1) {
                    if (i == 1) {
                        tudVar.m0();
                        break;
                    }
                } else {
                    tudVar.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((axd) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((d1e) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((a4e) obj).finishFragment();
                    break;
                }
                break;
            case 24:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        twoStepVerificationActivity.G0();
                        break;
                    }
                } else if (twoStepVerificationActivity.b0 < 0) {
                    twoStepVerificationActivity.finishFragment();
                    break;
                } else {
                    twoStepVerificationActivity.K0();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((yde) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == 1) {
                    ((iee) obj).dismiss();
                    break;
                }
                break;
            case 27:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.p0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((sge) obj).dismiss();
                    break;
                }
                break;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.k0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
        }
    }
}
