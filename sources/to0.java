// default package

import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class to0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ to0(rd7 rd7Var, mv0 mv0Var, eo0 eo0Var) {
        this.a = (byte) 3;
        this.b = rd7Var;
        this.c = mv0Var;
        this.d = eo0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        byte b2 = 4;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pm.h3(new ib7(bvbVar, (xjf) obj3, tLObject, (rd7) obj, (xjf) obj2, (byte) 2));
                break;
            case 1:
                pm.h3(new ib7(bvbVar, (xjf) obj3, tLObject, (rd7) obj, (xjf) obj2, (byte) 3));
                break;
            case 2:
                hp0 hp0Var = (hp0) obj3;
                rd7 rd7Var = (rd7) obj;
                kp0 kp0Var = (kp0) obj2;
                if (bvbVar == null) {
                    if (tLObject != null) {
                        rd7Var.d4((k8d) tLObject, false);
                        pm.h3(new lz(kp0Var, (byte) 20));
                        break;
                    }
                } else {
                    pm.h3(new d20(hp0Var, bvbVar, (byte) 13));
                    break;
                }
                break;
            case 3:
                pm.h3(new ib7(tLObject, (rd7) obj, (mv0) obj3, (eo0) obj2, bvbVar));
                break;
            case 4:
                pm.h3(new v97((wp0) obj3, (CountDownLatch) obj2, tLObject, (pp0) obj, (byte) 11));
                break;
            case 5:
                pm.h3(new v97((wp0) obj3, (CountDownLatch) obj2, tLObject, (pp0) obj, (byte) 10));
                break;
            case 6:
                pm.h3(new v97((e61) obj3, tLObject, (ny0) obj2, (tu0) obj, (byte) 14));
                break;
            case 7:
                pm.h3(new ib7(obj3, (Object) bvbVar, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                pm.h3(new ib7((sw0) obj3, tLObject, (String[]) obj2, bvbVar, (bf) obj));
                break;
            case 9:
                pm.h3(new v97((r51) obj3, tLObject, (cib) obj2, (tv1) obj, (byte) 16));
                break;
            case 10:
                pm.h3(new ib7((e) obj3, (String) obj2, bvbVar, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 11:
                final sf1 sf1Var = (sf1) obj3;
                final bf bfVar = (bf) obj2;
                pzd pzdVar = (pzd) obj;
                sf1Var.getClass();
                if (bvbVar != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(bvbVar.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(bvbVar.text) && !"USERNAME_INVALID".equals(bvbVar.text)) {
                            pm.h3(new v97(sf1Var, bfVar, bvbVar, pzdVar, (byte) 22));
                            break;
                        } else {
                            pm.h3(new Runnable() { // from class: hf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b3;
                                    bf bfVar2 = bfVar;
                                    sf1 sf1Var2 = sf1Var;
                                    sf1Var2.getClass();
                                    switch (b5) {
                                        case 0:
                                            try {
                                                bfVar2.dismiss();
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                            }
                                            sf1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                bfVar2.dismiss();
                                            } catch (Exception e2) {
                                                xc4.g(e2, true);
                                            }
                                            sf1Var2.u0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        pm.h3(new Runnable() { // from class: hf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                bf bfVar2 = bfVar;
                                sf1 sf1Var2 = sf1Var;
                                sf1Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        try {
                                            bfVar2.dismiss();
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                        }
                                        sf1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            bfVar2.dismiss();
                                        } catch (Exception e2) {
                                            xc4.g(e2, true);
                                        }
                                        sf1Var2.u0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    pm.h3(new vv0(sf1Var, bfVar, (w8d) tLObject, (byte) 15));
                    break;
                }
            case 12:
                pm.h3(new v97((mh1) obj3, (CountDownLatch) obj2, tLObject, (jh1) obj, (byte) 26));
                break;
            case 13:
                pm.h3(new v97((mh1) obj3, (CountDownLatch) obj2, tLObject, (jh1) obj, (byte) 25));
                break;
            case 14:
                pm.h3(new ib7((e) obj3, (String) obj2, bvbVar, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                pm.h3(new v97((ku1) obj3, (mq1) obj2, tLObject, (jv0) obj, (byte) 28));
                break;
            case 16:
                ku1 ku1Var = (ku1) obj3;
                d9e d9eVar = (d9e) obj;
                pm.h3(new pj0((bf[]) obj2, (byte) 3));
                if (bvbVar != null) {
                    pm.h3(new jo1(ku1Var, bvbVar, d9eVar, b3));
                    break;
                } else {
                    ku1Var.getMessagesController().d4((k8d) tLObject, false);
                    break;
                }
            case 17:
                ku1 ku1Var2 = (ku1) obj3;
                long[] jArr = (long[]) obj;
                pm.r((po1) obj2);
                ku1Var2.A5.k.voiceTranscriptionRated = true;
                ku1Var2.getMessagesStorage().j2(n57.E0(ku1Var2.A5.k), ku1Var2.A5.j1(), ku1Var2.A5.k);
                pm.i3(new sn1(ku1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                pm.h3(new ib7((e) obj3, (String) obj2, bvbVar, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                pm.h3(new jo1(obj3, obj2, obj, (byte) 23));
                break;
            case 20:
                pm.h3(new ib7(obj3, (Object) bvbVar, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                dk3 dk3Var = (dk3) obj3;
                dk3Var.getClass();
                pm.h3(new ib7((fq7) dk3Var, (Object) tLObject, obj2, obj, bvbVar, (byte) 27));
                break;
            case 22:
                pm.h3(new mh3((dk3) obj3, (efb) obj2, (LaunchActivity) obj, b3));
                break;
            case 23:
                pm.h3(new po1((iw1) obj3, (bf[]) obj2, tLObject, (t25) obj, (byte) 13));
                break;
            case 24:
                pm.h3(new po1((y14) obj3, (mce) obj2, tLObject, (Runnable) obj, (byte) 14));
                break;
            case 25:
                pm.h3(new pf4((z71) obj3, (bf) obj2, (xc7) obj, b2));
                break;
            case 26:
                pm.h3(new pf4(obj3, obj2, obj, (byte) 5));
                break;
            case 27:
                pm.h3(new xy4(obj3, (Object) tLObject, obj2, obj, (Object) bvbVar, (byte) 1));
                break;
            case 28:
                vb5 vb5Var = (vb5) obj3;
                jlb jlbVar = (jlb) obj2;
                r2c r2cVar = (r2c) obj;
                if (tLObject == null) {
                    pm.h3(new f65(vb5Var, bvbVar, b2));
                    break;
                } else {
                    k8d k8dVar = (k8d) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < k8dVar.updates.size()) {
                            e2d e2dVar = k8dVar.updates.get(i);
                            if (e2dVar instanceof m4d) {
                                pm.h3(new po1(vb5Var, jlbVar, r2cVar, (m4d) e2dVar, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    rd7.w1(vb5Var.m1.a).d4(k8dVar, false);
                    break;
                }
            default:
                pm.h3(new xy4((vb5) obj3, (bf) obj2, tLObject, (dke) obj, bvbVar));
                break;
        }
    }

    public /* synthetic */ to0(xjf xjfVar, rd7 rd7Var, xjf xjfVar2, byte b) {
        this.a = b;
        this.c = xjfVar;
        this.b = rd7Var;
        this.d = xjfVar2;
    }

    public /* synthetic */ to0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
