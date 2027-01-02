// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class i1d extends TLObject {
    public long access_hash;
    public boolean creator;
    public dsb document;
    public String emoticon;
    public long id;
    public int installs_count;
    public boolean isDefault;
    public ArrayList<j1d> settings = new ArrayList<>();
    public String slug;
    public String title;

    public static i1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject m1dVar;
        switch (i) {
            case -1609668650:
                m1dVar = new m1d();
                break;
            case -402474788:
                m1dVar = new o1d((byte) 2);
                break;
            case -136770336:
                m1dVar = new o1d((byte) 0);
                break;
            case 42930452:
                m1dVar = new o1d((byte) 1);
                break;
            case 1211967244:
                m1dVar = new n1d();
                break;
            default:
                m1dVar = null;
                break;
        }
        return (i1d) TLObject.TLdeserialize("Theme", m1dVar, inputSerializedData, i, z);
    }
}
