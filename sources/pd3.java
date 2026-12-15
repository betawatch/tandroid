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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pd3 implements bq3, tsa, z59, u9, fq5, jna, mg8, a69, u58, s7a, ml2, pqc, a13, oj9, yh8, z3a, wz7 {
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
                this.b = new uo6();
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

    public final uu6 B(lx4 lx4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        fy4 fy4Var = (fy4) sparseArray.get(lx4Var.a);
        if (fy4Var == null) {
            int i = lx4Var.b;
            int i2 = lx4Var.a;
            long j = lx4Var.d;
            String str = lx4Var.e;
            fy4Var = new fy4(lx4Var, new uu6(i, i2, lx4Var.f, lx4Var.g, lx4Var.h, lx4Var.i, j, lx4Var.j, str, lx4Var.c));
            sparseArray.put(i2, fy4Var);
        }
        return fy4Var.b;
    }

    public final SparseIntArray C(long j) {
        return (SparseIntArray) ((uo6) this.b).f(j);
    }

    public final pd3 D(kq5 kq5Var) {
        d66 d66Var = (d66) this.b;
        LatLng latLng = new LatLng(kq5Var.a, kq5Var.b);
        d66Var.getClass();
        double d2 = d66Var.b;
        double d3 = latLng.a;
        d66Var.b = Math.min(d2, d3);
        d66Var.c = Math.max(d66Var.c, d3);
        boolean isNaN = Double.isNaN(d66Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            d66Var.d = d4;
            d66Var.e = d4;
            return this;
        }
        double d5 = d66Var.d;
        double d6 = d66Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                d66Var.d = d4;
                return this;
            }
            d66Var.e = d4;
        }
        return this;
    }

    @Override // oj9
    public final boolean E() {
        blb blbVar = (blb) this.b;
        boolean z = blbVar.k0 == null;
        if (!z) {
            blbVar.x0(null, true);
        }
        return z;
    }

    public final void F(int i, long j) {
        os6 os6Var = (os6) this.b;
        if (i == 136) {
            os6Var.h(i);
            os6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            os6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            os6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            os6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (os6Var.C) {
                return;
            }
            os6Var.g(i);
            if (os6Var.K == -1) {
                os6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (os6Var.C) {
                return;
            }
            os6Var.g(i);
            if (os6Var.J == -1) {
                os6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw w68.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw w68.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            os6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            os6Var.h(i);
            os6Var.B.e = j;
            return;
        }
        switch (i) {
            case sv7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    os6Var.h(i);
                    os6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    os6Var.h(i);
                    os6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    os6Var.h(i);
                    os6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    os6Var.h(i);
                    os6Var.B.f = -1;
                    return;
                } else {
                    os6Var.h(i);
                    os6Var.B.f = 5;
                    return;
                }
            case sv7.h2 /* 152 */:
                os6Var.k(i).d = j == 1;
                return;
            case sv7.k2 /* 155 */:
                os6Var.X = os6Var.p(j);
                return;
            case sv7.o2 /* 159 */:
                os6Var.h(i);
                os6Var.B.Q = (int) j;
                return;
            case sv7.F2 /* 176 */:
                os6Var.h(i);
                os6Var.B.o = (int) j;
                return;
            case sv7.I2 /* 179 */:
                if (os6Var.C) {
                    return;
                }
                os6Var.g(i);
                os6Var.H = os6Var.p(j);
                return;
            case sv7.P2 /* 186 */:
                os6Var.h(i);
                os6Var.B.p = (int) j;
                return;
            case sv7.r3 /* 215 */:
                os6Var.h(i);
                os6Var.B.d = (int) j;
                return;
            case 231:
                os6Var.T = os6Var.p(j);
                return;
            case TLRPC.LAYER /* 238 */:
                os6Var.e0 = (int) j;
                return;
            case sv7.V3 /* 247 */:
                if (os6Var.C) {
                    return;
                }
                os6Var.g(i);
                os6Var.I = (int) j;
                return;
            case sv7.Z3 /* 251 */:
                os6Var.f0 = true;
                return;
            case 16871:
                os6Var.h(i);
                os6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw w68.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw w68.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw w68.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw w68.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw w68.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                os6Var.E = j + os6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                os6Var.h(i);
                if (i3 == 0) {
                    os6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    os6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    os6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        os6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                os6Var.h(i);
                os6Var.B.r = (int) j;
                return;
            case 21682:
                os6Var.h(i);
                os6Var.B.t = (int) j;
                return;
            case 21690:
                os6Var.h(i);
                os6Var.B.s = (int) j;
                return;
            case 21930:
                os6Var.h(i);
                os6Var.B.a0 = j == 1;
                return;
            case 21938:
                os6Var.h(i);
                os6Var.B.q = (int) j;
                return;
            case 21998:
                os6Var.h(i);
                os6Var.B.h = (int) j;
                return;
            case 22186:
                os6Var.h(i);
                os6Var.B.U = j;
                return;
            case 22203:
                os6Var.h(i);
                os6Var.B.V = j;
                return;
            case 25188:
                os6Var.h(i);
                os6Var.B.R = (int) j;
                return;
            case 30114:
                os6Var.g0 = j;
                return;
            case 30321:
                os6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    os6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    os6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    os6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        os6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                os6Var.h(i);
                os6Var.B.g = (int) j;
                return;
            case 2807729:
                os6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        os6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            os6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                os6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        os6Var.h(i);
                        int g = no2.g((int) j);
                        if (g != -1) {
                            os6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        os6Var.h(i);
                        int f = no2.f((int) j);
                        if (f != -1) {
                            os6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        os6Var.h(i);
                        os6Var.B.D = (int) j;
                        return;
                    case 21949:
                        os6Var.h(i);
                        os6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final lx4 G(uu6 uu6Var) {
        fy4 fy4Var = (fy4) ((SparseArray) this.b).get(uu6Var.C);
        if (fy4Var == null || fy4Var.b != uu6Var) {
            return null;
        }
        return fy4Var.a;
    }

    public final void H(ao6 ao6Var) {
        ko6 ko6Var = (ko6) this.b;
        boolean z = true;
        ko6Var.O = true;
        lo6 lo6Var = ko6Var.h0;
        lo6Var.K = false;
        lo6Var.C1(0, false);
        if (bm.O1()) {
            boolean z2 = lo6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = lo6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || lo6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || lo6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            io6 io6Var = ko6Var.a;
            if (io6Var != null && "888".equals(io6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (lo6Var.w) {
                lo6Var.r.clear();
                if (!z2) {
                    lo6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    lo6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    lo6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    lo6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!lo6Var.r.isEmpty()) {
                    SharedPreferences e1 = mj7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !lo6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !lo6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            lo6Var.getParentActivity().requestPermissions((String[]) lo6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                    alertDialog$Builder.j(ii6.M0(2131751730, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    de deVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        deVar.U = ii6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        deVar.U = ii6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        deVar.U = ii6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = eyb.F5;
                    alertDialog$Builder.l(i2, 46, eyb.v0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    lo6Var.h = lo6Var.showDialog(deVar);
                    ko6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        jo6 jo6Var = new jo6((byte) 0, this, ao6Var);
        int i4 = ao6.G;
        ao6Var.h.b.a(z, z);
        bm.g3(jo6Var, 400L);
    }

    public final void I(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.R0) {
            return;
        }
        pVar.O0(true, false);
        pVar.K0(false);
        if ((exc instanceof f1) || (exc instanceof g1)) {
            dk.t0(ii6.M0(2131747046, null), pVar);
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
                    return n4f.b(i20, i21, i5, i6);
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
            return n4f.b(i19, i8, i5, i6);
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
        bq6 bq6Var = (bq6) this.b;
        View view = null;
        bq6Var.P = null;
        int childCount = bq6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = bq6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || bq6Var.Q.contains(view)) ? false : true;
    }

    @Override // u58
    public final void K1(float f) {
        zk8 zk8Var = (zk8) this.b;
        rf8.e(zk8Var.q1).k(String.valueOf(e21.a.indexOf(zk8Var.x0.getCurrentBrush())), f);
        nqb nqbVar = zk8Var.l1;
        nqbVar.c = f;
        zk8Var.o0(nqbVar, null);
    }

    public final void L(long j, int i, long j2) {
        os6 os6Var = (os6) this.b;
        os6Var.q0.getClass();
        if (i == 128) {
            os6Var.k(i).h = null;
            os6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            os6Var.f0 = false;
            os6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            ns6 ns6Var = new ns6();
            ns6Var.o = -1;
            ns6Var.p = -1;
            ns6Var.q = -1;
            ns6Var.r = -1;
            ns6Var.s = -1;
            ns6Var.t = 0;
            ns6Var.u = -1;
            ns6Var.v = 0.0f;
            ns6Var.w = 0.0f;
            ns6Var.x = 0.0f;
            ns6Var.y = null;
            ns6Var.z = -1;
            ns6Var.A = -1;
            ns6Var.B = -1;
            ns6Var.C = -1;
            ns6Var.D = 1000;
            ns6Var.E = sv7.d3;
            ns6Var.F = -1.0f;
            ns6Var.G = -1.0f;
            ns6Var.H = -1.0f;
            ns6Var.I = -1.0f;
            ns6Var.J = -1.0f;
            ns6Var.K = -1.0f;
            ns6Var.L = -1.0f;
            ns6Var.M = -1.0f;
            ns6Var.N = -1.0f;
            ns6Var.O = -1.0f;
            ns6Var.Q = 1;
            ns6Var.R = -1;
            ns6Var.S = -1;
            ns6Var.T = 8000;
            ns6Var.U = 0L;
            ns6Var.V = 0L;
            ns6Var.X = false;
            ns6Var.b0 = true;
            ns6Var.c0 = "eng";
            os6Var.B = ns6Var;
            ns6Var.a = os6Var.y;
            return;
        }
        if (i == 187) {
            if (os6Var.C) {
                return;
            }
            os6Var.g(i);
            os6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            os6Var.D = -1;
            os6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            os6Var.h(i);
            os6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = os6Var.u;
            if (j3 != -1 && j3 != j) {
                throw w68.a("Multiple Segment elements not supported", null);
            }
            os6Var.u = j;
            os6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (os6Var.C) {
                return;
            }
            os6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (os6Var.P == -1 || os6Var.S) {
                os6Var.m();
                return;
            } else {
                os6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            ks6 ks6Var = new ks6();
            ks6Var.b = -9223372036854775807L;
            ks6Var.c = -9223372036854775807L;
            os6Var.A = ks6Var;
            return;
        }
        if (i != 183 || os6Var.C) {
            return;
        }
        os6Var.g(i);
        os6Var.I = -1;
        os6Var.J = -1L;
        os6Var.K = -1L;
    }

    @Override // mg8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((ju5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void O(int i, String str) {
        os6 os6Var = (os6) this.b;
        if (i == 133) {
            os6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            os6Var.h(i);
            os6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                os6Var.y = str.equals("webm");
                return;
            }
            throw w68.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            os6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            os6Var.h(i);
            os6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            os6Var.h(i);
            os6Var.B.c0 = str;
        }
    }

    public final void P(my4 my4Var, ey4 ey4Var) {
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            fy4 fy4Var = (fy4) ((SparseArray) this.b).valueAt(size);
            lx4 lx4Var = fy4Var.a;
            lx4 c2 = my4Var.c(lx4Var.a, lx4Var.c);
            if (c2 == null) {
                c2 = my4Var.c(fy4Var.a.a, !r3.c);
            }
            if (c2 == null) {
                if (!ey4Var.d(fy4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c2 != fy4Var.a) {
                uu6 uu6Var = fy4Var.b;
                boolean z = (TextUtils.equals(uu6Var.I, c2.e) && uu6Var.H == c2.j && uu6Var.D == c2.d) ? false : true;
                uu6Var.B = c2.b;
                uu6Var.D = c2.d;
                uu6Var.I = c2.e;
                uu6Var.J = c2.f;
                uu6Var.E = c2.g;
                uu6Var.F = c2.h;
                uu6Var.G = c2.i;
                uu6Var.H = c2.j;
                if (z) {
                    synchronized (uu6Var) {
                        uu6Var.V = false;
                        uu6Var.W = false;
                        uu6Var.m = 0L;
                        uu6Var.P = 0L;
                        uu6Var.b = c2.c;
                    }
                }
                fy4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bm.r(bq6Var.I);
        bq6Var.setSkipDrawSelector(true);
        bq6Var.m(true, false, f);
        bq6Var.invalidate();
        bq6Var.R.a(true, true);
        return true;
    }

    @Override // oj9
    public final void Y() {
        blb blbVar = (blb) this.b;
        blbVar.e0.a.i();
        blbVar.E0.setViewHidden(false);
    }

    @Override // z3a
    public final void a(float f) {
        ii8 ii8Var = (ii8) this.b;
        hi8[] hi8VarArr = ii8Var.n;
        if (f != 1.0f || hi8VarArr[1].getVisibility() == 0) {
            if (ii8Var.w) {
                hi8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                hi8VarArr[1].setTranslationX(hi8VarArr[0].getMeasuredWidth() - (f * hi8VarArr[0].getMeasuredWidth()));
            } else {
                hi8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                hi8VarArr[1].setTranslationX((f * hi8VarArr[0].getMeasuredWidth()) - hi8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                hi8 hi8Var = hi8VarArr[0];
                hi8VarArr[0] = hi8VarArr[1];
                hi8VarArr[1] = hi8Var;
                hi8Var.setVisibility(8);
            }
        }
    }

    @Override // z3a
    public final void c(int i, boolean z) {
        ii8 ii8Var = (ii8) this.b;
        hi8[] hi8VarArr = ii8Var.n;
        if (hi8VarArr[0].e == i) {
            return;
        }
        ii8Var.e = i == ii8Var.h.getFirstTabId();
        hi8 hi8Var = hi8VarArr[1];
        hi8Var.e = i;
        hi8Var.setVisibility(0);
        ii8Var.p0(true);
        ii8Var.w = z;
        t7 t7Var = ii8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(ii6.M0(2131745401, null));
        } else {
            t7Var.setSearchFieldHint(ii6.M0(2131745404, null));
        }
    }

    @Override // yh8
    public final boolean e() {
        return true;
    }

    @Override // mg8
    public final void f(ArrayList arrayList) {
        ((ju5) this.b).e(arrayList, false);
    }

    @Override // u9
    public final void g(Object obj) {
        Map map = (Map) obj;
        iu4 iu4Var = (iu4) this.b;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        eu4 eu4Var = (eu4) iu4Var.F.pollFirst();
        if (eu4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = eu4Var.a;
            if (iu4Var.c.x(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // u58
    public final float get() {
        zk8 zk8Var = (zk8) this.b;
        e21 currentBrush = zk8Var.x0.getCurrentBrush();
        int i = zk8Var.q1;
        return currentBrush == null ? rf8.e(i).i : rf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // s7a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // ml2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // yh8
    public final void h() {
        ng8 ng8Var = (ng8) this.b;
        int size = ng8Var.b.size();
        wb wbVar = ng8Var.T;
        if (size != 0) {
            wbVar.invalidate();
            ng8Var.c0(true);
        } else {
            wbVar.setPivotX(0.0f);
            ng8Var.T.setPivotY(0.0f);
            ng8Var.c0(false);
        }
    }

    @Override // oj9
    public final void h0() {
        blb blbVar = (blb) this.b;
        if (blbVar.k0 != null) {
            blbVar.x0(null, true);
        }
        blbVar.E0.setViewHidden(true);
    }

    @Override // yh8
    public final void i(Editable editable) {
        ng8 ng8Var = (ng8) this.b;
        mx3 mx3Var = ng8Var.P;
        ng8Var.a = editable;
        mx3Var.setText(editable);
    }

    @Override // ml2
    public final boolean i0() {
        return false;
    }

    @Override // s7a
    public final void k(boolean z, float f) {
        ff6 ff6Var = (ff6) this.b;
        hf6 hf6Var = ff6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != ze6.c()) {
            ze6.g = o4f.b(round, 0, 100);
            ze6.k();
            ze6.d(false);
            hf6Var.e0();
            ArrayList arrayList = hf6Var.s;
            if (arrayList.isEmpty()) {
                hf6Var.d0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new bf6(2, 0, 0, 0, ze6.c() <= 0 ? ii6.M0(2131748589, null) : ze6.c() >= 100 ? ii6.M0(2131748588, null) : ii6.a0(null, null, 2131748590, String.format("%d%%", Integer.valueOf(ze6.c())))));
                hf6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    ff6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // yh8
    public final void l(int i, boolean z, boolean z2) {
        ng8 ng8Var = (ng8) this.b;
        ng8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        ng8Var.b0(ng8Var.b, ng8Var.c, z2, i);
    }

    @Override // a13
    public final void m(x03 x03Var) {
        fs7 fs7Var = (fs7) this.b;
        fs7Var.t1 = true;
        String str = x03Var.c;
        fs7Var.D1.setText(str);
        fs7Var.B0(str, x03Var);
        fs7Var.t1 = false;
        bm.g3(new da7(this, (byte) 12), 300L);
        fs7Var.F1.requestFocus();
        es7 es7Var = fs7Var.F1;
        es7Var.setSelection(es7Var.length());
    }

    @Override // ml2
    public final boolean m2() {
        return true;
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bq6Var.m(false, true, f);
        bm.g3(bq6Var.I, 450L);
        View view2 = bq6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        bq6Var.P = null;
        bq6Var.invalidate();
        bq6Var.R.a(false, true);
    }

    @Override // z3a
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override // pqc
    public final void onFirstFrameRendered() {
        ut6 ut6Var = (ut6) this.b;
        Surface surface = ut6Var.v1;
        if (surface != null) {
            ut6Var.c1.w(surface);
            ut6Var.y1 = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026b, code lost:
    
        throw w68.a("EBML lacing sample size out of range.", null);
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
        os6 os6Var = (os6) this.b;
        mnc mncVar = os6Var.b;
        SparseArray sparseArray = os6Var.c;
        t68 t68Var = os6Var.m;
        t68 t68Var2 = os6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (os6Var.V == 2) {
                    ns6 ns6Var = (ns6) sparseArray.get(os6Var.b0);
                    int i12 = os6Var.e0;
                    t68 t68Var3 = os6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(ns6Var.c)) {
                        yd3Var.l(i2, false);
                        return;
                    }
                    t68Var3.K(i2);
                    yd3Var.d(t68Var3.a, 0, i2, false);
                    if (os6Var.f) {
                        return;
                    }
                    byte[] bArr = t68Var3.a;
                    byte[] bArr2 = dn2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        t68Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                os6Var.h(i);
                ns6 ns6Var2 = os6Var.B;
                int i14 = ns6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    yd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                ns6Var2.P = bArr3;
                yd3Var.d(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                os6Var.h(i);
                byte[] bArr4 = new byte[i2];
                os6Var.B.k = bArr4;
                yd3Var.d(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                yd3Var.d(bArr5, 0, i2, false);
                os6Var.h(i);
                os6Var.B.l = new ecc(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(t68Var.a, (byte) 0);
                yd3Var.d(t68Var.a, 4 - i2, i2, false);
                t68Var.N(0);
                os6Var.D = (int) t68Var.C();
                return;
            }
            if (i == 25506) {
                os6Var.h(i);
                byte[] bArr6 = new byte[i2];
                os6Var.B.m = bArr6;
                yd3Var.d(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw w68.a("Unexpected id: " + i, null);
            }
            os6Var.h(i);
            byte[] bArr7 = new byte[i2];
            os6Var.B.y = bArr7;
            yd3Var.d(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (os6Var.V == 0) {
            os6Var.b0 = (int) mncVar.e(yd3Var, false, true, 8);
            os6Var.c0 = mncVar.b;
            os6Var.X = -9223372036854775807L;
            os6Var.V = (byte) 1;
            t68Var2.K(0);
        }
        ns6 ns6Var3 = (ns6) sparseArray.get(os6Var.b0);
        if (ns6Var3 == null) {
            yd3Var.l(i2 - os6Var.c0, false);
            os6Var.V = (byte) 0;
            return;
        }
        ns6Var3.d0.getClass();
        if (os6Var.V == 1) {
            os6Var.n(yd3Var, 3);
            int i16 = (t68Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                os6Var.Z = 1;
                int[] iArr2 = os6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                os6Var.a0 = iArr2;
                iArr2[0] = (i2 - os6Var.c0) - 3;
            } else {
                os6Var.n(yd3Var, 4);
                int i17 = (t68Var2.a[3] & sv7.d4) + 1;
                os6Var.Z = i17;
                int[] iArr3 = os6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                os6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - os6Var.c0) - 4;
                    int i19 = os6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = os6Var.Z - 1;
                        iArr = os6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            os6Var.n(yd3Var, i9);
                            int i23 = t68Var2.a[i22] & 255;
                            int[] iArr4 = os6Var.a0;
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
                    iArr[i8] = ((i2 - os6Var.c0) - i22) - i21;
                } else {
                    if (i16 != 3) {
                        throw w68.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = os6Var.Z - 1;
                        int[] iArr5 = os6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ((i2 - os6Var.c0) - i26) - i25;
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        os6Var.n(yd3Var, i28);
                        if (t68Var2.a[i26] == 0) {
                            throw w68.a("No valid varint length mask found", null);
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
                            if ((t68Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                os6Var.n(yd3Var, i7);
                                b2 = b3;
                                j = t68Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (t68Var2.a[i28] & 255);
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
                        int[] iArr6 = os6Var.a0;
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
            byte[] bArr8 = t68Var2.a;
            os6Var.W = os6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + os6Var.T;
            os6Var.d0 = (ns6Var3.f == 1 || (i == 163 && (t68Var2.a[b] & 128) == 128)) ? 1 : i4;
            os6Var.V = b;
            os6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = os6Var.Y;
                if (i32 >= os6Var.Z) {
                    os6Var.V = (byte) 0;
                    return;
                } else {
                    os6Var.i(ns6Var3, ((os6Var.Y * ns6Var3.g) / 1000) + os6Var.W, os6Var.d0, os6Var.r(yd3Var, ns6Var3, os6Var.a0[i32], false), 0);
                    os6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = os6Var.Y;
                if (i33 >= os6Var.Z) {
                    return;
                }
                int[] iArr7 = os6Var.a0;
                iArr7[i33] = os6Var.r(yd3Var, ns6Var3, iArr7[i33], true);
                os6Var.Y++;
            }
        }
    }

    @Override // s7a
    public final int p0() {
        return 0;
    }

    @Override // pqc
    public final void q() {
        ut6 ut6Var = (ut6) this.b;
        if (ut6Var.v1 != null) {
            ut6Var.Y0(0, 1);
        }
    }

    @Override // jna
    public final boolean q0() {
        if (!bm.F3()) {
            return true;
        }
        ((vf5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    public final r65 r() {
        d66 d66Var = (d66) this.b;
        l7f.j("no included points", !Double.isNaN(d66Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(d66Var.b, d66Var.d), new LatLng(d66Var.c, d66Var.e));
        r65 r65Var = new r65();
        r65Var.a = latLngBounds;
        return r65Var;
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        er8 er8Var = (er8) this.b;
        vw5 g = pddVar.a.g(519);
        er8Var.r = g;
        er8Var.d.setPadding(g.a, g.b, g.c, g.d);
        er8Var.c.requestLayout();
        return pdd.b;
    }

    @Override // pqc
    public final void t() {
        v94 v94Var = ((ut6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override // oj9
    public final void u() {
        wb wbVar = ((blb) this.b).q0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bq6Var.m(false, true, f);
        bm.g3(bq6Var.I, 450L);
        bq6Var.P = null;
        bq6Var.invalidate();
        bq6Var.R.a(false, true);
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
        bq6 bq6Var = (bq6) this.b;
        bq6.n(view, f, f2);
        bq6Var.m(false, false, f);
        bq6Var.invalidate();
    }

    @Override // oj9
    public final void w() {
        blb blbVar = (blb) this.b;
        if (blbVar.D0) {
            blbVar.D0 = false;
        } else {
            blbVar.L0.b(1);
            blbVar.s((e21) e21.a.get(0));
        }
    }

    public final float x(ul4 ul4Var, ul4 ul4Var2) {
        int i = (int) ul4Var.a;
        int i2 = (int) ul4Var.b;
        int i3 = (int) ul4Var2.a;
        int i4 = (int) ul4Var2.b;
        float K = K(i, i2, i3, i4);
        float K2 = K((int) ul4Var2.a, i4, (int) ul4Var.a, i2);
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
            throw bv7.a();
        }
        int max2 = Math.max(0, i2 - i3);
        int min2 = Math.min(bl0Var.b - 1, i2 + i3) - max2;
        if (min2 < f3) {
            throw bv7.a();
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
            throw bv7.a();
        }
        return (fk) arrayList.get(0);
    }

    @Override // s7a
    public final void A() {
    }

    @Override // jna
    public final void S() {
    }

    @Override // z3a
    public final void d() {
    }

    @Override // yh8
    public final void j() {
    }

    @Override // ml2
    public final void m0() {
    }

    @Override // ml2
    public final void r0() {
    }

    @Override // oj9
    public final void s() {
    }

    @Override // pqc
    public final void b(sqc sqcVar) {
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

    @Override // a69
    public final Object get() {
        switch (this.a) {
            case 6:
                jm4 jm4Var = (jm4) ((yw5) this.b).a;
                jm4Var.getClass();
                bja bjaVar = bja.a;
                return bja.a(jm4Var);
            default:
                return this.b;
        }
    }
}
