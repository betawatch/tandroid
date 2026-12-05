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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ku8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ku8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        wx8 wx8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        hvb hvbVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((mu8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((qu8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((yrc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        wx8 wx8Var2 = profileActivity.O;
                        if (wx8Var2 == null || !wx8Var2.F(true)) {
                            if (!profileActivity.J0 && (wx8Var = profileActivity.O) != null && wx8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new l69(bundle));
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
                    wx8 wx8Var3 = profileActivity.O;
                    if (wx8Var3 != null) {
                        ana anaVar = wx8Var3.b0;
                        if (anaVar != null && anaVar.h()) {
                            anaVar.j();
                        }
                        dna dnaVar = wx8Var3.c0;
                        if (dnaVar != null && dnaVar.f) {
                            wx8Var3.v1(true);
                            break;
                        }
                    }
                }
                break;
            case 4:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                h49 h49Var = (h49) obj;
                boolean z2 = h49Var.J;
                sla slaVar = h49Var.K;
                if (i != -1) {
                    if (i == 1 && h49Var.getParentActivity() != null) {
                        va6 a = b49.a();
                        a.o(h49Var.w);
                        String obj2 = h49Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = h49Var.w == 3 ? 0 : Utilities.z(h49Var.a[1].getText().toString()).intValue();
                        String obj3 = h49Var.w == 1 ? h49Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = h49Var.w == 1 ? h49Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = h49Var.w != 1 ? h49Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        slaVar.a = a.c();
                        SharedPreferences e1 = kh7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            tla.a(slaVar);
                            tla.w1 = slaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            tla.y();
                        }
                        if (z2 || tla.w1 == slaVar) {
                            slaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, slaVar.a);
                        }
                        edit.commit();
                        rt7.e().k(rt7.F4, new Object[0]);
                        h49Var.finishFragment();
                        break;
                    }
                } else {
                    h49Var.finishFragment();
                    break;
                }
                break;
            case 6:
                q79 q79Var = (q79) obj;
                ArrayList arrayList = q79Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q79Var.getResourceProvider(), q79Var.getParentActivity());
                            String G = ag6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = G;
                            qdVar.U = ag6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(ag6.M0(2131745995, null), new r58((Object) this, (byte) 23));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            q79Var.showDialog(qdVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) q79Var).currentAccount;
                        t79 c = u79.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = q79Var.getParentActivity();
                            i3 = ((e) q79Var).currentAccount;
                            hvbVar = ((e) q79Var).resourceProvider;
                            q79.h0(parentActivity, i3, null, c, hvbVar, new hr0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    q79Var.e0();
                    break;
                } else {
                    q79Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((eb9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((ek9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((vk9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((bw9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 14:
                nia niaVar = (nia) obj;
                if (i != -1) {
                    if (i == 2) {
                        niaVar.k0(new gm6(null));
                        break;
                    }
                } else if (!niaVar.O) {
                    niaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", niaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    niaVar.presentFragment(new l69(bundle2));
                    break;
                }
                break;
            case 15:
                ((fla) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((c9b) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.o0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((kmb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                lyb lybVar = (lyb) obj;
                if (i != -1) {
                    if (i == 1) {
                        lybVar.e0();
                        break;
                    }
                } else {
                    lybVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((i0c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((o4c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((l7c) obj).finishFragment();
                    break;
                }
                break;
            case 23:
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
            case 24:
                if (i == -1) {
                    ((chc) obj).finishFragment();
                    break;
                }
                break;
            case 25:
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
            case 26:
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
                x1d x1dVar = (x1d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            x1dVar.t0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = x1dVar.getParentActivity();
                        i4 = ((e) x1dVar).currentAccount;
                        pyc.O0(i4, x1dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    x1dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
