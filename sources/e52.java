// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e52(Object obj, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override // au2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof id8) {
                    id8 id8Var = (id8) view;
                    ds6 photoEntry = id8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    id8Var.setHasSpoiler(z);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                if (view2 instanceof id8) {
                    id8 id8Var2 = (id8) view2;
                    ds6 photoEntry2 = id8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    id8Var2.setHighQuality(z);
                    break;
                }
                break;
            default:
                Float f = (Float) obj;
                z21 z21Var = ((u21) obj2).b.q;
                if (z21Var != null && !z2) {
                    z21Var.b(r4.e.getHeight() - f.floatValue());
                    break;
                }
                break;
        }
    }
}
