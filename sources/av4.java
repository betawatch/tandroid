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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class av4 implements nd6, fp5, pd1, bp5, ii9, ty7, mj4, o48, v22, cg9, n4d, n0c, l29, h79, rnc {
    public Object a;

    public av4(byte b) {
        switch (b) {
            case 6:
                this.a = new o58(10);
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
                this.a = new zu4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static sd6 R(Looper looper, Object obj, String str) {
        f5f.i(obj, "Listener must not be null");
        f5f.i(looper, "Looper must not be null");
        return new sd6(looper, obj, str);
    }

    public static void X(String str, TreeMap treeMap) {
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

    @Override // ii9
    public final boolean A() {
        return true;
    }

    @Override // cg9
    public final boolean A0(int i) {
        vg8 vg8Var = (vg8) this.a;
        lt6 lt6Var = vg8Var.K;
        return vg8Var.b.containsKey(lt6Var != null ? Integer.valueOf(((vt6) lt6Var.e.get(i)).C) : ((zt6) vg8Var.f.get(i)).B);
    }

    @Override // n0c
    public final void B(long j, boolean z) {
        gu8 gu8Var = (gu8) this.a;
        if (!z) {
            gu8Var.m(j);
            return;
        }
        tnc tncVar = gu8Var.e;
        if (tncVar != null) {
            tncVar.p0(j, true);
            return;
        }
        if (gu8Var.i()) {
            gu8Var.F.m(j, true);
            return;
        }
        tnc tncVar2 = gu8Var.E;
        if (tncVar2 != null) {
            tncVar2.p0(j, false);
        }
    }

    @Override // n0c
    public final void B0(float f, int i) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) gu8Var.d.T.get(i)).P = f;
    }

    @Override // cg9
    public final boolean C(int i) {
        return ((vg8) this.a).M.d(i) == 0;
    }

    @Override // pd1
    public final long D() {
        return ((vj8) this.a).getCaptionsVideoPosition();
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        m88 m88Var = (m88) this.a;
        if (m88Var.getParentActivity() == null || (b32Var = m88Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                b32Var.Y(i);
                m88Var.J1(i);
                return;
            }
            b32Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = m88Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = m88Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            vt6 vt6Var = (vt6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            hfa hfaVar = new hfa();
            String str = vt6Var.h;
            if (str != null) {
                hfaVar.c = str;
            } else {
                hfaVar.c = vt6Var.I;
            }
            arrayList.add(hfaVar);
            vt6Var.e();
        }
        m88Var.K1(arrayList);
    }

    @Override // n4d
    public final void E(Canvas canvas, b4d b4dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(b4dVar.a);
        canvas.save();
        canvas.concat(b4dVar.c);
        canvas.drawBitmap(b4dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // v22
    public final boolean E0() {
        return false;
    }

    @Override // h79
    public final void F(i79 i79Var) {
        r79 r79Var = (r79) this.a;
        FrameLayout frameLayout = r79Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(i79Var);
        }
        if (r79Var.G == i79Var) {
            r79Var.G = null;
        }
        f89 f89Var = r79Var.d;
        if (f89Var != null) {
            f89Var.setScanHidden(false);
        }
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        dc7 dc7Var = (dc7) this.a;
        xv5 I0 = am.I0(kbdVar, false);
        dc7Var.d = I0;
        dc7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        dc7Var.F.requestLayout();
        return kbd.b;
    }

    @Override // pd1
    public final FrameLayout G() {
        return (vj8) this.a;
    }

    @Override // l29
    public final void H() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // n0c
    public final void H0(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.P = f;
        gu8Var.b();
    }

    @Override // nd6
    public final void I(int i, int i2) {
        ((g05) this.a).r1.p(i + 1, i2);
    }

    @Override // pd1
    public final long J() {
        return ((vj8) this.a).getCaptionsTrimEnd();
    }

    @Override // nd6
    public final void J0(int i, int i2) {
        ((g05) this.a).r1.n(i + 1, i2, null);
    }

    @Override // ii9
    public final void K() {
        uj8 uj8Var = (uj8) this.a;
        uj8Var.b.a.j();
        uj8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = uj8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override // ii9
    public final void L() {
        ((uj8) this.a).x.setViewHidden(true);
    }

    @Override // pd1
    public final long M() {
        return ((vj8) this.a).getCaptionsTrimStart();
    }

    @Override // pd1
    public final void N(vd1 vd1Var) {
        ((vj8) this.a).U(vd1Var);
    }

    @Override // o48
    public final void O(float f) {
        fjb fjbVar = (fjb) this.a;
        le8.e(fjbVar.f1).k(String.valueOf(e21.a.indexOf(fjbVar.o0.getCurrentBrush())), f);
        rob robVar = fjbVar.a1;
        robVar.c = f;
        fjbVar.y0(robVar, null, false);
    }

    @Override // n0c
    public final void O1(float f, int i) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) gu8Var.d.T.get(i)).W = f;
    }

    public final void P(StringBuilder sb, Iterator it) {
        c26 c26Var = (c26) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(c26.c(entry.getKey()));
            sb.append("=");
            sb.append(c26.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) c26Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(c26.c(entry2.getKey()));
                sb.append("=");
                sb.append(c26.c(entry2.getValue()));
            }
        }
    }

    @Override // n0c
    public final void P1(float f) {
        kgb kgbVar = ((gu8) this.a).d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.a0 = f;
        kgbVar.j = true;
    }

    @Override // pd1
    public final void Q(long j) {
        a94 a94Var;
        PhotoViewer photoViewer = ((vj8) this.a).T1;
        tnc tncVar = photoViewer.G2;
        if (tncVar == null || (a94Var = tncVar.d) == null || !a94Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // pd1
    public final void S(p64 p64Var) {
        ((vj8) this.a).m0(p64Var);
    }

    @Override // n0c
    public final void S1() {
        ((gu8) this.a).p(null);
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
        af8 af8Var;
        zl zlVar;
        int i2;
        String str2;
        cf8 cf8Var = (cf8) this.a;
        ArrayList arrayList = cf8Var.B1;
        ArrayList arrayList2 = cf8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            af8 af8Var2 = new af8(activity);
            TextView textView = new TextView(activity);
            af8Var2.a = textView;
            int i3 = jwb.G6;
            int i4 = cf8.E1;
            ewb ewbVar = cf8Var.H0;
            boolean z3 = cf8Var.z1;
            hxb.X(textView, i3, ewbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((jh6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = jh6.a0;
            af8Var2.addView(textView, b1f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            af8Var2.b = textView2;
            hxb.X(textView2, jwb.z6, cf8Var.H0);
            zr8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(jh6.a0 ? 5 : 3);
            boolean z5 = jh6.a0;
            af8Var2.addView(textView2, b1f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            af8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            hxb.s(imageView, jwb.m6, cf8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = jh6.a0;
            af8Var2.addView(imageView, b1f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            af8Var = af8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                af8Var2.d = r8;
                int i5 = jwb.M6;
                int i6 = jwb.N6;
                int i7 = jwb.d6;
                r8.d(i5, i6, i7, i7);
                af8Var2.addView(r8, b1f.d(37, 40.0f, (jh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                af8Var = af8Var2;
            }
        } else {
            ?? bf8Var = new bf8(activity);
            bf8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = cf8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((zl) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = jh6.d0(cf8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.s(am.M(30.0f));
            zc0Var.q(tL_userContact_old2);
            lf0 lf0Var = new lf0(activity);
            lf0Var.setRoundRadius(am.M(40.0f));
            lf0Var.g(tL_userContact_old2, zc0Var);
            bf8Var.addView(lf0Var, b1f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            zr8.v(textView3, 1, 17.0f);
            hxb.X(textView3, jwb.j5, cf8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(px2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            bf8Var.addView(textView3, b1f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            af8Var = bf8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                hxb.X(textView4, jwb.r5, cf8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                bf8Var.addView(textView4, b1f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                af8Var = bf8Var;
            }
        }
        if (z2) {
            af8 af8Var3 = af8Var;
            int i8 = cf8Var.v1;
            char c = 2;
            if (i < i8 || i >= cf8Var.w1) {
                zlVar = (zl) arrayList.get(i - cf8Var.x1);
                int i9 = zlVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(zlVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                zlVar = (zl) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != cf8Var.u1 - 1;
            af8Var3.a.setText(zlVar.c(true));
            TextView textView5 = af8Var3.b;
            int i10 = zlVar.c;
            if (i10 == 4) {
                str2 = jh6.M0(2131751746, null);
            } else if (i10 == 3) {
                str2 = jh6.M0(2131751740, null);
            } else if (i10 == 5) {
                str2 = jh6.M0(2131751762, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(zlVar.a(true)) ? jh6.M0(2131751751, null) : jh6.M0(2131751750, null);
            } else {
                int indexOf = zlVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = zlVar.b.substring(0, indexOf);
                    if (zlVar.c != 20) {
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
                                substring = jh6.M0(2131746949, null);
                                break;
                            case 2:
                                substring = jh6.M0(2131746951, null);
                                break;
                            case 3:
                                substring = jh6.M0(2131746950, null);
                                break;
                            case 4:
                                substring = jh6.M0(2131746939, null);
                                break;
                            case 5:
                                substring = jh6.M0(2131746940, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = af8Var3.d;
            if (r2 != null) {
                r2.c(zlVar.d, false);
            }
            af8Var3.c.setImageResource(i2);
            af8Var3.e = z7;
            af8Var3.setWillNotDraw(!z7);
        }
        return af8Var;
    }

    @Override // n0c
    public final void U() {
        gu8 gu8Var = (gu8) this.a;
        gu8Var.s(null, null, true);
        bkb bkbVar = ((qjb) gu8Var).D0;
        qjb qjbVar = bkbVar.Y0;
        if (qjbVar != null) {
            qjbVar.s(null, null, true);
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            fjbVar.h0();
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null) {
            rjbVar.setHasRoundVideo(false);
        }
        kgb kgbVar = bkbVar.L1;
        if (kgbVar != null) {
            File file = kgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kgbVar = bkbVar.L1;
                kgbVar.o0 = null;
            }
            if (kgbVar.p0 != null) {
                try {
                    new File(bkbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                bkbVar.L1.p0 = null;
            }
        }
    }

    public final void V(g17 g17Var, l07 l07Var, ArrayList arrayList) {
        e55 e55Var = (e55) this.a;
        if (g17Var != e55Var.y || l07Var == null) {
            if (g17Var == e55Var.e) {
                if (l07Var != null) {
                    e55Var.n(e55Var.d, l07Var);
                }
                e55Var.d.n(arrayList);
                return;
            }
            return;
        }
        o17 o17Var = e55Var.x.a;
        String d = l07Var.d();
        p17 p17Var = new p17(o17Var, d, e55Var.b(o17Var, d), false);
        p17Var.i(l07Var);
        if (e55Var.d != p17Var) {
            e55Var.h(e55Var, p17Var, e55Var.y, 3, e55Var.x, arrayList);
            e55Var.x = null;
            e55Var.y = null;
        }
    }

    @Override // n0c
    public final void W(boolean z, float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar != null) {
            kgbVar.Z = f;
            kgbVar.j = true;
            tnc tncVar = gu8Var.e;
            if (tncVar == null || tncVar.U() == -9223372036854775807L) {
                return;
            }
            gu8Var.m((long) (f * gu8Var.e.U()));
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
    
        hod.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.d(r6, 10, r9, false);
        r6 = new ir5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kl7 Y(kd3 kd3Var, gr5 gr5Var, int i) {
        int i2;
        long j = kd3Var.c;
        o58 o58Var = (o58) this.a;
        int i3 = 0;
        kl7 kl7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = o58Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    kd3Var.d(o58Var.a, i6 - i7, i7, false);
                    o58Var.N(i5);
                    o58Var.M(i6);
                    if (o58Var.a() < 3) {
                        pb5.k("position=", o58Var.b, ", limit=", o58Var.c);
                        return null;
                    }
                    int D = o58Var.D();
                    o58Var.b -= 3;
                    if (D != 4801587) {
                        if (ood.a(o58Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        o58Var.O(3);
                        int A = o58Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        o58Var.c(20);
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
        kd3Var.f = 0;
        kd3Var.a(i3, false);
        return kl7Var;
    }

    public final void Z(String str, Bitmap bitmap) {
        Integer num = (Integer) wy6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // n0c
    public final void Z0(long j) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.r0 = j;
        kgbVar.j = true;
        gu8Var.y(true);
    }

    @Override // n0c
    public final void Z1(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.t0 = f;
        kgbVar.j = true;
        gu8Var.y(true);
    }

    @Override // mj4
    public final boolean b() {
        return !((ms7) this.a).N;
    }

    public final void b0(long j, String str) {
        Integer num = (Integer) wy6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // n0c
    public final void b2(int i, long j) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) gu8Var.d.T.get(i)).X = j;
    }

    @Override // h79
    public final void c(String str) {
        r79 r79Var = (r79) this.a;
        if (r79Var.getParentActivity() != null) {
            v11.u(r79Var.getParentActivity(), str);
        }
    }

    public final void c0(String str, sa9 sa9Var) {
        Rating rating;
        float f = sa9Var.b;
        Integer num = (Integer) wy6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = sa9Var.c;
        if (rating2 == null) {
            boolean b = sa9Var.b();
            int i = sa9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        sa9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        sa9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, sa9Var.a());
                        sa9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !sa9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        sa9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            sa9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override // n0c
    public final void c1(boolean z) {
        ex9 ex9Var;
        bkb bkbVar = ((qjb) ((gu8) this.a)).D0;
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            ex9 ex9Var2 = null;
            if (!z) {
                if (fjbVar.getSelectedEntity() instanceof ex9) {
                    bkbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (fjbVar.getSelectedEntity() instanceof ex9) {
                return;
            }
            g48 g48Var = bkbVar.w1.r0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= g48Var.getChildCount()) {
                    ex9Var = null;
                    break;
                }
                View childAt = g48Var.getChildAt(i2);
                if (childAt instanceof ex9) {
                    ex9Var = (ex9) childAt;
                    break;
                }
                i2++;
            }
            if (ex9Var != null) {
                fjb fjbVar2 = bkbVar.w1;
                g48 g48Var2 = fjbVar2.r0;
                while (true) {
                    if (i >= g48Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = g48Var2.getChildAt(i);
                    if (childAt2 instanceof ex9) {
                        ex9Var2 = (ex9) childAt2;
                        break;
                    }
                    i++;
                }
                fjbVar2.x0(ex9Var2, true);
            }
        }
    }

    @Override // mj4
    public final void d() {
        ((ms7) this.a).w();
    }

    public final void d0(String str, String str2) {
        Integer num = (Integer) wy6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // n0c
    public final void e(int i) {
        kn2 kn2Var = ((gu8) this.a).F;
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

    @Override // nd6
    public final void e0(int i, int i2) {
        ((g05) this.a).r1.q(i + 1, i2);
    }

    @Override // mj4
    public final boolean f(pj4 pj4Var) {
        return false;
    }

    public final void f0(CharSequence charSequence, String str) {
        Integer num = (Integer) wy6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // mj4
    public final boolean g() {
        return false;
    }

    public final void g0() {
        tf8 tf8Var = (tf8) this.a;
        tf8Var.getClass();
        try {
            xtd xtdVar = (xtd) tf8Var.b;
            Parcel R = xtdVar.R();
            int i = iud.a;
            R.writeInt(0);
            xtdVar.V(R, 2);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override // n0c
    public final void g2(long j) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.D = j;
        kgbVar.j = true;
        gu8Var.w(true);
    }

    @Override // o48
    public final float get() {
        fjb fjbVar = (fjb) this.a;
        e21 currentBrush = fjbVar.o0.getCurrentBrush();
        int i = fjbVar.f1;
        return currentBrush == null ? le8.e(i).i : le8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // l29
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

    @Override // v22
    public final void h0() {
        am.w1(((m88) this.a).fragmentView.findFocus());
    }

    public final void i0() {
        tf8 tf8Var = (tf8) this.a;
        tf8Var.getClass();
        try {
            xtd xtdVar = (xtd) tf8Var.b;
            Parcel R = xtdVar.R();
            int i = iud.a;
            R.writeInt(0);
            xtdVar.V(R, 3);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override // n0c
    public final void i1(float f, int i) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null || (arrayList = kgbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((kgb) gu8Var.d.T.get(i)).V = f;
    }

    public final void j0() {
        tf8 tf8Var = (tf8) this.a;
        tf8Var.getClass();
        try {
            xtd xtdVar = (xtd) tf8Var.b;
            Parcel R = xtdVar.R();
            int i = iud.a;
            R.writeInt(0);
            xtdVar.V(R, 1);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override // pd1
    public final void k(boolean z) {
        vj8 vj8Var = (vj8) this.a;
        PhotoViewer photoViewer = vj8Var.T1;
        tnc tncVar = photoViewer.G2;
        if (tncVar != null) {
            if (z) {
                if (tncVar.c0()) {
                    vj8Var.S1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (vj8Var.S1) {
                vj8Var.S1 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
    }

    public final void k0(bo5 bo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((p7d) this.a).c) {
        }
        throw new a18(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), bo5Var);
    }

    @Override // pd1
    public final FrameLayout l() {
        return ((vj8) this.a).T1.f0;
    }

    @Override // n0c
    public final void l0(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.s0 = f;
        kgbVar.j = true;
        gu8Var.y(true);
    }

    @Override // n0c
    public final void l1(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.F = f;
        kgbVar.j = true;
        gu8Var.w(true);
    }

    @Override // v22
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override // mj4
    public final int n(int i) {
        return 0;
    }

    @Override // pd1
    public final ewb o() {
        return ((vj8) this.a).q1;
    }

    @Override // bp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((dj6) this.a).m(location);
    }

    @Override // rnc
    public final void onStateChanged(boolean z, int i) {
        sd9 sd9Var = (sd9) this.a;
        if (z && sd9Var.n.S() >= 0) {
            sd9Var.x = true;
        }
        dn8 dn8Var = sd9Var.f;
        b59 b59Var = sd9Var.y;
        dn8Var.a(z, true);
        am.r(b59Var);
        if (z) {
            am.g3(b59Var, 16L);
        }
    }

    @Override // rnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // nd6
    public final void p(int i, int i2) {
        ((g05) this.a).r1.j(i + 1, i2 + 1);
    }

    @Override // cg9
    public final void q(boolean z) {
        iq5 iq5Var;
        vg8 vg8Var = (vg8) this.a;
        vg8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            iq5Var = ((e) vg8Var).parentLayout;
            iq5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        vg8Var.L.i1(true);
    }

    @Override // pd1
    public final vd1 r() {
        return ((vj8) this.a).W();
    }

    @Override // cg9
    public final void r0(View view, boolean z) {
        if (z == ((vg8) this.a).Y && (view instanceof of8)) {
            of8 of8Var = (of8) view;
            of8Var.y.c(of8Var);
        }
    }

    @Override // n0c
    public final void s(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.u0 = f;
        kgbVar.j = true;
        gu8Var.b();
    }

    @Override // n0c
    public final void s1(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.E = f;
        kgbVar.j = true;
        gu8Var.w(true);
    }

    @Override // ii9
    public final void t() {
        uj8 uj8Var = (uj8) this.a;
        uj8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ue6(uj8Var, (byte) 4)).setInterpolator(r63.h);
    }

    @Override // n0c
    public final void t0(boolean z) {
        gu8 gu8Var = (gu8) this.a;
        if (gu8Var.i()) {
            gu8Var.F.getClass();
        }
        gu8Var.x(-4, z);
    }

    @Override // v22
    public final boolean w() {
        return false;
    }

    @Override // n0c
    public final void x(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.G = f;
        kgbVar.j = true;
        gu8Var.b();
    }

    @Override // mj4
    public final void y(nj4 nj4Var, boolean z) {
        rs1 rs1Var = ((ms7) this.a).x;
        if (rs1Var != null) {
            rs1Var.C(nj4Var.a);
        }
    }

    @Override // pd1
    public final vd1 z() {
        f46 f46Var = ((vj8) this.a).z0;
        for (int i = 0; i < f46Var.getChildCount(); i++) {
            if (f46Var.getChildAt(i) instanceof vd1) {
                return (vd1) f46Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // rnc
    public final void onRenderedFirstFrame() {
    }

    @Override // v22
    public final void a0() {
    }

    @Override // ii9
    public final void u() {
    }

    @Override // ii9
    public final void v() {
    }

    @Override // mj4
    public final void a(float f) {
    }

    @Override // mj4
    public final void i(int i) {
    }

    @Override // v22
    public final void o0(Object obj) {
    }

    @Override // rnc
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekFinished(nk nkVar) {
    }

    @Override // rnc
    public final void onSeekStarted(nk nkVar) {
    }

    @Override // rnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
    }

    @Override // mj4
    public final void j(int i, int i2) {
    }

    @Override // rnc
    public final void onError(tnc tncVar, Exception exc) {
    }

    public /* synthetic */ av4(Object obj) {
        this.a = obj;
    }

    @Override // rnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
