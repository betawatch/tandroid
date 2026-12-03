// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ftb extends TextureView {
    public static Boolean f;
    public dtb a;
    public final ao b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public ftb(Context context, Runnable runnable) {
        super(context);
        this.b = new ao(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new sv5(this, (byte) 5));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            pl.e3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(ah7.e1().getBoolean("nothanos", false));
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
            etb etbVar = (etb) arrayList.get(i2);
            if (etbVar.a == view) {
                Runnable runnable = etbVar.d;
                if (runnable != null) {
                    b(runnable);
                    etbVar.d = null;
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
        dtb dtbVar = this.a;
        ArrayList arrayList2 = dtbVar.X;
        if (dtbVar.b.get()) {
            Handler handler = dtbVar.getHandler();
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(5, view));
                return;
            }
            while (i < arrayList2.size()) {
                ctb ctbVar = (ctb) arrayList2.get(i);
                if (ctbVar.a.contains(view)) {
                    Runnable runnable2 = ctbVar.f;
                    if (runnable2 != null) {
                        b(runnable2);
                        ctbVar.f = null;
                    }
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
        }
    }
}
