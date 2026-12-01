// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mwa implements nhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ mwa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override // nhc
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.p2((View) obj2, (CharSequence) obj, booleanValue);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                lhc lhcVar = (lhc) obj2;
                Runnable runnable = (Runnable) obj3;
                wza wzaVar = this.b;
                gi9 gi9Var = wzaVar.N2;
                if (gi9Var != null) {
                    gi9Var.b();
                    wzaVar.N2 = null;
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
                ConnectionsManager.getInstance(wzaVar.a).sendRequestTyped(craftstargift, new hc(b), new zu0((Object) wzaVar, (Object) lhcVar, (Object) arrayList, (Object) runnable, (byte) 15));
                break;
        }
    }
}
