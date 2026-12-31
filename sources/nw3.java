// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.session.MediaController;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nw3 implements ib9, l48, to4, m12, v86, rta, m25, b45, gk0 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public nw3(EditText editText) {
        this.a = (byte) 1;
        this.b = editText;
        b14 b14Var = new b14(editText);
        this.c = b14Var;
        editText.addTextChangedListener(b14Var);
        if (qz3.b == null) {
            synchronized (qz3.a) {
                if (qz3.b == null) {
                    qz3 qz3Var = new qz3();
                    try {
                        qz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, qz3.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    qz3.b = qz3Var;
                }
            }
        }
        editText.setEditableFactory(qz3.b);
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
    public static boolean Q(rz3 rz3Var, Editable editable, int i, int i2, boolean z) {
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
                wef[] wefVarArr = (wef[]) editable.getSpans(selectionStart, min, wef.class);
                if (wefVarArr != null && wefVarArr.length > 0) {
                    for (wef wefVar : wefVarArr) {
                        int spanStart = editable.getSpanStart(wefVar);
                        int spanEnd = editable.getSpanEnd(wefVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    rz3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    rz3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static xk2 n(xk2 xk2Var, List list) {
        xk2Var.getClass();
        Map map = xk2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new xk2(hashMap);
    }

    public static boolean p(Editable editable, KeyEvent keyEvent, boolean z) {
        wef[] wefVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (wefVarArr = (wef[]) editable.getSpans(selectionStart, selectionEnd, wef.class)) != null && wefVarArr.length > 0) {
                for (wef wefVar : wefVarArr) {
                    int spanStart = editable.getSpanStart(wefVar);
                    int spanEnd = editable.getSpanEnd(wefVar);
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

    public final void B(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.B(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // m25
    public final EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return wng.i(eGLContext, eGLDisplay);
    }

    public final void D(mr4 mr4Var, boolean z) {
        os4 os4Var = (os4) this.b;
        Context context = os4Var.w.b;
        mr4 mr4Var2 = os4Var.y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.D(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void E(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.E(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void F(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.F(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void G(mr4 mr4Var, Bundle bundle, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.G(mr4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // m12
    public final boolean G1() {
        System.currentTimeMillis();
        return true;
    }

    public final void H(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.H(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void I(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.I(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void J(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.J(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void K(String str, PrintWriter printWriter) {
        ee6 ee6Var = (ee6) this.c;
        if (ee6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            pra praVar = ee6Var.b;
            if (i >= praVar.c) {
                return;
            }
            de6 de6Var = (de6) praVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(ee6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(de6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(de6Var.l);
            qhg qhgVar = de6Var.l;
            String concat2 = concat.concat("  ");
            qhgVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(qhgVar.a);
            if (qhgVar.b || qhgVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(qhgVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(qhgVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (qhgVar.c || qhgVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(qhgVar.c);
                printWriter.print(" mReset=");
                printWriter.println(qhgVar.d);
            }
            if (qhgVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(qhgVar.g);
                printWriter.print(" waiting=");
                qhgVar.g.getClass();
                printWriter.println(false);
            }
            if (qhgVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(qhgVar.h);
                printWriter.print(" waiting=");
                qhgVar.h.getClass();
                printWriter.println(false);
            }
            if (de6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(de6Var.n);
                t41 t41Var = de6Var.n;
                String concat3 = concat.concat("  ");
                t41Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(t41Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            qhg qhgVar2 = de6Var.l;
            Object obj = de6Var.e;
            Object obj2 = obj != hn7.k ? obj : null;
            qhgVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(concat);
            printWriter.print("mStarted=");
            printWriter.println(de6Var.c > 0);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory L(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    @Override // m25
    public final void M(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            wng.k(eGLContext, eGLDisplay);
        }
    }

    public final File N() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((rk4) this.c).d() + ".json";
                    rk4 rk4Var = (rk4) this.c;
                    rk4Var.a();
                    File file = new File(rk4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    rk4 rk4Var2 = (rk4) this.c;
                    rk4Var2.a();
                    File file2 = new File(rk4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final synchronized Map O() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final ss6 P() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new us6(transportControls) : i >= 24 ? new ts6(transportControls) : new ss6(transportControls);
    }

    public final boolean R(CharSequence charSequence, int i, int i2, vz3 vz3Var) {
        if (vz3Var.c == 0) {
            gc3 gc3Var = (gc3) this.c;
            lj7 b = vz3Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            gc3Var.getClass();
            ThreadLocal threadLocal = gc3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = gc3Var.a;
            String sb2 = sb.toString();
            int i3 = j18.a;
            vz3Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return vz3Var.c == 2;
    }

    public final void S(fc0 fc0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", fc0Var.a);
            jSONObject.put("Status", qp8.F(fc0Var.b));
            jSONObject.put("AuthToken", fc0Var.c);
            jSONObject.put("RefreshToken", fc0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", fc0Var.f);
            jSONObject.put("ExpiresInSecs", fc0Var.e);
            jSONObject.put("FisError", fc0Var.g);
            rk4 rk4Var = (rk4) this.c;
            rk4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", rk4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(N())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final void T(boolean z) {
        l57 l57Var = (l57) this.c;
        d57 d57Var = l57Var.f;
        if (l57Var.getNeededLayoutManager() != l57Var.getCurrentLayoutManager() && l57Var.a()) {
            if (d57Var.Q0 > 0) {
                l57Var.S = true;
                l57Var.o(false);
                return;
            }
            l57Var.b.setLayoutManager(l57Var.getNeededLayoutManager());
        }
        if (z && !l57Var.a()) {
            z = false;
        }
        l57Var.o((!z || d57Var.K() > 0) ? z : false);
    }

    public final void U(boolean z) {
        ((l57) this.c).l(z);
    }

    public final void W(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        x68 x68Var = (x68) ((uv5) this.c).b;
        if (equals) {
            x68Var.Z1(true, str2, (sr7) this.b, this, x68Var.F1);
        } else {
            x68Var.Y1(true, false);
        }
    }

    public final void X() {
        l57 l57Var = (l57) this.c;
        pt6 pt6Var = l57Var.O;
        if (l57Var.b.getLayoutManager() == l57Var.d || !l57Var.N) {
            return;
        }
        pm.r(pt6Var);
        pm.i3(pt6Var, ((e) this.b).getFragmentBeginToShow() ? 0L : 100L);
    }

    public final void Y(xk2 xk2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                v8f.e();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!n(xk2Var, list).equals(n((xk2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = xk2Var;
    }

    @Override // m12
    public final boolean Z() {
        return false;
    }

    public final fc0 a0() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(N());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, TLObject.FLAG_14);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = fc0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = qp8.G(5)[optInt];
        if (i2 == 0) {
            scg.i("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new fc0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        une.b(os2.o("Missing required properties:", sb));
        return null;
    }

    @Override // gk0
    public final fk0 b(ec3 ec3Var, long j) {
        long j2 = ec3Var.d;
        int min = (int) Math.min(20000L, ec3Var.c - j2);
        h48 h48Var = (h48) this.c;
        h48Var.K(min);
        ec3Var.f(h48Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (h48Var.a() >= 4) {
            if (jm4.b(h48Var.b, h48Var.a) != 442) {
                h48Var.O(1);
            } else {
                h48Var.O(4);
                long c = o29.c(h48Var);
                if (c != -9223372036854775807L) {
                    long b = ((yze) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new fk0(b, -1, j2) : new fk0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = h48Var.b;
                    if (j4 > j) {
                        return new fk0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = h48Var.c;
                if (h48Var.a() >= 10) {
                    h48Var.O(9);
                    int A = h48Var.A() & 7;
                    if (h48Var.a() >= A) {
                        h48Var.O(A);
                        if (h48Var.a() >= 4) {
                            if (jm4.b(h48Var.b, h48Var.a) == 443) {
                                h48Var.O(4);
                                int H = h48Var.H();
                                if (h48Var.a() < H) {
                                    h48Var.N(i4);
                                } else {
                                    h48Var.O(H);
                                }
                            }
                            while (true) {
                                if (h48Var.a() < 4) {
                                    break;
                                }
                                int b2 = jm4.b(h48Var.b, h48Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                h48Var.O(4);
                                if (h48Var.a() < 2) {
                                    h48Var.N(i4);
                                    break;
                                }
                                h48Var.N(Math.min(h48Var.c, h48Var.b + h48Var.H()));
                            }
                        } else {
                            h48Var.N(i4);
                        }
                    } else {
                        h48Var.N(i4);
                    }
                } else {
                    h48Var.N(i4);
                }
                i = h48Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new fk0(j3, -2, j2 + i) : fk0.d;
    }

    public final void b0(ny6 ny6Var) {
        if (ny6Var == null) {
            qf6.j("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(ny6Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        ny6Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(ny6Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                ns6 ns6Var = new ns6(ny6Var);
                aVar.d.put(ny6Var, ns6Var);
                ny6Var.c = ns6Var;
                try {
                    aVar.e.a().F(ns6Var);
                    ny6Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                ny6Var.c = null;
                aVar.c.add(ny6Var);
            }
        }
    }

    @Override // gk0
    public final void c() {
        h48 h48Var = (h48) this.c;
        byte[] bArr = pjf.b;
        h48Var.L(bArr.length, bArr);
    }

    public final void c0(int i) {
        try {
            mjh mjhVar = (mjh) this.b;
            Parcel R = mjhVar.R();
            R.writeInt(i);
            mjhVar.V(R, 16);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void d0(ny6 ny6Var) {
        if (ny6Var == null) {
            qf6.j("callback must not be null");
        } else {
            if (!((Set) this.c).remove(ny6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(ny6Var);
            } finally {
                ny6Var.f(null);
            }
        }
    }

    @Override // ib9
    public final boolean e(float f, float f2, int i, View view) {
        Rect rect = (Rect) this.b;
        rw3 rw3Var = (rw3) this.c;
        byte b = 0;
        if (rw3Var.getParentActivity() != null && (view instanceof tg5)) {
            ((ImageView) view.getTag(R.id.object_tag)).getHitRect(rect);
            if (!rect.contains((int) f, (int) f2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rw3Var.getParentActivity());
                alertDialog$Builder.e(new CharSequence[]{rf6.M0(2131751521, null)}, new mw3(this, i, b));
                rw3Var.showDialog(alertDialog$Builder.a);
                return true;
            }
        }
        return false;
    }

    @Override // b45
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        jq8 jq8Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(ave.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            jq8Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, jq8Var.f);
        }
    }

    @Override // v86
    public final void i() {
        ((zn6) ((st) this.c).e).r0();
    }

    public final void j(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(zo6.q(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override // l48
    public final Object k(Uri uri, x73 x73Var) {
        ri4 ri4Var = (ri4) ((l48) this.b).k(uri, x73Var);
        List list = (List) this.c;
        return (list == null || list.isEmpty()) ? ri4Var : (ri4) ri4Var.a(list);
    }

    @Override // v86
    public final void l() {
        zn6 zn6Var = (zn6) ((st) this.c).e;
        zn6Var.p0 = new qw5(((w86) this.b).getContext(), zn6Var.e, zn6Var.d, zn6Var.o0, zn6Var, zn6Var.n, true, zn6Var.h);
        zn6Var.p0.show();
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = (s12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ds6 ds6Var = (ds6) selectedPhotos.values().iterator().next();
            String str = ds6Var.h;
            if (str == null) {
                str = ds6Var.I;
            }
            j26 j26Var = (j26) this.c;
            j26Var.U(j26Var.X(str, true));
            s12Var.dismiss();
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // m25
    public final EGLContext m(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext m = ((uh2) this.b).m(eGLDisplay, i, iArr);
        this.c = m;
        return m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a1, code lost:
    
        if (r11 != r3) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0090  */
    @Override // to4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(uo4 uo4Var, hx2 hx2Var) {
        ap4 ap4Var;
        int i;
        Throwable th;
        gp4 gp4Var;
        int i2;
        dp4 dp4Var;
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj = dy2.a;
        switch (b) {
            case 7:
                if (hx2Var instanceof ap4) {
                    ap4Var = (ap4) hx2Var;
                    int i3 = ap4Var.b;
                    if ((i3 & TLObject.FLAG_31) != 0) {
                        ap4Var.b = i3 - TLObject.FLAG_31;
                        Object obj2 = ap4Var.a;
                        i = ap4Var.b;
                        if (i != 0) {
                            x7i.b(obj2);
                            to4 to4Var = (to4) this.b;
                            ap4Var.d = this;
                            ap4Var.e = uo4Var;
                            ap4Var.b = 1;
                            obj2 = oxh.a(to4Var, uo4Var, ap4Var);
                            break;
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    x7i.b(obj2);
                                    return fgfVar;
                                }
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            uo4Var = ap4Var.e;
                            this = ap4Var.d;
                            x7i.b(obj2);
                        }
                        th = (Throwable) obj2;
                        if (th != null) {
                            return fgfVar;
                        }
                        gma gmaVar = (gma) this.c;
                        ap4Var.d = null;
                        ap4Var.e = null;
                        ap4Var.b = 2;
                        if (gmaVar.a(uo4Var, th, ap4Var) != obj) {
                            return fgfVar;
                        }
                        return obj;
                    }
                }
                ap4Var = new ap4(this, hx2Var);
                Object obj22 = ap4Var.a;
                i = ap4Var.b;
                if (i != 0) {
                }
                th = (Throwable) obj22;
                if (th != null) {
                }
            default:
                if (hx2Var instanceof gp4) {
                    gp4Var = (gp4) hx2Var;
                    int i4 = gp4Var.b;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        gp4Var.b = i4 - TLObject.FLAG_31;
                        Object obj3 = gp4Var.a;
                        i2 = gp4Var.b;
                        if (i2 != 0) {
                            x7i.b(obj3);
                            oj3 oj3Var = (oj3) this.b;
                            dp4 dp4Var2 = new dp4((h83) this.c, uo4Var);
                            try {
                                gp4Var.d = dp4Var2;
                                gp4Var.b = 1;
                                return oj3Var.o(dp4Var2, gp4Var) == obj ? obj : fgfVar;
                            } catch (i1 e) {
                                e = e;
                                dp4Var = dp4Var2;
                            }
                        } else {
                            if (i2 != 1) {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            dp4Var = gp4Var.d;
                            try {
                                x7i.b(obj3);
                                return fgfVar;
                            } catch (i1 e2) {
                                e = e2;
                            }
                        }
                        if (e.a != dp4Var) {
                            return fgfVar;
                        }
                        throw e;
                    }
                }
                gp4Var = new gp4(this, hx2Var);
                Object obj32 = gp4Var.a;
                i2 = gp4Var.b;
                if (i2 != 0) {
                }
                if (e.a != dp4Var) {
                }
        }
    }

    @Override // m25
    public final EGLSurface q(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((uh2) this.b).q(eGLDisplay, obj, i, z);
    }

    @Override // rta
    public final StackTraceElement[] r(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        rta[] rtaVarArr = (rta[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            rta rtaVar = rtaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = rtaVar.r(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((rfi) this.c).r(stackTraceElementArr2) : stackTraceElementArr2;
    }

    public final void t(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.t(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 14:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((w66) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 23:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb2.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final void u(mr4 mr4Var, boolean z) {
        os4 os4Var = (os4) this.b;
        Context context = os4Var.w.b;
        mr4 mr4Var2 = os4Var.y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.u(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void v(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.v(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void w(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.w(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // m12
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    public final void y(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.y(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                v8f.e();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    @Override // m25
    public final t25 z(int i, int i2, int i3) {
        return ((uh2) this.b).z(i, i2, i3);
    }

    @Override // m12
    public final void A0() {
    }

    @Override // v86
    public final void a() {
    }

    @Override // ib9
    public final void g() {
    }

    @Override // m12
    public final void n0() {
    }

    @Override // v86
    public final void s() {
    }

    @Override // m12
    public final void I0(Object obj) {
    }

    @Override // m12
    public final void V(s8d s8dVar) {
    }

    @Override // ib9
    public final void h(float f) {
    }

    public /* synthetic */ nw3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ nw3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ nw3(Object obj) {
        this.a = (byte) 23;
        this.c = obj;
        this.b = new ArrayList();
    }

    public nw3(mjh mjhVar) {
        this.a = (byte) 10;
        z6i.h(mjhVar);
        this.b = mjhVar;
    }

    public nw3(os4 os4Var) {
        this.a = (byte) 9;
        this.b = os4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public nw3(rta[] rtaVarArr) {
        this.a = (byte) 20;
        this.b = rtaVarArr;
        this.c = new rfi();
    }

    public nw3(w66 w66Var, rqf rqfVar) {
        this.a = (byte) 14;
        this.b = w66Var;
        this.c = (ee6) new w6b(rqfVar, ee6.d).b(ee6.class);
    }

    public nw3(yze yzeVar) {
        this.a = (byte) 29;
        this.b = yzeVar;
        this.c = new h48();
    }

    public nw3(w18 w18Var) {
        this.a = (byte) 24;
        this.b = w18Var;
    }

    public nw3(rk4 rk4Var) {
        this.a = (byte) 27;
        this.c = rk4Var;
    }

    public nw3(sca scaVar, bj5 bj5Var, gc3 gc3Var) {
        this.a = (byte) 2;
        this.b = scaVar;
        this.c = gc3Var;
    }

    public nw3(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 16;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new qs6(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        qf6.j("sessionToken must not be null");
        throw null;
    }

    public /* synthetic */ nw3(Object obj, byte b) {
        this.a = b;
        this.c = null;
        this.b = obj;
    }

    public nw3(wd9 wd9Var, int[] iArr) {
        this.a = (byte) 22;
        this.b = vr5.q(wd9Var);
        this.c = iArr;
    }

    public nw3(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 28;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public nw3(rw3 rw3Var) {
        this.a = (byte) 0;
        this.c = rw3Var;
        this.b = new Rect();
    }

    public nw3(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.b = new HashMap();
                break;
            case 21:
                this.b = new uh2((byte) 27);
                break;
            case 26:
                break;
            default:
                this.b = new HashMap();
                this.c = xk2.b;
                break;
        }
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
