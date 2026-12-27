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
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sg8 implements kfa, ake, mn8, xr9, j6a, jd9, id9, uh5, yh5, fqb, dxb, OnCompleteListener, dq9 {
    public static sg8 e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public sg8(ArrayList arrayList) {
        this.a = (byte) 24;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            f5f f5fVar = (f5f) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = f5fVar.b;
            jArr[i2 + 1] = f5fVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static sg8 F(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        sg8 sg8Var = new sg8(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) sg8Var.c)) {
            ((ArrayDeque) sg8Var.c).clear();
            String string = ((SharedPreferences) sg8Var.b).getString("topic_operation_queue", "");
            if (TextUtils.isEmpty(string) || !string.contains(",")) {
                return sg8Var;
            }
            String[] split = string.split(",", -1);
            if (split.length == 0) {
                Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
            }
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    ((ArrayDeque) sg8Var.c).add(str);
                }
            }
            return sg8Var;
        }
    }

    public static int R(hh7 hh7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hh7 hh7Var2 = (hh7) arrayList.get(i);
            if (hh7Var2 == hh7Var || (hh7Var2.i1() == hh7Var.i1() && hh7.E0(hh7Var2.k) == hh7.E0(hh7Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean S() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public static sg8 T(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new sg8(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static sg8 o(View view) {
        return new sg8(view);
    }

    public static Object r(Task task) {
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
        skd skdVar = gld.a0;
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

    @Override // uh5
    public final void A() {
        ((zxa) this.b).h.P0(true);
    }

    @Override // j6a
    public final void B(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    @Override // dxb
    public final List C(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                f5f f5fVar = (f5f) list.get(i);
                e93 e93Var = f5fVar.a;
                if (e93Var.e == -3.4028235E38f) {
                    arrayList2.add(f5fVar);
                } else {
                    arrayList.add(e93Var);
                }
            }
        }
        Collections.sort(arrayList2, new sea((byte) 26));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            e93 e93Var2 = ((f5f) arrayList2.get(i3)).a;
            arrayList.add(new e93(e93Var2.a, e93Var2.b, e93Var2.c, e93Var2.d, (-1) - i3, 1, e93Var2.g, e93Var2.h, e93Var2.i, e93Var2.n, e93Var2.o, e93Var2.j, e93Var2.k, e93Var2.l, e93Var2.m, e93Var2.p, e93Var2.q, e93Var2.r));
        }
        return arrayList;
    }

    @Override // j6a
    public final void D(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    @Override // uh5
    public final int E(Object obj) {
        gob gobVar;
        i0b[] i0bVarArr = ((t0b) this.d).i1;
        un9 adapter = ((zxa) this.b).h.getAdapter();
        if (!(adapter instanceof q0b)) {
            if (!(obj instanceof hh7)) {
                return TLObject.FLAG_31;
            }
            int R = R((hh7) obj, i0bVarArr[0].a);
            return R >= 0 ? i0bVarArr[0].m + R : TLObject.FLAG_31;
        }
        q0b q0bVar = (q0b) adapter;
        ArrayList arrayList = q0bVar.r;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof hh7) || (gobVar = q0bVar.s) == null) {
            return TLObject.FLAG_31;
        }
        int R2 = R((hh7) obj, gobVar.i);
        return R2 >= 0 ? arrayList.size() + R2 : TLObject.FLAG_31;
    }

    @Override // uh5
    public final void G(xh5 xh5Var) {
        int i;
        o42 o42Var = (o42) this.c;
        zxa zxaVar = (zxa) this.b;
        un9 adapter = zxaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = zxaVar.h.getPaddingBottom();
        xh5Var.j = false;
        xh5Var.k = false;
        xh5Var.l = i;
        xh5Var.m = 0;
        xh5Var.n = paddingBottom;
        int width = zxaVar.h.getWidth();
        for (int i2 : (int[]) xh5Var.c.clone()) {
            int e0 = t0b.e0(i2);
            o42Var.b(width, e0, i2, e0);
            int i3 = o42Var.c;
            int i4 = zxaVar.h.getAdapter() instanceof q0b ? (int) (i3 * 1.25f) : i3;
            int i5 = o42Var.b;
            int i6 = o42Var.d;
            int i7 = o42Var.c;
            int i8 = o42Var.a;
            xh5Var.p(i2, i3, i4, i5, i6, wr1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    public final ColorStateList H(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (g = te.g((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : g;
    }

    @Override // uh5
    public final float I() {
        return ((zxa) this.b).h.getPaddingTop();
    }

    public final Drawable J(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : gxf.a((Context) this.b, resourceId);
    }

    @Override // uh5
    public final int K() {
        return ((zxa) this.b).s.J;
    }

    public final Drawable L(int i) {
        int resourceId;
        Drawable f;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        er a = er.a();
        Context context = (Context) this.b;
        synchronized (a) {
            f = a.a.f(resourceId, context, true);
        }
        return f;
    }

    public final Typeface M(int i, int i2, hs hsVar) {
        hs hsVar2;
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
            ThreadLocal threadLocal = gu9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String charSequence2 = charSequence.toString();
                if (!charSequence2.startsWith("res/")) {
                    hsVar.f();
                    return null;
                }
                int i3 = typedValue.assetCookie;
                nv6 nv6Var = pae.b;
                Typeface typeface = (Typeface) nv6Var.a(pae.b(resources, resourceId, charSequence2, i3, i2));
                byte b = 23;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new eg9(hsVar, typeface, b));
                    return typeface;
                }
                try {
                    if (!charSequence2.toLowerCase().endsWith(".xml")) {
                        hsVar2 = hsVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = pae.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                nv6Var.b(pae.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new eg9(hsVar2, d, b));
                            } else {
                                hsVar2.f();
                            }
                            return d;
                        } catch (IOException e2) {
                            e = e2;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            hsVar2.f();
                            return null;
                        } catch (XmlPullParserException e3) {
                            e = e3;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            hsVar2.f();
                            return null;
                        }
                    }
                    sw4 a = mtg.a(resources.getXml(resourceId), resources);
                    if (a != null) {
                        try {
                            return pae.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, hsVar);
                        } catch (IOException e4) {
                            e = e4;
                            hsVar2 = hsVar;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            hsVar2.f();
                            return null;
                        } catch (XmlPullParserException e5) {
                            e = e5;
                            hsVar2 = hsVar;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            hsVar2.f();
                            return null;
                        }
                    }
                    try {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        hsVar.f();
                        return null;
                    } catch (IOException e6) {
                        iOException = e6;
                        hsVar2 = hsVar;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                        hsVar2.f();
                        return null;
                    } catch (XmlPullParserException e7) {
                        xmlPullParserException = e7;
                        hsVar2 = hsVar;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                        hsVar2.f();
                        return null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    hsVar2 = hsVar;
                } catch (XmlPullParserException e9) {
                    e = e9;
                    hsVar2 = hsVar;
                }
            }
        }
        return null;
    }

    @Override // uh5
    public final void N(int i, boolean z) {
        t0b t0bVar = (t0b) this.d;
        zxa zxaVar = (zxa) this.b;
        if (z) {
            boolean m0 = t0b.m0(zxaVar.y);
            t0bVar.f1[m0 ? 1 : 0] = i;
            if (!m0) {
                pwa.C(i);
            } else if (t0bVar.X(zxaVar.y) >= 5 || t0b.z0(zxaVar.y)) {
                pwa.G(i);
            }
        }
        zxaVar.h.K1();
        an.a4(zxaVar.h);
        zxaVar.g();
        t0bVar.H1(zxaVar, true);
        zxaVar.h.invalidate();
        da5 da5Var = t0bVar.W1;
        if (da5Var != null) {
            da5Var.g();
        }
    }

    public final void O(nc5 nc5Var) {
        try {
            p6h p6hVar = (p6h) this.c;
            iff iffVar = new iff(nc5Var);
            Parcel R = p6hVar.R();
            brf.c(R, iffVar);
            p6hVar.V(R, 9);
        } catch (RemoteException e2) {
            j9f.j(e2);
        }
    }

    public final ime P(rm2 rm2Var, String str) {
        boolean isInstance;
        ime s;
        lme lmeVar = (lme) this.c;
        nme nmeVar = (nme) this.b;
        nmeVar.getClass();
        LinkedHashMap linkedHashMap = nmeVar.a;
        ime imeVar = (ime) linkedHashMap.get(str);
        Class cls = rm2Var.a;
        cls.getClass();
        Map map = rm2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = oae.c(num.intValue(), imeVar);
        } else {
            if (cls.isPrimitive()) {
                cls = txg.a(dp9.a(cls));
            }
            isInstance = cls.isInstance(imeVar);
        }
        if (isInstance) {
            if (lmeVar instanceof saa) {
                saa saaVar = (saa) lmeVar;
                imeVar.getClass();
                vf6 vf6Var = saaVar.d;
                if (vf6Var != null) {
                    nq nqVar = saaVar.e;
                    nqVar.getClass();
                    oyg.a(imeVar, nqVar, vf6Var);
                }
            }
            imeVar.getClass();
            return imeVar;
        }
        vw7 vw7Var = new vw7((w63) this.d);
        ((LinkedHashMap) vw7Var.a).put(tfh.e, str);
        try {
            s = lmeVar.s(rm2Var, vw7Var);
        } catch (Error unused) {
            s = lmeVar.s(rm2Var, u63.b);
        }
        s.getClass();
        ime imeVar2 = (ime) linkedHashMap.put(str, s);
        if (imeVar2 != null) {
            imeVar2.a();
        }
        return s;
    }

    @Override // dxb
    public final int Q() {
        return ((long[]) this.d).length;
    }

    public final String U() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    /* JADX WARN: Finally extract failed */
    public final void V(String str, String str2, String str3, String str4) {
        xq4 xq4Var = (xq4) this.c;
        if (str2 == null || str3 == null) {
            av3.d("FIS auth token or FIS ID is empty");
            return;
        }
        xq4Var.a();
        mr4 mr4Var = xq4Var.c;
        String str5 = mr4Var.h;
        xq4Var.a();
        String str6 = mr4Var.a;
        if (str5 == null) {
            av3.d("Project ID or API Key is missing");
            return;
        }
        URL url = new URL(cz6.p(str, ":", str4, uwb.m("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
        if (S()) {
            StringBuilder m = uwb.m("Topic ", str4, " for: ", str, " with url: ");
            m.append(url);
            Log.d("FirebaseMessaging", m.toString());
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
                    if (S()) {
                        Log.d("FirebaseMessaging", w50.j("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (S()) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    av3.d(cz6.o("Topic ", str4, " failed: ", responseMessage));
                    return;
                }
                if (responseCode >= 500) {
                    av3.d("INTERNAL_SERVER_ERROR");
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

    public final void W(su9 su9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(su9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) su9Var, (su9) serializable);
    }

    public final void X() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean Y(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new xia(this, (byte) 23));
            }
        }
        return remove;
    }

    @Override // kfa
    public final void a(td8 td8Var) {
        long d;
        ((lvd) this.c).getClass();
        String str = ufe.a;
        lvd lvdVar = (lvd) this.c;
        synchronized (lvdVar) {
            long j = lvdVar.c;
            d = j != -9223372036854775807L ? j + lvdVar.b : lvdVar.d();
        }
        long e2 = ((lvd) this.c).e();
        if (d == -9223372036854775807L || e2 == -9223372036854775807L) {
            return;
        }
        bx4 bx4Var = (bx4) this.b;
        if (e2 != bx4Var.y) {
            ax4 a = bx4Var.a();
            a.x = e2;
            bx4 bx4Var2 = new bx4(a);
            this.b = bx4Var2;
            ((m4e) this.d).g(bx4Var2);
        }
        int a2 = td8Var.a();
        ((m4e) this.d).e(a2, td8Var);
        ((m4e) this.d).a(d, 1, a2, 0, null);
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        jpf jpfVar = (jpf) this.b;
        String str = (String) this.c;
        af6 af6Var = (af6) this.d;
        prh prhVar = (prh) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        t2h.j("Not connected to device", jpfVar.G == 2);
        khf khfVar = (khf) prhVar.k();
        Parcel R = khfVar.R();
        R.writeString(str);
        sqf.c(R, af6Var);
        khfVar.W(R, 13);
        synchronized (jpfVar.s) {
            if (jpfVar.p != null) {
                jpfVar.i(2477);
            }
            jpfVar.p = taskCompletionSource;
        }
    }

    @Override // kfa
    public final void b(lvd lvdVar, nf4 nf4Var, j9e j9eVar) {
        this.c = lvdVar;
        j9eVar.a();
        j9eVar.b();
        m4e D0 = nf4Var.D0(j9eVar.d, 5);
        this.d = D0;
        D0.g((bx4) this.b);
    }

    @Override // uh5
    public final int c(View view) {
        if (!(view instanceof w0b) || !(view.getLayoutParams() instanceof co9)) {
            return TLObject.FLAG_31;
        }
        ((zxa) this.b).h.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    @Override // dxb
    public final int d(long j) {
        long[] jArr = (long[]) this.d;
        int b = ufe.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // xr9
    public final void f() {
        ege egeVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (egeVar = (ege) this.c) != null) {
            zArr[0] = true;
            egeVar.a(Boolean.TRUE);
        }
        an.i3(new h((w51) this.d, b), 200L);
    }

    @Override // uh5
    public final boolean g() {
        return !((t0b) this.d).a;
    }

    @Override // jd9
    public final Object get() {
        switch (this.a) {
            case 9:
                return new s63(((v9) this.b).a, ((jd9) this.c).get(), ((m9h) this.d).get(), (byte) 18);
            case 10:
                return new nta((b23) ((yo4) this.b).b, (eud) ((id9) this.c).get(), (kc3) ((id9) this.d).get());
            default:
                return new g8e(new wte(), new m9h((byte) 29), (di3) ((iq2) this.b).get(), (tc0) ((hv2) this.c).get(), (jqa) ((e4f) this.d).get());
        }
    }

    @Override // mn8
    public final void h(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((woa) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new m59(str, (fge) this.b, (e) this.c, (ege) this.d));
    }

    @Override // uh5
    public final Object i(int i) {
        if (i < 0) {
            return null;
        }
        un9 adapter = ((zxa) this.b).h.getAdapter();
        if (!(adapter instanceof q0b)) {
            i0b i0bVar = ((t0b) this.d).i1[0];
            ArrayList arrayList = i0bVar.a;
            int i2 = i - i0bVar.m;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return null;
            }
            return arrayList.get(i2);
        }
        q0b q0bVar = (q0b) adapter;
        ArrayList arrayList2 = q0bVar.r;
        if (i < arrayList2.size()) {
            return arrayList2.get(i);
        }
        int size = i - arrayList2.size();
        gob gobVar = q0bVar.s;
        if (gobVar == null || size >= gobVar.i.size()) {
            return null;
        }
        return q0bVar.s.i.get(size);
    }

    @Override // yh5
    public final void i0(Canvas canvas, View view, long j) {
        ((zxa) this.b).h.drawChild(canvas, view, j);
    }

    @Override // fqb
    public final void k(ArrayList arrayList) {
        eke ekeVar = (eke) this.d;
        if (ekeVar.b == ((kqb) this.c)) {
            ekeVar.g = arrayList;
        }
    }

    @Override // yh5
    public final int l() {
        return 0;
    }

    @Override // fqb
    public final void n(long j, long j2, boolean z) {
        ((ef1) this.b).h(j, j2, z);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        q6a q6aVar = (q6a) this.b;
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        y3b y3bVar = q6aVar.a;
        synchronized (y3bVar) {
            y3bVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
        vsb vsbVar = ((n29) this.d).R;
        if (vsbVar != null) {
            vsbVar.run();
        }
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
        vqb vqbVar = (vqb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        n29 n29Var = (n29) this.d;
        e30 e30Var = n29Var.L;
        if (e30Var != null && e30Var.g) {
            int i = n29Var.f;
            int i2 = n29Var.h;
            e30Var.d = true;
            e30Var.e = i;
            e30Var.f = i2;
            i35 i35Var = (i35) e30Var.c;
            if (i35Var != null) {
                i35Var.a(Integer.valueOf(i), Integer.valueOf(e30Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            zhe zheVar = n29Var.n;
            if (zheVar != null) {
                if (e30Var == null || !e30Var.g) {
                    zheVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new qk8(this, vqbVar, (byte) 24)).start();
                    return;
                }
                return;
            }
            return;
        }
        n29Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = n29Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (vqbVar.M0 == n29Var.a) {
                vqbVar.M0 = null;
            }
            n29Var.a = null;
            n29Var.invalidate();
        }
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        n29 n29Var = (n29) this.d;
        cke ckeVar = n29Var.e;
        if (ckeVar == null) {
            return;
        }
        boolean c0 = ckeVar.c0();
        m29 m29Var = n29Var.O;
        if (c0) {
            an.h3(m29Var);
        } else {
            an.r(m29Var);
        }
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((n29) this.d).h();
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        n29 n29Var = (n29) this.d;
        vqb vqbVar = (vqb) this.b;
        if (vqbVar != null) {
            uqb V = n29Var.e.V(vqbVar.d1);
            vqbVar.d1 = V;
            zhe zheVar = n29Var.n;
            if (zheVar != null) {
                zheVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        n29Var.f = i4;
        int i5 = (int) (i2 * f);
        n29Var.h = i5;
        if (vqbVar != null && (vqbVar.k0 != i4 || vqbVar.l0 != i5)) {
            vqbVar.k0 = i4;
            vqbVar.l0 = i5;
            vqbVar.z();
        }
        n29Var.a();
        zhe zheVar2 = n29Var.n;
        if (zheVar2 != null) {
            int i6 = n29Var.f;
            int i7 = n29Var.h;
            zheVar2.d = i6;
            zheVar2.e = i7;
            co4 co4Var = zheVar2.b;
            if (co4Var != null) {
                co4Var.postRunnable(new zn4(co4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override // fqb
    public final void p() {
        eke ekeVar = (eke) this.d;
        if (ekeVar.b != ((kqb) this.c)) {
            return;
        }
        ekeVar.i();
        ekeVar.a.a();
    }

    @Override // uh5
    public final void s() {
        ((zxa) this.b).h.K1();
        t0b t0bVar = (t0b) this.d;
        t0bVar.C();
        da5 da5Var = t0bVar.W1;
        if (da5Var != null) {
            da5Var.g();
        }
    }

    public final String t(int i, long j, long j2, String str) {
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

    public final String toString() {
        switch (this.a) {
            case 5:
                return (String) this.b;
            case 29:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                y4b y4bVar = (y4b) this.c;
                String str = "";
                while (true) {
                    y4bVar = (y4b) y4bVar.c;
                    if (y4bVar == null) {
                        sb.append('}');
                        return sb.toString();
                    }
                    Object obj = y4bVar.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r2.length() - 1);
                    }
                    str = ", ";
                }
                break;
            default:
                return super.toString();
        }
    }

    @Override // dxb
    public final long u(int i) {
        long[] jArr = (long[]) this.d;
        v2h.f(i >= 0);
        v2h.f(i < jArr.length);
        return jArr[i];
    }

    @Override // uh5
    public final void v(float f, float f2, int i, int i2) {
        zxa zxaVar = (zxa) this.b;
        zxaVar.s.x1(i);
        t0b.K1(zxaVar, zxaVar.h.getWidth());
        zxaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        zxaVar.s.g1(i2, Math.round(f) - zxaVar.h.getPaddingTop());
    }

    @Override // uh5
    public final boolean w(float f) {
        int i;
        int i2;
        zxa zxaVar = (zxa) this.b;
        t0b t0bVar = (t0b) this.d;
        if (zxaVar != t0bVar.b0[0] || !t0b.r0(zxaVar) || ((i = zxaVar.y) != 0 && !t0b.m0(i))) {
            return false;
        }
        if ((!t0bVar.d1 || !t0b.m0(zxaVar.y)) && !t0bVar.Z0 && !t0bVar.q0() && !t0bVar.t0() && !zxaVar.h.getFastScroll().n && f >= zxaVar.h.getPaddingTop() - t0b.e0(zxaVar.s.J)) {
            un9 adapter = zxaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.s0().W0()) {
                return true;
            }
        }
        return false;
    }

    @Override // yh5
    public final int x() {
        return an.M(18.0f);
    }

    @Override // uh5
    public final void z() {
        t0b t0bVar = (t0b) this.d;
        zxa zxaVar = (zxa) this.b;
        t0bVar.H1(zxaVar, true);
        int i = pza.T;
        zxaVar.g();
        zxaVar.h.invalidate();
        da5 da5Var = t0bVar.W1;
        if (da5Var != null) {
            da5Var.g();
        }
    }

    @Override // xr9
    public final void j() {
    }

    @Override // xr9
    public final void m() {
    }

    @Override // uh5
    public final void q() {
    }

    @Override // mn8
    public final void w0() {
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    public /* synthetic */ sg8(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public sg8(qfa qfaVar, p6h p6hVar) {
        this.a = (byte) 26;
        this.c = p6hVar;
        t2h.h(qfaVar);
        this.b = qfaVar;
    }

    public sg8(nme nmeVar, lme lmeVar, w63 w63Var) {
        this.a = (byte) 22;
        nmeVar.getClass();
        lmeVar.getClass();
        w63Var.getClass();
        this.b = nmeVar;
        this.c = lmeVar;
        this.d = w63Var;
    }

    public sg8(String str, Boolean bool, xf1 xf1Var, String str2) {
        this.a = (byte) 15;
        this.b = str;
        this.c = str2;
        this.d = xf1Var;
    }

    public /* synthetic */ sg8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public sg8(View view) {
        this.a = (byte) 20;
        this.d = view;
        qhe qheVar = new qhe(this, view);
        this.b = qheVar;
        view.addOnLayoutChangeListener(qheVar);
    }

    public sg8(String str, tu9[] tu9VarArr) {
        this.a = (byte) 5;
        System.currentTimeMillis();
        this.b = str;
        this.c = tu9VarArr;
        this.d = null;
    }

    public sg8(String str, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                y4b y4bVar = new y4b((byte) 16, false);
                this.c = y4bVar;
                this.d = y4bVar;
                this.b = str;
                break;
            default:
                ax4 ax4Var = new ax4();
                ax4Var.r = ht7.n("video/mp2t");
                ax4Var.s = ht7.n(str);
                this.b = new bx4(ax4Var);
                break;
        }
    }

    public sg8(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 12;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public sg8(Context context, TypedArray typedArray) {
        this.a = (byte) 14;
        this.b = context;
        this.c = typedArray;
    }

    public sg8(Context context, LocationManager locationManager) {
        this.a = (byte) 18;
        this.d = new mxb();
        this.b = context;
        this.c = locationManager;
    }

    public sg8(xq4 xq4Var, FirebaseMessaging firebaseMessaging, gr4 gr4Var) {
        this.a = (byte) 16;
        this.b = gr4Var;
        this.c = xq4Var;
        this.d = firebaseMessaging;
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    public sg8() {
        this.a = (byte) 8;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public sg8(View view, tne tneVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 23;
        ke keVar = new ke(this, (byte) 21);
        this.b = view;
        this.c = tneVar;
        view.addOnAttachStateChangeListener(keVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(tneVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(tneVar);
        }
    }

    public sg8(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 13;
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

    public sg8(t0b t0bVar, zxa zxaVar) {
        this.a = (byte) 11;
        this.d = t0bVar;
        this.c = new o42();
        this.b = zxaVar;
    }

    @Override // yh5
    public final void e(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
