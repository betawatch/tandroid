// default package

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qb3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ wb3 c;

    public /* synthetic */ qb3(wb3 wb3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = wb3Var;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        wb3 wb3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    vb3 vb3Var = (vb3) obj;
                    wb3Var.C(vb3Var.a, vb3Var);
                    wb3Var.w.add(vb3Var);
                }
                arrayList.clear();
                wb3Var.u.remove(arrayList);
                break;
            default:
                int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((z89) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    z89 z89Var = (z89) arrayList.get(size3);
                    View view = z89Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    wb3Var.y.add(z89Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(wb3Var.h()).setStartDelay((z89Var.b() - i2) * wb3Var.D).setInterpolator(wb3Var.h);
                    animate.setUpdateListener(new ob3(wb3Var, z89Var, (byte) 1));
                    animate.setListener(new rb3(wb3Var, z89Var, view, animate)).start();
                }
                arrayList.clear();
                wb3Var.t.remove(arrayList);
                break;
        }
    }
}
