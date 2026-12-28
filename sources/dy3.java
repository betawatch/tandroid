// default package

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dy3 implements bf9, ao5, l59, er4, ti9, kw5, m59, lb8, jne, x79 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public dy3(EditText editText) {
        this.a = (byte) 1;
        this.b = editText;
        u24 u24Var = new u24(editText);
        this.c = u24Var;
        editText.addTextChangedListener(u24Var);
        if (g14.b == null) {
            synchronized (g14.a) {
                if (g14.b == null) {
                    g14 g14Var = new g14();
                    try {
                        g14.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, g14.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    g14.b = g14Var;
                }
            }
        }
        editText.setEditableFactory(g14.b);
    }

    public static boolean i(Editable editable, KeyEvent keyEvent, boolean z) {
        z2f[] z2fVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (z2fVarArr = (z2f[]) editable.getSpans(selectionStart, selectionEnd, z2f.class)) != null && z2fVarArr.length > 0) {
                for (z2f z2fVar : z2fVarArr) {
                    int spanStart = editable.getSpanStart(z2fVar);
                    int spanEnd = editable.getSpanEnd(z2fVar);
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

    public static dy3 o(int i, boolean z, byte[] bArr, byte[] bArr2) {
        dy3 dy3Var = new dy3((byte) 18, false);
        if (bArr == null || bArr.length == 0) {
            dy3Var.c = null;
            dy3Var.b = null;
            return dy3Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return dy3Var;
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
            dy3Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(p2, 0, 8);
            serializedData4.writeBytes(p, 8, 16);
            serializedData4.writeBytes(p2, 24, 8);
            dy3Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return dy3Var;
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
        dy3Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        dy3Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return dy3Var;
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
    public static boolean q(h14 h14Var, Editable editable, int i, int i2, boolean z) {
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
                z2f[] z2fVarArr = (z2f[]) editable.getSpans(selectionStart, min, z2f.class);
                if (z2fVarArr != null && z2fVarArr.length > 0) {
                    for (z2f z2fVar : z2fVarArr) {
                        int spanStart = editable.getSpanStart(z2fVar);
                        int spanEnd = editable.getSpanEnd(z2fVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    h14Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    h14Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final void A(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void B() {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            pohVar.V(pohVar.R(), 1);
            ((j85) this.c).c.remove(rj2Var);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override // ti9
    public final void C() {
        ((hi8) this.b).run();
    }

    @Override // ti9
    public final void D() {
        ub ubVar = ((rk8) this.c).B0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    public final void E(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            Parcel R = pohVar.R();
            R.writeInt(i);
            pohVar.V(R, 11);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override // ti9
    public final void G() {
        rk8 rk8Var = (rk8) this.c;
        if (rk8Var.O0) {
            rk8Var.O0 = false;
        } else {
            rk8Var.X0.b(1);
            rk8Var.s((n21) n21.a.get(0));
        }
    }

    public final void I(double d) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            Parcel R = pohVar.R();
            R.writeDouble(d);
            pohVar.V(R, 5);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void J(int i) {
        rj2 rj2Var = (rj2) this.b;
        rj2Var.getClass();
        try {
            poh pohVar = (poh) rj2Var.a;
            Parcel R = pohVar.R();
            R.writeInt(i);
            pohVar.V(R, 9);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override // x79
    public final void M(String str) {
        ((d8f) this.b).a(str);
    }

    @Override // ti9
    public final void N0() {
        rk8 rk8Var = (rk8) this.c;
        if (rk8Var.w0 != null) {
            rk8Var.n0(null, true);
        }
        rk8Var.P0.setViewHidden(true);
    }

    @Override // ti9
    public final boolean U() {
        rk8 rk8Var = (rk8) this.c;
        boolean z = rk8Var.w0 == null;
        if (!z) {
            rk8Var.n0(null, true);
        }
        return z;
    }

    @Override // ao5
    public final d78 a(wn5 wn5Var, sn5 sn5Var) {
        ((k1i) this.b).getClass();
        return new jf4((Object) new zn5(wn5Var, sn5Var), this.c, (byte) 1);
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override // ao5
    public final d78 c() {
        return new jf4((Object) ((k1i) this.b).c(), this.c, (byte) 1);
    }

    @Override // bf9
    public final boolean e(float f, float f2, int i, View view) {
        Rect rect = (Rect) this.b;
        hy3 hy3Var = (hy3) this.c;
        byte b = 0;
        if (hy3Var.getParentActivity() != null && (view instanceof qj5)) {
            ((ImageView) view.getTag(R.id.object_tag)).getHitRect(rect);
            if (!rect.contains((int) f, (int) f2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hy3Var.getParentActivity());
                alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131751521, null)}, new cy3(this, i, b));
                hy3Var.showDialog(alertDialog$Builder.a);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // er4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fr4 fr4Var, uy2 uy2Var) {
        kr4 kr4Var;
        int i;
        Throwable th;
        j0a j0aVar;
        dy3 dy3Var;
        er4 er4Var;
        byte b = this.a;
        j4f j4fVar = j4f.a;
        qz2 qz2Var = qz2.a;
        switch (b) {
            case 7:
                if (uy2Var instanceof kr4) {
                    kr4Var = (kr4) uy2Var;
                    int i2 = kr4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        kr4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = kr4Var.a;
                        i = kr4Var.b;
                        if (i != 0) {
                            gwh.b(obj);
                            j0a j0aVar2 = new j0a(fr4Var, kr4Var.getContext());
                            try {
                                u93 u93Var = (u93) this.b;
                                try {
                                    kr4Var.d = this;
                                    kr4Var.e = fr4Var;
                                    kr4Var.f = j0aVar2;
                                    kr4Var.b = 1;
                                    if (u93Var.invoke(j0aVar2, kr4Var) != qz2Var) {
                                        dy3Var = this;
                                        j0aVar = j0aVar2;
                                    }
                                    return qz2Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    j0aVar = j0aVar2;
                                    j0aVar.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    gwh.b(obj);
                                    return j4fVar;
                                }
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j0aVar = kr4Var.f;
                            fr4Var = kr4Var.e;
                            dy3Var = kr4Var.d;
                            try {
                                gwh.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                j0aVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        j0aVar.releaseIntercepted();
                        er4Var = (er4) dy3Var.c;
                        kr4Var.d = null;
                        kr4Var.e = null;
                        kr4Var.f = null;
                        kr4Var.b = 2;
                        if (er4Var.f(fr4Var, kr4Var) != qz2Var) {
                            return j4fVar;
                        }
                        return qz2Var;
                    }
                }
                kr4Var = new kr4(this, uy2Var);
                Object obj2 = kr4Var.a;
                i = kr4Var.b;
                if (i != 0) {
                }
                j0aVar.releaseIntercepted();
                er4Var = (er4) dy3Var.c;
                kr4Var.d = null;
                kr4Var.e = null;
                kr4Var.f = null;
                kr4Var.b = 2;
                if (er4Var.f(fr4Var, kr4Var) != qz2Var) {
                }
                return qz2Var;
            default:
                Object f = ((jf4) this.b).f(new qr4(new rg9(), fr4Var, (w93) this.c), uy2Var);
                return f == qz2Var ? f : j4fVar;
        }
    }

    @Override // m59
    public final Object get() {
        switch (this.a) {
            case 6:
                Context context = (Context) ((yd3) this.b).b;
                hz2 hz2Var = (hz2) ((yd3) this.c).b;
                context.getClass();
                hz2Var.getClass();
                return co4.a(kl2.d, new f98((Object) new iz2((byte) 1), (byte) 13), bfh.a(hz2Var), new bo4(context, (byte) 0));
            default:
                return new km7((Context) ((t9) this.b).a, (bl2) ((w33) this.c).get());
        }
    }

    @Override // kw5
    public final jw5 h(dy3 dy3Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) dy3Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new as6(dy3Var, (ArrayList) this.b, arrayList);
    }

    public final void k(int[] iArr, int i) {
        int i2;
        d05 d05Var = (d05) this.b;
        if (i <= 0) {
            ji6.l("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            ji6.l("No data bytes provided");
            return;
        }
        int length2 = iArr.length;
        short s = d05Var.e;
        short s2 = d05Var.e;
        if (length2 >= s) {
            ji6.l("Block length exceeds field size");
            return;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i4 < 0 || i4 >= s2) {
                yl7.i(iArr[i3], "Invalid data value: ");
                return;
            }
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            e05 e05Var = (e05) h50.g(1, arrayList);
            int i5 = (d05Var.g ? 1 : 0) % (s2 - 1);
            for (int size = arrayList.size(); size <= i; size++) {
                int i6 = (size - 1) + i5;
                int[] iArr2 = d05Var.a;
                if (i6 < 0 || i6 >= iArr2.length) {
                    int i7 = s2 - 1;
                    int i8 = i6 % i7;
                    if (i8 < 0) {
                        i8 += i7;
                    }
                    i2 = iArr2[i8];
                } else {
                    i2 = iArr2[i6];
                }
                e05Var = e05Var.f(new e05(d05Var, new int[]{1, i2}));
                arrayList.add(e05Var);
            }
        }
        e05 e05Var2 = (e05) arrayList.get(i);
        int[] iArr3 = new int[length];
        System.arraycopy(iArr, 0, iArr3, 0, length);
        if (length == 0) {
            q78.d();
            return;
        }
        if (length > 1 && iArr3[0] == 0) {
            int i9 = 1;
            while (i9 < length && iArr3[i9] == 0) {
                i9++;
            }
            if (i9 == length) {
                iArr3 = new int[]{0};
            } else {
                int i10 = length - i9;
                int[] iArr4 = new int[i10];
                System.arraycopy(iArr3, i9, iArr4, 0, i10);
                iArr3 = iArr4;
            }
        }
        if (i < 0) {
            q78.d();
            return;
        }
        int d = d05Var.d(1);
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3 + i];
        for (int i11 = 0; i11 < length3; i11++) {
            iArr5[i11] = d05Var.f(iArr3[i11], d);
        }
        e05 e05Var3 = new e05(d05Var, iArr5);
        if (!d05Var.equals(e05Var2.a)) {
            ji6.l("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (e05Var2.d()) {
            ji6.l("Divide by 0");
            return;
        }
        e05 e05Var4 = d05Var.c;
        int c = d05Var.c(e05Var2.b(e05Var2.c()));
        while (e05Var3.c() >= e05Var2.c() && !e05Var3.d()) {
            int c2 = e05Var3.c() - e05Var2.c();
            int e = d05Var.e(e05Var3.b(e05Var3.c()), c);
            e05 g = e05Var2.g(c2, e);
            e05Var4 = e05Var4.a(d05Var.a(c2, e));
            e05Var3 = e05Var3.a(g);
        }
        int[] iArr6 = new e05[]{e05Var4, e05Var3}[1].b;
        int length4 = i - iArr6.length;
        for (int i12 = 0; i12 < length4; i12++) {
            iArr[length + i12] = 0;
        }
        System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
    }

    public final byte[] m(l84 l84Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(l84Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(l84Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(l84Var.c);
            dataOutputStream.writeLong(l84Var.d);
            dataOutputStream.write(l84Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            wte.l(e);
            return null;
        }
    }

    @Override // x79
    public final void r0(y79 y79Var) {
        nm.F2(y79Var);
        ((Runnable) this.c).run();
    }

    public final boolean s(CharSequence charSequence, int i, int i2, l14 l14Var) {
        if (l14Var.c == 0) {
            ud3 ud3Var = (ud3) this.c;
            mm7 b = l14Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            ud3Var.getClass();
            ThreadLocal threadLocal = ud3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = ud3Var.a;
            String sb2 = sb.toString();
            int i3 = a48.a;
            l14Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return l14Var.c == 2;
    }

    @Override // lb8
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        String str3;
        m mVar = (m) this.c;
        mVar.C0 = bicVar;
        mVar.A0 = str;
        mVar.Y0 = z;
        mVar.B0 = str2;
        mVar.N0 = n5cVar;
        ege[] egeVarArr = mVar.c0;
        ege egeVar = egeVarArr[0];
        if (egeVar != null) {
            egeVar.setVisibility(0);
            ege egeVar2 = egeVarArr[0];
            String str4 = mVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = mVar.B0;
            } else {
                str3 = mVar.B0.substring(0, 1).toUpperCase() + mVar.B0.substring(1);
            }
            egeVar2.b(R.drawable.msg_payment_card, str3, ki6.M0(2131746979, null), true);
            ege egeVar3 = egeVarArr[1];
            if (egeVar3 != null) {
                egeVar3.setVisibility(0);
            }
        }
        Runnable runnable = (Runnable) this.b;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    public final boolean x(z47 z47Var, String str) {
        int i = z47Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, z47Var.a) == 0 : context.checkPermission(str, i, z47Var.c) == 0;
    }

    public final void y(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        we8 we8Var = (we8) this.c;
        qkb qkbVar = we8Var.e;
        qkb.E1 = f;
        pkb pkbVar = qkbVar.D0;
        if (pkbVar != null) {
            pkbVar.setSpeed(f);
        }
        bf8 bf8Var = we8Var.x;
        int i = bf8.I3;
        bf8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    @Override // jne
    public final void z(boolean z, float f) {
        hh8 hh8Var = (hh8) this.b;
        ul8 ul8Var = (ul8) this.c;
        ccf ccfVar = ul8Var.d;
        if (ccfVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * ccfVar.U());
            ul8Var.e = U;
            ul8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            nm.r(hh8Var);
            nm.i3(hh8Var, 120L);
        }
    }

    @Override // ti9
    public final void z0() {
        rk8 rk8Var = (rk8) this.c;
        rk8Var.j0.a.W();
        rk8Var.P0.setViewHidden(false);
    }

    @Override // jne
    public final void h0() {
    }

    @Override // bf9
    public final void j() {
    }

    @Override // lb8
    public final void t() {
    }

    @Override // jne
    public final void u() {
    }

    @Override // jne
    public final void F(float f) {
    }

    @Override // jne
    public final void H(boolean z) {
    }

    @Override // lb8
    public final void N(h7e h7eVar) {
    }

    @Override // jne
    public final void O(float f) {
    }

    @Override // jne
    public final void T(long j) {
    }

    @Override // jne
    public final void X(boolean z) {
    }

    @Override // jne
    public final void Z(float f) {
    }

    @Override // jne
    public final void c0(float f) {
    }

    @Override // jne
    public final void d(int i) {
    }

    @Override // jne
    public final void f0(float f) {
    }

    @Override // jne
    public final void g(float f) {
    }

    @Override // jne
    public final void k0(float f) {
    }

    @Override // jne
    public final void n(float f) {
    }

    @Override // bf9
    public final void p(float f) {
    }

    @Override // jne
    public final void s0(long j) {
    }

    @Override // lb8
    public final void w(p3d p3dVar) {
    }

    @Override // jne
    public final void K(float f, int i) {
    }

    @Override // jne
    public final void Y(float f, int i) {
    }

    @Override // jne
    public final void d0(float f, int i) {
    }

    @Override // jne
    public final void m0(int i, long j) {
    }

    @Override // jne
    public final void r(long j, boolean z) {
    }

    public /* synthetic */ dy3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ dy3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dy3(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
        }
    }

    public dy3(d05 d05Var) {
        this.a = (byte) 28;
        this.b = d05Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new e05(d05Var, new int[]{1}));
    }

    public dy3(byte[] bArr) {
        this.a = (byte) 16;
        this.b = bArr;
    }

    public dy3(ul8 ul8Var) {
        this.a = (byte) 25;
        this.c = ul8Var;
        this.b = new hh8(this, (byte) 15);
    }

    public dy3(fha fhaVar, dm5 dm5Var, ud3 ud3Var) {
        this.a = (byte) 2;
        this.b = fhaVar;
        this.c = ud3Var;
    }

    public /* synthetic */ dy3(byte b, boolean z) {
        this.a = b;
    }

    public dy3(hy3 hy3Var) {
        this.a = (byte) 0;
        this.c = hy3Var;
        this.b = new Rect();
    }
}
