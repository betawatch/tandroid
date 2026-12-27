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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iq2 implements jd9, xv5, id9, av2, vfa, dxb {
    public static final d77 h = new d77(4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public iq2(int[] iArr, int i, id8[] id8VarArr) {
        hq2 hq2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = id8VarArr;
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
                fr2.j(rgb, fArr);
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
                ((ArrayList) this.d).add(new kd8(Color.rgb(r((i9 >> 10) & 31, 5, 8), r((i9 >> 5) & 31, 5, 8), r(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new hq2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (hq2Var = (hq2) priorityQueue.poll()) != null) {
            int i10 = hq2Var.b;
            int i11 = hq2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            iq2 iq2Var = hq2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                ujd.b("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = hq2Var.e - hq2Var.d;
            int i13 = hq2Var.g - hq2Var.f;
            int i14 = hq2Var.i - hq2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) iq2Var.b;
            int[] iArr5 = (int[]) iq2Var.c;
            q(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, hq2Var.b + 1);
            q(i15, i11, hq2Var.b, iArr4);
            int i16 = hq2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = hq2Var.b;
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
            hq2 hq2Var2 = new hq2(iq2Var, i11 + 1, hq2Var.b);
            hq2Var.b = i11;
            hq2Var.a();
            priorityQueue.offer(hq2Var2);
            priorityQueue.offer(hq2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            hq2 hq2Var3 = (hq2) it.next();
            iq2 iq2Var2 = hq2Var3.j;
            int[] iArr6 = (int[]) iq2Var2.b;
            int[] iArr7 = (int[]) iq2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = hq2Var3.a; i24 <= hq2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            kd8 kd8Var = new kd8(Color.rgb(r(Math.round(i20 / f), 5, 8), r(Math.round(i22 / f), 5, 8), r(Math.round(i23 / f), 5, 8)), i21);
            if (!H(kd8Var.b())) {
                arrayList.add(kd8Var);
            }
        }
        this.d = arrayList;
    }

    public static void K(iq2 iq2Var, bsh bshVar) {
        qrh L;
        byte b = bshVar.e;
        if (b == 2 && ((qrh) iq2Var.e) != null) {
            iq2Var.M();
        }
        if (b == 2) {
            L = new qrh((mgg) iq2Var.b, (String) iq2Var.d);
            iq2Var.e = L;
        } else {
            L = iq2Var.L();
            iq2Var.e = L;
        }
        t2h.h(L);
        bshVar.d = L.h;
        L.b.add(bshVar);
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

    public final synchronized void A(m5e m5eVar) {
        v2h.q(((AtomicInteger) this.e).getAndDecrement() > 0);
        hs a = ((m5e) this.f).a();
        if (!Objects.equals(m5eVar.b, ((m5e) this.d).b)) {
            String n = ht7.n(m5eVar.b);
            v2h.h(n == null || ht7.i(n), "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(m5eVar.c, ((m5e) this.d).c)) {
            a.t(m5eVar.c);
        }
        int i = m5eVar.a;
        m5e m5eVar2 = (m5e) this.d;
        if (i != m5eVar2.a) {
            a.a = i;
        }
        int i2 = m5eVar.d;
        if (i2 != m5eVar2.d) {
            a.b = i2;
        }
        m5e e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((m5e) this.d).equals((m5e) this.f)) {
            ((tzb) this.c).f(new d34(this, e, (byte) 15));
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
        nn8 nn8Var = new nn8(2, false, false, null);
        nn8Var.I = false;
        nn8Var.b0 = new qr8((Object) this, (byte) 25);
        wallpapersListActivity.presentFragment(nn8Var);
    }

    @Override // dxb
    public final List C(long j) {
        l9e l9eVar = (l9e) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        l9eVar.g(j, l9eVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        l9eVar.i(j, false, l9eVar.h, treeMap);
        l9eVar.h(j, map, hashMap, l9eVar.h, treeMap);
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
                o9e o9eVar = (o9e) hashMap.get(pair.first);
                o9eVar.getClass();
                arrayList2.add(new e93(null, null, null, decodeByteArray, o9eVar.c, 0, o9eVar.e, o9eVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, o9eVar.f, o9eVar.g, false, -16777216, o9eVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            o9e o9eVar2 = (o9e) hashMap.get(entry.getKey());
            o9eVar2.getClass();
            d93 d93Var = (d93) entry.getValue();
            CharSequence charSequence = d93Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (tk3 tk3Var : (tk3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), tk3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(tk3Var), spannableStringBuilder.getSpanEnd(tk3Var), (CharSequence) "");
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
            float f = o9eVar2.c;
            int i10 = o9eVar2.d;
            d93Var.e = f;
            d93Var.f = i10;
            d93Var.g = o9eVar2.e;
            d93Var.h = o9eVar2.b;
            d93Var.l = o9eVar2.f;
            float f2 = o9eVar2.i;
            int i11 = o9eVar2.h;
            d93Var.k = f2;
            d93Var.j = i11;
            d93Var.p = o9eVar2.j;
            arrayList2.add(d93Var.a());
        }
        return arrayList2;
    }

    public final void D(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            hhh.a("String array is empty and is ignored by put method.");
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
                hhh.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    hhh.a(sb2.toString());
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
                hhh.a("Input Array of elements is too big, cutting off.");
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
        if (n && ((xs7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new r58("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((fr4) ((gr4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: sb5
                public final /* synthetic */ iq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    iq2 iq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(iq2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            xq4 xq4Var = (xq4) iq2Var.c;
                            xq4Var.a();
                            mr4 mr4Var = xq4Var.c;
                            String str3 = mr4Var.a;
                            xq4Var.a();
                            ip9 ip9Var = new ip9(xs7.b(xq4Var), mr4Var.b, str3, str, str2);
                            zi4 zi4Var = (zi4) iq2Var.b;
                            bmd b4 = cmd.b();
                            b4.c = new hg4[]{evf.a};
                            b4.a = new y4b(zi4Var, ip9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return zi4Var.e(0, b4.a()).continueWith(executorService, new gg3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(iq2.m(task)) : ((fr4) ((gr4) iq2Var.d)).e().continueWithTask(executorService, new gg3(iq2Var, ((rc0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: sb5
                public final /* synthetic */ iq2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    iq2 iq2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(iq2.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            xq4 xq4Var = (xq4) iq2Var.c;
                            xq4Var.a();
                            mr4 mr4Var = xq4Var.c;
                            String str3 = mr4Var.a;
                            xq4Var.a();
                            ip9 ip9Var = new ip9(xs7.b(xq4Var), mr4Var.b, str3, str, str2);
                            zi4 zi4Var = (zi4) iq2Var.b;
                            bmd b4 = cmd.b();
                            b4.c = new hg4[]{evf.a};
                            b4.a = new y4b(zi4Var, ip9Var, (byte) 20);
                            b4.d = (char) 39001;
                            return zi4Var.e(0, b4.a()).continueWith(executorService, new gg3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(iq2.m(task)) : ((fr4) ((gr4) iq2Var.d)).e().continueWithTask(executorService, new gg3(iq2Var, ((rc0) task.getResult()).a));
                    }
                }
            });
        }
        dr drVar = (dr) this.e;
        String b3 = xs7.b((xq4) drVar.a);
        Bundle bundle = new Bundle();
        try {
            drVar.k(b3, bundle, n);
            q6a q6aVar = (q6a) drVar.c;
            cv3 cv3Var = cv3.d;
            drh drhVar = q6aVar.c;
            if (drhVar.b() < 12000000) {
                forException = drhVar.a() != 0 ? q6aVar.d(bundle).continueWithTask(cv3Var, new m7b(q6aVar, bundle, (byte) 29)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                mqh t = mqh.t(q6aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new hlh(i, 1, bundle, (byte) 1)).continueWith(cv3Var, b6f.b);
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new oc(b), new zq4(drVar));
    }

    public final void F() {
        pg3 pg3Var = (pg3) this.b;
        synchronized (pg3Var) {
            pg3Var.d = true;
        }
    }

    public final Set G(Class cls) {
        return b(zg9.a(cls));
    }

    public final boolean H(float[] fArr) {
        id8[] id8VarArr = (id8[]) this.e;
        if (id8VarArr != null && id8VarArr.length > 0) {
            for (id8 id8Var : id8VarArr) {
                id8Var.getClass();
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
        g9g g9gVar;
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
        ky5 ky5Var = (ky5) this.c;
        int i2 = ky5Var.b;
        if (i2 == 0 || (i = ky5Var.c) == 0) {
            g9gVar = new g9g(context, 0, 0, this);
            this.e = g9gVar;
        } else {
            g9gVar = new g9g(context, i2, i, this);
            this.e = g9gVar;
        }
        Uri uri2 = (Uri) this.d;
        t2h.h(uri2);
        g9gVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void J() {
        g9g g9gVar = (g9g) this.e;
        if (g9gVar != null) {
            g9gVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    public final qrh L() {
        if (((qrh) this.e) == null) {
            qrh qrhVar = new qrh((mgg) this.b, (String) this.d);
            this.e = qrhVar;
            qrhVar.b(1);
        }
        return (qrh) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void M() {
        int i;
        beh behVar;
        int i2;
        long j;
        qrh qrhVar = (qrh) this.e;
        if (qrhVar != null) {
            Map map = qrhVar.e;
            List<qjh> list = qrhVar.d;
            List<egf> list2 = qrhVar.c;
            List<bsh> list3 = qrhVar.b;
            kg1 kg1Var = qrhVar.j;
            if (kg1Var != null) {
                kg1Var.l = null;
                qrhVar.j = null;
            }
            long j2 = qrhVar.i;
            beh m = deh.m();
            m.c();
            deh.t((deh) m.b, j2);
            String str = qrhVar.l;
            if (str != null) {
                m.c();
                deh.y((deh) m.b, str);
            }
            String str2 = qrhVar.m;
            if (str2 != null) {
                m.c();
                deh.u((deh) m.b, str2);
            }
            kdh l = ndh.l();
            String str3 = qrh.o;
            l.c();
            ndh.n((ndh) l.b, str3);
            String str4 = qrhVar.g;
            l.c();
            ndh.m((ndh) l.b, str4);
            ndh ndhVar = (ndh) l.a();
            m.c();
            deh.r((deh) m.b, ndhVar);
            h13 h13Var = qrhVar.a;
            oeh l2 = qeh.l();
            Object zza = h13Var.zza();
            if (zza != null) {
                kgh l3 = mgh.l();
                l3.c();
                mgh.m((mgh) l3.b, (String) zza);
                mgh mghVar = (mgh) l3.a();
                l2.c();
                qeh.m((qeh) l2.b, mghVar);
            }
            String str5 = qrhVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    jr6 jr6Var = qrh.n;
                    Log.w(jr6Var.a, jr6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                qeh.n((qeh) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (bsh bshVar : list3) {
                    bshVar.getClass();
                    keh l4 = meh.l();
                    byte b = bshVar.e;
                    l4.c();
                    meh.p((meh) l4.b, b);
                    int i3 = (int) (bshVar.b - bshVar.d);
                    l4.c();
                    meh.m((meh) l4.b, i3);
                    Integer num = bshVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        meh.n((meh) l4.b, intValue);
                    }
                    Boolean bool = bshVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        meh.o((meh) l4.b, booleanValue);
                    }
                    arrayList.add((meh) l4.a());
                }
                l2.c();
                qeh.o((qeh) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (egf egfVar : list2) {
                    egfVar.getClass();
                    xeh l5 = zeh.l();
                    int i5 = (int) (egfVar.b - egfVar.c);
                    l5.c();
                    zeh.m((zeh) l5.b, i5);
                    byte b2 = egfVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    zeh.n((zeh) l5.b, i6);
                    arrayList2.add((zeh) l5.a());
                }
                i = 1;
                l2.c();
                qeh.q((qeh) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                behVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (qjh qjhVar : list) {
                    String str6 = qjhVar.a;
                    geh l6 = ieh.l();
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
                    ieh.q((ieh) l6.b, i2);
                    int i7 = (int) qjhVar.b;
                    l6.c();
                    ieh.m((ieh) l6.b, i7);
                    int i8 = qjhVar.c;
                    l6.c();
                    ieh.n((ieh) l6.b, i8);
                    int i9 = (int) (qjhVar.d - qjhVar.f);
                    l6.c();
                    ieh.o((ieh) l6.b, i9);
                    int i10 = (int) (qjhVar.e - qjhVar.f);
                    l6.c();
                    ieh.p((ieh) l6.b, i10);
                    arrayList3.add((ieh) l6.a());
                    m = m;
                    i4 = 2;
                }
                behVar = m;
                l2.c();
                qeh.p((qeh) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (pgf pgfVar : map.values()) {
                    pgfVar.getClass();
                    seh l7 = ueh.l();
                    byte b3 = pgfVar.e;
                    l7.c();
                    ueh.p((ueh) l7.b, b3);
                    int i11 = pgfVar.d.get();
                    l7.c();
                    ueh.m((ueh) l7.b, i11);
                    int i12 = (int) (pgfVar.a - pgfVar.c);
                    l7.c();
                    ueh.n((ueh) l7.b, i12);
                    int i13 = (int) (pgfVar.b - pgfVar.c);
                    l7.c();
                    ueh.o((ueh) l7.b, i13);
                    arrayList4.add((ueh) l7.a());
                }
                l2.c();
                qeh.r((qeh) l2.b, arrayList4);
            }
            qeh qehVar = (qeh) l2.a();
            behVar.c();
            deh.q((deh) behVar.b, qehVar);
            qrhVar.f.a((deh) behVar.a(), q28.J3);
            this.e = null;
        }
    }

    @Override // dxb
    public final int Q() {
        return ((long[]) this.c).length;
    }

    @Override // av2
    public final Object a(Class cls) {
        if (!((Set) this.b).contains(zg9.a(cls))) {
            ku9.b(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object a = ((av2) this.f).a(cls);
        if (!cls.equals(re9.class)) {
            return a;
        }
        return new lu9();
    }

    @Override // av2
    public final Set b(zg9 zg9Var) {
        if (((Set) this.e).contains(zg9Var)) {
            return ((av2) this.f).b(zg9Var);
        }
        ku9.b(zg9Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // av2
    public final kd9 c(Class cls) {
        return f(zg9.a(cls));
    }

    @Override // dxb
    public final int d(long j) {
        long[] jArr = (long[]) this.c;
        int b = ufe.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // av2
    public final o98 e(zg9 zg9Var) {
        if (((Set) this.d).contains(zg9Var)) {
            return ((av2) this.f).e(zg9Var);
        }
        ku9.b(zg9Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // av2
    public final kd9 f(zg9 zg9Var) {
        if (((Set) this.c).contains(zg9Var)) {
            return ((av2) this.f).f(zg9Var);
        }
        ku9.b(zg9Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // av2
    public final Object g(zg9 zg9Var) {
        if (((Set) this.b).contains(zg9Var)) {
            return ((av2) this.f).g(zg9Var);
        }
        ku9.b(zg9Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // vfa
    public final int g0() {
        return 0;
    }

    @Override // jd9
    public final Object get() {
        switch (this.a) {
            case 4:
                return new di3((Executor) ((jd9) this.b).get(), (zs7) ((jd9) this.c).get(), (s63) ((sg8) this.d).get(), (x8a) ((jd9) this.e).get(), (x8a) ((jd9) this.f).get());
            case 11:
                return new lq9((eud) ((id9) this.b).get(), (gr4) ((yo4) this.c).b, (rt) ((id9) this.d).get(), (nq9) ((id9) this.e).get(), (nta) ((id9) this.f).get());
            default:
                return new nra((xq4) ((yo4) this.b).b, (gr4) ((yo4) this.c).b, (rsa) ((id9) this.d).get(), (sb4) ((id9) this.e).get(), (b23) ((yo4) this.f).b);
        }
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        return null;
    }

    public final byte[] h() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = d2f.b;
        BigInteger bigInteger3 = d2f.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            ujd.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = d2f.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            no6.j("peer pubkey out of range");
            return null;
        }
        byte[] b2 = d2f.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = d2f.d(b2, bArr2, bArr3);
        byte[] d2 = d2f.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        lk4.b("wear-auth: built answer; session " + d2f.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[q28.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    public final orf i() {
        t2h.i((String) this.f, "setActionToken is required before calling build().");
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
        t2h.i((String) this.c, "setObject is required before calling build().");
        t2h.i((String) this.d, "setObject is required before calling build().");
        return new orf("AssistAction", (String) this.c, (String) this.d, null, new wlf(), (String) this.e, (Bundle) this.b);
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

    public final o98 k(Class cls) {
        return e(zg9.a(cls));
    }

    public final void l(fy2 fy2Var) {
        qfa qfaVar = (qfa) this.b;
        nc5 nc5Var = new nc5(this, fy2Var);
        qfaVar.getClass();
        t2h.e("getMapAsync() must be called on the main thread");
        hv2 hv2Var = (hv2) qfaVar.b;
        sg8 sg8Var = (sg8) hv2Var.a;
        if (sg8Var != null) {
            sg8Var.O(nc5Var);
        } else {
            ((ArrayList) hv2Var.h).add(nc5Var);
        }
    }

    public final boolean n() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        xq4 xq4Var = (xq4) this.c;
        xq4Var.a();
        Context context = xq4Var.a;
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

    @Override // vfa
    public final void o(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = ((aaa) this.f).d;
        caa caaVar = (caa) this.e;
        caa caaVar2 = (caa) this.c;
        caa caaVar3 = (caa) this.d;
        boolean isAttachedToWindow = ((wfa) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : w50.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            caaVar2.e(false, isAttachedToWindow);
            caaVar3.e(false, isAttachedToWindow);
            caaVar.e(true, isAttachedToWindow);
            an.Y3(caaVar3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            caaVar2.e(true, isAttachedToWindow);
            caaVar3.e(false, isAttachedToWindow);
            caaVar.e(false, isAttachedToWindow);
            an.Y3(caaVar3, false, 0.8f, true, isAttachedToWindow);
        } else {
            caaVar3.c(oo6.a0("UpToFileSize", null, 2131743272, an.j0(B, true, false)), false, true);
            caaVar2.e(false, isAttachedToWindow);
            caaVar3.e(true, isAttachedToWindow);
            caaVar.e(false, isAttachedToWindow);
            an.Y3(caaVar3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.k0().c = B;
            saveToGallerySettingsActivity.l0();
        }
    }

    public final hyb p(int i) {
        hyb hybVar;
        HashMap hashMap = (HashMap) this.c;
        hyb hybVar2 = (hyb) hashMap.get(Integer.valueOf(i));
        if (hybVar2 != null) {
            return hybVar2;
        }
        final ea7 ea7Var = (ea7) this.e;
        ea7Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        hybVar = new sh3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(ic7.class), b);
                    } else {
                        if (i != 4) {
                            no6.j(uwb.i(i, "Unrecognized contentType: "));
                            return null;
                        }
                        hybVar = new hyb() { // from class: rh3
                            @Override // hyb
                            public final Object get() {
                                byte b5 = b4;
                                ea7 ea7Var2 = ea7Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return uh3.e((Class) obj, ea7Var2);
                                    case 1:
                                        return uh3.e((Class) obj, ea7Var2);
                                    case 2:
                                        return uh3.e((Class) obj, ea7Var2);
                                    default:
                                        return new rc9(ea7Var2, (pg3) ((iq2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(ic7.class);
                    hybVar = new hyb() { // from class: rh3
                        @Override // hyb
                        public final Object get() {
                            byte b5 = b3;
                            ea7 ea7Var2 = ea7Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return uh3.e((Class) obj, ea7Var2);
                                case 1:
                                    return uh3.e((Class) obj, ea7Var2);
                                case 2:
                                    return uh3.e((Class) obj, ea7Var2);
                                default:
                                    return new rc9(ea7Var2, (pg3) ((iq2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(ic7.class);
                hybVar = new hyb() { // from class: rh3
                    @Override // hyb
                    public final Object get() {
                        byte b5 = b2;
                        ea7 ea7Var2 = ea7Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return uh3.e((Class) obj, ea7Var2);
                            case 1:
                                return uh3.e((Class) obj, ea7Var2);
                            case 2:
                                return uh3.e((Class) obj, ea7Var2);
                            default:
                                return new rc9(ea7Var2, (pg3) ((iq2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(ic7.class);
            hybVar = new hyb() { // from class: rh3
                @Override // hyb
                public final Object get() {
                    byte b5 = b;
                    ea7 ea7Var2 = ea7Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return uh3.e((Class) obj, ea7Var2);
                        case 1:
                            return uh3.e((Class) obj, ea7Var2);
                        case 2:
                            return uh3.e((Class) obj, ea7Var2);
                        default:
                            return new rc9(ea7Var2, (pg3) ((iq2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), hybVar);
        return hybVar;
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
        k1f k1fVar = (k1f) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(gk4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f1 = an.f1();
                    Bitmap H = lz5.H(null, intent.getData(), (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    k1fVar.b((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            }
            an.e((String) this.b);
            try {
                try {
                    this.f = new File(gk4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f12 = an.f1();
                    Bitmap H2 = lz5.H((String) this.b, null, (float) f12.x, (float) f12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        k1fVar.b((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        lk4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            lk4.g(e3, true);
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
                lk4.g(e5, true);
            }
            this.b = null;
        }
    }

    public final void t() {
        qfa qfaVar = (qfa) this.b;
        hv2 hv2Var = (hv2) qfaVar.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            hv2Var.getClass();
            hv2Var.v(new ocf(hv2Var, (byte) 0));
            if (((sg8) hv2Var.a) == null) {
                hv2.t(qfaVar);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // dxb
    public final long u(int i) {
        return ((long[]) this.c)[i];
    }

    public final void v() {
        hv2 hv2Var = (hv2) ((qfa) this.b).b;
        sg8 sg8Var = (sg8) hv2Var.a;
        if (sg8Var == null) {
            while (!((LinkedList) hv2Var.b).isEmpty() && ((ocf) ((LinkedList) hv2Var.b).getLast()).a() >= 1) {
                ((LinkedList) hv2Var.b).removeLast();
            }
        } else {
            try {
                p6h p6hVar = (p6h) sg8Var.c;
                p6hVar.V(p6hVar.R(), 5);
            } catch (RemoteException e) {
                j9f.j(e);
            }
        }
    }

    public final void w() {
        if (!((qj3) this.f).x) {
            ((qie) this.d).f(new jj3((qj3) this.f, (byte) 3), true);
        } else {
            ((Executor) this.b).execute(new ag3(this.c, (byte) 4));
            ie3.c();
        }
    }

    public final void y() {
        hv2 hv2Var = (hv2) ((qfa) this.b).b;
        sg8 sg8Var = (sg8) hv2Var.a;
        if (sg8Var == null) {
            while (!((LinkedList) hv2Var.b).isEmpty() && ((ocf) ((LinkedList) hv2Var.b).getLast()).a() >= 5) {
                ((LinkedList) hv2Var.b).removeLast();
            }
        } else {
            try {
                p6h p6hVar = (p6h) sg8Var.c;
                p6hVar.V(p6hVar.R(), 4);
            } catch (RemoteException e) {
                j9f.j(e);
            }
        }
    }

    public final void z() {
        hv2 hv2Var = (hv2) ((qfa) this.b).b;
        hv2Var.getClass();
        hv2Var.v(new ocf(hv2Var, (byte) 1));
    }

    @Override // vfa
    public final void x() {
    }

    public /* synthetic */ iq2(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ iq2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public iq2(mgg mggVar, chf chfVar, String str) {
        this.a = (byte) 25;
        this.b = mggVar;
        this.c = chfVar;
        this.d = str;
        this.f = new hde((Object) this, (byte) 16);
    }

    public iq2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = bw3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public iq2(Context context) {
        this(context, new ky5(-1, 0, 0));
        this.a = (byte) 21;
    }

    public iq2(Context context, xq4 xq4Var, gr4 gr4Var, dr drVar, xs7 xs7Var) {
        this.a = (byte) 7;
        this.b = new zi4(context, zi4.t, wp.g, tb5.c);
        this.c = xq4Var;
        this.d = gr4Var;
        this.e = drVar;
        this.f = xs7Var;
    }

    public iq2(Context context, ky5 ky5Var) {
        this.a = (byte) 21;
        this.b = context;
        this.c = ky5Var;
        J();
    }

    public iq2(pu2 pu2Var, av2 av2Var) {
        this.a = (byte) 12;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<wk3> set = pu2Var.c;
        Set set2 = pu2Var.g;
        for (wk3 wk3Var : set) {
            byte b = wk3Var.c;
            byte b2 = wk3Var.b;
            boolean z = b == 0;
            zg9 zg9Var = wk3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(zg9Var);
                } else {
                    hashSet.add(zg9Var);
                }
            } else if (b == 2) {
                hashSet3.add(zg9Var);
            } else if (b2 == 2) {
                hashSet5.add(zg9Var);
            } else {
                hashSet2.add(zg9Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(zg9.a(re9.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = av2Var;
    }

    public iq2(l9e l9eVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 17;
        this.b = l9eVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        l9eVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public iq2(uv2 uv2Var, cl6 cl6Var, tzb tzbVar, m5e m5eVar) {
        this.a = (byte) 6;
        this.b = cl6Var;
        this.c = tzbVar;
        this.d = m5eVar;
        this.f = m5eVar;
        this.e = new AtomicInteger();
    }

    public iq2(Activity activity, WallpapersListActivity wallpapersListActivity, k1f k1fVar) {
        this.a = (byte) 18;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = k1fVar;
    }

    public /* synthetic */ iq2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public iq2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 19;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public iq2(int i) {
        this.a = (byte) 20;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public iq2(pg3 pg3Var, nch nchVar) {
        this.a = (byte) 3;
        this.b = pg3Var;
        this.f = nchVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
