// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class rrf {
    public static Context a;
    public static jje b;

    public static jje a(Context context) {
        jje jjeVar;
        mif.h(context);
        Log.d("rrf", "preferredRenderer: null");
        jje jjeVar2 = b;
        if (jjeVar2 != null) {
            return jjeVar2;
        }
        int i = ob5.e;
        int c = ob5.c(context, 13400000);
        if (c != 0) {
            throw new nb5(c);
        }
        Log.i("rrf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            mif.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        jjeVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        jjeVar = queryLocalInterface instanceof jje ? (jje) queryLocalInterface : new jje(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = jjeVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        l58 l58Var = new l58(b2.getResources());
                        Parcel R = jjeVar.R();
                        u6e.c(R, l58Var);
                        R.writeInt(12451000);
                        jjeVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        hpd.i(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            wzb.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = jy3.c(context, jy3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("rrf", "Failed to load maps module, use pre-Chimera", e);
                    int i = ob5.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("rrf", "Attempting to load maps_dynamite again.");
                        context2 = jy3.c(context, jy3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("rrf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = ob5.e;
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
