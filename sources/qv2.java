// default package

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qv2 implements jv2, azb, me9 {
    public static final ov2 n = new ov2((byte) 0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public qv2(Executor executor, ArrayList arrayList, ArrayList arrayList2, nv2 nv2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        yb4 yb4Var = new yb4(executor);
        this.e = yb4Var;
        this.h = nv2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(yu2.c(yb4Var, yb4.class, nyb.class, uf9.class));
        arrayList3.add(yu2.c(this, qv2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            yu2 yu2Var = (yu2) obj;
            if (yu2Var != null) {
                arrayList3.add(yu2Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((ne9) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((nv2) this.h).d(componentRegistrar));
                        it.remove();
                    }
                } catch (a56 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((yu2) it2.next()).b.toArray();
                int length = array.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        Object obj3 = array[i4];
                        if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (((HashSet) this.d).contains(obj3.toString())) {
                                it2.remove();
                                break;
                            }
                            ((HashSet) this.d).add(obj3.toString());
                        }
                        i4++;
                    }
                }
            }
            if (((HashMap) this.a).isEmpty()) {
                x5f.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                x5f.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                yu2 yu2Var2 = (yu2) obj4;
                ((HashMap) this.a).put(yu2Var2, new nf6(new pv2(this, yu2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(u());
            q();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            h((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] d(int i, int i2, dh1 dh1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) dh1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = l(j38.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = j38.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = l(j38.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] k() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = j38.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = l(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = j38.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(j38.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(j38.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = l(j38.d4, ((i2 & 1) != 0 ? 43 : 0) + j38.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + j38.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + j38.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = l(j38.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void n(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        int i5;
        int f;
        int i6;
        byte[] bArr2;
        boolean z2;
        int i7;
        int f2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        boolean z4;
        int f3;
        int i12;
        Paint paint2 = paint;
        dh1 dh1Var = new dh1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (dh1Var.b() != 0) {
            int i15 = 8;
            int f4 = dh1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = dh1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (dh1Var.e()) {
                                    f = dh1Var.f(3) + 3;
                                    z = z5;
                                    i4 = dh1Var.f(2);
                                } else {
                                    if (dh1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = dh1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = dh1Var.f(4) + 12;
                                            i4 = dh1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = dh1Var.f(8) + 29;
                                            i4 = dh1Var.f(2);
                                            z = z5;
                                        }
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    i4 = 0;
                                }
                                i5 = f;
                            }
                            if (i5 == 0 || paint2 == null) {
                                i6 = i13;
                            } else {
                                if (bArr6 != 0) {
                                    i4 = bArr6[i4];
                                }
                                paint2.setColor(iArr[i4]);
                                i6 = i13;
                                canvas.drawRect(i13, i14, i13 + i5, i14 + 1, paint2);
                            }
                            i13 = i6 + i5;
                            if (z) {
                                dh1Var.c();
                                break;
                            } else {
                                paint2 = paint;
                                z5 = z;
                            }
                        }
                    case 17:
                        if (i == 3) {
                            bArr2 = bArr4 == null ? w : bArr4;
                        } else {
                            bArr2 = null;
                        }
                        boolean z6 = false;
                        while (true) {
                            int f7 = dh1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (dh1Var.e()) {
                                if (dh1Var.e()) {
                                    int f8 = dh1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = dh1Var.f(i18) + 9;
                                            f2 = dh1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = dh1Var.f(i15) + 25;
                                            f2 = dh1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = dh1Var.f(i17) + 4;
                                    i8 = dh1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = dh1Var.f(i16);
                                if (f9 != 0) {
                                    i7 = f9 + 2;
                                    z2 = z6;
                                    i8 = 0;
                                } else {
                                    z2 = true;
                                    i7 = 0;
                                    i8 = 0;
                                }
                            }
                            if (i7 == 0 || paint2 == null) {
                                i9 = i13;
                                i10 = i16;
                                i11 = i17;
                            } else {
                                if (bArr2 != 0) {
                                    i8 = bArr2[i8];
                                }
                                paint2.setColor(iArr[i8]);
                                i10 = i16;
                                i11 = 2;
                                i9 = i13;
                                canvas.drawRect(i13, i14, i13 + i7, i14 + 1, paint2);
                            }
                            i13 = i9 + i7;
                            if (z2) {
                                dh1Var.c();
                                break;
                            } else {
                                z6 = z2;
                                i16 = i10;
                                i17 = i11;
                                i18 = 4;
                                i15 = 8;
                            }
                        }
                    case 18:
                        while (true) {
                            int f10 = dh1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (dh1Var.e()) {
                                z4 = z3;
                                f3 = dh1Var.f(7);
                                f10 = dh1Var.f(8);
                            } else {
                                int f11 = dh1Var.f(7);
                                if (f11 != 0) {
                                    z4 = z3;
                                    f3 = f11;
                                    f10 = 0;
                                } else {
                                    z4 = true;
                                    f10 = 0;
                                    f3 = 0;
                                }
                            }
                            if (f3 == 0 || paint2 == null) {
                                i12 = i13;
                            } else {
                                paint2.setColor(iArr[f10]);
                                i12 = i13;
                                canvas.drawRect(i13, i14, i13 + f3, i14 + 1, paint2);
                            }
                            i13 = i12 + f3;
                            z3 = z4 ? false : z4;
                        }
                        break;
                    default:
                        switch (f4) {
                            case 32:
                                bArr5 = d(4, 4, dh1Var);
                                break;
                            case 33:
                                bArr3 = d(4, 8, dh1Var);
                                break;
                            case 34:
                                bArr4 = d(16, 8, dh1Var);
                                break;
                        }
                }
            } else {
                i14 += 2;
                i13 = i2;
            }
            paint2 = paint;
        }
    }

    public static cz3 o(dh1 dh1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = dh1Var.f(8);
        dh1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] k = k();
        while (i7 > 0) {
            int f4 = dh1Var.f(i5);
            int f5 = dh1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : k;
            if ((f5 & 1) != 0) {
                i3 = dh1Var.f(i5);
                i4 = dh1Var.f(i5);
                f = dh1Var.f(i5);
                f2 = dh1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = dh1Var.f(6) << i6;
                int f7 = dh1Var.f(4) << 4;
                f = dh1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = dh1Var.f(i6) << 6;
                i3 = f6;
                i4 = f7;
            }
            if (i3 == 0) {
                i4 = i8;
                f = i4;
                f2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = f - 128;
            iArr2[f4] = l((byte) (255 - (f2 & j38.d4)), ayc.j((int) ((1.402d * d2) + d), 0, j38.d4), ayc.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, j38.d4), ayc.j((int) ((d3 * 1.772d) + d), 0, j38.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            k = k;
            i5 = 8;
            i6 = 2;
        }
        return new cz3(f3, iArr, i9, k);
    }

    public static ez3 p(dh1 dh1Var) {
        byte[] bArr;
        int f = dh1Var.f(16);
        dh1Var.n(4);
        int f2 = dh1Var.f(2);
        boolean e = dh1Var.e();
        dh1Var.n(1);
        byte[] bArr2 = ayc.b;
        if (f2 == 1) {
            dh1Var.n(dh1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = dh1Var.f(16);
            int f4 = dh1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                dh1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                dh1Var.i(f4, bArr);
                return new ez3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ez3(f, e, bArr2, bArr);
    }

    public static void v(FrameLayout frameLayout) {
        cc5 cc5Var = cc5.e;
        Context context = frameLayout.getContext();
        int c = cc5Var.c(context, dc5.a);
        String b = jvd.b(context, c);
        String c2 = jvd.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = cc5Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new wi3(context, a));
        }
    }

    @Override // jv2
    public final Object a(Class cls) {
        return g(ei9.a(cls));
    }

    @Override // jv2
    public final Set b(ei9 ei9Var) {
        ne9 ne9Var;
        synchronized (this) {
            ne9Var = (pf6) ((HashMap) this.c).get(ei9Var);
            if (ne9Var == null) {
                ne9Var = n;
            }
        }
        return (Set) ne9Var.get();
    }

    @Override // jv2
    public final ne9 c(Class cls) {
        return f(ei9.a(cls));
    }

    @Override // jv2
    public final qa8 e(ei9 ei9Var) {
        ne9 f = f(ei9Var);
        return f == null ? new qa8(qa8.c, qa8.d) : f instanceof qa8 ? (qa8) f : new qa8(null, f);
    }

    @Override // jv2
    public final synchronized ne9 f(ei9 ei9Var) {
        clf.a(ei9Var, "Null interface requested.");
        return (ne9) ((HashMap) this.b).get(ei9Var);
    }

    @Override // jv2
    public final Object g(ei9 ei9Var) {
        ne9 f = f(ei9Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override // me9
    public final Object get() {
        Context context = (Context) ((v9) this.a).a;
        rt7 rt7Var = (rt7) ((me9) this.b).get();
        daa daaVar = (daa) ((me9) this.c).get();
        b73 b73Var = (b73) ((xh8) this.d).get();
        Executor executor = (Executor) ((me9) this.e).get();
        daa daaVar2 = (daa) ((me9) this.f).get();
        dcd dcdVar = new dcd();
        vrf vrfVar = new vrf((byte) 29);
        daa daaVar3 = (daa) ((me9) this.h).get();
        vc0 vc0Var = new vc0();
        vc0Var.a = context;
        vc0Var.b = rt7Var;
        vc0Var.c = daaVar;
        vc0Var.d = b73Var;
        vc0Var.e = executor;
        vc0Var.f = daaVar2;
        vc0Var.g = dcdVar;
        vc0Var.h = vrfVar;
        vc0Var.i = daaVar3;
        return vc0Var;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            yu2 yu2Var = (yu2) entry.getKey();
            ne9 ne9Var = (ne9) entry.getValue();
            byte b = yu2Var.d;
            if (b == 1 || (b == 2 && z)) {
                ne9Var.get();
            }
        }
        yb4 yb4Var = (yb4) this.e;
        synchronized (yb4Var) {
            arrayDeque = yb4Var.b;
            if (arrayDeque != null) {
                yb4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw yz6.j(it);
            }
        }
    }

    @Override // azb
    public final /* synthetic */ pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    public final void m(boolean z) {
        HashMap hashMap;
        AtomicReference atomicReference = (AtomicReference) this.f;
        Boolean valueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap((HashMap) this.a);
        }
        h(hashMap, z);
    }

    public final void q() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (yu2 yu2Var : ((HashMap) this.a).keySet()) {
            for (fl3 fl3Var : yu2Var.c) {
                boolean z = fl3Var.b == 2;
                ei9 ei9Var = fl3Var.a;
                if (z && !hashMap2.containsKey(ei9Var)) {
                    Set set = Collections.EMPTY_SET;
                    pf6 pf6Var = new pf6();
                    pf6Var.b = null;
                    pf6Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    pf6Var.a.addAll(set);
                    hashMap2.put(ei9Var, pf6Var);
                } else if (hashMap.containsKey(ei9Var)) {
                    continue;
                } else {
                    byte b = fl3Var.b;
                    if (b == 1) {
                        throw new gl3("Unsatisfied dependency for component " + yu2Var + ": " + ei9Var);
                    }
                    if (b != 2) {
                        hashMap.put(ei9Var, new qa8(qa8.c, qa8.d));
                    }
                }
            }
        }
    }

    public final ArrayList r(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yu2 yu2Var = (yu2) obj;
            if (!yu2Var.e) {
                ne9 ne9Var = (ne9) ((HashMap) this.a).get(yu2Var);
                for (ei9 ei9Var : yu2Var.b) {
                    if (hashMap.containsKey(ei9Var)) {
                        arrayList2.add(new ke2((qa8) ((ne9) hashMap.get(ei9Var)), ne9Var, (byte) 23));
                    } else {
                        hashMap.put(ei9Var, ne9Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // azb
    public final void reset() {
        iz3 iz3Var = (iz3) this.f;
        iz3Var.c.clear();
        iz3Var.d.clear();
        iz3Var.e.clear();
        iz3Var.f.clear();
        iz3Var.g.clear();
        iz3Var.h = null;
        iz3Var.i = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // azb
    public final void s(byte[] bArr, int i, int i2, zyb zybVar, ny2 ny2Var) {
        r93 r93Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        gz3 gz3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        gz3 gz3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        qv2 qv2Var = this;
        dh1 dh1Var = new dh1(i + i2, bArr);
        dh1Var.l(i);
        Paint paint3 = (Paint) qv2Var.b;
        Canvas canvas = (Canvas) qv2Var.c;
        iz3 iz3Var = (iz3) qv2Var.f;
        SparseArray sparseArray4 = iz3Var.f;
        SparseArray sparseArray5 = iz3Var.g;
        int i16 = iz3Var.b;
        SparseArray sparseArray6 = iz3Var.c;
        SparseArray sparseArray7 = iz3Var.d;
        SparseArray sparseArray8 = iz3Var.e;
        int i17 = iz3Var.a;
        while (dh1Var.b() >= 48 && dh1Var.f(8) == 15) {
            int f = dh1Var.f(8);
            int f2 = dh1Var.f(16);
            int f3 = dh1Var.f(16);
            int d = dh1Var.d() + f3;
            if ((f3 << 3) > dh1Var.b()) {
                j3e.g("DvbParser", "Data field length exceeds limit");
                dh1Var.n(dh1Var.b());
                sparseArray3 = sparseArray5;
                i10 = i16;
                paint2 = paint3;
                i11 = i17;
            } else {
                switch (f) {
                    case 16:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        if (f2 == i17) {
                            t11 t11Var = iz3Var.i;
                            int i18 = 8;
                            dh1Var.f(8);
                            int f4 = dh1Var.f(4);
                            int f5 = dh1Var.f(2);
                            dh1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = dh1Var.f(i18);
                                dh1Var.n(i18);
                                sparseArray9.put(f6, new fz3(dh1Var.f(16), dh1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            t11 t11Var2 = new t11(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                iz3Var.i = t11Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (t11Var != null && t11Var.b != f4) {
                                iz3Var.i = t11Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        t11 t11Var3 = iz3Var.i;
                        if (f2 == i17 && t11Var3 != null) {
                            int f7 = dh1Var.f(8);
                            dh1Var.n(4);
                            boolean e = dh1Var.e();
                            dh1Var.n(3);
                            int f8 = dh1Var.f(16);
                            int f9 = dh1Var.f(16);
                            dh1Var.f(3);
                            int f10 = dh1Var.f(3);
                            int i20 = 2;
                            dh1Var.n(2);
                            int f11 = dh1Var.f(8);
                            int f12 = dh1Var.f(8);
                            int f13 = dh1Var.f(4);
                            int f14 = dh1Var.f(2);
                            dh1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = dh1Var.f(16);
                                int f16 = dh1Var.f(i20);
                                dh1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = dh1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                dh1Var.n(4);
                                int f18 = dh1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    dh1Var.f(8);
                                    dh1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new hz3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            gz3 gz3Var3 = new gz3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (t11Var3.c == 0 && (gz3Var2 = (gz3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = gz3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    gz3Var3.j.put(sparseArray12.keyAt(i25), (hz3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(gz3Var3.a, gz3Var3);
                            i11 = i17;
                            break;
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 18:
                        if (f2 == i17) {
                            cz3 o = o(dh1Var, f3);
                            sparseArray7.put(o.a, o);
                        } else if (f2 == i16) {
                            cz3 o2 = o(dh1Var, f3);
                            sparseArray4.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            ez3 p = p(dh1Var);
                            sparseArray8.put(p.a, p);
                        } else if (f2 == i16) {
                            ez3 p2 = p(dh1Var);
                            sparseArray5.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            dh1Var.n(4);
                            boolean e2 = dh1Var.e();
                            dh1Var.n(3);
                            int f19 = dh1Var.f(16);
                            int f20 = dh1Var.f(16);
                            if (e2) {
                                int f21 = dh1Var.f(16);
                                int f22 = dh1Var.f(16);
                                int f23 = dh1Var.f(16);
                                i12 = f22;
                                i13 = dh1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            iz3Var.h = new dz3(f19, f20, i14, i12, i15, i13);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    default:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                }
                dh1Var.o(d - dh1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        t11 t11Var4 = iz3Var.i;
        if (t11Var4 == null) {
            bw4 bw4Var = b16.b;
            r93Var = new r93(-9223372036854775807L, -9223372036854775807L, zq9.e);
        } else {
            dz3 dz3Var = iz3Var.h;
            if (dz3Var == null) {
                dz3Var = (dz3) qv2Var.d;
            }
            int i26 = dz3Var.b;
            int i27 = dz3Var.a;
            Bitmap bitmap = (Bitmap) qv2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) qv2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                qv2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) t11Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                fz3 fz3Var = (fz3) sparseArray14.valueAt(i28);
                gz3 gz3Var4 = (gz3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = fz3Var.a + dz3Var.c;
                int i30 = fz3Var.b + dz3Var.e;
                int i31 = gz3Var4.c;
                int i32 = gz3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = gz3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, dz3Var.d), Math.min(i37, dz3Var.f));
                cz3 cz3Var = (cz3) sparseArray7.get(i32);
                if (cz3Var == null && (cz3Var = (cz3) sparseArray4.get(i32)) == null) {
                    cz3Var = (cz3) qv2Var.e;
                }
                int[] iArr3 = cz3Var.b;
                int[] iArr4 = cz3Var.c;
                int[] iArr5 = cz3Var.d;
                dz3 dz3Var2 = dz3Var;
                SparseArray sparseArray17 = gz3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    hz3 hz3Var = (hz3) sparseArray17.valueAt(i39);
                    ez3 ez3Var = (ez3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (ez3Var == null) {
                        ez3Var = (ez3) sparseArray20.get(keyAt);
                    }
                    ez3 ez3Var2 = ez3Var;
                    if (ez3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = ez3Var2.b ? null : (Paint) qv2Var.a;
                        gz3 gz3Var5 = gz3Var4;
                        int i41 = gz3Var5.e;
                        int i42 = hz3Var.a + i29;
                        int i43 = hz3Var.b + i30;
                        if (i41 == 3) {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = iArr5;
                        } else {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = i41 == 2 ? iArr4 : iArr3;
                        }
                        i7 = i29;
                        i8 = i31;
                        gz3Var = gz3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        n(ez3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        n(ez3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        gz3Var = gz3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    qv2Var = this;
                    i29 = i7;
                    i30 = i6;
                    gz3Var4 = gz3Var;
                    i39 = i40 + 1;
                    i33 = i5;
                    sparseArray17 = sparseArray19;
                    iArr4 = iArr;
                    sparseArray8 = sparseArray2;
                    i31 = i8;
                }
                int i44 = i33;
                SparseArray sparseArray21 = sparseArray8;
                int i45 = i30;
                gz3 gz3Var6 = gz3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (gz3Var6.b) {
                    int i48 = gz3Var6.e;
                    int i49 = i48 == 3 ? iArr5[gz3Var6.g] : i48 == 2 ? iArr6[gz3Var6.h] : iArr3[gz3Var6.i];
                    paint = paint5;
                    paint.setColor(i49);
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    canvas.drawRect(i46, i45, i35, i37, paint);
                } else {
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    paint = paint5;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.h, i46, i45, i47, i44);
                float f24 = i4;
                float f25 = i46 / f24;
                float f26 = i45;
                float f27 = i3;
                arrayList.add(new o93(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                qv2Var = this;
                paint5 = paint;
                sparseArray7 = sparseArray;
                i26 = i3;
                i27 = i4;
                arrayList2 = arrayList;
                sparseArray14 = sparseArray15;
                sparseArray6 = sparseArray16;
                sparseArray4 = sparseArray18;
                sparseArray8 = sparseArray21;
                i28 = i38 + 1;
                dz3Var = dz3Var2;
            }
            r93Var = new r93(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ny2Var.accept(r93Var);
    }

    @Override // azb
    public final int t() {
        return 2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            yu2 yu2Var = (yu2) entry.getKey();
            if (yu2Var.e) {
                ne9 ne9Var = (ne9) entry.getValue();
                for (ei9 ei9Var : yu2Var.b) {
                    if (!hashMap2.containsKey(ei9Var)) {
                        hashMap2.put(ei9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(ei9Var)).add(ne9Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                pf6 pf6Var = (pf6) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new ke2(pf6Var, (ne9) it.next(), (byte) 24));
                }
            } else {
                ei9 ei9Var2 = (ei9) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                pf6 pf6Var2 = new pf6();
                pf6Var2.b = null;
                pf6Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                pf6Var2.a.addAll(set);
                hashMap.put(ei9Var2, pf6Var2);
            }
        }
        return arrayList;
    }

    public final void w(xud xudVar) {
        if (((xh8) this.a) != null) {
            xudVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(xudVar);
        vld vldVar = (vld) this.c;
        this.f = vldVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (vldVar == null || ((xh8) this.a) != null) {
            return;
        }
        try {
            synchronized (ty6.class) {
                ty6.f(context);
            }
            xof a0 = euf.a(context).a0(new a78(context));
            if (a0 != null) {
                ((vld) this.f).b(new xh8((wga) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xh8) this.a).N((uc5) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            uod.k(e);
        } catch (wc5 unused) {
        }
    }

    public qv2(v9 v9Var, me9 me9Var, me9 me9Var2, xh8 xh8Var, me9 me9Var3, me9 me9Var4, me9 me9Var5) {
        this.a = v9Var;
        this.b = me9Var;
        this.c = me9Var2;
        this.d = xh8Var;
        this.e = me9Var3;
        this.f = me9Var4;
        this.h = me9Var5;
    }

    public qv2(wga wgaVar, Context context) {
        this.c = new vld((Object) this, (byte) 1);
        this.h = new ArrayList();
        this.d = wgaVar;
        this.e = context;
    }

    public qv2(List list) {
        ye8 ye8Var = new ye8((byte[]) list.get(0));
        int H = ye8Var.H();
        int H2 = ye8Var.H();
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.d = new dz3(719, 575, 0, 719, 0, 575);
        this.e = new cz3(0, new int[]{0, -1, -16777216, -8421505}, i(), k());
        this.f = new iz3(H, H2);
    }

    public qv2(Context context, h8c h8cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(cn.o());
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(l8c.u0(l8c.ui, h8cVar));
    }
}
