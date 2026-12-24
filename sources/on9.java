// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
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
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class on9 implements j0a, w79, v79, oc5, sc5, rjb, vqb, OnCompleteListener, pk9 {
    public static on9 e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public on9(ArrayList arrayList) {
        this.a = (byte) 21;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            ydd yddVar = (ydd) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = yddVar.b;
            jArr[i2 + 1] = yddVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public static int E(fc7 fc7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fc7 fc7Var2 = (fc7) arrayList.get(i);
            if (fc7Var2 == fc7Var || (fc7Var2.i1() == fc7Var.i1() && fc7.E0(fc7Var2.k) == fc7.E0(fc7Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean F() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public static on9 G(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new on9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static on9 b(View view) {
        return new on9(view);
    }

    public static Object c(Task task) {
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

    public static Object[] p(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        avb avbVar = ovb.U;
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

    public static on9 q(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        on9 on9Var = new on9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) on9Var.c)) {
            ((ArrayDeque) on9Var.c).clear();
            String string = ((SharedPreferences) on9Var.b).getString("topic_operation_queue", "");
            if (TextUtils.isEmpty(string) || !string.contains(",")) {
                return on9Var;
            }
            String[] split = string.split(",", -1);
            if (split.length == 0) {
                Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
            }
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    ((ArrayDeque) on9Var.c).add(str);
                }
            }
            return on9Var;
        }
    }

    @Override // sc5
    public final int A() {
        return bm.M(18.0f);
    }

    @Override // oc5
    public final boolean B(float f) {
        int i;
        int i2;
        qra qraVar = (qra) this.b;
        kua kuaVar = (kua) this.d;
        if (qraVar != kuaVar.V[0] || !kua.r0(qraVar) || ((i = qraVar.y) != 0 && !kua.m0(i))) {
            return false;
        }
        if ((!kuaVar.a1 || !kua.m0(qraVar.y)) && !kuaVar.W0 && !kuaVar.q0() && !kuaVar.t0() && !qraVar.h.getFastScroll().n && f >= qraVar.h.getPaddingTop() - kua.e0(qraVar.s.J)) {
            gi9 adapter = qraVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.s0().W0()) {
                return true;
            }
        }
        return false;
    }

    public final void C(f75 f75Var) {
        try {
            mff mffVar = (mff) this.c;
            wnd wndVar = new wnd(f75Var);
            Parcel R = mffVar.R();
            xzd.c(R, wndVar);
            mffVar.V(R, 9);
        } catch (RemoteException e2) {
            hed.g(e2);
        }
    }

    public final hvc D(uk2 uk2Var, String str) {
        boolean isInstance;
        hvc g;
        kvc kvcVar = (kvc) this.c;
        lvc lvcVar = (lvc) this.b;
        lvcVar.getClass();
        LinkedHashMap linkedHashMap = lvcVar.a;
        hvc hvcVar = (hvc) linkedHashMap.get(str);
        Class cls = uk2Var.a;
        cls.getClass();
        Map map = uk2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = nkc.g(num.intValue(), hvcVar);
        } else {
            if (cls.isPrimitive()) {
                cls = e5f.a(pj9.a(cls));
            }
            isInstance = cls.isInstance(hvcVar);
        }
        if (isInstance) {
            if (kvcVar instanceof q4a) {
                q4a q4aVar = (q4a) kvcVar;
                hvcVar.getClass();
                ea6 ea6Var = q4aVar.d;
                if (ea6Var != null) {
                    op opVar = q4aVar.e;
                    opVar.getClass();
                    u6f.a(hvcVar, opVar, ea6Var);
                }
            }
            hvcVar.getClass();
            return hvcVar;
        }
        fr7 fr7Var = new fr7((t43) this.d);
        ((LinkedHashMap) fr7Var.a).put(kif.e, str);
        try {
            g = kvcVar.g(uk2Var, fr7Var);
        } catch (Error unused) {
            g = kvcVar.g(uk2Var, r43.b);
        }
        g.getClass();
        hvc hvcVar2 = (hvc) linkedHashMap.put(str, g);
        if (hvcVar2 != null) {
            hvcVar2.a();
        }
        return g;
    }

    public final String H() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    @Override // oc5
    public final void I() {
        kua kuaVar = (kua) this.d;
        qra qraVar = (qra) this.b;
        kuaVar.H1(qraVar, true);
        int i = gta.Q;
        qraVar.g();
        qraVar.h.invalidate();
        x45 x45Var = kuaVar.T1;
        if (x45Var != null) {
            x45Var.g();
        }
    }

    @Override // oc5
    public final void J() {
        ((qra) this.b).h.P0(true);
    }

    /* JADX WARN: Finally extract failed */
    public final void K(String str, String str2, String str3, String str4) {
        dm4 dm4Var = (dm4) this.c;
        if (str2 == null || str3 == null) {
            vi6.l("FIS auth token or FIS ID is empty");
            return;
        }
        dm4Var.a();
        sm4 sm4Var = dm4Var.c;
        String str5 = sm4Var.h;
        dm4Var.a();
        String str6 = sm4Var.a;
        if (str5 == null) {
            vi6.l("Project ID or API Key is missing");
            return;
        }
        URL url = new URL(j47.o(str, ":", str4, m0c.l("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
        if (F()) {
            StringBuilder l = m0c.l("Topic ", str4, " for: ", str, " with url: ");
            l.append(url);
            Log.d("FirebaseMessaging", l.toString());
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
                    if (F()) {
                        Log.d("FirebaseMessaging", o40.k("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (F()) {
                        Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                    }
                    vi6.l(ho4.q("Topic ", str4, " failed: ", responseMessage));
                    return;
                }
                if (responseCode >= 500) {
                    vi6.l("INTERNAL_SERVER_ERROR");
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

    public final void L(dp9 dp9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(dp9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) dp9Var, (dp9) serializable);
    }

    public final void M() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean N(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new jha(this, (byte) 13));
            }
        }
        return remove;
    }

    public final void O(Object obj, String str) {
        on9 on9Var = new on9((byte) 28);
        ((on9) this.d).d = on9Var;
        this.d = on9Var;
        on9Var.c = obj;
        on9Var.b = str;
    }

    @Override // oc5
    public final int P(Object obj) {
        rhb rhbVar;
        zta[] ztaVarArr = ((kua) this.d).f1;
        gi9 adapter = ((qra) this.b).h.getAdapter();
        if (!(adapter instanceof hua)) {
            if (!(obj instanceof fc7)) {
                return TLObject.FLAG_31;
            }
            int E = E((fc7) obj, ztaVarArr[0].a);
            return E >= 0 ? ztaVarArr[0].m + E : TLObject.FLAG_31;
        }
        hua huaVar = (hua) adapter;
        ArrayList arrayList = huaVar.r;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof fc7) || (rhbVar = huaVar.s) == null) {
            return TLObject.FLAG_31;
        }
        int E2 = E((fc7) obj, rhbVar.i);
        return E2 >= 0 ? arrayList.size() + E2 : TLObject.FLAG_31;
    }

    @Override // oc5
    public final void Q(rc5 rc5Var) {
        int i;
        q22 q22Var = (q22) this.c;
        qra qraVar = (qra) this.b;
        gi9 adapter = qraVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = qraVar.h.getPaddingBottom();
        rc5Var.j = false;
        rc5Var.k = false;
        rc5Var.l = i;
        rc5Var.m = 0;
        rc5Var.n = paddingBottom;
        int width = qraVar.h.getWidth();
        for (int i2 : (int[]) rc5Var.c.clone()) {
            int e0 = kua.e0(i2);
            q22Var.b(width, e0, i2, e0);
            int i3 = q22Var.c;
            int i4 = qraVar.h.getAdapter() instanceof hua ? (int) (i3 * 1.25f) : i3;
            int i5 = q22Var.b;
            int i6 = q22Var.d;
            int i7 = q22Var.c;
            int i8 = q22Var.a;
            rc5Var.p(i2, i3, i4, i5, i6, xr1.l(i8, 1, i5, i7 * i8), 0);
        }
    }

    @Override // oc5
    public final float T() {
        return ((qra) this.b).h.getPaddingTop();
    }

    @Override // oc5
    public final int V() {
        return ((qra) this.b).s.J;
    }

    @Override // oc5
    public final void W(int i, boolean z) {
        kua kuaVar = (kua) this.d;
        qra qraVar = (qra) this.b;
        if (z) {
            boolean m0 = kua.m0(qraVar.y);
            kuaVar.c1[m0 ? 1 : 0] = i;
            if (!m0) {
                hqa.C(i);
            } else if (kuaVar.X(qraVar.y) >= 5 || kua.z0(qraVar.y)) {
                hqa.G(i);
            }
        }
        qraVar.h.J1();
        bm.Z3(qraVar.h);
        qraVar.g();
        kuaVar.H1(qraVar, true);
        qraVar.h.invalidate();
        x45 x45Var = kuaVar.T1;
        if (x45Var != null) {
            x45Var.g();
        }
    }

    @Override // vqb
    public final int a(long j) {
        long[] jArr = (long[]) this.d;
        int b = spc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        fyd fydVar = (fyd) this.b;
        String str = (String) this.c;
        j96 j96Var = (j96) this.d;
        n0g n0gVar = (n0g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        raf.j("Not connected to device", fydVar.G == 2);
        cqd cqdVar = (cqd) n0gVar.k();
        Parcel R = cqdVar.R();
        R.writeString(str);
        ozd.c(R, j96Var);
        cqdVar.W(R, 13);
        synchronized (fydVar.s) {
            if (fydVar.p != null) {
                fydVar.i(2477);
            }
            fydVar.p = taskCompletionSource;
        }
    }

    @Override // oc5, sc5
    public final int d(View view) {
        if (!(view instanceof nua) || !(view.getLayoutParams() instanceof oi9)) {
            return TLObject.FLAG_31;
        }
        ((qra) this.b).h.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    @Override // vqb
    public final long e(int i) {
        long[] jArr = (long[]) this.d;
        uaf.f(i >= 0);
        uaf.f(i < jArr.length);
        return jArr[i];
    }

    @Override // vqb
    public final List f(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                ydd yddVar = (ydd) list.get(i);
                c73 c73Var = yddVar.a;
                if (c73Var.e == -3.4028235E38f) {
                    arrayList2.add(yddVar);
                } else {
                    arrayList.add(c73Var);
                }
            }
        }
        Collections.sort(arrayList2, new jla((byte) 24));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            c73 c73Var2 = ((ydd) arrayList2.get(i3)).a;
            arrayList.add(new c73(c73Var2.a, c73Var2.b, c73Var2.c, c73Var2.d, (-1) - i3, 1, c73Var2.g, c73Var2.h, c73Var2.i, c73Var2.n, c73Var2.o, c73Var2.j, c73Var2.k, c73Var2.l, c73Var2.m, c73Var2.p, c73Var2.q, c73Var2.r));
        }
        return arrayList;
    }

    @Override // vqb
    public final int g() {
        return ((long[]) this.d).length;
    }

    @Override // w79
    public final Object get() {
        switch (this.a) {
            case 6:
                return new ue3(((lx5) this.b).a, ((w79) this.c).get(), ((klf) this.d).get(), (byte) 14);
            case 7:
                return new fna((a03) ((kx5) this.b).a, (q4c) ((v79) this.c).get(), (ea3) ((v79) this.d).get());
            default:
                return new iic(new gpe(), new klf((byte) 28), (jf3) ((ko2) this.b).get(), (kb0) ((gt2) this.c).get(), (xcd) ((yja) this.d).get());
        }
    }

    public final String h(int i, long j, long j2, String str) {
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

    @Override // oc5
    public final boolean i() {
        return !((kua) this.d).a;
    }

    @Override // sc5
    public final int j() {
        return 0;
    }

    @Override // j0a
    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.b).add(allocateDirect);
        ((ArrayList) this.c).add(bufferInfo2);
    }

    @Override // j0a
    public final void m(MediaFormat mediaFormat) {
        this.d = mediaFormat;
    }

    @Override // oc5
    public final Object n(int i) {
        if (i < 0) {
            return null;
        }
        gi9 adapter = ((qra) this.b).h.getAdapter();
        if (!(adapter instanceof hua)) {
            zta ztaVar = ((kua) this.d).f1[0];
            ArrayList arrayList = ztaVar.a;
            int i2 = i - ztaVar.m;
            if (i2 < 0 || i2 >= arrayList.size()) {
                return null;
            }
            return arrayList.get(i2);
        }
        hua huaVar = (hua) adapter;
        ArrayList arrayList2 = huaVar.r;
        if (i < arrayList2.size()) {
            return arrayList2.get(i);
        }
        int size = i - arrayList2.size();
        rhb rhbVar = huaVar.s;
        if (rhbVar == null || size >= rhbVar.i.size()) {
            return null;
        }
        return huaVar.s.i.get(size);
    }

    @Override // rjb
    public final void o(ArrayList arrayList) {
        ftc ftcVar = (ftc) this.d;
        if (ftcVar.b == ((wjb) this.c)) {
            ftcVar.g = arrayList;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        p0a p0aVar = (p0a) this.b;
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        nxa nxaVar = p0aVar.a;
        synchronized (nxaVar) {
            nxaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    @Override // rjb
    public final void r(long j, long j2, boolean z) {
        ((rd1) this.b).h(j, j2, z);
    }

    @Override // sc5
    public final void r0(Canvas canvas, View view, long j) {
        ((qra) this.b).h.drawChild(canvas, view, j);
    }

    public final ColorStateList s(int i) {
        int resourceId;
        ColorStateList e2;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (e2 = td.e((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : e2;
    }

    @Override // rjb
    public final void t() {
        ftc ftcVar = (ftc) this.d;
        if (ftcVar.b != ((wjb) this.c)) {
            return;
        }
        ftcVar.i();
        ftcVar.a.a();
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 1:
                return (String) this.b;
            case 26:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                awb awbVar = (awb) this.c;
                while (true) {
                    awbVar = (awb) awbVar.c;
                    if (awbVar == null) {
                        sb.append('}');
                        return sb.toString();
                    }
                    Object obj = awbVar.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r4.length() - 1);
                    }
                    str = ", ";
                }
                break;
            case 29:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                on9 on9Var = (on9) ((on9) this.c).d;
                while (on9Var != null) {
                    Object obj2 = on9Var.c;
                    sb2.append(str);
                    String str2 = (String) on9Var.b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r4.length() - 1);
                    }
                    on9Var = (on9) on9Var.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final Drawable u(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : q5e.a((Context) this.b, resourceId);
    }

    @Override // oc5
    public final void w() {
        ((qra) this.b).h.J1();
        kua kuaVar = (kua) this.d;
        kuaVar.C();
        x45 x45Var = kuaVar.T1;
        if (x45Var != null) {
            x45Var.g();
        }
    }

    public final Drawable x(int i) {
        int resourceId;
        Drawable f;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        fq a = fq.a();
        Context context = (Context) this.b;
        synchronized (a) {
            f = a.a.f(resourceId, context, true);
        }
        return f;
    }

    @Override // oc5
    public final void y(float f, float f2, int i, int i2) {
        qra qraVar = (qra) this.b;
        qraVar.s.x1(i);
        kua.K1(qraVar, qraVar.h.getWidth());
        qraVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        qraVar.s.g1(i2, Math.round(f) - qraVar.h.getPaddingTop());
    }

    public final Typeface z(int i, int i2, ir irVar) {
        ir irVar2;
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
            ThreadLocal threadLocal = so9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String charSequence2 = charSequence.toString();
                if (!charSequence2.startsWith("res/")) {
                    irVar.e();
                    return null;
                }
                int i3 = typedValue.assetCookie;
                up6 up6Var = okc.b;
                Typeface typeface = (Typeface) up6Var.a(okc.b(resources, resourceId, charSequence2, i3, i2));
                byte b = 16;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new yc9(irVar, typeface, b));
                    return typeface;
                }
                try {
                    if (!charSequence2.toLowerCase().endsWith(".xml")) {
                        irVar2 = irVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = okc.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                up6Var.b(okc.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new yc9(irVar2, d, b));
                            } else {
                                irVar2.e();
                            }
                            return d;
                        } catch (IOException e2) {
                            e = e2;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            irVar2.e();
                            return null;
                        } catch (XmlPullParserException e3) {
                            e = e3;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            irVar2.e();
                            return null;
                        }
                    }
                    zr4 a = l1f.a(resources.getXml(resourceId), resources);
                    if (a != null) {
                        try {
                            return okc.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, irVar);
                        } catch (IOException e4) {
                            e = e4;
                            irVar2 = irVar;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            irVar2.e();
                            return null;
                        } catch (XmlPullParserException e5) {
                            e = e5;
                            irVar2 = irVar;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            irVar2.e();
                            return null;
                        }
                    }
                    try {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        irVar.e();
                        return null;
                    } catch (IOException e6) {
                        iOException = e6;
                        irVar2 = irVar;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                        irVar2.e();
                        return null;
                    } catch (XmlPullParserException e7) {
                        xmlPullParserException = e7;
                        irVar2 = irVar;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                        irVar2.e();
                        return null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    irVar2 = irVar;
                } catch (XmlPullParserException e9) {
                    e = e9;
                    irVar2 = irVar;
                }
            }
        }
        return null;
    }

    @Override // oc5
    public final void v() {
    }

    public /* synthetic */ on9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ on9(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public on9(sk9 sk9Var) {
        this.a = (byte) 27;
        this.d = sk9Var;
        this.c = new AtomicLong((af1.b.nextLong() & 65535) * 10000);
    }

    public on9(k9a k9aVar, mff mffVar) {
        this.a = (byte) 23;
        this.c = mffVar;
        raf.h(k9aVar);
        this.b = k9aVar;
    }

    public on9(String str, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                on9 on9Var = new on9((byte) 28);
                this.c = on9Var;
                this.d = on9Var;
                this.b = str;
                break;
            default:
                awb awbVar = new awb((byte) 12, false);
                this.c = awbVar;
                this.d = awbVar;
                this.b = str;
                break;
        }
    }

    public on9(lvc lvcVar, kvc kvcVar, t43 t43Var) {
        this.a = (byte) 19;
        lvcVar.getClass();
        kvcVar.getClass();
        t43Var.getClass();
        this.b = lvcVar;
        this.c = kvcVar;
        this.d = t43Var;
    }

    public on9(String str, Boolean bool, je1 je1Var, String str2) {
        this.a = (byte) 12;
        this.b = str;
        this.c = str2;
        this.d = je1Var;
    }

    public /* synthetic */ on9(byte b) {
        this.a = b;
    }

    public on9(View view) {
        this.a = (byte) 17;
        this.d = view;
        rrc rrcVar = new rrc(this, view);
        this.b = rrcVar;
        view.addOnLayoutChangeListener(rrcVar);
    }

    public on9(String str, ep9[] ep9VarArr) {
        this.a = (byte) 1;
        System.currentTimeMillis();
        this.b = str;
        this.c = ep9VarArr;
        this.d = null;
    }

    public on9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 9;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public on9(Context context, TypedArray typedArray) {
        this.a = (byte) 11;
        this.b = context;
        this.c = typedArray;
    }

    public on9(Context context, LocationManager locationManager) {
        this.a = (byte) 15;
        this.d = new erb();
        this.b = context;
        this.c = locationManager;
    }

    public on9(dm4 dm4Var, FirebaseMessaging firebaseMessaging, lm4 lm4Var) {
        this.a = (byte) 13;
        this.b = lm4Var;
        this.c = dm4Var;
        this.d = firebaseMessaging;
    }

    public on9() {
        this.a = (byte) 5;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public on9(View view, rwc rwcVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 20;
        id idVar = new id(this, (byte) 21);
        this.b = view;
        this.c = rwcVar;
        view.addOnAttachStateChangeListener(idVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(rwcVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(rwcVar);
        }
    }

    public on9(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 10;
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
        this.c = p(objArr, iArr);
        this.d = p(objArr2, iArr);
    }

    public on9(kua kuaVar, qra qraVar) {
        this.a = (byte) 8;
        this.d = kuaVar;
        this.c = new q22();
        this.b = qraVar;
    }

    @Override // sc5
    public final void l(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
