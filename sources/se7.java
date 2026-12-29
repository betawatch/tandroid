// default package

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class se7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ se7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 18;
        byte b3 = 17;
        byte b4 = 29;
        byte b5 = 1;
        byte b6 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nm.h3(new un6((mk7) obj2, tLObject, (ArrayList) obj, (byte) 25));
                break;
            case 1:
                mk7 mk7Var = (mk7) obj2;
                pp2 pp2Var = (pp2) obj;
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                    if (pp2Var != null) {
                        nm.h3(pp2Var);
                        break;
                    }
                }
                break;
            case 2:
                nm.h3(new kh7((qt7) obj2, tLObject, (ca5) obj, (byte) 16));
                break;
            case 3:
                nm.h3(new kh7((xu7) obj2, tLObject, (tu7) obj, b3));
                break;
            case 4:
                xu7 xu7Var = (xu7) obj2;
                xu7Var.getClass();
                nm.h3(new kh7(xu7Var, tLObject, (hxd) obj, b2));
                break;
            case 5:
                ((ua8) obj2).a(tL_error, (xpc) tLObject, (xpc) obj);
                break;
            case 6:
                nm.h3(new s28(obj2, (Object) tL_error, obj, (byte) 7));
                break;
            case 7:
                m mVar = (m) obj2;
                TLObject tLObject2 = (TLObject) obj;
                mVar.getClass();
                if (!(tLObject instanceof gjd)) {
                    nm.h3(new nc8(mVar, tL_error, tLObject2, b5));
                    break;
                } else {
                    nm.h3(new oc8(mVar, (gjd) tLObject, b5));
                    break;
                }
            case 8:
                m mVar2 = (m) obj2;
                t9e t9eVar = (t9e) obj;
                if (tLObject == null) {
                    y22 y22Var = mVar2.i1;
                    if (y22Var == null || !((Boolean) y22Var.a(tL_error)).booleanValue()) {
                        nm.h3(new s28((Object) mVar2, (Object) tL_error, (Object) t9eVar, (byte) 10));
                        break;
                    }
                } else if (!(tLObject instanceof aid)) {
                    if (tLObject instanceof bid) {
                        nm.h3(new oc8(mVar2, (bid) tLObject, (byte) 3));
                        break;
                    }
                } else {
                    ubf ubfVar = mVar2.g1;
                    if (ubfVar == null) {
                        y1d y1dVar = ((aid) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = y1dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                rvc rvcVar = y1dVar.updates.get(i);
                                if (rvcVar instanceof zyc) {
                                    messageArr[0] = ((zyc) rvcVar).message;
                                } else if (rvcVar instanceof wyc) {
                                    messageArr[0] = ((wyc) rvcVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        mVar2.getMessagesController().d4(y1dVar, false);
                        nm.h3(new oc8(mVar2, messageArr, (byte) 2));
                        break;
                    } else {
                        ubfVar.a((aid) tLObject);
                        break;
                    }
                }
                break;
            case 9:
                nm.h3(new f57((m) obj2, tLObject, tL_error, (znd) obj, (byte) 18));
                break;
            case 10:
                og8 og8Var = (og8) obj2;
                xjb xjbVar = (xjb) obj;
                if (tLObject instanceof y1d) {
                    mk7.w1(og8Var.x.g2).d4((y1d) tLObject, false);
                }
                nm.h3(new hg8(xjbVar, (byte) 0));
                break;
            case 11:
                nm.h3(new s28(obj2, obj, (Object) tLObject, (byte) 23));
                break;
            case 12:
                nt8 nt8Var = (nt8) obj2;
                nt8Var.getClass();
                nm.h3(new f57(nt8Var, tL_error, tLObject, (yud) obj, (byte) 25));
                break;
            case 13:
                nm.h3(new f57((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 27));
                break;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                nm.h3(new zw8(privacySettingsActivity, (tie) obj, (byte) 4));
                break;
            case 15:
                RectF rectF = ProfileActivity.o7;
                nm.h3(new pz8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 0));
                break;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                nm.h3(new pz8((Object) profileActivity, (Object) tLObject, tL_error, obj, (byte) 2));
                break;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                nm.h3(new f57(profileActivity2, tL_error, tLObject, (String) obj, (byte) 29));
                break;
            case 18:
                nm.h3(new pz8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 5));
                break;
            case 19:
                nm.h3(new s28((eqa) obj2, tL_error, (e) obj, b4));
                break;
            case 20:
                nm.h3(new e49((d1a) obj2, tLObject, (String) obj, b2));
                break;
            case 21:
                nm.h3(new e49((d1a) obj2, tLObject, (dxb) obj, b3));
                break;
            case 22:
                nm.h3(new pz8(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 13));
                break;
            case 23:
                oha ohaVar = (oha) obj2;
                jr1 jr1Var = (jr1) obj;
                if (tLObject == null) {
                    ohaVar.getClass();
                    break;
                } else {
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                    if (jr1Var != null) {
                        nm.h3(jr1Var);
                        break;
                    }
                }
                break;
            case 24:
                nm.h3(new e49((tka) obj2, tL_error, (isb) obj, b4));
                break;
            case 25:
                nm.h3(new uka((vka) obj2, tL_error, (isb) obj, b6));
                break;
            case 26:
                nm.h3(new pz8(obj2, (Object) tLObject, tL_error, obj, (byte) 22));
                break;
            case 27:
                ula ulaVar = (ula) obj2;
                ulaVar.getClass();
                nm.h3(new pz8(ulaVar, tL_error, tLObject, (String) obj));
                break;
            case 28:
                nm.h3(new t8a(obj2, obj, (byte) 13));
                break;
            default:
                nm.h3(new t8a((noa) obj2, tLObject, (Context) obj));
                break;
        }
    }
}
