// default package

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sua implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sua(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0260  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        em1 n0;
        long[] jArr;
        byte b = 12;
        byte b2 = 13;
        byte b3 = 20;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                Utilities.d.b(new pz8(this.b, (Object) tLObject, tL_error, this.c, (byte) 26));
                break;
            case 1:
                Utilities.d.b(new pz8(this.b, (Object) tLObject, tL_error, this.c, (byte) 27));
                break;
            case 2:
                v4b v4bVar = (v4b) this.b;
                ze zeVar = (ze) this.c;
                if (tLObject instanceof djd) {
                    djd djdVar = (djd) tLObject;
                    mk7.w1(v4bVar.a).o4(djdVar.users, false);
                    mk7.w1(v4bVar.a).h4(djdVar.chats, false);
                    if (djdVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        nm.h3(new o1b(v4bVar, djdVar, b));
                        break;
                    }
                }
                nm.h3(new o1b(zeVar, tL_error, b2));
                break;
            case 3:
                nm.h3(new p1b((v4b) this.b, tLObject, (uka) this.c, tL_error, (byte) 1));
                break;
            case 4:
                v4b v4bVar2 = (v4b) this.b;
                w9c w9cVar = (w9c) this.c;
                if (tLObject instanceof y1d) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(v4bVar2.a).o4(y1dVar.users, false);
                    mk7.w1(v4bVar2.a).h4(y1dVar.chats, false);
                }
                nm.h3(new p1b(v4bVar2, tL_error, tLObject, w9cVar, (byte) 2));
                break;
            case 5:
                nm.h3(new uka(tLObject, (e) this.b, (String) this.c, b3));
                break;
            case 6:
                nm.h3(new uka(this.b, (Object) tLObject, this.c, (byte) 21));
                break;
            case 7:
                nm.h3(new ji1((h7b) this.b, tLObject, tL_error, (ubf) this.c));
                break;
            case 8:
                fbb fbbVar = (fbb) this.b;
                mbf mbfVar = (mbf) this.c;
                byte b5 = fbbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof ztc) {
                        try {
                            n0 = sbb.n0(new JSONObject(((ztc) tLObject).json.data), b5, fbbVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((ztc) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = n0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                fbbVar.e = new f0b(n0, j);
                                fbbVar.c = j;
                            }
                            str4 = n0;
                            str3 = str4;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            String str5 = str4;
                            str4 = n0;
                            str3 = str5;
                            jSONException.printStackTrace();
                            if (tLObject instanceof buc) {
                            }
                            str2 = str3;
                            str = str4;
                            nm.h3(new p1b(fbbVar, str, str2, mbfVar, (byte) 6));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof buc) {
                        fbbVar.l = false;
                        fbbVar.a = true;
                        fbbVar.b = ((buc) tLObject).error;
                    }
                    str2 = str3;
                    str = str4;
                } else {
                    str = null;
                    str2 = null;
                }
                nm.h3(new p1b(fbbVar, str, str2, mbfVar, (byte) 6));
                break;
            case 9:
                nm.h3(new p1b((fdb) this.b, tLObject, (ddb) this.c, tL_error, (byte) 7));
                break;
            case 10:
                nm.h3(new p1b((meb) this.b, tL_error, tLObject, (zz6) this.c, (byte) 9));
                break;
            case 11:
                nm.h3(new p1b((gl8) this.b, tL_error, tLObject, (h0e) this.c, (byte) 10));
                break;
            case 12:
                reb rebVar = (reb) this.b;
                o5e o5eVar = (o5e) this.c;
                if (tLObject instanceof wed) {
                    nm.h3(new uka((Object) rebVar, (Object) o5eVar, tLObject, (byte) 29));
                    break;
                }
                break;
            case 13:
                nm.h3(new bfb((jfb) this.b, tLObject, (Runnable) this.c, b4));
                break;
            case 14:
                nm.h3(new p1b((lfb) this.b, tLObject, (ubf) this.c, tL_error, (byte) 11));
                break;
            case 15:
                nm.h3(new bfb(this.b, (Object) tLObject, this.c, (byte) 6));
                break;
            case 16:
                nm.h3(new p1b((jie) this.b, (ze) this.c, tLObject, tL_error, (byte) 14));
                break;
            case 17:
                nm.h3(new bfb((xle) this.b, tLObject, (xle) this.c, b));
                break;
            case 18:
                nm.h3(new bfb(this.b, this.c, (Object) tL_error, (byte) 14));
                break;
            case 19:
                yoe yoeVar = (yoe) this.b;
                hqd hqdVar = (hqd) this.c;
                yoeVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    nm.h3(new bfb(b2, yoeVar, tL_error, hqdVar));
                    break;
                } else {
                    nm.h3(new lne(yoeVar, (TLRPC.TL_theme) tLObject, b4));
                    break;
                }
            case 20:
                nm.h3(new bfb(this.b, (Object) tLObject, this.c, (byte) 16));
                break;
            case 21:
                nm.h3(new bfb(b3, (txe) this.b, (String) this.c, tLObject));
                break;
            case 22:
                mk7 mk7Var = (mk7) this.b;
                xzd xzdVar = (xzd) this.c;
                if (!(tLObject instanceof y1d)) {
                    if (tL_error != null && z21.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(xzdVar.id);
                        sb.append(" failed: ");
                        y69.r(tL_error.text, sb);
                        break;
                    }
                } else {
                    mk7Var.d4((y1d) tLObject, false);
                    break;
                }
                break;
            case 23:
                nm.h3(new p1b((h2f) this.b, tL_error, tLObject, (TLRPC.TL_textWithEntities) this.c, (byte) 18));
                break;
            case 24:
                nm.h3(new p1b((i6f) this.b, tLObject, (String) this.c, tL_error, (byte) 22));
                break;
            case 25:
                i6f i6fVar = (i6f) this.b;
                byte[] bArr = (byte[]) this.c;
                if (tL_error != null) {
                    nm.h3(new e6f(i6fVar, tL_error, (byte) 2));
                    break;
                } else {
                    nm.h3(new d6f(i6fVar, bArr, b4));
                    break;
                }
            case 26:
                nm.i3(new p1b((eaf) this.b, (String) this.c, tL_error, tLObject, (byte) 25), 2L);
                break;
            case 27:
                nm.h3(new p1b((waf) this.b, (ze) this.c, tLObject, tL_error, (byte) 26));
                break;
            case 28:
                nm.h3(new def((ckf) this.b, tLObject, (lde) this.c, (byte) 5));
                break;
            default:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) this.b, (Runnable) this.c, tLObject, tL_error);
                break;
        }
    }
}
