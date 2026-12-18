// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r72 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ r72(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override // lx2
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
                if (view instanceof mn8) {
                    mn8 mn8Var = (mn8) view;
                    p07 photoEntry = mn8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    mn8Var.setHasSpoiler(z);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                if (view2 instanceof mn8) {
                    mn8 mn8Var2 = (mn8) view2;
                    p07 photoEntry2 = mn8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    mn8Var2.setHighQuality(z);
                    break;
                }
                break;
            default:
                Float f = (Float) obj;
                s31 s31Var = ((n31) obj2).b.q;
                if (s31Var != null && !z2) {
                    s31Var.b(r4.e.getHeight() - f.floatValue());
                    break;
                }
                break;
        }
    }
}
