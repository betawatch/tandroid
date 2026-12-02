// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class du3 {
    public static Boolean d = null;
    public static String e = null;
    public static boolean f = false;
    public static int g = -1;
    public static Boolean h;
    public static vhf l;
    public static tjf m;
    public final Context a;
    public static final ThreadLocal i = new ThreadLocal();
    public static final ba4 j = new ba4((byte) 4);
    public static final bfd k = new bfd();
    public static final djd b = new djd();
    public static final xld c = new xld(3);

    public du3(Context context) {
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (s0f.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(valueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(str.length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02f9 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0304 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02fd A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r30v0, types: [cu3] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ba4, java.lang.ThreadLocal] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static du3 c(Context context, cu3 cu3Var, String str) {
        int i2;
        du3 du3Var;
        int i3;
        ao5 Z;
        tjf tjfVar;
        boolean z;
        ao5 Z2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new au3("null application Context");
        }
        ThreadLocal threadLocal = i;
        hdf hdfVar = (hdf) threadLocal.get();
        hdf hdfVar2 = new hdf();
        threadLocal.set(hdfVar2);
        ?? r7 = j;
        Long l2 = (Long) r7.get();
        long longValue = l2.longValue();
        try {
            r7.set(Long.valueOf(SystemClock.uptimeMillis()));
            bd0 a = cu3Var.a(context, str, k);
            int i4 = a.a;
            int i5 = a.b;
            StringBuilder sb = new StringBuilder(str.length() + 26 + String.valueOf(i4).length() + 19 + str.length() + 1 + String.valueOf(i5).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i4);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i5);
            Log.i("DynamiteModule", sb.toString());
            int i6 = a.c;
            if (i6 != 0) {
                if (i6 == -1) {
                    if (a.a != 0) {
                        i6 = -1;
                    }
                }
                if (i6 != 1 || a.b != 0) {
                    if (i6 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        du3 du3Var2 = new du3(applicationContext);
                        if (longValue == 0) {
                            r7.remove();
                        } else {
                            r7.set(l2);
                        }
                        Cursor cursor = hdfVar2.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(hdfVar);
                        return du3Var2;
                    }
                    if (i6 != 1) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb2.append("VersionPolicy returned invalid code:");
                        sb2.append(i6);
                        throw new au3(sb2.toString());
                    }
                    try {
                        try {
                            i3 = a.b;
                        } catch (au3 e2) {
                            e = e2;
                            r7 = context;
                            String message = e.getMessage();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 30);
                            sb3.append("Failed to load remote module: ");
                            sb3.append(message);
                            Log.w("DynamiteModule", sb3.toString());
                            i2 = a.a;
                            if (i2 != 0 || cu3Var.a(r7, str, new q30(i2)).c != -1) {
                                throw new au3("Remote load failed. No local fallback found.", e);
                            }
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            du3Var = new du3(applicationContext);
                            return du3Var;
                        }
                    } catch (au3 e3) {
                        e = e3;
                        String message2 = e.getMessage();
                        StringBuilder sb32 = new StringBuilder(String.valueOf(message2).length() + 30);
                        sb32.append("Failed to load remote module: ");
                        sb32.append(message2);
                        Log.w("DynamiteModule", sb32.toString());
                        i2 = a.a;
                        if (i2 != 0) {
                        }
                        throw new au3("Remote load failed. No local fallback found.", e);
                    }
                    try {
                        try {
                            try {
                                synchronized (du3.class) {
                                    try {
                                        if (!e(context)) {
                                            throw new au3("Remote loading disabled");
                                        }
                                        Boolean bool = d;
                                        if (bool == null) {
                                            throw new au3("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                            sb4.append("Selected remote version of ");
                                            sb4.append(str);
                                            sb4.append(", version >= ");
                                            sb4.append(i3);
                                            Log.i("DynamiteModule", sb4.toString());
                                            synchronized (du3.class) {
                                                try {
                                                    tjfVar = m;
                                                } finally {
                                                }
                                            }
                                            if (tjfVar == null) {
                                                throw new au3("DynamiteLoaderV2 was not cached.");
                                            }
                                            hdf hdfVar3 = (hdf) threadLocal.get();
                                            if (hdfVar3 == null || hdfVar3.a == null) {
                                                throw new au3("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = hdfVar3.a;
                                            new jv7(null);
                                            synchronized (du3.class) {
                                                try {
                                                    z = g >= 2;
                                                } finally {
                                                }
                                            }
                                            if (z) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                Z2 = tjfVar.a0(new jv7(applicationContext2), str, i3, new jv7(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                Z2 = tjfVar.Z(new jv7(applicationContext2), str, i3, new jv7(cursor2));
                                            }
                                            Context context2 = (Context) jv7.U(Z2);
                                            if (context2 == null) {
                                                throw new au3("Failed to get module context");
                                            }
                                            du3Var = new du3(context2);
                                        } else {
                                            StringBuilder sb5 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                            sb5.append("Selected remote version of ");
                                            sb5.append(str);
                                            sb5.append(", version >= ");
                                            sb5.append(i3);
                                            Log.i("DynamiteModule", sb5.toString());
                                            vhf h2 = h(context);
                                            if (h2 == null) {
                                                throw new au3("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel P = h2.P(h2.R(), 6);
                                            int readInt = P.readInt();
                                            P.recycle();
                                            if (readInt >= 3) {
                                                hdf hdfVar4 = (hdf) threadLocal.get();
                                                if (hdfVar4 == null) {
                                                    throw new au3("No cached result cursor holder");
                                                }
                                                Z = h2.c0(new jv7(context), str, i3, new jv7(hdfVar4.a));
                                            } else if (readInt == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                Z = h2.a0(new jv7(context), str, i3);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                Z = h2.Z(new jv7(context), str, i3);
                                            }
                                            Object U = jv7.U(Z);
                                            if (U == null) {
                                                throw new au3("Failed to load remote module.");
                                            }
                                            du3Var = new du3((Context) U);
                                        }
                                        return du3Var;
                                    } catch (Throwable th) {
                                        th = th;
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (RemoteException e4) {
                            e = e4;
                            throw new au3("Failed to load remote module.", e);
                        } catch (au3 e5) {
                            throw e5;
                        } catch (Throwable th3) {
                            th = th3;
                            throw new au3("Failed to load remote module.", th);
                        }
                    } catch (RemoteException e6) {
                        e = e6;
                        throw new au3("Failed to load remote module.", e);
                    } catch (au3 e7) {
                        throw e7;
                    } catch (Throwable th4) {
                        th = th4;
                        throw new au3("Failed to load remote module.", th);
                    }
                }
            }
            int i7 = a.a;
            int i8 = a.b;
            StringBuilder sb6 = new StringBuilder(str.length() + 46 + String.valueOf(i7).length() + 23 + String.valueOf(i8).length() + 1);
            sb6.append("No acceptable module ");
            sb6.append(str);
            sb6.append(" found. Local version is ");
            sb6.append(i7);
            sb6.append(" and remote version is ");
            sb6.append(i8);
            sb6.append(".");
            throw new au3(sb6.toString());
        } finally {
            ba4 ba4Var = j;
            if (longValue == 0) {
                ba4Var.remove();
            } else {
                ba4Var.set(l2);
            }
            Cursor cursor3 = hdfVar2.a;
            if (cursor3 != null) {
                cursor3.close();
            }
            i.set(hdfVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x017a, code lost:
    
        if (r4 == false) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(Context context, String str, boolean z) {
        Field declaredField;
        Throwable th;
        RemoteException remoteException;
        int readInt;
        Cursor cursor;
        try {
            synchronized (du3.class) {
                Boolean bool = d;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String obj = e2.toString();
                        StringBuilder sb = new StringBuilder(obj.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(obj);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                    synchronized (declaredField.getDeclaringClass()) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader == ClassLoader.getSystemClassLoader()) {
                            bool = Boolean.FALSE;
                        } else if (classLoader != null) {
                            try {
                                g(classLoader);
                            } catch (au3 unused) {
                            }
                            bool = Boolean.TRUE;
                        } else {
                            if (!e(context)) {
                                return 0;
                            }
                            if (!f) {
                                Boolean bool2 = Boolean.TRUE;
                                if (!bool2.equals(null)) {
                                    try {
                                        int f2 = f(context, str, z, true);
                                        String str2 = e;
                                        if (str2 == null || str2.isEmpty()) {
                                            return f2;
                                        }
                                        ClassLoader a = nld.a();
                                        if (a == null) {
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                zt3.b();
                                                String str3 = e;
                                                x1f.h(str3);
                                                a = zt3.a(ClassLoader.getSystemClassLoader(), str3);
                                            } else {
                                                String str4 = e;
                                                x1f.h(str4);
                                                a = new zxd(str4, ClassLoader.getSystemClassLoader());
                                            }
                                        }
                                        g(a);
                                        declaredField.set(null, a);
                                        d = bool2;
                                        return f2;
                                    } catch (au3 unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        }
                        d = bool;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return f(context, str, z, false);
                    } catch (au3 e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                vhf h2 = h(context);
                try {
                    if (h2 == null) {
                        return 0;
                    }
                    try {
                        Parcel P = h2.P(h2.R(), 6);
                        int readInt2 = P.readInt();
                        P.recycle();
                        if (readInt2 >= 3) {
                            ThreadLocal threadLocal = i;
                            hdf hdfVar = (hdf) threadLocal.get();
                            if (hdfVar != null && (cursor = hdfVar.a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) jv7.U(h2.b0(new jv7(context), str, z, ((Long) j.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        readInt = cursor3.getInt(0);
                                        if (readInt > 0) {
                                            hdf hdfVar2 = (hdf) threadLocal.get();
                                            if (hdfVar2 == null || hdfVar2.a != null) {
                                                z2 = false;
                                            } else {
                                                hdfVar2.a = cursor3;
                                            }
                                        }
                                        cursor2 = cursor3;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e4) {
                                    remoteException = e4;
                                    cursor2 = cursor3;
                                    String message2 = remoteException.getMessage();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb3.append("Failed to retrieve remote module version: ");
                                    sb3.append(message2);
                                    Log.w("DynamiteModule", sb3.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (readInt2 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            jv7 jv7Var = new jv7(context);
                            Parcel R = h2.R();
                            wqd.b(R, jv7Var);
                            R.writeString(str);
                            R.writeInt(z ? 1 : 0);
                            Parcel P2 = h2.P(R, 5);
                            readInt = P2.readInt();
                            P2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            jv7 jv7Var2 = new jv7(context);
                            Parcel R2 = h2.R();
                            wqd.b(R2, jv7Var2);
                            R2.writeString(str);
                            R2.writeInt(z ? 1 : 0);
                            Parcel P3 = h2.P(R2, 3);
                            readInt = P3.readInt();
                            P3.recycle();
                        }
                        return readInt;
                    } catch (RemoteException e5) {
                        remoteException = e5;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } finally {
        }
    }

    public static boolean e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(h)) {
            return true;
        }
        boolean z = false;
        if (h == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? TLObject.FLAG_28 : 0);
            if (y25.b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z = true;
            }
            h = Boolean.valueOf(z);
            if (z && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & or7.M1) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x012e, code lost:
    
        if (r6 == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(Context context, String str, boolean z, boolean z2) {
        Throwable th;
        Exception exc;
        MatrixCursor matrixCursor;
        boolean z3;
        Cursor query;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri build = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) j.get()).longValue())).build();
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
                boolean z5 = false;
                if (acquireUnstableContentProviderClient != null) {
                    try {
                        query = acquireUnstableContentProviderClient.query(build, null, null, null, null);
                    } catch (RemoteException unused) {
                    } catch (Throwable th2) {
                        acquireUnstableContentProviderClient.release();
                        throw th2;
                    }
                    if (query != null) {
                        try {
                            int count = query.getCount();
                            int columnCount = query.getColumnCount();
                            matrixCursor = new MatrixCursor(query.getColumnNames(), count);
                            for (int i2 = 0; i2 < count; i2++) {
                                if (!query.moveToPosition(i2)) {
                                    throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                }
                                Object[] objArr = new Object[columnCount];
                                for (int i3 = 0; i3 < columnCount; i3++) {
                                    int type = query.getType(i3);
                                    if (type == 0) {
                                        objArr[i3] = null;
                                    } else if (type == 1) {
                                        objArr[i3] = Long.valueOf(query.getLong(i3));
                                    } else if (type == 2) {
                                        objArr[i3] = Double.valueOf(query.getDouble(i3));
                                    } else if (type == 3) {
                                        objArr[i3] = query.getString(i3);
                                    } else {
                                        if (type != 4) {
                                            throw new RemoteException("Unknown column type");
                                        }
                                        objArr[i3] = query.getBlob(i3);
                                    }
                                }
                                matrixCursor.addRow(objArr);
                            }
                            query.close();
                            acquireUnstableContentProviderClient.release();
                            if (matrixCursor != null) {
                                try {
                                    if (matrixCursor.moveToFirst()) {
                                        int i4 = matrixCursor.getInt(0);
                                        if (i4 > 0) {
                                            synchronized (du3.class) {
                                                e = matrixCursor.getString(2);
                                                int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                                if (columnIndex >= 0) {
                                                    g = matrixCursor.getInt(columnIndex);
                                                }
                                                int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                                if (columnIndex2 >= 0) {
                                                    z3 = matrixCursor.getInt(columnIndex2) != 0;
                                                    f = z3;
                                                } else {
                                                    z3 = false;
                                                }
                                            }
                                            hdf hdfVar = (hdf) i.get();
                                            if (hdfVar == null || hdfVar.a != null) {
                                                z4 = false;
                                            } else {
                                                hdfVar.a = matrixCursor;
                                            }
                                            z5 = z3;
                                        }
                                        matrixCursor2 = matrixCursor;
                                        if (z2 && z5) {
                                            throw new au3("forcing fallback to container DynamiteLoader impl");
                                        }
                                        if (matrixCursor2 != null) {
                                            matrixCursor2.close();
                                        }
                                        return i4;
                                    }
                                } catch (Exception e2) {
                                    exc = e2;
                                    if (exc instanceof au3) {
                                        throw exc;
                                    }
                                    String message = exc.getMessage();
                                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                                    sb.append("V2 version check failed: ");
                                    sb.append(message);
                                    throw new au3(sb.toString(), exc);
                                } catch (Throwable th3) {
                                    th = th3;
                                    matrixCursor2 = matrixCursor;
                                    if (matrixCursor2 == null) {
                                        throw th;
                                    }
                                    matrixCursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            throw new au3("Failed to connect to dynamite module ContentResolver.");
                        } finally {
                        }
                    }
                    acquireUnstableContentProviderClient.release();
                }
                matrixCursor = null;
                if (matrixCursor != null) {
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new au3("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e3) {
                exc = e3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void g(ClassLoader classLoader) {
        try {
            tjf tjfVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                tjfVar = queryLocalInterface instanceof tjf ? (tjf) queryLocalInterface : new tjf(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", (byte) 4);
            }
            m = tjfVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new au3("Failed to instantiate dynamite loader", e2);
        }
    }

    public static vhf h(Context context) {
        vhf vhfVar;
        synchronized (du3.class) {
            vhf vhfVar2 = l;
            if (vhfVar2 != null) {
                return vhfVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    vhfVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    vhfVar = queryLocalInterface instanceof vhf ? (vhf) queryLocalInterface : new vhf(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", (byte) 4);
                }
                if (vhfVar != null) {
                    l = vhfVar;
                    return vhfVar;
                }
            } catch (Exception e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public final IBinder b(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new au3("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
