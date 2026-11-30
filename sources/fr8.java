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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fr8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a aVar;
        a aVar2;
        int i2;
        int i3;
        trb trbVar;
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
                    ((jr8) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((nr8) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((hoc) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == -1) {
                    vu8 vu8Var = profileActivity.O;
                    if (vu8Var == null || !vu8Var.E(true)) {
                        if (!profileActivity.J0) {
                            profileActivity.finishFragment();
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new h39(bundle));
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
                e19 e19Var = (e19) obj;
                boolean z2 = e19Var.J;
                pia piaVar = e19Var.K;
                if (i != -1) {
                    if (i == 1 && e19Var.getParentActivity() != null) {
                        s86 a = y09.a();
                        a.o(e19Var.w);
                        String obj2 = e19Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = e19Var.w == 3 ? 0 : Utilities.z(e19Var.a[1].getText().toString()).intValue();
                        String obj3 = e19Var.w == 1 ? e19Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = e19Var.w == 1 ? e19Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = e19Var.w != 1 ? e19Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        piaVar.a = a.c();
                        SharedPreferences e1 = ef7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            qia.a(piaVar);
                            qia.x1 = piaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            qia.y();
                        }
                        if (z2 || qia.x1 == piaVar) {
                            piaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, piaVar.a);
                        }
                        edit.commit();
                        lq7.e().k(lq7.D4, new Object[0]);
                        e19Var.finishFragment();
                        break;
                    }
                } else {
                    e19Var.finishFragment();
                    break;
                }
                break;
            case 7:
                l49 l49Var = (l49) obj;
                ArrayList arrayList = l49Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l49Var.getResourceProvider(), l49Var.getParentActivity());
                            String G = xd6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = G;
                            idVar.U = xd6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(xd6.M0(2131746040, null), new o28((Object) this, (byte) 23));
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            l49Var.showDialog(idVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) l49Var).currentAccount;
                        o49 c = p49.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = l49Var.getParentActivity();
                            i3 = ((e) l49Var).currentAccount;
                            trbVar = ((e) l49Var).resourceProvider;
                            l49.g0(parentActivity, i3, null, c, trbVar, new jq0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    l49Var.d0();
                    break;
                } else {
                    l49Var.finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((b89) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((eh9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((vh9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((bt9) obj).finishFragment();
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
                mfa mfaVar = (mfa) obj;
                if (i != -1) {
                    if (i == 2) {
                        mfaVar.j0(new dk6(null));
                        break;
                    }
                } else if (!mfaVar.O) {
                    mfaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", mfaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    mfaVar.presentFragment(new h39(bundle2));
                    break;
                }
                break;
            case 16:
                ((dia) obj).onBackPressed();
                break;
            case 17:
                if (i == -1) {
                    ((q5b) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.n0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((yib) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                vub vubVar = (vub) obj;
                if (i != -1) {
                    if (i == 1) {
                        vubVar.d0();
                        break;
                    }
                } else {
                    vubVar.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((swb) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((y0c) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((x3c) obj).finishFragment();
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
                        twoStepVerificationActivity.B0();
                        break;
                    }
                }
                break;
            case 25:
                if (i == -1) {
                    ((ldc) obj).finishFragment();
                    break;
                }
                break;
            case 26:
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
            case 27:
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
                kyc kycVar = (kyc) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            kycVar.s0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = kycVar.getParentActivity();
                        i4 = ((e) kycVar).currentAccount;
                        zuc.N0(i4, kycVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    kycVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
