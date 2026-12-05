// default package

import android.R;
import android.content.Context;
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
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class aj2 implements wga, m5a, wk0, rj7, vq2, SuccessContinuation, kd9, ql5 {
    public static volatile aj2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final aje f = new aje();
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public aj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 11:
                this.b = new qt9((byte) 10);
                this.c = new SparseIntArray();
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
                k32 k32Var = new k32((byte) 12);
                c.getClass();
                n4f.e("Must be called from the main thread.");
                vga vgaVar = c.c;
                vgaVar.getClass();
                try {
                    ond ondVar = vgaVar.a;
                    qid qidVar = new qid(k32Var);
                    Parcel R = ondVar.R();
                    itd.d(R, qidVar);
                    ondVar.V(R, 4);
                } catch (RemoteException e2) {
                    vga.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", ond.class.getSimpleName());
                }
                this.b = new z17((byte) 23);
                vga b2 = c.b();
                this.c = b2;
                b2.a(this);
                T(b2.c());
                break;
        }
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
    public static boolean A(qz3 qz3Var, Editable editable, int i, int i2, boolean z) {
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
                nfc[] nfcVarArr = (nfc[]) editable.getSpans(selectionStart, min, nfc.class);
                if (nfcVarArr != null && nfcVarArr.length > 0) {
                    for (nfc nfcVar : nfcVarArr) {
                        int spanStart = editable.getSpanStart(nfcVar);
                        int spanEnd = editable.getSpanEnd(nfcVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    qz3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    qz3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static void d(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(q83.a[i]);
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
    public static boolean r(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = xq8.F(i);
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

    public static boolean s(Editable editable, KeyEvent keyEvent, boolean z) {
        nfc[] nfcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (nfcVarArr = (nfc[]) editable.getSpans(selectionStart, selectionEnd, nfc.class)) != null && nfcVarArr.length > 0) {
                for (nfc nfcVar : nfcVarArr) {
                    int spanStart = editable.getSpanStart(nfcVar);
                    int spanEnd = editable.getSpanEnd(nfcVar);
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

    public static aj2 z() {
        aj2 aj2Var;
        aj2 aj2Var2 = d;
        if (aj2Var2 != null) {
            return aj2Var2;
        }
        synchronized (aj2.class) {
            aj2Var = d;
            if (aj2Var == null) {
                aj2Var = new aj2((byte) 0);
                d = aj2Var;
            }
        }
        return aj2Var;
    }

    public final boolean B(CharSequence charSequence, int i, int i2, uz3 uz3Var) {
        if (uz3Var.c == 0) {
            dd3 dd3Var = (dd3) this.c;
            ok7 b = uz3Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            dd3Var.getClass();
            ThreadLocal threadLocal = dd3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = dd3Var.a;
            String sb2 = sb.toString();
            int i3 = m18.a;
            uz3Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return uz3Var.c == 2;
    }

    public final boolean C() {
        return ((zi2) ((z17) this.b).d) != null;
    }

    @Override // vq2
    public final void D(long j) {
        ((e) this.b).presentFragment(bw1.ga(j));
        ((oq2) this.c).dismiss();
    }

    public void E(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        du9 u = du9.u(absSeekBar.getContext(), attributeSet, e, i);
        Drawable n2 = u.n(0);
        if (n2 != null) {
            if (n2 instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) n2;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable Q = Q(animationDrawable.getFrame(i2), true);
                    Q.setLevel(10000);
                    animationDrawable2.addFrame(Q, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                n2 = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(n2);
        }
        Drawable n3 = u.n(1);
        if (n3 != null) {
            absSeekBar.setProgressDrawable(Q(n3, false));
        }
        u.x();
    }

    public final void F(g9 g9Var) {
        ofa ofaVar = (ofa) this.b;
        ((ActionMode.Callback) ofaVar.a).onDestroyActionMode(ofaVar.r(g9Var));
        op opVar = (op) this.c;
        if (opVar.F != null) {
            opVar.f.getDecorView().removeCallbacks(opVar.G);
        }
        if (opVar.E != null) {
            qqc qqcVar = opVar.H;
            if (qqcVar != null) {
                qqcVar.b();
            }
            qqc a = zoc.a(opVar.E);
            a.a(0.0f);
            opVar.H = a;
            a.d(new ep(this, (byte) 2));
        }
        opVar.y = null;
        ViewGroup viewGroup = opVar.K;
        WeakHashMap weakHashMap = zoc.a;
        poc.c(viewGroup);
        opVar.w();
    }

    @Override // wk0
    public final gc6 G(vx6 vx6Var) {
        Uri uri;
        byte[] bArr;
        z17 z17Var = (z17) this.c;
        if (z17Var != null && (((uri = (Uri) z17Var.c) != null && uri.equals(vx6Var.n)) || ((bArr = (byte[]) z17Var.b) != null && Arrays.equals(bArr, vx6Var.k)))) {
            gc6 gc6Var = (gc6) ((z17) this.c).d;
            gc6Var.getClass();
            return gc6Var;
        }
        gc6 G = ((wk0) this.b).G(vx6Var);
        if (G == null) {
            return null;
        }
        this.c = new z17(vx6Var, G);
        return G;
    }

    public final void J(long j, File file) {
        synchronized (((s30) this.c).c) {
            ((s30) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final boolean K(g9 g9Var, o67 o67Var) {
        ViewGroup viewGroup = ((op) this.c).K;
        WeakHashMap weakHashMap = zoc.a;
        poc.c(viewGroup);
        ofa ofaVar = (ofa) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ofaVar.a;
        ymb r = ofaVar.r(g9Var);
        xsa xsaVar = (xsa) ofaVar.d;
        Menu menu = (Menu) xsaVar.get(o67Var);
        if (menu == null) {
            menu = new m77((Context) ofaVar.b, o67Var);
            xsaVar.put(o67Var, menu);
        }
        return callback.onPrepareActionMode(r, menu);
    }

    public final void L(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        rs5 q = rs5.q(hashSet);
        hashSet.clear();
        ps5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            sc3 sc3Var = (sc3) listIterator.next();
            sc3Var.getClass();
            sc3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void M(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void N(sc3 sc3Var) {
        ((HashSet) this.b).add(sc3Var);
        if (((sc3) this.c) != null) {
            return;
        }
        this.c = sc3Var;
        d84 d2 = sc3Var.b.d();
        sc3Var.z = d2;
        qc3 qc3Var = sc3Var.s;
        String str = wjc.a;
        d2.getClass();
        qc3Var.getClass();
        qc3Var.obtainMessage(1, new rc3(ue6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    @Override // wk0
    public final gc6 O(byte[] bArr) {
        byte[] bArr2;
        z17 z17Var = (z17) this.c;
        if (z17Var == null || (bArr2 = (byte[]) z17Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            gc6 O = ((wk0) this.b).O(bArr);
            this.c = new z17(bArr, O);
            return O;
        }
        gc6 gc6Var = (gc6) ((z17) this.c).d;
        gc6Var.getClass();
        return gc6Var;
    }

    public final void P(fj2 fj2Var) {
        cj2 cj2Var;
        fj2 fj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        z17 z17Var = (z17) this.b;
        fj2 fj2Var3 = (fj2) z17Var.c;
        if (to.w()) {
            if (fj2Var3 != null) {
                ArrayList arrayList = fj2Var3.a;
                if (fj2Var != null && arrayList.size() == fj2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ej2 b = fj2Var3.b(i);
                        ej2 b2 = fj2Var.b(i);
                        if (b == null) {
                            if (b2 == null) {
                            }
                        } else if (b2 != null && Objects.equals(b.a, b2.a) && Objects.equals(b.b, b2.b) && Objects.equals(b.c, b2.c) && b.d.equals(b2.d) && b.e == b2.e && b.f == b2.f) {
                        }
                    }
                    return;
                }
            } else if (fj2Var == null) {
                return;
            }
        }
        if (((zi2) z17Var.d) != null && fj2Var != null) {
            z17Var.i(fj2Var);
        }
        if (((zi2) z17Var.d) != null && (fj2Var2 = (fj2) z17Var.c) != null) {
            z17Var.l0(fj2Var2);
        }
        if (fj2Var != null && fj2Var.a.size() > 0 && !fj2Var.b(0).a.startsWith("audio/") && (cj2Var = (cj2) z17Var.b) != null) {
            cj2Var.k(null, null);
        }
        zi2 zi2Var = (zi2) z17Var.d;
        if (zi2Var != null && fj2Var != null) {
            zi2Var.d = fj2Var;
            zi2Var.g = 0;
            zi2Var.h = 0;
            zi2Var.p();
        }
        z17Var.c = fj2Var;
    }

    public final Drawable Q(Drawable drawable, boolean z) {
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
            drawableArr[i] = Q(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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

    public final j9c R(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                qnd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new rq3();
            }
            if (i == iArr[i2]) {
                return ((pz9[]) this.c)[i2];
            }
            i2++;
        }
    }

    @Override // vq2
    public final void S() {
        oq2 oq2Var = (oq2) this.c;
        oq2Var.r1.d.g3.O(true);
        oq2Var.q1.d.g3.O(true);
    }

    public final void T(ne1 ne1Var) {
        z17 z17Var = (z17) this.b;
        if (ne1Var != null) {
            n4f.e("Must be called from the main thread.");
            kg9 kg9Var = ne1Var.j;
            String a = ne1Var.a();
            if (TextUtils.isEmpty(a) || kg9Var == null) {
                return;
            }
            zi2 zi2Var = (zi2) z17Var.d;
            if (zi2Var == null || !TextUtils.equals(zi2Var.c.a(), a)) {
                z17Var.r0(new zi2(ne1Var, (vga) this.c, kg9Var));
                n4f.e("Must be called from the main thread.");
                CastDevice castDevice = ne1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer r0 = PhotoViewer.r0();
                cj2.h();
                if (r0.F == null || r0.f0 == null || !r0.V0()) {
                    return;
                }
                new c41(r0.f0, new w73()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? ag6.a0(null, null, 2131752059, str) : ag6.M0(2131752060, null)).j();
            }
        }
    }

    public final int U(int i) {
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

    @Override // wga
    public final void a(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((ne1) pfaVar).a() + " " + i);
        ((z17) this.b).r0(null);
    }

    @Override // wga
    public final void b(pfa pfaVar) {
        ne1 ne1Var = (ne1) pfaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + ne1Var.a());
        T(ne1Var);
    }

    @Override // wga
    public final void c(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((ne1) pfaVar).a() + " " + i);
    }

    @Override // vq2
    public final void close() {
        ((oq2) this.c).j1.D(0);
    }

    @Override // wga
    public final void e(pfa pfaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((ne1) pfaVar).a());
    }

    @Override // kd9
    public final boolean f(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 24:
                rl3 rl3Var = (rl3) this.c;
                if (view instanceof mh3) {
                    mh3 mh3Var = (mh3) view;
                    if (mh3Var.o2) {
                        rl3Var.i5(mh3Var.getDialogId(), view);
                        return true;
                    }
                }
                fl3 fl3Var = rl3Var.A0;
                if (fl3Var != null && fl3Var.getVisibility() == 0 && rl3Var.A0.n) {
                    return false;
                }
                return rl3Var.D4(view, i, f2, ((ql3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                xw3 xw3Var = (xw3) this.c;
                if (xw3Var.getParentActivity() != null && (view instanceof dh5)) {
                    ((ImageView) view.getTag(org.telegram.messenger.beta.R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xw3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{ag6.M0(2131751555, null)}, new sw3(this, i, b));
                        xw3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // rj7
    public final void g(boolean z) {
        h91 h91Var = ((f91) this.c).b;
        h91Var.y.finishFragment();
        bw1 bw1Var = (bw1) this.b;
        k91 k91Var = h91Var.y;
        bw1Var.k6(k91Var.Q, k91Var.R + 86400, z);
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // wga
    public final void h(pfa pfaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((ne1) pfaVar).a() + " " + z);
    }

    @Override // ql5
    public final p48 i(ml5 ml5Var, il5 il5Var) {
        ((fcf) this.b).getClass();
        return new y17(new pl5(ml5Var, il5Var), (List) this.c, false, (byte) 27);
    }

    @Override // m5a
    public final int i0() {
        return 0;
    }

    @Override // wga
    public final void j(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((ne1) pfaVar).a() + " " + i);
    }

    @Override // kd9
    public final void k() {
        switch (this.a) {
            case 24:
                Point point = pl.q;
                if (point.x > point.y) {
                    ((rl3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    @Override // kd9
    public final void l(float f2) {
        switch (this.a) {
            case 24:
                Point point = pl.q;
                if (point.x > point.y) {
                    ((rl3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // wga
    public final void m(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((ne1) pfaVar).a() + " " + i);
    }

    @Override // m5a
    public final void n(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + wl0.k1);
        wl0.k1 = f2;
        ((wl0) this.c).h1.L();
    }

    @Override // wga
    public final void o(pfa pfaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((ne1) pfaVar).a() + " " + str);
    }

    @Override // wga
    public final void p(pfa pfaVar, String str) {
        ne1 ne1Var = (ne1) pfaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + ne1Var.a() + " " + str);
        T(ne1Var);
    }

    @Override // ql5
    public final p48 q() {
        return new y17(((fcf) this.b).q(), (List) this.c, false, (byte) 27);
    }

    public final void t(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new i40(this, ob3Var, (byte) 0));
        }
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
            o83 o83Var = u03Var.b;
            if (booleanValue) {
                o83Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((e23) u03Var.e.b, new qt9((Object) this, (byte) 23));
            }
            xob.c("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        jg4 jg4Var = u03Var.g;
        Iterator it = jg4.g(((File) jg4Var.c).listFiles(u03.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        jg4 jg4Var2 = u03Var.m.b.b;
        c23.b(jg4.g(((File) jg4Var2.e).listFiles()));
        c23.b(jg4.g(((File) jg4Var2.f).listFiles()));
        c23.b(jg4.g(((File) jg4Var2.h).listFiles()));
        u03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    qk0 qk0Var = (qk0) this.c;
                    if (qk0Var == null) {
                        qk0Var = ((z17) this.b).J();
                        this.c = qk0Var;
                    }
                    return qk0Var.toString();
                } catch (bt7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final int u(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[xq8.F(i)][i2];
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
            if (r(iArr[i10], i2, charSequence)) {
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
                        zf6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i6 += u(iArr[i10], i9, charSequence);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int u = !z ? u(i, i9, charSequence) + 2 : 2;
                    if (u < i11) {
                        i11 = u;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (r(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i15 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i15 < charSequence.length()) {
                i3 += u(3, i15, charSequence);
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            ol4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[xq8.F(i)][i2] = i11;
        ((int[][]) this.c)[xq8.F(i)][i2] = i12;
        return i11;
    }

    public final byte[] v(g74 g74Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(g74Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(g74Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(g74Var.c);
            dataOutputStream.writeLong(g74Var.d);
            dataOutputStream.write(g74Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            xob.d(e2);
            return null;
        }
    }

    public final void w() {
        c62 c62Var = (c62) this.c;
        if (c62Var.V0 == this.b) {
            c62Var.V0 = null;
            c62Var.U0 = false;
        }
    }

    public final hn7 y(int i, long j, boolean z) {
        qt9 qt9Var = (qt9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray p = qt9Var.p(j, 0L);
        hn7 hn7Var = (hn7) (p != null ? p.get(j2) : null);
        if (hn7Var != null || !z) {
            return hn7Var;
        }
        hn7 hn7Var2 = new hn7();
        qt9Var.C(j, 0L, j2, hn7Var2);
        return hn7Var2;
    }

    private final void H() {
    }

    @Override // m5a
    public final void x() {
    }

    private final void I(float f2) {
    }

    public /* synthetic */ aj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ aj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ aj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ aj2(byte b, boolean z) {
        this.a = b;
    }

    public aj2(Context context) {
        this.a = (byte) 23;
        this.b = context;
        this.c = null;
    }

    public aj2(jg4 jg4Var) {
        this.a = (byte) 2;
        this.b = jg4Var;
        this.c = f;
    }

    public aj2(e93 e93Var) {
        this.a = (byte) 20;
        m41 m41Var = new m41((byte) 0);
        m41Var.c = new arf((byte) 17);
        this.c = m41Var;
        this.b = e93Var;
    }

    public aj2(ofa ofaVar, gl2 gl2Var, dd3 dd3Var) {
        this.a = (byte) 26;
        this.b = ofaVar;
        this.c = dd3Var;
    }

    public aj2(Handler handler, m40 m40Var) {
        this.a = (byte) 7;
        if (m40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = m40Var;
    }

    public aj2(pf3 pf3Var) {
        this.a = (byte) 22;
        this.c = pf3Var;
    }

    public aj2(xw3 xw3Var) {
        this.a = (byte) 25;
        this.c = xw3Var;
        this.b = new Rect();
    }
}
