// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import j$.util.DesugarCollections;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nf3 implements r79, tg4, aj5, my8, zm4, iy1, z02, er5, voa, q05 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public nf3(EditText editText) {
        this.a = (byte) 4;
        this.b = editText;
        lz3 lz3Var = new lz3(editText);
        this.c = lz3Var;
        editText.addTextChangedListener(lz3Var);
        if (dy3.b == null) {
            synchronized (dy3.a) {
                if (dy3.b == null) {
                    dy3 dy3Var = new dy3();
                    try {
                        dy3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, dy3.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    dy3.b = dy3Var;
                }
            }
        }
        editText.setEditableFactory(dy3.b);
    }

    public static bk2 G(bk2 bk2Var, List list) {
        bk2Var.getClass();
        Map map = bk2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new bk2(hashMap);
    }

    public static boolean K(Editable editable, KeyEvent keyEvent, boolean z) {
        vef[] vefVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vefVarArr = (vef[]) editable.getSpans(selectionStart, selectionEnd, vef.class)) != null && vefVarArr.length > 0) {
                for (vef vefVar : vefVarArr) {
                    int spanStart = editable.getSpanStart(vefVar);
                    int spanEnd = editable.getSpanEnd(vefVar);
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

    public static nf3 N(int i, boolean z, byte[] bArr, byte[] bArr2) {
        nf3 nf3Var = new nf3((byte) 23, false);
        if (bArr == null || bArr.length == 0) {
            nf3Var.c = null;
            nf3Var.b = null;
            return nf3Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return nf3Var;
            }
            SerializedData serializedData = new SerializedData();
            serializedData.writeBytes(bArr2, 0, 16);
            serializedData.writeBytes(bArr, i2, 36);
            byte[] p = Utilities.p(serializedData.toByteArray());
            serializedData.cleanup();
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeBytes(bArr, i2 + 40, 36);
            serializedData2.writeBytes(bArr2, 0, 16);
            byte[] p2 = Utilities.p(serializedData2.toByteArray());
            serializedData2.cleanup();
            SerializedData serializedData3 = new SerializedData();
            serializedData3.writeBytes(p, 0, 8);
            serializedData3.writeBytes(p2, 8, 16);
            serializedData3.writeBytes(p, 24, 8);
            nf3Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(p2, 0, 8);
            serializedData4.writeBytes(p, 8, 16);
            serializedData4.writeBytes(p2, 24, 8);
            nf3Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return nf3Var;
        }
        SerializedData serializedData5 = new SerializedData();
        serializedData5.writeBytes(bArr2);
        serializedData5.writeBytes(bArr, i2, 32);
        byte[] n = Utilities.n(serializedData5.toByteArray());
        serializedData5.cleanup();
        SerializedData serializedData6 = new SerializedData();
        serializedData6.writeBytes(bArr, i2 + 32, 16);
        serializedData6.writeBytes(bArr2);
        serializedData6.writeBytes(bArr, i2 + 48, 16);
        byte[] n2 = Utilities.n(serializedData6.toByteArray());
        serializedData6.cleanup();
        SerializedData serializedData7 = new SerializedData();
        serializedData7.writeBytes(bArr, i2 + 64, 32);
        serializedData7.writeBytes(bArr2);
        byte[] n3 = Utilities.n(serializedData7.toByteArray());
        serializedData7.cleanup();
        SerializedData serializedData8 = new SerializedData();
        serializedData8.writeBytes(bArr2);
        serializedData8.writeBytes(bArr, i2 + 96, 32);
        byte[] n4 = Utilities.n(serializedData8.toByteArray());
        serializedData8.cleanup();
        SerializedData serializedData9 = new SerializedData();
        serializedData9.writeBytes(n, 0, 8);
        serializedData9.writeBytes(n2, 8, 12);
        serializedData9.writeBytes(n3, 4, 12);
        nf3Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        nf3Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return nf3Var;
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
    public static boolean R(ey3 ey3Var, Editable editable, int i, int i2, boolean z) {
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
                vef[] vefVarArr = (vef[]) editable.getSpans(selectionStart, min, vef.class);
                if (vefVarArr != null && vefVarArr.length > 0) {
                    for (vef vefVar : vefVarArr) {
                        int spanStart = editable.getSpanStart(vefVar);
                        int spanEnd = editable.getSpanEnd(vefVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    ey3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    ey3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // iy1
    public final boolean A0(long j) {
        return false;
    }

    @Override // q05
    public final EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return kng.i(eGLContext, eGLDisplay);
    }

    @Override // iy1
    public final boolean C0() {
        return false;
    }

    @Override // q05
    public final void E(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            kng.k(eGLContext, eGLDisplay);
        }
    }

    @Override // iy1
    public final void E0(CharSequence charSequence, boolean z, boolean z2) {
        Y(charSequence);
    }

    @Override // tg4
    public final void F(ug4 ug4Var, boolean z) {
        int i;
        int i2;
        dk3 dk3Var = (dk3) this.c;
        int i3 = dk3Var.i0[0].h;
        int i4 = ug4Var.a;
        if (i3 != i4) {
            if (ug4Var.f) {
                dk3Var.D0.n(i4);
                Context context = (Context) this.b;
                i2 = ((e) dk3Var).currentAccount;
                dk3Var.showDialog(new u56(3, i2, null, context, dk3Var));
                return;
            }
            ArrayList V0 = dk3Var.getMessagesController().V0();
            if (ug4Var.e || ((i = ug4Var.a) >= 0 && i < V0.size())) {
                ck3 ck3Var = dk3Var.i0[1];
                ck3Var.h = ug4Var.a;
                ck3Var.setVisibility(0);
                dk3Var.i0[1].setTranslationX(r7[0].getMeasuredWidth());
                dk3Var.s5(false);
                dk3Var.x5(true);
                dk3Var.P5(ug4Var.a, true);
                dk3Var.n3 = z;
            }
        }
    }

    @Override // iy1
    public final boolean G0() {
        return false;
    }

    @Override // z02
    public final void J(o1 o1Var) {
        o1Var.run();
    }

    public final void L(String str, PrintWriter printWriter) {
        cc6 cc6Var = (cc6) this.c;
        if (cc6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            tma tmaVar = cc6Var.b;
            if (i >= tmaVar.c) {
                return;
            }
            bc6 bc6Var = (bc6) tmaVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(cc6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(bc6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(bc6Var.l);
            lhg lhgVar = bc6Var.l;
            String concat2 = concat.concat("  ");
            lhgVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(lhgVar.a);
            if (lhgVar.b || lhgVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(lhgVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(lhgVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (lhgVar.c || lhgVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(lhgVar.c);
                printWriter.print(" mReset=");
                printWriter.println(lhgVar.d);
            }
            if (lhgVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(lhgVar.g);
                printWriter.print(" waiting=");
                lhgVar.g.getClass();
                printWriter.println(false);
            }
            if (lhgVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(lhgVar.h);
                printWriter.print(" waiting=");
                lhgVar.h.getClass();
                printWriter.println(false);
            }
            if (bc6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(bc6Var.n);
                n41 n41Var = bc6Var.n;
                String concat3 = concat.concat("  ");
                n41Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(n41Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            lhg lhgVar2 = bc6Var.l;
            Object obj = bc6Var.e;
            Object obj2 = obj != sk7.k ? obj : null;
            lhgVar2.getClass();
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
            printWriter.println(bc6Var.c > 0);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory O(String str) {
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

    public final synchronized Map Q() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    @Override // iy1
    public final ohd S() {
        return null;
    }

    @Override // iy1
    public final void S0(CharSequence charSequence) {
        Y(charSequence);
    }

    public final boolean T(CharSequence charSequence, int i, int i2, iy3 iy3Var) {
        if (iy3Var.c == 0) {
            cb3 cb3Var = (cb3) this.c;
            wg7 b = iy3Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            cb3Var.getClass();
            ThreadLocal threadLocal = cb3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = cb3Var.a;
            String sb2 = sb.toString();
            int i3 = ty7.a;
            iy3Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return iy3Var.c == 2;
    }

    @Override // iy1
    public final boolean T0() {
        return false;
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f12 f12Var = (f12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = f12Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            vp6 vp6Var = (vp6) selectedPhotos.values().iterator().next();
            String str = vp6Var.h;
            if (str == null) {
                str = vp6Var.I;
            }
            g06 g06Var = (g06) this.c;
            g06Var.U(g06Var.X(str, true));
            f12Var.dismiss();
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    public final boolean U(c07 c07Var, String str) {
        int i = c07Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, c07Var.a) == 0 : context.checkPermission(str, i, c07Var.c) == 0;
    }

    public final void X(bk2 bk2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() != null) {
                o7f.e();
                return;
            } else {
                List list = (List) entry.getValue();
                if (!G(bk2Var, list).equals(G((bk2) this.c, list))) {
                    throw null;
                }
            }
        }
        this.c = bk2Var;
    }

    public final void Y(CharSequence charSequence) {
        int i;
        uy4 uy4Var = (uy4) this.c;
        xo xoVar = uy4Var.v1;
        uy4Var.k1.a((kxc) this.b, yhf.h(uy4Var.a).e(), uy4Var.r1.getTextWithEntities(), md6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        uy4Var.z1 = codePointCount;
        int i2 = uy4Var.y1;
        if (i2 <= 0 || (i = i2 - codePointCount) > 15) {
            xoVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new xe4((Object) this, (byte) 7));
            return;
        }
        if (i < -9999) {
            i = -9999;
        }
        xoVar.c(md6.E(i, ','), xoVar.getVisibility() == 0, true);
        if (xoVar.getVisibility() != 0) {
            xoVar.setVisibility(0);
            xoVar.setAlpha(0.0f);
            xoVar.setScaleX(0.5f);
            xoVar.setScaleY(0.5f);
        }
        xoVar.animate().setListener(null).cancel();
        xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        if (i < 0) {
            fwe.U(xoVar, eve.j7, uy4Var.K0);
        } else {
            fwe.U(xoVar, eve.s6, uy4Var.K0);
        }
    }

    @Override // aj5
    public final v18 a(wi5 wi5Var, si5 si5Var) {
        ((kci) this.b).getClass();
        return new cu3(new zi5(wi5Var, si5Var), (List) this.c, false, (byte) 7);
    }

    public final void a0(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void b(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(tm6.r(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void b0(int i) {
        try {
            fjh fjhVar = (fjh) this.b;
            Parcel R = fjhVar.R();
            R.writeInt(i);
            fjhVar.V(R, 16);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    @Override // tg4
    public final boolean c() {
        return !((dk3) this.c).o2;
    }

    @Override // er5
    public final dr5 d(cu3 cu3Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) cu3Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new gn6(cu3Var, (ArrayList) this.b, arrayList);
    }

    @Override // tg4
    public final void e(float f) {
        dk3 dk3Var = (dk3) this.c;
        if (f != 1.0f || dk3Var.i0[1].getVisibility() == 0 || dk3Var.o2) {
            boolean z = dk3Var.n3;
            ck3[] ck3VarArr = dk3Var.i0;
            if (z) {
                ck3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                dk3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * dk3Var.i0[0].getMeasuredWidth()));
            } else {
                ck3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                dk3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - dk3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ck3[] ck3VarArr2 = dk3Var.i0;
                ck3 ck3Var = ck3VarArr2[0];
                ck3VarArr2[0] = ck3VarArr2[1];
                ck3VarArr2[1] = ck3Var;
                ck3Var.setVisibility(8);
                dk3Var.s5(true);
                dk3Var.z5(false);
                dk3Var.P5(-1, true);
                dk3Var.D0.T = false;
                dk3Var.T2(dk3Var.i0[0]);
                dk3Var.i0[0].d.getClass();
                dk3Var.i0[1].d.getClass();
            }
        }
    }

    @Override // aj5
    public final v18 f() {
        return new cu3(((kci) this.b).f(), (List) this.c, false, (byte) 7);
    }

    public final void f0(xc7 xc7Var) {
        boolean c = xc7Var.c();
        dk3 dk3Var = (dk3) this.c;
        if (c) {
            bo4.X0(dk3Var, xc7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
        String M0 = md6.M0(2131750713, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131750712, null);
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.j(md6.M0(2131751521, null), new i72((Object) this, (Object) xc7Var, (byte) 29));
        dk3Var.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, dk3Var.getResourceProvider());
        }
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 1:
                dk3 dk3Var = (dk3) this.c;
                if (view instanceof fg3) {
                    fg3 fg3Var = (fg3) view;
                    if (fg3Var.r2) {
                        dk3Var.r5(fg3Var.getDialogId(), view);
                        return true;
                    }
                }
                sj3 sj3Var = dk3Var.D0;
                if (sj3Var != null && sj3Var.getVisibility() == 0 && dk3Var.D0.n) {
                    return false;
                }
                return dk3Var.L4(view, i, f, ((ck3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                gv3 gv3Var = (gv3) this.c;
                if (gv3Var.getParentActivity() != null && (view instanceof xe5)) {
                    ((ImageView) view.getTag(R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f, (int) f2)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gv3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{md6.M0(2131751521, null)}, new cv3(this, i, b));
                        gv3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // iy1
    public final bu1 g0() {
        return null;
    }

    @Override // ny8
    public final Object get() {
        Context context = (Context) ((v9) this.b).a;
        uw2 uw2Var = (uw2) ((v9) this.c).a;
        context.getClass();
        uw2Var.getClass();
        return wj4.a(cj2.d, new dk8(new vw2((byte) 1), (byte) 8), uqh.a(uw2Var), new vj4(context, (byte) 0));
    }

    @Override // r79
    public final void h() {
        switch (this.a) {
            case 1:
                Point point = pm.q;
                if (point.x > point.y) {
                    ((dk3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    @Override // tg4
    public final void i() {
        ((dk3) this.c).Z4(true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c5, code lost:
    
        if ((r10 & (-1537)) != 0) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0182  */
    @Override // tg4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(wg4 wg4Var) {
        a aVar;
        xc7 xc7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        xc7 xc7Var2;
        xc7 xc7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        jlb O0;
        dk3 dk3Var = (dk3) this.c;
        byte b = 0;
        if (dk3Var.W0 == 0) {
            aVar = ((e) dk3Var).actionBar;
            if (!aVar.D() && dk3Var.X == 0.0f) {
                uv5 uv5Var = dk3Var.P0;
                if (uv5Var != null && uv5Var.G()) {
                    dk3Var.P0.v();
                    dk3Var.P0 = null;
                    return false;
                }
                if (wg4Var.getId() != dk3Var.D0.getDefaultTabId()) {
                    ArrayList V0 = dk3Var.getMessagesController().V0();
                    int id = wg4Var.getId();
                    if (V0 != null && id >= 0 && id < V0.size()) {
                        xc7Var = (xc7) V0.get(wg4Var.getId());
                        z = xc7Var != null;
                        boolean[] zArr = {true};
                        rd7 messagesController = dk3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.Y0(dk3Var.b3) : messagesController.y);
                        if (xc7Var == null) {
                            xc7Var2 = (xc7) dk3Var.getMessagesController().V0().get(wg4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (xc7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!xc7Var2.a(dk3Var.getAccountInstance(), ((krb) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!xc7Var2.c()) {
                                    if (xc7Var2.i.isEmpty()) {
                                        int i8 = xc7Var2.g;
                                        int i9 = rd7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= xc7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) xc7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (O0 = dk3Var.getMessagesController().O0(Long.valueOf(-longValue))) != null && fg4.r0(O0)) {
                                                zArr[0] = false;
                                                break;
                                            }
                                            i10++;
                                        }
                                    }
                                }
                                i6 = 1;
                                if (i6 != 0) {
                                }
                            }
                            if (arrayList.isEmpty()) {
                                z3 = false;
                                z2 = i6;
                            } else {
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= arrayList.size()) {
                                        z5 = true;
                                        break;
                                    }
                                    if (!dk3Var.getMessagesController().t2(((krb) arrayList.get(i11)).id, 0L, null)) {
                                        z5 = false;
                                        break;
                                    }
                                    i11++;
                                }
                                z3 = !z5;
                                z2 = i6;
                            }
                        } else {
                            z2 = 0;
                            z3 = false;
                            xc7Var2 = null;
                        }
                        if (z) {
                            dk3Var.getMessagesController().getClass();
                            if (xc7Var2 != null && (xc7Var2.g & 64) == 0) {
                                xc7Var3 = xc7Var2;
                            }
                            xc7Var3 = null;
                        } else {
                            ArrayList V02 = dk3Var.getMessagesController().V0();
                            for (int i12 = 0; i12 < V02.size(); i12++) {
                                if (((xc7) V02.get(i12)).d()) {
                                    xc7Var3 = (xc7) V02.get(i12);
                                    break;
                                }
                            }
                            xc7Var3 = null;
                        }
                        z4 = xc7Var3 == null && dk3Var.getMessagesController().w0(xc7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((krb) arrayList.get(i)).unread_mark || ((krb) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        uv5 K = uv5.K(dk3Var, wg4Var);
                        uj3 uj3Var = new uj3(b);
                        Paint paint = new Paint(1);
                        uj3Var.b = paint;
                        uj3Var.c = new RectF();
                        paint.setColor(dk3Var.getThemedColor(eve.A8));
                        K.Z(uj3Var);
                        K.l(R.drawable.tabs_reorder, md6.M0(2131750628, null), new la3((Object) this, (byte) 14), dk3Var.getMessagesController().V0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, md6.M0(i2, str), new tj3(this, z, xc7Var), false);
                        boolean z7 = xc7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = md6.M0(2131750618, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = md6.M0(2131750660, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new xa7((Object) this, (Object) arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, md6.M0(2131748288, null), new fe3(this, arrayList, (byte) 7), z6);
                        boolean z9 = xc7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, md6.M0(i5, null), new tj3(this, xc7Var3, z4), z9);
                        K.l(R.drawable.msg_share, fg4.M0((xc7Var2 == null && xc7Var2.e()) ? -1 : 0, md6.M0(2131748561, null), true), new qu2(this, zArr, xc7Var2, (byte) 5), z2);
                        K.m(R.drawable.msg_delete, new fe3(this, xc7Var, (byte) 8), md6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(pm.M(-12.0f), pm.M(-4.0f));
                        K.c0();
                        dk3Var.P0 = K;
                        return true;
                    }
                }
                xc7Var = null;
                if (xc7Var != null) {
                }
                boolean[] zArr2 = {true};
                rd7 messagesController2 = dk3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.Y0(dk3Var.b3) : messagesController2.y);
                if (xc7Var == null) {
                }
                if (z) {
                }
                if (xc7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                uv5 K2 = uv5.K(dk3Var, wg4Var);
                uj3 uj3Var2 = new uj3(b);
                Paint paint2 = new Paint(1);
                uj3Var2.b = paint2;
                uj3Var2.c = new RectF();
                paint2.setColor(dk3Var.getThemedColor(eve.A8));
                K2.Z(uj3Var2);
                K2.l(R.drawable.tabs_reorder, md6.M0(2131750628, null), new la3((Object) this, (byte) 14), dk3Var.getMessagesController().V0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, md6.M0(i2, str), new tj3(this, z, xc7Var), false);
                if (xc7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new xa7((Object) this, (Object) arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, md6.M0(2131748288, null), new fe3(this, arrayList, (byte) 7), z62);
                if (xc7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, md6.M0(i5, null), new tj3(this, xc7Var3, z4), z9);
                K2.l(R.drawable.msg_share, fg4.M0((xc7Var2 == null && xc7Var2.e()) ? -1 : 0, md6.M0(2131748561, null), true), new qu2(this, zArr2, xc7Var2, (byte) 5), z2);
                K2.m(R.drawable.msg_delete, new fe3(this, xc7Var, (byte) 8), md6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(pm.M(-12.0f), pm.M(-4.0f));
                K2.c0();
                dk3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // iy1
    public final boolean j0() {
        return true;
    }

    @Override // q05
    public final EGLContext k(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            return eGLContext;
        }
        EGLContext k = ((xy6) this.b).k(eGLDisplay, i, iArr);
        this.c = k;
        return k;
    }

    @Override // r79
    public final void m(float f) {
        switch (this.a) {
            case 1:
                Point point = pm.q;
                if (point.x > point.y) {
                    ((dk3) this.c).movePreviewFragment(f);
                    break;
                }
                break;
        }
    }

    @Override // q05
    public final EGLSurface n(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((xy6) this.b).n(eGLDisplay, obj, i, z);
    }

    @Override // tg4
    public final boolean o() {
        uv5 uv5Var = ((dk3) this.c).P0;
        return uv5Var != null && uv5Var.G();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // zm4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(an4 an4Var, iw2 iw2Var) {
        fn4 fn4Var;
        int i;
        Throwable th;
        wr9 wr9Var;
        nf3 nf3Var;
        zm4 zm4Var;
        byte b = this.a;
        egf egfVar = egf.a;
        dx2 dx2Var = dx2.a;
        switch (b) {
            case 10:
                if (iw2Var instanceof fn4) {
                    fn4Var = (fn4) iw2Var;
                    int i2 = fn4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        fn4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = fn4Var.a;
                        i = fn4Var.b;
                        if (i != 0) {
                            d8i.b(obj);
                            wr9 wr9Var2 = new wr9(an4Var, fn4Var.getContext());
                            try {
                                c73 c73Var = (c73) this.b;
                                try {
                                    fn4Var.d = this;
                                    fn4Var.e = an4Var;
                                    fn4Var.f = wr9Var2;
                                    fn4Var.b = 1;
                                    if (c73Var.invoke(wr9Var2, fn4Var) != dx2Var) {
                                        nf3Var = this;
                                        wr9Var = wr9Var2;
                                    }
                                    return dx2Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    wr9Var = wr9Var2;
                                    wr9Var.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    d8i.b(obj);
                                    return egfVar;
                                }
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            wr9Var = fn4Var.f;
                            an4Var = fn4Var.e;
                            nf3Var = fn4Var.d;
                            try {
                                d8i.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                wr9Var.releaseIntercepted();
                                throw th;
                            }
                        }
                        wr9Var.releaseIntercepted();
                        zm4Var = (zm4) nf3Var.c;
                        fn4Var.d = null;
                        fn4Var.e = null;
                        fn4Var.f = null;
                        fn4Var.b = 2;
                        if (zm4Var.q(an4Var, fn4Var) != dx2Var) {
                            return egfVar;
                        }
                        return dx2Var;
                    }
                }
                fn4Var = new fn4(this, iw2Var);
                Object obj2 = fn4Var.a;
                i = fn4Var.b;
                if (i != 0) {
                }
                wr9Var.releaseIntercepted();
                zm4Var = (zm4) nf3Var.c;
                fn4Var.d = null;
                fn4Var.e = null;
                fn4Var.f = null;
                fn4Var.b = 2;
                if (zm4Var.q(an4Var, fn4Var) != dx2Var) {
                }
                return dx2Var;
            default:
                Object q = ((cu3) this.b).q(new ln4(new g99(), an4Var, (e73) this.c), iw2Var);
                return q == dx2Var ? q : egfVar;
        }
    }

    @Override // tg4
    public final void r(int i) {
        f0((xc7) ((dk3) this.c).getMessagesController().V0().get(i));
    }

    @Override // iy1
    public final boolean s() {
        return false;
    }

    @Override // z02
    public final boolean s2() {
        System.currentTimeMillis();
        return true;
    }

    public final void t() {
        this.b = null;
        this.c = null;
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((r46) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 28:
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

    @Override // tg4
    public final void u(int i, int i2) {
        int i3 = 0;
        while (true) {
            ck3[] ck3VarArr = ((dk3) this.c).i0;
            if (i3 >= ck3VarArr.length) {
                return;
            }
            ck3 ck3Var = ck3VarArr[i3];
            int i4 = ck3Var.h;
            if (i4 == i) {
                ck3Var.h = i2;
            } else if (i4 == i2) {
                ck3Var.h = i;
            }
            i3++;
        }
    }

    @Override // q05
    public final x05 v(int i, int i2, int i3) {
        return ((xy6) this.b).v(i, i2, i3);
    }

    @Override // iy1
    public final int v0() {
        return 0;
    }

    @Override // iy1
    public final int w() {
        return 0;
    }

    @Override // iy1
    public final i0d w0() {
        return null;
    }

    @Override // voa
    public final StackTraceElement[] x(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        voa[] voaVarArr = (voa[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            voa voaVar = voaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = voaVar.x(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((kfi) this.c).x(stackTraceElementArr2) : stackTraceElementArr2;
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // tg4
    public final int y(int i) {
        dk3 dk3Var = (dk3) this.c;
        if (dk3Var.W0 == 3) {
            return 0;
        }
        if (i == dk3Var.D0.getDefaultTabId()) {
            return dk3Var.getMessagesStorage().O;
        }
        ArrayList V0 = dk3Var.getMessagesController().V0();
        if (i < 0 || i >= V0.size()) {
            return 0;
        }
        return ((xc7) dk3Var.getMessagesController().V0().get(i)).d;
    }

    @Override // iy1
    public final ylc z() {
        return null;
    }

    private final void V() {
    }

    @Override // iy1
    public final void A() {
    }

    @Override // iy1
    public final void F0() {
    }

    @Override // iy1
    public final void H() {
    }

    @Override // iy1
    public final void H0() {
    }

    @Override // iy1
    public final void I0() {
    }

    @Override // iy1
    public final void L0() {
    }

    @Override // iy1
    public final void M() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // iy1
    public final void X0() {
    }

    @Override // iy1
    public final void Z0() {
    }

    @Override // iy1
    public final void c0() {
    }

    @Override // z02
    public final void d1() {
    }

    @Override // iy1
    public final void e0() {
    }

    @Override // iy1
    public final void h1() {
    }

    @Override // iy1
    public final void i0() {
    }

    @Override // iy1
    public final void k0() {
    }

    @Override // iy1
    public final void l() {
    }

    @Override // iy1
    public final void n0() {
    }

    @Override // iy1
    public final void p() {
    }

    @Override // iy1
    public final void p0() {
    }

    @Override // iy1
    public final void p1() {
    }

    @Override // iy1
    public final void s1() {
    }

    @Override // iy1
    public final void v1() {
    }

    @Override // iy1
    public final void y1() {
    }

    private final void W(float f) {
    }

    @Override // iy1
    public final void B(float f) {
    }

    @Override // iy1
    public final void D(boolean z) {
    }

    @Override // iy1
    public final void d0(boolean z) {
    }

    @Override // iy1
    public final void j1(int i) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // iy1
    public final void q1(boolean z) {
    }

    @Override // iy1
    public final void r0(int i) {
    }

    @Override // iy1
    public final void Z(float f, int i) {
    }

    public /* synthetic */ nf3(Context context, byte b) {
        this.a = b;
        this.b = context;
        this.c = null;
    }

    public /* synthetic */ nf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ nf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ nf3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ nf3(Object obj) {
        this.a = (byte) 28;
        this.c = obj;
        this.b = new ArrayList();
    }

    public nf3(fjh fjhVar) {
        this.a = (byte) 14;
        c7i.h(fjhVar);
        this.b = fjhVar;
    }

    public nf3(voa[] voaVarArr) {
        this.a = (byte) 25;
        this.b = voaVarArr;
        this.c = new kfi();
    }

    public nf3(r46 r46Var, qqf qqfVar) {
        this.a = (byte) 18;
        this.b = r46Var;
        this.c = (cc6) new pqf(qqfVar, cc6.d).a(cc6.class);
    }

    @Override // iy1
    public final void R0(View view, CharSequence charSequence, boolean z) {
    }

    public nf3(m7g m7gVar, fh5 fh5Var, cb3 cb3Var) {
        this.a = (byte) 5;
        this.b = m7gVar;
        this.c = cb3Var;
    }

    public /* synthetic */ nf3(byte b, boolean z) {
        this.a = b;
    }

    public nf3(da9 da9Var, int[] iArr) {
        this.a = (byte) 27;
        this.b = xp5.q(da9Var);
        this.c = iArr;
    }

    public nf3(gv3 gv3Var) {
        this.a = (byte) 3;
        this.c = gv3Var;
        this.b = new Rect();
    }

    public nf3(byte b) {
        this.a = b;
        switch (b) {
            case 15:
                this.b = new HashMap();
                break;
            case 26:
                this.b = new xy6((byte) 27);
                break;
            default:
                this.b = new HashMap();
                this.c = bk2.b;
                break;
        }
    }

    @Override // iy1
    public final void P(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // iy1
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
