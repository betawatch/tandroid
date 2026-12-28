// default package

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ata implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ata(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0264  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        long[] jArr;
        byte b = 4;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                Utilities.d.b(new xx8(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 26));
                break;
            case 1:
                c3b c3bVar = (c3b) this.b;
                ze zeVar = (ze) this.c;
                if (tLObject instanceof jgd) {
                    jgd jgdVar = (jgd) tLObject;
                    gj7.w1(c3bVar.a).q4(jgdVar.users, false);
                    gj7.w1(c3bVar.a).j4(jgdVar.chats, false);
                    if (jgdVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        nm.h3(new r0b((Object) c3bVar, (Object) jgdVar, (byte) 7));
                        break;
                    }
                }
                nm.h3(new r0b((Object) zeVar, (Object) tL_error, (byte) 8));
                break;
            case 2:
                nm.h3(new k0b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 0));
                break;
            case 3:
                c3b c3bVar2 = (c3b) this.b;
                f7c f7cVar = (f7c) this.c;
                if (tLObject instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(c3bVar2.a).q4(ezcVar.users, false);
                    gj7.w1(c3bVar2.a).j4(ezcVar.chats, false);
                }
                nm.h3(new k0b((uv7) c3bVar2, tL_error, tLObject, (Object) f7cVar, (byte) 1));
                break;
            case 4:
                nm.h3(new xna(b2, tLObject, (e) this.b, (String) this.c));
                break;
            case 5:
                nm.h3(new xna(this.b, (Object) tLObject, this.c, (byte) 19));
                break;
            case 6:
                nm.h3(new ii1((o5b) this.b, tLObject, tL_error, (d8f) this.c));
                break;
            case 7:
                m9b m9bVar = (m9b) this.b;
                v7f v7fVar = (v7f) this.c;
                byte b4 = m9bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof hrc) {
                        try {
                            dm1 n0 = z9b.n0(new JSONObject(((hrc) tLObject).json.data), b4, m9bVar.m);
                            try {
                                str4 = ((hrc) tLObject).zoom_token;
                                if (b4 == 4 && (jArr = n0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    m9bVar.e = new kya(n0, j);
                                    m9bVar.c = j;
                                }
                                str3 = str4;
                                str4 = n0;
                            } catch (JSONException e) {
                                jSONException = e;
                                str3 = str4;
                                str4 = n0;
                                jSONException.printStackTrace();
                                if (tLObject instanceof jrc) {
                                }
                                str = str4;
                                str2 = str3;
                                nm.h3(new k0b((Object) m9bVar, (Object) str, (Object) str2, (Object) v7fVar, (byte) 5));
                                return;
                            }
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = null;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof jrc) {
                        m9bVar.l = false;
                        m9bVar.a = true;
                        m9bVar.b = ((jrc) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                nm.h3(new k0b((Object) m9bVar, (Object) str, (Object) str2, (Object) v7fVar, (byte) 5));
                break;
            case 8:
                nm.h3(new k0b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 6));
                break;
            case 9:
                nm.h3(new k0b((uv7) this.b, tL_error, tLObject, this.c, (byte) 8));
                break;
            case 10:
                nm.h3(new k0b((uv7) this.b, tL_error, tLObject, this.c, (byte) 9));
                break;
            case 11:
                ycb ycbVar = (ycb) this.b;
                r2e r2eVar = (r2e) this.c;
                if (tLObject instanceof ccd) {
                    nm.h3(new xna((Object) ycbVar, (Object) r2eVar, tLObject, (byte) 27));
                    break;
                }
                break;
            case 12:
                nm.h3(new xna(this.b, (Object) tLObject, this.c, (byte) 29));
                break;
            case 13:
                nm.h3(new k0b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 10));
                break;
            case 14:
                nm.h3(new pdb((xhb) this.b, tLObject, (gj7) this.c, b));
                break;
            case 15:
                nm.h3(new k0b(this.b, this.c, tLObject, (Object) tL_error, (byte) 13));
                break;
            case 16:
                nm.h3(new pdb((zie) this.b, tLObject, (zie) this.c, (byte) 10));
                break;
            case 17:
                nm.h3(new pdb((zle) this.b, (String) this.c, tL_error, (byte) 12));
                break;
            case 18:
                zle zleVar = (zle) this.b;
                mnd mndVar = (mnd) this.c;
                zleVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    nm.h3(new pdb(zleVar, tL_error, mndVar, (byte) 11));
                    break;
                } else {
                    nm.h3(new oeb(zleVar, (TLRPC.TL_theme) tLObject, (byte) 26));
                    break;
                }
            case 19:
                nm.h3(new pdb((coe) this.b, tLObject, (SharedPreferences) this.c, (byte) 14));
                break;
            case 20:
                nm.h3(new pdb((que) this.b, (String) this.c, tLObject, b2));
                break;
            case 21:
                gj7 gj7Var = (gj7) this.b;
                cxd cxdVar = (cxd) this.c;
                if (!(tLObject instanceof ezc)) {
                    if (tL_error != null && y21.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(cxdVar.id);
                        sb.append(" failed: ");
                        g59.r(tL_error.text, sb);
                        break;
                    }
                } else {
                    gj7Var.f4((ezc) tLObject, false);
                    break;
                }
                break;
            case 22:
                nm.h3(new k0b((uv7) this.b, tL_error, tLObject, this.c, (byte) 17));
                break;
            case 23:
                nm.h3(new k0b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 21));
                break;
            case 24:
                q2f q2fVar = (q2f) this.b;
                byte[] bArr = (byte[]) this.c;
                if (tL_error != null) {
                    nm.h3(new m2f(q2fVar, tL_error, (byte) 2));
                    break;
                } else {
                    nm.h3(new l2f(q2fVar, bArr, b3));
                    break;
                }
            case 25:
                nm.i3(new k0b((m6f) this.b, (String) this.c, tL_error, tLObject), 2L);
                break;
            case 26:
                nm.h3(new k0b(this.b, this.c, tLObject, (Object) tL_error, (byte) 25));
                break;
            case 27:
                nm.h3(new ocf((fgf) this.b, tLObject, (oae) this.c, (byte) 3));
                break;
            case 28:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) this.b, (Runnable) this.c, tLObject, tL_error);
                break;
            default:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$67((l7e) this.c, tLObject, tL_error);
                break;
        }
    }
}
