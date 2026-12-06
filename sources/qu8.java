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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qu8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        vw8 vw8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        nvb nvbVar;
        int i4;
        byte b = this.a;
        byte b2 = 4;
        d6 d6Var = null;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((su8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((wu8) obj).a(false, false);
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((gsc) obj).a(false, false);
                    break;
                }
                break;
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        vw8 vw8Var2 = profileActivity.O;
                        if (vw8Var2 == null || !vw8Var2.F(true)) {
                            if (!profileActivity.J0 && (vw8Var = profileActivity.O) != null && vw8Var.s0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.J0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.f1);
                                bundle.putLong("user_id", profileActivity.e1);
                                profileActivity.presentFragment(new u69(bundle));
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
                    vw8 vw8Var3 = profileActivity.O;
                    if (vw8Var3 != null) {
                        mna mnaVar = vw8Var3.b0;
                        if (mnaVar != null && mnaVar.h()) {
                            mnaVar.j();
                        }
                        pna pnaVar = vw8Var3.c0;
                        if (pnaVar != null && pnaVar.f) {
                            vw8Var3.v1(true);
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
                q49 q49Var = (q49) obj;
                boolean z2 = q49Var.J;
                ema emaVar = q49Var.K;
                if (i != -1) {
                    if (i == 1 && q49Var.getParentActivity() != null) {
                        ab6 a = k49.a();
                        a.o(q49Var.w);
                        String obj2 = q49Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = q49Var.w == 3 ? 0 : Utilities.z(q49Var.a[1].getText().toString()).intValue();
                        String obj3 = q49Var.w == 1 ? q49Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = q49Var.w == 1 ? q49Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = q49Var.w != 1 ? q49Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        emaVar.a = a.c();
                        SharedPreferences e1 = qh7.e1();
                        SharedPreferences.Editor edit = e1.edit();
                        if (z2) {
                            fma.a(emaVar);
                            fma.w1 = emaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = e1.getBoolean("proxy_enabled", false);
                            fma.y();
                        }
                        if (z2 || fma.w1 == emaVar) {
                            emaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, emaVar.a);
                        }
                        edit.commit();
                        yt7.e().k(yt7.F4, new Object[0]);
                        q49Var.finishFragment();
                        break;
                    }
                } else {
                    q49Var.finishFragment();
                    break;
                }
                break;
            case 6:
                z79 z79Var = (z79) obj;
                ArrayList arrayList = z79Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z79Var.getResourceProvider(), z79Var.getParentActivity());
                            String G = fg6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = G;
                            wdVar.U = fg6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(fg6.M0(2131745996, null), new z58((Object) this, (byte) 23));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            z79Var.showDialog(wdVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) z79Var).currentAccount;
                        c89 c = d89.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = z79Var.getParentActivity();
                            i3 = ((e) z79Var).currentAccount;
                            nvbVar = ((e) z79Var).resourceProvider;
                            z79.h0(parentActivity, i3, null, c, nvbVar, new mr0(this, intValue, b2));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    z79Var.e0();
                    break;
                } else {
                    z79Var.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((nb9) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((pk9) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((gl9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((mw9) obj).finishFragment();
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
                yia yiaVar = (yia) obj;
                if (i != -1) {
                    if (i == 2) {
                        yiaVar.k0(new lm6(null));
                        break;
                    }
                } else if (!yiaVar.O) {
                    yiaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", yiaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    yiaVar.presentFragment(new u69(bundle2));
                    break;
                }
                break;
            case 15:
                ((qla) obj).onBackPressed();
                break;
            case 16:
                if (i == -1) {
                    ((l9b) obj).finishFragment();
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
                    ((smb) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                syb sybVar = (syb) obj;
                if (i != -1) {
                    if (i == 1) {
                        sybVar.e0();
                        break;
                    }
                } else {
                    sybVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((p0c) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((v4c) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((r7c) obj).finishFragment();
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
                    ((jhc) obj).finishFragment();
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
                e2d e2dVar = (e2d) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            e2dVar.t0();
                            break;
                        }
                    } else {
                        Activity parentActivity2 = e2dVar.getParentActivity();
                        i4 = ((e) e2dVar).currentAccount;
                        wyc.O0(i4, e2dVar.getResourceProvider(), parentActivity2);
                        break;
                    }
                } else {
                    e2dVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
