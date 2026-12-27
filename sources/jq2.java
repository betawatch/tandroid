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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jq2 implements je9, zv5, ie9, bv2, uga, jyb {
    public static final r77 h = new r77(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jq2(int[] iArr, int i, ie8[] ie8VarArr) {
        iq2 iq2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = ie8VarArr;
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
                gr2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new ke8(Color.rgb(r((i9 >> 10) & 31, 5, 8), r((i9 >> 5) & 31, 5, 8), r(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new iq2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (iq2Var = (iq2) priorityQueue.poll()) != null) {
            int i10 = iq2Var.b;
            int i11 = iq2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            jq2 jq2Var = iq2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                dld.b("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = iq2Var.e - iq2Var.d;
            int i13 = iq2Var.g - iq2Var.f;
            int i14 = iq2Var.i - iq2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) jq2Var.b;
            int[] iArr5 = (int[]) jq2Var.c;
            q(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, iq2Var.b + 1);
            q(i15, i11, iq2Var.b, iArr4);
            int i16 = iq2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = iq2Var.b;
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
            iq2 iq2Var2 = new iq2(jq2Var, i11 + 1, iq2Var.b);
            iq2Var.b = i11;
            iq2Var.a();
            priorityQueue.offer(iq2Var2);
            priorityQueue.offer(iq2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            iq2 iq2Var3 = (iq2) it.next();
            jq2 jq2Var2 = iq2Var3.j;
            int[] iArr6 = (int[]) jq2Var2.b;
            int[] iArr7 = (int[]) jq2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = iq2Var3.a; i24 <= iq2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            ke8 ke8Var = new ke8(Color.rgb(r(Math.round(i20 / f), 5, 8), r(Math.round(i22 / f), 5, 8), r(Math.round(i23 / f), 5, 8)), i21);
            if (!H(ke8Var.b())) {
                arrayList.add(ke8Var);
            }
        }
        this.d = arrayList;
    }

    public static void K(jq2 jq2Var, qth qthVar) {
        fth L;
        byte b = qthVar.e;
        if (b == 2 && ((fth) jq2Var.e) != null) {
            jq2Var.M();
        }
        if (b == 2) {
            L = new fth((big) jq2Var.b, (String) jq2Var.d);
            jq2Var.e = L;
        } else {
            L = jq2Var.L();
            jq2Var.e = L;
        }
        g4h.h(L);
        qthVar.d = L.h;
        L.b.add(qthVar);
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

    public final synchronized void A(y6e y6eVar) {
        i4h.q(((AtomicInteger) this.e).getAndDecrement() > 0);
        hs a = ((y6e) this.f).a();
        if (!Objects.equals(y6eVar.b, ((y6e) this.d).b)) {
            String n = vt7.n(y6eVar.b);
            i4h.h(n == null || vt7.i(n), "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(y6eVar.c, ((y6e) this.d).c)) {
            a.t(y6eVar.c);
        }
        int i = y6eVar.a;
        y6e y6eVar2 = (y6e) this.d;
        if (i != y6eVar2.a) {
            a.a = i;
        }
        int i2 = y6eVar.d;
        if (i2 != y6eVar2.d) {
            a.b = i2;
        }
        y6e e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((y6e) this.d).equals((y6e) this.f)) {
            ((a1c) this.c).f(new e34(this, e, (byte) 15));
        }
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
        no8 no8Var = new no8(2, false, false, null);
        no8Var.I = false;
        no8Var.b0 = new qs8((Object) this, (byte) 25);
        wallpapersListActivity.presentFragment(no8Var);
    }

    @Override // jyb
    public final List C(long j) {
        xae xaeVar = (xae) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        xaeVar.g(j, xaeVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        xaeVar.i(j, false, xaeVar.h, treeMap);
        xaeVar.h(j, map, hashMap, xaeVar.h, treeMap);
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
                abe abeVar = (abe) hashMap.get(pair.first);
                abeVar.getClass();
                arrayList2.add(new f93(null, null, null, decodeByteArray, abeVar.c, 0, abeVar.e, abeVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, abeVar.f, abeVar.g, false, -16777216, abeVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            abe abeVar2 = (abe) hashMap.get(entry.getKey());
            abeVar2.getClass();
            e93 e93Var = (e93) entry.getValue();
            CharSequence charSequence = e93Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (uk3 uk3Var : (uk3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), uk3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(uk3Var), spannableStringBuilder.getSpanEnd(uk3Var), (CharSequence) "");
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
            float f = abeVar2.c;
            int i10 = abeVar2.d;
            e93Var.e = f;
            e93Var.f = i10;
            e93Var.g = abeVar2.e;
            e93Var.h = abeVar2.b;
            e93Var.l = abeVar2.f;
            float f2 = abeVar2.i;
            int i11 = abeVar2.h;
            e93Var.k = f2;
            e93Var.j = i11;
            e93Var.p = abeVar2.j;
            arrayList2.add(e93Var.a());
        }
        return arrayList2;
    }

    public final void D(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            vih.a("String array is empty and is ignored by put method.");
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
                vih.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    vih.a(sb2.toString());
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
                vih.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    public final Task E() {
        Task forException;
        int i;
        boolean n = n();
        final byte b = 1;
        if (n && ((lt7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new f68("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((gr4) ((hr4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: tb5
                public final /* synthetic */ jq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    jq2 jq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(jq2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            yq4 yq4Var = (yq4) jq2Var.c;
                            yq4Var.a();
                            nr4 nr4Var = yq4Var.c;
                            String str3 = nr4Var.a;
                            yq4Var.a();
                            hq9 hq9Var = new hq9(lt7.b(yq4Var), nr4Var.b, str3, str, str2);
                            aj4 aj4Var = (aj4) jq2Var.b;
                            knd b4 = lnd.b();
                            b4.c = new ig4[]{pwf.a};
                            b4.a = new x5b(aj4Var, hq9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return aj4Var.e(0, b4.a()).continueWith(executorService, new hg3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(jq2.m(task)) : ((gr4) ((hr4) jq2Var.d)).e().continueWithTask(executorService, new hg3(jq2Var, ((rc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: tb5
                public final /* synthetic */ jq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    jq2 jq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(jq2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            yq4 yq4Var = (yq4) jq2Var.c;
                            yq4Var.a();
                            nr4 nr4Var = yq4Var.c;
                            String str3 = nr4Var.a;
                            yq4Var.a();
                            hq9 hq9Var = new hq9(lt7.b(yq4Var), nr4Var.b, str3, str, str2);
                            aj4 aj4Var = (aj4) jq2Var.b;
                            knd b4 = lnd.b();
                            b4.c = new ig4[]{pwf.a};
                            b4.a = new x5b(aj4Var, hq9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return aj4Var.e(0, b4.a()).continueWith(executorService, new hg3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(jq2.m(task)) : ((gr4) ((hr4) jq2Var.d)).e().continueWithTask(executorService, new hg3(jq2Var, ((rc0) task.getResult()).a));
                    }
                }
            });
        }
        dr drVar = (dr) this.e;
        String b3 = lt7.b((yq4) drVar.a);
        Bundle bundle = new Bundle();
        try {
            drVar.k(b3, bundle, n);
            p7a p7aVar = (p7a) drVar.c;
            dv3 dv3Var = dv3.d;
            ssh sshVar = p7aVar.c;
            if (sshVar.b() < 12000000) {
                forException = sshVar.a() != 0 ? p7aVar.d(bundle).continueWithTask(dv3Var, new l8b(p7aVar, bundle, (byte) 29)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                bsh t = bsh.t(p7aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new wmh(i, 1, bundle, (byte) 1)).continueWith(dv3Var, q7f.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new oc(b), new ar4(drVar));
    }

    public final void F() {
        qg3 qg3Var = (qg3) this.b;
        synchronized (qg3Var) {
            qg3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return b(yh9.a(cls));
    }

    public final boolean H(float[] fArr) {
        ie8[] ie8VarArr = (ie8[]) this.e;
        if (ie8VarArr != null && ie8VarArr.length > 0) {
            for (ie8 ie8Var : ie8VarArr) {
                ie8Var.getClass();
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
        uag uagVar;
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
        my5 my5Var = (my5) this.c;
        int i2 = my5Var.b;
        if (i2 == 0 || (i = my5Var.c) == 0) {
            uagVar = new uag(context, 0, 0, this);
            this.e = uagVar;
        } else {
            uagVar = new uag(context, i2, i, this);
            this.e = uagVar;
        }
        Uri uri2 = (Uri) this.d;
        g4h.h(uri2);
        uagVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void J() {
        uag uagVar = (uag) this.e;
        if (uagVar != null) {
            uagVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final fth L() {
        if (((fth) this.e) == null) {
            fth fthVar = new fth((big) this.b, (String) this.d);
            this.e = fthVar;
            fthVar.b(1);
        }
        return (fth) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void M() {
        int i;
        qfh qfhVar;
        int i2;
        long j;
        fth fthVar = (fth) this.e;
        if (fthVar != null) {
            Map map = fthVar.e;
            List<flh> list = fthVar.d;
            List<thf> list2 = fthVar.c;
            List<qth> list3 = fthVar.b;
            lg1 lg1Var = fthVar.j;
            if (lg1Var != null) {
                lg1Var.l = null;
                fthVar.j = null;
            }
            long j2 = fthVar.i;
            qfh m = sfh.m();
            m.c();
            sfh.t((sfh) m.b, j2);
            String str = fthVar.l;
            if (str != null) {
                m.c();
                sfh.y((sfh) m.b, str);
            }
            String str2 = fthVar.m;
            if (str2 != null) {
                m.c();
                sfh.u((sfh) m.b, str2);
            }
            zeh l = cfh.l();
            String str3 = fth.o;
            l.c();
            cfh.n((cfh) l.b, str3);
            String str4 = fthVar.g;
            l.c();
            cfh.m((cfh) l.b, str4);
            cfh cfhVar = (cfh) l.a();
            m.c();
            sfh.r((sfh) m.b, cfhVar);
            i13 i13Var = fthVar.a;
            dgh l2 = fgh.l();
            Object zza = i13Var.zza();
            if (zza != null) {
                zhh l3 = aih.l();
                l3.c();
                aih.m((aih) l3.b, (String) zza);
                aih aihVar = (aih) l3.a();
                l2.c();
                fgh.m((fgh) l2.b, aihVar);
            }
            String str5 = fthVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    lr6 lr6Var = fth.n;
                    Log.w(lr6Var.a, lr6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                fgh.n((fgh) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (qth qthVar : list3) {
                    qthVar.getClass();
                    zfh l4 = bgh.l();
                    byte b = qthVar.e;
                    l4.c();
                    bgh.p((bgh) l4.b, b);
                    int i3 = (int) (qthVar.b - qthVar.d);
                    l4.c();
                    bgh.m((bgh) l4.b, i3);
                    Integer num = qthVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        bgh.n((bgh) l4.b, intValue);
                    }
                    Boolean bool = qthVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        bgh.o((bgh) l4.b, booleanValue);
                    }
                    arrayList.add((bgh) l4.a());
                }
                l2.c();
                fgh.o((fgh) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (thf thfVar : list2) {
                    thfVar.getClass();
                    mgh l5 = ogh.l();
                    int i5 = (int) (thfVar.b - thfVar.c);
                    l5.c();
                    ogh.m((ogh) l5.b, i5);
                    byte b2 = thfVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    ogh.n((ogh) l5.b, i6);
                    arrayList2.add((ogh) l5.a());
                }
                i = 1;
                l2.c();
                fgh.q((fgh) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                qfhVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (flh flhVar : list) {
                    String str6 = flhVar.a;
                    vfh l6 = xfh.l();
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
                    xfh.q((xfh) l6.b, i2);
                    int i7 = (int) flhVar.b;
                    l6.c();
                    xfh.m((xfh) l6.b, i7);
                    int i8 = flhVar.c;
                    l6.c();
                    xfh.n((xfh) l6.b, i8);
                    int i9 = (int) (flhVar.d - flhVar.f);
                    l6.c();
                    xfh.o((xfh) l6.b, i9);
                    int i10 = (int) (flhVar.e - flhVar.f);
                    l6.c();
                    xfh.p((xfh) l6.b, i10);
                    arrayList3.add((xfh) l6.a());
                    m = m;
                    i4 = 2;
                }
                qfhVar = m;
                l2.c();
                fgh.p((fgh) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (eif eifVar : map.values()) {
                    eifVar.getClass();
                    hgh l7 = jgh.l();
                    byte b3 = eifVar.e;
                    l7.c();
                    jgh.p((jgh) l7.b, b3);
                    int i11 = eifVar.d.get();
                    l7.c();
                    jgh.m((jgh) l7.b, i11);
                    int i12 = (int) (eifVar.a - eifVar.c);
                    l7.c();
                    jgh.n((jgh) l7.b, i12);
                    int i13 = (int) (eifVar.b - eifVar.c);
                    l7.c();
                    jgh.o((jgh) l7.b, i13);
                    arrayList4.add((jgh) l7.a());
                }
                l2.c();
                fgh.r((fgh) l2.b, arrayList4);
            }
            fgh fghVar = (fgh) l2.a();
            qfhVar.c();
            sfh.q((sfh) qfhVar.b, fghVar);
            fthVar.f.a((sfh) qfhVar.a(), e38.J3);
            this.e = null;
        }
    }

    @Override // jyb
    public final int Q() {
        return ((long[]) this.c).length;
    }

    @Override // bv2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(yh9.a(cls))) {
            jv9.b(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((bv2) this.f).a(cls);
        if (!cls.equals(rf9.class)) {
            return a;
        }
        return new kv9();
    }

    @Override // bv2
    public final Set b(yh9 yh9Var) {
        if (((Set) this.e).contains(yh9Var)) {
            return ((bv2) this.f).b(yh9Var);
        }
        jv9.b(yh9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // bv2
    public final ke9 c(Class cls) {
        return f(yh9.a(cls));
    }

    @Override // jyb
    public final int d(long j) {
        long[] jArr = (long[]) this.c;
        int b = ghe.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // bv2
    public final ma8 e(yh9 yh9Var) {
        if (((Set) this.d).contains(yh9Var)) {
            return ((bv2) this.f).e(yh9Var);
        }
        jv9.b(yh9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // bv2
    public final ke9 f(yh9 yh9Var) {
        if (((Set) this.c).contains(yh9Var)) {
            return ((bv2) this.f).f(yh9Var);
        }
        jv9.b(yh9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // bv2
    public final Object g(yh9 yh9Var) {
        if (((Set) this.b).contains(yh9Var)) {
            return ((bv2) this.f).g(yh9Var);
        }
        jv9.b(yh9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // je9
    public final Object get() {
        switch (this.a) {
            case 4:
                return new ei3((Executor) ((je9) this.b).get(), (nt7) ((je9) this.c).get(), (t63) ((sh8) this.d).get(), (w9a) ((je9) this.e).get(), (w9a) ((je9) this.f).get());
            case 11:
                return new kr9((rvd) ((ie9) this.b).get(), (hr4) ((zo4) this.c).b, (rt) ((ie9) this.d).get(), (mr9) ((ie9) this.e).get(), (nua) ((ie9) this.f).get());
            default:
                return new msa((yq4) ((zo4) this.b).b, (hr4) ((zo4) this.c).b, (rta) ((ie9) this.d).get(), (tb4) ((ie9) this.e).get(), (c23) ((zo4) this.f).b);
        }
    }

    @Override // uga
    public final CharSequence getContentDescription() {
        return null;
    }

    public final byte[] h() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = s3f.b;
        BigInteger bigInteger3 = s3f.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            dld.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = s3f.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            po6.j("peer pubkey out of range");
            return null;
        }
        byte[] b2 = s3f.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = s3f.d(b2, bArr2, bArr3);
        byte[] d2 = s3f.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        mk4.b("wear-auth: built answer; session " + s3f.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[e38.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    @Override // uga
    public final int h0() {
        return 0;
    }

    public final dtf i() {
        g4h.i((String) this.f, "setActionToken is required before calling build().");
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
        g4h.i((String) this.c, "setObject is required before calling build().");
        g4h.i((String) this.d, "setObject is required before calling build().");
        return new dtf("AssistAction", (String) this.c, (String) this.d, null, new lnf(), (String) this.e, (Bundle) this.b);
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

    public final ma8 k(Class cls) {
        return e(yh9.a(cls));
    }

    public final void l(gy2 gy2Var) {
        pga pgaVar = (pga) this.b;
        oc5 oc5Var = new oc5(this, gy2Var);
        pgaVar.getClass();
        g4h.e("getMapAsync() must be called on the main thread");
        iv2 iv2Var = (iv2) pgaVar.b;
        sh8 sh8Var = (sh8) iv2Var.a;
        if (sh8Var != null) {
            sh8Var.O(oc5Var);
        } else {
            ((ArrayList) iv2Var.h).add(oc5Var);
        }
    }

    public final boolean n() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        yq4 yq4Var = (yq4) this.c;
        yq4Var.a();
        Context context = yq4Var.a;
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

    @Override // uga
    public final void o(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((zaa) this.f).d;
        bba bbaVar = (bba) this.e;
        bba bbaVar2 = (bba) this.c;
        bba bbaVar3 = (bba) this.d;
        boolean isAttachedToWindow = ((vga) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : w50.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            bbaVar2.e(false, isAttachedToWindow);
            bbaVar3.e(false, isAttachedToWindow);
            bbaVar.e(true, isAttachedToWindow);
            an.Y3(bbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            bbaVar2.e(true, isAttachedToWindow);
            bbaVar3.e(false, isAttachedToWindow);
            bbaVar.e(false, isAttachedToWindow);
            an.Y3(bbaVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            bbaVar3.c(qo6.a0("UpToFileSize", null, 2131743272, an.j0(B, true, false)), false, true);
            bbaVar2.e(false, isAttachedToWindow);
            bbaVar3.e(true, isAttachedToWindow);
            bbaVar.e(false, isAttachedToWindow);
            an.Y3(bbaVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.k0().c = B;
            saveToGallerySettingsActivity.l0();
        }
    }

    public final ozb p(int i) {
        ozb ozbVar;
        HashMap hashMap = (HashMap) this.c;
        ozb ozbVar2 = (ozb) hashMap.get(Integer.valueOf(i));
        if (ozbVar2 != null) {
            return ozbVar2;
        }
        final sa7 sa7Var = (sa7) this.e;
        sa7Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        ozbVar = new th3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(wc7.class), b);
                    } else {
                        if (i != 4) {
                            po6.j(ayb.i(i, "Unrecognized contentType: "));
                            return null;
                        }
                        ozbVar = new ozb() { // from class: sh3
                            @Override // ozb
                            public final Object get() {
                                byte b5 = b4;
                                sa7 sa7Var2 = sa7Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return vh3.e((Class) obj, sa7Var2);
                                    case 1:
                                        return vh3.e((Class) obj, sa7Var2);
                                    case 2:
                                        return vh3.e((Class) obj, sa7Var2);
                                    default:
                                        return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(wc7.class);
                    ozbVar = new ozb() { // from class: sh3
                        @Override // ozb
                        public final Object get() {
                            byte b5 = b3;
                            sa7 sa7Var2 = sa7Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return vh3.e((Class) obj, sa7Var2);
                                case 1:
                                    return vh3.e((Class) obj, sa7Var2);
                                case 2:
                                    return vh3.e((Class) obj, sa7Var2);
                                default:
                                    return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(wc7.class);
                ozbVar = new ozb() { // from class: sh3
                    @Override // ozb
                    public final Object get() {
                        byte b5 = b2;
                        sa7 sa7Var2 = sa7Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return vh3.e((Class) obj, sa7Var2);
                            case 1:
                                return vh3.e((Class) obj, sa7Var2);
                            case 2:
                                return vh3.e((Class) obj, sa7Var2);
                            default:
                                return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(wc7.class);
            ozbVar = new ozb() { // from class: sh3
                @Override // ozb
                public final Object get() {
                    byte b5 = b;
                    sa7 sa7Var2 = sa7Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return vh3.e((Class) obj, sa7Var2);
                        case 1:
                            return vh3.e((Class) obj, sa7Var2);
                        case 2:
                            return vh3.e((Class) obj, sa7Var2);
                        default:
                            return new rd9(sa7Var2, (qg3) ((jq2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), ozbVar);
        return ozbVar;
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
        z2f z2fVar = (z2f) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(hk4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f1 = an.f1();
                    Bitmap H = nz5.H(null, intent.getData(), (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    z2fVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            }
            an.e((String) this.b);
            try {
                try {
                    this.f = new File(hk4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f12 = an.f1();
                    Bitmap H2 = nz5.H((String) this.b, null, (float) f12.x, (float) f12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        z2fVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        mk4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            mk4.g(e3, true);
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
                mk4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void t() {
        pga pgaVar = (pga) this.b;
        iv2 iv2Var = (iv2) pgaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            iv2Var.getClass();
            iv2Var.v(new def(iv2Var, (byte) 0));
            if (((sh8) iv2Var.a) == null) {
                iv2.t(pgaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // jyb
    public final long u(int i) {
        return ((long[]) this.c)[i];
    }

    public final void v() {
        iv2 iv2Var = (iv2) ((pga) this.b).b;
        sh8 sh8Var = (sh8) iv2Var.a;
        if (sh8Var == null) {
            while (!((LinkedList) iv2Var.b).isEmpty() && ((def) ((LinkedList) iv2Var.b).getLast()).a() >= 1) {
                ((LinkedList) iv2Var.b).removeLast();
            }
        } else {
            try {
                e8h e8hVar = (e8h) sh8Var.c;
                e8hVar.V(e8hVar.R(), 5);
            } catch (RemoteException e) {
                yaf.j(e);
            }
        }
    }

    public final void w() {
        if (!((rj3) this.f).x) {
            ((fke) this.d).f(new kj3((rj3) this.f, (byte) 3), true);
        } else {
            ((Executor) this.b).execute(new bg3(this.c, (byte) 4));
            je3.c();
        }
    }

    public final void y() {
        iv2 iv2Var = (iv2) ((pga) this.b).b;
        sh8 sh8Var = (sh8) iv2Var.a;
        if (sh8Var == null) {
            while (!((LinkedList) iv2Var.b).isEmpty() && ((def) ((LinkedList) iv2Var.b).getLast()).a() >= 5) {
                ((LinkedList) iv2Var.b).removeLast();
            }
        } else {
            try {
                e8h e8hVar = (e8h) sh8Var.c;
                e8hVar.V(e8hVar.R(), 4);
            } catch (RemoteException e) {
                yaf.j(e);
            }
        }
    }

    public final void z() {
        iv2 iv2Var = (iv2) ((pga) this.b).b;
        iv2Var.getClass();
        iv2Var.v(new def(iv2Var, (byte) 1));
    }

    @Override // uga
    public final void x() {
    }

    public /* synthetic */ jq2(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ jq2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public jq2(big bigVar, rif rifVar, String str) {
        this.a = (byte) 25;
        this.b = bigVar;
        this.c = rifVar;
        this.d = str;
        this.f = new tee((Object) this, (byte) 16);
    }

    public jq2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = cw3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jq2(Context context) {
        this(context, new my5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public jq2(Context context, yq4 yq4Var, hr4 hr4Var, dr drVar, lt7 lt7Var) {
        this.a = (byte) 7;
        this.b = new aj4(context, aj4.t, wp.g, ub5.c);
        this.c = yq4Var;
        this.d = hr4Var;
        this.e = drVar;
        this.f = lt7Var;
    }

    public jq2(Context context, my5 my5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = my5Var;
        J();
    }

    public jq2(qu2 qu2Var, bv2 bv2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<xk3> set = qu2Var.c;
        Set set2 = qu2Var.g;
        for (xk3 xk3Var : set) {
            byte b = xk3Var.c;
            byte b2 = xk3Var.b;
            boolean z = b == 0;
            yh9 yh9Var = xk3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(yh9Var);
                } else {
                    hashSet.add(yh9Var);
                }
            } else if (b == 2) {
                hashSet3.add(yh9Var);
            } else if (b2 == 2) {
                hashSet5.add(yh9Var);
            } else {
                hashSet2.add(yh9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(yh9.a(rf9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = bv2Var;
    }

    public jq2(xae xaeVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = xaeVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        xaeVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public jq2(vv2 vv2Var, el6 el6Var, a1c a1cVar, y6e y6eVar) {
        this.a = (byte) 6;
        this.b = el6Var;
        this.c = a1cVar;
        this.d = y6eVar;
        this.f = y6eVar;
        this.e = new AtomicInteger();
    }

    public jq2(Activity activity, WallpapersListActivity wallpapersListActivity, z2f z2fVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = z2fVar;
    }

    public /* synthetic */ jq2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public jq2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public jq2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public jq2(qg3 qg3Var, ceh cehVar) {
        this.a = (byte) 3;
        this.b = qg3Var;
        this.f = cehVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
