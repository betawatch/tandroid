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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pf3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public pf3(AssetManager assetManager, Executor executor, gw8 gw8Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = gw8Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = bqg.e;
                    break;
                case 26:
                    bArr = bqg.d;
                    break;
                case 27:
                    bArr = bqg.c;
                    break;
                case 28:
                case 29:
                case jq7.S /* 30 */:
                    bArr = bqg.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = bqg.a;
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
            ((gw8) this.c).S();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new oc4((Object) this, i, (Object) serializable, (byte) 1));
    }

    public final void c() {
        int i;
        x25 x25Var = (x25) this.c;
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
                    if ((sx6.c == null ? false : sx6.c().f()) && !arrayList2.isEmpty()) {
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
                        ComponentName componentName = ((z99) arrayList.get(i4)).r;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        z99 z99Var = new z99((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        z99Var.J = new jx8(this, z99Var);
                        if (!z99Var.x) {
                            z99Var.x = true;
                            z99Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, z99Var);
                        x25Var.a(z99Var, false);
                    } else if (i4 >= i2) {
                        z99 z99Var2 = (z99) arrayList.get(i4);
                        if (!z99Var2.x) {
                            z99Var2.x = true;
                            z99Var2.r();
                        }
                        if (z99Var2.H == null && z99Var2.x && (((nw6) z99Var2.h) != null || !z99Var2.w.isEmpty())) {
                            z99Var2.q();
                            z99Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    z99 z99Var3 = (z99) arrayList.get(size3);
                    px6 d = x25Var.d(z99Var3);
                    if (d != null) {
                        z99Var3.getClass();
                        sx6.b();
                        z99Var3.f = null;
                        z99Var3.h(null);
                        x25Var.m(d, null);
                        x25Var.a.b(514, d);
                        x25Var.l.remove(d);
                    }
                    arrayList.remove(z99Var3);
                    z99Var3.J = null;
                    if (z99Var3.x) {
                        z99Var3.x = false;
                        z99Var3.r();
                    }
                }
            }
        }
    }

    public pf3(Context context, x25 x25Var) {
        this.f = new ArrayList();
        this.g = new il(this, (byte) 11);
        this.h = new ci6(this, (byte) 23);
        this.b = context;
        this.c = x25Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
