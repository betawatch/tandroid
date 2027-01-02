// default package

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ p00(Context context, ave aveVar, long j, cwc cwcVar, ArrayList arrayList) {
        this.a = (byte) 2;
        this.c = context;
        this.d = aveVar;
        this.b = j;
        this.f = cwcVar;
        this.e = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tw4 tw4Var;
        ArrayList arrayList;
        TLObject tLObject;
        byte b = this.a;
        TLObject tLObject2 = null;
        Context context = this.c;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.f;
        final byte b2 = 1;
        switch (b) {
            case 0:
                z00 z00Var = (z00) obj3;
                ave aveVar = (ave) obj2;
                oz4 oz4Var = (oz4) obj;
                tw4 tw4Var2 = z00Var.g2;
                if (tw4Var2 != null && !tw4Var2.f()) {
                    long j2 = this.b;
                    Context context2 = this.c;
                    if ((j2 == 0 || j2 == yhf.h(z00Var.a).e()) && (arrayList = (tw4Var = z00Var.g2).h) != null) {
                        new f10(context2, aveVar, j2, tw4Var.d, arrayList, oz4Var, false).show();
                    } else {
                        new w00(context2, z00Var.a, z00Var.g2.d, null, j2, oz4Var, false, false).show();
                    }
                }
                z00Var.dismiss();
                break;
            case 1:
                f10 f10Var = (f10) obj3;
                o00 o00Var = new o00(context, (ave) obj2, new n00(j, true, null), f10Var.X1);
                o00Var.show();
                o00Var.h2 = (oz4) obj;
                f10Var.dismiss();
                break;
            case 2:
                new f10(this.c, (ave) obj2, this.b, (cwc) obj3, (ArrayList) obj, null, true).show();
                break;
            default:
                final h4a h4aVar = (h4a) obj3;
                Runnable runnable = (Runnable) obj2;
                cwc cwcVar = (cwc) obj;
                int i = h4aVar.S1;
                d4a d4aVar = h4aVar.n2;
                e61 e61Var = h4aVar.i2;
                if (!e61Var.U) {
                    if (h4aVar.X1 == null) {
                        e61Var.setLoading(true);
                        int emojiPadding = d4aVar.b.getEmojiPadding();
                        bu3 bu3Var = d4aVar.b;
                        if (emojiPadding > 0) {
                            bu3Var.m(true);
                        } else if (bu3Var.w) {
                            bu3Var.l();
                        }
                        final byte b3 = 0;
                        if (cwcVar == null) {
                            cz4 cz4Var = h4aVar.Y1;
                            final w8d b22 = rd7.w1(i).b2(Long.valueOf(h4aVar.T1));
                            if (b22 != null) {
                                if (!h4aVar.m2 || (tLObject = cz4Var.c) == null) {
                                    tLObject2 = cz4Var.b;
                                    if (tLObject2 == null && (tLObject2 = cz4Var.a) == null) {
                                        e61Var.setLoading(false);
                                        break;
                                    }
                                } else if (tLObject != null) {
                                    tLObject2 = tLObject;
                                }
                                if (!(tLObject2 instanceof zoc)) {
                                    if (tLObject2 instanceof TLRPC.TL_premiumGiftOption) {
                                        TLRPC.TL_premiumGiftOption tL_premiumGiftOption = (TLRPC.TL_premiumGiftOption) tLObject2;
                                        if (!"XTR".equalsIgnoreCase(tL_premiumGiftOption.currency)) {
                                            if (!i21.b()) {
                                                if (vj0.h().j() && cz4Var.g != null) {
                                                    t5c t5cVar = new t5c();
                                                    t5cVar.user_id = rd7.w1(i).u1(b22);
                                                    t5cVar.currency = cz4Var.g.a().c;
                                                    t5cVar.amount = (long) (Math.pow(10.0d, vj0.h().g(t5cVar.currency)) * (r2.b / 1000000.0d));
                                                    vj0.h().c(cz4Var.a.store_product, new lx(h4aVar, (byte) 16));
                                                    xge xgeVar = new xge();
                                                    xgeVar.purpose = t5cVar;
                                                    ConnectionsManager.getInstance(i).sendRequest(xgeVar, new k58((Object) h4aVar, (Object) t5cVar, (Object) xgeVar, (byte) 11));
                                                    break;
                                                }
                                            } else {
                                                LaunchActivity launchActivity = LaunchActivity.N1;
                                                if (launchActivity != null) {
                                                    Uri parse = Uri.parse(tL_premiumGiftOption.bot_url);
                                                    if (parse.getHost().equals("t.me")) {
                                                        if (parse.getPath().startsWith("/$") || parse.getPath().startsWith("/invoice/")) {
                                                            launchActivity.b1 = new a4a(h4aVar, b3);
                                                        } else {
                                                            launchActivity.a1 = true;
                                                        }
                                                    }
                                                    i4h.u(launchActivity, cz4Var.a.bot_url);
                                                    h4aVar.dismiss();
                                                    break;
                                                }
                                            }
                                        } else {
                                            nva.v(i, false).e(h4aVar.T1, tL_premiumGiftOption, h4aVar.U0(), new qjf() { // from class: z3a
                                                @Override // qjf
                                                public final void a(Object obj4, Object obj5) {
                                                    byte b4 = b3;
                                                    w8d w8dVar = b22;
                                                    h4a h4aVar2 = h4aVar;
                                                    Boolean bool = (Boolean) obj4;
                                                    String str = (String) obj5;
                                                    switch (b4) {
                                                        case 0:
                                                            if (bool.booleanValue()) {
                                                                Runnable runnable2 = h4aVar2.a2;
                                                                if (runnable2 != null) {
                                                                    runnable2.run();
                                                                }
                                                                pm.x1(h4aVar2.n2);
                                                                h4aVar2.dismiss();
                                                                pm.i3(new yr8(w8dVar, (byte) 1), 250L);
                                                            } else if (!TextUtils.isEmpty(str)) {
                                                                new d41(h4aVar2.H, h4aVar2.K0).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
                                                            }
                                                            h4aVar2.i2.setLoading(false);
                                                            break;
                                                        default:
                                                            if (bool.booleanValue()) {
                                                                Runnable runnable3 = h4aVar2.a2;
                                                                if (runnable3 != null) {
                                                                    runnable3.run();
                                                                }
                                                                pm.x1(h4aVar2.n2);
                                                                h4aVar2.dismiss();
                                                                pm.i3(new yr8(w8dVar, (byte) 3), 250L);
                                                            } else if (!TextUtils.isEmpty(str)) {
                                                                new d41(h4aVar2.H, h4aVar2.K0).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
                                                            }
                                                            h4aVar2.i2.setLoading(false);
                                                            break;
                                                    }
                                                }
                                            });
                                            break;
                                        }
                                    }
                                } else {
                                    zoc zocVar = (zoc) tLObject2;
                                    if (!"XTR".equalsIgnoreCase(zocVar.currency)) {
                                        cp0.m(new ArrayList(Arrays.asList(b22)), zocVar, null, h4aVar.U0(), new sv0(h4aVar, (byte) 13), new qe9(h4aVar, b22, (byte) 7), new tg9(h4aVar, (byte) 7));
                                        break;
                                    } else {
                                        nva.v(i, false).e(h4aVar.T1, zocVar, h4aVar.U0(), new qjf() { // from class: z3a
                                            @Override // qjf
                                            public final void a(Object obj4, Object obj5) {
                                                byte b4 = b2;
                                                w8d w8dVar = b22;
                                                h4a h4aVar2 = h4aVar;
                                                Boolean bool = (Boolean) obj4;
                                                String str = (String) obj5;
                                                switch (b4) {
                                                    case 0:
                                                        if (bool.booleanValue()) {
                                                            Runnable runnable2 = h4aVar2.a2;
                                                            if (runnable2 != null) {
                                                                runnable2.run();
                                                            }
                                                            pm.x1(h4aVar2.n2);
                                                            h4aVar2.dismiss();
                                                            pm.i3(new yr8(w8dVar, (byte) 1), 250L);
                                                        } else if (!TextUtils.isEmpty(str)) {
                                                            new d41(h4aVar2.H, h4aVar2.K0).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
                                                        }
                                                        h4aVar2.i2.setLoading(false);
                                                        break;
                                                    default:
                                                        if (bool.booleanValue()) {
                                                            Runnable runnable3 = h4aVar2.a2;
                                                            if (runnable3 != null) {
                                                                runnable3.run();
                                                            }
                                                            pm.x1(h4aVar2.n2);
                                                            h4aVar2.dismiss();
                                                            pm.i3(new yr8(w8dVar, (byte) 3), 250L);
                                                        } else if (!TextUtils.isEmpty(str)) {
                                                            new d41(h4aVar2.H, h4aVar2.K0).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
                                                        }
                                                        h4aVar2.i2.setLoading(false);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                            } else {
                                e61Var.setLoading(false);
                                break;
                            }
                        } else {
                            nva.v(i, false).g(h4aVar.W1, h4aVar.k2, h4aVar.l2, h4aVar.T1, h4aVar.U0(), new y3a(h4aVar, b2));
                            break;
                        }
                    } else {
                        o00 o00Var2 = new o00(context, h4aVar.K0, new n00(j, h4aVar.k2, h4aVar.U0()), h4aVar.X1);
                        o00Var2.show();
                        o00Var2.h2 = runnable;
                        pm.x1(d4aVar);
                        h4aVar.dismiss();
                        if (!h4aVar.r2) {
                            pm.i3(new a4a(h4aVar, (byte) 2), 500L);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ p00(nz0 nz0Var, long j, Context context, Object obj, Object obj2, byte b) {
        this.a = b;
        this.f = nz0Var;
        this.b = j;
        this.c = context;
        this.d = obj;
        this.e = obj2;
    }
}
