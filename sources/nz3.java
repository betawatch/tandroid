// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nz3 implements c29, ni4, zv7, jq4, r9, pn5, oja, uc8, d29, d28, d4a, rk2, emc, g03, h09, b64, ej8, z53, ie8, rkc, w21 {
    public final /* synthetic */ byte a;
    public Object b;

    public nz3(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                break;
            case 20:
                this.b = new Bundle();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    @Override // jq4
    public final Cursor A(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override // uc8
    public final void B() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((sr5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final nz3 C(un5 un5Var) {
        l36 l36Var = (l36) this.b;
        LatLng latLng = new LatLng(un5Var.a, un5Var.b);
        l36Var.getClass();
        double d = l36Var.b;
        double d2 = latLng.a;
        l36Var.b = Math.min(d, d2);
        l36Var.c = Math.max(l36Var.c, d2);
        boolean isNaN = Double.isNaN(l36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            l36Var.d = d3;
            l36Var.e = d3;
            return this;
        }
        double d4 = l36Var.d;
        double d5 = l36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                l36Var.d = d3;
                return this;
            }
            l36Var.e = d3;
        }
        return this;
    }

    @Override // oja
    public final boolean D() {
        if (!ol.D3()) {
            return true;
        }
        ((dd5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // rk2
    public final void D1(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        gn6Var.m(false, false, f);
        gn6Var.invalidate();
    }

    public final void E(int i, long j) {
        tp6 tp6Var = (tp6) this.b;
        if (i == 136) {
            tp6Var.h(i);
            tp6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            tp6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            tp6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            tp6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (tp6Var.C) {
                return;
            }
            tp6Var.g(i);
            if (tp6Var.K == -1) {
                tp6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (tp6Var.C) {
                return;
            }
            tp6Var.g(i);
            if (tp6Var.J == -1) {
                tp6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw f38.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw f38.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            tp6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            tp6Var.h(i);
            tp6Var.B.e = j;
            return;
        }
        switch (i) {
            case ds7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    tp6Var.h(i);
                    tp6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    tp6Var.h(i);
                    tp6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    tp6Var.h(i);
                    tp6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    tp6Var.h(i);
                    tp6Var.B.f = -1;
                    return;
                } else {
                    tp6Var.h(i);
                    tp6Var.B.f = 5;
                    return;
                }
            case ds7.h2 /* 152 */:
                tp6Var.k(i).d = j == 1;
                return;
            case ds7.k2 /* 155 */:
                tp6Var.X = tp6Var.p(j);
                return;
            case ds7.o2 /* 159 */:
                tp6Var.h(i);
                tp6Var.B.Q = (int) j;
                return;
            case ds7.F2 /* 176 */:
                tp6Var.h(i);
                tp6Var.B.o = (int) j;
                return;
            case ds7.I2 /* 179 */:
                if (tp6Var.C) {
                    return;
                }
                tp6Var.g(i);
                tp6Var.H = tp6Var.p(j);
                return;
            case ds7.P2 /* 186 */:
                tp6Var.h(i);
                tp6Var.B.p = (int) j;
                return;
            case ds7.r3 /* 215 */:
                tp6Var.h(i);
                tp6Var.B.d = (int) j;
                return;
            case ds7.G3 /* 231 */:
                tp6Var.T = tp6Var.p(j);
                return;
            case ds7.M3 /* 238 */:
                tp6Var.e0 = (int) j;
                return;
            case ds7.V3 /* 247 */:
                if (tp6Var.C) {
                    return;
                }
                tp6Var.g(i);
                tp6Var.I = (int) j;
                return;
            case ds7.Z3 /* 251 */:
                tp6Var.f0 = true;
                return;
            case 16871:
                tp6Var.h(i);
                tp6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw f38.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw f38.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw f38.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw f38.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw f38.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                tp6Var.E = j + tp6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                tp6Var.h(i);
                if (i3 == 0) {
                    tp6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    tp6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    tp6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        tp6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                tp6Var.h(i);
                tp6Var.B.r = (int) j;
                return;
            case 21682:
                tp6Var.h(i);
                tp6Var.B.t = (int) j;
                return;
            case 21690:
                tp6Var.h(i);
                tp6Var.B.s = (int) j;
                return;
            case 21930:
                tp6Var.h(i);
                tp6Var.B.a0 = j == 1;
                return;
            case 21938:
                tp6Var.h(i);
                tp6Var.B.q = (int) j;
                return;
            case 21998:
                tp6Var.h(i);
                tp6Var.B.h = (int) j;
                return;
            case 22186:
                tp6Var.h(i);
                tp6Var.B.U = j;
                return;
            case 22203:
                tp6Var.h(i);
                tp6Var.B.V = j;
                return;
            case 25188:
                tp6Var.h(i);
                tp6Var.B.R = (int) j;
                return;
            case 30114:
                tp6Var.g0 = j;
                return;
            case 30321:
                tp6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    tp6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    tp6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    tp6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        tp6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                tp6Var.h(i);
                tp6Var.B.g = (int) j;
                return;
            case 2807729:
                tp6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        tp6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            tp6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                tp6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        tp6Var.h(i);
                        int g = sn2.g((int) j);
                        if (g != -1) {
                            tp6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        tp6Var.h(i);
                        int f = sn2.f((int) j);
                        if (f != -1) {
                            tp6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        tp6Var.h(i);
                        tp6Var.B.D = (int) j;
                        return;
                    case 21949:
                        tp6Var.h(i);
                        tp6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // zv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0(Object obj) {
        Integer num = (Integer) obj;
        tk4 tk4Var = (tk4) this.b;
        Handler handler = tk4Var.B0;
        fw3 fw3Var = tk4Var.C0;
        handler.removeCallbacks(fw3Var);
        int intValue = num.intValue();
        if (tk4Var.G0 != null) {
            int i = tk4Var.D0.w;
            Context n = tk4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                tk4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    rk4.a(drawable);
                }
                tk4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = tk4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? tk4Var.E0 : tk4Var.F0);
        }
        handler.postDelayed(fw3Var, 2000L);
    }

    public final void F(el6 el6Var) {
        ql6 ql6Var = (ql6) this.b;
        boolean z = true;
        ql6Var.O = true;
        rl6 rl6Var = ql6Var.h0;
        rl6Var.K = false;
        rl6Var.B1(0, false);
        if (ol.M1()) {
            boolean z2 = rl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = rl6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || rl6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || rl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            nl6 nl6Var = ql6Var.a;
            if (nl6Var != null && "888".equals(nl6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (rl6Var.w) {
                rl6Var.r.clear();
                if (!z2) {
                    rl6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    rl6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    rl6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    rl6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!rl6Var.r.isEmpty()) {
                    SharedPreferences e1 = yg7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !rl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !rl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            rl6Var.getParentActivity().requestPermissions((String[]) rl6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                    alertDialog$Builder.j(of6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    pd pdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        pdVar.U = of6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        pdVar.U = of6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        pdVar.U = of6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = wtb.L5;
                    alertDialog$Builder.l(i2, 46, wtb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    rl6Var.h = rl6Var.showDialog(pdVar);
                    ql6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        pl6 pl6Var = new pl6((byte) 0, this, el6Var);
        int i4 = el6.G;
        el6Var.h.f(z, z);
        ol.e3(pl6Var, 400L);
    }

    public final void G(String str, Bitmap bitmap) {
        bt btVar = MediaMetadataCompat.d;
        if (!btVar.containsKey(str) || ((Integer) btVar.get(str)).intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            nf6.i(ig4.y("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void H(long j) {
        bt btVar = MediaMetadataCompat.d;
        if (!btVar.containsKey("android.media.metadata.DURATION") || ((Integer) btVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        } else {
            nf6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    @Override // ej8
    public final void J(s87 s87Var) {
        ((xhb) ((nb8) this.b).K1).f(false);
    }

    public final void K(String str, String str2) {
        bt btVar = MediaMetadataCompat.d;
        if (!btVar.containsKey(str) || ((Integer) btVar.get(str)).intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            nf6.i(ig4.y("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // b64
    public final j64 L() {
        return ((rgb) this.b).D0;
    }

    @Override // d28
    public final void M(float f) {
        jh8 jh8Var = (jh8) this.b;
        zb8.e(jh8Var.J1).k(String.valueOf(t11.a.indexOf(jh8Var.Q0.getCurrentBrush())), f);
        dmb dmbVar = jh8Var.E1;
        dmbVar.c = f;
        jh8Var.w0(dmbVar, null);
    }

    public final void N(long j, int i, long j2) {
        tp6 tp6Var = (tp6) this.b;
        tp6Var.q0.getClass();
        if (i == 128) {
            tp6Var.k(i).h = null;
            tp6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            tp6Var.f0 = false;
            tp6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            sp6 sp6Var = new sp6();
            sp6Var.o = -1;
            sp6Var.p = -1;
            sp6Var.q = -1;
            sp6Var.r = -1;
            sp6Var.s = -1;
            sp6Var.t = 0;
            sp6Var.u = -1;
            sp6Var.v = 0.0f;
            sp6Var.w = 0.0f;
            sp6Var.x = 0.0f;
            sp6Var.y = null;
            sp6Var.z = -1;
            sp6Var.A = -1;
            sp6Var.B = -1;
            sp6Var.C = -1;
            sp6Var.D = 1000;
            sp6Var.E = ds7.d3;
            sp6Var.F = -1.0f;
            sp6Var.G = -1.0f;
            sp6Var.H = -1.0f;
            sp6Var.I = -1.0f;
            sp6Var.J = -1.0f;
            sp6Var.K = -1.0f;
            sp6Var.L = -1.0f;
            sp6Var.M = -1.0f;
            sp6Var.N = -1.0f;
            sp6Var.O = -1.0f;
            sp6Var.Q = 1;
            sp6Var.R = -1;
            sp6Var.S = -1;
            sp6Var.T = 8000;
            sp6Var.U = 0L;
            sp6Var.V = 0L;
            sp6Var.X = false;
            sp6Var.b0 = true;
            sp6Var.c0 = "eng";
            tp6Var.B = sp6Var;
            sp6Var.a = tp6Var.y;
            return;
        }
        if (i == 187) {
            if (tp6Var.C) {
                return;
            }
            tp6Var.g(i);
            tp6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            tp6Var.D = -1;
            tp6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            tp6Var.h(i);
            tp6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = tp6Var.u;
            if (j3 != -1 && j3 != j) {
                throw f38.a("Multiple Segment elements not supported", null);
            }
            tp6Var.u = j;
            tp6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (tp6Var.C) {
                return;
            }
            tp6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (tp6Var.P == -1 || tp6Var.S) {
                tp6Var.m();
                return;
            } else {
                tp6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            pp6 pp6Var = new pp6();
            pp6Var.b = -9223372036854775807L;
            pp6Var.c = -9223372036854775807L;
            tp6Var.A = pp6Var;
            return;
        }
        if (i != 183 || tp6Var.C) {
            return;
        }
        tp6Var.g(i);
        tp6Var.I = -1;
        tp6Var.J = -1L;
        tp6Var.K = -1L;
    }

    public final void O(int i, String str) {
        tp6 tp6Var = (tp6) this.b;
        if (i == 133) {
            tp6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            tp6Var.h(i);
            tp6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                tp6Var.y = str.equals("webm");
                return;
            }
            throw f38.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            tp6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            tp6Var.h(i);
            tp6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            tp6Var.h(i);
            tp6Var.B.c0 = str;
        }
    }

    @Override // z53
    public final void Q() {
        id8 id8Var = ((jd8) this.b).a;
        if (id8Var != null) {
            ((uf8) id8Var).a.f0.invalidate();
        }
    }

    @Override // rk2
    public final boolean V0(float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        View view = null;
        gn6Var.P = null;
        int childCount = gn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = gn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || gn6Var.Q.contains(view)) ? false : true;
    }

    @Override // rk2
    public final boolean W0(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        ol.r(gn6Var.I);
        gn6Var.setSkipDrawSelector(true);
        gn6Var.m(true, false, f);
        gn6Var.invalidate();
        gn6Var.R.a(true, true);
        return true;
    }

    @Override // rk2
    public final boolean Y1() {
        return true;
    }

    @Override // ie8
    public final void b() {
        re8 re8Var = (re8) this.b;
        re8Var.a.c0();
        re8Var.b.c0();
    }

    @Override // z53
    public final void b0(boolean z) {
        ((jd8) this.b).c.setAspectLock(z);
    }

    @Override // w21
    public final void c(x21 x21Var, h21 h21Var, ss0 ss0Var, j62 j62Var) {
        ((aj8) this.b).g(true, h21Var, ss0Var, j62Var);
    }

    @Override // jq4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // uc8
    public final void d(ArrayList arrayList) {
        ((sr5) this.b).e(arrayList, false);
    }

    @Override // rk2
    public final boolean e0() {
        return false;
    }

    @Override // h09
    public final void f() {
        ((ju7) this.b).a();
    }

    @Override // ni4
    public final ByteBuffer g() {
        ms6 ms6Var = (ms6) this.b;
        ms6Var.p.c();
        return (ByteBuffer) ms6Var.p.f;
    }

    @Override // d28
    public final float get() {
        jh8 jh8Var = (jh8) this.b;
        t11 currentBrush = jh8Var.Q0.getCurrentBrush();
        int i = jh8Var.J1;
        return currentBrush == null ? zb8.e(i).i : zb8.e(i).f(String.valueOf(t11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // ni4
    public final float getBlurAngle() {
        return ((ms6) this.b).t;
    }

    @Override // ni4
    public final float getBlurExcludeBlurSize() {
        return ((ms6) this.b).s;
    }

    @Override // ni4
    public final PointF getBlurExcludePoint() {
        return ((ms6) this.b).r;
    }

    @Override // ni4
    public final float getBlurExcludeSize() {
        return ((ms6) this.b).q;
    }

    @Override // ni4
    public final int getBlurType() {
        return ((ms6) this.b).n;
    }

    @Override // d4a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // ni4
    public final float getContrastValue() {
        return z00.B(((ms6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // ni4
    public final float getEnhanceValue() {
        return ((ms6) this.b).a / 100.0f;
    }

    @Override // ni4
    public final float getExposureValue() {
        return ((ms6) this.b).c / 100.0f;
    }

    @Override // ni4
    public final float getFadeValue() {
        return ((ms6) this.b).g / 100.0f;
    }

    @Override // ni4
    public final float getGrainValue() {
        return (((ms6) this.b).m / 100.0f) * 0.04f;
    }

    @Override // ni4
    public final float getHighlightsValue() {
        return z00.z(((ms6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // rk2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // ni4
    public final float getSaturationValue() {
        float f = ((ms6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // ni4
    public final float getShadowsValue() {
        return z00.z(((ms6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // ni4
    public final float getSharpenValue() {
        return z00.B(((ms6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // ni4
    public final float getSoftenSkinValue() {
        return ((ms6) this.b).b / 100.0f;
    }

    @Override // ni4
    public final int getTintHighlightsColor() {
        return ((ms6) this.b).i;
    }

    @Override // ni4
    public final float getTintHighlightsIntensityValue() {
        return ((ms6) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // ni4
    public final int getTintShadowsColor() {
        return ((ms6) this.b).h;
    }

    @Override // ni4
    public final float getTintShadowsIntensityValue() {
        return ((ms6) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // ni4
    public final float getVignetteValue() {
        return ((ms6) this.b).l / 100.0f;
    }

    @Override // ni4
    public final float getWarmthValue() {
        return ((ms6) this.b).e / 100.0f;
    }

    @Override // r9
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        bt4 bt4Var = (bt4) this.b;
        xs4 xs4Var = (xs4) bt4Var.F.pollLast();
        if (xs4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = xs4Var.a;
        int i = xs4Var.b;
        yr4 n = bt4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // rk2
    public final void i(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        gn6Var.m(false, true, f);
        ol.e3(gn6Var.I, 450L);
        View view2 = gn6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        gn6Var.P = null;
        gn6Var.invalidate();
        gn6Var.R.a(false, true);
    }

    @Override // d4a
    public final int i0() {
        return 0;
    }

    @Override // rkc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // b64
    public final void j() {
        rgb rgbVar = (rgb) this.b;
        rgbVar.E0(null, true);
        if (rgbVar.G0) {
            nhb nhbVar = rgbVar.y2;
            nhbVar.d1.f.l();
            nhbVar.l0(-1, false, true);
            rgbVar.G0 = false;
        }
        rgbVar.P0(false);
    }

    @Override // g03
    public final void k(d03 d03Var) {
        tp7 tp7Var = (tp7) this.b;
        tp7Var.t1 = true;
        String str = d03Var.c;
        tp7Var.D1.setText(str);
        tp7Var.B0(str, d03Var);
        tp7Var.t1 = false;
        ol.e3(new nf7(this, (byte) 8), 300L);
        tp7Var.F1.requestFocus();
        sp7 sp7Var = tp7Var.F1;
        sp7Var.setSelection(sp7Var.length());
    }

    @Override // ni4
    public final boolean l() {
        return false;
    }

    @Override // d4a
    public final void n(boolean z, float f) {
        lc6 lc6Var = (lc6) this.b;
        nc6 nc6Var = lc6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != fc6.c()) {
            fc6.g = yze.b(round, 0, 100);
            fc6.k();
            fc6.d(false);
            nc6Var.d0();
            ArrayList arrayList = nc6Var.s;
            if (arrayList.isEmpty()) {
                nc6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new hc6(2, 0, 0, 0, fc6.c() <= 0 ? of6.M0(2131748614, null) : fc6.c() >= 100 ? of6.M0(2131748613, null) : of6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(fc6.c())))));
                nc6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    lc6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // ej8
    public final void o(s87 s87Var) {
        ((xhb) ((nb8) this.b).K1).f(true);
    }

    @Override // emc
    public final void onFirstFrameRendered() {
        zq6 zq6Var = (zq6) this.b;
        Surface surface = zq6Var.v1;
        if (surface != null) {
            zq6Var.c1.t(surface);
            zq6Var.y1 = true;
        }
    }

    @Override // emc
    public final void p() {
        zq6 zq6Var = (zq6) this.b;
        if (zq6Var.v1 != null) {
            zq6Var.Y0(0, 1);
        }
    }

    @Override // w21
    public final void q(x21 x21Var, h21 h21Var, i21 i21Var, sw swVar) {
        ((aj8) this.b).g(false, h21Var, i21Var, swVar);
    }

    @Override // ni4
    public final boolean r() {
        return !((ms6) this.b).p.r();
    }

    @Override // z53
    public final void r0(boolean z) {
        id8 id8Var = ((jd8) this.b).a;
        if (id8Var != null) {
            ((uf8) id8Var).b(z);
        }
    }

    @Override // rk2
    public final void s(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        gn6Var.m(false, true, f);
        ol.e3(gn6Var.I, 450L);
        gn6Var.P = null;
        gn6Var.invalidate();
        gn6Var.R.a(false, true);
    }

    @Override // ej8
    public final TextureView t() {
        return null;
    }

    @Override // ie8
    public final void v(String str) {
        ((re8) this.b).m0(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw f38.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(int i, int i2, bd3 bd3Var) {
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
        tp6 tp6Var = (tp6) this.b;
        cjc cjcVar = tp6Var.b;
        SparseArray sparseArray = tp6Var.c;
        c38 c38Var = tp6Var.m;
        c38 c38Var2 = tp6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (tp6Var.V == 2) {
                    sp6 sp6Var = (sp6) sparseArray.get(tp6Var.b0);
                    int i12 = tp6Var.e0;
                    c38 c38Var3 = tp6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(sp6Var.c)) {
                        bd3Var.l(i2, false);
                        return;
                    }
                    c38Var3.K(i2);
                    bd3Var.c(c38Var3.a, 0, i2, false);
                    if (tp6Var.f) {
                        return;
                    }
                    byte[] bArr = c38Var3.a;
                    byte[] bArr2 = im2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        c38Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                tp6Var.h(i);
                sp6 sp6Var2 = tp6Var.B;
                int i14 = sp6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    bd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                sp6Var2.P = bArr3;
                bd3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                tp6Var.h(i);
                byte[] bArr4 = new byte[i2];
                tp6Var.B.k = bArr4;
                bd3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                bd3Var.c(bArr5, 0, i2, false);
                tp6Var.h(i);
                tp6Var.B.l = new t7c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(c38Var.a, (byte) 0);
                bd3Var.c(c38Var.a, 4 - i2, i2, false);
                c38Var.N(0);
                tp6Var.D = (int) c38Var.C();
                return;
            }
            if (i == 25506) {
                tp6Var.h(i);
                byte[] bArr6 = new byte[i2];
                tp6Var.B.m = bArr6;
                bd3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw f38.a("Unexpected id: " + i, null);
            }
            tp6Var.h(i);
            byte[] bArr7 = new byte[i2];
            tp6Var.B.y = bArr7;
            bd3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (tp6Var.V == 0) {
            tp6Var.b0 = (int) cjcVar.e(bd3Var, false, true, 8);
            tp6Var.c0 = cjcVar.b;
            tp6Var.X = -9223372036854775807L;
            tp6Var.V = (byte) 1;
            c38Var2.K(0);
        }
        sp6 sp6Var3 = (sp6) sparseArray.get(tp6Var.b0);
        if (sp6Var3 == null) {
            bd3Var.l(i2 - tp6Var.c0, false);
            tp6Var.V = (byte) 0;
            return;
        }
        sp6Var3.d0.getClass();
        if (tp6Var.V == 1) {
            tp6Var.n(bd3Var, 3);
            int i16 = (c38Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                tp6Var.Z = 1;
                int[] iArr2 = tp6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                tp6Var.a0 = iArr2;
                iArr2[0] = (i2 - tp6Var.c0) - 3;
            } else {
                tp6Var.n(bd3Var, 4);
                int i17 = (c38Var2.a[3] & ds7.d4) + 1;
                tp6Var.Z = i17;
                int[] iArr3 = tp6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                tp6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - tp6Var.c0) - 4;
                    int i19 = tp6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = tp6Var.Z - 1;
                        iArr = tp6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            tp6Var.n(bd3Var, i9);
                            int i23 = c38Var2.a[i22] & 255;
                            int[] iArr4 = tp6Var.a0;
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
                    iArr[i8] = ig4.f(i2, tp6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw f38.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = tp6Var.Z - 1;
                        int[] iArr5 = tp6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = ig4.f(i2, tp6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        tp6Var.n(bd3Var, i28);
                        if (c38Var2.a[i26] == 0) {
                            throw f38.a("No valid varint length mask found", null);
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
                            if ((c38Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                tp6Var.n(bd3Var, i7);
                                b2 = b3;
                                j = c38Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (c38Var2.a[i28] & 255);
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
                        int[] iArr6 = tp6Var.a0;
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
            byte[] bArr8 = c38Var2.a;
            tp6Var.W = tp6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + tp6Var.T;
            tp6Var.d0 = (sp6Var3.f == 1 || (i == 163 && (c38Var2.a[b] & 128) == 128)) ? 1 : i4;
            tp6Var.V = b;
            tp6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = tp6Var.Y;
                if (i32 >= tp6Var.Z) {
                    tp6Var.V = (byte) 0;
                    return;
                } else {
                    tp6Var.i(sp6Var3, ((tp6Var.Y * sp6Var3.g) / 1000) + tp6Var.W, tp6Var.d0, tp6Var.r(bd3Var, sp6Var3, tp6Var.a0[i32], false), 0);
                    tp6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = tp6Var.Y;
                if (i33 >= tp6Var.Z) {
                    return;
                }
                int[] iArr7 = tp6Var.a0;
                iArr7[i33] = tp6Var.r(bd3Var, sp6Var3, iArr7[i33], true);
                tp6Var.Y++;
            }
        }
    }

    @Override // emc
    public final void y() {
        x84 x84Var = ((zq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // z53
    public final void y0() {
        id8 id8Var = ((jd8) this.b).a;
        if (id8Var != null) {
            PhotoViewer photoViewer = ((uf8) id8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final e45 z() {
        l36 l36Var = (l36) this.b;
        u2f.j("no included points", !Double.isNaN(l36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(l36Var.b, l36Var.d), new LatLng(l36Var.c, l36Var.e));
        e45 e45Var = new e45();
        e45Var.a = latLngBounds;
        return e45Var;
    }

    @Override // rk2
    public final void p0() {
    }

    @Override // oja
    public final void u() {
    }

    @Override // d4a
    public final void x() {
    }

    @Override // rk2
    public final void x0() {
    }

    @Override // emc
    public final void a(hmc hmcVar) {
    }

    @Override // h09
    public final void e(su7 su7Var) {
    }

    public /* synthetic */ nz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public nz3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    @Override // rk2
    public final void I(float f, float f2) {
    }

    @Override // rk2
    public final void m(float f, float f2) {
    }

    public nz3(EditText editText) {
        this.a = (byte) 0;
        this.b = new m17(editText, (byte) 24);
    }

    public nz3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public nz3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 20;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        n17.E(bundle);
    }

    @Override // d29
    public final Object get() {
        switch (this.a) {
            case 1:
                return new z64((e29) ((iu5) this.b).a);
            default:
                return this.b;
        }
    }
}
