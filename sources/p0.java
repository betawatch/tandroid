// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p0 extends d1a {
    public final /* synthetic */ byte i2 = 1;
    public final /* synthetic */ u0a[] j2;
    public final /* synthetic */ Object k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, Context context, Integer num, ave aveVar, u0a[] u0aVarArr) {
        super(null, context, true, num, 15, aveVar);
        this.k2 = r0Var;
        this.j2 = u0aVarArr;
    }

    @Override // d1a
    public final boolean E(kxc kxcVar) {
        int i;
        int i2;
        byte b = this.i2;
        Object obj = this.k2;
        switch (b) {
            case 0:
                if (kxcVar == null || nva.v(((r0) obj).a, false).k(kxcVar.id) == null || rd7.g1().getInt("statusgiftpage", 0) >= 2) {
                    break;
                }
                break;
            case 1:
                if (kxcVar != null) {
                    i = ((e) ((dk3) obj)).currentAccount;
                    if (nva.v(i, false).k(kxcVar.id) != null && rd7.g1().getInt("statusgiftpage", 0) < 2) {
                    }
                }
                break;
            default:
                if (kxcVar != null) {
                    i2 = ((e) ((ProfileActivity) obj)).currentAccount;
                    if (nva.v(i2, false).k(kxcVar.id) != null && rd7.g1().getInt("statusgiftpage", 0) < 2) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // d1a
    public final long getDialogId() {
        switch (this.i2) {
            case 2:
                return ((ProfileActivity) this.k2).a();
            default:
                return super.getDialogId();
        }
    }

    @Override // d1a
    public final void n(View view, Long l, dsb dsbVar, kxc kxcVar, Integer num) {
        int i;
        int i2;
        int i3;
        ave aveVar;
        xtb xtbVar;
        xtb xtbVar2;
        int i4;
        int i5;
        int i6;
        byte b = this.i2;
        Object obj = this.k2;
        u0a[] u0aVarArr = this.j2;
        switch (b) {
            case 0:
                r0 r0Var = (r0) obj;
                r0Var.b2 = l;
                r0Var.W0();
                r0Var.V0();
                u0a u0aVar = u0aVarArr[0];
                if (u0aVar != null) {
                    r0Var.c2 = null;
                    u0aVar.dismiss();
                    break;
                }
                break;
            case 1:
                dk3 dk3Var = (dk3) obj;
                if (l == null) {
                    xtbVar = new aub();
                } else if (kxcVar != null) {
                    i = ((e) dk3Var).currentAccount;
                    btc k = nva.v(i, false).k(kxcVar.id);
                    if (k != null && rd7.g1().getInt("statusgiftpage", 0) < 2) {
                        rd7.g1().edit().putInt("statusgiftpage", rd7.g1().getInt("statusgiftpage", 0) + 1).apply();
                        Context context = getContext();
                        i2 = ((e) dk3Var).currentAccount;
                        i3 = ((e) dk3Var).currentAccount;
                        long e = yhf.h(i3).e();
                        aveVar = ((e) dk3Var).resourceProvider;
                        bta btaVar = new bta(context, i2, e, aveVar, null);
                        btaVar.n2(k, null);
                        btaVar.u2();
                        btaVar.show();
                        u0a u0aVar2 = u0aVarArr[0];
                        if (u0aVar2 != null) {
                            dk3Var.Q0 = null;
                            u0aVar2.dismiss();
                            break;
                        }
                    } else {
                        cub cubVar = new cub();
                        cubVar.collectible_id = kxcVar.id;
                        xtbVar = cubVar;
                        if (num != null) {
                            cubVar.flags |= 1;
                            cubVar.until = num.intValue();
                            xtbVar = cubVar;
                        }
                    }
                } else {
                    ytb ytbVar = new ytb();
                    ytbVar.document_id = l.longValue();
                    xtbVar = ytbVar;
                    if (num != null) {
                        ytbVar.flags |= 1;
                        ytbVar.until = num.intValue();
                        xtbVar = ytbVar;
                    }
                }
                dk3Var.getMessagesController().A5(xtbVar, kxcVar);
                if (l != null) {
                    no noVar = dk3Var.J3;
                    a69 a69Var = new a69();
                    long longValue = l.longValue();
                    a69Var.g = longValue;
                    a69Var.h = longValue;
                    noVar.a(a69Var);
                }
                u0a u0aVar3 = u0aVarArr[0];
                if (u0aVar3 != null) {
                    dk3Var.Q0 = null;
                    u0aVar3.dismiss();
                    break;
                }
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (kxcVar != null) {
                    i4 = ((e) profileActivity).currentAccount;
                    btc k2 = nva.v(i4, false).k(kxcVar.id);
                    if (k2 != null && rd7.g1().getInt("statusgiftpage", 0) < 2) {
                        rd7.g1().edit().putInt("statusgiftpage", rd7.g1().getInt("statusgiftpage", 0) + 1).apply();
                        Context context2 = getContext();
                        i5 = ((e) profileActivity).currentAccount;
                        i6 = ((e) profileActivity).currentAccount;
                        bta btaVar2 = new bta(context2, i5, yhf.h(i6).e(), profileActivity.D0, null);
                        btaVar2.n2(k2, null);
                        btaVar2.u2();
                        btaVar2.show();
                        u0a u0aVar4 = u0aVarArr[0];
                        if (u0aVar4 != null) {
                            profileActivity.f6 = null;
                            u0aVar4.dismiss();
                            break;
                        }
                    } else {
                        cub cubVar2 = new cub();
                        cubVar2.collectible_id = kxcVar.id;
                        xtbVar2 = cubVar2;
                        if (num != null) {
                            cubVar2.flags |= 1;
                            cubVar2.until = num.intValue();
                            xtbVar2 = cubVar2;
                        }
                    }
                } else if (l == null) {
                    xtbVar2 = new aub();
                } else {
                    ytb ytbVar2 = new ytb();
                    ytbVar2.document_id = l.longValue();
                    xtbVar2 = ytbVar2;
                    if (num != null) {
                        ytbVar2.flags |= 1;
                        ytbVar2.until = num.intValue();
                        xtbVar2 = ytbVar2;
                    }
                }
                xtb xtbVar3 = xtbVar2;
                profileActivity.I = kxcVar != null ? Long.valueOf(kxcVar.id) : null;
                rd7 messagesController = profileActivity.getMessagesController();
                jlb jlbVar = profileActivity.I2;
                messagesController.z5(jlbVar == null ? 0L : -jlbVar.id, xtbVar3, kxcVar, null);
                cn cnVar = profileActivity.J;
                if (cnVar != null) {
                    if (l != null) {
                        cnVar.j(l.longValue(), true);
                    } else if (profileActivity.I2 == null) {
                        cnVar.i(profileActivity.w2(), true);
                    } else {
                        cnVar.i(null, true);
                    }
                    profileActivity.J.m(kxcVar != null, true);
                }
                if (l != null) {
                    no noVar2 = profileActivity.h0;
                    a69 a69Var2 = new a69();
                    long longValue2 = l.longValue();
                    a69Var2.g = longValue2;
                    a69Var2.h = longValue2;
                    noVar2.a(a69Var2);
                }
                profileActivity.j4();
                profileActivity.l4();
                u0a u0aVar5 = u0aVarArr[0];
                if (u0aVar5 != null) {
                    profileActivity.f6 = null;
                    u0aVar5.dismiss();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(dk3 dk3Var, dk3 dk3Var2, Activity activity, Integer num, ave aveVar, u0a[] u0aVarArr) {
        super(dk3Var2, activity, true, num, 0, aveVar);
        this.k2 = dk3Var;
        this.j2 = u0aVarArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, ave aveVar, int i2, u0a[] u0aVarArr) {
        super(profileActivity2, activity, true, num, i, true, aveVar, i2);
        this.k2 = profileActivity;
        this.j2 = u0aVarArr;
    }
}
