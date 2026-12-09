// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class cff {
    public static Context a;
    public static e7e b;

    public static e7e a(Context context) {
        e7e e7eVar;
        o5f.h(context);
        Log.d("cff", "preferredRenderer: null");
        e7e e7eVar2 = b;
        if (e7eVar2 != null) {
            return e7eVar2;
        }
        int i = f65.e;
        int c = f65.c(context, 13400000);
        if (c != 0) {
            throw new e65(c);
        }
        Log.i("cff", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            o5f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        e7eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        e7eVar = queryLocalInterface instanceof e7e ? (e7e) queryLocalInterface : new e7e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = e7eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        uy7 uy7Var = new uy7(b2.getResources());
                        Parcel R = e7eVar.R();
                        oud.c(R, uy7Var);
                        R.writeInt(12451000);
                        e7eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        c9d.j(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            bqb.d("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = hv3.c(context, hv3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("cff", "Failed to load maps module, use pre-Chimera", e);
                    int i = f65.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("cff", "Attempting to load maps_dynamite again.");
                        context2 = hv3.c(context, hv3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("cff", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = f65.e;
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
