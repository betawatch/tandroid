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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t39 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        b69 b69Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        bqd bqdVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((v39) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((z39) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((dpe) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        b69 b69Var2 = profileActivity.R;
                        if (b69Var2 == null || !b69Var2.E(true)) {
                            if (!profileActivity.M0 && (b69Var = profileActivity.R) != null && b69Var.u0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new ig9(bundle));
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
                    b69 b69Var3 = profileActivity.R;
                    if (b69Var3 != null) {
                        vxa vxaVar = b69Var3.O;
                        if (vxaVar != null && vxaVar.h()) {
                            vxaVar.j();
                        }
                        yxa yxaVar = b69Var3.P;
                        if (yxaVar != null && yxaVar.f) {
                            b69Var3.w1(true);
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
                de9 de9Var = (de9) obj;
                boolean z2 = de9Var.M;
                owa owaVar = de9Var.N;
                if (i != -1) {
                    if (i == 1 && de9Var.getParentActivity() != null) {
                        kj6 a = yd9.a();
                        a.o(de9Var.w);
                        String obj2 = de9Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = de9Var.w == 3 ? 0 : Utilities.z(de9Var.a[1].getText().toString()).intValue();
                        String obj3 = de9Var.w == 1 ? de9Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = de9Var.w == 1 ? de9Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = de9Var.w != 1 ? de9Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        owaVar.a = a.c();
                        SharedPreferences g1 = wp7.g1();
                        SharedPreferences.Editor edit = g1.edit();
                        if (z2) {
                            pwa.a(owaVar);
                            pwa.x1 = owaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = g1.getBoolean("proxy_enabled", false);
                            pwa.A();
                        }
                        if (z2 || pwa.x1 == owaVar) {
                            owaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, owaVar.a);
                        }
                        edit.commit();
                        q28.e().k(q28.J4, new Object[0]);
                        de9Var.finishFragment();
                        break;
                    }
                } else {
                    de9Var.finishFragment();
                    break;
                }
                break;
            case 6:
                mh9 mh9Var = (mh9) obj;
                ArrayList arrayList = mh9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mh9Var.getResourceProvider(), mh9Var.getParentActivity());
                            String G = oo6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = G;
                            dfVar.X = oo6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(oo6.M0(2131745885, null), new yb8(this, (byte) 27));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            mh9Var.showDialog(dfVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) mh9Var).currentAccount;
                        ph9 c = qh9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = mh9Var.getParentActivity();
                            i3 = ((e) mh9Var).currentAccount;
                            bqdVar = ((e) mh9Var).resourceProvider;
                            mh9.p0(parentActivity, i3, null, c, bqdVar, new dt0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    mh9Var.m0();
                    break;
                } else {
                    mh9Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((bl9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((vt9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((nu9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((z5a) obj).finishFragment();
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
                jta jtaVar = (jta) obj;
                if (i != -1) {
                    if (i == 2) {
                        jtaVar.s0(new yu6(null));
                        break;
                    }
                } else if (!jtaVar.R) {
                    jtaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", jtaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    jtaVar.presentFragment(new ig9(bundle2));
                    break;
                }
                break;
            case 15:
                ((bwa) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((fkb) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.w0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((wxb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                jtd jtdVar = (jtd) obj;
                if (i != -1) {
                    if (i == 1) {
                        jtdVar.m0();
                        break;
                    }
                } else {
                    jtdVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((nvd) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((rzd) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((n2e) obj).finishFragment();
                    break;
                }
                break;
            case 23:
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
            case 24:
                if (i == -1) {
                    ((mce) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == 1) {
                    ((wce) obj).dismiss();
                    break;
                }
                break;
            case 26:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.p0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((ffe) obj).dismiss();
                    break;
                }
                break;
            case 28:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.k0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                nze nzeVar = (nze) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            nzeVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = nzeVar.getParentActivity();
                        i4 = ((e) nzeVar).currentAccount;
                        bwe.Y0(i4, nzeVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    nzeVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
