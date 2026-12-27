// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tn7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        byte b2 = 26;
        byte b3 = 15;
        byte b4 = 16;
        byte b5 = 27;
        byte b6 = 28;
        switch (this.a) {
            case 0:
                wp7 wp7Var = (wp7) this.b;
                cs2 cs2Var = (cs2) this.c;
                if (tL_error == null) {
                    wp7Var.f4((TLRPC.Updates) tLObject, false);
                    if (cs2Var != null) {
                        an.h3(cs2Var);
                        break;
                    }
                }
                break;
            case 1:
                an.h3(new cn7((dz7) this.b, tLObject, (de5) this.c, b3));
                break;
            case 2:
                an.h3(new cn7((k08) this.b, tLObject, (g08) this.c, b4));
                break;
            case 3:
                k08 k08Var = (k08) this.b;
                b1d b1dVar = (b1d) this.c;
                k08Var.getClass();
                an.h3(new cn7(k08Var, tLObject, b1dVar, (byte) 17));
                break;
            case 4:
                ((xf8) this.b).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) this.c);
                break;
            case 5:
                an.h3(new h98(this.b, (Object) tL_error, this.c, (byte) 4));
                break;
            case 6:
                p pVar = (p) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    an.h3(new th8(pVar, tL_error, tLObject2, b));
                    break;
                } else {
                    an.h3(new n18(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, b2));
                    break;
                }
            case 7:
                p pVar2 = (p) this.b;
                odd oddVar = (odd) this.c;
                if (tLObject == null) {
                    u42 u42Var = pVar2.i1;
                    if (u42Var == null || !((Boolean) u42Var.a(tL_error)).booleanValue()) {
                        an.h3(new h98((Object) pVar2, (Object) tL_error, (Object) oddVar, (byte) 7));
                        break;
                    }
                } else if (!(tLObject instanceof zmc)) {
                    if (tLObject instanceof anc) {
                        an.h3(new n18(pVar2, (anc) tLObject, b6));
                        break;
                    }
                } else {
                    ege egeVar = pVar2.g1;
                    if (egeVar == null) {
                        TLRPC.Updates updates = ((zmc) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                p8c p8cVar = updates.updates.get(i);
                                if (p8cVar instanceof wbc) {
                                    messageArr[0] = ((wbc) p8cVar).message;
                                } else if (p8cVar instanceof tbc) {
                                    messageArr[0] = ((tbc) p8cVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        pVar2.getMessagesController().f4(updates, false);
                        an.h3(new n18(pVar2, messageArr, b5));
                        break;
                    } else {
                        egeVar.a((zmc) tLObject);
                        break;
                    }
                }
                break;
            case 8:
                an.h3(new cb7((p) this.b, tLObject, tL_error, (rrc) this.c, (byte) 17));
                break;
            case 9:
                am8 am8Var = (am8) this.b;
                qsb qsbVar = (qsb) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    wp7.w1(am8Var.x.g2).f4((TLRPC.Updates) tLObject, false);
                }
                an.h3(new tl8(qsbVar, (byte) 0));
                break;
            case 10:
                an.h3(new h98(this.b, this.c, (Object) tLObject, (byte) 20));
                break;
            case 11:
                gz8 gz8Var = (gz8) this.b;
                syc sycVar = (syc) this.c;
                gz8Var.getClass();
                an.h3(new cb7(gz8Var, tL_error, tLObject, sycVar, (byte) 24));
                break;
            case 12:
                an.h3(new cb7((PrivacyControlActivity) this.b, tL_error, tLObject, (boolean[]) this.c, (byte) 26));
                break;
            case 13:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                cnd cndVar = (cnd) this.c;
                privacySettingsActivity.getClass();
                an.h3(new qk8(privacySettingsActivity, cndVar, (byte) 29));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                uec uecVar = (uec) this.c;
                RectF rectF = ProfileActivity.o7;
                an.h3(new cb7(profileActivity, tLObject, uecVar, tL_error, (byte) 29));
                break;
            case 15:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                int[] iArr = (int[]) this.c;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                an.h3(new m59((Object) profileActivity2, (Object) tLObject, (Object) tL_error, (Object) iArr, (byte) 1));
                break;
            case 16:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                String str = (String) this.c;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity3.getClass();
                an.h3(new cb7(profileActivity3, tL_error, tLObject, str, (byte) 28));
                break;
            case 17:
                an.h3(new m59(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 4));
                break;
            case 18:
                an.h3(new h98((vxa) this.b, tL_error, (e) this.c, b2));
                break;
            case 19:
                an.h3(new dg9((z7a) this.b, tLObject, (String) this.c, b3));
                break;
            case 20:
                an.h3(new dg9((z7a) this.b, tLObject, (TLRPC.ChatFull) this.c, b4));
                break;
            case 21:
                an.h3(new m59(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 12));
                break;
            case 22:
                xoa xoaVar = (xoa) this.b;
                ss1 ss1Var = (ss1) this.c;
                if (tLObject == null) {
                    xoaVar.getClass();
                    break;
                } else {
                    xoaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    if (ss1Var != null) {
                        an.h3(ss1Var);
                        break;
                    }
                }
                break;
            case 23:
                an.h3(new dg9((isa) this.b, tL_error, (TLRPC.TL_authorization) this.c, b5));
                break;
            case 24:
                an.h3(new dg9((jsa) this.b, tL_error, (TLRPC.TL_authorization) this.c, b6));
                break;
            case 25:
                an.h3(new m59(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 21));
                break;
            case 26:
                jta jtaVar = (jta) this.b;
                String str2 = (String) this.c;
                jtaVar.getClass();
                an.h3(new m59((m28) jtaVar, (TLObject) tL_error, (Object) tLObject, str2, (byte) 22));
                break;
            case 27:
                an.h3(new oma(this.b, this.c, (byte) 8));
                break;
            case 28:
                an.h3(new oma((bwa) this.b, tLObject, (Context) this.c));
                break;
            default:
                Utilities.d.b(new m59(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 25));
                break;
        }
    }
}
