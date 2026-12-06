// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.EOFException;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pm4 implements t39, t9, co5, kd1, yn5, oh9, by7, ij4, s38, v22, hf9, c4d, yzb, n19, l69, gnc {
    public static pm4 b;
    public static pm4 c;
    public Object a;

    public pm4(byte b2) {
        switch (b2) {
            case 10:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 15:
                this.a = new Bundle();
                break;
            case 24:
                this.a = new Paint(2);
                break;
            default:
                this.a = new r48(10);
                break;
        }
    }

    public static oc6 R(Looper looper, Object obj, String str) {
        r4f.i(obj, "Listener must not be null");
        r4f.i(looper, "Looper must not be null");
        return new oc6(looper, obj, str);
    }

    public static pm4 V(boolean z) {
        if (z) {
            pm4 pm4Var = c;
            if (pm4Var != null) {
                return pm4Var;
            }
            Point point = ul.q;
            pm4 pm4Var2 = new pm4("pip_round_", point.x, point.y);
            c = pm4Var2;
            return pm4Var2;
        }
        pm4 pm4Var3 = b;
        if (pm4Var3 != null) {
            return pm4Var3;
        }
        Point point2 = ul.q;
        pm4 pm4Var4 = new pm4("pip_floating_", point2.x, point2.y);
        b = pm4Var4;
        return pm4Var4;
    }

    public static void Y(String str, TreeMap treeMap) {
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

    @Override // ij4
    public final int A(int i) {
        return 0;
    }

    @Override // yzb
    public final void A0(float f, int i) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null || (arrayList = ufbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ufb) jt8Var.d.T.get(i)).P = f;
    }

    @Override // c4d
    public final void B(Canvas canvas, q3d q3dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(q3dVar.a);
        canvas.save();
        canvas.concat(q3dVar.c);
        canvas.drawBitmap(q3dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // hf9
    public final boolean B0(int i) {
        zf8 zf8Var = (zf8) this.a;
        ss6 ss6Var = zf8Var.K;
        return zf8Var.b.containsKey(ss6Var != null ? Integer.valueOf(((ct6) ss6Var.e.get(i)).C) : ((gt6) zf8Var.f.get(i)).B);
    }

    @Override // yzb
    public final void C(long j, boolean z) {
        jt8 jt8Var = (jt8) this.a;
        if (!z) {
            jt8Var.m(j);
            return;
        }
        inc incVar = jt8Var.e;
        if (incVar != null) {
            incVar.p0(j, true);
            return;
        }
        if (jt8Var.i()) {
            jt8Var.F.m(j, true);
            return;
        }
        inc incVar2 = jt8Var.E;
        if (incVar2 != null) {
            incVar2.p0(j, false);
        }
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        r78 r78Var = (r78) this.a;
        if (r78Var.getParentActivity() == null || (b32Var = r78Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                b32Var.Y(i);
                r78Var.I1(i);
                return;
            }
            b32Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = r78Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = r78Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            ct6 ct6Var = (ct6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            uea ueaVar = new uea();
            String str = ct6Var.h;
            if (str != null) {
                ueaVar.c = str;
            } else {
                ueaVar.c = ct6Var.I;
            }
            arrayList.add(ueaVar);
            ct6Var.e();
        }
        r78Var.J1(arrayList);
    }

    @Override // hf9
    public final boolean D(int i) {
        return ((zf8) this.a).M.d(i) == 0;
    }

    @Override // yzb
    public final void D1(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.E = f;
        ufbVar.j = true;
        jt8Var.w(true);
    }

    @Override // ij4
    public final void E(jj4 jj4Var, boolean z) {
        os1 os1Var = ((rr7) this.a).x;
        if (os1Var != null) {
            os1Var.E(jj4Var.a);
        }
    }

    @Override // kd1
    public final FrameLayout F() {
        return (zi8) this.a;
    }

    @Override // kd1
    public final long G() {
        return ((zi8) this.a).getCaptionsTrimEnd();
    }

    @Override // yzb
    public final void G0(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.P = f;
        jt8Var.b();
    }

    @Override // l69
    public final void H(m69 m69Var) {
        u69 u69Var = (u69) this.a;
        FrameLayout frameLayout = u69Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(m69Var);
        }
        if (u69Var.G == m69Var) {
            u69Var.G = null;
        }
        i79 i79Var = u69Var.d;
        if (i79Var != null) {
            i79Var.setScanHidden(false);
        }
    }

    @Override // n19
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // oh9
    public final void J() {
        yi8 yi8Var = (yi8) this.a;
        yi8Var.b.a.j();
        yi8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = yi8Var.L;
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.g2(true, true);
    }

    @Override // oh9
    public final void K() {
        ((yi8) this.a).x.setViewHidden(true);
    }

    public final void L(StringBuilder sb, Iterator it) {
        xe3 xe3Var = (xe3) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(xe3.g(entry.getKey()));
            sb.append("=");
            sb.append(xe3.g(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) xe3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(xe3.g(entry2.getKey()));
                sb.append("=");
                sb.append(xe3.g(entry2.getValue()));
            }
        }
    }

    @Override // kd1
    public final long M() {
        return ((zi8) this.a).getCaptionsTrimStart();
    }

    @Override // kd1
    public final void N(qd1 qd1Var) {
        ((zi8) this.a).U(qd1Var);
    }

    @Override // yzb
    public final void N1(float f, int i) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null || (arrayList = ufbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ufb) jt8Var.d.T.get(i)).W = f;
    }

    @Override // s38
    public final void O(float f) {
        oib oibVar = (oib) this.a;
        pd8.e(oibVar.f1).k(String.valueOf(z11.a.indexOf(oibVar.o0.getCurrentBrush())), f);
        znb znbVar = oibVar.a1;
        znbVar.c = f;
        oibVar.y0(znbVar, null, false);
    }

    @Override // yzb
    public final void O1(float f) {
        ufb ufbVar = ((jt8) this.a).d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.a0 = f;
        ufbVar.j = true;
    }

    @Override // kd1
    public final void P(long j) {
        x84 x84Var;
        PhotoViewer photoViewer = ((zi8) this.a).T1;
        inc incVar = photoViewer.G2;
        if (incVar == null || (x84Var = incVar.d) == null || !x84Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // yzb
    public final void R1() {
        ((jt8) this.a).p(null);
    }

    @Override // kd1
    public final void S(n64 n64Var) {
        ((zi8) this.a).m0(n64Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup T(Activity activity, int i) {
        boolean z;
        String str;
        ee8 ee8Var;
        tl tlVar;
        int i2;
        String str2;
        ge8 ge8Var = (ge8) this.a;
        ArrayList arrayList = ge8Var.B1;
        ArrayList arrayList2 = ge8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            ee8 ee8Var2 = new ee8(activity);
            TextView textView = new TextView(activity);
            ee8Var2.a = textView;
            int i3 = svb.G6;
            int i4 = ge8.E1;
            nvb nvbVar = ge8Var.H0;
            boolean z3 = ge8Var.z1;
            qwb.X(textView, i3, nvbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((fg6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = fg6.a0;
            ee8Var2.addView(textView, n0f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            ee8Var2.b = textView2;
            qwb.X(textView2, svb.z6, ge8Var.H0);
            er8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(fg6.a0 ? 5 : 3);
            boolean z5 = fg6.a0;
            ee8Var2.addView(textView2, n0f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            ee8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            qwb.s(imageView, svb.m6, ge8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = fg6.a0;
            ee8Var2.addView(imageView, n0f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            ee8Var = ee8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                ee8Var2.d = r8;
                int i5 = svb.M6;
                int i6 = svb.N6;
                int i7 = svb.d6;
                r8.d(i5, i6, i7, i7);
                ee8Var2.addView(r8, n0f.d(37, 40.0f, (fg6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                ee8Var = ee8Var2;
            }
        } else {
            ?? fe8Var = new fe8(activity);
            fe8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = ge8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((tl) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = fg6.d0(ge8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.s(ul.M(30.0f));
            uc0Var.q(tL_userContact_old2);
            gf0 gf0Var = new gf0(activity);
            gf0Var.setRoundRadius(ul.M(40.0f));
            gf0Var.g(tL_userContact_old2, uc0Var);
            fe8Var.addView(gf0Var, n0f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            er8.v(textView3, 1, 17.0f);
            qwb.X(textView3, svb.j5, ge8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(nx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            fe8Var.addView(textView3, n0f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            ee8Var = fe8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                qwb.X(textView4, svb.r5, ge8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                fe8Var.addView(textView4, n0f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                ee8Var = fe8Var;
            }
        }
        if (z2) {
            ee8 ee8Var3 = ee8Var;
            int i8 = ge8Var.v1;
            char c2 = 2;
            if (i < i8 || i >= ge8Var.w1) {
                tlVar = (tl) arrayList.get(i - ge8Var.x1);
                int i9 = tlVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(tlVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                tlVar = (tl) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != ge8Var.u1 - 1;
            ee8Var3.a.setText(tlVar.c(true));
            TextView textView5 = ee8Var3.b;
            int i10 = tlVar.c;
            if (i10 == 4) {
                str2 = fg6.M0(2131751745, null);
            } else if (i10 == 3) {
                str2 = fg6.M0(2131751739, null);
            } else if (i10 == 5) {
                str2 = fg6.M0(2131751761, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(tlVar.a(true)) ? fg6.M0(2131751750, null) : fg6.M0(2131751749, null);
            } else {
                int indexOf = tlVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = tlVar.b.substring(0, indexOf);
                    if (tlVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 1:
                                substring = fg6.M0(2131746966, null);
                                break;
                            case 2:
                                substring = fg6.M0(2131746968, null);
                                break;
                            case 3:
                                substring = fg6.M0(2131746967, null);
                                break;
                            case 4:
                                substring = fg6.M0(2131746956, null);
                                break;
                            case 5:
                                substring = fg6.M0(2131746957, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = ee8Var3.d;
            if (r2 != null) {
                r2.c(tlVar.d, false);
            }
            ee8Var3.c.setImageResource(i2);
            ee8Var3.e = z7;
            ee8Var3.setWillNotDraw(!z7);
        }
        return ee8Var;
    }

    @Override // yzb
    public final void U() {
        jt8 jt8Var = (jt8) this.a;
        jt8Var.s(null, null, true);
        kjb kjbVar = ((zib) jt8Var).D0;
        zib zibVar = kjbVar.Y0;
        if (zibVar != null) {
            zibVar.s(null, null, true);
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            oibVar.h0();
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null) {
            ajbVar.setHasRoundVideo(false);
        }
        ufb ufbVar = kjbVar.L1;
        if (ufbVar != null) {
            File file = ufbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ufbVar = kjbVar.L1;
                ufbVar.o0 = null;
            }
            if (ufbVar.p0 != null) {
                try {
                    new File(kjbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                kjbVar.L1.p0 = null;
            }
        }
    }

    @Override // yzb
    public final void W(boolean z, float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar != null) {
            ufbVar.Z = f;
            ufbVar.j = true;
            inc incVar = jt8Var.e;
            if (incVar == null || incVar.U() == -9223372036854775807L) {
                return;
            }
            jt8Var.m((long) (f * jt8Var.e.U()));
        }
    }

    public final void X(n07 n07Var, sz6 sz6Var, ArrayList arrayList) {
        z35 z35Var = (z35) this.a;
        if (n07Var != z35Var.y || sz6Var == null) {
            if (n07Var == z35Var.e) {
                if (sz6Var != null) {
                    z35Var.n(z35Var.d, sz6Var);
                }
                z35Var.d.n(arrayList);
                return;
            }
            return;
        }
        w07 w07Var = z35Var.x.a;
        String d = sz6Var.d();
        x07 x07Var = new x07(w07Var, d, z35Var.b(w07Var, d), false);
        x07Var.i(sz6Var);
        if (z35Var.d != x07Var) {
            z35Var.h(z35Var, x07Var, z35Var.y, 3, z35Var.x, arrayList);
            z35Var.x = null;
            z35Var.y = null;
        }
    }

    @Override // yzb
    public final void Y0(long j) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.r0 = j;
        ufbVar.j = true;
        jt8Var.y(true);
    }

    @Override // yzb
    public final void Y1(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.t0 = f;
        ufbVar.j = true;
        jt8Var.y(true);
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
    
        if ((r17.f() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        vnd.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.d(r6, 10, r9, false);
        r6 = new fq5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rk7 Z(hd3 hd3Var, dq5 dq5Var, int i) {
        int i2;
        long j = hd3Var.c;
        r48 r48Var = (r48) this.a;
        int i3 = 0;
        rk7 rk7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = r48Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    hd3Var.d(r48Var.a, i6 - i7, i7, false);
                    r48Var.N(i5);
                    r48Var.M(i6);
                    if (r48Var.a() < 3) {
                        ka5.j("position=", r48Var.b, ", limit=", r48Var.c);
                        return null;
                    }
                    int D = r48Var.D();
                    r48Var.b -= 3;
                    if (D != 4801587) {
                        if (cod.a(r48Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        r48Var.O(3);
                        int A = r48Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        r48Var.c(20);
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
        hd3Var.f = 0;
        hd3Var.a(i3, false);
        return rk7Var;
    }

    public final void a0(String str, Bitmap bitmap) {
        Integer num = (Integer) dy6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // yzb
    public final void a2(int i, long j) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null || (arrayList = ufbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ufb) jt8Var.d.T.get(i)).X = j;
    }

    @Override // ij4
    public final boolean b() {
        return !((rr7) this.a).N;
    }

    public final void b0(long j, String str) {
        Integer num = (Integer) dy6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // yzb
    public final void b1(boolean z) {
        rw9 rw9Var;
        kjb kjbVar = ((zib) ((jt8) this.a)).D0;
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            rw9 rw9Var2 = null;
            if (!z) {
                if (oibVar.getSelectedEntity() instanceof rw9) {
                    kjbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (oibVar.getSelectedEntity() instanceof rw9) {
                return;
            }
            l38 l38Var = kjbVar.w1.r0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= l38Var.getChildCount()) {
                    rw9Var = null;
                    break;
                }
                View childAt = l38Var.getChildAt(i2);
                if (childAt instanceof rw9) {
                    rw9Var = (rw9) childAt;
                    break;
                }
                i2++;
            }
            if (rw9Var != null) {
                oib oibVar2 = kjbVar.w1;
                l38 l38Var2 = oibVar2.r0;
                while (true) {
                    if (i >= l38Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = l38Var2.getChildAt(i);
                    if (childAt2 instanceof rw9) {
                        rw9Var2 = (rw9) childAt2;
                        break;
                    }
                    i++;
                }
                oibVar2.x0(rw9Var2, true);
            }
        }
    }

    @Override // l69
    public final void c(String str) {
        u69 u69Var = (u69) this.a;
        if (u69Var.getParentActivity() != null) {
            q11.u(u69Var.getParentActivity(), str);
        }
    }

    public final void c0(String str, w99 w99Var) {
        Rating rating;
        float f = w99Var.b;
        Integer num = (Integer) dy6.c.get(str);
        if (num != null && num.intValue() != 3) {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = w99Var.c;
        if (rating2 == null) {
            boolean b2 = w99Var.b();
            int i = w99Var.a;
            if (b2) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        w99Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        w99Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, w99Var.a());
                        w99Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !w99Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        w99Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            w99Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override // ij4
    public final void d() {
        ((rr7) this.a).w();
    }

    public final void d0(String str, String str2) {
        Integer num = (Integer) dy6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // yzb
    public final void e(int i) {
        fn2 fn2Var = ((jt8) this.a).F;
        if (fn2Var != null) {
            ArrayList arrayList = fn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                en2 en2Var = (en2) obj;
                if (en2Var.a == i) {
                    en2Var.b.e(true, 1.0f);
                    fn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // v22
    public final void e0() {
        ul.v1(((r78) this.a).fragmentView.findFocus());
    }

    @Override // ij4
    public final boolean f(lj4 lj4Var) {
        return false;
    }

    public final void f0(CharSequence charSequence, String str) {
        Integer num = (Integer) dy6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // yzb
    public final void f2(long j) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.D = j;
        ufbVar.j = true;
        jt8Var.w(true);
    }

    @Override // ij4
    public final boolean g() {
        return false;
    }

    public final void g0() {
        n59 n59Var = (n59) this.a;
        n59Var.getClass();
        try {
            ltd ltdVar = (ltd) n59Var.b;
            Parcel R = ltdVar.R();
            int i = wtd.a;
            R.writeInt(0);
            ltdVar.V(R, 2);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override // s38
    public final float get() {
        oib oibVar = (oib) this.a;
        z11 currentBrush = oibVar.o0.getCurrentBrush();
        int i = oibVar.f1;
        return currentBrush == null ? pd8.e(i).i : pd8.e(i).f(String.valueOf(z11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // n19
    public final void h(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    @Override // yzb
    public final void h1(float f, int i) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null || (arrayList = ufbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((ufb) jt8Var.d.T.get(i)).V = f;
    }

    @Override // kd1
    public final void i(boolean z) {
        zi8 zi8Var = (zi8) this.a;
        PhotoViewer photoViewer = zi8Var.T1;
        inc incVar = photoViewer.G2;
        if (incVar != null) {
            if (z) {
                if (incVar.c0()) {
                    zi8Var.S1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (zi8Var.S1) {
                zi8Var.S1 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    public final void i0() {
        n59 n59Var = (n59) this.a;
        n59Var.getClass();
        try {
            ltd ltdVar = (ltd) n59Var.b;
            Parcel R = ltdVar.R();
            int i = wtd.a;
            R.writeInt(0);
            ltdVar.V(R, 3);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override // t9
    public final void j(Object obj) {
        Map map = (Map) obj;
        pt4 pt4Var = (pt4) this.a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        lt4 lt4Var = (lt4) pt4Var.F.pollFirst();
        if (lt4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = lt4Var.a;
            if (pt4Var.c.n(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    public final void j0() {
        n59 n59Var = (n59) this.a;
        n59Var.getClass();
        try {
            ltd ltdVar = (ltd) n59Var.b;
            Parcel R = ltdVar.R();
            int i = wtd.a;
            R.writeInt(0);
            ltdVar.V(R, 1);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override // kd1
    public final FrameLayout k() {
        return ((zi8) this.a).T1.f0;
    }

    public final void k0(ym5 ym5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((e7d) this.a).c) {
        }
        throw new g08(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ym5Var);
    }

    @Override // yzb
    public final void k1(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.F = f;
        ufbVar.j = true;
        jt8Var.w(true);
    }

    @Override // kd1
    public final nvb l() {
        return ((zi8) this.a).q1;
    }

    @Override // yzb
    public final void l0(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.s0 = f;
        ufbVar.j = true;
        jt8Var.y(true);
    }

    @Override // oh9
    public final void m() {
        yi8 yi8Var = (yi8) this.a;
        yi8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ud6(yi8Var, (byte) 2)).setInterpolator(n63.h);
    }

    @Override // v22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // kd1
    public final qd1 o() {
        return ((zi8) this.a).W();
    }

    @Override // yn5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((zh6) this.a).m(location);
    }

    @Override // gnc
    public final void onStateChanged(boolean z, int i) {
        wc9 wc9Var = (wc9) this.a;
        if (z && wc9Var.n.S() >= 0) {
            wc9Var.x = true;
        }
        gm8 gm8Var = wc9Var.f;
        u79 u79Var = wc9Var.y;
        gm8Var.a(z, true);
        ul.r(u79Var);
        if (z) {
            ul.f3(u79Var, 16L);
        }
    }

    @Override // gnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // hf9
    public final void r(boolean z) {
        fp5 fp5Var;
        zf8 zf8Var = (zf8) this.a;
        zf8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            fp5Var = ((e) zf8Var).parentLayout;
            fp5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        zf8Var.L.i1(true);
    }

    @Override // yzb
    public final void s(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.u0 = f;
        ufbVar.j = true;
        jt8Var.b();
    }

    @Override // hf9
    public final void s0(View view, boolean z) {
        if (z == ((zf8) this.a).Y && (view instanceof se8)) {
            se8 se8Var = (se8) view;
            se8Var.y.c(se8Var);
        }
    }

    @Override // kd1
    public final qd1 u() {
        c36 c36Var = ((zi8) this.a).z0;
        for (int i = 0; i < c36Var.getChildCount(); i++) {
            if (c36Var.getChildAt(i) instanceof qd1) {
                return (qd1) c36Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // yzb
    public final void u0(boolean z) {
        jt8 jt8Var = (jt8) this.a;
        if (jt8Var.i()) {
            jt8Var.F.getClass();
        }
        jt8Var.x(-4, z);
    }

    @Override // oh9
    public final boolean v() {
        return true;
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        kb7 kb7Var = (kb7) this.a;
        uu5 I0 = ul.I0(zadVar, false);
        kb7Var.d = I0;
        kb7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        kb7Var.F.requestLayout();
        return zad.b;
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    @Override // yzb
    public final void y(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.G = f;
        ufbVar.j = true;
        jt8Var.b();
    }

    @Override // kd1
    public final long z() {
        return ((zi8) this.a).getCaptionsVideoPosition();
    }

    @Override // gnc
    public final void onRenderedFirstFrame() {
    }

    @Override // v22
    public final void Q() {
    }

    @Override // oh9
    public final void p() {
    }

    @Override // oh9
    public final void t() {
    }

    @Override // ij4
    public final void a(float f) {
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // gnc
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override // gnc
    public final void onSeekFinished(ik ikVar) {
    }

    @Override // gnc
    public final void onSeekStarted(ik ikVar) {
    }

    @Override // gnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ij4
    public final void q(int i) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    @Override // gnc
    public final void onError(inc incVar, Exception exc) {
    }

    @Override // ij4
    public final void w(int i, int i2) {
    }

    @Override // u39
    public final Object get() {
        ol4 ol4Var = (ol4) ((u9) this.a).a;
        ol4Var.getClass();
        aha ahaVar = aha.a;
        return aha.a(ol4Var);
    }

    public /* synthetic */ pm4(Object obj) {
        this.a = obj;
    }

    public pm4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(f10.h(i, i2, str, "_"), 0);
    }

    @Override // gnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
