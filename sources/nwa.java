// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nwa implements qhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;

    public /* synthetic */ nwa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override // qhc
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.p2((View) obj2, (CharSequence) obj, booleanValue);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                ohc ohcVar = (ohc) obj2;
                Runnable runnable = (Runnable) obj3;
                xza xzaVar = this.b;
                gi9 gi9Var = xzaVar.N2;
                if (gi9Var != null) {
                    gi9Var.b();
                    xzaVar.N2 = null;
                }
                TL_stars.craftStarGift craftstargift = new TL_stars.craftStarGift();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = ((TL_stars.StarGift) obj4).slug;
                    craftstargift.stargift.add(tL_inputSavedStarGiftSlug);
                }
                ConnectionsManager.getInstance(xzaVar.a).sendRequestTyped(craftstargift, new hc((byte) 0), new zu0((Object) xzaVar, (Object) ohcVar, (Object) arrayList, (Object) runnable, (byte) 15));
                break;
        }
    }
}
