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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bt8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        a aVar;
        a aVar2;
        int i2;
        int i3;
        stb stbVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((dt8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((ht8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((kqc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i == -1) {
                    qw8 qw8Var = profileActivity.O;
                    if (qw8Var == null || !qw8Var.E(true)) {
                        if (!profileActivity.J0) {
                            profileActivity.finishFragment();
                            break;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", profileActivity.f1);
                            bundle.putLong("user_id", profileActivity.e1);
                            profileActivity.presentFragment(new c59(bundle));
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
                z29 z29Var = (z29) obj;
                boolean z2 = z29Var.J;
                lka lkaVar = z29Var.K;
                if (i != -1) {
                    if (i == 1 && z29Var.getParentActivity() != null) {
                        ka6 a = t29.a();
                        a.o(z29Var.w);
                        String obj2 = z29Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = z29Var.w == 3 ? 0 : Utilities.z(z29Var.a[1].getText().toString()).intValue();
                        String obj3 = z29Var.w == 1 ? z29Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = z29Var.w == 1 ? z29Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = z29Var.w != 1 ? z29Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        lkaVar.a = a.c();
                        SharedPreferences e1 = zg7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            mka.a(lkaVar);
                            mka.w1 = lkaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            mka.y();
                        }
                        if (z2 || mka.w1 == lkaVar) {
                            lkaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, lkaVar.a);
                        }
                        edit.commit();
                        es7.e().k(es7.D4, new Object[0]);
                        z29Var.finishFragment();
                        break;
                    }
                } else {
                    z29Var.finishFragment();
                    break;
                }
                break;
            case 6:
                h69 h69Var = (h69) obj;
                ArrayList arrayList = h69Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h69Var.getResourceProvider(), h69Var.getParentActivity());
                            String G = pf6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = G;
                            pdVar.U = pf6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(pf6.M0(2131746035, null), new i48((Object) this, (byte) 23));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            h69Var.showDialog(pdVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) h69Var).currentAccount;
                        k69 c = l69.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = h69Var.getParentActivity();
                            i3 = ((e) h69Var).currentAccount;
                            stbVar = ((e) h69Var).resourceProvider;
                            h69.h0(parentActivity, i3, null, c, stbVar, new gr0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    h69Var.e0();
                    break;
                } else {
                    h69Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((w99) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((yi9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((pj9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((uu9) obj).finishFragment();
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
                gha ghaVar = (gha) obj;
                if (i != -1) {
                    if (i == 2) {
                        ghaVar.k0(new vl6(null));
                        break;
                    }
                } else if (!ghaVar.O) {
                    ghaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", ghaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    ghaVar.presentFragment(new c59(bundle2));
                    break;
                }
                break;
            case 15:
                ((zja) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((p7b) obj).finishFragment();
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
                    ((xkb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                vwb vwbVar = (vwb) obj;
                if (i != -1) {
                    if (i == 1) {
                        vwbVar.e0();
                        break;
                    }
                } else {
                    vwbVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((tyb) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((a3c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((x5c) obj).finishFragment();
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
                    ((nfc) obj).finishFragment();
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
                k0d k0dVar = (k0d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            k0dVar.t0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = k0dVar.getParentActivity();
                        i4 = ((e) k0dVar).currentAccount;
                        ywc.O0(i4, k0dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    k0dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
