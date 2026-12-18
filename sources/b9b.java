// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b9b implements tvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ b9b(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // tvc
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.t2((View) obj2, (CharSequence) obj, booleanValue);
                break;
            default:
                ArrayList arrayList = (ArrayList) obj;
                rvc rvcVar = (rvc) obj2;
                Runnable runnable = (Runnable) obj3;
                pcb pcbVar = this.b;
                gt9 gt9Var = pcbVar.V2;
                if (gt9Var != null) {
                    gt9Var.b();
                    pcbVar.V2 = null;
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
                ConnectionsManager.getInstance(pcbVar.a).sendRequestTyped(craftstargift, new tc(b), new kw0((Object) pcbVar, (Object) rvcVar, (Object) arrayList, (Object) runnable, (byte) 15));
                break;
        }
    }
}
