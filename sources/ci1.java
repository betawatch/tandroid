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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements ye9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ci1(gi1 gi1Var, Context context, long j, wie wieVar, z9b z9bVar) {
        this.d = gi1Var;
        this.c = context;
        this.b = j;
        this.e = wieVar;
        this.f = z9bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dc, code lost:
    
        if (r15.user_id < 0) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029f  */
    @Override // ye9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        wie wieVar;
        long j;
        String str;
        xzb xzbVar;
        byte b = 2;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                gi1 gi1Var = (gi1) this.d;
                Context context = this.c;
                long j2 = this.b;
                wie wieVar2 = (wie) this.e;
                z9b z9bVar = (z9b) this.f;
                if (view instanceof x45) {
                    x45 x45Var = (x45) view;
                    TL_stories.Boost boost = x45Var.getBoost();
                    boolean z = boost.giveaway;
                    if (!z || boost.stars <= 0) {
                        wieVar = wieVar2;
                        boolean z2 = boost.gift;
                        if (z2 || z) {
                            j = -1;
                            break;
                        } else {
                            j = -1;
                        }
                        if (!boost.unclaimed) {
                            if (z && boost.user_id == j) {
                                u31 u31Var = new u31(z9bVar.getParentActivity(), z9bVar.getResourceProvider());
                                u31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                u31Var.b.setText(ki6.M0(2131753258, null));
                                u31Var.b.setSingleLine(false);
                                u31Var.b.setMaxLines(2);
                                n41.g(z9bVar, u31Var, 2750).j();
                            } else if (!z2 && !z) {
                                z9bVar.presentFragment(ProfileActivity.m3(x45Var.getDialogId()));
                            }
                            if (view instanceof tfe) {
                                bp0.z0(z9bVar, wieVar, j2, null);
                            }
                            if (view instanceof z45) {
                                bp0.z0(z9bVar, wieVar, j2, ((z45) view).getPrepaidGiveaway());
                            }
                            if (((fi1) gi1Var.y.get(i)).a == 9) {
                                gi1Var.c(Boolean.valueOf(gi1Var.H == 1));
                                break;
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = gj7.w1(b6f.w0).C1(-gi1Var.M.id);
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
                        new p15(z9bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                        if (view instanceof tfe) {
                        }
                        if (view instanceof z45) {
                        }
                        if (((fi1) gi1Var.y.get(i)).a == 9) {
                        }
                    } else {
                        s7b.q1(context, gi1Var.b, j2, boost, wieVar2);
                    }
                }
                wieVar = wieVar2;
                if (view instanceof tfe) {
                }
                if (view instanceof z45) {
                }
                if (((fi1) gi1Var.y.get(i)).a == 9) {
                }
                break;
            default:
                k06 k06Var = (k06) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                xo6 xo6Var = (xo6) this.f;
                Context context2 = this.c;
                of9 adapter = k06Var.m1.getAdapter();
                e42 e42Var = k06Var.P1;
                if (adapter == e42Var) {
                    int size = e42Var.d.size();
                    int size2 = ((v3a) k06Var.P1.h).e.size();
                    int size3 = ((v3a) k06Var.P1.h).d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) k06Var.P1.d.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) ((v3a) k06Var.P1.h).d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) ((v3a) k06Var.P1.h).e.get(((i4 - size) - size3) - 1);
                    }
                    if (k06Var.f2 != null) {
                        nm.x1(k06Var.u1.O);
                    }
                } else if (i == k06Var.Q1) {
                    tub O0 = gj7.w1(k06Var.a).O0(Long.valueOf(j3));
                    vub P0 = gj7.w1(k06Var.a).P0(j3);
                    if (O0 != null) {
                        String K = pe2.K(O0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = ss6.q(gj7.w1(k06Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                k06Var.dismiss();
                                u41.j(eVar).j();
                            }
                        }
                    }
                    if (P0 == null || (xzbVar = P0.exported_invite) == null) {
                        if (!k06Var.r2) {
                            k06Var.r2 = true;
                            exd exdVar = new exd();
                            exdVar.legacy_revoke_permanent = true;
                            exdVar.peer = gj7.w1(k06Var.a).n1(-k06Var.o2);
                            ConnectionsManager.getInstance(k06Var.a).sendRequest(exdVar, new wj5(k06Var, b));
                        }
                        str = null;
                    } else {
                        str = xzbVar.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= k06Var.R1 && i < k06Var.S1) {
                    tLObject = ((f06) k06Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof qzc ? ((qzc) tLObject).id : tLObject instanceof tub ? -((tub) tLObject).id : 0L;
                    if (xo6Var == null || xo6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (k06Var.Y1.h(j4) >= 0) {
                                pj5 pj5Var = (pj5) k06Var.Y1.f(j4);
                                k06Var.Y1.l(j4);
                                k06Var.N1.b(pj5Var);
                            } else {
                                pj5 pj5Var2 = new pj5(context2, tLObject);
                                pj5Var2.setOnClickListener(k06Var.k2);
                                k06Var.Y1.k(j4, pj5Var2);
                                k06Var.N1.a(pj5Var2, true);
                            }
                        }
                        k06Var.J0(true);
                        nm.a4(k06Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ci1(k06 k06Var, long j, e eVar, xo6 xo6Var, Context context) {
        this.d = k06Var;
        this.b = j;
        this.e = eVar;
        this.f = xo6Var;
        this.c = context;
    }
}
