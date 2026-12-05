// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class bef {
    public static Context a;
    public static g6e b;

    public static g6e a(Context context) {
        g6e g6eVar;
        n4f.h(context);
        Log.d("bef", "preferredRenderer: null");
        g6e g6eVar2 = b;
        if (g6eVar2 != null) {
            return g6eVar2;
        }
        int i = v45.e;
        int c = v45.c(context, 13400000);
        if (c != 0) {
            throw new u45(c);
        }
        Log.i("bef", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            n4f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        g6eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        g6eVar = queryLocalInterface instanceof g6e ? (g6e) queryLocalInterface : new g6e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = g6eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        ix7 ix7Var = new ix7(b2.getResources());
                        Parcel R = g6eVar.R();
                        rtd.c(R, ix7Var);
                        R.writeInt(12451000);
                        g6eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        b8d.j(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            xob.c("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = zu3.c(context, zu3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("bef", "Failed to load maps module, use pre-Chimera", e);
                    int i = v45.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("bef", "Attempting to load maps_dynamite again.");
                        context2 = zu3.c(context, zu3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("bef", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = v45.e;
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
