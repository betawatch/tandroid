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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eq8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a aVar;
        a aVar2;
        int i2;
        int i3;
        wqb wqbVar;
        int i4;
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
                    ((iq8) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((mq8) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((jnc) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == -1) {
                    vt8 vt8Var = profileActivity.O;
                    if (vt8Var == null || !vt8Var.E(true)) {
                        if (!profileActivity.J0) {
                            profileActivity.finishFragment();
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new i29(bundle));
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
                break;
            case 5:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                d09 d09Var = (d09) obj;
                boolean z2 = d09Var.J;
                qha qhaVar = d09Var.K;
                if (i != -1) {
                    if (i == 1 && d09Var.getParentActivity() != null) {
                        k86 a = yz8.a();
                        a.o(d09Var.w);
                        String obj2 = d09Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = d09Var.w == 3 ? 0 : Utilities.z(d09Var.a[1].getText().toString()).intValue();
                        String obj3 = d09Var.w == 1 ? d09Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = d09Var.w == 1 ? d09Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = d09Var.w != 1 ? d09Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        qhaVar.a = a.c();
                        SharedPreferences f1 = ye7.f1();
                        SharedPreferences.Editor edit = f1.edit();
                        if (z2) {
                            rha.a(qhaVar);
                            rha.x1 = qhaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = f1.getBoolean("proxy_enabled", false);
                            rha.y();
                        }
                        if (z2 || rha.x1 == qhaVar) {
                            qhaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, qhaVar.a);
                        }
                        edit.commit();
                        op7.e().k(op7.D4, new Object[0]);
                        d09Var.finishFragment();
                        break;
                    }
                } else {
                    d09Var.finishFragment();
                    break;
                }
                break;
            case 7:
                m39 m39Var = (m39) obj;
                ArrayList arrayList = m39Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m39Var.getResourceProvider(), m39Var.getParentActivity());
                            String G = nd6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = G;
                            ieVar.U = nd6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(nd6.M0(2131746016, null), new ez7(this, (byte) 26));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            m39Var.showDialog(ieVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) m39Var).currentAccount;
                        p39 c = q39.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = m39Var.getParentActivity();
                            i3 = ((e) m39Var).currentAccount;
                            wqbVar = ((e) m39Var).resourceProvider;
                            m39.h0(parentActivity, i3, null, c, wqbVar, new jr0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    m39Var.e0();
                    break;
                } else {
                    m39Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((c79) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((hg9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((yg9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((cs9) obj).finishFragment();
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
                mea meaVar = (mea) obj;
                if (i != -1) {
                    if (i == 2) {
                        meaVar.k0(new uj6(null));
                        break;
                    }
                } else if (!meaVar.O) {
                    meaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", meaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    meaVar.presentFragment(new i29(bundle2));
                    break;
                }
                break;
            case 16:
                ((dha) obj).onBackPressed();
                break;
            case 17:
                if (i == -1) {
                    ((q4b) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.o0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((bib) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                aub aubVar = (aub) obj;
                if (i != -1) {
                    if (i == 1) {
                        aubVar.e0();
                        break;
                    }
                } else {
                    aubVar.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((xvb) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((b0c) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((a3c) obj).finishFragment();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                    if (twoStepVerificationActivity.Y < 0) {
                        twoStepVerificationActivity.finishFragment();
                        break;
                    } else {
                        twoStepVerificationActivity.C0();
                        break;
                    }
                }
                break;
            case 25:
                if (i == -1) {
                    ((pcc) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.h0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 27:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.c0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                jxc jxcVar = (jxc) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            jxcVar.t0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = jxcVar.getParentActivity();
                        i4 = ((e) jxcVar).currentAccount;
                        ytc.L0(i4, jxcVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    jxcVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
