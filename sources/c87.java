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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c87 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c87(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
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
                pm.h3(new yh6((rd7) obj2, tLObject, (ArrayList) obj, (byte) 25));
                break;
            case 1:
                rd7 rd7Var = (rd7) obj2;
                fn2 fn2Var = (fn2) obj;
                if (bvbVar == null) {
                    rd7Var.d4((k8d) tLObject, false);
                    if (fn2Var != null) {
                        pm.h3(fn2Var);
                        break;
                    }
                }
                break;
            case 2:
                pm.h3(new ka7((xm7) obj2, tLObject, (m55) obj, (byte) 16));
                break;
            case 3:
                pm.h3(new ka7((eo7) obj2, tLObject, (ao7) obj, b4));
                break;
            case 4:
                eo7 eo7Var = (eo7) obj2;
                eo7Var.getClass();
                pm.h3(new ka7(eo7Var, tLObject, (o6e) obj, b3));
                break;
            case 5:
                ((r38) obj2).a(bvbVar, (ytc) tLObject, (ytc) obj);
                break;
            case 6:
                pm.h3(new uv7(obj2, (Object) bvbVar, obj, (byte) 7));
                break;
            case 7:
                m mVar = (m) obj2;
                TLObject tLObject2 = (TLObject) obj;
                mVar.getClass();
                if (!(tLObject instanceof fsd)) {
                    pm.h3(new i58(mVar, bvbVar, tLObject2, b6));
                    break;
                } else {
                    pm.h3(new j58(mVar, (fsd) tLObject, b6));
                    break;
                }
            case 8:
                m mVar2 = (m) obj2;
                cje cjeVar = (cje) obj;
                if (tLObject == null) {
                    h12 h12Var = mVar2.i1;
                    if (h12Var == null || !((Boolean) h12Var.a(bvbVar)).booleanValue()) {
                        pm.h3(new uv7((Object) mVar2, (Object) bvbVar, (Object) cjeVar, (byte) 11));
                        break;
                    }
                } else if (!(tLObject instanceof uqd)) {
                    if (tLObject instanceof vqd) {
                        pm.h3(new j58(mVar2, (vqd) tLObject, b2));
                        break;
                    }
                } else {
                    xjf xjfVar = mVar2.g1;
                    if (xjfVar == null) {
                        k8d k8dVar = ((uqd) tLObject).updates;
                        a9c[] a9cVarArr = new a9c[1];
                        int size = k8dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                e2d e2dVar = k8dVar.updates.get(i);
                                if (e2dVar instanceof l5d) {
                                    a9cVarArr[0] = ((l5d) e2dVar).message;
                                } else if (e2dVar instanceof i5d) {
                                    a9cVarArr[0] = ((i5d) e2dVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        mVar2.getMessagesController().d4(k8dVar, false);
                        pm.h3(new j58(mVar2, a9cVarArr, (byte) 2));
                        break;
                    } else {
                        xjfVar.a((uqd) tLObject);
                        break;
                    }
                }
                break;
            case 9:
                pm.h3(new az6((m) obj2, tLObject, bvbVar, (gxd) obj, (byte) 17));
                break;
            case 10:
                a98 a98Var = (a98) obj2;
                j7b j7bVar = (j7b) obj;
                if (tLObject instanceof k8d) {
                    rd7.w1(a98Var.x.g2).d4((k8d) tLObject, false);
                }
                pm.h3(new t88(j7bVar, (byte) 0));
                break;
            case 11:
                pm.h3(new uv7(obj2, obj, (Object) tLObject, (byte) 23));
                break;
            case 12:
                ql8 ql8Var = (ql8) obj2;
                ql8Var.getClass();
                pm.h3(new az6(ql8Var, bvbVar, tLObject, (f4e) obj, (byte) 25));
                break;
            case 13:
                pm.h3(new az6((PrivacyControlActivity) obj2, bvbVar, tLObject, (boolean[]) obj, (byte) 27));
                break;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                pm.h3(new xo8(privacySettingsActivity, (ase) obj, b2));
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                pm.h3(new az6((ProfileActivity) obj2, tLObject, (wad) obj, bvbVar, (byte) 29));
                break;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                pm.h3(new mr8((Object) profileActivity, (Object) tLObject, (Object) bvbVar, obj, (byte) 0));
                break;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                pm.h3(new mr8((e) profileActivity2, bvbVar, tLObject, (String) obj, (byte) 3));
                break;
            case 18:
                pm.h3(new mr8(obj2, tLObject, obj, bvbVar, (byte) 5));
                break;
            case 19:
                pm.h3(new uv7((cfa) obj2, bvbVar, (e) obj, b5));
                break;
            case 20:
                pm.h3(new qv8((vq9) obj2, tLObject, (String) obj, b3));
                break;
            case 21:
                pm.h3(new qv8((vq9) obj2, tLObject, (nlb) obj, b4));
                break;
            case 22:
                pm.h3(new mr8(obj2, tLObject, obj, bvbVar, (byte) 13));
                break;
            case 23:
                u6a u6aVar = (u6a) obj2;
                jq1 jq1Var = (jq1) obj;
                if (tLObject == null) {
                    u6aVar.getClass();
                    break;
                } else {
                    u6aVar.getMessagesController().d4((k8d) tLObject, false);
                    if (jq1Var != null) {
                        pm.h3(jq1Var);
                        break;
                    }
                }
                break;
            case 24:
                pm.h3(new qv8((is1) obj2, bvbVar, (qfb) obj, b5));
                break;
            case 25:
                pm.h3(new y9a((i88) obj2, bvbVar, (qfb) obj, b7));
                break;
            case 26:
                pm.h3(new mr8(obj2, (Object) tLObject, (Object) bvbVar, obj, (byte) 22));
                break;
            case 27:
                pm.h3(new iy9(obj2, obj, (byte) 13));
                break;
            case 28:
                xaa xaaVar = (xaa) obj2;
                xaaVar.getClass();
                pm.h3(new mr8((e) xaaVar, bvbVar, tLObject, (String) obj, (byte) 23));
                break;
            default:
                pm.h3(new iy9((lda) obj2, tLObject, (Context) obj));
                break;
        }
    }
}
