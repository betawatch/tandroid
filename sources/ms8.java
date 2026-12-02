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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ms8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ms8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a aVar;
        a aVar2;
        int i2;
        int i3;
        atb atbVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((os8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((ss8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((ppc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == -1) {
                    zv8 zv8Var = profileActivity.O;
                    if (zv8Var == null || !zv8Var.E(true)) {
                        if (!profileActivity.J0) {
                            profileActivity.finishFragment();
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new l49(bundle));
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
                i29 i29Var = (i29) obj;
                boolean z2 = i29Var.J;
                vja vjaVar = i29Var.K;
                if (i != -1) {
                    if (i == 1 && i29Var.getParentActivity() != null) {
                        q96 a = c29.a();
                        a.o(i29Var.w);
                        String obj2 = i29Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = i29Var.w == 3 ? 0 : Utilities.z(i29Var.a[1].getText().toString()).intValue();
                        String obj3 = i29Var.w == 1 ? i29Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = i29Var.w == 1 ? i29Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = i29Var.w != 1 ? i29Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        vjaVar.a = a.c();
                        SharedPreferences e1 = fg7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            wja.a(vjaVar);
                            wja.x1 = vjaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            wja.y();
                        }
                        if (z2 || wja.x1 == vjaVar) {
                            vjaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, vjaVar.a);
                        }
                        edit.commit();
                        or7.e().k(or7.D4, new Object[0]);
                        i29Var.finishFragment();
                        break;
                    }
                } else {
                    i29Var.finishFragment();
                    break;
                }
                break;
            case 6:
                p59 p59Var = (p59) obj;
                ArrayList arrayList = p59Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p59Var.getResourceProvider(), p59Var.getParentActivity());
                            String G = ue6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = G;
                            hdVar.U = ue6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(ue6.M0(2131746035, null), new s38((Object) this, (byte) 23));
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            p59Var.showDialog(hdVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) p59Var).currentAccount;
                        s59 c = t59.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = p59Var.getParentActivity();
                            i3 = ((e) p59Var).currentAccount;
                            atbVar = ((e) p59Var).resourceProvider;
                            p59.h0(parentActivity, i3, null, c, atbVar, new uq0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    p59Var.e0();
                    break;
                } else {
                    p59Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((f99) obj).finishFragment();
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
                    ((eu9) obj).finishFragment();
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
                rga rgaVar = (rga) obj;
                if (i != -1) {
                    if (i == 2) {
                        rgaVar.k0(new al6(null));
                        break;
                    }
                } else if (!rgaVar.O) {
                    rgaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", rgaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    rgaVar.presentFragment(new l49(bundle2));
                    break;
                }
                break;
            case 15:
                ((jja) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((w6b) obj).finishFragment();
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
                    ((ekb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                cwb cwbVar = (cwb) obj;
                if (i != -1) {
                    if (i == 1) {
                        cwbVar.e0();
                        break;
                    }
                } else {
                    cwbVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((ayb) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((h2c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((e5c) obj).finishFragment();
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
                    ((sec) obj).finishFragment();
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
                pzc pzcVar = (pzc) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            pzcVar.t0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = pzcVar.getParentActivity();
                        i4 = ((e) pzcVar).currentAccount;
                        dwc.O0(i4, pzcVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    pzcVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
