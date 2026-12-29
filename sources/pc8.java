// default package

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class pc8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pc8(ax7 ax7Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = ax7Var;
        this.d = obj;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        dc7 dc7Var = null;
        r1 = null;
        r1 = null;
        em1 em1Var = null;
        dc7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                String str = (String) this.c;
                rnd rndVar = (rnd) this.d;
                mVar.getClass();
                nm.h3(new rm7(mVar, tL_error, tLObject, str, rndVar, (byte) 5));
                break;
            case 1:
                nm.h3(new f57((og8) this.b, tLObject, (TL_stories.StoryItem) this.c, (ubf) this.d, (byte) 20));
                break;
            case 2:
                nm.h3(new f57((hl8) this.b, tLObject, (t9f) this.c, (TLRPC.Photo) this.d, (byte) 24));
                break;
            case 3:
                nm.h3(new rm7((sx8) this.b, tLObject, (l2d) this.c, (osb) this.d, tL_error, (byte) 11));
                break;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ze zeVar = (ze) this.c;
                fpd fpdVar = (fpd) this.d;
                privacySettingsActivity.getClass();
                nm.h3(new f57(privacySettingsActivity, zeVar, tLObject, fpdVar, (byte) 28));
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                a4d a4dVar = (a4d) this.c;
                z09 z09Var = (z09) this.d;
                RectF rectF = ProfileActivity.o7;
                nm.h3(new rm7(profileActivity, tLObject, a4dVar, z09Var, tL_error, (byte) 13));
                break;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str2 = (String) this.c;
                k2d k2dVar = (k2d) this.d;
                RectF rectF2 = ProfileActivity.o7;
                nm.h3(new rm7(profileActivity2, tLObject, str2, k2dVar, tL_error, (byte) 14));
                break;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                l2d l2dVar = (l2d) this.c;
                osb osbVar = (osb) this.d;
                RectF rectF3 = ProfileActivity.o7;
                nm.h3(new rm7(profileActivity3, tLObject, l2dVar, osbVar, tL_error, (byte) 15));
                break;
            case 8:
                nm.h3(new pz8(this.b, (Object) tLObject, this.c, this.d, (byte) 4));
                break;
            case 9:
                nm.h3(new rm7((jb9) this.b, tLObject, (ArrayList) this.c, (x5e) this.d, tL_error, (byte) 18));
                break;
            case 10:
                nm.h3(new rm7((yba) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (k2d) this.d, (byte) 21));
                break;
            case 11:
                nm.h3(new rm7((xea) this.b, tLObject, (fbc) this.c, tL_error, (o7e) this.d, (byte) 23));
                break;
            case 12:
                nm.h3(new pz8(this.b, (Object) tLObject, this.d, this.c, (byte) 17));
                break;
            case 13:
                oha ohaVar = (oha) this.b;
                e eVar = (e) this.c;
                xzd xzdVar = (xzd) this.d;
                if (tL_error != null) {
                    nm.h3(new wga(ohaVar, tL_error, eVar, xzdVar, (byte) 1));
                    break;
                } else {
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                    break;
                }
            case 14:
                nm.h3(new tfa((oha) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ze zeVar2 = (ze) this.c;
                isb isbVar = (isb) this.d;
                sessionsActivity.getClass();
                nm.h3(new pz8((Object) sessionsActivity, (Object) zeVar2, tL_error, (Object) isbVar, (byte) 21));
                break;
            case 16:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ze zeVar3 = (ze) this.c;
                y4d y4dVar = (y4d) this.d;
                sessionsActivity2.getClass();
                nm.h3(new pz8((Object) sessionsActivity2, (Object) zeVar3, tL_error, (Object) y4dVar, (byte) 20));
                break;
            case 17:
                nm.h3(new pz8(tLObject, (boolean[]) this.b, (pv0) this.c, (l2d) this.d));
                break;
            case 18:
                Utilities.d.b(new rm7((ava) this.b, tLObject, tL_error, (HashSet) this.c, (uka) this.d, (byte) 27));
                break;
            case 19:
                v4b v4bVar = (v4b) this.b;
                e21 e21Var = (e21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof y1d)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            nm.h3(new uka(v4bVar, e21Var, tL_error));
                            break;
                        } else {
                            nm.h3(new l3a(v4bVar, e21Var, Long.parseLong(tL_error.text.substring(26)), (byte) 2));
                            break;
                        }
                    }
                } else {
                    mk7.w1(v4bVar.a).d4((y1d) tLObject, false);
                    nm.h3(new uka((Object) v4bVar, (Object) e21Var, (Object) tL_starGiftUnique, (byte) 14));
                    break;
                }
                break;
            case 20:
                v4b v4bVar2 = (v4b) this.b;
                ugc ugcVar = (ugc) this.c;
                ze zeVar4 = (ze) this.d;
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    mk7.w1(v4bVar2.a).o4(ifdVar.users, false);
                    mk7.w1(v4bVar2.a).h4(ifdVar.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < ifdVar.messages.size()) {
                            TLRPC.Message message = ifdVar.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != ugcVar.upgrade_msg_id) {
                                i++;
                            } else {
                                dc7Var = new dc7(v4bVar2.a, message, false, false);
                                dc7Var.b6();
                            }
                        }
                    }
                }
                if (dc7Var == null) {
                    nm.h3(new ce(zeVar4, (byte) 7));
                    break;
                } else {
                    nm.h3(new uka((Object) v4bVar2, (Object) zeVar4, (Object) dc7Var, (byte) 19));
                    break;
                }
            case 21:
                nm.h3(new pz8(this.b, (Object) tLObject, this.d, this.c, (byte) 29));
                break;
            case 22:
                nm.h3(new rm7((h7b) this.b, tL_error, (kg2) this.c, tLObject, (q7c) this.d, (byte) 29));
                break;
            case 23:
                nm.h3(new g6b((h7b) this.b, tL_error, (nbf) this.c, tLObject, (q7c) this.d));
                break;
            case 24:
                nm.h3(new rm7((h7b) this.b, tL_error, (b15) this.c, tLObject, (q7c) this.d, (byte) 28));
                break;
            case 25:
                ebb ebbVar = (ebb) this.b;
                String str3 = (String) this.c;
                uy uyVar = (uy) this.d;
                if (tLObject instanceof ztc) {
                    try {
                        JSONObject jSONObject = new JSONObject(((ztc) tLObject).json.data);
                        fbb fbbVar = ebbVar.r;
                        em1Var = sbb.n0(jSONObject, fbbVar.i, fbbVar == ebbVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof buc) {
                    Toast.makeText(ebbVar.getContext(), ((buc) tLObject).error, 1).show();
                }
                nm.h3(new p1b(ebbVar, em1Var, str3, uyVar, (byte) 5));
                break;
            case 26:
                nm.h3(new g6b((meb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 27:
                nm.h3(new g6b((sjb) this.b, (ze) this.c, tLObject, (abe) this.d, tL_error, (byte) 7));
                break;
            case 28:
                nm.h3(new g6b((ipb) this.b, tLObject, (l2d) this.c, (osb) this.d, tL_error, (byte) 8));
                break;
            default:
                nm.h3(new p1b(tLObject, (wle) this.b, (xle) this.c, (TLRPC.TL_theme) this.d, (byte) 15));
                break;
        }
    }

    public /* synthetic */ pc8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
