// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o6g extends TLObject {
    public static final /* synthetic */ int i = 0;
    public String a;
    public m8c b;
    public ArrayList c;
    public int d;
    public String e;
    public boolean f;

    public static o6g a(double d, double d2, long j, int i2, int i3, int i4, int i5) {
        o6g o6gVar = new o6g();
        n8c n8cVar = new n8c();
        o6gVar.b = n8cVar;
        b2c b2cVar = new b2c((byte) 0);
        n8cVar.geo_point = b2cVar;
        n8cVar.access_hash = j;
        b2cVar.lat = d;
        b2cVar._long = d2;
        n8cVar.w = i2;
        n8cVar.h = i3;
        n8cVar.zoom = i4;
        n8cVar.scale = i5;
        o6gVar.e = "image/png";
        o6gVar.a = String.format(Locale.US, "maps_%.6f_%.6f_%d_%d_%d_%d.png", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        o6gVar.c = new ArrayList();
        return o6gVar;
    }

    public static o6g b(lyb lybVar, int i2, int i3, int i4, int i5) {
        return a(lybVar.lat, lybVar._long, lybVar.access_hash, i2, i3, i4, i5);
    }

    public static o6g c(ocd ocdVar) {
        if (ocdVar instanceof pcd) {
            o6g o6gVar = new o6g();
            pcd pcdVar = (pcd) ocdVar;
            o8c o8cVar = new o8c();
            o6gVar.b = o8cVar;
            String str = ocdVar.url;
            o6gVar.a = str;
            o8cVar.url = str;
            o8cVar.access_hash = pcdVar.access_hash;
            o6gVar.d = pcdVar.size;
            o6gVar.e = pcdVar.mime_type;
            o6gVar.c = pcdVar.attributes;
            return o6gVar;
        }
        if (!(ocdVar instanceof qcd)) {
            return null;
        }
        o6g o6gVar2 = new o6g();
        qcd qcdVar = (qcd) ocdVar;
        o8c o8cVar2 = new o8c();
        o6gVar2.b = o8cVar2;
        String str2 = ocdVar.url;
        o6gVar2.a = str2;
        o8cVar2.url = str2;
        o8cVar2.access_hash = qcdVar.access_hash;
        o6gVar2.d = qcdVar.size;
        o6gVar2.e = qcdVar.mime_type;
        o6gVar2.c = qcdVar.attributes;
        o6gVar2.f = true;
        return o6gVar2;
    }
}
