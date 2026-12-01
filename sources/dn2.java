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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dn2 implements y94, n19, xm5, m19, tr2, o3a, ljb {
    public static final rx6 h = new rx6(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dn2(int[] iArr, int i, c28[] c28VarArr) {
        cn2 cn2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = c28VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int r = (r(Color.red(i3), 8, 5) << 10) | (r(Color.green(i3), 8, 5) << 5) | r(Color.blue(i3), 8, 5);
            iArr[i2] = r;
            iArr2[r] = iArr2[r] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0) {
                int rgb = Color.rgb(r((i5 >> 10) & 31, 5, 8), r((i5 >> 5) & 31, 5, 8), r(i5 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                yn2.c(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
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
                ((ArrayList) this.d).add(new e28(Color.rgb(r((i9 >> 10) & 31, 5, 8), r((i9 >> 5) & 31, 5, 8), r(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new cn2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (cn2Var = (cn2) priorityQueue.poll()) != null) {
            int i10 = cn2Var.b;
            int i11 = cn2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            dn2 dn2Var = cn2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                rmb.g("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = cn2Var.e - cn2Var.d;
            int i13 = cn2Var.g - cn2Var.f;
            int i14 = cn2Var.i - cn2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) dn2Var.b;
            int[] iArr5 = (int[]) dn2Var.c;
            q(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, cn2Var.b + 1);
            q(i15, i11, cn2Var.b, iArr4);
            int i16 = cn2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = cn2Var.b;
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
            cn2 cn2Var2 = new cn2(dn2Var, i11 + 1, cn2Var.b);
            cn2Var.b = i11;
            cn2Var.a();
            priorityQueue.offer(cn2Var2);
            priorityQueue.offer(cn2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            cn2 cn2Var3 = (cn2) it.next();
            dn2 dn2Var2 = cn2Var3.j;
            int[] iArr6 = (int[]) dn2Var2.b;
            int[] iArr7 = (int[]) dn2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = cn2Var3.a; i24 <= cn2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            e28 e28Var = new e28(Color.rgb(r(Math.round(i20 / f), 5, 8), r(Math.round(i22 / f), 5, 8), r(Math.round(i23 / f), 5, 8)), i21);
            if (!I(e28Var.b())) {
                arrayList.add(e28Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(dn2 dn2Var, fsf fsfVar) {
        urf M;
        byte b = fsfVar.e;
        if (b == 2 && ((urf) dn2Var.e) != null) {
            dn2Var.N();
        }
        if (b == 2) {
            M = new urf((qge) dn2Var.b, (String) dn2Var.d);
            dn2Var.e = M;
        } else {
            M = dn2Var.M();
            dn2Var.e = M;
        }
        x1f.h(M);
        fsfVar.d = M.h;
        M.b.add(fsfVar);
    }

    public static Exception m(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static void q(int i, int i2, int i3, int[] iArr) {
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

    public static int r(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public final void A() {
        v2c v2cVar = (v2c) ((rt) this.b).b;
        is9 is9Var = (is9) v2cVar.b;
        if (is9Var == null) {
            while (!((LinkedList) v2cVar.c).isEmpty() && ((ncd) ((LinkedList) v2cVar.c).getLast()).a() >= 5) {
                ((LinkedList) v2cVar.c).removeLast();
            }
        } else {
            try {
                t6f t6fVar = (t6f) is9Var.c;
                t6fVar.V(t6fVar.R(), 4);
            } catch (RemoteException e) {
                u5d.k(e);
            }
        }
    }

    public final void B() {
        v2c v2cVar = (v2c) ((rt) this.b).b;
        v2cVar.getClass();
        v2cVar.f(new ncd(v2cVar, (byte) 1));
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
        gc8 gc8Var = new gc8(2, false, false, null);
        gc8Var.F = false;
        gc8Var.Y = new xm8((Object) this, (byte) 25);
        wallpapersListActivity.presentFragment(gc8Var);
    }

    public final void E(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            kgf.a("String array is empty and is ignored by put method.");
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
                kgf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    kgf.a(sb2.toString());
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
                kgf.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task F() {
        Task forException;
        int i;
        boolean o = o();
        final byte b = 0;
        Object[] objArr = 0;
        final byte b2 = 1;
        if (o && ((fj7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new su7("Firebase-Messaging-Network-Io"));
            return ((qk4) ((rk4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: u25
                public final /* synthetic */ dn2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    dn2 dn2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ik4 ik4Var = (ik4) dn2Var.c;
                            ik4Var.a();
                            xk4 xk4Var = ik4Var.c;
                            String str3 = xk4Var.a;
                            ik4Var.a();
                            rd9 rd9Var = new rd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            nc4 nc4Var = (nc4) dn2Var.b;
                            apb b4 = bpb.b();
                            b4.c = new ga4[]{qud.a};
                            b4.a = new xhb(nc4Var, rd9Var, false, (byte) 18);
                            b4.d = (char) 39001;
                            return nc4Var.e(0, b4.a()).continueWith(executorService, new vb4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(dn2.m(task)) : ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new vb4(dn2Var, ((ja0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: u25
                public final /* synthetic */ dn2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    dn2 dn2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(dn2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            ik4 ik4Var = (ik4) dn2Var.c;
                            ik4Var.a();
                            xk4 xk4Var = ik4Var.c;
                            String str3 = xk4Var.a;
                            ik4Var.a();
                            rd9 rd9Var = new rd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            nc4 nc4Var = (nc4) dn2Var.b;
                            apb b4 = bpb.b();
                            b4.c = new ga4[]{qud.a};
                            b4.a = new xhb(nc4Var, rd9Var, false, (byte) 18);
                            b4.d = (char) 39001;
                            return nc4Var.e(0, b4.a()).continueWith(executorService, new vb4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(dn2.m(task)) : ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new vb4(dn2Var, ((ja0) task.getResult()).a));
                    }
                }
            });
        }
        dp dpVar = (dp) this.e;
        String b3 = fj7.b((ik4) dpVar.a);
        Bundle bundle = new Bundle();
        try {
            dpVar.k(b3, bundle, o);
            ou9 ou9Var = (ou9) dpVar.c;
            tp3 tp3Var = tp3.d;
            hrf hrfVar = ou9Var.c;
            if (hrfVar.b() >= 12000000) {
                qqf t = qqf.t(ou9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new mlf(i, 1, bundle, (byte) 1)).continueWith(tp3Var, rgd.b);
            } else if (hrfVar.a() != 0) {
                forException = ou9Var.d(bundle).continueWithTask(tp3Var, new qob(ou9Var, bundle, objArr == true ? 1 : 0, (byte) 24));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new hc(b2), new kk4(dpVar));
    }

    public final void G() {
        jc3 jc3Var = (jc3) this.b;
        synchronized (jc3Var) {
            jc3Var.d = true;
        }
    }

    public final Set H(Class cls) {
        return b(c59.a(cls));
    }

    public final boolean I(float[] fArr) {
        c28[] c28VarArr = (c28[]) this.e;
        if (c28VarArr != null && c28VarArr.length > 0) {
            for (c28 c28Var : c28VarArr) {
                c28Var.getClass();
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
        i9e i9eVar;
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
        gp5 gp5Var = (gp5) this.c;
        int i2 = gp5Var.b;
        if (i2 == 0 || (i = gp5Var.c) == 0) {
            i9eVar = new i9e(context, 0, 0, this);
            this.e = i9eVar;
        } else {
            i9eVar = new i9e(context, i2, i, this);
            this.e = i9eVar;
        }
        Uri uri2 = (Uri) this.d;
        x1f.h(uri2);
        i9eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        i9e i9eVar = (i9e) this.e;
        if (i9eVar != null) {
            i9eVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final urf M() {
        if (((urf) this.e) == null) {
            urf urfVar = new urf((qge) this.b, (String) this.d);
            this.e = urfVar;
            urfVar.b(1);
        }
        return (urf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        fef fefVar;
        int i2;
        long j;
        urf urfVar = (urf) this.e;
        if (urfVar != null) {
            Map map = urfVar.e;
            List<vjf> list = urfVar.d;
            List<agd> list2 = urfVar.c;
            List<fsf> list3 = urfVar.b;
            ae1 ae1Var = urfVar.j;
            if (ae1Var != null) {
                ae1Var.l = null;
                urfVar.j = null;
            }
            long j2 = urfVar.i;
            fef m = hef.m();
            m.c();
            hef.t((hef) m.b, j2);
            String str = urfVar.l;
            if (str != null) {
                m.c();
                hef.y((hef) m.b, str);
            }
            String str2 = urfVar.m;
            if (str2 != null) {
                m.c();
                hef.u((hef) m.b, str2);
            }
            pdf l = sdf.l();
            String str3 = urf.o;
            l.c();
            sdf.n((sdf) l.b, str3);
            String str4 = urfVar.g;
            l.c();
            sdf.m((sdf) l.b, str4);
            sdf sdfVar = (sdf) l.a();
            m.c();
            hef.r((hef) m.b, sdfVar);
            wx2 wx2Var = urfVar.a;
            sef l2 = uef.l();
            Object zza = wx2Var.zza();
            if (zza != null) {
                ogf l3 = qgf.l();
                l3.c();
                qgf.m((qgf) l3.b, (String) zza);
                qgf qgfVar = (qgf) l3.a();
                l2.c();
                uef.m((uef) l2.b, qgfVar);
            }
            String str5 = urfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    oh6 oh6Var = urf.n;
                    Log.w(oh6Var.a, oh6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                uef.n((uef) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (fsf fsfVar : list3) {
                    fsfVar.getClass();
                    oef l4 = qef.l();
                    byte b = fsfVar.e;
                    l4.c();
                    qef.p((qef) l4.b, b);
                    int i3 = (int) (fsfVar.b - fsfVar.d);
                    l4.c();
                    qef.m((qef) l4.b, i3);
                    Integer num = fsfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        qef.n((qef) l4.b, intValue);
                    }
                    Boolean bool = fsfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        qef.o((qef) l4.b, booleanValue);
                    }
                    arrayList.add((qef) l4.a());
                }
                l2.c();
                uef.o((uef) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (agd agdVar : list2) {
                    agdVar.getClass();
                    bff l5 = dff.l();
                    int i5 = (int) (agdVar.b - agdVar.c);
                    l5.c();
                    dff.m((dff) l5.b, i5);
                    byte b2 = agdVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    dff.n((dff) l5.b, i6);
                    arrayList2.add((dff) l5.a());
                }
                i = 1;
                l2.c();
                uef.q((uef) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                fefVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (vjf vjfVar : list) {
                    String str6 = vjfVar.a;
                    kef l6 = mef.l();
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
                    mef.q((mef) l6.b, i2);
                    int i7 = (int) vjfVar.b;
                    l6.c();
                    mef.m((mef) l6.b, i7);
                    int i8 = vjfVar.c;
                    l6.c();
                    mef.n((mef) l6.b, i8);
                    int i9 = (int) (vjfVar.d - vjfVar.f);
                    l6.c();
                    mef.o((mef) l6.b, i9);
                    int i10 = (int) (vjfVar.e - vjfVar.f);
                    l6.c();
                    mef.p((mef) l6.b, i10);
                    arrayList3.add((mef) l6.a());
                    m = m;
                    i4 = 2;
                }
                fefVar = m;
                l2.c();
                uef.p((uef) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (mgd mgdVar : map.values()) {
                    mgdVar.getClass();
                    wef l7 = yef.l();
                    byte b3 = mgdVar.e;
                    l7.c();
                    yef.p((yef) l7.b, b3);
                    int i11 = mgdVar.d.get();
                    l7.c();
                    yef.m((yef) l7.b, i11);
                    int i12 = (int) (mgdVar.a - mgdVar.c);
                    l7.c();
                    yef.n((yef) l7.b, i12);
                    int i13 = (int) (mgdVar.b - mgdVar.c);
                    l7.c();
                    yef.o((yef) l7.b, i13);
                    arrayList4.add((yef) l7.a());
                }
                l2.c();
                uef.r((uef) l2.b, arrayList4);
            }
            uef uefVar = (uef) l2.a();
            fefVar.c();
            hef.q((hef) fefVar.b, uefVar);
            urfVar.f.a((hef) fefVar.a(), or7.I3);
            this.e = null;
        }
    }

    @Override // tr2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(c59.a(cls))) {
            af8.f(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((tr2) this.f).a(cls);
        if (!cls.equals(w29.class)) {
            return a;
        }
        return new xi9();
    }

    @Override // tr2
    public final Set b(c59 c59Var) {
        if (((Set) this.e).contains(c59Var)) {
            return ((tr2) this.f).b(c59Var);
        }
        af8.f(c59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // tr2
    public final o19 c(Class cls) {
        return e(c59.a(cls));
    }

    @Override // tr2
    public final iy7 d(c59 c59Var) {
        if (((Set) this.d).contains(c59Var)) {
            return ((tr2) this.f).d(c59Var);
        }
        af8.f(c59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // tr2
    public final o19 e(c59 c59Var) {
        if (((Set) this.c).contains(c59Var)) {
            return ((tr2) this.f).e(c59Var);
        }
        af8.f(c59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // tr2
    public final Object f(c59 c59Var) {
        if (((Set) this.b).contains(c59Var)) {
            return ((tr2) this.f).f(c59Var);
        }
        af8.f(c59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] g() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = c2d.b;
        BigInteger bigInteger3 = c2d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            rmb.g("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = c2d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            te6.i("peer pubkey out of range");
            return null;
        }
        byte[] b2 = c2d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = c2d.d(b2, bArr2, bArr3);
        byte[] d2 = c2d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        zd4.b("wear-auth: built answer; session " + c2d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[or7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // n19
    public final Object get() {
        switch (this.a) {
            case 4:
                return new xd3((Executor) ((n19) this.b).get(), (hj7) ((n19) this.c).get(), (un3) ((is9) this.d).get(), (xw9) ((n19) this.e).get(), (xw9) ((n19) this.f).get());
            case 9:
                return new ue9((wwb) ((m19) this.b).get(), (rk4) ((eo3) this.c).b, (rr) ((m19) this.d).get(), (we9) ((m19) this.e).get(), (vga) ((m19) this.f).get());
            default:
                return new wea((ik4) ((eo3) this.b).b, (rk4) ((eo3) this.c).b, (zfa) ((m19) this.d).get(), (e64) ((m19) this.e).get(), (qy2) ((eo3) this.f).b);
        }
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // ljb
    public final int h(long j) {
        long[] jArr = (long[]) this.c;
        int b = mhc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final prd i() {
        x1f.i((String) this.f, "setActionToken is required before calling build().");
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
        x1f.i((String) this.c, "setObject is required before calling build().");
        x1f.i((String) this.d, "setObject is required before calling build().");
        return new prd("AssistAction", (String) this.c, (String) this.d, null, new wld(), (String) this.e, (Bundle) this.b);
    }

    public final void j(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                j(viewGroup.getChildAt(i));
            }
        }
    }

    @Override // o3a
    public final int j0() {
        return 0;
    }

    public final iy7 k(Class cls) {
        return d(c59.a(cls));
    }

    public final void l(su2 su2Var) {
        rt rtVar = (rt) this.b;
        o35 o35Var = new o35(this, su2Var);
        rtVar.getClass();
        x1f.e("getMapAsync() must be called on the main thread");
        v2c v2cVar = (v2c) rtVar.b;
        is9 is9Var = (is9) v2cVar.b;
        if (is9Var != null) {
            is9Var.o(o35Var);
        } else {
            ((ArrayList) v2cVar.h).add(o35Var);
        }
    }

    @Override // o3a
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((zx9) this.f).d;
        by9 by9Var = (by9) this.e;
        by9 by9Var2 = (by9) this.c;
        by9 by9Var3 = (by9) this.d;
        boolean isAttachedToWindow = ((p3a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : m00.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            by9Var2.e(false, isAttachedToWindow);
            by9Var3.e(false, isAttachedToWindow);
            by9Var.e(true, isAttachedToWindow);
            gl.U3(by9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            by9Var2.e(true, isAttachedToWindow);
            by9Var3.e(false, isAttachedToWindow);
            by9Var.e(false, isAttachedToWindow);
            gl.U3(by9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            by9Var3.c(ue6.a0("UpToFileSize", null, 2131743468, gl.j0(B, true, false)), false, true);
            by9Var2.e(false, isAttachedToWindow);
            by9Var3.e(true, isAttachedToWindow);
            by9Var.e(false, isAttachedToWindow);
            gl.U3(by9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = B;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final boolean o() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ik4 ik4Var = (ik4) this.c;
        ik4Var.a();
        Context context = ik4Var.a;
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

    public final pkb p(int i) {
        pkb pkbVar;
        HashMap hashMap = (HashMap) this.c;
        pkb pkbVar2 = (pkb) hashMap.get(Integer.valueOf(i));
        if (pkbVar2 != null) {
            return pkbVar2;
        }
        final t07 t07Var = (t07) this.e;
        t07Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        pkbVar = new nd3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(x27.class), b);
                    } else {
                        if (i != 4) {
                            te6.i(nm9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                        pkbVar = new pkb() { // from class: md3
                            @Override // pkb
                            public final Object get() {
                                byte b5 = b4;
                                t07 t07Var2 = t07Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return pd3.e((Class) obj, t07Var2);
                                    case 1:
                                        return pd3.e((Class) obj, t07Var2);
                                    case 2:
                                        return pd3.e((Class) obj, t07Var2);
                                    default:
                                        return new w09(t07Var2, (jc3) ((dn2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(x27.class);
                    pkbVar = new pkb() { // from class: md3
                        @Override // pkb
                        public final Object get() {
                            byte b5 = b3;
                            t07 t07Var2 = t07Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return pd3.e((Class) obj, t07Var2);
                                case 1:
                                    return pd3.e((Class) obj, t07Var2);
                                case 2:
                                    return pd3.e((Class) obj, t07Var2);
                                default:
                                    return new w09(t07Var2, (jc3) ((dn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(x27.class);
                pkbVar = new pkb() { // from class: md3
                    @Override // pkb
                    public final Object get() {
                        byte b5 = b2;
                        t07 t07Var2 = t07Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return pd3.e((Class) obj, t07Var2);
                            case 1:
                                return pd3.e((Class) obj, t07Var2);
                            case 2:
                                return pd3.e((Class) obj, t07Var2);
                            default:
                                return new w09(t07Var2, (jc3) ((dn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(x27.class);
            pkbVar = new pkb() { // from class: md3
                @Override // pkb
                public final Object get() {
                    byte b5 = b;
                    t07 t07Var2 = t07Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return pd3.e((Class) obj, t07Var2);
                        case 1:
                            return pd3.e((Class) obj, t07Var2);
                        case 2:
                            return pd3.e((Class) obj, t07Var2);
                        default:
                            return new w09(t07Var2, (jc3) ((dn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), pkbVar);
        return pkbVar;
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
    public final void s(int i, int i2, Intent intent) {
        FileOutputStream fileOutputStream;
        h1d h1dVar = (h1d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(ud4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = hq5.G(null, intent.getData(), (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    h1dVar.b((File) this.f, G, false);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            }
            gl.e((String) this.b);
            try {
                try {
                    this.f = new File(ud4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point c12 = gl.c1();
                    Bitmap G2 = hq5.G((String) this.b, null, (float) c12.x, (float) c12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        G2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        h1dVar.b((File) this.f, G2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        zd4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            zd4.g(e3, true);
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
                zd4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void t() {
        rt rtVar = (rt) this.b;
        v2c v2cVar = (v2c) rtVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            v2cVar.getClass();
            v2cVar.f(new ncd(v2cVar, (byte) 0));
            if (((is9) v2cVar.b) == null) {
                v2c.d(rtVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // ljb
    public final long u(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((TextView) this.c).setAlpha(gl.S1(0.5f, 1.0f, ((qm0) this.e).e));
        ((pv1) this.f).b(this);
    }

    @Override // ljb
    public final List w(long j) {
        sbc sbcVar = (sbc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        sbcVar.g(j, sbcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        sbcVar.i(j, false, sbcVar.h, treeMap);
        sbcVar.h(j, map, hashMap, sbcVar.h, treeMap);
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
                vbc vbcVar = (vbc) hashMap.get(pair.first);
                vbcVar.getClass();
                arrayList2.add(new s53(null, null, null, decodeByteArray, vbcVar.c, 0, vbcVar.e, vbcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, vbcVar.f, vbcVar.g, false, -16777216, vbcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            vbc vbcVar2 = (vbc) hashMap.get(entry.getKey());
            vbcVar2.getClass();
            r53 r53Var = (r53) entry.getValue();
            CharSequence charSequence = r53Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (tf3 tf3Var : (tf3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tf3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(tf3Var), spannableStringBuilder.getSpanEnd(tf3Var), (CharSequence) "");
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
            float f = vbcVar2.c;
            int i10 = vbcVar2.d;
            r53Var.e = f;
            r53Var.f = i10;
            r53Var.g = vbcVar2.e;
            r53Var.h = vbcVar2.b;
            r53Var.l = vbcVar2.f;
            float f2 = vbcVar2.i;
            int i11 = vbcVar2.h;
            r53Var.k = f2;
            r53Var.j = i11;
            r53Var.p = vbcVar2.j;
            arrayList2.add(r53Var.a());
        }
        return arrayList2;
    }

    @Override // ljb
    public final int y() {
        return ((long[]) this.c).length;
    }

    public final void z() {
        v2c v2cVar = (v2c) ((rt) this.b).b;
        is9 is9Var = (is9) v2cVar.b;
        if (is9Var == null) {
            while (!((LinkedList) v2cVar.c).isEmpty() && ((ncd) ((LinkedList) v2cVar.c).getLast()).a() >= 1) {
                ((LinkedList) v2cVar.c).removeLast();
            }
        } else {
            try {
                t6f t6fVar = (t6f) is9Var.c;
                t6fVar.V(t6fVar.R(), 5);
            } catch (RemoteException e) {
                u5d.k(e);
            }
        }
    }

    @Override // o3a
    public final void x() {
    }

    @Override // y94
    public final void D(float f, int i) {
    }

    public /* synthetic */ dn2(Object obj, Object obj2, Object obj3, Object obj4, n19 n19Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = n19Var;
    }

    public dn2(qge qgeVar, bhd bhdVar, String str) {
        this.a = (byte) 23;
        this.b = qgeVar;
        this.c = bhdVar;
        this.d = str;
        this.f = new osd((Object) this, (byte) 7);
    }

    public dn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = tq3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dn2(Context context) {
        this(context, new gp5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public dn2(Context context, ik4 ik4Var, rk4 rk4Var, dp dpVar, fj7 fj7Var) {
        this.a = (byte) 5;
        this.b = new nc4(context, nc4.t, vn.g, v25.c);
        this.c = ik4Var;
        this.d = rk4Var;
        this.e = dpVar;
        this.f = fj7Var;
    }

    public dn2(Context context, gp5 gp5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = gp5Var;
        K();
    }

    public dn2(ir2 ir2Var, tr2 tr2Var) {
        this.a = (byte) 10;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<wf3> set = ir2Var.c;
        Set set2 = ir2Var.g;
        for (wf3 wf3Var : set) {
            byte b = wf3Var.c;
            byte b2 = wf3Var.b;
            boolean z = b == 0;
            c59 c59Var = wf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(c59Var);
                } else {
                    hashSet.add(c59Var);
                }
            } else if (b == 2) {
                hashSet3.add(c59Var);
            } else if (b2 == 2) {
                hashSet5.add(c59Var);
            } else {
                hashSet2.add(c59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(c59.a(w29.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = tr2Var;
    }

    public dn2(sbc sbcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = sbcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        sbcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public dn2(Activity activity, WallpapersListActivity wallpapersListActivity, h1d h1dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = h1dVar;
    }

    public /* synthetic */ dn2(byte b, boolean z) {
        this.a = b;
    }

    public dn2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 17;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public dn2(pv1 pv1Var) {
        this.a = (byte) 2;
        this.f = pv1Var;
        q53 q53Var = q53.h;
        this.d = new qm0(0, this, q53Var, 320L, true);
        this.e = new qm0(1, this, q53Var, 320L, true);
    }

    public dn2(int i) {
        this.a = (byte) 18;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public dn2(zx9 zx9Var, p3a p3aVar, by9 by9Var, by9 by9Var2, by9 by9Var3) {
        this.a = (byte) 12;
        this.f = zx9Var;
        this.b = p3aVar;
        this.c = by9Var;
        this.d = by9Var2;
        this.e = by9Var3;
    }

    public dn2(jc3 jc3Var, mof mofVar) {
        this.a = (byte) 3;
        this.b = jc3Var;
        this.f = mofVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
