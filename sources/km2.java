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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class km2 implements d94, j09, am5, i09, ar2, l2a, fib {
    public static final uw6 h = new uw6(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public km2(int[] iArr, int i, x08[] x08VarArr) {
        jm2 jm2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = x08VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int u = (u(Color.red(i3), 8, 5) << 10) | (u(Color.green(i3), 8, 5) << 5) | u(Color.blue(i3), 8, 5);
            iArr[i2] = u;
            iArr2[u] = iArr2[u] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0) {
                int rgb = Color.rgb(u((i5 >> 10) & 31, 5, 8), u((i5 >> 5) & 31, 5, 8), u(i5 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                fn2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
                if (H(fArr)) {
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
                ((ArrayList) this.d).add(new z08(Color.rgb(u((i9 >> 10) & 31, 5, 8), u((i9 >> 5) & 31, 5, 8), u(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new jm2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (jm2Var = (jm2) priorityQueue.poll()) != null) {
            int i10 = jm2Var.b;
            int i11 = jm2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            km2 km2Var = jm2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                llb.g("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = jm2Var.e - jm2Var.d;
            int i13 = jm2Var.g - jm2Var.f;
            int i14 = jm2Var.i - jm2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) km2Var.b;
            int[] iArr5 = (int[]) km2Var.c;
            t(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, jm2Var.b + 1);
            t(i15, i11, jm2Var.b, iArr4);
            int i16 = jm2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = jm2Var.b;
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
            jm2 jm2Var2 = new jm2(km2Var, i11 + 1, jm2Var.b);
            jm2Var.b = i11;
            jm2Var.a();
            priorityQueue.offer(jm2Var2);
            priorityQueue.offer(jm2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            jm2 jm2Var3 = (jm2) it.next();
            km2 km2Var2 = jm2Var3.j;
            int[] iArr6 = (int[]) km2Var2.b;
            int[] iArr7 = (int[]) km2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = jm2Var3.a; i24 <= jm2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            z08 z08Var = new z08(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!H(z08Var.b())) {
                arrayList.add(z08Var);
            }
        }
        this.d = arrayList;
    }

    public static void K(km2 km2Var, crf crfVar) {
        rqf L;
        byte b = crfVar.e;
        if (b == 2 && ((rqf) km2Var.e) != null) {
            km2Var.M();
        }
        if (b == 2) {
            L = new rqf((mfe) km2Var.b, (String) km2Var.d);
            km2Var.e = L;
        } else {
            L = km2Var.L();
            km2Var.e = L;
        }
        r0f.h(L);
        crfVar.d = L.h;
        L.b.add(crfVar);
    }

    public static Exception p(Task task) {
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

    public static int u(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public final void A() {
        m1c m1cVar = (m1c) ((st) this.b).b;
        m1cVar.getClass();
        m1cVar.f(new jbd(m1cVar, (byte) 1));
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        ((TextView) this.c).setAlpha(hl.S1(0.5f, 1.0f, ((fm0) this.e).e));
        ((dv1) this.f).b(this);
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
        bb8 bb8Var = new bb8(2, false, false, null);
        bb8Var.F = false;
        bb8Var.Y = new du8((Object) this, (byte) 23);
        wallpapersListActivity.presentFragment(bb8Var);
    }

    public final void D(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            cff.a("String array is empty and is ignored by put method.");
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
                cff.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    cff.a(sb2.toString());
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
                cff.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task E() {
        Task forException;
        int i;
        boolean r = r();
        final byte b = 0;
        Object[] objArr = 0;
        final byte b2 = 1;
        if (r && ((ei7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new nt7("Firebase-Messaging-Network-Io"));
            return ((uj4) ((vj4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: w15
                public final /* synthetic */ km2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    km2 km2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(km2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            mj4 mj4Var = (mj4) km2Var.c;
                            mj4Var.a();
                            bk4 bk4Var = mj4Var.c;
                            String str3 = bk4Var.a;
                            mj4Var.a();
                            mc9 mc9Var = new mc9(ei7.b(mj4Var), bk4Var.b, str3, str, str2);
                            sb4 sb4Var = (sb4) km2Var.b;
                            tnb b4 = unb.b();
                            b4.c = new l94[]{ltd.a};
                            b4.a = new gbb(sb4Var, mc9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return sb4Var.e(0, b4.a()).continueWith(executorService, new ab4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(km2.p(task)) : ((uj4) ((vj4) km2Var.d)).e().continueWithTask(executorService, new ab4(km2Var, ((z90) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: w15
                public final /* synthetic */ km2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    km2 km2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(km2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            mj4 mj4Var = (mj4) km2Var.c;
                            mj4Var.a();
                            bk4 bk4Var = mj4Var.c;
                            String str3 = bk4Var.a;
                            mj4Var.a();
                            mc9 mc9Var = new mc9(ei7.b(mj4Var), bk4Var.b, str3, str, str2);
                            sb4 sb4Var = (sb4) km2Var.b;
                            tnb b4 = unb.b();
                            b4.c = new l94[]{ltd.a};
                            b4.a = new gbb(sb4Var, mc9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return sb4Var.e(0, b4.a()).continueWith(executorService, new ab4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(km2.p(task)) : ((uj4) ((vj4) km2Var.d)).e().continueWithTask(executorService, new ab4(km2Var, ((z90) task.getResult()).a));
                    }
                }
            });
        }
        ep epVar = (ep) this.e;
        String b3 = ei7.b((mj4) epVar.a);
        Bundle bundle = new Bundle();
        try {
            epVar.k(b3, bundle, r);
            lt9 lt9Var = (lt9) epVar.c;
            ap3 ap3Var = ap3.d;
            eqf eqfVar = lt9Var.c;
            if (eqfVar.b() >= 12000000) {
                npf t = npf.t(lt9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new jkf(i, 1, bundle, (byte) 1)).continueWith(ap3Var, nfd.b);
            } else if (eqfVar.a() != 0) {
                forException = lt9Var.d(bundle).continueWithTask(ap3Var, new ylc(lt9Var, bundle, objArr == true ? 1 : 0, (byte) 22));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new ic(b2), new oj4(epVar));
    }

    public final void F() {
        pb3 pb3Var = (pb3) this.b;
        synchronized (pb3Var) {
            pb3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return c(y39.a(cls));
    }

    public final boolean H(float[] fArr) {
        x08[] x08VarArr = (x08[]) this.e;
        if (x08VarArr != null && x08VarArr.length > 0) {
            for (x08 x08Var : x08VarArr) {
                x08Var.getClass();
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

    public final void I(Uri uri) {
        f8e f8eVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            J();
            return;
        }
        if (uri.equals((Uri) this.d)) {
            return;
        }
        J();
        this.d = uri;
        ko5 ko5Var = (ko5) this.c;
        int i2 = ko5Var.b;
        if (i2 == 0 || (i = ko5Var.c) == 0) {
            f8eVar = new f8e(context, 0, 0, this);
            this.e = f8eVar;
        } else {
            f8eVar = new f8e(context, i2, i, this);
            this.e = f8eVar;
        }
        Uri uri2 = (Uri) this.d;
        r0f.h(uri2);
        f8eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void J() {
        f8e f8eVar = (f8e) this.e;
        if (f8eVar != null) {
            f8eVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final rqf L() {
        if (((rqf) this.e) == null) {
            rqf rqfVar = new rqf((mfe) this.b, (String) this.d);
            this.e = rqfVar;
            rqfVar.b(1);
        }
        return (rqf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void M() {
        int i;
        cdf cdfVar;
        int i2;
        long j;
        rqf rqfVar = (rqf) this.e;
        if (rqfVar != null) {
            Map map = rqfVar.e;
            List<sif> list = rqfVar.d;
            List<wed> list2 = rqfVar.c;
            List<crf> list3 = rqfVar.b;
            od1 od1Var = rqfVar.j;
            if (od1Var != null) {
                od1Var.l = null;
                rqfVar.j = null;
            }
            long j2 = rqfVar.i;
            cdf m = edf.m();
            m.c();
            edf.t((edf) m.b, j2);
            String str = rqfVar.l;
            if (str != null) {
                m.c();
                edf.y((edf) m.b, str);
            }
            String str2 = rqfVar.m;
            if (str2 != null) {
                m.c();
                edf.u((edf) m.b, str2);
            }
            mcf l = pcf.l();
            String str3 = rqf.o;
            l.c();
            pcf.n((pcf) l.b, str3);
            String str4 = rqfVar.g;
            l.c();
            pcf.m((pcf) l.b, str4);
            pcf pcfVar = (pcf) l.a();
            m.c();
            edf.r((edf) m.b, pcfVar);
            dx2 dx2Var = rqfVar.a;
            pdf l2 = rdf.l();
            Object zza = dx2Var.zza();
            if (zza != null) {
                lff l3 = nff.l();
                l3.c();
                nff.m((nff) l3.b, (String) zza);
                nff nffVar = (nff) l3.a();
                l2.c();
                rdf.m((rdf) l2.b, nffVar);
            }
            String str5 = rqfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    rg6 rg6Var = rqf.n;
                    Log.w(rg6Var.a, rg6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                rdf.n((rdf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (crf crfVar : list3) {
                    crfVar.getClass();
                    ldf l4 = ndf.l();
                    byte b = crfVar.e;
                    l4.c();
                    ndf.p((ndf) l4.b, b);
                    int i3 = (int) (crfVar.b - crfVar.d);
                    l4.c();
                    ndf.m((ndf) l4.b, i3);
                    Integer num = crfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        ndf.n((ndf) l4.b, intValue);
                    }
                    Boolean bool = crfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        ndf.o((ndf) l4.b, booleanValue);
                    }
                    arrayList.add((ndf) l4.a());
                }
                l2.c();
                rdf.o((rdf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (wed wedVar : list2) {
                    wedVar.getClass();
                    ydf l5 = aef.l();
                    int i5 = (int) (wedVar.b - wedVar.c);
                    l5.c();
                    aef.m((aef) l5.b, i5);
                    byte b2 = wedVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    aef.n((aef) l5.b, i6);
                    arrayList2.add((aef) l5.a());
                }
                i = 1;
                l2.c();
                rdf.q((rdf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                cdfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (sif sifVar : list) {
                    String str6 = sifVar.a;
                    hdf l6 = jdf.l();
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
                    jdf.q((jdf) l6.b, i2);
                    int i7 = (int) sifVar.b;
                    l6.c();
                    jdf.m((jdf) l6.b, i7);
                    int i8 = sifVar.c;
                    l6.c();
                    jdf.n((jdf) l6.b, i8);
                    int i9 = (int) (sifVar.d - sifVar.f);
                    l6.c();
                    jdf.o((jdf) l6.b, i9);
                    int i10 = (int) (sifVar.e - sifVar.f);
                    l6.c();
                    jdf.p((jdf) l6.b, i10);
                    arrayList3.add((jdf) l6.a());
                    m = m;
                    i4 = 2;
                }
                cdfVar = m;
                l2.c();
                rdf.p((rdf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (ifd ifdVar : map.values()) {
                    ifdVar.getClass();
                    tdf l7 = vdf.l();
                    byte b3 = ifdVar.e;
                    l7.c();
                    vdf.p((vdf) l7.b, b3);
                    int i11 = ifdVar.d.get();
                    l7.c();
                    vdf.m((vdf) l7.b, i11);
                    int i12 = (int) (ifdVar.a - ifdVar.c);
                    l7.c();
                    vdf.n((vdf) l7.b, i12);
                    int i13 = (int) (ifdVar.b - ifdVar.c);
                    l7.c();
                    vdf.o((vdf) l7.b, i13);
                    arrayList4.add((vdf) l7.a());
                }
                l2.c();
                rdf.r((rdf) l2.b, arrayList4);
            }
            rdf rdfVar = (rdf) l2.a();
            cdfVar.c();
            edf.q((edf) cdfVar.b, rdfVar);
            rqfVar.f.a((edf) cdfVar.a(), lq7.I3);
            this.e = null;
        }
    }

    @Override // ar2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(y39.a(cls))) {
            vd8.f(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((ar2) this.f).a(cls);
        if (!cls.equals(s19.class)) {
            return a;
        }
        return new th9();
    }

    @Override // fib
    public final int b(long j) {
        long[] jArr = (long[]) this.c;
        int b = egc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // ar2
    public final Set c(y39 y39Var) {
        if (((Set) this.e).contains(y39Var)) {
            return ((ar2) this.f).c(y39Var);
        }
        vd8.f(y39Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // ar2
    public final k09 d(Class cls) {
        return g(y39.a(cls));
    }

    public final byte[] e() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = y0d.b;
        BigInteger bigInteger3 = y0d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            llb.g("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = y0d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            wd6.i("peer pubkey out of range");
            return null;
        }
        byte[] b2 = y0d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = y0d.d(b2, bArr2, bArr3);
        byte[] d2 = y0d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        ed4.b("wear-auth: built answer; session " + y0d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[lq7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // ar2
    public final dx7 f(y39 y39Var) {
        if (((Set) this.d).contains(y39Var)) {
            return ((ar2) this.f).f(y39Var);
        }
        vd8.f(y39Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // ar2
    public final k09 g(y39 y39Var) {
        if (((Set) this.c).contains(y39Var)) {
            return ((ar2) this.f).g(y39Var);
        }
        vd8.f(y39Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // j09
    public final Object get() {
        switch (this.a) {
            case 4:
                return new dd3((Executor) ((j09) this.b).get(), (gi7) ((j09) this.c).get(), (cn3) ((er9) this.d).get(), (uv9) ((j09) this.e).get(), (uv9) ((j09) this.f).get());
            case 9:
                return new pd9((pvb) ((i09) this.b).get(), (vj4) ((h44) this.c).b, (sr) ((i09) this.d).get(), (rd9) ((i09) this.e).get(), (qfa) ((i09) this.f).get());
            default:
                return new rda((mj4) ((h44) this.b).b, (vj4) ((h44) this.c).b, (uea) ((i09) this.d).get(), (j54) ((i09) this.e).get(), (xx2) ((h44) this.f).b);
        }
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // ar2
    public final Object h(y39 y39Var) {
        if (((Set) this.b).contains(y39Var)) {
            return ((ar2) this.f).h(y39Var);
        }
        vd8.f(y39Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // fib
    public final long i(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // l2a
    public final int i0() {
        return 0;
    }

    public final lqd j() {
        r0f.i((String) this.f, "setActionToken is required before calling build().");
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
        r0f.i((String) this.c, "setObject is required before calling build().");
        r0f.i((String) this.d, "setObject is required before calling build().");
        return new lqd("AssistAction", (String) this.c, (String) this.d, null, new skd(), (String) this.e, (Bundle) this.b);
    }

    public final void k(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                k(viewGroup.getChildAt(i));
            }
        }
    }

    public final dx7 l(Class cls) {
        return f(y39.a(cls));
    }

    @Override // fib
    public final List m(long j) {
        kac kacVar = (kac) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        kacVar.g(j, kacVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        kacVar.i(j, false, kacVar.h, treeMap);
        kacVar.h(j, map, hashMap, kacVar.h, treeMap);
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
                nac nacVar = (nac) hashMap.get(pair.first);
                nacVar.getClass();
                arrayList2.add(new x43(null, null, null, decodeByteArray, nacVar.c, 0, nacVar.e, nacVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, nacVar.f, nacVar.g, false, -16777216, nacVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            nac nacVar2 = (nac) hashMap.get(entry.getKey());
            nacVar2.getClass();
            w43 w43Var = (w43) entry.getValue();
            CharSequence charSequence = w43Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (ze3 ze3Var : (ze3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ze3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(ze3Var), spannableStringBuilder.getSpanEnd(ze3Var), (CharSequence) "");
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
            float f = nacVar2.c;
            int i10 = nacVar2.d;
            w43Var.e = f;
            w43Var.f = i10;
            w43Var.g = nacVar2.e;
            w43Var.h = nacVar2.b;
            w43Var.l = nacVar2.f;
            float f2 = nacVar2.i;
            int i11 = nacVar2.h;
            w43Var.k = f2;
            w43Var.j = i11;
            w43Var.p = nacVar2.j;
            arrayList2.add(w43Var.a());
        }
        return arrayList2;
    }

    public final void n(yt2 yt2Var) {
        st stVar = (st) this.b;
        r25 r25Var = new r25(this, yt2Var);
        stVar.getClass();
        r0f.e("getMapAsync() must be called on the main thread");
        m1c m1cVar = (m1c) stVar.b;
        er9 er9Var = (er9) m1cVar.b;
        if (er9Var != null) {
            er9Var.s(r25Var);
        } else {
            ((ArrayList) m1cVar.h).add(r25Var);
        }
    }

    @Override // l2a
    public final void o(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((ww9) this.f).d;
        yw9 yw9Var = (yw9) this.e;
        yw9 yw9Var2 = (yw9) this.c;
        yw9 yw9Var3 = (yw9) this.d;
        boolean isAttachedToWindow = ((m2a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : b00.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            yw9Var2.e(false, isAttachedToWindow);
            yw9Var3.e(false, isAttachedToWindow);
            yw9Var.e(true, isAttachedToWindow);
            hl.U3(yw9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            yw9Var2.e(true, isAttachedToWindow);
            yw9Var3.e(false, isAttachedToWindow);
            yw9Var.e(false, isAttachedToWindow);
            hl.U3(yw9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            yw9Var3.c(xd6.a0("UpToFileSize", null, 2131743470, hl.j0(B, true, false)), false, true);
            yw9Var2.e(false, isAttachedToWindow);
            yw9Var3.e(true, isAttachedToWindow);
            yw9Var.e(false, isAttachedToWindow);
            hl.U3(yw9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.b0().c = B;
            saveToGallerySettingsActivity.c0();
        }
    }

    @Override // fib
    public final int q() {
        return ((long[]) this.c).length;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        mj4 mj4Var = (mj4) this.c;
        mj4Var.a();
        Context context = mj4Var.a;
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

    public final jjb s(int i) {
        jjb jjbVar;
        HashMap hashMap = (HashMap) this.c;
        jjb jjbVar2 = (jjb) hashMap.get(Integer.valueOf(i));
        if (jjbVar2 != null) {
            return jjbVar2;
        }
        final uh2 uh2Var = (uh2) this.e;
        uh2Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        jjbVar = new tc3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(z17.class), b);
                    } else {
                        if (i != 4) {
                            wd6.i(jl9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                        jjbVar = new jjb() { // from class: sc3
                            @Override // jjb
                            public final Object get() {
                                byte b5 = b4;
                                uh2 uh2Var2 = uh2Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return vc3.e((Class) obj, uh2Var2);
                                    case 1:
                                        return vc3.e((Class) obj, uh2Var2);
                                    case 2:
                                        return vc3.e((Class) obj, uh2Var2);
                                    default:
                                        return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(z17.class);
                    jjbVar = new jjb() { // from class: sc3
                        @Override // jjb
                        public final Object get() {
                            byte b5 = b3;
                            uh2 uh2Var2 = uh2Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return vc3.e((Class) obj, uh2Var2);
                                case 1:
                                    return vc3.e((Class) obj, uh2Var2);
                                case 2:
                                    return vc3.e((Class) obj, uh2Var2);
                                default:
                                    return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(z17.class);
                jjbVar = new jjb() { // from class: sc3
                    @Override // jjb
                    public final Object get() {
                        byte b5 = b2;
                        uh2 uh2Var2 = uh2Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return vc3.e((Class) obj, uh2Var2);
                            case 1:
                                return vc3.e((Class) obj, uh2Var2);
                            case 2:
                                return vc3.e((Class) obj, uh2Var2);
                            default:
                                return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(z17.class);
            jjbVar = new jjb() { // from class: sc3
                @Override // jjb
                public final Object get() {
                    byte b5 = b;
                    uh2 uh2Var2 = uh2Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return vc3.e((Class) obj, uh2Var2);
                        case 1:
                            return vc3.e((Class) obj, uh2Var2);
                        case 2:
                            return vc3.e((Class) obj, uh2Var2);
                        default:
                            return new sz8(uh2Var2, (pb3) ((km2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), jjbVar);
        return jjbVar;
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
    public final void v(int i, int i2, Intent intent) {
        FileOutputStream fileOutputStream;
        d0d d0dVar = (d0d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(zc4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point c1 = hl.c1();
                    Bitmap G = lp5.G(null, intent.getData(), (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    d0dVar.b((File) this.f, G, false);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            }
            hl.e((String) this.b);
            try {
                try {
                    this.f = new File(zc4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point c12 = hl.c1();
                    Bitmap G2 = lp5.G((String) this.b, null, (float) c12.x, (float) c12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        G2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        d0dVar.b((File) this.f, G2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        ed4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            ed4.g(e3, true);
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
                ed4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void w() {
        st stVar = (st) this.b;
        m1c m1cVar = (m1c) stVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            m1cVar.getClass();
            m1cVar.f(new jbd(m1cVar, (byte) 0));
            if (((er9) m1cVar.b) == null) {
                m1c.d(stVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        m1c m1cVar = (m1c) ((st) this.b).b;
        er9 er9Var = (er9) m1cVar.b;
        if (er9Var == null) {
            while (!((LinkedList) m1cVar.c).isEmpty() && ((jbd) ((LinkedList) m1cVar.c).getLast()).a() >= 1) {
                ((LinkedList) m1cVar.c).removeLast();
            }
        } else {
            try {
                q5f q5fVar = (q5f) er9Var.c;
                q5fVar.V(q5fVar.R(), 5);
            } catch (RemoteException e) {
                p4d.k(e);
            }
        }
    }

    public final void z() {
        m1c m1cVar = (m1c) ((st) this.b).b;
        er9 er9Var = (er9) m1cVar.b;
        if (er9Var == null) {
            while (!((LinkedList) m1cVar.c).isEmpty() && ((jbd) ((LinkedList) m1cVar.c).getLast()).a() >= 5) {
                ((LinkedList) m1cVar.c).removeLast();
            }
        } else {
            try {
                q5f q5fVar = (q5f) er9Var.c;
                q5fVar.V(q5fVar.R(), 4);
            } catch (RemoteException e) {
                p4d.k(e);
            }
        }
    }

    @Override // l2a
    public final void x() {
    }

    @Override // d94
    public final void X(float f, int i) {
    }

    public /* synthetic */ km2(Object obj, Object obj2, Object obj3, Object obj4, j09 j09Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = j09Var;
    }

    public km2(mfe mfeVar, xfd xfdVar, String str) {
        this.a = (byte) 23;
        this.b = mfeVar;
        this.c = xfdVar;
        this.d = str;
        this.f = new a8e((Object) this, (byte) 5);
    }

    public km2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = zp3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public km2(Context context) {
        this(context, new ko5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public km2(Context context, mj4 mj4Var, vj4 vj4Var, ep epVar, ei7 ei7Var) {
        this.a = (byte) 5;
        this.b = new sb4(context, sb4.t, wn.g, x15.c);
        this.c = mj4Var;
        this.d = vj4Var;
        this.e = epVar;
        this.f = ei7Var;
    }

    public km2(Context context, ko5 ko5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = ko5Var;
        J();
    }

    public km2(pq2 pq2Var, ar2 ar2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<cf3> set = pq2Var.c;
        Set set2 = pq2Var.g;
        for (cf3 cf3Var : set) {
            byte b = cf3Var.c;
            byte b2 = cf3Var.b;
            boolean z = b == 0;
            y39 y39Var = cf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(y39Var);
                } else {
                    hashSet.add(y39Var);
                }
            } else if (b == 2) {
                hashSet3.add(y39Var);
            } else if (b2 == 2) {
                hashSet5.add(y39Var);
            } else {
                hashSet2.add(y39Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(y39.a(s19.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ar2Var;
    }

    public km2(kac kacVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = kacVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        kacVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public km2(Activity activity, WallpapersListActivity wallpapersListActivity, d0d d0dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = d0dVar;
    }

    public /* synthetic */ km2(byte b, boolean z) {
        this.a = b;
    }

    public km2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public km2(dv1 dv1Var) {
        this.a = (byte) 2;
        this.f = dv1Var;
        v43 v43Var = v43.h;
        this.d = new fm0(0, this, v43Var, 320L, true);
        this.e = new fm0(1, this, v43Var, 320L, true);
    }

    public km2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public km2(ww9 ww9Var, m2a m2aVar, yw9 yw9Var, yw9 yw9Var2, yw9 yw9Var3) {
        this.a = (byte) 12;
        this.f = ww9Var;
        this.b = m2aVar;
        this.c = yw9Var;
        this.d = yw9Var2;
        this.e = yw9Var3;
    }

    public km2(pb3 pb3Var, jnf jnfVar) {
        this.a = (byte) 3;
        this.b = pb3Var;
        this.f = jnfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
