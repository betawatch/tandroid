// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sja implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 24;
        byte b4 = 3;
        byte b5 = 26;
        byte b6 = 22;
        byte b7 = 13;
        byte b8 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                an.h3(new tja((vja) obj, tLObject, b8));
                break;
            case 1:
                an.h3(new kta((h0b) obj, tL_error, tLObject, b4));
                break;
            case 2:
                an.h3(new jbb(tLObject, (rx9) obj, b7));
                break;
            case 3:
                an.h3(new jbb(obj, (Object) tLObject, (byte) 15));
                break;
            case 4:
                njb njbVar = (njb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    at7.b0(njbVar.l1).o1(new ArrayList(Arrays.asList(njbVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 5:
                an.h3(new hnb((StickersActivity) obj, (byte) 1));
                break;
            case 6:
                an.h3(new kta((bob) obj, tL_error, tLObject, b5));
                break;
            case 7:
                an.h3(new jbb(obj, (Object) tL_error, (byte) 23));
                break;
            case 8:
                an.h3(new tcb(obj, (byte) 18));
                break;
            case 9:
                an.h3(new jbb((apb) obj, tLObject, b3));
                break;
            case 10:
                an.h3(new jbb((bpb) obj, tLObject, b5));
                break;
            case 11:
                an.h3(new lpb((urb) obj, tLObject, b7));
                break;
            case 12:
                an.h3(new lpb((ksb) obj, tLObject, b2));
                break;
            case 13:
                d1e d1eVar = (d1e) obj;
                if (tL_error == null) {
                    jmc jmcVar = (jmc) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jmcVar.chats.size(); i++) {
                        TLRPC.Chat chat = jmcVar.chats.get(i);
                        int currentTime = (d1eVar.getConnectionsManager().getCurrentTime() - jmcVar.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? qo6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? qo6.G(currentTime / 30, "Months", new Object[0]) : qo6.G(currentTime / 365, "Years", new Object[0]);
                        if (yg2.n0(chat)) {
                            arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (yg2.T(chat)) {
                            arrayList.add(qo6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    an.h3(new yob((Object) d1eVar, (Object) arrayList, (Object) jmcVar, (byte) 17));
                    break;
                }
                break;
            case 14:
                u2e u2eVar = (u2e) obj;
                if (tLObject != null) {
                    u2eVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    u2eVar.getClass();
                    break;
                }
            case 15:
                m5e m5eVar = (m5e) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(m5eVar.e).f4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        an.i3(new rud((Object) m5eVar, (Object) updates, (byte) 10), 1000L);
                        break;
                    }
                }
                break;
            case 16:
                an.h3(new rud((a8e) obj, tLObject, b2));
                break;
            case 17:
                mae maeVar = (mae) obj;
                maeVar.getClass();
                an.h3(new yob(b6, maeVar, tL_error, tLObject));
                break;
            case 18:
                int i2 = UndoView.m0;
                an.h3(new rud((UndoView) obj, tLObject, b6));
                break;
            case 19:
                an.h3(new rud((hee) obj, tLObject, b3));
                break;
            case 20:
                mfe mfeVar = (mfe) obj;
                mfeVar.getClass();
                an.h3(new rud((Object) mfeVar, (Object) tLObject, (byte) 25));
                break;
            case 21:
                qfe qfeVar = (qfe) obj;
                qfeVar.getClass();
                an.h3(new rud(qfeVar, tLObject, b5));
                break;
            case 22:
                an.h3(new rud(obj, (Object) tLObject, (byte) 27));
                break;
            case 23:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 24:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                an.h3(new mre(wallpapersListActivity, b6));
                break;
            case 26:
                j3f j3fVar = (j3f) obj;
                if (tLObject != null) {
                    an.h3(new lse(j3fVar, tLObject, (byte) 28));
                    break;
                }
                break;
            case 27:
                an.h3(new f4f((x4f) obj, tLObject, b4));
                break;
            default:
                an.h3(new f4f(tLObject, (u7f) obj, b7));
                break;
        }
    }
}
