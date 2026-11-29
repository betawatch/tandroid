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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class a54 implements l99, shc, vlc, ll5, iz8, hd1, jl5, gd9, st7, qb8, tx9, kic, z70 {
    public final /* synthetic */ byte a;
    public Object b;

    public a54(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new n08(10);
                break;
            case 14:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 27:
                this.b = new jcd((byte) 25);
                break;
            default:
                this.b = new ts4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static a54 H(Object obj) {
        if (obj != null) {
            return new a54(obj, (byte) 11);
        }
        w3d.j("instance cannot be null");
        return null;
    }

    public static y96 I(Looper looper, Object obj, String str) {
        hze.i(obj, "Listener must not be null");
        hze.i(looper, "Looper must not be null");
        return new y96(looper, obj, str);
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

    @Override // hd1
    public final long A() {
        return ((re8) this.b).getCaptionsTrimEnd();
    }

    @Override // gd9
    public final void B() {
        switch (this.a) {
            case 17:
                ((qe8) this.b).x.setViewHidden(true);
                break;
            default:
                wdb wdbVar = (wdb) this.b;
                if (wdbVar.z0 != null) {
                    wdbVar.C0(null, true);
                }
                wdbVar.T0.setViewHidden(true);
                break;
        }
    }

    public final void C(StringBuilder sb, Iterator it) {
        ky5 ky5Var = (ky5) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ky5.c(entry.getKey()));
            sb.append("=");
            sb.append(ky5.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) ky5Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ky5.c(entry2.getKey()));
                sb.append("=");
                sb.append(ky5.c(entry2.getValue()));
            }
        }
    }

    @Override // z70
    public final void D(int i, int i2) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.e7;
        long a = profileActivity.a();
        profileActivity.getMessagesController().W4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User Y1 = profileActivity.getMessagesController().Y1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        undoView.k(a, i2, Y1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
    }

    @Override // hd1
    public final long E() {
        return ((re8) this.b).getCaptionsTrimStart();
    }

    @Override // hd1
    public final void F(md1 md1Var) {
        ((re8) this.b).a0(md1Var);
    }

    @Override // z70
    public final void G() {
        ((ProfileActivity) this.b).presentFragment(new w70());
        dismiss();
    }

    @Override // hd1
    public final void K(long j) {
        v74 v74Var;
        PhotoViewer photoViewer = ((re8) this.b).j2;
        mic micVar = photoViewer.G2;
        if (micVar == null || (v74Var = micVar.d) == null || !v74Var.c0()) {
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
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: ci2 | op4 -> 0x0653, TryCatch #1 {ci2 | op4 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wn3 L(nz6 nz6Var) {
        zi4 zi4Var;
        zi4 zi4Var2;
        zi4 zi4Var3;
        float f;
        float f2;
        lk lkVar;
        float f3;
        float f4;
        float f5;
        byte b;
        eh9[] eh9VarArr;
        ci2 ci2Var;
        rk0 rk0Var;
        int i;
        db3 db3Var;
        int i2;
        i7f i7fVar;
        wn3 wn3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        jcd jcdVar = (jcd) this.b;
        rk0 rk0Var2 = (rk0) nz6Var.c;
        if (rk0Var2 == null) {
            rk0Var2 = ((oz6) nz6Var.b).H();
            nz6Var.c = rk0Var2;
        }
        p15 p15Var = new p15(rk0Var2);
        int i7 = 0;
        bj4 bj4Var = new bj4(rk0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) bj4Var.c;
        int i8 = rk0Var2.b;
        int i9 = rk0Var2.a;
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
                if (rk0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!bj4.r(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (bj4Var.w(i12, i16, iArr)) {
                        if (bj4Var.a) {
                            z2 = bj4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                zi4 zi4Var4 = null;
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
                                    zi4 zi4Var5 = (zi4) obj;
                                    int i20 = size;
                                    if (zi4Var5.d >= 2) {
                                        if (zi4Var4 != null) {
                                            bj4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(zi4Var4.a - zi4Var5.a) - Math.abs(zi4Var4.b - zi4Var5.b))) / 2;
                                            break;
                                        }
                                        zi4Var4 = zi4Var5;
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
            if (bj4.r(iArr) && bj4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (bj4Var.a) {
                    z2 = bj4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw yo7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((zi4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, bj4.e);
        zi4[] zi4VarArr = new zi4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            zi4 zi4Var6 = (zi4) arrayList2.get(i22);
            float f6 = zi4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                zi4 zi4Var7 = (zi4) arrayList2.get(i24);
                double K = bj4.K(zi4Var6, zi4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    zi4 zi4Var8 = (zi4) arrayList2.get(i25);
                    if (zi4Var8.c <= 1.4f * f6) {
                        double K2 = bj4.K(zi4Var7, zi4Var8);
                        double K3 = bj4.K(zi4Var6, zi4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    zi4VarArr[0] = zi4Var6;
                                    zi4VarArr[1] = zi4Var7;
                                    zi4VarArr[2] = zi4Var8;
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
            throw yo7.a();
        }
        float a = eh9.a(zi4VarArr[0], zi4VarArr[1]);
        float a2 = eh9.a(zi4VarArr[1], zi4VarArr[2]);
        float a3 = eh9.a(zi4VarArr[0], zi4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            zi4Var = zi4VarArr[0];
            zi4Var2 = zi4VarArr[1];
            zi4Var3 = zi4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            zi4Var = zi4VarArr[2];
            zi4Var2 = zi4VarArr[0];
            zi4Var3 = zi4VarArr[1];
        } else {
            zi4Var = zi4VarArr[1];
            zi4Var2 = zi4VarArr[0];
            zi4Var3 = zi4VarArr[2];
        }
        float f7 = zi4Var.a;
        float f8 = zi4Var.b;
        if (ow6.B(zi4Var2.a, f7, zi4Var3.b - f8, (zi4Var2.b - f8) * (zi4Var3.a - f7)) < 0.0f) {
            zi4 zi4Var9 = zi4Var3;
            zi4Var3 = zi4Var2;
            zi4Var2 = zi4Var9;
        }
        zi4VarArr[0] = zi4Var2;
        zi4VarArr[1] = zi4Var;
        zi4VarArr[2] = zi4Var3;
        float z3 = p15Var.z(zi4Var, zi4Var3);
        float f9 = zi4Var.a;
        float f10 = zi4Var3.b;
        float f11 = zi4Var3.a;
        float z4 = p15Var.z(zi4Var, zi4Var2);
        float f12 = zi4Var2.b;
        float f13 = zi4Var2.a;
        float f14 = (z4 + z3) / 2.0f;
        if (f14 < 1.0f) {
            throw yo7.a();
        }
        float a4 = eh9.a(zi4Var, zi4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = eh9.a(zi4Var, zi4Var2) / f14;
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
        int[] iArr2 = zgc.e;
        if (i30 % 4 != 1) {
            throw op4.a();
        }
        try {
            zgc c3 = zgc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) te4.A(f15, f9, f17, f9);
                int A2 = (int) te4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        lkVar = p15Var.C(f14, i32, A, A2);
                        break;
                    } catch (yo7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            lkVar = null;
            float f18 = i30 - 3.5f;
            if (lkVar != null) {
                f3 = lkVar.a;
                f4 = lkVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = zi4Var.a;
            float f21 = zi4Var.b;
            float f22 = zi4Var3.a;
            float f23 = zi4Var3.b;
            float f24 = zi4Var2.a;
            float f25 = zi4Var2.b;
            l98 a6 = l98.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            lk lkVar2 = lkVar;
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
            l98 a7 = l98.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw yo7.a();
            }
            rk0 rk0Var3 = new rk0(i30, i30);
            int i33 = i30 << 1;
            zi4 zi4Var10 = zi4Var;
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
                zi4 zi4Var11 = zi4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    zi4 zi4Var12 = zi4Var3;
                    float i42 = ht2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    zi4Var3 = zi4Var12;
                }
                zi4 zi4Var13 = zi4Var3;
                int i43 = rk0Var2.b;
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
                        throw yo7.a();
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
                        throw yo7.a();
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
                        if (rk0Var2.b((int) fArr[i55], (int) fArr[i55 + 1])) {
                            rk0Var3.c(i55 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw yo7.a();
                    }
                }
                i34++;
                i30 = i35;
                zi4Var2 = zi4Var11;
                f63 = f68;
                zi4Var3 = zi4Var13;
            }
            zi4 zi4Var14 = zi4Var2;
            zi4 zi4Var15 = zi4Var3;
            if (lkVar2 == null) {
                b = 3;
                eh9VarArr = new eh9[]{zi4Var14, zi4Var10, zi4Var15};
            } else {
                b = 3;
                eh9VarArr = new eh9[]{zi4Var14, zi4Var10, zi4Var15, lkVar2};
            }
            eh9[] eh9VarArr2 = eh9VarArr;
            bj4 bj4Var2 = new bj4(rk0Var3, b);
            try {
                db3Var = jcdVar.w(bj4Var2);
            } catch (ci2 e) {
                ci2Var = e;
                e = null;
                try {
                    bj4Var2.E();
                    bj4Var2.c = null;
                    bj4Var2.d = null;
                    bj4Var2.a = true;
                    bj4Var2.D();
                    bj4Var2.C();
                    rk0Var = (rk0) bj4Var2.b;
                    i = 0;
                    while (i < rk0Var.a) {
                        int i56 = i + 1;
                        for (int i57 = i56; i57 < rk0Var.b; i57++) {
                            if (rk0Var.b(i, i57) != rk0Var.b(i57, i)) {
                                rk0Var.a(i57, i);
                                rk0Var.a(i, i57);
                            }
                        }
                        i = i56;
                    }
                    db3 w = jcdVar.w(bj4Var2);
                    w.e = new i7f((byte) 24);
                    db3Var = w;
                    i2 = db3Var.f;
                    i7fVar = db3Var.e;
                    if (i7fVar != null) {
                    }
                    wn3Var = new wn3(db3Var.a, eh9VarArr2);
                    arrayList = db3Var.b;
                    if (arrayList != null) {
                    }
                    str = db3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        wn3Var.D(dh9.d, Integer.valueOf(i3));
                        wn3Var.D(dh9.e, Integer.valueOf(i2));
                    }
                    wn3Var.D(dh9.c, db3Var.d);
                    wn3Var.D(dh9.f, "]Q" + ((int) db3Var.h));
                    return wn3Var;
                } catch (ci2 | op4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ci2Var;
                }
            } catch (op4 e2) {
                e = e2;
                ci2Var = null;
                bj4Var2.E();
                bj4Var2.c = null;
                bj4Var2.d = null;
                bj4Var2.a = true;
                bj4Var2.D();
                bj4Var2.C();
                rk0Var = (rk0) bj4Var2.b;
                i = 0;
                while (i < rk0Var.a) {
                }
                db3 w2 = jcdVar.w(bj4Var2);
                w2.e = new i7f((byte) 24);
                db3Var = w2;
                i2 = db3Var.f;
                i7fVar = db3Var.e;
                if (i7fVar != null) {
                }
                wn3Var = new wn3(db3Var.a, eh9VarArr2);
                arrayList = db3Var.b;
                if (arrayList != null) {
                }
                str = db3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                wn3Var.D(dh9.c, db3Var.d);
                wn3Var.D(dh9.f, "]Q" + ((int) db3Var.h));
                return wn3Var;
            }
            i2 = db3Var.f;
            i7fVar = db3Var.e;
            if (i7fVar != null) {
                i7fVar.getClass();
                if (eh9VarArr2.length >= 3) {
                    eh9 eh9Var = eh9VarArr2[0];
                    eh9VarArr2[0] = eh9VarArr2[2];
                    eh9VarArr2[2] = eh9Var;
                }
            }
            wn3Var = new wn3(db3Var.a, eh9VarArr2);
            arrayList = db3Var.b;
            if (arrayList != null) {
                wn3Var.D(dh9.a, arrayList);
            }
            str = db3Var.c;
            if (str != null) {
                wn3Var.D(dh9.b, str);
            }
            if (i2 >= 0 && (i3 = db3Var.g) >= 0) {
                wn3Var.D(dh9.d, Integer.valueOf(i3));
                wn3Var.D(dh9.e, Integer.valueOf(i2));
            }
            wn3Var.D(dh9.c, db3Var.d);
            wn3Var.D(dh9.f, "]Q" + ((int) db3Var.h));
            return wn3Var;
        } catch (IllegalArgumentException unused4) {
            throw op4.a();
        }
    }

    @Override // hd1
    public final void M(m54 m54Var) {
        ((re8) this.b).s0(m54Var);
    }

    public final void O() {
        ((lq4) this.b).d.R();
    }

    public final void P(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.N0(true, false);
        pVar.J0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            jk.t0(nd6.M0(2131747099, null), pVar);
        } else {
            jk.t0(exc.getMessage(), pVar);
        }
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        r87 r87Var = (r87) this.b;
        gs5 H0 = hm.H0(t5dVar, false);
        r87Var.d = H0;
        r87Var.G.setPadding(H0.a, H0.b, H0.c, H0.d);
        r87Var.F.requestLayout();
        return t5d.b;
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
    
        rid.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.d(r6, 10, r9, false);
        r6 = new pn5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yh7 U(kc3 kc3Var, nn5 nn5Var, int i) {
        int i2;
        long j = kc3Var.c;
        n08 n08Var = (n08) this.b;
        int i3 = 0;
        yh7 yh7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = n08Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    kc3Var.d(n08Var.a, i6 - i7, i7, false);
                    n08Var.N(i5);
                    n08Var.M(i6);
                    if (n08Var.a() < 3) {
                        qj4.l("position=", n08Var.b, ", limit=", n08Var.c);
                        return null;
                    }
                    int D = n08Var.D();
                    n08Var.b -= 3;
                    if (D != 4801587) {
                        if (yid.a(n08Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        n08Var.O(3);
                        int A = n08Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        n08Var.c(20);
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
        kc3Var.f = 0;
        kc3Var.a(i3, false);
        return yh7Var;
    }

    @Override // tx9
    public final boolean V0(int i, View view) {
        return false;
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
        ha9 ha9Var = (ha9) this.b;
        ha9Var.getClass();
        try {
            hod hodVar = (hod) ha9Var.b;
            Parcel R = hodVar.R();
            int i = sod.a;
            R.writeInt(0);
            hodVar.V(R, 2);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void Z() {
        ha9 ha9Var = (ha9) this.b;
        ha9Var.getClass();
        try {
            hod hodVar = (hod) ha9Var.b;
            Parcel R = hodVar.R();
            int i = sod.a;
            R.writeInt(0);
            hodVar.V(R, 3);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override // vlc, tx9
    public final void a(float f) {
        switch (this.a) {
            case 6:
                break;
            default:
                ac8 ac8Var = (ac8) this.b;
                zb8[] zb8VarArr = ac8Var.n;
                if (f != 1.0f || zb8VarArr[1].getVisibility() == 0) {
                    if (ac8Var.w) {
                        zb8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        zb8VarArr[1].setTranslationX(zb8VarArr[0].getMeasuredWidth() - (f * zb8VarArr[0].getMeasuredWidth()));
                    } else {
                        zb8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        zb8VarArr[1].setTranslationX((f * zb8VarArr[0].getMeasuredWidth()) - zb8VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        zb8 zb8Var = zb8VarArr[0];
                        zb8VarArr[0] = zb8VarArr[1];
                        zb8VarArr[1] = zb8Var;
                        zb8Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    public final void a0() {
        ha9 ha9Var = (ha9) this.b;
        ha9Var.getClass();
        try {
            hod hodVar = (hod) ha9Var.b;
            Parcel R = hodVar.R();
            int i = sod.a;
            R.writeInt(0);
            hodVar.V(R, 1);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    @Override // vlc
    public final boolean b() {
        return true;
    }

    public final void b0(jk5 jk5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((y1d) this.b).c) {
        }
        throw new yv7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), jk5Var);
    }

    @Override // vlc, tx9
    public final void c(int i, boolean z) {
        switch (this.a) {
            case 6:
                rz4 rz4Var = (rz4) this.b;
                if (rz4Var.l2 != i) {
                    rz4Var.l2 = i;
                    rz4Var.d2.g();
                    rz4Var.T1.O(true);
                    break;
                }
                break;
            default:
                ac8 ac8Var = (ac8) this.b;
                zb8[] zb8VarArr = ac8Var.n;
                if (zb8VarArr[0].b != i) {
                    ac8Var.e = i == ac8Var.h.getFirstTabId();
                    zb8 zb8Var = zb8VarArr[1];
                    zb8Var.b = i;
                    zb8Var.setVisibility(0);
                    ac8Var.o0(true);
                    ac8Var.w = z;
                    r7 r7Var = ac8Var.c;
                    if (i != 0) {
                        r7Var.setSearchFieldHint(nd6.M0(2131745460, null));
                        break;
                    } else {
                        r7Var.setSearchFieldHint(nd6.M0(2131745457, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // z70
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override // qb8
    public final boolean f() {
        return true;
    }

    @Override // l99
    public final void g() {
        ((fi4) this.b).j0.finish();
    }

    @Override // jz8
    public final Object get() {
        return this.b;
    }

    @Override // l99
    public final boolean h(float f, float f2, int i, View view) {
        fi4 fi4Var = (fi4) this.b;
        if (view instanceof tha) {
            fi4Var.f(((tha) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof wha) {
            fi4Var.f(((wha) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof pha) {
            fi4Var.f(((pha) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof by2) {
            fi4Var.f(((by2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof xg3) {
            if (!fi4Var.p0.u()) {
                xg3 xg3Var = (xg3) view;
                if (xg3Var.b0(f)) {
                    fi4Var.j0.V(xg3Var);
                    return true;
                }
            }
            fi4Var.f(((xg3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // l99
    public final void i(float f) {
        ((fi4) this.b).j0.r(f);
    }

    @Override // shc
    public final void invalidate() {
        ((an4) this.b).o.invalidate();
    }

    @Override // hd1
    public final void j(boolean z) {
        re8 re8Var = (re8) this.b;
        PhotoViewer photoViewer = re8Var.j2;
        mic micVar = photoViewer.G2;
        if (micVar != null) {
            if (z) {
                if (micVar.c0()) {
                    re8Var.i2 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (re8Var.i2) {
                re8Var.i2 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    @Override // qb8
    public final void k() {
        fa8 fa8Var = (fa8) this.b;
        int size = fa8Var.b.size();
        tb tbVar = fa8Var.T;
        if (size != 0) {
            tbVar.invalidate();
            fa8Var.b0(true);
        } else {
            tbVar.setPivotX(0.0f);
            fa8Var.T.setPivotY(0.0f);
            fa8Var.b0(false);
        }
    }

    @Override // qb8
    public final void l(Editable editable) {
        fa8 fa8Var = (fa8) this.b;
        qv3 qv3Var = fa8Var.P;
        fa8Var.a = editable;
        qv3Var.setText(editable);
    }

    @Override // hd1
    public final FrameLayout m() {
        return ((re8) this.b).j2.f0;
    }

    @Override // hd1
    public final wqb n() {
        return ((re8) this.b).G1;
    }

    @Override // gd9
    public final void o() {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                qe8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ah4(qe8Var, (byte) 26)).setInterpolator(r53.h);
                break;
        }
    }

    @Override // jl5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((hf6) this.b).m(location);
    }

    @Override // kic
    public final void onStateChanged(boolean z, int i) {
        ap8 ap8Var = (ap8) this.b;
        zo8 zo8Var = ap8Var.M;
        hm.r(zo8Var);
        mic micVar = ap8Var.E;
        if (micVar == null || !micVar.c0()) {
            return;
        }
        hm.c3(zo8Var);
    }

    @Override // kic
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // kic
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((ap8) this.b).h();
    }

    @Override // hd1
    public final md1 q() {
        return ((re8) this.b).c0();
    }

    @Override // gd9
    public final void r() {
        switch (this.a) {
            case 17:
                break;
            default:
                tb tbVar = ((wdb) this.b).F0;
                if (tbVar != null) {
                    tbVar.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // qb8
    public final void s(int i, boolean z, boolean z2) {
        fa8 fa8Var = (fa8) this.b;
        fa8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        fa8Var.a0(fa8Var.b, fa8Var.c, z2, i);
    }

    @Override // gd9
    public final void t() {
        switch (this.a) {
            case 17:
                break;
            default:
                wdb wdbVar = (wdb) this.b;
                if (!wdbVar.S0) {
                    wdbVar.a1.b(1);
                    wdbVar.s((v11) v11.a.get(0));
                    break;
                } else {
                    wdbVar.S0 = false;
                    break;
                }
        }
    }

    @Override // gd9
    public final boolean u() {
        switch (this.a) {
            case 17:
                return true;
            default:
                wdb wdbVar = (wdb) this.b;
                boolean z = wdbVar.z0 == null;
                if (!z) {
                    wdbVar.C0(null, true);
                }
                return z;
        }
    }

    @Override // hd1
    public final md1 v() {
        n06 n06Var = ((re8) this.b).P0;
        for (int i = 0; i < n06Var.getChildCount(); i++) {
            if (n06Var.getChildAt(i) instanceof md1) {
                return (md1) n06Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // hd1
    public final long w() {
        return ((re8) this.b).getCaptionsVideoPosition();
    }

    @Override // gd9
    public final void x() {
        switch (this.a) {
            case 17:
                qe8 qe8Var = (qe8) this.b;
                qe8Var.b.a.a();
                qe8Var.x.setViewHidden(false);
                PhotoViewer photoViewer = qe8Var.L;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.g2(true, true);
                break;
            default:
                wdb wdbVar = (wdb) this.b;
                wdbVar.t0.a.a();
                wdbVar.T0.setViewHidden(false);
                break;
        }
    }

    @Override // hd1
    public final FrameLayout y() {
        return (re8) this.b;
    }

    @Override // vlc
    public final boolean z(int i) {
        return false;
    }

    @Override // kic
    public final void onRenderedFirstFrame() {
    }

    private final void N() {
    }

    private final void Q() {
    }

    private final void X() {
    }

    @Override // vlc
    public final void V() {
    }

    @Override // vlc
    public final void d() {
    }

    @Override // tx9
    public final void e() {
    }

    @Override // qb8
    public final void p() {
    }

    private final void S(float f) {
    }

    @Override // vlc
    public final void J(ArrayList arrayList) {
    }

    @Override // kic
    public final void onRenderedFirstFrame(uk ukVar) {
    }

    @Override // kic
    public final void onSeekFinished(uk ukVar) {
    }

    @Override // kic
    public final void onSeekStarted(uk ukVar) {
    }

    @Override // kic
    public final void onError(mic micVar, Exception exc) {
    }

    public /* synthetic */ a54(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ a54(byte b, boolean z) {
        this.a = b;
    }

    @Override // kic
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
