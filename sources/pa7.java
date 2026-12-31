// default package

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pa7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 18;
        byte b4 = 17;
        byte b5 = 29;
        byte b6 = 1;
        byte b7 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pm.h3(new dk6((gg7) obj2, tLObject, (ArrayList) obj, (byte) 25));
                break;
            case 1:
                gg7 gg7Var = (gg7) obj2;
                bo2 bo2Var = (bo2) obj;
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                    if (bo2Var != null) {
                        pm.h3(bo2Var);
                        break;
                    }
                }
                break;
            case 2:
                pm.h3(new xc7((kp7) obj2, tLObject, (i75) obj, (byte) 16));
                break;
            case 3:
                pm.h3(new xc7((rq7) obj2, tLObject, (nq7) obj, b4));
                break;
            case 4:
                rq7 rq7Var = (rq7) obj2;
                rq7Var.getClass();
                pm.h3(new xc7(rq7Var, tLObject, (j6e) obj, b3));
                break;
            case 5:
                ((h68) obj2).a(jxbVar, (guc) tLObject, (guc) obj);
                break;
            case 6:
                pm.h3(new ky7(obj2, (Object) jxbVar, obj, (byte) 7));
                break;
            case 7:
                m mVar = (m) obj2;
                TLObject tLObject2 = (TLObject) obj;
                mVar.getClass();
                if (!(tLObject instanceof asd)) {
                    pm.h3(new x78(mVar, jxbVar, tLObject2, b6));
                    break;
                } else {
                    pm.h3(new y78(mVar, (asd) tLObject, b6));
                    break;
                }
            case 8:
                m mVar2 = (m) obj2;
                uie uieVar = (uie) obj;
                if (tLObject == null) {
                    u12 u12Var = mVar2.i1;
                    if (u12Var == null || !((Boolean) u12Var.a(jxbVar)).booleanValue()) {
                        pm.h3(new ky7((Object) mVar2, (Object) jxbVar, (Object) uieVar, (byte) 11));
                        break;
                    }
                } else if (!(tLObject instanceof pqd)) {
                    if (tLObject instanceof qqd) {
                        pm.h3(new y78(mVar2, (qqd) tLObject, b2));
                        break;
                    }
                } else {
                    yjf yjfVar = mVar2.g1;
                    if (yjfVar == null) {
                        g8d g8dVar = ((pqd) tLObject).updates;
                        fac[] facVarArr = new fac[1];
                        int size = g8dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                a2d a2dVar = g8dVar.updates.get(i);
                                if (a2dVar instanceof h5d) {
                                    facVarArr[0] = ((h5d) a2dVar).message;
                                } else if (a2dVar instanceof e5d) {
                                    facVarArr[0] = ((e5d) a2dVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        mVar2.getMessagesController().d4(g8dVar, false);
                        pm.h3(new y78(mVar2, facVarArr, (byte) 2));
                        break;
                    } else {
                        yjfVar.a((pqd) tLObject);
                        break;
                    }
                }
                break;
            case 9:
                pm.h3(new h17((m) obj2, tLObject, jxbVar, (bxd) obj, (byte) 17));
                break;
            case 10:
                sb8 sb8Var = (sb8) obj2;
                tcb tcbVar = (tcb) obj;
                if (tLObject instanceof g8d) {
                    gg7.w1(sb8Var.x.g2).d4((g8d) tLObject, false);
                }
                pm.h3(new lb8(tcbVar, (byte) 0));
                break;
            case 11:
                pm.h3(new ky7(obj2, obj, (Object) tLObject, (byte) 23));
                break;
            case 12:
                qo8 qo8Var = (qo8) obj2;
                qo8Var.getClass();
                pm.h3(new h17(qo8Var, jxbVar, tLObject, (a4e) obj, (byte) 25));
                break;
            case 13:
                pm.h3(new h17((PrivacyControlActivity) obj2, jxbVar, tLObject, (boolean[]) obj, (byte) 27));
                break;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                pm.h3(new as8(privacySettingsActivity, (vre) obj, b2));
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                pm.h3(new h17((ProfileActivity) obj2, tLObject, (sad) obj, jxbVar, (byte) 29));
                break;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                pm.h3(new pu8((Object) profileActivity, (Object) tLObject, (Object) jxbVar, obj, (byte) 0));
                break;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                pm.h3(new pu8((e) profileActivity2, jxbVar, tLObject, (String) obj, (byte) 3));
                break;
            case 18:
                pm.h3(new pu8(obj2, tLObject, obj, jxbVar, (byte) 5));
                break;
            case 19:
                pm.h3(new ky7((sja) obj2, jxbVar, (e) obj, b5));
                break;
            case 20:
                pm.h3(new yy8((ev9) obj2, tLObject, (String) obj, b3));
                break;
            case 21:
                pm.h3(new yy8((ev9) obj2, tLObject, (lqb) obj, b4));
                break;
            case 22:
                pm.h3(new pu8(obj2, tLObject, obj, jxbVar, (byte) 13));
                break;
            case 23:
                hba hbaVar = (hba) obj2;
                qq1 qq1Var = (qq1) obj;
                if (tLObject == null) {
                    hbaVar.getClass();
                    break;
                } else {
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                    if (qq1Var != null) {
                        pm.h3(qq1Var);
                        break;
                    }
                }
                break;
            case 24:
                pm.h3(new yy8((rs1) obj2, jxbVar, (ykb) obj, b5));
                break;
            case 25:
                pm.h3(new lea((je8) obj2, jxbVar, (ykb) obj, b7));
                break;
            case 26:
                pm.h3(new pu8(obj2, (Object) tLObject, (Object) jxbVar, obj, (byte) 22));
                break;
            case 27:
                pm.h3(new s2a(obj2, obj, (byte) 13));
                break;
            case 28:
                jfa jfaVar = (jfa) obj2;
                jfaVar.getClass();
                pm.h3(new pu8((e) jfaVar, jxbVar, tLObject, (String) obj, (byte) 23));
                break;
            default:
                pm.h3(new s2a((bia) obj2, tLObject, (Context) obj));
                break;
        }
    }
}
