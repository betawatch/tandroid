// default package

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class h44 implements ia9, pic, smc, ul5, i09, hc1, sl5, de9, qu7, oc8, sy9, hjc, z60 {
    public final /* synthetic */ byte a;
    public Object b;

    public h44(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new i18(10);
                break;
            case 14:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 27:
                this.b = new pdd((byte) 25);
                break;
            default:
                this.b = new ts4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static h44 H(Object obj) {
        if (obj != null) {
            return new h44(obj, (byte) 11);
        }
        p4d.j("instance cannot be null");
        return null;
    }

    public static ga6 I(Looper looper, Object obj, String str) {
        r0f.i(obj, "Listener must not be null");
        r0f.i(looper, "Looper must not be null");
        return new ga6(looper, obj, str);
    }

    public static void T(String str, TreeMap treeMap) {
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

    @Override // z60
    public final void A(int i, int i2) {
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

    @Override // de9
    public final void B() {
        switch (this.a) {
            case 17:
                ((of8) this.b).x.setViewHidden(true);
                break;
            default:
                ueb uebVar = (ueb) this.b;
                if (uebVar.z0 != null) {
                    uebVar.C0(null, true);
                }
                uebVar.T0.setViewHidden(true);
                break;
        }
    }

    public final void C(StringBuilder sb, Iterator it) {
        sy5 sy5Var = (sy5) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(sy5.c(entry.getKey()));
            sb.append("=");
            sb.append(sy5.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) sy5Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(sy5.c(entry2.getKey()));
                sb.append("=");
                sb.append(sy5.c(entry2.getValue()));
            }
        }
    }

    @Override // hc1
    public final long D() {
        return ((pf8) this.b).getCaptionsTrimEnd();
    }

    @Override // hc1
    public final long E() {
        return ((pf8) this.b).getCaptionsTrimStart();
    }

    @Override // hc1
    public final void F(nc1 nc1Var) {
        ((pf8) this.b).a0(nc1Var);
    }

    @Override // z60
    public final void G() {
        ((ProfileActivity) this.b).presentFragment(new w60());
        dismiss();
    }

    @Override // hc1
    public final void K(long j) {
        d74 d74Var;
        PhotoViewer photoViewer = ((pf8) this.b).j2;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar == null || (d74Var = jjcVar.d) == null || !d74Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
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
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: eh2 | op4 -> 0x0653, TryCatch #2 {eh2 | op4 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cn3 L(uh2 uh2Var) {
        xi4 xi4Var;
        xi4 xi4Var2;
        xi4 xi4Var3;
        float f;
        float f2;
        lj ljVar;
        float f3;
        float f4;
        float f5;
        byte b;
        bi9[] bi9VarArr;
        eh2 eh2Var;
        rj0 rj0Var;
        int i;
        ha3 ha3Var;
        int i2;
        o8f o8fVar;
        cn3 cn3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        pdd pddVar = (pdd) this.b;
        rj0 rj0Var2 = (rj0) uh2Var.c;
        if (rj0Var2 == null) {
            rj0Var2 = ((wz6) uh2Var.b).H();
            uh2Var.c = rj0Var2;
        }
        o15 o15Var = new o15(rj0Var2);
        int i7 = 0;
        zi4 zi4Var = new zi4(rj0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) zi4Var.c;
        int i8 = rj0Var2.b;
        int i9 = rj0Var2.a;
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
                if (rj0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!zi4.r(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (zi4Var.w(i12, i16, iArr)) {
                        if (zi4Var.a) {
                            z2 = zi4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                xi4 xi4Var4 = null;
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
                                    xi4 xi4Var5 = (xi4) obj;
                                    int i20 = size;
                                    if (xi4Var5.d >= 2) {
                                        if (xi4Var4 != null) {
                                            zi4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(xi4Var4.a - xi4Var5.a) - Math.abs(xi4Var4.b - xi4Var5.b))) / 2;
                                            break;
                                        }
                                        xi4Var4 = xi4Var5;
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
            if (zi4.r(iArr) && zi4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (zi4Var.a) {
                    z2 = zi4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw vp7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((xi4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, zi4.e);
        xi4[] xi4VarArr = new xi4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            xi4 xi4Var6 = (xi4) arrayList2.get(i22);
            float f6 = xi4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                xi4 xi4Var7 = (xi4) arrayList2.get(i24);
                double K = zi4.K(xi4Var6, xi4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    xi4 xi4Var8 = (xi4) arrayList2.get(i25);
                    if (xi4Var8.c <= 1.4f * f6) {
                        double K2 = zi4.K(xi4Var7, xi4Var8);
                        double K3 = zi4.K(xi4Var6, xi4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    xi4VarArr[0] = xi4Var6;
                                    xi4VarArr[1] = xi4Var7;
                                    xi4VarArr[2] = xi4Var8;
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
            throw vp7.a();
        }
        float a = bi9.a(xi4VarArr[0], xi4VarArr[1]);
        float a2 = bi9.a(xi4VarArr[1], xi4VarArr[2]);
        float a3 = bi9.a(xi4VarArr[0], xi4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            xi4Var = xi4VarArr[0];
            xi4Var2 = xi4VarArr[1];
            xi4Var3 = xi4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            xi4Var = xi4VarArr[2];
            xi4Var2 = xi4VarArr[0];
            xi4Var3 = xi4VarArr[1];
        } else {
            xi4Var = xi4VarArr[1];
            xi4Var2 = xi4VarArr[0];
            xi4Var3 = xi4VarArr[2];
        }
        float f7 = xi4Var.a;
        float f8 = xi4Var.b;
        if (uv6.B(xi4Var2.a, f7, xi4Var3.b - f8, (xi4Var2.b - f8) * (xi4Var3.a - f7)) < 0.0f) {
            xi4 xi4Var9 = xi4Var3;
            xi4Var3 = xi4Var2;
            xi4Var2 = xi4Var9;
        }
        xi4VarArr[0] = xi4Var2;
        xi4VarArr[1] = xi4Var;
        xi4VarArr[2] = xi4Var3;
        float z3 = o15Var.z(xi4Var, xi4Var3);
        float f9 = xi4Var.a;
        float f10 = xi4Var3.b;
        float f11 = xi4Var3.a;
        float z4 = o15Var.z(xi4Var, xi4Var2);
        float f12 = xi4Var2.b;
        float f13 = xi4Var2.a;
        float f14 = (z4 + z3) / 2.0f;
        if (f14 < 1.0f) {
            throw vp7.a();
        }
        float a4 = bi9.a(xi4Var, xi4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = bi9.a(xi4Var, xi4Var2) / f14;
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
        int[] iArr2 = whc.e;
        if (i30 % 4 != 1) {
            throw op4.a();
        }
        try {
            whc c3 = whc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) se4.A(f15, f9, f17, f9);
                int A2 = (int) se4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        ljVar = o15Var.C(f14, i32, A, A2);
                        break;
                    } catch (vp7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            ljVar = null;
            float f18 = i30 - 3.5f;
            if (ljVar != null) {
                f3 = ljVar.a;
                f4 = ljVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = xi4Var.a;
            float f21 = xi4Var.b;
            float f22 = xi4Var3.a;
            float f23 = xi4Var3.b;
            float f24 = xi4Var2.a;
            float f25 = xi4Var2.b;
            ha8 a6 = ha8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            lj ljVar2 = ljVar;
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
            ha8 a7 = ha8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw vp7.a();
            }
            rj0 rj0Var3 = new rj0(i30, i30);
            int i33 = i30 << 1;
            xi4 xi4Var10 = xi4Var;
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
                xi4 xi4Var11 = xi4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    xi4 xi4Var12 = xi4Var3;
                    float i42 = ls2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    xi4Var3 = xi4Var12;
                }
                xi4 xi4Var13 = xi4Var3;
                int i43 = rj0Var2.b;
                float f68 = f63;
                int i44 = 0;
                boolean z5 = true;
                while (i44 < i38 && z5) {
                    int i45 = (int) fArr[i44];
                    int i46 = i44 + 1;
                    int i47 = i38;
                    int i48 = (int) fArr[i46];
                    int i49 = i44;
                    if (i45 < -1 || i45 > i9 || i48 < -1 || i48 > i43) {
                        throw vp7.a();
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
                            z5 = z;
                            i44 = i49 + 2;
                            i38 = i47;
                        }
                        z5 = true;
                        i44 = i49 + 2;
                        i38 = i47;
                    }
                    z = true;
                    if (i48 != -1) {
                    }
                    z5 = true;
                    i44 = i49 + 2;
                    i38 = i47;
                }
                int i50 = i33 - 2;
                boolean z6 = true;
                while (i50 >= 0 && z6) {
                    int i51 = (int) fArr[i50];
                    int i52 = i50 + 1;
                    int i53 = i50;
                    int i54 = (int) fArr[i52];
                    if (i51 < -1 || i51 > i9 || i54 < -1 || i54 > i43) {
                        throw vp7.a();
                    }
                    if (i51 == -1) {
                        fArr[i53] = 0.0f;
                    } else if (i51 == i9) {
                        fArr[i53] = i9 - 1;
                    } else {
                        z6 = false;
                        if (i54 != -1) {
                            fArr[i52] = 0.0f;
                        } else if (i54 == i43) {
                            fArr[i52] = i43 - 1;
                        } else {
                            i50 = i53 - 2;
                        }
                        z6 = true;
                        i50 = i53 - 2;
                    }
                    z6 = true;
                    if (i54 != -1) {
                    }
                    z6 = true;
                    i50 = i53 - 2;
                }
                for (int i55 = 0; i55 < i33; i55 += 2) {
                    try {
                        if (rj0Var2.b((int) fArr[i55], (int) fArr[i55 + 1])) {
                            rj0Var3.c(i55 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw vp7.a();
                    }
                }
                i34++;
                i30 = i35;
                xi4Var2 = xi4Var11;
                f63 = f68;
                xi4Var3 = xi4Var13;
            }
            xi4 xi4Var14 = xi4Var2;
            xi4 xi4Var15 = xi4Var3;
            if (ljVar2 == null) {
                b = 3;
                bi9VarArr = new bi9[]{xi4Var14, xi4Var10, xi4Var15};
            } else {
                b = 3;
                bi9VarArr = new bi9[]{xi4Var14, xi4Var10, xi4Var15, ljVar2};
            }
            bi9[] bi9VarArr2 = bi9VarArr;
            zi4 zi4Var2 = new zi4(rj0Var3, b);
            try {
                ha3Var = pddVar.w(zi4Var2);
            } catch (eh2 e) {
                eh2Var = e;
                e = null;
                try {
                    zi4Var2.E();
                    zi4Var2.c = null;
                    zi4Var2.d = null;
                    zi4Var2.a = true;
                    zi4Var2.D();
                    zi4Var2.B();
                    rj0Var = (rj0) zi4Var2.b;
                    i = 0;
                    while (i < rj0Var.a) {
                        int i56 = i + 1;
                        for (int i57 = i56; i57 < rj0Var.b; i57++) {
                            if (rj0Var.b(i, i57) != rj0Var.b(i57, i)) {
                                rj0Var.a(i57, i);
                                rj0Var.a(i, i57);
                            }
                        }
                        i = i56;
                    }
                    ha3 w = pddVar.w(zi4Var2);
                    w.e = new o8f((byte) 24);
                    ha3Var = w;
                    i2 = ha3Var.f;
                    o8fVar = ha3Var.e;
                    if (o8fVar != null) {
                    }
                    cn3Var = new cn3(ha3Var.a, bi9VarArr2);
                    arrayList = ha3Var.b;
                    if (arrayList != null) {
                    }
                    str = ha3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        cn3Var.D(ai9.d, Integer.valueOf(i3));
                        cn3Var.D(ai9.e, Integer.valueOf(i2));
                    }
                    cn3Var.D(ai9.c, ha3Var.d);
                    cn3Var.D(ai9.f, "]Q" + ((int) ha3Var.h));
                    return cn3Var;
                } catch (eh2 | op4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw eh2Var;
                }
            } catch (op4 e2) {
                e = e2;
                eh2Var = null;
                zi4Var2.E();
                zi4Var2.c = null;
                zi4Var2.d = null;
                zi4Var2.a = true;
                zi4Var2.D();
                zi4Var2.B();
                rj0Var = (rj0) zi4Var2.b;
                i = 0;
                while (i < rj0Var.a) {
                }
                ha3 w2 = pddVar.w(zi4Var2);
                w2.e = new o8f((byte) 24);
                ha3Var = w2;
                i2 = ha3Var.f;
                o8fVar = ha3Var.e;
                if (o8fVar != null) {
                }
                cn3Var = new cn3(ha3Var.a, bi9VarArr2);
                arrayList = ha3Var.b;
                if (arrayList != null) {
                }
                str = ha3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                cn3Var.D(ai9.c, ha3Var.d);
                cn3Var.D(ai9.f, "]Q" + ((int) ha3Var.h));
                return cn3Var;
            }
            i2 = ha3Var.f;
            o8fVar = ha3Var.e;
            if (o8fVar != null) {
                o8fVar.getClass();
                if (bi9VarArr2.length >= 3) {
                    bi9 bi9Var = bi9VarArr2[0];
                    bi9VarArr2[0] = bi9VarArr2[2];
                    bi9VarArr2[2] = bi9Var;
                }
            }
            cn3Var = new cn3(ha3Var.a, bi9VarArr2);
            arrayList = ha3Var.b;
            if (arrayList != null) {
                cn3Var.D(ai9.a, arrayList);
            }
            str = ha3Var.c;
            if (str != null) {
                cn3Var.D(ai9.b, str);
            }
            if (i2 >= 0 && (i3 = ha3Var.g) >= 0) {
                cn3Var.D(ai9.d, Integer.valueOf(i3));
                cn3Var.D(ai9.e, Integer.valueOf(i2));
            }
            cn3Var.D(ai9.c, ha3Var.d);
            cn3Var.D(ai9.f, "]Q" + ((int) ha3Var.h));
            return cn3Var;
        } catch (IllegalArgumentException unused4) {
            throw op4.a();
        }
    }

    @Override // hc1
    public final void M(t44 t44Var) {
        ((pf8) this.b).s0(t44Var);
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        z87 z87Var = (z87) this.b;
        os5 I0 = hl.I0(a7dVar, false);
        z87Var.d = I0;
        z87Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        z87Var.F.requestLayout();
        return a7d.b;
    }

    public final void P() {
        ((lq4) this.b).d.R();
    }

    public final void Q(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.M0(true, false);
        pVar.I0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            jj.t0(xd6.M0(2131747123, null), pVar);
        } else {
            jj.t0(exc.getMessage(), pVar);
        }
    }

    @Override // sy9
    public final boolean T0(int i, View view) {
        return false;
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
    
        xjd.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.d(r6, 10, r9, false);
        r6 = new yn5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fi7 U(ob3 ob3Var, wn5 wn5Var, int i) {
        int i2;
        long j = ob3Var.c;
        i18 i18Var = (i18) this.b;
        int i3 = 0;
        fi7 fi7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = i18Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    ob3Var.d(i18Var.a, i6 - i7, i7, false);
                    i18Var.N(i5);
                    i18Var.M(i6);
                    if (i18Var.a() < 3) {
                        d85.i("position=", i18Var.b, ", limit=", i18Var.c);
                        return null;
                    }
                    int D = i18Var.D();
                    i18Var.b -= 3;
                    if (D != 4801587) {
                        if (ekd.a(i18Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        i18Var.O(3);
                        int A = i18Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        i18Var.c(20);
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
        ob3Var.f = 0;
        ob3Var.a(i3, false);
        return fi7Var;
    }

    public final void W(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    public final void Y() {
        eb9 eb9Var = (eb9) this.b;
        eb9Var.getClass();
        try {
            npd npdVar = (npd) eb9Var.b;
            Parcel R = npdVar.R();
            int i = ypd.a;
            R.writeInt(0);
            npdVar.V(R, 2);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void Z() {
        eb9 eb9Var = (eb9) this.b;
        eb9Var.getClass();
        try {
            npd npdVar = (npd) eb9Var.b;
            Parcel R = npdVar.R();
            int i = ypd.a;
            R.writeInt(0);
            npdVar.V(R, 3);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override // smc
    public final void a(float f) {
        switch (this.a) {
            case 6:
                break;
            default:
                yc8 yc8Var = (yc8) this.b;
                xc8[] xc8VarArr = yc8Var.n;
                if (f != 1.0f || xc8VarArr[1].getVisibility() == 0) {
                    if (yc8Var.w) {
                        xc8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        xc8VarArr[1].setTranslationX(xc8VarArr[0].getMeasuredWidth() - (f * xc8VarArr[0].getMeasuredWidth()));
                    } else {
                        xc8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        xc8VarArr[1].setTranslationX((f * xc8VarArr[0].getMeasuredWidth()) - xc8VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        xc8 xc8Var = xc8VarArr[0];
                        xc8VarArr[0] = xc8VarArr[1];
                        xc8VarArr[1] = xc8Var;
                        xc8Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    public final void a0() {
        eb9 eb9Var = (eb9) this.b;
        eb9Var.getClass();
        try {
            npd npdVar = (npd) eb9Var.b;
            Parcel R = npdVar.R();
            int i = ypd.a;
            R.writeInt(0);
            npdVar.V(R, 1);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    @Override // smc
    public final boolean b() {
        return true;
    }

    public final void b0(sk5 sk5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((f3d) this.b).c) {
        }
        throw new ww7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), sk5Var);
    }

    @Override // smc
    public final void c(int i, boolean z) {
        switch (this.a) {
            case 6:
                qz4 qz4Var = (qz4) this.b;
                if (qz4Var.l2 != i) {
                    qz4Var.l2 = i;
                    qz4Var.d2.g();
                    qz4Var.T1.O(true);
                    break;
                }
                break;
            default:
                yc8 yc8Var = (yc8) this.b;
                xc8[] xc8VarArr = yc8Var.n;
                if (xc8VarArr[0].b != i) {
                    yc8Var.e = i == yc8Var.h.getFirstTabId();
                    xc8 xc8Var = xc8VarArr[1];
                    xc8Var.b = i;
                    xc8Var.setVisibility(0);
                    yc8Var.n0(true);
                    yc8Var.w = z;
                    r7 r7Var = yc8Var.c;
                    if (i != 0) {
                        r7Var.setSearchFieldHint(xd6.M0(2131745484, null));
                        break;
                    } else {
                        r7Var.setSearchFieldHint(xd6.M0(2131745481, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // z60
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override // oc8
    public final boolean f() {
        return true;
    }

    @Override // ia9
    public final void g() {
        ((ci4) this.b).j0.finish();
    }

    @Override // j09
    public final Object get() {
        return this.b;
    }

    @Override // ia9
    public final boolean h(float f, float f2, int i, View view) {
        ci4 ci4Var = (ci4) this.b;
        if (view instanceof sia) {
            ci4Var.f(((sia) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof via) {
            ci4Var.f(((via) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof oia) {
            ci4Var.f(((oia) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof gx2) {
            ci4Var.f(((gx2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof ag3) {
            if (!ci4Var.p0.u()) {
                ag3 ag3Var = (ag3) view;
                if (ag3Var.b0(f)) {
                    ci4Var.j0.V(ag3Var);
                    return true;
                }
            }
            ci4Var.f(((ag3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // ia9
    public final void i(float f) {
        ((ci4) this.b).j0.r(f);
    }

    @Override // pic
    public final void invalidate() {
        ((zm4) this.b).o.invalidate();
    }

    @Override // hc1
    public final void j(boolean z) {
        pf8 pf8Var = (pf8) this.b;
        PhotoViewer photoViewer = pf8Var.j2;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar != null) {
            if (z) {
                if (jjcVar.c0()) {
                    pf8Var.i2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (pf8Var.i2) {
                pf8Var.i2 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    @Override // oc8
    public final void k() {
        bb8 bb8Var = (bb8) this.b;
        int size = bb8Var.b.size();
        tb tbVar = bb8Var.T;
        if (size != 0) {
            tbVar.invalidate();
            bb8Var.a0(true);
        } else {
            tbVar.setPivotX(0.0f);
            bb8Var.T.setPivotY(0.0f);
            bb8Var.a0(false);
        }
    }

    @Override // oc8
    public final void l(Editable editable) {
        bb8 bb8Var = (bb8) this.b;
        vu3 vu3Var = bb8Var.P;
        bb8Var.a = editable;
        vu3Var.setText(editable);
    }

    @Override // hc1
    public final FrameLayout m() {
        return ((pf8) this.b).j2.f0;
    }

    @Override // hc1
    public final trb n() {
        return ((pf8) this.b).G1;
    }

    @Override // de9
    public final void o() {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                of8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new gi4((Object) of8Var, (byte) 25)).setInterpolator(v43.h);
                break;
        }
    }

    @Override // sl5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((rf6) this.b).m(location);
    }

    @Override // hjc
    public final void onStateChanged(boolean z, int i) {
        zp8 zp8Var = (zp8) this.b;
        yp8 yp8Var = zp8Var.M;
        hl.r(yp8Var);
        jjc jjcVar = zp8Var.E;
        if (jjcVar == null || !jjcVar.c0()) {
            return;
        }
        hl.d3(yp8Var);
    }

    @Override // hjc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // hjc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((zp8) this.b).h();
    }

    @Override // hc1
    public final nc1 q() {
        return ((pf8) this.b).c0();
    }

    @Override // de9
    public final void r() {
        switch (this.a) {
            case 17:
                break;
            default:
                tb tbVar = ((ueb) this.b).F0;
                if (tbVar != null) {
                    tbVar.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // oc8
    public final void s(int i, boolean z, boolean z2) {
        bb8 bb8Var = (bb8) this.b;
        bb8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        bb8Var.Z(bb8Var.b, bb8Var.c, z2, i);
    }

    @Override // de9
    public final void t() {
        switch (this.a) {
            case 17:
                break;
            default:
                ueb uebVar = (ueb) this.b;
                if (!uebVar.S0) {
                    uebVar.a1.b(1);
                    uebVar.s((w01) w01.a.get(0));
                    break;
                } else {
                    uebVar.S0 = false;
                    break;
                }
        }
    }

    @Override // de9
    public final boolean u() {
        switch (this.a) {
            case 17:
                return true;
            default:
                ueb uebVar = (ueb) this.b;
                boolean z = uebVar.z0 == null;
                if (!z) {
                    uebVar.C0(null, true);
                }
                return z;
        }
    }

    @Override // hc1
    public final nc1 v() {
        v06 v06Var = ((pf8) this.b).P0;
        for (int i = 0; i < v06Var.getChildCount(); i++) {
            if (v06Var.getChildAt(i) instanceof nc1) {
                return (nc1) v06Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // hc1
    public final long w() {
        return ((pf8) this.b).getCaptionsVideoPosition();
    }

    @Override // de9
    public final void x() {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                of8Var.b.a.g();
                of8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = of8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                break;
            default:
                ueb uebVar = (ueb) this.b;
                uebVar.t0.a.g();
                uebVar.T0.setViewHidden(false);
                break;
        }
    }

    @Override // hc1
    public final FrameLayout y() {
        return (pf8) this.b;
    }

    @Override // smc
    public final boolean z(int i) {
        return false;
    }

    @Override // hjc
    public final void onRenderedFirstFrame() {
    }

    private final void N() {
    }

    private final void R() {
    }

    private final void X() {
    }

    @Override // smc
    public final void V() {
    }

    @Override // smc
    public final void d() {
    }

    @Override // sy9
    public final void e() {
    }

    @Override // oc8
    public final void p() {
    }

    private final void S(float f) {
    }

    @Override // smc
    public final void J(ArrayList arrayList) {
    }

    @Override // hjc
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override // hjc
    public final void onSeekFinished(uj ujVar) {
    }

    @Override // hjc
    public final void onSeekStarted(uj ujVar) {
    }

    @Override // hjc
    public final void onError(jjc jjcVar, Exception exc) {
    }

    public /* synthetic */ h44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ h44(byte b, boolean z) {
        this.a = b;
    }

    @Override // hjc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
