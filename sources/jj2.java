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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class jj2 implements uha, il0, qk7, dr2, SuccessContinuation, pe9, zm5, t49 {
    public static volatile jj2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final rje f = new rje();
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
                this.b = new ou9((byte) 13);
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
                se1 c = se1.c(a.b);
                p32 p32Var = new p32((byte) 12);
                c.getClass();
                f5f.e("Must be called from the main thread.");
                tha thaVar = c.c;
                thaVar.getClass();
                try {
                    fod fodVar = thaVar.a;
                    hjd hjdVar = new hjd(p32Var);
                    Parcel R = fodVar.R();
                    ztd.d(R, hjdVar);
                    fodVar.V(R, 4);
                } catch (RemoteException e2) {
                    tha.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", fod.class.getSimpleName());
                }
                this.b = new x27((byte) 23);
                tha b2 = c.b();
                this.c = b2;
                b2.a(this);
                R(b2.c());
                break;
        }
    }

    public static void p(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(y83.a[i]);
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
    public static boolean q(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = zr8.F(i);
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
        cgc[] cgcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (cgcVarArr = (cgc[]) editable.getSpans(selectionStart, selectionEnd, cgc.class)) != null && cgcVarArr.length > 0) {
                for (cgc cgcVar : cgcVarArr) {
                    int spanStart = editable.getSpanStart(cgcVar);
                    int spanEnd = editable.getSpanEnd(cgcVar);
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

    public static jj2 x() {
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
    public static boolean y(wz3 wz3Var, Editable editable, int i, int i2, boolean z) {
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
                cgc[] cgcVarArr = (cgc[]) editable.getSpans(selectionStart, min, cgc.class);
                if (cgcVarArr != null && cgcVarArr.length > 0) {
                    for (cgc cgcVar : cgcVarArr) {
                        int spanStart = editable.getSpanStart(cgcVar);
                        int spanEnd = editable.getSpanEnd(cgcVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    wz3Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    wz3Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A() {
        return ((ij2) ((x27) this.b).d) != null;
    }

    public void B(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        op9 v = op9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable o = v.o(0);
        if (o != null) {
            if (o instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) o;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable P = P(animationDrawable.getFrame(i2), true);
                    P.setLevel(10000);
                    animationDrawable2.addFrame(P, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                o = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(o);
        }
        Drawable o2 = v.o(1);
        if (o2 != null) {
            absSeekBar.setProgressDrawable(P(o2, false));
        }
        v.y();
    }

    public final void C(h9 h9Var) {
        k7d k7dVar = (k7d) this.b;
        ((ActionMode.Callback) k7dVar.a).onDestroyActionMode(k7dVar.h(h9Var));
        aq aqVar = (aq) this.c;
        if (aqVar.F != null) {
            aqVar.f.getDecorView().removeCallbacks(aqVar.G);
        }
        if (aqVar.E != null) {
            grc grcVar = aqVar.H;
            if (grcVar != null) {
                grcVar.b();
            }
            grc a = qpc.a(aqVar.E);
            a.a(0.0f);
            aqVar.H = a;
            a.d(new qp(this, (byte) 2));
        }
        aqVar.y = null;
        ViewGroup viewGroup = aqVar.K;
        WeakHashMap weakHashMap = qpc.a;
        gpc.c(viewGroup);
        aqVar.w();
    }

    @Override // il0
    public final pd6 F(uy6 uy6Var) {
        Uri uri;
        byte[] bArr;
        x27 x27Var = (x27) this.c;
        if (x27Var != null && (((uri = (Uri) x27Var.c) != null && uri.equals(uy6Var.n)) || ((bArr = (byte[]) x27Var.b) != null && Arrays.equals(bArr, uy6Var.k)))) {
            pd6 pd6Var = (pd6) ((x27) this.c).d;
            pd6Var.getClass();
            return pd6Var;
        }
        pd6 F = ((il0) this.b).F(uy6Var);
        if (F == null) {
            return null;
        }
        this.c = new x27(uy6Var, F);
        return F;
    }

    public final void G(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void H(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
        ((b40) this.c).a.post(new a40(this, j, (ft6) this.b, file, (byte) 1));
    }

    public final boolean I(h9 h9Var, m77 m77Var) {
        ViewGroup viewGroup = ((aq) this.c).K;
        WeakHashMap weakHashMap = qpc.a;
        gpc.c(viewGroup);
        k7d k7dVar = (k7d) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) k7dVar.a;
        ynb h2 = k7dVar.h(h9Var);
        aua auaVar = (aua) k7dVar.d;
        Menu menu = (Menu) auaVar.get(m77Var);
        if (menu == null) {
            menu = new k87((Context) k7dVar.b, m77Var);
            auaVar.put(m77Var, menu);
        }
        return callback.onPrepareActionMode(h2, menu);
    }

    @Override // dr2
    public final void J(long j) {
        ((e) this.b).presentFragment(hw1.ha(j));
        ((wq2) this.c).dismiss();
    }

    public final void K(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        bu5 q = bu5.q(hashSet);
        hashSet.clear();
        zt5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            ad3 ad3Var = (ad3) listIterator.next();
            ad3Var.getClass();
            ad3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void L(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void M(ad3 ad3Var) {
        ((HashSet) this.b).add(ad3Var);
        if (((ad3) this.c) != null) {
            return;
        }
        this.c = ad3Var;
        k84 e2 = ad3Var.b.e();
        ad3Var.z = e2;
        yc3 yc3Var = ad3Var.s;
        String str = nkc.a;
        e2.getClass();
        yc3Var.getClass();
        yc3Var.obtainMessage(1, new zc3(dg6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e2)).sendToTarget();
    }

    public final void N(oj2 oj2Var) {
        lj2 lj2Var;
        oj2 oj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        x27 x27Var = (x27) this.b;
        oj2 oj2Var3 = (oj2) x27Var.c;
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
        if (((ij2) x27Var.d) != null && oj2Var != null) {
            x27Var.i(oj2Var);
        }
        if (((ij2) x27Var.d) != null && (oj2Var2 = (oj2) x27Var.c) != null) {
            x27Var.j0(oj2Var2);
        }
        if (oj2Var != null && oj2Var.a.size() > 0 && !oj2Var.e(0).a.startsWith("audio/") && (lj2Var = (lj2) x27Var.b) != null) {
            lj2Var.k(null, null);
        }
        ij2 ij2Var = (ij2) x27Var.d;
        if (ij2Var != null && oj2Var != null) {
            ij2Var.d = oj2Var;
            ij2Var.g = 0;
            ij2Var.h = 0;
            ij2Var.p();
        }
        x27Var.c = oj2Var;
    }

    @Override // il0
    public final pd6 O(byte[] bArr) {
        byte[] bArr2;
        x27 x27Var = (x27) this.c;
        if (x27Var == null || (bArr2 = (byte[]) x27Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            pd6 O = ((il0) this.b).O(bArr);
            this.c = new x27(bArr, O);
            return O;
        }
        pd6 pd6Var = (pd6) ((x27) this.c).d;
        pd6Var.getClass();
        return pd6Var;
    }

    public final Drawable P(Drawable drawable, boolean z) {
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
            drawableArr[i] = P(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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

    public final dac Q(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                hod.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new yq3();
            }
            if (i == iArr[i2]) {
                return ((m0a[]) this.c)[i2];
            }
            i2++;
        }
    }

    public final void R(we1 we1Var) {
        x27 x27Var = (x27) this.b;
        if (we1Var != null) {
            f5f.e("Must be called from the main thread.");
            ph9 ph9Var = we1Var.j;
            String a = we1Var.a();
            if (TextUtils.isEmpty(a) || ph9Var == null) {
                return;
            }
            ij2 ij2Var = (ij2) x27Var.d;
            if (ij2Var == null || !TextUtils.equals(ij2Var.c.a(), a)) {
                x27Var.p0(new ij2(we1Var, (tha) this.c, ph9Var));
                f5f.e("Must be called from the main thread.");
                CastDevice castDevice = we1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer r0 = PhotoViewer.r0();
                lj2.h();
                if (r0.F == null || r0.f0 == null || !r0.V0()) {
                    return;
                }
                new m41(r0.f0, new e83()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? jh6.a0(null, null, 2131752061, str) : jh6.M0(2131752062, null)).j();
            }
        }
    }

    public final int S(int i) {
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

    @Override // dr2
    public final void Z() {
        wq2 wq2Var = (wq2) this.c;
        wq2Var.r1.d.h3.O(true);
        wq2Var.q1.d.h3.O(true);
    }

    @Override // uha
    public final void a(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((we1) ngaVar).a() + " " + i);
        ((x27) this.b).p0(null);
    }

    @Override // uha
    public final void b(nga ngaVar) {
        we1 we1Var = (we1) ngaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + we1Var.a());
        R(we1Var);
    }

    @Override // pe9
    public final boolean c(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 23:
                am3 am3Var = (am3) this.c;
                if (view instanceof xh3) {
                    xh3 xh3Var = (xh3) view;
                    if (xh3Var.n2) {
                        am3Var.j5(xh3Var.getDialogId(), view);
                        return true;
                    }
                }
                ol3 ol3Var = am3Var.A0;
                if (ol3Var != null && ol3Var.getVisibility() == 0 && am3Var.A0.n) {
                    return false;
                }
                return am3Var.E4(view, i, f2, ((zl3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                dx3 dx3Var = (dx3) this.c;
                if (dx3Var.getParentActivity() != null && (view instanceof mi5)) {
                    ((ImageView) view.getTag(org.telegram.messenger.beta.R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dx3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{jh6.M0(2131751557, null)}, new yw3(this, i, b));
                        dx3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // dr2
    public final void close() {
        ((wq2) this.c).j1.C(0);
    }

    @Override // uha
    public final void d(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((we1) ngaVar).a() + " " + i);
    }

    @Override // uha
    public final void e(nga ngaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((we1) ngaVar).a());
    }

    @Override // qk7
    public final void f(boolean z) {
        s91 s91Var = ((q91) this.c).b;
        s91Var.y.finishFragment();
        hw1 hw1Var = (hw1) this.b;
        v91 v91Var = s91Var.y;
        hw1Var.l6(v91Var.Q, v91Var.R + 86400, z);
    }

    @Override // pe9
    public final void g() {
        switch (this.a) {
            case 23:
                Point point = am.q;
                if (point.x > point.y) {
                    ((am3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    @Override // u49
    public final Object get() {
        Context context = (Context) ((u9) this.b).a;
        qz2 qz2Var = (qz2) ((u9) this.c).a;
        context.getClass();
        qz2Var.getClass();
        return rm4.a(psf.d, new tf8(new rz2((byte) 1), (byte) 11), nne.a(qz2Var), new qm4(context, (byte) 0));
    }

    @Override // zm5
    public final s58 h(vm5 vm5Var, rm5 rm5Var) {
        ((wcf) this.b).getClass();
        return new w27(new ym5(vm5Var, rm5Var), (List) this.c, false, (byte) 26);
    }

    @Override // uha
    public final void i(nga ngaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((we1) ngaVar).a() + " " + z);
    }

    @Override // uha
    public final void j(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((we1) ngaVar).a() + " " + i);
    }

    @Override // uha
    public final void k(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((we1) ngaVar).a() + " " + i);
    }

    @Override // zm5
    public final s58 l() {
        return new w27(((wcf) this.b).l(), (List) this.c, false, (byte) 26);
    }

    @Override // uha
    public final void m(nga ngaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((we1) ngaVar).a() + " " + str);
    }

    @Override // pe9
    public final void n(float f2) {
        switch (this.a) {
            case 23:
                Point point = am.q;
                if (point.x > point.y) {
                    ((am3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // uha
    public final void o(nga ngaVar, String str) {
        we1 we1Var = (we1) ngaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + we1Var.a() + " " + str);
        R(we1Var);
    }

    public final void s(wb3 wb3Var) {
        synchronized (wb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new s40(this, wb3Var, (byte) 0));
        }
    }

    public final int t(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[zr8.F(i)][i2];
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
            if (q(iArr[i10], i2, charSequence)) {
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
                        ih6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i6 += t(iArr[i10], i9, charSequence);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int t = !z ? t(i, i9, charSequence) + 2 : 2;
                    if (t < i11) {
                        i11 = t;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (q(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i15 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i15 < charSequence.length()) {
                i3 += t(3, i15, charSequence);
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
        ((int[][]) this.b)[zr8.F(i)][i2] = i11;
        ((int[][]) this.c)[zr8.F(i)][i2] = i12;
        return i11;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        b13 b13Var = (b13) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            w83 w83Var = b13Var.b;
            if (booleanValue) {
                w83Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((m23) b13Var.e.b, new ou9((Object) this, (byte) 26));
            }
            xpb.d("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        qg4 qg4Var = b13Var.g;
        Iterator it = qg4.g(((File) qg4Var.c).listFiles(b13.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        qg4 qg4Var2 = b13Var.m.b.b;
        k23.b(qg4.g(((File) qg4Var2.e).listFiles()));
        k23.b(qg4.g(((File) qg4Var2.f).listFiles()));
        k23.b(qg4.g(((File) qg4Var2.h).listFiles()));
        b13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    bl0 bl0Var = (bl0) this.c;
                    if (bl0Var == null) {
                        bl0Var = ((x27) this.b).J();
                        this.c = bl0Var;
                    }
                    return bl0Var.toString();
                } catch (bu7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final byte[] u(n74 n74Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(n74Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(n74Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(n74Var.c);
            dataOutputStream.writeLong(n74Var.d);
            dataOutputStream.write(n74Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            xpb.f(e2);
            return null;
        }
    }

    public final void v() {
        i62 i62Var = (i62) this.c;
        if (i62Var.V0 == this.b) {
            i62Var.V0 = null;
            i62Var.U0 = false;
        }
    }

    public final ho7 w(int i, long j, boolean z) {
        ou9 ou9Var = (ou9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray z2 = ou9Var.z(j, 0L);
        ho7 ho7Var = (ho7) (z2 != null ? z2.get(j2) : null);
        if (ho7Var != null || !z) {
            return ho7Var;
        }
        ho7 ho7Var2 = new ho7();
        ou9Var.G(j, 0L, j2, ho7Var2);
        return ho7Var2;
    }

    public final boolean z(CharSequence charSequence, int i, int i2, a04 a04Var) {
        if (a04Var.c == 0) {
            md3 md3Var = (md3) this.c;
            nl7 b = a04Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            md3Var.getClass();
            ThreadLocal threadLocal = md3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = md3Var.a;
            String sb2 = sb.toString();
            int i3 = n28.a;
            a04Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return a04Var.c == 2;
    }

    private final void D() {
    }

    private final void E(float f2) {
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

    public jj2(qg4 qg4Var) {
        this.a = (byte) 2;
        this.b = qg4Var;
        this.c = f;
    }

    public jj2(m93 m93Var) {
        this.a = (byte) 19;
        w41 w41Var = new w41((byte) 0);
        w41Var.c = new rrf((byte) 17);
        this.c = w41Var;
        this.b = m93Var;
    }

    public jj2(k7d k7dVar, pl2 pl2Var, md3 md3Var) {
        this.a = (byte) 25;
        this.b = k7dVar;
        this.c = md3Var;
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

    public jj2(yf3 yf3Var) {
        this.a = (byte) 21;
        this.c = yf3Var;
    }

    public jj2(dx3 dx3Var) {
        this.a = (byte) 24;
        this.c = dx3Var;
        this.b = new Rect();
    }
}
