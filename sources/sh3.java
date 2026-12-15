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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

    public sh3(AssetManager assetManager, Executor executor, u39 u39Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = u39Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = jsd.e;
                    break;
                case 26:
                    bArr = jsd.d;
                    break;
                case 27:
                    bArr = jsd.c;
                    break;
                case 28:
                case 29:
                case uv7.S /* 30 */:
                    bArr = jsd.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = jsd.a;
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
            ((u39) this.c).C();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new sf4((Object) this, i, (Object) serializable, (byte) 1));
    }

    public final void c() {
        int i;
        y55 y55Var = (y55) this.c;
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
                    if ((r27.c == null ? false : r27.c().f()) && !arrayList2.isEmpty()) {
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
                        ComponentName componentName = ((hi9) arrayList.get(i4)).r;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        hi9 hi9Var = new hi9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        hi9Var.G = new a88(this, hi9Var);
                        if (!hi9Var.x) {
                            hi9Var.x = true;
                            hi9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, hi9Var);
                        y55Var.a(hi9Var, false);
                    } else if (i4 >= i2) {
                        hi9 hi9Var2 = (hi9) arrayList.get(i4);
                        if (!hi9Var2.x) {
                            hi9Var2.x = true;
                            hi9Var2.r();
                        }
                        if (hi9Var2.E == null && hi9Var2.x && (((n17) hi9Var2.h) != null || !hi9Var2.w.isEmpty())) {
                            hi9Var2.q();
                            hi9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    hi9 hi9Var3 = (hi9) arrayList.get(size3);
                    o27 d = y55Var.d(hi9Var3);
                    if (d != null) {
                        hi9Var3.getClass();
                        r27.b();
                        hi9Var3.f = null;
                        hi9Var3.h(null);
                        y55Var.m(d, null);
                        y55Var.a.b(514, d);
                        y55Var.l.remove(d);
                    }
                    arrayList.remove(hi9Var3);
                    hi9Var3.G = null;
                    if (hi9Var3.x) {
                        hi9Var3.x = false;
                        hi9Var3.r();
                    }
                }
            }
        }
    }

    public sh3(Context context, y55 y55Var) {
        this.f = new ArrayList();
        this.g = new uk(this, (byte) 11);
        this.h = new jd7(this, (byte) 16);
        this.b = context;
        this.c = y55Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
