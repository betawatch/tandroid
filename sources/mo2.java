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
import android.widget.TextView;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.math.BigInteger;
import java.security.SecureRandom;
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
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mo2 implements qb4, c69, jq5, b69, bt2, u7a, oob {
    public static final v07 h = new v07(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public mo2(int[] iArr, int i, k68[] k68VarArr) {
        lo2 lo2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = k68VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int v = (v(Color.red(i3), 8, 5) << 10) | (v(Color.green(i3), 8, 5) << 5) | v(Color.blue(i3), 8, 5);
            iArr[i2] = v;
            iArr2[v] = iArr2[v] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0) {
                int rgb = Color.rgb(v((i5 >> 10) & 31, 5, 8), v((i5 >> 5) & 31, 5, 8), v(i5 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                hp2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
                if (I(fArr)) {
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
                ((ArrayList) this.d).add(new m68(Color.rgb(v((i9 >> 10) & 31, 5, 8), v((i9 >> 5) & 31, 5, 8), v(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new lo2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (lo2Var = (lo2) priorityQueue.poll()) != null) {
            int i10 = lo2Var.b;
            int i11 = lo2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            mo2 mo2Var = lo2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                vrb.b("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = lo2Var.e - lo2Var.d;
            int i13 = lo2Var.g - lo2Var.f;
            int i14 = lo2Var.i - lo2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) mo2Var.b;
            int[] iArr5 = (int[]) mo2Var.c;
            t(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, lo2Var.b + 1);
            t(i15, i11, lo2Var.b, iArr4);
            int i16 = lo2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = lo2Var.b;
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
            lo2 lo2Var2 = new lo2(mo2Var, i11 + 1, lo2Var.b);
            lo2Var.b = i11;
            lo2Var.a();
            priorityQueue.offer(lo2Var2);
            priorityQueue.offer(lo2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            lo2 lo2Var3 = (lo2) it.next();
            mo2 mo2Var2 = lo2Var3.j;
            int[] iArr6 = (int[]) mo2Var2.b;
            int[] iArr7 = (int[]) mo2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = lo2Var3.a; i24 <= lo2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            m68 m68Var = new m68(Color.rgb(v(Math.round(i20 / f), 5, 8), v(Math.round(i22 / f), 5, 8), v(Math.round(i23 / f), 5, 8)), i21);
            if (!I(m68Var.b())) {
                arrayList.add(m68Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(mo2 mo2Var, rxf rxfVar) {
        gxf M;
        byte b = rxfVar.e;
        if (b == 2 && ((gxf) mo2Var.e) != null) {
            mo2Var.N();
        }
        if (b == 2) {
            M = new gxf((bme) mo2Var.b, (String) mo2Var.d);
            mo2Var.e = M;
        } else {
            M = mo2Var.M();
            mo2Var.e = M;
        }
        n7f.h(M);
        rxfVar.d = M.h;
        M.b.add(rxfVar);
    }

    public static Exception q(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void t(int i, int i2, int i3, int[] iArr) {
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

    public static int v(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public final void B() {
        b8c b8cVar = (b8c) ((p7a) this.b).b;
        b8cVar.getClass();
        b8cVar.f(new xhd(b8cVar, (byte) 1));
    }

    public final void C() {
        WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.d;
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
        pg8 pg8Var = new pg8(2, false, false, null);
        pg8Var.F = false;
        pg8Var.Y = new nx8((Object) this, (byte) 27);
        wallpapersListActivity.presentFragment(pg8Var);
    }

    public final void D(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            emf.a("String array is empty and is ignored by put method.");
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
                emf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    emf.a(sb2.toString());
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
                emf.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task F() {
        Task forException;
        int i;
        boolean r = r();
        final byte b = 0;
        Object[] objArr = 0;
        final byte b2 = 1;
        if (r && ((mm7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new uy7("Firebase-Messaging-Network-Io"));
            return ((rm4) ((sm4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: d65
                public final /* synthetic */ mo2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    mo2 mo2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(mo2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            jm4 jm4Var = (jm4) mo2Var.c;
                            jm4Var.a();
                            ym4 ym4Var = jm4Var.c;
                            String str3 = ym4Var.a;
                            jm4Var.a();
                            zh9 zh9Var = new zh9(mm7.b(jm4Var), ym4Var.b, str3, str, str2);
                            qe4 qe4Var = (qe4) mo2Var.b;
                            dub b4 = eub.b();
                            b4.c = new yb4[]{b0e.a};
                            b4.a = new hza(qe4Var, zh9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return qe4Var.e(0, b4.a()).continueWith(executorService, new yd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(mo2.q(task)) : ((rm4) ((sm4) mo2Var.d)).e().continueWithTask(executorService, new yd4(mo2Var, ((ib0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: d65
                public final /* synthetic */ mo2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    mo2 mo2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(mo2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            jm4 jm4Var = (jm4) mo2Var.c;
                            jm4Var.a();
                            ym4 ym4Var = jm4Var.c;
                            String str3 = ym4Var.a;
                            jm4Var.a();
                            zh9 zh9Var = new zh9(mm7.b(jm4Var), ym4Var.b, str3, str, str2);
                            qe4 qe4Var = (qe4) mo2Var.b;
                            dub b4 = eub.b();
                            b4.c = new yb4[]{b0e.a};
                            b4.a = new hza(qe4Var, zh9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return qe4Var.e(0, b4.a()).continueWith(executorService, new yd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(mo2.q(task)) : ((rm4) ((sm4) mo2Var.d)).e().continueWithTask(executorService, new yd4(mo2Var, ((ib0) task.getResult()).a));
                    }
                }
            });
        }
        eq eqVar = (eq) this.e;
        String b3 = mm7.b((jm4) eqVar.a);
        Bundle bundle = new Bundle();
        try {
            eqVar.k(b3, bundle, r);
            vy9 vy9Var = (vy9) eqVar.c;
            nr3 nr3Var = nr3.d;
            twf twfVar = vy9Var.c;
            if (twfVar.b() >= 12000000) {
                cwf t = cwf.t(vy9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new yqf(i, 1, bundle, (byte) 1)).continueWith(nr3Var, cmd.b);
            } else if (twfVar.a() != 0) {
                forException = vy9Var.d(bundle).continueWithTask(nr3Var, new ugc(vy9Var, bundle, objArr == true ? 1 : 0, (byte) 24));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new tc(b2), new lm4(eqVar));
    }

    public final void G() {
        zd3 zd3Var = (zd3) this.b;
        synchronized (zd3Var) {
            zd3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return c(p99.a(cls));
    }

    public final boolean I(float[] fArr) {
        k68[] k68VarArr = (k68[]) this.e;
        if (k68VarArr != null && k68VarArr.length > 0) {
            for (k68 k68Var : k68VarArr) {
                k68Var.getClass();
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

    public final void J(Uri uri) {
        tee teeVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            K();
            return;
        }
        if (uri.equals((Uri) this.d)) {
            return;
        }
        K();
        this.d = uri;
        ts5 ts5Var = (ts5) this.c;
        int i2 = ts5Var.b;
        if (i2 == 0 || (i = ts5Var.c) == 0) {
            teeVar = new tee(context, 0, 0, this);
            this.e = teeVar;
        } else {
            teeVar = new tee(context, i2, i, this);
            this.e = teeVar;
        }
        Uri uri2 = (Uri) this.d;
        n7f.h(uri2);
        teeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        tee teeVar = (tee) this.e;
        if (teeVar != null) {
            teeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final gxf M() {
        if (((gxf) this.e) == null) {
            gxf gxfVar = new gxf((bme) this.b, (String) this.d);
            this.e = gxfVar;
            gxfVar.b(1);
        }
        return (gxf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        rjf rjfVar;
        int i2;
        long j;
        gxf gxfVar = (gxf) this.e;
        if (gxfVar != null) {
            Map map = gxfVar.e;
            List<gpf> list = gxfVar.d;
            List<lld> list2 = gxfVar.c;
            List<rxf> list3 = gxfVar.b;
            af1 af1Var = gxfVar.j;
            if (af1Var != null) {
                af1Var.l = null;
                gxfVar.j = null;
            }
            long j2 = gxfVar.i;
            rjf m = tjf.m();
            m.c();
            tjf.t((tjf) m.b, j2);
            String str = gxfVar.l;
            if (str != null) {
                m.c();
                tjf.y((tjf) m.b, str);
            }
            String str2 = gxfVar.m;
            if (str2 != null) {
                m.c();
                tjf.u((tjf) m.b, str2);
            }
            ajf l = djf.l();
            String str3 = gxf.o;
            l.c();
            djf.n((djf) l.b, str3);
            String str4 = gxfVar.g;
            l.c();
            djf.m((djf) l.b, str4);
            djf djfVar = (djf) l.a();
            m.c();
            tjf.r((tjf) m.b, djfVar);
            jz2 jz2Var = gxfVar.a;
            dkf l2 = fkf.l();
            Object zza = jz2Var.zza();
            if (zza != null) {
                zlf l3 = bmf.l();
                l3.c();
                bmf.m((bmf) l3.b, (String) zza);
                bmf bmfVar = (bmf) l3.a();
                l2.c();
                fkf.m((fkf) l2.b, bmfVar);
            }
            String str5 = gxfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    el6 el6Var = gxf.n;
                    Log.w(el6Var.a, el6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                fkf.n((fkf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (rxf rxfVar : list3) {
                    rxfVar.getClass();
                    akf l4 = bkf.l();
                    byte b = rxfVar.e;
                    l4.c();
                    bkf.p((bkf) l4.b, b);
                    int i3 = (int) (rxfVar.b - rxfVar.d);
                    l4.c();
                    bkf.m((bkf) l4.b, i3);
                    Integer num = rxfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        bkf.n((bkf) l4.b, intValue);
                    }
                    Boolean bool = rxfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        bkf.o((bkf) l4.b, booleanValue);
                    }
                    arrayList.add((bkf) l4.a());
                }
                l2.c();
                fkf.o((fkf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (lld lldVar : list2) {
                    lldVar.getClass();
                    mkf l5 = okf.l();
                    int i5 = (int) (lldVar.b - lldVar.c);
                    l5.c();
                    okf.m((okf) l5.b, i5);
                    byte b2 = lldVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    okf.n((okf) l5.b, i6);
                    arrayList2.add((okf) l5.a());
                }
                i = 1;
                l2.c();
                fkf.q((fkf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                rjfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (gpf gpfVar : list) {
                    String str6 = gpfVar.a;
                    wjf l6 = yjf.l();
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
                    yjf.q((yjf) l6.b, i2);
                    int i7 = (int) gpfVar.b;
                    l6.c();
                    yjf.m((yjf) l6.b, i7);
                    int i8 = gpfVar.c;
                    l6.c();
                    yjf.n((yjf) l6.b, i8);
                    int i9 = (int) (gpfVar.d - gpfVar.f);
                    l6.c();
                    yjf.o((yjf) l6.b, i9);
                    int i10 = (int) (gpfVar.e - gpfVar.f);
                    l6.c();
                    yjf.p((yjf) l6.b, i10);
                    arrayList3.add((yjf) l6.a());
                    m = m;
                    i4 = 2;
                }
                rjfVar = m;
                l2.c();
                fkf.p((fkf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (xld xldVar : map.values()) {
                    xldVar.getClass();
                    hkf l7 = jkf.l();
                    byte b3 = xldVar.e;
                    l7.c();
                    jkf.p((jkf) l7.b, b3);
                    int i11 = xldVar.d.get();
                    l7.c();
                    jkf.m((jkf) l7.b, i11);
                    int i12 = (int) (xldVar.a - xldVar.c);
                    l7.c();
                    jkf.n((jkf) l7.b, i12);
                    int i13 = (int) (xldVar.b - xldVar.c);
                    l7.c();
                    jkf.o((jkf) l7.b, i13);
                    arrayList4.add((jkf) l7.a());
                }
                l2.c();
                fkf.r((fkf) l2.b, arrayList4);
            }
            fkf fkfVar = (fkf) l2.a();
            rjfVar.c();
            tjf.q((tjf) rjfVar.b, fkfVar);
            gxfVar.f.a((tjf) rjfVar.a(), uv7.I3);
            this.e = null;
        }
    }

    @Override // bt2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(p99.a(cls))) {
            ld8.j(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((bt2) this.f).a(cls);
        if (!cls.equals(k79.class)) {
            return a;
        }
        return new zm9();
    }

    @Override // oob
    public final int b(long j) {
        long[] jArr = (long[]) this.c;
        int b = smc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // bt2
    public final Set c(p99 p99Var) {
        if (((Set) this.e).contains(p99Var)) {
            return ((bt2) this.f).c(p99Var);
        }
        ld8.j(p99Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // oob
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // bt2
    public final d69 e(Class cls) {
        return i(p99.a(cls));
    }

    @Override // bt2
    public final r28 f(p99 p99Var) {
        if (((Set) this.d).contains(p99Var)) {
            return ((bt2) this.f).f(p99Var);
        }
        ld8.j(p99Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // oob
    public final List g(long j) {
        zgc zgcVar = (zgc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        zgcVar.g(j, zgcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        zgcVar.i(j, false, zgcVar.h, treeMap);
        zgcVar.h(j, map, hashMap, zgcVar.h, treeMap);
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
                chc chcVar = (chc) hashMap.get(pair.first);
                chcVar.getClass();
                arrayList2.add(new h73(null, null, null, decodeByteArray, chcVar.c, 0, chcVar.e, chcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, chcVar.f, chcVar.g, false, -16777216, chcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            chc chcVar2 = (chc) hashMap.get(entry.getKey());
            chcVar2.getClass();
            g73 g73Var = (g73) entry.getValue();
            CharSequence charSequence = g73Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (ih3 ih3Var : (ih3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ih3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(ih3Var), spannableStringBuilder.getSpanEnd(ih3Var), (CharSequence) "");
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
            float f = chcVar2.c;
            int i10 = chcVar2.d;
            g73Var.e = f;
            g73Var.f = i10;
            g73Var.g = chcVar2.e;
            g73Var.h = chcVar2.b;
            g73Var.l = chcVar2.f;
            float f2 = chcVar2.i;
            int i11 = chcVar2.h;
            g73Var.k = f2;
            g73Var.j = i11;
            g73Var.p = chcVar2.j;
            arrayList2.add(g73Var.a());
        }
        return arrayList2;
    }

    @Override // c69
    public final Object get() {
        switch (this.a) {
            case 4:
                return new nf3((Executor) ((c69) this.b).get(), (om7) ((c69) this.c).get(), (lp3) ((en9) this.d).get(), (d1a) ((c69) this.e).get(), (d1a) ((c69) this.f).get());
            case 9:
                return new cj9((d2c) ((b69) this.b).get(), (sm4) ((ax5) this.c).a, (rs) ((b69) this.d).get(), (ej9) ((b69) this.e).get(), (gla) ((b69) this.f).get());
            default:
                return new gja((jm4) ((ax5) this.b).a, (sm4) ((ax5) this.c).a, (kka) ((b69) this.d).get(), (x74) ((b69) this.e).get(), (d03) ((ax5) this.f).a);
        }
    }

    @Override // u7a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // oob
    public final int h() {
        return ((long[]) this.c).length;
    }

    @Override // bt2
    public final d69 i(p99 p99Var) {
        if (((Set) this.c).contains(p99Var)) {
            return ((bt2) this.f).i(p99Var);
        }
        ld8.j(p99Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    public final byte[] j() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = q7d.b;
        BigInteger bigInteger3 = q7d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            vrb.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = q7d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            ji6.j("peer pubkey out of range");
            return null;
        }
        byte[] b2 = q7d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = q7d.d(b2, bArr2, bArr3);
        byte[] d2 = q7d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        cg4.b("wear-auth: built answer; session " + q7d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[uv7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // u7a
    public final void k(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((f2a) this.f).d;
        h2a h2aVar = (h2a) this.e;
        h2a h2aVar2 = (h2a) this.c;
        h2a h2aVar3 = (h2a) this.d;
        boolean isAttachedToWindow = ((v7a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : o40.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            h2aVar2.e(false, isAttachedToWindow);
            h2aVar3.e(false, isAttachedToWindow);
            h2aVar.e(true, isAttachedToWindow);
            bm.W3(h2aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            h2aVar2.e(true, isAttachedToWindow);
            h2aVar3.e(false, isAttachedToWindow);
            h2aVar.e(false, isAttachedToWindow);
            bm.W3(h2aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            h2aVar3.c(ki6.a0("UpToFileSize", null, 2131743381, bm.j0(B, true, false)), false, true);
            h2aVar2.e(false, isAttachedToWindow);
            h2aVar3.e(true, isAttachedToWindow);
            h2aVar.e(false, isAttachedToWindow);
            bm.W3(h2aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.d0().c = B;
            saveToGallerySettingsActivity.e0();
        }
    }

    @Override // bt2
    public final Object l(p99 p99Var) {
        if (((Set) this.b).contains(p99Var)) {
            return ((bt2) this.f).l(p99Var);
        }
        ld8.j(p99Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final axd m() {
        n7f.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        D("actionToken", (String) this.f);
        String str = (String) this.c;
        if ((str == null ? null : new String(str)) == null) {
            this.c = "AssistAction";
            D("name", "AssistAction");
        }
        String str2 = (String) this.d;
        if ((str2 != null ? new String(str2) : null) == null) {
            String valueOf = String.valueOf((String) this.f);
            String concat = valueOf.length() != 0 ? "https://developers.google.com/actions?invocation=".concat(valueOf) : new String("https://developers.google.com/actions?invocation=");
            this.d = concat;
            D("url", concat);
        }
        n7f.i((String) this.c, "setObject is required before calling build().");
        n7f.i((String) this.d, "setObject is required before calling build().");
        return new axd("AssistAction", (String) this.c, (String) this.d, null, new ird(), (String) this.e, (Bundle) this.b);
    }

    public final void n(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                n(viewGroup.getChildAt(i));
            }
        }
    }

    public final r28 o(Class cls) {
        return f(p99.a(cls));
    }

    public final void p(fw2 fw2Var) {
        p7a p7aVar = (p7a) this.b;
        x65 x65Var = new x65(this, fw2Var);
        p7aVar.getClass();
        n7f.e("getMapAsync() must be called on the main thread");
        b8c b8cVar = (b8c) p7aVar.b;
        en9 en9Var = (en9) b8cVar.b;
        if (en9Var != null) {
            en9Var.s(x65Var);
        } else {
            ((ArrayList) b8cVar.h).add(x65Var);
        }
    }

    @Override // u7a
    public final int p0() {
        return 0;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        jm4 jm4Var = (jm4) this.c;
        jm4Var.a();
        Context context = jm4Var.a;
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

    public final tpb s(int i) {
        tpb tpbVar;
        HashMap hashMap = (HashMap) this.c;
        tpb tpbVar2 = (tpb) hashMap.get(Integer.valueOf(i));
        if (tpbVar2 != null) {
            return tpbVar2;
        }
        final x37 x37Var = (x37) this.e;
        x37Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        tpbVar = new df3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(b67.class), b);
                    } else {
                        if (i != 4) {
                            ji6.j(ss9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                        tpbVar = new tpb() { // from class: cf3
                            @Override // tpb
                            public final Object get() {
                                byte b5 = b4;
                                x37 x37Var2 = x37Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return ff3.e((Class) obj, x37Var2);
                                    case 1:
                                        return ff3.e((Class) obj, x37Var2);
                                    case 2:
                                        return ff3.e((Class) obj, x37Var2);
                                    default:
                                        return new l59(x37Var2, (zd3) ((mo2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(b67.class);
                    tpbVar = new tpb() { // from class: cf3
                        @Override // tpb
                        public final Object get() {
                            byte b5 = b3;
                            x37 x37Var2 = x37Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return ff3.e((Class) obj, x37Var2);
                                case 1:
                                    return ff3.e((Class) obj, x37Var2);
                                case 2:
                                    return ff3.e((Class) obj, x37Var2);
                                default:
                                    return new l59(x37Var2, (zd3) ((mo2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(b67.class);
                tpbVar = new tpb() { // from class: cf3
                    @Override // tpb
                    public final Object get() {
                        byte b5 = b2;
                        x37 x37Var2 = x37Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return ff3.e((Class) obj, x37Var2);
                            case 1:
                                return ff3.e((Class) obj, x37Var2);
                            case 2:
                                return ff3.e((Class) obj, x37Var2);
                            default:
                                return new l59(x37Var2, (zd3) ((mo2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(b67.class);
            tpbVar = new tpb() { // from class: cf3
                @Override // tpb
                public final Object get() {
                    byte b5 = b;
                    x37 x37Var2 = x37Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return ff3.e((Class) obj, x37Var2);
                        case 1:
                            return ff3.e((Class) obj, x37Var2);
                        case 2:
                            return ff3.e((Class) obj, x37Var2);
                        default:
                            return new l59(x37Var2, (zd3) ((mo2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), tpbVar);
        return tpbVar;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        ((TextView) this.c).setAlpha(bm.U1(0.5f, 1.0f, ((on0) this.e).e));
        ((hw1) this.f).b(this);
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
    public final void w(int i, int i2, Intent intent) {
        FileOutputStream fileOutputStream;
        v6d v6dVar = (v6d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(xf4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = ut5.H(null, intent.getData(), (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    v6dVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            }
            bm.e((String) this.b);
            try {
                try {
                    this.f = new File(xf4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e12 = bm.e1();
                    Bitmap H2 = ut5.H((String) this.b, null, (float) e12.x, (float) e12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        v6dVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        cg4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            cg4.g(e3, true);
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
                cg4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void x() {
        p7a p7aVar = (p7a) this.b;
        b8c b8cVar = (b8c) p7aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            b8cVar.getClass();
            b8cVar.f(new xhd(b8cVar, (byte) 0));
            if (((en9) b8cVar.b) == null) {
                b8c.d(p7aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        b8c b8cVar = (b8c) ((p7a) this.b).b;
        en9 en9Var = (en9) b8cVar.b;
        if (en9Var == null) {
            while (!((LinkedList) b8cVar.c).isEmpty() && ((xhd) ((LinkedList) b8cVar.c).getLast()).a() >= 1) {
                ((LinkedList) b8cVar.c).removeLast();
            }
        } else {
            try {
                ecf ecfVar = (ecf) en9Var.c;
                ecfVar.V(ecfVar.R(), 5);
            } catch (RemoteException e) {
                bbd.g(e);
            }
        }
    }

    public final void z() {
        b8c b8cVar = (b8c) ((p7a) this.b).b;
        en9 en9Var = (en9) b8cVar.b;
        if (en9Var == null) {
            while (!((LinkedList) b8cVar.c).isEmpty() && ((xhd) ((LinkedList) b8cVar.c).getLast()).a() >= 5) {
                ((LinkedList) b8cVar.c).removeLast();
            }
        } else {
            try {
                ecf ecfVar = (ecf) en9Var.c;
                ecfVar.V(ecfVar.R(), 4);
            } catch (RemoteException e) {
                bbd.g(e);
            }
        }
    }

    @Override // u7a
    public final void A() {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    public /* synthetic */ mo2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public mo2(bme bmeVar, mmd mmdVar, String str) {
        this.a = (byte) 23;
        this.b = bmeVar;
        this.c = mmdVar;
        this.d = str;
        this.f = new ejd((Object) this, (byte) 11);
    }

    public mo2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = ms3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mo2(Context context) {
        this(context, new ts5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public mo2(Context context, jm4 jm4Var, sm4 sm4Var, eq eqVar, mm7 mm7Var) {
        this.a = (byte) 5;
        this.b = new qe4(context, qe4.t, xo.g, e65.c);
        this.c = jm4Var;
        this.d = sm4Var;
        this.e = eqVar;
        this.f = mm7Var;
    }

    public mo2(Context context, ts5 ts5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = ts5Var;
        K();
    }

    public mo2(qs2 qs2Var, bt2 bt2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<lh3> set = qs2Var.c;
        Set set2 = qs2Var.g;
        for (lh3 lh3Var : set) {
            byte b = lh3Var.c;
            byte b2 = lh3Var.b;
            boolean z = b == 0;
            p99 p99Var = lh3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(p99Var);
                } else {
                    hashSet.add(p99Var);
                }
            } else if (b == 2) {
                hashSet3.add(p99Var);
            } else if (b2 == 2) {
                hashSet5.add(p99Var);
            } else {
                hashSet2.add(p99Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(p99.a(k79.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = bt2Var;
    }

    public mo2(zgc zgcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = zgcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        zgcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public mo2(Activity activity, WallpapersListActivity wallpapersListActivity, v6d v6dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = v6dVar;
    }

    public /* synthetic */ mo2(byte b, boolean z) {
        this.a = b;
    }

    public mo2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public mo2(hw1 hw1Var) {
        this.a = (byte) 2;
        this.f = hw1Var;
        f73 f73Var = f73.h;
        this.d = new on0(0, this, f73Var, 320L, true);
        this.e = new on0(1, this, f73Var, 320L, true);
    }

    public mo2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public mo2(f2a f2aVar, v7a v7aVar, h2a h2aVar, h2a h2aVar2, h2a h2aVar3) {
        this.a = (byte) 12;
        this.f = f2aVar;
        this.b = v7aVar;
        this.c = h2aVar;
        this.d = h2aVar2;
        this.e = h2aVar3;
    }

    public mo2(zd3 zd3Var, ytf ytfVar) {
        this.a = (byte) 3;
        this.b = zd3Var;
        this.f = ytfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
