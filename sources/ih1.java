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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih1 implements o79 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ih1(mh1 mh1Var, Context context, long j, ave aveVar, tza tzaVar) {
        this.d = mh1Var;
        this.c = context;
        this.b = j;
        this.e = aveVar;
        this.f = tzaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dc, code lost:
    
        if (r15.user_id < 0) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029f  */
    @Override // o79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        ave aveVar;
        long j;
        String str;
        cvb cvbVar;
        byte b = 2;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                mh1 mh1Var = (mh1) this.d;
                Context context = this.c;
                long j2 = this.b;
                ave aveVar2 = (ave) this.e;
                tza tzaVar = (tza) this.f;
                if (view instanceof i05) {
                    i05 i05Var = (i05) view;
                    yfb boost = i05Var.getBoost();
                    boolean z = boost.giveaway;
                    if (!z || boost.stars <= 0) {
                        aveVar = aveVar2;
                        boolean z2 = boost.gift;
                        if (z2 || z) {
                            j = -1;
                            break;
                        } else {
                            j = -1;
                        }
                        if (!boost.unclaimed) {
                            if (z && boost.user_id == j) {
                                e31 e31Var = new e31(tzaVar.getParentActivity(), tzaVar.getResourceProvider());
                                e31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                e31Var.b.setText(md6.M0(2131753258, null));
                                e31Var.b.setSingleLine(false);
                                e31Var.b.setMaxLines(2);
                                w31.g(tzaVar, e31Var, 2750).j();
                            } else if (!z2 && !z) {
                                tzaVar.presentFragment(ProfileActivity.m3(i05Var.getDialogId()));
                            }
                            if (view instanceof wre) {
                                ro0.z0(tzaVar, aveVar, j2, null);
                            }
                            if (view instanceof k05) {
                                ro0.z0(tzaVar, aveVar, j2, ((k05) view).getPrepaidGiveaway());
                            }
                            if (((lh1) mh1Var.y.get(i)).a == 9) {
                                mh1Var.c(Boolean.valueOf(mh1Var.H == 1));
                                break;
                            }
                        }
                        gqd gqdVar = new gqd();
                        gqdVar.giveaway_msg_id = boost.giveaway_msg_id;
                        gqdVar.to_id = boost.user_id;
                        gqdVar.from_id = rd7.w1(yhf.w0).C1(-mh1Var.M.id);
                        int i2 = boost.date;
                        gqdVar.date = i2;
                        gqdVar.via_giveaway = boost.giveaway;
                        int i3 = boost.expires - i2;
                        gqdVar.days = i3 / 86400;
                        gqdVar.months = (i3 / 30) / 86400;
                        if (boost.unclaimed) {
                            gqdVar.to_id = j;
                            gqdVar.flags = -1;
                        } else {
                            gqdVar.boost = boost;
                        }
                        new fx4(tzaVar, gqdVar, boost.used_gift_slug).show();
                        if (view instanceof wre) {
                        }
                        if (view instanceof k05) {
                        }
                        if (((lh1) mh1Var.y.get(i)).a == 9) {
                        }
                    } else {
                        oxa.q1(context, mh1Var.b, j2, boost, aveVar2);
                    }
                }
                aveVar = aveVar2;
                if (view instanceof wre) {
                }
                if (view instanceof k05) {
                }
                if (((lh1) mh1Var.y.get(i)).a == 9) {
                }
                break;
            default:
                xu5 xu5Var = (xu5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                xj6 xj6Var = (xj6) this.f;
                Context context2 = this.c;
                d89 adapter = xu5Var.m1.getAdapter();
                o22 o22Var = xu5Var.P1;
                if (adapter == o22Var) {
                    int size = o22Var.d.size();
                    int size2 = ((jv9) xu5Var.P1.h).e.size();
                    int size3 = ((jv9) xu5Var.P1.h).d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) xu5Var.P1.d.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) ((jv9) xu5Var.P1.h).d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) ((jv9) xu5Var.P1.h).e.get(((i4 - size) - size3) - 1);
                    }
                    if (xu5Var.f2 != null) {
                        pm.x1(xu5Var.u1.O);
                    }
                } else if (i == xu5Var.Q1) {
                    jlb O0 = rd7.w1(xu5Var.a).O0(Long.valueOf(j3));
                    nlb P0 = rd7.w1(xu5Var.a).P0(j3);
                    if (O0 != null) {
                        String K = lc2.K(false, O0);
                        if (!TextUtils.isEmpty(K)) {
                            str = tm6.r(rd7.w1(xu5Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                xu5Var.dismiss();
                                d41.j(eVar).j();
                            }
                        }
                    }
                    if (P0 == null || (cvbVar = P0.exported_invite) == null) {
                        if (!xu5Var.r2) {
                            xu5Var.r2 = true;
                            f9e f9eVar = new f9e();
                            f9eVar.legacy_revoke_permanent = true;
                            f9eVar.peer = rd7.w1(xu5Var.a).n1(-xu5Var.o2);
                            ConnectionsManager.getInstance(xu5Var.a).sendRequest(f9eVar, new df5(xu5Var, b));
                        }
                        str = null;
                    } else {
                        str = cvbVar.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= xu5Var.R1 && i < xu5Var.S1) {
                    tLObject = ((su5) xu5Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof w8d ? ((w8d) tLObject).id : tLObject instanceof jlb ? -((jlb) tLObject).id : 0L;
                    if (xj6Var == null || xj6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (xu5Var.Y1.h(j4) >= 0) {
                                we5 we5Var = (we5) xu5Var.Y1.f(j4);
                                xu5Var.Y1.l(j4);
                                xu5Var.N1.b(we5Var);
                            } else {
                                we5 we5Var2 = new we5(context2, tLObject);
                                we5Var2.setOnClickListener(xu5Var.k2);
                                xu5Var.Y1.k(j4, we5Var2);
                                xu5Var.N1.a(we5Var2, true);
                            }
                        }
                        xu5Var.J0(true);
                        pm.a4(xu5Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ih1(xu5 xu5Var, long j, e eVar, xj6 xj6Var, Context context) {
        this.d = xu5Var;
        this.b = j;
        this.e = eVar;
        this.f = xj6Var;
        this.c = context;
    }
}
