// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Handler;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ii3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public ii3(AssetManager assetManager, Executor executor, c39 c39Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = c39Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = yeg.e;
                    break;
                case 26:
                    bArr = yeg.d;
                    break;
                case 27:
                    bArr = yeg.c;
                    break;
                case 28:
                case 29:
                case yv7.S /* 30 */:
                    bArr = yeg.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = yeg.a;
                    break;
            }
        }
        this.d = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((c39) this.c).S();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new kg4((Object) this, i, (Object) serializable, (byte) 1));
    }

    public final void c() {
        int i;
        m75 m75Var = (m75) this.c;
        PackageManager packageManager = (PackageManager) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.a) {
            ArrayList arrayList2 = new ArrayList();
            if (Build.VERSION.SDK_INT >= 30) {
                Intent intent = new Intent("android.media.MediaRoute2ProviderService");
                ArrayList arrayList3 = new ArrayList();
                Iterator<ResolveInfo> it = packageManager.queryIntentServices(intent, 0).iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().serviceInfo);
                }
                arrayList2 = arrayList3;
            }
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo != null) {
                    if ((q27.c == null ? false : q27.c().f()) && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            ServiceInfo serviceInfo2 = (ServiceInfo) obj;
                            if (!serviceInfo.packageName.equals(serviceInfo2.packageName) || !serviceInfo.name.equals(serviceInfo2.name)) {
                            }
                        }
                    }
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            i4 = -1;
                            break;
                        }
                        ComponentName componentName = ((kh9) arrayList.get(i4)).r;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        kh9 kh9Var = new kh9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        kh9Var.J = new tb9(this, kh9Var);
                        if (!kh9Var.x) {
                            kh9Var.x = true;
                            kh9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, kh9Var);
                        m75Var.a(kh9Var, false);
                    } else if (i4 >= i2) {
                        kh9 kh9Var2 = (kh9) arrayList.get(i4);
                        if (!kh9Var2.x) {
                            kh9Var2.x = true;
                            kh9Var2.r();
                        }
                        if (kh9Var2.H == null && kh9Var2.x && (((l17) kh9Var2.h) != null || !kh9Var2.w.isEmpty())) {
                            kh9Var2.q();
                            kh9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    kh9 kh9Var3 = (kh9) arrayList.get(size3);
                    n27 d = m75Var.d(kh9Var3);
                    if (d != null) {
                        kh9Var3.getClass();
                        q27.b();
                        kh9Var3.f = null;
                        kh9Var3.h(null);
                        m75Var.m(d, null);
                        m75Var.a.b(514, d);
                        m75Var.l.remove(d);
                    }
                    arrayList.remove(kh9Var3);
                    kh9Var3.J = null;
                    if (kh9Var3.x) {
                        kh9Var3.x = false;
                        kh9Var3.r();
                    }
                }
            }
        }
    }

    public ii3(Context context, m75 m75Var) {
        this.f = new ArrayList();
        this.g = new gl(this, (byte) 11);
        this.h = new bv6(this, (byte) 20);
        this.b = context;
        this.c = m75Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
