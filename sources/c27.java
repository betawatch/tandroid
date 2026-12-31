// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SessionsActivity;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c27 implements jv4, ul1, vf7, j2a, znf, zc8, yf9, ut9, w19, mb1, v19, ab5, eb5, kab {
    public static c27 e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public c27(gk4 gk4Var, ilf ilfVar, tj7 tj7Var, boolean z) {
        dk7 dk7Var;
        int i;
        int i2;
        this.a = (byte) 5;
        this.d = gk4Var;
        this.b = new ArrayList();
        tj7 tj7Var2 = tj7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            dk7Var = dk7.n;
            if (tj7Var2 == null) {
                break;
            }
            int i5 = tj7Var2.c;
            int i6 = i3 + tj7Var2.d;
            tj7 tj7Var3 = tj7Var2.e;
            int i7 = i4;
            dk7 dk7Var2 = tj7Var2.a;
            boolean z2 = (dk7Var2 == dk7.h && tj7Var3 == null && i5 != 0) || !(tj7Var3 == null || i5 == tj7Var3.c);
            i = z2 ? 1 : i7;
            if (tj7Var3 == null || tj7Var3.a != dk7Var2 || z2) {
                ((ArrayList) this.b).add(0, new uj7(this, dk7Var2, tj7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z2) {
                ((ArrayList) this.b).add(0, new uj7(this, dk7Var, tj7Var2.b, tj7Var2.c, 0));
            }
            i4 = i;
            tj7Var2 = tj7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z3 = gk4Var.b;
        x54 x54Var = (x54) gk4Var.e;
        if (z3) {
            uj7 uj7Var = (uj7) ((ArrayList) this.b).get(0);
            if (uj7Var != null && uj7Var.a != dk7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new uj7(this, dk7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((uj7) ((ArrayList) this.b).get(0)).a == dk7Var ? 1 : 0, new uj7(this, dk7.s, 0, 0, 0));
        }
        if (z) {
            this.c = ilfVar;
            return;
        }
        int i9 = ilfVar.a;
        int i10 = 26;
        int F = qp8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int F2 = F(ilfVar);
        while (i9 < i10 && !t44.d(F2, ilf.c(i9), x54Var)) {
            i9++;
        }
        while (i9 > i && t44.d(F2, ilf.c(i9 - 1), x54Var)) {
            i9--;
        }
        this.c = ilf.c(i9);
    }

    public static int G(z77 z77Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            z77 z77Var2 = (z77) arrayList.get(i);
            if (z77Var2 == z77Var || (z77Var2.j1() == z77Var.j1() && z77.E0(z77Var2.k) == z77.E0(z77Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean H() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public static c27 I(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new c27(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static StringBuilder J(String str) {
        StringBuilder sb;
        int i;
        byte[] I;
        int i2;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            int i3 = 0;
            boolean z = false;
            c27 c27Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.startsWith("PHOTO")) {
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            c27Var = new c27((byte) 3);
                            c27Var.c = new ArrayList();
                            c27Var.d = new ArrayList();
                        } else if (readLine.startsWith("END:VCARD") && c27Var != null) {
                            z = true;
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(i3, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        String[] strArr = indexOf >= 0 ? new String[]{readLine.substring(i3, indexOf), readLine.substring(indexOf + 1).trim()} : new String[]{readLine.trim()};
                        if (strArr.length < 2 || c27Var == null) {
                            i = i3;
                        } else if (strArr[i3].startsWith("ORG")) {
                            String[] split = strArr[i3].split(";");
                            int length = split.length;
                            int i4 = i3;
                            String str3 = null;
                            String str4 = null;
                            while (i4 < length) {
                                String[] split2 = split[i4].split("=");
                                sb = null;
                                try {
                                    if (split2.length != 2) {
                                        i2 = i3;
                                    } else {
                                        i2 = i3;
                                        if (split2[i3].equals("CHARSET")) {
                                            str4 = split2[1];
                                        } else if (split2[i2].equals("ENCODING")) {
                                            str3 = split2[1];
                                        }
                                    }
                                    i4++;
                                    i3 = i2;
                                } catch (Throwable unused) {
                                    return sb;
                                }
                            }
                            i = i3;
                            c27Var.b = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = pm.I(pm.k1((String) c27Var.b))) != null && I.length != 0) {
                                c27Var.b = new String(I, str4);
                            }
                            c27Var.b = ((String) c27Var.b).replace(';', ' ');
                        } else {
                            i = i3;
                            if (strArr[i].startsWith("TEL")) {
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) c27Var.d).add(strArr[1]);
                                }
                            } else if (strArr[i].startsWith("EMAIL")) {
                                String str5 = strArr[1];
                                if (str5.length() > 0) {
                                    ((ArrayList) c27Var.c).add(str5);
                                }
                            }
                        }
                        i3 = i;
                    }
                }
                return sb;
            }
            int i5 = i3;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            if (!z) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i6 = i5; i6 < ((ArrayList) c27Var.d).size(); i6++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) c27Var.d).get(i6);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(oc8.g().f(str6));
                }
            }
            for (int i7 = i5; i7 < ((ArrayList) c27Var.c).size(); i7++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(oc8.g().f((String) ((ArrayList) c27Var.c).get(i7)));
            }
            if (!TextUtils.isEmpty((String) c27Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) c27Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static c27 r(View view) {
        return new c27(view);
    }

    public static Object s(Task task) {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e3);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public static Object[] y(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        spe speVar = fqe.a0;
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, i + 1);
        for (int i3 = 0; i3 < length; i3++) {
            objArr2[iArr[i3]] = objArr[i3];
        }
        return objArr2;
    }

    public static c27 z(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        c27 c27Var = new c27(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) c27Var.c)) {
            ((ArrayDeque) c27Var.c).clear();
            String string = ((SharedPreferences) c27Var.b).getString("topic_operation_queue", "");
            if (TextUtils.isEmpty(string) || !string.contains(",")) {
                return c27Var;
            }
            String[] split = string.split(",", -1);
            if (split.length == 0) {
                Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
            }
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    ((ArrayDeque) c27Var.c).add(str);
                }
            }
            return c27Var;
        }
    }

    public final ColorStateList A(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (g = re.g((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : g;
    }

    public final Drawable B(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : h1h.a((Context) this.b, resourceId);
    }

    @Override // mb1
    public final void C(String str) {
        SessionsActivity sessionsActivity = (SessionsActivity) this.d;
        TLObject tLObject = (TLObject) this.b;
        byte b = 0;
        if (!(tLObject instanceof ykb)) {
            if (((jxb) this.c) != null) {
                pm.h3(new mea(this, b));
                return;
            }
            return;
        }
        ykb ykbVar = (ykb) tLObject;
        if (ykbVar.password_pending) {
            sessionsActivity.e.add(0, ykbVar);
            sessionsActivity.Y = 4;
            sessionsActivity.w0(false);
        } else {
            sessionsActivity.d.add(0, ykbVar);
        }
        sessionsActivity.y0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, (TLObject) this.b, 11);
    }

    public final Drawable D(int i) {
        int resourceId;
        Drawable f;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        tq a = tq.a();
        Context context = (Context) this.b;
        synchronized (a) {
            f = a.a.f(resourceId, context, true);
        }
        return f;
    }

    public final Typeface E(int i, int i2, wr wrVar) {
        wr wrVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.d;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.d = typedValue;
            }
            Context context = (Context) this.b;
            ThreadLocal threadLocal = fi9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String charSequence2 = charSequence.toString();
                if (!charSequence2.startsWith("res/")) {
                    wrVar.f();
                    return null;
                }
                int i3 = typedValue.assetCookie;
                lm6 lm6Var = qef.b;
                Typeface typeface = (Typeface) lm6Var.a(qef.b(resources, resourceId, charSequence2, i3, i2));
                byte b = 28;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new e49(wrVar, typeface, b));
                    return typeface;
                }
                try {
                    if (!charSequence2.toLowerCase().endsWith(".xml")) {
                        wrVar2 = wrVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = qef.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                lm6Var.b(qef.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new e49(wrVar2, d, b));
                            } else {
                                wrVar2.f();
                            }
                            return d;
                        } catch (IOException e2) {
                            e = e2;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            wrVar2.f();
                            return null;
                        } catch (XmlPullParserException e3) {
                            e = e3;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            wrVar2.f();
                            return null;
                        }
                    }
                    hq4 a = wxh.a(resources.getXml(resourceId), resources);
                    if (a != null) {
                        try {
                            return qef.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, wrVar);
                        } catch (IOException e4) {
                            e = e4;
                            wrVar2 = wrVar;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            wrVar2.f();
                            return null;
                        } catch (XmlPullParserException e5) {
                            e = e5;
                            wrVar2 = wrVar;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            wrVar2.f();
                            return null;
                        }
                    }
                    try {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        wrVar.f();
                        return null;
                    } catch (IOException e6) {
                        iOException = e6;
                        wrVar2 = wrVar;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                        wrVar2.f();
                        return null;
                    } catch (XmlPullParserException e7) {
                        xmlPullParserException = e7;
                        wrVar2 = wrVar;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                        wrVar2.f();
                        return null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    wrVar2 = wrVar;
                } catch (XmlPullParserException e9) {
                    e = e9;
                    wrVar2 = wrVar;
                }
            }
        }
        return null;
    }

    public final int F(ilf ilfVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            uj7 uj7Var = (uj7) obj;
            int i3 = uj7Var.d;
            dk7 dk7Var = uj7Var.a;
            int a = dk7Var.a(ilfVar);
            int i4 = a + 4;
            int ordinal = dk7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += uj7Var.a() << 3;
                } else if (ordinal == 5) {
                    i4 = a + 12;
                } else if (ordinal == 6) {
                    i4 += i3 * 13;
                }
            } else {
                int i5 = ((i3 / 3) * 10) + i4;
                int i6 = i3 % 3;
                i4 = i5 + (i6 != 1 ? i6 == 2 ? 7 : 0 : 4);
            }
            i += i4;
        }
        return i;
    }

    @Override // ab5
    public final void G1(db5 db5Var) {
        int i;
        o12 o12Var = (o12) this.c;
        vja vjaVar = (vja) this.b;
        vb9 adapter = vjaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = vjaVar.h.getPaddingBottom();
        db5Var.j = false;
        db5Var.k = false;
        db5Var.l = i;
        db5Var.m = 0;
        db5Var.n = paddingBottom;
        int width = vjaVar.h.getWidth();
        for (int i2 : (int[]) db5Var.c.clone()) {
            int f0 = tla.f0(i2);
            o12Var.b(width, f0, i2, f0);
            int i3 = o12Var.c;
            int i4 = vjaVar.h.getAdapter() instanceof rla ? (int) (i3 * 1.25f) : i3;
            int i5 = o12Var.b;
            int i6 = o12Var.d;
            int i7 = o12Var.c;
            int i8 = o12Var.a;
            db5Var.p(i2, i3, i4, i5, i6, vp1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    public final String K() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    /* JADX WARN: Finally extract failed */
    public final void L(String str, String str2, String str3, String str4) {
        rk4 rk4Var = (rk4) this.c;
        if (str2 == null || str3 == null) {
            qf6.o("FIS auth token or FIS ID is empty");
            return;
        }
        rk4Var.a();
        gl4 gl4Var = rk4Var.c;
        String str5 = gl4Var.h;
        rk4Var.a();
        String str6 = gl4Var.a;
        if (str5 == null) {
            qf6.o("Project ID or API Key is missing");
            return;
        }
        URL url = new URL(zo6.q(str, ":", str4, loa.o("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
        if (H()) {
            StringBuilder o = loa.o("Topic ", str4, " for: ", str, " with url: ");
            o.append(url);
            Log.d("FirebaseMessaging", o.toString());
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("x-goog-api-key", str6);
        httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
        httpURLConnection.setDoOutput(false);
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused) {
                }
                try {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                } catch (IOException unused2) {
                }
                httpURLConnection.disconnect();
                if (responseCode >= 200 && responseCode < 300) {
                    if (H()) {
                        Log.d("FirebaseMessaging", c50.j("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (H()) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    qf6.o(zo6.p("Topic ", str4, " failed: ", responseMessage));
                    return;
                }
                if (responseCode >= 500) {
                    qf6.o("INTERNAL_SERVER_ERROR");
                    return;
                }
                throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
            } catch (IOException e2) {
                throw new IOException("SERVICE_NOT_AVAILABLE", e2);
            }
        } catch (Throwable th) {
            try {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                if (inputStream2 != null) {
                    inputStream2.close();
                }
            } catch (IOException unused3) {
            }
            try {
                InputStream errorStream2 = httpURLConnection.getErrorStream();
                if (errorStream2 != null) {
                    errorStream2.close();
                }
            } catch (IOException unused4) {
            }
            httpURLConnection.disconnect();
            throw th;
        }
    }

    public final void M(ri9 ri9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(ri9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) ri9Var, (ri9) serializable);
    }

    public final void N() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean O(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new d5a(this, (byte) 25));
            }
        }
        return remove;
    }

    @Override // mb1
    public final String O0() {
        return null;
    }

    @Override // ab5
    public final float W1() {
        return ((vja) this.b).h.getPaddingTop();
    }

    @Override // vf7
    public final void a() {
        ((uq1) this.b).c(false);
        ((e) this.c).presentFragment(new wu1((Bundle) this.d));
    }

    @Override // mb1
    public final boolean a0(String str, fb1 fb1Var) {
        this.b = null;
        this.c = null;
        pm.i3(new lea((Object) this, (Object) str, (Object) fb1Var, (byte) 1), 750L);
        return true;
    }

    @Override // ab5, eb5
    public final int b(View view) {
        if (!(view instanceof wla) || !(view.getLayoutParams() instanceof dc9)) {
            return TLObject.FLAG_31;
        }
        ((vja) this.b).h.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    @Override // j2a
    public final void c(h48 h48Var) {
        long d;
        ((yze) this.c).getClass();
        String str = pjf.a;
        yze yzeVar = (yze) this.c;
        synchronized (yzeVar) {
            long j = yzeVar.c;
            d = j != -9223372036854775807L ? j + yzeVar.b : yzeVar.d();
        }
        long e2 = ((yze) this.c).e();
        if (d == -9223372036854775807L || e2 == -9223372036854775807L) {
            return;
        }
        qq4 qq4Var = (qq4) this.b;
        if (e2 != qq4Var.y) {
            pq4 a = qq4Var.a();
            a.x = e2;
            qq4 qq4Var2 = new qq4(a);
            this.b = qq4Var2;
            ((m8f) this.d).g(qq4Var2);
        }
        int a2 = h48Var.a();
        ((m8f) this.d).e(a2, h48Var);
        ((m8f) this.d).a(d, 1, a2, 0, null);
    }

    @Override // ab5
    public final void c1() {
        tla tlaVar = (tla) this.d;
        vja vjaVar = (vja) this.b;
        tlaVar.I1(vjaVar, true);
        int i = wka.T;
        vjaVar.g();
        vjaVar.h.invalidate();
        j35 j35Var = tlaVar.W1;
        if (j35Var != null) {
            j35Var.g();
        }
    }

    @Override // j2a
    public final void e(yze yzeVar, y94 y94Var, mdf mdfVar) {
        this.c = yzeVar;
        mdfVar.a();
        mdfVar.b();
        m8f D1 = y94Var.D1(mdfVar.d, 5);
        this.d = D1;
        D1.g((qq4) this.b);
    }

    @Override // ab5
    public final int e2() {
        return ((vja) this.b).s.J;
    }

    @Override // yf9
    public final void f() {
        yjf yjfVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (yjfVar = (yjf) this.c) != null) {
            zArr[0] = true;
            yjfVar.a(Boolean.TRUE);
        }
        pm.i3(new h((j41) this.d, b), 200L);
    }

    @Override // ab5
    public final void f1() {
        ((vja) this.b).h.P0(true);
    }

    @Override // ab5
    public final boolean g() {
        return !((tla) this.d).a;
    }

    @Override // w19
    public final Object get() {
        switch (this.a) {
            case 16:
                return new oh2(((xt5) this.b).a, ((w19) this.c).get(), ((hsi) this.d).get(), (byte) 25);
            case 17:
            default:
                return new ocf(new uxf(), new shf(), (td3) ((hm2) this.b).get(), (yb0) ((er2) this.c).get(), (sca) ((r7g) this.d).get());
            case 18:
                return new nfa((ux2) ((v9) this.b).a, (qye) ((v19) this.c).get(), (a83) ((v19) this.d).get());
        }
    }

    @Override // vf7
    public final void h() {
        ((uq1) this.b).c(false);
        ((e) this.c).presentFragment(new wu1((Bundle) this.d));
    }

    @Override // ab5
    public final void h2(int i, boolean z) {
        tla tlaVar = (tla) this.d;
        vja vjaVar = (vja) this.b;
        if (z) {
            boolean n0 = tla.n0(vjaVar.y);
            tlaVar.f1[n0 ? 1 : 0] = i;
            if (!n0) {
                oia.C(i);
            } else if (tlaVar.Y(vjaVar.y) >= 5 || tla.A0(vjaVar.y)) {
                oia.G(i);
            }
        }
        vjaVar.h.K1();
        pm.a4(vjaVar.h);
        vjaVar.g();
        tlaVar.I1(vjaVar, true);
        vjaVar.h.invalidate();
        j35 j35Var = tlaVar.W1;
        if (j35Var != null) {
            j35Var.g();
        }
    }

    @Override // eb5
    public final int j() {
        return 0;
    }

    @Override // zc8
    public final void l(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((gba) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new pu8((Object) str, this.b, this.c, this.d, (byte) 8));
    }

    @Override // ab5
    public final void l0() {
        ((vja) this.b).h.K1();
        tla tlaVar = (tla) this.d;
        tlaVar.C();
        j35 j35Var = tlaVar.W1;
        if (j35Var != null) {
            j35Var.g();
        }
    }

    @Override // kab
    public final void m(ArrayList arrayList) {
        dof dofVar = (dof) this.d;
        if (dofVar.b == ((qab) this.c)) {
            dofVar.g = arrayList;
        }
    }

    @Override // ab5
    public final Object n(int i) {
        if (i < 0) {
            return null;
        }
        vb9 adapter = ((vja) this.b).h.getAdapter();
        if (!(adapter instanceof rla)) {
            kla klaVar = ((tla) this.d).i1[0];
            ArrayList arrayList = klaVar.a;
            int i2 = i - klaVar.m;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return null;
            }
            return arrayList.get(i2);
        }
        rla rlaVar = (rla) adapter;
        ArrayList arrayList2 = rlaVar.r;
        if (i < arrayList2.size()) {
            return arrayList2.get(i);
        }
        int size = i - arrayList2.size();
        l8b l8bVar = rlaVar.s;
        if (l8bVar == null || size >= l8bVar.i.size()) {
            return null;
        }
        return rlaVar.s.i.get(size);
    }

    @Override // ab5
    public final void n0(float f, float f2, int i, int i2) {
        vja vjaVar = (vja) this.b;
        vjaVar.s.x1(i);
        tla.L1(vjaVar, vjaVar.h.getWidth());
        vjaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        vjaVar.s.g1(i2, Math.round(f) - vjaVar.h.getPaddingTop());
    }

    @Override // jv4
    public final void o(Throwable th) {
        g27 g27Var = (g27) this.d;
        cu cuVar = g27Var.h;
        h27 h27Var = (h27) this.b;
        g27Var.i.remove(h27Var);
    }

    @Override // znf
    public final void onError(bof bofVar, Exception exc) {
        xcb xcbVar = ((ur8) this.d).R;
        if (xcbVar != null) {
            xcbVar.run();
        }
    }

    @Override // znf
    public final void onRenderedFirstFrame() {
        bbb bbbVar = (bbb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        ur8 ur8Var = (ur8) this.d;
        k20 k20Var = ur8Var.L;
        if (k20Var != null && k20Var.g) {
            int i = ur8Var.f;
            int i2 = ur8Var.h;
            k20Var.d = true;
            k20Var.e = i;
            k20Var.f = i2;
            tw4 tw4Var = (tw4) k20Var.c;
            if (tw4Var != null) {
                tw4Var.a(Integer.valueOf(i), Integer.valueOf(k20Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            xlf xlfVar = ur8Var.n;
            if (xlfVar != null) {
                if (k20Var == null || !k20Var.g) {
                    xlfVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new y78(this, bbbVar, (byte) 29)).start();
                    return;
                }
                return;
            }
            return;
        }
        ur8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = ur8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (bbbVar.M0 == ur8Var.a) {
                bbbVar.M0 = null;
            }
            ur8Var.a = null;
            ur8Var.invalidate();
        }
    }

    @Override // znf
    public final void onStateChanged(boolean z, int i) {
        ur8 ur8Var = (ur8) this.d;
        bof bofVar = ur8Var.e;
        if (bofVar == null) {
            return;
        }
        boolean c0 = bofVar.c0();
        tr8 tr8Var = ur8Var.O;
        if (c0) {
            pm.h3(tr8Var);
        } else {
            pm.r(tr8Var);
        }
    }

    @Override // jv4
    public final void onSuccess(Object obj) {
        j07 j07Var = (j07) obj;
        List list = (List) ((g27) this.d).i.remove((h27) this.b);
        if (((g27) this.d).j.i() || j07Var == null) {
            return;
        }
        oh2 oh2Var = ((g27) this.d).g;
        l07 l07Var = (l07) this.c;
        oh2Var.f(l07Var.a, l07Var, j07Var.a, j07Var.b);
        n17 n17Var = ((g27) this.d).j;
        l07 l07Var2 = (l07) this.c;
        if (!n17Var.x || !n17.j(l07Var2)) {
            n17Var.e.getClass();
        }
        g27 g27Var = (g27) this.d;
        c1 c1Var = g27Var.m;
        l07 l07Var3 = (l07) this.c;
        long j = g27Var.t;
        c1Var.removeMessages(1001, l07Var3);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, l07Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((f27) it.next()).a((l07) this.c);
                } catch (RemoteException e2) {
                    log.h("MediaSessionLegacyStub", "Exception in " + ((l07) this.c), e2);
                }
            }
        }
    }

    @Override // znf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // znf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((ur8) this.d).h();
    }

    @Override // znf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ur8 ur8Var = (ur8) this.d;
        bbb bbbVar = (bbb) this.b;
        if (bbbVar != null) {
            abb V = ur8Var.e.V(bbbVar.d1);
            bbbVar.d1 = V;
            xlf xlfVar = ur8Var.n;
            if (xlfVar != null) {
                xlfVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        ur8Var.f = i4;
        int i5 = (int) (i2 * f);
        ur8Var.h = i5;
        if (bbbVar != null && (bbbVar.k0 != i4 || bbbVar.l0 != i5)) {
            bbbVar.k0 = i4;
            bbbVar.l0 = i5;
            bbbVar.z();
        }
        ur8Var.a();
        xlf xlfVar2 = ur8Var.n;
        if (xlfVar2 != null) {
            int i6 = ur8Var.f;
            int i7 = ur8Var.h;
            xlfVar2.d = i6;
            xlfVar2.e = i7;
            ci4 ci4Var = xlfVar2.b;
            if (ci4Var != null) {
                ci4Var.postRunnable(new zh4(ci4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override // kab
    public final void p(long j, long j2, boolean z) {
        ((id1) this.b).f(j, j2, z);
    }

    @Override // kab
    public final void q() {
        dof dofVar = (dof) this.d;
        if (dofVar.b != ((qab) this.c)) {
            return;
        }
        dofVar.m();
        dofVar.a.a();
    }

    @Override // eb5
    public final int t() {
        return pm.M(18.0f);
    }

    @Override // ab5
    public final boolean t0(float f) {
        int i;
        int i2;
        vja vjaVar = (vja) this.b;
        tla tlaVar = (tla) this.d;
        if (vjaVar != tlaVar.b0[0] || !tla.s0(vjaVar) || ((i = vjaVar.y) != 0 && !tla.n0(i))) {
            return false;
        }
        if ((!tlaVar.d1 || !tla.n0(vjaVar.y)) && !tlaVar.Z0 && !tlaVar.r0() && !tlaVar.u0() && !vjaVar.h.getFastScroll().n && f >= vjaVar.h.getPaddingTop() - tla.f0(vjaVar.s.J)) {
            vb9 adapter = vjaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.q0().W0()) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 5:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                uj7 uj7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    uj7 uj7Var2 = (uj7) obj;
                    if (uj7Var != null) {
                        sb.append(",");
                    }
                    sb.append(uj7Var2.toString());
                    uj7Var = uj7Var2;
                }
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                oj3 oj3Var = (oj3) this.c;
                String str = "";
                while (true) {
                    oj3Var = (oj3) oj3Var.c;
                    if (oj3Var == null) {
                        sb2.append('}');
                        return sb2.toString();
                    }
                    Object obj2 = oj3Var.b;
                    sb2.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    str = ", ";
                }
                break;
            case 12:
                return (String) this.b;
            default:
                return super.toString();
        }
    }

    @Override // ut9
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    @Override // eb5
    public final void v(Canvas canvas, View view, long j) {
        ((vja) this.b).h.drawChild(canvas, view, j);
    }

    @Override // ut9
    public final void w(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    public final String x(int i, long j, long j2, String str) {
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.c;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.b;
            if (i2 >= size) {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
            sb.append((String) arrayList3.get(i2));
            if (((Integer) arrayList2.get(i2)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList2.get(i2)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Integer.valueOf(i)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j2)));
            }
            i2++;
        }
    }

    @Override // ab5
    public final int x1(Object obj) {
        l8b l8bVar;
        kla[] klaVarArr = ((tla) this.d).i1;
        vb9 adapter = ((vja) this.b).h.getAdapter();
        if (!(adapter instanceof rla)) {
            if (!(obj instanceof z77)) {
                return TLObject.FLAG_31;
            }
            int G = G((z77) obj, klaVarArr[0].a);
            return G >= 0 ? klaVarArr[0].m + G : TLObject.FLAG_31;
        }
        rla rlaVar = (rla) adapter;
        ArrayList arrayList = rlaVar.r;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof z77) || (l8bVar = rlaVar.s) == null) {
            return TLObject.FLAG_31;
        }
        int G2 = G((z77) obj, l8bVar.i);
        return G2 >= 0 ? arrayList.size() + G2 : TLObject.FLAG_31;
    }

    @Override // ab5
    public final void T() {
    }

    @Override // yf9
    public final void i() {
    }

    @Override // yf9
    public final void k() {
    }

    @Override // mb1
    public final void onDismiss() {
    }

    @Override // zc8
    public final void z1() {
    }

    @Override // mb1
    public final void D1(sl7 sl7Var) {
    }

    @Override // znf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // znf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // znf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    public /* synthetic */ c27(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public c27(String str, Boolean bool, be1 be1Var, String str2) {
        this.a = (byte) 23;
        this.b = str;
        this.c = str2;
        this.d = be1Var;
    }

    public c27(View view) {
        this.a = (byte) 28;
        this.d = view;
        mlf mlfVar = new mlf(this, view);
        this.b = mlfVar;
        view.addOnLayoutChangeListener(mlfVar);
    }

    public c27(String str, si9[] si9VarArr) {
        this.a = (byte) 12;
        System.currentTimeMillis();
        this.b = str;
        this.c = si9VarArr;
        this.d = null;
    }

    public c27(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 20;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public c27(Runnable runnable) {
        this.a = (byte) 1;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public c27(Context context, TypedArray typedArray) {
        this.a = (byte) 22;
        this.b = context;
        this.c = typedArray;
    }

    public c27(Context context, LocationManager locationManager) {
        this.a = (byte) 26;
        this.d = new thb();
        this.b = context;
        this.c = locationManager;
    }

    public c27(rk4 rk4Var, FirebaseMessaging firebaseMessaging, al4 al4Var) {
        this.a = (byte) 24;
        this.b = al4Var;
        this.c = rk4Var;
        this.d = firebaseMessaging;
    }

    public c27(String str, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                pq4 pq4Var = new pq4();
                pq4Var.r = rj7.n("video/mp2t");
                pq4Var.s = rj7.n(str);
                this.b = new qq4(pq4Var);
                break;
            default:
                oj3 oj3Var = new oj3((byte) 22, false);
                this.c = oj3Var;
                this.d = oj3Var;
                this.b = str;
                break;
        }
    }

    public c27(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
        }
    }

    public /* synthetic */ c27(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public c27(g27 g27Var, h27 h27Var, e27 e27Var, l07 l07Var) {
        this.a = (byte) 0;
        this.d = g27Var;
        this.b = h27Var;
        this.c = l07Var;
    }

    public c27(SessionsActivity sessionsActivity) {
        this.a = (byte) 17;
        this.d = sessionsActivity;
        this.b = null;
        this.c = null;
    }

    public c27(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 21;
        int length = objArr.length;
        int[] iArr = new int[length];
        HashMap hashMap = new HashMap();
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Integer num = (Integer) hashMap.get(obj);
            if (num == null) {
                num = Integer.valueOf(hashMap.size());
                hashMap.put(obj, num);
            }
            iArr[i] = num.intValue();
        }
        this.b = iArr;
        this.c = y(objArr, iArr);
        this.d = y(objArr2, iArr);
    }

    public c27(tla tlaVar, vja vjaVar) {
        this.a = (byte) 19;
        this.d = tlaVar;
        this.c = new o12();
        this.b = vjaVar;
    }

    @Override // eb5
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
