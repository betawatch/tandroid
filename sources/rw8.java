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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rw8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        zy8 zy8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        cyb cybVar;
        int i4;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((tw8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((xw8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((uuc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        zy8 zy8Var2 = profileActivity.O;
                        if (zy8Var2 == null || !zy8Var2.F(true)) {
                            if (!profileActivity.J0 && (zy8Var = profileActivity.O) != null && zy8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new y89(bundle));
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
                    zy8 zy8Var3 = profileActivity.O;
                    if (zy8Var3 != null) {
                        opa opaVar = zy8Var3.b0;
                        if (opaVar != null && opaVar.h()) {
                            opaVar.j();
                        }
                        spa spaVar = zy8Var3.c0;
                        if (spaVar != null && spaVar.f) {
                            zy8Var3.v1(true);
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
                w69 w69Var = (w69) obj;
                boolean z2 = w69Var.J;
                ioa ioaVar = w69Var.K;
                if (i != -1) {
                    if (i == 1 && w69Var.getParentActivity() != null) {
                        fd6 a = r69.a();
                        a.o(w69Var.w);
                        String obj2 = w69Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = w69Var.w == 3 ? 0 : Utilities.z(w69Var.a[1].getText().toString()).intValue();
                        String obj3 = w69Var.w == 1 ? w69Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = w69Var.w == 1 ? w69Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = w69Var.w != 1 ? w69Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        ioaVar.a = a.c();
                        SharedPreferences e1 = oj7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            joa.a(ioaVar);
                            joa.x1 = ioaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            joa.y();
                        }
                        if (z2 || joa.x1 == ioaVar) {
                            ioaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, ioaVar.a);
                        }
                        edit.commit();
                        uv7.e().k(uv7.F4, new Object[0]);
                        w69Var.finishFragment();
                        break;
                    }
                } else {
                    w69Var.finishFragment();
                    break;
                }
                break;
            case 6:
                ca9 ca9Var = (ca9) obj;
                ArrayList arrayList = ca9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ca9Var.getResourceProvider(), ca9Var.getParentActivity());
                            String G = ki6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            deVar.U = ki6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(ki6.M0(2131745963, null), new a88((Object) this, (byte) 23));
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            ca9Var.showDialog(deVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) ca9Var).currentAccount;
                        fa9 c = ga9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = ca9Var.getParentActivity();
                            i3 = ((e) ca9Var).currentAccount;
                            cybVar = ((e) ca9Var).resourceProvider;
                            ca9.i0(parentActivity, i3, null, c, cybVar, new sr0((Object) this, intValue, (byte) 5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    ca9Var.f0();
                    break;
                } else {
                    ca9Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((rd9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((km9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((bn9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((ly9) obj).finishFragment();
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
                cla claVar = (cla) obj;
                if (i != -1) {
                    if (i == 2) {
                        claVar.l0(new ro6(null));
                        break;
                    }
                } else if (!claVar.O) {
                    claVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", claVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    claVar.presentFragment(new y89(bundle2));
                    break;
                }
                break;
            case 15:
                ((wna) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((vbb) obj).finishFragment();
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
                    ((ipb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                j1c j1cVar = (j1c) obj;
                if (i != -1) {
                    if (i == 1) {
                        j1cVar.f0();
                        break;
                    }
                } else {
                    j1cVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((i3c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((n7c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((jac) obj).finishFragment();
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
                    ((xjc) obj).finishFragment();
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
                x4d x4dVar = (x4d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            x4dVar.u0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = x4dVar.getParentActivity();
                        i4 = ((e) x4dVar).currentAccount;
                        m1d.P0(i4, x4dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    x4dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
