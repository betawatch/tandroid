// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ngf {
    public static Context a;
    public static p8e b;

    public static p8e a(Context context) {
        p8e p8eVar;
        z6f.h(context);
        Log.d("ngf", "preferredRenderer: null");
        p8e p8eVar2 = b;
        if (p8eVar2 != null) {
            return p8eVar2;
        }
        int i = v65.e;
        int c = v65.c(context, 13400000);
        if (c != 0) {
            throw new u65(c);
        }
        Log.i("ngf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            z6f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        p8eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        p8eVar = queryLocalInterface instanceof p8e ? (p8e) queryLocalInterface : new p8e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = p8eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        ez7 ez7Var = new ez7(b2.getResources());
                        Parcel R = p8eVar.R();
                        zvd.c(R, ez7Var);
                        R.writeInt(12451000);
                        p8eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        oad.g(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            irb.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = tv3.c(context, tv3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("ngf", "Failed to load maps module, use pre-Chimera", e);
                    int i = v65.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("ngf", "Attempting to load maps_dynamite again.");
                        context2 = tv3.c(context, tv3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("ngf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = v65.e;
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
