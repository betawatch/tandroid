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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ch3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public ch3(AssetManager assetManager, Executor executor, n19 n19Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = n19Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = rpd.e;
                    break;
                case 26:
                    bArr = rpd.d;
                    break;
                case 27:
                    bArr = rpd.c;
                    break;
                case 28:
                case 29:
                case yt7.S /* 30 */:
                    bArr = rpd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = rpd.a;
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
            ((n19) this.c).I();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new ye4((Object) this, i, (Object) serializable, (byte) 1));
    }

    public final void c() {
        int i;
        z35 z35Var = (z35) this.c;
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
                    if ((z07.c == null ? false : z07.c().f()) && !arrayList2.isEmpty()) {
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
                        ComponentName componentName = ((eg9) arrayList.get(i4)).r;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        eg9 eg9Var = new eg9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        eg9Var.G = new z58(this, eg9Var);
                        if (!eg9Var.x) {
                            eg9Var.x = true;
                            eg9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, eg9Var);
                        z35Var.a(eg9Var, false);
                    } else if (i4 >= i2) {
                        eg9 eg9Var2 = (eg9) arrayList.get(i4);
                        if (!eg9Var2.x) {
                            eg9Var2.x = true;
                            eg9Var2.r();
                        }
                        if (eg9Var2.E == null && eg9Var2.x && (((uz6) eg9Var2.h) != null || !eg9Var2.w.isEmpty())) {
                            eg9Var2.q();
                            eg9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    eg9 eg9Var3 = (eg9) arrayList.get(size3);
                    w07 d = z35Var.d(eg9Var3);
                    if (d != null) {
                        eg9Var3.getClass();
                        z07.b();
                        eg9Var3.f = null;
                        eg9Var3.h(null);
                        z35Var.m(d, null);
                        z35Var.a.b(514, d);
                        z35Var.l.remove(d);
                    }
                    arrayList.remove(eg9Var3);
                    eg9Var3.G = null;
                    if (eg9Var3.x) {
                        eg9Var3.x = false;
                        eg9Var3.r();
                    }
                }
            }
        }
    }

    public ch3(Context context, z35 z35Var) {
        this.f = new ArrayList();
        this.g = new ok(this, (byte) 11);
        this.h = new q97(this, (byte) 17);
        this.b = context;
        this.c = z35Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
