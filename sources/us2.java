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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class us2 implements ns2, fpb, e79 {
    public static final ss2 n = new ss2((byte) 0);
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
    public us2(Executor executor, ArrayList arrayList, ArrayList arrayList2, rs2 rs2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        d84 d84Var = new d84(executor);
        this.e = d84Var;
        this.h = rs2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(cs2.c(d84Var, d84.class, tob.class, k89.class));
        arrayList3.add(cs2.c(this, us2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            cs2 cs2Var = (cs2) obj;
            if (cs2Var != null) {
                arrayList3.add(cs2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((f79) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((rs2) this.h).b(componentRegistrar));
                        it.remove();
                    }
                } catch (fz5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((cs2) it2.next()).b.toArray();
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
                tjh.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                tjh.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                cs2 cs2Var2 = (cs2) obj4;
                ((HashMap) this.a).put(cs2Var2, new h96(new ts2(this, cs2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(s());
            p();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            c((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, pf1 pf1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) pf1Var.f(i2);
        }
        return bArr;
    }

    public static int[] g() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(ex7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = ex7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(ex7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = ex7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = ex7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(ex7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(ex7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(ex7.d4, ((i2 & 1) != 0 ? 43 : 0) + ex7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ex7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ex7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(ex7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int k(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void m(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
        pf1 pf1Var = new pf1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (pf1Var.b() != 0) {
            int i15 = 8;
            int f4 = pf1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = pf1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (pf1Var.e()) {
                                    f = pf1Var.f(3) + 3;
                                    z = z5;
                                    i4 = pf1Var.f(2);
                                } else {
                                    if (pf1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = pf1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = pf1Var.f(4) + 12;
                                            i4 = pf1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = pf1Var.f(8) + 29;
                                            i4 = pf1Var.f(2);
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
                                pf1Var.c();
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
                            int f7 = pf1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (pf1Var.e()) {
                                if (pf1Var.e()) {
                                    int f8 = pf1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = pf1Var.f(i18) + 9;
                                            f2 = pf1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = pf1Var.f(i15) + 25;
                                            f2 = pf1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = pf1Var.f(i17) + 4;
                                    i8 = pf1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = pf1Var.f(i16);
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
                                pf1Var.c();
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
                            int f10 = pf1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (pf1Var.e()) {
                                z4 = z3;
                                f3 = pf1Var.f(7);
                                f10 = pf1Var.f(8);
                            } else {
                                int f11 = pf1Var.f(7);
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
                                bArr5 = a(4, 4, pf1Var);
                                break;
                            case 33:
                                bArr3 = a(4, 8, pf1Var);
                                break;
                            case 34:
                                bArr4 = a(16, 8, pf1Var);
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

    public static wv3 n(pf1 pf1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = pf1Var.f(8);
        pf1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] g = g();
        int[] j = j();
        while (i7 > 0) {
            int f4 = pf1Var.f(i5);
            int f5 = pf1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? g : j;
            if ((f5 & 1) != 0) {
                i3 = pf1Var.f(i5);
                i4 = pf1Var.f(i5);
                f = pf1Var.f(i5);
                f2 = pf1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = pf1Var.f(6) << i6;
                int f7 = pf1Var.f(4) << 4;
                f = pf1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = pf1Var.f(i6) << 6;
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
            iArr2[f4] = k((byte) (255 - (f2 & ex7.d4)), lbf.j((int) ((1.402d * d2) + d), 0, ex7.d4), lbf.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, ex7.d4), lbf.j((int) ((d3 * 1.772d) + d), 0, ex7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new wv3(f3, iArr, g, j);
    }

    public static yv3 o(pf1 pf1Var) {
        byte[] bArr;
        int f = pf1Var.f(16);
        pf1Var.n(4);
        int f2 = pf1Var.f(2);
        boolean e = pf1Var.e();
        pf1Var.n(1);
        byte[] bArr2 = lbf.b;
        if (f2 == 1) {
            pf1Var.n(pf1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = pf1Var.f(16);
            int f4 = pf1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                pf1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                pf1Var.i(f4, bArr);
                return new yv3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new yv3(f, e, bArr2, bArr);
    }

    public static void t(FrameLayout frameLayout) {
        v75 v75Var = v75.e;
        Context context = frameLayout.getContext();
        int c = v75Var.c(context, w75.a);
        String b = t8g.b(context, c);
        String c2 = t8g.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = v75Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new tf3(context, a));
        }
    }

    @Override // ns2
    public final Object b(Class cls) {
        return i(sa9.a(cls));
    }

    public final void c(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            cs2 cs2Var = (cs2) entry.getKey();
            f79 f79Var = (f79) entry.getValue();
            byte b = cs2Var.d;
            if (b == 1 || (b == 2 && z)) {
                f79Var.get();
            }
        }
        d84 d84Var = (d84) this.e;
        synchronized (d84Var) {
            arrayDeque = d84Var.b;
            if (arrayDeque != null) {
                d84Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw zt6.l(it);
            }
        }
    }

    @Override // ns2
    public final Set d(sa9 sa9Var) {
        f79 f79Var;
        synchronized (this) {
            f79Var = (j96) ((HashMap) this.c).get(sa9Var);
            if (f79Var == null) {
                f79Var = n;
            }
        }
        return (Set) f79Var.get();
    }

    @Override // ns2
    public final f79 e(Class cls) {
        return h(sa9.a(cls));
    }

    @Override // ns2
    public final m48 f(sa9 sa9Var) {
        f79 h = h(sa9Var);
        return h == null ? new m48(m48.c, m48.d) : h instanceof m48 ? (m48) h : new m48(null, h);
    }

    @Override // e79
    public final Object get() {
        Context context = (Context) ((t9) this.a).a;
        pn7 pn7Var = (pn7) ((e79) this.b).get();
        a2a a2aVar = (a2a) ((e79) this.c).get();
        cl2 cl2Var = (cl2) ((cc7) this.d).get();
        Executor executor = (Executor) ((e79) this.e).get();
        a2a a2aVar2 = (a2a) ((e79) this.f).get();
        rpf rpfVar = new rpf();
        yji yjiVar = new yji((byte) 29);
        a2a a2aVar3 = (a2a) ((e79) this.h).get();
        dc0 dc0Var = new dc0();
        dc0Var.a = context;
        dc0Var.b = pn7Var;
        dc0Var.c = a2aVar;
        dc0Var.d = cl2Var;
        dc0Var.e = executor;
        dc0Var.f = a2aVar2;
        dc0Var.g = rpfVar;
        dc0Var.h = yjiVar;
        dc0Var.i = a2aVar3;
        return dc0Var;
    }

    @Override // ns2
    public final synchronized f79 h(sa9 sa9Var) {
        xyh.a(sa9Var, "Null interface requested.");
        return (f79) ((HashMap) this.b).get(sa9Var);
    }

    @Override // ns2
    public final Object i(sa9 sa9Var) {
        f79 h = h(sa9Var);
        if (h == null) {
            return null;
        }
        return h.get();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // fpb
    public final void k0(byte[] bArr, int i, int i2, epb epbVar, ov2 ov2Var) {
        n63 n63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        aw3 aw3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        aw3 aw3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        us2 us2Var = this;
        pf1 pf1Var = new pf1(i + i2, bArr);
        pf1Var.l(i);
        Paint paint3 = (Paint) us2Var.b;
        Canvas canvas = (Canvas) us2Var.c;
        cw3 cw3Var = (cw3) us2Var.f;
        SparseArray sparseArray4 = cw3Var.f;
        SparseArray sparseArray5 = cw3Var.g;
        int i16 = cw3Var.b;
        SparseArray sparseArray6 = cw3Var.c;
        SparseArray sparseArray7 = cw3Var.d;
        SparseArray sparseArray8 = cw3Var.e;
        int i17 = cw3Var.a;
        while (pf1Var.b() >= 48 && pf1Var.f(8) == 15) {
            int f = pf1Var.f(8);
            int f2 = pf1Var.f(16);
            int f3 = pf1Var.f(16);
            int d = pf1Var.d() + f3;
            if ((f3 << 3) > pf1Var.b()) {
                tgg.g("DvbParser", "Data field length exceeds limit");
                pf1Var.n(pf1Var.b());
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
                            m01 m01Var = cw3Var.i;
                            int i18 = 8;
                            pf1Var.f(8);
                            int f4 = pf1Var.f(4);
                            int f5 = pf1Var.f(2);
                            pf1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = pf1Var.f(i18);
                                pf1Var.n(i18);
                                sparseArray9.put(f6, new zv3(pf1Var.f(16), pf1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            m01 m01Var2 = new m01(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                cw3Var.i = m01Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (m01Var != null && m01Var.b != f4) {
                                cw3Var.i = m01Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        m01 m01Var3 = cw3Var.i;
                        if (f2 == i17 && m01Var3 != null) {
                            int f7 = pf1Var.f(8);
                            pf1Var.n(4);
                            boolean e = pf1Var.e();
                            pf1Var.n(3);
                            int f8 = pf1Var.f(16);
                            int f9 = pf1Var.f(16);
                            pf1Var.f(3);
                            int f10 = pf1Var.f(3);
                            int i20 = 2;
                            pf1Var.n(2);
                            int f11 = pf1Var.f(8);
                            int f12 = pf1Var.f(8);
                            int f13 = pf1Var.f(4);
                            int f14 = pf1Var.f(2);
                            pf1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = pf1Var.f(16);
                                int f16 = pf1Var.f(i20);
                                pf1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = pf1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                pf1Var.n(4);
                                int f18 = pf1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    pf1Var.f(8);
                                    pf1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new bw3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            aw3 aw3Var3 = new aw3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (m01Var3.c == 0 && (aw3Var2 = (aw3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = aw3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    aw3Var3.j.put(sparseArray12.keyAt(i25), (bw3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(aw3Var3.a, aw3Var3);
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
                            wv3 n2 = n(pf1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            wv3 n3 = n(pf1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            yv3 o = o(pf1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            yv3 o2 = o(pf1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            pf1Var.n(4);
                            boolean e2 = pf1Var.e();
                            pf1Var.n(3);
                            int f19 = pf1Var.f(16);
                            int f20 = pf1Var.f(16);
                            if (e2) {
                                int f21 = pf1Var.f(16);
                                int f22 = pf1Var.f(16);
                                int f23 = pf1Var.f(16);
                                i12 = f22;
                                i13 = pf1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            cw3Var.h = new xv3(f19, f20, i14, i12, i15, i13);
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
                pf1Var.o(d - pf1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        m01 m01Var4 = cw3Var.i;
        if (m01Var4 == null) {
            yr4 yr4Var = fv5.b;
            n63Var = new n63(-9223372036854775807L, -9223372036854775807L, gj9.e);
        } else {
            xv3 xv3Var = cw3Var.h;
            if (xv3Var == null) {
                xv3Var = (xv3) us2Var.d;
            }
            int i26 = xv3Var.b;
            int i27 = xv3Var.a;
            Bitmap bitmap = (Bitmap) us2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) us2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                us2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) m01Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                zv3 zv3Var = (zv3) sparseArray14.valueAt(i28);
                aw3 aw3Var4 = (aw3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = zv3Var.a + xv3Var.c;
                int i30 = zv3Var.b + xv3Var.e;
                int i31 = aw3Var4.c;
                int i32 = aw3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = aw3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, xv3Var.d), Math.min(i37, xv3Var.f));
                wv3 wv3Var = (wv3) sparseArray7.get(i32);
                if (wv3Var == null && (wv3Var = (wv3) sparseArray4.get(i32)) == null) {
                    wv3Var = (wv3) us2Var.e;
                }
                int[] iArr3 = wv3Var.b;
                int[] iArr4 = wv3Var.c;
                int[] iArr5 = wv3Var.d;
                xv3 xv3Var2 = xv3Var;
                SparseArray sparseArray17 = aw3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    bw3 bw3Var = (bw3) sparseArray17.valueAt(i39);
                    yv3 yv3Var = (yv3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (yv3Var == null) {
                        yv3Var = (yv3) sparseArray20.get(keyAt);
                    }
                    yv3 yv3Var2 = yv3Var;
                    if (yv3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = yv3Var2.b ? null : (Paint) us2Var.a;
                        aw3 aw3Var5 = aw3Var4;
                        int i41 = aw3Var5.e;
                        int i42 = bw3Var.a + i29;
                        int i43 = bw3Var.b + i30;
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
                        aw3Var = aw3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(yv3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(yv3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        aw3Var = aw3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    us2Var = this;
                    i29 = i7;
                    i30 = i6;
                    aw3Var4 = aw3Var;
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
                aw3 aw3Var6 = aw3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (aw3Var6.b) {
                    int i48 = aw3Var6.e;
                    int i49 = i48 == 3 ? iArr5[aw3Var6.g] : i48 == 2 ? iArr6[aw3Var6.h] : iArr3[aw3Var6.i];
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
                arrayList.add(new k63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                us2Var = this;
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
                xv3Var = xv3Var2;
            }
            n63Var = new n63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ov2Var.accept(n63Var);
    }

    public final void l(boolean z) {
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
        c(hashMap, z);
    }

    @Override // fpb
    public final int m0() {
        return 2;
    }

    public final void p() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (cs2 cs2Var : ((HashMap) this.a).keySet()) {
            for (ci3 ci3Var : cs2Var.c) {
                boolean z = ci3Var.b == 2;
                sa9 sa9Var = ci3Var.a;
                if (z && !hashMap2.containsKey(sa9Var)) {
                    Set set = Collections.EMPTY_SET;
                    j96 j96Var = new j96();
                    j96Var.b = null;
                    j96Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    j96Var.a.addAll(set);
                    hashMap2.put(sa9Var, j96Var);
                } else if (hashMap.containsKey(sa9Var)) {
                    continue;
                } else {
                    byte b = ci3Var.b;
                    if (b == 1) {
                        throw new di3("Unsatisfied dependency for component " + cs2Var + ": " + sa9Var);
                    }
                    if (b != 2) {
                        hashMap.put(sa9Var, new m48(m48.c, m48.d));
                    }
                }
            }
        }
    }

    @Override // fpb
    public final /* synthetic */ vob q(int i, int i2, byte[] bArr) {
        return mob.e(this, bArr, i2);
    }

    public final ArrayList r(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cs2 cs2Var = (cs2) obj;
            if (!cs2Var.e) {
                f79 f79Var = (f79) ((HashMap) this.a).get(cs2Var);
                for (sa9 sa9Var : cs2Var.b) {
                    if (hashMap.containsKey(sa9Var)) {
                        arrayList2.add(new ac2((m48) ((f79) hashMap.get(sa9Var)), f79Var, (byte) 23));
                    } else {
                        hashMap.put(sa9Var, f79Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // fpb
    public final void reset() {
        cw3 cw3Var = (cw3) this.f;
        cw3Var.c.clear();
        cw3Var.d.clear();
        cw3Var.e.clear();
        cw3Var.f.clear();
        cw3Var.g.clear();
        cw3Var.h = null;
        cw3Var.i = null;
    }

    public final ArrayList s() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            cs2 cs2Var = (cs2) entry.getKey();
            if (cs2Var.e) {
                f79 f79Var = (f79) entry.getValue();
                for (sa9 sa9Var : cs2Var.b) {
                    if (!hashMap2.containsKey(sa9Var)) {
                        hashMap2.put(sa9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(sa9Var)).add(f79Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                j96 j96Var = (j96) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new ac2(j96Var, (f79) it.next(), (byte) 24));
                }
            } else {
                sa9 sa9Var2 = (sa9) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                j96 j96Var2 = new j96();
                j96Var2.b = null;
                j96Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                j96Var2.a.addAll(set);
                hashMap.put(sa9Var2, j96Var2);
            }
        }
        return arrayList;
    }

    public final void u(h8g h8gVar) {
        if (((sbg) this.a) != null) {
            h8gVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(h8gVar);
        ovf ovfVar = (ovf) this.c;
        this.f = ovfVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (ovfVar == null || ((sbg) this.a) != null) {
            return;
        }
        try {
            synchronized (vs6.class) {
                vs6.a(context);
            }
            e2i a0 = y7i.a(context).a0(new u08(context));
            if (a0 != null) {
                ((ovf) this.f).b(new sbg((p8a) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((sbg) this.a).a((m85) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            i3g.k(e);
        } catch (o85 unused) {
        }
    }

    public us2(t9 t9Var, e79 e79Var, e79 e79Var2, cc7 cc7Var, e79 e79Var3, e79 e79Var4, e79 e79Var5) {
        this.a = t9Var;
        this.b = e79Var;
        this.c = e79Var2;
        this.d = cc7Var;
        this.e = e79Var3;
        this.f = e79Var4;
        this.h = e79Var5;
    }

    public us2(p8a p8aVar, Context context) {
        this.c = new ovf((Object) this, (byte) 2);
        this.h = new ArrayList();
        this.d = p8aVar;
        this.e = context;
    }

    public us2(List list) {
        r88 r88Var = new r88((byte[]) list.get(0));
        int H = r88Var.H();
        int H2 = r88Var.H();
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
        this.d = new xv3(719, 575, 0, 719, 0, 575);
        this.e = new wv3(0, new int[]{0, -1, -16777216, -8421505}, g(), j());
        this.f = new cw3(H, H2);
    }

    public us2(Context context, ule uleVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(nm.o());
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(yle.u0(yle.ui, uleVar));
    }
}
