// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaExtractor;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ul9 implements q22, e79, d79, SuccessContinuation, rhb, t18, OnCompleteListener, pj9, jeg, ifg, dbg {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ul9(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 9;
        this.c = attributes;
        String k = uqb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new sqb(k));
            return;
        }
        String k2 = uqb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                sqb sqbVar = (sqb) hashMap.get(str.trim());
                if (sqbVar != null) {
                    ((ArrayList) this.b).add(sqbVar);
                }
            }
        }
    }

    public static ul9 j(char c) {
        return new ul9(new h39(new sl1(c, (byte) 0), (byte) 16));
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    @Override // rhb
    public final Closeable T(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override // q22
    public final boolean Z() {
        return false;
    }

    @Override // dbg
    public final void a(Bitmap bitmap) {
        i2i i2iVar = (i2i) this.b;
        i2iVar.b = bitmap;
        xai xaiVar = (xai) this.c;
        xaiVar.l = i2iVar;
        xaiVar.b();
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        d9g d9gVar = new d9g((if4) this.b, (TaskCompletionSource) obj2, (byte) 1);
        u8g u8gVar = (u8g) ((t9g) obj).k();
        rp rpVar = (rp) this.c;
        Parcel c = u8gVar.c();
        i8g.c(c, d9gVar);
        i8g.b(c, rpVar);
        c.writeStrongBinder(null);
        u8gVar.d(c, 2);
    }

    public final void b(int i, int i2, int i3) {
        j11[] j11VarArr = (j11[]) this.b;
        j11 j11Var = new j11();
        j11Var.e = null;
        j11VarArr[i] = j11Var;
        j11Var.c = i2;
        j11Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            j11Var.a = j;
            j11Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        b(i4, i2, i5);
        int i6 = i4 + 1;
        b(i6, i2 + i5, i3 - i5);
        j11 j11Var2 = j11VarArr[i];
        j11 j11Var3 = j11VarArr[i4];
        j11Var3.getClass();
        j11 j11Var4 = j11VarArr[i6];
        j11Var4.getClass();
        j11Var2.getClass();
        j11Var2.a = Math.max(j11Var3.a, j11Var4.a);
        j11VarArr[i].b = Math.min(j11VarArr[i4].b, j11VarArr[i6].b);
    }

    public final void c(j11 j11Var, int i) {
        j11Var.e = Integer.valueOf(i);
        int i2 = j11Var.c;
        long j = i;
        j11Var.a = j;
        j11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override // rhb
    public final boolean d() {
        return false;
    }

    public final View e(int i, int i2, int i3, int i4) {
        s22 s22Var = (s22) this.c;
        ohf ohfVar = (ohf) this.b;
        int E = ohfVar.E();
        int L = ohfVar.L();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View R = ohfVar.R(i);
            int j = ohfVar.j(R);
            int a0 = ohfVar.a0(R);
            s22Var.b = E;
            s22Var.c = L;
            s22Var.d = j;
            s22Var.e = a0;
            if (i3 != 0) {
                s22Var.a = i3;
                if (s22Var.a()) {
                    return R;
                }
            }
            if (i4 != 0) {
                s22Var.a = i4;
                if (s22Var.a()) {
                    view = R;
                }
            }
            i += i5;
        }
        return view;
    }

    public final String f(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((sqb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? uqb.k(str, (Attributes) this.c) : str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer g(String str) {
        String f = f(str);
        if (f == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(f.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = uqb.a;
            String lowerCase = f.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    @Override // e79
    public final Object get() {
        switch (this.a) {
            case 2:
                rpf rpfVar = new rpf();
                yji yjiVar = new yji((byte) 29);
                Object obj = ((x33) this.b).get();
                e79 e79Var = (e79) this.c;
                return new a2a(rpfVar, yjiVar, ub0.f, (g4a) obj, e79Var);
            default:
                return new zja((upe) ((d79) this.b).get(), (acf) ((d79) this.c).get());
        }
    }

    public final int h() {
        return ((y4f) this.c).s.w;
    }

    public final boolean i(View view) {
        s22 s22Var = (s22) this.c;
        ohf ohfVar = (ohf) this.b;
        int E = ohfVar.E();
        int L = ohfVar.L();
        int j = ohfVar.j(view);
        int a0 = ohfVar.a0(view);
        s22Var.b = E;
        s22Var.c = L;
        s22Var.d = j;
        s22Var.e = a0;
        s22Var.a = 24579;
        return s22Var.a();
    }

    @Override // ifg
    public final void i0(String str, long j, int i, w2g w2gVar, long j2, long j3) {
        int i2;
        bfg bfgVar = (bfg) this.c;
        if (((ifg) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(bfgVar.i)};
                zl6 zl6Var = bfgVar.a;
                Log.w(zl6Var.a, zl6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((sj9) bfgVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((rj9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((ifg) this.b).i0(str, j, i2, w2gVar, j2, j3);
        }
    }

    @Override // q22
    public final void k(o1 o1Var) {
        ex7.f(((qq9) this.c).getCurrentAccount()).d(o1Var);
    }

    public final void l(int i) {
        j11[] j11VarArr = (j11[]) this.b;
        j11 j11Var = j11VarArr[i];
        Integer num = (Integer) j11Var.e;
        if (num != null) {
            int i2 = i << 1;
            c(j11VarArr[i2], num.intValue());
            c(j11VarArr[i2 + 1], ((Integer) j11Var.e).intValue());
            j11Var.e = null;
        }
    }

    @Override // rhb
    public final String m() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    public final long n(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return o(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long o(int i, int i2, int i3) {
        j11 j11Var = ((j11[]) this.b)[i];
        if (((Integer) j11Var.e) != null) {
            int i4 = j11Var.c;
            int i5 = j11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = j11Var.c;
        int i7 = j11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return j11Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        l(i);
        int i8 = i << 1;
        return Math.max(o(i8, i2, i3), o(i8 + 1, i2, i3));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.a) {
            case 16:
                l5g l5gVar = (l5g) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (l5gVar.f) {
                    l5gVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((uk9) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final long p(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return q(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long q(int i, int i2, int i3) {
        j11 j11Var = ((j11[]) this.b)[i];
        if (((Integer) j11Var.e) != null) {
            int i4 = j11Var.c;
            int i5 = j11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = j11Var.c;
        int i7 = j11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return j11Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        l(i);
        int i8 = i << 1;
        return Math.min(q(i8, i2, i3), q(i8 + 1, i2, i3));
    }

    public final void r(boolean z) {
        y4f y4fVar = (y4f) this.c;
        qx qxVar = y4fVar.n;
        if (z) {
            gh9 adapter = qxVar.getAdapter();
            seb sebVar = y4fVar.w;
            if (adapter == sebVar) {
                return;
            } else {
                qxVar.setAdapter(sebVar);
            }
        } else {
            gh9 adapter2 = qxVar.getAdapter();
            x4f x4fVar = y4fVar.s;
            if (adapter2 == x4fVar) {
                return;
            } else {
                qxVar.setAdapter(x4fVar);
            }
        }
        if (qxVar.getAdapter().b() > 0) {
            y4fVar.r.h1(0, nm.M(58.0f) + (-qxVar.getPaddingTop()) + y4fVar.I, false);
        }
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        qq9 qq9Var = (qq9) this.c;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            fs9 fs9Var = qq9Var.T;
            nm0 nm0Var = fs9Var.m4;
            fs9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof bw6) {
                    fs9 fs9Var2 = qq9Var.T;
                    if (nm0Var != null) {
                        fs9Var2.Y1(nm0Var, (bw6) obj);
                    } else {
                        fs9Var2.j2((bw6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        qq9Var.T.m4 = null;
        w22Var.W(true);
    }

    public final List s(CharSequence charSequence) {
        charSequence.getClass();
        dza dzaVar = new dza((h39) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (dzaVar.hasNext()) {
            arrayList.add((String) dzaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final synchronized void t(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    tgg.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    tgg.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.c = newWakeLock;
                    newWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        FileWriter fileWriter;
        w89 w89Var = (w89) this.c;
        JSONObject jSONObject = (JSONObject) ((e23) ((d57) this.b).d).a.submit(new sl(this, (byte) 3)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            ila h0 = ((v87) w89Var.d).h0(jSONObject);
            sw9 sw9Var = (sw9) w89Var.e;
            long j = h0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) sw9Var.b);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        fp2.b(fileWriter, "Failed to close settings writer.");
                        w89.e("Loaded settings: ", jSONObject);
                        String str = ((cma) w89Var.c).f;
                        SharedPreferences.Editor edit = ((Context) w89Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        w89Var.a.set(h0);
                        ((TaskCompletionSource) ((AtomicReference) w89Var.h).get()).trySetResult(h0);
                        return Tasks.forResult(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    fp2.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                fp2.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            fp2.b(fileWriter, "Failed to close settings writer.");
            w89.e("Loaded settings: ", jSONObject);
            String str2 = ((cma) w89Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) w89Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            w89Var.a.set(h0);
            ((TaskCompletionSource) ((AtomicReference) w89Var.h).get()).trySetResult(h0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                return "Bounds{lower=" + ((ex5) this.b) + " upper=" + ((ex5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override // ifg
    public final void v(String str, long j, long j2, long j3) {
        ifg ifgVar = (ifg) this.b;
        if (ifgVar != null) {
            ifgVar.v(str, j, j2, j3);
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        ajf ajfVar = (ajf) this.c;
        b4g i = cif.i(view, b4gVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = ajfVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            b4g b = cif.b(ajfVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // jeg
    public final Object zzp() {
        jcg jcgVar = (jcg) this.b;
        vbg vbgVar = (vbg) this.c;
        vbgVar.getClass();
        Map a = jcg.e() ? ((Boolean) jcg.c(new hx5("gms:phenotype:phenotype_flag:debug_disable_caching", false))).booleanValue() : false ? vbgVar.a() : vbgVar.e;
        if (a == null) {
            synchronized (vbgVar.d) {
                HashMap hashMap = vbgVar.e;
                a = hashMap;
                if (hashMap == null) {
                    HashMap a2 = vbgVar.a();
                    vbgVar.e = a2;
                    a = a2;
                }
            }
        }
        if (a == null) {
            a = Collections.EMPTY_MAP;
        }
        return (String) a.get(jcgVar.b);
    }

    @Override // q22
    public final void B0() {
    }

    @Override // q22
    public final void o0() {
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }

    public /* synthetic */ ul9(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public /* synthetic */ ul9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ul9(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ul9(uk9 uk9Var, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 19;
        this.b = taskCompletionSource;
        Objects.requireNonNull(uk9Var);
        this.c = uk9Var;
    }

    public ul9(sbg sbgVar) {
        this.a = (byte) 28;
        this.c = new odf();
        this.b = sbgVar;
        d8i.k();
    }

    public ul9(long[] jArr) {
        this.a = (byte) 3;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new j11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            b(1, 0, jArr.length);
        }
    }

    public ul9(ExecutorService executorService) {
        this.a = (byte) 0;
        this.c = new bu(0);
        this.b = executorService;
    }

    public ul9(h39 h39Var) {
        this.a = (byte) 6;
        pl1 pl1Var = pl1.f;
        this.c = h39Var;
        this.b = pl1Var;
    }

    public ul9(ohf ohfVar) {
        this.a = (byte) 11;
        this.b = ohfVar;
        s22 s22Var = new s22();
        s22Var.a = 0;
        this.c = s22Var;
    }

    public ul9(byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                break;
            default:
                this.b = new hcf();
                break;
        }
    }

    public ul9(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 15;
        this.b = k3g.f(bounds);
        this.c = k3g.e(bounds);
    }

    public ul9(ajf ajfVar) {
        this.a = (byte) 12;
        this.c = ajfVar;
        this.b = new Rect();
    }

    public /* synthetic */ ul9(byte b, boolean z) {
        this.a = b;
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
