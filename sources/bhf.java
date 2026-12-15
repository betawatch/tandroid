// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class bhf {
    public static Context a;
    public static d9e b;

    public static d9e a(Context context) {
        d9e d9eVar;
        n7f.h(context);
        Log.d("bhf", "preferredRenderer: null");
        d9e d9eVar2 = b;
        if (d9eVar2 != null) {
            return d9eVar2;
        }
        int i = a75.e;
        int c = a75.c(context, 13400000);
        if (c != 0) {
            throw new z65(c);
        }
        Log.i("bhf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            n7f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        d9eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        d9eVar = queryLocalInterface instanceof d9e ? (d9e) queryLocalInterface : new d9e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = d9eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        kz7 kz7Var = new kz7(b2.getResources());
                        Parcel R = d9eVar.R();
                        nwd.c(R, kz7Var);
                        R.writeInt(12451000);
                        d9eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        bbd.g(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            vrb.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = wv3.c(context, wv3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("bhf", "Failed to load maps module, use pre-Chimera", e);
                    int i = a75.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("bhf", "Attempting to load maps_dynamite again.");
                        context2 = wv3.c(context, wv3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("bhf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = a75.e;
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
