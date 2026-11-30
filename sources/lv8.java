// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;

    public /* synthetic */ lv8(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                mza mzaVar = piaVar.e;
                mzaVar.getClass();
                TL_stars.reorderStarGiftCollections reorderstargiftcollections = new TL_stars.reorderStarGiftCollections();
                int i = mzaVar.a;
                reorderstargiftcollections.peer = ce7.s1(i).j1(mzaVar.b);
                ArrayList arrayList = mzaVar.e;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    reorderstargiftcollections.order.add(Integer.valueOf(((TL_stars.TL_starGiftCollection) obj).collection_id));
                }
                ConnectionsManager.getInstance(i).sendRequest(reorderstargiftcollections, null);
                mzaVar.j();
                break;
            case 1:
                piaVar.setReorderingCollections(true);
                break;
            case 2:
                piaVar.a();
                break;
            default:
                piaVar.p();
                break;
        }
    }
}
