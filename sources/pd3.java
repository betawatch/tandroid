// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pd3 implements bq3, ssa, y59, u9, eq5, ina, lg8, z59, t58, r7a, ml2, nqc, a13, nj9, xh8, y3a, vz7 {
    public static pd3 c;
    public static pd3 d;
    public final /* synthetic */ byte a;
    public Object b;

    public pd3(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new HashMap();
                break;
            case 9:
                this.b = new SparseArray();
                break;
            case 12:
                break;
            default:
                this.b = new to6();
                break;
        }
    }

    public static pd3 z(boolean z) {
        if (z) {
            pd3 pd3Var = d;
            if (pd3Var != null) {
                return pd3Var;
            }
            Point point = bm.q;
            pd3 pd3Var2 = new pd3("pip_round_", point.x, point.y);
            d = pd3Var2;
            return pd3Var2;
        }
        pd3 pd3Var3 = c;
        if (pd3Var3 != null) {
            return pd3Var3;
        }
        Point point2 = bm.q;
        pd3 pd3Var4 = new pd3("pip_floating_", point2.x, point2.y);
        c = pd3Var4;
        return pd3Var4;
    }

    public final tu6 B(kx4 kx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        ey4 ey4Var = (ey4) sparseArray.get(kx4Var.a);
        if (ey4Var == null) {
            int i = kx4Var.b;
            int i2 = kx4Var.a;
            long j = kx4Var.d;
            String str = kx4Var.e;
            ey4Var = new ey4(kx4Var, new tu6(i, i2, kx4Var.f, kx4Var.g, kx4Var.h, kx4Var.i, j, kx4Var.j, str, kx4Var.c));
            sparseArray.put(i2, ey4Var);
        }
        return ey4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((to6) this.b).f(j);
    }

    public final pd3 D(jq5 jq5Var) {
        c66 c66Var = (c66) this.b;
        LatLng latLng = new LatLng(jq5Var.a, jq5Var.b);
        c66Var.getClass();
        double d2 = c66Var.b;
        double d3 = latLng.a;
        c66Var.b = Math.min(d2, d3);
        c66Var.c = Math.max(c66Var.c, d3);
        boolean isNaN = Double.isNaN(c66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            c66Var.d = d4;
            c66Var.e = d4;
            return this;
        }
        double d5 = c66Var.d;
        double d6 = c66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                c66Var.d = d4;
                return this;
            }
            c66Var.e = d4;
        }
        return this;
    }

    @Override // nj9
    public final boolean E() {
        ykb ykbVar = (ykb) this.b;
        boolean z = ykbVar.k0 == null;
        if (!z) {
            ykbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        ns6 ns6Var = (ns6) this.b;
        if (i == 136) {
            ns6Var.h(i);
            ns6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            ns6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            ns6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            ns6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (ns6Var.C) {
                return;
            }
            ns6Var.g(i);
            if (ns6Var.K == -1) {
                ns6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (ns6Var.C) {
                return;
            }
            ns6Var.g(i);
            if (ns6Var.J == -1) {
                ns6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw v68.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw v68.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            ns6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            ns6Var.h(i);
            ns6Var.B.e = j;
            return;
        }
        switch (i) {
            case rv7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    ns6Var.h(i);
                    ns6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    ns6Var.h(i);
                    ns6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    ns6Var.h(i);
                    ns6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    ns6Var.h(i);
                    ns6Var.B.f = -1;
                    return;
                } else {
                    ns6Var.h(i);
                    ns6Var.B.f = 5;
                    return;
                }
            case rv7.h2 /* 152 */:
                ns6Var.k(i).d = j == 1;
                return;
            case rv7.k2 /* 155 */:
                ns6Var.X = ns6Var.p(j);
                return;
            case rv7.o2 /* 159 */:
                ns6Var.h(i);
                ns6Var.B.Q = (int) j;
                return;
            case rv7.F2 /* 176 */:
                ns6Var.h(i);
                ns6Var.B.o = (int) j;
                return;
            case rv7.I2 /* 179 */:
                if (ns6Var.C) {
                    return;
                }
                ns6Var.g(i);
                ns6Var.H = ns6Var.p(j);
                return;
            case rv7.P2 /* 186 */:
                ns6Var.h(i);
                ns6Var.B.p = (int) j;
                return;
            case rv7.r3 /* 215 */:
                ns6Var.h(i);
                ns6Var.B.d = (int) j;
                return;
            case 231:
                ns6Var.T = ns6Var.p(j);
                return;
            case TLRPC.LAYER /* 238 */:
                ns6Var.e0 = (int) j;
                return;
            case rv7.V3 /* 247 */:
                if (ns6Var.C) {
                    return;
                }
                ns6Var.g(i);
                ns6Var.I = (int) j;
                return;
            case rv7.Z3 /* 251 */:
                ns6Var.f0 = true;
                return;
            case 16871:
                ns6Var.h(i);
                ns6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw v68.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw v68.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw v68.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw v68.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw v68.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                ns6Var.E = j + ns6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                ns6Var.h(i);
                if (i3 == 0) {
                    ns6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    ns6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    ns6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        ns6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                ns6Var.h(i);
                ns6Var.B.r = (int) j;
                return;
            case 21682:
                ns6Var.h(i);
                ns6Var.B.t = (int) j;
                return;
            case 21690:
                ns6Var.h(i);
                ns6Var.B.s = (int) j;
                return;
            case 21930:
                ns6Var.h(i);
                ns6Var.B.a0 = j == 1;
                return;
            case 21938:
                ns6Var.h(i);
                ns6Var.B.q = (int) j;
                return;
            case 21998:
                ns6Var.h(i);
                ns6Var.B.h = (int) j;
                return;
            case 22186:
                ns6Var.h(i);
                ns6Var.B.U = j;
                return;
            case 22203:
                ns6Var.h(i);
                ns6Var.B.V = j;
                return;
            case 25188:
                ns6Var.h(i);
                ns6Var.B.R = (int) j;
                return;
            case 30114:
                ns6Var.g0 = j;
                return;
            case 30321:
                ns6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    ns6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    ns6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    ns6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        ns6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                ns6Var.h(i);
                ns6Var.B.g = (int) j;
                return;
            case 2807729:
                ns6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        ns6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            ns6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                ns6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        ns6Var.h(i);
                        int g = no2.g((int) j);
                        if (g != -1) {
                            ns6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        ns6Var.h(i);
                        int f = no2.f((int) j);
                        if (f != -1) {
                            ns6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        ns6Var.h(i);
                        ns6Var.B.D = (int) j;
                        return;
                    case 21949:
                        ns6Var.h(i);
                        ns6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final kx4 G(tu6 tu6Var) {
        ey4 ey4Var = (ey4) ((SparseArray) this.b).get(tu6Var.C);
        if (ey4Var == null || ey4Var.b != tu6Var) {
            return null;
        }
        return ey4Var.a;
    }

    public final void H(zn6 zn6Var) {
        jo6 jo6Var = (jo6) this.b;
        boolean z = true;
        jo6Var.O = true;
        ko6 ko6Var = jo6Var.h0;
        ko6Var.K = false;
        ko6Var.C1(0, false);
        if (bm.O1()) {
            boolean z2 = ko6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = ko6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || ko6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || ko6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            ho6 ho6Var = jo6Var.a;
            if (ho6Var != null && "888".equals(ho6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (ko6Var.w) {
                ko6Var.r.clear();
                if (!z2) {
                    ko6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    ko6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    ko6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    ko6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!ko6Var.r.isEmpty()) {
                    SharedPreferences e1 = lj7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !ko6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !ko6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            ko6Var.getParentActivity().requestPermissions((String[]) ko6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            bg4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                    alertDialog$Builder.j(hi6.M0(2131751730, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    de deVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        deVar.U = hi6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        deVar.U = hi6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        deVar.U = hi6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = cyb.F5;
                    alertDialog$Builder.l(i2, 46, cyb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    ko6Var.h = ko6Var.showDialog(deVar);
                    jo6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        io6 io6Var = new io6((byte) 0, this, zn6Var);
        int i4 = zn6.G;
        zn6Var.h.b.a(z, z);
        bm.g3(io6Var, 400L);
    }

    public final void I(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            dk.t0(hi6.M0(2131747046, null), pVar);
        } else {
            dk.t0(exc.getMessage(), pVar);
        }
    }

    public final float J(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        pd3 pd3Var;
        int i13;
        int i14 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i15 = 2;
        int i16 = (-abs) / 2;
        int i17 = i5 < i7 ? 1 : -1;
        int i18 = i6 < i8 ? 1 : -1;
        int i19 = i7 + i17;
        int i20 = i5;
        int i21 = i6;
        int i22 = 0;
        while (true) {
            if (i20 == i19) {
                i9 = i15;
                break;
            }
            if (z) {
                i11 = i20;
                i10 = i21;
            } else {
                i10 = i20;
                i11 = i21;
            }
            boolean z2 = z;
            if (i22 == i14) {
                i12 = i14;
                i13 = abs;
                pd3Var = this;
            } else {
                i12 = 0;
                pd3Var = this;
                i13 = abs;
            }
            if (i12 == ((bl0) pd3Var.b).b(i10, i11)) {
                if (i22 == 2) {
                    return l4f.b(i20, i21, i5, i6);
                }
                i22++;
            }
            i16 += abs2;
            if (i16 > 0) {
                if (i21 == i8) {
                    i9 = 2;
                    break;
                }
                i21 += i18;
                i16 -= i13;
            }
            i20 += i17;
            abs = i13;
            z = z2;
            i14 = 1;
            i15 = 2;
        }
        if (i22 == i9) {
            return l4f.b(i19, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float K(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        bl0 bl0Var = (bl0) this.b;
        float J = J(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = bl0Var.a;
            if (i5 >= i7) {
                float f3 = ((i7 - 1) - i) / (i5 - i);
                int i8 = i7 - 1;
                f = f3;
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f4 = i2;
        int i9 = (int) (f4 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f4 / (i2 - i9);
        } else {
            int i10 = bl0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (J(i, i2, (int) (((i5 - i) * f2) + i), i6) + J) - 1.0f;
    }

    @Override // ml2
    public final boolean K0(float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        View view = null;
        aq6Var.P = null;
        int childCount = aq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = aq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || aq6Var.Q.contains(view)) ? false : true;
    }

    @Override // t58
    public final void K1(float f) {
        yk8 yk8Var = (yk8) this.b;
        qf8.e(yk8Var.q1).k(String.valueOf(e21.a.indexOf(yk8Var.x0.getCurrentBrush())), f);
        jqb jqbVar = yk8Var.l1;
        jqbVar.c = f;
        yk8Var.o0(jqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        ns6 ns6Var = (ns6) this.b;
        ns6Var.q0.getClass();
        if (i == 128) {
            ns6Var.k(i).h = null;
            ns6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            ns6Var.f0 = false;
            ns6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            ms6 ms6Var = new ms6();
            ms6Var.o = -1;
            ms6Var.p = -1;
            ms6Var.q = -1;
            ms6Var.r = -1;
            ms6Var.s = -1;
            ms6Var.t = 0;
            ms6Var.u = -1;
            ms6Var.v = 0.0f;
            ms6Var.w = 0.0f;
            ms6Var.x = 0.0f;
            ms6Var.y = null;
            ms6Var.z = -1;
            ms6Var.A = -1;
            ms6Var.B = -1;
            ms6Var.C = -1;
            ms6Var.D = 1000;
            ms6Var.E = rv7.d3;
            ms6Var.F = -1.0f;
            ms6Var.G = -1.0f;
            ms6Var.H = -1.0f;
            ms6Var.I = -1.0f;
            ms6Var.J = -1.0f;
            ms6Var.K = -1.0f;
            ms6Var.L = -1.0f;
            ms6Var.M = -1.0f;
            ms6Var.N = -1.0f;
            ms6Var.O = -1.0f;
            ms6Var.Q = 1;
            ms6Var.R = -1;
            ms6Var.S = -1;
            ms6Var.T = 8000;
            ms6Var.U = 0L;
            ms6Var.V = 0L;
            ms6Var.X = false;
            ms6Var.b0 = true;
            ms6Var.c0 = "eng";
            ns6Var.B = ms6Var;
            ms6Var.a = ns6Var.y;
            return;
        }
        if (i == 187) {
            if (ns6Var.C) {
                return;
            }
            ns6Var.g(i);
            ns6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            ns6Var.D = -1;
            ns6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            ns6Var.h(i);
            ns6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = ns6Var.u;
            if (j3 != -1 && j3 != j) {
                throw v68.a("Multiple Segment elements not supported", null);
            }
            ns6Var.u = j;
            ns6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (ns6Var.C) {
                return;
            }
            ns6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (ns6Var.P == -1 || ns6Var.S) {
                ns6Var.m();
                return;
            } else {
                ns6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            js6 js6Var = new js6();
            js6Var.b = -9223372036854775807L;
            js6Var.c = -9223372036854775807L;
            ns6Var.A = js6Var;
            return;
        }
        if (i != 183 || ns6Var.C) {
            return;
        }
        ns6Var.g(i);
        ns6Var.I = -1;
        ns6Var.J = -1L;
        ns6Var.K = -1L;
    }

    @Override // lg8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((iu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        ns6 ns6Var = (ns6) this.b;
        if (i == 133) {
            ns6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            ns6Var.h(i);
            ns6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                ns6Var.y = str.equals("webm");
                return;
            }
            throw v68.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            ns6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            ns6Var.h(i);
            ns6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            ns6Var.h(i);
            ns6Var.B.c0 = str;
        }
    }

    public final void P(ly4 ly4Var, dy4 dy4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            ey4 ey4Var = (ey4) ((SparseArray) this.b).valueAt(size);
            kx4 kx4Var = ey4Var.a;
            kx4 c2 = ly4Var.c(kx4Var.a, kx4Var.c);
            if (c2 == null) {
                c2 = ly4Var.c(ey4Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!dy4Var.d(ey4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != ey4Var.a) {
                tu6 tu6Var = ey4Var.b;
                boolean z = (TextUtils.equals(tu6Var.I, c2.e) && tu6Var.H == c2.j && tu6Var.D == c2.d) ? false : true;
                tu6Var.B = c2.b;
                tu6Var.D = c2.d;
                tu6Var.I = c2.e;
                tu6Var.J = c2.f;
                tu6Var.E = c2.g;
                tu6Var.F = c2.h;
                tu6Var.G = c2.i;
                tu6Var.H = c2.j;
                if (z) {
                    synchronized (tu6Var) {
                        tu6Var.V = false;
                        tu6Var.W = false;
                        tu6Var.m = 0L;
                        tu6Var.P = 0L;
                        tu6Var.b = c2.c;
                    }
                }
                ey4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        bm.r(aq6Var.I);
        aq6Var.setSkipDrawSelector(true);
        aq6Var.m(true, false, f);
        aq6Var.invalidate();
        aq6Var.R.a(true, true);
        return true;
    }

    @Override // nj9
    public final void Y() {
        ykb ykbVar = (ykb) this.b;
        ykbVar.e0.a.i();
        ykbVar.E0.setViewHidden(false);
    }

    @Override // y3a
    public final void a(float f) {
        hi8 hi8Var = (hi8) this.b;
        gi8[] gi8VarArr = hi8Var.n;
        if (f != 1.0f || gi8VarArr[1].getVisibility() == 0) {
            if (hi8Var.w) {
                gi8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                gi8VarArr[1].setTranslationX(gi8VarArr[0].getMeasuredWidth() - (f * gi8VarArr[0].getMeasuredWidth()));
            } else {
                gi8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                gi8VarArr[1].setTranslationX((f * gi8VarArr[0].getMeasuredWidth()) - gi8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                gi8 gi8Var = gi8VarArr[0];
                gi8VarArr[0] = gi8VarArr[1];
                gi8VarArr[1] = gi8Var;
                gi8Var.setVisibility(8);
            }
        }
    }

    @Override // y3a
    public final void c(int i, boolean z) {
        hi8 hi8Var = (hi8) this.b;
        gi8[] gi8VarArr = hi8Var.n;
        if (gi8VarArr[0].e == i) {
            return;
        }
        hi8Var.e = i == hi8Var.h.getFirstTabId();
        gi8 gi8Var = gi8VarArr[1];
        gi8Var.e = i;
        gi8Var.setVisibility(0);
        hi8Var.p0(true);
        hi8Var.w = z;
        t7 t7Var = hi8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(hi6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(hi6.M0(2131745404, null));
        }
    }

    @Override // xh8
    public final boolean e() {
        return true;
    }

    @Override // lg8
    public final void f(ArrayList arrayList) {
        ((iu5) this.b).e(arrayList, false);
    }

    @Override // u9
    public final void g(Object obj) {
        Map map = (Map) obj;
        hu4 hu4Var = (hu4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        du4 du4Var = (du4) hu4Var.F.pollFirst();
        if (du4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = du4Var.a;
            if (hu4Var.c.x(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // t58
    public final float get() {
        yk8 yk8Var = (yk8) this.b;
        e21 currentBrush = yk8Var.x0.getCurrentBrush();
        int i = yk8Var.q1;
        return currentBrush == null ? qf8.e(i).i : qf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // r7a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // xh8
    public final void h() {
        mg8 mg8Var = (mg8) this.b;
        int size = mg8Var.b.size();
        wb wbVar = mg8Var.T;
        if (size != 0) {
            wbVar.invalidate();
            mg8Var.c0(true);
        } else {
            wbVar.setPivotX(0.0f);
            mg8Var.T.setPivotY(0.0f);
            mg8Var.c0(false);
        }
    }

    @Override // nj9
    public final void h0() {
        ykb ykbVar = (ykb) this.b;
        if (ykbVar.k0 != null) {
            ykbVar.x0(null, true);
        }
        ykbVar.E0.setViewHidden(true);
    }

    @Override // xh8
    public final void i(Editable editable) {
        mg8 mg8Var = (mg8) this.b;
        lx3 lx3Var = mg8Var.P;
        mg8Var.a = editable;
        lx3Var.setText(editable);
    }

    @Override // ml2
    public final boolean i0() {
        return false;
    }

    @Override // r7a
    public final void k(boolean z, float f) {
        ef6 ef6Var = (ef6) this.b;
        gf6 gf6Var = ef6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != ye6.c()) {
            ye6.g = m4f.b(round, 0, 100);
            ye6.k();
            ye6.d(false);
            gf6Var.e0();
            ArrayList arrayList = gf6Var.s;
            if (arrayList.isEmpty()) {
                gf6Var.d0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new af6(2, 0, 0, 0, ye6.c() <= 0 ? hi6.M0(2131748589, null) : ye6.c() >= 100 ? hi6.M0(2131748588, null) : hi6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(ye6.c())))));
                gf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ef6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // xh8
    public final void l(int i, boolean z, boolean z2) {
        mg8 mg8Var = (mg8) this.b;
        mg8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        mg8Var.b0(mg8Var.b, mg8Var.c, z2, i);
    }

    @Override // a13
    public final void m(x03 x03Var) {
        es7 es7Var = (es7) this.b;
        es7Var.t1 = true;
        String str = x03Var.c;
        es7Var.D1.setText(str);
        es7Var.B0(str, x03Var);
        es7Var.t1 = false;
        bm.g3(new ca7(this, (byte) 12), 300L);
        es7Var.F1.requestFocus();
        ds7 ds7Var = es7Var.F1;
        ds7Var.setSelection(ds7Var.length());
    }

    @Override // ml2
    public final boolean m2() {
        return true;
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        aq6Var.m(false, true, f);
        bm.g3(aq6Var.I, 450L);
        View view2 = aq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        aq6Var.P = null;
        aq6Var.invalidate();
        aq6Var.R.a(false, true);
    }

    @Override // y3a
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override // nqc
    public final void onFirstFrameRendered() {
        tt6 tt6Var = (tt6) this.b;
        Surface surface = tt6Var.v1;
        if (surface != null) {
            tt6Var.c1.w(surface);
            tt6Var.y1 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw v68.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(int i, int i2, yd3 yd3Var) {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        ns6 ns6Var = (ns6) this.b;
        knc kncVar = ns6Var.b;
        SparseArray sparseArray = ns6Var.c;
        s68 s68Var = ns6Var.m;
        s68 s68Var2 = ns6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (ns6Var.V == 2) {
                    ms6 ms6Var = (ms6) sparseArray.get(ns6Var.b0);
                    int i12 = ns6Var.e0;
                    s68 s68Var3 = ns6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(ms6Var.c)) {
                        yd3Var.l(i2, false);
                        return;
                    }
                    s68Var3.K(i2);
                    yd3Var.d(s68Var3.a, 0, i2, false);
                    if (ns6Var.f) {
                        return;
                    }
                    byte[] bArr = s68Var3.a;
                    byte[] bArr2 = dn2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        s68Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                ns6Var.h(i);
                ms6 ms6Var2 = ns6Var.B;
                int i14 = ms6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    yd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                ms6Var2.P = bArr3;
                yd3Var.d(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                ns6Var.h(i);
                byte[] bArr4 = new byte[i2];
                ns6Var.B.k = bArr4;
                yd3Var.d(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                yd3Var.d(bArr5, 0, i2, false);
                ns6Var.h(i);
                ns6Var.B.l = new ccc(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(s68Var.a, (byte) 0);
                yd3Var.d(s68Var.a, 4 - i2, i2, false);
                s68Var.N(0);
                ns6Var.D = (int) s68Var.C();
                return;
            }
            if (i == 25506) {
                ns6Var.h(i);
                byte[] bArr6 = new byte[i2];
                ns6Var.B.m = bArr6;
                yd3Var.d(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw v68.a("Unexpected id: " + i, null);
            }
            ns6Var.h(i);
            byte[] bArr7 = new byte[i2];
            ns6Var.B.y = bArr7;
            yd3Var.d(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (ns6Var.V == 0) {
            ns6Var.b0 = (int) kncVar.e(yd3Var, false, true, 8);
            ns6Var.c0 = kncVar.b;
            ns6Var.X = -9223372036854775807L;
            ns6Var.V = (byte) 1;
            s68Var2.K(0);
        }
        ms6 ms6Var3 = (ms6) sparseArray.get(ns6Var.b0);
        if (ms6Var3 == null) {
            yd3Var.l(i2 - ns6Var.c0, false);
            ns6Var.V = (byte) 0;
            return;
        }
        ms6Var3.d0.getClass();
        if (ns6Var.V == 1) {
            ns6Var.n(yd3Var, 3);
            int i16 = (s68Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                ns6Var.Z = 1;
                int[] iArr2 = ns6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                ns6Var.a0 = iArr2;
                iArr2[0] = (i2 - ns6Var.c0) - 3;
            } else {
                ns6Var.n(yd3Var, 4);
                int i17 = (s68Var2.a[3] & rv7.d4) + 1;
                ns6Var.Z = i17;
                int[] iArr3 = ns6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                ns6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - ns6Var.c0) - 4;
                    int i19 = ns6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = ns6Var.Z - 1;
                        iArr = ns6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            ns6Var.n(yd3Var, i9);
                            int i23 = s68Var2.a[i22] & 255;
                            int[] iArr4 = ns6Var.a0;
                            i10 = iArr4[i20] + i23;
                            iArr4[i20] = i10;
                            if (i23 != 255) {
                                break;
                            } else {
                                i22 = i9;
                            }
                        }
                        i21 += i10;
                        i20++;
                        i22 = i9;
                    }
                    iArr[i8] = ((i2 - ns6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw v68.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = ns6Var.Z - 1;
                        int[] iArr5 = ns6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - ns6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        ns6Var.n(yd3Var, i28);
                        if (s68Var2.a[i26] == 0) {
                            throw v68.a("No valid varint length mask found", null);
                        }
                        int i29 = i11;
                        while (true) {
                            if (i29 >= i15) {
                                i5 = i15;
                                b2 = b3;
                                i6 = i11;
                                j = 0;
                                i7 = i28;
                                break;
                            }
                            i5 = i15;
                            int i30 = 1 << (7 - i29);
                            i6 = i11;
                            if ((s68Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                ns6Var.n(yd3Var, i7);
                                b2 = b3;
                                j = s68Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (s68Var2.a[i28] & 255);
                                    i28++;
                                }
                                if (i24 > 0) {
                                    j -= (1 << ((i29 * 7) + 6)) - 1;
                                }
                            } else {
                                i29++;
                                i11 = i6;
                                i15 = i5;
                            }
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            break;
                        }
                        int i31 = (int) j;
                        int[] iArr6 = ns6Var.a0;
                        if (i24 != 0) {
                            i31 += iArr6[i24 - 1];
                        }
                        iArr6[i24] = i31;
                        i25 += i31;
                        i24++;
                        i26 = i7;
                        i11 = i6;
                        i15 = i5;
                        b3 = b2;
                    }
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr8 = s68Var2.a;
            ns6Var.W = ns6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + ns6Var.T;
            ns6Var.d0 = (ms6Var3.f == 1 || (i == 163 && (s68Var2.a[b] & 128) == 128)) ? 1 : i4;
            ns6Var.V = b;
            ns6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = ns6Var.Y;
                if (i32 >= ns6Var.Z) {
                    ns6Var.V = (byte) 0;
                    return;
                } else {
                    ns6Var.i(ms6Var3, ((ns6Var.Y * ms6Var3.g) / 1000) + ns6Var.W, ns6Var.d0, ns6Var.r(yd3Var, ms6Var3, ns6Var.a0[i32], false), 0);
                    ns6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = ns6Var.Y;
                if (i33 >= ns6Var.Z) {
                    return;
                }
                int[] iArr7 = ns6Var.a0;
                iArr7[i33] = ns6Var.r(yd3Var, ms6Var3, iArr7[i33], true);
                ns6Var.Y++;
            }
        }
    }

    @Override // r7a
    public final int p0() {
        return 0;
    }

    @Override // nqc
    public final void q() {
        tt6 tt6Var = (tt6) this.b;
        if (tt6Var.v1 != null) {
            tt6Var.Y0(0, 1);
        }
    }

    @Override // ina
    public final boolean q0() {
        if (!bm.F3()) {
            return true;
        }
        ((uf5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    public final q65 r() {
        c66 c66Var = (c66) this.b;
        j7f.j("no included points", !Double.isNaN(c66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(c66Var.b, c66Var.d), new LatLng(c66Var.c, c66Var.e));
        q65 q65Var = new q65();
        q65Var.a = latLngBounds;
        return q65Var;
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        dr8 dr8Var = (dr8) this.b;
        uw5 g = nddVar.a.g(519);
        dr8Var.r = g;
        dr8Var.d.setPadding(g.a, g.b, g.c, g.d);
        dr8Var.c.requestLayout();
        return ndd.b;
    }

    @Override // nqc
    public final void t() {
        u94 u94Var = ((tt6) this.b).Y;
        if (u94Var != null) {
            u94Var.a();
        }
    }

    @Override // nj9
    public final void u() {
        wb wbVar = ((ykb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        aq6Var.m(false, true, f);
        bm.g3(aq6Var.I, 450L);
        aq6Var.P = null;
        aq6Var.invalidate();
        aq6Var.R.a(false, true);
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
        aq6 aq6Var = (aq6) this.b;
        aq6.n(view, f, f2);
        aq6Var.m(false, false, f);
        aq6Var.invalidate();
    }

    @Override // nj9
    public final void w() {
        ykb ykbVar = (ykb) this.b;
        if (ykbVar.D0) {
            ykbVar.D0 = false;
        } else {
            ykbVar.L0.b(1);
            ykbVar.s((e21) e21.a.get(0));
        }
    }

    public final float x(tl4 tl4Var, tl4 tl4Var2) {
        int i = (int) tl4Var.a;
        int i2 = (int) tl4Var.b;
        int i3 = (int) tl4Var2.a;
        int i4 = (int) tl4Var2.b;
        float K = K(i, i2, i3, i4);
        float K2 = K((int) tl4Var2.a, i4, (int) tl4Var.a, i2);
        return Float.isNaN(K) ? K2 / 7.0f : Float.isNaN(K2) ? K / 7.0f : (K + K2) / 14.0f;
    }

    public final fk y(float f, float f2, int i, int i2) {
        fk b;
        fk b2;
        int i3 = (int) (f2 * f);
        int max = Math.max(0, i - i3);
        bl0 bl0Var = (bl0) this.b;
        int min = Math.min(bl0Var.a - 1, i + i3) - max;
        float f3 = 3.0f * f;
        if (min < f3) {
            throw av7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(bl0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw av7.a();
        }
        bl0 bl0Var2 = (bl0) this.b;
        gk gkVar = new gk(bl0Var2, max, max2, min, min2, f);
        int i4 = gkVar.e;
        int i5 = gkVar.c;
        int i6 = i4 + i5;
        int i7 = gkVar.f;
        int i8 = (i7 / 2) + gkVar.d;
        int[] iArr = new int[3];
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = ((i9 & 1) == 0 ? (i9 + 1) / 2 : -((i9 + 1) / 2)) + i8;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i11 = i5;
            while (i11 < i6 && !bl0Var2.b(i11, i10)) {
                i11++;
            }
            int i12 = 0;
            while (i11 < i6) {
                if (!bl0Var2.b(i11, i10)) {
                    if (i12 == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i12 != 2) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    if (gkVar.a(iArr) && (b2 = gkVar.b(i10, i11, iArr)) != null) {
                        return b2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i12 = 1;
                }
                i11++;
            }
            if (gkVar.a(iArr) && (b = gkVar.b(i10, i6, iArr)) != null) {
                return b;
            }
        }
        ArrayList arrayList = gkVar.b;
        if (arrayList.isEmpty()) {
            throw av7.a();
        }
        return (fk) arrayList.get(0);
    }

    @Override // r7a
    public final void A() {
    }

    @Override // ina
    public final void S() {
    }

    @Override // y3a
    public final void d() {
    }

    @Override // xh8
    public final void j() {
    }

    @Override // ml2
    public final void m0() {
    }

    @Override // ml2
    public final void r0() {
    }

    @Override // nj9
    public final void s() {
    }

    @Override // nqc
    public final void b(qqc qqcVar) {
    }

    @Override // ml2
    public final void M(float f, float f2) {
    }

    @Override // ml2
    public final void o(float f, float f2) {
    }

    public /* synthetic */ pd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public pd3(String str, int i, int i2) {
        this.a = (byte) 7;
        this.b = a.b.getSharedPreferences(o40.i(i, i2, str, "_"), 0);
    }

    @Override // z59
    public final Object get() {
        switch (this.a) {
            case 6:
                im4 im4Var = (im4) ((xw5) this.b).a;
                im4Var.getClass();
                aja ajaVar = aja.a;
                return aja.a(im4Var);
            default:
                return this.b;
        }
    }
}
