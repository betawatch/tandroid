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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh1 implements fb9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ oh1(sh1 sh1Var, Context context, long j, wue wueVar, t4b t4bVar) {
        this.d = sh1Var;
        this.c = context;
        this.b = j;
        this.e = wueVar;
        this.f = t4bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dc, code lost:
    
        if (r15.user_id < 0) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029f  */
    @Override // fb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, View view) {
        wue wueVar;
        long j;
        String str;
        kxb kxbVar;
        byte b = 2;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                sh1 sh1Var = (sh1) this.d;
                Context context = this.c;
                long j2 = this.b;
                wue wueVar2 = (wue) this.e;
                t4b t4bVar = (t4b) this.f;
                if (view instanceof e25) {
                    e25 e25Var = (e25) view;
                    glb boost = e25Var.getBoost();
                    boolean z = boost.giveaway;
                    if (!z || boost.stars <= 0) {
                        wueVar = wueVar2;
                        boolean z2 = boost.gift;
                        if (z2 || z) {
                            j = -1;
                            break;
                        } else {
                            j = -1;
                        }
                        if (!boost.unclaimed) {
                            if (z && boost.user_id == j) {
                                j31 j31Var = new j31(t4bVar.getParentActivity(), t4bVar.getResourceProvider());
                                j31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                j31Var.b.setText(rf6.M0(2131753258, null));
                                j31Var.b.setSingleLine(false);
                                j31Var.b.setMaxLines(2);
                                c41.g(t4bVar, j31Var, 2750).j();
                            } else if (!z2 && !z) {
                                t4bVar.presentFragment(ProfileActivity.m3(e25Var.getDialogId()));
                            }
                            if (view instanceof rre) {
                                uo0.y0(t4bVar, wueVar, j2, null);
                            }
                            if (view instanceof g25) {
                                uo0.y0(t4bVar, wueVar, j2, ((g25) view).getPrepaidGiveaway());
                            }
                            if (((rh1) sh1Var.y.get(i)).a == 9) {
                                sh1Var.c(Boolean.valueOf(sh1Var.H == 1));
                                break;
                            }
                        }
                        bqd bqdVar = new bqd();
                        bqdVar.giveaway_msg_id = boost.giveaway_msg_id;
                        bqdVar.to_id = boost.user_id;
                        bqdVar.from_id = gg7.w1(zhf.w0).C1(-sh1Var.M.id);
                        int i2 = boost.date;
                        bqdVar.date = i2;
                        bqdVar.via_giveaway = boost.giveaway;
                        int i3 = boost.expires - i2;
                        bqdVar.days = i3 / 86400;
                        bqdVar.months = (i3 / 30) / 86400;
                        if (boost.unclaimed) {
                            bqdVar.to_id = j;
                            bqdVar.flags = -1;
                        } else {
                            bqdVar.boost = boost;
                        }
                        new az4(t4bVar, bqdVar, boost.used_gift_slug).show();
                        if (view instanceof rre) {
                        }
                        if (view instanceof g25) {
                        }
                        if (((rh1) sh1Var.y.get(i)).a == 9) {
                        }
                    } else {
                        n2b.q1(context, sh1Var.b, j2, boost, wueVar2);
                    }
                }
                wueVar = wueVar2;
                if (view instanceof rre) {
                }
                if (view instanceof g25) {
                }
                if (((rh1) sh1Var.y.get(i)).a == 9) {
                }
                break;
            default:
                zw5 zw5Var = (zw5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                bm6 bm6Var = (bm6) this.f;
                Context context2 = this.c;
                vb9 adapter = zw5Var.m1.getAdapter();
                b32 b32Var = zw5Var.P1;
                if (adapter == b32Var) {
                    int size = b32Var.d.size();
                    int size2 = ((sz9) zw5Var.P1.h).e.size();
                    int size3 = ((sz9) zw5Var.P1.h).d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) zw5Var.P1.d.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) ((sz9) zw5Var.P1.h).d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) ((sz9) zw5Var.P1.h).e.get(((i4 - size) - size3) - 1);
                    }
                    if (zw5Var.f2 != null) {
                        pm.x1(zw5Var.u1.O);
                    }
                } else if (i == zw5Var.Q1) {
                    iqb O0 = gg7.w1(zw5Var.a).O0(Long.valueOf(j3));
                    lqb P0 = gg7.w1(zw5Var.a).P0(j3);
                    if (O0 != null) {
                        String K = gd2.K(false, O0);
                        if (!TextUtils.isEmpty(K)) {
                            str = zo6.q(gg7.w1(zw5Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                zw5Var.dismiss();
                                j41.j(eVar).j();
                            }
                        }
                    }
                    if (P0 == null || (kxbVar = P0.exported_invite) == null) {
                        if (!zw5Var.r2) {
                            zw5Var.r2 = true;
                            a9e a9eVar = new a9e();
                            a9eVar.legacy_revoke_permanent = true;
                            a9eVar.peer = gg7.w1(zw5Var.a).n1(-zw5Var.o2);
                            ConnectionsManager.getInstance(zw5Var.a).sendRequest(a9eVar, new zg5(zw5Var, b));
                        }
                        str = null;
                    } else {
                        str = kxbVar.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= zw5Var.R1 && i < zw5Var.S1) {
                    tLObject = ((uw5) zw5Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof s8d ? ((s8d) tLObject).id : tLObject instanceof iqb ? -((iqb) tLObject).id : 0L;
                    if (bm6Var == null || bm6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (zw5Var.Y1.h(j4) >= 0) {
                                sg5 sg5Var = (sg5) zw5Var.Y1.f(j4);
                                zw5Var.Y1.l(j4);
                                zw5Var.N1.b(sg5Var);
                            } else {
                                sg5 sg5Var2 = new sg5(context2, tLObject);
                                sg5Var2.setOnClickListener(zw5Var.k2);
                                zw5Var.Y1.k(j4, sg5Var2);
                                zw5Var.N1.a(sg5Var2, true);
                            }
                        }
                        zw5Var.J0(true);
                        pm.a4(zw5Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ oh1(zw5 zw5Var, long j, e eVar, bm6 bm6Var, Context context) {
        this.d = zw5Var;
        this.b = j;
        this.e = eVar;
        this.f = bm6Var;
        this.c = context;
    }
}
