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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jy3 {
    public static Boolean d = null;
    public static String e = null;
    public static boolean f = false;
    public static int g = -1;
    public static Boolean h;
    public static mxf l;
    public static lzf m;
    public final Context a;
    public static final ThreadLocal i = new ThreadLocal();
    public static final gf4 j = new gf4((byte) 4);
    public static final avd k = new avd();
    public static final ymd b = new ymd();
    public static final ntd c = new ntd(4);

    public jy3(Context context) {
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
            if (ghf.a(declaredField.get(null), str)) {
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
    /* JADX WARN: Type inference failed for: r30v0, types: [iy3] */
    /* JADX WARN: Type inference failed for: r7v1, types: [gf4, java.lang.ThreadLocal] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static jy3 c(Context context, iy3 iy3Var, String str) {
        int i2;
        jy3 jy3Var;
        int i3;
        ew5 Z;
        lzf lzfVar;
        boolean z;
        ew5 Z2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new gy3("null application Context");
        }
        ThreadLocal threadLocal = i;
        ysf ysfVar = (ysf) threadLocal.get();
        ysf ysfVar2 = new ysf();
        threadLocal.set(ysfVar2);
        ?? r7 = j;
        Long l2 = (Long) r7.get();
        long longValue = l2.longValue();
        try {
            r7.set(Long.valueOf(SystemClock.uptimeMillis()));
            le0 a = iy3Var.a(context, str, k);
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
                        jy3 jy3Var2 = new jy3(applicationContext);
                        if (longValue == 0) {
                            r7.remove();
                        } else {
                            r7.set(l2);
                        }
                        Cursor cursor = ysfVar2.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(ysfVar);
                        return jy3Var2;
                    }
                    if (i6 != 1) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb2.append("VersionPolicy returned invalid code:");
                        sb2.append(i6);
                        throw new gy3(sb2.toString());
                    }
                    try {
                        try {
                            i3 = a.b;
                        } catch (gy3 e2) {
                            e = e2;
                            String message = e.getMessage();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 30);
                            sb3.append("Failed to load remote module: ");
                            sb3.append(message);
                            Log.w("DynamiteModule", sb3.toString());
                            i2 = a.a;
                            if (i2 != 0 || iy3Var.a(r7, str, new z40(i2)).c != -1) {
                                throw new gy3("Remote load failed. No local fallback found.", e);
                            }
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            jy3Var = new jy3(applicationContext);
                            return jy3Var;
                        }
                    } catch (gy3 e3) {
                        e = e3;
                        r7 = context;
                        String message2 = e.getMessage();
                        StringBuilder sb32 = new StringBuilder(String.valueOf(message2).length() + 30);
                        sb32.append("Failed to load remote module: ");
                        sb32.append(message2);
                        Log.w("DynamiteModule", sb32.toString());
                        i2 = a.a;
                        if (i2 != 0) {
                        }
                        throw new gy3("Remote load failed. No local fallback found.", e);
                    }
                    try {
                        try {
                            try {
                                synchronized (jy3.class) {
                                    try {
                                        if (!e(context)) {
                                            throw new gy3("Remote loading disabled");
                                        }
                                        Boolean bool = d;
                                        if (bool == null) {
                                            throw new gy3("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                            sb4.append("Selected remote version of ");
                                            sb4.append(str);
                                            sb4.append(", version >= ");
                                            sb4.append(i3);
                                            Log.i("DynamiteModule", sb4.toString());
                                            synchronized (jy3.class) {
                                                try {
                                                    lzfVar = m;
                                                } finally {
                                                }
                                            }
                                            if (lzfVar == null) {
                                                throw new gy3("DynamiteLoaderV2 was not cached.");
                                            }
                                            ysf ysfVar3 = (ysf) threadLocal.get();
                                            if (ysfVar3 == null || ysfVar3.a == null) {
                                                throw new gy3("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = ysfVar3.a;
                                            new l58(null);
                                            synchronized (jy3.class) {
                                                try {
                                                    z = g >= 2;
                                                } finally {
                                                }
                                            }
                                            if (z) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                Z2 = lzfVar.a0(new l58(applicationContext2), str, i3, new l58(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                Z2 = lzfVar.Z(new l58(applicationContext2), str, i3, new l58(cursor2));
                                            }
                                            Context context2 = (Context) l58.U(Z2);
                                            if (context2 == null) {
                                                throw new gy3("Failed to get module context");
                                            }
                                            jy3Var = new jy3(context2);
                                        } else {
                                            StringBuilder sb5 = new StringBuilder(str.length() + 40 + String.valueOf(i3).length());
                                            sb5.append("Selected remote version of ");
                                            sb5.append(str);
                                            sb5.append(", version >= ");
                                            sb5.append(i3);
                                            Log.i("DynamiteModule", sb5.toString());
                                            mxf h2 = h(context);
                                            if (h2 == null) {
                                                throw new gy3("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel P = h2.P(h2.R(), 6);
                                            int readInt = P.readInt();
                                            P.recycle();
                                            if (readInt >= 3) {
                                                ysf ysfVar4 = (ysf) threadLocal.get();
                                                if (ysfVar4 == null) {
                                                    throw new gy3("No cached result cursor holder");
                                                }
                                                Z = h2.c0(new l58(context), str, i3, new l58(ysfVar4.a));
                                            } else if (readInt == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                Z = h2.a0(new l58(context), str, i3);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                Z = h2.Z(new l58(context), str, i3);
                                            }
                                            Object U = l58.U(Z);
                                            if (U == null) {
                                                throw new gy3("Failed to load remote module.");
                                            }
                                            jy3Var = new jy3((Context) U);
                                        }
                                        return jy3Var;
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
                            throw new gy3("Failed to load remote module.", e);
                        } catch (gy3 e5) {
                            throw e5;
                        } catch (Throwable th3) {
                            th = th3;
                            throw new gy3("Failed to load remote module.", th);
                        }
                    } catch (RemoteException e6) {
                        e = e6;
                        throw new gy3("Failed to load remote module.", e);
                    } catch (gy3 e7) {
                        throw e7;
                    } catch (Throwable th4) {
                        th = th4;
                        throw new gy3("Failed to load remote module.", th);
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
            throw new gy3(sb6.toString());
        } finally {
            gf4 gf4Var = j;
            if (longValue == 0) {
                gf4Var.remove();
            } else {
                gf4Var.set(l2);
            }
            Cursor cursor3 = ysfVar2.a;
            if (cursor3 != null) {
                cursor3.close();
            }
            i.set(ysfVar);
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
            synchronized (jy3.class) {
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
                            } catch (gy3 unused) {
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
                                        ClassLoader n = h1e.n();
                                        if (n == null) {
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                fy3.b();
                                                String str3 = e;
                                                mif.h(str3);
                                                n = fy3.a(ClassLoader.getSystemClassLoader(), str3);
                                            } else {
                                                String str4 = e;
                                                mif.h(str4);
                                                n = new pde(str4, ClassLoader.getSystemClassLoader());
                                            }
                                        }
                                        g(n);
                                        declaredField.set(null, n);
                                        d = bool2;
                                        return f2;
                                    } catch (gy3 unused2) {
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
                    } catch (gy3 e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                mxf h2 = h(context);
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
                            ysf ysfVar = (ysf) threadLocal.get();
                            if (ysfVar != null && (cursor = ysfVar.a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) l58.U(h2.b0(new l58(context), str, z, ((Long) j.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        readInt = cursor3.getInt(0);
                                        if (readInt > 0) {
                                            ysf ysfVar2 = (ysf) threadLocal.get();
                                            if (ysfVar2 == null || ysfVar2.a != null) {
                                                z2 = false;
                                            } else {
                                                ysfVar2.a = cursor3;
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
                            l58 l58Var = new l58(context);
                            Parcel R = h2.R();
                            o6e.b(R, l58Var);
                            R.writeString(str);
                            R.writeInt(z ? 1 : 0);
                            Parcel P2 = h2.P(R, 5);
                            readInt = P2.readInt();
                            P2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            l58 l58Var2 = new l58(context);
                            Parcel R2 = h2.R();
                            o6e.b(R2, l58Var2);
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
            if (va5.b.c(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z = true;
            }
            h = Boolean.valueOf(z);
            if (z && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & v18.M1) == 0) {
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
                                            synchronized (jy3.class) {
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
                                            ysf ysfVar = (ysf) i.get();
                                            if (ysfVar == null || ysfVar.a != null) {
                                                z4 = false;
                                            } else {
                                                ysfVar.a = matrixCursor;
                                            }
                                            z5 = z3;
                                        }
                                        matrixCursor2 = matrixCursor;
                                        if (z2 && z5) {
                                            throw new gy3("forcing fallback to container DynamiteLoader impl");
                                        }
                                        if (matrixCursor2 != null) {
                                            matrixCursor2.close();
                                        }
                                        return i4;
                                    }
                                } catch (Exception e2) {
                                    exc = e2;
                                    if (exc instanceof gy3) {
                                        throw exc;
                                    }
                                    String message = exc.getMessage();
                                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                                    sb.append("V2 version check failed: ");
                                    sb.append(message);
                                    throw new gy3(sb.toString(), exc);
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
                            throw new gy3("Failed to connect to dynamite module ContentResolver.");
                        } finally {
                        }
                    }
                    acquireUnstableContentProviderClient.release();
                }
                matrixCursor = null;
                if (matrixCursor != null) {
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new gy3("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e3) {
                exc = e3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static void g(ClassLoader classLoader) {
        try {
            lzf lzfVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                lzfVar = queryLocalInterface instanceof lzf ? (lzf) queryLocalInterface : new lzf(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", (byte) 4);
            }
            m = lzfVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new gy3("Failed to instantiate dynamite loader", e2);
        }
    }

    public static mxf h(Context context) {
        mxf mxfVar;
        synchronized (jy3.class) {
            mxf mxfVar2 = l;
            if (mxfVar2 != null) {
                return mxfVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    mxfVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    mxfVar = queryLocalInterface instanceof mxf ? (mxf) queryLocalInterface : new mxf(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", (byte) 4);
                }
                if (mxfVar != null) {
                    l = mxfVar;
                    return mxfVar;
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
            throw new gy3("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
