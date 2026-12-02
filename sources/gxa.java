// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gxa implements lic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ gxa(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // lic
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.p2((View) obj2, (CharSequence) obj, booleanValue);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                jic jicVar = (jic) obj2;
                Runnable runnable = (Runnable) obj3;
                q0b q0bVar = this.b;
                wi9 wi9Var = q0bVar.N2;
                if (wi9Var != null) {
                    wi9Var.b();
                    q0bVar.N2 = null;
                }
                TL_stars.craftStarGift craftstargift = new TL_stars.craftStarGift();
                int size = arrayList.size();
                byte b = 0;
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = ((TL_stars.StarGift) obj4).slug;
                    craftstargift.stargift.add(tL_inputSavedStarGiftSlug);
                }
                ConnectionsManager.getInstance(q0bVar.a).sendRequestTyped(craftstargift, new pc(b), new lv0((Object) q0bVar, (Object) jicVar, (Object) arrayList, (Object) runnable, (byte) 15));
                break;
        }
    }
}
