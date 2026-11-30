// default package

import android.appwidget.AppWidgetManager;
import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ re(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e Q;
        ep3 ep3Var;
        byte b = this.a;
        byte b2 = 1;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList == null || (Q = LaunchActivity.Q()) == null) {
                    return;
                }
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                Q.showAsSheet(new PrivacyControlActivity(11, false), bg0Var);
                return;
            case 1:
                break;
            case 2:
                Utilities.e.c(new re(arrayList, b2));
                return;
            case 3:
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Bitmap) obj).recycle();
                }
                return;
            case 4:
                fp3 fp3Var = fp3.k;
                fp3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!fp3Var.c.isEmpty() && (fp3Var.g / 2 <= fp3Var.c.size() || (fp3Var.a.isEmpty() && fp3Var.e >= fp3Var.d))) {
                            ep3Var = (ep3) fp3Var.c.remove(0);
                        } else if (fp3Var.a.isEmpty()) {
                            ep3Var = new ep3("DispatchQueuePoolThreadSafety_" + fp3Var.f + "_" + Utilities.b.nextInt(), true);
                            ep3Var.setPriority(10);
                            fp3Var.e = fp3Var.e + 1;
                        } else {
                            ep3Var = (ep3) fp3Var.a.remove(0);
                        }
                        if (!fp3Var.h) {
                            Utilities.e.d(fp3Var.i, 30000L);
                            fp3Var.h = true;
                        }
                        fp3Var.g++;
                        fp3Var.c.add(ep3Var);
                        fp3Var.b.put(ep3Var.index, fp3Var.b.get(ep3Var.index, 0) + 1);
                        if (qj5.b) {
                            ep3Var.setPriority(1);
                        } else if (ep3Var.getPriority() != 10) {
                            ep3Var.setPriority(10);
                        }
                        ep3Var.postRunnable(new lv2(fp3Var, runnable, ep3Var, (byte) 13));
                    }
                }
                arrayList.clear();
                gl.d3(new re(arrayList, (byte) 5));
                return;
            case 5:
                fp3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                ep7.e().k(ep7.h4, arrayList);
                return;
            case 8:
                sx7.h = arrayList;
                sx7.i = false;
                ep7.e().k(ep7.F5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof ec2) {
                        ((ec2) arrayList.get(i3)).m3(false, false);
                        ((ec2) arrayList.get(i3)).o3(false, false, false);
                    }
                }
                return;
        }
        while (i < arrayList.size()) {
            Bitmap bitmap = (Bitmap) ((WeakReference) arrayList.get(i)).get();
            ((WeakReference) arrayList.get(i)).clear();
            if (bitmap != null && !bitmap.isRecycled()) {
                try {
                    bitmap.recycle();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
            i++;
        }
    }
}
