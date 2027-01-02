// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class t97 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;

    public /* synthetic */ t97(rd7 rd7Var, long j, TLObject tLObject) {
        this.b = rd7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                rd7Var.p0.l(j);
                if (tLObject != null) {
                    eod eodVar = (eod) tLObject;
                    kmc kmcVar = eodVar.settings;
                    rd7Var.o4(eodVar.users, false);
                    rd7Var.h4(eodVar.chats, false);
                    rd7Var.K4(j, kmcVar);
                    break;
                }
                break;
            default:
                psd psdVar = (psd) tLObject;
                w8d b2 = rd7Var.b2(Long.valueOf(rd7Var.getUserConfig().e()));
                if (b2 == null) {
                    b2 = rd7Var.getUserConfig().f();
                    rd7Var.n4(b2, false, false);
                } else {
                    rd7Var.getUserConfig().v(b2);
                }
                if (b2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b2);
                    rd7Var.getMessagesStorage().s1(arrayList, null, false, true);
                    if (psdVar.photo instanceof TLRPC.TL_photo) {
                        v9d v9dVar = new v9d();
                        b2.photo = v9dVar;
                        v9dVar.has_video = !psdVar.photo.video_sizes.isEmpty();
                        u9d u9dVar = b2.photo;
                        TLRPC.Photo photo = psdVar.photo;
                        u9dVar.photo_id = photo.id;
                        u9dVar.photo_small = sc4.y(photo.sizes, jq7.f2, false, null, false).location;
                        b2.photo.photo_big = sc4.y(psdVar.photo.sizes, 800, false, null, false).location;
                        b2.photo.dc_id = psdVar.photo.dc_id;
                    } else {
                        b2.photo = new w9d();
                    }
                    x8d c2 = rd7Var.c2(j);
                    if (c2 != null) {
                        c2.profile_photo = psdVar.photo;
                        rd7Var.getMessagesStorage().r2(c2, false);
                    }
                    rd7Var.getUserConfig().f().photo = b2.photo;
                    rd7Var.n4(b2, false, false);
                    rd7Var.getNotificationCenter().k(49, new Object[0]);
                    jq7 notificationCenter = rd7Var.getNotificationCenter();
                    int i = rd7.A5;
                    notificationCenter.k(2, Integer.valueOf(rd7.A5));
                    rd7Var.getNotificationCenter().k(2, 2);
                    rd7Var.getUserConfig().u(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t97(rd7 rd7Var, TLObject tLObject, long j) {
        this.b = rd7Var;
        this.c = tLObject;
        this.d = j;
    }
}
