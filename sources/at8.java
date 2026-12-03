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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class at8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ at8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a aVar;
        a aVar2;
        int i2;
        int i3;
        rtb rtbVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((ct8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((gt8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((jqc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == -1) {
                    pw8 pw8Var = profileActivity.O;
                    if (pw8Var == null || !pw8Var.E(true)) {
                        if (!profileActivity.J0) {
                            profileActivity.finishFragment();
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new b59(bundle));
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
                y29 y29Var = (y29) obj;
                boolean z2 = y29Var.J;
                kka kkaVar = y29Var.K;
                if (i != -1) {
                    if (i == 1 && y29Var.getParentActivity() != null) {
                        ja6 a = s29.a();
                        a.o(y29Var.w);
                        String obj2 = y29Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = y29Var.w == 3 ? 0 : Utilities.z(y29Var.a[1].getText().toString()).intValue();
                        String obj3 = y29Var.w == 1 ? y29Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = y29Var.w == 1 ? y29Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = y29Var.w != 1 ? y29Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        kkaVar.a = a.c();
                        SharedPreferences e1 = yg7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            lka.a(kkaVar);
                            lka.w1 = kkaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            lka.y();
                        }
                        if (z2 || lka.w1 == kkaVar) {
                            kkaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, kkaVar.a);
                        }
                        edit.commit();
                        ds7.e().k(ds7.D4, new Object[0]);
                        y29Var.finishFragment();
                        break;
                    }
                } else {
                    y29Var.finishFragment();
                    break;
                }
                break;
            case 6:
                g69 g69Var = (g69) obj;
                ArrayList arrayList = g69Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g69Var.getResourceProvider(), g69Var.getParentActivity());
                            String G = of6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = G;
                            pdVar.U = of6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(of6.M0(2131746035, null), new h48((Object) this, (byte) 23));
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            g69Var.showDialog(pdVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) g69Var).currentAccount;
                        j69 c = k69.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = g69Var.getParentActivity();
                            i3 = ((e) g69Var).currentAccount;
                            rtbVar = ((e) g69Var).resourceProvider;
                            g69.h0(parentActivity, i3, null, c, rtbVar, new gr0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    g69Var.e0();
                    break;
                } else {
                    g69Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((v99) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((xi9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((oj9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((tu9) obj).finishFragment();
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
                fha fhaVar = (fha) obj;
                if (i != -1) {
                    if (i == 2) {
                        fhaVar.k0(new ul6(null));
                        break;
                    }
                } else if (!fhaVar.O) {
                    fhaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", fhaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    fhaVar.presentFragment(new b59(bundle2));
                    break;
                }
                break;
            case 15:
                ((yja) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((o7b) obj).finishFragment();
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
                    ((wkb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                uwb uwbVar = (uwb) obj;
                if (i != -1) {
                    if (i == 1) {
                        uwbVar.e0();
                        break;
                    }
                } else {
                    uwbVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((syb) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((z2c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((w5c) obj).finishFragment();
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
                    ((mfc) obj).finishFragment();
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
                j0d j0dVar = (j0d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            j0dVar.t0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = j0dVar.getParentActivity();
                        i4 = ((e) j0dVar).currentAccount;
                        xwc.O0(i4, j0dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    j0dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
