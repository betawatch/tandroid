// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class hkf {
    public static Context a;
    public static lce b;

    public static lce a(Context context) {
        lce lceVar;
        saf.h(context);
        Log.d("hkf", "preferredRenderer: null");
        lce lceVar2 = b;
        if (lceVar2 != null) {
            return lceVar2;
        }
        int i = i75.e;
        int c = i75.c(context, 13400000);
        if (c != 0) {
            throw new h75(c);
        }
        Log.i("hkf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            saf.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        lceVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        lceVar = queryLocalInterface instanceof lce ? (lce) queryLocalInterface : new lce(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = lceVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        o08 o08Var = new o08(b2.getResources());
                        Parcel R = lceVar.R();
                        xzd.c(R, o08Var);
                        R.writeInt(12451000);
                        lceVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        hed.f(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            cub.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = xv3.c(context, xv3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("hkf", "Failed to load maps module, use pre-Chimera", e);
                    int i = i75.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("hkf", "Attempting to load maps_dynamite again.");
                        context2 = xv3.c(context, xv3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("hkf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = i75.e;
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
