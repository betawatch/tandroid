// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.ViewGroup;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class c57 implements he2, q22, ic6, br2, SuccessContinuation, g55, f91, mx3 {
    public static s4g e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public c57(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        s47 s47Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            ej6.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = a87.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                tgg.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                tgg.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            s47Var = new x47(context, str, bundle);
            this.b = s47Var;
        } else if (i2 >= 29) {
            s47Var = new v47(context, str, bundle);
            this.b = s47Var;
        } else if (i2 >= 28) {
            s47Var = new t47(context, str, bundle);
            this.b = s47Var;
        } else {
            s47Var = new s47(context, str, bundle);
            this.b = s47Var;
        }
        Looper myLooper = Looper.myLooper();
        H(new m47((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        s47Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new cf3(context, this);
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(mb3.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % ex7.n1;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % ex7.n1;
    }

    public static Task f(Context context, Intent intent, boolean z) {
        s4g s4gVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            s4gVar = e;
            if (s4gVar == null) {
                s4gVar = new s4g(context);
                e = s4gVar;
            }
        }
        if (!z) {
            return s4gVar.b(intent).continueWith(new lc((byte) 1), new bs3((byte) 26));
        }
        if (zia.r().x(context)) {
            qjg.c(context, s4gVar, intent);
        } else {
            s4gVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean g(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = nu8.F(i);
        if (F != 0) {
            if (F == 1) {
                return charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(charAt2) >= 0;
            }
            if (F == 2) {
                if (charAt2 != 241) {
                    int i3 = i2 + 1;
                    return i3 < charSequence.length() && charAt2 >= '0' && charAt2 <= '9' && (charAt = charSequence.charAt(i3)) >= '0' && charAt <= '9';
                }
            }
        }
        if (charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(charAt2) >= 0) {
        }
    }

    public static km2 t(km2 km2Var, List list) {
        km2Var.getClass();
        Map map = km2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new km2(hashMap);
    }

    @Override // br2
    public final void A(long j) {
        ((e) this.b).presentFragment(yv1.ra(j));
        ((uq2) this.c).dismiss();
    }

    public final void B(long j, File file) {
        synchronized (((v40) this.c).c) {
            ((v40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void C(long j, File file) {
        synchronized (((v40) this.c).c) {
            ((v40) this.c).d.put(Long.valueOf(j), file);
        }
        ((v40) this.c).a.post(new u40(this, j, (mv6) this.b, file, (byte) 1));
    }

    public final void D(km2 km2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                cze.e();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!t(km2Var, list).equals(t((km2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = km2Var;
    }

    public final boolean E(g9 g9Var, p97 p97Var) {
        ViewGroup viewGroup = ((nq) this.c).N;
        WeakHashMap weakHashMap = cif.a;
        shf.c(viewGroup);
        zzf zzfVar = (zzf) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) zzfVar.b;
        bqb p = zzfVar.p(g9Var);
        qva qvaVar = (qva) zzfVar.e;
        Menu menu = (Menu) qvaVar.get(p97Var);
        if (menu == null) {
            menu = new na7((Context) zzfVar.c, p97Var);
            qvaVar.put(p97Var, menu);
        }
        return callback.onPrepareActionMode(p, menu);
    }

    public final void F(ts4 ts4Var) {
        xk0 xk0Var = (xk0) this.c;
        q8b q8bVar = (q8b) this.b;
        int i = ts4Var.b;
        if (i == 0) {
            xk0Var.execute(new trg((Object) q8bVar, (Object) ts4Var.a, (byte) 3));
        } else {
            xk0Var.execute(new bx(q8bVar, i));
        }
    }

    public final Task G(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        lc lcVar = (lc) this.c;
        boolean z = kyh.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(lcVar, new j93(context, intent, (byte) 3)).continueWithTask(lcVar, new ii((Object) context, (Object) intent, z2, (byte) 7)) : f(context, intent, z2);
    }

    public final void H(p47 p47Var, Handler handler) {
        s47 s47Var = (s47) this.b;
        synchronized (s47Var.d) {
            s47Var.l = p47Var;
            s47Var.a.setCallback((o47) p47Var.e, handler);
            p47Var.d0(s47Var, handler);
        }
    }

    public final void I(e17 e17Var) {
        s47 s47Var = (s47) this.b;
        s47Var.i = e17Var;
        MediaSession mediaSession = s47Var.a;
        Bundle bundle = e17Var.a;
        MediaMetadata mediaMetadata = e17Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) e17.c.get(str);
                    if (num == null) {
                        num = -1;
                    }
                    int intValue = num.intValue();
                    if (intValue == 0) {
                        builder.putLong(str, bundle.getLong(str));
                    } else if (intValue == 1) {
                        builder.putText(str, bundle.getCharSequence(str));
                    } else if (intValue == 2) {
                        builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                    } else if (intValue != 3) {
                        Object obj = bundle.get(str);
                        if (obj == null || (obj instanceof CharSequence)) {
                            builder.putText(str, (CharSequence) obj);
                        } else if (obj instanceof Long) {
                            builder.putLong(str, ((Long) obj).longValue());
                        }
                    } else {
                        builder.putRating(str, (Rating) bundle.getParcelable(str));
                    }
                }
            } catch (RuntimeException e2) {
                tgg.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            e17Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void J(vp8 vp8Var) {
        RemoteCallbackList remoteCallbackList;
        s47 s47Var = (s47) this.b;
        s47Var.g = vp8Var;
        synchronized (s47Var.d) {
            int beginBroadcast = s47Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = s47Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((yq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(vp8Var);
                } catch (RemoteException | SecurityException e2) {
                    tgg.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = s47Var.a;
        PlaybackState playbackState = vp8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(vp8Var.a, vp8Var.b, vp8Var.d, vp8Var.n);
            builder.setBufferedPosition(vp8Var.c);
            builder.setActions(vp8Var.e);
            builder.setErrorMessage(vp8Var.h);
            for (up8 up8Var : vp8Var.r) {
                up8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(up8Var.a, up8Var.b, up8Var.c);
                builder2.setExtras(up8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(vp8Var.s);
            builder.setExtras(vp8Var.w);
            playbackState = builder.build();
            vp8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void K(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((a57) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    tgg.e("MediaSessionCompat", zt6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        s47 s47Var = (s47) this.b;
        MediaSession mediaSession = s47Var.a;
        s47Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            a57 a57Var = (a57) obj2;
            MediaSession.QueueItem queueItem = a57Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(a57Var.a.a(), a57Var.b);
                a57Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final e0f L(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                tgg.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new fs3();
            }
            if (i == iArr[i2]) {
                return ((w2a[]) this.c)[i2];
            }
            i2++;
        }
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    public final void M() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((z75) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override // br2
    public final void O() {
        uq2 uq2Var = (uq2) this.c;
        uq2Var.u1.d.j3.O(true);
        uq2Var.t1.d.j3.O(true);
    }

    @Override // q22
    public final boolean Z() {
        return false;
    }

    @Override // f91
    public final void a(m81 m81Var, w81 w81Var, boolean z) {
        oi3 oi3Var = (oi3) this.c;
        ni3 ni3Var = oi3Var.R1;
        if (w81Var != null) {
            ((x81) this.b).i(w81Var);
            oi3Var.Y1.e();
            x81 x81Var = oi3Var.a2;
            eb5[] eb5VarArr = oi3Var.V1;
            oi2[] oi2VarArr = oi3Var.W1;
            oi2 oi2Var = oi2VarArr[0];
            if (oi2Var != null) {
                eb5 eb5Var = eb5VarArr[0];
                boolean z2 = x81Var.m;
                eb5Var.b = z2;
                oi2Var.c(z2, true);
            }
            oi2 oi2Var2 = oi2VarArr[1];
            if (oi2Var2 != null) {
                eb5 eb5Var2 = eb5VarArr[1];
                boolean z3 = x81Var.n;
                eb5Var2.b = z3;
                oi2Var2.c(z3, true);
            }
            oi2 oi2Var3 = oi2VarArr[2];
            if (oi2Var3 != null) {
                eb5 eb5Var3 = eb5VarArr[2];
                boolean z4 = x81Var.o;
                eb5Var3.b = z4;
                oi2Var3.c(z4, true);
            }
            oi2 oi2Var4 = oi2VarArr[3];
            if (oi2Var4 != null) {
                eb5 eb5Var4 = eb5VarArr[3];
                boolean z5 = x81Var.p;
                eb5Var4.b = z5;
                oi2Var4.c(z5, true);
            }
            oi2 oi2Var5 = oi2VarArr[4];
            if (oi2Var5 != null) {
                eb5 eb5Var5 = eb5VarArr[4];
                boolean z6 = x81Var.q;
                eb5Var5.b = z6;
                oi2Var5.c(z6, true);
            }
            oi3Var.U1.a(ni3Var.d(), true);
            ni3Var.c(true);
        }
    }

    @Override // br2
    public final void close() {
        ((uq2) this.c).m1.E(0);
    }

    @Override // g55
    public final EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h = agg.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h);
        return h;
    }

    @Override // he2
    public final void dismiss() {
        switch (this.a) {
            case 13:
                ((h16) this.b).v();
                break;
            default:
                ((oi3) this.c).dismiss();
                break;
        }
    }

    @Override // ic6
    public final void e() {
        ((ob2) this.c).l0(true);
    }

    @Override // g55
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = agg.e;
        if (i == 3 || i == 10) {
            iArr = agg.a;
        } else {
            if (i != 7 && i != 6) {
                ej6.j(mob.j(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = agg.b;
            if (!z) {
                if (i == 6) {
                    if (!agg.s()) {
                        throw new p55("BT.2020 PQ OpenGL output isn't supported.");
                    }
                    iArr2 = agg.c;
                } else {
                    if (!agg.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        throw new p55("BT.2020 HLG OpenGL output isn't supported.");
                    }
                    iArr2 = agg.d;
                }
            }
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, agg.q(eGLDisplay, iArr), obj, iArr2, 0);
        agg.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override // ic6
    public final void i() {
        ob2 ob2Var = (ob2) this.c;
        c06 c06Var = new c06((Context) this.b, ob2Var.p0, ob2Var.c0, ob2Var.s0, ob2Var, ob2Var.d0, true, qe2.T(ob2Var.b0));
        ob2Var.t0 = c06Var;
        c06Var.show();
    }

    @Override // g55
    public final n55 j(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        agg.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        agg.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        agg.d();
        return new n55(i, iArr[0], i2, i3);
    }

    @Override // q22
    public final void k(o1 o1Var) {
        ex7.f(((i92) this.c).M).d(o1Var);
    }

    @Override // mx3
    public final void l() {
        ((ex3) this.c).b(((ox3) this.b).getText());
    }

    @Override // g55
    public final EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return agg.i(eGLContext, eGLDisplay);
    }

    @Override // he2
    public final void p() {
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        yv1Var.Zc(true);
        v41.A(yv1Var, yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null), yv1Var.Na).j();
    }

    public final void q(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str;
        int i9 = i2 + 1;
        boolean z = i9 >= charSequence.length();
        int[] iArr = {1, 2};
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 5;
        for (int i13 = 1; i10 <= i13; i13 = 1) {
            if (g(iArr[i10], i2, charSequence)) {
                int i14 = iArr[i10];
                if (i != i14) {
                    i5 = i9;
                    if (i14 == i13) {
                        i6 = 4;
                        str = "A";
                    } else if (i14 == 2) {
                        i6 = 4;
                        str = "B";
                    } else if (i14 != 3) {
                        i6 = 4;
                        if (i14 != 4) {
                            throw null;
                        }
                        str = "NONE";
                    } else {
                        i6 = 4;
                        str = "C";
                    }
                    if (str.equals("A")) {
                        i8 = 1;
                    } else if (str.equals("B")) {
                        i8 = 2;
                    } else if (str.equals("C")) {
                        i8 = 3;
                    } else if (str.equals("SHIFT")) {
                        i8 = i6;
                    } else if (str.equals("NONE")) {
                        i8 = 5;
                    } else {
                        ej6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i8 = 0;
                    }
                    i7 = 2;
                } else {
                    i5 = i9;
                    i6 = 4;
                    i7 = 1;
                    i8 = 5;
                }
                if (!z) {
                    i7 += ((int[][]) this.b)[nu8.F(iArr[i10])][i5];
                }
                if (i7 < i11) {
                    i11 = i7;
                    i12 = i8;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int i15 = !z ? ((int[][]) this.b)[nu8.F(i)][i5] + 2 : 2;
                    if (i15 < i11) {
                        i11 = i15;
                        i12 = i6;
                    }
                }
            } else {
                i5 = i9;
            }
            i10++;
            i9 = i5;
        }
        if (g(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i16 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i16 < charSequence.length()) {
                i3 += ((int[][]) this.b)[2][i16];
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            dn7.i(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        } else {
            ((int[][]) this.b)[nu8.F(i)][i2] = i11;
            ((int[][]) this.c)[nu8.F(i)][i2] = i12;
        }
    }

    @Override // he2
    public final void r() {
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        if (yv1Var.q6 == 0 || yv1Var.k4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", yv1Var.q6);
        if (yv1Var.b() != 0) {
            bundle.putLong("topic_id", yv1Var.b());
        }
        yv1Var.presentFragment(new j59(bundle, yv1Var.Na));
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        fs9 fs9Var = ((i92) this.c).N;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            nm0 nm0Var = fs9Var.m4;
            fs9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof bw6)) {
                    i4++;
                } else if (nm0Var != null) {
                    fs9Var.Y1(nm0Var, (bw6) obj);
                } else {
                    fs9Var.j2((bw6) obj);
                }
            }
        }
        fs9Var.m4 = null;
        w22Var.W(true);
    }

    @Override // g55
    public final void s(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            agg.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        agg.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        agg.c("Error terminating display");
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        u03 u03Var = (u03) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            q83 q83Var = u03Var.b;
            if (booleanValue) {
                q83Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((e23) u03Var.e.b, new kq6(this, (byte) 25));
            }
            rfe.b("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        bi4 bi4Var = u03Var.g;
        Iterator it = bi4.e(((File) bi4Var.c).listFiles(u03.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        bi4 bi4Var2 = u03Var.m.b.b;
        c23.b(bi4.e(((File) bi4Var2.e).listFiles()));
        c23.b(bi4.e(((File) bi4Var2.f).listFiles()));
        c23.b(bi4.e(((File) bi4Var2.h).listFiles()));
        u03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    ol0 ol0Var = (ol0) this.c;
                    if (ol0Var == null) {
                        ol0Var = ((d57) this.b).F();
                        this.c = ol0Var;
                    }
                    return ol0Var.toString();
                } catch (nw7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u(ub3 ub3Var) {
        synchronized (ub3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new m50(this, ub3Var, (byte) 0));
        }
    }

    public final void v() {
        b62 b62Var = (b62) this.c;
        if (b62Var.Y0 == this.b) {
            b62Var.Y0 = null;
            b62Var.X0 = false;
        }
    }

    @Override // he2
    public final void w() {
        int i;
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        i = ((e) yv1Var).currentAccount;
        SharedPreferences sharedPreferences = mk7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + dz7.p(yv1Var.q6, yv1Var.b(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + dz7.p(yv1Var.q6, yv1Var.b(), false), z2).apply();
        if (v41.a(yv1Var)) {
            v41.S(z ? 1 : 0, yv1Var.getResourceProvider(), yv1Var).j();
        }
        yv1Var.Td(false);
    }

    public final mq7 x(int i, long j, boolean z) {
        j75 j75Var = (j75) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray z2 = j75Var.z(j, 0L);
        mq7 mq7Var = (mq7) (z2 != null ? z2.get(j2) : null);
        if (mq7Var != null || !z) {
            return mq7Var;
        }
        mq7 mq7Var2 = new mq7();
        j75Var.J(j, 0L, j2, mq7Var2);
        return mq7Var2;
    }

    public final void y(g9 g9Var) {
        zzf zzfVar = (zzf) this.b;
        ((ActionMode.Callback) zzfVar.b).onDestroyActionMode(zzfVar.p(g9Var));
        nq nqVar = (nq) this.c;
        if (nqVar.I != null) {
            nqVar.f.getDecorView().removeCallbacks(nqVar.J);
        }
        if (nqVar.H != null) {
            ujf ujfVar = nqVar.K;
            if (ujfVar != null) {
                ujfVar.b();
            }
            ujf a = cif.a(nqVar.H);
            a.a(0.0f);
            nqVar.K = a;
            a.d(new dq(this, (byte) 2));
        }
        nqVar.y = null;
        ViewGroup viewGroup = nqVar.N;
        WeakHashMap weakHashMap = cif.a;
        shf.c(viewGroup);
        nqVar.y();
    }

    @Override // he2
    public final void z(int i) {
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        if (i != 0) {
            yv1Var.getNotificationsController().H(yv1Var.q6, i, yv1Var.b());
            if (v41.a(yv1Var)) {
                v41.z(yv1Var, 5, i, yv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null)) {
            yv1Var.Zc(true);
        }
        if (v41.a(yv1Var)) {
            v41.z(yv1Var, 4, i, yv1Var.getResourceProvider()).j();
        }
    }

    @Override // q22
    public final void B0() {
    }

    @Override // f91
    public final void M0() {
    }

    @Override // ic6
    public final void c() {
    }

    @Override // f91
    public final void clear() {
    }

    @Override // ic6
    public final void m() {
    }

    @Override // he2
    public final void n() {
    }

    @Override // q22
    public final void o0() {
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }

    public /* synthetic */ c57(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ c57(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public c57(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new j75((byte) 13);
                this.c = new SparseIntArray();
                break;
            case 24:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                break;
            case 27:
                int i = rv5.c;
                this.c = new mwa(-2);
                this.b = new dv5(4);
                break;
            case 29:
                this.b = new HashMap();
                this.c = km2.b;
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new o8g(this);
                break;
        }
    }

    public c57(d57 d57Var) {
        this.a = (byte) 8;
        this.b = d57Var;
    }

    public c57(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = context.getApplicationContext();
                this.c = new ic3((byte) 16);
                break;
            default:
                this.b = context;
                this.c = new lc((byte) 1);
                break;
        }
    }

    public c57(g93 g93Var) {
        this.a = (byte) 21;
        f51 f51Var = new f51((byte) 0);
        f51Var.c = new yji((byte) 18);
        this.c = f51Var;
        this.b = g93Var;
    }

    public c57(Set set) {
        this.a = (byte) 27;
        wyh.q(!set.isEmpty());
        wyh.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", ly3.e.containsAll(set));
        this.c = rv5.q(set);
        this.b = new dv5(4);
    }

    public c57(List list) {
        this.a = (byte) 27;
        int i = rv5.c;
        this.c = new mwa(-2);
        dv5 dv5Var = new dv5(4);
        dv5Var.d(list);
        this.b = dv5Var;
    }

    public c57(Handler handler, q50 q50Var) {
        this.a = (byte) 6;
        if (q50Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = q50Var;
    }

    public /* synthetic */ c57(byte b, boolean z) {
        this.a = b;
    }

    public c57(x14 x14Var) {
        this.a = (byte) 28;
        this.c = x14Var;
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
