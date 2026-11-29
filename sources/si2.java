// default package

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class si2 implements vca, m1a, td2, kq2, SuccessContinuation, l99, hj5 {
    public static volatile si2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final dee f = new dee();
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public si2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 8:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 21:
                this.b = new HashSet();
                break;
            case 27:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                je1 c = je1.c(a.b);
                d32 d32Var = new d32((byte) 12);
                c.getClass();
                hze.e("Must be called from the main thread.");
                uca ucaVar = c.c;
                ucaVar.getClass();
                try {
                    pid pidVar = ucaVar.a;
                    tdd tddVar = new tdd(d32Var);
                    Parcel R = pidVar.R();
                    jod.d(R, tddVar);
                    pidVar.V(R, 4);
                } catch (RemoteException e2) {
                    uca.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", pid.class.getSimpleName());
                }
                this.b = new oz6((byte) 23);
                uca b2 = c.b();
                this.c = b2;
                b2.a(this);
                W(b2.c());
                break;
        }
    }

    public static si2 C() {
        si2 si2Var;
        si2 si2Var2 = d;
        if (si2Var2 != null) {
            return si2Var2;
        }
        synchronized (si2.class) {
            si2Var = d;
            if (si2Var == null) {
                si2Var = new si2((byte) 0);
                d = si2Var;
            }
        }
        return si2Var;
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
    public static boolean E(ry3 ry3Var, Editable editable, int i, int i2, boolean z) {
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
                abc[] abcVarArr = (abc[]) editable.getSpans(selectionStart, min, abc.class);
                if (abcVarArr != null && abcVarArr.length > 0) {
                    for (abc abcVar : abcVarArr) {
                        int spanStart = editable.getSpanStart(abcVar);
                        int spanEnd = editable.getSpanEnd(abcVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    ry3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    ry3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static void s(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(z73.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean w(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = um8.F(i);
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

    public static boolean z(Editable editable, KeyEvent keyEvent, boolean z) {
        abc[] abcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (abcVarArr = (abc[]) editable.getSpans(selectionStart, selectionEnd, abc.class)) != null && abcVarArr.length > 0) {
                for (abc abcVar : abcVarArr) {
                    int spanStart = editable.getSpanStart(abcVar);
                    int spanEnd = editable.getSpanEnd(abcVar);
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

    public final int A(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[um8.F(i)][i2];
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
            if (w(iArr[i10], i2, charSequence)) {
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
                        no5.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i6 += A(iArr[i10], i9, charSequence);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int A = !z ? A(i, i9, charSequence) + 2 : 2;
                    if (A < i11) {
                        i11 = A;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (w(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i15 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i15 < charSequence.length()) {
                i3 += A(3, i15, charSequence);
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            qj4.f(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[um8.F(i)][i2] = i11;
        ((int[][]) this.c)[um8.F(i)][i2] = i12;
        return i11;
    }

    public final byte[] B(j64 j64Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(j64Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(j64Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(j64Var.c);
            dataOutputStream.writeLong(j64Var.d);
            dataOutputStream.write(j64Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            okb.i(e2);
            return null;
        }
    }

    public final KeyListener D(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof uy3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new uy3(keyListener);
    }

    public final boolean F(CharSequence charSequence, int i, int i2, vy3 vy3Var) {
        if (vy3Var.c == 0) {
            mc3 mc3Var = (mc3) this.c;
            bi7 b = vy3Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            mc3Var.getClass();
            ThreadLocal threadLocal = mc3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = mc3Var.a;
            String sb2 = sb.toString();
            int i3 = ox7.a;
            vy3Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return vy3Var.c == 2;
    }

    public final boolean G() {
        return ((ri2) ((oz6) this.b).d) != null;
    }

    @Override // kq2
    public final void H(long j) {
        ((e) this.b).presentFragment(zv1.ha(j));
        ((dq2) this.c).dismiss();
    }

    public void I(AttributeSet attributeSet, int i) {
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                gq9 v = gq9.v(absSeekBar.getContext(), attributeSet, e, i);
                Drawable p = v.p(0);
                if (p != null) {
                    if (p instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) p;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable U = U(animationDrawable.getFrame(i2), true);
                            U.setLevel(10000);
                            animationDrawable2.addFrame(U, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        p = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(p);
                }
                Drawable p2 = v.p(1);
                if (p2 != null) {
                    absSeekBar.setProgressDrawable(U(p2, false));
                }
                v.y();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, l49.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    S(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public final ry3 J(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        rk6 rk6Var = (rk6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            nz6 nz6Var = (nz6) rk6Var.b;
            if (!(inputConnection instanceof ry3)) {
                inputConnection = new ry3((EditText) nz6Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (ry3) inputConnection2;
    }

    public final void M(long j, byte[] bArr) {
        u30 u30Var = (u30) this.c;
        if (u30Var.g) {
            u30Var.g = false;
            u30Var.b.h();
            return;
        }
        h40 h40Var = u30Var.b;
        h40Var.getClass();
        h40.q();
        f40 f40Var = h40Var.z;
        File file = (h40Var.G != 5 || f40Var == null) ? null : f40Var.b;
        rp6 rp6Var = (rp6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = rp6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            fd4.e("AudioRecorderV2 failed", illegalStateException);
            op7.f(mediaController.i1).k(op7.m2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = rp6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.K0(file, j, bArr);
        iu6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, du6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        op7.f(mediaController2.i1).k(op7.o2, new Object[0]);
        op7.f(mediaController2.i1).k(op7.r2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.b0(false);
        MediaController.l0(false);
    }

    public final void N(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        kq5 q = kq5.q(hashSet);
        hashSet.clear();
        iq5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            bc3 bc3Var = (bc3) listIterator.next();
            bc3Var.getClass();
            bc3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void O(cp4 cp4Var) {
        zj0 zj0Var = (zj0) this.c;
        dr8 dr8Var = (dr8) this.b;
        int i = cp4Var.b;
        if (i == 0) {
            zj0Var.execute(new ttd(dr8Var, cp4Var.a, (byte) 3));
        } else {
            zj0Var.execute(new sw(dr8Var, i));
        }
    }

    public final void P(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void Q(bc3 bc3Var) {
        ((HashSet) this.b).add(bc3Var);
        if (((bc3) this.c) != null) {
            return;
        }
        this.c = bc3Var;
        g74 d2 = bc3Var.b.d();
        bc3Var.z = d2;
        zb3 zb3Var = bc3Var.s;
        String str = ifc.a;
        d2.getClass();
        zb3Var.getClass();
        zb3Var.obtainMessage(1, new ac3(ic6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    public final void R(xi2 xi2Var) {
        ui2 ui2Var;
        xi2 xi2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        oz6 oz6Var = (oz6) this.b;
        xi2 xi2Var3 = (xi2) oz6Var.c;
        if (gp.w()) {
            if (xi2Var3 != null) {
                ArrayList arrayList = xi2Var3.a;
                if (xi2Var != null && arrayList.size() == xi2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        wi2 c = xi2Var3.c(i);
                        wi2 c2 = xi2Var.c(i);
                        if (c == null) {
                            if (c2 == null) {
                            }
                        } else if (c2 != null && Objects.equals(c.a, c2.a) && Objects.equals(c.b, c2.b) && Objects.equals(c.c, c2.c) && c.d.equals(c2.d) && c.e == c2.e && c.f == c2.f) {
                        }
                    }
                    return;
                }
            } else if (xi2Var == null) {
                return;
            }
        }
        if (((ri2) oz6Var.d) != null && xi2Var != null) {
            oz6Var.q(xi2Var);
        }
        if (((ri2) oz6Var.d) != null && (xi2Var2 = (xi2) oz6Var.c) != null) {
            oz6Var.h0(xi2Var2);
        }
        if (xi2Var != null && xi2Var.a.size() > 0 && !xi2Var.c(0).a.startsWith("audio/") && (ui2Var = (ui2) oz6Var.b) != null) {
            ui2Var.k(null, null);
        }
        ri2 ri2Var = (ri2) oz6Var.d;
        if (ri2Var != null && xi2Var != null) {
            ri2Var.d = xi2Var;
            ri2Var.g = 0;
            ri2Var.h = 0;
            ri2Var.p();
        }
        oz6Var.c = xi2Var;
    }

    public final void S(boolean z) {
        g04 g04Var = (g04) ((nz6) ((rk6) this.c).b).c;
        if (g04Var.c != z) {
            if (g04Var.b != null) {
                my3 a = my3.a();
                f04 f04Var = g04Var.b;
                a.getClass();
                oze.a(f04Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(f04Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            g04Var.c = z;
            if (z) {
                g04.a(g04Var.a, my3.a().b());
            }
        }
    }

    public final void T(kr8 kr8Var) {
        this.b = kr8Var;
        if (kr8Var.a() != null) {
            kr8Var.a().getClass();
            String str = kr8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final Drawable U(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = U(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // kq2
    public final void V() {
        dq2 dq2Var = (dq2) this.c;
        dq2Var.v1.d.g3.O(true);
        dq2Var.u1.d.g3.O(true);
    }

    public final void W(ne1 ne1Var) {
        oz6 oz6Var = (oz6) this.b;
        if (ne1Var != null) {
            hze.e("Must be called from the main thread.");
            nc9 nc9Var = ne1Var.j;
            String a = ne1Var.a();
            if (TextUtils.isEmpty(a) || nc9Var == null) {
                return;
            }
            ri2 ri2Var = (ri2) oz6Var.d;
            if (ri2Var == null || !TextUtils.equals(ri2Var.c.a(), a)) {
                oz6Var.n0(new ri2(ne1Var, (uca) this.c, nc9Var));
                hze.e("Must be called from the main thread.");
                CastDevice castDevice = ne1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer r0 = PhotoViewer.r0();
                ui2.h();
                if (r0.F == null || r0.f0 == null || !r0.V0()) {
                    return;
                }
                new d41(r0.f0, new f73()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? nd6.a0(null, null, 2131752035, str) : nd6.M0(2131752036, null)).j();
            }
        }
    }

    public final void X(ArrayList arrayList) {
        kt7 kt7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((jt7) arrayList.get(i)).a == 1) {
                try {
                    kt7Var = new kt7((jt7) arrayList.get(i));
                } catch (it7 unused) {
                    kt7Var = null;
                }
                this.c = kt7Var;
            }
        }
    }

    public final int Y(int i) {
        synchronized (h) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    @Override // vca
    public final void a(oba obaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((ne1) obaVar).a() + " " + i);
        ((oz6) this.b).n0(null);
    }

    @Override // vca
    public final void b(oba obaVar) {
        ne1 ne1Var = (ne1) obaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + ne1Var.a());
        W(ne1Var);
    }

    @Override // hj5
    public final r08 c(dj5 dj5Var, zi5 zi5Var) {
        ((i7f) this.b).getClass();
        return new nz6(new gj5(dj5Var, zi5Var), (List) this.c, (byte) 27);
    }

    @Override // kq2
    public final void close() {
        ((dq2) this.c).n1.F(0);
    }

    @Override // vca
    public final void d(oba obaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((ne1) obaVar).a() + " " + i);
    }

    @Override // td2
    public final void dismiss() {
        ((bw5) this.b).u();
    }

    @Override // vca
    public final void e(oba obaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((ne1) obaVar).a());
    }

    @Override // vca
    public final void f(oba obaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((ne1) obaVar).a() + " " + z);
    }

    @Override // l99
    public final void g() {
        switch (this.a) {
            case 24:
                Point point = hm.q;
                if (point.x > point.y) {
                    ((bl3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    @Override // m1a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // l99
    public final boolean h(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 24:
                bl3 bl3Var = (bl3) this.c;
                if (view instanceof xg3) {
                    xg3 xg3Var = (xg3) view;
                    if (xg3Var.o2) {
                        bl3Var.i5(xg3Var.getDialogId(), view);
                        return true;
                    }
                }
                ok3 ok3Var = bl3Var.A0;
                if (ok3Var != null && ok3Var.getVisibility() == 0 && bl3Var.A0.n) {
                    return false;
                }
                return bl3Var.D4(view, i, f2, ((al3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                xv3 xv3Var = (xv3) this.c;
                if (xv3Var.getParentActivity() != null && (view instanceof ue5)) {
                    ((ImageView) view.getTag(org.telegram.messenger.beta.R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xv3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{nd6.M0(2131751531, null)}, new tv3(this, i, b));
                        xv3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // l99
    public final void i(float f2) {
        switch (this.a) {
            case 24:
                Point point = hm.q;
                if (point.x > point.y) {
                    ((bl3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // m1a
    public final int i0() {
        return 0;
    }

    @Override // vca
    public final void j(oba obaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((ne1) obaVar).a() + " " + i);
    }

    @Override // vca
    public final void k(oba obaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((ne1) obaVar).a() + " " + i);
    }

    @Override // td2
    public final void m() {
        ((bw5) this.b).u();
        zv1 zv1Var = (zv1) this.c;
        zv1Var.Ic(true);
        d41.A(zv1Var, zv1Var.getMessagesController().q2(zv1Var.l6, zv1Var.c(), null), zv1Var.Ca).j();
    }

    @Override // td2
    public final void n() {
        ((bw5) this.b).u();
        zv1 zv1Var = (zv1) this.c;
        if (zv1Var.l6 == 0 || zv1Var.g4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zv1Var.l6);
        if (zv1Var.c() != 0) {
            bundle.putLong("topic_id", zv1Var.c());
        }
        zv1Var.presentFragment(new px8(bundle, zv1Var.Ca));
    }

    @Override // m1a
    public final void o(boolean z, float f2) {
        yl0.m1 = f2;
        ((TextView) this.b).setText("Saturation " + (f2 * 5.0f));
        rpa rpaVar = ((yl0) this.c).l1;
        rpaVar.M();
        rpaVar.K();
    }

    @Override // vca
    public final void p(oba obaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((ne1) obaVar).a() + " " + str);
    }

    @Override // vca
    public final void q(oba obaVar, String str) {
        ne1 ne1Var = (ne1) obaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + ne1Var.a() + " " + str);
        W(ne1Var);
    }

    @Override // td2
    public final void r() {
        int i;
        ((bw5) this.b).u();
        zv1 zv1Var = (zv1) this.c;
        i = ((e) zv1Var).currentAccount;
        SharedPreferences sharedPreferences = ye7.t1(i).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + nr7.p(zv1Var.l6, zv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + nr7.p(zv1Var.l6, zv1Var.c(), false), z2).apply();
        if (d41.a(zv1Var)) {
            d41.S(z ? 1 : 0, zv1Var.getResourceProvider(), zv1Var).j();
        }
        zv1Var.zd(false);
    }

    @Override // td2
    public final void t(int i) {
        ((bw5) this.b).u();
        zv1 zv1Var = (zv1) this.c;
        if (i != 0) {
            zv1Var.getNotificationsController().H(zv1Var.l6, i, zv1Var.c());
            if (d41.a(zv1Var)) {
                d41.z(zv1Var, 5, i, zv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (zv1Var.getMessagesController().q2(zv1Var.l6, zv1Var.c(), null)) {
            zv1Var.Ic(true);
        }
        if (d41.a(zv1Var)) {
            d41.z(zv1Var, 4, i, zv1Var.getResourceProvider()).j();
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        d03 d03Var = (d03) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            x73 x73Var = d03Var.b;
            if (booleanValue) {
                x73Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((n13) d03Var.e.b, new rk6(this, (byte) 20));
            }
            okb.g("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        je4 je4Var = d03Var.g;
        Iterator it = je4.e(((File) je4Var.c).listFiles(d03.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        je4 je4Var2 = d03Var.m.b.b;
        l13.b(je4.e(((File) je4Var2.e).listFiles()));
        l13.b(je4.e(((File) je4Var2.f).listFiles()));
        l13.b(je4.e(((File) je4Var2.g).listFiles()));
        d03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final ej0 u() {
        if (((kr8) this.b) != null) {
            return new ej0(this);
        }
        w3d.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // hj5
    public final r08 v() {
        return new nz6(((i7f) this.b).v(), (List) this.c, (byte) 27);
    }

    public final boolean y(int i) {
        return ((pl4) this.b).a.get(i);
    }

    private final void K() {
    }

    @Override // td2
    public final void l() {
    }

    @Override // m1a
    public final void x() {
    }

    private final void L(float f2) {
    }

    public /* synthetic */ si2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ si2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ si2(byte b, boolean z) {
        this.a = b;
    }

    public si2(Context context) {
        this.a = (byte) 23;
        this.b = context;
        this.c = null;
    }

    public si2(je4 je4Var) {
        this.a = (byte) 2;
        this.b = je4Var;
        this.c = f;
    }

    public si2(AbsSeekBar absSeekBar) {
        this.a = (byte) 1;
        this.b = absSeekBar;
    }

    public si2(EditText editText) {
        this.a = (byte) 6;
        this.b = editText;
        this.c = new rk6(editText);
    }

    public si2(n83 n83Var) {
        this.a = (byte) 20;
        n41 n41Var = new n41((byte) 0);
        n41Var.c = new dmf((byte) 17);
        this.c = n41Var;
        this.b = n83Var;
    }

    public si2(pl4 pl4Var, SparseArray sparseArray) {
        this.a = (byte) 5;
        this.b = pl4Var;
        SparseBooleanArray sparseBooleanArray = pl4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = pl4Var.a(i);
            uk ukVar = (uk) sparseArray.get(a);
            ukVar.getClass();
            sparseArray2.append(a, ukVar);
        }
        this.c = sparseArray2;
    }

    public si2(nba nbaVar, yk2 yk2Var, mc3 mc3Var) {
        this.a = (byte) 26;
        this.b = nbaVar;
        this.c = mc3Var;
    }

    public si2(ze3 ze3Var) {
        this.a = (byte) 22;
        this.c = ze3Var;
    }

    public si2(xv3 xv3Var) {
        this.a = (byte) 25;
        this.c = xv3Var;
        this.b = new Rect();
    }
}
