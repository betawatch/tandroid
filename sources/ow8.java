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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ow8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ow8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        wy8 wy8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        yxb yxbVar;
        int i4;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((qw8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((uw8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((quc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        wy8 wy8Var2 = profileActivity.O;
                        if (wy8Var2 == null || !wy8Var2.F(true)) {
                            if (!profileActivity.J0 && (wy8Var = profileActivity.O) != null && wy8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new v89(bundle));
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
                    wy8 wy8Var3 = profileActivity.O;
                    if (wy8Var3 != null) {
                        lpa lpaVar = wy8Var3.b0;
                        if (lpaVar != null && lpaVar.h()) {
                            lpaVar.j();
                        }
                        ppa ppaVar = wy8Var3.c0;
                        if (ppaVar != null && ppaVar.f) {
                            wy8Var3.v1(true);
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
                t69 t69Var = (t69) obj;
                boolean z2 = t69Var.J;
                foa foaVar = t69Var.K;
                if (i != -1) {
                    if (i == 1 && t69Var.getParentActivity() != null) {
                        cd6 a = o69.a();
                        a.o(t69Var.w);
                        String obj2 = t69Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = t69Var.w == 3 ? 0 : Utilities.z(t69Var.a[1].getText().toString()).intValue();
                        String obj3 = t69Var.w == 1 ? t69Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = t69Var.w == 1 ? t69Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = t69Var.w != 1 ? t69Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        foaVar.a = a.c();
                        SharedPreferences e1 = lj7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            goa.a(foaVar);
                            goa.x1 = foaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            goa.y();
                        }
                        if (z2 || goa.x1 == foaVar) {
                            foaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, foaVar.a);
                        }
                        edit.commit();
                        rv7.e().k(rv7.F4, new Object[0]);
                        t69Var.finishFragment();
                        break;
                    }
                } else {
                    t69Var.finishFragment();
                    break;
                }
                break;
            case 6:
                z99 z99Var = (z99) obj;
                ArrayList arrayList = z99Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z99Var.getResourceProvider(), z99Var.getParentActivity());
                            String G = hi6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            deVar.U = hi6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(hi6.M0(2131745963, null), new x78((Object) this, (byte) 23));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            z99Var.showDialog(deVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) z99Var).currentAccount;
                        ca9 c = da9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = z99Var.getParentActivity();
                            i3 = ((e) z99Var).currentAccount;
                            yxbVar = ((e) z99Var).resourceProvider;
                            z99.i0(parentActivity, i3, null, c, yxbVar, new sr0((Object) this, intValue, (byte) 5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    z99Var.f0();
                    break;
                } else {
                    z99Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((od9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((hm9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((ym9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((iy9) obj).finishFragment();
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
                zka zkaVar = (zka) obj;
                if (i != -1) {
                    if (i == 2) {
                        zkaVar.l0(new oo6(null));
                        break;
                    }
                } else if (!zkaVar.O) {
                    zkaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", zkaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    zkaVar.presentFragment(new v89(bundle2));
                    break;
                }
                break;
            case 15:
                ((tna) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((sbb) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.p0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((cpb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                f1c f1cVar = (f1c) obj;
                if (i != -1) {
                    if (i == 1) {
                        f1cVar.f0();
                        break;
                    }
                } else {
                    f1cVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((e3c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((j7c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((fac) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        twoStepVerificationActivity.z0();
                        break;
                    }
                } else if (twoStepVerificationActivity.Y < 0) {
                    twoStepVerificationActivity.finishFragment();
                    break;
                } else {
                    twoStepVerificationActivity.D0();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((tjc) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.i0(true);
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
                        usersSelectActivity.d0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                t4d t4dVar = (t4d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            t4dVar.u0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = t4dVar.getParentActivity();
                        i4 = ((e) t4dVar).currentAccount;
                        i1d.P0(i4, t4dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    t4dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
