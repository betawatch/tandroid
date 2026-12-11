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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mv8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        sx8 sx8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        ewb ewbVar;
        int i4;
        byte b = this.a;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((ov8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((sv8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((psc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        sx8 sx8Var2 = profileActivity.O;
                        if (sx8Var2 == null || !sx8Var2.F(true)) {
                            if (!profileActivity.J0 && (sx8Var = profileActivity.O) != null && sx8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new r79(bundle));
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
                    sx8 sx8Var3 = profileActivity.O;
                    if (sx8Var3 != null) {
                        aoa aoaVar = sx8Var3.b0;
                        if (aoaVar != null && aoaVar.h()) {
                            aoaVar.j();
                        }
                        doa doaVar = sx8Var3.c0;
                        if (doaVar != null && doaVar.f) {
                            sx8Var3.v1(true);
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
                p59 p59Var = (p59) obj;
                boolean z2 = p59Var.J;
                tma tmaVar = p59Var.K;
                if (i != -1) {
                    if (i == 1 && p59Var.getParentActivity() != null) {
                        ec6 a = k59.a();
                        a.o(p59Var.w);
                        String obj2 = p59Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = p59Var.w == 3 ? 0 : Utilities.z(p59Var.a[1].getText().toString()).intValue();
                        String obj3 = p59Var.w == 1 ? p59Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = p59Var.w == 1 ? p59Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = p59Var.w != 1 ? p59Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        tmaVar.a = a.c();
                        SharedPreferences e1 = li7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            uma.a(tmaVar);
                            uma.w1 = tmaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            uma.y();
                        }
                        if (z2 || uma.w1 == tmaVar) {
                            tmaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, tmaVar.a);
                        }
                        edit.commit();
                        ru7.e().k(ru7.F4, new Object[0]);
                        p59Var.finishFragment();
                        break;
                    }
                } else {
                    p59Var.finishFragment();
                    break;
                }
                break;
            case 6:
                v89 v89Var = (v89) obj;
                ArrayList arrayList = v89Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v89Var.getResourceProvider(), v89Var.getParentActivity());
                            String G = jh6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = G;
                            ceVar.U = jh6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(jh6.M0(2131745979, null), new e68((Object) this, (byte) 24));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            v89Var.showDialog(ceVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) v89Var).currentAccount;
                        y89 c = z89.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = v89Var.getParentActivity();
                            i3 = ((e) v89Var).currentAccount;
                            ewbVar = ((e) v89Var).resourceProvider;
                            v89.i0(parentActivity, i3, null, c, ewbVar, new sr0((Object) this, intValue, (byte) 5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    v89Var.f0();
                    break;
                } else {
                    v89Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((jc9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((bl9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((sl9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((zw9) obj).finishFragment();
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
                mja mjaVar = (mja) obj;
                if (i != -1) {
                    if (i == 2) {
                        mjaVar.l0(new qn6(null));
                        break;
                    }
                } else if (!mjaVar.O) {
                    mjaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", mjaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    mjaVar.presentFragment(new r79(bundle2));
                    break;
                }
                break;
            case 15:
                ((gma) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((cab) obj).finishFragment();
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
                    ((knb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                hzb hzbVar = (hzb) obj;
                if (i != -1) {
                    if (i == 1) {
                        hzbVar.f0();
                        break;
                    }
                } else {
                    hzbVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((e1c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((j5c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((f8c) obj).finishFragment();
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
                    ((thc) obj).finishFragment();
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
                p2d p2dVar = (p2d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            p2dVar.u0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = p2dVar.getParentActivity();
                        i4 = ((e) p2dVar).currentAccount;
                        hzc.P0(i4, p2dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    p2dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
