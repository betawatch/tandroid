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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pq2 implements nd9, ew5, md9, hv2, cga, kxb {
    public static final j77 h = new j77(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pq2(int[] iArr, int i, nd8[] nd8VarArr) {
        oq2 oq2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = nd8VarArr;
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
                mr2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new pd8(Color.rgb(u((i9 >> 10) & 31, 5, 8), u((i9 >> 5) & 31, 5, 8), u(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new oq2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (oq2Var = (oq2) priorityQueue.poll()) != null) {
            int i10 = oq2Var.b;
            int i11 = oq2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            pq2 pq2Var = oq2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                qac.g("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = oq2Var.e - oq2Var.d;
            int i13 = oq2Var.g - oq2Var.f;
            int i14 = oq2Var.i - oq2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) pq2Var.b;
            int[] iArr5 = (int[]) pq2Var.c;
            t(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, oq2Var.b + 1);
            t(i15, i11, oq2Var.b, iArr4);
            int i16 = oq2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = oq2Var.b;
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
            oq2 oq2Var2 = new oq2(pq2Var, i11 + 1, oq2Var.b);
            oq2Var.b = i11;
            oq2Var.a();
            priorityQueue.offer(oq2Var2);
            priorityQueue.offer(oq2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            oq2 oq2Var3 = (oq2) it.next();
            pq2 pq2Var2 = oq2Var3.j;
            int[] iArr6 = (int[]) pq2Var2.b;
            int[] iArr7 = (int[]) pq2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = oq2Var3.a; i24 <= oq2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            pd8 pd8Var = new pd8(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!I(pd8Var.b())) {
                arrayList.add(pd8Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(pq2 pq2Var, a9g a9gVar) {
        p8g M;
        byte b = a9gVar.e;
        if (b == 2 && ((p8g) pq2Var.e) != null) {
            pq2Var.N();
        }
        if (b == 2) {
            M = new p8g((mxe) pq2Var.b, (String) pq2Var.d);
            pq2Var.e = M;
        } else {
            M = pq2Var.M();
            pq2Var.e = M;
        }
        rjf.h(M);
        a9gVar.d = M.h;
        M.b.add(a9gVar);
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
        ov2 ov2Var = (ov2) ((xfa) this.b).b;
        xg8 xg8Var = (xg8) ov2Var.a;
        if (xg8Var == null) {
            while (!((LinkedList) ov2Var.b).isEmpty() && ((otd) ((LinkedList) ov2Var.b).getLast()).a() >= 5) {
                ((LinkedList) ov2Var.b).removeLast();
            }
        } else {
            try {
                onf onfVar = (onf) xg8Var.c;
                onfVar.V(onfVar.R(), 4);
            } catch (RemoteException e) {
                pod.k(e);
            }
        }
    }

    public final void B() {
        ov2 ov2Var = (ov2) ((xfa) this.b).b;
        ov2Var.getClass();
        ov2Var.w(new otd(ov2Var, (byte) 1));
    }

    public final synchronized void C(mmc mmcVar) {
        tjf.q(((AtomicInteger) this.e).getAndDecrement() > 0);
        js a = ((mmc) this.f).a();
        if (!Objects.equals(mmcVar.b, ((mmc) this.d).b)) {
            String n = lt7.n(mmcVar.b);
            tjf.h(n == null || lt7.i(n), "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(mmcVar.c, ((mmc) this.d).c)) {
            a.t(mmcVar.c);
        }
        int i = mmcVar.a;
        mmc mmcVar2 = (mmc) this.d;
        if (i != mmcVar2.a) {
            a.a = i;
        }
        int i2 = mmcVar.d;
        if (i2 != mmcVar2.d) {
            a.b = i2;
        }
        mmc e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((mmc) this.d).equals((mmc) this.f)) {
            ((a0c) this.c).f(new h34(this, e, (byte) 15));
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
        rn8 rn8Var = new rn8(2, false, false, null);
        rn8Var.I = false;
        rn8Var.b0 = new r29((Object) this, (byte) 24);
        wallpapersListActivity.presentFragment(rn8Var);
    }

    public final void E(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            byf.a("String array is empty and is ignored by put method.");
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
                byf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    byf.a(sb2.toString());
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
                byf.a("Input Array of elements is too big, cutting off.");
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
        if (r && ((bt7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new w58("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((nr4) ((or4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: wb5
                public final /* synthetic */ pq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    pq2 pq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pq2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            fr4 fr4Var = (fr4) pq2Var.c;
                            fr4Var.a();
                            ur4 ur4Var = fr4Var.c;
                            String str3 = ur4Var.a;
                            fr4Var.a();
                            np9 np9Var = new np9(bt7.b(fr4Var), ur4Var.b, str3, str, str2);
                            fj4 fj4Var = (fj4) pq2Var.b;
                            z2c b4 = a3c.b();
                            b4.c = new ng4[]{zbe.a};
                            b4.a = new f5b(fj4Var, np9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return fj4Var.e(0, b4.a()).continueWith(executorService, new ng3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(pq2.o(task)) : ((nr4) ((or4) pq2Var.d)).e().continueWithTask(executorService, new ng3(pq2Var, ((tc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: wb5
                public final /* synthetic */ pq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    pq2 pq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(pq2.o(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            fr4 fr4Var = (fr4) pq2Var.c;
                            fr4Var.a();
                            ur4 ur4Var = fr4Var.c;
                            String str3 = ur4Var.a;
                            fr4Var.a();
                            np9 np9Var = new np9(bt7.b(fr4Var), ur4Var.b, str3, str, str2);
                            fj4 fj4Var = (fj4) pq2Var.b;
                            z2c b4 = a3c.b();
                            b4.c = new ng4[]{zbe.a};
                            b4.a = new f5b(fj4Var, np9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return fj4Var.e(0, b4.a()).continueWith(executorService, new ng3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(pq2.o(task)) : ((nr4) ((or4) pq2Var.d)).e().continueWithTask(executorService, new ng3(pq2Var, ((tc0) task.getResult()).a));
                    }
                }
            });
        }
        fr frVar = (fr) this.e;
        String b3 = bt7.b((fr4) frVar.a);
        Bundle bundle = new Bundle();
        try {
            frVar.k(b3, bundle, r);
            w6a w6aVar = (w6a) frVar.c;
            hv3 hv3Var = hv3.d;
            c8g c8gVar = w6aVar.c;
            if (c8gVar.b() < 12000000) {
                forException = c8gVar.a() != 0 ? w6aVar.d(bundle).continueWithTask(hv3Var, new t7b(w6aVar, bundle, (byte) 29)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                l7g t = l7g.t(w6aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new h2g(i, 1, bundle, (byte) 1)).continueWith(hv3Var, cnd.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new oc(b), new hr4(frVar));
    }

    public final void G() {
        wg3 wg3Var = (wg3) this.b;
        synchronized (wg3Var) {
            wg3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return b(eh9.a(cls));
    }

    public final boolean I(float[] fArr) {
        nd8[] nd8VarArr = (nd8[]) this.e;
        if (nd8VarArr != null && nd8VarArr.length > 0) {
            for (nd8 nd8Var : nd8VarArr) {
                nd8Var.getClass();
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
        fqe fqeVar;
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
        ry5 ry5Var = (ry5) this.c;
        int i2 = ry5Var.b;
        if (i2 == 0 || (i = ry5Var.c) == 0) {
            fqeVar = new fqe(context, 0, 0, this);
            this.e = fqeVar;
        } else {
            fqeVar = new fqe(context, i2, i, this);
            this.e = fqeVar;
        }
        Uri uri2 = (Uri) this.d;
        rjf.h(uri2);
        fqeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        fqe fqeVar = (fqe) this.e;
        if (fqeVar != null) {
            fqeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final p8g M() {
        if (((p8g) this.e) == null) {
            p8g p8gVar = new p8g((mxe) this.b, (String) this.d);
            this.e = p8gVar;
            p8gVar.b(1);
        }
        return (p8g) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        bvf bvfVar;
        int i2;
        long j;
        p8g p8gVar = (p8g) this.e;
        if (p8gVar != null) {
            Map map = p8gVar.e;
            List<q0g> list = p8gVar.d;
            List<dxd> list2 = p8gVar.c;
            List<a9g> list3 = p8gVar.b;
            pg1 pg1Var = p8gVar.j;
            if (pg1Var != null) {
                pg1Var.l = null;
                p8gVar.j = null;
            }
            long j2 = p8gVar.i;
            bvf m = dvf.m();
            m.c();
            dvf.t((dvf) m.b, j2);
            String str = p8gVar.l;
            if (str != null) {
                m.c();
                dvf.y((dvf) m.b, str);
            }
            String str2 = p8gVar.m;
            if (str2 != null) {
                m.c();
                dvf.u((dvf) m.b, str2);
            }
            kuf l = nuf.l();
            String str3 = p8g.o;
            l.c();
            nuf.n((nuf) l.b, str3);
            String str4 = p8gVar.g;
            l.c();
            nuf.m((nuf) l.b, str4);
            nuf nufVar = (nuf) l.a();
            m.c();
            dvf.r((dvf) m.b, nufVar);
            o13 o13Var = p8gVar.a;
            ovf l2 = qvf.l();
            Object zza = o13Var.zza();
            if (zza != null) {
                jxf l3 = lxf.l();
                l3.c();
                lxf.m((lxf) l3.b, (String) zza);
                lxf lxfVar = (lxf) l3.a();
                l2.c();
                qvf.m((qvf) l2.b, lxfVar);
            }
            String str5 = p8gVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    pr6 pr6Var = p8g.n;
                    Log.w(pr6Var.a, pr6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                qvf.n((qvf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (a9g a9gVar : list3) {
                    a9gVar.getClass();
                    kvf l4 = mvf.l();
                    byte b = a9gVar.e;
                    l4.c();
                    mvf.p((mvf) l4.b, b);
                    int i3 = (int) (a9gVar.b - a9gVar.d);
                    l4.c();
                    mvf.m((mvf) l4.b, i3);
                    Integer num = a9gVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        mvf.n((mvf) l4.b, intValue);
                    }
                    Boolean bool = a9gVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        mvf.o((mvf) l4.b, booleanValue);
                    }
                    arrayList.add((mvf) l4.a());
                }
                l2.c();
                qvf.o((qvf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (dxd dxdVar : list2) {
                    dxdVar.getClass();
                    xvf l5 = zvf.l();
                    int i5 = (int) (dxdVar.b - dxdVar.c);
                    l5.c();
                    zvf.m((zvf) l5.b, i5);
                    byte b2 = dxdVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    zvf.n((zvf) l5.b, i6);
                    arrayList2.add((zvf) l5.a());
                }
                i = 1;
                l2.c();
                qvf.q((qvf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                bvfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (q0g q0gVar : list) {
                    String str6 = q0gVar.a;
                    gvf l6 = ivf.l();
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
                    ivf.q((ivf) l6.b, i2);
                    int i7 = (int) q0gVar.b;
                    l6.c();
                    ivf.m((ivf) l6.b, i7);
                    int i8 = q0gVar.c;
                    l6.c();
                    ivf.n((ivf) l6.b, i8);
                    int i9 = (int) (q0gVar.d - q0gVar.f);
                    l6.c();
                    ivf.o((ivf) l6.b, i9);
                    int i10 = (int) (q0gVar.e - q0gVar.f);
                    l6.c();
                    ivf.p((ivf) l6.b, i10);
                    arrayList3.add((ivf) l6.a());
                    m = m;
                    i4 = 2;
                }
                bvfVar = m;
                l2.c();
                qvf.p((qvf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (oxd oxdVar : map.values()) {
                    oxdVar.getClass();
                    svf l7 = uvf.l();
                    byte b3 = oxdVar.e;
                    l7.c();
                    uvf.p((uvf) l7.b, b3);
                    int i11 = oxdVar.d.get();
                    l7.c();
                    uvf.m((uvf) l7.b, i11);
                    int i12 = (int) (oxdVar.a - oxdVar.c);
                    l7.c();
                    uvf.n((uvf) l7.b, i12);
                    int i13 = (int) (oxdVar.b - oxdVar.c);
                    l7.c();
                    uvf.o((uvf) l7.b, i13);
                    arrayList4.add((uvf) l7.a());
                }
                l2.c();
                qvf.r((qvf) l2.b, arrayList4);
            }
            qvf qvfVar = (qvf) l2.a();
            bvfVar.c();
            dvf.q((dvf) bvfVar.b, qvfVar);
            p8gVar.f.a((dvf) bvfVar.a(), v28.J3);
            this.e = null;
        }
    }

    @Override // hv2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(eh9.a(cls))) {
            ou9.c(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((hv2) this.f).a(cls);
        if (!cls.equals(ve9.class)) {
            return a;
        }
        return new pu9();
    }

    @Override // hv2
    public final Set b(eh9 eh9Var) {
        if (((Set) this.e).contains(eh9Var)) {
            return ((hv2) this.f).b(eh9Var);
        }
        ou9.c(eh9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // hv2
    public final od9 c(Class cls) {
        return f(eh9.a(cls));
    }

    @Override // kxb
    public final int d(long j) {
        long[] jArr = (long[]) this.c;
        int b = swc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // hv2
    public final t98 e(eh9 eh9Var) {
        if (((Set) this.d).contains(eh9Var)) {
            return ((hv2) this.f).e(eh9Var);
        }
        ou9.c(eh9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // cga
    public final int e0() {
        return 0;
    }

    @Override // hv2
    public final od9 f(eh9 eh9Var) {
        if (((Set) this.c).contains(eh9Var)) {
            return ((hv2) this.f).f(eh9Var);
        }
        ou9.c(eh9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // hv2
    public final Object g(eh9 eh9Var) {
        if (((Set) this.b).contains(eh9Var)) {
            return ((hv2) this.f).g(eh9Var);
        }
        ou9.c(eh9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // nd9
    public final Object get() {
        switch (this.a) {
            case 4:
                return new li3((Executor) ((nd9) this.b).get(), (dt7) ((nd9) this.c).get(), (z63) ((xg8) this.d).get(), (d9a) ((nd9) this.e).get(), (d9a) ((nd9) this.f).get());
            case 11:
                return new qq9((cbc) ((md9) this.b).get(), (or4) ((sp4) this.c).b, (tt) ((md9) this.d).get(), (sq9) ((md9) this.e).get(), (vta) ((md9) this.f).get());
            default:
                return new ura((fr4) ((sp4) this.b).b, (or4) ((sp4) this.c).b, (ysa) ((md9) this.d).get(), (xb4) ((md9) this.e).get(), (i23) ((sp4) this.f).b);
        }
    }

    @Override // cga
    public final CharSequence getContentDescription() {
        return null;
    }

    public final byte[] h() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = cjd.b;
        BigInteger bigInteger3 = cjd.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            qac.g("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = cjd.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            to6.k("peer pubkey out of range");
            return null;
        }
        byte[] b2 = cjd.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = cjd.d(b2, bArr2, bArr3);
        byte[] d2 = cjd.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        rk4.b("wear-auth: built answer; session " + cjd.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[v28.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    public final n8e i() {
        rjf.i((String) this.f, "setActionToken is required before calling build().");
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
        rjf.i((String) this.c, "setObject is required before calling build().");
        rjf.i((String) this.d, "setObject is required before calling build().");
        return new n8e("AssistAction", (String) this.c, (String) this.d, null, new v2e(), (String) this.e, (Bundle) this.b);
    }

    @Override // kxb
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

    public final t98 l(Class cls) {
        return e(eh9.a(cls));
    }

    public final void m(my2 my2Var) {
        xfa xfaVar = (xfa) this.b;
        rc5 rc5Var = new rc5(this, my2Var);
        xfaVar.getClass();
        rjf.e("getMapAsync() must be called on the main thread");
        ov2 ov2Var = (ov2) xfaVar.b;
        xg8 xg8Var = (xg8) ov2Var.a;
        if (xg8Var != null) {
            xg8Var.N(rc5Var);
        } else {
            ((ArrayList) ov2Var.h).add(rc5Var);
        }
    }

    @Override // cga
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((haa) this.f).d;
        jaa jaaVar = (jaa) this.e;
        jaa jaaVar2 = (jaa) this.c;
        jaa jaaVar3 = (jaa) this.d;
        boolean isAttachedToWindow = ((dga) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : y50.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            jaaVar2.e(false, isAttachedToWindow);
            jaaVar3.e(false, isAttachedToWindow);
            jaaVar.e(true, isAttachedToWindow);
            cn.X3(jaaVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            jaaVar2.e(true, isAttachedToWindow);
            jaaVar3.e(false, isAttachedToWindow);
            jaaVar.e(false, isAttachedToWindow);
            cn.X3(jaaVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            jaaVar3.c(uo6.a0("UpToFileSize", null, 2131743272, cn.j0(B, true, false)), false, true);
            jaaVar2.e(false, isAttachedToWindow);
            jaaVar3.e(true, isAttachedToWindow);
            jaaVar.e(false, isAttachedToWindow);
            cn.X3(jaaVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.j0().c = B;
            saveToGallerySettingsActivity.k0();
        }
    }

    @Override // kxb
    public final List p(long j) {
        kqc kqcVar = (kqc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        kqcVar.g(j, kqcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        kqcVar.i(j, false, kqcVar.h, treeMap);
        kqcVar.h(j, map, hashMap, kqcVar.h, treeMap);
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
                nqc nqcVar = (nqc) hashMap.get(pair.first);
                nqcVar.getClass();
                arrayList2.add(new m93(null, null, null, decodeByteArray, nqcVar.c, 0, nqcVar.e, nqcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, nqcVar.f, nqcVar.g, false, -16777216, nqcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            nqc nqcVar2 = (nqc) hashMap.get(entry.getKey());
            nqcVar2.getClass();
            l93 l93Var = (l93) entry.getValue();
            CharSequence charSequence = l93Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (al3 al3Var : (al3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), al3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(al3Var), spannableStringBuilder.getSpanEnd(al3Var), (CharSequence) "");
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
            float f = nqcVar2.c;
            int i10 = nqcVar2.d;
            l93Var.e = f;
            l93Var.f = i10;
            l93Var.g = nqcVar2.e;
            l93Var.h = nqcVar2.b;
            l93Var.l = nqcVar2.f;
            float f2 = nqcVar2.i;
            int i11 = nqcVar2.h;
            l93Var.k = f2;
            l93Var.j = i11;
            l93Var.p = nqcVar2.j;
            arrayList2.add(l93Var.a());
        }
        return arrayList2;
    }

    @Override // kxb
    public final int q() {
        return ((long[]) this.c).length;
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        fr4 fr4Var = (fr4) this.c;
        fr4Var.a();
        Context context = fr4Var.a;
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

    public final oyb s(int i) {
        oyb oybVar;
        HashMap hashMap = (HashMap) this.c;
        oyb oybVar2 = (oyb) hashMap.get(Integer.valueOf(i));
        if (oybVar2 != null) {
            return oybVar2;
        }
        final la7 la7Var = (la7) this.e;
        la7Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        oybVar = new zh3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(pc7.class), b);
                    } else {
                        if (i != 4) {
                            to6.k(bxb.i(i, "Unrecognized contentType: "));
                            return null;
                        }
                        oybVar = new oyb() { // from class: yh3
                            @Override // oyb
                            public final Object get() {
                                byte b5 = b4;
                                la7 la7Var2 = la7Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return bi3.e((Class) obj, la7Var2);
                                    case 1:
                                        return bi3.e((Class) obj, la7Var2);
                                    case 2:
                                        return bi3.e((Class) obj, la7Var2);
                                    default:
                                        return new vc9(la7Var2, (wg3) ((pq2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(pc7.class);
                    oybVar = new oyb() { // from class: yh3
                        @Override // oyb
                        public final Object get() {
                            byte b5 = b3;
                            la7 la7Var2 = la7Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return bi3.e((Class) obj, la7Var2);
                                case 1:
                                    return bi3.e((Class) obj, la7Var2);
                                case 2:
                                    return bi3.e((Class) obj, la7Var2);
                                default:
                                    return new vc9(la7Var2, (wg3) ((pq2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(pc7.class);
                oybVar = new oyb() { // from class: yh3
                    @Override // oyb
                    public final Object get() {
                        byte b5 = b2;
                        la7 la7Var2 = la7Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return bi3.e((Class) obj, la7Var2);
                            case 1:
                                return bi3.e((Class) obj, la7Var2);
                            case 2:
                                return bi3.e((Class) obj, la7Var2);
                            default:
                                return new vc9(la7Var2, (wg3) ((pq2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(pc7.class);
            oybVar = new oyb() { // from class: yh3
                @Override // oyb
                public final Object get() {
                    byte b5 = b;
                    la7 la7Var2 = la7Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return bi3.e((Class) obj, la7Var2);
                        case 1:
                            return bi3.e((Class) obj, la7Var2);
                        case 2:
                            return bi3.e((Class) obj, la7Var2);
                        default:
                            return new vc9(la7Var2, (wg3) ((pq2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), oybVar);
        return oybVar;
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
        jid jidVar = (jid) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(mk4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f1 = cn.f1();
                    Bitmap H = sz5.H(null, intent.getData(), (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    jidVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
            cn.e((String) this.b);
            try {
                try {
                    this.f = new File(mk4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f12 = cn.f1();
                    Bitmap H2 = sz5.H((String) this.b, null, (float) f12.x, (float) f12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        jidVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        rk4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            rk4.g(e3, true);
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
                rk4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void x() {
        xfa xfaVar = (xfa) this.b;
        ov2 ov2Var = (ov2) xfaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            ov2Var.getClass();
            ov2Var.w(new otd(ov2Var, (byte) 0));
            if (((xg8) ov2Var.a) == null) {
                ov2.v(xfaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        ov2 ov2Var = (ov2) ((xfa) this.b).b;
        xg8 xg8Var = (xg8) ov2Var.a;
        if (xg8Var == null) {
            while (!((LinkedList) ov2Var.b).isEmpty() && ((otd) ((LinkedList) ov2Var.b).getLast()).a() >= 1) {
                ((LinkedList) ov2Var.b).removeLast();
            }
        } else {
            try {
                onf onfVar = (onf) xg8Var.c;
                onfVar.V(onfVar.R(), 5);
            } catch (RemoteException e) {
                pod.k(e);
            }
        }
    }

    public final void z() {
        if (!((yj3) this.f).x) {
            ((ozc) this.d).f(new rj3((yj3) this.f, (byte) 3), true);
        } else {
            ((Executor) this.b).execute(new hg3(this.c, (byte) 4));
            pe3.c();
        }
    }

    @Override // cga
    public final void w() {
    }

    public /* synthetic */ pq2(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ pq2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public pq2(mxe mxeVar, byd bydVar, String str) {
        this.a = (byte) 25;
        this.b = mxeVar;
        this.c = bydVar;
        this.d = str;
        this.f = new awd((Object) this, (byte) 10);
    }

    public pq2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = gw3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pq2(Context context) {
        this(context, new ry5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public pq2(Context context, fr4 fr4Var, or4 or4Var, fr frVar, bt7 bt7Var) {
        this.a = (byte) 7;
        this.b = new fj4(context, fj4.t, yp.g, xb5.c);
        this.c = fr4Var;
        this.d = or4Var;
        this.e = frVar;
        this.f = bt7Var;
    }

    public pq2(Context context, ry5 ry5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = ry5Var;
        K();
    }

    public pq2(wu2 wu2Var, hv2 hv2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<dl3> set = wu2Var.c;
        Set set2 = wu2Var.g;
        for (dl3 dl3Var : set) {
            byte b = dl3Var.c;
            byte b2 = dl3Var.b;
            boolean z = b == 0;
            eh9 eh9Var = dl3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(eh9Var);
                } else {
                    hashSet.add(eh9Var);
                }
            } else if (b == 2) {
                hashSet3.add(eh9Var);
            } else if (b2 == 2) {
                hashSet5.add(eh9Var);
            } else {
                hashSet2.add(eh9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(eh9.a(ve9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = hv2Var;
    }

    public pq2(kqc kqcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = kqcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        kqcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public pq2(bw2 bw2Var, il6 il6Var, a0c a0cVar, mmc mmcVar) {
        this.a = (byte) 6;
        this.b = il6Var;
        this.c = a0cVar;
        this.d = mmcVar;
        this.f = mmcVar;
        this.e = new AtomicInteger();
    }

    public pq2(Activity activity, WallpapersListActivity wallpapersListActivity, jid jidVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = jidVar;
    }

    public /* synthetic */ pq2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public pq2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public pq2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public pq2(wg3 wg3Var, ntf ntfVar) {
        this.a = (byte) 3;
        this.b = wg3Var;
        this.f = ntfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
