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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ey3 implements tg9, co5, d79, fr4, lk9, mw5, e79, fd8, kqe, s99 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ey3(EditText editText) {
        this.a = (byte) 1;
        this.b = editText;
        v24 v24Var = new v24(editText);
        this.c = v24Var;
        editText.addTextChangedListener(v24Var);
        if (h14.b == null) {
            synchronized (h14.a) {
                if (h14.b == null) {
                    h14 h14Var = new h14();
                    try {
                        h14.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, h14.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    h14.b = h14Var;
                }
            }
        }
        editText.setEditableFactory(h14.b);
    }

    public static boolean i(Editable editable, KeyEvent keyEvent, boolean z) {
        r6f[] r6fVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (r6fVarArr = (r6f[]) editable.getSpans(selectionStart, selectionEnd, r6f.class)) != null && r6fVarArr.length > 0) {
                for (r6f r6fVar : r6fVarArr) {
                    int spanStart = editable.getSpanStart(r6fVar);
                    int spanEnd = editable.getSpanEnd(r6fVar);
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

    public static ey3 o(int i, boolean z, byte[] bArr, byte[] bArr2) {
        ey3 ey3Var = new ey3((byte) 18, false);
        if (bArr == null || bArr.length == 0) {
            ey3Var.c = null;
            ey3Var.b = null;
            return ey3Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return ey3Var;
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
            ey3Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(p2, 0, 8);
            serializedData4.writeBytes(p, 8, 16);
            serializedData4.writeBytes(p2, 24, 8);
            ey3Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return ey3Var;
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
        ey3Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        ey3Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return ey3Var;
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
    public static boolean q(i14 i14Var, Editable editable, int i, int i2, boolean z) {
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
                r6f[] r6fVarArr = (r6f[]) editable.getSpans(selectionStart, min, r6f.class);
                if (r6fVarArr != null && r6fVarArr.length > 0) {
                    for (r6f r6fVar : r6fVarArr) {
                        int spanStart = editable.getSpanStart(r6fVar);
                        int spanEnd = editable.getSpanEnd(r6fVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    i14Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    i14Var.endBatchEdit();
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
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            jshVar.V(jshVar.R(), 1);
            ((k85) this.c).c.remove(sj2Var);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override // lk9
    public final void C() {
        ((zj8) this.b).run();
    }

    @Override // lk9
    public final void D() {
        ub ubVar = ((jm8) this.c).B0;
        if (ubVar != null) {
            ubVar.invalidate();
        }
    }

    public final void E(int i) {
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            Parcel R = jshVar.R();
            R.writeInt(i);
            jshVar.V(R, 11);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override // lk9
    public final void G() {
        jm8 jm8Var = (jm8) this.c;
        if (jm8Var.O0) {
            jm8Var.O0 = false;
        } else {
            jm8Var.X0.b(1);
            jm8Var.s((o21) o21.a.get(0));
        }
    }

    public final void I(double d) {
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            Parcel R = jshVar.R();
            R.writeDouble(d);
            jshVar.V(R, 5);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void J(int i) {
        sj2 sj2Var = (sj2) this.b;
        sj2Var.getClass();
        try {
            jsh jshVar = (jsh) sj2Var.a;
            Parcel R = jshVar.R();
            R.writeInt(i);
            jshVar.V(R, 9);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override // s99
    public final void M(String str) {
        ((ubf) this.b).a(str);
    }

    @Override // lk9
    public final void N0() {
        jm8 jm8Var = (jm8) this.c;
        if (jm8Var.w0 != null) {
            jm8Var.n0(null, true);
        }
        jm8Var.P0.setViewHidden(true);
    }

    @Override // lk9
    public final boolean T() {
        jm8 jm8Var = (jm8) this.c;
        boolean z = jm8Var.w0 == null;
        if (!z) {
            jm8Var.n0(null, true);
        }
        return z;
    }

    @Override // co5
    public final v88 a(yn5 yn5Var, un5 un5Var) {
        ((d5i) this.b).getClass();
        return new kf4((Object) new bo5(yn5Var, un5Var), this.c, (byte) 1);
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override // co5
    public final v88 c() {
        return new kf4((Object) ((d5i) this.b).c(), this.c, (byte) 1);
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, View view) {
        Rect rect = (Rect) this.b;
        iy3 iy3Var = (iy3) this.c;
        byte b = 0;
        if (iy3Var.getParentActivity() != null && (view instanceof sj5)) {
            ((ImageView) view.getTag(R.id.object_tag)).getHitRect(rect);
            if (!rect.contains((int) f, (int) f2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(iy3Var.getParentActivity());
                alertDialog$Builder.e(new CharSequence[]{fj6.M0(2131751521, null)}, new dy3(this, i, b));
                iy3Var.showDialog(alertDialog$Builder.a);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // fr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(gr4 gr4Var, wy2 wy2Var) {
        lr4 lr4Var;
        int i;
        Throwable th;
        c2a c2aVar;
        ey3 ey3Var;
        fr4 fr4Var;
        byte b = this.a;
        a8f a8fVar = a8f.a;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 7:
                if (wy2Var instanceof lr4) {
                    lr4Var = (lr4) wy2Var;
                    int i2 = lr4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        lr4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = lr4Var.a;
                        i = lr4Var.b;
                        if (i != 0) {
                            wzh.b(obj);
                            c2a c2aVar2 = new c2a(gr4Var, lr4Var.getContext());
                            try {
                                v93 v93Var = (v93) this.b;
                                try {
                                    lr4Var.d = this;
                                    lr4Var.e = gr4Var;
                                    lr4Var.f = c2aVar2;
                                    lr4Var.b = 1;
                                    if (v93Var.invoke(c2aVar2, lr4Var) != sz2Var) {
                                        ey3Var = this;
                                        c2aVar = c2aVar2;
                                    }
                                    return sz2Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    c2aVar = c2aVar2;
                                    c2aVar.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    wzh.b(obj);
                                    return a8fVar;
                                }
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            c2aVar = lr4Var.f;
                            gr4Var = lr4Var.e;
                            ey3Var = lr4Var.d;
                            try {
                                wzh.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                c2aVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        c2aVar.releaseIntercepted();
                        fr4Var = (fr4) ey3Var.c;
                        lr4Var.d = null;
                        lr4Var.e = null;
                        lr4Var.f = null;
                        lr4Var.b = 2;
                        if (fr4Var.f(gr4Var, lr4Var) != sz2Var) {
                            return a8fVar;
                        }
                        return sz2Var;
                    }
                }
                lr4Var = new lr4(this, wy2Var);
                Object obj2 = lr4Var.a;
                i = lr4Var.b;
                if (i != 0) {
                }
                c2aVar.releaseIntercepted();
                fr4Var = (fr4) ey3Var.c;
                lr4Var.d = null;
                lr4Var.e = null;
                lr4Var.f = null;
                lr4Var.b = 2;
                if (fr4Var.f(gr4Var, lr4Var) != sz2Var) {
                }
                return sz2Var;
            default:
                Object f = ((kf4) this.b).f(new rr4(new ji9(), gr4Var, (x93) this.c), wy2Var);
                return f == sz2Var ? f : a8fVar;
        }
    }

    @Override // e79
    public final Object get() {
        switch (this.a) {
            case 6:
                Context context = (Context) ((zd3) this.b).b;
                jz2 jz2Var = (jz2) ((zd3) this.c).b;
                context.getClass();
                jz2Var.getClass();
                return do4.a(ll2.d, new xa8((Object) new kz2((byte) 1), (byte) 13), pih.a(jz2Var), new co4(context, (byte) 0));
            default:
                return new pn7((Context) ((t9) this.b).a, (cl2) ((x33) this.c).get());
        }
    }

    @Override // mw5
    public final lw5 h(ey3 ey3Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) ey3Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new ht6(ey3Var, (ArrayList) this.b, arrayList);
    }

    public final void k(int[] iArr, int i) {
        int i2;
        e05 e05Var = (e05) this.b;
        if (i <= 0) {
            ej6.j("No error correction bytes");
            return;
        }
        int length = iArr.length - i;
        if (length <= 0) {
            ej6.j("No data bytes provided");
            return;
        }
        int length2 = iArr.length;
        short s = e05Var.e;
        short s2 = e05Var.e;
        if (length2 >= s) {
            ej6.j("Block length exceeds field size");
            return;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i4 < 0 || i4 >= s2) {
                dn7.i(iArr[i3], "Invalid data value: ");
                return;
            }
        }
        ArrayList arrayList = (ArrayList) this.c;
        if (i >= arrayList.size()) {
            f05 f05Var = (f05) h50.g(1, arrayList);
            int i5 = (e05Var.g ? 1 : 0) % (s2 - 1);
            for (int size = arrayList.size(); size <= i; size++) {
                int i6 = (size - 1) + i5;
                int[] iArr2 = e05Var.a;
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
                f05Var = f05Var.f(new f05(e05Var, new int[]{1, i2}));
                arrayList.add(f05Var);
            }
        }
        f05 f05Var2 = (f05) arrayList.get(i);
        int[] iArr3 = new int[length];
        System.arraycopy(iArr, 0, iArr3, 0, length);
        if (length == 0) {
            s98.d();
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
            s98.d();
            return;
        }
        int d = e05Var.d(1);
        int length3 = iArr3.length;
        int[] iArr5 = new int[length3 + i];
        for (int i11 = 0; i11 < length3; i11++) {
            iArr5[i11] = e05Var.f(iArr3[i11], d);
        }
        f05 f05Var3 = new f05(e05Var, iArr5);
        if (!e05Var.equals(f05Var2.a)) {
            ej6.j("GenericGFPolys do not have same GenericGF field");
            return;
        }
        if (f05Var2.d()) {
            ej6.j("Divide by 0");
            return;
        }
        f05 f05Var4 = e05Var.c;
        int c = e05Var.c(f05Var2.b(f05Var2.c()));
        while (f05Var3.c() >= f05Var2.c() && !f05Var3.d()) {
            int c2 = f05Var3.c() - f05Var2.c();
            int e = e05Var.e(f05Var3.b(f05Var3.c()), c);
            f05 g = f05Var2.g(c2, e);
            f05Var4 = f05Var4.a(e05Var.a(c2, e));
            f05Var3 = f05Var3.a(g);
        }
        int[] iArr6 = new f05[]{f05Var4, f05Var3}[1].b;
        int length4 = i - iArr6.length;
        for (int i12 = 0; i12 < length4; i12++) {
            iArr[length + i12] = 0;
        }
        System.arraycopy(iArr6, 0, iArr, length + length4, iArr6.length);
    }

    public final byte[] m(m84 m84Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(m84Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(m84Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(m84Var.c);
            dataOutputStream.writeLong(m84Var.d);
            dataOutputStream.write(m84Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            cze.i(e);
            return null;
        }
    }

    @Override // lk9
    public final void q0() {
        jm8 jm8Var = (jm8) this.c;
        jm8Var.j0.a.Z();
        jm8Var.P0.setViewHidden(false);
    }

    public final boolean s(CharSequence charSequence, int i, int i2, m14 m14Var) {
        if (m14Var.c == 0) {
            vd3 vd3Var = (vd3) this.c;
            rn7 b = m14Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            vd3Var.getClass();
            ThreadLocal threadLocal = vd3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = vd3Var.a;
            String sb2 = sb.toString();
            int i3 = t58.a;
            m14Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return m14Var.c == 2;
    }

    @Override // s99
    public final void t0(t99 t99Var) {
        nm.F2(t99Var);
        ((Runnable) this.c).run();
    }

    @Override // fd8
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        String str3;
        m mVar = (m) this.c;
        mVar.C0 = tkcVar;
        mVar.A0 = str;
        mVar.Y0 = z;
        mVar.B0 = str2;
        mVar.N0 = e8cVar;
        aje[] ajeVarArr = mVar.c0;
        aje ajeVar = ajeVarArr[0];
        if (ajeVar != null) {
            ajeVar.setVisibility(0);
            aje ajeVar2 = ajeVarArr[0];
            String str4 = mVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = mVar.B0;
            } else {
                str3 = mVar.B0.substring(0, 1).toUpperCase() + mVar.B0.substring(1);
            }
            ajeVar2.b(R.drawable.msg_payment_card, str3, fj6.M0(2131746946, null), true);
            aje ajeVar3 = ajeVarArr[1];
            if (ajeVar3 != null) {
                ajeVar3.setVisibility(0);
            }
        }
        Runnable runnable = (Runnable) this.b;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    public final boolean x(h67 h67Var, String str) {
        int i = h67Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, h67Var.a) == 0 : context.checkPermission(str, i, h67Var.c) == 0;
    }

    public final void y(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        og8 og8Var = (og8) this.c;
        lmb lmbVar = og8Var.e;
        lmb.E1 = f;
        kmb kmbVar = lmbVar.D0;
        if (kmbVar != null) {
            kmbVar.setSpeed(f);
        }
        tg8 tg8Var = og8Var.x;
        int i = tg8.I3;
        tg8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    @Override // kqe
    public final void z(boolean z, float f) {
        zh8 zh8Var = (zh8) this.b;
        mn8 mn8Var = (mn8) this.c;
        yff yffVar = mn8Var.d;
        if (yffVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * yffVar.U());
            mn8Var.e = U;
            mn8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            nm.r(zh8Var);
            nm.i3(zh8Var, 120L);
        }
    }

    @Override // kqe
    public final void g0() {
    }

    @Override // tg9
    public final void j() {
    }

    @Override // fd8
    public final void t() {
    }

    @Override // kqe
    public final void u() {
    }

    @Override // kqe
    public final void F(float f) {
    }

    @Override // kqe
    public final void H(boolean z) {
    }

    @Override // fd8
    public final void N(eae eaeVar) {
    }

    @Override // kqe
    public final void O(float f) {
    }

    @Override // kqe
    public final void S(long j) {
    }

    @Override // kqe
    public final void W(boolean z) {
    }

    @Override // kqe
    public final void Y(float f) {
    }

    @Override // kqe
    public final void Z(float f) {
    }

    @Override // kqe
    public final void d(int i) {
    }

    @Override // kqe
    public final void e0(float f) {
    }

    @Override // kqe
    public final void g(float f) {
    }

    @Override // kqe
    public final void j0(float f) {
    }

    @Override // kqe
    public final void n(float f) {
    }

    @Override // tg9
    public final void p(float f) {
    }

    @Override // kqe
    public final void r0(long j) {
    }

    @Override // fd8
    public final void w(j6d j6dVar) {
    }

    @Override // kqe
    public final void K(float f, int i) {
    }

    @Override // kqe
    public final void X(float f, int i) {
    }

    @Override // kqe
    public final void d0(float f, int i) {
    }

    @Override // kqe
    public final void l0(int i, long j) {
    }

    @Override // kqe
    public final void r(long j, boolean z) {
    }

    public /* synthetic */ ey3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ey3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ey3(byte b) {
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

    public ey3(e05 e05Var) {
        this.a = (byte) 28;
        this.b = e05Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new f05(e05Var, new int[]{1}));
    }

    public ey3(byte[] bArr) {
        this.a = (byte) 16;
        this.b = bArr;
    }

    public ey3(mn8 mn8Var) {
        this.a = (byte) 25;
        this.c = mn8Var;
        this.b = new zh8(this, (byte) 17);
    }

    public ey3(zia ziaVar, fm5 fm5Var, vd3 vd3Var) {
        this.a = (byte) 2;
        this.b = ziaVar;
        this.c = vd3Var;
    }

    public /* synthetic */ ey3(byte b, boolean z) {
        this.a = b;
    }

    public ey3(iy3 iy3Var) {
        this.a = (byte) 0;
        this.c = iy3Var;
        this.b = new Rect();
    }
}
