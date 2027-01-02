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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k58 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k58(fq7 fq7Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = fq7Var;
        this.d = obj;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        n57 n57Var = null;
        r1 = null;
        r1 = null;
        el1 el1Var = null;
        n57Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                String str = (String) this.c;
                ywd ywdVar = (ywd) this.d;
                mVar.getClass();
                pm.h3(new wf7(mVar, bvbVar, tLObject, str, ywdVar, (byte) 5));
                break;
            case 1:
                pm.h3(new az6((a98) this.b, tLObject, (i0d) this.c, (xjf) this.d, (byte) 20));
                break;
            case 2:
                pm.h3(new az6((td8) this.b, tLObject, (yhf) this.c, (TLRPC.Photo) this.d, (byte) 24));
                break;
            case 3:
                pm.h3(new wf7((qp8) this.b, tLObject, (x8d) this.c, (wfb) this.d, bvbVar, (byte) 11));
                break;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                bf bfVar = (bf) this.c;
                myd mydVar = (myd) this.d;
                privacySettingsActivity.getClass();
                pm.h3(new az6(privacySettingsActivity, bfVar, tLObject, mydVar, (byte) 28));
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                wad wadVar = (wad) this.c;
                v vVar = (v) this.d;
                RectF rectF = ProfileActivity.o7;
                pm.h3(new wf7(profileActivity, tLObject, wadVar, vVar, bvbVar, (byte) 14));
                break;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str2 = (String) this.c;
                w8d w8dVar = (w8d) this.d;
                RectF rectF2 = ProfileActivity.o7;
                pm.h3(new wf7(profileActivity2, tLObject, str2, w8dVar, bvbVar, (byte) 13));
                break;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                x8d x8dVar = (x8d) this.c;
                wfb wfbVar = (wfb) this.d;
                RectF rectF3 = ProfileActivity.o7;
                pm.h3(new wf7(profileActivity3, tLObject, x8dVar, wfbVar, bvbVar, (byte) 15));
                break;
            case 8:
                pm.h3(new mr8(this.b, (Object) tLObject, this.c, this.d, (byte) 4));
                break;
            case 9:
                pm.h3(new wf7((p29) this.b, tLObject, (ArrayList) this.c, (gfe) this.d, bvbVar, (byte) 18));
                break;
            case 10:
                pm.h3(new wf7((m1a) this.b, bvbVar, tLObject, (TwoStepVerificationActivity) this.c, (w8d) this.d, (byte) 21));
                break;
            case 11:
                pm.h3(new wf7((h4a) this.b, tLObject, (t5c) this.c, bvbVar, (xge) this.d, (byte) 23));
                break;
            case 12:
                pm.h3(new mr8(this.b, (Object) tLObject, this.d, this.c, (byte) 17));
                break;
            case 13:
                u6a u6aVar = (u6a) this.b;
                e eVar = (e) this.c;
                d9e d9eVar = (d9e) this.d;
                if (bvbVar != null) {
                    pm.h3(new k4a(u6aVar, bvbVar, eVar, d9eVar, (byte) 0));
                    break;
                } else {
                    u6aVar.getMessagesController().d4((k8d) tLObject, false);
                    break;
                }
            case 14:
                pm.h3(new a5a((u6a) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                bf bfVar2 = (bf) this.c;
                qfb qfbVar = (qfb) this.d;
                sessionsActivity.getClass();
                pm.h3(new mr8((Object) sessionsActivity, (Object) bfVar2, (Object) bvbVar, (Object) qfbVar, (byte) 21));
                break;
            case 16:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                bf bfVar3 = (bf) this.c;
                rcd rcdVar = (rcd) this.d;
                sessionsActivity2.getClass();
                pm.h3(new mr8((Object) sessionsActivity2, (Object) bfVar3, (Object) bvbVar, (Object) rcdVar, (byte) 20));
                break;
            case 17:
                pm.h3(new mr8(tLObject, (boolean[]) this.b, (av0) this.c, (x8d) this.d));
                break;
            case 18:
                Utilities.d.b(new wf7((nja) this.b, tLObject, bvbVar, (HashSet) this.c, (y9a) this.d, (byte) 27));
                break;
            case 19:
                bta btaVar = (bta) this.b;
                o11 o11Var = (o11) this.c;
                kxc kxcVar = (kxc) this.d;
                if (!(tLObject instanceof k8d)) {
                    if (bvbVar != null) {
                        if (!bvbVar.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            pm.h3(new y9a(btaVar, o11Var, bvbVar));
                            break;
                        } else {
                            pm.h3(new ft9(btaVar, o11Var, Long.parseLong(bvbVar.text.substring(26)), (byte) 2));
                            break;
                        }
                    }
                } else {
                    rd7.w1(btaVar.a).d4((k8d) tLObject, false);
                    pm.h3(new y9a((Object) btaVar, (Object) o11Var, (Object) kxcVar, (byte) 13));
                    break;
                }
                break;
            case 20:
                bta btaVar2 = (bta) this.b;
                ccc cccVar = (ccc) this.c;
                bf bfVar4 = (bf) this.d;
                if (tLObject instanceof und) {
                    und undVar = (und) tLObject;
                    rd7.w1(btaVar2.a).o4(undVar.users, false);
                    rd7.w1(btaVar2.a).h4(undVar.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < undVar.messages.size()) {
                            a9c a9cVar = undVar.messages.get(i);
                            if (a9cVar == null || (a9cVar instanceof mgc) || a9cVar.id != cccVar.upgrade_msg_id) {
                                i++;
                            } else {
                                n57Var = new n57(btaVar2.a, a9cVar, false, false);
                                n57Var.b6();
                            }
                        }
                    }
                }
                if (n57Var == null) {
                    pm.h3(new ee(bfVar4, (byte) 7));
                    break;
                } else {
                    pm.h3(new y9a((Object) btaVar2, (Object) bfVar4, (Object) n57Var, (byte) 18));
                    break;
                }
            case 21:
                pm.h3(new fqa(this.b, (Object) tLObject, this.d, this.c, (byte) 0));
                break;
            case 22:
                pm.h3(new wf7((nva) this.b, bvbVar, (de2) this.c, tLObject, (b1c) this.d, (byte) 29));
                break;
            case 23:
                pm.h3(new jua((nva) this.b, bvbVar, (qjf) this.c, tLObject, (b1c) this.d));
                break;
            case 24:
                pm.h3(new wf7((nva) this.b, bvbVar, (rw4) this.c, tLObject, (b1c) this.d, (byte) 28));
                break;
            case 25:
                yya yyaVar = (yya) this.b;
                String str3 = (String) this.c;
                py pyVar = (py) this.d;
                if (tLObject instanceof kzc) {
                    try {
                        JSONObject jSONObject = new JSONObject(((kzc) tLObject).json.data);
                        hza hzaVar = yyaVar.r;
                        el1Var = tza.l0(jSONObject, hzaVar.i, hzaVar == yyaVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof mzc) {
                    Toast.makeText(yyaVar.getContext(), ((mzc) tLObject).error, 1).show();
                }
                pm.h3(new fqa((Object) yyaVar, (Object) el1Var, str3, (Object) pyVar, (byte) 5));
                break;
            case 26:
                pm.h3(new jua((i2b) this.b, (String) this.c, bvbVar, tLObject, (TextView) this.d));
                break;
            case 27:
                pm.h3(new jua((e7b) this.b, (bf) this.c, tLObject, (jke) this.d, bvbVar, (byte) 7));
                break;
            case 28:
                pm.h3(new jua((ae) this.b, tLObject, (x8d) this.c, (wfb) this.d, bvbVar, (byte) 8));
                break;
            default:
                pm.h3(new fqa(tLObject, this.b, this.c, this.d, (byte) 15));
                break;
        }
    }

    public /* synthetic */ k58(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
