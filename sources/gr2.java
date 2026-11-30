// default package

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.RemoteException;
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
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gr2 implements zq2, ihb, az8 {
    public static final er2 n = new er2((byte) 0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public gr2(Executor executor, ArrayList arrayList, ArrayList arrayList2, dr2 dr2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        f54 f54Var = new f54(executor);
        this.e = f54Var;
        this.h = dr2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(oq2.c(f54Var, f54.class, wgb.class, j09.class));
        arrayList3.add(oq2.c(this, gr2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            oq2 oq2Var = (oq2) obj;
            if (oq2Var != null) {
                arrayList3.add(oq2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((bz8) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((dr2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (ct5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((oq2) it2.next()).b.toArray();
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
                uie.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                uie.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                oq2 oq2Var2 = (oq2) obj4;
                ((HashMap) this.a).put(oq2Var2, new k36(new fr2(this, oq2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(v(arrayList3));
            arrayList5.addAll(w());
            u();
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

    public static byte[] b(int i, int i2, be1 be1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) be1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = m(ep7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = ep7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = m(ep7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] k() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = ep7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = m(63, i4, i5, i3);
            } else {
                int i6 = i2 & ep7.R1;
                int i7 = ep7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = m(ep7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = m(ep7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = m(ep7.d4, ((i2 & 1) != 0 ? 43 : 0) + ep7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ep7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ep7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = m(ep7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int m(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void p(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
        be1 be1Var = new be1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (be1Var.b() != 0) {
            int i15 = 8;
            int f4 = be1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = be1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (be1Var.e()) {
                                    f = be1Var.f(3) + 3;
                                    z = z5;
                                    i4 = be1Var.f(2);
                                } else {
                                    if (be1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = be1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = be1Var.f(4) + 12;
                                            i4 = be1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = be1Var.f(8) + 29;
                                            i4 = be1Var.f(2);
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
                                be1Var.c();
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
                            int f7 = be1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (be1Var.e()) {
                                if (be1Var.e()) {
                                    int f8 = be1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = be1Var.f(i18) + 9;
                                            f2 = be1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = be1Var.f(i15) + 25;
                                            f2 = be1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = be1Var.f(i17) + 4;
                                    i8 = be1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = be1Var.f(i16);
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
                                be1Var.c();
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
                            int f10 = be1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (be1Var.e()) {
                                z4 = z3;
                                f3 = be1Var.f(7);
                                f10 = be1Var.f(8);
                            } else {
                                int f11 = be1Var.f(7);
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
                                bArr5 = b(4, 4, be1Var);
                                break;
                            case 33:
                                bArr3 = b(4, 8, be1Var);
                                break;
                            case 34:
                                bArr4 = b(16, 8, be1Var);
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

    public static qs3 q(be1 be1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = be1Var.f(8);
        be1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] k = k();
        while (i7 > 0) {
            int f4 = be1Var.f(i5);
            int f5 = be1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : k;
            if ((f5 & 1) != 0) {
                i3 = be1Var.f(i5);
                i4 = be1Var.f(i5);
                f = be1Var.f(i5);
                f2 = be1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = be1Var.f(6) << i6;
                int f7 = be1Var.f(4) << 4;
                f = be1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = be1Var.f(i6) << 6;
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
            iArr2[f4] = m((byte) (255 - (f2 & ep7.d4)), xec.i((int) ((1.402d * d2) + d), 0, ep7.d4), xec.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, ep7.d4), xec.i((int) ((d3 * 1.772d) + d), 0, ep7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            k = k;
            i5 = 8;
            i6 = 2;
        }
        return new qs3(f3, iArr, i9, k);
    }

    public static ss3 r(be1 be1Var) {
        byte[] bArr;
        int f = be1Var.f(16);
        be1Var.n(4);
        int f2 = be1Var.f(2);
        boolean e = be1Var.e();
        be1Var.n(1);
        byte[] bArr2 = xec.b;
        if (f2 == 1) {
            be1Var.n(be1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = be1Var.f(16);
            int f4 = be1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                be1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                be1Var.i(f4, bArr);
                return new ss3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ss3(f, e, bArr2, bArr);
    }

    public static void y(FrameLayout frameLayout) {
        f15 f15Var = f15.e;
        Context context = frameLayout.getContext();
        int c = f15Var.c(context, g15.a);
        String b = dad.b(context, c);
        String c2 = dad.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = f15Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new hd3(context, a));
        }
    }

    public final void A(r9d r9dVar) {
        if (((uq9) this.a) != null) {
            r9dVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(r9dVar);
        r29 r29Var = (r29) this.c;
        this.f = r29Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (r29Var == null || ((uq9) this.a) != null) {
            return;
        }
        try {
            synchronized (yl6.class) {
                yl6.a(context);
            }
            y3f a0 = l8f.a(context).a0(new ws7(context));
            if (a0 != null) {
                ((r29) this.f).I(new uq9((st) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((uq9) this.a).s((w15) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            m6d.i(e);
        } catch (y15 unused) {
        }
    }

    @Override // zq2
    public final Object a(Class cls) {
        return g(q29.a(cls));
    }

    @Override // zq2
    public final Set c(q29 q29Var) {
        bz8 bz8Var;
        synchronized (this) {
            bz8Var = (m36) ((HashMap) this.c).get(q29Var);
            if (bz8Var == null) {
                bz8Var = n;
            }
        }
        return (Set) bz8Var.get();
    }

    @Override // zq2
    public final bz8 d(Class cls) {
        return f(q29.a(cls));
    }

    @Override // zq2
    public final wv7 e(q29 q29Var) {
        bz8 f = f(q29Var);
        return f == null ? new wv7(wv7.c, wv7.d) : f instanceof wv7 ? (wv7) f : new wv7(null, f);
    }

    @Override // zq2
    public final synchronized bz8 f(q29 q29Var) {
        bze.a(q29Var, "Null interface requested.");
        return (bz8) ((HashMap) this.b).get(q29Var);
    }

    @Override // zq2
    public final Object g(q29 q29Var) {
        bz8 f = f(q29Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override // az8
    public final Object get() {
        Context context = (Context) ((or5) this.a).a;
        dh7 dh7Var = (dh7) ((az8) this.b).get();
        mu9 mu9Var = (mu9) ((az8) this.c).get();
        zm3 zm3Var = (zm3) ((uq9) this.d).get();
        Executor executor = (Executor) ((az8) this.e).get();
        mu9 mu9Var2 = (mu9) ((az8) this.f).get();
        pde pdeVar = new pde();
        w9f w9fVar = new w9f((byte) 28);
        mu9 mu9Var3 = (mu9) ((az8) this.h).get();
        ba0 ba0Var = new ba0();
        ba0Var.a = context;
        ba0Var.b = dh7Var;
        ba0Var.c = mu9Var;
        ba0Var.d = zm3Var;
        ba0Var.e = executor;
        ba0Var.f = mu9Var2;
        ba0Var.g = pdeVar;
        ba0Var.h = w9fVar;
        ba0Var.i = mu9Var3;
        return ba0Var;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            oq2 oq2Var = (oq2) entry.getKey();
            bz8 bz8Var = (bz8) entry.getValue();
            byte b = oq2Var.d;
            if (b == 1 || (b == 2 && z)) {
                bz8Var.get();
            }
        }
        f54 f54Var = (f54) this.e;
        synchronized (f54Var) {
            arrayDeque = f54Var.b;
            if (arrayDeque != null) {
                f54Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw uv6.l(it);
            }
        }
    }

    @Override // ihb
    public final /* synthetic */ ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ihb
    public final void l(byte[] bArr, int i, int i2, hhb hhbVar, xt2 xt2Var) {
        y43 y43Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        us3 us3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        us3 us3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        gr2 gr2Var = this;
        be1 be1Var = new be1(i + i2, bArr);
        be1Var.l(i);
        Paint paint3 = (Paint) gr2Var.b;
        Canvas canvas = (Canvas) gr2Var.c;
        ws3 ws3Var = (ws3) gr2Var.f;
        SparseArray sparseArray4 = ws3Var.f;
        SparseArray sparseArray5 = ws3Var.g;
        int i16 = ws3Var.b;
        SparseArray sparseArray6 = ws3Var.c;
        SparseArray sparseArray7 = ws3Var.d;
        SparseArray sparseArray8 = ws3Var.e;
        int i17 = ws3Var.a;
        while (be1Var.b() >= 48 && be1Var.f(8) == 15) {
            int f = be1Var.f(8);
            int f2 = be1Var.f(16);
            int f3 = be1Var.f(16);
            int d = be1Var.d() + f3;
            if ((f3 << 3) > be1Var.b()) {
                bid.f("DvbParser", "Data field length exceeds limit");
                be1Var.n(be1Var.b());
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
                            sj0 sj0Var = ws3Var.i;
                            int i18 = 8;
                            be1Var.f(8);
                            int f4 = be1Var.f(4);
                            int f5 = be1Var.f(2);
                            be1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = be1Var.f(i18);
                                be1Var.n(i18);
                                sparseArray9.put(f6, new ts3(be1Var.f(16), be1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            sj0 sj0Var2 = new sj0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ws3Var.i = sj0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (sj0Var != null && sj0Var.b != f4) {
                                ws3Var.i = sj0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        sj0 sj0Var3 = ws3Var.i;
                        if (f2 == i17 && sj0Var3 != null) {
                            int f7 = be1Var.f(8);
                            be1Var.n(4);
                            boolean e = be1Var.e();
                            be1Var.n(3);
                            int f8 = be1Var.f(16);
                            int f9 = be1Var.f(16);
                            be1Var.f(3);
                            int f10 = be1Var.f(3);
                            int i20 = 2;
                            be1Var.n(2);
                            int f11 = be1Var.f(8);
                            int f12 = be1Var.f(8);
                            int f13 = be1Var.f(4);
                            int f14 = be1Var.f(2);
                            be1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = be1Var.f(16);
                                int f16 = be1Var.f(i20);
                                be1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = be1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                be1Var.n(4);
                                int f18 = be1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    be1Var.f(8);
                                    be1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new vs3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            us3 us3Var3 = new us3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (sj0Var3.c == 0 && (us3Var2 = (us3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = us3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    us3Var3.j.put(sparseArray12.keyAt(i25), (vs3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(us3Var3.a, us3Var3);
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
                            qs3 q = q(be1Var, f3);
                            sparseArray7.put(q.a, q);
                        } else if (f2 == i16) {
                            qs3 q2 = q(be1Var, f3);
                            sparseArray4.put(q2.a, q2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            ss3 r2 = r(be1Var);
                            sparseArray8.put(r2.a, r2);
                        } else if (f2 == i16) {
                            ss3 r3 = r(be1Var);
                            sparseArray5.put(r3.a, r3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            be1Var.n(4);
                            boolean e2 = be1Var.e();
                            be1Var.n(3);
                            int f19 = be1Var.f(16);
                            int f20 = be1Var.f(16);
                            if (e2) {
                                int f21 = be1Var.f(16);
                                int f22 = be1Var.f(16);
                                int f23 = be1Var.f(16);
                                i12 = f22;
                                i13 = be1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            ws3Var.h = new rs3(f19, f20, i14, i12, i15, i13);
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
                be1Var.o(d - be1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        sj0 sj0Var4 = ws3Var.i;
        if (sj0Var4 == null) {
            mp5 mp5Var = op5.b;
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, rb9.e);
        } else {
            rs3 rs3Var = ws3Var.h;
            if (rs3Var == null) {
                rs3Var = (rs3) gr2Var.d;
            }
            int i26 = rs3Var.b;
            int i27 = rs3Var.a;
            Bitmap bitmap = (Bitmap) gr2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) gr2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                gr2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) sj0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                ts3 ts3Var = (ts3) sparseArray14.valueAt(i28);
                us3 us3Var4 = (us3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = ts3Var.a + rs3Var.c;
                int i30 = ts3Var.b + rs3Var.e;
                int i31 = us3Var4.c;
                int i32 = us3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = us3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, rs3Var.d), Math.min(i37, rs3Var.f));
                qs3 qs3Var = (qs3) sparseArray7.get(i32);
                if (qs3Var == null && (qs3Var = (qs3) sparseArray4.get(i32)) == null) {
                    qs3Var = (qs3) gr2Var.e;
                }
                int[] iArr3 = qs3Var.b;
                int[] iArr4 = qs3Var.c;
                int[] iArr5 = qs3Var.d;
                rs3 rs3Var2 = rs3Var;
                SparseArray sparseArray17 = us3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    vs3 vs3Var = (vs3) sparseArray17.valueAt(i39);
                    ss3 ss3Var = (ss3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (ss3Var == null) {
                        ss3Var = (ss3) sparseArray20.get(keyAt);
                    }
                    ss3 ss3Var2 = ss3Var;
                    if (ss3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = ss3Var2.b ? null : (Paint) gr2Var.a;
                        us3 us3Var5 = us3Var4;
                        int i41 = us3Var5.e;
                        int i42 = vs3Var.a + i29;
                        int i43 = vs3Var.b + i30;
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
                        us3Var = us3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        p(ss3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        p(ss3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        us3Var = us3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    gr2Var = this;
                    i29 = i7;
                    i30 = i6;
                    us3Var4 = us3Var;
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
                us3 us3Var6 = us3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (us3Var6.b) {
                    int i48 = us3Var6.e;
                    int i49 = i48 == 3 ? iArr5[us3Var6.g] : i48 == 2 ? iArr6[us3Var6.h] : iArr3[us3Var6.i];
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
                arrayList.add(new v43(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                gr2Var = this;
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
                rs3Var = rs3Var2;
            }
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        xt2Var.accept(y43Var);
    }

    public final void n() {
        x(null);
        gv5 gv5Var = (gv5) this.c;
        if (gv5Var != null) {
            gv5Var.v();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void o(boolean z) {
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

    @Override // ihb
    public final void reset() {
        ws3 ws3Var = (ws3) this.f;
        ws3Var.c.clear();
        ws3Var.d.clear();
        ws3Var.e.clear();
        ws3Var.f.clear();
        ws3Var.g.clear();
        ws3Var.h = null;
        ws3Var.i = null;
    }

    @Override // ihb
    public final int s() {
        return 2;
    }

    public final void t(so9 so9Var, ArrayList arrayList) {
        kqb kqbVar = (kqb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                uh9 uh9Var = (uh9) obj;
                l39 l39Var = new l39(so9Var.getContext(), uh9Var, kqbVar);
                l39Var.setPadding(gl.M(8.0f), 0, gl.M(12.0f), 0);
                l39Var.setBackground(pqb.Y(pqb.v0(pqb.i6, kqbVar), 0, 0));
                l39Var.setOnClickListener(new ix4(this, so9Var, uh9Var, (byte) 18));
                ((LinearLayout) this.d).addView(l39Var, que.o(-1, 48));
            }
        }
    }

    public final void u() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (oq2 oq2Var : ((HashMap) this.a).keySet()) {
            for (ze3 ze3Var : oq2Var.c) {
                boolean z = ze3Var.b == 2;
                q29 q29Var = ze3Var.a;
                if (z && !hashMap2.containsKey(q29Var)) {
                    Set set = Collections.EMPTY_SET;
                    m36 m36Var = new m36();
                    m36Var.b = null;
                    m36Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    m36Var.a.addAll(set);
                    hashMap2.put(q29Var, m36Var);
                } else if (hashMap.containsKey(q29Var)) {
                    continue;
                } else {
                    byte b = ze3Var.b;
                    if (b == 1) {
                        throw new af3("Unsatisfied dependency for component " + oq2Var + ": " + q29Var);
                    }
                    if (b != 2) {
                        hashMap.put(q29Var, new wv7(wv7.c, wv7.d));
                    }
                }
            }
        }
    }

    public final ArrayList v(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oq2 oq2Var = (oq2) obj;
            if (!oq2Var.e) {
                bz8 bz8Var = (bz8) ((HashMap) this.a).get(oq2Var);
                for (q29 q29Var : oq2Var.b) {
                    if (hashMap.containsKey(q29Var)) {
                        arrayList2.add(new la2((wv7) ((bz8) hashMap.get(q29Var)), bz8Var, (byte) 23));
                    } else {
                        hashMap.put(q29Var, bz8Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList w() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            oq2 oq2Var = (oq2) entry.getKey();
            if (oq2Var.e) {
                bz8 bz8Var = (bz8) entry.getValue();
                for (q29 q29Var : oq2Var.b) {
                    if (!hashMap2.containsKey(q29Var)) {
                        hashMap2.put(q29Var, new HashSet());
                    }
                    ((Set) hashMap2.get(q29Var)).add(bz8Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                m36 m36Var = (m36) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new la2(m36Var, (bz8) it.next(), (byte) 24));
                }
            } else {
                q29 q29Var2 = (q29) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                m36 m36Var2 = new m36();
                m36Var2.b = null;
                m36Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                m36Var2.a.addAll(set);
                hashMap.put(q29Var2, m36Var2);
            }
        }
        return arrayList;
    }

    public final void x(so9 so9Var) {
        so9 so9Var2 = (so9) this.h;
        if (so9Var2 != so9Var) {
            if (so9Var2 != null) {
                so9Var2.setShowCommandBackground(false);
            }
            this.h = so9Var;
            if (so9Var != null) {
                so9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void z(so9 so9Var, String str) {
        gv5 gv5Var;
        gv5 gv5Var2;
        if (str == null) {
            n();
            return;
        }
        ArrayList a = uh9.a(str);
        if (a.isEmpty()) {
            n();
            return;
        }
        x(so9Var);
        if (((so9) this.f) == so9Var && a.equals((ArrayList) this.e) && (gv5Var2 = (gv5) this.c) != null && gv5Var2.G()) {
            return;
        }
        if (((so9) this.f) == so9Var && (gv5Var = (gv5) this.c) != null && gv5Var.G() && ((LinearLayout) this.d) != null) {
            this.e = a;
            t(so9Var, a);
            ((gv5) this.c).R();
            return;
        }
        n();
        x(so9Var);
        this.f = so9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(so9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        t(so9Var, a);
        gv5 a2 = ((vh9) this.a).a(so9Var.getEditText());
        a2.b0 = true;
        a2.s = (short) 0;
        a2.t = false;
        a2.r((LinearLayout) this.d, que.o(ep7.w3, -2));
        a2.i0 = gl.M(240.0f);
        a2.i = (byte) 3;
        a2.d0(-gl.M(12.0f), 0.0f);
        a2.p = new d89(this, (byte) 7);
        a2.o0 = true;
        if (a2.G()) {
            a2.F();
        }
        a2.c0();
        this.c = a2;
    }

    public gr2(vh9 vh9Var, kqb kqbVar) {
        this.a = vh9Var;
        this.b = kqbVar;
    }
}
