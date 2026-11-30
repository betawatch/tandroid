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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ se(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e Q;
        hp3 hp3Var;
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
                Utilities.e.c(new se(arrayList, b2));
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
                ip3 ip3Var = ip3.k;
                ip3Var.getClass();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Runnable runnable = (Runnable) arrayList.get(i2);
                    if (runnable != null) {
                        if (!ip3Var.c.isEmpty() && (ip3Var.g / 2 <= ip3Var.c.size() || (ip3Var.a.isEmpty() && ip3Var.e >= ip3Var.d))) {
                            hp3Var = (hp3) ip3Var.c.remove(0);
                        } else if (ip3Var.a.isEmpty()) {
                            hp3Var = new hp3("DispatchQueuePoolThreadSafety_" + ip3Var.f + "_" + Utilities.b.nextInt(), true);
                            hp3Var.setPriority(10);
                            ip3Var.e = ip3Var.e + 1;
                        } else {
                            hp3Var = (hp3) ip3Var.a.remove(0);
                        }
                        if (!ip3Var.h) {
                            Utilities.e.d(ip3Var.i, 30000L);
                            ip3Var.h = true;
                        }
                        ip3Var.g++;
                        ip3Var.c.add(hp3Var);
                        ip3Var.b.put(hp3Var.index, ip3Var.b.get(hp3Var.index, 0) + 1);
                        if (uk5.b) {
                            hp3Var.setPriority(1);
                        } else if (hp3Var.getPriority() != 10) {
                            hp3Var.setPriority(10);
                        }
                        hp3Var.postRunnable(new nv2(ip3Var, runnable, hp3Var, (byte) 13));
                    }
                }
                arrayList.clear();
                hl.d3(new se(arrayList, (byte) 5));
                return;
            case 5:
                ip3.l.add(arrayList);
                return;
            case 6:
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(a.b);
                while (i < arrayList.size()) {
                    appWidgetManager.notifyAppWidgetViewDataChanged(((Integer) arrayList.get(i)).intValue(), R.id.list_view);
                    i++;
                }
                return;
            case 7:
                lq7.e().k(lq7.h4, arrayList);
                return;
            case 8:
                zy7.h = arrayList;
                zy7.i = false;
                lq7.e().k(lq7.F5, new Object[0]);
                return;
            default:
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof fc2) {
                        ((fc2) arrayList.get(i3)).m3(false, false);
                        ((fc2) arrayList.get(i3)).o3(false, false, false);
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
                    ed4.g(e, true);
                }
            }
            i++;
        }
    }
}
