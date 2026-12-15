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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sh3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public sh3(AssetManager assetManager, Executor executor, r39 r39Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = r39Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = fsd.e;
                    break;
                case 26:
                    bArr = fsd.d;
                    break;
                case 27:
                    bArr = fsd.c;
                    break;
                case 28:
                case 29:
                case rv7.S /* 30 */:
                    bArr = fsd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = fsd.a;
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
            ((r39) this.c).C();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new rf4((Object) this, i, (Object) serializable, (byte) 1));
    }

    public final void c() {
        int i;
        v55 v55Var = (v55) this.c;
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
                    if ((o27.c == null ? false : o27.c().f()) && !arrayList2.isEmpty()) {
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
                        ComponentName componentName = ((ei9) arrayList.get(i4)).r;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        ei9 ei9Var = new ei9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        ei9Var.G = new x78(this, ei9Var);
                        if (!ei9Var.x) {
                            ei9Var.x = true;
                            ei9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, ei9Var);
                        v55Var.a(ei9Var, false);
                    } else if (i4 >= i2) {
                        ei9 ei9Var2 = (ei9) arrayList.get(i4);
                        if (!ei9Var2.x) {
                            ei9Var2.x = true;
                            ei9Var2.r();
                        }
                        if (ei9Var2.E == null && ei9Var2.x && (((k17) ei9Var2.h) != null || !ei9Var2.w.isEmpty())) {
                            ei9Var2.q();
                            ei9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    ei9 ei9Var3 = (ei9) arrayList.get(size3);
                    l27 d = v55Var.d(ei9Var3);
                    if (d != null) {
                        ei9Var3.getClass();
                        o27.b();
                        ei9Var3.f = null;
                        ei9Var3.h(null);
                        v55Var.m(d, null);
                        v55Var.a.b(514, d);
                        v55Var.l.remove(d);
                    }
                    arrayList.remove(ei9Var3);
                    ei9Var3.G = null;
                    if (ei9Var3.x) {
                        ei9Var3.x = false;
                        ei9Var3.r();
                    }
                }
            }
        }
    }

    public sh3(Context context, v55 v55Var) {
        this.f = new ArrayList();
        this.g = new uk(this, (byte) 11);
        this.h = new gd7(this, (byte) 16);
        this.b = context;
        this.c = v55Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
