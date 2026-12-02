// default package

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class eo3 implements jo3, hoa, m19, r9, tm5, sc1, pm5, if9, vv7, sd8, vz9, pkc, j70 {
    public final /* synthetic */ byte a;
    public Object b;

    public eo3(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                break;
            case 6:
                this.b = new SparseArray();
                break;
            case 11:
                this.b = new n28(10);
                break;
            case 15:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 28:
                this.b = new l25((byte) 23);
                break;
            default:
                this.b = new fl6();
                break;
        }
    }

    public static void O(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    public static eo3 x(Object obj) {
        if (obj != null) {
            return new eo3(obj, (byte) 12);
        }
        u5d.j("instance cannot be null");
        return null;
    }

    public static eb6 z(Looper looper, Object obj, String str) {
        x1f.i(obj, "Listener must not be null");
        x1f.i(looper, "Looper must not be null");
        return new eb6(looper, obj, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: kq4 | xh2 -> 0x0653, TryCatch #5 {kq4 | xh2 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final un3 A(ni2 ni2Var) {
        uj4 uj4Var;
        uj4 uj4Var2;
        uj4 uj4Var3;
        float f;
        float f2;
        kj kjVar;
        float f3;
        float f4;
        float f5;
        byte b;
        fj9[] fj9VarArr;
        xh2 xh2Var;
        kq4 e;
        ck0 ck0Var;
        int i;
        bb3 bb3Var;
        int i2;
        r9f r9fVar;
        un3 un3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        l25 l25Var = (l25) this.b;
        ck0 ck0Var2 = (ck0) ni2Var.c;
        if (ck0Var2 == null) {
            ck0Var2 = ((u07) ni2Var.b).J();
            ni2Var.c = ck0Var2;
        }
        sed sedVar = new sed(ck0Var2);
        int i7 = 0;
        wj4 wj4Var = new wj4(ck0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) wj4Var.c;
        int i8 = ck0Var2.b;
        int i9 = ck0Var2.a;
        int i10 = (i8 * 3) / 388;
        int i11 = 3;
        if (i10 < 3) {
            i10 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i12 = i10 - 1;
        boolean z2 = false;
        while (true) {
            int i13 = 4;
            char c2 = c;
            int i14 = 1;
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i15 = i11;
            int i16 = i7;
            while (i16 < i9) {
                int i17 = i7 & 1;
                if (ck0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!wj4.r(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (wj4Var.w(i12, i16, iArr)) {
                        if (wj4Var.a) {
                            z2 = wj4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                uj4 uj4Var4 = null;
                                while (true) {
                                    if (i19 >= size) {
                                        i4 = i13;
                                        i5 = 2;
                                        i6 = 0;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i19);
                                    i19++;
                                    i4 = i13;
                                    uj4 uj4Var5 = (uj4) obj;
                                    int i20 = size;
                                    if (uj4Var5.d >= 2) {
                                        if (uj4Var4 != null) {
                                            wj4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(uj4Var4.a - uj4Var5.a) - Math.abs(uj4Var4.b - uj4Var5.b))) / 2;
                                            break;
                                        }
                                        uj4Var4 = uj4Var5;
                                    }
                                    i13 = i4;
                                    size = i20;
                                }
                            } else {
                                i4 = i13;
                                i6 = 0;
                                i5 = 2;
                            }
                            if (i6 > iArr[i5]) {
                                i12 += (i6 - r8) - 2;
                                i16 = i9 - 1;
                            }
                        }
                        i7 = 0;
                        Arrays.fill(iArr, 0);
                        i10 = i5;
                    } else {
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[1] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = 1;
                        iArr[i4] = 0;
                    }
                    i7 = i15;
                } else {
                    i4 = i13;
                    i7++;
                    iArr[i7] = iArr[i7] + 1;
                }
                i16++;
                i13 = i4;
                i14 = 1;
            }
            if (wj4.r(iArr) && wj4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (wj4Var.a) {
                    z2 = wj4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw yq7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((uj4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, wj4.e);
        uj4[] uj4VarArr = new uj4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            uj4 uj4Var6 = (uj4) arrayList2.get(i22);
            float f6 = uj4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                uj4 uj4Var7 = (uj4) arrayList2.get(i24);
                double K = wj4.K(uj4Var6, uj4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    uj4 uj4Var8 = (uj4) arrayList2.get(i25);
                    if (uj4Var8.c <= 1.4f * f6) {
                        double K2 = wj4.K(uj4Var7, uj4Var8);
                        double K3 = wj4.K(uj4Var6, uj4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    uj4VarArr[0] = uj4Var6;
                                    uj4VarArr[1] = uj4Var7;
                                    uj4VarArr[2] = uj4Var8;
                                    d2 = abs;
                                }
                            }
                            d = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (K2 < K3) {
                                d = K2;
                                if (K < K3) {
                                    K2 = K3;
                                    K3 = K;
                                    abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = K3;
                                K3 = K2;
                            }
                            K2 = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw yq7.a();
        }
        float a = fj9.a(uj4VarArr[0], uj4VarArr[1]);
        float a2 = fj9.a(uj4VarArr[1], uj4VarArr[2]);
        float a3 = fj9.a(uj4VarArr[0], uj4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            uj4Var = uj4VarArr[0];
            uj4Var2 = uj4VarArr[1];
            uj4Var3 = uj4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            uj4Var = uj4VarArr[2];
            uj4Var2 = uj4VarArr[0];
            uj4Var3 = uj4VarArr[1];
        } else {
            uj4Var = uj4VarArr[1];
            uj4Var2 = uj4VarArr[0];
            uj4Var3 = uj4VarArr[2];
        }
        float f7 = uj4Var.a;
        float f8 = uj4Var.b;
        if (rw6.B(uj4Var2.a, f7, uj4Var3.b - f8, (uj4Var2.b - f8) * (uj4Var3.a - f7)) < 0.0f) {
            uj4 uj4Var9 = uj4Var3;
            uj4Var3 = uj4Var2;
            uj4Var2 = uj4Var9;
        }
        uj4VarArr[0] = uj4Var2;
        uj4VarArr[1] = uj4Var;
        uj4VarArr[2] = uj4Var3;
        float G0 = sedVar.G0(uj4Var, uj4Var3);
        float f9 = uj4Var.a;
        float f10 = uj4Var3.b;
        float f11 = uj4Var3.a;
        float G02 = sedVar.G0(uj4Var, uj4Var2);
        float f12 = uj4Var2.b;
        float f13 = uj4Var2.a;
        float f14 = (G02 + G0) / 2.0f;
        if (f14 < 1.0f) {
            throw yq7.a();
        }
        float a4 = fj9.a(uj4Var, uj4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = fj9.a(uj4Var, uj4Var2) / f14;
        int i27 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i26) / 2;
        int i28 = i27 + 7;
        int i29 = i28 & 3;
        if (i29 == 0) {
            i28 = i27 + 8;
        } else if (i29 == 2) {
            i28 = i27 + 6;
        } else if (i29 == 3) {
            i28 = i27 + 5;
        }
        int i30 = i28;
        int[] iArr2 = ejc.e;
        if (i30 % 4 != 1) {
            throw kq4.a();
        }
        try {
            ejc c3 = ejc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) nf4.A(f15, f9, f17, f9);
                int A2 = (int) nf4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        kjVar = sedVar.H0(f14, i32, A, A2);
                        break;
                    } catch (yq7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            kjVar = null;
            float f18 = i30 - 3.5f;
            if (kjVar != null) {
                f3 = kjVar.a;
                f4 = kjVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = uj4Var.a;
            float f21 = uj4Var.b;
            float f22 = uj4Var3.a;
            float f23 = uj4Var3.b;
            float f24 = uj4Var2.a;
            float f25 = uj4Var2.b;
            mb8 a6 = mb8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            kj kjVar2 = kjVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            mb8 a7 = mb8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i30 <= 0 || i30 <= 0) {
                throw yq7.a();
            }
            ck0 ck0Var3 = new ck0(i30, i30);
            int i33 = i30 << 1;
            uj4 uj4Var10 = uj4Var;
            float[] fArr = new float[i33];
            int i34 = 0;
            while (i34 < i30) {
                int i35 = i30;
                float f65 = i34 + 0.5f;
                int i36 = 0;
                while (i36 < i33) {
                    int i37 = i36;
                    fArr[i37] = (i37 / 2) + 0.5f;
                    fArr[i37 + 1] = f65;
                    i36 = i37 + 2;
                }
                int i38 = i33 - 1;
                uj4 uj4Var11 = uj4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    uj4 uj4Var12 = uj4Var3;
                    float i42 = et2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    uj4Var3 = uj4Var12;
                }
                uj4 uj4Var13 = uj4Var3;
                int i43 = ck0Var2.b;
                float f68 = f63;
                int i44 = 0;
                boolean z3 = true;
                while (i44 < i38 && z3) {
                    int i45 = (int) fArr[i44];
                    int i46 = i44 + 1;
                    int i47 = i38;
                    int i48 = (int) fArr[i46];
                    int i49 = i44;
                    if (i45 < -1 || i45 > i9 || i48 < -1 || i48 > i43) {
                        throw yq7.a();
                    }
                    if (i45 == -1) {
                        fArr[i49] = 0.0f;
                    } else if (i45 == i9) {
                        fArr[i49] = i9 - 1;
                    } else {
                        z = false;
                        if (i48 != -1) {
                            fArr[i46] = 0.0f;
                        } else if (i48 == i43) {
                            fArr[i46] = i43 - 1;
                        } else {
                            z3 = z;
                            i44 = i49 + 2;
                            i38 = i47;
                        }
                        z3 = true;
                        i44 = i49 + 2;
                        i38 = i47;
                    }
                    z = true;
                    if (i48 != -1) {
                    }
                    z3 = true;
                    i44 = i49 + 2;
                    i38 = i47;
                }
                int i50 = i33 - 2;
                boolean z4 = true;
                while (i50 >= 0 && z4) {
                    int i51 = (int) fArr[i50];
                    int i52 = i50 + 1;
                    int i53 = i50;
                    int i54 = (int) fArr[i52];
                    if (i51 < -1 || i51 > i9 || i54 < -1 || i54 > i43) {
                        throw yq7.a();
                    }
                    if (i51 == -1) {
                        fArr[i53] = 0.0f;
                    } else if (i51 == i9) {
                        fArr[i53] = i9 - 1;
                    } else {
                        z4 = false;
                        if (i54 != -1) {
                            fArr[i52] = 0.0f;
                        } else if (i54 == i43) {
                            fArr[i52] = i43 - 1;
                        } else {
                            i50 = i53 - 2;
                        }
                        z4 = true;
                        i50 = i53 - 2;
                    }
                    z4 = true;
                    if (i54 != -1) {
                    }
                    z4 = true;
                    i50 = i53 - 2;
                }
                for (int i55 = 0; i55 < i33; i55 += 2) {
                    try {
                        if (ck0Var2.b((int) fArr[i55], (int) fArr[i55 + 1])) {
                            ck0Var3.c(i55 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw yq7.a();
                    }
                }
                i34++;
                i30 = i35;
                uj4Var2 = uj4Var11;
                f63 = f68;
                uj4Var3 = uj4Var13;
            }
            uj4 uj4Var14 = uj4Var2;
            uj4 uj4Var15 = uj4Var3;
            if (kjVar2 == null) {
                b = 3;
                fj9VarArr = new fj9[]{uj4Var14, uj4Var10, uj4Var15};
            } else {
                b = 3;
                fj9VarArr = new fj9[]{uj4Var14, uj4Var10, uj4Var15, kjVar2};
            }
            fj9[] fj9VarArr2 = fj9VarArr;
            wj4 wj4Var2 = new wj4(ck0Var3, b);
            try {
                bb3Var = l25Var.M(wj4Var2);
            } catch (kq4 e2) {
                e = e2;
                xh2Var = null;
                try {
                    wj4Var2.E();
                    wj4Var2.c = null;
                    wj4Var2.d = null;
                    wj4Var2.a = true;
                    wj4Var2.D();
                    wj4Var2.C();
                    ck0Var = (ck0) wj4Var2.b;
                    i = 0;
                    while (i < ck0Var.a) {
                        int i56 = i + 1;
                        for (int i57 = i56; i57 < ck0Var.b; i57++) {
                            if (ck0Var.b(i, i57) != ck0Var.b(i57, i)) {
                                ck0Var.a(i57, i);
                                ck0Var.a(i, i57);
                            }
                        }
                        i = i56;
                    }
                    bb3 M = l25Var.M(wj4Var2);
                    M.e = new r9f((byte) 24);
                    bb3Var = M;
                    i2 = bb3Var.f;
                    r9fVar = bb3Var.e;
                    if (r9fVar != null) {
                    }
                    un3Var = new un3(bb3Var.a, fj9VarArr2);
                    arrayList = bb3Var.b;
                    if (arrayList != null) {
                    }
                    str = bb3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        un3Var.E(ej9.d, Integer.valueOf(i3));
                        un3Var.E(ej9.e, Integer.valueOf(i2));
                    }
                    un3Var.E(ej9.c, bb3Var.d);
                    un3Var.E(ej9.f, "]Q" + ((int) bb3Var.h));
                    return un3Var;
                } catch (kq4 | xh2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw xh2Var;
                }
            } catch (xh2 e3) {
                xh2Var = e3;
                e = null;
                wj4Var2.E();
                wj4Var2.c = null;
                wj4Var2.d = null;
                wj4Var2.a = true;
                wj4Var2.D();
                wj4Var2.C();
                ck0Var = (ck0) wj4Var2.b;
                i = 0;
                while (i < ck0Var.a) {
                }
                bb3 M2 = l25Var.M(wj4Var2);
                M2.e = new r9f((byte) 24);
                bb3Var = M2;
                i2 = bb3Var.f;
                r9fVar = bb3Var.e;
                if (r9fVar != null) {
                }
                un3Var = new un3(bb3Var.a, fj9VarArr2);
                arrayList = bb3Var.b;
                if (arrayList != null) {
                }
                str = bb3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                un3Var.E(ej9.c, bb3Var.d);
                un3Var.E(ej9.f, "]Q" + ((int) bb3Var.h));
                return un3Var;
            }
            i2 = bb3Var.f;
            r9fVar = bb3Var.e;
            if (r9fVar != null) {
                r9fVar.getClass();
                if (fj9VarArr2.length >= 3) {
                    fj9 fj9Var = fj9VarArr2[0];
                    fj9VarArr2[0] = fj9VarArr2[2];
                    fj9VarArr2[2] = fj9Var;
                }
            }
            un3Var = new un3(bb3Var.a, fj9VarArr2);
            arrayList = bb3Var.b;
            if (arrayList != null) {
                un3Var.E(ej9.a, arrayList);
            }
            str = bb3Var.c;
            if (str != null) {
                un3Var.E(ej9.b, str);
            }
            if (i2 >= 0 && (i3 = bb3Var.g) >= 0) {
                un3Var.E(ej9.d, Integer.valueOf(i3));
                un3Var.E(ej9.e, Integer.valueOf(i2));
            }
            un3Var.E(ej9.c, bb3Var.d);
            un3Var.E(ej9.f, "]Q" + ((int) bb3Var.h));
            return un3Var;
        } catch (IllegalArgumentException unused4) {
            throw kq4.a();
        }
    }

    public final rr6 B(kv4 kv4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        cw4 cw4Var = (cw4) sparseArray.get(kv4Var.a);
        if (cw4Var == null) {
            int i = kv4Var.b;
            int i2 = kv4Var.a;
            long j = kv4Var.d;
            String str = kv4Var.e;
            cw4Var = new cw4(kv4Var, new rr6(i, i2, kv4Var.f, kv4Var.g, kv4Var.h, kv4Var.i, j, kv4Var.j, str, kv4Var.c));
            sparseArray.put(i2, cw4Var);
        }
        return cw4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((fl6) this.b).f(j);
    }

    @Override // sc1
    public final long D() {
        return ((ug8) this.b).getCaptionsTrimStart();
    }

    @Override // j70
    public final void E(int i, int i2) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        long a = profileActivity.a();
        profileActivity.getMessagesController().V4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        undoView.k(a, i2, X1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
    }

    @Override // sc1
    public final void F(yc1 yc1Var) {
        ((ug8) this.b).a0(yc1Var);
    }

    @Override // j70
    public final void G() {
        ((ProfileActivity) this.b).presentFragment(new g70());
        dismiss();
    }

    @Override // sc1
    public final void H(long j) {
        y74 y74Var;
        PhotoViewer photoViewer = ((ug8) this.b).j2;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar == null || (y74Var = rkcVar.d) == null || !y74Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    public final kv4 J(rr6 rr6Var) {
        cw4 cw4Var = (cw4) ((SparseArray) this.b).get(rr6Var.C);
        if (cw4Var == null || cw4Var.b != rr6Var) {
            return null;
        }
        return cw4Var.a;
    }

    @Override // sc1
    public final void K(o54 o54Var) {
        ((ug8) this.b).s0(o54Var);
    }

    public final void L(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            ij.t0(ue6.M0(2131747118, null), pVar);
        } else {
            ij.t0(exc.getMessage(), pVar);
        }
    }

    public final void N(cz6 cz6Var, hy6 hy6Var, ArrayList arrayList) {
        p25 p25Var = (p25) this.b;
        if (cz6Var != p25Var.y || hy6Var == null) {
            if (cz6Var == p25Var.e) {
                if (hy6Var != null) {
                    p25Var.n(p25Var.d, hy6Var);
                }
                p25Var.d.n(arrayList);
                return;
            }
            return;
        }
        lz6 lz6Var = p25Var.x.a;
        String d = hy6Var.d();
        mz6 mz6Var = new mz6(lz6Var, d, p25Var.b(lz6Var, d), false);
        mz6Var.i(hy6Var);
        if (p25Var.d != mz6Var) {
            p25Var.h(p25Var, mz6Var, p25Var.y, 3, p25Var.x, arrayList);
            p25Var.x = null;
            p25Var.y = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.e() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        bld.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.d(r6, 10, r9, false);
        r6 = new vo5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gj7 P(ic3 ic3Var, to5 to5Var, int i) {
        int i2;
        long j = ic3Var.c;
        n28 n28Var = (n28) this.b;
        int i3 = 0;
        gj7 gj7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = n28Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    ic3Var.d(n28Var.a, i6 - i7, i7, false);
                    n28Var.N(i5);
                    n28Var.M(i6);
                    if (n28Var.a() < 3) {
                        a95.i("position=", n28Var.b, ", limit=", n28Var.c);
                        return null;
                    }
                    int D = n28Var.D();
                    n28Var.b -= 3;
                    if (D != 4801587) {
                        if (ild.a(n28Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        n28Var.O(3);
                        int A = n28Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        n28Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        ic3Var.f = 0;
        ic3Var.a(i3, false);
        return gj7Var;
    }

    public final void R() {
        bc9 bc9Var = (bc9) this.b;
        bc9Var.getClass();
        try {
            rqd rqdVar = (rqd) bc9Var.b;
            Parcel R = rqdVar.R();
            int i = crd.a;
            R.writeInt(0);
            rqdVar.V(R, 2);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void S() {
        bc9 bc9Var = (bc9) this.b;
        bc9Var.getClass();
        try {
            rqd rqdVar = (rqd) bc9Var.b;
            Parcel R = rqdVar.R();
            int i = crd.a;
            R.writeInt(0);
            rqdVar.V(R, 3);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void T() {
        bc9 bc9Var = (bc9) this.b;
        bc9Var.getClass();
        try {
            rqd rqdVar = (rqd) bc9Var.b;
            Parcel R = rqdVar.R();
            int i = crd.a;
            R.writeInt(0);
            rqdVar.V(R, 1);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void U(jw4 jw4Var, bw4 bw4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            cw4 cw4Var = (cw4) ((SparseArray) this.b).valueAt(size);
            kv4 kv4Var = cw4Var.a;
            kv4 c = jw4Var.c(kv4Var.a, kv4Var.c);
            if (c == null) {
                c = jw4Var.c(cw4Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!bw4Var.c(cw4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != cw4Var.a) {
                rr6 rr6Var = cw4Var.b;
                boolean z = (TextUtils.equals(rr6Var.I, c.e) && rr6Var.H == c.j && rr6Var.D == c.d) ? false : true;
                rr6Var.B = c.b;
                rr6Var.D = c.d;
                rr6Var.I = c.e;
                rr6Var.J = c.f;
                rr6Var.E = c.g;
                rr6Var.F = c.h;
                rr6Var.G = c.i;
                rr6Var.H = c.j;
                if (z) {
                    synchronized (rr6Var) {
                        rr6Var.V = false;
                        rr6Var.W = false;
                        rr6Var.m = 0L;
                        rr6Var.P = 0L;
                        rr6Var.b = c.c;
                    }
                }
                cw4Var.a = c;
            } else {
                continue;
            }
        }
    }

    public final void V(pl5 pl5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((k4d) this.b).c) {
        }
        throw new by7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), pl5Var);
    }

    @Override // vz9
    public final void a(float f) {
        ce8 ce8Var = (ce8) this.b;
        be8[] be8VarArr = ce8Var.n;
        if (f != 1.0f || be8VarArr[1].getVisibility() == 0) {
            if (ce8Var.w) {
                be8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                be8VarArr[1].setTranslationX(be8VarArr[0].getMeasuredWidth() - (f * be8VarArr[0].getMeasuredWidth()));
            } else {
                be8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                be8VarArr[1].setTranslationX((f * be8VarArr[0].getMeasuredWidth()) - be8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                be8 be8Var = be8VarArr[0];
                be8VarArr[0] = be8VarArr[1];
                be8VarArr[1] = be8Var;
                be8Var.setVisibility(8);
            }
        }
    }

    @Override // sd8
    public final void b() {
        gc8 gc8Var = (gc8) this.b;
        int size = gc8Var.b.size();
        sb sbVar = gc8Var.T;
        if (size != 0) {
            sbVar.invalidate();
            gc8Var.b0(true);
        } else {
            sbVar.setPivotX(0.0f);
            gc8Var.T.setPivotY(0.0f);
            gc8Var.b0(false);
        }
    }

    @Override // vz9
    public final void c(int i, boolean z) {
        ce8 ce8Var = (ce8) this.b;
        be8[] be8VarArr = ce8Var.n;
        if (be8VarArr[0].e == i) {
            return;
        }
        ce8Var.e = i == ce8Var.h.getFirstTabId();
        be8 be8Var = be8VarArr[1];
        be8Var.e = i;
        be8Var.setVisibility(0);
        ce8Var.o0(true);
        ce8Var.w = z;
        r7 r7Var = ce8Var.c;
        if (i == 0) {
            r7Var.setSearchFieldHint(ue6.M0(2131745476, null));
        } else {
            r7Var.setSearchFieldHint(ue6.M0(2131745479, null));
        }
    }

    @Override // sd8
    public final boolean d() {
        return true;
    }

    @Override // j70
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override // sc1
    public final void f(boolean z) {
        ug8 ug8Var = (ug8) this.b;
        PhotoViewer photoViewer = ug8Var.j2;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar != null) {
            if (z) {
                if (rkcVar.c0()) {
                    ug8Var.i2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (ug8Var.i2) {
                ug8Var.i2 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    @Override // if9
    public final void g() {
        switch (this.a) {
            case 18:
                tg8 tg8Var = (tg8) this.b;
                tg8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ch4((Object) tg8Var, (byte) 28)).setInterpolator(q53.h);
                break;
        }
    }

    @Override // n19
    public final Object get() {
        switch (this.a) {
            case 4:
                ik4 ik4Var = (ik4) ((eo3) this.b).b;
                ik4Var.getClass();
                tea teaVar = tea.a;
                return tea.a(ik4Var);
            default:
                return this.b;
        }
    }

    @Override // sd8
    public final void h(Editable editable) {
        gc8 gc8Var = (gc8) this.b;
        tv3 tv3Var = gc8Var.P;
        gc8Var.a = editable;
        tv3Var.setText(editable);
    }

    @Override // if9
    public final void i() {
        switch (this.a) {
            case 18:
                break;
            default:
                sb sbVar = ((zfb) this.b).F0;
                if (sbVar != null) {
                    sbVar.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // sc1
    public final FrameLayout j() {
        return ((ug8) this.b).j2.f0;
    }

    @Override // r9
    public final void k(Object obj) {
        Map map = (Map) obj;
        is4 is4Var = (is4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        es4 es4Var = (es4) is4Var.F.pollFirst();
        if (es4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = es4Var.a;
            if (is4Var.c.n(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // sc1
    public final atb l() {
        return ((ug8) this.b).G1;
    }

    @Override // sc1
    public final yc1 m() {
        return ((ug8) this.b).c0();
    }

    @Override // if9
    public final void n() {
        switch (this.a) {
            case 18:
                break;
            default:
                zfb zfbVar = (zfb) this.b;
                if (!zfbVar.S0) {
                    zfbVar.a1.b(1);
                    zfbVar.s((h11) h11.a.get(0));
                    break;
                } else {
                    zfbVar.S0 = false;
                    break;
                }
        }
    }

    @Override // pm5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((og6) this.b).m(location);
    }

    @Override // pkc
    public final void onStateChanged(boolean z, int i) {
        er8 er8Var = (er8) this.b;
        dr8 dr8Var = er8Var.M;
        gl.r(dr8Var);
        rkc rkcVar = er8Var.E;
        if (rkcVar == null || !rkcVar.c0()) {
            return;
        }
        gl.d3(dr8Var);
    }

    @Override // pkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // pkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((er8) this.b).h();
    }

    @Override // sc1
    public final yc1 p() {
        s16 s16Var = ((ug8) this.b).P0;
        for (int i = 0; i < s16Var.getChildCount(); i++) {
            if (s16Var.getChildAt(i) instanceof yc1) {
                return (yc1) s16Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // sc1
    public final long q() {
        return ((ug8) this.b).getCaptionsVideoPosition();
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        z97 z97Var = (z97) this.b;
        kt5 I0 = gl.I0(f8dVar, false);
        z97Var.d = I0;
        z97Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        z97Var.F.requestLayout();
        return f8d.b;
    }

    @Override // if9
    public final boolean r() {
        switch (this.a) {
            case 18:
                return true;
            default:
                zfb zfbVar = (zfb) this.b;
                boolean z = zfbVar.z0 == null;
                if (!z) {
                    zfbVar.C0(null, true);
                }
                return z;
        }
    }

    @Override // sd8
    public final void s(int i, boolean z, boolean z2) {
        gc8 gc8Var = (gc8) this.b;
        gc8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        gc8Var.a0(gc8Var.b, gc8Var.c, z2, i);
    }

    @Override // sc1
    public final FrameLayout t() {
        return (ug8) this.b;
    }

    public final void u(StringBuilder sb, Iterator it) {
        yd3 yd3Var = (yd3) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(yd3.f(entry.getKey()));
            sb.append("=");
            sb.append(yd3.f(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) yd3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(yd3.f(entry2.getKey()));
                sb.append("=");
                sb.append(yd3.f(entry2.getValue()));
            }
        }
    }

    @Override // if9
    public final void v() {
        switch (this.a) {
            case 18:
                tg8 tg8Var = (tg8) this.b;
                tg8Var.b.a.i();
                tg8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = tg8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                break;
            default:
                zfb zfbVar = (zfb) this.b;
                zfbVar.t0.a.i();
                zfbVar.T0.setViewHidden(false);
                break;
        }
    }

    @Override // if9
    public final void w() {
        switch (this.a) {
            case 18:
                ((tg8) this.b).x.setViewHidden(true);
                break;
            default:
                zfb zfbVar = (zfb) this.b;
                if (zfbVar.z0 != null) {
                    zfbVar.C0(null, true);
                }
                zfbVar.T0.setViewHidden(true);
                break;
        }
    }

    @Override // vz9
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override // sc1
    public final long y() {
        return ((ug8) this.b).getCaptionsTrimEnd();
    }

    @Override // pkc
    public final void onRenderedFirstFrame() {
    }

    private final void I() {
    }

    private final void M() {
    }

    private final void Q() {
    }

    @Override // vz9
    public final void e() {
    }

    @Override // sd8
    public final void o() {
    }

    @Override // pkc
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override // pkc
    public final void onSeekFinished(tj tjVar) {
    }

    @Override // pkc
    public final void onSeekStarted(tj tjVar) {
    }

    @Override // pkc
    public final void onError(rkc rkcVar, Exception exc) {
    }

    public /* synthetic */ eo3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ eo3(byte b, boolean z) {
        this.a = b;
    }

    @Override // pkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
