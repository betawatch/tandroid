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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class jj2 implements cia, hl0, dl7, er2, SuccessContinuation, ye9, an5, e59 {
    public static volatile jj2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final yje f = new yje();
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public jj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 10:
                this.b = new fid((byte) 11);
                this.c = new SparseIntArray();
                break;
            case 20:
                this.b = new HashSet();
                break;
            case 26:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                te1 c = te1.c(a.b);
                t32 t32Var = new t32((byte) 12);
                c.getClass();
                o5f.e("Must be called from the main thread.");
                bia biaVar = c.c;
                biaVar.getClass();
                try {
                    mod modVar = biaVar.a;
                    pjd pjdVar = new pjd(t32Var);
                    Parcel R = modVar.R();
                    fud.d(R, pjdVar);
                    modVar.V(R, 4);
                } catch (RemoteException e2) {
                    bia.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", mod.class.getSimpleName());
                }
                this.b = new j37((byte) 23);
                bia b2 = c.b();
                this.c = b2;
                b2.a(this);
                N(b2.c());
                break;
        }
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(a93.a[i]);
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
    public static boolean e(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = js8.F(i);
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

    public static boolean f(Editable editable, KeyEvent keyEvent, boolean z) {
        ogc[] ogcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ogcVarArr = (ogc[]) editable.getSpans(selectionStart, selectionEnd, ogc.class)) != null && ogcVarArr.length > 0) {
                for (ogc ogcVar : ogcVarArr) {
                    int spanStart = editable.getSpanStart(ogcVar);
                    int spanEnd = editable.getSpanEnd(ogcVar);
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

    public static jj2 r() {
        jj2 jj2Var;
        jj2 jj2Var2 = d;
        if (jj2Var2 != null) {
            return jj2Var2;
        }
        synchronized (jj2.class) {
            jj2Var = d;
            if (jj2Var == null) {
                jj2Var = new jj2((byte) 0);
                d = jj2Var;
            }
        }
        return jj2Var;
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
    public static boolean s(yz3 yz3Var, Editable editable, int i, int i2, boolean z) {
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
                ogc[] ogcVarArr = (ogc[]) editable.getSpans(selectionStart, min, ogc.class);
                if (ogcVarArr != null && ogcVarArr.length > 0) {
                    for (ogc ogcVar : ogcVarArr) {
                        int spanStart = editable.getSpanStart(ogcVar);
                        int spanEnd = editable.getSpanEnd(ogcVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    yz3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    yz3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A(h9 h9Var, y77 y77Var) {
        ViewGroup viewGroup = ((aq) this.c).K;
        WeakHashMap weakHashMap = aqc.a;
        qpc.c(viewGroup);
        t7d t7dVar = (t7d) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) t7dVar.a;
        cob i = t7dVar.i(h9Var);
        hua huaVar = (hua) t7dVar.d;
        Menu menu = (Menu) huaVar.get(y77Var);
        if (menu == null) {
            menu = new w87((Context) t7dVar.b, y77Var);
            huaVar.put(y77Var, menu);
        }
        return callback.onPrepareActionMode(i, menu);
    }

    @Override // cia
    public final void B(vga vgaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((xe1) vgaVar).a());
    }

    @Override // cia
    public final void C(vga vgaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((xe1) vgaVar).a() + " " + z);
    }

    @Override // cia
    public final void D(vga vgaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((xe1) vgaVar).a() + " " + i);
    }

    public final void E(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        cu5 q = cu5.q(hashSet);
        hashSet.clear();
        au5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            cd3 cd3Var = (cd3) listIterator.next();
            cd3Var.getClass();
            cd3Var.l(z ? 1 : 3, exc);
        }
    }

    @Override // hl0
    public final qd6 F(gz6 gz6Var) {
        Uri uri;
        byte[] bArr;
        j37 j37Var = (j37) this.c;
        if (j37Var != null && (((uri = (Uri) j37Var.c) != null && uri.equals(gz6Var.n)) || ((bArr = (byte[]) j37Var.b) != null && Arrays.equals(bArr, gz6Var.k)))) {
            qd6 qd6Var = (qd6) ((j37) this.c).d;
            qd6Var.getClass();
            return qd6Var;
        }
        qd6 F = ((hl0) this.b).F(gz6Var);
        if (F == null) {
            return null;
        }
        this.c = new j37(gz6Var, F);
        return F;
    }

    public final void G(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void H(cd3 cd3Var) {
        ((HashSet) this.b).add(cd3Var);
        if (((cd3) this.c) != null) {
            return;
        }
        this.c = cd3Var;
        l84 e2 = cd3Var.b.e();
        cd3Var.z = e2;
        ad3 ad3Var = cd3Var.s;
        String str = wkc.a;
        e2.getClass();
        ad3Var.getClass();
        ad3Var.obtainMessage(1, new bd3(eg6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e2)).sendToTarget();
    }

    public final void I(oj2 oj2Var) {
        lj2 lj2Var;
        oj2 oj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        j37 j37Var = (j37) this.b;
        oj2 oj2Var3 = (oj2) j37Var.c;
        if (fp.w()) {
            if (oj2Var3 != null) {
                ArrayList arrayList = oj2Var3.a;
                if (oj2Var != null && arrayList.size() == oj2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        nj2 e2 = oj2Var3.e(i);
                        nj2 e3 = oj2Var.e(i);
                        if (e2 == null) {
                            if (e3 == null) {
                            }
                        } else if (e3 != null && Objects.equals(e2.a, e3.a) && Objects.equals(e2.b, e3.b) && Objects.equals(e2.c, e3.c) && e2.d.equals(e3.d) && e2.e == e3.e && e2.f == e3.f) {
                        }
                    }
                    return;
                }
            } else if (oj2Var == null) {
                return;
            }
        }
        if (((ij2) j37Var.d) != null && oj2Var != null) {
            j37Var.i(oj2Var);
        }
        if (((ij2) j37Var.d) != null && (oj2Var2 = (oj2) j37Var.c) != null) {
            j37Var.m0(oj2Var2);
        }
        if (oj2Var != null && oj2Var.a.size() > 0 && !oj2Var.e(0).a.startsWith("audio/") && (lj2Var = (lj2) j37Var.b) != null) {
            lj2Var.k(null, null);
        }
        ij2 ij2Var = (ij2) j37Var.d;
        if (ij2Var != null && oj2Var != null) {
            ij2Var.d = oj2Var;
            ij2Var.g = 0;
            ij2Var.h = 0;
            ij2Var.p();
        }
        j37Var.c = oj2Var;
    }

    public final Drawable J(Drawable drawable, boolean z) {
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
            drawableArr[i] = J(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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

    @Override // cia
    public final void K(vga vgaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((xe1) vgaVar).a() + " " + i);
    }

    public final jac L(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                ood.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new zq3();
            }
            if (i == iArr[i2]) {
                return ((v0a[]) this.c)[i2];
            }
            i2++;
        }
    }

    @Override // er2
    public final void M(long j) {
        ((e) this.b).presentFragment(kw1.ga(j));
        ((xq2) this.c).dismiss();
    }

    public final void N(xe1 xe1Var) {
        j37 j37Var = (j37) this.b;
        if (xe1Var != null) {
            o5f.e("Must be called from the main thread.");
            yh9 yh9Var = xe1Var.j;
            String a = xe1Var.a();
            if (TextUtils.isEmpty(a) || yh9Var == null) {
                return;
            }
            ij2 ij2Var = (ij2) j37Var.d;
            if (ij2Var == null || !TextUtils.equals(ij2Var.c.a(), a)) {
                j37Var.r0(new ij2(xe1Var, (bia) this.c, yh9Var));
                o5f.e("Must be called from the main thread.");
                CastDevice castDevice = xe1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer r0 = PhotoViewer.r0();
                lj2.h();
                if (r0.F == null || r0.f0 == null || !r0.V0()) {
                    return;
                }
                new m41(r0.f0, new g83()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? kh6.a0(null, null, 2131752060, str) : kh6.M0(2131752061, null)).j();
            }
        }
    }

    @Override // cia
    public final void O(vga vgaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((xe1) vgaVar).a() + " " + str);
    }

    @Override // cia
    public final void P(vga vgaVar, String str) {
        xe1 xe1Var = (xe1) vgaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + xe1Var.a() + " " + str);
        N(xe1Var);
    }

    @Override // hl0
    public final qd6 Q(byte[] bArr) {
        byte[] bArr2;
        j37 j37Var = (j37) this.c;
        if (j37Var == null || (bArr2 = (byte[]) j37Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            qd6 Q = ((hl0) this.b).Q(bArr);
            this.c = new j37(bArr, Q);
            return Q;
        }
        qd6 qd6Var = (qd6) ((j37) this.c).d;
        qd6Var.getClass();
        return qd6Var;
    }

    public final int R(int i) {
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

    @Override // an5
    public final d68 a(wm5 wm5Var, sm5 sm5Var) {
        ((edf) this.b).getClass();
        return new i37(new zm5(wm5Var, sm5Var), (List) this.c, false, (byte) 26);
    }

    @Override // er2
    public final void b0() {
        xq2 xq2Var = (xq2) this.c;
        xq2Var.r1.d.h3.O(true);
        xq2Var.q1.d.h3.O(true);
    }

    @Override // ye9
    public final boolean c(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 23:
                bm3 bm3Var = (bm3) this.c;
                if (view instanceof yh3) {
                    yh3 yh3Var = (yh3) view;
                    if (yh3Var.n2) {
                        bm3Var.i5(yh3Var.getDialogId(), view);
                        return true;
                    }
                }
                pl3 pl3Var = bm3Var.A0;
                if (pl3Var != null && pl3Var.getVisibility() == 0 && bm3Var.A0.n) {
                    return false;
                }
                return bm3Var.D4(view, i, f2, ((am3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                fx3 fx3Var = (fx3) this.c;
                if (fx3Var.getParentActivity() != null && (view instanceof ni5)) {
                    ((ImageView) view.getTag(org.telegram.messenger.beta.R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fx3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{kh6.M0(2131751556, null)}, new ax3(this, i, b));
                        fx3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // er2
    public final void close() {
        ((xq2) this.c).j1.E(0);
    }

    @Override // an5
    public final d68 d() {
        return new i37(((edf) this.b).d(), (List) this.c, false, (byte) 26);
    }

    @Override // dl7
    public final void g(boolean z) {
        s91 s91Var = ((q91) this.c).b;
        s91Var.y.finishFragment();
        kw1 kw1Var = (kw1) this.b;
        v91 v91Var = s91Var.y;
        kw1Var.k6(v91Var.Q, v91Var.R + 86400, z);
    }

    @Override // f59
    public final Object get() {
        Context context = (Context) ((bw5) this.b).a;
        tz2 tz2Var = (tz2) ((bw5) this.c).a;
        context.getClass();
        tz2Var.getClass();
        return rm4.a(xsf.d, new wl8((Object) new uz2((byte) 1), (byte) 8), vne.a(tz2Var), new qm4(context, (byte) 0));
    }

    public final void h(yb3 yb3Var) {
        synchronized (yb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new s40(this, yb3Var, (byte) 0));
        }
    }

    public final int i(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[js8.F(i)][i2];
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
            if (e(iArr[i10], i2, charSequence)) {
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
                        jh6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i6 += i(iArr[i10], i9, charSequence);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int i15 = !z ? i(i, i9, charSequence) + 2 : 2;
                    if (i15 < i11) {
                        i11 = i15;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (e(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i16 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i16 < charSequence.length()) {
                i3 += i(3, i16, charSequence);
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            ul4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[js8.F(i)][i2] = i11;
        ((int[][]) this.c)[js8.F(i)][i2] = i12;
        return i11;
    }

    @Override // ye9
    public final void j() {
        switch (this.a) {
            case 23:
                Point point = bm.q;
                if (point.x > point.y) {
                    ((bm3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    public final byte[] k(o74 o74Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(o74Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(o74Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(o74Var.c);
            dataOutputStream.writeLong(o74Var.d);
            dataOutputStream.write(o74Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            bqb.f(e2);
            return null;
        }
    }

    @Override // cia
    public final void l(vga vgaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((xe1) vgaVar).a() + " " + i);
        ((j37) this.b).r0(null);
    }

    @Override // cia
    public final void m(vga vgaVar) {
        xe1 xe1Var = (xe1) vgaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + xe1Var.a());
        N(xe1Var);
    }

    public final void n() {
        l62 l62Var = (l62) this.c;
        if (l62Var.V0 == this.b) {
            l62Var.V0 = null;
            l62Var.U0 = false;
        }
    }

    @Override // ye9
    public final void o(float f2) {
        switch (this.a) {
            case 23:
                Point point = bm.q;
                if (point.x > point.y) {
                    ((bm3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // cia
    public final void p(vga vgaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((xe1) vgaVar).a() + " " + i);
    }

    public final uo7 q(int i, long j, boolean z) {
        fid fidVar = (fid) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray y = fidVar.y(j, 0L);
        uo7 uo7Var = (uo7) (y != null ? y.get(j2) : null);
        if (uo7Var != null || !z) {
            return uo7Var;
        }
        uo7 uo7Var2 = new uo7();
        fidVar.E(j, 0L, j2, uo7Var2);
        return uo7Var2;
    }

    public final boolean t(CharSequence charSequence, int i, int i2, c04 c04Var) {
        if (c04Var.c == 0) {
            od3 od3Var = (od3) this.c;
            am7 b = c04Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            od3Var.getClass();
            ThreadLocal threadLocal = od3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = od3Var.a;
            String sb2 = sb.toString();
            int i3 = z28.a;
            c04Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return c04Var.c == 2;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        e13 e13Var = (e13) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            y83 y83Var = e13Var.b;
            if (booleanValue) {
                y83Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((o23) e13Var.e.b, new fid(this, (byte) 24));
            }
            bqb.d("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        rg4 rg4Var = e13Var.g;
        Iterator it = rg4.g(((File) rg4Var.c).listFiles(e13.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        rg4 rg4Var2 = e13Var.m.b.b;
        m23.b(rg4.g(((File) rg4Var2.e).listFiles()));
        m23.b(rg4.g(((File) rg4Var2.f).listFiles()));
        m23.b(rg4.g(((File) rg4Var2.h).listFiles()));
        e13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    al0 al0Var = (al0) this.c;
                    if (al0Var == null) {
                        al0Var = ((j37) this.b).M();
                        this.c = al0Var;
                    }
                    return al0Var.toString();
                } catch (nu7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final boolean u() {
        return ((ij2) ((j37) this.b).d) != null;
    }

    public void v(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        kv9 v = kv9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable p = v.p(0);
        if (p != null) {
            if (p instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) p;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable J = J(animationDrawable.getFrame(i2), true);
                    J.setLevel(10000);
                    animationDrawable2.addFrame(J, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                p = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(p);
        }
        Drawable p2 = v.p(1);
        if (p2 != null) {
            absSeekBar.setProgressDrawable(J(p2, false));
        }
        v.y();
    }

    public final void w(h9 h9Var) {
        t7d t7dVar = (t7d) this.b;
        ((ActionMode.Callback) t7dVar.a).onDestroyActionMode(t7dVar.i(h9Var));
        aq aqVar = (aq) this.c;
        if (aqVar.F != null) {
            aqVar.f.getDecorView().removeCallbacks(aqVar.G);
        }
        if (aqVar.E != null) {
            qrc qrcVar = aqVar.H;
            if (qrcVar != null) {
                qrcVar.b();
            }
            qrc a = aqc.a(aqVar.E);
            a.a(0.0f);
            aqVar.H = a;
            a.d(new qp(this, (byte) 2));
        }
        aqVar.y = null;
        ViewGroup viewGroup = aqVar.K;
        WeakHashMap weakHashMap = aqc.a;
        qpc.c(viewGroup);
        aqVar.w();
    }

    public final void z(long j, File file) {
        synchronized (((c40) this.c).c) {
            ((c40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    private final void x() {
    }

    private final void y(float f2) {
    }

    public /* synthetic */ jj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ jj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ jj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ jj2(byte b, boolean z) {
        this.a = b;
    }

    public jj2(Context context) {
        this.a = (byte) 22;
        this.b = context;
        this.c = null;
    }

    public jj2(rg4 rg4Var) {
        this.a = (byte) 2;
        this.b = rg4Var;
        this.c = f;
    }

    public jj2(o93 o93Var) {
        this.a = (byte) 19;
        w41 w41Var = new w41((byte) 0);
        w41Var.c = new zrf((byte) 17);
        this.c = w41Var;
        this.b = o93Var;
    }

    public jj2(t7d t7dVar, pl2 pl2Var, od3 od3Var) {
        this.a = (byte) 25;
        this.b = t7dVar;
        this.c = od3Var;
    }

    public jj2(Handler handler, w40 w40Var) {
        this.a = (byte) 7;
        if (w40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = w40Var;
    }

    public jj2(zf3 zf3Var) {
        this.a = (byte) 21;
        this.c = zf3Var;
    }

    public jj2(fx3 fx3Var) {
        this.a = (byte) 24;
        this.c = fx3Var;
        this.b = new Rect();
    }
}
