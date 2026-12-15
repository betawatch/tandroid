// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p62 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ p62(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                View view = (View) obj;
                boolean z3 = ChatAttachAlertPhotoLayout.W1;
                if (view instanceof qg8) {
                    qg8 qg8Var = (qg8) view;
                    qu6 photoEntry = qg8Var.getPhotoEntry();
                    if (photoEntry != null && arrayList.contains(Integer.valueOf(photoEntry.C)) && z2) {
                        z = true;
                    }
                    qg8Var.setHasSpoiler(z);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                View view2 = (View) obj;
                boolean z4 = ChatAttachAlertPhotoLayout.W1;
                if (view2 instanceof qg8) {
                    qg8 qg8Var2 = (qg8) view2;
                    qu6 photoEntry2 = qg8Var2.getPhotoEntry();
                    if (photoEntry2 != null && arrayList2.contains(Integer.valueOf(photoEntry2.C)) && z2) {
                        z = true;
                    }
                    qg8Var2.setHighQuality(z);
                    break;
                }
                break;
            default:
                Float f = (Float) obj;
                a31 a31Var = ((v21) obj2).b.q;
                if (a31Var != null && !z2) {
                    a31Var.b(r4.e.getHeight() - f.floatValue());
                    break;
                }
                break;
        }
    }
}
