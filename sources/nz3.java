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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nz3 implements d29, oi4, aw7, kq4, r9, qn5, pja, vc8, e29, e28, e4a, rk2, fmc, g03, i09, b64, fj8, z53, je8, skc, w21 {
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

    @Override // kq4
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

    @Override // vc8
    public final void B() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((tr5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final nz3 C(vn5 vn5Var) {
        m36 m36Var = (m36) this.b;
        LatLng latLng = new LatLng(vn5Var.a, vn5Var.b);
        m36Var.getClass();
        double d = m36Var.b;
        double d2 = latLng.a;
        m36Var.b = Math.min(d, d2);
        m36Var.c = Math.max(m36Var.c, d2);
        boolean isNaN = Double.isNaN(m36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            m36Var.d = d3;
            m36Var.e = d3;
            return this;
        }
        double d4 = m36Var.d;
        double d5 = m36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                m36Var.d = d3;
                return this;
            }
            m36Var.e = d3;
        }
        return this;
    }

    @Override // pja
    public final boolean D() {
        if (!ol.D3()) {
            return true;
        }
        ((ed5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // rk2
    public final void D1(View view, float f, float f2) {
        hn6 hn6Var = (hn6) this.b;
        hn6.n(view, f, f2);
        hn6Var.m(false, false, f);
        hn6Var.invalidate();
    }

    public final void E(int i, long j) {
        up6 up6Var = (up6) this.b;
        if (i == 136) {
            up6Var.h(i);
            up6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            up6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            up6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            up6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (up6Var.C) {
                return;
            }
            up6Var.g(i);
            if (up6Var.K == -1) {
                up6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (up6Var.C) {
                return;
            }
            up6Var.g(i);
            if (up6Var.J == -1) {
                up6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw g38.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw g38.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            up6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            up6Var.h(i);
            up6Var.B.e = j;
            return;
        }
        switch (i) {
            case es7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    up6Var.h(i);
                    up6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    up6Var.h(i);
                    up6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    up6Var.h(i);
                    up6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    up6Var.h(i);
                    up6Var.B.f = -1;
                    return;
                } else {
                    up6Var.h(i);
                    up6Var.B.f = 5;
                    return;
                }
            case es7.h2 /* 152 */:
                up6Var.k(i).d = j == 1;
                return;
            case es7.k2 /* 155 */:
                up6Var.X = up6Var.p(j);
                return;
            case es7.o2 /* 159 */:
                up6Var.h(i);
                up6Var.B.Q = (int) j;
                return;
            case es7.F2 /* 176 */:
                up6Var.h(i);
                up6Var.B.o = (int) j;
                return;
            case es7.I2 /* 179 */:
                if (up6Var.C) {
                    return;
                }
                up6Var.g(i);
                up6Var.H = up6Var.p(j);
                return;
            case es7.P2 /* 186 */:
                up6Var.h(i);
                up6Var.B.p = (int) j;
                return;
            case es7.r3 /* 215 */:
                up6Var.h(i);
                up6Var.B.d = (int) j;
                return;
            case es7.G3 /* 231 */:
                up6Var.T = up6Var.p(j);
                return;
            case es7.M3 /* 238 */:
                up6Var.e0 = (int) j;
                return;
            case es7.V3 /* 247 */:
                if (up6Var.C) {
                    return;
                }
                up6Var.g(i);
                up6Var.I = (int) j;
                return;
            case es7.Z3 /* 251 */:
                up6Var.f0 = true;
                return;
            case 16871:
                up6Var.h(i);
                up6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw g38.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw g38.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw g38.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw g38.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw g38.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                up6Var.E = j + up6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                up6Var.h(i);
                if (i3 == 0) {
                    up6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    up6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    up6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        up6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                up6Var.h(i);
                up6Var.B.r = (int) j;
                return;
            case 21682:
                up6Var.h(i);
                up6Var.B.t = (int) j;
                return;
            case 21690:
                up6Var.h(i);
                up6Var.B.s = (int) j;
                return;
            case 21930:
                up6Var.h(i);
                up6Var.B.a0 = j == 1;
                return;
            case 21938:
                up6Var.h(i);
                up6Var.B.q = (int) j;
                return;
            case 21998:
                up6Var.h(i);
                up6Var.B.h = (int) j;
                return;
            case 22186:
                up6Var.h(i);
                up6Var.B.U = j;
                return;
            case 22203:
                up6Var.h(i);
                up6Var.B.V = j;
                return;
            case 25188:
                up6Var.h(i);
                up6Var.B.R = (int) j;
                return;
            case 30114:
                up6Var.g0 = j;
                return;
            case 30321:
                up6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    up6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    up6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    up6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        up6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                up6Var.h(i);
                up6Var.B.g = (int) j;
                return;
            case 2807729:
                up6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        up6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            up6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                up6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        up6Var.h(i);
                        int g = sn2.g((int) j);
                        if (g != -1) {
                            up6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        up6Var.h(i);
                        int f = sn2.f((int) j);
                        if (f != -1) {
                            up6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        up6Var.h(i);
                        up6Var.B.D = (int) j;
                        return;
                    case 21949:
                        up6Var.h(i);
                        up6Var.B.E = (int) j;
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
    @Override // aw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0(Object obj) {
        Integer num = (Integer) obj;
        uk4 uk4Var = (uk4) this.b;
        Handler handler = uk4Var.B0;
        fw3 fw3Var = uk4Var.C0;
        handler.removeCallbacks(fw3Var);
        int intValue = num.intValue();
        if (uk4Var.G0 != null) {
            int i = uk4Var.D0.w;
            Context n = uk4Var.n();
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
                uk4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    sk4.a(drawable);
                }
                uk4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = uk4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? uk4Var.E0 : uk4Var.F0);
        }
        handler.postDelayed(fw3Var, 2000L);
    }

    public final void F(fl6 fl6Var) {
        rl6 rl6Var = (rl6) this.b;
        boolean z = true;
        rl6Var.O = true;
        sl6 sl6Var = rl6Var.h0;
        sl6Var.K = false;
        sl6Var.B1(0, false);
        if (ol.M1()) {
            boolean z2 = sl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = sl6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || sl6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || sl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            ol6 ol6Var = rl6Var.a;
            if (ol6Var != null && "888".equals(ol6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (sl6Var.w) {
                sl6Var.r.clear();
                if (!z2) {
                    sl6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    sl6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    sl6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    sl6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!sl6Var.r.isEmpty()) {
                    SharedPreferences e1 = zg7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !sl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !sl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            sl6Var.getParentActivity().requestPermissions((String[]) sl6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                    alertDialog$Builder.j(pf6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    pd pdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        pdVar.U = pf6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        pdVar.U = pf6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        pdVar.U = pf6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = xtb.L5;
                    alertDialog$Builder.l(i2, 46, xtb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    sl6Var.h = sl6Var.showDialog(pdVar);
                    rl6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        ql6 ql6Var = new ql6((byte) 0, this, fl6Var);
        int i4 = fl6.G;
        fl6Var.h.f(z, z);
        ol.e3(ql6Var, 400L);
    }

    public final void G(String str, Bitmap bitmap) {
        bt btVar = MediaMetadataCompat.d;
        if (!btVar.containsKey(str) || ((Integer) btVar.get(str)).intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            of6.i(jg4.y("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void H(long j) {
        bt btVar = MediaMetadataCompat.d;
        if (!btVar.containsKey("android.media.metadata.DURATION") || ((Integer) btVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        } else {
            of6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    @Override // fj8
    public final void J(t87 t87Var) {
        ((yhb) ((ob8) this.b).K1).f(false);
    }

    public final void K(String str, String str2) {
        bt btVar = MediaMetadataCompat.d;
        if (!btVar.containsKey(str) || ((Integer) btVar.get(str)).intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            of6.i(jg4.y("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // b64
    public final j64 L() {
        return ((sgb) this.b).D0;
    }

    @Override // e28
    public final void M(float f) {
        kh8 kh8Var = (kh8) this.b;
        ac8.e(kh8Var.J1).k(String.valueOf(t11.a.indexOf(kh8Var.Q0.getCurrentBrush())), f);
        emb embVar = kh8Var.E1;
        embVar.c = f;
        kh8Var.w0(embVar, null);
    }

    public final void N(long j, int i, long j2) {
        up6 up6Var = (up6) this.b;
        up6Var.q0.getClass();
        if (i == 128) {
            up6Var.k(i).h = null;
            up6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            up6Var.f0 = false;
            up6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            tp6 tp6Var = new tp6();
            tp6Var.o = -1;
            tp6Var.p = -1;
            tp6Var.q = -1;
            tp6Var.r = -1;
            tp6Var.s = -1;
            tp6Var.t = 0;
            tp6Var.u = -1;
            tp6Var.v = 0.0f;
            tp6Var.w = 0.0f;
            tp6Var.x = 0.0f;
            tp6Var.y = null;
            tp6Var.z = -1;
            tp6Var.A = -1;
            tp6Var.B = -1;
            tp6Var.C = -1;
            tp6Var.D = 1000;
            tp6Var.E = es7.d3;
            tp6Var.F = -1.0f;
            tp6Var.G = -1.0f;
            tp6Var.H = -1.0f;
            tp6Var.I = -1.0f;
            tp6Var.J = -1.0f;
            tp6Var.K = -1.0f;
            tp6Var.L = -1.0f;
            tp6Var.M = -1.0f;
            tp6Var.N = -1.0f;
            tp6Var.O = -1.0f;
            tp6Var.Q = 1;
            tp6Var.R = -1;
            tp6Var.S = -1;
            tp6Var.T = 8000;
            tp6Var.U = 0L;
            tp6Var.V = 0L;
            tp6Var.X = false;
            tp6Var.b0 = true;
            tp6Var.c0 = "eng";
            up6Var.B = tp6Var;
            tp6Var.a = up6Var.y;
            return;
        }
        if (i == 187) {
            if (up6Var.C) {
                return;
            }
            up6Var.g(i);
            up6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            up6Var.D = -1;
            up6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            up6Var.h(i);
            up6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = up6Var.u;
            if (j3 != -1 && j3 != j) {
                throw g38.a("Multiple Segment elements not supported", null);
            }
            up6Var.u = j;
            up6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (up6Var.C) {
                return;
            }
            up6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (up6Var.P == -1 || up6Var.S) {
                up6Var.m();
                return;
            } else {
                up6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            qp6 qp6Var = new qp6();
            qp6Var.b = -9223372036854775807L;
            qp6Var.c = -9223372036854775807L;
            up6Var.A = qp6Var;
            return;
        }
        if (i != 183 || up6Var.C) {
            return;
        }
        up6Var.g(i);
        up6Var.I = -1;
        up6Var.J = -1L;
        up6Var.K = -1L;
    }

    public final void O(int i, String str) {
        up6 up6Var = (up6) this.b;
        if (i == 133) {
            up6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            up6Var.h(i);
            up6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                up6Var.y = str.equals("webm");
                return;
            }
            throw g38.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            up6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            up6Var.h(i);
            up6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            up6Var.h(i);
            up6Var.B.c0 = str;
        }
    }

    @Override // z53
    public final void Q() {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            ((vf8) jd8Var).a.f0.invalidate();
        }
    }

    @Override // rk2
    public final boolean V0(float f, float f2) {
        hn6 hn6Var = (hn6) this.b;
        View view = null;
        hn6Var.P = null;
        int childCount = hn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = hn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || hn6Var.Q.contains(view)) ? false : true;
    }

    @Override // rk2
    public final boolean W0(View view, float f, float f2) {
        hn6 hn6Var = (hn6) this.b;
        hn6.n(view, f, f2);
        ol.r(hn6Var.I);
        hn6Var.setSkipDrawSelector(true);
        hn6Var.m(true, false, f);
        hn6Var.invalidate();
        hn6Var.R.a(true, true);
        return true;
    }

    @Override // rk2
    public final boolean Y1() {
        return true;
    }

    @Override // je8
    public final void b() {
        se8 se8Var = (se8) this.b;
        se8Var.a.c0();
        se8Var.b.c0();
    }

    @Override // z53
    public final void b0(boolean z) {
        ((kd8) this.b).c.setAspectLock(z);
    }

    @Override // w21
    public final void c(x21 x21Var, h21 h21Var, ss0 ss0Var, j62 j62Var) {
        ((bj8) this.b).g(true, h21Var, ss0Var, j62Var);
    }

    @Override // kq4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // vc8
    public final void d(ArrayList arrayList) {
        ((tr5) this.b).e(arrayList, false);
    }

    @Override // rk2
    public final boolean e0() {
        return false;
    }

    @Override // i09
    public final void f() {
        ((ku7) this.b).a();
    }

    @Override // oi4
    public final ByteBuffer g() {
        ns6 ns6Var = (ns6) this.b;
        ns6Var.p.c();
        return (ByteBuffer) ns6Var.p.f;
    }

    @Override // e28
    public final float get() {
        kh8 kh8Var = (kh8) this.b;
        t11 currentBrush = kh8Var.Q0.getCurrentBrush();
        int i = kh8Var.J1;
        return currentBrush == null ? ac8.e(i).i : ac8.e(i).f(String.valueOf(t11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // oi4
    public final float getBlurAngle() {
        return ((ns6) this.b).t;
    }

    @Override // oi4
    public final float getBlurExcludeBlurSize() {
        return ((ns6) this.b).s;
    }

    @Override // oi4
    public final PointF getBlurExcludePoint() {
        return ((ns6) this.b).r;
    }

    @Override // oi4
    public final float getBlurExcludeSize() {
        return ((ns6) this.b).q;
    }

    @Override // oi4
    public final int getBlurType() {
        return ((ns6) this.b).n;
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // oi4
    public final float getContrastValue() {
        return z00.B(((ns6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // oi4
    public final float getEnhanceValue() {
        return ((ns6) this.b).a / 100.0f;
    }

    @Override // oi4
    public final float getExposureValue() {
        return ((ns6) this.b).c / 100.0f;
    }

    @Override // oi4
    public final float getFadeValue() {
        return ((ns6) this.b).g / 100.0f;
    }

    @Override // oi4
    public final float getGrainValue() {
        return (((ns6) this.b).m / 100.0f) * 0.04f;
    }

    @Override // oi4
    public final float getHighlightsValue() {
        return z00.z(((ns6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // rk2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // oi4
    public final float getSaturationValue() {
        float f = ((ns6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // oi4
    public final float getShadowsValue() {
        return z00.z(((ns6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // oi4
    public final float getSharpenValue() {
        return z00.B(((ns6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // oi4
    public final float getSoftenSkinValue() {
        return ((ns6) this.b).b / 100.0f;
    }

    @Override // oi4
    public final int getTintHighlightsColor() {
        return ((ns6) this.b).i;
    }

    @Override // oi4
    public final float getTintHighlightsIntensityValue() {
        return ((ns6) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // oi4
    public final int getTintShadowsColor() {
        return ((ns6) this.b).h;
    }

    @Override // oi4
    public final float getTintShadowsIntensityValue() {
        return ((ns6) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // oi4
    public final float getVignetteValue() {
        return ((ns6) this.b).l / 100.0f;
    }

    @Override // oi4
    public final float getWarmthValue() {
        return ((ns6) this.b).e / 100.0f;
    }

    @Override // r9
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        ct4 ct4Var = (ct4) this.b;
        ys4 ys4Var = (ys4) ct4Var.F.pollLast();
        if (ys4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ys4Var.a;
        int i = ys4Var.b;
        zr4 n = ct4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // rk2
    public final void i(View view, float f, float f2) {
        hn6 hn6Var = (hn6) this.b;
        hn6.n(view, f, f2);
        hn6Var.m(false, true, f);
        ol.e3(hn6Var.I, 450L);
        View view2 = hn6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        hn6Var.P = null;
        hn6Var.invalidate();
        hn6Var.R.a(false, true);
    }

    @Override // e4a
    public final int i0() {
        return 0;
    }

    @Override // skc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // b64
    public final void j() {
        sgb sgbVar = (sgb) this.b;
        sgbVar.E0(null, true);
        if (sgbVar.G0) {
            ohb ohbVar = sgbVar.y2;
            ohbVar.d1.f.l();
            ohbVar.l0(-1, false, true);
            sgbVar.G0 = false;
        }
        sgbVar.P0(false);
    }

    @Override // g03
    public final void k(d03 d03Var) {
        up7 up7Var = (up7) this.b;
        up7Var.t1 = true;
        String str = d03Var.c;
        up7Var.D1.setText(str);
        up7Var.B0(str, d03Var);
        up7Var.t1 = false;
        ol.e3(new of7(this, (byte) 8), 300L);
        up7Var.F1.requestFocus();
        tp7 tp7Var = up7Var.F1;
        tp7Var.setSelection(tp7Var.length());
    }

    @Override // oi4
    public final boolean l() {
        return false;
    }

    @Override // e4a
    public final void n(boolean z, float f) {
        mc6 mc6Var = (mc6) this.b;
        oc6 oc6Var = mc6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != gc6.c()) {
            gc6.g = zze.b(round, 0, 100);
            gc6.k();
            gc6.d(false);
            oc6Var.d0();
            ArrayList arrayList = oc6Var.s;
            if (arrayList.isEmpty()) {
                oc6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new ic6(2, 0, 0, 0, gc6.c() <= 0 ? pf6.M0(2131748614, null) : gc6.c() >= 100 ? pf6.M0(2131748613, null) : pf6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(gc6.c())))));
                oc6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    mc6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // fj8
    public final void o(t87 t87Var) {
        ((yhb) ((ob8) this.b).K1).f(true);
    }

    @Override // fmc
    public final void onFirstFrameRendered() {
        ar6 ar6Var = (ar6) this.b;
        Surface surface = ar6Var.v1;
        if (surface != null) {
            ar6Var.c1.t(surface);
            ar6Var.y1 = true;
        }
    }

    @Override // fmc
    public final void p() {
        ar6 ar6Var = (ar6) this.b;
        if (ar6Var.v1 != null) {
            ar6Var.Y0(0, 1);
        }
    }

    @Override // w21
    public final void q(x21 x21Var, h21 h21Var, i21 i21Var, sw swVar) {
        ((bj8) this.b).g(false, h21Var, i21Var, swVar);
    }

    @Override // oi4
    public final boolean r() {
        return !((ns6) this.b).p.r();
    }

    @Override // z53
    public final void r0(boolean z) {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            ((vf8) jd8Var).b(z);
        }
    }

    @Override // rk2
    public final void s(View view, float f, float f2) {
        hn6 hn6Var = (hn6) this.b;
        hn6.n(view, f, f2);
        hn6Var.m(false, true, f);
        ol.e3(hn6Var.I, 450L);
        hn6Var.P = null;
        hn6Var.invalidate();
        hn6Var.R.a(false, true);
    }

    @Override // fj8
    public final TextureView t() {
        return null;
    }

    @Override // je8
    public final void v(String str) {
        ((se8) this.b).m0(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw g38.a("EBML lacing sample size out of range.", null);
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
        up6 up6Var = (up6) this.b;
        djc djcVar = up6Var.b;
        SparseArray sparseArray = up6Var.c;
        d38 d38Var = up6Var.m;
        d38 d38Var2 = up6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (up6Var.V == 2) {
                    tp6 tp6Var = (tp6) sparseArray.get(up6Var.b0);
                    int i12 = up6Var.e0;
                    d38 d38Var3 = up6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(tp6Var.c)) {
                        bd3Var.l(i2, false);
                        return;
                    }
                    d38Var3.K(i2);
                    bd3Var.c(d38Var3.a, 0, i2, false);
                    if (up6Var.f) {
                        return;
                    }
                    byte[] bArr = d38Var3.a;
                    byte[] bArr2 = im2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        d38Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                up6Var.h(i);
                tp6 tp6Var2 = up6Var.B;
                int i14 = tp6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    bd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                tp6Var2.P = bArr3;
                bd3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                up6Var.h(i);
                byte[] bArr4 = new byte[i2];
                up6Var.B.k = bArr4;
                bd3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                bd3Var.c(bArr5, 0, i2, false);
                up6Var.h(i);
                up6Var.B.l = new u7c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(d38Var.a, (byte) 0);
                bd3Var.c(d38Var.a, 4 - i2, i2, false);
                d38Var.N(0);
                up6Var.D = (int) d38Var.C();
                return;
            }
            if (i == 25506) {
                up6Var.h(i);
                byte[] bArr6 = new byte[i2];
                up6Var.B.m = bArr6;
                bd3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw g38.a("Unexpected id: " + i, null);
            }
            up6Var.h(i);
            byte[] bArr7 = new byte[i2];
            up6Var.B.y = bArr7;
            bd3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (up6Var.V == 0) {
            up6Var.b0 = (int) djcVar.e(bd3Var, false, true, 8);
            up6Var.c0 = djcVar.b;
            up6Var.X = -9223372036854775807L;
            up6Var.V = (byte) 1;
            d38Var2.K(0);
        }
        tp6 tp6Var3 = (tp6) sparseArray.get(up6Var.b0);
        if (tp6Var3 == null) {
            bd3Var.l(i2 - up6Var.c0, false);
            up6Var.V = (byte) 0;
            return;
        }
        tp6Var3.d0.getClass();
        if (up6Var.V == 1) {
            up6Var.n(bd3Var, 3);
            int i16 = (d38Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                up6Var.Z = 1;
                int[] iArr2 = up6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                up6Var.a0 = iArr2;
                iArr2[0] = (i2 - up6Var.c0) - 3;
            } else {
                up6Var.n(bd3Var, 4);
                int i17 = (d38Var2.a[3] & es7.d4) + 1;
                up6Var.Z = i17;
                int[] iArr3 = up6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                up6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - up6Var.c0) - 4;
                    int i19 = up6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = up6Var.Z - 1;
                        iArr = up6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            up6Var.n(bd3Var, i9);
                            int i23 = d38Var2.a[i22] & 255;
                            int[] iArr4 = up6Var.a0;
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
                    iArr[i8] = jg4.f(i2, up6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw g38.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = up6Var.Z - 1;
                        int[] iArr5 = up6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = jg4.f(i2, up6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        up6Var.n(bd3Var, i28);
                        if (d38Var2.a[i26] == 0) {
                            throw g38.a("No valid varint length mask found", null);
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
                            if ((d38Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                up6Var.n(bd3Var, i7);
                                b2 = b3;
                                j = d38Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (d38Var2.a[i28] & 255);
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
                        int[] iArr6 = up6Var.a0;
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
            byte[] bArr8 = d38Var2.a;
            up6Var.W = up6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + up6Var.T;
            up6Var.d0 = (tp6Var3.f == 1 || (i == 163 && (d38Var2.a[b] & 128) == 128)) ? 1 : i4;
            up6Var.V = b;
            up6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = up6Var.Y;
                if (i32 >= up6Var.Z) {
                    up6Var.V = (byte) 0;
                    return;
                } else {
                    up6Var.i(tp6Var3, ((up6Var.Y * tp6Var3.g) / 1000) + up6Var.W, up6Var.d0, up6Var.r(bd3Var, tp6Var3, up6Var.a0[i32], false), 0);
                    up6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = up6Var.Y;
                if (i33 >= up6Var.Z) {
                    return;
                }
                int[] iArr7 = up6Var.a0;
                iArr7[i33] = up6Var.r(bd3Var, tp6Var3, iArr7[i33], true);
                up6Var.Y++;
            }
        }
    }

    @Override // fmc
    public final void y() {
        x84 x84Var = ((ar6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // z53
    public final void y0() {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            PhotoViewer photoViewer = ((vf8) jd8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final f45 z() {
        m36 m36Var = (m36) this.b;
        v2f.j("no included points", !Double.isNaN(m36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(m36Var.b, m36Var.d), new LatLng(m36Var.c, m36Var.e));
        f45 f45Var = new f45();
        f45Var.a = latLngBounds;
        return f45Var;
    }

    @Override // rk2
    public final void p0() {
    }

    @Override // pja
    public final void u() {
    }

    @Override // e4a
    public final void x() {
    }

    @Override // rk2
    public final void x0() {
    }

    @Override // fmc
    public final void a(imc imcVar) {
    }

    @Override // i09
    public final void e(tu7 tu7Var) {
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
        this.b = new n17(editText, (byte) 24);
    }

    public nz3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public nz3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 20;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        o17.E(bundle);
    }

    @Override // e29
    public final Object get() {
        switch (this.a) {
            case 1:
                return new z64((f29) ((ju5) this.b).a);
            default:
                return this.b;
        }
    }
}
