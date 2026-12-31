// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class shi {
    public static Context a;
    public static v6h b;

    public static v6h a(Context context) {
        v6h v6hVar;
        z6i.h(context);
        Log.d("shi", "preferredRenderer: null");
        v6h v6hVar2 = b;
        if (v6hVar2 != null) {
            return v6hVar2;
        }
        int i = u55.e;
        int c = u55.c(context, 13400000);
        if (c != 0) {
            throw new t55(c);
        }
        Log.i("shi", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            z6i.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        v6hVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        v6hVar = queryLocalInterface instanceof v6h ? (v6h) queryLocalInterface : new v6h(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = v6hVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        nw7 nw7Var = new nw7(b2.getResources());
                        Parcel R = v6hVar.R();
                        hug.c(R, nw7Var);
                        R.writeInt(12451000);
                        v6hVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        scg.j(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            une.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = vu3.c(context, vu3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("shi", "Failed to load maps module, use pre-Chimera", e);
                    int i = u55.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("shi", "Attempting to load maps_dynamite again.");
                        context2 = vu3.c(context, vu3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("shi", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = u55.e;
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
