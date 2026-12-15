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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pw8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        xy8 xy8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        ayb aybVar;
        int i4;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((rw8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((vw8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((suc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        xy8 xy8Var2 = profileActivity.O;
                        if (xy8Var2 == null || !xy8Var2.F(true)) {
                            if (!profileActivity.J0 && (xy8Var = profileActivity.O) != null && xy8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new w89(bundle));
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
                    xy8 xy8Var3 = profileActivity.O;
                    if (xy8Var3 != null) {
                        mpa mpaVar = xy8Var3.b0;
                        if (mpaVar != null && mpaVar.h()) {
                            mpaVar.j();
                        }
                        qpa qpaVar = xy8Var3.c0;
                        if (qpaVar != null && qpaVar.f) {
                            xy8Var3.v1(true);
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
                u69 u69Var = (u69) obj;
                boolean z2 = u69Var.J;
                goa goaVar = u69Var.K;
                if (i != -1) {
                    if (i == 1 && u69Var.getParentActivity() != null) {
                        dd6 a = p69.a();
                        a.o(u69Var.w);
                        String obj2 = u69Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = u69Var.w == 3 ? 0 : Utilities.z(u69Var.a[1].getText().toString()).intValue();
                        String obj3 = u69Var.w == 1 ? u69Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = u69Var.w == 1 ? u69Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = u69Var.w != 1 ? u69Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        goaVar.a = a.c();
                        SharedPreferences e1 = mj7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            hoa.a(goaVar);
                            hoa.x1 = goaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            hoa.y();
                        }
                        if (z2 || hoa.x1 == goaVar) {
                            goaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, goaVar.a);
                        }
                        edit.commit();
                        sv7.e().k(sv7.F4, new Object[0]);
                        u69Var.finishFragment();
                        break;
                    }
                } else {
                    u69Var.finishFragment();
                    break;
                }
                break;
            case 6:
                aa9 aa9Var = (aa9) obj;
                ArrayList arrayList = aa9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aa9Var.getResourceProvider(), aa9Var.getParentActivity());
                            String G = ii6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            deVar.U = ii6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(ii6.M0(2131745963, null), new y78((Object) this, (byte) 23));
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            aa9Var.showDialog(deVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) aa9Var).currentAccount;
                        da9 c = ea9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = aa9Var.getParentActivity();
                            i3 = ((e) aa9Var).currentAccount;
                            aybVar = ((e) aa9Var).resourceProvider;
                            aa9.i0(parentActivity, i3, null, c, aybVar, new sr0((Object) this, intValue, (byte) 5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    aa9Var.f0();
                    break;
                } else {
                    aa9Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((pd9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((im9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((zm9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((jy9) obj).finishFragment();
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
                ala alaVar = (ala) obj;
                if (i != -1) {
                    if (i == 2) {
                        alaVar.l0(new po6(null));
                        break;
                    }
                } else if (!alaVar.O) {
                    alaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", alaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    alaVar.presentFragment(new w89(bundle2));
                    break;
                }
                break;
            case 15:
                ((una) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((tbb) obj).finishFragment();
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
                    ((gpb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                h1c h1cVar = (h1c) obj;
                if (i != -1) {
                    if (i == 1) {
                        h1cVar.f0();
                        break;
                    }
                } else {
                    h1cVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((g3c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((l7c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((hac) obj).finishFragment();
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
                    ((vjc) obj).finishFragment();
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
                v4d v4dVar = (v4d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            v4dVar.u0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = v4dVar.getParentActivity();
                        i4 = ((e) v4dVar).currentAccount;
                        k1d.P0(i4, v4dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    v4dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
