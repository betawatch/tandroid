// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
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
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ea7 implements ng2, sy9, bc3, gn9 {
    public static y8f e;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public ea7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        u97 u97Var;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (TextUtils.isEmpty(str)) {
            no6.j("tag must not be null or empty");
            throw null;
        }
        if (componentName == null) {
            int i = cd7.b;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (queryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else if (queryBroadcastReceivers.size() > 1) {
                flf.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
            }
            componentName = componentName2;
            if (componentName == null) {
                flf.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 37) {
            u97Var = new z97(context, str, bundle);
            this.b = u97Var;
        } else if (i2 >= 29) {
            u97Var = new x97(context, str, bundle);
            this.b = u97Var;
        } else if (i2 >= 28) {
            u97Var = new v97(context, str, bundle);
            this.b = u97Var;
        } else {
            u97Var = new u97(context, str, bundle);
            this.b = u97Var;
        }
        Looper myLooper = Looper.myLooper();
        G(new o97((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
        u97Var.a.setMediaButtonReceiver(pendingIntent);
        this.c = new yo4(context, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ea7 a(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e2) {
                e = e2;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e3) {
            e = e3;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new ea7((Object) fileChannel, (Object) fileLock, (byte) 18);
        } catch (IOException e4) {
            e = e4;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e5) {
            e = e5;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e6) {
            e = e6;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static Task b(Context context, Intent intent, boolean z) {
        y8f y8fVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            y8fVar = e;
            if (y8fVar == null) {
                y8fVar = new y8f(context);
                e = y8fVar;
            }
        }
        if (!z) {
            return y8fVar.b(intent).continueWith(new oc((byte) 1), new av3((byte) 27));
        }
        if (jqa.u().x(context)) {
            cof.c(context, y8fVar, intent);
        } else {
            y8fVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public static boolean e(Editable editable, KeyEvent keyEvent, boolean z) {
        vae[] vaeVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vaeVarArr = (vae[]) editable.getSpans(selectionStart, selectionEnd, vae.class)) != null && vaeVarArr.length > 0) {
                for (vae vaeVar : vaeVarArr) {
                    int spanStart = editable.getSpanStart(vaeVar);
                    int spanEnd = editable.getSpanEnd(vaeVar);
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
    public static boolean m(j44 j44Var, Editable editable, int i, int i2, boolean z) {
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
                vae[] vaeVarArr = (vae[]) editable.getSpans(selectionStart, min, vae.class);
                if (vaeVarArr != null && vaeVarArr.length > 0) {
                    for (vae vaeVar : vaeVarArr) {
                        int spanStart = editable.getSpanStart(vaeVar);
                        int spanEnd = editable.getSpanEnd(vaeVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    j44Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    j44Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A(i9 i9Var, te7 te7Var) {
        ViewGroup viewGroup = ((ar) this.c).N;
        WeakHashMap weakHashMap = dme.a;
        tle.c(viewGroup);
        e4f e4fVar = (e4f) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) e4fVar.b;
        kyb n = e4fVar.n(i9Var);
        y3b y3bVar = (y3b) e4fVar.e;
        Menu menu = (Menu) y3bVar.get(te7Var);
        if (menu == null) {
            menu = new rf7((Context) e4fVar.c, te7Var);
            y3bVar.put(te7Var, menu);
        }
        return callback.onPrepareActionMode(n, menu);
    }

    @Override // sy9
    public final void A0() {
        hb2 hb2Var = (hb2) this.c;
        hb2Var.v0();
        hb2Var.w0();
    }

    public final void B(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        r06 q = r06.q(hashSet);
        hashSet.clear();
        uv4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            yf3 yf3Var = (yf3) listIterator.next();
            yf3Var.getClass();
            yf3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void C(qw4 qw4Var) {
        rl0 rl0Var = (rl0) this.c;
        d79 d79Var = (d79) this.b;
        int i = qw4Var.b;
        if (i == 0) {
            rl0Var.execute(new dwf((Object) d79Var, (Object) qw4Var.a, (byte) 3));
        } else {
            rl0Var.execute(new px(d79Var, i));
        }
    }

    public final Task D(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        oc ocVar = (oc) this.c;
        boolean z = p2h.a() && context.getApplicationInfo().targetSdkVersion >= 26;
        boolean z2 = (intent.getFlags() & TLObject.FLAG_28) != 0;
        return (!z || z2) ? Tasks.call(ocVar, new ec3(context, intent, (byte) 3)).continueWithTask(ocVar, new vi((Object) context, (Object) intent, z2, (byte) 7)) : b(context, intent, z2);
    }

    public final void E(yf3 yf3Var) {
        ((HashSet) this.b).add(yf3Var);
        if (((yf3) this.c) != null) {
            return;
        }
        this.c = yf3Var;
        zc4 c = yf3Var.b.c();
        yf3Var.z = c;
        wf3 wf3Var = yf3Var.s;
        String str = ufe.a;
        c.getClass();
        wf3Var.getClass();
        wf3Var.obtainMessage(1, new xf3(in6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
    }

    public final void F() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void G(r97 r97Var, Handler handler) {
        u97 u97Var = (u97) this.b;
        synchronized (u97Var.d) {
            u97Var.l = r97Var;
            u97Var.a.setCallback((q97) r97Var.e, handler);
            r97Var.d0(u97Var, handler);
        }
    }

    public final void H(g67 g67Var) {
        u97 u97Var = (u97) this.b;
        u97Var.i = g67Var;
        MediaSession mediaSession = u97Var.a;
        Bundle bundle = g67Var.a;
        MediaMetadata mediaMetadata = g67Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) g67.c.get(str);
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
                flf.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            g67Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    @Override // sy9
    public final void H0(ry9 ry9Var, View view) {
        hb2 hb2Var = (hb2) this.c;
        w66 w66Var = new w66(hb2Var, (bqd) this.b, view, false, false, true);
        w66Var.h0 = true;
        hb2Var.W = hz9.c(w66Var, hb2Var.d.n1, hb2Var.getContext(), (bqd) this.b, ry9Var, true);
    }

    public final void I(nv8 nv8Var) {
        RemoteCallbackList remoteCallbackList;
        u97 u97Var = (u97) this.b;
        u97Var.g = nv8Var;
        synchronized (u97Var.d) {
            int beginBroadcast = u97Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = u97Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((jw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(nv8Var);
                } catch (RemoteException | SecurityException e2) {
                    flf.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = u97Var.a;
        PlaybackState playbackState = nv8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(nv8Var.a, nv8Var.b, nv8Var.d, nv8Var.n);
            builder.setBufferedPosition(nv8Var.c);
            builder.setActions(nv8Var.e);
            builder.setErrorMessage(nv8Var.h);
            for (mv8 mv8Var : nv8Var.r) {
                mv8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(mv8Var.a, mv8Var.b, mv8Var.c);
                builder2.setExtras(mv8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(nv8Var.s);
            builder.setExtras(nv8Var.w);
            playbackState = builder.build();
            nv8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void J(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((ca7) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    flf.e("MediaSessionCompat", cz6.m(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        u97 u97Var = (u97) this.b;
        MediaSession mediaSession = u97Var.a;
        u97Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ca7 ca7Var = (ca7) obj2;
            MediaSession.QueueItem queueItem = ca7Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(ca7Var.a.a(), ca7Var.b);
                ca7Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final m4e K(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                flf.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new ev3();
            }
            if (i == iArr[i2]) {
                return ((t9a[]) this.c)[i2];
            }
            i2++;
        }
    }

    @Override // sy9
    public final void L(int i) {
        ((hb2) this.c).l0(74, i);
    }

    public final void M() {
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((zb5) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override // sy9
    public final void O() {
        hb2 hb2Var = (hb2) this.c;
        uy9 uy9Var = hb2Var.N;
        zy9 zy9Var = hb2Var.O;
        if (zy9Var != null) {
            iy9 iy9Var = uy9Var.y3;
            int i = (iy9Var != null && iy9Var.w() && uy9Var.N4()) ? 1 : 0;
            if (zy9Var.e0 == 2) {
                zy9Var.f0 = i;
            } else {
                zy9Var.g(i, true);
            }
            if (i != 0) {
                hb2Var.u0();
            }
        }
        hb2Var.x0();
    }

    @Override // sy9
    public final void V() {
        zy9 zy9Var = ((hb2) this.c).O;
        if (zy9Var != null) {
            int i = zy9Var.e0;
            if (i == 2) {
                i = 0;
            }
            zy9Var.f0 = i;
            zy9Var.e(false, false);
            zy9Var.g(2, true);
        }
    }

    @Override // sy9
    public final void Y(jw9 jw9Var, boolean z) {
        ((hb2) this.c).d.A0(jw9Var, z);
    }

    public final void c() {
        String str = (String) this.b;
        try {
            new File((File) ((sl4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // bc3
    public final dc3 createDataSource() {
        return new vf3((Context) this.b, ((lq4) this.c).createDataSource());
    }

    @Override // gn9
    public final boolean d(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 25:
                yp3 yp3Var = (yp3) this.c;
                if (view instanceof ul3) {
                    ul3 ul3Var = (ul3) view;
                    if (ul3Var.r2) {
                        yp3Var.q5(ul3Var.getDialogId(), view);
                        return true;
                    }
                }
                mp3 mp3Var = yp3Var.D0;
                if (mp3Var != null && mp3Var.getVisibility() == 0 && yp3Var.D0.n) {
                    return false;
                }
                return yp3Var.L4(view, i, f2, ((xp3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                i14 i14Var = (i14) this.c;
                if (i14Var.getParentActivity() != null && (view instanceof bp5)) {
                    ((ImageView) view.getTag(R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i14Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{oo6.M0(2131751521, null)}, new d14(this, i, b));
                        i14Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // sy9
    public final void d0() {
        hb2 hb2Var = (hb2) this.c;
        if (hb2Var.getCurrentItemTop() != hb2Var.a0) {
            hb2Var.d.q1(hb2Var, 0);
        }
        hb2Var.y0();
        hb2Var.t0();
    }

    @Override // ng2
    public final void dismiss() {
        ((w66) this.b).v();
    }

    public final void f(pe3 pe3Var) {
        synchronized (pe3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new b60(this, pe3Var, (byte) 0));
        }
    }

    @Override // sy9
    public final void f0(jn0 jn0Var) {
        hb2 hb2Var = (hb2) this.c;
        s42 s42Var = hb2Var.d;
        e eVar = s42Var.n1;
        if (eVar == null || jn0Var == null || !(jn0Var.b instanceof TL_iv.pageBlockMap) || !an.L1(eVar)) {
            return;
        }
        s42 s42Var2 = new s42(hb2Var.getContext(), s42Var.n1, false, false, false, null);
        s42Var2.g3 = new hoh((byte) 15);
        s42Var2.T0 = true;
        s42Var2.E2.setVisibility(8);
        s42Var2.y4 = new dg((Object) hb2Var, (Object) jn0Var, (Object) s42Var2, (byte) 26);
        s42Var2.v0();
        s42Var2.show();
    }

    @Override // gn9
    public final void g() {
        switch (this.a) {
            case 25:
                Point point = an.q;
                if (point.x > point.y) {
                    ((yp3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList h() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        xef xefVar = (xef) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) xefVar.b;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new cv2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // sy9
    public final void h0(int i) {
        hb2 hb2Var = (hb2) this.c;
        hb2Var.d.q1(hb2Var, i);
        hb2Var.y0();
        hb2Var.t0();
    }

    public final byte[] i(zb4 zb4Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(zb4Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(zb4Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(zb4Var.c);
            dataOutputStream.writeLong(zb4Var.d);
            dataOutputStream.write(zb4Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            mvd.j(e2);
            return null;
        }
    }

    @Override // gn9
    public final void j(float f2) {
        switch (this.a) {
            case 25:
                Point point = an.q;
                if (point.x > point.y) {
                    ((yp3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    public final xv7 k(int i, long j, boolean z) {
        h3a h3aVar = (h3a) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray B = h3aVar.B(j, 0L);
        xv7 xv7Var = (xv7) (B != null ? B.get(j2) : null);
        if (xv7Var != null || !z) {
            return xv7Var;
        }
        xv7 xv7Var2 = new xv7();
        h3aVar.R(j, 0L, j2, xv7Var2);
        return xv7Var2;
    }

    public final lf4 l(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((df3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (lf4) a.newInstance(objArr);
        } catch (Exception e3) {
            av3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override // sy9
    public final void l0(ty9 ty9Var, View view) {
        hb2 hb2Var = (hb2) this.c;
        w66 w66Var = new w66(hb2Var, (bqd) this.b, view, false, false, true);
        w66Var.h0 = true;
        e eVar = hb2Var.d.n1;
        hb2Var.getContext();
        hb2Var.W = hz9.b(w66Var, eVar, ty9Var, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[RETURN] */
    @Override // sy9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(float f2) {
        boolean z;
        zy9 zy9Var = ((hb2) this.c).O;
        if (zy9Var != null) {
            FrameLayout frameLayout = zy9Var.L;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    zy9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            zy9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    @Override // sy9
    public final void onContentChanged() {
        hb2 hb2Var = (hb2) this.c;
        zy9 zy9Var = hb2Var.O;
        if (zy9Var != null) {
            zy9Var.setSendLoading(hb2Var.N.r3());
        }
        hb2Var.s0(true);
        hb2Var.w0();
        ya2 ya2Var = hb2Var.p0;
        an.r(ya2Var);
        an.i3(ya2Var, 1000L);
    }

    @Override // ng2
    public final void p() {
        ((w66) this.b).v();
        qx1 qx1Var = (qx1) this.c;
        qx1Var.Xc(true);
        w51.A(qx1Var, qx1Var.getMessagesController().t2(qx1Var.q6, qx1Var.c(), null), qx1Var.Na).j();
    }

    @Override // sy9
    public final void p0() {
        zy9 zy9Var = ((hb2) this.c).O;
        if (zy9Var != null) {
            zy9Var.e(false, true);
            int i = zy9Var.f0;
            zy9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // sy9
    public final void q(q2a q2aVar, String str) {
        hb2 hb2Var = (hb2) this.c;
        f0e f0eVar = hb2Var.P;
        if (f0eVar == null) {
            bqd bqdVar = (bqd) this.b;
            f0eVar = new f0e(new db2((Object) this, (Object) bqdVar, (byte) 0), bqdVar);
            hb2Var.P = f0eVar;
        }
        f0eVar.k(q2aVar, str);
    }

    @Override // ng2
    public final void r() {
        ((w66) this.b).v();
        qx1 qx1Var = (qx1) this.c;
        if (qx1Var.q6 == 0 || qx1Var.k4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", qx1Var.q6);
        if (qx1Var.c() != 0) {
            bundle.putLong("topic_id", qx1Var.c());
        }
        qx1Var.presentFragment(new ob9(bundle, qx1Var.Na));
    }

    public final boolean s(CharSequence charSequence, int i, int i2, n44 n44Var) {
        if (n44Var.c == 0) {
            qg3 qg3Var = (qg3) this.c;
            bt7 b = n44Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            qg3Var.getClass();
            ThreadLocal threadLocal = qg3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = qg3Var.a;
            String sb2 = sb.toString();
            int i3 = ua8.a;
            n44Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return n44Var.c == 2;
    }

    public final void t(i9 i9Var) {
        e4f e4fVar = (e4f) this.b;
        ((ActionMode.Callback) e4fVar.b).onDestroyActionMode(e4fVar.n(i9Var));
        ar arVar = (ar) this.c;
        if (arVar.I != null) {
            arVar.f.getDecorView().removeCallbacks(arVar.J);
        }
        if (arVar.H != null) {
            une uneVar = arVar.K;
            if (uneVar != null) {
                uneVar.b();
            }
            une a = dme.a(arVar.H);
            a.a(0.0f);
            arVar.K = a;
            a.d(new qq(this, (byte) 2));
        }
        arVar.y = null;
        ViewGroup viewGroup = arVar.N;
        WeakHashMap weakHashMap = dme.a;
        tle.c(viewGroup);
        arVar.x();
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    jm0 jm0Var = (jm0) this.c;
                    if (jm0Var == null) {
                        jm0Var = ((fa7) this.b).G();
                        this.c = jm0Var;
                    }
                    return jm0Var.toString();
                } catch (y18 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override // ng2
    public final void v() {
        int i;
        ((w66) this.b).v();
        qx1 qx1Var = (qx1) this.c;
        i = ((e) qx1Var).currentAccount;
        SharedPreferences sharedPreferences = wp7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + o48.p(qx1Var.q6, qx1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + o48.p(qx1Var.q6, qx1Var.c(), false), z2).apply();
        if (w51.a(qx1Var)) {
            w51.S(z ? 1 : 0, qx1Var.getResourceProvider(), qx1Var).j();
        }
        qx1Var.Rd(false);
    }

    @Override // ng2
    public final void w(int i) {
        ((w66) this.b).v();
        qx1 qx1Var = (qx1) this.c;
        if (i != 0) {
            qx1Var.getNotificationsController().H(qx1Var.q6, i, qx1Var.c());
            if (w51.a(qx1Var)) {
                w51.z(qx1Var, 5, i, qx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (qx1Var.getMessagesController().t2(qx1Var.q6, qx1Var.c(), null)) {
            qx1Var.Xc(true);
        }
        if (w51.a(qx1Var)) {
            w51.z(qx1Var, 4, i, qx1Var.getResourceProvider()).j();
        }
    }

    public final void y(long j, File file) {
        synchronized (((k50) this.c).c) {
            ((k50) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void z(long j, File file) {
        synchronized (((k50) this.c).c) {
            ((k50) this.c).d.put(Long.valueOf(j), file);
        }
        ((k50) this.c).a.post(new j50(this, j, (q07) this.b, file, (byte) 1));
    }

    @Override // sy9
    public final w66 z0(View view) {
        hb2 hb2Var = (hb2) this.c;
        w66 w66Var = new w66(hb2Var, (bqd) this.b, view, false, false, true);
        hb2Var.W = w66Var;
        return w66Var;
    }

    private final void u() {
    }

    @Override // ng2
    public final void n() {
    }

    private final void x(float f2) {
    }

    public /* synthetic */ ea7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ea7(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new h3a((byte) 12);
                this.c = new SparseIntArray();
                break;
            case 10:
                break;
            case 21:
                this.b = new HashSet();
                break;
            case 29:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new vcf(this);
                break;
        }
    }

    public ea7(fa7 fa7Var) {
        this.a = (byte) 8;
        this.b = fa7Var;
    }

    public ea7(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                lq4 lq4Var = new lq4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = lq4Var;
                break;
            case 24:
                this.b = context;
                this.c = null;
                break;
            default:
                this.b = context;
                this.c = new oc((byte) 1);
                break;
        }
    }

    public ea7(e4f e4fVar, hoh hohVar, qg3 qg3Var) {
        this.a = (byte) 28;
        this.b = e4fVar;
        this.c = qg3Var;
    }

    public ea7(Handler handler, f60 f60Var) {
        this.a = (byte) 6;
        if (f60Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = f60Var;
    }

    public ea7(EditText editText) {
        this.a = (byte) 27;
        this.b = editText;
        x54 x54Var = new x54(editText);
        this.c = x54Var;
        editText.addTextChangedListener(x54Var);
        if (i44.b == null) {
            synchronized (i44.a) {
                if (i44.b == null) {
                    i44 i44Var = new i44();
                    try {
                        i44.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, i44.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    i44.b = i44Var;
                }
            }
        }
        editText.setEditableFactory(i44.b);
    }

    public ea7(uj3 uj3Var) {
        this.a = (byte) 23;
        this.c = uj3Var;
    }

    public /* synthetic */ ea7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ea7(df3 df3Var) {
        this.a = (byte) 22;
        this.b = df3Var;
        this.c = new AtomicBoolean(false);
    }

    public ea7(i14 i14Var) {
        this.a = (byte) 26;
        this.c = i14Var;
        this.b = new Rect();
    }
}
