// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k6g extends TLObject {
    public static final /* synthetic */ int i = 0;
    public String a;
    public w6c b;
    public ArrayList c;
    public int d;
    public String e;
    public boolean f;

    public static k6g a(double d, double d2, long j, int i2, int i3, int i4, int i5) {
        k6g k6gVar = new k6g();
        x6c x6cVar = new x6c();
        k6gVar.b = x6cVar;
        h0c h0cVar = new h0c();
        x6cVar.geo_point = h0cVar;
        x6cVar.access_hash = j;
        h0cVar.lat = d;
        h0cVar._long = d2;
        x6cVar.w = i2;
        x6cVar.h = i3;
        x6cVar.zoom = i4;
        x6cVar.scale = i5;
        k6gVar.e = "image/png";
        k6gVar.a = String.format(Locale.US, "maps_%.6f_%.6f_%d_%d_%d_%d.png", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        k6gVar.c = new ArrayList();
        return k6gVar;
    }

    public static k6g b(dwb dwbVar, int i2, int i3, int i4, int i5) {
        return a(dwbVar.lat, dwbVar._long, dwbVar.access_hash, i2, i3, i4, i5);
    }

    public static k6g c(scd scdVar) {
        if (scdVar instanceof tcd) {
            k6g k6gVar = new k6g();
            tcd tcdVar = (tcd) scdVar;
            y6c y6cVar = new y6c();
            k6gVar.b = y6cVar;
            String str = scdVar.url;
            k6gVar.a = str;
            y6cVar.url = str;
            y6cVar.access_hash = tcdVar.access_hash;
            k6gVar.d = tcdVar.size;
            k6gVar.e = tcdVar.mime_type;
            k6gVar.c = tcdVar.attributes;
            return k6gVar;
        }
        if (!(scdVar instanceof ucd)) {
            return null;
        }
        k6g k6gVar2 = new k6g();
        ucd ucdVar = (ucd) scdVar;
        y6c y6cVar2 = new y6c();
        k6gVar2.b = y6cVar2;
        String str2 = scdVar.url;
        k6gVar2.a = str2;
        y6cVar2.url = str2;
        k6gVar2.d = ucdVar.size;
        k6gVar2.e = ucdVar.mime_type;
        k6gVar2.c = ucdVar.attributes;
        k6gVar2.f = true;
        return k6gVar2;
    }
}
