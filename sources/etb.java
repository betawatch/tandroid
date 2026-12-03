// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class etb extends TextureView {
    public static Boolean f;
    public ctb a;
    public final zn b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public etb(Context context, Runnable runnable) {
        super(context);
        this.b = new zn(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new qv5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            ol.d3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(yg7.e1().getBoolean("nothanos", false));
            f = bool;
        }
        return bool == null || !bool.booleanValue();
    }

    public final void a(View view) {
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 >= arrayList.size()) {
                break;
            }
            dtb dtbVar = (dtb) arrayList.get(i2);
            if (dtbVar.a == view) {
                Runnable runnable = dtbVar.d;
                if (runnable != null) {
                    b(runnable);
                    dtbVar.d = null;
                }
                arrayList.remove(i2);
                i2--;
                z = true;
            }
            i2++;
        }
        if (z) {
            return;
        }
        ctb ctbVar = this.a;
        ArrayList arrayList2 = ctbVar.X;
        if (ctbVar.b.get()) {
            Handler handler = ctbVar.getHandler();
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(5, view));
                return;
            }
            while (i < arrayList2.size()) {
                btb btbVar = (btb) arrayList2.get(i);
                if (btbVar.a.contains(view)) {
                    Runnable runnable2 = btbVar.f;
                    if (runnable2 != null) {
                        b(runnable2);
                        btbVar.f = null;
                    }
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
        }
    }
}
