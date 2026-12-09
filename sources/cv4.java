// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cv4 implements od6, gp5, pd1, cp5, ri9, gz7, mj4, a58, z22, lg9, x4d, s0c, w29, r79, boc {
    public Object a;

    public cv4(byte b) {
        switch (b) {
            case 6:
                this.a = new z58(10);
                break;
            case 9:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 14:
                this.a = new Bundle();
                break;
            case 23:
                this.a = new Paint(2);
                break;
            default:
                this.a = new bv4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static td6 Z(Looper looper, Object obj, String str) {
        o5f.i(obj, "Listener must not be null");
        o5f.i(looper, "Looper must not be null");
        return new td6(looper, obj, str);
    }

    public static void d0(String str, TreeMap treeMap) {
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

    @Override // pd1
    public final long A() {
        return ((ek8) this.a).getCaptionsVideoPosition();
    }

    @Override // lg9
    public final boolean A0(int i) {
        eh8 eh8Var = (eh8) this.a;
        xt6 xt6Var = eh8Var.K;
        return eh8Var.b.containsKey(xt6Var != null ? Integer.valueOf(((hu6) xt6Var.e.get(i)).C) : ((lu6) eh8Var.f.get(i)).B);
    }

    @Override // s0c
    public final void B(long j, boolean z) {
        pu8 pu8Var = (pu8) this.a;
        if (!z) {
            pu8Var.m(j);
            return;
        }
        doc docVar = pu8Var.e;
        if (docVar != null) {
            docVar.p0(j, true);
            return;
        }
        if (pu8Var.i()) {
            pu8Var.F.m(j, true);
            return;
        }
        doc docVar2 = pu8Var.E;
        if (docVar2 != null) {
            docVar2.p0(j, false);
        }
    }

    @Override // w29
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // s0c
    public final void C0(float f, int i) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null || (arrayList = pgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((pgb) pu8Var.d.T.get(i)).P = f;
    }

    @Override // lg9
    public final boolean D(int i) {
        return ((eh8) this.a).M.d(i) == 0;
    }

    @Override // mj4
    public final int E(int i) {
        return 0;
    }

    @Override // od6
    public final void F(int i, int i2) {
        ((g05) this.a).q1.q(i + 1, i2);
    }

    @Override // s0c
    public final void F1(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.E = f;
        pgbVar.j = true;
        pu8Var.w(true);
    }

    @Override // x4d
    public final void G(Canvas canvas, l4d l4dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(l4dVar.a);
        canvas.save();
        canvas.concat(l4dVar.c);
        canvas.drawBitmap(l4dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // z22
    public final void I() {
        bm.w1(((w88) this.a).fragmentView.findFocus());
    }

    @Override // s0c
    public final void I0(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.P = f;
        pu8Var.b();
    }

    @Override // pd1
    public final FrameLayout J() {
        return (ek8) this.a;
    }

    @Override // mj4
    public final void L(nj4 nj4Var, boolean z) {
        ts1 ts1Var = ((zs7) this.a).x;
        if (ts1Var != null) {
            ts1Var.E(nj4Var.a);
        }
    }

    @Override // pd1
    public final long M() {
        return ((ek8) this.a).getCaptionsTrimEnd();
    }

    @Override // r79
    public final void N(s79 s79Var) {
        a89 a89Var = (a89) this.a;
        FrameLayout frameLayout = a89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(s79Var);
        }
        if (a89Var.G == s79Var) {
            a89Var.G = null;
        }
        o89 o89Var = a89Var.d;
        if (o89Var != null) {
            o89Var.setScanHidden(false);
        }
    }

    @Override // pd1
    public final long O() {
        return ((ek8) this.a).getCaptionsTrimStart();
    }

    @Override // pd1
    public final void P(vd1 vd1Var) {
        ((ek8) this.a).U(vd1Var);
    }

    @Override // s0c
    public final void P1(float f, int i) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null || (arrayList = pgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((pgb) pu8Var.d.T.get(i)).W = f;
    }

    @Override // a58
    public final void Q(float f) {
        kjb kjbVar = (kjb) this.a;
        ue8.e(kjbVar.f1).k(String.valueOf(e21.a.indexOf(kjbVar.o0.getCurrentBrush())), f);
        vob vobVar = kjbVar.a1;
        vobVar.c = f;
        kjbVar.y0(vobVar, null, false);
    }

    @Override // s0c
    public final void Q1(float f) {
        pgb pgbVar = ((pu8) this.a).d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.a0 = f;
        pgbVar.j = true;
    }

    @Override // ri9
    public final void R() {
        dk8 dk8Var = (dk8) this.a;
        dk8Var.b.a.h();
        dk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = dk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override // od6
    public final void S(int i, int i2) {
        ((g05) this.a).q1.n(i + 1, i2, null);
    }

    @Override // pd1
    public final void T(long j) {
        b94 b94Var;
        PhotoViewer photoViewer = ((ek8) this.a).T1;
        doc docVar = photoViewer.G2;
        if (docVar == null || (b94Var = docVar.d) == null || !b94Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // s0c
    public final void T1() {
        ((pu8) this.a).p(null);
    }

    @Override // s0c
    public final void U() {
        pu8 pu8Var = (pu8) this.a;
        pu8Var.s(null, null, true);
        gkb gkbVar = ((vjb) pu8Var).D0;
        vjb vjbVar = gkbVar.Y0;
        if (vjbVar != null) {
            vjbVar.s(null, null, true);
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            kjbVar.h0();
        }
        wjb wjbVar = gkbVar.d1;
        if (wjbVar != null) {
            wjbVar.setHasRoundVideo(false);
        }
        pgb pgbVar = gkbVar.L1;
        if (pgbVar != null) {
            File file = pgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                pgbVar = gkbVar.L1;
                pgbVar.o0 = null;
            }
            if (pgbVar.p0 != null) {
                try {
                    new File(gkbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                gkbVar.L1.p0 = null;
            }
        }
    }

    @Override // pd1
    public final void V(r64 r64Var) {
        ((ek8) this.a).m0(r64Var);
    }

    @Override // s0c
    public final void W(boolean z, float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar != null) {
            pgbVar.Z = f;
            pgbVar.j = true;
            doc docVar = pu8Var.e;
            if (docVar == null || docVar.U() == -9223372036854775807L) {
                return;
            }
            pu8Var.m((long) (f * pu8Var.e.U()));
        }
    }

    @Override // ri9
    public final void X() {
        ((dk8) this.a).x.setViewHidden(true);
    }

    public final void Y(StringBuilder sb, Iterator it) {
        e26 e26Var = (e26) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(e26.c(entry.getKey()));
            sb.append("=");
            sb.append(e26.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) e26Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(e26.c(entry2.getKey()));
                sb.append("=");
                sb.append(e26.c(entry2.getValue()));
            }
        }
    }

    @Override // s0c
    public final void a2(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.t0 = f;
        pgbVar.j = true;
        pu8Var.y(true);
    }

    @Override // mj4
    public final boolean b() {
        return !((zs7) this.a).N;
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
    public final ViewGroup b0(Activity activity, int i) {
        boolean z;
        String str;
        jf8 jf8Var;
        am amVar;
        int i2;
        String str2;
        lf8 lf8Var = (lf8) this.a;
        ArrayList arrayList = lf8Var.B1;
        ArrayList arrayList2 = lf8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            jf8 jf8Var2 = new jf8(activity);
            TextView textView = new TextView(activity);
            jf8Var2.a = textView;
            int i3 = nwb.G6;
            int i4 = lf8.E1;
            iwb iwbVar = lf8Var.H0;
            boolean z3 = lf8Var.z1;
            lxb.X(textView, i3, iwbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((kh6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = kh6.a0;
            jf8Var2.addView(textView, k1f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            jf8Var2.b = textView2;
            lxb.X(textView2, nwb.z6, lf8Var.H0);
            js8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(kh6.a0 ? 5 : 3);
            boolean z5 = kh6.a0;
            jf8Var2.addView(textView2, k1f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            jf8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            lxb.s(imageView, nwb.m6, lf8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = kh6.a0;
            jf8Var2.addView(imageView, k1f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            jf8Var = jf8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                jf8Var2.d = r8;
                int i5 = nwb.M6;
                int i6 = nwb.N6;
                int i7 = nwb.d6;
                r8.d(i5, i6, i7, i7);
                jf8Var2.addView(r8, k1f.d(37, 40.0f, (kh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                jf8Var = jf8Var2;
            }
        } else {
            ?? kf8Var = new kf8(activity);
            kf8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = lf8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((am) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = kh6.d0(lf8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.s(bm.M(30.0f));
            zc0Var.q(tL_userContact_old2);
            lf0 lf0Var = new lf0(activity);
            lf0Var.setRoundRadius(bm.M(40.0f));
            lf0Var.g(tL_userContact_old2, zc0Var);
            kf8Var.addView(lf0Var, k1f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            js8.v(textView3, 1, 17.0f);
            lxb.X(textView3, nwb.j5, lf8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(sx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            kf8Var.addView(textView3, k1f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            jf8Var = kf8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                lxb.X(textView4, nwb.r5, lf8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                kf8Var.addView(textView4, k1f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                jf8Var = kf8Var;
            }
        }
        if (z2) {
            jf8 jf8Var3 = jf8Var;
            int i8 = lf8Var.v1;
            char c = 2;
            if (i < i8 || i >= lf8Var.w1) {
                amVar = (am) arrayList.get(i - lf8Var.x1);
                int i9 = amVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                amVar = (am) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != lf8Var.u1 - 1;
            jf8Var3.a.setText(amVar.c(true));
            TextView textView5 = jf8Var3.b;
            int i10 = amVar.c;
            if (i10 == 4) {
                str2 = kh6.M0(2131751745, null);
            } else if (i10 == 3) {
                str2 = kh6.M0(2131751739, null);
            } else if (i10 == 5) {
                str2 = kh6.M0(2131751761, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? kh6.M0(2131751750, null) : kh6.M0(2131751749, null);
            } else {
                int indexOf = amVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = amVar.b.substring(0, indexOf);
                    if (amVar.c != 20) {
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
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = kh6.M0(2131746957, null);
                                break;
                            case 2:
                                substring = kh6.M0(2131746959, null);
                                break;
                            case 3:
                                substring = kh6.M0(2131746958, null);
                                break;
                            case 4:
                                substring = kh6.M0(2131746947, null);
                                break;
                            case 5:
                                substring = kh6.M0(2131746948, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = jf8Var3.d;
            if (r2 != null) {
                r2.c(amVar.d, false);
            }
            jf8Var3.c.setImageResource(i2);
            jf8Var3.e = z7;
            jf8Var3.setWillNotDraw(!z7);
        }
        return jf8Var;
    }

    @Override // s0c
    public final void b1(long j) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.r0 = j;
        pgbVar.j = true;
        pu8Var.y(true);
    }

    @Override // od6
    public final void c(int i, int i2) {
        ((g05) this.a).q1.j(i + 1, i2 + 1);
    }

    public final void c0(s17 s17Var, x07 x07Var, ArrayList arrayList) {
        e55 e55Var = (e55) this.a;
        if (s17Var != e55Var.y || x07Var == null) {
            if (s17Var == e55Var.e) {
                if (x07Var != null) {
                    e55Var.n(e55Var.d, x07Var);
                }
                e55Var.d.n(arrayList);
                return;
            }
            return;
        }
        a27 a27Var = e55Var.x.a;
        String d = x07Var.d();
        b27 b27Var = new b27(a27Var, d, e55Var.b(a27Var, d), false);
        b27Var.i(x07Var);
        if (e55Var.d != b27Var) {
            e55Var.h(e55Var, b27Var, e55Var.y, 3, e55Var.x, arrayList);
            e55Var.x = null;
            e55Var.y = null;
        }
    }

    @Override // s0c
    public final void c2(int i, long j) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null || (arrayList = pgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((pgb) pu8Var.d.T.get(i)).X = j;
    }

    @Override // mj4
    public final void d() {
        ((zs7) this.a).w();
    }

    @Override // s0c
    public final void e(int i) {
        kn2 kn2Var = ((pu8) this.a).F;
        if (kn2Var != null) {
            ArrayList arrayList = kn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                jn2 jn2Var = (jn2) obj;
                if (jn2Var.a == i) {
                    jn2Var.b.e(true, 1.0f);
                    kn2Var.invalidate();
                    return;
                }
            }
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
    
        if ((r17.f() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        ood.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.d(r6, 10, r9, false);
        r6 = new jr5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xl7 e0(md3 md3Var, hr5 hr5Var, int i) {
        int i2;
        long j = md3Var.c;
        z58 z58Var = (z58) this.a;
        int i3 = 0;
        xl7 xl7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = z58Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    md3Var.d(z58Var.a, i6 - i7, i7, false);
                    z58Var.N(i5);
                    z58Var.M(i6);
                    if (z58Var.a() < 3) {
                        pb5.k("position=", z58Var.b, ", limit=", z58Var.c);
                        return null;
                    }
                    int D = z58Var.D();
                    z58Var.b -= 3;
                    if (D != 4801587) {
                        if (vod.a(z58Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        z58Var.O(3);
                        int A = z58Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        z58Var.c(20);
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
        md3Var.f = 0;
        md3Var.a(i3, false);
        return xl7Var;
    }

    @Override // mj4
    public final boolean f(pj4 pj4Var) {
        return false;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        pc7 pc7Var = (pc7) this.a;
        yv5 I0 = bm.I0(sbdVar, false);
        pc7Var.d = I0;
        pc7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        pc7Var.F.requestLayout();
        return sbd.b;
    }

    @Override // s0c
    public final void f1(boolean z) {
        nx9 nx9Var;
        gkb gkbVar = ((vjb) ((pu8) this.a)).D0;
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            nx9 nx9Var2 = null;
            if (!z) {
                if (kjbVar.getSelectedEntity() instanceof nx9) {
                    gkbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (kjbVar.getSelectedEntity() instanceof nx9) {
                return;
            }
            s48 s48Var = gkbVar.w1.r0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= s48Var.getChildCount()) {
                    nx9Var = null;
                    break;
                }
                View childAt = s48Var.getChildAt(i2);
                if (childAt instanceof nx9) {
                    nx9Var = (nx9) childAt;
                    break;
                }
                i2++;
            }
            if (nx9Var != null) {
                kjb kjbVar2 = gkbVar.w1;
                s48 s48Var2 = kjbVar2.r0;
                while (true) {
                    if (i >= s48Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = s48Var2.getChildAt(i);
                    if (childAt2 instanceof nx9) {
                        nx9Var2 = (nx9) childAt2;
                        break;
                    }
                    i++;
                }
                kjbVar2.x0(nx9Var2, true);
            }
        }
    }

    @Override // mj4
    public final boolean g() {
        return false;
    }

    public final void g0(String str, Bitmap bitmap) {
        Integer num = (Integer) iz6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // a58
    public final float get() {
        kjb kjbVar = (kjb) this.a;
        e21 currentBrush = kjbVar.o0.getCurrentBrush();
        int i = kjbVar.f1;
        return currentBrush == null ? ue8.e(i).i : ue8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // w29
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

    public final void h0(long j, String str) {
        Integer num = (Integer) iz6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // s0c
    public final void h2(long j) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.D = j;
        pgbVar.j = true;
        pu8Var.w(true);
    }

    @Override // pd1
    public final void j(boolean z) {
        ek8 ek8Var = (ek8) this.a;
        PhotoViewer photoViewer = ek8Var.T1;
        doc docVar = photoViewer.G2;
        if (docVar != null) {
            if (z) {
                if (docVar.c0()) {
                    ek8Var.S1 = true;
                    photoViewer.n();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (ek8Var.S1) {
                ek8Var.S1 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    public final void j0(String str, bb9 bb9Var) {
        Rating rating;
        float f = bb9Var.b;
        Integer num = (Integer) iz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = bb9Var.c;
        if (rating2 == null) {
            boolean b = bb9Var.b();
            int i = bb9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        bb9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        bb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, bb9Var.a());
                        bb9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !bb9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        bb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            bb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override // pd1
    public final FrameLayout k() {
        return ((ek8) this.a).T1.f0;
    }

    public final void k0(String str, String str2) {
        Integer num = (Integer) iz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // z22
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    public final void l0(CharSequence charSequence, String str) {
        Integer num = (Integer) iz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // ri9
    public final void m() {
        dk8 dk8Var = (dk8) this.a;
        dk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new oe6(dk8Var, (byte) 6)).setInterpolator(t63.h);
    }

    @Override // s0c
    public final void m0(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.s0 = f;
        pgbVar.j = true;
        pu8Var.y(true);
    }

    @Override // r79
    public final void n(String str) {
        a89 a89Var = (a89) this.a;
        if (a89Var.getParentActivity() != null) {
            v11.u(a89Var.getParentActivity(), str);
        }
    }

    public final void n0() {
        wl8 wl8Var = (wl8) this.a;
        wl8Var.getClass();
        try {
            dud dudVar = (dud) wl8Var.b;
            Parcel R = dudVar.R();
            int i = oud.a;
            R.writeInt(0);
            dudVar.V(R, 2);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override // pd1
    public final iwb o() {
        return ((ek8) this.a).q1;
    }

    public final void o0() {
        wl8 wl8Var = (wl8) this.a;
        wl8Var.getClass();
        try {
            dud dudVar = (dud) wl8Var.b;
            Parcel R = dudVar.R();
            int i = oud.a;
            R.writeInt(0);
            dudVar.V(R, 3);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override // cp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ej6) this.a).m(location);
    }

    @Override // boc
    public final void onStateChanged(boolean z, int i) {
        be9 be9Var = (be9) this.a;
        if (z && be9Var.n.S() >= 0) {
            be9Var.x = true;
        }
        nn8 nn8Var = be9Var.f;
        o39 o39Var = be9Var.y;
        nn8Var.a(z, true);
        bm.r(o39Var);
        if (z) {
            bm.g3(o39Var, 16L);
        }
    }

    @Override // boc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // pd1
    public final vd1 p() {
        return ((ek8) this.a).W();
    }

    public final void p0() {
        wl8 wl8Var = (wl8) this.a;
        wl8Var.getClass();
        try {
            dud dudVar = (dud) wl8Var.b;
            Parcel R = dudVar.R();
            int i = oud.a;
            R.writeInt(0);
            dudVar.V(R, 1);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override // od6
    public final void q(int i, int i2) {
        ((g05) this.a).q1.p(i + 1, i2);
    }

    public final void q0(co5 co5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((y7d) this.a).c) {
        }
        throw new l18(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), co5Var);
    }

    @Override // s0c
    public final void q1(float f, int i) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null || (arrayList = pgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((pgb) pu8Var.d.T.get(i)).V = f;
    }

    @Override // lg9
    public final void r(boolean z) {
        jq5 jq5Var;
        eh8 eh8Var = (eh8) this.a;
        eh8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            jq5Var = ((e) eh8Var).parentLayout;
            jq5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        eh8Var.L.i1(true);
    }

    @Override // s0c
    public final void r1(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.F = f;
        pgbVar.j = true;
        pu8Var.w(true);
    }

    @Override // s0c
    public final void s(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.u0 = f;
        pgbVar.j = true;
        pu8Var.b();
    }

    @Override // lg9
    public final void s0(View view, boolean z) {
        if (z == ((eh8) this.a).Y && (view instanceof xf8)) {
            xf8 xf8Var = (xf8) view;
            xf8Var.y.c(xf8Var);
        }
    }

    @Override // pd1
    public final vd1 v() {
        h46 h46Var = ((ek8) this.a).z0;
        for (int i = 0; i < h46Var.getChildCount(); i++) {
            if (h46Var.getChildAt(i) instanceof vd1) {
                return (vd1) h46Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // s0c
    public final void v0(boolean z) {
        pu8 pu8Var = (pu8) this.a;
        if (pu8Var.i()) {
            pu8Var.F.getClass();
        }
        pu8Var.x(-4, z);
    }

    @Override // z22
    public final boolean w() {
        return false;
    }

    @Override // s0c
    public final void x(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.G = f;
        pgbVar.j = true;
        pu8Var.b();
    }

    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f32 f32Var;
        w88 w88Var = (w88) this.a;
        if (w88Var.getParentActivity() == null || (f32Var = w88Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                f32Var.Y(i);
                w88Var.I1(i);
                return;
            }
            f32Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = w88Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = w88Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            hu6 hu6Var = (hu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            pfa pfaVar = new pfa();
            String str = hu6Var.h;
            if (str != null) {
                pfaVar.c = str;
            } else {
                pfaVar.c = hu6Var.I;
            }
            arrayList.add(pfaVar);
            hu6Var.e();
        }
        w88Var.J1(arrayList);
    }

    @Override // ri9
    public final boolean y() {
        return true;
    }

    @Override // z22
    public final boolean z0() {
        return false;
    }

    @Override // boc
    public final void onRenderedFirstFrame() {
    }

    @Override // z22
    public final void H() {
    }

    @Override // ri9
    public final void t() {
    }

    @Override // ri9
    public final void u() {
    }

    @Override // z22
    public final void K(Object obj) {
    }

    @Override // mj4
    public final void a(float f) {
    }

    @Override // mj4
    public final void i(int i) {
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
    }

    @Override // boc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // boc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // boc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // boc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // boc
    public final void onError(doc docVar, Exception exc) {
    }

    @Override // mj4
    public final void z(int i, int i2) {
    }

    public /* synthetic */ cv4(Object obj) {
        this.a = obj;
    }

    @Override // boc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
