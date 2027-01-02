// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class gc8 {
    public static void a(TLRPC.Photo photo, w8d w8dVar, boolean z) {
        ArrayList<qnc> arrayList = photo.sizes;
        boolean z2 = false;
        qnc y = sc4.y(arrayList, 100, false, null, false);
        qnc y2 = sc4.y(arrayList, 1000, false, null, false);
        w8dVar.flags |= 32;
        v9d v9dVar = new v9d();
        w8dVar.photo = v9dVar;
        v9dVar.personal = z;
        v9dVar.photo_id = photo.id;
        ArrayList<hbd> arrayList2 = photo.video_sizes;
        if (arrayList2 != null && arrayList2.size() > 0) {
            z2 = true;
        }
        v9dVar.has_video = z2;
        if (y != null) {
            w8dVar.photo.photo_small = y.location;
        }
        if (y2 != null) {
            w8dVar.photo.photo_big = y2.location;
        }
    }

    public static void b(int i, TLRPC.Photo photo, TLRPC.Photo photo2) {
        qnc y = sc4.y(photo.sizes, 100, false, null, false);
        qnc y2 = sc4.y(photo.sizes, 1000, false, null, false);
        qnc y3 = sc4.y(photo2.sizes, 100, false, null, false);
        qnc y4 = sc4.y(photo2.sizes, 1000, false, null, false);
        if (y3 != null && y != null) {
            sc4.I(i);
            File M = sc4.M(y3, null, true, true);
            sc4.I(i);
            sc4.M(y, null, true, true).renameTo(M);
            StringBuilder sb = new StringBuilder();
            sb.append(y.location.volume_id);
            sb.append("_");
            String k = dja.k(sb, y.location.local_id, "@50_50");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(y3.location.volume_id);
            sb2.append("_");
            uo5.z().P(k, dja.k(sb2, y3.location.local_id, "@50_50"), vo5.h(y, photo));
        }
        if (y4 == null || y2 == null) {
            return;
        }
        sc4.I(i);
        File M2 = sc4.M(y4, null, true, true);
        sc4.I(i);
        sc4.M(y2, null, true, true).renameTo(M2);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(y2.location.volume_id);
        sb3.append("_");
        String k2 = dja.k(sb3, y2.location.local_id, "@150_150");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(y4.location.volume_id);
        sb4.append("_");
        uo5.z().P(k2, dja.k(sb4, y4.location.local_id, "@150_150"), vo5.h(y2, photo));
    }
}
