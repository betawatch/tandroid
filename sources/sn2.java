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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sn2 implements ta4, e29, tn5, d29, hs2, e4a, ekb {
    public static final ly6 h = new ly6(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sn2(int[] iArr, int i, s28[] s28VarArr) {
        rn2 rn2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = s28VarArr;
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
                mo2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new u28(Color.rgb(u((i9 >> 10) & 31, 5, 8), u((i9 >> 5) & 31, 5, 8), u(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new rn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (rn2Var = (rn2) priorityQueue.poll()) != null) {
            int i10 = rn2Var.b;
            int i11 = rn2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            sn2 sn2Var = rn2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                knb.g("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = rn2Var.e - rn2Var.d;
            int i13 = rn2Var.g - rn2Var.f;
            int i14 = rn2Var.i - rn2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) sn2Var.b;
            int[] iArr5 = (int[]) sn2Var.c;
            t(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, rn2Var.b + 1);
            t(i15, i11, rn2Var.b, iArr4);
            int i16 = rn2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = rn2Var.b;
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
            rn2 rn2Var2 = new rn2(sn2Var, i11 + 1, rn2Var.b);
            rn2Var.b = i11;
            rn2Var.a();
            priorityQueue.offer(rn2Var2);
            priorityQueue.offer(rn2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            rn2 rn2Var3 = (rn2) it.next();
            sn2 sn2Var2 = rn2Var3.j;
            int[] iArr6 = (int[]) sn2Var2.b;
            int[] iArr7 = (int[]) sn2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = rn2Var3.a; i24 <= rn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            u28 u28Var = new u28(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!I(u28Var.b())) {
                arrayList.add(u28Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(sn2 sn2Var, etf etfVar) {
        tsf M;
        byte b = etfVar.e;
        if (b == 2 && ((tsf) sn2Var.e) != null) {
            sn2Var.N();
        }
        if (b == 2) {
            M = new tsf((ohe) sn2Var.b, (String) sn2Var.d);
            sn2Var.e = M;
        } else {
            M = sn2Var.M();
            sn2Var.e = M;
        }
        u2f.h(M);
        etfVar.d = M.h;
        M.b.add(etfVar);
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
        o3c o3cVar = (o3c) ((fu) this.b).b;
        o3cVar.getClass();
        o3cVar.f(new ldd(o3cVar, (byte) 1));
    }

    public final void B() {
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
        wc8 wc8Var = new wc8(2, false, false, null);
        wc8Var.F = false;
        wc8Var.Y = new yc9((Object) this, (byte) 18);
        wallpapersListActivity.presentFragment(wc8Var);
    }

    public final void C(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            jhf.a("String array is empty and is ignored by put method.");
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
                jhf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    jhf.a(sb2.toString());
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
                jhf.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((TextView) this.c).setAlpha(pl.T1(0.5f, 1.0f, ((dn0) this.e).e));
        ((dw1) this.f).b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task E() {
        Task forException;
        int i;
        boolean r = r();
        final byte b = 0;
        Object[] objArr = 0;
        final byte b2 = 1;
        if (r && ((zj7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new iv7("Firebase-Messaging-Network-Io"));
            return ((kl4) ((ll4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: q35
                public final /* synthetic */ sn2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    sn2 sn2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(sn2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            cl4 cl4Var = (cl4) sn2Var.c;
                            cl4Var.a();
                            rl4 rl4Var = cl4Var.c;
                            String str3 = rl4Var.a;
                            cl4Var.a();
                            he9 he9Var = new he9(zj7.b(cl4Var), rl4Var.b, str3, str, str2);
                            jd4 jd4Var = (jd4) sn2Var.b;
                            tpb b4 = upb.b();
                            b4.c = new bb4[]{ovd.a};
                            b4.a = new jpb(jd4Var, he9Var, false, (byte) 16);
                            b4.d = (char) 39001;
                            return jd4Var.e(0, b4.a()).continueWith(executorService, new qc4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(sn2.q(task)) : ((kl4) ((ll4) sn2Var.d)).e().continueWithTask(executorService, new qc4(sn2Var, ((xa0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: q35
                public final /* synthetic */ sn2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    sn2 sn2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(sn2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            cl4 cl4Var = (cl4) sn2Var.c;
                            cl4Var.a();
                            rl4 rl4Var = cl4Var.c;
                            String str3 = rl4Var.a;
                            cl4Var.a();
                            he9 he9Var = new he9(zj7.b(cl4Var), rl4Var.b, str3, str, str2);
                            jd4 jd4Var = (jd4) sn2Var.b;
                            tpb b4 = upb.b();
                            b4.c = new bb4[]{ovd.a};
                            b4.a = new jpb(jd4Var, he9Var, false, (byte) 16);
                            b4.d = (char) 39001;
                            return jd4Var.e(0, b4.a()).continueWith(executorService, new qc4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(sn2.q(task)) : ((kl4) ((ll4) sn2Var.d)).e().continueWithTask(executorService, new qc4(sn2Var, ((xa0) task.getResult()).a));
                    }
                }
            });
        }
        rp rpVar = (rp) this.e;
        String b3 = zj7.b((cl4) rpVar.a);
        Bundle bundle = new Bundle();
        try {
            rpVar.k(b3, bundle, r);
            ev9 ev9Var = (ev9) rpVar.c;
            pq3 pq3Var = pq3.d;
            gsf gsfVar = ev9Var.c;
            if (gsfVar.b() >= 12000000) {
                prf t = prf.t(ev9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new lmf(i, 1, bundle, (byte) 1)).continueWith(pq3Var, phd.b);
            } else if (gsfVar.a() != 0) {
                forException = ev9Var.d(bundle).continueWithTask(pq3Var, new qib(ev9Var, bundle, objArr == true ? 1 : 0, (byte) 26));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new qc(b2), new el4(rpVar));
    }

    public final void F() {
        dd3 dd3Var = (dd3) this.b;
        synchronized (dd3Var) {
            dd3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return c(t59.a(cls));
    }

    public final boolean I(float[] fArr) {
        s28[] s28VarArr = (s28[]) this.e;
        if (s28VarArr != null && s28VarArr.length > 0) {
            for (s28 s28Var : s28VarArr) {
                s28Var.getClass();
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
        gae gaeVar;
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
        cq5 cq5Var = (cq5) this.c;
        int i2 = cq5Var.b;
        if (i2 == 0 || (i = cq5Var.c) == 0) {
            gaeVar = new gae(context, 0, 0, this);
            this.e = gaeVar;
        } else {
            gaeVar = new gae(context, i2, i, this);
            this.e = gaeVar;
        }
        Uri uri2 = (Uri) this.d;
        u2f.h(uri2);
        gaeVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        gae gaeVar = (gae) this.e;
        if (gaeVar != null) {
            gaeVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final tsf M() {
        if (((tsf) this.e) == null) {
            tsf tsfVar = new tsf((ohe) this.b, (String) this.d);
            this.e = tsfVar;
            tsfVar.b(1);
        }
        return (tsf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        eff effVar;
        int i2;
        long j;
        tsf tsfVar = (tsf) this.e;
        if (tsfVar != null) {
            Map map = tsfVar.e;
            List<ukf> list = tsfVar.d;
            List<ygd> list2 = tsfVar.c;
            List<etf> list3 = tsfVar.b;
            ne1 ne1Var = tsfVar.j;
            if (ne1Var != null) {
                ne1Var.l = null;
                tsfVar.j = null;
            }
            long j2 = tsfVar.i;
            eff m = gff.m();
            m.c();
            gff.t((gff) m.b, j2);
            String str = tsfVar.l;
            if (str != null) {
                m.c();
                gff.y((gff) m.b, str);
            }
            String str2 = tsfVar.m;
            if (str2 != null) {
                m.c();
                gff.u((gff) m.b, str2);
            }
            oef l = ref.l();
            String str3 = tsf.o;
            l.c();
            ref.n((ref) l.b, str3);
            String str4 = tsfVar.g;
            l.c();
            ref.m((ref) l.b, str4);
            ref refVar = (ref) l.a();
            m.c();
            gff.r((gff) m.b, refVar);
            qy2 qy2Var = tsfVar.a;
            rff l2 = tff.l();
            Object zza = qy2Var.zza();
            if (zza != null) {
                nhf l3 = phf.l();
                l3.c();
                phf.m((phf) l3.b, (String) zza);
                phf phfVar = (phf) l3.a();
                l2.c();
                tff.m((tff) l2.b, phfVar);
            }
            String str5 = tsfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ki6 ki6Var = tsf.n;
                    Log.w(ki6Var.a, ki6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                tff.n((tff) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (etf etfVar : list3) {
                    etfVar.getClass();
                    nff l4 = pff.l();
                    byte b = etfVar.e;
                    l4.c();
                    pff.p((pff) l4.b, b);
                    int i3 = (int) (etfVar.b - etfVar.d);
                    l4.c();
                    pff.m((pff) l4.b, i3);
                    Integer num = etfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        pff.n((pff) l4.b, intValue);
                    }
                    Boolean bool = etfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        pff.o((pff) l4.b, booleanValue);
                    }
                    arrayList.add((pff) l4.a());
                }
                l2.c();
                tff.o((tff) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (ygd ygdVar : list2) {
                    ygdVar.getClass();
                    agf l5 = cgf.l();
                    int i5 = (int) (ygdVar.b - ygdVar.c);
                    l5.c();
                    cgf.m((cgf) l5.b, i5);
                    byte b2 = ygdVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    cgf.n((cgf) l5.b, i6);
                    arrayList2.add((cgf) l5.a());
                }
                i = 1;
                l2.c();
                tff.q((tff) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                effVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (ukf ukfVar : list) {
                    String str6 = ukfVar.a;
                    jff l6 = lff.l();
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
                    lff.q((lff) l6.b, i2);
                    int i7 = (int) ukfVar.b;
                    l6.c();
                    lff.m((lff) l6.b, i7);
                    int i8 = ukfVar.c;
                    l6.c();
                    lff.n((lff) l6.b, i8);
                    int i9 = (int) (ukfVar.d - ukfVar.f);
                    l6.c();
                    lff.o((lff) l6.b, i9);
                    int i10 = (int) (ukfVar.e - ukfVar.f);
                    l6.c();
                    lff.p((lff) l6.b, i10);
                    arrayList3.add((lff) l6.a());
                    m = m;
                    i4 = 2;
                }
                effVar = m;
                l2.c();
                tff.p((tff) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (khd khdVar : map.values()) {
                    khdVar.getClass();
                    vff l7 = xff.l();
                    byte b3 = khdVar.e;
                    l7.c();
                    xff.p((xff) l7.b, b3);
                    int i11 = khdVar.d.get();
                    l7.c();
                    xff.m((xff) l7.b, i11);
                    int i12 = (int) (khdVar.a - khdVar.c);
                    l7.c();
                    xff.n((xff) l7.b, i12);
                    int i13 = (int) (khdVar.b - khdVar.c);
                    l7.c();
                    xff.o((xff) l7.b, i13);
                    arrayList4.add((xff) l7.a());
                }
                l2.c();
                tff.r((tff) l2.b, arrayList4);
            }
            tff tffVar = (tff) l2.a();
            effVar.c();
            gff.q((gff) effVar.b, tffVar);
            tsfVar.f.a((gff) effVar.a(), es7.I3);
            this.e = null;
        }
    }

    @Override // ekb
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = hic.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // hs2
    public final Object b(Class cls) {
        if (!((Set) this.b).contains(t59.a(cls))) {
            zf8.h(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object b = ((hs2) this.f).b(cls);
        if (!cls.equals(n39.class)) {
            return b;
        }
        return new nj9();
    }

    @Override // hs2
    public final Set c(t59 t59Var) {
        if (((Set) this.e).contains(t59Var)) {
            return ((hs2) this.f).c(t59Var);
        }
        zf8.h(t59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // ekb
    public final long d(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // hs2
    public final f29 e(Class cls) {
        return i(t59.a(cls));
    }

    @Override // ekb
    public final List f(long j) {
        lcc lccVar = (lcc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        lccVar.g(j, lccVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        lccVar.i(j, false, lccVar.h, treeMap);
        lccVar.h(j, map, hashMap, lccVar.h, treeMap);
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
                occ occVar = (occ) hashMap.get(pair.first);
                occVar.getClass();
                arrayList2.add(new m63(null, null, null, decodeByteArray, occVar.c, 0, occVar.e, occVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, occVar.f, occVar.g, false, -16777216, occVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            occ occVar2 = (occ) hashMap.get(entry.getKey());
            occVar2.getClass();
            l63 l63Var = (l63) entry.getValue();
            CharSequence charSequence = l63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (ng3 ng3Var : (ng3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ng3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(ng3Var), spannableStringBuilder.getSpanEnd(ng3Var), (CharSequence) "");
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
            float f = occVar2.c;
            int i10 = occVar2.d;
            l63Var.e = f;
            l63Var.f = i10;
            l63Var.g = occVar2.e;
            l63Var.h = occVar2.b;
            l63Var.l = occVar2.f;
            float f2 = occVar2.i;
            int i11 = occVar2.h;
            l63Var.k = f2;
            l63Var.j = i11;
            l63Var.p = occVar2.j;
            arrayList2.add(l63Var.a());
        }
        return arrayList2;
    }

    @Override // ekb
    public final int g() {
        return ((long[]) this.c).length;
    }

    @Override // e29
    public final Object get() {
        switch (this.a) {
            case 4:
                return new re3((Executor) ((e29) this.b).get(), (bk7) ((e29) this.c).get(), (oo3) ((ys9) this.d).get(), (nx9) ((e29) this.e).get(), (nx9) ((e29) this.f).get());
            case 9:
                return new kf9((oxb) ((d29) this.b).get(), (ll4) ((ku5) this.c).a, (fs) ((d29) this.d).get(), (mf9) ((d29) this.e).get(), (kha) ((d29) this.f).get());
            default:
                return new lfa((cl4) ((ku5) this.b).a, (ll4) ((ku5) this.c).a, (oga) ((d29) this.d).get(), (a74) ((d29) this.e).get(), (kz2) ((ku5) this.f).a);
        }
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // hs2
    public final yy7 h(t59 t59Var) {
        if (((Set) this.d).contains(t59Var)) {
            return ((hs2) this.f).h(t59Var);
        }
        zf8.h(t59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // hs2
    public final f29 i(t59 t59Var) {
        if (((Set) this.c).contains(t59Var)) {
            return ((hs2) this.f).i(t59Var);
        }
        zf8.h(t59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // e4a
    public final int i0() {
        return 0;
    }

    @Override // hs2
    public final Object j(t59 t59Var) {
        if (((Set) this.b).contains(t59Var)) {
            return ((hs2) this.f).j(t59Var);
        }
        zf8.h(t59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] k() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = b3d.b;
        BigInteger bigInteger3 = b3d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            knb.g("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = b3d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            pf6.i("peer pubkey out of range");
            return null;
        }
        byte[] b2 = b3d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = b3d.d(b2, bArr2, bArr3);
        byte[] d2 = b3d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        ve4.b("wear-auth: built answer; session " + b3d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[es7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    public final osd l() {
        u2f.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        C("actionToken", (String) this.f);
        String str = (String) this.c;
        if ((str == null ? null : new String(str)) == null) {
            this.c = "AssistAction";
            C("name", "AssistAction");
        }
        String str2 = (String) this.d;
        if ((str2 != null ? new String(str2) : null) == null) {
            String valueOf = String.valueOf((String) this.f);
            String concat = valueOf.length() != 0 ? "https://developers.google.com/actions?invocation=".concat(valueOf) : new String("https://developers.google.com/actions?invocation=");
            this.d = concat;
            C("url", concat);
        }
        u2f.i((String) this.c, "setObject is required before calling build().");
        u2f.i((String) this.d, "setObject is required before calling build().");
        return new osd("AssistAction", (String) this.c, (String) this.d, null, new vmd(), (String) this.e, (Bundle) this.b);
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

    @Override // e4a
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((py9) this.f).d;
        ry9 ry9Var = (ry9) this.e;
        ry9 ry9Var2 = (ry9) this.c;
        ry9 ry9Var3 = (ry9) this.d;
        boolean isAttachedToWindow = ((f4a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : a10.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            ry9Var2.e(false, isAttachedToWindow);
            ry9Var3.e(false, isAttachedToWindow);
            ry9Var.e(true, isAttachedToWindow);
            pl.V3(ry9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            ry9Var2.e(true, isAttachedToWindow);
            ry9Var3.e(false, isAttachedToWindow);
            ry9Var.e(false, isAttachedToWindow);
            pl.V3(ry9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            ry9Var3.c(qf6.a0("UpToFileSize", null, 2131743462, pl.j0(B, true, false)), false, true);
            ry9Var2.e(false, isAttachedToWindow);
            ry9Var3.e(true, isAttachedToWindow);
            ry9Var.e(false, isAttachedToWindow);
            pl.V3(ry9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = B;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final yy7 o(Class cls) {
        return h(t59.a(cls));
    }

    public final void p(mv2 mv2Var) {
        fu fuVar = (fu) this.b;
        k45 k45Var = new k45(this, mv2Var);
        fuVar.getClass();
        u2f.e("getMapAsync() must be called on the main thread");
        o3c o3cVar = (o3c) fuVar.b;
        ys9 ys9Var = (ys9) o3cVar.b;
        if (ys9Var != null) {
            ys9Var.s(k45Var);
        } else {
            ((ArrayList) o3cVar.h).add(k45Var);
        }
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        cl4 cl4Var = (cl4) this.c;
        cl4Var.a();
        Context context = cl4Var.a;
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

    public final ilb s(int i) {
        ilb ilbVar;
        HashMap hashMap = (HashMap) this.c;
        ilb ilbVar2 = (ilb) hashMap.get(Integer.valueOf(i));
        if (ilbVar2 != null) {
            return ilbVar2;
        }
        final o17 o17Var = (o17) this.e;
        o17Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        ilbVar = new he3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(s37.class), b);
                    } else {
                        if (i != 4) {
                            pf6.i(ep9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                        ilbVar = new ilb() { // from class: ge3
                            @Override // ilb
                            public final Object get() {
                                byte b5 = b4;
                                o17 o17Var2 = o17Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return je3.e((Class) obj, o17Var2);
                                    case 1:
                                        return je3.e((Class) obj, o17Var2);
                                    case 2:
                                        return je3.e((Class) obj, o17Var2);
                                    default:
                                        return new n19(o17Var2, (dd3) ((sn2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(s37.class);
                    ilbVar = new ilb() { // from class: ge3
                        @Override // ilb
                        public final Object get() {
                            byte b5 = b3;
                            o17 o17Var2 = o17Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return je3.e((Class) obj, o17Var2);
                                case 1:
                                    return je3.e((Class) obj, o17Var2);
                                case 2:
                                    return je3.e((Class) obj, o17Var2);
                                default:
                                    return new n19(o17Var2, (dd3) ((sn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(s37.class);
                ilbVar = new ilb() { // from class: ge3
                    @Override // ilb
                    public final Object get() {
                        byte b5 = b2;
                        o17 o17Var2 = o17Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return je3.e((Class) obj, o17Var2);
                            case 1:
                                return je3.e((Class) obj, o17Var2);
                            case 2:
                                return je3.e((Class) obj, o17Var2);
                            default:
                                return new n19(o17Var2, (dd3) ((sn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(s37.class);
            ilbVar = new ilb() { // from class: ge3
                @Override // ilb
                public final Object get() {
                    byte b5 = b;
                    o17 o17Var2 = o17Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return je3.e((Class) obj, o17Var2);
                        case 1:
                            return je3.e((Class) obj, o17Var2);
                        case 2:
                            return je3.e((Class) obj, o17Var2);
                        default:
                            return new n19(o17Var2, (dd3) ((sn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), ilbVar);
        return ilbVar;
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
        g2d g2dVar = (g2d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(qe4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point d1 = pl.d1();
                    Bitmap H = dr5.H(null, intent.getData(), (float) d1.x, (float) d1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    g2dVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
            pl.e((String) this.b);
            try {
                try {
                    this.f = new File(qe4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point d12 = pl.d1();
                    Bitmap H2 = dr5.H((String) this.b, null, (float) d12.x, (float) d12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        g2dVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        ve4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            ve4.g(e3, true);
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
                ve4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void w() {
        fu fuVar = (fu) this.b;
        o3c o3cVar = (o3c) fuVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            o3cVar.getClass();
            o3cVar.f(new ldd(o3cVar, (byte) 0));
            if (((ys9) o3cVar.b) == null) {
                o3c.d(fuVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void y() {
        o3c o3cVar = (o3c) ((fu) this.b).b;
        ys9 ys9Var = (ys9) o3cVar.b;
        if (ys9Var == null) {
            while (!((LinkedList) o3cVar.c).isEmpty() && ((ldd) ((LinkedList) o3cVar.c).getLast()).a() >= 1) {
                ((LinkedList) o3cVar.c).removeLast();
            }
        } else {
            try {
                r7f r7fVar = (r7f) ys9Var.c;
                r7fVar.V(r7fVar.R(), 5);
            } catch (RemoteException e) {
                h7d.k(e);
            }
        }
    }

    public final void z() {
        o3c o3cVar = (o3c) ((fu) this.b).b;
        ys9 ys9Var = (ys9) o3cVar.b;
        if (ys9Var == null) {
            while (!((LinkedList) o3cVar.c).isEmpty() && ((ldd) ((LinkedList) o3cVar.c).getLast()).a() >= 5) {
                ((LinkedList) o3cVar.c).removeLast();
            }
        } else {
            try {
                r7f r7fVar = (r7f) ys9Var.c;
                r7fVar.V(r7fVar.R(), 4);
            } catch (RemoteException e) {
                h7d.k(e);
            }
        }
    }

    @Override // e4a
    public final void x() {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public /* synthetic */ sn2(Object obj, Object obj2, Object obj3, Object obj4, e29 e29Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = e29Var;
    }

    public sn2(ohe oheVar, zhd zhdVar, String str) {
        this.a = (byte) 23;
        this.b = oheVar;
        this.c = zhdVar;
        this.d = str;
        this.f = new mhe((Object) this, (byte) 4);
    }

    public sn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = or3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sn2(Context context) {
        this(context, new cq5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public sn2(Context context, cl4 cl4Var, ll4 ll4Var, rp rpVar, zj7 zj7Var) {
        this.a = (byte) 5;
        this.b = new jd4(context, jd4.t, ko.g, r35.c);
        this.c = cl4Var;
        this.d = ll4Var;
        this.e = rpVar;
        this.f = zj7Var;
    }

    public sn2(Context context, cq5 cq5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = cq5Var;
        K();
    }

    public sn2(wr2 wr2Var, hs2 hs2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<qg3> set = wr2Var.c;
        Set set2 = wr2Var.g;
        for (qg3 qg3Var : set) {
            byte b = qg3Var.c;
            byte b2 = qg3Var.b;
            boolean z = b == 0;
            t59 t59Var = qg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(t59Var);
                } else {
                    hashSet.add(t59Var);
                }
            } else if (b == 2) {
                hashSet3.add(t59Var);
            } else if (b2 == 2) {
                hashSet5.add(t59Var);
            } else {
                hashSet2.add(t59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(t59.a(n39.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = hs2Var;
    }

    public sn2(lcc lccVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = lccVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        lccVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public sn2(Activity activity, WallpapersListActivity wallpapersListActivity, g2d g2dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = g2dVar;
    }

    public /* synthetic */ sn2(byte b, boolean z) {
        this.a = b;
    }

    public sn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public sn2(dw1 dw1Var) {
        this.a = (byte) 2;
        this.f = dw1Var;
        k63 k63Var = k63.h;
        this.d = new dn0(0, this, k63Var, 320L, true);
        this.e = new dn0(1, this, k63Var, 320L, true);
    }

    public sn2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public sn2(py9 py9Var, f4a f4aVar, ry9 ry9Var, ry9 ry9Var2, ry9 ry9Var3) {
        this.a = (byte) 12;
        this.f = py9Var;
        this.b = f4aVar;
        this.c = ry9Var;
        this.d = ry9Var2;
        this.e = ry9Var3;
    }

    public sn2(dd3 dd3Var, lpf lpfVar) {
        this.a = (byte) 3;
        this.b = dd3Var;
        this.f = lpfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
