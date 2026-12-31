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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class er2 implements xq2, uhb, w19 {
    public static final cr2 n = new cr2((byte) 0);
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
    public er2(Executor executor, ArrayList arrayList, ArrayList arrayList2, br2 br2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        c64 c64Var = new c64(executor);
        this.e = c64Var;
        this.h = br2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(mq2.c(c64Var, c64.class, ihb.class, b39.class));
        arrayList3.add(mq2.c(this, er2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            mq2 mq2Var = (mq2) obj;
            if (mq2Var != null) {
                arrayList3.add(mq2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((x19) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((br2) this.h).a(componentRegistrar));
                        it.remove();
                    }
                } catch (tv5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((mq2) it2.next()).b.toArray();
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
                ash.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                ash.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                mq2 mq2Var2 = (mq2) obj4;
                ((HashMap) this.a).put(mq2Var2, new w56(new dr2(this, mq2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(q(arrayList3));
            arrayList5.addAll(r());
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
            e((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, af1 af1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) af1Var.f(i2);
        }
        return bArr;
    }

    public static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = i(ws7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = ws7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = i(ws7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] h() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = ws7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = i(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = ws7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = i(ws7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = i(ws7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = i(ws7.d4, ((i2 & 1) != 0 ? 43 : 0) + ws7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ws7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ws7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = i(ws7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int i(int i, int i2, int i3, int i4) {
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
        af1 af1Var = new af1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (af1Var.b() != 0) {
            int i15 = 8;
            int f4 = af1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = af1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (af1Var.e()) {
                                    f = af1Var.f(3) + 3;
                                    z = z5;
                                    i4 = af1Var.f(2);
                                } else {
                                    if (af1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = af1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = af1Var.f(4) + 12;
                                            i4 = af1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = af1Var.f(8) + 29;
                                            i4 = af1Var.f(2);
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
                                af1Var.c();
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
                            int f7 = af1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (af1Var.e()) {
                                if (af1Var.e()) {
                                    int f8 = af1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = af1Var.f(i18) + 9;
                                            f2 = af1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = af1Var.f(i15) + 25;
                                            f2 = af1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = af1Var.f(i17) + 4;
                                    i8 = af1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = af1Var.f(i16);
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
                                af1Var.c();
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
                            int f10 = af1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (af1Var.e()) {
                                z4 = z3;
                                f3 = af1Var.f(7);
                                f10 = af1Var.f(8);
                            } else {
                                int f11 = af1Var.f(7);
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
                                bArr5 = a(4, 4, af1Var);
                                break;
                            case 33:
                                bArr3 = a(4, 8, af1Var);
                                break;
                            case 34:
                                bArr4 = a(16, 8, af1Var);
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

    public static gu3 n(af1 af1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = af1Var.f(8);
        af1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] f4 = f();
        int[] h = h();
        while (i7 > 0) {
            int f5 = af1Var.f(i5);
            int f6 = af1Var.f(i5);
            int[] iArr2 = (f6 & 128) != 0 ? iArr : (f6 & 64) != 0 ? f4 : h;
            if ((f6 & 1) != 0) {
                i3 = af1Var.f(i5);
                i4 = af1Var.f(i5);
                f = af1Var.f(i5);
                f2 = af1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f7 = af1Var.f(6) << i6;
                int f8 = af1Var.f(4) << 4;
                f = af1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = af1Var.f(i6) << 6;
                i3 = f7;
                i4 = f8;
            }
            if (i3 == 0) {
                i4 = i8;
                f = i4;
                f2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = f - 128;
            iArr2[f5] = i((byte) (255 - (f2 & ws7.d4)), pjf.j((int) ((1.402d * d2) + d), 0, ws7.d4), pjf.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, ws7.d4), pjf.j((int) ((d3 * 1.772d) + d), 0, ws7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            h = h;
            i5 = 8;
            i6 = 2;
        }
        return new gu3(f3, iArr, f4, h);
    }

    public static iu3 o(af1 af1Var) {
        byte[] bArr;
        int f = af1Var.f(16);
        af1Var.n(4);
        int f2 = af1Var.f(2);
        boolean e = af1Var.e();
        af1Var.n(1);
        byte[] bArr2 = pjf.b;
        if (f2 == 1) {
            af1Var.n(af1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = af1Var.f(16);
            int f4 = af1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                af1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                af1Var.i(f4, bArr);
                return new iu3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new iu3(f, e, bArr2, bArr);
    }

    public static void s(FrameLayout frameLayout) {
        a55 a55Var = a55.e;
        Context context = frameLayout.getContext();
        int c = a55Var.c(context, b55.a);
        String b = kgg.b(context, c);
        String c2 = kgg.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = a55Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ce3(context, a));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // uhb
    public final void O0(byte[] bArr, int i, int i2, thb thbVar, zt2 zt2Var) {
        y43 y43Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        ku3 ku3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        ku3 ku3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        er2 er2Var = this;
        af1 af1Var = new af1(i + i2, bArr);
        af1Var.l(i);
        Paint paint3 = (Paint) er2Var.b;
        Canvas canvas = (Canvas) er2Var.c;
        mu3 mu3Var = (mu3) er2Var.f;
        SparseArray sparseArray4 = mu3Var.f;
        SparseArray sparseArray5 = mu3Var.g;
        int i16 = mu3Var.b;
        SparseArray sparseArray6 = mu3Var.c;
        SparseArray sparseArray7 = mu3Var.d;
        SparseArray sparseArray8 = mu3Var.e;
        int i17 = mu3Var.a;
        while (af1Var.b() >= 48 && af1Var.f(8) == 15) {
            int f = af1Var.f(8);
            int f2 = af1Var.f(16);
            int f3 = af1Var.f(16);
            int d = af1Var.d() + f3;
            if ((f3 << 3) > af1Var.b()) {
                log.g("DvbParser", "Data field length exceeds limit");
                af1Var.n(af1Var.b());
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
                            b01 b01Var = mu3Var.i;
                            int i18 = 8;
                            af1Var.f(8);
                            int f4 = af1Var.f(4);
                            int f5 = af1Var.f(2);
                            af1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = af1Var.f(i18);
                                af1Var.n(i18);
                                sparseArray9.put(f6, new ju3(af1Var.f(16), af1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            b01 b01Var2 = new b01(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                mu3Var.i = b01Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (b01Var != null && b01Var.b != f4) {
                                mu3Var.i = b01Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        b01 b01Var3 = mu3Var.i;
                        if (f2 == i17 && b01Var3 != null) {
                            int f7 = af1Var.f(8);
                            af1Var.n(4);
                            boolean e = af1Var.e();
                            af1Var.n(3);
                            int f8 = af1Var.f(16);
                            int f9 = af1Var.f(16);
                            af1Var.f(3);
                            int f10 = af1Var.f(3);
                            int i20 = 2;
                            af1Var.n(2);
                            int f11 = af1Var.f(8);
                            int f12 = af1Var.f(8);
                            int f13 = af1Var.f(4);
                            int f14 = af1Var.f(2);
                            af1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = af1Var.f(16);
                                int f16 = af1Var.f(i20);
                                af1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = af1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                af1Var.n(4);
                                int f18 = af1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    af1Var.f(8);
                                    af1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new lu3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            ku3 ku3Var3 = new ku3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (b01Var3.c == 0 && (ku3Var2 = (ku3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = ku3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    ku3Var3.j.put(sparseArray12.keyAt(i25), (lu3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(ku3Var3.a, ku3Var3);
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
                            gu3 n2 = n(af1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            gu3 n3 = n(af1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            iu3 o = o(af1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            iu3 o2 = o(af1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            af1Var.n(4);
                            boolean e2 = af1Var.e();
                            af1Var.n(3);
                            int f19 = af1Var.f(16);
                            int f20 = af1Var.f(16);
                            if (e2) {
                                int f21 = af1Var.f(16);
                                int f22 = af1Var.f(16);
                                int f23 = af1Var.f(16);
                                i12 = f22;
                                i13 = af1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            mu3Var.h = new hu3(f19, f20, i14, i12, i15, i13);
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
                af1Var.o(d - af1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        b01 b01Var4 = mu3Var.i;
        if (b01Var4 == null) {
            mp4 mp4Var = vr5.b;
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, wd9.e);
        } else {
            hu3 hu3Var = mu3Var.h;
            if (hu3Var == null) {
                hu3Var = (hu3) er2Var.d;
            }
            int i26 = hu3Var.b;
            int i27 = hu3Var.a;
            Bitmap bitmap = (Bitmap) er2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) er2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                er2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) b01Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                ju3 ju3Var = (ju3) sparseArray14.valueAt(i28);
                ku3 ku3Var4 = (ku3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = ju3Var.a + hu3Var.c;
                int i30 = ju3Var.b + hu3Var.e;
                int i31 = ku3Var4.c;
                int i32 = ku3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = ku3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, hu3Var.d), Math.min(i37, hu3Var.f));
                gu3 gu3Var = (gu3) sparseArray7.get(i32);
                if (gu3Var == null && (gu3Var = (gu3) sparseArray4.get(i32)) == null) {
                    gu3Var = (gu3) er2Var.e;
                }
                int[] iArr3 = gu3Var.b;
                int[] iArr4 = gu3Var.c;
                int[] iArr5 = gu3Var.d;
                hu3 hu3Var2 = hu3Var;
                SparseArray sparseArray17 = ku3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    lu3 lu3Var = (lu3) sparseArray17.valueAt(i39);
                    iu3 iu3Var = (iu3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (iu3Var == null) {
                        iu3Var = (iu3) sparseArray20.get(keyAt);
                    }
                    iu3 iu3Var2 = iu3Var;
                    if (iu3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = iu3Var2.b ? null : (Paint) er2Var.a;
                        ku3 ku3Var5 = ku3Var4;
                        int i41 = ku3Var5.e;
                        int i42 = lu3Var.a + i29;
                        int i43 = lu3Var.b + i30;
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
                        ku3Var = ku3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(iu3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(iu3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        ku3Var = ku3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    er2Var = this;
                    i29 = i7;
                    i30 = i6;
                    ku3Var4 = ku3Var;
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
                ku3 ku3Var6 = ku3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (ku3Var6.b) {
                    int i48 = ku3Var6.e;
                    int i49 = i48 == 3 ? iArr5[ku3Var6.g] : i48 == 2 ? iArr6[ku3Var6.h] : iArr3[ku3Var6.i];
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
                er2Var = this;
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
                hu3Var = hu3Var2;
            }
            y43Var = new y43(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        zt2Var.accept(y43Var);
    }

    @Override // xq2
    public final Object b(Class cls) {
        return l(k59.a(cls));
    }

    @Override // uhb
    public final int b1() {
        return 2;
    }

    @Override // xq2
    public final Set c(k59 k59Var) {
        x19 x19Var;
        synchronized (this) {
            x19Var = (y56) ((HashMap) this.c).get(k59Var);
            if (x19Var == null) {
                x19Var = n;
            }
        }
        return (Set) x19Var.get();
    }

    @Override // xq2
    public final x19 d(Class cls) {
        return j(k59.a(cls));
    }

    public final void e(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            mq2 mq2Var = (mq2) entry.getKey();
            x19 x19Var = (x19) entry.getValue();
            byte b = mq2Var.d;
            if (b == 1 || (b == 2 && z)) {
                x19Var.get();
            }
        }
        c64 c64Var = (c64) this.e;
        synchronized (c64Var) {
            arrayDeque = c64Var.b;
            if (arrayDeque != null) {
                c64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw zo6.l(it);
            }
        }
    }

    @Override // xq2
    public final c08 g(k59 k59Var) {
        x19 j = j(k59Var);
        return j == null ? new c08(c08.c, c08.d) : j instanceof c08 ? (c08) j : new c08(null, j);
    }

    @Override // uhb
    public final /* synthetic */ khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override // w19
    public final Object get() {
        Context context = (Context) ((xt5) this.a).a;
        jj7 jj7Var = (jj7) ((w19) this.b).get();
        cw9 cw9Var = (cw9) ((w19) this.c).get();
        oh2 oh2Var = (oh2) ((c27) this.d).get();
        Executor executor = (Executor) ((w19) this.e).get();
        cw9 cw9Var2 = (cw9) ((w19) this.f).get();
        uxf uxfVar = new uxf();
        shf shfVar = new shf();
        cw9 cw9Var3 = (cw9) ((w19) this.h).get();
        yb0 yb0Var = new yb0();
        yb0Var.a = context;
        yb0Var.b = jj7Var;
        yb0Var.c = cw9Var;
        yb0Var.d = oh2Var;
        yb0Var.e = executor;
        yb0Var.f = cw9Var2;
        yb0Var.g = uxfVar;
        yb0Var.h = shfVar;
        yb0Var.i = cw9Var3;
        return yb0Var;
    }

    @Override // xq2
    public final synchronized x19 j(k59 k59Var) {
        d7i.a(k59Var, "Null interface requested.");
        return (x19) ((HashMap) this.b).get(k59Var);
    }

    public final void k(boolean z) {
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
        e(hashMap, z);
    }

    @Override // xq2
    public final Object l(k59 k59Var) {
        x19 j = j(k59Var);
        if (j == null) {
            return null;
        }
        return j.get();
    }

    public final void p() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (mq2 mq2Var : ((HashMap) this.a).keySet()) {
            for (kg3 kg3Var : mq2Var.c) {
                boolean z = kg3Var.b == 2;
                k59 k59Var = kg3Var.a;
                if (z && !hashMap2.containsKey(k59Var)) {
                    Set set = Collections.EMPTY_SET;
                    y56 y56Var = new y56();
                    y56Var.b = null;
                    y56Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    y56Var.a.addAll(set);
                    hashMap2.put(k59Var, y56Var);
                } else if (hashMap.containsKey(k59Var)) {
                    continue;
                } else {
                    byte b = kg3Var.b;
                    if (b == 1) {
                        throw new lg3("Unsatisfied dependency for component " + mq2Var + ": " + k59Var);
                    }
                    if (b != 2) {
                        hashMap.put(k59Var, new c08(c08.c, c08.d));
                    }
                }
            }
        }
    }

    public final ArrayList q(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mq2 mq2Var = (mq2) obj;
            if (!mq2Var.e) {
                x19 x19Var = (x19) ((HashMap) this.a).get(mq2Var);
                for (k59 k59Var : mq2Var.b) {
                    if (hashMap.containsKey(k59Var)) {
                        arrayList2.add(new sa2((c08) ((x19) hashMap.get(k59Var)), x19Var, (byte) 23));
                    } else {
                        hashMap.put(k59Var, x19Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList r() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            mq2 mq2Var = (mq2) entry.getKey();
            if (mq2Var.e) {
                x19 x19Var = (x19) entry.getValue();
                for (k59 k59Var : mq2Var.b) {
                    if (!hashMap2.containsKey(k59Var)) {
                        hashMap2.put(k59Var, new HashSet());
                    }
                    ((Set) hashMap2.get(k59Var)).add(x19Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                y56 y56Var = (y56) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new sa2(y56Var, (x19) it.next(), (byte) 24));
                }
            } else {
                k59 k59Var2 = (k59) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                y56 y56Var2 = new y56();
                y56Var2.b = null;
                y56Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                y56Var2.a.addAll(set);
                hashMap.put(k59Var2, y56Var2);
            }
        }
        return arrayList;
    }

    @Override // uhb
    public final void reset() {
        mu3 mu3Var = (mu3) this.f;
        mu3Var.c.clear();
        mu3Var.d.clear();
        mu3Var.e.clear();
        mu3Var.f.clear();
        mu3Var.g.clear();
        mu3Var.h = null;
        mu3Var.i = null;
    }

    public final void t(xfg xfgVar) {
        if (((qqf) this.a) != null) {
            xfgVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(xfgVar);
        w6b w6bVar = (w6b) this.c;
        this.f = w6bVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (w6bVar == null || ((qqf) this.a) != null) {
            return;
        }
        try {
            synchronized (ap6.class) {
                ap6.a(context);
            }
            t9i a0 = shi.a(context).a0(new nw7(context));
            if (a0 != null) {
                ((w6b) this.f).d(new qqf((o2a) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qqf) this.a).a((r55) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            scg.j(e);
        } catch (t55 unused) {
        }
    }

    public er2(xt5 xt5Var, w19 w19Var, w19 w19Var2, c27 c27Var, w19 w19Var3, w19 w19Var4, w19 w19Var5) {
        this.a = xt5Var;
        this.b = w19Var;
        this.c = w19Var2;
        this.d = c27Var;
        this.e = w19Var3;
        this.f = w19Var4;
        this.h = w19Var5;
    }

    public er2(o2a o2aVar, Context context) {
        this.c = new w6b((Object) this, (byte) 10);
        this.h = new ArrayList();
        this.d = o2aVar;
        this.e = context;
    }

    public er2(List list) {
        h48 h48Var = new h48((byte[]) list.get(0));
        int H = h48Var.H();
        int H2 = h48Var.H();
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
        this.d = new hu3(719, 575, 0, 719, 0, 575);
        this.e = new gu3(0, new int[]{0, -1, -16777216, -8421505}, f(), h());
        this.f = new mu3(H, H2);
    }

    public er2(Context context, wue wueVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(pm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(pm.o());
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(ave.u0(ave.ui, wueVar));
    }
}
