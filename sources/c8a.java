// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c8a implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8a b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ c8a(e8a e8aVar, boolean z, byte b) {
        this.a = b;
        this.b = e8aVar;
        this.c = z;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = e8aVar.X1;
                if (z) {
                    e8aVar.Y1.addAll(list);
                }
                if (e8aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    e8aVar.d1(true, true);
                    e8aVar.Z0(true);
                    break;
                }
                break;
            default:
                e8aVar.U0(z, (Pair) obj);
                break;
        }
    }
}
