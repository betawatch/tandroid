// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pk7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 17;
        byte b4 = 29;
        byte b5 = 1;
        byte b6 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                an.h3(new rt6((byte) 25, obj2, obj, tLObject));
                break;
            case 1:
                kq7 kq7Var = (kq7) obj2;
                ds2 ds2Var = (ds2) obj;
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    if (ds2Var != null) {
                        an.h3(ds2Var);
                        break;
                    }
                }
                break;
            case 2:
                an.h3(new rn7((rz7) obj2, tLObject, (ee5) obj, (byte) 15));
                break;
            case 3:
                an.h3(new rn7((y08) obj2, tLObject, (u08) obj, b2));
                break;
            case 4:
                y08 y08Var = (y08) obj2;
                y08Var.getClass();
                an.h3(new rn7(y08Var, tLObject, (j2d) obj, b3));
                break;
            case 5:
                ((xg8) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                break;
            case 6:
                an.h3(new m98(obj2, (Object) tL_error, obj, (byte) 5));
                break;
            case 7:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    an.h3(new ti8(pVar, tL_error, tLObject2, b5));
                    break;
                } else {
                    an.h3(new y18(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b4));
                    break;
                }
            case 8:
                p pVar2 = (p) obj2;
                yed yedVar = (yed) obj;
                if (tLObject == null) {
                    v42 v42Var = pVar2.i1;
                    if (v42Var == null || !((Boolean) v42Var.a(tL_error)).booleanValue()) {
                        an.h3(new m98((Object) pVar2, (Object) tL_error, (Object) yedVar, (byte) 8));
                        break;
                    }
                } else if (!(tLObject instanceof hoc)) {
                    if (tLObject instanceof ioc) {
                        an.h3(new wi8(pVar2, (ioc) tLObject, b5));
                        break;
                    }
                } else {
                    qhe qheVar = pVar2.g1;
                    if (qheVar == null) {
                        TLRPC.Updates updates = ((hoc) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                x9c x9cVar = updates.updates.get(i);
                                if (x9cVar instanceof edc) {
                                    messageArr[0] = ((edc) x9cVar).message;
                                } else if (x9cVar instanceof bdc) {
                                    messageArr[0] = ((bdc) x9cVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        pVar2.getMessagesController().f4(updates, false);
                        an.h3(new wi8(pVar2, messageArr, b6));
                        break;
                    } else {
                        qheVar.a((hoc) tLObject);
                        break;
                    }
                }
                break;
            case 9:
                an.h3(new qb7((p) obj2, tLObject, tL_error, (zsc) obj, (byte) 17));
                break;
            case 10:
                an8 an8Var = (an8) obj2;
                ptb ptbVar = (ptb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    kq7.w1(an8Var.x.g2).f4((TLRPC.Updates) tLObject, false);
                }
                an.h3(new tm8(ptbVar, (byte) 0));
                break;
            case 11:
                an.h3(new m98(obj2, obj, (Object) tLObject, (byte) 21));
                break;
            case 12:
                g09 g09Var = (g09) obj2;
                g09Var.getClass();
                an.h3(new qb7(g09Var, tL_error, tLObject, (a0d) obj, (byte) 24));
                break;
            case 13:
                an.h3(new qb7((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                break;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                an.h3(new g49(privacySettingsActivity, (lod) obj, (byte) 2));
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                an.h3(new qb7((ProfileActivity) obj2, tLObject, (cgc) obj, tL_error, (byte) 29));
                break;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                an.h3(new l69((Object) profileActivity, (Object) tLObject, (Object) tL_error, obj, (byte) 1));
                break;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                an.h3(new qb7(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                break;
            case 18:
                an.h3(new l69(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 4));
                break;
            case 19:
                an.h3(new m98(obj2, (Object) tL_error, obj, (byte) 27));
                break;
            case 20:
                an.h3(new zc9((y8a) obj2, tLObject, (String) obj, b2));
                break;
            case 21:
                an.h3(new zc9((y8a) obj2, tLObject, (TLRPC.ChatFull) obj, b3));
                break;
            case 22:
                an.h3(new l69(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 12));
                break;
            case 23:
                wpa wpaVar = (wpa) obj2;
                ts1 ts1Var = (ts1) obj;
                if (tLObject == null) {
                    wpaVar.getClass();
                    break;
                } else {
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    if (ts1Var != null) {
                        an.h3(ts1Var);
                        break;
                    }
                }
                break;
            case 24:
                an.h3(new zc9((hta) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 28));
                break;
            case 25:
                an.h3(new zc9((ita) obj2, tL_error, (TLRPC.TL_authorization) obj, b4));
                break;
            case 26:
                an.h3(new l69(obj2, (Object) tLObject, (Object) tL_error, obj, (byte) 21));
                break;
            case 27:
                jua juaVar = (jua) obj2;
                juaVar.getClass();
                an.h3(new l69((a38) juaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 22));
                break;
            case 28:
                an.h3(new tja(obj2, obj, (byte) 11));
                break;
            default:
                an.h3(new tja((bxa) obj2, tLObject, (Context) obj));
                break;
        }
    }
}
