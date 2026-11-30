// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iva implements igc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ iva(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override // igc
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.v2((View) obj2, (CharSequence) obj, booleanValue);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                ggc ggcVar = (ggc) obj2;
                Runnable runnable = (Runnable) obj3;
                sya syaVar = this.b;
                ch9 ch9Var = syaVar.R2;
                if (ch9Var != null) {
                    ch9Var.b();
                    syaVar.R2 = null;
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
                ConnectionsManager.getInstance(syaVar.a).sendRequestTyped(craftstargift, new ic(b), new nu0((Object) syaVar, (Object) ggcVar, (Object) arrayList, (Object) runnable, (byte) 15));
                break;
        }
    }
}
