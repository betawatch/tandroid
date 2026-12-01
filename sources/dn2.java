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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dn2 implements z94, m19, ym5, l19, tr2, n3a, kjb {
    public static final sx6 h = new sx6(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dn2(int[] iArr, int i, b28[] b28VarArr) {
        cn2 cn2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = b28VarArr;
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
                ((ArrayList) this.d).add(new d28(Color.rgb(r((i9 >> 10) & 31, 5, 8), r((i9 >> 5) & 31, 5, 8), r(i9 & 31, 5, 8)), iArr2[i9]));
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
                qmb.g("Can not split a box with only 1 color");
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
            d28 d28Var = new d28(Color.rgb(r(Math.round(i20 / f), 5, 8), r(Math.round(i22 / f), 5, 8), r(Math.round(i23 / f), 5, 8)), i21);
            if (!I(d28Var.b())) {
                arrayList.add(d28Var);
            }
        }
        this.d = arrayList;
    }

    public static void L(dn2 dn2Var, esf esfVar) {
        trf M;
        byte b = esfVar.e;
        if (b == 2 && ((trf) dn2Var.e) != null) {
            dn2Var.N();
        }
        if (b == 2) {
            M = new trf((pge) dn2Var.b, (String) dn2Var.d);
            dn2Var.e = M;
        } else {
            M = dn2Var.M();
            dn2Var.e = M;
        }
        w1f.h(M);
        esfVar.d = M.h;
        M.b.add(esfVar);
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
        t2c t2cVar = (t2c) ((rt) this.b).b;
        gs9 gs9Var = (gs9) t2cVar.b;
        if (gs9Var == null) {
            while (!((LinkedList) t2cVar.c).isEmpty() && ((mcd) ((LinkedList) t2cVar.c).getLast()).a() >= 5) {
                ((LinkedList) t2cVar.c).removeLast();
            }
        } else {
            try {
                s6f s6fVar = (s6f) gs9Var.c;
                s6fVar.V(s6fVar.R(), 4);
            } catch (RemoteException e) {
                s5d.k(e);
            }
        }
    }

    public final void B() {
        t2c t2cVar = (t2c) ((rt) this.b).b;
        t2cVar.getClass();
        t2cVar.f(new mcd(t2cVar, (byte) 1));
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
        fc8 fc8Var = new fc8(2, false, false, null);
        fc8Var.F = false;
        fc8Var.Y = new wm8((Object) this, (byte) 25);
        wallpapersListActivity.presentFragment(fc8Var);
    }

    public final void E(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            jgf.a("String array is empty and is ignored by put method.");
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
                jgf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    jgf.a(sb2.toString());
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
                jgf.a("Input Array of elements is too big, cutting off.");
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
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ru7("Firebase-Messaging-Network-Io"));
            return ((qk4) ((rk4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: v25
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
                            qd9 qd9Var = new qd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            oc4 oc4Var = (oc4) dn2Var.b;
                            zob b4 = apb.b();
                            b4.c = new ha4[]{pud.a};
                            b4.a = new whb(oc4Var, qd9Var, false, (byte) 18);
                            b4.d = (char) 39001;
                            return oc4Var.e(0, b4.a()).continueWith(executorService, new wb4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(dn2.m(task)) : ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new wb4(dn2Var, ((ja0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: v25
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
                            qd9 qd9Var = new qd9(fj7.b(ik4Var), xk4Var.b, str3, str, str2);
                            oc4 oc4Var = (oc4) dn2Var.b;
                            zob b4 = apb.b();
                            b4.c = new ha4[]{pud.a};
                            b4.a = new whb(oc4Var, qd9Var, false, (byte) 18);
                            b4.d = (char) 39001;
                            return oc4Var.e(0, b4.a()).continueWith(executorService, new wb4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(dn2.m(task)) : ((qk4) ((rk4) dn2Var.d)).e().continueWithTask(executorService, new wb4(dn2Var, ((ja0) task.getResult()).a));
                    }
                }
            });
        }
        dp dpVar = (dp) this.e;
        String b3 = fj7.b((ik4) dpVar.a);
        Bundle bundle = new Bundle();
        try {
            dpVar.k(b3, bundle, o);
            nu9 nu9Var = (nu9) dpVar.c;
            up3 up3Var = up3.d;
            grf grfVar = nu9Var.c;
            if (grfVar.b() >= 12000000) {
                pqf t = pqf.t(nu9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new llf(i, 1, bundle, (byte) 1)).continueWith(up3Var, qgd.b);
            } else if (grfVar.a() != 0) {
                forException = nu9Var.d(bundle).continueWithTask(up3Var, new pob(nu9Var, bundle, objArr == true ? 1 : 0, (byte) 24));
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
        return b(a59.a(cls));
    }

    public final boolean I(float[] fArr) {
        b28[] b28VarArr = (b28[]) this.e;
        if (b28VarArr != null && b28VarArr.length > 0) {
            for (b28 b28Var : b28VarArr) {
                b28Var.getClass();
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
        h9e h9eVar;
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
        hp5 hp5Var = (hp5) this.c;
        int i2 = hp5Var.b;
        if (i2 == 0 || (i = hp5Var.c) == 0) {
            h9eVar = new h9e(context, 0, 0, this);
            this.e = h9eVar;
        } else {
            h9eVar = new h9e(context, i2, i, this);
            this.e = h9eVar;
        }
        Uri uri2 = (Uri) this.d;
        w1f.h(uri2);
        h9eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void K() {
        h9e h9eVar = (h9e) this.e;
        if (h9eVar != null) {
            h9eVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final trf M() {
        if (((trf) this.e) == null) {
            trf trfVar = new trf((pge) this.b, (String) this.d);
            this.e = trfVar;
            trfVar.b(1);
        }
        return (trf) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void N() {
        int i;
        eef eefVar;
        int i2;
        long j;
        trf trfVar = (trf) this.e;
        if (trfVar != null) {
            Map map = trfVar.e;
            List<ujf> list = trfVar.d;
            List<zfd> list2 = trfVar.c;
            List<esf> list3 = trfVar.b;
            ae1 ae1Var = trfVar.j;
            if (ae1Var != null) {
                ae1Var.l = null;
                trfVar.j = null;
            }
            long j2 = trfVar.i;
            eef m = gef.m();
            m.c();
            gef.t((gef) m.b, j2);
            String str = trfVar.l;
            if (str != null) {
                m.c();
                gef.y((gef) m.b, str);
            }
            String str2 = trfVar.m;
            if (str2 != null) {
                m.c();
                gef.u((gef) m.b, str2);
            }
            odf l = rdf.l();
            String str3 = trf.o;
            l.c();
            rdf.n((rdf) l.b, str3);
            String str4 = trfVar.g;
            l.c();
            rdf.m((rdf) l.b, str4);
            rdf rdfVar = (rdf) l.a();
            m.c();
            gef.r((gef) m.b, rdfVar);
            wx2 wx2Var = trfVar.a;
            ref l2 = tef.l();
            Object zza = wx2Var.zza();
            if (zza != null) {
                ngf l3 = pgf.l();
                l3.c();
                pgf.m((pgf) l3.b, (String) zza);
                pgf pgfVar = (pgf) l3.a();
                l2.c();
                tef.m((tef) l2.b, pgfVar);
            }
            String str5 = trfVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ph6 ph6Var = trf.n;
                    Log.w(ph6Var.a, ph6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                tef.n((tef) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (esf esfVar : list3) {
                    esfVar.getClass();
                    nef l4 = pef.l();
                    byte b = esfVar.e;
                    l4.c();
                    pef.p((pef) l4.b, b);
                    int i3 = (int) (esfVar.b - esfVar.d);
                    l4.c();
                    pef.m((pef) l4.b, i3);
                    Integer num = esfVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        pef.n((pef) l4.b, intValue);
                    }
                    Boolean bool = esfVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        pef.o((pef) l4.b, booleanValue);
                    }
                    arrayList.add((pef) l4.a());
                }
                l2.c();
                tef.o((tef) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (zfd zfdVar : list2) {
                    zfdVar.getClass();
                    aff l5 = cff.l();
                    int i5 = (int) (zfdVar.b - zfdVar.c);
                    l5.c();
                    cff.m((cff) l5.b, i5);
                    byte b2 = zfdVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    cff.n((cff) l5.b, i6);
                    arrayList2.add((cff) l5.a());
                }
                i = 1;
                l2.c();
                tef.q((tef) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                eefVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (ujf ujfVar : list) {
                    String str6 = ujfVar.a;
                    jef l6 = lef.l();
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
                    lef.q((lef) l6.b, i2);
                    int i7 = (int) ujfVar.b;
                    l6.c();
                    lef.m((lef) l6.b, i7);
                    int i8 = ujfVar.c;
                    l6.c();
                    lef.n((lef) l6.b, i8);
                    int i9 = (int) (ujfVar.d - ujfVar.f);
                    l6.c();
                    lef.o((lef) l6.b, i9);
                    int i10 = (int) (ujfVar.e - ujfVar.f);
                    l6.c();
                    lef.p((lef) l6.b, i10);
                    arrayList3.add((lef) l6.a());
                    m = m;
                    i4 = 2;
                }
                eefVar = m;
                l2.c();
                tef.p((tef) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (lgd lgdVar : map.values()) {
                    lgdVar.getClass();
                    vef l7 = xef.l();
                    byte b3 = lgdVar.e;
                    l7.c();
                    xef.p((xef) l7.b, b3);
                    int i11 = lgdVar.d.get();
                    l7.c();
                    xef.m((xef) l7.b, i11);
                    int i12 = (int) (lgdVar.a - lgdVar.c);
                    l7.c();
                    xef.n((xef) l7.b, i12);
                    int i13 = (int) (lgdVar.b - lgdVar.c);
                    l7.c();
                    xef.o((xef) l7.b, i13);
                    arrayList4.add((xef) l7.a());
                }
                l2.c();
                tef.r((tef) l2.b, arrayList4);
            }
            tef tefVar = (tef) l2.a();
            eefVar.c();
            gef.q((gef) eefVar.b, tefVar);
            trfVar.f.a((gef) eefVar.a(), nr7.I3);
            this.e = null;
        }
    }

    @Override // tr2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(a59.a(cls))) {
            ze8.h(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((tr2) this.f).a(cls);
        if (!cls.equals(v29.class)) {
            return a;
        }
        return new xi9();
    }

    @Override // tr2
    public final Set b(a59 a59Var) {
        if (((Set) this.e).contains(a59Var)) {
            return ((tr2) this.f).b(a59Var);
        }
        ze8.h(a59Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // tr2
    public final n19 c(Class cls) {
        return e(a59.a(cls));
    }

    @Override // tr2
    public final hy7 d(a59 a59Var) {
        if (((Set) this.d).contains(a59Var)) {
            return ((tr2) this.f).d(a59Var);
        }
        ze8.h(a59Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // tr2
    public final n19 e(a59 a59Var) {
        if (((Set) this.c).contains(a59Var)) {
            return ((tr2) this.f).e(a59Var);
        }
        ze8.h(a59Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // tr2
    public final Object f(a59 a59Var) {
        if (((Set) this.b).contains(a59Var)) {
            return ((tr2) this.f).f(a59Var);
        }
        ze8.h(a59Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] g() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = b2d.b;
        BigInteger bigInteger3 = b2d.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            qmb.g("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = b2d.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            ue6.j("peer pubkey out of range");
            return null;
        }
        byte[] b2 = b2d.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = b2d.d(b2, bArr2, bArr3);
        byte[] d2 = b2d.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        ae4.b("wear-auth: built answer; session " + b2d.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[nr7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // m19
    public final Object get() {
        switch (this.a) {
            case 4:
                return new xd3((Executor) ((m19) this.b).get(), (hj7) ((m19) this.c).get(), (vn3) ((gs9) this.d).get(), (ww9) ((m19) this.e).get(), (ww9) ((m19) this.f).get());
            case 9:
                return new te9((uwb) ((l19) this.b).get(), (rk4) ((fo3) this.c).b, (rr) ((l19) this.d).get(), (ve9) ((l19) this.e).get(), (uga) ((l19) this.f).get());
            default:
                return new vea((ik4) ((fo3) this.b).b, (rk4) ((fo3) this.c).b, (yfa) ((l19) this.d).get(), (f64) ((l19) this.e).get(), (qy2) ((fo3) this.f).b);
        }
    }

    @Override // n3a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // kjb
    public final int h(long j) {
        long[] jArr = (long[]) this.c;
        int b = jhc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    public final ord i() {
        w1f.i((String) this.f, "setActionToken is required before calling build().");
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
        w1f.i((String) this.c, "setObject is required before calling build().");
        w1f.i((String) this.d, "setObject is required before calling build().");
        return new ord("AssistAction", (String) this.c, (String) this.d, null, new vld(), (String) this.e, (Bundle) this.b);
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

    @Override // n3a
    public final int j0() {
        return 0;
    }

    public final hy7 k(Class cls) {
        return d(a59.a(cls));
    }

    public final void l(su2 su2Var) {
        rt rtVar = (rt) this.b;
        p35 p35Var = new p35(this, su2Var);
        rtVar.getClass();
        w1f.e("getMapAsync() must be called on the main thread");
        t2c t2cVar = (t2c) rtVar.b;
        gs9 gs9Var = (gs9) t2cVar.b;
        if (gs9Var != null) {
            gs9Var.o(p35Var);
        } else {
            ((ArrayList) t2cVar.h).add(p35Var);
        }
    }

    @Override // n3a
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((yx9) this.f).d;
        ay9 ay9Var = (ay9) this.e;
        ay9 ay9Var2 = (ay9) this.c;
        ay9 ay9Var3 = (ay9) this.d;
        boolean isAttachedToWindow = ((o3a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : m00.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            ay9Var2.e(false, isAttachedToWindow);
            ay9Var3.e(false, isAttachedToWindow);
            ay9Var.e(true, isAttachedToWindow);
            gl.U3(ay9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            ay9Var2.e(true, isAttachedToWindow);
            ay9Var3.e(false, isAttachedToWindow);
            ay9Var.e(false, isAttachedToWindow);
            gl.U3(ay9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            ay9Var3.c(ve6.a0("UpToFileSize", null, 2131743470, gl.j0(B, true, false)), false, true);
            ay9Var2.e(false, isAttachedToWindow);
            ay9Var3.e(true, isAttachedToWindow);
            ay9Var.e(false, isAttachedToWindow);
            gl.U3(ay9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.b0().c = B;
            saveToGallerySettingsActivity.c0();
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

    public final okb p(int i) {
        okb okbVar;
        HashMap hashMap = (HashMap) this.c;
        okb okbVar2 = (okb) hashMap.get(Integer.valueOf(i));
        if (okbVar2 != null) {
            return okbVar2;
        }
        final u07 u07Var = (u07) this.e;
        u07Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        okbVar = new nd3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(y27.class), b);
                    } else {
                        if (i != 4) {
                            ue6.j(mm9.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                        okbVar = new okb() { // from class: md3
                            @Override // okb
                            public final Object get() {
                                byte b5 = b4;
                                u07 u07Var2 = u07Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return pd3.e((Class) obj, u07Var2);
                                    case 1:
                                        return pd3.e((Class) obj, u07Var2);
                                    case 2:
                                        return pd3.e((Class) obj, u07Var2);
                                    default:
                                        return new v09(u07Var2, (jc3) ((dn2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(y27.class);
                    okbVar = new okb() { // from class: md3
                        @Override // okb
                        public final Object get() {
                            byte b5 = b3;
                            u07 u07Var2 = u07Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return pd3.e((Class) obj, u07Var2);
                                case 1:
                                    return pd3.e((Class) obj, u07Var2);
                                case 2:
                                    return pd3.e((Class) obj, u07Var2);
                                default:
                                    return new v09(u07Var2, (jc3) ((dn2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(y27.class);
                okbVar = new okb() { // from class: md3
                    @Override // okb
                    public final Object get() {
                        byte b5 = b2;
                        u07 u07Var2 = u07Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return pd3.e((Class) obj, u07Var2);
                            case 1:
                                return pd3.e((Class) obj, u07Var2);
                            case 2:
                                return pd3.e((Class) obj, u07Var2);
                            default:
                                return new v09(u07Var2, (jc3) ((dn2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(y27.class);
            okbVar = new okb() { // from class: md3
                @Override // okb
                public final Object get() {
                    byte b5 = b;
                    u07 u07Var2 = u07Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return pd3.e((Class) obj, u07Var2);
                        case 1:
                            return pd3.e((Class) obj, u07Var2);
                        case 2:
                            return pd3.e((Class) obj, u07Var2);
                        default:
                            return new v09(u07Var2, (jc3) ((dn2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), okbVar);
        return okbVar;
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
        g1d g1dVar = (g1d) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(vd4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point c1 = gl.c1();
                    Bitmap G = iq5.G(null, intent.getData(), (float) c1.x, (float) c1.y, true);
                    G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    g1dVar.b((File) this.f, G, false);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            }
            gl.e((String) this.b);
            try {
                try {
                    this.f = new File(vd4.A(4), Utilities.b.nextInt() + ".jpg");
                    Point c12 = gl.c1();
                    Bitmap G2 = iq5.G((String) this.b, null, (float) c12.x, (float) c12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        G2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        g1dVar.b((File) this.f, G2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        ae4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            ae4.g(e3, true);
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
                ae4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void t() {
        rt rtVar = (rt) this.b;
        t2c t2cVar = (t2c) rtVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            t2cVar.getClass();
            t2cVar.f(new mcd(t2cVar, (byte) 0));
            if (((gs9) t2cVar.b) == null) {
                t2c.d(rtVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // kjb
    public final long u(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ((TextView) this.c).setAlpha(gl.S1(0.5f, 1.0f, ((qm0) this.e).e));
        ((pv1) this.f).b(this);
    }

    @Override // kjb
    public final List w(long j) {
        pbc pbcVar = (pbc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        pbcVar.g(j, pbcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        pbcVar.i(j, false, pbcVar.h, treeMap);
        pbcVar.h(j, map, hashMap, pbcVar.h, treeMap);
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
                sbc sbcVar = (sbc) hashMap.get(pair.first);
                sbcVar.getClass();
                arrayList2.add(new s53(null, null, null, decodeByteArray, sbcVar.c, 0, sbcVar.e, sbcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, sbcVar.f, sbcVar.g, false, -16777216, sbcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            sbc sbcVar2 = (sbc) hashMap.get(entry.getKey());
            sbcVar2.getClass();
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
            float f = sbcVar2.c;
            int i10 = sbcVar2.d;
            r53Var.e = f;
            r53Var.f = i10;
            r53Var.g = sbcVar2.e;
            r53Var.h = sbcVar2.b;
            r53Var.l = sbcVar2.f;
            float f2 = sbcVar2.i;
            int i11 = sbcVar2.h;
            r53Var.k = f2;
            r53Var.j = i11;
            r53Var.p = sbcVar2.j;
            arrayList2.add(r53Var.a());
        }
        return arrayList2;
    }

    @Override // kjb
    public final int y() {
        return ((long[]) this.c).length;
    }

    public final void z() {
        t2c t2cVar = (t2c) ((rt) this.b).b;
        gs9 gs9Var = (gs9) t2cVar.b;
        if (gs9Var == null) {
            while (!((LinkedList) t2cVar.c).isEmpty() && ((mcd) ((LinkedList) t2cVar.c).getLast()).a() >= 1) {
                ((LinkedList) t2cVar.c).removeLast();
            }
        } else {
            try {
                s6f s6fVar = (s6f) gs9Var.c;
                s6fVar.V(s6fVar.R(), 5);
            } catch (RemoteException e) {
                s5d.k(e);
            }
        }
    }

    @Override // n3a
    public final void x() {
    }

    @Override // z94
    public final void D(float f, int i) {
    }

    public /* synthetic */ dn2(Object obj, Object obj2, Object obj3, Object obj4, m19 m19Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = m19Var;
    }

    public dn2(pge pgeVar, ahd ahdVar, String str) {
        this.a = (byte) 23;
        this.b = pgeVar;
        this.c = ahdVar;
        this.d = str;
        this.f = new nsd((Object) this, (byte) 7);
    }

    public dn2(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = uq3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dn2(Context context) {
        this(context, new hp5(-1, 0, 0));
        this.a = (byte) 19;
    }

    public dn2(Context context, ik4 ik4Var, rk4 rk4Var, dp dpVar, fj7 fj7Var) {
        this.a = (byte) 5;
        this.b = new oc4(context, oc4.t, vn.g, w25.c);
        this.c = ik4Var;
        this.d = rk4Var;
        this.e = dpVar;
        this.f = fj7Var;
    }

    public dn2(Context context, hp5 hp5Var) {
        this.a = (byte) 19;
        this.b = context;
        this.c = hp5Var;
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
            a59 a59Var = wf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(a59Var);
                } else {
                    hashSet.add(a59Var);
                }
            } else if (b == 2) {
                hashSet3.add(a59Var);
            } else if (b2 == 2) {
                hashSet5.add(a59Var);
            } else {
                hashSet2.add(a59Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(a59.a(v29.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = tr2Var;
    }

    public dn2(pbc pbcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 15;
        this.b = pbcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        pbcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public dn2(Activity activity, WallpapersListActivity wallpapersListActivity, g1d g1dVar) {
        this.a = (byte) 16;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = g1dVar;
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

    public dn2(yx9 yx9Var, o3a o3aVar, ay9 ay9Var, ay9 ay9Var2, ay9 ay9Var3) {
        this.a = (byte) 12;
        this.f = yx9Var;
        this.b = o3aVar;
        this.c = ay9Var;
        this.d = ay9Var2;
        this.e = ay9Var3;
    }

    public dn2(jc3 jc3Var, lof lofVar) {
        this.a = (byte) 3;
        this.b = jc3Var;
        this.f = lofVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
