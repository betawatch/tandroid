// default package

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class boa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ boa(Object obj, Object obj2, byte b) {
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
    public final void run(TLObject tLObject, jxb jxbVar) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        ll1 m0;
        long[] jArr;
        byte b = 12;
        byte b2 = 13;
        byte b3 = 20;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                Utilities.d.b(new pu8(this.b, (Object) tLObject, (Object) jxbVar, this.c, (byte) 26));
                break;
            case 1:
                Utilities.d.b(new pu8(this.b, (Object) tLObject, (Object) jxbVar, this.c, (byte) 27));
                break;
            case 2:
                pm.h3(new cva(this.b, (Object) tLObject, this.c, (Object) jxbVar, (byte) 1));
                break;
            case 3:
                zxa zxaVar = (zxa) this.b;
                bf bfVar = (bf) this.c;
                if (tLObject instanceof xrd) {
                    xrd xrdVar = (xrd) tLObject;
                    gg7.w1(zxaVar.a).o4(xrdVar.users, false);
                    gg7.w1(zxaVar.a).h4(xrdVar.chats, false);
                    if (xrdVar.gift instanceof nxc) {
                        pm.h3(new jua(zxaVar, xrdVar, b));
                        break;
                    }
                }
                pm.h3(new jua(bfVar, jxbVar, b2));
                break;
            case 4:
                zxa zxaVar2 = (zxa) this.b;
                y5c y5cVar = (y5c) this.c;
                if (tLObject instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(zxaVar2.a).o4(g8dVar.users, false);
                    gg7.w1(zxaVar2.a).h4(g8dVar.chats, false);
                }
                pm.h3(new cva((Object) zxaVar2, (Object) jxbVar, tLObject, (Object) y5cVar, (byte) 2));
                break;
            case 5:
                pm.h3(new lea(tLObject, (e) this.b, (String) this.c, b3));
                break;
            case 6:
                pm.h3(new lea(this.b, (Object) tLObject, this.c, (byte) 21));
                break;
            case 7:
                pm.h3(new uh1((l0b) this.b, tLObject, jxbVar, (yjf) this.c));
                break;
            case 8:
                g4b g4bVar = (g4b) this.b;
                qjf qjfVar = (qjf) this.c;
                byte b5 = g4bVar.i;
                String str4 = null;
                if (jxbVar == null) {
                    if (tLObject instanceof hzc) {
                        try {
                            m0 = t4b.m0(new JSONObject(((hzc) tLObject).json.data), b5, g4bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((hzc) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = m0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                g4bVar.e = new nta(m0, j);
                                g4bVar.c = j;
                            }
                            str3 = str4;
                            str4 = m0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = m0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof jzc) {
                            }
                            str = str4;
                            str2 = str3;
                            pm.h3(new cva((Object) g4bVar, (Object) str, str2, (Object) qjfVar, (byte) 6));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof jzc) {
                        g4bVar.l = false;
                        g4bVar.a = true;
                        g4bVar.b = ((jzc) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                pm.h3(new cva((Object) g4bVar, (Object) str, str2, (Object) qjfVar, (byte) 6));
                break;
            case 9:
                pm.h3(new cva(this.b, (Object) tLObject, this.c, (Object) jxbVar, (byte) 7));
                break;
            case 10:
                pm.h3(new cva(this.b, (Object) jxbVar, tLObject, this.c, (byte) 10));
                break;
            case 11:
                pm.h3(new cva(this.b, (Object) jxbVar, tLObject, this.c, (byte) 9));
                break;
            case 12:
                o7b o7bVar = (o7b) this.b;
                pee peeVar = (pee) this.c;
                if (tLObject instanceof dnd) {
                    pm.h3(new lea((Object) o7bVar, (Object) peeVar, tLObject, (byte) 29));
                    break;
                }
                break;
            case 13:
                pm.h3(new w7b((f8b) this.b, tLObject, (Runnable) this.c, b4));
                break;
            case 14:
                pm.h3(new cva(this.b, (Object) tLObject, this.c, (Object) jxbVar, (byte) 11));
                break;
            case 15:
                pm.h3(new w7b(this.b, (Object) tLObject, this.c, (byte) 6));
                break;
            case 16:
                pm.h3(new cva(this.b, this.c, tLObject, (Object) jxbVar, (byte) 14));
                break;
            case 17:
                pm.h3(new w7b((zue) this.b, tLObject, (zue) this.c, b));
                break;
            case 18:
                pm.h3(new w7b(this.b, this.c, (Object) jxbVar, (byte) 14));
                break;
            case 19:
                uxe uxeVar = (uxe) this.b;
                jzd jzdVar = (jzd) this.c;
                uxeVar.getClass();
                if (!(tLObject instanceof c1d)) {
                    pm.h3(new w7b(b2, uxeVar, jxbVar, jzdVar));
                    break;
                } else {
                    pm.h3(new mwe(uxeVar, (c1d) tLObject, b4));
                    break;
                }
            case 20:
                pm.h3(new w7b(this.b, (Object) tLObject, this.c, (byte) 16));
                break;
            case 21:
                pm.h3(new w7b(b3, (i6f) this.b, (String) this.c, tLObject));
                break;
            case 22:
                gg7 gg7Var = (gg7) this.b;
                y8e y8eVar = (y8e) this.c;
                if (!(tLObject instanceof g8d)) {
                    if (jxbVar != null && n21.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(y8eVar.id);
                        sb.append(" failed: ");
                        dd8.q(jxbVar.text, sb);
                        break;
                    }
                } else {
                    gg7Var.d4((g8d) tLObject, false);
                    break;
                }
                break;
            case 23:
                pm.h3(new cva(this.b, (Object) jxbVar, tLObject, this.c, (byte) 18));
                break;
            case 24:
                pm.h3(new cva(this.b, (Object) tLObject, (String) this.c, (Object) jxbVar, (byte) 22));
                break;
            case 25:
                nef nefVar = (nef) this.b;
                byte[] bArr = (byte[]) this.c;
                if (jxbVar != null) {
                    pm.h3(new jef(nefVar, jxbVar, (byte) 2));
                    break;
                } else {
                    pm.h3(new ief(nefVar, bArr, b4));
                    break;
                }
            case 26:
                pm.i3(new cva((yq) this.b, (String) this.c, jxbVar, tLObject), 2L);
                break;
            case 27:
                pm.h3(new cva(this.b, this.c, tLObject, (Object) jxbVar, (byte) 26));
                break;
            case 28:
                pm.h3(new gmf((gsf) this.b, tLObject, (mme) this.c, (byte) 5));
                break;
            default:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) this.b, (Runnable) this.c, tLObject, jxbVar);
                break;
        }
    }
}
