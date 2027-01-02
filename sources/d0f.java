// default package

import android.app.Activity;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d0f extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d0f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        hm5 hm5Var;
        int i5;
        sja sjaVar;
        sja sjaVar2;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((hx7) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((e4f) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                a5f a5fVar = (a5f) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            String obj2 = a5fVar.e.getText() != null ? a5fVar.e.getText().toString() : null;
                            if (!TextUtils.isEmpty(obj2)) {
                                if (!a5fVar.x.title.equals(obj2) || a5fVar.x.icon_emoji_id != a5fVar.b) {
                                    c9e c9eVar = new c9e();
                                    c9eVar.peer = a5fVar.getMessagesController().n1(a5fVar.a);
                                    xvb xvbVar = a5fVar.x;
                                    c9eVar.topic_id = xvbVar.id;
                                    if (!xvbVar.title.equals(obj2)) {
                                        c9eVar.title = obj2;
                                    }
                                    long j = a5fVar.x.icon_emoji_id;
                                    long j2 = a5fVar.b;
                                    if (j != j2) {
                                        c9eVar.icon_emoji_id = j2;
                                        c9eVar.flags |= 2;
                                    }
                                    i2 = ((e) a5fVar).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(c9eVar, new gf1(b3));
                                }
                                if (a5fVar.d != null) {
                                    xvb xvbVar2 = a5fVar.x;
                                    if (xvbVar2.id == 1 && (!r11.d.h) != xvbVar2.hidden) {
                                        c9e c9eVar2 = new c9e();
                                        c9eVar2.peer = a5fVar.getMessagesController().n1(a5fVar.a);
                                        c9eVar2.topic_id = a5fVar.x.id;
                                        c9eVar2.hidden = !a5fVar.d.d.h;
                                        c9eVar2.flags |= 8;
                                        i3 = ((e) a5fVar).currentAccount;
                                        ConnectionsManager.getInstance(i3).sendRequest(c9eVar2, new gf1(b3));
                                    }
                                }
                                xvb xvbVar3 = a5fVar.x;
                                long j3 = a5fVar.b;
                                xvbVar3.icon_emoji_id = j3;
                                int i6 = xvbVar3.flags;
                                if (j3 != 0) {
                                    xvbVar3.flags = i6 | 1;
                                } else {
                                    xvbVar3.flags = i6 & (-2);
                                }
                                xvbVar3.title = obj2;
                                if (a5fVar.d != null) {
                                    xvbVar3.hidden = !r12.d.h;
                                }
                                t5f t5fVar = a5fVar.getMessagesController().m4;
                                long j4 = a5fVar.a;
                                t5fVar.getMessagesStorage().n2(j4, a5fVar.x, 35);
                                t5fVar.z(-j4, true);
                                a5fVar.finishFragment();
                                break;
                            } else {
                                Vibrator vibrator = (Vibrator) a5fVar.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                pm.E3(a5fVar.e);
                                break;
                            }
                        }
                    } else {
                        String obj3 = a5fVar.e.getText() == null ? null : a5fVar.e.getText().toString();
                        if (!TextUtils.isEmpty(obj3)) {
                            if (!a5fVar.r) {
                                bf bfVar = new bf(3, null, a5fVar.getParentActivity());
                                bfVar.r(500L);
                                a5fVar.r = true;
                                b8e b8eVar = new b8e();
                                b8eVar.peer = a5fVar.getMessagesController().n1(a5fVar.a);
                                b8eVar.title = obj3;
                                long j5 = a5fVar.b;
                                if (j5 != 0) {
                                    b8eVar.icon_emoji_id = j5;
                                    b8eVar.flags |= 8;
                                }
                                b8eVar.random_id = Utilities.b.nextLong();
                                b8eVar.icon_color = a5fVar.I;
                                b8eVar.flags |= 1;
                                i4 = ((e) a5fVar).currentAccount;
                                ConnectionsManager.getInstance(i4).sendRequest(b8eVar, new x4f(this, obj3, bfVar, b2));
                                break;
                            }
                        } else {
                            Vibrator vibrator2 = (Vibrator) a5fVar.getParentActivity().getSystemService("vibrator");
                            if (vibrator2 != null) {
                                vibrator2.vibrate(200L);
                            }
                            pm.E3(a5fVar.e);
                            break;
                        }
                    }
                } else {
                    a5fVar.finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((q6f) obj).finishFragment();
                    break;
                }
                break;
            case 4:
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
            case 5:
                mef mefVar = (mef) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 1) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mefVar.getParentActivity());
                            oed oedVar = mefVar.X;
                            String M0 = (oedVar == null || !oedVar.has_password) ? md6.M0(2131752521, null) : md6.M0(2131752529, null);
                            String M02 = md6.M0(2131752528, null);
                            String M03 = md6.M0(2131754946, null);
                            bf bfVar2 = alertDialog$Builder.a;
                            bfVar2.X = M0;
                            bfVar2.V = M02;
                            alertDialog$Builder.j(M03, new d4b((Object) this, (byte) 19));
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            mefVar.showDialog(bfVar2);
                            TextView textView = (TextView) bfVar2.d(-1);
                            if (textView != null) {
                                fwe.X(textView, eve.k7, null);
                                break;
                            }
                        }
                    } else {
                        mefVar.K0();
                        break;
                    }
                } else {
                    if (mefVar.M >= 0) {
                        hm5Var = ((e) mefVar).parentLayout;
                        if (hm5Var.getFragmentStack().size() == 1) {
                            mefVar.P0();
                            break;
                        }
                    }
                    mefVar.finishFragment();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((lgf) obj).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    ((tgf) obj).dismiss();
                    break;
                }
                break;
            case 8:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.n0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((zif) obj).dismiss();
                    break;
                }
                break;
            case 10:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.i0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            case 11:
                b3g b3gVar = (b3g) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            b3gVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity = b3gVar.getParentActivity();
                        i5 = ((e) b3gVar).currentAccount;
                        szf.Y0(i5, b3gVar.getResourceProvider(), parentActivity);
                        break;
                    }
                } else {
                    b3gVar.finishFragment();
                    break;
                }
                break;
            case 12:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                LongSparseArray longSparseArray = wallpapersListActivity.i0;
                if (i != -1) {
                    if (i != 4) {
                        if (i == 3) {
                            dk3 dk3Var = new dk3(vd4.l(3, "onlySelect", "dialogsType", true));
                            dk3Var.H2 = new z4g(this);
                            wallpapersListActivity.presentFragment(dk3Var);
                            break;
                        }
                    } else if (wallpapersListActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wallpapersListActivity.getParentActivity());
                        String G = md6.G(longSparseArray.size(), "DeleteBackground", new Object[0]);
                        bf bfVar3 = alertDialog$Builder2.a;
                        bfVar3.V = G;
                        bfVar3.X = md6.a0("DeleteChatBackgroundsAlert", null, 2131751477, new Object[0]);
                        alertDialog$Builder2.j(md6.M0(2131751521, null), new z4g(this));
                        alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                        wallpapersListActivity.showDialog(bfVar3);
                        TextView textView2 = (TextView) bfVar3.d(-1);
                        if (textView2 != null) {
                            fwe.X(textView2, eve.k7, null);
                            break;
                        }
                    }
                } else {
                    sjaVar = ((e) wallpapersListActivity).simpleActionBar;
                    if (!sjaVar.N()) {
                        wallpapersListActivity.finishFragment();
                        break;
                    } else {
                        longSparseArray.clear();
                        sjaVar2 = ((e) wallpapersListActivity).simpleActionBar;
                        sjaVar2.M();
                        wallpapersListActivity.Q0();
                        break;
                    }
                }
                break;
            default:
                i8g i8gVar = (i8g) obj;
                n57 n57Var = i8gVar.n;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            i8g.g0(i8gVar.d, n57Var, i8gVar.getParentActivity(), i8gVar.r, i8gVar.e);
                            break;
                        }
                    } else if (n57Var != null) {
                        n57Var.k.with_my_score = false;
                        i8gVar.showDialog(lda.C0(i8gVar.getParentActivity(), n57Var, null, false, i8gVar.h));
                        break;
                    }
                } else {
                    i8gVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
