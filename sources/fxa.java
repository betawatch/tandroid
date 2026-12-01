// default package

import android.content.Context;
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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fxa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fxa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0200  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        cl1 e0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                wza wzaVar = (wza) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(wzaVar.a).j4(updates.users, false);
                    fg7.s1(wzaVar.a).c4(updates.chats, false);
                }
                gl.d3(new gxa((Object) wzaVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                gl.d3(new pxa(tLObject, (f) obj2, (String) obj, b3));
                break;
            case 2:
                gl.d3(new pxa(obj2, (Object) tLObject, (Runnable) obj, b2));
                break;
            case 3:
                gl.d3(new jh1((i2b) obj2, tLObject, tL_error, (shc) obj));
                break;
            case 4:
                h6b h6bVar = (h6b) obj2;
                khc khcVar = (khc) obj;
                byte b5 = h6bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            e0 = v6b.e0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, h6bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = e0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                h6bVar.e = new gva(e0, j);
                                h6bVar.c = j;
                            }
                            str3 = str4;
                            str4 = e0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = e0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str = str4;
                            str2 = str3;
                            gl.d3(new gxa((Object) h6bVar, (Object) str, (Object) str2, (Object) khcVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        h6bVar.l = false;
                        h6bVar.a = true;
                        h6bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                gl.d3(new gxa((Object) h6bVar, (Object) str, (Object) str2, (Object) khcVar, (byte) 3));
                break;
            case 5:
                gl.d3(new gxa(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                gl.d3(new gxa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                gl.d3(new gxa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                z9b z9bVar = (z9b) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    gl.d3(new pxa((Object) z9bVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 12));
                    break;
                }
                break;
            case 9:
                gl.d3(new pxa(obj2, (Object) tLObject, (Runnable) obj, (byte) 14));
                break;
            case 10:
                gl.d3(new gxa(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                gl.d3(new pxa(obj2, (Object) tLObject, obj, (byte) 19));
                break;
            case 12:
                gl.d3(new gxa((rpb) obj2, (hd) obj, tLObject, tL_error));
                break;
            case 13:
                gl.d3(new pxa(obj2, (Object) tLObject, obj, (byte) 25));
                break;
            case 14:
                gl.d3(new pxa(obj2, obj, (Object) tL_error, (byte) 27));
                break;
            case 15:
                awb awbVar = (awb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                awbVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    gl.d3(new pxa((Object) awbVar, (Object) tL_error, (Object) updatetheme, (byte) 26));
                    break;
                } else {
                    gl.d3(new sdb((Object) awbVar, tLObject, (byte) 13));
                    break;
                }
            case 16:
                gl.d3(new pxa(obj2, (Object) tLObject, obj, (byte) 29));
                break;
            case 17:
                gl.d3(new jyb((s4c) obj2, (String) obj, tLObject, b3));
                break;
            case 18:
                gl.d3(new gxa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                gl.d3(new gxa(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                scc sccVar = (scc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    gl.d3(new ncc(sccVar, tL_error, b3));
                    break;
                } else {
                    gl.d3(new lcc(sccVar, bArr, b4));
                    break;
                }
            case 21:
                gl.e3(new gxa((ngc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                gl.d3(new jyb((koc) obj2, tLObject, (TL_stories.TL_stories_getStoriesViews) obj, (byte) 17));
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
                gl.d3(new puc((b1d) obj2, tLObject, (a1d) obj, tL_error, (byte) 7));
                break;
            default:
                gl.d3(new xzc((m1d) obj2, (int[]) obj, b4));
                break;
        }
    }
}
