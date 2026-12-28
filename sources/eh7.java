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
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eh7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        byte b2 = 26;
        byte b3 = 16;
        byte b4 = 15;
        byte b5 = 27;
        byte b6 = 28;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                op2 op2Var = (op2) this.c;
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                    if (op2Var != null) {
                        nm.h3(op2Var);
                        break;
                    }
                }
                break;
            case 1:
                nm.h3(new jg7((ls7) this.b, tLObject, (aa5) this.c, b4));
                break;
            case 2:
                nm.h3(new jg7((st7) this.b, tLObject, (ot7) this.c, b3));
                break;
            case 3:
                st7 st7Var = (st7) this.b;
                mud mudVar = (mud) this.c;
                st7Var.getClass();
                nm.h3(new jg7(st7Var, tLObject, mudVar, (byte) 17));
                break;
            case 4:
                ((c98) this.b).a(tL_error, (fnc) tLObject, (fnc) this.c);
                break;
            case 5:
                nm.h3(new o28(this.b, (Object) tL_error, this.c, (byte) 4));
                break;
            case 6:
                m mVar = (m) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                mVar.getClass();
                if (!(tLObject instanceof mgd)) {
                    nm.h3(new va8(mVar, tL_error, tLObject2, b));
                    break;
                } else {
                    nm.h3(new wu7(mVar, (mgd) tLObject, b2));
                    break;
                }
            case 7:
                m mVar2 = (m) this.b;
                w6e w6eVar = (w6e) this.c;
                if (tLObject == null) {
                    x22 x22Var = mVar2.i1;
                    if (x22Var == null || !((Boolean) x22Var.a(tL_error)).booleanValue()) {
                        nm.h3(new o28((Object) mVar2, (Object) tL_error, (Object) w6eVar, (byte) 7));
                        break;
                    }
                } else if (!(tLObject instanceof gfd)) {
                    if (tLObject instanceof hfd) {
                        nm.h3(new wu7(mVar2, (hfd) tLObject, b6));
                        break;
                    }
                } else {
                    d8f d8fVar = mVar2.g1;
                    if (d8fVar == null) {
                        ezc ezcVar = ((gfd) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = ezcVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                zsc zscVar = ezcVar.updates.get(i);
                                if (zscVar instanceof gwc) {
                                    messageArr[0] = ((gwc) zscVar).message;
                                } else if (zscVar instanceof dwc) {
                                    messageArr[0] = ((dwc) zscVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        mVar2.getMessagesController().f4(ezcVar, false);
                        nm.h3(new wu7(mVar2, messageArr, b5));
                        break;
                    } else {
                        d8fVar.a((gfd) tLObject);
                        break;
                    }
                }
                break;
            case 8:
                nm.h3(new t47((m) this.b, tLObject, tL_error, (eld) this.c, (byte) 17));
                break;
            case 9:
                we8 we8Var = (we8) this.b;
                cib cibVar = (cib) this.c;
                if (tLObject instanceof ezc) {
                    gj7.w1(we8Var.x.g2).f4((ezc) tLObject, false);
                }
                nm.h3(new pe8(cibVar, (byte) 0));
                break;
            case 10:
                nm.h3(new o28(this.b, this.c, (Object) tLObject, (byte) 20));
                break;
            case 11:
                vr8 vr8Var = (vr8) this.b;
                dsd dsdVar = (dsd) this.c;
                vr8Var.getClass();
                nm.h3(new t47(vr8Var, tL_error, tLObject, dsdVar, (byte) 24));
                break;
            case 12:
                nm.h3(new t47((PrivacyControlActivity) this.b, tL_error, tLObject, (boolean[]) this.c, (byte) 26));
                break;
            case 13:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                xfe xfeVar = (xfe) this.c;
                privacySettingsActivity.getClass();
                nm.h3(new nd8(privacySettingsActivity, xfeVar, (byte) 29));
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                g1d g1dVar = (g1d) this.c;
                RectF rectF = ProfileActivity.o7;
                nm.h3(new t47(profileActivity, tLObject, g1dVar, tL_error, (byte) 29));
                break;
            case 15:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                int[] iArr = (int[]) this.c;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getClass();
                nm.h3(new xx8((Object) profileActivity2, (Object) tLObject, (Object) tL_error, (Object) iArr, (byte) 1));
                break;
            case 16:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                String str = (String) this.c;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity3.getClass();
                nm.h3(new t47(profileActivity3, tL_error, tLObject, str, (byte) 28));
                break;
            case 17:
                nm.h3(new xx8(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 4));
                break;
            case 18:
                nm.h3(new o28((loa) this.b, tL_error, (e) this.c, b2));
                break;
            case 19:
                nm.h3(new d89((kz9) this.b, tLObject, (String) this.c, b3));
                break;
            case 20:
                nm.h3(new d89((kz9) this.b, tLObject, (vub) this.c, b4));
                break;
            case 21:
                nm.h3(new xx8(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 12));
                break;
            case 22:
                vfa vfaVar = (vfa) this.b;
                hr1 hr1Var = (hr1) this.c;
                if (tLObject == null) {
                    vfaVar.getClass();
                    break;
                } else {
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    if (hr1Var != null) {
                        nm.h3(hr1Var);
                        break;
                    }
                }
                break;
            case 23:
                nm.h3(new d89((zia) this.b, tL_error, (aqb) this.c, b5));
                break;
            case 24:
                nm.h3(new d89((aja) this.b, tL_error, (aqb) this.c, b6));
                break;
            case 25:
                nm.h3(new xx8(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 21));
                break;
            case 26:
                zja zjaVar = (zja) this.b;
                String str2 = (String) this.c;
                zjaVar.getClass();
                nm.h3(new xx8((uv7) zjaVar, (TLObject) tL_error, (Object) tLObject, str2, (byte) 22));
                break;
            case 27:
                nm.h3(new mda(this.b, this.c, (byte) 8));
                break;
            case 28:
                nm.h3(new mda((rma) this.b, tLObject, (Context) this.c));
                break;
            default:
                Utilities.d.b(new xx8(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 25));
                break;
        }
    }
}
