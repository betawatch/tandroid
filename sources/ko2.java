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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ko2 implements w79, uq5, v79, zs2, p9a, vqb {
    public static final y17 h = new y17(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ko2(int[] iArr, int i, b88[] b88VarArr) {
        jo2 jo2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = b88VarArr;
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
                fp2.j(rgb, fArr);
                if (G(fArr)) {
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
                ((ArrayList) this.d).add(new d88(Color.rgb(u((i9 >> 10) & 31, 5, 8), u((i9 >> 5) & 31, 5, 8), u(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new jo2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (jo2Var = (jo2) priorityQueue.poll()) != null) {
            int i10 = jo2Var.b;
            int i11 = jo2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            ko2 ko2Var = jo2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                cub.b("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = jo2Var.e - jo2Var.d;
            int i13 = jo2Var.g - jo2Var.f;
            int i14 = jo2Var.i - jo2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) ko2Var.b;
            int[] iArr5 = (int[]) ko2Var.c;
            t(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, jo2Var.b + 1);
            t(i15, i11, jo2Var.b, iArr4);
            int i16 = jo2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = jo2Var.b;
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
            jo2 jo2Var2 = new jo2(ko2Var, i11 + 1, jo2Var.b);
            jo2Var.b = i11;
            jo2Var.a();
            priorityQueue.offer(jo2Var2);
            priorityQueue.offer(jo2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            jo2 jo2Var3 = (jo2) it.next();
            ko2 ko2Var2 = jo2Var3.j;
            int[] iArr6 = (int[]) ko2Var2.b;
            int[] iArr7 = (int[]) ko2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = jo2Var3.a; i24 <= jo2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            d88 d88Var = new d88(Color.rgb(u(Math.round(i20 / f), 5, 8), u(Math.round(i22 / f), 5, 8), u(Math.round(i23 / f), 5, 8)), i21);
            if (!G(d88Var.b())) {
                arrayList.add(d88Var);
            }
        }
        this.d = arrayList;
    }

    public static void J(ko2 ko2Var, z0g z0gVar) {
        o0g K;
        byte b = z0gVar.e;
        if (b == 2 && ((o0g) ko2Var.e) != null) {
            ko2Var.L();
        }
        if (b == 2) {
            K = new o0g((jpe) ko2Var.b, (String) ko2Var.d);
            ko2Var.e = K;
        } else {
            K = ko2Var.K();
            ko2Var.e = K;
        }
        raf.h(K);
        z0gVar.d = K.h;
        K.b.add(z0gVar);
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
        ei8 ei8Var = new ei8(2, false, false, null);
        ei8Var.F = false;
        ei8Var.Y = new wh8((Object) this, (byte) 29);
        wallpapersListActivity.presentFragment(ei8Var);
    }

    public final void C(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            gpf.a("String array is empty and is ignored by put method.");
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
                gpf.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    gpf.a(sb2.toString());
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
                gpf.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Task D() {
        Task forException;
        int i;
        boolean r = r();
        final byte b = 0;
        Object[] objArr = 0;
        final byte b2 = 1;
        if (r && ((on7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new xz7("Firebase-Messaging-Network-Io"));
            return ((km4) ((lm4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: l65
                public final /* synthetic */ ko2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ko2 ko2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ko2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            dm4 dm4Var = (dm4) ko2Var.c;
                            dm4Var.a();
                            sm4 sm4Var = dm4Var.c;
                            String str3 = sm4Var.a;
                            dm4Var.a();
                            uj9 uj9Var = new uj9(on7.b(dm4Var), sm4Var.b, str3, str, str2);
                            ne4 ne4Var = (ne4) ko2Var.b;
                            kwb b4 = lwb.b();
                            b4.c = new vb4[]{f3e.a};
                            b4.a = new awb(ne4Var, uj9Var, false, (byte) 16);
                            b4.d = (char) 39001;
                            return ne4Var.e(0, b4.a()).continueWith(executorService, new vd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(ko2.q(task)) : ((km4) ((lm4) ko2Var.d)).e().continueWithTask(executorService, new vd4(ko2Var, ((ib0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: l65
                public final /* synthetic */ ko2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ko2 ko2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ko2.q(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            dm4 dm4Var = (dm4) ko2Var.c;
                            dm4Var.a();
                            sm4 sm4Var = dm4Var.c;
                            String str3 = sm4Var.a;
                            dm4Var.a();
                            uj9 uj9Var = new uj9(on7.b(dm4Var), sm4Var.b, str3, str, str2);
                            ne4 ne4Var = (ne4) ko2Var.b;
                            kwb b4 = lwb.b();
                            b4.c = new vb4[]{f3e.a};
                            b4.a = new awb(ne4Var, uj9Var, false, (byte) 16);
                            b4.d = (char) 39001;
                            return ne4Var.e(0, b4.a()).continueWith(executorService, new vd4(str, (byte) 1));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(ko2.q(task)) : ((km4) ((lm4) ko2Var.d)).e().continueWithTask(executorService, new vd4(ko2Var, ((ib0) task.getResult()).a));
                    }
                }
            });
        }
        eq eqVar = (eq) this.e;
        String b3 = on7.b((dm4) eqVar.a);
        Bundle bundle = new Bundle();
        try {
            eqVar.k(b3, bundle, r);
            p0a p0aVar = (p0a) eqVar.c;
            qr3 qr3Var = qr3.d;
            b0g b0gVar = p0aVar.c;
            if (b0gVar.b() >= 12000000) {
                kzf t = kzf.t(p0aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new guf(i, 1, bundle, (byte) 1)).continueWith(qr3Var, kpd.b);
            } else if (b0gVar.a() != 0) {
                forException = p0aVar.d(bundle).continueWithTask(qr3Var, new zob(p0aVar, bundle, objArr == true ? 1 : 0, (byte) 26));
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new tc(b2), new nm4(eqVar));
    }

    public final void E() {
        td3 td3Var = (td3) this.b;
        synchronized (td3Var) {
            td3Var.d = true;
        }
    }

    public final Set F(Class cls) {
        return c(kb9.a(cls));
    }

    public final boolean G(float[] fArr) {
        b88[] b88VarArr = (b88[]) this.e;
        if (b88VarArr != null && b88VarArr.length > 0) {
            for (b88 b88Var : b88VarArr) {
                b88Var.getClass();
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

    public final void H(Uri uri) {
        cie cieVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            I();
            return;
        }
        if (uri.equals((Uri) this.d)) {
            return;
        }
        I();
        this.d = uri;
        et5 et5Var = (et5) this.c;
        int i2 = et5Var.b;
        if (i2 == 0 || (i = et5Var.c) == 0) {
            cieVar = new cie(context, 0, 0, this);
            this.e = cieVar;
        } else {
            cieVar = new cie(context, i2, i, this);
            this.e = cieVar;
        }
        Uri uri2 = (Uri) this.d;
        raf.h(uri2);
        cieVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void I() {
        cie cieVar = (cie) this.e;
        if (cieVar != null) {
            cieVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final o0g K() {
        if (((o0g) this.e) == null) {
            o0g o0gVar = new o0g((jpe) this.b, (String) this.d);
            this.e = o0gVar;
            o0gVar.b(1);
        }
        return (o0g) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void L() {
        int i;
        zmf zmfVar;
        int i2;
        long j;
        o0g o0gVar = (o0g) this.e;
        if (o0gVar != null) {
            Map map = o0gVar.e;
            List<osf> list = o0gVar.d;
            List<tod> list2 = o0gVar.c;
            List<z0g> list3 = o0gVar.b;
            we1 we1Var = o0gVar.j;
            if (we1Var != null) {
                we1Var.l = null;
                o0gVar.j = null;
            }
            long j2 = o0gVar.i;
            zmf m = bnf.m();
            m.c();
            bnf.t((bnf) m.b, j2);
            String str = o0gVar.l;
            if (str != null) {
                m.c();
                bnf.y((bnf) m.b, str);
            }
            String str2 = o0gVar.m;
            if (str2 != null) {
                m.c();
                bnf.u((bnf) m.b, str2);
            }
            imf l = lmf.l();
            String str3 = o0g.o;
            l.c();
            lmf.n((lmf) l.b, str3);
            String str4 = o0gVar.g;
            l.c();
            lmf.m((lmf) l.b, str4);
            lmf lmfVar = (lmf) l.a();
            m.c();
            bnf.r((bnf) m.b, lmfVar);
            gz2 gz2Var = o0gVar.a;
            lnf l2 = nnf.l();
            Object zza = gz2Var.zza();
            if (zza != null) {
                hpf l3 = jpf.l();
                l3.c();
                jpf.m((jpf) l3.b, (String) zza);
                jpf jpfVar = (jpf) l3.a();
                l2.c();
                nnf.m((nnf) l2.b, jpfVar);
            }
            String str5 = o0gVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    ql6 ql6Var = o0g.n;
                    Log.w(ql6Var.a, ql6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                nnf.n((nnf) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (z0g z0gVar : list3) {
                    z0gVar.getClass();
                    hnf l4 = jnf.l();
                    byte b = z0gVar.e;
                    l4.c();
                    jnf.p((jnf) l4.b, b);
                    int i3 = (int) (z0gVar.b - z0gVar.d);
                    l4.c();
                    jnf.m((jnf) l4.b, i3);
                    Integer num = z0gVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        jnf.n((jnf) l4.b, intValue);
                    }
                    Boolean bool = z0gVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        jnf.o((jnf) l4.b, booleanValue);
                    }
                    arrayList.add((jnf) l4.a());
                }
                l2.c();
                nnf.o((nnf) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (tod todVar : list2) {
                    todVar.getClass();
                    unf l5 = wnf.l();
                    int i5 = (int) (todVar.b - todVar.c);
                    l5.c();
                    wnf.m((wnf) l5.b, i5);
                    byte b2 = todVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    wnf.n((wnf) l5.b, i6);
                    arrayList2.add((wnf) l5.a());
                }
                i = 1;
                l2.c();
                nnf.q((nnf) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                zmfVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (osf osfVar : list) {
                    String str6 = osfVar.a;
                    enf l6 = fnf.l();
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
                    fnf.q((fnf) l6.b, i2);
                    int i7 = (int) osfVar.b;
                    l6.c();
                    fnf.m((fnf) l6.b, i7);
                    int i8 = osfVar.c;
                    l6.c();
                    fnf.n((fnf) l6.b, i8);
                    int i9 = (int) (osfVar.d - osfVar.f);
                    l6.c();
                    fnf.o((fnf) l6.b, i9);
                    int i10 = (int) (osfVar.e - osfVar.f);
                    l6.c();
                    fnf.p((fnf) l6.b, i10);
                    arrayList3.add((fnf) l6.a());
                    m = m;
                    i4 = 2;
                }
                zmfVar = m;
                l2.c();
                nnf.p((nnf) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (fpd fpdVar : map.values()) {
                    fpdVar.getClass();
                    pnf l7 = rnf.l();
                    byte b3 = fpdVar.e;
                    l7.c();
                    rnf.p((rnf) l7.b, b3);
                    int i11 = fpdVar.d.get();
                    l7.c();
                    rnf.m((rnf) l7.b, i11);
                    int i12 = (int) (fpdVar.a - fpdVar.c);
                    l7.c();
                    rnf.n((rnf) l7.b, i12);
                    int i13 = (int) (fpdVar.b - fpdVar.c);
                    l7.c();
                    rnf.o((rnf) l7.b, i13);
                    arrayList4.add((rnf) l7.a());
                }
                l2.c();
                nnf.r((nnf) l2.b, arrayList4);
            }
            nnf nnfVar = (nnf) l2.a();
            zmfVar.c();
            bnf.q((bnf) zmfVar.b, nnfVar);
            o0gVar.f.a((bnf) zmfVar.a(), xw7.J3);
            this.e = null;
        }
    }

    @Override // vqb
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = spc.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // zs2
    public final Object b(Class cls) {
        if (!((Set) this.b).contains(kb9.a(cls))) {
            ze8.j(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object b = ((zs2) this.f).b(cls);
        if (!cls.equals(e99.class)) {
            return b;
        }
        return new wo9();
    }

    @Override // zs2
    public final Set c(kb9 kb9Var) {
        if (((Set) this.e).contains(kb9Var)) {
            return ((zs2) this.f).c(kb9Var);
        }
        ze8.j(kb9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // zs2
    public final x79 d(Class cls) {
        return i(kb9.a(cls));
    }

    @Override // vqb
    public final long e(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // vqb
    public final List f(long j) {
        njc njcVar = (njc) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        njcVar.g(j, njcVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        njcVar.i(j, false, njcVar.h, treeMap);
        njcVar.h(j, map, hashMap, njcVar.h, treeMap);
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
                qjc qjcVar = (qjc) hashMap.get(pair.first);
                qjcVar.getClass();
                arrayList2.add(new c73(null, null, null, decodeByteArray, qjcVar.c, 0, qjcVar.e, qjcVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, qjcVar.f, qjcVar.g, false, -16777216, qjcVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            qjc qjcVar2 = (qjc) hashMap.get(entry.getKey());
            qjcVar2.getClass();
            b73 b73Var = (b73) entry.getValue();
            CharSequence charSequence = b73Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (fh3 fh3Var : (fh3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fh3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(fh3Var), spannableStringBuilder.getSpanEnd(fh3Var), (CharSequence) "");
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
            float f = qjcVar2.c;
            int i10 = qjcVar2.d;
            b73Var.e = f;
            b73Var.f = i10;
            b73Var.g = qjcVar2.e;
            b73Var.h = qjcVar2.b;
            b73Var.l = qjcVar2.f;
            float f2 = qjcVar2.i;
            int i11 = qjcVar2.h;
            b73Var.k = f2;
            b73Var.j = i11;
            b73Var.p = qjcVar2.j;
            arrayList2.add(b73Var.a());
        }
        return arrayList2;
    }

    @Override // vqb
    public final int g() {
        return ((long[]) this.c).length;
    }

    @Override // w79
    public final Object get() {
        switch (this.a) {
            case 3:
                return new jf3((Executor) ((w79) this.b).get(), (qn7) ((w79) this.c).get(), (ue3) ((on9) this.d).get(), (w2a) ((w79) this.e).get(), (w2a) ((w79) this.f).get());
            case 8:
                return new xk9((q4c) ((v79) this.b).get(), (lm4) ((kx5) this.c).a, (rs) ((v79) this.d).get(), (zk9) ((v79) this.e).get(), (fna) ((v79) this.f).get());
            default:
                return new cla((dm4) ((kx5) this.b).a, (lm4) ((kx5) this.c).a, (hma) ((v79) this.d).get(), (u74) ((v79) this.e).get(), (a03) ((kx5) this.f).a);
        }
    }

    @Override // p9a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // zs2
    public final d48 h(kb9 kb9Var) {
        if (((Set) this.d).contains(kb9Var)) {
            return ((zs2) this.f).h(kb9Var);
        }
        ze8.j(kb9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // zs2
    public final x79 i(kb9 kb9Var) {
        if (((Set) this.c).contains(kb9Var)) {
            return ((zs2) this.f).i(kb9Var);
        }
        ze8.j(kb9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // zs2
    public final Object j(kb9 kb9Var) {
        if (((Set) this.b).contains(kb9Var)) {
            return ((zs2) this.f).j(kb9Var);
        }
        ze8.j(kb9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    public final byte[] k() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = xad.b;
        BigInteger bigInteger3 = xad.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            cub.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = xad.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            vi6.i("peer pubkey out of range");
            return null;
        }
        byte[] b2 = xad.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = xad.d(b2, bArr2, bArr3);
        byte[] d2 = xad.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        zf4.b("wear-auth: built answer; session " + xad.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[xw7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // p9a
    public final void l(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((y3a) this.f).d;
        a4a a4aVar = (a4a) this.e;
        a4a a4aVar2 = (a4a) this.c;
        a4a a4aVar3 = (a4a) this.d;
        boolean isAttachedToWindow = ((q9a) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : o40.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            a4aVar2.e(false, isAttachedToWindow);
            a4aVar3.e(false, isAttachedToWindow);
            a4aVar.e(true, isAttachedToWindow);
            bm.X3(a4aVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            a4aVar2.e(true, isAttachedToWindow);
            a4aVar3.e(false, isAttachedToWindow);
            a4aVar.e(false, isAttachedToWindow);
            bm.X3(a4aVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            a4aVar3.c(wi6.a0("UpToFileSize", null, 2131743300, bm.j0(B, true, false)), false, true);
            a4aVar2.e(false, isAttachedToWindow);
            a4aVar3.e(true, isAttachedToWindow);
            a4aVar.e(false, isAttachedToWindow);
            bm.X3(a4aVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.c0().c = B;
            saveToGallerySettingsActivity.d0();
        }
    }

    public final l0e m() {
        raf.i((String) this.f, "setActionToken is required before calling build().");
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
        raf.i((String) this.c, "setObject is required before calling build().");
        raf.i((String) this.d, "setObject is required before calling build().");
        return new l0e("AssistAction", (String) this.c, (String) this.d, null, new qud(), (String) this.e, (Bundle) this.b);
    }

    @Override // p9a
    public final int m0() {
        return 0;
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

    public final d48 o(Class cls) {
        return h(kb9.a(cls));
    }

    public final void p(dw2 dw2Var) {
        k9a k9aVar = (k9a) this.b;
        f75 f75Var = new f75(this, dw2Var);
        k9aVar.getClass();
        raf.e("getMapAsync() must be called on the main thread");
        gt2 gt2Var = (gt2) k9aVar.b;
        on9 on9Var = (on9) gt2Var.a;
        if (on9Var != null) {
            on9Var.C(f75Var);
        } else {
            ((ArrayList) gt2Var.h).add(f75Var);
        }
    }

    public final boolean r() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        dm4 dm4Var = (dm4) this.c;
        dm4Var.a();
        Context context = dm4Var.a;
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

    public final zrb s(int i) {
        zrb zrbVar;
        HashMap hashMap = (HashMap) this.c;
        zrb zrbVar2 = (zrb) hashMap.get(Integer.valueOf(i));
        if (zrbVar2 != null) {
            return zrbVar2;
        }
        final vj2 vj2Var = (vj2) this.e;
        vj2Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        zrbVar = new ze3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(e77.class), b);
                    } else {
                        if (i != 4) {
                            vi6.i(nu9.k(i, "Unrecognized contentType: "));
                            return null;
                        }
                        zrbVar = new zrb() { // from class: ye3
                            @Override // zrb
                            public final Object get() {
                                byte b5 = b4;
                                vj2 vj2Var2 = vj2Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return bf3.e((Class) obj, vj2Var2);
                                    case 1:
                                        return bf3.e((Class) obj, vj2Var2);
                                    case 2:
                                        return bf3.e((Class) obj, vj2Var2);
                                    default:
                                        return new f79(vj2Var2, (td3) ((ko2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(e77.class);
                    zrbVar = new zrb() { // from class: ye3
                        @Override // zrb
                        public final Object get() {
                            byte b5 = b3;
                            vj2 vj2Var2 = vj2Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return bf3.e((Class) obj, vj2Var2);
                                case 1:
                                    return bf3.e((Class) obj, vj2Var2);
                                case 2:
                                    return bf3.e((Class) obj, vj2Var2);
                                default:
                                    return new f79(vj2Var2, (td3) ((ko2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(e77.class);
                zrbVar = new zrb() { // from class: ye3
                    @Override // zrb
                    public final Object get() {
                        byte b5 = b2;
                        vj2 vj2Var2 = vj2Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return bf3.e((Class) obj, vj2Var2);
                            case 1:
                                return bf3.e((Class) obj, vj2Var2);
                            case 2:
                                return bf3.e((Class) obj, vj2Var2);
                            default:
                                return new f79(vj2Var2, (td3) ((ko2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(e77.class);
            zrbVar = new zrb() { // from class: ye3
                @Override // zrb
                public final Object get() {
                    byte b5 = b;
                    vj2 vj2Var2 = vj2Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return bf3.e((Class) obj, vj2Var2);
                        case 1:
                            return bf3.e((Class) obj, vj2Var2);
                        case 2:
                            return bf3.e((Class) obj, vj2Var2);
                        default:
                            return new f79(vj2Var2, (td3) ((ko2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), zrbVar);
        return zrbVar;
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
        cad cadVar = (cad) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(uf4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f1 = bm.f1();
                    Bitmap H = fu5.H(null, intent.getData(), (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    cadVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            bm.e((String) this.b);
            try {
                try {
                    this.f = new File(uf4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f12 = bm.f1();
                    Bitmap H2 = fu5.H((String) this.b, null, (float) f12.x, (float) f12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        cadVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        zf4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            zf4.g(e3, true);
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
                zf4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void w() {
        k9a k9aVar = (k9a) this.b;
        gt2 gt2Var = (gt2) k9aVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            gt2Var.getClass();
            gt2Var.w(new hld(gt2Var, (byte) 0));
            if (((on9) gt2Var.a) == null) {
                gt2.v(k9aVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void x() {
        gt2 gt2Var = (gt2) ((k9a) this.b).b;
        on9 on9Var = (on9) gt2Var.a;
        if (on9Var == null) {
            while (!((LinkedList) gt2Var.b).isEmpty() && ((hld) ((LinkedList) gt2Var.b).getLast()).a() >= 1) {
                ((LinkedList) gt2Var.b).removeLast();
            }
        } else {
            try {
                mff mffVar = (mff) on9Var.c;
                mffVar.V(mffVar.R(), 5);
            } catch (RemoteException e) {
                hed.g(e);
            }
        }
    }

    public final void y() {
        gt2 gt2Var = (gt2) ((k9a) this.b).b;
        on9 on9Var = (on9) gt2Var.a;
        if (on9Var == null) {
            while (!((LinkedList) gt2Var.b).isEmpty() && ((hld) ((LinkedList) gt2Var.b).getLast()).a() >= 5) {
                ((LinkedList) gt2Var.b).removeLast();
            }
        } else {
            try {
                mff mffVar = (mff) on9Var.c;
                mffVar.V(mffVar.R(), 4);
            } catch (RemoteException e) {
                hed.g(e);
            }
        }
    }

    public final void z() {
        gt2 gt2Var = (gt2) ((k9a) this.b).b;
        gt2Var.getClass();
        gt2Var.w(new hld(gt2Var, (byte) 1));
    }

    @Override // p9a
    public final void A() {
    }

    public /* synthetic */ ko2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ko2(jpe jpeVar, upd updVar, String str) {
        this.a = (byte) 22;
        this.b = jpeVar;
        this.c = updVar;
        this.d = str;
        this.f = new rdd((Object) this, (byte) 14);
    }

    public ko2(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = ps3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ko2(Context context) {
        this(context, new et5(-1, 0, 0));
        this.a = (byte) 18;
    }

    public ko2(Context context, dm4 dm4Var, lm4 lm4Var, eq eqVar, on7 on7Var) {
        this.a = (byte) 4;
        this.b = new ne4(context, ne4.t, xo.g, m65.c);
        this.c = dm4Var;
        this.d = lm4Var;
        this.e = eqVar;
        this.f = on7Var;
    }

    public ko2(Context context, et5 et5Var) {
        this.a = (byte) 18;
        this.b = context;
        this.c = et5Var;
        I();
    }

    public ko2(os2 os2Var, zs2 zs2Var) {
        this.a = (byte) 9;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<ih3> set = os2Var.c;
        Set set2 = os2Var.g;
        for (ih3 ih3Var : set) {
            byte b = ih3Var.c;
            byte b2 = ih3Var.b;
            boolean z = b == 0;
            kb9 kb9Var = ih3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(kb9Var);
                } else {
                    hashSet.add(kb9Var);
                }
            } else if (b == 2) {
                hashSet3.add(kb9Var);
            } else if (b2 == 2) {
                hashSet5.add(kb9Var);
            } else {
                hashSet2.add(kb9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(kb9.a(e99.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = zs2Var;
    }

    public ko2(njc njcVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 14;
        this.b = njcVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        njcVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public ko2(Activity activity, WallpapersListActivity wallpapersListActivity, cad cadVar) {
        this.a = (byte) 15;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = cadVar;
    }

    public /* synthetic */ ko2(byte b, boolean z) {
        this.a = b;
    }

    public ko2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 16;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public ko2(int i) {
        this.a = (byte) 17;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public ko2(y3a y3aVar, q9a q9aVar, a4a a4aVar, a4a a4aVar2, a4a a4aVar3) {
        this.a = (byte) 11;
        this.f = y3aVar;
        this.b = q9aVar;
        this.c = a4aVar;
        this.d = a4aVar2;
        this.e = a4aVar3;
    }

    public ko2(td3 td3Var, gxf gxfVar) {
        this.a = (byte) 2;
        this.b = td3Var;
        this.f = gxfVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
