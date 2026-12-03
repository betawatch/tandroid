// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class icf {
    public static Context a;
    public static q4e b;

    public static q4e a(Context context) {
        q4e q4eVar;
        u2f.h(context);
        Log.d("icf", "preferredRenderer: null");
        q4e q4eVar2 = b;
        if (q4eVar2 != null) {
            return q4eVar2;
        }
        int i = n45.e;
        int c = n45.c(context, 13400000);
        if (c != 0) {
            throw new m45(c);
        }
        Log.i("icf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            u2f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        q4eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        q4eVar = queryLocalInterface instanceof q4e ? (q4e) queryLocalInterface : new q4e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = q4eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        zv7 zv7Var = new zv7(b2.getResources());
                        Parcel R = q4eVar.R();
                        bsd.c(R, zv7Var);
                        R.writeInt(12451000);
                        q4eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        h7d.k(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            knb.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = yu3.c(context, yu3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("icf", "Failed to load maps module, use pre-Chimera", e);
                    int i = n45.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("icf", "Attempting to load maps_dynamite again.");
                        context2 = yu3.c(context, yu3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("icf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = n45.e;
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
