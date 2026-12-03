// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class jcf {
    public static Context a;
    public static r4e b;

    public static r4e a(Context context) {
        r4e r4eVar;
        v2f.h(context);
        Log.d("jcf", "preferredRenderer: null");
        r4e r4eVar2 = b;
        if (r4eVar2 != null) {
            return r4eVar2;
        }
        int i = m45.e;
        int c = m45.c(context, 13400000);
        if (c != 0) {
            throw new l45(c);
        }
        Log.i("jcf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            v2f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        r4eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        r4eVar = queryLocalInterface instanceof r4e ? (r4e) queryLocalInterface : new r4e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = r4eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        zv7 zv7Var = new zv7(b2.getResources());
                        Parcel R = r4eVar.R();
                        csd.c(R, zv7Var);
                        R.writeInt(12451000);
                        r4eVar.V(R, 6);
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
            context2 = xu3.c(context, xu3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("jcf", "Failed to load maps module, use pre-Chimera", e);
                    int i = m45.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("jcf", "Attempting to load maps_dynamite again.");
                        context2 = xu3.c(context, xu3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("jcf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = m45.e;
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
