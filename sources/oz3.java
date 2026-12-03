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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oz3 implements d29, oi4, aw7, lq4, r9, rn5, pja, vc8, e29, e28, e4a, sk2, fmc, h03, j09, c64, fj8, a63, je8, skc, x21 {
    public final /* synthetic */ byte a;
    public Object b;

    public oz3(byte b) {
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

    @Override // lq4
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
            ((ur5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final oz3 C(wn5 wn5Var) {
        n36 n36Var = (n36) this.b;
        LatLng latLng = new LatLng(wn5Var.a, wn5Var.b);
        n36Var.getClass();
        double d = n36Var.b;
        double d2 = latLng.a;
        n36Var.b = Math.min(d, d2);
        n36Var.c = Math.max(n36Var.c, d2);
        boolean isNaN = Double.isNaN(n36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            n36Var.d = d3;
            n36Var.e = d3;
            return this;
        }
        double d4 = n36Var.d;
        double d5 = n36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                n36Var.d = d3;
                return this;
            }
            n36Var.e = d3;
        }
        return this;
    }

    @Override // pja
    public final boolean D() {
        if (!pl.E3()) {
            return true;
        }
        ((fd5) this.b).X0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // sk2
    public final void D1(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        in6Var.m(false, false, f);
        in6Var.invalidate();
    }

    public final void E(int i, long j) {
        vp6 vp6Var = (vp6) this.b;
        if (i == 136) {
            vp6Var.h(i);
            vp6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            vp6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            vp6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            vp6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (vp6Var.C) {
                return;
            }
            vp6Var.g(i);
            if (vp6Var.K == -1) {
                vp6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (vp6Var.C) {
                return;
            }
            vp6Var.g(i);
            if (vp6Var.J == -1) {
                vp6Var.J = j;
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
            vp6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            vp6Var.h(i);
            vp6Var.B.e = j;
            return;
        }
        switch (i) {
            case es7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    vp6Var.h(i);
                    vp6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    vp6Var.h(i);
                    vp6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    vp6Var.h(i);
                    vp6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    vp6Var.h(i);
                    vp6Var.B.f = -1;
                    return;
                } else {
                    vp6Var.h(i);
                    vp6Var.B.f = 5;
                    return;
                }
            case es7.h2 /* 152 */:
                vp6Var.k(i).d = j == 1;
                return;
            case es7.k2 /* 155 */:
                vp6Var.X = vp6Var.p(j);
                return;
            case es7.o2 /* 159 */:
                vp6Var.h(i);
                vp6Var.B.Q = (int) j;
                return;
            case es7.F2 /* 176 */:
                vp6Var.h(i);
                vp6Var.B.o = (int) j;
                return;
            case es7.I2 /* 179 */:
                if (vp6Var.C) {
                    return;
                }
                vp6Var.g(i);
                vp6Var.H = vp6Var.p(j);
                return;
            case es7.P2 /* 186 */:
                vp6Var.h(i);
                vp6Var.B.p = (int) j;
                return;
            case es7.r3 /* 215 */:
                vp6Var.h(i);
                vp6Var.B.d = (int) j;
                return;
            case es7.G3 /* 231 */:
                vp6Var.T = vp6Var.p(j);
                return;
            case es7.M3 /* 238 */:
                vp6Var.e0 = (int) j;
                return;
            case es7.V3 /* 247 */:
                if (vp6Var.C) {
                    return;
                }
                vp6Var.g(i);
                vp6Var.I = (int) j;
                return;
            case es7.Z3 /* 251 */:
                vp6Var.f0 = true;
                return;
            case 16871:
                vp6Var.h(i);
                vp6Var.B.i = (int) j;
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
                vp6Var.E = j + vp6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                vp6Var.h(i);
                if (i3 == 0) {
                    vp6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    vp6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    vp6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        vp6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                vp6Var.h(i);
                vp6Var.B.r = (int) j;
                return;
            case 21682:
                vp6Var.h(i);
                vp6Var.B.t = (int) j;
                return;
            case 21690:
                vp6Var.h(i);
                vp6Var.B.s = (int) j;
                return;
            case 21930:
                vp6Var.h(i);
                vp6Var.B.a0 = j == 1;
                return;
            case 21938:
                vp6Var.h(i);
                vp6Var.B.q = (int) j;
                return;
            case 21998:
                vp6Var.h(i);
                vp6Var.B.h = (int) j;
                return;
            case 22186:
                vp6Var.h(i);
                vp6Var.B.U = j;
                return;
            case 22203:
                vp6Var.h(i);
                vp6Var.B.V = j;
                return;
            case 25188:
                vp6Var.h(i);
                vp6Var.B.R = (int) j;
                return;
            case 30114:
                vp6Var.g0 = j;
                return;
            case 30321:
                vp6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    vp6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    vp6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    vp6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        vp6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                vp6Var.h(i);
                vp6Var.B.g = (int) j;
                return;
            case 2807729:
                vp6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        vp6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            vp6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                vp6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        vp6Var.h(i);
                        int g = tn2.g((int) j);
                        if (g != -1) {
                            vp6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        vp6Var.h(i);
                        int f = tn2.f((int) j);
                        if (f != -1) {
                            vp6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        vp6Var.h(i);
                        vp6Var.B.D = (int) j;
                        return;
                    case 21949:
                        vp6Var.h(i);
                        vp6Var.B.E = (int) j;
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
        gw3 gw3Var = uk4Var.C0;
        handler.removeCallbacks(gw3Var);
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
        handler.postDelayed(gw3Var, 2000L);
    }

    public final void F(gl6 gl6Var) {
        sl6 sl6Var = (sl6) this.b;
        boolean z = true;
        sl6Var.O = true;
        tl6 tl6Var = sl6Var.h0;
        tl6Var.K = false;
        tl6Var.B1(0, false);
        if (pl.N1()) {
            boolean z2 = tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = tl6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            pl6 pl6Var = sl6Var.a;
            if (pl6Var != null && "888".equals(pl6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (tl6Var.w) {
                tl6Var.r.clear();
                if (!z2) {
                    tl6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    tl6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    tl6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    tl6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!tl6Var.r.isEmpty()) {
                    SharedPreferences e1 = ah7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            tl6Var.getParentActivity().requestPermissions((String[]) tl6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    alertDialog$Builder.j(qf6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    qd qdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        qdVar.U = qf6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        qdVar.U = qf6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        qdVar.U = qf6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = wtb.L5;
                    alertDialog$Builder.l(i2, 46, wtb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    tl6Var.h = tl6Var.showDialog(qdVar);
                    sl6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        rl6 rl6Var = new rl6((byte) 0, this, gl6Var);
        int i4 = gl6.G;
        gl6Var.h.f(z, z);
        pl.f3(rl6Var, 400L);
    }

    public final void G(String str, Bitmap bitmap) {
        ct ctVar = MediaMetadataCompat.d;
        if (!ctVar.containsKey(str) || ((Integer) ctVar.get(str)).intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            pf6.i(en4.x("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void H(long j) {
        ct ctVar = MediaMetadataCompat.d;
        if (!ctVar.containsKey("android.media.metadata.DURATION") || ((Integer) ctVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        } else {
            pf6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    @Override // fj8
    public final void J(u87 u87Var) {
        ((yhb) ((ob8) this.b).K1).f(false);
    }

    public final void K(String str, String str2) {
        ct ctVar = MediaMetadataCompat.d;
        if (!ctVar.containsKey(str) || ((Integer) ctVar.get(str)).intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            pf6.i(en4.x("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // c64
    public final k64 L() {
        return ((sgb) this.b).D0;
    }

    @Override // e28
    public final void M(float f) {
        kh8 kh8Var = (kh8) this.b;
        ac8.e(kh8Var.J1).k(String.valueOf(u11.a.indexOf(kh8Var.Q0.getCurrentBrush())), f);
        emb embVar = kh8Var.E1;
        embVar.c = f;
        kh8Var.w0(embVar, null);
    }

    public final void N(long j, int i, long j2) {
        vp6 vp6Var = (vp6) this.b;
        vp6Var.q0.getClass();
        if (i == 128) {
            vp6Var.k(i).h = null;
            vp6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            vp6Var.f0 = false;
            vp6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            up6 up6Var = new up6();
            up6Var.o = -1;
            up6Var.p = -1;
            up6Var.q = -1;
            up6Var.r = -1;
            up6Var.s = -1;
            up6Var.t = 0;
            up6Var.u = -1;
            up6Var.v = 0.0f;
            up6Var.w = 0.0f;
            up6Var.x = 0.0f;
            up6Var.y = null;
            up6Var.z = -1;
            up6Var.A = -1;
            up6Var.B = -1;
            up6Var.C = -1;
            up6Var.D = 1000;
            up6Var.E = es7.d3;
            up6Var.F = -1.0f;
            up6Var.G = -1.0f;
            up6Var.H = -1.0f;
            up6Var.I = -1.0f;
            up6Var.J = -1.0f;
            up6Var.K = -1.0f;
            up6Var.L = -1.0f;
            up6Var.M = -1.0f;
            up6Var.N = -1.0f;
            up6Var.O = -1.0f;
            up6Var.Q = 1;
            up6Var.R = -1;
            up6Var.S = -1;
            up6Var.T = 8000;
            up6Var.U = 0L;
            up6Var.V = 0L;
            up6Var.X = false;
            up6Var.b0 = true;
            up6Var.c0 = "eng";
            vp6Var.B = up6Var;
            up6Var.a = vp6Var.y;
            return;
        }
        if (i == 187) {
            if (vp6Var.C) {
                return;
            }
            vp6Var.g(i);
            vp6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            vp6Var.D = -1;
            vp6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            vp6Var.h(i);
            vp6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = vp6Var.u;
            if (j3 != -1 && j3 != j) {
                throw g38.a("Multiple Segment elements not supported", null);
            }
            vp6Var.u = j;
            vp6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (vp6Var.C) {
                return;
            }
            vp6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (vp6Var.P == -1 || vp6Var.S) {
                vp6Var.m();
                return;
            } else {
                vp6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            rp6 rp6Var = new rp6();
            rp6Var.b = -9223372036854775807L;
            rp6Var.c = -9223372036854775807L;
            vp6Var.A = rp6Var;
            return;
        }
        if (i != 183 || vp6Var.C) {
            return;
        }
        vp6Var.g(i);
        vp6Var.I = -1;
        vp6Var.J = -1L;
        vp6Var.K = -1L;
    }

    public final void O(int i, String str) {
        vp6 vp6Var = (vp6) this.b;
        if (i == 133) {
            vp6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            vp6Var.h(i);
            vp6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                vp6Var.y = str.equals("webm");
                return;
            }
            throw g38.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            vp6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            vp6Var.h(i);
            vp6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            vp6Var.h(i);
            vp6Var.B.c0 = str;
        }
    }

    @Override // a63
    public final void Q() {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            ((vf8) jd8Var).a.f0.invalidate();
        }
    }

    @Override // sk2
    public final boolean V0(float f, float f2) {
        in6 in6Var = (in6) this.b;
        View view = null;
        in6Var.P = null;
        int childCount = in6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = in6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || in6Var.Q.contains(view)) ? false : true;
    }

    @Override // sk2
    public final boolean W0(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        pl.r(in6Var.I);
        in6Var.setSkipDrawSelector(true);
        in6Var.m(true, false, f);
        in6Var.invalidate();
        in6Var.R.a(true, true);
        return true;
    }

    @Override // sk2
    public final boolean Y1() {
        return true;
    }

    @Override // je8
    public final void b() {
        se8 se8Var = (se8) this.b;
        se8Var.a.c0();
        se8Var.b.c0();
    }

    @Override // a63
    public final void b0(boolean z) {
        ((kd8) this.b).c.setAspectLock(z);
    }

    @Override // x21
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, k62 k62Var) {
        ((bj8) this.b).g(true, i21Var, ts0Var, k62Var);
    }

    @Override // lq4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // vc8
    public final void d(ArrayList arrayList) {
        ((ur5) this.b).e(arrayList, false);
    }

    @Override // sk2
    public final boolean e0() {
        return false;
    }

    @Override // j09
    public final void f() {
        ((ku7) this.b).a();
    }

    @Override // oi4
    public final ByteBuffer g() {
        os6 os6Var = (os6) this.b;
        os6Var.p.c();
        return (ByteBuffer) os6Var.p.f;
    }

    @Override // e28
    public final float get() {
        kh8 kh8Var = (kh8) this.b;
        u11 currentBrush = kh8Var.Q0.getCurrentBrush();
        int i = kh8Var.J1;
        return currentBrush == null ? ac8.e(i).i : ac8.e(i).f(String.valueOf(u11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // oi4
    public final float getBlurAngle() {
        return ((os6) this.b).t;
    }

    @Override // oi4
    public final float getBlurExcludeBlurSize() {
        return ((os6) this.b).s;
    }

    @Override // oi4
    public final PointF getBlurExcludePoint() {
        return ((os6) this.b).r;
    }

    @Override // oi4
    public final float getBlurExcludeSize() {
        return ((os6) this.b).q;
    }

    @Override // oi4
    public final int getBlurType() {
        return ((os6) this.b).n;
    }

    @Override // e4a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // oi4
    public final float getContrastValue() {
        return a10.B(((os6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // oi4
    public final float getEnhanceValue() {
        return ((os6) this.b).a / 100.0f;
    }

    @Override // oi4
    public final float getExposureValue() {
        return ((os6) this.b).c / 100.0f;
    }

    @Override // oi4
    public final float getFadeValue() {
        return ((os6) this.b).g / 100.0f;
    }

    @Override // oi4
    public final float getGrainValue() {
        return (((os6) this.b).m / 100.0f) * 0.04f;
    }

    @Override // oi4
    public final float getHighlightsValue() {
        return a10.z(((os6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // sk2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // oi4
    public final float getSaturationValue() {
        float f = ((os6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // oi4
    public final float getShadowsValue() {
        return a10.z(((os6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // oi4
    public final float getSharpenValue() {
        return a10.B(((os6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // oi4
    public final float getSoftenSkinValue() {
        return ((os6) this.b).b / 100.0f;
    }

    @Override // oi4
    public final int getTintHighlightsColor() {
        return ((os6) this.b).i;
    }

    @Override // oi4
    public final float getTintHighlightsIntensityValue() {
        return ((os6) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // oi4
    public final int getTintShadowsColor() {
        return ((os6) this.b).h;
    }

    @Override // oi4
    public final float getTintShadowsIntensityValue() {
        return ((os6) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // oi4
    public final float getVignetteValue() {
        return ((os6) this.b).l / 100.0f;
    }

    @Override // oi4
    public final float getWarmthValue() {
        return ((os6) this.b).e / 100.0f;
    }

    @Override // r9
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        dt4 dt4Var = (dt4) this.b;
        zs4 zs4Var = (zs4) dt4Var.F.pollLast();
        if (zs4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = zs4Var.a;
        int i = zs4Var.b;
        as4 n = dt4Var.c.n(str);
        if (n != null) {
            n.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // sk2
    public final void i(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        in6Var.m(false, true, f);
        pl.f3(in6Var.I, 450L);
        View view2 = in6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        in6Var.P = null;
        in6Var.invalidate();
        in6Var.R.a(false, true);
    }

    @Override // e4a
    public final int i0() {
        return 0;
    }

    @Override // skc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // c64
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

    @Override // h03
    public final void k(e03 e03Var) {
        up7 up7Var = (up7) this.b;
        up7Var.t1 = true;
        String str = e03Var.c;
        up7Var.D1.setText(str);
        up7Var.B0(str, e03Var);
        up7Var.t1 = false;
        pl.f3(new pf7(this, (byte) 8), 300L);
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
        nc6 nc6Var = (nc6) this.b;
        pc6 pc6Var = nc6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != hc6.c()) {
            hc6.g = yze.b(round, 0, 100);
            hc6.k();
            hc6.d(false);
            pc6Var.d0();
            ArrayList arrayList = pc6Var.s;
            if (arrayList.isEmpty()) {
                pc6Var.c0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new jc6(2, 0, 0, 0, hc6.c() <= 0 ? qf6.M0(2131748614, null) : hc6.c() >= 100 ? qf6.M0(2131748613, null) : qf6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(hc6.c())))));
                pc6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    nc6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // fj8
    public final void o(u87 u87Var) {
        ((yhb) ((ob8) this.b).K1).f(true);
    }

    @Override // fmc
    public final void onFirstFrameRendered() {
        br6 br6Var = (br6) this.b;
        Surface surface = br6Var.v1;
        if (surface != null) {
            br6Var.c1.t(surface);
            br6Var.y1 = true;
        }
    }

    @Override // fmc
    public final void p() {
        br6 br6Var = (br6) this.b;
        if (br6Var.v1 != null) {
            br6Var.Y0(0, 1);
        }
    }

    @Override // x21
    public final void q(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        ((bj8) this.b).g(false, i21Var, j21Var, twVar);
    }

    @Override // oi4
    public final boolean r() {
        return !((os6) this.b).p.r();
    }

    @Override // a63
    public final void r0(boolean z) {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            ((vf8) jd8Var).b(z);
        }
    }

    @Override // sk2
    public final void s(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        in6Var.m(false, true, f);
        pl.f3(in6Var.I, 450L);
        in6Var.P = null;
        in6Var.invalidate();
        in6Var.R.a(false, true);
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
    public final void w(int i, int i2, cd3 cd3Var) {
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
        vp6 vp6Var = (vp6) this.b;
        djc djcVar = vp6Var.b;
        SparseArray sparseArray = vp6Var.c;
        d38 d38Var = vp6Var.m;
        d38 d38Var2 = vp6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (vp6Var.V == 2) {
                    up6 up6Var = (up6) sparseArray.get(vp6Var.b0);
                    int i12 = vp6Var.e0;
                    d38 d38Var3 = vp6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(up6Var.c)) {
                        cd3Var.l(i2, false);
                        return;
                    }
                    d38Var3.K(i2);
                    cd3Var.c(d38Var3.a, 0, i2, false);
                    if (vp6Var.f) {
                        return;
                    }
                    byte[] bArr = d38Var3.a;
                    byte[] bArr2 = jm2.d;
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
                vp6Var.h(i);
                up6 up6Var2 = vp6Var.B;
                int i14 = up6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    cd3Var.l(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                up6Var2.P = bArr3;
                cd3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                vp6Var.h(i);
                byte[] bArr4 = new byte[i2];
                vp6Var.B.k = bArr4;
                cd3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                cd3Var.c(bArr5, 0, i2, false);
                vp6Var.h(i);
                vp6Var.B.l = new u7c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(d38Var.a, (byte) 0);
                cd3Var.c(d38Var.a, 4 - i2, i2, false);
                d38Var.N(0);
                vp6Var.D = (int) d38Var.C();
                return;
            }
            if (i == 25506) {
                vp6Var.h(i);
                byte[] bArr6 = new byte[i2];
                vp6Var.B.m = bArr6;
                cd3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw g38.a("Unexpected id: " + i, null);
            }
            vp6Var.h(i);
            byte[] bArr7 = new byte[i2];
            vp6Var.B.y = bArr7;
            cd3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (vp6Var.V == 0) {
            vp6Var.b0 = (int) djcVar.e(cd3Var, false, true, 8);
            vp6Var.c0 = djcVar.b;
            vp6Var.X = -9223372036854775807L;
            vp6Var.V = (byte) 1;
            d38Var2.K(0);
        }
        up6 up6Var3 = (up6) sparseArray.get(vp6Var.b0);
        if (up6Var3 == null) {
            cd3Var.l(i2 - vp6Var.c0, false);
            vp6Var.V = (byte) 0;
            return;
        }
        up6Var3.d0.getClass();
        if (vp6Var.V == 1) {
            vp6Var.n(cd3Var, 3);
            int i16 = (d38Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                vp6Var.Z = 1;
                int[] iArr2 = vp6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                vp6Var.a0 = iArr2;
                iArr2[0] = (i2 - vp6Var.c0) - 3;
            } else {
                vp6Var.n(cd3Var, 4);
                int i17 = (d38Var2.a[3] & es7.d4) + 1;
                vp6Var.Z = i17;
                int[] iArr3 = vp6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                vp6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - vp6Var.c0) - 4;
                    int i19 = vp6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = vp6Var.Z - 1;
                        iArr = vp6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            vp6Var.n(cd3Var, i9);
                            int i23 = d38Var2.a[i22] & 255;
                            int[] iArr4 = vp6Var.a0;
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
                    iArr[i8] = en4.f(i2, vp6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw g38.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = vp6Var.Z - 1;
                        int[] iArr5 = vp6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = en4.f(i2, vp6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        vp6Var.n(cd3Var, i28);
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
                                vp6Var.n(cd3Var, i7);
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
                        int[] iArr6 = vp6Var.a0;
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
            vp6Var.W = vp6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + vp6Var.T;
            vp6Var.d0 = (up6Var3.f == 1 || (i == 163 && (d38Var2.a[b] & 128) == 128)) ? 1 : i4;
            vp6Var.V = b;
            vp6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = vp6Var.Y;
                if (i32 >= vp6Var.Z) {
                    vp6Var.V = (byte) 0;
                    return;
                } else {
                    vp6Var.i(up6Var3, ((vp6Var.Y * up6Var3.g) / 1000) + vp6Var.W, vp6Var.d0, vp6Var.r(cd3Var, up6Var3, vp6Var.a0[i32], false), 0);
                    vp6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = vp6Var.Y;
                if (i33 >= vp6Var.Z) {
                    return;
                }
                int[] iArr7 = vp6Var.a0;
                iArr7[i33] = vp6Var.r(cd3Var, up6Var3, iArr7[i33], true);
                vp6Var.Y++;
            }
        }
    }

    @Override // fmc
    public final void y() {
        y84 y84Var = ((br6) this.b).Y;
        if (y84Var != null) {
            y84Var.a();
        }
    }

    @Override // a63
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

    public final g45 z() {
        n36 n36Var = (n36) this.b;
        u2f.j("no included points", !Double.isNaN(n36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(n36Var.b, n36Var.d), new LatLng(n36Var.c, n36Var.e));
        g45 g45Var = new g45();
        g45Var.a = latLngBounds;
        return g45Var;
    }

    @Override // sk2
    public final void p0() {
    }

    @Override // pja
    public final void u() {
    }

    @Override // e4a
    public final void x() {
    }

    @Override // sk2
    public final void x0() {
    }

    @Override // fmc
    public final void a(imc imcVar) {
    }

    @Override // j09
    public final void e(tu7 tu7Var) {
    }

    public /* synthetic */ oz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public oz3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    @Override // sk2
    public final void I(float f, float f2) {
    }

    @Override // sk2
    public final void m(float f, float f2) {
    }

    public oz3(EditText editText) {
        this.a = (byte) 0;
        this.b = new o17(editText, (byte) 24);
    }

    public oz3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public oz3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 20;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        p17.E(bundle);
    }

    @Override // e29
    public final Object get() {
        switch (this.a) {
            case 1:
                return new a74((f29) ((ku5) this.b).a);
            default:
                return this.b;
        }
    }
}
