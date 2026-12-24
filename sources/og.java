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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ og(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e R;
        qv3 qv3Var;
        byte b = this.a;
        byte b2 = 11;
        byte b3 = 1;
        int i = 0;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                if (arrayList == null || (R = LaunchActivity.R()) == null) {
                    return;
                }
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                R.showAsSheet(new PrivacyControlActivity(11, false), wi0Var);
                return;
            case 1:
                break;
            case 2:
                Utilities.e.b(new og(arrayList, b3));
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
                rv3 rv3Var = rv3.k;
                rv3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!rv3Var.c.isEmpty() && (rv3Var.g / 2 <= rv3Var.c.size() || (rv3Var.a.isEmpty() && rv3Var.e >= rv3Var.d))) {
                            qv3Var = (qv3) rv3Var.c.remove(0);
                        } else if (rv3Var.a.isEmpty()) {
                            qv3Var = new qv3("DispatchQueuePoolThreadSafety_" + rv3Var.f + "_" + Utilities.b.nextInt(), true);
                            qv3Var.setPriority(10);
                            rv3Var.e = rv3Var.e + 1;
                        } else {
                            qv3Var = (qv3) rv3Var.a.remove(0);
                        }
                        if (!rv3Var.h) {
                            Utilities.e.c(rv3Var.i, 30000L);
                            rv3Var.h = true;
                        }
                        rv3Var.g++;
                        rv3Var.c.add(qv3Var);
                        rv3Var.b.put(qv3Var.index, rv3Var.b.get(qv3Var.index, 0) + 1);
                        if (cv5.b) {
                            qv3Var.setPriority(1);
                        } else if (qv3Var.getPriority() != 10) {
                            qv3Var.setPriority(10);
                        }
                        qv3Var.postRunnable(new x33(rv3Var, runnable, qv3Var, b2));
                    }
                }
                arrayList.clear();
                cn.g3(new og(arrayList, (byte) 5));
                return;
            case 5:
                rv3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                j38.e().k(j38.n4, arrayList);
                return;
            case 8:
                nc8.h = arrayList;
                nc8.i = false;
                j38.e().k(j38.L5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof eg2) {
                        ((eg2) arrayList.get(i3)).y3(false, false);
                        ((eg2) arrayList.get(i3)).A3(false, false, false);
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
                    tk4.g(e, true);
                }
            }
            i++;
        }
    }
}
