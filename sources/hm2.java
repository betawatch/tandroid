// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Point;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hm2 implements w19, gn5, vf7, v19, yf9, xq2, u2a, khb {
    public static final ey6 h = new ey6((byte) 4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public hm2(int[] iArr, int i, w38[] w38VarArr) {
        gm2 gm2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = w38VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int z = (z(Color.red(i3), 8, 5) << 10) | (z(Color.green(i3), 8, 5) << 5) | z(Color.blue(i3), 8, 5);
            iArr[i2] = z;
            iArr2[z] = iArr2[z] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0) {
                int rgb = Color.rgb(z((i5 >> 10) & 31, 5, 8), z((i5 >> 5) & 31, 5, 8), z(i5 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                en2.j(rgb, fArr);
                if (N(fArr)) {
                    iArr2[i5] = 0;
                }
            }
            if (iArr2[i5] > 0) {
                i4++;
            }
        }
        int[] iArr3 = new int[i4];
        this.b = iArr3;
        int i6 = 0;
        for (int i7 = 0; i7 < 32768; i7++) {
            if (iArr2[i7] > 0) {
                iArr3[i6] = i7;
                i6++;
            }
        }
        if (i4 <= i) {
            this.d = new ArrayList();
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = iArr3[i8];
                ((ArrayList) this.d).add(new y38(Color.rgb(z((i9 >> 10) & 31, 5, 8), z((i9 >> 5) & 31, 5, 8), z(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new gm2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (gm2Var = (gm2) priorityQueue.poll()) != null) {
            int i10 = gm2Var.b;
            int i11 = gm2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            hm2 hm2Var = gm2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                une.b("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = gm2Var.e - gm2Var.d;
            int i13 = gm2Var.g - gm2Var.f;
            int i14 = gm2Var.i - gm2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) hm2Var.b;
            int[] iArr5 = (int[]) hm2Var.c;
            x(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, gm2Var.b + 1);
            x(i15, i11, gm2Var.b, iArr4);
            int i16 = gm2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = gm2Var.b;
                if (i18 > i19) {
                    break;
                }
                i17 += iArr5[iArr4[i18]];
                if (i17 >= i16) {
                    i11 = Math.min(i19 - 1, i18);
                    break;
                }
                i18++;
            }
            gm2 gm2Var2 = new gm2(hm2Var, i11 + 1, gm2Var.b);
            gm2Var.b = i11;
            gm2Var.a();
            priorityQueue.offer(gm2Var2);
            priorityQueue.offer(gm2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            gm2 gm2Var3 = (gm2) it.next();
            hm2 hm2Var2 = gm2Var3.j;
            int[] iArr6 = (int[]) hm2Var2.b;
            int[] iArr7 = (int[]) hm2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = gm2Var3.a; i24 <= gm2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            y38 y38Var = new y38(Color.rgb(z(Math.round(i20 / f), 5, 8), z(Math.round(i22 / f), 5, 8), z(Math.round(i23 / f), 5, 8)), i21);
            if (!N(y38Var.b())) {
                arrayList.add(y38Var);
            }
        }
        this.d = arrayList;
    }

    public static void Q(hm2 hm2Var, cvi cviVar) {
        rui R;
        byte b = cviVar.e;
        if (b == 2 && ((rui) hm2Var.e) != null) {
            hm2Var.S();
        }
        if (b == 2) {
            R = new rui((rjh) hm2Var.b, (String) hm2Var.d);
            hm2Var.e = R;
        } else {
            R = hm2Var.R();
            hm2Var.e = R;
        }
        z6i.h(R);
        cviVar.d = R.h;
        R.b.add(cviVar);
    }

    public static Exception u(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void x(int i, int i2, int i3, int[] iArr) {
        if (i == -2) {
            while (i2 <= i3) {
                int i4 = iArr[i2];
                iArr[i2] = (((i4 >> 5) & 31) << 10) | (((i4 >> 10) & 31) << 5) | (i4 & 31);
                i2++;
            }
            return;
        }
        if (i == -1) {
            while (i2 <= i3) {
                int i5 = iArr[i2];
                iArr[i2] = ((i5 & 31) << 10) | (((i5 >> 5) & 31) << 5) | ((i5 >> 10) & 31);
                i2++;
            }
        }
    }

    public static int z(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r10 == null) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.io.FileOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(int i, int i2, Intent intent) {
        FileOutputStream fileOutputStream;
        y4g y4gVar = (y4g) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(le4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f1 = pm.f1();
                    Bitmap H = sq5.H(null, intent.getData(), (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    y4gVar.h((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            pm.e((String) this.b);
            try {
                try {
                    this.f = new File(le4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f12 = pm.f1();
                    Bitmap H2 = sq5.H((String) this.b, null, (float) f12.x, (float) f12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        y4gVar.h((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        qe4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                        }
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream2 != null) {
                }
                throw th;
            }
            try {
                r10.close();
            } catch (Exception e5) {
                qe4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void B() {
        o2a o2aVar = (o2a) this.b;
        er2 er2Var = (er2) o2aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            er2Var.getClass();
            er2Var.t(new xfg(er2Var, (byte) 0));
            if (((qqf) er2Var.a) == null) {
                er2.s(o2aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void C() {
        er2 er2Var = (er2) ((o2a) this.b).b;
        qqf qqfVar = (qqf) er2Var.a;
        if (qqfVar == null) {
            while (!((LinkedList) er2Var.b).isEmpty() && ((xfg) ((LinkedList) er2Var.b).getLast()).a() >= 1) {
                ((LinkedList) er2Var.b).removeLast();
            }
        } else {
            try {
                t9i t9iVar = (t9i) qqfVar.c;
                t9iVar.V(t9iVar.R(), 5);
            } catch (RemoteException e) {
                scg.j(e);
            }
        }
    }

    public final void D() {
        if (!((gf3) this.f).x) {
            ((pmf) this.d).f(new ze3((gf3) this.f, (byte) 3), true);
        } else {
            ((Executor) this.b).execute(new qb3(this.c, (byte) 4));
            y93.c();
        }
    }

    public final void E() {
        er2 er2Var = (er2) ((o2a) this.b).b;
        qqf qqfVar = (qqf) er2Var.a;
        if (qqfVar == null) {
            while (!((LinkedList) er2Var.b).isEmpty() && ((xfg) ((LinkedList) er2Var.b).getLast()).a() >= 5) {
                ((LinkedList) er2Var.b).removeLast();
            }
        } else {
            try {
                t9i t9iVar = (t9i) qqfVar.c;
                t9iVar.V(t9iVar.R(), 4);
            } catch (RemoteException e) {
                scg.j(e);
            }
        }
    }

    @Override // khb
    public final long F(int i) {
        return ((long[]) this.c)[i];
    }

    public final void G() {
        er2 er2Var = (er2) ((o2a) this.b).b;
        er2Var.getClass();
        er2Var.t(new xfg(er2Var, (byte) 1));
    }

    public final synchronized void H(n9f n9fVar) {
        a7i.q(((AtomicInteger) this.e).getAndDecrement() > 0);
        wr a = ((n9f) this.f).a();
        if (!Objects.equals(n9fVar.b, ((n9f) this.d).b)) {
            String n = rj7.n(n9fVar.b);
            a7i.h(n == null || rj7.i(n), "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(n9fVar.c, ((n9f) this.d).c)) {
            a.t(n9fVar.c);
        }
        int i = n9fVar.a;
        n9f n9fVar2 = (n9f) this.d;
        if (i != n9fVar2.a) {
            a.a = i;
        }
        int i2 = n9fVar.d;
        if (i2 != n9fVar2.d) {
            a.b = i2;
        }
        n9f e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((n9f) this.d).equals((n9f) this.f)) {
            ((zjb) this.c).f(new ly3(this, e, (byte) 15));
        }
    }

    public final void I() {
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.d;
        byte b = 11;
        if (wallpapersListActivity == null) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) this.c).startActivityForResult(intent, 11);
            return;
        }
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        if (parentActivity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                    parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, 4);
                    return;
                }
            } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        ad8 ad8Var = new ad8(2, false, false, null);
        ad8Var.I = false;
        ad8Var.b0 = new ina(this, b);
        wallpapersListActivity.presentFragment(ad8Var);
    }

    public final void J(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            ymi.a("String array is empty and is ignored by put method.");
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < Math.min(strArr2.length, 100); i2++) {
            String str2 = strArr2[i2];
            strArr2[i] = str2;
            if (strArr2[i2] == null) {
                StringBuilder sb = new StringBuilder(59);
                sb.append("String at ");
                sb.append(i2);
                sb.append(" is null and is ignored by put method.");
                ymi.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    ymi.a(sb2.toString());
                    String str3 = strArr2[i];
                    if (str3.length() > 20000) {
                        if (Character.isHighSurrogate(str3.charAt(19999)) && Character.isLowSurrogate(str3.charAt(20000))) {
                            i3 = 19999;
                        }
                        str3 = str3.substring(0, i3);
                    }
                    strArr2[i] = str3;
                }
                i++;
            }
        }
        if (i > 0) {
            Object[] objArr = (String[]) Arrays.copyOfRange(strArr2, 0, i);
            if (objArr.length >= 100) {
                ymi.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    public final Task K() {
        Task forException;
        int i;
        boolean v = v();
        final byte b = 1;
        if (v && ((hj7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new yv7("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((zk4) ((al4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: x45
                public final /* synthetic */ hm2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    hm2 hm2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hm2.u(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            rk4 rk4Var = (rk4) hm2Var.c;
                            rk4Var.a();
                            gl4 gl4Var = rk4Var.c;
                            String str3 = gl4Var.a;
                            rk4Var.a();
                            kd9 kd9Var = new kd9(hj7.b(rk4Var), gl4Var.b, str3, str, str2);
                            fd4 fd4Var = (fd4) hm2Var.b;
                            wqe b4 = xqe.b();
                            b4.c = new sa4[]{iyg.a};
                            b4.a = new rpg(fd4Var, kd9Var, (byte) 6);
                            b4.d = (char) 39001;
                            return fd4Var.e(0, b4.a()).continueWith(executorService, new wb3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(hm2.u(task)) : ((zk4) ((al4) hm2Var.d)).e().continueWithTask(executorService, new wb3(hm2Var, ((wb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: x45
                public final /* synthetic */ hm2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    hm2 hm2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(hm2.u(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            rk4 rk4Var = (rk4) hm2Var.c;
                            rk4Var.a();
                            gl4 gl4Var = rk4Var.c;
                            String str3 = gl4Var.a;
                            rk4Var.a();
                            kd9 kd9Var = new kd9(hj7.b(rk4Var), gl4Var.b, str3, str, str2);
                            fd4 fd4Var = (fd4) hm2Var.b;
                            wqe b4 = xqe.b();
                            b4.c = new sa4[]{iyg.a};
                            b4.a = new rpg(fd4Var, kd9Var, (byte) 6);
                            b4.d = (char) 39001;
                            return fd4Var.e(0, b4.a()).continueWith(executorService, new wb3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(hm2.u(task)) : ((zk4) ((al4) hm2Var.d)).e().continueWithTask(executorService, new wb3(hm2Var, ((wb0) task.getResult()).a));
                    }
                }
            });
        }
        sq sqVar = (sq) this.e;
        String b3 = hj7.b((rk4) sqVar.a);
        Bundle bundle = new Bundle();
        try {
            sqVar.n(b3, bundle, v);
            bu9 bu9Var = (bu9) sqVar.c;
            nq3 nq3Var = nq3.d;
            eui euiVar = bu9Var.c;
            if (euiVar.b() >= 12000000) {
                nti t = nti.t(bu9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new joi(i, 1, bundle, (byte) 1)).continueWith(nq3Var, rhf.b);
            } else if (euiVar.a() != 0) {
                Task d = bu9Var.d(bundle);
                mqg mqgVar = new mqg();
                mqgVar.a = bu9Var;
                mqgVar.b = bundle;
                forException = d.continueWithTask(nq3Var, mqgVar);
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new mc(b), new tk4(sqVar));
    }

    public final void L() {
        fc3 fc3Var = (fc3) this.b;
        synchronized (fc3Var) {
            fc3Var.d = true;
        }
    }

    public final Set M(Class cls) {
        return c(k59.a(cls));
    }

    public final boolean N(float[] fArr) {
        w38[] w38VarArr = (w38[]) this.e;
        if (w38VarArr != null && w38VarArr.length > 0) {
            for (w38 w38Var : w38VarArr) {
                w38Var.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (f2 < 10.0f || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void O(Uri uri) {
        kch kchVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            P();
            return;
        }
        if (uri.equals((Uri) this.d)) {
            return;
        }
        P();
        this.d = uri;
        sp5 sp5Var = (sp5) this.c;
        int i2 = sp5Var.b;
        if (i2 == 0 || (i = sp5Var.c) == 0) {
            kchVar = new kch(context, 0, 0, this);
            this.e = kchVar;
        } else {
            kchVar = new kch(context, i2, i, this);
            this.e = kchVar;
        }
        Uri uri2 = (Uri) this.d;
        z6i.h(uri2);
        kchVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void P() {
        kch kchVar = (kch) this.e;
        if (kchVar != null) {
            kchVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final rui R() {
        if (((rui) this.e) == null) {
            rui ruiVar = new rui((rjh) this.b, (String) this.d);
            this.e = ruiVar;
            ruiVar.b(1);
        }
        return (rui) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void S() {
        int i;
        ehi ehiVar;
        int i2;
        long j;
        rui ruiVar = (rui) this.e;
        if (ruiVar != null) {
            Map map = ruiVar.e;
            List<smi> list = ruiVar.d;
            List<jjg> list2 = ruiVar.c;
            List<cvi> list3 = ruiVar.b;
            oe1 oe1Var = ruiVar.j;
            if (oe1Var != null) {
                oe1Var.l = null;
                ruiVar.j = null;
            }
            long j2 = ruiVar.i;
            ehi m = ghi.m();
            m.c();
            ghi.t((ghi) m.b, j2);
            String str = ruiVar.l;
            if (str != null) {
                m.c();
                ghi.y((ghi) m.b, str);
            }
            String str2 = ruiVar.m;
            if (str2 != null) {
                m.c();
                ghi.u((ghi) m.b, str2);
            }
            ogi l = qgi.l();
            String str3 = rui.o;
            l.c();
            qgi.n((qgi) l.b, str3);
            String str4 = ruiVar.g;
            l.c();
            qgi.m((qgi) l.b, str4);
            qgi qgiVar = (qgi) l.a();
            m.c();
            ghi.r((ghi) m.b, qgiVar);
            ax2 ax2Var = ruiVar.a;
            rhi l2 = thi.l();
            Object zza = ax2Var.zza();
            if (zza != null) {
                nji l3 = pji.l();
                l3.c();
                pji.m((pji) l3.b, (String) zza);
                pji pjiVar = (pji) l3.a();
                l2.c();
                thi.m((thi) l2.b, pjiVar);
            }
            String str5 = ruiVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ii6 ii6Var = rui.n;
                    Log.w(ii6Var.a, ii6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                thi.n((thi) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (cvi cviVar : list3) {
                    cviVar.getClass();
                    nhi l4 = phi.l();
                    byte b = cviVar.e;
                    l4.c();
                    phi.p((phi) l4.b, b);
                    int i3 = (int) (cviVar.b - cviVar.d);
                    l4.c();
                    phi.m((phi) l4.b, i3);
                    Integer num = cviVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        phi.n((phi) l4.b, intValue);
                    }
                    Boolean bool = cviVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        phi.o((phi) l4.b, booleanValue);
                    }
                    arrayList.add((phi) l4.a());
                }
                l2.c();
                thi.o((thi) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (jjg jjgVar : list2) {
                    jjgVar.getClass();
                    aii l5 = cii.l();
                    int i5 = (int) (jjgVar.b - jjgVar.c);
                    l5.c();
                    cii.m((cii) l5.b, i5);
                    byte b2 = jjgVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    cii.n((cii) l5.b, i6);
                    arrayList2.add((cii) l5.a());
                }
                i = 1;
                l2.c();
                thi.q((thi) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                ehiVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (smi smiVar : list) {
                    String str6 = smiVar.a;
                    jhi l6 = lhi.l();
                    switch (str6.hashCode()) {
                        case -1189611734:
                            if (str6.equals("queueInsert")) {
                                i2 = 13;
                                break;
                            }
                            i2 = i;
                            break;
                        case -1109843021:
                            if (str6.equals("launch")) {
                                i2 = 22;
                                break;
                            }
                            i2 = i;
                            break;
                        case -940430091:
                            if (str6.equals("queueRemove")) {
                                i2 = 15;
                                break;
                            }
                            i2 = i;
                            break;
                        case -936597225:
                            if (str6.equals("queueFetchItems")) {
                                i2 = 19;
                                break;
                            }
                            i2 = i;
                            break;
                        case -930425472:
                            if (str6.equals("setPlaybackDevices")) {
                                i2 = 23;
                                break;
                            }
                            i2 = i;
                            break;
                        case -921113364:
                            if (str6.equals("volume-mute")) {
                                i2 = 9;
                                break;
                            }
                            i2 = i;
                            break;
                        case -900560382:
                            if (str6.equals("skipAd")) {
                                i2 = 21;
                                break;
                            }
                            i2 = i;
                            break;
                        case -892481550:
                            if (str6.equals("status")) {
                                i2 = 10;
                                break;
                            }
                            i2 = i;
                            break;
                        case -844665542:
                            if (str6.equals("queueUpdate")) {
                                i2 = 14;
                                break;
                            }
                            i2 = i;
                            break;
                        case -810883302:
                            if (str6.equals("volume")) {
                                i2 = 7;
                                break;
                            }
                            i2 = i;
                            break;
                        case -402284771:
                            if (str6.equals("setPlaybackRate")) {
                                i2 = 20;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3327206:
                            if (str6.equals("load")) {
                                i2 = i4;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3363353:
                            if (str6.equals("mute")) {
                                i2 = 8;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3443508:
                            if (str6.equals("play")) {
                                i2 = 3;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3526264:
                            if (str6.equals("seek")) {
                                i2 = 6;
                                break;
                            }
                            i2 = i;
                            break;
                        case 3540994:
                            if (str6.equals("stop")) {
                                i2 = 5;
                                break;
                            }
                            i2 = i;
                            break;
                        case 106440182:
                            if (str6.equals("pause")) {
                                i2 = 4;
                                break;
                            }
                            i2 = i;
                            break;
                        case 525402049:
                            if (str6.equals("queueFetchItemRange")) {
                                i2 = 18;
                                break;
                            }
                            i2 = i;
                            break;
                        case 913357482:
                            if (str6.equals("queueReorder")) {
                                i2 = 16;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1148867366:
                            if (str6.equals("trackStyle")) {
                                i2 = 12;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1451542318:
                            if (str6.equals("activeTracks")) {
                                i2 = 11;
                                break;
                            }
                            i2 = i;
                            break;
                        case 1873161788:
                            if (str6.equals("queueFetchItemIds")) {
                                i2 = 17;
                                break;
                            }
                            i2 = i;
                            break;
                        default:
                            i2 = i;
                            break;
                    }
                    l6.c();
                    lhi.q((lhi) l6.b, i2);
                    int i7 = (int) smiVar.b;
                    l6.c();
                    lhi.m((lhi) l6.b, i7);
                    int i8 = smiVar.c;
                    l6.c();
                    lhi.n((lhi) l6.b, i8);
                    int i9 = (int) (smiVar.d - smiVar.f);
                    l6.c();
                    lhi.o((lhi) l6.b, i9);
                    int i10 = (int) (smiVar.e - smiVar.f);
                    l6.c();
                    lhi.p((lhi) l6.b, i10);
                    arrayList3.add((lhi) l6.a());
                    m = m;
                    i4 = 2;
                }
                ehiVar = m;
                l2.c();
                thi.p((thi) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (ujg ujgVar : map.values()) {
                    ujgVar.getClass();
                    vhi l7 = xhi.l();
                    byte b3 = ujgVar.e;
                    l7.c();
                    xhi.p((xhi) l7.b, b3);
                    int i11 = ujgVar.d.get();
                    l7.c();
                    xhi.m((xhi) l7.b, i11);
                    int i12 = (int) (ujgVar.a - ujgVar.c);
                    l7.c();
                    xhi.n((xhi) l7.b, i12);
                    int i13 = (int) (ujgVar.b - ujgVar.c);
                    l7.c();
                    xhi.o((xhi) l7.b, i13);
                    arrayList4.add((xhi) l7.a());
                }
                l2.c();
                thi.r((thi) l2.b, arrayList4);
            }
            thi thiVar = (thi) l2.a();
            ehiVar.c();
            ghi.q((ghi) ehiVar.b, thiVar);
            ruiVar.f.a((ghi) ehiVar.a(), ws7.J3);
            this.e = null;
        }
    }

    @Override // khb
    public final List Z(long j) {
        odf odfVar = (odf) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        odfVar.g(j, odfVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        odfVar.i(j, false, odfVar.h, treeMap);
        odfVar.h(j, map, hashMap, odfVar.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) hashMap2.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                rdf rdfVar = (rdf) hashMap.get(pair.first);
                rdfVar.getClass();
                arrayList2.add(new v43(null, null, null, decodeByteArray, rdfVar.c, 0, rdfVar.e, rdfVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, rdfVar.f, rdfVar.g, false, -16777216, rdfVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            rdf rdfVar2 = (rdf) hashMap.get(entry.getKey());
            rdfVar2.getClass();
            u43 u43Var = (u43) entry.getValue();
            CharSequence charSequence = u43Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (hg3 hg3Var : (hg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(hg3Var), spannableStringBuilder.getSpanEnd(hg3Var), (CharSequence) "");
            }
            for (int i2 = 0; i2 < spannableStringBuilder.length(); i2++) {
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i6 = 0; i6 < spannableStringBuilder.length() - 1; i6++) {
                if (spannableStringBuilder.charAt(i6) == '\n') {
                    int i7 = i6 + 1;
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        spannableStringBuilder.delete(i7, i6 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
                if (spannableStringBuilder.charAt(i8) == ' ') {
                    int i9 = i8 + 1;
                    if (spannableStringBuilder.charAt(i9) == '\n') {
                        spannableStringBuilder.delete(i8, i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = rdfVar2.c;
            int i10 = rdfVar2.d;
            u43Var.e = f;
            u43Var.f = i10;
            u43Var.g = rdfVar2.e;
            u43Var.h = rdfVar2.b;
            u43Var.l = rdfVar2.f;
            float f2 = rdfVar2.i;
            int i11 = rdfVar2.h;
            u43Var.k = f2;
            u43Var.j = i11;
            u43Var.p = rdfVar2.j;
            arrayList2.add(u43Var.a());
        }
        return arrayList2;
    }

    @Override // vf7
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.f;
        if (!launchActivity.isFinishing()) {
            sk.r0((e) c50.g(1, launchActivity.h0), null, rf6.M0(2131748717, null), null);
        }
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // xq2
    public final Object b(Class cls) {
        if (!((Set) this.b).contains(k59.a(cls))) {
            h58.e(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object b = ((xq2) this.f).b(cls);
        if (!cls.equals(b39.class)) {
            return b;
        }
        return new ji9();
    }

    @Override // xq2
    public final Set c(k59 k59Var) {
        if (((Set) this.e).contains(k59Var)) {
            return ((xq2) this.f).c(k59Var);
        }
        h58.e(k59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // xq2
    public final x19 d(Class cls) {
        return j(k59.a(cls));
    }

    @Override // khb
    public final int e(long j) {
        long[] jArr = (long[]) this.c;
        int b = pjf.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // yf9
    public final void f() {
        pm.i3(new vf9((Runnable) this.b, (j41) this.c, (Context) this.d, (wue) this.e, (byte) 2), 200L);
    }

    @Override // xq2
    public final c08 g(k59 k59Var) {
        if (((Set) this.d).contains(k59Var)) {
            return ((xq2) this.f).g(k59Var);
        }
        h58.e(k59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // w19
    public final Object get() {
        switch (this.a) {
            case 4:
                return new td3((Executor) ((w19) this.b).get(), (jj7) ((w19) this.c).get(), (oh2) ((c27) this.d).get(), (cw9) ((w19) this.e).get(), (cw9) ((w19) this.f).get());
            case 13:
                return new ne9((qye) ((v19) this.b).get(), (al4) ((v9) this.c).a, (ft) ((v19) this.d).get(), (pe9) ((v19) this.e).get(), (nfa) ((v19) this.f).get());
            default:
                return new qda((rk4) ((v9) this.b).a, (al4) ((v9) this.c).a, (rea) ((v19) this.d).get(), (d64) ((v19) this.e).get(), (ux2) ((v9) this.f).a);
        }
    }

    @Override // u2a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // vf7
    public final void h() {
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (((boolean[]) this.c)[0]) {
            return;
        }
        wu1 wu1Var = new wu1((Bundle) this.d);
        bsb bsbVar = (bsb) this.e;
        if (bsbVar instanceof fsb) {
            wu1Var.h6 = bsbVar;
        }
        ((ActionBarLayout) ((LaunchActivity) this.f).O()).S(wu1Var);
    }

    @Override // u2a
    public final int h0() {
        return 0;
    }

    @Override // yf9
    public final void i() {
        pm.i3(new e49((Runnable) this.b, (j41) this.c, (byte) 21), 200L);
    }

    @Override // xq2
    public final x19 j(k59 k59Var) {
        if (((Set) this.c).contains(k59Var)) {
            return ((xq2) this.f).j(k59Var);
        }
        h58.e(k59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // yf9
    public final void k() {
        ((Runnable) this.f).run();
    }

    @Override // xq2
    public final Object l(k59 k59Var) {
        if (((Set) this.b).contains(k59Var)) {
            return ((xq2) this.f).l(k59Var);
        }
        h58.e(k59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] m() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = s5g.b;
        BigInteger bigInteger3 = s5g.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            une.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = s5g.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            qf6.j("peer pubkey out of range");
            return null;
        }
        byte[] b2 = s5g.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = s5g.d(b2, bArr2, bArr3);
        byte[] d2 = s5g.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        qe4.b("wear-auth: built answer; session " + s5g.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[ws7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // u2a
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) ((i93) this.f).e;
        gx9 gx9Var = (gx9) this.e;
        gx9 gx9Var2 = (gx9) this.c;
        gx9 gx9Var3 = (gx9) this.d;
        boolean isAttachedToWindow = ((v2a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : c50.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            gx9Var2.e(false, isAttachedToWindow);
            gx9Var3.e(false, isAttachedToWindow);
            gx9Var.e(true, isAttachedToWindow);
            pm.Y3(gx9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            gx9Var2.e(true, isAttachedToWindow);
            gx9Var3.e(false, isAttachedToWindow);
            gx9Var.e(false, isAttachedToWindow);
            pm.Y3(gx9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            gx9Var3.c(rf6.a0("UpToFileSize", null, 2131743236, pm.j0(B, true, false)), false, true);
            gx9Var2.e(false, isAttachedToWindow);
            gx9Var3.e(true, isAttachedToWindow);
            gx9Var.e(false, isAttachedToWindow);
            pm.Y3(gx9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.j0().c = B;
            saveToGallerySettingsActivity.k0();
        }
    }

    public final void o(w3d w3dVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        fxb fxbVar = w3dVar.message;
        if (fxbVar.anchor_msg_id != 0) {
            ((ArrayList) ((t54) this.f).b).add(fxbVar);
            return;
        }
        if (!fxbVar.welcome) {
            ((ArrayList) ((t54) this.e).b).add(fxbVar);
            return;
        }
        thc b = u54.b(fxbVar);
        z77 z77Var = new z77(i, (fac) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
        b.edit_date = ConnectionsManager.getInstance(i).getCurrentTime();
        b.flags |= 32768;
        ((oh2) this.c).G(fxbVar, b, z77Var);
    }

    public final void p(g5d g5dVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        fxb fxbVar = g5dVar.message;
        if (fxbVar.anchor_msg_id != 0) {
            ((ArrayList) ((t54) this.f).b).add(fxbVar);
        } else {
            if (!fxbVar.welcome) {
                ((ArrayList) ((t54) this.d).b).add(fxbVar);
                return;
            }
            thc b = u54.b(fxbVar);
            ((oh2) this.b).G(fxbVar, b, new z77(i, (fac) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true));
        }
    }

    public final uug q() {
        z6i.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        J("actionToken", (String) this.f);
        String str = (String) this.c;
        if ((str == null ? null : new String(str)) == null) {
            this.c = "AssistAction";
            J("name", "AssistAction");
        }
        String str2 = (String) this.d;
        if ((str2 != null ? new String(str2) : null) == null) {
            String valueOf = String.valueOf((String) this.f);
            String concat = valueOf.length() != 0 ? "https://developers.google.com/actions?invocation=".concat(valueOf) : new String("https://developers.google.com/actions?invocation=");
            this.d = concat;
            J("url", concat);
        }
        z6i.i((String) this.c, "setObject is required before calling build().");
        z6i.i((String) this.d, "setObject is required before calling build().");
        return new uug("AssistAction", (String) this.c, (String) this.d, null, new cpg(), (String) this.e, (Bundle) this.b);
    }

    public final void r(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                r(viewGroup.getChildAt(i));
            }
        }
    }

    public final c08 s(Class cls) {
        return g(k59.a(cls));
    }

    public final void t(au2 au2Var) {
        o2a o2aVar = (o2a) this.b;
        r55 r55Var = new r55(this, au2Var);
        o2aVar.getClass();
        z6i.e("getMapAsync() must be called on the main thread");
        er2 er2Var = (er2) o2aVar.b;
        qqf qqfVar = (qqf) er2Var.a;
        if (qqfVar != null) {
            qqfVar.a(r55Var);
        } else {
            ((ArrayList) er2Var.h).add(r55Var);
        }
    }

    public final boolean v() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        rk4 rk4Var = (rk4) this.c;
        rk4Var.a();
        Context context = rk4Var.a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public final nib w(int i) {
        nib nibVar;
        HashMap hashMap = (HashMap) this.c;
        nib nibVar2 = (nib) hashMap.get(Integer.valueOf(i));
        if (nibVar2 != null) {
            return nibVar2;
        }
        final e17 e17Var = (e17) this.e;
        e17Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        nibVar = new id3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(j37.class), b);
                    } else {
                        if (i != 4) {
                            qf6.j(loa.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                        nibVar = new nib() { // from class: hd3
                            @Override // nib
                            public final Object get() {
                                byte b5 = b4;
                                e17 e17Var2 = e17Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return kd3.e((Class) obj, e17Var2);
                                    case 1:
                                        return kd3.e((Class) obj, e17Var2);
                                    case 2:
                                        return kd3.e((Class) obj, e17Var2);
                                    default:
                                        return new f19(e17Var2, (fc3) ((hm2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(j37.class);
                    nibVar = new nib() { // from class: hd3
                        @Override // nib
                        public final Object get() {
                            byte b5 = b3;
                            e17 e17Var2 = e17Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return kd3.e((Class) obj, e17Var2);
                                case 1:
                                    return kd3.e((Class) obj, e17Var2);
                                case 2:
                                    return kd3.e((Class) obj, e17Var2);
                                default:
                                    return new f19(e17Var2, (fc3) ((hm2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(j37.class);
                nibVar = new nib() { // from class: hd3
                    @Override // nib
                    public final Object get() {
                        byte b5 = b2;
                        e17 e17Var2 = e17Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return kd3.e((Class) obj, e17Var2);
                            case 1:
                                return kd3.e((Class) obj, e17Var2);
                            case 2:
                                return kd3.e((Class) obj, e17Var2);
                            default:
                                return new f19(e17Var2, (fc3) ((hm2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(j37.class);
            nibVar = new nib() { // from class: hd3
                @Override // nib
                public final Object get() {
                    byte b5 = b;
                    e17 e17Var2 = e17Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return kd3.e((Class) obj, e17Var2);
                        case 1:
                            return kd3.e((Class) obj, e17Var2);
                        case 2:
                            return kd3.e((Class) obj, e17Var2);
                        default:
                            return new f19(e17Var2, (fc3) ((hm2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), nibVar);
        return nibVar;
    }

    @Override // khb
    public final int y0() {
        return ((long[]) this.c).length;
    }

    @Override // u2a
    public final void y() {
    }

    public /* synthetic */ hm2(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ hm2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public hm2(rjh rjhVar, hkg hkgVar, String str) {
        this.a = (byte) 28;
        this.b = rjhVar;
        this.c = hkgVar;
        this.d = str;
        this.f = new ina((Object) this, (byte) 26);
    }

    public hm2(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new oh2((byte) 12);
                this.c = new oh2((byte) 12);
                this.d = new t54((byte) 12);
                this.e = new t54((byte) 12);
                this.f = new t54((byte) 12);
                break;
            case 11:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = mr3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hm2(Context context) {
        this(context, new sp5(-1, 0, 0));
        this.a = (byte) 24;
    }

    public hm2(Context context, rk4 rk4Var, al4 al4Var, sq sqVar, hj7 hj7Var) {
        this.a = (byte) 8;
        this.b = new fd4(context, fd4.t, lp.g, y45.c);
        this.c = rk4Var;
        this.d = al4Var;
        this.e = sqVar;
        this.f = hj7Var;
    }

    public hm2(Context context, sp5 sp5Var) {
        this.a = (byte) 24;
        this.b = context;
        this.c = sp5Var;
        P();
    }

    public hm2(mq2 mq2Var, xq2 xq2Var) {
        this.a = (byte) 15;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<kg3> set = mq2Var.c;
        Set set2 = mq2Var.g;
        for (kg3 kg3Var : set) {
            byte b = kg3Var.c;
            byte b2 = kg3Var.b;
            boolean z = b == 0;
            k59 k59Var = kg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(k59Var);
                } else {
                    hashSet.add(k59Var);
                }
            } else if (b == 2) {
                hashSet3.add(k59Var);
            } else if (b2 == 2) {
                hashSet5.add(k59Var);
            } else {
                hashSet2.add(k59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(k59.a(b39.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = xq2Var;
    }

    public hm2(odf odfVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 20;
        this.b = odfVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        odfVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public hm2(rr2 rr2Var, pb6 pb6Var, zjb zjbVar, n9f n9fVar) {
        this.a = (byte) 7;
        this.b = pb6Var;
        this.c = zjbVar;
        this.d = n9fVar;
        this.f = n9fVar;
        this.e = new AtomicInteger();
    }

    public hm2(Activity activity, WallpapersListActivity wallpapersListActivity, y4g y4gVar) {
        this.a = (byte) 21;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = y4gVar;
    }

    public /* synthetic */ hm2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public hm2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 22;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public hm2(int i) {
        this.a = (byte) 23;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public hm2(fc3 fc3Var, jri jriVar) {
        this.a = (byte) 3;
        this.b = fc3Var;
        this.f = jriVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
