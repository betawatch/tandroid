// default package

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fja implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fja(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x024e  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, bvb bvbVar) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        el1 l0;
        long[] jArr;
        byte b = 12;
        byte b2 = 13;
        byte b3 = 20;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                Utilities.d.b(new mr8(this.b, (Object) tLObject, (Object) bvbVar, this.c, (byte) 26));
                break;
            case 1:
                Utilities.d.b(new mr8(this.b, (Object) tLObject, (Object) bvbVar, this.c, (byte) 27));
                break;
            case 2:
                pm.h3(new fqa(this.b, (Object) tLObject, this.c, (Object) bvbVar, (byte) 1));
                break;
            case 3:
                bta btaVar = (bta) this.b;
                bf bfVar = (bf) this.c;
                if (tLObject instanceof csd) {
                    csd csdVar = (csd) tLObject;
                    rd7.w1(btaVar.a).o4(csdVar.users, false);
                    rd7.w1(btaVar.a).h4(csdVar.chats, false);
                    if (csdVar.gift instanceof kxc) {
                        pm.h3(new npa(btaVar, csdVar, b));
                        break;
                    }
                }
                pm.h3(new npa(bfVar, bvbVar, b2));
                break;
            case 4:
                bta btaVar2 = (bta) this.b;
                i4c i4cVar = (i4c) this.c;
                if (tLObject instanceof k8d) {
                    k8d k8dVar = (k8d) tLObject;
                    rd7.w1(btaVar2.a).o4(k8dVar.users, false);
                    rd7.w1(btaVar2.a).h4(k8dVar.chats, false);
                }
                pm.h3(new fqa((Object) btaVar2, (Object) bvbVar, tLObject, (Object) i4cVar, (byte) 2));
                break;
            case 5:
                pm.h3(new y9a(tLObject, (e) this.b, (String) this.c, b3));
                break;
            case 6:
                pm.h3(new oh1((nva) this.b, tLObject, bvbVar, (xjf) this.c));
                break;
            case 7:
                pm.h3(new y9a(this.b, (Object) tLObject, this.c, (byte) 21));
                break;
            case 8:
                hza hzaVar = (hza) this.b;
                pjf pjfVar = (pjf) this.c;
                byte b5 = hzaVar.i;
                String str4 = null;
                if (bvbVar == null) {
                    if (tLObject instanceof kzc) {
                        try {
                            l0 = tza.l0(new JSONObject(((kzc) tLObject).json.data), b5, hzaVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((kzc) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = l0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                hzaVar.e = new roa(l0, j);
                                hzaVar.c = j;
                            }
                            str3 = str4;
                            str4 = l0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = l0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof mzc) {
                            }
                            str = str4;
                            str2 = str3;
                            pm.h3(new fqa((Object) hzaVar, (Object) str, str2, (Object) pjfVar, (byte) 6));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof mzc) {
                        hzaVar.l = false;
                        hzaVar.a = true;
                        hzaVar.b = ((mzc) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                pm.h3(new fqa((Object) hzaVar, (Object) str, str2, (Object) pjfVar, (byte) 6));
                break;
            case 9:
                pm.h3(new fqa(this.b, (Object) tLObject, this.c, (Object) bvbVar, (byte) 7));
                break;
            case 10:
                pm.h3(new fqa(this.b, (Object) bvbVar, tLObject, this.c, (byte) 10));
                break;
            case 11:
                pm.h3(new fqa(this.b, (Object) bvbVar, tLObject, this.c, (byte) 9));
                break;
            case 12:
                wq9 wq9Var = (wq9) this.b;
                vee veeVar = (vee) this.c;
                if (tLObject instanceof ind) {
                    pm.h3(new y9a((Object) wq9Var, (Object) veeVar, tLObject, (byte) 29));
                    break;
                }
                break;
            case 13:
                pm.h3(new r2b((a3b) this.b, tLObject, (Runnable) this.c, b4));
                break;
            case 14:
                pm.h3(new fqa(this.b, (Object) tLObject, this.c, (Object) bvbVar, (byte) 11));
                break;
            case 15:
                pm.h3(new r2b(this.b, (Object) tLObject, this.c, (byte) 6));
                break;
            case 16:
                pm.h3(new fqa(this.b, this.c, tLObject, (Object) bvbVar, (byte) 14));
                break;
            case 17:
                pm.h3(new r2b((dve) this.b, tLObject, (dve) this.c, b));
                break;
            case 18:
                pm.h3(new r2b(this.b, this.c, (Object) bvbVar, (byte) 14));
                break;
            case 19:
                yxe yxeVar = (yxe) this.b;
                ozd ozdVar = (ozd) this.c;
                yxeVar.getClass();
                if (!(tLObject instanceof i1d)) {
                    pm.h3(new r2b(b2, yxeVar, bvbVar, ozdVar));
                    break;
                } else {
                    pm.h3(new qwe(yxeVar, (i1d) tLObject, b4));
                    break;
                }
            case 20:
                pm.h3(new r2b(this.b, (Object) tLObject, this.c, (byte) 16));
                break;
            case 21:
                pm.h3(new r2b(b3, (k6f) this.b, (String) this.c, tLObject));
                break;
            case 22:
                rd7 rd7Var = (rd7) this.b;
                d9e d9eVar = (d9e) this.c;
                if (!(tLObject instanceof k8d)) {
                    if (bvbVar != null && i21.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(d9eVar.id);
                        sb.append(" failed: ");
                        s98.q(bvbVar.text, sb);
                        break;
                    }
                } else {
                    rd7Var.d4((k8d) tLObject, false);
                    break;
                }
                break;
            case 23:
                pm.h3(new fqa(this.b, (Object) bvbVar, tLObject, this.c, (byte) 18));
                break;
            case 24:
                pm.h3(new fqa(this.b, (Object) tLObject, (String) this.c, (Object) bvbVar, (byte) 22));
                break;
            case 25:
                mef mefVar = (mef) this.b;
                byte[] bArr = (byte[]) this.c;
                if (bvbVar != null) {
                    pm.h3(new ief(mefVar, bvbVar, (byte) 2));
                    break;
                } else {
                    pm.h3(new hef(mefVar, bArr, b4));
                    break;
                }
            case 26:
                pm.i3(new fqa((yq) this.b, (String) this.c, bvbVar, tLObject), 2L);
                break;
            case 27:
                pm.h3(new fqa(this.b, this.c, tLObject, (Object) bvbVar, (byte) 26));
                break;
            case 28:
                pm.h3(new gmf((esf) this.b, tLObject, (ume) this.c, (byte) 5));
                break;
            default:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) this.b, (Runnable) this.c, tLObject, bvbVar);
                break;
        }
    }
}
