// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jua implements mfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ jua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override // mfc
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.v2((View) obj2, (CharSequence) obj, booleanValue);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                Runnable runnable = (Runnable) obj3;
                sxa sxaVar = this.b;
                fg9 fg9Var = sxaVar.R2;
                if (fg9Var != null) {
                    fg9Var.b();
                    sxaVar.R2 = null;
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
                ConnectionsManager.getInstance(sxaVar.a).sendRequestTyped(craftstargift, new lc((byte) 0), new nv0((Object) sxaVar, (Object) kfcVar, (Object) arrayList, (Object) runnable, (byte) 14));
                break;
        }
    }
}
