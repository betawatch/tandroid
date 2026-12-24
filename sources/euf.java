// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class euf {
    public static Context a;
    public static zle b;

    public static zle a(Context context) {
        zle zleVar;
        zkf.h(context);
        Log.d("euf", "preferredRenderer: null");
        zle zleVar2 = b;
        if (zleVar2 != null) {
            return zleVar2;
        }
        int i = xc5.e;
        int c = xc5.c(context, 13400000);
        if (c != 0) {
            throw new wc5(c);
        }
        Log.i("euf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            zkf.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        zleVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        zleVar = queryLocalInterface instanceof zle ? (zle) queryLocalInterface : new zle(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = zleVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        a78 a78Var = new a78(b2.getResources());
                        Parcel R = zleVar.R();
                        j9e.c(R, a78Var);
                        R.writeInt(12451000);
                        zleVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        uod.k(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            w5c.h("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = rz3.c(context, rz3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("euf", "Failed to load maps module, use pre-Chimera", e);
                    int i = xc5.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("euf", "Attempting to load maps_dynamite again.");
                        context2 = rz3.c(context, rz3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("euf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = xc5.e;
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
