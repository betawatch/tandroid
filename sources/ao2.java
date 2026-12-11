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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ao2 implements za4, u49, jp5, t49, ps2, k6a, rmb {
    public static final uz6 h = new uz6(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ao2(int[] iArr, int i, d58[] d58VarArr) {
        zn2 zn2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = d58VarArr;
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
                vo2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new f58(Color.rgb(v((i9 >> 10) & 31, 5, 8), v((i9 >> 5) & 31, 5, 8), v(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new zn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (zn2Var = (zn2) priorityQueue.poll()) != null) {
            int i10 = zn2Var.b;
            int i11 = zn2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            ao2 ao2Var = zn2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                xpb.d("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = zn2Var.e - zn2Var.d;
            int i13 = zn2Var.g - zn2Var.f;
            int i14 = zn2Var.i - zn2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) ao2Var.b;
            int[] iArr5 = (int[]) ao2Var.c;
            u(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, zn2Var.b + 1);
            u(i15, i11, zn2Var.b, iArr4);
            int i16 = zn2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = zn2Var.b;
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
            zn2 zn2Var2 = new zn2(ao2Var, i11 + 1, zn2Var.b);
            zn2Var.b = i11;
            zn2Var.a();
            priorityQueue.offer(zn2Var2);
            priorityQueue.offer(zn2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            zn2 zn2Var3 = (zn2) it.next();
            ao2 ao2Var2 = zn2Var3.j;
            int[] iArr6 = (int[]) ao2Var2.b;
            int[] iArr7 = (int[]) ao2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = zn2Var3.a; i24 <= zn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            f58 f58Var = new f58(Color.rgb(v(Math.round(i20 / f), 5, 8), v(Math.round(i22 / f), 5, 8), v(Math.round(i23 / f), 5, 8)), i21);
            if (!H(f58Var.b())) {
                arrayList.add(f58Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(ao2 ao2Var, lvf lvfVar) {
        avf M;
        byte b = lvfVar.e;
        if (b == 2 && ((avf) ao2Var.e) != null) {
            ao2Var.N();
        }
        if (b == 2) {
            M = new avf((uje) ao2Var.b, (String) ao2Var.d);
            ao2Var.e = M;
        } else {
            M = ao2Var.M();
            ao2Var.e = M;
        }
        f5f.h(M);
        lvfVar.d = M.h;
        M.b.add(lvfVar);
    }

    public static Exception p(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void u(int i, int i2, int i3, int[] iArr) {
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

    public final void A() {
        x5c x5cVar = (x5c) ((f6a) this.b).b;
        op9 op9Var = (op9) x5cVar.b;
        if (op9Var == null) {
            while (!((LinkedList) x5cVar.c).isEmpty() && ((sfd) ((LinkedList) x5cVar.c).getLast()).a() >= 5) {
                ((LinkedList) x5cVar.c).removeLast();
            }
        } else {
            try {
                x9f x9fVar = (x9f) op9Var.c;
                x9fVar.V(x9fVar.R(), 4);
            } catch (RemoteException e) {
                t8d.j(e);
            }
        }
    }

    public final void B() {
        x5c x5cVar = (x5c) ((f6a) this.b).b;
        x5cVar.getClass();
        x5cVar.f(new sfd(x5cVar, (byte) 1));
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
        hf8 hf8Var = new hf8(2, false, false, null);
        hf8Var.F = false;
        hf8Var.Y = new uj9((Object) this, (byte) 18);
        wallpapersListActivity.presentFragment(hf8Var);
    }

    public final void D(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            xjf.a("String array is empty and is ignored by put method.");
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
                xjf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    xjf.a(sb2.toString());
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
                xjf.a("Input Array of elements is too big, cutting off.");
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
        if (r && ((jl7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new rx7("Firebase-Messaging-Network-Io"));
            return ((am4) ((bm4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: i55
                public final /* synthetic */ ao2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ao2 ao2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            sl4 sl4Var = (sl4) ao2Var.c;
                            sl4Var.a();
                            hm4 hm4Var = sl4Var.c;
                            String str3 = hm4Var.a;
                            sl4Var.a();
                            rg9 rg9Var = new rg9(jl7.b(sl4Var), hm4Var.b, str3, str, str2);
                            zd4 zd4Var = (zd4) ao2Var.b;
                            esb b4 = fsb.b();
                            b4.c = new hb4[]{vxd.a};
                            b4.a = new sxa(zd4Var, rg9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return zd4Var.e(0, b4.a()).continueWith(executorService, new hd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(ao2.p(task)) : ((am4) ((bm4) ao2Var.d)).e().continueWithTask(executorService, new hd4(ao2Var, ((hb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: i55
                public final /* synthetic */ ao2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ao2 ao2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ao2.p(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            sl4 sl4Var = (sl4) ao2Var.c;
                            sl4Var.a();
                            hm4 hm4Var = sl4Var.c;
                            String str3 = hm4Var.a;
                            sl4Var.a();
                            rg9 rg9Var = new rg9(jl7.b(sl4Var), hm4Var.b, str3, str, str2);
                            zd4 zd4Var = (zd4) ao2Var.b;
                            esb b4 = fsb.b();
                            b4.c = new hb4[]{vxd.a};
                            b4.a = new sxa(zd4Var, rg9Var, (byte) 19);
                            b4.d = (char) 39001;
                            return zd4Var.e(0, b4.a()).continueWith(executorService, new hd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(ao2.p(task)) : ((am4) ((bm4) ao2Var.d)).e().continueWithTask(executorService, new hd4(ao2Var, ((hb0) task.getResult()).a));
                    }
                }
            });
        }
        dq dqVar = (dq) this.e;
        String b3 = jl7.b((sl4) dqVar.a);
        Bundle bundle = new Bundle();
        try {
            dqVar.k(b3, bundle, r);
            jx9 jx9Var = (jx9) dqVar.c;
            wq3 wq3Var = wq3.d;
            muf mufVar = jx9Var.c;
            if (mufVar.b() >= 12000000) {
                vtf t = vtf.t(jx9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new rof(i, 1, bundle, (byte) 1)).continueWith(wq3Var, vjd.b);
            } else if (mufVar.a() != 0) {
                forException = jx9Var.d(bundle).continueWithTask(wq3Var, new qec(jx9Var, bundle, objArr == true ? 1 : 0, (byte) 24));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new sc(b2), new ul4(dqVar));
    }

    public final void F() {
        ld3 ld3Var = (ld3) this.b;
        synchronized (ld3Var) {
            ld3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return b(i89.a(cls));
    }

    public final boolean H(float[] fArr) {
        d58[] d58VarArr = (d58[]) this.e;
        if (d58VarArr != null && d58VarArr.length > 0) {
            for (d58 d58Var : d58VarArr) {
                d58Var.getClass();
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
        nce nceVar;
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
        tr5 tr5Var = (tr5) this.c;
        int i2 = tr5Var.b;
        if (i2 == 0 || (i = tr5Var.c) == 0) {
            nceVar = new nce(context, 0, 0, this);
            this.e = nceVar;
        } else {
            nceVar = new nce(context, i2, i, this);
            this.e = nceVar;
        }
        Uri uri2 = (Uri) this.d;
        f5f.h(uri2);
        nceVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        nce nceVar = (nce) this.e;
        if (nceVar != null) {
            nceVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final avf M() {
        if (((avf) this.e) == null) {
            avf avfVar = new avf((uje) this.b, (String) this.d);
            this.e = avfVar;
            avfVar.b(1);
        }
        return (avf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        lhf lhfVar;
        int i2;
        long j;
        avf avfVar = (avf) this.e;
        if (avfVar != null) {
            Map map = avfVar.e;
            List<anf> list = avfVar.d;
            List<ejd> list2 = avfVar.c;
            List<lvf> list3 = avfVar.b;
            we1 we1Var = avfVar.j;
            if (we1Var != null) {
                we1Var.l = null;
                avfVar.j = null;
            }
            long j2 = avfVar.i;
            lhf m = nhf.m();
            m.c();
            nhf.t((nhf) m.b, j2);
            String str = avfVar.l;
            if (str != null) {
                m.c();
                nhf.y((nhf) m.b, str);
            }
            String str2 = avfVar.m;
            if (str2 != null) {
                m.c();
                nhf.u((nhf) m.b, str2);
            }
            ugf l = xgf.l();
            String str3 = avf.o;
            l.c();
            xgf.n((xgf) l.b, str3);
            String str4 = avfVar.g;
            l.c();
            xgf.m((xgf) l.b, str4);
            xgf xgfVar = (xgf) l.a();
            m.c();
            nhf.r((nhf) m.b, xgfVar);
            wy2 wy2Var = avfVar.a;
            xhf l2 = zhf.l();
            Object zza = wy2Var.zza();
            if (zza != null) {
                tjf l3 = vjf.l();
                l3.c();
                vjf.m((vjf) l3.b, (String) zza);
                vjf vjfVar = (vjf) l3.a();
                l2.c();
                zhf.m((zhf) l2.b, vjfVar);
            }
            String str5 = avfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    dk6 dk6Var = avf.n;
                    Log.w(dk6Var.a, dk6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                zhf.n((zhf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (lvf lvfVar : list3) {
                    lvfVar.getClass();
                    thf l4 = vhf.l();
                    byte b = lvfVar.e;
                    l4.c();
                    vhf.p((vhf) l4.b, b);
                    int i3 = (int) (lvfVar.b - lvfVar.d);
                    l4.c();
                    vhf.m((vhf) l4.b, i3);
                    Integer num = lvfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        vhf.n((vhf) l4.b, intValue);
                    }
                    Boolean bool = lvfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        vhf.o((vhf) l4.b, booleanValue);
                    }
                    arrayList.add((vhf) l4.a());
                }
                l2.c();
                zhf.o((zhf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (ejd ejdVar : list2) {
                    ejdVar.getClass();
                    gif l5 = iif.l();
                    int i5 = (int) (ejdVar.b - ejdVar.c);
                    l5.c();
                    iif.m((iif) l5.b, i5);
                    byte b2 = ejdVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    iif.n((iif) l5.b, i6);
                    arrayList2.add((iif) l5.a());
                }
                i = 1;
                l2.c();
                zhf.q((zhf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                lhfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (anf anfVar : list) {
                    String str6 = anfVar.a;
                    qhf l6 = shf.l();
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
                    shf.q((shf) l6.b, i2);
                    int i7 = (int) anfVar.b;
                    l6.c();
                    shf.m((shf) l6.b, i7);
                    int i8 = anfVar.c;
                    l6.c();
                    shf.n((shf) l6.b, i8);
                    int i9 = (int) (anfVar.d - anfVar.f);
                    l6.c();
                    shf.o((shf) l6.b, i9);
                    int i10 = (int) (anfVar.e - anfVar.f);
                    l6.c();
                    shf.p((shf) l6.b, i10);
                    arrayList3.add((shf) l6.a());
                    m = m;
                    i4 = 2;
                }
                lhfVar = m;
                l2.c();
                zhf.p((zhf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (qjd qjdVar : map.values()) {
                    qjdVar.getClass();
                    bif l7 = dif.l();
                    byte b3 = qjdVar.e;
                    l7.c();
                    dif.p((dif) l7.b, b3);
                    int i11 = qjdVar.d.get();
                    l7.c();
                    dif.m((dif) l7.b, i11);
                    int i12 = (int) (qjdVar.a - qjdVar.c);
                    l7.c();
                    dif.n((dif) l7.b, i12);
                    int i13 = (int) (qjdVar.b - qjdVar.c);
                    l7.c();
                    dif.o((dif) l7.b, i13);
                    arrayList4.add((dif) l7.a());
                }
                l2.c();
                zhf.r((zhf) l2.b, arrayList4);
            }
            zhf zhfVar = (zhf) l2.a();
            lhfVar.c();
            nhf.q((nhf) lhfVar.b, zhfVar);
            avfVar.f.a((nhf) lhfVar.a(), ru7.I3);
            this.e = null;
        }
    }

    @Override // ps2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(i89.a(cls))) {
            dc8.l(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((ps2) this.f).a(cls);
        if (!cls.equals(d69.class)) {
            return a;
        }
        return new ql9();
    }

    @Override // ps2
    public final Set b(i89 i89Var) {
        if (((Set) this.e).contains(i89Var)) {
            return ((ps2) this.f).b(i89Var);
        }
        dc8.l(i89Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // ps2
    public final v49 c(Class cls) {
        return e(i89.a(cls));
    }

    @Override // ps2
    public final h18 d(i89 i89Var) {
        if (((Set) this.d).contains(i89Var)) {
            return ((ps2) this.f).d(i89Var);
        }
        dc8.l(i89Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // ps2
    public final v49 e(i89 i89Var) {
        if (((Set) this.c).contains(i89Var)) {
            return ((ps2) this.f).e(i89Var);
        }
        dc8.l(i89Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // ps2
    public final Object f(i89 i89Var) {
        if (((Set) this.b).contains(i89Var)) {
            return ((ps2) this.f).f(i89Var);
        }
        dc8.l(i89Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // rmb
    public final int g(long j) {
        long[] jArr = (long[]) this.c;
        int b = nkc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // u49
    public final Object get() {
        switch (this.a) {
            case 4:
                return new ze3((Executor) ((u49) this.b).get(), (ll7) ((u49) this.c).get(), (wo3) ((op9) this.d).get(), (rz9) ((u49) this.e).get(), (rz9) ((u49) this.f).get());
            case 9:
                return new uh9((b0c) ((t49) this.b).get(), (bm4) ((u9) this.c).a, (qs) ((t49) this.d).get(), (wh9) ((t49) this.e).get(), (qja) ((t49) this.f).get());
            default:
                return new qha((sl4) ((u9) this.b).a, (bm4) ((u9) this.c).a, (uia) ((t49) this.d).get(), (g74) ((t49) this.e).get(), (qz2) ((u9) this.f).a);
        }
    }

    @Override // k6a
    public final CharSequence getContentDescription() {
        return null;
    }

    public final byte[] h() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = i5d.b;
        BigInteger bigInteger3 = i5d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            xpb.d("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = i5d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            ih6.i("peer pubkey out of range");
            return null;
        }
        byte[] b2 = i5d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = i5d.d(b2, bArr2, bArr3);
        byte[] d2 = i5d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        lf4.b("wear-auth: built answer; session " + i5d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[ru7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // k6a
    public final int h0() {
        return 0;
    }

    @Override // rmb
    public final long i(int i) {
        return ((long[]) this.c)[i];
    }

    public final vud j() {
        f5f.i((String) this.f, "setActionToken is required before calling build().");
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
        f5f.i((String) this.c, "setObject is required before calling build().");
        f5f.i((String) this.d, "setObject is required before calling build().");
        return new vud("AssistAction", (String) this.c, (String) this.d, null, new cpd(), (String) this.e, (Bundle) this.b);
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

    public final h18 l(Class cls) {
        return d(i89.a(cls));
    }

    @Override // k6a
    public final void m(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((t0a) this.f).d;
        v0a v0aVar = (v0a) this.e;
        v0a v0aVar2 = (v0a) this.c;
        v0a v0aVar3 = (v0a) this.d;
        boolean isAttachedToWindow = ((l6a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : j10.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            v0aVar2.e(false, isAttachedToWindow);
            v0aVar3.e(false, isAttachedToWindow);
            v0aVar.e(true, isAttachedToWindow);
            am.W3(v0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            v0aVar2.e(true, isAttachedToWindow);
            v0aVar3.e(false, isAttachedToWindow);
            v0aVar.e(false, isAttachedToWindow);
            am.W3(v0aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            v0aVar3.c(jh6.a0("UpToFileSize", null, 2131743397, am.j0(B, true, false)), false, true);
            v0aVar2.e(false, isAttachedToWindow);
            v0aVar3.e(true, isAttachedToWindow);
            v0aVar.e(false, isAttachedToWindow);
            am.W3(v0aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.d0().c = B;
            saveToGallerySettingsActivity.e0();
        }
    }

    @Override // rmb
    public final List n(long j) {
        vec vecVar = (vec) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        vecVar.g(j, vecVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        vecVar.i(j, false, vecVar.h, treeMap);
        vecVar.h(j, map, hashMap, vecVar.h, treeMap);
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
                yec yecVar = (yec) hashMap.get(pair.first);
                yecVar.getClass();
                arrayList2.add(new t63(null, null, null, decodeByteArray, yecVar.c, 0, yecVar.e, yecVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, yecVar.f, yecVar.g, false, -16777216, yecVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            yec yecVar2 = (yec) hashMap.get(entry.getKey());
            yecVar2.getClass();
            s63 s63Var = (s63) entry.getValue();
            CharSequence charSequence = s63Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (wg3 wg3Var : (wg3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), wg3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(wg3Var), spannableStringBuilder.getSpanEnd(wg3Var), (CharSequence) "");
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
            float f = yecVar2.c;
            int i10 = yecVar2.d;
            s63Var.e = f;
            s63Var.f = i10;
            s63Var.g = yecVar2.e;
            s63Var.h = yecVar2.b;
            s63Var.l = yecVar2.f;
            float f2 = yecVar2.i;
            int i11 = yecVar2.h;
            s63Var.k = f2;
            s63Var.j = i11;
            s63Var.p = yecVar2.j;
            arrayList2.add(s63Var.a());
        }
        return arrayList2;
    }

    public final void o(tv2 tv2Var) {
        f6a f6aVar = (f6a) this.b;
        c65 c65Var = new c65(this, tv2Var);
        f6aVar.getClass();
        f5f.e("getMapAsync() must be called on the main thread");
        x5c x5cVar = (x5c) f6aVar.b;
        op9 op9Var = (op9) x5cVar.b;
        if (op9Var != null) {
            op9Var.q(c65Var);
        } else {
            ((ArrayList) x5cVar.h).add(c65Var);
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        ((TextView) this.c).setAlpha(am.U1(0.5f, 1.0f, ((on0) this.e).e));
        ((iw1) this.f).b(this);
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        sl4 sl4Var = (sl4) this.c;
        sl4Var.a();
        Context context = sl4Var.a;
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

    @Override // rmb
    public final int s() {
        return ((long[]) this.c).length;
    }

    public final vnb t(int i) {
        vnb vnbVar;
        HashMap hashMap = (HashMap) this.c;
        vnb vnbVar2 = (vnb) hashMap.get(Integer.valueOf(i));
        if (vnbVar2 != null) {
            return vnbVar2;
        }
        final w27 w27Var = (w27) this.e;
        w27Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        vnbVar = new pe3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(a57.class), b);
                    } else {
                        if (i != 4) {
                            ih6.i(gp9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                        vnbVar = new vnb() { // from class: oe3
                            @Override // vnb
                            public final Object get() {
                                byte b5 = b4;
                                w27 w27Var2 = w27Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return re3.e((Class) obj, w27Var2);
                                    case 1:
                                        return re3.e((Class) obj, w27Var2);
                                    case 2:
                                        return re3.e((Class) obj, w27Var2);
                                    default:
                                        return new d49(w27Var2, (ld3) ((ao2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(a57.class);
                    vnbVar = new vnb() { // from class: oe3
                        @Override // vnb
                        public final Object get() {
                            byte b5 = b3;
                            w27 w27Var2 = w27Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return re3.e((Class) obj, w27Var2);
                                case 1:
                                    return re3.e((Class) obj, w27Var2);
                                case 2:
                                    return re3.e((Class) obj, w27Var2);
                                default:
                                    return new d49(w27Var2, (ld3) ((ao2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(a57.class);
                vnbVar = new vnb() { // from class: oe3
                    @Override // vnb
                    public final Object get() {
                        byte b5 = b2;
                        w27 w27Var2 = w27Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return re3.e((Class) obj, w27Var2);
                            case 1:
                                return re3.e((Class) obj, w27Var2);
                            case 2:
                                return re3.e((Class) obj, w27Var2);
                            default:
                                return new d49(w27Var2, (ld3) ((ao2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(a57.class);
            vnbVar = new vnb() { // from class: oe3
                @Override // vnb
                public final Object get() {
                    byte b5 = b;
                    w27 w27Var2 = w27Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return re3.e((Class) obj, w27Var2);
                        case 1:
                            return re3.e((Class) obj, w27Var2);
                        case 2:
                            return re3.e((Class) obj, w27Var2);
                        default:
                            return new d49(w27Var2, (ld3) ((ao2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), vnbVar);
        return vnbVar;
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
    public final void x(int i, int i2, Intent intent) {
        FileOutputStream fileOutputStream;
        o4d o4dVar = (o4d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(gf4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e1 = am.e1();
                    Bitmap H = us5.H(null, intent.getData(), (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    o4dVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            }
            am.e((String) this.b);
            try {
                try {
                    this.f = new File(gf4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point e12 = am.e1();
                    Bitmap H2 = us5.H((String) this.b, null, (float) e12.x, (float) e12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        o4dVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        lf4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            lf4.g(e3, true);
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
                lf4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void y() {
        f6a f6aVar = (f6a) this.b;
        x5c x5cVar = (x5c) f6aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            x5cVar.getClass();
            x5cVar.f(new sfd(x5cVar, (byte) 0));
            if (((op9) x5cVar.b) == null) {
                x5c.d(f6aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void z() {
        x5c x5cVar = (x5c) ((f6a) this.b).b;
        op9 op9Var = (op9) x5cVar.b;
        if (op9Var == null) {
            while (!((LinkedList) x5cVar.c).isEmpty() && ((sfd) ((LinkedList) x5cVar.c).getLast()).a() >= 1) {
                ((LinkedList) x5cVar.c).removeLast();
            }
        } else {
            try {
                x9f x9fVar = (x9f) op9Var.c;
                x9fVar.V(x9fVar.R(), 5);
            } catch (RemoteException e) {
                t8d.j(e);
            }
        }
    }

    @Override // k6a
    public final void w() {
    }

    @Override // za4
    public final void I(float f, int i) {
    }

    public /* synthetic */ ao2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ao2(uje ujeVar, fkd fkdVar, String str) {
        this.a = (byte) 23;
        this.b = ujeVar;
        this.c = fkdVar;
        this.d = str;
        this.f = new ykd((Object) this, (byte) 9);
    }

    public ao2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = vr3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ao2(Context context) {
        this(context, new tr5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public ao2(Context context, sl4 sl4Var, bm4 bm4Var, dq dqVar, jl7 jl7Var) {
        this.a = (byte) 5;
        this.b = new zd4(context, zd4.t, wo.g, j55.c);
        this.c = sl4Var;
        this.d = bm4Var;
        this.e = dqVar;
        this.f = jl7Var;
    }

    public ao2(Context context, tr5 tr5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = tr5Var;
        K();
    }

    public ao2(es2 es2Var, ps2 ps2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<zg3> set = es2Var.c;
        Set set2 = es2Var.g;
        for (zg3 zg3Var : set) {
            byte b = zg3Var.c;
            byte b2 = zg3Var.b;
            boolean z = b == 0;
            i89 i89Var = zg3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(i89Var);
                } else {
                    hashSet.add(i89Var);
                }
            } else if (b == 2) {
                hashSet3.add(i89Var);
            } else if (b2 == 2) {
                hashSet5.add(i89Var);
            } else {
                hashSet2.add(i89Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(i89.a(d69.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = ps2Var;
    }

    public ao2(vec vecVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = vecVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        vecVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public ao2(Activity activity, WallpapersListActivity wallpapersListActivity, o4d o4dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = o4dVar;
    }

    public /* synthetic */ ao2(byte b, boolean z) {
        this.a = b;
    }

    public ao2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public ao2(iw1 iw1Var) {
        this.a = (byte) 2;
        this.f = iw1Var;
        r63 r63Var = r63.h;
        this.d = new on0(0, this, r63Var, 320L, true);
        this.e = new on0(1, this, r63Var, 320L, true);
    }

    public ao2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public ao2(t0a t0aVar, l6a l6aVar, v0a v0aVar, v0a v0aVar2, v0a v0aVar3) {
        this.a = (byte) 12;
        this.f = t0aVar;
        this.b = l6aVar;
        this.c = v0aVar;
        this.d = v0aVar2;
        this.e = v0aVar3;
    }

    public ao2(ld3 ld3Var, rrf rrfVar) {
        this.a = (byte) 3;
        this.b = ld3Var;
        this.f = rrfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
