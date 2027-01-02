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
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.GenericDeclaration;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.AbstractMap;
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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ll2 implements ny8, il5, gd7, my8, fc9, bq2, ky9, ccb {
    public static final wv6 h = new wv6((byte) 4);
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ll2(int[] iArr, int i, g18[] g18VarArr) {
        kl2 kl2Var;
        this.a = (byte) 0;
        this.f = new float[3];
        this.e = g18VarArr;
        int[] iArr2 = new int[32768];
        this.c = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            int y = (y(Color.red(i3), 8, 5) << 10) | (y(Color.green(i3), 8, 5) << 5) | y(Color.blue(i3), 8, 5);
            iArr[i2] = y;
            iArr2[y] = iArr2[y] + 1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 32768; i5++) {
            if (iArr2[i5] > 0) {
                int rgb = Color.rgb(y((i5 >> 10) & 31, 5, 8), y((i5 >> 5) & 31, 5, 8), y(i5 & 31, 5, 8));
                float[] fArr = (float[]) this.f;
                im2.j(rgb, fArr);
                if (L(fArr)) {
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
                ((ArrayList) this.d).add(new i18(Color.rgb(y((i9 >> 10) & 31, 5, 8), y((i9 >> 5) & 31, 5, 8), y(i9 & 31, 5, 8)), iArr2[i9]));
            }
            return;
        }
        PriorityQueue priorityQueue = new PriorityQueue(i, h);
        priorityQueue.offer(new kl2(this, 0, ((int[]) this.b).length - 1));
        while (priorityQueue.size() < i && (kl2Var = (kl2) priorityQueue.poll()) != null) {
            int i10 = kl2Var.b;
            int i11 = kl2Var.a;
            if ((i10 + 1) - i11 <= 1) {
                break;
            }
            ll2 ll2Var = kl2Var.j;
            if ((i10 + 1) - i11 <= 1) {
                fce.b("Can not split a box with only 1 color");
                throw null;
            }
            int i12 = kl2Var.e - kl2Var.d;
            int i13 = kl2Var.g - kl2Var.f;
            int i14 = kl2Var.i - kl2Var.h;
            int i15 = (i12 < i13 || i12 < i14) ? (i13 < i12 || i13 < i14) ? -1 : -2 : -3;
            int[] iArr4 = (int[]) ll2Var.b;
            int[] iArr5 = (int[]) ll2Var.c;
            u(i15, i11, i10, iArr4);
            Arrays.sort(iArr4, i11, kl2Var.b + 1);
            u(i15, i11, kl2Var.b, iArr4);
            int i16 = kl2Var.c / 2;
            int i17 = 0;
            int i18 = i11;
            while (true) {
                int i19 = kl2Var.b;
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
            kl2 kl2Var2 = new kl2(ll2Var, i11 + 1, kl2Var.b);
            kl2Var.b = i11;
            kl2Var.a();
            priorityQueue.offer(kl2Var2);
            priorityQueue.offer(kl2Var);
        }
        ArrayList arrayList = new ArrayList(priorityQueue.size());
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            kl2 kl2Var3 = (kl2) it.next();
            ll2 ll2Var2 = kl2Var3.j;
            int[] iArr6 = (int[]) ll2Var2.b;
            int[] iArr7 = (int[]) ll2Var2.c;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            for (int i24 = kl2Var3.a; i24 <= kl2Var3.b; i24++) {
                int i25 = iArr6[i24];
                int i26 = iArr7[i25];
                i21 += i26;
                i20 = (((i25 >> 10) & 31) * i26) + i20;
                i22 = (((i25 >> 5) & 31) * i26) + i22;
                i23 += i26 * (i25 & 31);
            }
            float f = i21;
            i18 i18Var = new i18(Color.rgb(y(Math.round(i20 / f), 5, 8), y(Math.round(i22 / f), 5, 8), y(Math.round(i23 / f), 5, 8)), i21);
            if (!L(i18Var.b())) {
                arrayList.add(i18Var);
            }
        }
        this.d = arrayList;
    }

    public static void P(ll2 ll2Var, vui vuiVar) {
        kui R;
        byte b = vuiVar.e;
        if (b == 2 && ((kui) ll2Var.e) != null) {
            ll2Var.S();
        }
        if (b == 2) {
            R = new kui((kjh) ll2Var.b, (String) ll2Var.d);
            ll2Var.e = R;
        } else {
            R = ll2Var.R();
            ll2Var.e = R;
        }
        c7i.h(R);
        vuiVar.d = R.h;
        R.b.add(vuiVar);
    }

    public static Exception r(Task task) {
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

    public static int y(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    public final void A() {
        ey9 ey9Var = (ey9) this.b;
        iq2 iq2Var = (iq2) ey9Var.b;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            iq2Var.getClass();
            iq2Var.t(new tfg(iq2Var, (byte) 0));
            if (((mlf) iq2Var.a) == null) {
                iq2.s(ey9Var);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void B() {
        iq2 iq2Var = (iq2) ((ey9) this.b).b;
        mlf mlfVar = (mlf) iq2Var.a;
        if (mlfVar == null) {
            while (!((LinkedList) iq2Var.b).isEmpty() && ((tfg) ((LinkedList) iq2Var.b).getLast()).a() >= 1) {
                ((LinkedList) iq2Var.b).removeLast();
            }
        } else {
            try {
                n9i n9iVar = (n9i) mlfVar.c;
                n9iVar.V(n9iVar.R(), 5);
            } catch (RemoteException e) {
                tag.k(e);
            }
        }
    }

    public final void C() {
        if (!((ce3) this.f).x) {
            ((pmf) this.d).f(new vd3((ce3) this.f, (byte) 3), true);
        } else {
            ((Executor) this.b).execute(new la3(this.c, (byte) 4));
            t83.c();
        }
    }

    public final void D() {
        iq2 iq2Var = (iq2) ((ey9) this.b).b;
        mlf mlfVar = (mlf) iq2Var.a;
        if (mlfVar == null) {
            while (!((LinkedList) iq2Var.b).isEmpty() && ((tfg) ((LinkedList) iq2Var.b).getLast()).a() >= 5) {
                ((LinkedList) iq2Var.b).removeLast();
            }
        } else {
            try {
                n9i n9iVar = (n9i) mlfVar.c;
                n9iVar.V(n9iVar.R(), 4);
            } catch (RemoteException e) {
                tag.k(e);
            }
        }
    }

    public final void E() {
        iq2 iq2Var = (iq2) ((ey9) this.b).b;
        iq2Var.getClass();
        iq2Var.t(new tfg(iq2Var, (byte) 1));
    }

    public final synchronized void F(o9f o9fVar) {
        d7i.q(((AtomicInteger) this.e).getAndDecrement() > 0);
        wr a = ((o9f) this.f).a();
        if (!Objects.equals(o9fVar.b, ((o9f) this.d).b)) {
            String n = ch7.n(o9fVar.b);
            d7i.h(n == null || ch7.i(n), "Not an audio MIME type: %s", n);
            a.c = n;
        }
        if (!Objects.equals(o9fVar.c, ((o9f) this.d).c)) {
            a.u(o9fVar.c);
        }
        int i = o9fVar.a;
        o9f o9fVar2 = (o9f) this.d;
        if (i != o9fVar2.a) {
            a.a = i;
        }
        int i2 = o9fVar.d;
        if (i2 != o9fVar2.d) {
            a.b = i2;
        }
        o9f e = a.e();
        this.f = e;
        if (((AtomicInteger) this.e).get() == 0 && !((o9f) this.d).equals((o9f) this.f)) {
            ((reb) this.c).f(new yw3(this, e, (byte) 15));
        }
    }

    public final void G() {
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
        ja8 ja8Var = new ja8(2, false, false, null);
        ja8Var.I = false;
        ja8Var.b0 = new abb((Object) this, (byte) 7);
        wallpapersListActivity.presentFragment(ja8Var);
    }

    @Override // ky9
    public final int G0() {
        return 0;
    }

    public final void H(String str, String... strArr) {
        Bundle bundle = (Bundle) this.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            soi.a("String array is empty and is ignored by put method.");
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
                soi.a(sb.toString());
            } else {
                int i3 = 20000;
                if (str2.length() > 20000) {
                    StringBuilder sb2 = new StringBuilder(53);
                    sb2.append("String at ");
                    sb2.append(i2);
                    sb2.append(" is too long, truncating string.");
                    soi.a(sb2.toString());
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
                soi.a("Input Array of elements is too big, cutting off.");
                objArr = Arrays.copyOf(objArr, 100);
            }
            bundle.putStringArray(str, (String[]) objArr);
        }
    }

    public final Task I() {
        Task forException;
        int i;
        boolean s = s();
        final byte b = 1;
        if (s && ((sg7) this.f).c() >= 261200000) {
            final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new jt7("Firebase-Messaging-Network-Io"));
            final byte b2 = 0;
            return ((fj4) ((gj4) this.d)).f().continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: b35
                public final /* synthetic */ ll2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ll2 ll2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ll2.r(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            xi4 xi4Var = (xi4) ll2Var.c;
                            xi4Var.a();
                            mj4 mj4Var = xi4Var.c;
                            String str3 = mj4Var.a;
                            xi4Var.a();
                            r99 r99Var = new r99(sg7.b(xi4Var), mj4Var.b, str3, str, str2);
                            mb4 mb4Var = (mb4) ll2Var.b;
                            bre b4 = cre.b();
                            b4.c = new a94[]{byg.a};
                            b4.a = new ubg(mb4Var, r99Var, false, (byte) 14);
                            b4.d = (char) 39001;
                            return mb4Var.e(0, b4.a()).continueWith(executorService, new ra3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(ll2.r(task)) : ((fj4) ((gj4) ll2Var.d)).e().continueWithTask(executorService, new ra3(ll2Var, ((vb0) task.getResult()).a));
                    }
                }
            }).continueWithTask(newSingleThreadExecutor, new Continuation(this) { // from class: b35
                public final /* synthetic */ ll2 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    byte b3 = b2;
                    ExecutorService executorService = newSingleThreadExecutor;
                    ll2 ll2Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ll2.r(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            xi4 xi4Var = (xi4) ll2Var.c;
                            xi4Var.a();
                            mj4 mj4Var = xi4Var.c;
                            String str3 = mj4Var.a;
                            xi4Var.a();
                            r99 r99Var = new r99(sg7.b(xi4Var), mj4Var.b, str3, str, str2);
                            mb4 mb4Var = (mb4) ll2Var.b;
                            bre b4 = cre.b();
                            b4.c = new a94[]{byg.a};
                            b4.a = new ubg(mb4Var, r99Var, false, (byte) 14);
                            b4.d = (char) 39001;
                            return mb4Var.e(0, b4.a()).continueWith(executorService, new ra3(str, (byte) 2));
                        default:
                            return !task.isSuccessful() ? Tasks.forException(ll2.r(task)) : ((fj4) ((gj4) ll2Var.d)).e().continueWithTask(executorService, new ra3(ll2Var, ((vb0) task.getResult()).a));
                    }
                }
            });
        }
        sq sqVar = (sq) this.e;
        String b3 = sg7.b((xi4) sqVar.a);
        Bundle bundle = new Bundle();
        try {
            sqVar.n(b3, bundle, s);
            sp9 sp9Var = (sp9) sqVar.c;
            ep3 ep3Var = ep3.d;
            xti xtiVar = sp9Var.c;
            if (xtiVar.b() >= 12000000) {
                gti t = gti.t(sp9Var.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                forException = t.u(new coi(i, 1, bundle, (byte) 1)).continueWith(ep3Var, qhf.b);
            } else if (xtiVar.a() != 0) {
                Task d = sp9Var.d(bundle);
                slg slgVar = new slg();
                slgVar.a = sp9Var;
                slgVar.b = bundle;
                forException = d.continueWithTask(ep3Var, slgVar);
            } else {
                forException = Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e) {
            forException = Tasks.forException(e);
        }
        return forException.continueWith(new mc(b), new zi4(sqVar));
    }

    public final void J() {
        bb3 bb3Var = (bb3) this.b;
        synchronized (bb3Var) {
            bb3Var.d = true;
        }
    }

    public final Set K(Class cls) {
        return c(y19.a(cls));
    }

    public final boolean L(float[] fArr) {
        g18[] g18VarArr = (g18[]) this.e;
        if (g18VarArr != null && g18VarArr.length > 0) {
            for (g18 g18Var : g18VarArr) {
                g18Var.getClass();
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

    public final void N(Uri uri) {
        dch dchVar;
        int i;
        Context context = (Context) this.b;
        if (uri == null) {
            O();
            return;
        }
        if (uri.equals((Uri) this.d)) {
            return;
        }
        O();
        this.d = uri;
        un5 un5Var = (un5) this.c;
        int i2 = un5Var.b;
        if (i2 == 0 || (i = un5Var.c) == 0) {
            dchVar = new dch(context, 0, 0, this);
            this.e = dchVar;
        } else {
            dchVar = new dch(context, i2, i, this);
            this.e = dchVar;
        }
        Uri uri2 = (Uri) this.d;
        c7i.h(uri2);
        dchVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri2);
    }

    public final void O() {
        dch dchVar = (dch) this.e;
        if (dchVar != null) {
            dchVar.cancel(true);
            this.e = null;
        }
        this.d = null;
    }

    @Override // ccb
    public final List Q(long j) {
        ndf ndfVar = (ndf) this.b;
        Map map = (Map) this.d;
        HashMap hashMap = (HashMap) this.e;
        HashMap hashMap2 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        ndfVar.g(j, ndfVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        ndfVar.i(j, false, ndfVar.h, treeMap);
        ndfVar.h(j, map, hashMap, ndfVar.h, treeMap);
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
                qdf qdfVar = (qdf) hashMap.get(pair.first);
                qdfVar.getClass();
                arrayList2.add(new s33(null, null, null, decodeByteArray, qdfVar.c, 0, qdfVar.e, qdfVar.b, 0, TLObject.FLAG_31, -3.4028235E38f, qdfVar.f, qdfVar.g, false, -16777216, qdfVar.j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            qdf qdfVar2 = (qdf) hashMap.get(entry.getKey());
            qdfVar2.getClass();
            r33 r33Var = (r33) entry.getValue();
            CharSequence charSequence = r33Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (ef3 ef3Var : (ef3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ef3.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(ef3Var), spannableStringBuilder.getSpanEnd(ef3Var), (CharSequence) "");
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
            float f = qdfVar2.c;
            int i10 = qdfVar2.d;
            r33Var.e = f;
            r33Var.f = i10;
            r33Var.g = qdfVar2.e;
            r33Var.h = qdfVar2.b;
            r33Var.l = qdfVar2.f;
            float f2 = qdfVar2.i;
            int i11 = qdfVar2.h;
            r33Var.k = f2;
            r33Var.j = i11;
            r33Var.p = qdfVar2.j;
            arrayList2.add(r33Var.a());
        }
        return arrayList2;
    }

    public final kui R() {
        if (((kui) this.e) == null) {
            kui kuiVar = new kui((kjh) this.b, (String) this.d);
            this.e = kuiVar;
            kuiVar.b(1);
        }
        return (kui) this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void S() {
        int i;
        ygi ygiVar;
        int i2;
        long j;
        kui kuiVar = (kui) this.e;
        if (kuiVar != null) {
            Map map = kuiVar.e;
            List<mmi> list = kuiVar.d;
            List<djg> list2 = kuiVar.c;
            List<vui> list3 = kuiVar.b;
            ie1 ie1Var = kuiVar.j;
            if (ie1Var != null) {
                ie1Var.l = null;
                kuiVar.j = null;
            }
            long j2 = kuiVar.i;
            ygi m = ahi.m();
            m.c();
            ahi.t((ahi) m.b, j2);
            String str = kuiVar.l;
            if (str != null) {
                m.c();
                ahi.y((ahi) m.b, str);
            }
            String str2 = kuiVar.m;
            if (str2 != null) {
                m.c();
                ahi.u((ahi) m.b, str2);
            }
            hgi l = kgi.l();
            String str3 = kui.o;
            l.c();
            kgi.n((kgi) l.b, str3);
            String str4 = kuiVar.g;
            l.c();
            kgi.m((kgi) l.b, str4);
            kgi kgiVar = (kgi) l.a();
            m.c();
            ahi.r((ahi) m.b, kgiVar);
            bw2 bw2Var = kuiVar.a;
            lhi l2 = nhi.l();
            Object zza = bw2Var.zza();
            if (zza != null) {
                hji l3 = iji.l();
                l3.c();
                iji.m((iji) l3.b, (String) zza);
                iji ijiVar = (iji) l3.a();
                l2.c();
                nhi.m((nhi) l2.b, ijiVar);
            }
            String str5 = kuiVar.k;
            if (str5 != null) {
                try {
                    String replace = str5.replace("-", "");
                    j = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
                } catch (NumberFormatException e) {
                    dg6 dg6Var = kui.n;
                    Log.w(dg6Var.a, dg6Var.d("receiverSessionId %s is not valid for hash", str5), e);
                    j = 0;
                }
                l2.c();
                nhi.n((nhi) l2.b, j);
            }
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (vui vuiVar : list3) {
                    vuiVar.getClass();
                    hhi l4 = jhi.l();
                    byte b = vuiVar.e;
                    l4.c();
                    jhi.p((jhi) l4.b, b);
                    int i3 = (int) (vuiVar.b - vuiVar.d);
                    l4.c();
                    jhi.m((jhi) l4.b, i3);
                    Integer num = vuiVar.a;
                    if (num != null) {
                        int intValue = num.intValue();
                        l4.c();
                        jhi.n((jhi) l4.b, intValue);
                    }
                    Boolean bool = vuiVar.c;
                    if (bool != null) {
                        boolean booleanValue = bool.booleanValue();
                        l4.c();
                        jhi.o((jhi) l4.b, booleanValue);
                    }
                    arrayList.add((jhi) l4.a());
                }
                l2.c();
                nhi.o((nhi) l2.b, arrayList);
            }
            int i4 = 2;
            if (list2.isEmpty()) {
                i = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (djg djgVar : list2) {
                    djgVar.getClass();
                    uhi l5 = whi.l();
                    int i5 = (int) (djgVar.b - djgVar.c);
                    l5.c();
                    whi.m((whi) l5.b, i5);
                    byte b2 = djgVar.a;
                    int i6 = b2 != 1 ? b2 != 2 ? b2 != 3 ? 1 : 4 : 3 : 2;
                    l5.c();
                    whi.n((whi) l5.b, i6);
                    arrayList2.add((whi) l5.a());
                }
                i = 1;
                l2.c();
                nhi.q((nhi) l2.b, arrayList2);
            }
            if (list.isEmpty()) {
                ygiVar = m;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (mmi mmiVar : list) {
                    String str6 = mmiVar.a;
                    dhi l6 = fhi.l();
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
                    fhi.q((fhi) l6.b, i2);
                    int i7 = (int) mmiVar.b;
                    l6.c();
                    fhi.m((fhi) l6.b, i7);
                    int i8 = mmiVar.c;
                    l6.c();
                    fhi.n((fhi) l6.b, i8);
                    int i9 = (int) (mmiVar.d - mmiVar.f);
                    l6.c();
                    fhi.o((fhi) l6.b, i9);
                    int i10 = (int) (mmiVar.e - mmiVar.f);
                    l6.c();
                    fhi.p((fhi) l6.b, i10);
                    arrayList3.add((fhi) l6.a());
                    m = m;
                    i4 = 2;
                }
                ygiVar = m;
                l2.c();
                nhi.p((nhi) l2.b, arrayList3);
            }
            if (!map.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                for (ojg ojgVar : map.values()) {
                    ojgVar.getClass();
                    phi l7 = rhi.l();
                    byte b3 = ojgVar.e;
                    l7.c();
                    rhi.p((rhi) l7.b, b3);
                    int i11 = ojgVar.d.get();
                    l7.c();
                    rhi.m((rhi) l7.b, i11);
                    int i12 = (int) (ojgVar.a - ojgVar.c);
                    l7.c();
                    rhi.n((rhi) l7.b, i12);
                    int i13 = (int) (ojgVar.b - ojgVar.c);
                    l7.c();
                    rhi.o((rhi) l7.b, i13);
                    arrayList4.add((rhi) l7.a());
                }
                l2.c();
                nhi.r((nhi) l2.b, arrayList4);
            }
            nhi nhiVar = (nhi) l2.a();
            ygiVar.c();
            ahi.q((ahi) ygiVar.b, nhiVar);
            kuiVar.f.a((ahi) ygiVar.a(), jq7.J3);
            this.e = null;
        }
    }

    @Override // ccb
    public final int T() {
        return ((long[]) this.c).length;
    }

    @Override // fc9
    public final void Z() {
        ((Runnable) this.f).run();
    }

    @Override // ccb
    public final int a(long j) {
        long[] jArr = (long[]) this.c;
        int b = ojf.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // bq2
    public final Object b(Class cls) {
        if (!((Set) this.b).contains(y19.a(cls))) {
            r28.e(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object b = ((bq2) this.f).b(cls);
        if (!cls.equals(sz8.class)) {
            return b;
        }
        return new oe9();
    }

    @Override // bq2
    public final Set c(y19 y19Var) {
        if (((Set) this.e).contains(y19Var)) {
            return ((bq2) this.f).c(y19Var);
        }
        r28.e(y19Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // gd7
    public final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.f;
        if (!launchActivity.isFinishing()) {
            sk.r0((e) b50.g(1, launchActivity.h0), null, md6.M0(2131748717, null), null);
        }
        try {
            ((y06) this.b).run();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // bq2
    public final oy8 e(Class cls) {
        return g(y19.a(cls));
    }

    @Override // bq2
    public final mx7 f(y19 y19Var) {
        if (((Set) this.d).contains(y19Var)) {
            return ((bq2) this.f).f(y19Var);
        }
        r28.e(y19Var, ">.", "Attempting to request an undeclared dependency Deferred<");
        return null;
    }

    @Override // bq2
    public final oy8 g(y19 y19Var) {
        if (((Set) this.c).contains(y19Var)) {
            return ((bq2) this.f).g(y19Var);
        }
        r28.e(y19Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // ny8
    public final Object get() {
        switch (this.a) {
            case 4:
                return new pc3((Executor) ((ny8) this.b).get(), (ug7) ((ny8) this.c).get(), (qg2) ((lu6) this.d).get(), (ur9) ((ny8) this.e).get(), (ur9) ((ny8) this.f).get());
            case 13:
                return new ua9((uye) ((my8) this.b).get(), (gj4) ((v9) this.c).a, (ft) ((my8) this.d).get(), (wa9) ((my8) this.e).get(), (bba) ((my8) this.f).get());
            default:
                return new d9a((xi4) ((v9) this.b).a, (gj4) ((v9) this.c).a, (faa) ((my8) this.d).get(), (m44) ((my8) this.e).get(), (uw2) ((v9) this.f).a);
        }
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // bq2
    public final Object h(y19 y19Var) {
        if (((Set) this.b).contains(y19Var)) {
            return ((bq2) this.f).h(y19Var);
        }
        r28.e(y19Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // fc9
    public final void i() {
        pm.i3(new cc9((Runnable) this.b, (d41) this.c, (Context) this.d, (ave) this.e, (byte) 2), 200L);
    }

    public final byte[] j() {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = (byte[]) this.b;
        SecureRandom secureRandom = new SecureRandom();
        BigInteger bigInteger = new BigInteger(2048, secureRandom);
        BigInteger bigInteger2 = o5g.b;
        BigInteger bigInteger3 = o5g.a;
        BigInteger modPow = bigInteger2.modPow(bigInteger, bigInteger3);
        BigInteger bigInteger4 = BigInteger.ONE;
        if (modPow.compareTo(bigInteger4) <= 0 || modPow.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            fce.b("our pubkey invalid (extremely unlikely)");
            return null;
        }
        byte[] b = o5g.b(modPow);
        BigInteger bigInteger5 = new BigInteger(1, bArr);
        if (bigInteger5.compareTo(bigInteger4) <= 0 || bigInteger5.compareTo(bigInteger3.subtract(bigInteger4)) >= 0) {
            ld6.l("peer pubkey out of range");
            return null;
        }
        byte[] b2 = o5g.b(bigInteger5.modPow(bigInteger, bigInteger3));
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        byte[] d = o5g.d(b2, bArr2, bArr3);
        byte[] d2 = o5g.d(b2, bArr);
        this.f = d;
        String[] strArr = {"👋", "👍", "👎", "👌", "👊", "🤟", "🫵", "👏", "🤝", "✍", "💪", "👀", "👅", "🥶", "🤡", "💀", "👽", "😈", "😎", "🤠", "🤩", "😍", "🤯", "🦄", "🐶", "🐷", "🐔", "🐥", "🦊", "🐙", "🐸", "🐳", "🦉", "🦆", "🐢", "🦖", "🐵", "🐝", "🦁", "🐧", "🦋", "🐬", "🦀", "🐌", "🦠", "🐠", "🌵", "💐", "💐", "🎄", "🍄", "🍔", "🍕", "☕", "🍩", "🍪", "🎂", "🍫", "🍭", "🍎", "🥥", "🍒", "🌶", "🥒", "🥦", "🍇", "🍋", "🍓", "🍌", "🍍", "🍆", "🌽", "🍺", "🍷", "🍾", "🍦", "🍰", "🍞", "🍖", "🌭", "🧊", "🍳", "⭐", "☁", "🚀", "🎈", "💎", "💡", "🔑", "❄", "🔎", "👠", "👕", "👗", "👖", "👙", "👜", "👓", "🎀", "💄", "💍", "♠", "❤", "♦", "♣", "🌈", "🌊", "🎃", "👻", "🎁", "🔮", "🎥", "💿", "💻", "📡", "🔉", "⏳", "🔒", "🚗", "🔱", "🔗", "🎲", "🎮", "⚽", "🎳", "🏁", "🏆", "🎸", "💣", "🚽", "🎹", "🎤", "🎨", "🔫", "💊", "💰", "📦", "📅", "📚", "❗", "❓", "💯", "💦", "💤", "🌍", "🏝", "🚂", "🛢", "🛹", "🚢", "✈", "🛎", "🧳", "🌖", "🌞", "🔥", "🏓", "🎰", "🧸", "🪩", "🎭", "👑", "🎩", "🧢", "🔈", "🔋", "🕯", "✏", "💼", "📌", "✂", "🗑", "🛡", "⚙", "🧲", "🪏", "⚖", "🧪", "🚪", "🫧", "🛒", "🪑", "🗿", "🏁", "🏴\u200d☠", "📊", "🥁", "🎧", "🎵", "🧩", "⛳", "🥇", "🥈", "🥈", "🌪", "⛺", "🧭", "🫆", "🧠", "💋"};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            int i2 = i << 3;
            arrayList.add(strArr[(int) ((((((((((d2[i2] & 127) << 56) | ((d2[i2 + 1] & 255) << 48)) | ((d2[i2 + 2] & 255) << 40)) | ((d2[i2 + 3] & 255) << 32)) | ((d2[i2 + 4] & 255) << 24)) | ((d2[i2 + 5] & 255) << 16)) | ((d2[i2 + 6] & 255) << 8)) | (d2[i2 + 7] & 255)) % 200)]);
        }
        this.d = arrayList;
        xc4.b("wear-auth: built answer; session " + o5g.c(bArr2) + " emojis=" + ((ArrayList) this.d));
        byte[] bArr4 = new byte[jq7.K4];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr3, 0, bArr4, 16, 16);
        System.arraycopy(b, 0, bArr4, 32, 256);
        return bArr4;
    }

    public final void k(a4d a4dVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        xub xubVar = a4dVar.message;
        if (xubVar.anchor_msg_id != 0) {
            ((ArrayList) ((c44) this.f).b).add(xubVar);
            return;
        }
        if (!xubVar.welcome) {
            ((ArrayList) ((c44) this.e).b).add(xubVar);
            return;
        }
        lgc b = d44.b(xubVar);
        n57 n57Var = new n57(i, (a9c) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
        b.edit_date = ConnectionsManager.getInstance(i).getCurrentTime();
        b.flags |= 32768;
        ((qg2) this.c).F(xubVar, b, n57Var);
    }

    public final void l(k5d k5dVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        xub xubVar = k5dVar.message;
        if (xubVar.anchor_msg_id != 0) {
            ((ArrayList) ((c44) this.f).b).add(xubVar);
        } else {
            if (!xubVar.welcome) {
                ((ArrayList) ((c44) this.d).b).add(xubVar);
                return;
            }
            lgc b = d44.b(xubVar);
            ((qg2) this.b).F(xubVar, b, new n57(i, (a9c) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true));
        }
    }

    public final nug m() {
        c7i.i((String) this.f, "setActionToken is required before calling build().");
        new String((String) this.e);
        H("actionToken", (String) this.f);
        String str = (String) this.c;
        if ((str == null ? null : new String(str)) == null) {
            this.c = "AssistAction";
            H("name", "AssistAction");
        }
        String str2 = (String) this.d;
        if ((str2 != null ? new String(str2) : null) == null) {
            String valueOf = String.valueOf((String) this.f);
            String concat = valueOf.length() != 0 ? "https://developers.google.com/actions?invocation=".concat(valueOf) : new String("https://developers.google.com/actions?invocation=");
            this.d = concat;
            H("url", concat);
        }
        c7i.i((String) this.c, "setObject is required before calling build().");
        c7i.i((String) this.d, "setObject is required before calling build().");
        return new nug("AssistAction", (String) this.c, (String) this.d, null, new xog(), (String) this.e, (Bundle) this.b);
    }

    @Override // ky9
    public final void n(boolean z, float f) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) ((d83) this.f).e;
        ys9 ys9Var = (ys9) this.e;
        ys9 ys9Var2 = (ys9) this.c;
        ys9 ys9Var3 = (ys9) this.d;
        boolean isAttachedToWindow = ((ly9) this.b).isAttachedToWindow();
        long B = (long) (f > 0.7f ? (((f - 0.7f) / 0.3f) * 4.0894464E9f) + 1.048576E8f : b50.B(f, 0.7f, 1.0433331E8f, 524288.0f));
        if (f >= 1.0f) {
            ys9Var2.e(false, isAttachedToWindow);
            ys9Var3.e(false, isAttachedToWindow);
            ys9Var.e(true, isAttachedToWindow);
            pm.Y3(ys9Var3, false, 0.8f, true, isAttachedToWindow);
        } else if (f == 0.0f) {
            ys9Var2.e(true, isAttachedToWindow);
            ys9Var3.e(false, isAttachedToWindow);
            ys9Var.e(false, isAttachedToWindow);
            pm.Y3(ys9Var3, false, 0.8f, true, isAttachedToWindow);
        } else {
            ys9Var3.c(md6.a0("UpToFileSize", null, 2131743174, pm.j0(B, true, false)), false, true);
            ys9Var2.e(false, isAttachedToWindow);
            ys9Var3.e(true, isAttachedToWindow);
            ys9Var.e(false, isAttachedToWindow);
            pm.Y3(ys9Var3, true, 0.8f, true, isAttachedToWindow);
        }
        if (z) {
            saveToGallerySettingsActivity.i0().c = B;
            saveToGallerySettingsActivity.j0();
        }
    }

    public final void o(View view) {
        if (view instanceof GLSurfaceView) {
            this.f = (GLSurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                o(viewGroup.getChildAt(i));
            }
        }
    }

    public final mx7 p(Class cls) {
        return f(y19.a(cls));
    }

    public final void q(dt2 dt2Var) {
        ey9 ey9Var = (ey9) this.b;
        v35 v35Var = new v35(this, dt2Var);
        ey9Var.getClass();
        c7i.e("getMapAsync() must be called on the main thread");
        iq2 iq2Var = (iq2) ey9Var.b;
        mlf mlfVar = (mlf) iq2Var.a;
        if (mlfVar != null) {
            mlfVar.d(v35Var);
        } else {
            ((ArrayList) iq2Var.h).add(v35Var);
        }
    }

    public final boolean s() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        xi4 xi4Var = (xi4) this.c;
        xi4Var.a();
        Context context = xi4Var.a;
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

    public final fdb t(int i) {
        fdb fdbVar;
        HashMap hashMap = (HashMap) this.c;
        fdb fdbVar2 = (fdb) hashMap.get(Integer.valueOf(i));
        if (fdbVar2 != null) {
            return fdbVar2;
        }
        final yg2 yg2Var = (yg2) this.e;
        yg2Var.getClass();
        final byte b = 0;
        if (i != 0) {
            final byte b2 = 1;
            if (i != 1) {
                final byte b3 = 2;
                if (i != 2) {
                    final byte b4 = 3;
                    if (i == 3) {
                        fdbVar = new ec3(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(b17.class), b);
                    } else {
                        if (i != 4) {
                            ld6.l(dja.j(i, "Unrecognized contentType: "));
                            return null;
                        }
                        fdbVar = new fdb() { // from class: dc3
                            @Override // fdb
                            public final Object get() {
                                byte b5 = b4;
                                yg2 yg2Var2 = yg2Var;
                                Object obj = this;
                                switch (b5) {
                                    case 0:
                                        return gc3.e((Class) obj, yg2Var2);
                                    case 1:
                                        return gc3.e((Class) obj, yg2Var2);
                                    case 2:
                                        return gc3.e((Class) obj, yg2Var2);
                                    default:
                                        return new wx8(yg2Var2, (bb3) ((ll2) obj).b);
                                }
                            }
                        };
                    }
                } else {
                    final Class asSubclass = HlsMediaSource$Factory.class.asSubclass(b17.class);
                    fdbVar = new fdb() { // from class: dc3
                        @Override // fdb
                        public final Object get() {
                            byte b5 = b3;
                            yg2 yg2Var2 = yg2Var;
                            Object obj = asSubclass;
                            switch (b5) {
                                case 0:
                                    return gc3.e((Class) obj, yg2Var2);
                                case 1:
                                    return gc3.e((Class) obj, yg2Var2);
                                case 2:
                                    return gc3.e((Class) obj, yg2Var2);
                                default:
                                    return new wx8(yg2Var2, (bb3) ((ll2) obj).b);
                            }
                        }
                    };
                }
            } else {
                final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(b17.class);
                fdbVar = new fdb() { // from class: dc3
                    @Override // fdb
                    public final Object get() {
                        byte b5 = b2;
                        yg2 yg2Var2 = yg2Var;
                        Object obj = asSubclass2;
                        switch (b5) {
                            case 0:
                                return gc3.e((Class) obj, yg2Var2);
                            case 1:
                                return gc3.e((Class) obj, yg2Var2);
                            case 2:
                                return gc3.e((Class) obj, yg2Var2);
                            default:
                                return new wx8(yg2Var2, (bb3) ((ll2) obj).b);
                        }
                    }
                };
            }
        } else {
            final Class asSubclass3 = DashMediaSource$Factory.class.asSubclass(b17.class);
            fdbVar = new fdb() { // from class: dc3
                @Override // fdb
                public final Object get() {
                    byte b5 = b;
                    yg2 yg2Var2 = yg2Var;
                    Object obj = asSubclass3;
                    switch (b5) {
                        case 0:
                            return gc3.e((Class) obj, yg2Var2);
                        case 1:
                            return gc3.e((Class) obj, yg2Var2);
                        case 2:
                            return gc3.e((Class) obj, yg2Var2);
                        default:
                            return new wx8(yg2Var2, (bb3) ((ll2) obj).b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i), fdbVar);
        return fdbVar;
    }

    @Override // ccb
    public final long v(int i) {
        return ((long[]) this.c)[i];
    }

    @Override // gd7
    public final void w() {
        try {
            ((y06) this.b).run();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (((boolean[]) this.c)[0]) {
            return;
        }
        ku1 ku1Var = new ku1((Bundle) this.d);
        hnb hnbVar = (hnb) this.e;
        if (hnbVar instanceof lnb) {
            ku1Var.h6 = hnbVar;
        }
        ((ActionBarLayout) ((LaunchActivity) this.f).O()).S(ku1Var);
    }

    @Override // fc9
    public final void x() {
        pm.i3(new u09((Runnable) this.b, (d41) this.c, (byte) 21), 200L);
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
    public final void z(int i, int i2, Intent intent) {
        FileOutputStream fileOutputStream;
        w4g w4gVar = (w4g) this.e;
        if (i2 == -1) {
            ?? r10 = 10;
            FileOutputStream fileOutputStream2 = null;
            if (i != 10) {
                if (i != 11 || intent == null || intent.getData() == null) {
                    return;
                }
                try {
                    this.f = new File(sc4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f1 = pm.f1();
                    Bitmap H = uo5.H(null, intent.getData(), (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) this.f));
                    w4gVar.g((File) this.f, H, false);
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            }
            pm.e((String) this.b);
            try {
                try {
                    this.f = new File(sc4.B(4), Utilities.b.nextInt() + ".jpg");
                    Point f12 = pm.f1();
                    Bitmap H2 = uo5.H((String) this.b, null, (float) f12.x, (float) f12.y, true);
                    fileOutputStream = new FileOutputStream((File) this.f);
                    try {
                        H2.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        w4gVar.g((File) this.f, H2, false);
                        r10 = fileOutputStream;
                    } catch (Exception e2) {
                        e = e2;
                        xc4.g(e, true);
                        r10 = fileOutputStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = r10;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (Exception e3) {
                            xc4.g(e3, true);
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
                xc4.g(e5, true);
            }
            this.b = null;
        }
    }

    @Override // ky9
    public final void M() {
    }

    public /* synthetic */ ll2(byte b, boolean z) {
        this.a = b;
    }

    public /* synthetic */ ll2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ll2(kjh kjhVar, bkg bkgVar, String str) {
        this.a = (byte) 28;
        this.b = kjhVar;
        this.c = bkgVar;
        this.d = str;
        this.f = new abb((Object) this, (byte) 22);
    }

    public ll2(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new qg2((byte) 13);
                this.c = new qg2((byte) 13);
                this.d = new c44((byte) 13);
                this.e = new c44((byte) 13);
                this.f = new c44((byte) 13);
                break;
            case 11:
                this.d = new ArrayList();
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = cq3.p;
                break;
            default:
                this.b = new Bundle();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ll2(Context context) {
        this(context, new un5(-1, 0, 0));
        this.a = (byte) 24;
    }

    public ll2(Context context, xi4 xi4Var, gj4 gj4Var, sq sqVar, sg7 sg7Var) {
        this.a = (byte) 8;
        this.b = new mb4(context, mb4.t, lp.g, c35.c);
        this.c = xi4Var;
        this.d = gj4Var;
        this.e = sqVar;
        this.f = sg7Var;
    }

    public ll2(Context context, un5 un5Var) {
        this.a = (byte) 24;
        this.b = context;
        this.c = un5Var;
        O();
    }

    public ll2(qp2 qp2Var, bq2 bq2Var) {
        this.a = (byte) 15;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<hf3> set = qp2Var.c;
        Set set2 = qp2Var.g;
        for (hf3 hf3Var : set) {
            byte b = hf3Var.c;
            byte b2 = hf3Var.b;
            boolean z = b == 0;
            y19 y19Var = hf3Var.a;
            if (z) {
                if (b2 == 2) {
                    hashSet4.add(y19Var);
                } else {
                    hashSet.add(y19Var);
                }
            } else if (b == 2) {
                hashSet3.add(y19Var);
            } else if (b2 == 2) {
                hashSet5.add(y19Var);
            } else {
                hashSet2.add(y19Var);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(y19.a(sz8.class));
        }
        this.b = DesugarCollections.unmodifiableSet(hashSet);
        this.c = DesugarCollections.unmodifiableSet(hashSet2);
        this.d = DesugarCollections.unmodifiableSet(hashSet3);
        this.e = DesugarCollections.unmodifiableSet(hashSet4);
        DesugarCollections.unmodifiableSet(hashSet5);
        this.f = bq2Var;
    }

    public ll2(ndf ndfVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = (byte) 20;
        this.b = ndfVar;
        this.e = hashMap2;
        this.f = hashMap3;
        this.d = DesugarCollections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        ndfVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        this.c = jArr;
    }

    public ll2(vq2 vq2Var, m96 m96Var, reb rebVar, o9f o9fVar) {
        this.a = (byte) 7;
        this.b = m96Var;
        this.c = rebVar;
        this.d = o9fVar;
        this.f = o9fVar;
        this.e = new AtomicInteger();
    }

    public ll2(Activity activity, WallpapersListActivity wallpapersListActivity, w4g w4gVar) {
        this.a = (byte) 21;
        this.c = activity;
        this.d = wallpapersListActivity;
        this.e = w4gVar;
    }

    public /* synthetic */ ll2(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        this.a = b;
        this.f = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    public ll2(byte[] bArr, byte[] bArr2, String str) {
        this.a = (byte) 22;
        this.b = bArr;
        this.c = bArr2;
        this.e = str;
    }

    public ll2(int i) {
        this.a = (byte) 23;
        this.b = new int[i];
        this.c = new int[i];
        this.f = new float[i];
        this.d = new float[i];
        this.e = new float[i];
    }

    public ll2(bb3 bb3Var, cri criVar) {
        this.a = (byte) 3;
        this.b = bb3Var;
        this.f = criVar;
        this.c = new HashMap();
        this.d = new HashMap();
    }
}
