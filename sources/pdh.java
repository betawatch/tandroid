// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class pdh {
    public static Context a;
    public static f5g b;

    public static f5g a(Context context) {
        f5g f5gVar;
        g4h.h(context);
        Log.d("pdh", "preferredRenderer: null");
        f5g f5gVar2 = b;
        if (f5gVar2 != null) {
            return f5gVar2;
        }
        int i = rc5.e;
        int c = rc5.c(context, 13400000);
        if (c != 0) {
            throw new qc5(c);
        }
        Log.i("pdh", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            g4h.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        f5gVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        f5gVar = queryLocalInterface instanceof f5g ? (f5g) queryLocalInterface : new f5g(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = f5gVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        v68 v68Var = new v68(b2.getResources());
                        Parcel R = f5gVar.R();
                        qsf.c(R, v68Var);
                        R.writeInt(12451000);
                        f5gVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        yaf.j(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            dld.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = lz3.c(context, lz3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("pdh", "Failed to load maps module, use pre-Chimera", e);
                    int i = rc5.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("pdh", "Attempting to load maps_dynamite again.");
                        context2 = lz3.c(context, lz3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("pdh", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = rc5.e;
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
