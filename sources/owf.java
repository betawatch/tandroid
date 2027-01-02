// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class owf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ owf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xjf
    public final void a(Object obj) {
        jgf jgfVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((twf) ((f8a) obj2).d).k(obj);
                break;
            case 1:
                pm.h3(new nsf((u1g) obj2, (x8d) obj, (byte) 26));
                break;
            case 2:
                y1g y1gVar = (y1g) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (y1gVar.a != b3) {
                    y1gVar.a = b3;
                    y1gVar.e0(y1gVar.getParentActivity());
                    y1gVar.j0();
                    y1gVar.h.setText(y1gVar.s != null ? md6.V(null, null, 2131742436, Integer.valueOf(b3)) : md6.V(null, null, 2131742434, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 3:
                j6g j6gVar = (j6g) obj2;
                j6gVar.r = ((ArrayList) obj).size();
                za zaVar = j6gVar.a;
                if (zaVar != null && (jgfVar = zaVar.j3) != null && zaVar.K) {
                    jgfVar.O(true);
                    break;
                }
                break;
            default:
                vbg vbgVar = (vbg) obj2;
                if (((cz5) obj) == cz5.d && ((b = vbgVar.s) == 2 || b == 3)) {
                    vbgVar.s = (byte) 1;
                }
                vbgVar.h.run();
                break;
        }
    }
}
