// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uy6 implements e1a, vc2, np2, SuccessContinuation, c99, mi5, zy8, jn4 {
    public static b6d e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public uy6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        ky6 ky6Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            kr5.i("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = r17.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                bid.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                bid.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            ky6Var = new py6(context, str, bundle);
            this.b = ky6Var;
        } else if (i2 >= 29) {
            ky6Var = new ny6(context, str, bundle);
            this.b = ky6Var;
        } else if (i2 >= 28) {
            ky6Var = new ly6(context, str, bundle);
            this.b = ky6Var;
        } else {
            ky6Var = new ky6(context, str, bundle);
            this.b = ky6Var;
        }
        Looper myLooper = Looper.myLooper();
        K(new ey6((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        ky6Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new hk4(context, this);
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(a73.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static Task e(Context context, Intent intent, boolean z) {
        b6d b6dVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            b6dVar = e;
            if (b6dVar == null) {
                b6dVar = new b6d(context);
                e = b6dVar;
            }
        }
        if (!z) {
            return b6dVar.b(intent).continueWith(new hc((byte) 1), new bv3((byte) 20));
        }
        if (hba.v().x(context)) {
            zkd.c(context, b6dVar, intent);
        } else {
            b6dVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean j(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = km8.F(i);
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

    public static boolean r(Editable editable, KeyEvent keyEvent, boolean z) {
        pac[] pacVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (pacVarArr = (pac[]) editable.getSpans(selectionStart, selectionEnd, pac.class)) != null && pacVarArr.length > 0) {
                for (pac pacVar : pacVarArr) {
                    int spanStart = editable.getSpanStart(pacVar);
                    int spanEnd = editable.getSpanEnd(pacVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0075, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0068, code lost:
    
        if (r11 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0094, code lost:
    
        if (r10 != (-1)) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean v(ux3 ux3Var, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z2 = true;
                                    }
                                } else if (!z2) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                pac[] pacVarArr = (pac[]) editable.getSpans(selectionStart, min, pac.class);
                if (pacVarArr != null && pacVarArr.length > 0) {
                    for (pac pacVar : pacVarArr) {
                        int spanStart = editable.getSpanStart(pacVar);
                        int spanEnd = editable.getSpanEnd(pacVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    ux3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    ux3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final void C(long j, byte[] bArr) {
        u20 u20Var = (u20) this.c;
        if (u20Var.g) {
            u20Var.g = false;
            u20Var.b.h();
            return;
        }
        h30 h30Var = u20Var.b;
        h30Var.getClass();
        h30.q();
        f30 f30Var = h30Var.z;
        File file = (h30Var.G != 5 || f30Var == null) ? null : f30Var.b;
        xo6 xo6Var = (xo6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = xo6Var.a;
            String[] strArr = MediaController.W1;
            yc4.e("AudioRecorderV2 failed", illegalStateException);
            ep7.f(mediaController.i1).k(ep7.m2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = xo6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.L0(file, j, bArr);
        ot6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, jt6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        ep7.f(mediaController2.i1).k(ep7.o2, new Object[0]);
        ep7.f(mediaController2.i1).k(ep7.s2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.c0(false);
        MediaController.m0(false);
    }

    public final void E(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        op5 q = op5.q(hashSet);
        hashSet.clear();
        mp5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            cb3 cb3Var = (cb3) listIterator.next();
            cb3Var.getClass();
            cb3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void F(xo4 xo4Var) {
        zi0 zi0Var = (zi0) this.c;
        gh9 gh9Var = (gh9) this.b;
        int i = xo4Var.b;
        if (i == 0) {
            zi0Var.execute(new ftd(gh9Var, xo4Var.a, (byte) 3));
        } else {
            zi0Var.execute(new sv(gh9Var, i));
        }
    }

    public final void G(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final Task H(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        hc hcVar = (hc) this.c;
        boolean z = pye.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(hcVar, new r73(context, intent, (byte) 4)).continueWithTask(hcVar, new ah((Object) context, (Object) intent, z2, (byte) 7)) : e(context, intent, z2);
    }

    @Override // np2
    public final void I(long j) {
        ((e) this.b).presentFragment(cv1.ga(j));
        ((gp2) this.c).dismiss();
    }

    public final void J(cb3 cb3Var) {
        ((HashSet) this.b).add(cb3Var);
        if (((cb3) this.c) != null) {
            return;
        }
        this.c = cb3Var;
        l64 d2 = cb3Var.b.d();
        cb3Var.z = d2;
        ab3 ab3Var = cb3Var.s;
        String str = xec.a;
        d2.getClass();
        ab3Var.getClass();
        ab3Var.obtainMessage(1, new bb3(nb6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    public final void K(hy6 hy6Var, Handler handler) {
        ky6 ky6Var = (ky6) this.b;
        synchronized (ky6Var.d) {
            ky6Var.l = hy6Var;
            ky6Var.a.setCallback((gy6) hy6Var.e, handler);
            hy6Var.d0(ky6Var, handler);
        }
    }

    public final void L(boolean z) {
        kz3 kz3Var = (kz3) ((th2) ((wj6) this.c).b).c;
        if (kz3Var.c != z) {
            if (kz3Var.b != null) {
                px3 a = px3.a();
                jz3 jz3Var = kz3Var.b;
                a.getClass();
                cze.a(jz3Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(jz3Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            kz3Var.c = z;
            if (z) {
                kz3.a(kz3Var.a, px3.a().b());
            }
        }
    }

    public final void M(tu6 tu6Var) {
        ky6 ky6Var = (ky6) this.b;
        ky6Var.i = tu6Var;
        MediaSession mediaSession = ky6Var.a;
        Bundle bundle = tu6Var.a;
        MediaMetadata mediaMetadata = tu6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) tu6.c.get(str);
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
                bid.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            tu6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void N(uh8 uh8Var) {
        RemoteCallbackList remoteCallbackList;
        ky6 ky6Var = (ky6) this.b;
        ky6Var.g = uh8Var;
        synchronized (ky6Var.d) {
            int beginBroadcast = ky6Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = ky6Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((il5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(uh8Var);
                } catch (RemoteException | SecurityException e2) {
                    bid.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = ky6Var.a;
        PlaybackState playbackState = uh8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(uh8Var.a, uh8Var.b, uh8Var.d, uh8Var.n);
            builder.setBufferedPosition(uh8Var.c);
            builder.setActions(uh8Var.e);
            builder.setErrorMessage(uh8Var.h);
            for (th8 th8Var : uh8Var.r) {
                th8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(th8Var.a, th8Var.b, th8Var.c);
                builder2.setExtras(th8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(uh8Var.s);
            builder.setExtras(uh8Var.w);
            playbackState = builder.build();
            uh8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void O(cr8 cr8Var) {
        this.b = cr8Var;
        if (cr8Var.a() != null) {
            cr8Var.a().getClass();
            String str = cr8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void P(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((sy6) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    bid.d("MediaSessionCompat", uv6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        ky6 ky6Var = (ky6) this.b;
        MediaSession mediaSession = ky6Var.a;
        ky6Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            sy6 sy6Var = (sy6) obj2;
            MediaSession.QueueItem queueItem = sy6Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(sy6Var.a.a(), sy6Var.b);
                sy6Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void Q(ArrayList arrayList) {
        at7 at7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((zs7) arrayList.get(i)).a == 1) {
                try {
                    at7Var = new at7((zs7) arrayList.get(i));
                } catch (ys7 unused) {
                    at7Var = null;
                }
                this.c = at7Var;
            }
        }
    }

    public final void R() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((j15) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override // np2
    public final void W() {
        gp2 gp2Var = (gp2) this.c;
        gp2Var.v1.d.g3.O(true);
        gp2Var.u1.d.g3.O(true);
    }

    @Override // mi5
    public final f08 a(ii5 ii5Var, ei5 ei5Var) {
        ((w6f) this.b).getClass();
        return new th2(new li5(ii5Var, ei5Var), (List) this.c, (byte) 28);
    }

    @Override // mi5
    public final f08 c() {
        return new th2(((w6f) this.b).c(), (List) this.c, (byte) 28);
    }

    @Override // np2
    public final void close() {
        ((gp2) this.c).n1.F(0);
    }

    @Override // c99
    public final boolean d(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 22:
                dk3 dk3Var = (dk3) this.c;
                if (view instanceof xf3) {
                    xf3 xf3Var = (xf3) view;
                    if (xf3Var.o2) {
                        dk3Var.h5(xf3Var.getDialogId(), view);
                        return true;
                    }
                }
                rj3 rj3Var = dk3Var.A0;
                if (rj3Var != null && rj3Var.getVisibility() == 0 && dk3Var.A0.n) {
                    return false;
                }
                return dk3Var.C4(view, i, f2, ((ck3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                av3 av3Var = (av3) this.c;
                if (av3Var.getParentActivity() != null && (view instanceof zd5)) {
                    ((ImageView) view.getTag(R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(av3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{sc6.M0(2131751555, null)}, new vu3(this, i, b));
                        av3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // vc2
    public final void dismiss() {
        ((gv5) this.b).v();
    }

    @Override // c99
    public final void f() {
        switch (this.a) {
            case 22:
                Point point = gl.q;
                if (point.x > point.y) {
                    ((dk3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    public final ei0 g() {
        if (((cr8) this.b) != null) {
            return new ei0(this);
        }
        m6d.h("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // az8
    public final Object get() {
        Context context = (Context) ((jj3) this.b).b;
        vx2 vx2Var = (vx2) ((jj3) this.c).b;
        context.getClass();
        vx2Var.getClass();
        return fk4.a(pmf.d, new r29((Object) new wx2((byte) 1), (byte) 3), uge.a(vx2Var), new ek4(context, (byte) 0));
    }

    @Override // e1a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // c99
    public final void h(float f2) {
        switch (this.a) {
            case 22:
                Point point = gl.q;
                if (point.x > point.y) {
                    ((dk3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // e1a
    public final int i0() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r6.k(r7, r0) != r5) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // jn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(kn4 kn4Var, ix2 ix2Var) {
        pn4 pn4Var;
        int i;
        Throwable th;
        pu9 pu9Var;
        uy6 uy6Var;
        if (ix2Var instanceof pn4) {
            pn4Var = (pn4) ix2Var;
            int i2 = pn4Var.b;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pn4Var.b = i2 - TLObject.FLAG_31;
                Object obj = pn4Var.a;
                i = pn4Var.b;
                ey2 ey2Var = ey2.a;
                if (i != 0) {
                    k0f.b(obj);
                    pu9 pu9Var2 = new pu9(kn4Var, pn4Var.getContext());
                    try {
                        d83 d83Var = (d83) this.b;
                        try {
                            pn4Var.d = this;
                            pn4Var.e = kn4Var;
                            pn4Var.f = pu9Var2;
                            pn4Var.b = 1;
                            if (d83Var.invoke(pu9Var2, pn4Var) != ey2Var) {
                                uy6Var = this;
                                pu9Var = pu9Var2;
                            }
                            return ey2Var;
                        } catch (Throwable th2) {
                            th = th2;
                            pu9Var = pu9Var2;
                            pu9Var.releaseIntercepted();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            k0f.b(obj);
                            return xbc.a;
                        }
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    pu9Var = pn4Var.f;
                    kn4Var = pn4Var.e;
                    uy6Var = pn4Var.d;
                    try {
                        k0f.b(obj);
                    } catch (Throwable th4) {
                        th = th4;
                        pu9Var.releaseIntercepted();
                        throw th;
                    }
                }
                pu9Var.releaseIntercepted();
                jn4 jn4Var = (jn4) uy6Var.c;
                pn4Var.d = null;
                pn4Var.e = null;
                pn4Var.f = null;
                pn4Var.b = 2;
            }
        }
        pn4Var = new pn4(this, ix2Var);
        Object obj2 = pn4Var.a;
        i = pn4Var.b;
        ey2 ey2Var2 = ey2.a;
        if (i != 0) {
        }
        pu9Var.releaseIntercepted();
        jn4 jn4Var2 = (jn4) uy6Var.c;
        pn4Var.d = null;
        pn4Var.e = null;
        pn4Var.f = null;
        pn4Var.b = 2;
    }

    @Override // vc2
    public final void l() {
        ((gv5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        cv1Var.Gc(true);
        e31.A(cv1Var, cv1Var.getMessagesController().p2(cv1Var.l6, cv1Var.c(), null), cv1Var.Ca).j();
    }

    @Override // vc2
    public final void m() {
        ((gv5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        if (cv1Var.l6 == 0 || cv1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", cv1Var.l6);
        if (cv1Var.c() != 0) {
            bundle.putLong("topic_id", cv1Var.c());
        }
        cv1Var.presentFragment(new fx8(bundle, cv1Var.Ca));
    }

    @Override // vc2
    public final void n() {
        int i;
        ((gv5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        i = ((e) cv1Var).currentAccount;
        SharedPreferences sharedPreferences = ce7.s1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + dr7.p(cv1Var.l6, cv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + dr7.p(cv1Var.l6, cv1Var.c(), false), z2).apply();
        if (e31.a(cv1Var)) {
            e31.S(z ? 1 : 0, cv1Var.getResourceProvider(), cv1Var).j();
        }
        cv1Var.xd(false);
    }

    @Override // e1a
    public final void o(boolean z, float f2) {
        yk0.m1 = f2;
        ((TextView) this.b).setText("Saturation " + (f2 * 5.0f));
        jpa jpaVar = ((yk0) this.c).l1;
        jpaVar.M();
        jpaVar.L();
    }

    @Override // vc2
    public final void p(int i) {
        ((gv5) this.b).v();
        cv1 cv1Var = (cv1) this.c;
        if (i != 0) {
            cv1Var.getNotificationsController().H(cv1Var.l6, i, cv1Var.c());
            if (e31.a(cv1Var)) {
                e31.z(cv1Var, 5, i, cv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (cv1Var.getMessagesController().p2(cv1Var.l6, cv1Var.c(), null)) {
            cv1Var.Gc(true);
        }
        if (e31.a(cv1Var)) {
            e31.z(cv1Var, 4, i, cv1Var.getResourceProvider()).j();
        }
    }

    public final boolean q(int i) {
        return ((hl4) this.b).a.get(i);
    }

    public final int s(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[km8.F(i)][i2];
        if (i8 > 0) {
            return i8;
        }
        int i9 = i2 + 1;
        boolean z2 = i9 >= charSequence.length();
        int[] iArr = {1, 2};
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 5;
        for (int i13 = 1; i10 <= i13; i13 = 1) {
            if (j(iArr[i10], i2, charSequence)) {
                int i14 = iArr[i10];
                if (i != i14) {
                    z = z2;
                    if (i14 == i13) {
                        i5 = 4;
                        str = "A";
                    } else if (i14 == 2) {
                        i5 = 4;
                        str = "B";
                    } else if (i14 != 3) {
                        i5 = 4;
                        if (i14 != 4) {
                            throw null;
                        }
                        str = "NONE";
                    } else {
                        i5 = 4;
                        str = "C";
                    }
                    if (str.equals("A")) {
                        i7 = 1;
                    } else if (str.equals("B")) {
                        i7 = 2;
                    } else if (str.equals("C")) {
                        i7 = 3;
                    } else if (str.equals("SHIFT")) {
                        i7 = i5;
                    } else if (str.equals("NONE")) {
                        i7 = 5;
                    } else {
                        kr5.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i7 = 0;
                    }
                    i6 = 2;
                } else {
                    z = z2;
                    i5 = 4;
                    i6 = 1;
                    i7 = 5;
                }
                if (!z) {
                    i6 += s(iArr[i10], i9, charSequence);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int s = !z ? s(i, i9, charSequence) + 2 : 2;
                    if (s < i11) {
                        i11 = s;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (j(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i15 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i15 < charSequence.length()) {
                i3 += s(3, i15, charSequence);
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            uj4.g(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[km8.F(i)][i2] = i11;
        ((int[][]) this.c)[km8.F(i)][i2] = i12;
        return i11;
    }

    public final byte[] t(o54 o54Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(o54Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(o54Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(o54Var.c);
            dataOutputStream.writeLong(o54Var.d);
            dataOutputStream.write(o54Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            wtb.m(e2);
            return null;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        hz2 hz2Var = (hz2) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            y63 y63Var = hz2Var.b;
            if (booleanValue) {
                y63Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((r03) hz2Var.e.b, new wj6(this, (byte) 21));
            }
            wtb.i("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        ce4 ce4Var = hz2Var.g;
        Iterator it = ce4.e(((File) ce4Var.c).listFiles(hz2.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        ce4 ce4Var2 = hz2Var.m.b.b;
        p03.b(ce4.e(((File) ce4Var2.e).listFiles()));
        p03.b(ce4.e(((File) ce4Var2.f).listFiles()));
        p03.b(ce4.e(((File) ce4Var2.g).listFiles()));
        hz2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final KeyListener u(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof xx3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new xx3(keyListener);
    }

    public final boolean w(CharSequence charSequence, int i, int i2, yx3 yx3Var) {
        if (yx3Var.c == 0) {
            nb3 nb3Var = (nb3) this.c;
            fh7 b = yx3Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            nb3Var.getClass();
            ThreadLocal threadLocal = nb3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = nb3Var.a;
            String sb2 = sb.toString();
            int i3 = dx7.a;
            yx3Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return yx3Var.c == 2;
    }

    public final void y(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, e49.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            L(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final ux3 z(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        wj6 wj6Var = (wj6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            th2 th2Var = (th2) wj6Var.b;
            if (!(inputConnection instanceof ux3)) {
                inputConnection = new ux3((EditText) th2Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (ux3) inputConnection2;
    }

    private final void A() {
    }

    @Override // vc2
    public final void i() {
    }

    @Override // e1a
    public final void x() {
    }

    private final void B(float f2) {
    }

    public /* synthetic */ uy6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ uy6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public uy6(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 19:
                this.b = new HashSet();
                break;
            case 25:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new y9d(this);
                break;
        }
    }

    public uy6(EditText editText) {
        this.a = (byte) 4;
        this.b = editText;
        this.c = new wj6(editText);
    }

    public uy6(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = context;
                this.c = null;
                break;
            default:
                this.b = context;
                this.c = new hc((byte) 1);
                break;
        }
    }

    public uy6(o73 o73Var) {
        this.a = (byte) 18;
        o31 o31Var = new o31((byte) 0);
        o31Var.c = new rlf((byte) 17);
        this.c = o31Var;
        this.b = o73Var;
    }

    public uy6(hl4 hl4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = hl4Var;
        SparseBooleanArray sparseBooleanArray = hl4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = hl4Var.a(i);
            tj tjVar = (tj) sparseArray.get(a);
            tjVar.getClass();
            sparseArray2.append(a, tjVar);
        }
        this.c = sparseArray2;
    }

    public uy6(hba hbaVar, zj2 zj2Var, nb3 nb3Var) {
        this.a = (byte) 24;
        this.b = hbaVar;
        this.c = nb3Var;
    }

    public uy6(yd3 yd3Var) {
        this.a = (byte) 20;
        this.c = yd3Var;
    }

    public /* synthetic */ uy6(byte b, boolean z) {
        this.a = b;
    }

    public uy6(av3 av3Var) {
        this.a = (byte) 23;
        this.c = av3Var;
        this.b = new Rect();
    }
}
