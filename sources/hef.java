// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hef {
    public static Context a;
    public static l6e b;

    public static l6e a(Context context) {
        l6e l6eVar;
        r4f.h(context);
        Log.d("hef", "preferredRenderer: null");
        l6e l6eVar2 = b;
        if (l6eVar2 != null) {
            return l6eVar2;
        }
        int i = b55.e;
        int c = b55.c(context, 13400000);
        if (c != 0) {
            throw new a55(c);
        }
        Log.i("hef", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            r4f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        l6eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        l6eVar = queryLocalInterface instanceof l6e ? (l6e) queryLocalInterface : new l6e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = l6eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        px7 px7Var = new px7(b2.getResources());
                        Parcel R = l6eVar.R();
                        wtd.c(R, px7Var);
                        R.writeInt(12451000);
                        l6eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        i8d.j(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            fpb.c("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
            return null;
        }
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 != null) {
            return context3;
        }
        context.getApplicationContext();
        try {
            context2 = dv3.c(context, dv3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("hef", "Failed to load maps module, use pre-Chimera", e);
                    int i = b55.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("hef", "Attempting to load maps_dynamite again.");
                        context2 = dv3.c(context, dv3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("hef", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = b55.e;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                context2 = null;
            }
        }
        a = context2;
        return context2;
    }
}
