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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iq2 implements bq2, mcb, ny8 {
    public static final gq2 n = new gq2((byte) 0);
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
    public iq2(Executor executor, ArrayList arrayList, ArrayList arrayList2, fq2 fq2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        l44 l44Var = new l44(executor);
        this.e = l44Var;
        this.h = fq2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(qp2.c(l44Var, l44.class, acb.class, sz8.class));
        arrayList3.add(qp2.c(this, iq2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            qp2 qp2Var = (qp2) obj;
            if (qp2Var != null) {
                arrayList3.add(qp2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((oy8) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((fq2) this.h).a(componentRegistrar));
                        it.remove();
                    }
                } catch (ut5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((qp2) it2.next()).b.toArray();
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
                yrh.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                yrh.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                qp2 qp2Var2 = (qp2) obj4;
                ((HashMap) this.a).put(qp2Var2, new r36(new hq2(this, qp2Var2, objArr == true ? 1 : 0)));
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
            d((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, ue1 ue1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ue1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(jq7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = jq7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(jq7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = jq7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = jq7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(jq7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(jq7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(jq7.d4, ((i2 & 1) != 0 ? 43 : 0) + jq7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + jq7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + jq7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(jq7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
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
        ue1 ue1Var = new ue1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (ue1Var.b() != 0) {
            int i15 = 8;
            int f4 = ue1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = ue1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (ue1Var.e()) {
                                    f = ue1Var.f(3) + 3;
                                    z = z5;
                                    i4 = ue1Var.f(2);
                                } else {
                                    if (ue1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = ue1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = ue1Var.f(4) + 12;
                                            i4 = ue1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = ue1Var.f(8) + 29;
                                            i4 = ue1Var.f(2);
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
                                ue1Var.c();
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
                            int f7 = ue1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (ue1Var.e()) {
                                if (ue1Var.e()) {
                                    int f8 = ue1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = ue1Var.f(i18) + 9;
                                            f2 = ue1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = ue1Var.f(i15) + 25;
                                            f2 = ue1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = ue1Var.f(i17) + 4;
                                    i8 = ue1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = ue1Var.f(i16);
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
                                ue1Var.c();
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
                            int f10 = ue1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (ue1Var.e()) {
                                z4 = z3;
                                f3 = ue1Var.f(7);
                                f10 = ue1Var.f(8);
                            } else {
                                int f11 = ue1Var.f(7);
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
                                bArr5 = a(4, 4, ue1Var);
                                break;
                            case 33:
                                bArr3 = a(4, 8, ue1Var);
                                break;
                            case 34:
                                bArr4 = a(16, 8, ue1Var);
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

    public static ws3 n(ue1 ue1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = ue1Var.f(8);
        ue1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] j = j();
        while (i7 > 0) {
            int f4 = ue1Var.f(i5);
            int f5 = ue1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : j;
            if ((f5 & 1) != 0) {
                i3 = ue1Var.f(i5);
                i4 = ue1Var.f(i5);
                f = ue1Var.f(i5);
                f2 = ue1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = ue1Var.f(6) << i6;
                int f7 = ue1Var.f(4) << 4;
                f = ue1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = ue1Var.f(i6) << 6;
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
            iArr2[f4] = k((byte) (255 - (f2 & jq7.d4)), ojf.j((int) ((1.402d * d2) + d), 0, jq7.d4), ojf.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, jq7.d4), ojf.j((int) ((d3 * 1.772d) + d), 0, jq7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new ws3(f3, iArr, i9, j);
    }

    public static ys3 o(ue1 ue1Var) {
        byte[] bArr;
        int f = ue1Var.f(16);
        ue1Var.n(4);
        int f2 = ue1Var.f(2);
        boolean e = ue1Var.e();
        ue1Var.n(1);
        byte[] bArr2 = ojf.b;
        if (f2 == 1) {
            ue1Var.n(ue1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = ue1Var.f(16);
            int f4 = ue1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                ue1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                ue1Var.i(f4, bArr);
                return new ys3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ys3(f, e, bArr2, bArr);
    }

    public static void s(FrameLayout frameLayout) {
        e35 e35Var = e35.e;
        Context context = frameLayout.getContext();
        int c = e35Var.c(context, f35.a);
        String b = fgg.b(context, c);
        String c2 = fgg.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = e35Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new yc3(context, a));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // mcb
    public final void S(byte[] bArr, int i, int i2, lcb lcbVar, ct2 ct2Var) {
        v33 v33Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        at3 at3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        at3 at3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        iq2 iq2Var = this;
        ue1 ue1Var = new ue1(i + i2, bArr);
        ue1Var.l(i);
        Paint paint3 = (Paint) iq2Var.b;
        Canvas canvas = (Canvas) iq2Var.c;
        ct3 ct3Var = (ct3) iq2Var.f;
        SparseArray sparseArray4 = ct3Var.f;
        SparseArray sparseArray5 = ct3Var.g;
        int i16 = ct3Var.b;
        SparseArray sparseArray6 = ct3Var.c;
        SparseArray sparseArray7 = ct3Var.d;
        SparseArray sparseArray8 = ct3Var.e;
        int i17 = ct3Var.a;
        while (ue1Var.b() >= 48 && ue1Var.f(8) == 15) {
            int f = ue1Var.f(8);
            int f2 = ue1Var.f(16);
            int f3 = ue1Var.f(16);
            int d = ue1Var.d() + f3;
            if ((f3 << 3) > ue1Var.b()) {
                dog.g("DvbParser", "Data field length exceeds limit");
                ue1Var.n(ue1Var.b());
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
                            wz0 wz0Var = ct3Var.i;
                            int i18 = 8;
                            ue1Var.f(8);
                            int f4 = ue1Var.f(4);
                            int f5 = ue1Var.f(2);
                            ue1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = ue1Var.f(i18);
                                ue1Var.n(i18);
                                sparseArray9.put(f6, new zs3(ue1Var.f(16), ue1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            wz0 wz0Var2 = new wz0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ct3Var.i = wz0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (wz0Var != null && wz0Var.b != f4) {
                                ct3Var.i = wz0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        wz0 wz0Var3 = ct3Var.i;
                        if (f2 == i17 && wz0Var3 != null) {
                            int f7 = ue1Var.f(8);
                            ue1Var.n(4);
                            boolean e = ue1Var.e();
                            ue1Var.n(3);
                            int f8 = ue1Var.f(16);
                            int f9 = ue1Var.f(16);
                            ue1Var.f(3);
                            int f10 = ue1Var.f(3);
                            int i20 = 2;
                            ue1Var.n(2);
                            int f11 = ue1Var.f(8);
                            int f12 = ue1Var.f(8);
                            int f13 = ue1Var.f(4);
                            int f14 = ue1Var.f(2);
                            ue1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = ue1Var.f(16);
                                int f16 = ue1Var.f(i20);
                                ue1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = ue1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                ue1Var.n(4);
                                int f18 = ue1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    ue1Var.f(8);
                                    ue1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new bt3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            at3 at3Var3 = new at3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (wz0Var3.c == 0 && (at3Var2 = (at3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = at3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    at3Var3.j.put(sparseArray12.keyAt(i25), (bt3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(at3Var3.a, at3Var3);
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
                            ws3 n2 = n(ue1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            ws3 n3 = n(ue1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            ys3 o = o(ue1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            ys3 o2 = o(ue1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            ue1Var.n(4);
                            boolean e2 = ue1Var.e();
                            ue1Var.n(3);
                            int f19 = ue1Var.f(16);
                            int f20 = ue1Var.f(16);
                            if (e2) {
                                int f21 = ue1Var.f(16);
                                int f22 = ue1Var.f(16);
                                int f23 = ue1Var.f(16);
                                i12 = f22;
                                i13 = ue1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            ct3Var.h = new xs3(f19, f20, i14, i12, i15, i13);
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
                ue1Var.o(d - ue1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        wz0 wz0Var4 = ct3Var.i;
        if (wz0Var4 == null) {
            sn4 sn4Var = xp5.b;
            v33Var = new v33(-9223372036854775807L, -9223372036854775807L, da9.e);
        } else {
            xs3 xs3Var = ct3Var.h;
            if (xs3Var == null) {
                xs3Var = (xs3) iq2Var.d;
            }
            int i26 = xs3Var.b;
            int i27 = xs3Var.a;
            Bitmap bitmap = (Bitmap) iq2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) iq2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                iq2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) wz0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                zs3 zs3Var = (zs3) sparseArray14.valueAt(i28);
                at3 at3Var4 = (at3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = zs3Var.a + xs3Var.c;
                int i30 = zs3Var.b + xs3Var.e;
                int i31 = at3Var4.c;
                int i32 = at3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = at3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, xs3Var.d), Math.min(i37, xs3Var.f));
                ws3 ws3Var = (ws3) sparseArray7.get(i32);
                if (ws3Var == null && (ws3Var = (ws3) sparseArray4.get(i32)) == null) {
                    ws3Var = (ws3) iq2Var.e;
                }
                int[] iArr3 = ws3Var.b;
                int[] iArr4 = ws3Var.c;
                int[] iArr5 = ws3Var.d;
                xs3 xs3Var2 = xs3Var;
                SparseArray sparseArray17 = at3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    bt3 bt3Var = (bt3) sparseArray17.valueAt(i39);
                    ys3 ys3Var = (ys3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (ys3Var == null) {
                        ys3Var = (ys3) sparseArray20.get(keyAt);
                    }
                    ys3 ys3Var2 = ys3Var;
                    if (ys3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = ys3Var2.b ? null : (Paint) iq2Var.a;
                        at3 at3Var5 = at3Var4;
                        int i41 = at3Var5.e;
                        int i42 = bt3Var.a + i29;
                        int i43 = bt3Var.b + i30;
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
                        at3Var = at3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(ys3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(ys3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        at3Var = at3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    iq2Var = this;
                    i29 = i7;
                    i30 = i6;
                    at3Var4 = at3Var;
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
                at3 at3Var6 = at3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (at3Var6.b) {
                    int i48 = at3Var6.e;
                    int i49 = i48 == 3 ? iArr5[at3Var6.g] : i48 == 2 ? iArr6[at3Var6.h] : iArr3[at3Var6.i];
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
                arrayList.add(new s33(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                iq2Var = this;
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
                xs3Var = xs3Var2;
            }
            v33Var = new v33(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ct2Var.accept(v33Var);
    }

    @Override // bq2
    public final Object b(Class cls) {
        return h(y19.a(cls));
    }

    @Override // bq2
    public final Set c(y19 y19Var) {
        oy8 oy8Var;
        synchronized (this) {
            oy8Var = (t36) ((HashMap) this.c).get(y19Var);
            if (oy8Var == null) {
                oy8Var = n;
            }
        }
        return (Set) oy8Var.get();
    }

    public final void d(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            qp2 qp2Var = (qp2) entry.getKey();
            oy8 oy8Var = (oy8) entry.getValue();
            byte b = qp2Var.d;
            if (b == 1 || (b == 2 && z)) {
                oy8Var.get();
            }
        }
        l44 l44Var = (l44) this.e;
        synchronized (l44Var) {
            arrayDeque = l44Var.b;
            if (arrayDeque != null) {
                l44Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw tm6.m(it);
            }
        }
    }

    @Override // bq2
    public final oy8 e(Class cls) {
        return g(y19.a(cls));
    }

    @Override // bq2
    public final mx7 f(y19 y19Var) {
        oy8 g = g(y19Var);
        return g == null ? new mx7(mx7.c, mx7.d) : g instanceof mx7 ? (mx7) g : new mx7(null, g);
    }

    @Override // bq2
    public final synchronized oy8 g(y19 y19Var) {
        g7i.a(y19Var, "Null interface requested.");
        return (oy8) ((HashMap) this.b).get(y19Var);
    }

    @Override // ny8
    public final Object get() {
        Context context = (Context) ((kg4) this.a).a;
        ug7 ug7Var = (ug7) ((ny8) this.b).get();
        ur9 ur9Var = (ur9) ((ny8) this.c).get();
        qg2 qg2Var = (qg2) ((lu6) this.d).get();
        Executor executor = (Executor) ((ny8) this.e).get();
        ur9 ur9Var2 = (ur9) ((ny8) this.f).get();
        sxf sxfVar = new sxf();
        rhf rhfVar = new rhf();
        ur9 ur9Var3 = (ur9) ((ny8) this.h).get();
        xb0 xb0Var = new xb0();
        xb0Var.a = context;
        xb0Var.b = ug7Var;
        xb0Var.c = ur9Var;
        xb0Var.d = qg2Var;
        xb0Var.e = executor;
        xb0Var.f = ur9Var2;
        xb0Var.g = sxfVar;
        xb0Var.h = rhfVar;
        xb0Var.i = ur9Var3;
        return xb0Var;
    }

    @Override // bq2
    public final Object h(y19 y19Var) {
        oy8 g = g(y19Var);
        if (g == null) {
            return null;
        }
        return g.get();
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
        d(hashMap, z);
    }

    public final void p() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (qp2 qp2Var : ((HashMap) this.a).keySet()) {
            for (hf3 hf3Var : qp2Var.c) {
                boolean z = hf3Var.b == 2;
                y19 y19Var = hf3Var.a;
                if (z && !hashMap2.containsKey(y19Var)) {
                    Set set = Collections.EMPTY_SET;
                    t36 t36Var = new t36();
                    t36Var.b = null;
                    t36Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    t36Var.a.addAll(set);
                    hashMap2.put(y19Var, t36Var);
                } else if (hashMap.containsKey(y19Var)) {
                    continue;
                } else {
                    byte b = hf3Var.b;
                    if (b == 1) {
                        throw new if3("Unsatisfied dependency for component " + qp2Var + ": " + y19Var);
                    }
                    if (b != 2) {
                        hashMap.put(y19Var, new mx7(mx7.c, mx7.d));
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
            qp2 qp2Var = (qp2) obj;
            if (!qp2Var.e) {
                oy8 oy8Var = (oy8) ((HashMap) this.a).get(qp2Var);
                for (y19 y19Var : qp2Var.b) {
                    if (hashMap.containsKey(y19Var)) {
                        arrayList2.add(new x92((mx7) ((oy8) hashMap.get(y19Var)), oy8Var, (byte) 23));
                    } else {
                        hashMap.put(y19Var, oy8Var);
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
            qp2 qp2Var = (qp2) entry.getKey();
            if (qp2Var.e) {
                oy8 oy8Var = (oy8) entry.getValue();
                for (y19 y19Var : qp2Var.b) {
                    if (!hashMap2.containsKey(y19Var)) {
                        hashMap2.put(y19Var, new HashSet());
                    }
                    ((Set) hashMap2.get(y19Var)).add(oy8Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                t36 t36Var = (t36) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new x92(t36Var, (oy8) it.next(), (byte) 24));
                }
            } else {
                y19 y19Var2 = (y19) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                t36 t36Var2 = new t36();
                t36Var2.b = null;
                t36Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                t36Var2.a.addAll(set);
                hashMap.put(y19Var2, t36Var2);
            }
        }
        return arrayList;
    }

    @Override // mcb
    public final int r0() {
        return 2;
    }

    @Override // mcb
    public final void reset() {
        ct3 ct3Var = (ct3) this.f;
        ct3Var.c.clear();
        ct3Var.d.clear();
        ct3Var.e.clear();
        ct3Var.f.clear();
        ct3Var.g.clear();
        ct3Var.h = null;
        ct3Var.i = null;
    }

    public final void t(tfg tfgVar) {
        if (((mlf) this.a) != null) {
            tfgVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(tfgVar);
        pqf pqfVar = (pqf) this.c;
        this.f = pqfVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (pqfVar == null || ((mlf) this.a) != null) {
            return;
        }
        try {
            synchronized (um6.class) {
                um6.f(context);
            }
            n9i a0 = vji.a(context).a0(new xt7(context));
            if (a0 != null) {
                ((pqf) this.f).b(new mlf((ey9) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((mlf) this.a).d((v35) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            tag.k(e);
        } catch (x35 unused) {
        }
    }

    @Override // mcb
    public final /* synthetic */ ccb w(int i, int i2, byte[] bArr) {
        return dja.c(this, bArr, i2);
    }

    public iq2(kg4 kg4Var, ny8 ny8Var, ny8 ny8Var2, lu6 lu6Var, ny8 ny8Var3, ny8 ny8Var4, ny8 ny8Var5) {
        this.a = kg4Var;
        this.b = ny8Var;
        this.c = ny8Var2;
        this.d = lu6Var;
        this.e = ny8Var3;
        this.f = ny8Var4;
        this.h = ny8Var5;
    }

    public iq2(ey9 ey9Var, Context context) {
        this.c = new pqf((Object) this, (byte) 3);
        this.h = new ArrayList();
        this.d = ey9Var;
        this.e = context;
    }

    public iq2(List list) {
        r18 r18Var = new r18((byte[]) list.get(0));
        int H = r18Var.H();
        int H2 = r18Var.H();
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
        this.d = new xs3(719, 575, 0, 719, 0, 575);
        this.e = new ws3(0, new int[]{0, -1, -16777216, -8421505}, i(), j());
        this.f = new ct3(H, H2);
    }

    public iq2(Context context, ave aveVar) {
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
        paint.setColor(eve.u0(eve.ui, aveVar));
    }
}
