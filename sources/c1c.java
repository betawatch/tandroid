// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class c1c extends TLObject {
    public ArrayList<esb> attributes = new ArrayList<>();
    public qzb file;
    public int flags;
    public g0c geo_point;
    public boolean live_photo;
    public String mime_type;
    public String provider;
    public boolean spoiler;
    public qzb thumb;
    public String title;
    public int ttl_seconds;
    public g3c video_cover;

    public static c1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject r1cVar;
        switch (i) {
            case -2009448184:
                r1cVar = new r1c();
                break;
            case -1979852936:
                r1cVar = new u1c();
                break;
            case -1771768449:
                r1cVar = new h1c();
                break;
            case -1759532989:
                r1cVar = new j1c();
                break;
            case -1614454818:
                r1cVar = new v1c();
                break;
            case -1468646731:
                r1cVar = new f1c();
                break;
            case -1436147773:
                r1cVar = new n1c();
                break;
            case -1279654347:
                r1cVar = new q1c();
                break;
            case -1052959727:
                r1cVar = new y1c();
                break;
            case -1038383031:
                r1cVar = new z1c();
                break;
            case -1005571194:
                r1cVar = new m1c();
                break;
            case -750828557:
                r1cVar = new i1c();
                break;
            case -475053004:
                r1cVar = new o1c();
                break;
            case -440664550:
                r1cVar = new p1c();
                break;
            case -428884101:
                r1cVar = new e1c();
                break;
            case -207018934:
                r1cVar = new t1c();
                break;
            case -122978821:
                r1cVar = new d1c();
                break;
            case -104578748:
                r1cVar = new k1c();
                break;
            case 58495792:
                r1cVar = new w1c();
                break;
            case 261416433:
                r1cVar = new s1c();
                break;
            case 1080028941:
                r1cVar = new l1c();
                break;
            case 1157021774:
                r1cVar = new a2c();
                break;
            case 2006319353:
                r1cVar = new g1c();
                break;
            case 2089114805:
                r1cVar = new b2c();
                break;
            case 2105767386:
                r1cVar = new x1c();
                break;
            default:
                r1cVar = null;
                break;
        }
        return (c1c) TLObject.TLdeserialize("InputMedia", r1cVar, inputSerializedData, i, z);
    }
}
