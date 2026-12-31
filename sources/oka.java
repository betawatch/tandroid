// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oka implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        byte b2 = 15;
        byte b3 = 16;
        byte b4 = 25;
        byte b5 = 17;
        byte b6 = 27;
        byte b7 = 2;
        byte b8 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                pm.h3(new lea(obj, (Object) jxbVar, (Object) tLObject, (byte) 4));
                break;
            case 1:
                pm.h3(new jua(tLObject, (pk9) obj, b2));
                break;
            case 2:
                pm.h3(new jua((c0b) obj, tLObject, b5));
                break;
            case 3:
                e3b e3bVar = (e3b) obj;
                if (loa.d(flb.b, tLObject)) {
                    wi7.c0(e3bVar.l1).p1(new ArrayList(Arrays.asList(e3bVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 4:
                pm.h3(new r6b((StickersActivity) obj, (byte) 1));
                break;
            case 5:
                pm.h3(new lea((l7b) obj, jxbVar, tLObject, b6));
                break;
            case 6:
                pm.h3(new jua((vv1) obj, jxbVar, b4));
                break;
            case 7:
                pm.h3(new jva(obj, (byte) 20));
                break;
            case 8:
                pm.h3(new jua(obj, (Object) tLObject, (byte) 26));
                break;
            case 9:
                pm.h3(new jua((h8b) obj, tLObject, b6));
                break;
            case 10:
                pm.h3(new q8b((bbb) obj, tLObject, b2));
                break;
            case 11:
                pm.h3(new q8b((qbb) obj, tLObject, b3));
                break;
            case 12:
                a4f a4fVar = (a4f) obj;
                if (jxbVar == null) {
                    knd kndVar = (knd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < kndVar.chats.size(); i++) {
                        iqb iqbVar = kndVar.chats.get(i);
                        int currentTime = (a4fVar.getConnectionsManager().getCurrentTime() - kndVar.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? rf6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? rf6.G(currentTime / 30, "Months", new Object[0]) : rf6.G(currentTime / 365, "Years", new Object[0]);
                        if (gd2.n0(iqbVar)) {
                            arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                        } else if (gd2.T(iqbVar)) {
                            arrayList.add(rf6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(rf6.a0("InactiveChatSignature", null, 2131748853, rf6.G(iqbVar.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    pm.h3(new w7b((Object) a4fVar, (Object) arrayList, (Object) kndVar, (byte) 18));
                    break;
                }
                break;
            case 13:
                r5f r5fVar = (r5f) obj;
                if (tLObject != null) {
                    r5fVar.getMessagesController().d4((g8d) tLObject, false);
                    break;
                } else {
                    r5fVar.getClass();
                    break;
                }
            case 14:
                z7f z7fVar = (z7f) obj;
                if (tLObject != null) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(z7fVar.e).d4(g8dVar, false);
                    if (!g8dVar.chats.isEmpty()) {
                        pm.i3(new mwe((Object) z7fVar, (Object) g8dVar, (byte) 12), 1000L);
                        break;
                    }
                }
                break;
            case 15:
                pm.h3(new mwe((paf) obj, tLObject, b3));
                break;
            case 16:
                ddf ddfVar = (ddf) obj;
                ddfVar.getClass();
                pm.h3(new w7b((byte) 23, (Object) ddfVar, (Object) jxbVar, tLObject));
                break;
            case 17:
                int i2 = UndoView.m0;
                pm.h3(new mwe((UndoView) obj, tLObject, b4));
                break;
            case 18:
                pm.h3(new mwe((h01) obj, tLObject, b6));
                break;
            case 19:
                zhf zhfVar = (zhf) obj;
                zhfVar.getClass();
                pm.h3(new mwe((Object) zhfVar, (Object) tLObject, (byte) 28));
                break;
            case 20:
                p39 p39Var = (p39) obj;
                p39Var.getClass();
                pm.h3(new mwe((Object) p39Var, (Object) tLObject, (byte) 29));
                break;
            case 21:
                pm.h3(new nif((qif) obj, tLObject, b8));
                break;
            case 22:
                ((VideoAds) obj).lambda$load$1(tLObject, jxbVar);
                break;
            case 23:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, jxbVar);
                break;
            case 24:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                pm.h3(new b5g(wallpapersListActivity, b8));
                break;
            case 25:
                i5g i5gVar = (i5g) obj;
                if (tLObject != null) {
                    pm.h3(new d5g(i5gVar, tLObject, b7));
                    break;
                }
                break;
            case 26:
                pm.h3(new d5g((v6g) obj, tLObject, (byte) 7));
                break;
            default:
                pm.h3(new d5g(tLObject, (p9g) obj, b5));
                break;
        }
    }
}
