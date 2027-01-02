// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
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
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lu6 implements pt4, nl1, gd7, zx9, ynf, ed2, ia8, fc9, yg8, lp9, ny8, gb1, my8, e95, i95 {
    public static lu6 e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public lu6(mi4 mi4Var, hlf hlfVar, eh7 eh7Var, boolean z) {
        oh7 oh7Var;
        int i;
        int i2;
        this.a = (byte) 6;
        this.d = mi4Var;
        this.b = new ArrayList();
        eh7 eh7Var2 = eh7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            oh7Var = oh7.n;
            if (eh7Var2 == null) {
                break;
            }
            int i5 = eh7Var2.c;
            int i6 = i3 + eh7Var2.d;
            eh7 eh7Var3 = eh7Var2.e;
            int i7 = i4;
            oh7 oh7Var2 = eh7Var2.a;
            boolean z2 = (oh7Var2 == oh7.h && eh7Var3 == null && i5 != 0) || !(eh7Var3 == null || i5 == eh7Var3.c);
            i = z2 ? 1 : i7;
            if (eh7Var3 == null || eh7Var3.a != oh7Var2 || z2) {
                ((ArrayList) this.b).add(0, new fh7(this, oh7Var2, eh7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z2) {
                ((ArrayList) this.b).add(0, new fh7(this, oh7Var, eh7Var2.b, eh7Var2.c, 0));
            }
            i4 = i;
            eh7Var2 = eh7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z3 = mi4Var.b;
        g44 g44Var = (g44) mi4Var.e;
        if (z3) {
            fh7 fh7Var = (fh7) ((ArrayList) this.b).get(0);
            if (fh7Var != null && fh7Var.a != oh7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new fh7(this, oh7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((fh7) ((ArrayList) this.b).get(0)).a == oh7Var ? 1 : 0, new fh7(this, oh7.s, 0, 0, 0));
        }
        if (z) {
            this.c = hlfVar;
            return;
        }
        int i9 = hlfVar.a;
        int i10 = 26;
        int F = qm8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int G0 = G0(hlfVar);
        while (i9 < i10 && !b34.d(G0, hlf.c(i9), g44Var)) {
            i9++;
        }
        while (i9 > i && b34.d(G0, hlf.c(i9 - 1), g44Var)) {
            i9--;
        }
        this.c = hlf.c(i9);
    }

    public static Object[] A0(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        xpe xpeVar = kqe.a0;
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

    public static lu6 B0(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        lu6 lu6Var = new lu6(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) lu6Var.c)) {
            ((ArrayDeque) lu6Var.c).clear();
            String string = ((SharedPreferences) lu6Var.b).getString("topic_operation_queue", "");
            if (TextUtils.isEmpty(string) || !string.contains(",")) {
                return lu6Var;
            }
            String[] split = string.split(",", -1);
            if (split.length == 0) {
                Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
            }
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    ((ArrayDeque) lu6Var.c).add(str);
                }
            }
            return lu6Var;
        }
    }

    public static int H0(n57 n57Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            n57 n57Var2 = (n57) arrayList.get(i);
            if (n57Var2 == n57Var || (n57Var2.j1() == n57Var.j1() && n57.E0(n57Var2.k) == n57.E0(n57Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean I0() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public static lu6 J0(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new lu6(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder K0(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            lu6 lu6Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            lu6Var = new lu6((byte) 4, z2);
                            lu6Var.b = new ArrayList();
                            lu6Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && lu6Var != null) {
                                z3 = true;
                            }
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(z2 ? 1 : 0, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        String[] strArr = indexOf >= 0 ? new String[]{readLine.substring(z2 ? 1 : 0, indexOf), readLine.substring(indexOf + 1).trim()} : new String[]{readLine.trim()};
                        if (strArr.length < 2 || lu6Var == null) {
                            z = z2 ? 1 : 0;
                        } else if (strArr[z2 ? 1 : 0].startsWith("ORG")) {
                            String[] split = strArr[z2 ? 1 : 0].split(";");
                            int length = split.length;
                            int i = z2 ? 1 : 0;
                            String str3 = null;
                            String str4 = null;
                            ?? r2 = z2;
                            while (i < length) {
                                String[] split2 = split[i].split("=");
                                sb = null;
                                try {
                                    if (split2.length != 2) {
                                        c = r2;
                                    } else {
                                        c = r2;
                                        if (split2[r2].equals("CHARSET")) {
                                            str4 = split2[1];
                                        } else if (split2[c].equals("ENCODING")) {
                                            str3 = split2[1];
                                        }
                                    }
                                    i++;
                                    r2 = c;
                                } catch (Throwable unused) {
                                    return sb;
                                }
                            }
                            z = r2;
                            lu6Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = pm.I(pm.k1((String) lu6Var.c))) != null && I.length != 0) {
                                lu6Var.c = new String(I, str4);
                            }
                            lu6Var.c = ((String) lu6Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) lu6Var.d).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) lu6Var.b).add(str5);
                                        z = r17;
                                    }
                                }
                            }
                        }
                        z2 = z;
                    }
                }
                return sb;
            }
            int i2 = z2 ? 1 : 0;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) lu6Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) lu6Var.d).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(x98.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) lu6Var.b).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(x98.g().f((String) ((ArrayList) lu6Var.b).get(i4)));
            }
            if (!TextUtils.isEmpty((String) lu6Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) lu6Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static Object w0(Task task) {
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

    @Override // e95
    public final void B() {
        ((ffa) this.b).h.K1();
        yga ygaVar = (yga) this.d;
        ygaVar.C();
        n15 n15Var = ygaVar.W1;
        if (n15Var != null) {
            n15Var.g();
        }
    }

    @Override // yg8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    public final ColorStateList C0(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (g = re.g((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : g;
    }

    @Override // yg8
    public final View D(LaunchActivity launchActivity) {
        return null;
    }

    public final Drawable D0(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : a1h.a((Context) this.b, resourceId);
    }

    public final Drawable E0(int i) {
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

    @Override // yg8
    public final boolean F() {
        n57 n57Var = MediaController.x().y0;
        jp9 W1 = (n57Var == null || !n57Var.u4() || n57Var.I0() == null) ? null : n57Var.W1(ip9.a(n57Var.I0().id));
        return W1 != null && MediaController.x().A(n57Var) <= W1.e + 100;
    }

    public final Typeface F0(int i, int i2, wr wrVar) {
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
            ThreadLocal threadLocal = ke9.a;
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
                hk6 hk6Var = pef.b;
                Typeface typeface = (Typeface) hk6Var.a(pef.b(resources, resourceId, charSequence2, i3, i2));
                byte b = 28;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new u09(wrVar, typeface, b));
                    return typeface;
                }
                try {
                    if (!charSequence2.toLowerCase().endsWith(".xml")) {
                        wrVar2 = wrVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = pef.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                hk6Var.b(pef.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new u09(wrVar2, d, b));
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
                    no4 a = ayh.a(resources.getXml(resourceId), resources);
                    if (a != null) {
                        try {
                            return pef.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, wrVar);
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

    public final int G0(hlf hlfVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            fh7 fh7Var = (fh7) obj;
            int i3 = fh7Var.d;
            oh7 oh7Var = fh7Var.a;
            int a = oh7Var.a(hlfVar);
            int i4 = a + 4;
            int ordinal = oh7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += fh7Var.a() << 3;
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

    @Override // yg8
    public final View H() {
        return null;
    }

    @Override // e95
    public final void I(float f, float f2, int i, int i2) {
        ffa ffaVar = (ffa) this.b;
        ffaVar.s.x1(i);
        yga.L1(ffaVar, ffaVar.h.getWidth());
        ffaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        ffaVar.s.g1(i2, Math.round(f) - ffaVar.h.getPaddingTop());
    }

    @Override // gb1
    public final void J(String str) {
        SessionsActivity sessionsActivity = (SessionsActivity) this.d;
        TLObject tLObject = (TLObject) this.b;
        byte b = 0;
        if (!(tLObject instanceof qfb)) {
            if (((bvb) this.c) != null) {
                pm.h3(new z9a(this, b));
                return;
            }
            return;
        }
        qfb qfbVar = (qfb) tLObject;
        if (qfbVar.password_pending) {
            sessionsActivity.e.add(0, qfbVar);
            sessionsActivity.Y = 4;
            sessionsActivity.x0(false);
        } else {
            sessionsActivity.d.add(0, qfbVar);
        }
        sessionsActivity.z0();
        sessionsActivity.a.f();
        sessionsActivity.r.m(0L, (TLObject) this.b, 11);
    }

    @Override // yg8
    public final boolean K() {
        return false;
    }

    public final String L0() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    @Override // yg8
    public final int M() {
        return 1;
    }

    /* JADX WARN: Finally extract failed */
    public final void M0(String str, String str2, String str3, String str4) {
        xi4 xi4Var = (xi4) this.c;
        if (str2 == null || str3 == null) {
            ld6.o("FIS auth token or FIS ID is empty");
            return;
        }
        xi4Var.a();
        mj4 mj4Var = xi4Var.c;
        String str5 = mj4Var.h;
        xi4Var.a();
        String str6 = mj4Var.a;
        if (str5 == null) {
            ld6.o("Project ID or API Key is missing");
            return;
        }
        URL url = new URL(tm6.r(str, ":", str4, dja.n("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
        if (I0()) {
            StringBuilder n = dja.n("Topic ", str4, " for: ", str, " with url: ");
            n.append(url);
            Log.d("FirebaseMessaging", n.toString());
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
                    if (I0()) {
                        Log.d("FirebaseMessaging", b50.j("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (I0()) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    ld6.o(tm6.q("Topic ", str4, " failed: ", responseMessage));
                    return;
                }
                if (responseCode >= 500) {
                    ld6.o("INTERNAL_SERVER_ERROR");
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

    @Override // i95
    public final int N() {
        return pm.M(18.0f);
    }

    public final void N0(we9 we9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(we9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) we9Var, (we9) serializable);
    }

    public final void O0() {
        ((TypedArray) this.c).recycle();
    }

    @Override // e95
    public final boolean P(float f) {
        int i;
        int i2;
        ffa ffaVar = (ffa) this.b;
        yga ygaVar = (yga) this.d;
        if (ffaVar != ygaVar.b0[0] || !yga.s0(ffaVar) || ((i = ffaVar.y) != 0 && !yga.n0(i))) {
            return false;
        }
        if ((!ygaVar.d1 || !yga.n0(ffaVar.y)) && !ygaVar.Z0 && !ygaVar.r0() && !ygaVar.u0() && !ffaVar.h.getFastScroll().n && f >= ffaVar.h.getPaddingTop() - yga.f0(ffaVar.s.J)) {
            d89 adapter = ffaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.s0().W0()) {
                return true;
            }
        }
        return false;
    }

    public final boolean P0(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new j1a(this, (byte) 24));
            }
        }
        return remove;
    }

    @Override // yg8
    public final int Q() {
        return 1;
    }

    @Override // yg8
    public final boolean S() {
        return false;
    }

    @Override // yg8
    public final boolean T() {
        return false;
    }

    @Override // i95
    public final void U(Canvas canvas, View view, long j) {
        ((ffa) this.b).h.drawChild(canvas, view, j);
    }

    @Override // yg8
    public final ti8 V() {
        return null;
    }

    @Override // yg8
    public final boolean W() {
        return false;
    }

    @Override // yg8
    public final void X() {
        this.c = null;
        MediaController x = MediaController.x();
        boolean z = ((bh8) this.b).f;
        if (x.L0 == this) {
            x.L0 = null;
            aof aofVar = x.I0;
            if (aofVar != null) {
                aofVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // e95
    public final void Y() {
        yga ygaVar = (yga) this.d;
        ffa ffaVar = (ffa) this.b;
        ygaVar.I1(ffaVar, true);
        int i = ega.T;
        ffaVar.g();
        ffaVar.h.invalidate();
        n15 n15Var = ygaVar.W1;
        if (n15Var != null) {
            n15Var.g();
        }
    }

    @Override // zx9
    public final void a(r18 r18Var) {
        long d;
        ((c0f) this.c).getClass();
        String str = ojf.a;
        c0f c0fVar = (c0f) this.c;
        synchronized (c0fVar) {
            long j = c0fVar.c;
            d = j != -9223372036854775807L ? j + c0fVar.b : c0fVar.d();
        }
        long e2 = ((c0f) this.c).e();
        if (d == -9223372036854775807L || e2 == -9223372036854775807L) {
            return;
        }
        wo4 wo4Var = (wo4) this.b;
        if (e2 != wo4Var.y) {
            vo4 a = wo4Var.a();
            a.x = e2;
            wo4 wo4Var2 = new wo4(a);
            this.b = wo4Var2;
            ((p8f) this.d).g(wo4Var2);
        }
        int a2 = r18Var.a();
        ((p8f) this.d).e(a2, r18Var);
        ((p8f) this.d).a(d, 1, a2, 0, null);
    }

    @Override // yg8
    public final void b() {
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null) {
            MediaController.x().P(n57Var, true);
        }
    }

    @Override // e95
    public final void b0() {
        ((ffa) this.b).h.P0(true);
    }

    @Override // e95, i95
    public final int c(View view) {
        if (!(view instanceof bha) || !(view.getLayoutParams() instanceof l89)) {
            return TLObject.FLAG_31;
        }
        ((ffa) this.b).h.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    @Override // e95
    public final int c0(Object obj) {
        g3b g3bVar;
        pga[] pgaVarArr = ((yga) this.d).i1;
        d89 adapter = ((ffa) this.b).h.getAdapter();
        if (!(adapter instanceof wga)) {
            if (!(obj instanceof n57)) {
                return TLObject.FLAG_31;
            }
            int H0 = H0((n57) obj, pgaVarArr[0].a);
            return H0 >= 0 ? pgaVarArr[0].m + H0 : TLObject.FLAG_31;
        }
        wga wgaVar = (wga) adapter;
        ArrayList arrayList = wgaVar.r;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof n57) || (g3bVar = wgaVar.s) == null) {
            return TLObject.FLAG_31;
        }
        int H02 = H0((n57) obj, g3bVar.i);
        return H02 >= 0 ? arrayList.size() + H02 : TLObject.FLAG_31;
    }

    @Override // gd7
    public final void d() {
        ((nq1) this.b).c(false);
        ((e) this.c).presentFragment(new ku1((Bundle) this.d));
    }

    @Override // lp9
    public final void d0(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    @Override // zx9
    public final void e(c0f c0fVar, g84 g84Var, ldf ldfVar) {
        this.c = c0fVar;
        ldfVar.a();
        ldfVar.b();
        p8f D1 = g84Var.D1(ldfVar.d, 5);
        this.d = D1;
        D1.g((wo4) this.b);
    }

    @Override // yg8
    public final void f(long j) {
        n57 n57Var = MediaController.x().y0;
        long duration = getDuration();
        if (n57Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(n57Var, j / duration);
    }

    @Override // yg8
    public final int f0() {
        return 1;
    }

    @Override // e95
    public final boolean g() {
        return !((yga) this.d).a;
    }

    @Override // yg8
    public final ko9 g0() {
        n57 n57Var = MediaController.x().y0;
        jp9 W1 = (n57Var == null || !n57Var.u4() || n57Var.I0() == null) ? null : n57Var.W1(ip9.a(n57Var.I0().id));
        if (W1 == null) {
            return null;
        }
        ko9 ko9Var = (ko9) this.d;
        if (ko9Var == null) {
            ko9Var = new ko9();
            this.d = ko9Var;
        }
        ko9Var.f(W1, Math.max(0L, MediaController.x().A(n57Var)));
        return (ko9) this.d;
    }

    @Override // ny8
    public final Object get() {
        switch (this.a) {
            case 18:
                return new qg2(((kg4) this.b).a, ((ny8) this.c).get(), ((asi) this.d).get(), (byte) 26);
            case 19:
            default:
                return new pcf(new sxf(), new rhf(), (pc3) ((ll2) this.b).get(), (xb0) ((iq2) this.c).get(), (m7g) ((f8a) this.d).get());
            case 20:
                return new bba((uw2) ((v9) this.b).a, (uye) ((my8) this.c).get(), (w63) ((my8) this.d).get());
        }
    }

    @Override // yg8
    public final long getDuration() {
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null) {
            return (long) (n57Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // ia8
    public final void h(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((t6a) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new mr8((Object) str, this.b, this.c, this.d, (byte) 8));
    }

    @Override // yg8
    public final float h0() {
        return 0.0f;
    }

    @Override // fc9
    public final void i() {
        xjf xjfVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (xjfVar = (xjf) this.c) != null) {
            zArr[0] = true;
            xjfVar.a(Boolean.TRUE);
        }
        pm.i3(new h((d41) this.d, b), 200L);
    }

    @Override // e95
    public final void i0(h95 h95Var) {
        int i;
        b12 b12Var = (b12) this.c;
        ffa ffaVar = (ffa) this.b;
        d89 adapter = ffaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = ffaVar.h.getPaddingBottom();
        h95Var.j = false;
        h95Var.k = false;
        h95Var.l = i;
        h95Var.m = 0;
        h95Var.n = paddingBottom;
        int width = ffaVar.h.getWidth();
        for (int i2 : (int[]) h95Var.c.clone()) {
            int f0 = yga.f0(i2);
            b12Var.e(width, f0, i2, f0);
            int i3 = b12Var.c;
            int i4 = ffaVar.h.getAdapter() instanceof wga ? (int) (i3 * 1.25f) : i3;
            int i5 = b12Var.b;
            int i6 = b12Var.d;
            int i7 = b12Var.c;
            int i8 = b12Var.a;
            h95Var.p(i2, i3, i4, i5, i6, op1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    @Override // yg8
    public final boolean j() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // yg8
    public final void k() {
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null) {
            MediaController.x().Q(n57Var);
        }
    }

    @Override // yg8
    public final long l() {
        n57 n57Var = MediaController.x().y0;
        if (n57Var == null) {
            return 0L;
        }
        return (long) (n57Var.P0() * n57Var.b0 * 1000.0d);
    }

    @Override // i95
    public final int m() {
        return 0;
    }

    @Override // pt4
    public final void m0(Throwable th) {
        yz6 yz6Var = (yz6) this.d;
        cu cuVar = yz6Var.h;
        zz6 zz6Var = (zz6) this.b;
        yz6Var.i.remove(zz6Var);
    }

    @Override // ed2
    public final void n(w8d w8dVar) {
        ProfileActivity profileActivity = (ProfileActivity) this.d;
        profileActivity.P.m(-profileActivity.i1, w8dVar, profileActivity.I2.megagroup ? 10 : 9);
    }

    @Override // e95
    public final float n0() {
        return ((ffa) this.b).h.getPaddingTop();
    }

    @Override // ed2
    public final void o(int i, klb klbVar, mlb mlbVar, String str) {
        hd2 hd2Var = (hd2) this.c;
        jlb jlbVar = (jlb) this.b;
        ProfileActivity profileActivity = (ProfileActivity) this.d;
        profileActivity.removeSelfFromStack();
        w8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 == null || jlbVar == null || profileActivity.h1 == 0 || !hd2Var.U || hd2Var.getParentLayout() == null) {
            return;
        }
        for (e eVar : hd2Var.getParentLayout().getFragmentStack()) {
            if (eVar instanceof pg1) {
                pg1 pg1Var = (pg1) eVar;
                pg1Var.h1();
                pm.h3(new uv7((Object) pg1Var, (Object) b2, (Object) jlbVar, (byte) 28));
                return;
            }
        }
    }

    @Override // lp9
    public final void o0(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
        n7b n7bVar = ((ro8) this.d).R;
        if (n7bVar != null) {
            n7bVar.run();
        }
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
        s5b s5bVar = (s5b) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        ro8 ro8Var = (ro8) this.d;
        j20 j20Var = ro8Var.L;
        if (j20Var != null && j20Var.g) {
            int i = ro8Var.f;
            int i2 = ro8Var.h;
            j20Var.d = true;
            j20Var.e = i;
            j20Var.f = i2;
            zu4 zu4Var = (zu4) j20Var.c;
            if (zu4Var != null) {
                zu4Var.a(Integer.valueOf(i), Integer.valueOf(j20Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            xlf xlfVar = ro8Var.n;
            if (xlfVar != null) {
                if (j20Var == null || !j20Var.g) {
                    xlfVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new j58(this, s5bVar, (byte) 29)).start();
                    return;
                }
                return;
            }
            return;
        }
        ro8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = ro8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (s5bVar.M0 == ro8Var.a) {
                s5bVar.M0 = null;
            }
            ro8Var.a = null;
            ro8Var.invalidate();
        }
    }

    @Override // ynf
    public final void onStateChanged(boolean z, int i) {
        ro8 ro8Var = (ro8) this.d;
        aof aofVar = ro8Var.e;
        if (aofVar == null) {
            return;
        }
        boolean c0 = aofVar.c0();
        qo8 qo8Var = ro8Var.O;
        if (c0) {
            pm.h3(qo8Var);
        } else {
            pm.r(qo8Var);
        }
    }

    @Override // pt4
    public final void onSuccess(Object obj) {
        cy6 cy6Var = (cy6) obj;
        List list = (List) ((yz6) this.d).i.remove((zz6) this.b);
        if (((yz6) this.d).j.i() || cy6Var == null) {
            return;
        }
        qg2 qg2Var = ((yz6) this.d).g;
        ey6 ey6Var = (ey6) this.c;
        qg2Var.f(ey6Var.a, ey6Var, cy6Var.a, cy6Var.b);
        gz6 gz6Var = ((yz6) this.d).j;
        ey6 ey6Var2 = (ey6) this.c;
        if (!gz6Var.x || !gz6.j(ey6Var2)) {
            gz6Var.e.getClass();
        }
        yz6 yz6Var = (yz6) this.d;
        c1 c1Var = yz6Var.m;
        ey6 ey6Var3 = (ey6) this.c;
        long j = yz6Var.t;
        c1Var.removeMessages(1001, ey6Var3);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, ey6Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((xz6) it.next()).a((ey6) this.c);
                } catch (RemoteException e2) {
                    dog.h("MediaSessionLegacyStub", "Exception in " + ((ey6) this.c), e2);
                }
            }
        }
    }

    @Override // ynf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((ro8) this.d).h();
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        ro8 ro8Var = (ro8) this.d;
        s5b s5bVar = (s5b) this.b;
        if (s5bVar != null) {
            r5b V = ro8Var.e.V(s5bVar.d1);
            s5bVar.d1 = V;
            xlf xlfVar = ro8Var.n;
            if (xlfVar != null) {
                xlfVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        ro8Var.f = i4;
        int i5 = (int) (i2 * f);
        ro8Var.h = i5;
        if (s5bVar != null && (s5bVar.k0 != i4 || s5bVar.l0 != i5)) {
            s5bVar.k0 = i4;
            s5bVar.l0 = i5;
            s5bVar.z();
        }
        ro8Var.a();
        xlf xlfVar2 = ro8Var.n;
        if (xlfVar2 != null) {
            int i6 = ro8Var.f;
            int i7 = ro8Var.h;
            xlfVar2.d = i6;
            xlfVar2.e = i7;
            jg4 jg4Var = xlfVar2.b;
            if (jg4Var != null) {
                jg4Var.postRunnable(new gg4(jg4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override // yg8
    public final boolean p0() {
        dsb I0;
        n57 n57Var = MediaController.x().y0;
        return (n57Var == null || (I0 = n57Var.I0()) == null || n57Var.W1(ip9.a(I0.id)) == null) ? false : true;
    }

    @Override // gb1
    public final boolean q0(String str, za1 za1Var) {
        this.b = null;
        this.c = null;
        pm.i3(new y9a((Object) this, (Object) str, (Object) za1Var, (byte) 1), 750L);
        return true;
    }

    @Override // yg8
    public final int r() {
        return 0;
    }

    @Override // yg8
    public final boolean r0() {
        return false;
    }

    @Override // yg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // yg8
    public final boolean s0() {
        return false;
    }

    @Override // e95
    public final Object t(int i) {
        if (i < 0) {
            return null;
        }
        d89 adapter = ((ffa) this.b).h.getAdapter();
        if (!(adapter instanceof wga)) {
            pga pgaVar = ((yga) this.d).i1[0];
            ArrayList arrayList = pgaVar.a;
            int i2 = i - pgaVar.m;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return null;
            }
            return arrayList.get(i2);
        }
        wga wgaVar = (wga) adapter;
        ArrayList arrayList2 = wgaVar.r;
        if (i < arrayList2.size()) {
            return arrayList2.get(i);
        }
        int size = i - arrayList2.size();
        g3b g3bVar = wgaVar.s;
        if (g3bVar == null || size >= g3bVar.i.size()) {
            return null;
        }
        return wgaVar.s.i.get(size);
    }

    @Override // e95
    public final int t0() {
        return ((ffa) this.b).s.J;
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                fh7 fh7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    fh7 fh7Var2 = (fh7) obj;
                    if (fh7Var != null) {
                        sb.append(",");
                    }
                    sb.append(fh7Var2.toString());
                    fh7Var = fh7Var2;
                }
                return sb.toString();
            case 7:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.c);
                sb2.append('{');
                cu3 cu3Var = (cu3) this.b;
                String str = "";
                while (true) {
                    cu3Var = (cu3) cu3Var.c;
                    if (cu3Var == null) {
                        sb2.append('}');
                        return sb2.toString();
                    }
                    Object obj2 = cu3Var.b;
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
            case 14:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    @Override // yg8
    public final boolean u() {
        a9c a9cVar;
        n57 n57Var = MediaController.x().y0;
        if (n57Var == null) {
            return false;
        }
        if (!n57Var.t4() && ((a9cVar = n57Var.k) == null || !a9cVar.noforwards)) {
            long E0 = n57.E0(a9cVar);
            if (!pth.B(E0) && !rd7.w1(n57Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // e95
    public final void u0(int i, boolean z) {
        yga ygaVar = (yga) this.d;
        ffa ffaVar = (ffa) this.b;
        if (z) {
            boolean n0 = yga.n0(ffaVar.y);
            ygaVar.f1[n0 ? 1 : 0] = i;
            if (!n0) {
                yda.C(i);
            } else if (ygaVar.Y(ffaVar.y) >= 5 || yga.A0(ffaVar.y)) {
                yda.G(i);
            }
        }
        ffaVar.h.K1();
        pm.a4(ffaVar.h);
        ffaVar.g();
        ygaVar.I1(ffaVar, true);
        ffaVar.h.invalidate();
        n15 n15Var = ygaVar.W1;
        if (n15Var != null) {
            n15Var.g();
        }
    }

    @Override // yg8
    public final boolean v() {
        return false;
    }

    @Override // gd7
    public final void w() {
        ((nq1) this.b).c(false);
        ((e) this.c).presentFragment(new ku1((Bundle) this.d));
    }

    @Override // gb1
    public final String x0() {
        return null;
    }

    @Override // yg8
    public final boolean y(boolean z, float f, ty9 ty9Var) {
        return false;
    }

    public final String y0(int i, long j, long j2, String str) {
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

    @Override // yg8
    public final boolean z() {
        return false;
    }

    public final void z0() {
        ((bh8) this.b).b();
    }

    @Override // e95
    public final void A() {
    }

    @Override // yg8
    public final void O() {
    }

    @Override // fc9
    public final void Z() {
    }

    @Override // yg8
    public final void e0() {
    }

    @Override // ia8
    public final void k0() {
    }

    @Override // gb1
    public final void onDismiss() {
    }

    @Override // fc9
    public final void x() {
    }

    @Override // yg8
    public final void E(View view) {
    }

    @Override // yg8
    public final void G(View view) {
    }

    @Override // yg8
    public final void L(ch8 ch8Var) {
    }

    @Override // yg8
    public final void R(float f) {
    }

    @Override // yg8
    public final void a0(View view) {
    }

    @Override // gb1
    public final void d1(dj7 dj7Var) {
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // yg8
    public final void p(View view) {
    }

    @Override // yg8
    public final void v0(int i) {
    }

    @Override // yg8
    public final void j0(int i, ArrayList arrayList) {
    }

    @Override // yg8
    public final void l0(Canvas canvas, int i, int i2) {
    }

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    public /* synthetic */ lu6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ lu6(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public lu6(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
            default:
                this.b = cc3.b().i(this);
                break;
        }
    }

    public lu6(String str, Boolean bool, vd1 vd1Var, String str2) {
        this.a = (byte) 25;
        this.c = str;
        this.b = str2;
        this.d = vd1Var;
    }

    public lu6(String str, xe9[] xe9VarArr) {
        this.a = (byte) 14;
        System.currentTimeMillis();
        this.c = str;
        this.b = xe9VarArr;
        this.d = null;
    }

    public lu6(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 22;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public lu6(Runnable runnable) {
        this.a = (byte) 2;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public lu6(Context context, TypedArray typedArray) {
        this.a = (byte) 24;
        this.b = context;
        this.c = typedArray;
    }

    public lu6(Context context, LocationManager locationManager) {
        this.a = (byte) 28;
        this.d = new lcb();
        this.b = context;
        this.c = locationManager;
    }

    public lu6(xi4 xi4Var, FirebaseMessaging firebaseMessaging, gj4 gj4Var) {
        this.a = (byte) 26;
        this.b = gj4Var;
        this.c = xi4Var;
        this.d = firebaseMessaging;
    }

    public lu6(String str, byte b) {
        this.a = b;
        switch (b) {
            case 8:
                vo4 vo4Var = new vo4();
                vo4Var.r = ch7.n("video/mp2t");
                vo4Var.s = ch7.n(str);
                this.b = new wo4(vo4Var);
                break;
            default:
                cu3 cu3Var = new cu3((byte) 23, false);
                this.b = cu3Var;
                this.d = cu3Var;
                this.c = str;
                break;
        }
    }

    public /* synthetic */ lu6(byte b, boolean z) {
        this.a = b;
    }

    public lu6(yz6 yz6Var, zz6 zz6Var, wz6 wz6Var, ey6 ey6Var) {
        this.a = (byte) 1;
        this.d = yz6Var;
        this.b = zz6Var;
        this.c = ey6Var;
    }

    public lu6(SessionsActivity sessionsActivity) {
        this.a = (byte) 19;
        this.d = sessionsActivity;
        this.b = null;
        this.c = null;
    }

    public lu6(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 23;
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
        this.c = A0(objArr, iArr);
        this.d = A0(objArr2, iArr);
    }

    public lu6(yga ygaVar, ffa ffaVar) {
        this.a = (byte) 21;
        this.d = ygaVar;
        this.c = new b12();
        this.b = ffaVar;
    }

    @Override // i95
    public final void q(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
