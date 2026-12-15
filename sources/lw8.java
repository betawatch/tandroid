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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lw8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        sy8 sy8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        rxb rxbVar;
        int i4;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((nw8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((rw8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((iuc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        sy8 sy8Var2 = profileActivity.O;
                        if (sy8Var2 == null || !sy8Var2.F(true)) {
                            if (!profileActivity.J0 && (sy8Var = profileActivity.O) != null && sy8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new s89(bundle));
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
                    sy8 sy8Var3 = profileActivity.O;
                    if (sy8Var3 != null) {
                        ipa ipaVar = sy8Var3.b0;
                        if (ipaVar != null && ipaVar.h()) {
                            ipaVar.j();
                        }
                        mpa mpaVar = sy8Var3.c0;
                        if (mpaVar != null && mpaVar.f) {
                            sy8Var3.v1(true);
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
                q69 q69Var = (q69) obj;
                boolean z2 = q69Var.J;
                coa coaVar = q69Var.K;
                if (i != -1) {
                    if (i == 1 && q69Var.getParentActivity() != null) {
                        ad6 a = l69.a();
                        a.o(q69Var.w);
                        String obj2 = q69Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = q69Var.w == 3 ? 0 : Utilities.z(q69Var.a[1].getText().toString()).intValue();
                        String obj3 = q69Var.w == 1 ? q69Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = q69Var.w == 1 ? q69Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = q69Var.w != 1 ? q69Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        coaVar.a = a.c();
                        SharedPreferences e1 = ij7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            doa.a(coaVar);
                            doa.x1 = coaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            doa.y();
                        }
                        if (z2 || doa.x1 == coaVar) {
                            coaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, coaVar.a);
                        }
                        edit.commit();
                        ov7.e().k(ov7.F4, new Object[0]);
                        q69Var.finishFragment();
                        break;
                    }
                } else {
                    q69Var.finishFragment();
                    break;
                }
                break;
            case 6:
                w99 w99Var = (w99) obj;
                ArrayList arrayList = w99Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w99Var.getResourceProvider(), w99Var.getParentActivity());
                            String G = fi6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            deVar.U = fi6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(fi6.M0(2131745963, null), new u78((Object) this, (byte) 23));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            w99Var.showDialog(deVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) w99Var).currentAccount;
                        z99 c = aa9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = w99Var.getParentActivity();
                            i3 = ((e) w99Var).currentAccount;
                            rxbVar = ((e) w99Var).resourceProvider;
                            w99.i0(parentActivity, i3, null, c, rxbVar, new sr0((Object) this, intValue, (byte) 5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    w99Var.f0();
                    break;
                } else {
                    w99Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((ld9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((em9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((vm9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((fy9) obj).finishFragment();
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
                wka wkaVar = (wka) obj;
                if (i != -1) {
                    if (i == 2) {
                        wkaVar.l0(new mo6(null));
                        break;
                    }
                } else if (!wkaVar.O) {
                    wkaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", wkaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    wkaVar.presentFragment(new s89(bundle2));
                    break;
                }
                break;
            case 15:
                ((qna) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((pbb) obj).finishFragment();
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
                    ((vob) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                y0c y0cVar = (y0c) obj;
                if (i != -1) {
                    if (i == 1) {
                        y0cVar.f0();
                        break;
                    }
                } else {
                    y0cVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((w2c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((c7c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((y9c) obj).finishFragment();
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
                    ((mjc) obj).finishFragment();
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
                j4d j4dVar = (j4d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            j4dVar.u0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = j4dVar.getParentActivity();
                        i4 = ((e) j4dVar).currentAccount;
                        z0d.P0(i4, j4dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    j4dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
