// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class gci {
    public static zbi a;

    public static void a(rsb rsbVar) {
        if (rsbVar.keep_thumb_locations) {
            return;
        }
        ArrayList<qnc> arrayList = rsbVar.thumbs;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            qnc qncVar = arrayList.get(i2);
            i2++;
            woe.a(qncVar, 0L, rsbVar.id);
        }
        ArrayList<hbd> arrayList2 = rsbVar.video_thumbs;
        int size2 = arrayList2.size();
        while (i < size2) {
            hbd hbdVar = arrayList2.get(i);
            i++;
            zoe.a(hbdVar, 0L, rsbVar.id);
        }
    }

    public static synchronized vai b(k9i k9iVar) {
        vai vaiVar;
        synchronized (gci.class) {
            zbi zbiVar = a;
            if (zbiVar == null) {
                zbiVar = new zbi((byte) 0);
                a = zbiVar;
            }
            vaiVar = (vai) zbiVar.d(k9iVar);
        }
        return vaiVar;
    }
}
