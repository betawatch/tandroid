// default package

import android.app.Activity;
import android.os.Vibrator;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u4f extends e6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u4f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        fo5 fo5Var;
        int i5;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                y4f y4fVar = (y4f) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            String obj2 = y4fVar.e.getText() != null ? y4fVar.e.getText().toString() : null;
                            if (!TextUtils.isEmpty(obj2)) {
                                if (!y4fVar.x.title.equals(obj2) || y4fVar.x.icon_emoji_id != y4fVar.b) {
                                    x8e x8eVar = new x8e();
                                    x8eVar.peer = y4fVar.getMessagesController().n1(y4fVar.a);
                                    fyb fybVar = y4fVar.x;
                                    x8eVar.topic_id = fybVar.id;
                                    if (!fybVar.title.equals(obj2)) {
                                        x8eVar.title = obj2;
                                        x8eVar.flags |= 1;
                                    }
                                    long j = y4fVar.x.icon_emoji_id;
                                    long j2 = y4fVar.b;
                                    if (j != j2) {
                                        x8eVar.icon_emoji_id = j2;
                                        x8eVar.flags |= 2;
                                    }
                                    i2 = ((e) y4fVar).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(x8eVar, new mf1(b3));
                                }
                                if (y4fVar.d != null) {
                                    fyb fybVar2 = y4fVar.x;
                                    if (fybVar2.id == 1 && (!r12.d.h) != fybVar2.hidden) {
                                        x8e x8eVar2 = new x8e();
                                        x8eVar2.peer = y4fVar.getMessagesController().n1(y4fVar.a);
                                        x8eVar2.topic_id = y4fVar.x.id;
                                        x8eVar2.hidden = !y4fVar.d.d.h;
                                        x8eVar2.flags |= 8;
                                        i3 = ((e) y4fVar).currentAccount;
                                        ConnectionsManager.getInstance(i3).sendRequest(x8eVar2, new mf1(b3));
                                    }
                                }
                                fyb fybVar3 = y4fVar.x;
                                long j3 = y4fVar.b;
                                fybVar3.icon_emoji_id = j3;
                                int i6 = fybVar3.flags;
                                if (j3 != 0) {
                                    fybVar3.flags = i6 | 1;
                                } else {
                                    fybVar3.flags = i6 & (-2);
                                }
                                fybVar3.title = obj2;
                                if (y4fVar.d != null) {
                                    fybVar3.hidden = !r13.d.h;
                                }
                                r5f r5fVar = y4fVar.getMessagesController().m4;
                                long j4 = y4fVar.a;
                                r5fVar.getMessagesStorage().n2(j4, y4fVar.x, 35);
                                r5fVar.z(-j4, true);
                                y4fVar.finishFragment();
                                break;
                            } else {
                                Vibrator vibrator = (Vibrator) y4fVar.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                pm.E3(y4fVar.e);
                                break;
                            }
                        }
                    } else {
                        String obj3 = y4fVar.e.getText() == null ? null : y4fVar.e.getText().toString();
                        if (!TextUtils.isEmpty(obj3)) {
                            if (!y4fVar.r) {
                                bf bfVar = new bf(3, null, y4fVar.getParentActivity());
                                bfVar.r(500L);
                                y4fVar.r = true;
                                w7e w7eVar = new w7e();
                                w7eVar.peer = y4fVar.getMessagesController().n1(y4fVar.a);
                                w7eVar.title = obj3;
                                long j5 = y4fVar.b;
                                if (j5 != 0) {
                                    w7eVar.icon_emoji_id = j5;
                                    w7eVar.flags |= 8;
                                }
                                w7eVar.random_id = Utilities.b.nextLong();
                                w7eVar.icon_color = y4fVar.I;
                                w7eVar.flags |= 1;
                                i4 = ((e) y4fVar).currentAccount;
                                ConnectionsManager.getInstance(i4).sendRequest(w7eVar, new t4f(this, obj3, bfVar, b2));
                                break;
                            }
                        } else {
                            Vibrator vibrator2 = (Vibrator) y4fVar.getParentActivity().getSystemService("vibrator");
                            if (vibrator2 != null) {
                                vibrator2.vibrate(200L);
                            }
                            pm.E3(y4fVar.e);
                            break;
                        }
                    }
                } else {
                    y4fVar.finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((o6f) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        twoStepVerificationActivity.F0();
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
            case 3:
                nef nefVar = (nef) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 1) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                            led ledVar = nefVar.X;
                            String M0 = (ledVar == null || !ledVar.has_password) ? rf6.M0(2131752521, null) : rf6.M0(2131752529, null);
                            String M02 = rf6.M0(2131752528, null);
                            String M03 = rf6.M0(2131754946, null);
                            bf bfVar2 = alertDialog$Builder.a;
                            bfVar2.X = M0;
                            bfVar2.V = M02;
                            alertDialog$Builder.j(M03, new i9b((Object) this, (byte) 19));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            nefVar.showDialog(bfVar2);
                            TextView textView = (TextView) bfVar2.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                break;
                            }
                        }
                    } else {
                        nefVar.K0();
                        break;
                    }
                } else {
                    if (nefVar.M >= 0) {
                        fo5Var = ((e) nefVar).parentLayout;
                        if (fo5Var.getFragmentStack().size() == 1) {
                            nefVar.P0();
                            break;
                        }
                    }
                    nefVar.finishFragment();
                    break;
                }
                break;
            case 4:
                if (i == -1) {
                    ((mgf) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    ((ugf) obj).dismiss();
                    break;
                }
                break;
            case 6:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.o0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((ajf) obj).dismiss();
                    break;
                }
                break;
            case 8:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.j0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            case 9:
                e3g e3gVar = (e3g) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            e3gVar.A0();
                            break;
                        }
                    } else {
                        Activity parentActivity = e3gVar.getParentActivity();
                        i5 = ((e) e3gVar).currentAccount;
                        wzf.Y0(i5, e3gVar.getResourceProvider(), parentActivity);
                        break;
                    }
                } else {
                    e3gVar.finishFragment();
                    break;
                }
                break;
            default:
                o8g o8gVar = (o8g) obj;
                z77 z77Var = o8gVar.n;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            o8g.f0(o8gVar.d, z77Var, o8gVar.getParentActivity(), o8gVar.r, o8gVar.e);
                            break;
                        }
                    } else if (z77Var != null) {
                        z77Var.k.with_my_score = false;
                        o8gVar.showDialog(bia.B0(o8gVar.getParentActivity(), z77Var, null, false, o8gVar.h));
                        break;
                    }
                } else {
                    o8gVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
