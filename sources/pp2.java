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
import j$.util.Objects;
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
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pp2 implements df4, uc9, bv5, tc9, gu2, mfa, owb {
    public static final n67 h = new n67(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pp2(int[] iArr, int i, yc8[] yc8VarArr) {
        op2 op2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = yc8VarArr;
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
                lq2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new ad8(Color.rgb(u((i9 >> 10) & 31, 5, 8), u((i9 >> 5) & 31, 5, 8), u(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new op2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (op2Var = (op2) priorityQueue.poll()) != null) {
            int i10 = op2Var.b;
            int i11 = op2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            pp2 pp2Var = op2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                wzb.b("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = op2Var.e - op2Var.d;
            int i13 = op2Var.g - op2Var.f;
            int i14 = op2Var.i - op2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) pp2Var.b;
            int[] iArr5 = (int[]) pp2Var.c;
            t(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, op2Var.b + 1);
            t(i15, i11, op2Var.b, iArr4);
            int i16 = op2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = op2Var.b;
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
            op2 op2Var2 = new op2(pp2Var, i11 + 1, op2Var.b);
            op2Var.b = i11;
            op2Var.a();
            priorityQueue.offer(op2Var2);
            priorityQueue.offer(op2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            op2 op2Var3 = (op2) it.next();
            pp2 pp2Var2 = op2Var3.j;
            int[] iArr6 = (int[]) pp2Var2.b;
            int[] iArr7 = (int[]) pp2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = op2Var3.a; i24 <= op2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            ad8 ad8Var = new ad8(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!I(ad8Var.b())) {
                arrayList.add(ad8Var);
            }
        }
        this.d = arrayList;
    }

    public static void M(pp2 pp2Var, x7g x7gVar) {
        m7g N;
        byte b = x7gVar.e;
        if (b == 2 && ((m7g) pp2Var.e) != null) {
            pp2Var.O();
        }
        if (b == 2) {
            N = new m7g((hwe) pp2Var.b, (String) pp2Var.d);
            pp2Var.e = N;
        } else {
            N = pp2Var.N();
            pp2Var.e = N;
        }
        mif.h(N);
        x7gVar.d = N.h;
        N.b.add(x7gVar);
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

    public static int u(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public final void A() {
        igc igcVar = (igc) ((gfa) this.b).b;
        e29 e29Var = (e29) igcVar.b;
        if (e29Var == null) {
            while (!((LinkedList) igcVar.c).isEmpty() && ((ksd) ((LinkedList) igcVar.c).getLast()).a() >= 5) {
                ((LinkedList) igcVar.c).removeLast();
            }
        } else {
            try {
                kmf kmfVar = (kmf) e29Var.c;
                kmfVar.V(kmfVar.R(), 4);
            } catch (RemoteException e) {
                hpd.i(e);
            }
        }
    }

    public final void B() {
        igc igcVar = (igc) ((gfa) this.b).b;
        igcVar.getClass();
        igcVar.f(new ksd(igcVar, (byte) 1));
    }

    public final synchronized void C(qlc qlcVar) {
        nif.q(((AtomicInteger) this.e).getAndDecrement() > 0);
        jr a = ((qlc) this.f).a();
        if (!Objects.equals(qlcVar.b, ((qlc) this.d).b)) {
            String n = ns7.n(qlcVar.b);
            nif.h(n == null || ns7.i(n), "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(qlcVar.c, ((qlc) this.d).c)) {
            a.t(qlcVar.c);
        }
        int i = qlcVar.a;
        qlc qlcVar2 = (qlc) this.d;
        if (i != qlcVar2.a) {
            a.a = i;
        }
        int i2 = qlcVar.d;
        if (i2 != qlcVar2.d) {
            a.b = i2;
        }
        qlc e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((qlc) this.d).equals((qlc) this.f)) {
            ((fzb) this.c).f(new s34(this, e, (byte) 14));
        }
    }

    public final void D() {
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
        fn8 fn8Var = new fn8(2, false, false, null);
        fn8Var.I = false;
        fn8Var.b0 = new d99((Object) this, (byte) 20);
        wallpapersListActivity.presentFragment(fn8Var);
    }

    public final void E(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            wwf.a("String array is empty and is ignored by put method.");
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
                wwf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    wwf.a(sb2.toString());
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
                wwf.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    public final Task F() {
        Task forException;
        int i;
        boolean r = r();
        final byte b = 1;
        if (r && ((ds7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new v48("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((iq4) ((jq4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: ra5
                public final /* synthetic */ pp2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    pp2 pp2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pp2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            aq4 aq4Var = (aq4) pp2Var.c;
                            aq4Var.a();
                            pq4 pq4Var = aq4Var.c;
                            String str3 = pq4Var.a;
                            aq4Var.a();
                            uo9 uo9Var = new uo9(ds7.b(aq4Var), pq4Var.b, str3, str, str2);
                            di4 di4Var = (di4) pp2Var.b;
                            e2c b4 = f2c.b();
                            b4.c = new lf4[]{nae.a};
                            b4.a = new hsa(di4Var, uo9Var, (byte) 21);
                            b4.d = (char) 39001;
                            return di4Var.e(0, b4.a()).continueWith(executorService, new lf3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(pp2.q(task)) : ((iq4) ((jq4) pp2Var.d)).e().continueWithTask(executorService, new lf3(pp2Var, ((tb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: ra5
                public final /* synthetic */ pp2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    pp2 pp2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pp2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            aq4 aq4Var = (aq4) pp2Var.c;
                            aq4Var.a();
                            pq4 pq4Var = aq4Var.c;
                            String str3 = pq4Var.a;
                            aq4Var.a();
                            uo9 uo9Var = new uo9(ds7.b(aq4Var), pq4Var.b, str3, str, str2);
                            di4 di4Var = (di4) pp2Var.b;
                            e2c b4 = f2c.b();
                            b4.c = new lf4[]{nae.a};
                            b4.a = new hsa(di4Var, uo9Var, (byte) 21);
                            b4.d = (char) 39001;
                            return di4Var.e(0, b4.a()).continueWith(executorService, new lf3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(pp2.q(task)) : ((iq4) ((jq4) pp2Var.d)).e().continueWithTask(executorService, new lf3(pp2Var, ((tb0) task.getResult()).a));
                    }
                }
            });
        }
        fq fqVar = (fq) this.e;
        String b3 = ds7.b((aq4) fqVar.a);
        Bundle bundle = new Bundle();
        try {
            fqVar.k(b3, bundle, r);
            i6a i6aVar = (i6a) fqVar.c;
            cu3 cu3Var = cu3.d;
            z6g z6gVar = i6aVar.c;
            if (z6gVar.b() < 12000000) {
                forException = z6gVar.a() != 0 ? i6aVar.d(bundle).continueWithTask(cu3Var, new jzf(i6aVar, bundle)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                i6g t = i6g.t(i6aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new e1g(i, 1, bundle, (byte) 1)).continueWith(cu3Var, wld.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new tc(b), new cq4(fqVar));
    }

    public final void G() {
        uf3 uf3Var = (uf3) this.b;
        synchronized (uf3Var) {
            uf3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return c(kg9.a(cls));
    }

    public final boolean I(float[] fArr) {
        yc8[] yc8VarArr = (yc8[]) this.e;
        if (yc8VarArr != null && yc8VarArr.length > 0) {
            for (yc8 yc8Var : yc8VarArr) {
                yc8Var.getClass();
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
        zoe zoeVar;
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
        ox5 ox5Var = (ox5) this.c;
        int i2 = ox5Var.b;
        if (i2 == 0 || (i = ox5Var.c) == 0) {
            zoeVar = new zoe(context, 0, 0, this);
            this.e = zoeVar;
        } else {
            zoeVar = new zoe(context, i2, i, this);
            this.e = zoeVar;
        }
        Uri uri2 = (Uri) this.d;
        mif.h(uri2);
        zoeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        zoe zoeVar = (zoe) this.e;
        if (zoeVar != null) {
            zoeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ((TextView) this.c).setAlpha(cm.U1(0.5f, 1.0f, ((fo0) this.e).e));
        ((ax1) this.f).b(this);
    }

    public final m7g N() {
        if (((m7g) this.e) == null) {
            m7g m7gVar = new m7g((hwe) this.b, (String) this.d);
            this.e = m7gVar;
            m7gVar.b(1);
        }
        return (m7g) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void O() {
        int i;
        xtf xtfVar;
        int i2;
        long j;
        m7g m7gVar = (m7g) this.e;
        if (m7gVar != null) {
            Map map = m7gVar.e;
            List<nzf> list = m7gVar.d;
            List<yvd> list2 = m7gVar.c;
            List<x7g> list3 = m7gVar.b;
            rf1 rf1Var = m7gVar.j;
            if (rf1Var != null) {
                rf1Var.l = null;
                m7gVar.j = null;
            }
            long j2 = m7gVar.i;
            xtf m = ztf.m();
            m.c();
            ztf.t((ztf) m.b, j2);
            String str = m7gVar.l;
            if (str != null) {
                m.c();
                ztf.y((ztf) m.b, str);
            }
            String str2 = m7gVar.m;
            if (str2 != null) {
                m.c();
                ztf.u((ztf) m.b, str2);
            }
            gtf l = jtf.l();
            String str3 = m7g.o;
            l.c();
            jtf.n((jtf) l.b, str3);
            String str4 = m7gVar.g;
            l.c();
            jtf.m((jtf) l.b, str4);
            jtf jtfVar = (jtf) l.a();
            m.c();
            ztf.r((ztf) m.b, jtfVar);
            o03 o03Var = m7gVar.a;
            kuf l2 = muf.l();
            Object zza = o03Var.zza();
            if (zza != null) {
                fwf l3 = hwf.l();
                l3.c();
                hwf.m((hwf) l3.b, (String) zza);
                hwf hwfVar = (hwf) l3.a();
                l2.c();
                muf.m((muf) l2.b, hwfVar);
            }
            String str5 = m7gVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    jq6 jq6Var = m7g.n;
                    Log.w(jq6Var.a, jq6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                muf.n((muf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (x7g x7gVar : list3) {
                    x7gVar.getClass();
                    guf l4 = iuf.l();
                    byte b = x7gVar.e;
                    l4.c();
                    iuf.p((iuf) l4.b, b);
                    int i3 = (int) (x7gVar.b - x7gVar.d);
                    l4.c();
                    iuf.m((iuf) l4.b, i3);
                    Integer num = x7gVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        iuf.n((iuf) l4.b, intValue);
                    }
                    Boolean bool = x7gVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        iuf.o((iuf) l4.b, booleanValue);
                    }
                    arrayList.add((iuf) l4.a());
                }
                l2.c();
                muf.o((muf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (yvd yvdVar : list2) {
                    yvdVar.getClass();
                    tuf l5 = vuf.l();
                    int i5 = (int) (yvdVar.b - yvdVar.c);
                    l5.c();
                    vuf.m((vuf) l5.b, i5);
                    byte b2 = yvdVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    vuf.n((vuf) l5.b, i6);
                    arrayList2.add((vuf) l5.a());
                }
                i = 1;
                l2.c();
                muf.q((muf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                xtfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (nzf nzfVar : list) {
                    String str6 = nzfVar.a;
                    cuf l6 = euf.l();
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
                    euf.q((euf) l6.b, i2);
                    int i7 = (int) nzfVar.b;
                    l6.c();
                    euf.m((euf) l6.b, i7);
                    int i8 = nzfVar.c;
                    l6.c();
                    euf.n((euf) l6.b, i8);
                    int i9 = (int) (nzfVar.d - nzfVar.f);
                    l6.c();
                    euf.o((euf) l6.b, i9);
                    int i10 = (int) (nzfVar.e - nzfVar.f);
                    l6.c();
                    euf.p((euf) l6.b, i10);
                    arrayList3.add((euf) l6.a());
                    m = m;
                    i4 = 2;
                }
                xtfVar = m;
                l2.c();
                muf.p((muf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (jwd jwdVar : map.values()) {
                    jwdVar.getClass();
                    ouf l7 = quf.l();
                    byte b3 = jwdVar.e;
                    l7.c();
                    quf.p((quf) l7.b, b3);
                    int i11 = jwdVar.d.get();
                    l7.c();
                    quf.m((quf) l7.b, i11);
                    int i12 = (int) (jwdVar.a - jwdVar.c);
                    l7.c();
                    quf.n((quf) l7.b, i12);
                    int i13 = (int) (jwdVar.b - jwdVar.c);
                    l7.c();
                    quf.o((quf) l7.b, i13);
                    arrayList4.add((quf) l7.a());
                }
                l2.c();
                muf.r((muf) l2.b, arrayList4);
            }
            muf mufVar = (muf) l2.a();
            xtfVar.c();
            ztf.q((ztf) xtfVar.b, mufVar);
            m7gVar.f.a((ztf) xtfVar.a(), v18.I3);
            this.e = null;
        }
    }

    @Override // owb
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = ovc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // gu2
    public final Object b(Class cls) {
        if (!((Set) this.b).contains(kg9.a(cls))) {
            xt9.b(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object b = ((gu2) this.f).b(cls);
        if (!cls.equals(ce9.class)) {
            return b;
        }
        return new yt9();
    }

    @Override // gu2
    public final Set c(kg9 kg9Var) {
        if (((Set) this.e).contains(kg9Var)) {
            return ((gu2) this.f).c(kg9Var);
        }
        xt9.b(kg9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // owb
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // gu2
    public final vc9 e(Class cls) {
        return g(kg9.a(cls));
    }

    @Override // gu2
    public final b98 f(kg9 kg9Var) {
        if (((Set) this.d).contains(kg9Var)) {
            return ((gu2) this.f).f(kg9Var);
        }
        xt9.b(kg9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // gu2
    public final vc9 g(kg9 kg9Var) {
        if (((Set) this.c).contains(kg9Var)) {
            return ((gu2) this.f).g(kg9Var);
        }
        xt9.b(kg9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // mfa
    public final int g0() {
        return 0;
    }

    @Override // uc9
    public final Object get() {
        switch (this.a) {
            case 4:
                return new jh3((Executor) ((uc9) this.b).get(), (fs7) ((uc9) this.c).get(), (re3) ((e29) this.d).get(), (p8a) ((uc9) this.e).get(), (p8a) ((uc9) this.f).get());
            case 11:
                return new yp9((lac) ((tc9) this.b).get(), (jq4) ((x16) this.c).a, (ss) ((tc9) this.d).get(), (aq9) ((tc9) this.e).get(), (eta) ((tc9) this.f).get());
            default:
                return new dra((aq4) ((x16) this.b).a, (jq4) ((x16) this.c).a, (gsa) ((tc9) this.d).get(), (sa4) ((tc9) this.e).get(), (i13) ((x16) this.f).a);
        }
    }

    @Override // mfa
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // owb
    public final List h(long j) {
        opc opcVar = (opc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        opcVar.g(j, opcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        opcVar.i(j, false, opcVar.h, treeMap);
        opcVar.h(j, map, hashMap, opcVar.h, treeMap);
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
                rpc rpcVar = (rpc) hashMap.get(pair.first);
                rpcVar.getClass();
                arrayList2.add(new k83(null, null, null, decodeByteArray, rpcVar.c, 0, rpcVar.e, rpcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, rpcVar.f, rpcVar.g, false, -16777216, rpcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            rpc rpcVar2 = (rpc) hashMap.get(entry.getKey());
            rpcVar2.getClass();
            j83 j83Var = (j83) entry.getValue();
            CharSequence charSequence = j83Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (xj3 xj3Var : (xj3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xj3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(xj3Var), spannableStringBuilder.getSpanEnd(xj3Var), (CharSequence) "");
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
            float f = rpcVar2.c;
            int i10 = rpcVar2.d;
            j83Var.e = f;
            j83Var.f = i10;
            j83Var.g = rpcVar2.e;
            j83Var.h = rpcVar2.b;
            j83Var.l = rpcVar2.f;
            float f2 = rpcVar2.i;
            int i11 = rpcVar2.h;
            j83Var.k = f2;
            j83Var.j = i11;
            j83Var.p = rpcVar2.j;
            arrayList2.add(j83Var.a());
        }
        return arrayList2;
    }

    @Override // gu2
    public final Object i(kg9 kg9Var) {
        if (((Set) this.b).contains(kg9Var)) {
            return ((gu2) this.f).i(kg9Var);
        }
        xt9.b(kg9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] j() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = xhd.b;
        BigInteger bigInteger3 = xhd.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            wzb.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = xhd.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            nn6.k("peer pubkey out of range");
            return null;
        }
        byte[] b2 = xhd.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = xhd.d(b2, bArr2, bArr3);
        byte[] d2 = xhd.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        pj4.b("wear-auth: built answer; session " + xhd.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[v18.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    public final h7e k() {
        mif.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        E("actionToken", (String) this.f);
        String str = (String) this.c;
        if ((str == null ? null : new String(str)) == null) {
            this.c = "AssistAction";
            E("name", "AssistAction");
        }
        String str2 = (String) this.d;
        if ((str2 != null ? new String(str2) : null) == null) {
            String valueOf = String.valueOf((String) this.f);
            String concat = valueOf.length() != 0 ? "https://developers.google.com/actions?invocation=".concat(valueOf) : new String("https://developers.google.com/actions?invocation=");
            this.d = concat;
            E("url", concat);
        }
        mif.i((String) this.c, "setObject is required before calling build().");
        mif.i((String) this.d, "setObject is required before calling build().");
        return new h7e("AssistAction", (String) this.c, (String) this.d, null, new q1e(), (String) this.e, (Bundle) this.b);
    }

    @Override // owb
    public final int l() {
        return ((long[]) this.c).length;
    }

    public final void m(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m(viewGroup.getChildAt(i));
            }
        }
    }

    @Override // mfa
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((t9a) this.f).d;
        v9a v9aVar = (v9a) this.e;
        v9a v9aVar2 = (v9a) this.c;
        v9a v9aVar3 = (v9a) this.d;
        boolean isAttachedToWindow = ((nfa) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : y40.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            v9aVar2.e(false, isAttachedToWindow);
            v9aVar3.e(false, isAttachedToWindow);
            v9aVar.e(true, isAttachedToWindow);
            cm.W3(v9aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            v9aVar2.e(true, isAttachedToWindow);
            v9aVar3.e(false, isAttachedToWindow);
            v9aVar.e(false, isAttachedToWindow);
            cm.W3(v9aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            v9aVar3.c(on6.a0("UpToFileSize", null, 2131743345, cm.j0(B, true, false)), false, true);
            v9aVar2.e(false, isAttachedToWindow);
            v9aVar3.e(true, isAttachedToWindow);
            v9aVar.e(false, isAttachedToWindow);
            cm.W3(v9aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.j0().c = B;
            saveToGallerySettingsActivity.k0();
        }
    }

    public final b98 o(Class cls) {
        return f(kg9.a(cls));
    }

    public final void p(lx2 lx2Var) {
        gfa gfaVar = (gfa) this.b;
        lb5 lb5Var = new lb5(this, lx2Var);
        gfaVar.getClass();
        mif.e("getMapAsync() must be called on the main thread");
        igc igcVar = (igc) gfaVar.b;
        e29 e29Var = (e29) igcVar.b;
        if (e29Var != null) {
            e29Var.J(lb5Var);
        } else {
            ((ArrayList) igcVar.h).add(lb5Var);
        }
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        aq4 aq4Var = (aq4) this.c;
        aq4Var.a();
        Context context = aq4Var.a;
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

    public final sxb s(int i) {
        sxb sxbVar;
        HashMap hashMap = (HashMap) this.c;
        sxb sxbVar2 = (sxb) hashMap.get(Integer.valueOf(i));
        if (sxbVar2 != null) {
            return sxbVar2;
        }
        final yk2 yk2Var = (yk2) this.e;
        yk2Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        sxbVar = new xg3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(rb7.class), b);
                    } else {
                        if (i != 4) {
                            nn6.k(le9.l(i, "Unrecognized contentType: "));
                            return null;
                        }
                        sxbVar = new sxb() { // from class: wg3
                            @Override // sxb
                            public final Object get() {
                                byte b5 = b4;
                                yk2 yk2Var2 = yk2Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return zg3.e((Class) obj, yk2Var2);
                                    case 1:
                                        return zg3.e((Class) obj, yk2Var2);
                                    case 2:
                                        return zg3.e((Class) obj, yk2Var2);
                                    default:
                                        return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(rb7.class);
                    sxbVar = new sxb() { // from class: wg3
                        @Override // sxb
                        public final Object get() {
                            byte b5 = b3;
                            yk2 yk2Var2 = yk2Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return zg3.e((Class) obj, yk2Var2);
                                case 1:
                                    return zg3.e((Class) obj, yk2Var2);
                                case 2:
                                    return zg3.e((Class) obj, yk2Var2);
                                default:
                                    return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(rb7.class);
                sxbVar = new sxb() { // from class: wg3
                    @Override // sxb
                    public final Object get() {
                        byte b5 = b2;
                        yk2 yk2Var2 = yk2Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return zg3.e((Class) obj, yk2Var2);
                            case 1:
                                return zg3.e((Class) obj, yk2Var2);
                            case 2:
                                return zg3.e((Class) obj, yk2Var2);
                            default:
                                return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(rb7.class);
            sxbVar = new sxb() { // from class: wg3
                @Override // sxb
                public final Object get() {
                    byte b5 = b;
                    yk2 yk2Var2 = yk2Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return zg3.e((Class) obj, yk2Var2);
                        case 1:
                            return zg3.e((Class) obj, yk2Var2);
                        case 2:
                            return zg3.e((Class) obj, yk2Var2);
                        default:
                            return new dc9(yk2Var2, (uf3) ((pp2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), sxbVar);
        return sxbVar;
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
        dhd dhdVar = (dhd) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(kj4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e1 = cm.e1();
                    Bitmap H = py5.H(null, intent.getData(), (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    dhdVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            }
            cm.e((String) this.b);
            try {
                try {
                    this.f = new File(kj4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e12 = cm.e1();
                    Bitmap H2 = py5.H((String) this.b, null, (float) e12.x, (float) e12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        dhdVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        pj4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            pj4.g(e3, true);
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
                pj4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void x() {
        gfa gfaVar = (gfa) this.b;
        igc igcVar = (igc) gfaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            igcVar.getClass();
            igcVar.f(new ksd(igcVar, (byte) 0));
            if (((e29) igcVar.b) == null) {
                igc.d(gfaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        igc igcVar = (igc) ((gfa) this.b).b;
        e29 e29Var = (e29) igcVar.b;
        if (e29Var == null) {
            while (!((LinkedList) igcVar.c).isEmpty() && ((ksd) ((LinkedList) igcVar.c).getLast()).a() >= 1) {
                ((LinkedList) igcVar.c).removeLast();
            }
        } else {
            try {
                kmf kmfVar = (kmf) e29Var.c;
                kmfVar.V(kmfVar.R(), 5);
            } catch (RemoteException e) {
                hpd.i(e);
            }
        }
    }

    public final void z() {
        byte b = 1;
        if (!((wi3) this.f).x) {
            ((pyc) this.d).f(new oi3((wi3) this.f, (byte) 3), true);
        } else {
            ((Executor) this.b).execute(new pi3((syc) this.c, b));
            nd3.c();
        }
    }

    @Override // mfa
    public final void w() {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }

    public /* synthetic */ pp2(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ pp2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public pp2(hwe hweVar, wwd wwdVar, String str) {
        this.a = (byte) 25;
        this.b = hweVar;
        this.c = wwdVar;
        this.d = str;
        this.f = new zzb((Object) this, (byte) 20);
    }

    public pp2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = bv3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pp2(Context context) {
        this(context, new ox5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public pp2(Context context, aq4 aq4Var, jq4 jq4Var, fq fqVar, ds7 ds7Var) {
        this.a = (byte) 7;
        this.b = new di4(context, di4.t, yo.g, sa5.c);
        this.c = aq4Var;
        this.d = jq4Var;
        this.e = fqVar;
        this.f = ds7Var;
    }

    public pp2(Context context, ox5 ox5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = ox5Var;
        K();
    }

    public pp2(vt2 vt2Var, gu2 gu2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<ak3> set = vt2Var.c;
        Set set2 = vt2Var.g;
        for (ak3 ak3Var : set) {
            byte b = ak3Var.c;
            byte b2 = ak3Var.b;
            boolean z = b == 0;
            kg9 kg9Var = ak3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(kg9Var);
                } else {
                    hashSet.add(kg9Var);
                }
            } else if (b == 2) {
                hashSet3.add(kg9Var);
            } else if (b2 == 2) {
                hashSet5.add(kg9Var);
            } else {
                hashSet2.add(kg9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(kg9.a(ce9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = gu2Var;
    }

    public pp2(opc opcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = opcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        opcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public pp2(av2 av2Var, bk6 bk6Var, fzb fzbVar, qlc qlcVar) {
        this.a = (byte) 6;
        this.b = bk6Var;
        this.c = fzbVar;
        this.d = qlcVar;
        this.f = qlcVar;
        this.e = new AtomicInteger();
    }

    public pp2(Activity activity, WallpapersListActivity wallpapersListActivity, dhd dhdVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = dhdVar;
    }

    public /* synthetic */ pp2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public pp2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public pp2(ax1 ax1Var) {
        this.a = (byte) 2;
        this.f = ax1Var;
        i83 i83Var = i83.h;
        this.d = new fo0(0, this, i83Var, 320L, true);
        this.e = new fo0(1, this, i83Var, 320L, true);
    }

    public pp2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public pp2(uf3 uf3Var, jsf jsfVar) {
        this.a = (byte) 3;
        this.b = uf3Var;
        this.f = jsfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
