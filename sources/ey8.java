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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ey8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ey8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        o09 o09Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        k0c k0cVar;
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
                    ((iy8) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((my8) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((byc) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        o09 o09Var2 = profileActivity.O;
                        if (o09Var2 == null || !o09Var2.E(true)) {
                            if (!profileActivity.J0 && (o09Var = profileActivity.O) != null && o09Var.u0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new sa9(bundle));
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
                    o09 o09Var3 = profileActivity.O;
                    if (o09Var3 != null) {
                        mra mraVar = o09Var3.L;
                        if (mraVar != null && mraVar.h()) {
                            mraVar.j();
                        }
                        pra praVar = o09Var3.M;
                        if (praVar != null && praVar.f) {
                            o09Var3.w1(true);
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
                q89 q89Var = (q89) obj;
                boolean z2 = q89Var.J;
                gqa gqaVar = q89Var.K;
                if (i != -1) {
                    if (i == 1 && q89Var.getParentActivity() != null) {
                        rd6 a = l89.a();
                        a.o(q89Var.w);
                        String obj2 = q89Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = q89Var.w == 3 ? 0 : Utilities.z(q89Var.a[1].getText().toString()).intValue();
                        String obj3 = q89Var.w == 1 ? q89Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = q89Var.w == 1 ? q89Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = q89Var.w != 1 ? q89Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        gqaVar.a = a.c();
                        SharedPreferences e1 = pk7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            hqa.a(gqaVar);
                            hqa.y1 = gqaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            hqa.A();
                        }
                        if (z2 || hqa.y1 == gqaVar) {
                            gqaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, gqaVar.a);
                        }
                        edit.commit();
                        xw7.e().k(xw7.I4, new Object[0]);
                        q89Var.finishFragment();
                        break;
                    }
                } else {
                    q89Var.finishFragment();
                    break;
                }
                break;
            case 7:
                xb9 xb9Var = (xb9) obj;
                ArrayList arrayList = xb9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xb9Var.getResourceProvider(), xb9Var.getParentActivity());
                            String G = wi6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            deVar.U = wi6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(wi6.M0(2131745913, null), new e78(this, (byte) 26));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            xb9Var.showDialog(deVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) xb9Var).currentAccount;
                        ac9 c = bc9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = xb9Var.getParentActivity();
                            i3 = ((e) xb9Var).currentAccount;
                            k0cVar = ((e) xb9Var).resourceProvider;
                            xb9.h0(parentActivity, i3, null, c, k0cVar, new qr0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    xb9Var.e0();
                    break;
                } else {
                    xb9Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((mf9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((ho9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((yo9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((f0a) obj).finishFragment();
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
                bna bnaVar = (bna) obj;
                if (i != -1) {
                    if (i == 2) {
                        bnaVar.k0(new fp6(null));
                        break;
                    }
                } else if (!bnaVar.O) {
                    bnaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", bnaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    bnaVar.presentFragment(new sa9(bundle2));
                    break;
                }
                break;
            case 16:
                ((tpa) obj).onBackPressed();
                break;
            case 17:
                if (i == -1) {
                    ((pdb) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.p0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((orb) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                t3c t3cVar = (t3c) obj;
                if (i != -1) {
                    if (i == 1) {
                        t3cVar.e0();
                        break;
                    }
                } else {
                    t3cVar.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((x5c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((cac) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((ycc) obj).finishFragment();
                    break;
                }
                break;
            case 24:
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
            case 25:
                if (i == -1) {
                    ((lmc) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == 1) {
                    ((wmc) obj).dismiss();
                    break;
                }
                break;
            case 27:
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
            case 28:
                if (i == -1) {
                    ((dpc) obj).dismiss();
                    break;
                }
                break;
            default:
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
        }
    }
}
