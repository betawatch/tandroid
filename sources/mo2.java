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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mo2 implements pb4, z59, gq5, y59, bt2, r7a, job {
    public static final s07 h = new s07(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public mo2(int[] iArr, int i, h68[] h68VarArr) {
        lo2 lo2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = h68VarArr;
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
                ((ArrayList) this.d).add(new j68(Color.rgb(v((i9 >> 10) & 31, 5, 8), v((i9 >> 5) & 31, 5, 8), v(i9 & 31, 5, 8)), iArr2[i9]));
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
                prb.b("Can not split a box with only 1 color");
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
            j68 j68Var = new j68(Color.rgb(v(Math.round(i20 / f), 5, 8), v(Math.round(i22 / f), 5, 8), v(Math.round(i23 / f), 5, 8)), i21);
            if (!I(j68Var.b())) {
                arrayList.add(j68Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(mo2 mo2Var, nxf nxfVar) {
        cxf M;
        byte b = nxfVar.e;
        if (b == 2 && ((cxf) mo2Var.e) != null) {
            mo2Var.N();
        }
        if (b == 2) {
            M = new cxf((xle) mo2Var.b, (String) mo2Var.d);
            mo2Var.e = M;
        } else {
            M = mo2Var.M();
            mo2Var.e = M;
        }
        j7f.h(M);
        nxfVar.d = M.h;
        M.b.add(nxfVar);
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
        x7c x7cVar = (x7c) ((m7a) this.b).b;
        x7cVar.getClass();
        x7cVar.f(new thd(x7cVar, (byte) 1));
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
        mg8 mg8Var = new mg8(2, false, false, null);
        mg8Var.F = false;
        mg8Var.Y = new kx8((Object) this, (byte) 27);
        wallpapersListActivity.presentFragment(mg8Var);
    }

    public final void D(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            amf.a("String array is empty and is ignored by put method.");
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
                amf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    amf.a(sb2.toString());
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
                amf.a("Input Array of elements is too big, cutting off.");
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
        if (r && ((jm7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ry7("Firebase-Messaging-Network-Io"));
            return ((qm4) ((rm4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: a65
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
                            im4 im4Var = (im4) mo2Var.c;
                            im4Var.a();
                            xm4 xm4Var = im4Var.c;
                            String str3 = xm4Var.a;
                            im4Var.a();
                            wh9 wh9Var = new wh9(jm7.b(im4Var), xm4Var.b, str3, str, str2);
                            pe4 pe4Var = (pe4) mo2Var.b;
                            xtb b4 = ytb.b();
                            b4.c = new xb4[]{xzd.a};
                            b4.a = new eza(pe4Var, wh9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return pe4Var.e(0, b4.a()).continueWith(executorService, new xd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(mo2.q(task)) : ((qm4) ((rm4) mo2Var.d)).e().continueWithTask(executorService, new xd4(mo2Var, ((ib0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: a65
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
                            im4 im4Var = (im4) mo2Var.c;
                            im4Var.a();
                            xm4 xm4Var = im4Var.c;
                            String str3 = xm4Var.a;
                            im4Var.a();
                            wh9 wh9Var = new wh9(jm7.b(im4Var), xm4Var.b, str3, str, str2);
                            pe4 pe4Var = (pe4) mo2Var.b;
                            xtb b4 = ytb.b();
                            b4.c = new xb4[]{xzd.a};
                            b4.a = new eza(pe4Var, wh9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return pe4Var.e(0, b4.a()).continueWith(executorService, new xd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(mo2.q(task)) : ((qm4) ((rm4) mo2Var.d)).e().continueWithTask(executorService, new xd4(mo2Var, ((ib0) task.getResult()).a));
                    }
                }
            });
        }
        eq eqVar = (eq) this.e;
        String b3 = jm7.b((im4) eqVar.a);
        Bundle bundle = new Bundle();
        try {
            eqVar.k(b3, bundle, r);
            sy9 sy9Var = (sy9) eqVar.c;
            mr3 mr3Var = mr3.d;
            pwf pwfVar = sy9Var.c;
            if (pwfVar.b() >= 12000000) {
                yvf t = yvf.t(sy9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new uqf(i, 1, bundle, (byte) 1)).continueWith(mr3Var, yld.b);
            } else if (pwfVar.a() != 0) {
                forException = sy9Var.d(bundle).continueWithTask(mr3Var, new qgc(sy9Var, bundle, objArr == true ? 1 : 0, (byte) 24));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new tc(b2), new km4(eqVar));
    }

    public final void G() {
        zd3 zd3Var = (zd3) this.b;
        synchronized (zd3Var) {
            zd3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return c(m99.a(cls));
    }

    public final boolean I(float[] fArr) {
        h68[] h68VarArr = (h68[]) this.e;
        if (h68VarArr != null && h68VarArr.length > 0) {
            for (h68 h68Var : h68VarArr) {
                h68Var.getClass();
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
        pee peeVar;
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
        qs5 qs5Var = (qs5) this.c;
        int i2 = qs5Var.b;
        if (i2 == 0 || (i = qs5Var.c) == 0) {
            peeVar = new pee(context, 0, 0, this);
            this.e = peeVar;
        } else {
            peeVar = new pee(context, i2, i, this);
            this.e = peeVar;
        }
        Uri uri2 = (Uri) this.d;
        j7f.h(uri2);
        peeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        pee peeVar = (pee) this.e;
        if (peeVar != null) {
            peeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final cxf M() {
        if (((cxf) this.e) == null) {
            cxf cxfVar = new cxf((xle) this.b, (String) this.d);
            this.e = cxfVar;
            cxfVar.b(1);
        }
        return (cxf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        njf njfVar;
        int i2;
        long j;
        cxf cxfVar = (cxf) this.e;
        if (cxfVar != null) {
            Map map = cxfVar.e;
            List<cpf> list = cxfVar.d;
            List<hld> list2 = cxfVar.c;
            List<nxf> list3 = cxfVar.b;
            af1 af1Var = cxfVar.j;
            if (af1Var != null) {
                af1Var.l = null;
                cxfVar.j = null;
            }
            long j2 = cxfVar.i;
            njf m = pjf.m();
            m.c();
            pjf.t((pjf) m.b, j2);
            String str = cxfVar.l;
            if (str != null) {
                m.c();
                pjf.y((pjf) m.b, str);
            }
            String str2 = cxfVar.m;
            if (str2 != null) {
                m.c();
                pjf.u((pjf) m.b, str2);
            }
            wif l = zif.l();
            String str3 = cxf.o;
            l.c();
            zif.n((zif) l.b, str3);
            String str4 = cxfVar.g;
            l.c();
            zif.m((zif) l.b, str4);
            zif zifVar = (zif) l.a();
            m.c();
            pjf.r((pjf) m.b, zifVar);
            jz2 jz2Var = cxfVar.a;
            zjf l2 = bkf.l();
            Object zza = jz2Var.zza();
            if (zza != null) {
                vlf l3 = xlf.l();
                l3.c();
                xlf.m((xlf) l3.b, (String) zza);
                xlf xlfVar = (xlf) l3.a();
                l2.c();
                bkf.m((bkf) l2.b, xlfVar);
            }
            String str5 = cxfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    bl6 bl6Var = cxf.n;
                    Log.w(bl6Var.a, bl6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                bkf.n((bkf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (nxf nxfVar : list3) {
                    nxfVar.getClass();
                    wjf l4 = xjf.l();
                    byte b = nxfVar.e;
                    l4.c();
                    xjf.p((xjf) l4.b, b);
                    int i3 = (int) (nxfVar.b - nxfVar.d);
                    l4.c();
                    xjf.m((xjf) l4.b, i3);
                    Integer num = nxfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        xjf.n((xjf) l4.b, intValue);
                    }
                    Boolean bool = nxfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        xjf.o((xjf) l4.b, booleanValue);
                    }
                    arrayList.add((xjf) l4.a());
                }
                l2.c();
                bkf.o((bkf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (hld hldVar : list2) {
                    hldVar.getClass();
                    ikf l5 = kkf.l();
                    int i5 = (int) (hldVar.b - hldVar.c);
                    l5.c();
                    kkf.m((kkf) l5.b, i5);
                    byte b2 = hldVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    kkf.n((kkf) l5.b, i6);
                    arrayList2.add((kkf) l5.a());
                }
                i = 1;
                l2.c();
                bkf.q((bkf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                njfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (cpf cpfVar : list) {
                    String str6 = cpfVar.a;
                    sjf l6 = ujf.l();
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
                    ujf.q((ujf) l6.b, i2);
                    int i7 = (int) cpfVar.b;
                    l6.c();
                    ujf.m((ujf) l6.b, i7);
                    int i8 = cpfVar.c;
                    l6.c();
                    ujf.n((ujf) l6.b, i8);
                    int i9 = (int) (cpfVar.d - cpfVar.f);
                    l6.c();
                    ujf.o((ujf) l6.b, i9);
                    int i10 = (int) (cpfVar.e - cpfVar.f);
                    l6.c();
                    ujf.p((ujf) l6.b, i10);
                    arrayList3.add((ujf) l6.a());
                    m = m;
                    i4 = 2;
                }
                njfVar = m;
                l2.c();
                bkf.p((bkf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (tld tldVar : map.values()) {
                    tldVar.getClass();
                    dkf l7 = fkf.l();
                    byte b3 = tldVar.e;
                    l7.c();
                    fkf.p((fkf) l7.b, b3);
                    int i11 = tldVar.d.get();
                    l7.c();
                    fkf.m((fkf) l7.b, i11);
                    int i12 = (int) (tldVar.a - tldVar.c);
                    l7.c();
                    fkf.n((fkf) l7.b, i12);
                    int i13 = (int) (tldVar.b - tldVar.c);
                    l7.c();
                    fkf.o((fkf) l7.b, i13);
                    arrayList4.add((fkf) l7.a());
                }
                l2.c();
                bkf.r((bkf) l2.b, arrayList4);
            }
            bkf bkfVar = (bkf) l2.a();
            njfVar.c();
            pjf.q((pjf) njfVar.b, bkfVar);
            cxfVar.f.a((pjf) njfVar.a(), rv7.I3);
            this.e = null;
        }
    }

    @Override // bt2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(m99.a(cls))) {
            id8.j(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((bt2) this.f).a(cls);
        if (!cls.equals(h79.class)) {
            return a;
        }
        return new wm9();
    }

    @Override // job
    public final int b(long j) {
        long[] jArr = (long[]) this.c;
        int b = nmc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // bt2
    public final Set c(m99 m99Var) {
        if (((Set) this.e).contains(m99Var)) {
            return ((bt2) this.f).c(m99Var);
        }
        id8.j(m99Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // job
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // bt2
    public final a69 e(Class cls) {
        return i(m99.a(cls));
    }

    @Override // bt2
    public final n28 f(m99 m99Var) {
        if (((Set) this.d).contains(m99Var)) {
            return ((bt2) this.f).f(m99Var);
        }
        id8.j(m99Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // job
    public final List g(long j) {
        vgc vgcVar = (vgc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        vgcVar.g(j, vgcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        vgcVar.i(j, false, vgcVar.h, treeMap);
        vgcVar.h(j, map, hashMap, vgcVar.h, treeMap);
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
                ygc ygcVar = (ygc) hashMap.get(pair.first);
                ygcVar.getClass();
                arrayList2.add(new h73(null, null, null, decodeByteArray, ygcVar.c, 0, ygcVar.e, ygcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, ygcVar.f, ygcVar.g, false, -16777216, ygcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            ygc ygcVar2 = (ygc) hashMap.get(entry.getKey());
            ygcVar2.getClass();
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
            float f = ygcVar2.c;
            int i10 = ygcVar2.d;
            g73Var.e = f;
            g73Var.f = i10;
            g73Var.g = ygcVar2.e;
            g73Var.h = ygcVar2.b;
            g73Var.l = ygcVar2.f;
            float f2 = ygcVar2.i;
            int i11 = ygcVar2.h;
            g73Var.k = f2;
            g73Var.j = i11;
            g73Var.p = ygcVar2.j;
            arrayList2.add(g73Var.a());
        }
        return arrayList2;
    }

    @Override // z59
    public final Object get() {
        switch (this.a) {
            case 4:
                return new nf3((Executor) ((z59) this.b).get(), (lm7) ((z59) this.c).get(), (lp3) ((bn9) this.d).get(), (a1a) ((z59) this.e).get(), (a1a) ((z59) this.f).get());
            case 9:
                return new zi9((z1c) ((y59) this.b).get(), (rm4) ((xw5) this.c).a, (rs) ((y59) this.d).get(), (bj9) ((y59) this.e).get(), (dla) ((y59) this.f).get());
            default:
                return new dja((im4) ((xw5) this.b).a, (rm4) ((xw5) this.c).a, (hka) ((y59) this.d).get(), (w74) ((y59) this.e).get(), (d03) ((xw5) this.f).a);
        }
    }

    @Override // r7a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // job
    public final int h() {
        return ((long[]) this.c).length;
    }

    @Override // bt2
    public final a69 i(m99 m99Var) {
        if (((Set) this.c).contains(m99Var)) {
            return ((bt2) this.f).i(m99Var);
        }
        id8.j(m99Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    public final byte[] j() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = m7d.b;
        BigInteger bigInteger3 = m7d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            prb.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = m7d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            gi6.j("peer pubkey out of range");
            return null;
        }
        byte[] b2 = m7d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = m7d.d(b2, bArr2, bArr3);
        byte[] d2 = m7d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        bg4.b("wear-auth: built answer; session " + m7d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[rv7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // r7a
    public final void k(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((c2a) this.f).d;
        e2a e2aVar = (e2a) this.e;
        e2a e2aVar2 = (e2a) this.c;
        e2a e2aVar3 = (e2a) this.d;
        boolean isAttachedToWindow = ((s7a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : o40.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            e2aVar2.e(false, isAttachedToWindow);
            e2aVar3.e(false, isAttachedToWindow);
            e2aVar.e(true, isAttachedToWindow);
            bm.W3(e2aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            e2aVar2.e(true, isAttachedToWindow);
            e2aVar3.e(false, isAttachedToWindow);
            e2aVar.e(false, isAttachedToWindow);
            bm.W3(e2aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            e2aVar3.c(hi6.a0("UpToFileSize", null, 2131743381, bm.j0(B, true, false)), false, true);
            e2aVar2.e(false, isAttachedToWindow);
            e2aVar3.e(true, isAttachedToWindow);
            e2aVar.e(false, isAttachedToWindow);
            bm.W3(e2aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.d0().c = B;
            saveToGallerySettingsActivity.e0();
        }
    }

    @Override // bt2
    public final Object l(m99 m99Var) {
        if (((Set) this.b).contains(m99Var)) {
            return ((bt2) this.f).l(m99Var);
        }
        id8.j(m99Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final wwd m() {
        j7f.i((String) this.f, "setActionToken is required before calling build().");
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
        j7f.i((String) this.c, "setObject is required before calling build().");
        j7f.i((String) this.d, "setObject is required before calling build().");
        return new wwd("AssistAction", (String) this.c, (String) this.d, null, new erd(), (String) this.e, (Bundle) this.b);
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

    public final n28 o(Class cls) {
        return f(m99.a(cls));
    }

    public final void p(fw2 fw2Var) {
        m7a m7aVar = (m7a) this.b;
        u65 u65Var = new u65(this, fw2Var);
        m7aVar.getClass();
        j7f.e("getMapAsync() must be called on the main thread");
        x7c x7cVar = (x7c) m7aVar.b;
        bn9 bn9Var = (bn9) x7cVar.b;
        if (bn9Var != null) {
            bn9Var.s(u65Var);
        } else {
            ((ArrayList) x7cVar.h).add(u65Var);
        }
    }

    @Override // r7a
    public final int p0() {
        return 0;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        im4 im4Var = (im4) this.c;
        im4Var.a();
        Context context = im4Var.a;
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

    public final npb s(int i) {
        npb npbVar;
        HashMap hashMap = (HashMap) this.c;
        npb npbVar2 = (npb) hashMap.get(Integer.valueOf(i));
        if (npbVar2 != null) {
            return npbVar2;
        }
        final u37 u37Var = (u37) this.e;
        u37Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        npbVar = new df3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(y57.class), b);
                    } else {
                        if (i != 4) {
                            gi6.j(ps9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                        npbVar = new npb() { // from class: cf3
                            @Override // npb
                            public final Object get() {
                                byte b5 = b4;
                                u37 u37Var2 = u37Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return ff3.e((Class) obj, u37Var2);
                                    case 1:
                                        return ff3.e((Class) obj, u37Var2);
                                    case 2:
                                        return ff3.e((Class) obj, u37Var2);
                                    default:
                                        return new i59(u37Var2, (zd3) ((mo2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(y57.class);
                    npbVar = new npb() { // from class: cf3
                        @Override // npb
                        public final Object get() {
                            byte b5 = b3;
                            u37 u37Var2 = u37Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return ff3.e((Class) obj, u37Var2);
                                case 1:
                                    return ff3.e((Class) obj, u37Var2);
                                case 2:
                                    return ff3.e((Class) obj, u37Var2);
                                default:
                                    return new i59(u37Var2, (zd3) ((mo2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(y57.class);
                npbVar = new npb() { // from class: cf3
                    @Override // npb
                    public final Object get() {
                        byte b5 = b2;
                        u37 u37Var2 = u37Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return ff3.e((Class) obj, u37Var2);
                            case 1:
                                return ff3.e((Class) obj, u37Var2);
                            case 2:
                                return ff3.e((Class) obj, u37Var2);
                            default:
                                return new i59(u37Var2, (zd3) ((mo2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(y57.class);
            npbVar = new npb() { // from class: cf3
                @Override // npb
                public final Object get() {
                    byte b5 = b;
                    u37 u37Var2 = u37Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return ff3.e((Class) obj, u37Var2);
                        case 1:
                            return ff3.e((Class) obj, u37Var2);
                        case 2:
                            return ff3.e((Class) obj, u37Var2);
                        default:
                            return new i59(u37Var2, (zd3) ((mo2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), npbVar);
        return npbVar;
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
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
        r6d r6dVar = (r6d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(wf4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = rt5.H(null, intent.getData(), (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    r6dVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            }
            bm.e((String) this.b);
            try {
                try {
                    this.f = new File(wf4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e12 = bm.e1();
                    Bitmap H2 = rt5.H((String) this.b, null, (float) e12.x, (float) e12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        r6dVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        bg4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            bg4.g(e3, true);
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
                bg4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void x() {
        m7a m7aVar = (m7a) this.b;
        x7c x7cVar = (x7c) m7aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            x7cVar.getClass();
            x7cVar.f(new thd(x7cVar, (byte) 0));
            if (((bn9) x7cVar.b) == null) {
                x7c.d(m7aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        x7c x7cVar = (x7c) ((m7a) this.b).b;
        bn9 bn9Var = (bn9) x7cVar.b;
        if (bn9Var == null) {
            while (!((LinkedList) x7cVar.c).isEmpty() && ((thd) ((LinkedList) x7cVar.c).getLast()).a() >= 1) {
                ((LinkedList) x7cVar.c).removeLast();
            }
        } else {
            try {
                acf acfVar = (acf) bn9Var.c;
                acfVar.V(acfVar.R(), 5);
            } catch (RemoteException e) {
                xad.g(e);
            }
        }
    }

    public final void z() {
        x7c x7cVar = (x7c) ((m7a) this.b).b;
        bn9 bn9Var = (bn9) x7cVar.b;
        if (bn9Var == null) {
            while (!((LinkedList) x7cVar.c).isEmpty() && ((thd) ((LinkedList) x7cVar.c).getLast()).a() >= 5) {
                ((LinkedList) x7cVar.c).removeLast();
            }
        } else {
            try {
                acf acfVar = (acf) bn9Var.c;
                acfVar.V(acfVar.R(), 4);
            } catch (RemoteException e) {
                xad.g(e);
            }
        }
    }

    @Override // r7a
    public final void A() {
    }

    @Override // pb4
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

    public mo2(xle xleVar, imd imdVar, String str) {
        this.a = (byte) 23;
        this.b = xleVar;
        this.c = imdVar;
        this.d = str;
        this.f = new ajd((Object) this, (byte) 11);
    }

    public mo2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = ls3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mo2(Context context) {
        this(context, new qs5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public mo2(Context context, im4 im4Var, rm4 rm4Var, eq eqVar, jm7 jm7Var) {
        this.a = (byte) 5;
        this.b = new pe4(context, pe4.t, xo.g, b65.c);
        this.c = im4Var;
        this.d = rm4Var;
        this.e = eqVar;
        this.f = jm7Var;
    }

    public mo2(Context context, qs5 qs5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = qs5Var;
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
            m99 m99Var = lh3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(m99Var);
                } else {
                    hashSet.add(m99Var);
                }
            } else if (b == 2) {
                hashSet3.add(m99Var);
            } else if (b2 == 2) {
                hashSet5.add(m99Var);
            } else {
                hashSet2.add(m99Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(m99.a(h79.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = bt2Var;
    }

    public mo2(vgc vgcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = vgcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        vgcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public mo2(Activity activity, WallpapersListActivity wallpapersListActivity, r6d r6dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = r6dVar;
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

    public mo2(c2a c2aVar, s7a s7aVar, e2a e2aVar, e2a e2aVar2, e2a e2aVar3) {
        this.a = (byte) 12;
        this.f = c2aVar;
        this.b = s7aVar;
        this.c = e2aVar;
        this.d = e2aVar2;
        this.e = e2aVar3;
    }

    public mo2(zd3 zd3Var, utf utfVar) {
        this.a = (byte) 3;
        this.b = zd3Var;
        this.f = utfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
