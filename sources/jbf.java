// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class jbf {
    public static Context a;
    public static r3e b;

    public static r3e a(Context context) {
        r3e r3eVar;
        x1f.h(context);
        Log.d("jbf", "preferredRenderer: null");
        r3e r3eVar2 = b;
        if (r3eVar2 != null) {
            return r3eVar2;
        }
        int i = r35.e;
        int c = r35.c(context, 13400000);
        if (c != 0) {
            throw new q35(c);
        }
        Log.i("jbf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            x1f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        r3eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        r3eVar = queryLocalInterface instanceof r3e ? (r3e) queryLocalInterface : new r3e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = r3eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        jv7 jv7Var = new jv7(b2.getResources());
                        Parcel R = r3eVar.R();
                        crd.c(R, jv7Var);
                        R.writeInt(12451000);
                        r3eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        u5d.k(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            rmb.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = du3.c(context, du3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("jbf", "Failed to load maps module, use pre-Chimera", e);
                    int i = r35.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("jbf", "Attempting to load maps_dynamite again.");
                        context2 = du3.c(context, du3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("jbf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = r35.e;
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
