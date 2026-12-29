// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class di1 implements qg9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ di1(hi1 hi1Var, Context context, long j, ule uleVar, sbb sbbVar) {
        this.d = hi1Var;
        this.c = context;
        this.b = j;
        this.e = uleVar;
        this.f = sbbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dc, code lost:
    
        if (r15.user_id < 0) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029f  */
    @Override // qg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        ule uleVar;
        long j;
        String str;
        o2c o2cVar;
        byte b = 2;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                hi1 hi1Var = (hi1) this.d;
                Context context = this.c;
                long j2 = this.b;
                ule uleVar2 = (ule) this.e;
                sbb sbbVar = (sbb) this.f;
                if (view instanceof y45) {
                    y45 y45Var = (y45) view;
                    TL_stories.Boost boost = y45Var.getBoost();
                    boolean z = boost.giveaway;
                    if (!z || boost.stars <= 0) {
                        uleVar = uleVar2;
                        boolean z2 = boost.gift;
                        if (z2 || z) {
                            j = -1;
                            break;
                        } else {
                            j = -1;
                        }
                        if (!boost.unclaimed) {
                            if (z && boost.user_id == j) {
                                v31 v31Var = new v31(sbbVar.getParentActivity(), sbbVar.getResourceProvider());
                                v31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                v31Var.b.setText(fj6.M0(2131753258, null));
                                v31Var.b.setSingleLine(false);
                                v31Var.b.setMaxLines(2);
                                o41.g(sbbVar, v31Var, 2750).j();
                            } else if (!z2 && !z) {
                                sbbVar.presentFragment(ProfileActivity.m3(y45Var.getDialogId()));
                            }
                            if (view instanceof pie) {
                                bp0.z0(sbbVar, uleVar, j2, null);
                            }
                            if (view instanceof a55) {
                                bp0.z0(sbbVar, uleVar, j2, ((a55) view).getPrepaidGiveaway());
                            }
                            if (((gi1) hi1Var.y.get(i)).a == 9) {
                                hi1Var.c(Boolean.valueOf(hi1Var.H == 1));
                                break;
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = mk7.w1(t9f.w0).C1(-hi1Var.M.id);
                        int i2 = boost.date;
                        tL_payments_checkedGiftCode.date = i2;
                        tL_payments_checkedGiftCode.via_giveaway = boost.giveaway;
                        int i3 = boost.expires - i2;
                        tL_payments_checkedGiftCode.days = i3 / 86400;
                        tL_payments_checkedGiftCode.months = (i3 / 30) / 86400;
                        if (boost.unclaimed) {
                            tL_payments_checkedGiftCode.to_id = j;
                            tL_payments_checkedGiftCode.flags = -1;
                        } else {
                            tL_payments_checkedGiftCode.boost = boost;
                        }
                        new q15(sbbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                        if (view instanceof pie) {
                        }
                        if (view instanceof a55) {
                        }
                        if (((gi1) hi1Var.y.get(i)).a == 9) {
                        }
                    } else {
                        l9b.q1(context, hi1Var.b, j2, boost, uleVar2);
                    }
                }
                uleVar = uleVar2;
                if (view instanceof pie) {
                }
                if (view instanceof a55) {
                }
                if (((gi1) hi1Var.y.get(i)).a == 9) {
                }
                break;
            default:
                l06 l06Var = (l06) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                sp6 sp6Var = (sp6) this.f;
                Context context2 = this.c;
                gh9 adapter = l06Var.m1.getAdapter();
                f42 f42Var = l06Var.P1;
                if (adapter == f42Var) {
                    int size = f42Var.d.size();
                    int size2 = ((q5a) l06Var.P1.h).e.size();
                    int size3 = ((q5a) l06Var.P1.h).d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) l06Var.P1.d.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) ((q5a) l06Var.P1.h).d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) ((q5a) l06Var.P1.h).e.get(((i4 - size) - size3) - 1);
                    }
                    if (l06Var.f2 != null) {
                        nm.x1(l06Var.u1.O);
                    }
                } else if (i == l06Var.Q1) {
                    bxb O0 = mk7.w1(l06Var.a).O0(Long.valueOf(j3));
                    dxb P0 = mk7.w1(l06Var.a).P0(j3);
                    if (O0 != null) {
                        String K = qe2.K(O0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = zt6.q(mk7.w1(l06Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                l06Var.dismiss();
                                v41.j(eVar).j();
                            }
                        }
                    }
                    if (P0 == null || (o2cVar = P0.exported_invite) == null) {
                        if (!l06Var.r2) {
                            l06Var.r2 = true;
                            zzd zzdVar = new zzd();
                            zzdVar.legacy_revoke_permanent = true;
                            zzdVar.peer = mk7.w1(l06Var.a).n1(-l06Var.o2);
                            ConnectionsManager.getInstance(l06Var.a).sendRequest(zzdVar, new yj5(l06Var, b));
                        }
                        str = null;
                    } else {
                        str = o2cVar.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= l06Var.R1 && i < l06Var.S1) {
                    tLObject = ((g06) l06Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof k2d ? ((k2d) tLObject).id : tLObject instanceof bxb ? -((bxb) tLObject).id : 0L;
                    if (sp6Var == null || sp6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (l06Var.Y1.h(j4) >= 0) {
                                rj5 rj5Var = (rj5) l06Var.Y1.f(j4);
                                l06Var.Y1.l(j4);
                                l06Var.N1.b(rj5Var);
                            } else {
                                rj5 rj5Var2 = new rj5(context2, tLObject);
                                rj5Var2.setOnClickListener(l06Var.k2);
                                l06Var.Y1.k(j4, rj5Var2);
                                l06Var.N1.a(rj5Var2, true);
                            }
                        }
                        l06Var.J0(true);
                        nm.a4(l06Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ di1(l06 l06Var, long j, e eVar, sp6 sp6Var, Context context) {
        this.d = l06Var;
        this.b = j;
        this.e = eVar;
        this.f = sp6Var;
        this.c = context;
    }
}
