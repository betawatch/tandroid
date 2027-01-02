// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nue extends TextureView {
    public static Boolean f;
    public lue a;
    public final cp b;
    public final ArrayList c;
    public Runnable d;
    public boolean e;

    public nue(Context context, Runnable runnable) {
        super(context);
        this.b = new cp(this, (byte) 1);
        this.c = new ArrayList();
        this.d = runnable;
        setOpaque(false);
        setSurfaceTextureListener(new ot5(this, (byte) 6));
    }

    public static void b(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            pm.h3(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean c() {
        Boolean bool = f;
        if (bool == null) {
            bool = Boolean.valueOf(rd7.g1().getBoolean("nothanos", false));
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
            mue mueVar = (mue) arrayList.get(i2);
            if (mueVar.a == view) {
                Runnable runnable = mueVar.d;
                if (runnable != null) {
                    b(runnable);
                    mueVar.d = null;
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
        lue lueVar = this.a;
        ArrayList arrayList2 = lueVar.a0;
        if (lueVar.b.get()) {
            Handler handler = lueVar.getHandler();
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(5, view));
                return;
            }
            while (i < arrayList2.size()) {
                kue kueVar = (kue) arrayList2.get(i);
                if (kueVar.a.contains(view)) {
                    Runnable runnable2 = kueVar.f;
                    if (runnable2 != null) {
                        b(runnable2);
                        kueVar.f = null;
                    }
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
        }
    }
}
