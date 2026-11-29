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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ds2 implements wr2, shb, jz8 {
    public static final bs2 n = new bs2((byte) 0);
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
    public ds2(Executor executor, ArrayList arrayList, ArrayList arrayList2, as2 as2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        b64 b64Var = new b64(executor);
        this.e = b64Var;
        this.h = as2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(lr2.c(b64Var, b64.class, ghb.class, r09.class));
        arrayList3.add(lr2.c(this, ds2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            lr2 lr2Var = (lr2) obj;
            if (lr2Var != null) {
                arrayList3.add(lr2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((kz8) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((as2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (xt5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((lr2) it2.next()).b.toArray();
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
                lje.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                lje.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                lr2 lr2Var2 = (lr2) obj4;
                ((HashMap) this.a).put(lr2Var2, new f46(new cs2(this, lr2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(t(arrayList3));
            arrayList5.addAll(u());
            s();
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

    public static byte[] b(int i, int i2, ze1 ze1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ze1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(op7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = op7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(op7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = op7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & op7.R1;
                int i7 = op7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(op7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(op7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(op7.d4, ((i2 & 1) != 0 ? 43 : 0) + op7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + op7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + op7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(op7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int k(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void o(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
        ze1 ze1Var = new ze1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (ze1Var.b() != 0) {
            int i15 = 8;
            int f4 = ze1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = ze1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (ze1Var.e()) {
                                    f = ze1Var.f(3) + 3;
                                    z = z5;
                                    i4 = ze1Var.f(2);
                                } else {
                                    if (ze1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = ze1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = ze1Var.f(4) + 12;
                                            i4 = ze1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = ze1Var.f(8) + 29;
                                            i4 = ze1Var.f(2);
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
                                ze1Var.c();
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
                            int f7 = ze1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (ze1Var.e()) {
                                if (ze1Var.e()) {
                                    int f8 = ze1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = ze1Var.f(i18) + 9;
                                            f2 = ze1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = ze1Var.f(i15) + 25;
                                            f2 = ze1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = ze1Var.f(i17) + 4;
                                    i8 = ze1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = ze1Var.f(i16);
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
                                ze1Var.c();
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
                            int f10 = ze1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (ze1Var.e()) {
                                z4 = z3;
                                f3 = ze1Var.f(7);
                                f10 = ze1Var.f(8);
                            } else {
                                int f11 = ze1Var.f(7);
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
                                bArr5 = b(4, 4, ze1Var);
                                break;
                            case 33:
                                bArr3 = b(4, 8, ze1Var);
                                break;
                            case 34:
                                bArr4 = b(16, 8, ze1Var);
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

    public static pt3 p(ze1 ze1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = ze1Var.f(8);
        ze1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] j = j();
        while (i7 > 0) {
            int f4 = ze1Var.f(i5);
            int f5 = ze1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : j;
            if ((f5 & 1) != 0) {
                i3 = ze1Var.f(i5);
                i4 = ze1Var.f(i5);
                f = ze1Var.f(i5);
                f2 = ze1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = ze1Var.f(6) << i6;
                int f7 = ze1Var.f(4) << 4;
                f = ze1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = ze1Var.f(i6) << 6;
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
            iArr2[f4] = k((byte) (255 - (f2 & op7.d4)), ifc.i((int) ((1.402d * d2) + d), 0, op7.d4), ifc.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, op7.d4), ifc.i((int) ((d3 * 1.772d) + d), 0, op7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new pt3(f3, iArr, i9, j);
    }

    public static rt3 q(ze1 ze1Var) {
        byte[] bArr;
        int f = ze1Var.f(16);
        ze1Var.n(4);
        int f2 = ze1Var.f(2);
        boolean e = ze1Var.e();
        ze1Var.n(1);
        byte[] bArr2 = ifc.b;
        if (f2 == 1) {
            ze1Var.n(ze1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = ze1Var.f(16);
            int f4 = ze1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                ze1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                ze1Var.i(f4, bArr);
                return new rt3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new rt3(f, e, bArr2, bArr);
    }

    public static void w(FrameLayout frameLayout) {
        a25 a25Var = a25.e;
        Context context = frameLayout.getContext();
        int c = a25Var.c(context, b25.a);
        String b = pad.b(context, c);
        String c2 = pad.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = a25Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ge3(context, a));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // shb
    public final void J(byte[] bArr, int i, int i2, rhb rhbVar, tu2 tu2Var) {
        w53 w53Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        tt3 tt3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        tt3 tt3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        ds2 ds2Var = this;
        ze1 ze1Var = new ze1(i + i2, bArr);
        ze1Var.l(i);
        Paint paint3 = (Paint) ds2Var.b;
        Canvas canvas = (Canvas) ds2Var.c;
        vt3 vt3Var = (vt3) ds2Var.f;
        SparseArray sparseArray4 = vt3Var.f;
        SparseArray sparseArray5 = vt3Var.g;
        int i16 = vt3Var.b;
        SparseArray sparseArray6 = vt3Var.c;
        SparseArray sparseArray7 = vt3Var.d;
        SparseArray sparseArray8 = vt3Var.e;
        int i17 = vt3Var.a;
        while (ze1Var.b() >= 48 && ze1Var.f(8) == 15) {
            int f = ze1Var.f(8);
            int f2 = ze1Var.f(16);
            int f3 = ze1Var.f(16);
            int d = ze1Var.d() + f3;
            if ((f3 << 3) > ze1Var.b()) {
                rid.f("DvbParser", "Data field length exceeds limit");
                ze1Var.n(ze1Var.b());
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
                            sk0 sk0Var = vt3Var.i;
                            int i18 = 8;
                            ze1Var.f(8);
                            int f4 = ze1Var.f(4);
                            int f5 = ze1Var.f(2);
                            ze1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = ze1Var.f(i18);
                                ze1Var.n(i18);
                                sparseArray9.put(f6, new st3(ze1Var.f(16), ze1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            sk0 sk0Var2 = new sk0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                vt3Var.i = sk0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (sk0Var != null && sk0Var.b != f4) {
                                vt3Var.i = sk0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        sk0 sk0Var3 = vt3Var.i;
                        if (f2 == i17 && sk0Var3 != null) {
                            int f7 = ze1Var.f(8);
                            ze1Var.n(4);
                            boolean e = ze1Var.e();
                            ze1Var.n(3);
                            int f8 = ze1Var.f(16);
                            int f9 = ze1Var.f(16);
                            ze1Var.f(3);
                            int f10 = ze1Var.f(3);
                            int i20 = 2;
                            ze1Var.n(2);
                            int f11 = ze1Var.f(8);
                            int f12 = ze1Var.f(8);
                            int f13 = ze1Var.f(4);
                            int f14 = ze1Var.f(2);
                            ze1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = ze1Var.f(16);
                                int f16 = ze1Var.f(i20);
                                ze1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = ze1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                ze1Var.n(4);
                                int f18 = ze1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    ze1Var.f(8);
                                    ze1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new ut3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            tt3 tt3Var3 = new tt3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (sk0Var3.c == 0 && (tt3Var2 = (tt3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = tt3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    tt3Var3.j.put(sparseArray12.keyAt(i25), (ut3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(tt3Var3.a, tt3Var3);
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
                            pt3 p = p(ze1Var, f3);
                            sparseArray7.put(p.a, p);
                        } else if (f2 == i16) {
                            pt3 p2 = p(ze1Var, f3);
                            sparseArray4.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            rt3 q = q(ze1Var);
                            sparseArray8.put(q.a, q);
                        } else if (f2 == i16) {
                            rt3 q2 = q(ze1Var);
                            sparseArray5.put(q2.a, q2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            ze1Var.n(4);
                            boolean e2 = ze1Var.e();
                            ze1Var.n(3);
                            int f19 = ze1Var.f(16);
                            int f20 = ze1Var.f(16);
                            if (e2) {
                                int f21 = ze1Var.f(16);
                                int f22 = ze1Var.f(16);
                                int f23 = ze1Var.f(16);
                                i12 = f22;
                                i13 = ze1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            vt3Var.h = new qt3(f19, f20, i14, i12, i15, i13);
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
                ze1Var.o(d - ze1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        sk0 sk0Var4 = vt3Var.i;
        if (sk0Var4 == null) {
            iq5 iq5Var = kq5.b;
            w53Var = new w53(-9223372036854775807L, -9223372036854775807L, bc9.e);
        } else {
            qt3 qt3Var = vt3Var.h;
            if (qt3Var == null) {
                qt3Var = (qt3) ds2Var.d;
            }
            int i26 = qt3Var.b;
            int i27 = qt3Var.a;
            Bitmap bitmap = (Bitmap) ds2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) ds2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                ds2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) sk0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                st3 st3Var = (st3) sparseArray14.valueAt(i28);
                tt3 tt3Var4 = (tt3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = st3Var.a + qt3Var.c;
                int i30 = st3Var.b + qt3Var.e;
                int i31 = tt3Var4.c;
                int i32 = tt3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = tt3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, qt3Var.d), Math.min(i37, qt3Var.f));
                pt3 pt3Var = (pt3) sparseArray7.get(i32);
                if (pt3Var == null && (pt3Var = (pt3) sparseArray4.get(i32)) == null) {
                    pt3Var = (pt3) ds2Var.e;
                }
                int[] iArr3 = pt3Var.b;
                int[] iArr4 = pt3Var.c;
                int[] iArr5 = pt3Var.d;
                qt3 qt3Var2 = qt3Var;
                SparseArray sparseArray17 = tt3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    ut3 ut3Var = (ut3) sparseArray17.valueAt(i39);
                    rt3 rt3Var = (rt3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (rt3Var == null) {
                        rt3Var = (rt3) sparseArray20.get(keyAt);
                    }
                    rt3 rt3Var2 = rt3Var;
                    if (rt3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = rt3Var2.b ? null : (Paint) ds2Var.a;
                        tt3 tt3Var5 = tt3Var4;
                        int i41 = tt3Var5.e;
                        int i42 = ut3Var.a + i29;
                        int i43 = ut3Var.b + i30;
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
                        tt3Var = tt3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        o(rt3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        o(rt3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        tt3Var = tt3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    ds2Var = this;
                    i29 = i7;
                    i30 = i6;
                    tt3Var4 = tt3Var;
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
                tt3 tt3Var6 = tt3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (tt3Var6.b) {
                    int i48 = tt3Var6.e;
                    int i49 = i48 == 3 ? iArr5[tt3Var6.g] : i48 == 2 ? iArr6[tt3Var6.h] : iArr3[tt3Var6.i];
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
                arrayList.add(new t53(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ds2Var = this;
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
                qt3Var = qt3Var2;
            }
            w53Var = new w53(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        tu2Var.accept(w53Var);
    }

    @Override // shb
    public final int V() {
        return 2;
    }

    @Override // wr2
    public final Object a(Class cls) {
        return g(z29.a(cls));
    }

    @Override // wr2
    public final Set c(z29 z29Var) {
        kz8 kz8Var;
        synchronized (this) {
            kz8Var = (h46) ((HashMap) this.c).get(z29Var);
            if (kz8Var == null) {
                kz8Var = n;
            }
        }
        return (Set) kz8Var.get();
    }

    @Override // wr2
    public final kz8 d(Class cls) {
        return f(z29.a(cls));
    }

    @Override // wr2
    public final fw7 e(z29 z29Var) {
        kz8 f = f(z29Var);
        return f == null ? new fw7(fw7.c, fw7.d) : f instanceof fw7 ? (fw7) f : new fw7(null, f);
    }

    @Override // wr2
    public final synchronized kz8 f(z29 z29Var) {
        nze.a(z29Var, "Null interface requested.");
        return (kz8) ((HashMap) this.b).get(z29Var);
    }

    @Override // wr2
    public final Object g(z29 z29Var) {
        kz8 f = f(z29Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override // jz8
    public final Object get() {
        Context context = (Context) ((js5) this.a).a;
        zh7 zh7Var = (zh7) ((jz8) this.b).get();
        wu9 wu9Var = (wu9) ((jz8) this.c).get();
        wn3 wn3Var = (wn3) ((gq9) this.d).get();
        Executor executor = (Executor) ((jz8) this.e).get();
        wu9 wu9Var2 = (wu9) ((jz8) this.f).get();
        dee deeVar = new dee();
        iaf iafVar = new iaf((byte) 28);
        wu9 wu9Var3 = (wu9) ((jz8) this.h).get();
        bb0 bb0Var = new bb0();
        bb0Var.a = context;
        bb0Var.b = zh7Var;
        bb0Var.c = wu9Var;
        bb0Var.d = wn3Var;
        bb0Var.e = executor;
        bb0Var.f = wu9Var2;
        bb0Var.g = deeVar;
        bb0Var.h = iafVar;
        bb0Var.i = wu9Var3;
        return bb0Var;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            lr2 lr2Var = (lr2) entry.getKey();
            kz8 kz8Var = (kz8) entry.getValue();
            byte b = lr2Var.d;
            if (b == 1 || (b == 2 && z)) {
                kz8Var.get();
            }
        }
        b64 b64Var = (b64) this.e;
        synchronized (b64Var) {
            arrayDeque = b64Var.b;
            if (arrayDeque != null) {
                b64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw ow6.l(it);
            }
        }
    }

    @Override // shb
    public final /* synthetic */ ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    public final void m() {
        v(null);
        bw5 bw5Var = (bw5) this.c;
        if (bw5Var != null) {
            bw5Var.u();
            this.c = null;
        }
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void n(boolean z) {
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

    public final void r(cp9 cp9Var, ArrayList arrayList) {
        wqb wqbVar = (wqb) this.b;
        LinearLayout linearLayout = (LinearLayout) this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ci9 ci9Var = (ci9) obj;
                s39 s39Var = new s39(cp9Var.getContext(), ci9Var, wqbVar);
                s39Var.setPadding(hm.L(8.0f), 0, hm.L(12.0f), 0);
                s39Var.setBackground(brb.Y(brb.v0(brb.i6, wqbVar), 0, 0));
                s39Var.setOnClickListener(new ey4(this, cp9Var, ci9Var, (byte) 18));
                ((LinearLayout) this.d).addView(s39Var, dve.o(-1, 48));
            }
        }
    }

    @Override // shb
    public final void reset() {
        vt3 vt3Var = (vt3) this.f;
        vt3Var.c.clear();
        vt3Var.d.clear();
        vt3Var.e.clear();
        vt3Var.f.clear();
        vt3Var.g.clear();
        vt3Var.h = null;
        vt3Var.i = null;
    }

    public final void s() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (lr2 lr2Var : ((HashMap) this.a).keySet()) {
            for (zf3 zf3Var : lr2Var.c) {
                boolean z = zf3Var.b == 2;
                z29 z29Var = zf3Var.a;
                if (z && !hashMap2.containsKey(z29Var)) {
                    Set set = Collections.EMPTY_SET;
                    h46 h46Var = new h46();
                    h46Var.b = null;
                    h46Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    h46Var.a.addAll(set);
                    hashMap2.put(z29Var, h46Var);
                } else if (hashMap.containsKey(z29Var)) {
                    continue;
                } else {
                    byte b = zf3Var.b;
                    if (b == 1) {
                        throw new ag3("Unsatisfied dependency for component " + lr2Var + ": " + z29Var);
                    }
                    if (b != 2) {
                        hashMap.put(z29Var, new fw7(fw7.c, fw7.d));
                    }
                }
            }
        }
    }

    public final ArrayList t(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            lr2 lr2Var = (lr2) obj;
            if (!lr2Var.e) {
                kz8 kz8Var = (kz8) ((HashMap) this.a).get(lr2Var);
                for (z29 z29Var : lr2Var.b) {
                    if (hashMap.containsKey(z29Var)) {
                        arrayList2.add(new hb2((fw7) ((kz8) hashMap.get(z29Var)), kz8Var, (byte) 24));
                    } else {
                        hashMap.put(z29Var, kz8Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            lr2 lr2Var = (lr2) entry.getKey();
            if (lr2Var.e) {
                kz8 kz8Var = (kz8) entry.getValue();
                for (z29 z29Var : lr2Var.b) {
                    if (!hashMap2.containsKey(z29Var)) {
                        hashMap2.put(z29Var, new HashSet());
                    }
                    ((Set) hashMap2.get(z29Var)).add(kz8Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                h46 h46Var = (h46) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new hb2(h46Var, (kz8) it.next(), (byte) 25));
                }
            } else {
                z29 z29Var2 = (z29) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                h46 h46Var2 = new h46();
                h46Var2.b = null;
                h46Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                h46Var2.a.addAll(set);
                hashMap.put(z29Var2, h46Var2);
            }
        }
        return arrayList;
    }

    public final void v(cp9 cp9Var) {
        cp9 cp9Var2 = (cp9) this.h;
        if (cp9Var2 != cp9Var) {
            if (cp9Var2 != null) {
                cp9Var2.setShowCommandBackground(false);
            }
            this.h = cp9Var;
            if (cp9Var != null) {
                cp9Var.setShowCommandBackground(true);
            }
        }
    }

    public final void x(cp9 cp9Var, String str) {
        bw5 bw5Var;
        bw5 bw5Var2;
        if (str == null) {
            m();
            return;
        }
        ArrayList a = ci9.a(str);
        if (a.isEmpty()) {
            m();
            return;
        }
        v(cp9Var);
        if (((cp9) this.f) == cp9Var && a.equals((ArrayList) this.e) && (bw5Var2 = (bw5) this.c) != null && bw5Var2.E()) {
            return;
        }
        if (((cp9) this.f) == cp9Var && (bw5Var = (bw5) this.c) != null && bw5Var.E() && ((LinearLayout) this.d) != null) {
            this.e = a;
            r(cp9Var, a);
            ((bw5) this.c).P();
            return;
        }
        m();
        v(cp9Var);
        this.f = cp9Var;
        this.e = a;
        LinearLayout linearLayout = new LinearLayout(cp9Var.getContext());
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        r(cp9Var, a);
        bw5 b = ((di9) this.a).b(cp9Var.getEditText());
        b.W = true;
        b.s = (short) 0;
        b.t = false;
        b.q((LinearLayout) this.d, dve.o(op7.w3, -2));
        b.d0 = hm.L(240.0f);
        b.i = (byte) 3;
        b.b0(-hm.L(12.0f), 0.0f);
        b.p = new j89(this, (byte) 8);
        b.j0 = true;
        if (b.E()) {
            b.D();
        }
        b.a0();
        this.c = b;
    }

    public final void y(dad dadVar) {
        if (((gq9) this.a) != null) {
            dadVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(dadVar);
        ha9 ha9Var = (ha9) this.c;
        this.f = ha9Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (ha9Var == null || ((gq9) this.a) != null) {
            return;
        }
        try {
            synchronized (tm6.class) {
                tm6.a(context);
            }
            k4f a0 = x8f.a(context).a0(new gt7(context));
            if (a0 != null) {
                ((ha9) this.f).C(new gq9((su) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gq9) this.a).s((r25) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            w3d.k(e);
        } catch (t25 unused) {
        }
    }

    public ds2(di9 di9Var, wqb wqbVar) {
        this.a = di9Var;
        this.b = wqbVar;
    }
}
