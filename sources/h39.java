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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h39 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        s59 s59Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        f6c f6cVar;
        int i4;
        byte b = this.a;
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
                    ((m39) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((q39) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((c5d) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        s59 s59Var2 = profileActivity.R;
                        if (s59Var2 == null || !s59Var2.E(true)) {
                            if (!profileActivity.M0 && (s59Var = profileActivity.R) != null && s59Var.t0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new tf9(bundle));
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
                    s59 s59Var3 = profileActivity.R;
                    if (s59Var3 != null) {
                        mxa mxaVar = s59Var3.O;
                        if (mxaVar != null && mxaVar.h()) {
                            mxaVar.j();
                        }
                        pxa pxaVar = s59Var3.P;
                        if (pxaVar != null && pxaVar.f) {
                            s59Var3.v1(true);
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
                od9 od9Var = (od9) obj;
                boolean z2 = od9Var.M;
                gwa gwaVar = od9Var.N;
                if (i != -1) {
                    if (i == 1 && od9Var.getParentActivity() != null) {
                        ji6 a = jd9.a();
                        a.o(od9Var.w);
                        String obj2 = od9Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = od9Var.w == 3 ? 0 : Utilities.z(od9Var.a[1].getText().toString()).intValue();
                        String obj3 = od9Var.w == 1 ? od9Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = od9Var.w == 1 ? od9Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = od9Var.w != 1 ? od9Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        gwaVar.a = a.c();
                        SharedPreferences e1 = ep7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            hwa.a(gwaVar);
                            hwa.x1 = gwaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            hwa.y();
                        }
                        if (z2 || hwa.x1 == gwaVar) {
                            gwaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, gwaVar.a);
                        }
                        edit.commit();
                        v18.e().k(v18.F4, new Object[0]);
                        od9Var.finishFragment();
                        break;
                    }
                } else {
                    od9Var.finishFragment();
                    break;
                }
                break;
            case 7:
                xg9 xg9Var = (xg9) obj;
                ArrayList arrayList = xg9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xg9Var.getResourceProvider(), xg9Var.getParentActivity());
                            String G = on6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = G;
                            eeVar.X = on6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(on6.M0(2131745927, null), new td8(this, (byte) 25));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            xg9Var.showDialog(eeVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) xg9Var).currentAccount;
                        ah9 c = bh9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = xg9Var.getParentActivity();
                            i3 = ((e) xg9Var).currentAccount;
                            f6cVar = ((e) xg9Var).resourceProvider;
                            xg9.o0(parentActivity, i3, null, c, f6cVar, new is0((Object) this, intValue, (byte) 5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    xg9Var.l0();
                    break;
                } else {
                    xg9Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((mk9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((it9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((au9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((s5a) obj).finishFragment();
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
                ata ataVar = (ata) obj;
                if (i != -1) {
                    if (i == 2) {
                        ataVar.r0(new xt6(null));
                        break;
                    }
                } else if (!ataVar.R) {
                    ataVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", ataVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    ataVar.presentFragment(new tf9(bundle2));
                    break;
                }
                break;
            case 16:
                ((tva) obj).onBackPressed();
                break;
            case 17:
                if (i == -1) {
                    ((njb) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.v0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((hxb) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                o9c o9cVar = (o9c) obj;
                if (i != -1) {
                    if (i == 1) {
                        o9cVar.l0();
                        break;
                    }
                } else {
                    o9cVar.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((qbc) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((ufc) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((sic) obj).finishFragment();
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
                    ((msc) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == 1) {
                    ((wsc) obj).dismiss();
                    break;
                }
                break;
            case 27:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.o0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 28:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.j0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                ffd ffdVar = (ffd) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            ffdVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = ffdVar.getParentActivity();
                        i4 = ((e) ffdVar).currentAccount;
                        vbd.W0(i4, ffdVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    ffdVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
