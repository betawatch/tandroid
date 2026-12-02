// default package

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gxa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gxa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ff  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        cl1 f0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        byte b4 = 4;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xza xzaVar = (xza) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(xzaVar.a).j4(updates.users, false);
                    fg7.s1(xzaVar.a).c4(updates.chats, false);
                }
                gl.d3(new hxa((Object) xzaVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                gl.d3(new qxa(tLObject, (f) obj2, (String) obj, b4));
                break;
            case 2:
                gl.d3(new qxa(obj2, (Object) tLObject, (Runnable) obj, (byte) 5));
                break;
            case 3:
                gl.d3(new jh1((j2b) obj2, tLObject, tL_error, (vhc) obj));
                break;
            case 4:
                i6b i6bVar = (i6b) obj2;
                nhc nhcVar = (nhc) obj;
                byte b5 = i6bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            f0 = w6b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, i6bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = f0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                i6bVar.e = new hva(f0, j);
                                i6bVar.c = j;
                            }
                            str3 = str4;
                            str4 = f0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = f0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str = str4;
                            str2 = str3;
                            gl.d3(new hxa((Object) i6bVar, (Object) str, (Object) str2, (Object) nhcVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        i6bVar.l = false;
                        i6bVar.a = true;
                        i6bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                gl.d3(new hxa((Object) i6bVar, (Object) str, (Object) str2, (Object) nhcVar, (byte) 3));
                break;
            case 5:
                gl.d3(new hxa(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                gl.d3(new hxa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                gl.d3(new hxa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                aab aabVar = (aab) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    gl.d3(new qxa((Object) aabVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 13));
                    break;
                }
                break;
            case 9:
                gl.d3(new qxa(obj2, (Object) tLObject, (Runnable) obj, (byte) 15));
                break;
            case 10:
                gl.d3(new hxa(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                gl.d3(new qxa(obj2, (Object) tLObject, obj, (byte) 20));
                break;
            case 12:
                gl.d3(new hxa((tpb) obj2, (hd) obj, tLObject, tL_error));
                break;
            case 13:
                gl.d3(new qxa(obj2, (Object) tLObject, obj, (byte) 26));
                break;
            case 14:
                gl.d3(new qxa(obj2, obj, (Object) tL_error, (byte) 28));
                break;
            case 15:
                cwb cwbVar = (cwb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                cwbVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    gl.d3(new qxa((Object) cwbVar, (Object) tL_error, (Object) updatetheme, (byte) 27));
                    break;
                } else {
                    gl.d3(new pdb((Object) cwbVar, tLObject, (byte) 14));
                    break;
                }
            case 16:
                gl.d3(new byb((cyb) obj2, tLObject, (SharedPreferences) obj, b3));
                break;
            case 17:
                gl.d3(new byb(b4, (u4c) obj2, (String) obj, tLObject));
                break;
            case 18:
                gl.d3(new hxa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                gl.d3(new hxa(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                ucc uccVar = (ucc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    gl.d3(new pcc(uccVar, tL_error, (byte) 3));
                    break;
                } else {
                    gl.d3(new ncc(uccVar, bArr, b2));
                    break;
                }
            case 21:
                gl.e3(new hxa((qgc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                gl.d3(new byb(obj2, (Object) tLObject, obj, (byte) 18));
                break;
            case 23:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 24:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((TL_phone.checkGroupCall) obj, tLObject, tL_error);
                break;
            case 25:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                break;
            case 26:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((k5) obj, tLObject, tL_error);
                break;
            case 27:
                gl.d3(new ruc((c1d) obj2, tLObject, (b1d) obj, tL_error, (byte) 7));
                break;
            default:
                gl.d3(new vyc((n1d) obj2, (int[]) obj, (byte) 2));
                break;
        }
    }
}
