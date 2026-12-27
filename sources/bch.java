// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class bch {
    public static Context a;
    public static q3g b;

    public static q3g a(Context context) {
        q3g q3gVar;
        t2h.h(context);
        Log.d("bch", "preferredRenderer: null");
        q3g q3gVar2 = b;
        if (q3gVar2 != null) {
            return q3gVar2;
        }
        int i = qc5.e;
        int c = qc5.c(context, 13400000);
        if (c != 0) {
            throw new pc5(c);
        }
        Log.i("bch", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            t2h.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        q3gVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        q3gVar = queryLocalInterface instanceof q3g ? (q3g) queryLocalInterface : new q3g(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = q3gVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        h68 h68Var = new h68(b2.getResources());
                        Parcel R = q3gVar.R();
                        brf.c(R, h68Var);
                        R.writeInt(12451000);
                        q3gVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        j9f.j(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            ujd.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = kz3.c(context, kz3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("bch", "Failed to load maps module, use pre-Chimera", e);
                    int i = qc5.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("bch", "Attempting to load maps_dynamite again.");
                        context2 = kz3.c(context, kz3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("bch", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = qc5.e;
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
