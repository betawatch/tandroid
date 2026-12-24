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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rq2 implements me9, iw5, le9, jv2, cha, pyb {
    public static final y77 h = new y77(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public rq2(int[] iArr, int i, ne8[] ne8VarArr) {
        qq2 qq2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = ne8VarArr;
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
                or2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new pe8(Color.rgb(u((i9 >> 10) & 31, 5, 8), u((i9 >> 5) & 31, 5, 8), u(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new qq2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (qq2Var = (qq2) priorityQueue.poll()) != null) {
            int i10 = qq2Var.b;
            int i11 = qq2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            rq2 rq2Var = qq2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                w5c.h("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = qq2Var.e - qq2Var.d;
            int i13 = qq2Var.g - qq2Var.f;
            int i14 = qq2Var.i - qq2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) rq2Var.b;
            int[] iArr5 = (int[]) rq2Var.c;
            t(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, qq2Var.b + 1);
            t(i15, i11, qq2Var.b, iArr4);
            int i16 = qq2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = qq2Var.b;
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
            qq2 qq2Var2 = new qq2(rq2Var, i11 + 1, qq2Var.b);
            qq2Var.b = i11;
            qq2Var.a();
            priorityQueue.offer(qq2Var2);
            priorityQueue.offer(qq2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            qq2 qq2Var3 = (qq2) it.next();
            rq2 rq2Var2 = qq2Var3.j;
            int[] iArr6 = (int[]) rq2Var2.b;
            int[] iArr7 = (int[]) rq2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = qq2Var3.a; i24 <= qq2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            pe8 pe8Var = new pe8(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!I(pe8Var.b())) {
                arrayList.add(pe8Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(rq2 rq2Var, jag jagVar) {
        y9g M;
        byte b = jagVar.e;
        if (b == 2 && ((y9g) rq2Var.e) != null) {
            rq2Var.N();
        }
        if (b == 2) {
            M = new y9g((vye) rq2Var.b, (String) rq2Var.d);
            rq2Var.e = M;
        } else {
            M = rq2Var.M();
            rq2Var.e = M;
        }
        zkf.h(M);
        jagVar.d = M.h;
        M.b.add(jagVar);
    }

    public static Exception o(Task task) {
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
        qv2 qv2Var = (qv2) ((wga) this.b).b;
        xh8 xh8Var = (xh8) qv2Var.a;
        if (xh8Var == null) {
            while (!((LinkedList) qv2Var.b).isEmpty() && ((xud) ((LinkedList) qv2Var.b).getLast()).a() >= 5) {
                ((LinkedList) qv2Var.b).removeLast();
            }
        } else {
            try {
                xof xofVar = (xof) xh8Var.c;
                xofVar.V(xofVar.R(), 4);
            } catch (RemoteException e) {
                uod.k(e);
            }
        }
    }

    public final void B() {
        qv2 qv2Var = (qv2) ((wga) this.b).b;
        qv2Var.getClass();
        qv2Var.w(new xud(qv2Var, (byte) 1));
    }

    public final synchronized void C(unc uncVar) {
        alf.q(((AtomicInteger) this.e).getAndDecrement() > 0);
        js a = ((unc) this.f).a();
        if (!Objects.equals(uncVar.b, ((unc) this.d).b)) {
            String n = zt7.n(uncVar.b);
            alf.h(n == null || zt7.i(n), "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(uncVar.c, ((unc) this.d).c)) {
            a.t(uncVar.c);
        }
        int i = uncVar.a;
        unc uncVar2 = (unc) this.d;
        if (i != uncVar2.a) {
            a.a = i;
        }
        int i2 = uncVar.d;
        if (i2 != uncVar2.d) {
            a.b = i2;
        }
        unc e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((unc) this.d).equals((unc) this.f)) {
            ((h1c) this.c).f(new j34(this, e, (byte) 15));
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
        ro8 ro8Var = new ro8(2, false, false, null);
        ro8Var.I = false;
        ro8Var.b0 = new r39((Object) this, (byte) 24);
        wallpapersListActivity.presentFragment(ro8Var);
    }

    public final void E(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            jzf.a("String array is empty and is ignored by put method.");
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
                jzf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    jzf.a(sb2.toString());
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
                jzf.a("Input Array of elements is too big, cutting off.");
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
        if (r && ((pt7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new k68("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((pr4) ((qr4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: zb5
                public final /* synthetic */ rq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    rq2 rq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rq2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            hr4 hr4Var = (hr4) rq2Var.c;
                            hr4Var.a();
                            wr4 wr4Var = hr4Var.c;
                            String str3 = wr4Var.a;
                            hr4Var.a();
                            nq9 nq9Var = new nq9(pt7.b(hr4Var), wr4Var.b, str3, str, str2);
                            hj4 hj4Var = (hj4) rq2Var.b;
                            f4c b4 = g4c.b();
                            b4.c = new pg4[]{cde.a};
                            b4.a = new e6b(hj4Var, nq9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return hj4Var.e(0, b4.a()).continueWith(executorService, new pg3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(rq2.o(task)) : ((pr4) ((qr4) rq2Var.d)).e().continueWithTask(executorService, new pg3(rq2Var, ((tc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: zb5
                public final /* synthetic */ rq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    rq2 rq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(rq2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            hr4 hr4Var = (hr4) rq2Var.c;
                            hr4Var.a();
                            wr4 wr4Var = hr4Var.c;
                            String str3 = wr4Var.a;
                            hr4Var.a();
                            nq9 nq9Var = new nq9(pt7.b(hr4Var), wr4Var.b, str3, str, str2);
                            hj4 hj4Var = (hj4) rq2Var.b;
                            f4c b4 = g4c.b();
                            b4.c = new pg4[]{cde.a};
                            b4.a = new e6b(hj4Var, nq9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return hj4Var.e(0, b4.a()).continueWith(executorService, new pg3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(rq2.o(task)) : ((pr4) ((qr4) rq2Var.d)).e().continueWithTask(executorService, new pg3(rq2Var, ((tc0) task.getResult()).a));
                    }
                }
            });
        }
        fr frVar = (fr) this.e;
        String b3 = pt7.b((hr4) frVar.a);
        Bundle bundle = new Bundle();
        try {
            frVar.k(b3, bundle, r);
            w7a w7aVar = (w7a) frVar.c;
            jv3 jv3Var = jv3.d;
            l9g l9gVar = w7aVar.c;
            if (l9gVar.b() < 12000000) {
                forException = l9gVar.a() != 0 ? w7aVar.d(bundle).continueWithTask(jv3Var, new s8b(w7aVar, bundle, (byte) 29)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                u8g t = u8g.t(w7aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new q3g(i, 1, bundle, (byte) 1)).continueWith(jv3Var, kod.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new oc(b), new jr4(frVar));
    }

    public final void G() {
        yg3 yg3Var = (yg3) this.b;
        synchronized (yg3Var) {
            yg3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return b(ei9.a(cls));
    }

    public final boolean I(float[] fArr) {
        ne8[] ne8VarArr = (ne8[]) this.e;
        if (ne8VarArr != null && ne8VarArr.length > 0) {
            for (ne8 ne8Var : ne8VarArr) {
                ne8Var.getClass();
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
        ore oreVar;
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
        vy5 vy5Var = (vy5) this.c;
        int i2 = vy5Var.b;
        if (i2 == 0 || (i = vy5Var.c) == 0) {
            oreVar = new ore(context, 0, 0, this);
            this.e = oreVar;
        } else {
            oreVar = new ore(context, i2, i, this);
            this.e = oreVar;
        }
        Uri uri2 = (Uri) this.d;
        zkf.h(uri2);
        oreVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        ore oreVar = (ore) this.e;
        if (oreVar != null) {
            oreVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final y9g M() {
        if (((y9g) this.e) == null) {
            y9g y9gVar = new y9g((vye) this.b, (String) this.d);
            this.e = y9gVar;
            y9gVar.b(1);
        }
        return (y9g) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        kwf kwfVar;
        int i2;
        long j;
        y9g y9gVar = (y9g) this.e;
        if (y9gVar != null) {
            Map map = y9gVar.e;
            List<z1g> list = y9gVar.d;
            List<myd> list2 = y9gVar.c;
            List<jag> list3 = y9gVar.b;
            rg1 rg1Var = y9gVar.j;
            if (rg1Var != null) {
                rg1Var.l = null;
                y9gVar.j = null;
            }
            long j2 = y9gVar.i;
            kwf m = mwf.m();
            m.c();
            mwf.t((mwf) m.b, j2);
            String str = y9gVar.l;
            if (str != null) {
                m.c();
                mwf.y((mwf) m.b, str);
            }
            String str2 = y9gVar.m;
            if (str2 != null) {
                m.c();
                mwf.u((mwf) m.b, str2);
            }
            tvf l = wvf.l();
            String str3 = y9g.o;
            l.c();
            wvf.n((wvf) l.b, str3);
            String str4 = y9gVar.g;
            l.c();
            wvf.m((wvf) l.b, str4);
            wvf wvfVar = (wvf) l.a();
            m.c();
            mwf.r((mwf) m.b, wvfVar);
            q13 q13Var = y9gVar.a;
            xwf l2 = zwf.l();
            Object zza = q13Var.zza();
            if (zza != null) {
                syf l3 = uyf.l();
                l3.c();
                uyf.m((uyf) l3.b, (String) zza);
                uyf uyfVar = (uyf) l3.a();
                l2.c();
                zwf.m((zwf) l2.b, uyfVar);
            }
            String str5 = y9gVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    sr6 sr6Var = y9g.n;
                    Log.w(sr6Var.a, sr6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                zwf.n((zwf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (jag jagVar : list3) {
                    jagVar.getClass();
                    twf l4 = vwf.l();
                    byte b = jagVar.e;
                    l4.c();
                    vwf.p((vwf) l4.b, b);
                    int i3 = (int) (jagVar.b - jagVar.d);
                    l4.c();
                    vwf.m((vwf) l4.b, i3);
                    Integer num = jagVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        vwf.n((vwf) l4.b, intValue);
                    }
                    Boolean bool = jagVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        vwf.o((vwf) l4.b, booleanValue);
                    }
                    arrayList.add((vwf) l4.a());
                }
                l2.c();
                zwf.o((zwf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (myd mydVar : list2) {
                    mydVar.getClass();
                    gxf l5 = ixf.l();
                    int i5 = (int) (mydVar.b - mydVar.c);
                    l5.c();
                    ixf.m((ixf) l5.b, i5);
                    byte b2 = mydVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    ixf.n((ixf) l5.b, i6);
                    arrayList2.add((ixf) l5.a());
                }
                i = 1;
                l2.c();
                zwf.q((zwf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                kwfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (z1g z1gVar : list) {
                    String str6 = z1gVar.a;
                    pwf l6 = rwf.l();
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
                    rwf.q((rwf) l6.b, i2);
                    int i7 = (int) z1gVar.b;
                    l6.c();
                    rwf.m((rwf) l6.b, i7);
                    int i8 = z1gVar.c;
                    l6.c();
                    rwf.n((rwf) l6.b, i8);
                    int i9 = (int) (z1gVar.d - z1gVar.f);
                    l6.c();
                    rwf.o((rwf) l6.b, i9);
                    int i10 = (int) (z1gVar.e - z1gVar.f);
                    l6.c();
                    rwf.p((rwf) l6.b, i10);
                    arrayList3.add((rwf) l6.a());
                    m = m;
                    i4 = 2;
                }
                kwfVar = m;
                l2.c();
                zwf.p((zwf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (xyd xydVar : map.values()) {
                    xydVar.getClass();
                    bxf l7 = dxf.l();
                    byte b3 = xydVar.e;
                    l7.c();
                    dxf.p((dxf) l7.b, b3);
                    int i11 = xydVar.d.get();
                    l7.c();
                    dxf.m((dxf) l7.b, i11);
                    int i12 = (int) (xydVar.a - xydVar.c);
                    l7.c();
                    dxf.n((dxf) l7.b, i12);
                    int i13 = (int) (xydVar.b - xydVar.c);
                    l7.c();
                    dxf.o((dxf) l7.b, i13);
                    arrayList4.add((dxf) l7.a());
                }
                l2.c();
                zwf.r((zwf) l2.b, arrayList4);
            }
            zwf zwfVar = (zwf) l2.a();
            kwfVar.c();
            mwf.q((mwf) kwfVar.b, zwfVar);
            y9gVar.f.a((mwf) kwfVar.a(), j38.J3);
            this.e = null;
        }
    }

    @Override // jv2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(ei9.a(cls))) {
            ov9.b(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((jv2) this.f).a(cls);
        if (!cls.equals(uf9.class)) {
            return a;
        }
        return new pv9();
    }

    @Override // jv2
    public final Set b(ei9 ei9Var) {
        if (((Set) this.e).contains(ei9Var)) {
            return ((jv2) this.f).b(ei9Var);
        }
        ov9.b(ei9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // jv2
    public final ne9 c(Class cls) {
        return f(ei9.a(cls));
    }

    @Override // pyb
    public final int d(long j) {
        long[] jArr = (long[]) this.c;
        int b = ayc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // jv2
    public final qa8 e(ei9 ei9Var) {
        if (((Set) this.d).contains(ei9Var)) {
            return ((jv2) this.f).e(ei9Var);
        }
        ov9.b(ei9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // jv2
    public final ne9 f(ei9 ei9Var) {
        if (((Set) this.c).contains(ei9Var)) {
            return ((jv2) this.f).f(ei9Var);
        }
        ov9.b(ei9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // cha
    public final int f0() {
        return 0;
    }

    @Override // jv2
    public final Object g(ei9 ei9Var) {
        if (((Set) this.b).contains(ei9Var)) {
            return ((jv2) this.f).g(ei9Var);
        }
        ov9.b(ei9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // me9
    public final Object get() {
        switch (this.a) {
            case 4:
                return new ni3((Executor) ((me9) this.b).get(), (rt7) ((me9) this.c).get(), (b73) ((xh8) this.d).get(), (daa) ((me9) this.e).get(), (daa) ((me9) this.f).get());
            case 11:
                return new qr9((ncc) ((le9) this.b).get(), (qr4) ((up4) this.c).b, (tt) ((le9) this.d).get(), (sr9) ((le9) this.e).get(), (vua) ((le9) this.f).get());
            default:
                return new usa((hr4) ((up4) this.b).b, (qr4) ((up4) this.c).b, (yta) ((le9) this.d).get(), (zb4) ((le9) this.e).get(), (k23) ((up4) this.f).b);
        }
    }

    @Override // cha
    public final CharSequence getContentDescription() {
        return null;
    }

    public final byte[] h() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = lkd.b;
        BigInteger bigInteger3 = lkd.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            w5c.h("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = lkd.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            wo6.j("peer pubkey out of range");
            return null;
        }
        byte[] b2 = lkd.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = lkd.d(b2, bArr2, bArr3);
        byte[] d2 = lkd.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        tk4.b("wear-auth: built answer; session " + lkd.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[j38.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    public final w9e i() {
        zkf.i((String) this.f, "setActionToken is required before calling build().");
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
        zkf.i((String) this.c, "setObject is required before calling build().");
        zkf.i((String) this.d, "setObject is required before calling build().");
        return new w9e("AssistAction", (String) this.c, (String) this.d, null, new e4e(), (String) this.e, (Bundle) this.b);
    }

    @Override // pyb
    public final long j(int i) {
        return ((long[]) this.c)[i];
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

    public final qa8 l(Class cls) {
        return e(ei9.a(cls));
    }

    public final void m(oy2 oy2Var) {
        wga wgaVar = (wga) this.b;
        uc5 uc5Var = new uc5(this, oy2Var);
        wgaVar.getClass();
        zkf.e("getMapAsync() must be called on the main thread");
        qv2 qv2Var = (qv2) wgaVar.b;
        xh8 xh8Var = (xh8) qv2Var.a;
        if (xh8Var != null) {
            xh8Var.N(uc5Var);
        } else {
            ((ArrayList) qv2Var.h).add(uc5Var);
        }
    }

    @Override // cha
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((hba) this.f).d;
        jba jbaVar = (jba) this.e;
        jba jbaVar2 = (jba) this.c;
        jba jbaVar3 = (jba) this.d;
        boolean isAttachedToWindow = ((dha) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : y50.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            jbaVar2.e(false, isAttachedToWindow);
            jbaVar3.e(false, isAttachedToWindow);
            jbaVar.e(true, isAttachedToWindow);
            cn.X3(jbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            jbaVar2.e(true, isAttachedToWindow);
            jbaVar3.e(false, isAttachedToWindow);
            jbaVar.e(false, isAttachedToWindow);
            cn.X3(jbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            jbaVar3.c(xo6.a0("UpToFileSize", null, 2131743269, cn.j0(B, true, false)), false, true);
            jbaVar2.e(false, isAttachedToWindow);
            jbaVar3.e(true, isAttachedToWindow);
            jbaVar.e(false, isAttachedToWindow);
            cn.X3(jbaVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.j0().c = B;
            saveToGallerySettingsActivity.k0();
        }
    }

    @Override // pyb
    public final List p(long j) {
        trc trcVar = (trc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        trcVar.g(j, trcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        trcVar.i(j, false, trcVar.h, treeMap);
        trcVar.h(j, map, hashMap, trcVar.h, treeMap);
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
                wrc wrcVar = (wrc) hashMap.get(pair.first);
                wrcVar.getClass();
                arrayList2.add(new o93(null, null, null, decodeByteArray, wrcVar.c, 0, wrcVar.e, wrcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, wrcVar.f, wrcVar.g, false, -16777216, wrcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            wrc wrcVar2 = (wrc) hashMap.get(entry.getKey());
            wrcVar2.getClass();
            n93 n93Var = (n93) entry.getValue();
            CharSequence charSequence = n93Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (cl3 cl3Var : (cl3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cl3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(cl3Var), spannableStringBuilder.getSpanEnd(cl3Var), (CharSequence) "");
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
            float f = wrcVar2.c;
            int i10 = wrcVar2.d;
            n93Var.e = f;
            n93Var.f = i10;
            n93Var.g = wrcVar2.e;
            n93Var.h = wrcVar2.b;
            n93Var.l = wrcVar2.f;
            float f2 = wrcVar2.i;
            int i11 = wrcVar2.h;
            n93Var.k = f2;
            n93Var.j = i11;
            n93Var.p = wrcVar2.j;
            arrayList2.add(n93Var.a());
        }
        return arrayList2;
    }

    @Override // pyb
    public final int q() {
        return ((long[]) this.c).length;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        hr4 hr4Var = (hr4) this.c;
        hr4Var.a();
        Context context = hr4Var.a;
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

    public final vzb s(int i) {
        vzb vzbVar;
        HashMap hashMap = (HashMap) this.c;
        vzb vzbVar2 = (vzb) hashMap.get(Integer.valueOf(i));
        if (vzbVar2 != null) {
            return vzbVar2;
        }
        final ab7 ab7Var = (ab7) this.e;
        ab7Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        vzbVar = new bi3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(ed7.class), b);
                    } else {
                        if (i != 4) {
                            wo6.j(dg9.m(i, "Unrecognized contentType: "));
                            return null;
                        }
                        vzbVar = new vzb() { // from class: ai3
                            @Override // vzb
                            public final Object get() {
                                byte b5 = b4;
                                ab7 ab7Var2 = ab7Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return di3.e((Class) obj, ab7Var2);
                                    case 1:
                                        return di3.e((Class) obj, ab7Var2);
                                    case 2:
                                        return di3.e((Class) obj, ab7Var2);
                                    default:
                                        return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(ed7.class);
                    vzbVar = new vzb() { // from class: ai3
                        @Override // vzb
                        public final Object get() {
                            byte b5 = b3;
                            ab7 ab7Var2 = ab7Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return di3.e((Class) obj, ab7Var2);
                                case 1:
                                    return di3.e((Class) obj, ab7Var2);
                                case 2:
                                    return di3.e((Class) obj, ab7Var2);
                                default:
                                    return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(ed7.class);
                vzbVar = new vzb() { // from class: ai3
                    @Override // vzb
                    public final Object get() {
                        byte b5 = b2;
                        ab7 ab7Var2 = ab7Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return di3.e((Class) obj, ab7Var2);
                            case 1:
                                return di3.e((Class) obj, ab7Var2);
                            case 2:
                                return di3.e((Class) obj, ab7Var2);
                            default:
                                return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(ed7.class);
            vzbVar = new vzb() { // from class: ai3
                @Override // vzb
                public final Object get() {
                    byte b5 = b;
                    ab7 ab7Var2 = ab7Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return di3.e((Class) obj, ab7Var2);
                        case 1:
                            return di3.e((Class) obj, ab7Var2);
                        case 2:
                            return di3.e((Class) obj, ab7Var2);
                        default:
                            return new vd9(ab7Var2, (yg3) ((rq2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), vzbVar);
        return vzbVar;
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
        sjd sjdVar = (sjd) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(ok4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f1 = cn.f1();
                    Bitmap H = wz5.H(null, intent.getData(), (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    sjdVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            cn.e((String) this.b);
            try {
                try {
                    this.f = new File(ok4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f12 = cn.f1();
                    Bitmap H2 = wz5.H((String) this.b, null, (float) f12.x, (float) f12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        sjdVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        tk4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            tk4.g(e3, true);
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
                tk4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void x() {
        wga wgaVar = (wga) this.b;
        qv2 qv2Var = (qv2) wgaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            qv2Var.getClass();
            qv2Var.w(new xud(qv2Var, (byte) 0));
            if (((xh8) qv2Var.a) == null) {
                qv2.v(wgaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        qv2 qv2Var = (qv2) ((wga) this.b).b;
        xh8 xh8Var = (xh8) qv2Var.a;
        if (xh8Var == null) {
            while (!((LinkedList) qv2Var.b).isEmpty() && ((xud) ((LinkedList) qv2Var.b).getLast()).a() >= 1) {
                ((LinkedList) qv2Var.b).removeLast();
            }
        } else {
            try {
                xof xofVar = (xof) xh8Var.c;
                xofVar.V(xofVar.R(), 5);
            } catch (RemoteException e) {
                uod.k(e);
            }
        }
    }

    public final void z() {
        byte b = 3;
        if (!((ak3) this.f).x) {
            ((a1d) this.d).f(new tj3((ak3) this.f, b), true);
        } else {
            ((Executor) this.b).execute(new kg3((d1d) this.c, b));
            re3.c();
        }
    }

    @Override // cha
    public final void w() {
    }

    public /* synthetic */ rq2(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ rq2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public rq2(vye vyeVar, kzd kzdVar, String str) {
        this.a = (byte) 25;
        this.b = vyeVar;
        this.c = kzdVar;
        this.d = str;
        this.f = new jxd((Object) this, (byte) 10);
    }

    public rq2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = iw3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rq2(Context context) {
        this(context, new vy5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public rq2(Context context, hr4 hr4Var, qr4 qr4Var, fr frVar, pt7 pt7Var) {
        this.a = (byte) 7;
        this.b = new hj4(context, hj4.t, yp.g, ac5.c);
        this.c = hr4Var;
        this.d = qr4Var;
        this.e = frVar;
        this.f = pt7Var;
    }

    public rq2(Context context, vy5 vy5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = vy5Var;
        K();
    }

    public rq2(yu2 yu2Var, jv2 jv2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<fl3> set = yu2Var.c;
        Set set2 = yu2Var.g;
        for (fl3 fl3Var : set) {
            byte b = fl3Var.c;
            byte b2 = fl3Var.b;
            boolean z = b == 0;
            ei9 ei9Var = fl3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(ei9Var);
                } else {
                    hashSet.add(ei9Var);
                }
            } else if (b == 2) {
                hashSet3.add(ei9Var);
            } else if (b2 == 2) {
                hashSet5.add(ei9Var);
            } else {
                hashSet2.add(ei9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(ei9.a(uf9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = jv2Var;
    }

    public rq2(trc trcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = trcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        trcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public rq2(dw2 dw2Var, kl6 kl6Var, h1c h1cVar, unc uncVar) {
        this.a = (byte) 6;
        this.b = kl6Var;
        this.c = h1cVar;
        this.d = uncVar;
        this.f = uncVar;
        this.e = new AtomicInteger();
    }

    public rq2(Activity activity, WallpapersListActivity wallpapersListActivity, sjd sjdVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = sjdVar;
    }

    public /* synthetic */ rq2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public rq2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public rq2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public rq2(yg3 yg3Var, wuf wufVar) {
        this.a = (byte) 3;
        this.b = yg3Var;
        this.f = wufVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
