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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class el3 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public el3(AssetManager assetManager, Executor executor, ya9 ya9Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = ya9Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case 24:
                case 25:
                    bArr = dnf.e;
                    break;
                case 26:
                    bArr = dnf.d;
                    break;
                case 27:
                    bArr = dnf.c;
                    break;
                case 28:
                case 29:
                case q28.S /* 30 */:
                    bArr = dnf.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = dnf.a;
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
            ((ya9) this.c).d();
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new bk4((Object) this, i, (Object) serializable, (byte) 1));
    }

    public final void c() {
        int i;
        ob5 ob5Var = (ob5) this.c;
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
                    if ((z87.c == null ? false : z87.c().f()) && !arrayList2.isEmpty()) {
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
                        ComponentName componentName = ((qp9) arrayList.get(i4)).r;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        qp9 qp9Var = new qp9((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        qp9Var.J = new uj9(this, qp9Var);
                        if (!qp9Var.x) {
                            qp9Var.x = true;
                            qp9Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, qp9Var);
                        ob5Var.a(qp9Var, false);
                    } else if (i4 >= i2) {
                        qp9 qp9Var2 = (qp9) arrayList.get(i4);
                        if (!qp9Var2.x) {
                            qp9Var2.x = true;
                            qp9Var2.r();
                        }
                        if (qp9Var2.H == null && qp9Var2.x && (((v77) qp9Var2.h) != null || !qp9Var2.w.isEmpty())) {
                            qp9Var2.q();
                            qp9Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    qp9 qp9Var3 = (qp9) arrayList.get(size3);
                    w87 d = ob5Var.d(qp9Var3);
                    if (d != null) {
                        qp9Var3.getClass();
                        z87.b();
                        qp9Var3.f = null;
                        qp9Var3.h(null);
                        ob5Var.m(d, null);
                        ob5Var.a.b(514, d);
                        ob5Var.l.remove(d);
                    }
                    arrayList.remove(qp9Var3);
                    qp9Var3.J = null;
                    if (qp9Var3.x) {
                        qp9Var3.x = false;
                        qp9Var3.r();
                    }
                }
            }
        }
    }

    public el3(Context context, ob5 ob5Var) {
        this.f = new ArrayList();
        this.g = new tl(this, (byte) 11);
        this.h = new mj7(this, (byte) 16);
        this.b = context;
        this.c = ob5Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
