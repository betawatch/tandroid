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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ls8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ls8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a aVar;
        a aVar2;
        int i2;
        int i3;
        ysb ysbVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((ns8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((rs8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((mpc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == -1) {
                    yv8 yv8Var = profileActivity.O;
                    if (yv8Var == null || !yv8Var.E(true)) {
                        if (!profileActivity.J0) {
                            profileActivity.finishFragment();
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new j49(bundle));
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
            case 4:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                h29 h29Var = (h29) obj;
                boolean z2 = h29Var.J;
                uja ujaVar = h29Var.K;
                if (i != -1) {
                    if (i == 1 && h29Var.getParentActivity() != null) {
                        q96 a = b29.a();
                        a.o(h29Var.w);
                        String obj2 = h29Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = h29Var.w == 3 ? 0 : Utilities.z(h29Var.a[1].getText().toString()).intValue();
                        String obj3 = h29Var.w == 1 ? h29Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = h29Var.w == 1 ? h29Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = h29Var.w != 1 ? h29Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        ujaVar.a = a.c();
                        SharedPreferences e1 = fg7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            vja.a(ujaVar);
                            vja.x1 = ujaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            vja.y();
                        }
                        if (z2 || vja.x1 == ujaVar) {
                            ujaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, ujaVar.a);
                        }
                        edit.commit();
                        nr7.e().k(nr7.D4, new Object[0]);
                        h29Var.finishFragment();
                        break;
                    }
                } else {
                    h29Var.finishFragment();
                    break;
                }
                break;
            case 6:
                n59 n59Var = (n59) obj;
                ArrayList arrayList = n59Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n59Var.getResourceProvider(), n59Var.getParentActivity());
                            String G = ve6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = G;
                            hdVar.U = ve6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(ve6.M0(2131746040, null), new d38((Object) this, (byte) 24));
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            n59Var.showDialog(hdVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) n59Var).currentAccount;
                        q59 c = r59.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = n59Var.getParentActivity();
                            i3 = ((e) n59Var).currentAccount;
                            ysbVar = ((e) n59Var).resourceProvider;
                            n59.g0(parentActivity, i3, null, c, ysbVar, new uq0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    n59Var.d0();
                    break;
                } else {
                    n59Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((d99) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((ii9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((zi9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((du9) obj).finishFragment();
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
                qga qgaVar = (qga) obj;
                if (i != -1) {
                    if (i == 2) {
                        qgaVar.j0(new bl6(null));
                        break;
                    }
                } else if (!qgaVar.O) {
                    qgaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", qgaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    qgaVar.presentFragment(new j49(bundle2));
                    break;
                }
                break;
            case 15:
                ((ija) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((v6b) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.n0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((dkb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                awb awbVar = (awb) obj;
                if (i != -1) {
                    if (i == 1) {
                        awbVar.d0();
                        break;
                    }
                } else {
                    awbVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((zxb) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((f2c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((c5c) obj).finishFragment();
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
                        twoStepVerificationActivity.B0();
                        break;
                    }
                }
                break;
            case 24:
                if (i == -1) {
                    ((qec) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.g0(true);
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
                        usersSelectActivity.b0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                nzc nzcVar = (nzc) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            nzcVar.s0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = nzcVar.getParentActivity();
                        i4 = ((e) nzcVar).currentAccount;
                        cwc.N0(i4, nzcVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    nzcVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
