// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gj4 implements dc9, skc, uoc, mn5, tn5, w70, ta4, d29, e28, r40, vi4, q22, sd9, f2d, byb, o7, ir5 {
    public final /* synthetic */ byte a;
    public Object b;

    public gj4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = js5.p();
                break;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 25:
                this.b = new Paint(2);
                break;
            default:
                this.b = new ju4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    @Override // r40
    public final void A() {
        x84 x84Var = ((jq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a.j0 = true;
        }
    }

    @Override // r40
    public final void A0(long j, int i, long j2) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new i40((Object) aj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // uoc
    public final boolean B(int i) {
        return false;
    }

    @Override // byb
    public final void B0(float f, int i) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null || (arrayList = wdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((wdb) tr8Var.d.T.get(i)).P = f;
    }

    @Override // byb
    public final void C(long j, boolean z) {
        tr8 tr8Var = (tr8) this.b;
        if (!z) {
            tr8Var.m(j);
            return;
        }
        mlc mlcVar = tr8Var.e;
        if (mlcVar != null) {
            mlcVar.p0(j, true);
            return;
        }
        if (tr8Var.i()) {
            tr8Var.F.m(j, true);
            return;
        }
        mlc mlcVar2 = tr8Var.E;
        if (mlcVar2 != null) {
            mlcVar2.p0(j, false);
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        ((za6) this.b).h(f);
    }

    @Override // byb
    public final void E1(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.E = f;
        wdbVar.j = true;
        tr8Var.w(true);
    }

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(t1dVar.a);
        canvas.save();
        canvas.concat(t1dVar.c);
        canvas.drawBitmap(t1dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // ta4
    public final void G(float f, int i) {
        ((za6) this.b).h(f);
    }

    @Override // byb
    public final void H0(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.P = f;
        tr8Var.b();
    }

    @Override // vi4
    public final void I(wi4 wi4Var, boolean z) {
        is1 is1Var = ((xq7) this.b).x;
        if (is1Var != null) {
            is1Var.D(wi4Var.a);
        }
    }

    @Override // r40
    public final void K(kj5 kj5Var) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, kj5Var, (byte) 1));
        }
    }

    @Override // e28
    public final void M(float f) {
        switch (this.a) {
            case 14:
                jh8 jh8Var = (jh8) this.b;
                ac8.e(jh8Var.a).k("-1", f);
                jh8Var.e.setBrushSize(f);
                break;
            default:
                sgb sgbVar = (sgb) this.b;
                ac8.e(sgbVar.z1).k(String.valueOf(t11.a.indexOf(sgbVar.I0.getCurrentBrush())), f);
                emb embVar = sgbVar.u1;
                embVar.c = f;
                sgbVar.F0(embVar, null, false);
                break;
        }
    }

    @Override // w70
    public final void N(int i, int i2) {
        sg5 sg5Var = (sg5) this.b;
        sg5Var.X = i;
        ol.W3(sg5Var.b);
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
    public final ViewGroup O(Activity activity, int i) {
        boolean z;
        String str;
        pc8 pc8Var;
        nl nlVar;
        int i2;
        String str2;
        rc8 rc8Var = (rc8) this.b;
        ArrayList arrayList = rc8Var.B1;
        ArrayList arrayList2 = rc8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            pc8 pc8Var2 = new pc8(activity);
            TextView textView = new TextView(activity);
            pc8Var2.a = textView;
            int i3 = xtb.G6;
            int i4 = rc8.E1;
            stb stbVar = rc8Var.H0;
            boolean z3 = rc8Var.z1;
            vub.X(textView, i3, stbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((pf6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = pf6.a0;
            pc8Var2.addView(textView, tye.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            pc8Var2.b = textView2;
            vub.X(textView2, xtb.z6, rc8Var.H0);
            op8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(pf6.a0 ? 5 : 3);
            boolean z5 = pf6.a0;
            pc8Var2.addView(textView2, tye.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            pc8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            vub.s(imageView, xtb.m6, rc8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = pf6.a0;
            pc8Var2.addView(imageView, tye.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            pc8Var = pc8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                pc8Var2.d = r8;
                int i5 = xtb.M6;
                int i6 = xtb.N6;
                int i7 = xtb.d6;
                r8.d(i5, i6, i7, i7);
                pc8Var2.addView(r8, tye.d(37, 40.0f, (pf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                pc8Var = pc8Var2;
            }
        } else {
            ?? qc8Var = new qc8(activity);
            qc8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = rc8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((nl) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = pf6.d0(rc8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.s(ol.M(30.0f));
            oc0Var.q(tL_userContact_old2);
            af0 af0Var = new af0(activity);
            af0Var.setRoundRadius(ol.M(40.0f));
            af0Var.g(tL_userContact_old2, oc0Var);
            qc8Var.addView(af0Var, tye.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            op8.v(textView3, 1, 17.0f);
            vub.X(textView3, xtb.j5, rc8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(ix2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            qc8Var.addView(textView3, tye.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            pc8Var = qc8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                vub.X(textView4, xtb.r5, rc8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                qc8Var.addView(textView4, tye.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                pc8Var = qc8Var;
            }
        }
        if (z2) {
            pc8 pc8Var3 = pc8Var;
            int i8 = rc8Var.v1;
            char c = 2;
            if (i < i8 || i >= rc8Var.w1) {
                nlVar = (nl) arrayList.get(i - rc8Var.x1);
                int i9 = nlVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(nlVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                nlVar = (nl) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != rc8Var.u1 - 1;
            pc8Var3.a.setText(nlVar.c(true));
            TextView textView5 = pc8Var3.b;
            int i10 = nlVar.c;
            if (i10 == 4) {
                str2 = pf6.M0(2131751744, null);
            } else if (i10 == 3) {
                str2 = pf6.M0(2131751738, null);
            } else if (i10 == 5) {
                str2 = pf6.M0(2131751760, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(nlVar.a(true)) ? pf6.M0(2131751749, null) : pf6.M0(2131751748, null);
            } else {
                int indexOf = nlVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = nlVar.b.substring(0, indexOf);
                    if (nlVar.c != 20) {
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
                                substring = pf6.M0(2131747005, null);
                                break;
                            case 2:
                                substring = pf6.M0(2131747007, null);
                                break;
                            case 3:
                                substring = pf6.M0(2131747006, null);
                                break;
                            case 4:
                                substring = pf6.M0(2131746995, null);
                                break;
                            case 5:
                                substring = pf6.M0(2131746996, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = pc8Var3.d;
            if (r2 != null) {
                r2.c(nlVar.d, false);
            }
            pc8Var3.c.setImageResource(i2);
            pc8Var3.e = z7;
            pc8Var3.setWillNotDraw(!z7);
        }
        return pc8Var;
    }

    @Override // byb
    public final void O1(float f, int i) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null || (arrayList = wdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((wdb) tr8Var.d.T.get(i)).W = f;
    }

    public final void P() {
        ((bs4) this.b).d.R();
    }

    @Override // byb
    public final void P1(float f) {
        wdb wdbVar = ((tr8) this.b).d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.a0 = f;
        wdbVar.j = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        g59 g59Var = ((c59) this.b).e;
        if (g59Var == null || g59Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (g59Var.c.d && i == 2) {
            b = 1;
        }
        g59Var.d = b;
        g59Var.f().edit().putBoolean("qrNoPaidPermanent", g59Var.d == 2).apply();
        byte b2 = g59Var.d;
        if (b2 == 0) {
            if (g59Var.n != 0) {
                ConnectionsManager.getInstance(g59Var.a).cancelRequest(g59Var.n, true);
                g59Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = g59Var.c()) != null) {
            g59Var.f = c;
            g59Var.b.setFreeLink(g59Var.d(c));
        }
        g59Var.n(false, g59Var.d == 1);
    }

    @Override // byb
    public final void S1() {
        ((tr8) this.b).p(null);
    }

    @Override // byb
    public final void V() {
        tr8 tr8Var = (tr8) this.b;
        tr8Var.s(null, null, true);
        ohb ohbVar = ((dhb) tr8Var).D0;
        dhb dhbVar = ohbVar.Y0;
        if (dhbVar != null) {
            dhbVar.s(null, null, true);
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            sgbVar.p0();
        }
        ehb ehbVar = ohbVar.d1;
        if (ehbVar != null) {
            ehbVar.setHasRoundVideo(false);
        }
        wdb wdbVar = ohbVar.L1;
        if (wdbVar != null) {
            File file = wdbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                wdbVar = ohbVar.L1;
                wdbVar.o0 = null;
            }
            if (wdbVar.p0 != null) {
                try {
                    new File(ohbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                ohbVar.L1.p0 = null;
            }
        }
    }

    @Override // byb
    public final void X(boolean z, float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar != null) {
            wdbVar.Z = f;
            wdbVar.j = true;
            mlc mlcVar = tr8Var.e;
            if (mlcVar == null || mlcVar.U() == -9223372036854775807L) {
                return;
            }
            tr8Var.m((long) (f * tr8Var.e.U()));
        }
    }

    @Override // r40
    public final void Y() {
        ((jq6) this.b).u();
    }

    @Override // o7
    public final void Z() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        wz9.d(new rn8(profileActivity, (byte) 4));
    }

    @Override // byb
    public final void Z1(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.t0 = f;
        wdbVar.j = true;
        tr8Var.y(true);
    }

    @Override // uoc, vi4
    public final void a(float f) {
        byte b = this.a;
    }

    public final byte a0() {
        int read = ((g61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // uoc, vi4
    public final boolean b() {
        switch (this.a) {
            case 4:
                return true;
            default:
                return !((xq7) this.b).N;
        }
    }

    @Override // q22
    public final void b0() {
        ol.u1(((b68) this.b).fragmentView.findFocus());
    }

    @Override // byb
    public final void b2(int i, long j) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null || (arrayList = wdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((wdb) tr8Var.d.T.get(i)).X = j;
    }

    @Override // uoc
    public final void c(int i, boolean z) {
        h15 h15Var = (h15) this.b;
        if (h15Var.h2 == i) {
            return;
        }
        h15Var.h2 = i;
        h15Var.Z1.g();
        h15Var.P1.O(true);
    }

    public final int c0() {
        return ((a0() & 255) << 24) | ((a0() & 255) << 16) | ((a0() & 255) << 8) | (a0() & 255);
    }

    @Override // byb
    public final void c1(long j) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.r0 = j;
        wdbVar.j = true;
        tr8Var.y(true);
    }

    public final int d0() {
        return ((a0() & Byte.MAX_VALUE) << 21) | ((a0() & Byte.MAX_VALUE) << 14) | ((a0() & Byte.MAX_VALUE) << 7) | (a0() & Byte.MAX_VALUE);
    }

    @Override // w70
    public final void dismiss() {
        ((sg5) this.b).x.d(true);
    }

    @Override // vi4
    public final void e() {
        ((xq7) this.b).v();
    }

    @Override // byb
    public final void e1(boolean z) {
        zu9 zu9Var;
        ohb ohbVar = ((dhb) ((tr8) this.b)).D0;
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            zu9 zu9Var2 = null;
            if (!z) {
                if (sgbVar.getSelectedEntity() instanceof zu9) {
                    ohbVar.w1.E0(null, true);
                    return;
                }
                return;
            }
            if (sgbVar.getSelectedEntity() instanceof zu9) {
                return;
            }
            x18 x18Var = ohbVar.w1.L0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= x18Var.getChildCount()) {
                    zu9Var = null;
                    break;
                }
                View childAt = x18Var.getChildAt(i2);
                if (childAt instanceof zu9) {
                    zu9Var = (zu9) childAt;
                    break;
                }
                i2++;
            }
            if (zu9Var != null) {
                sgb sgbVar2 = ohbVar.w1;
                x18 x18Var2 = sgbVar2.L0;
                while (true) {
                    if (i >= x18Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = x18Var2.getChildAt(i);
                    if (childAt2 instanceof zu9) {
                        zu9Var2 = (zu9) childAt2;
                        break;
                    }
                    i++;
                }
                sgbVar2.E0(zu9Var2, true);
            }
        }
    }

    @Override // r40
    public final void f(int i) {
        gm6 gm6Var;
        jq6 jq6Var = (jq6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (gm6Var = jq6Var.d1) != null) {
            gm6Var.d(i);
        }
        aj2 aj2Var = jq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new ge((Object) aj2Var, i, (byte) 4));
        }
    }

    @Override // dc9
    public final void g() {
        ((uj4) this.b).j0.finish();
    }

    @Override // r40
    public final void g0(Exception exc) {
        bmd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new g40(aj2Var, exc, (byte) 1));
        }
    }

    @Override // byb
    public final void g2(long j) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.D = j;
        wdbVar.j = true;
        tr8Var.w(true);
    }

    @Override // e28
    public final float get() {
        switch (this.a) {
            case 14:
                jh8 jh8Var = (jh8) this.b;
                t11 currentBrush = jh8Var.e.getCurrentBrush();
                int i = jh8Var.a;
                return currentBrush == null ? ac8.e(i).i : ac8.e(i).f("-1", currentBrush.c());
            default:
                sgb sgbVar = (sgb) this.b;
                t11 currentBrush2 = sgbVar.I0.getCurrentBrush();
                int i2 = sgbVar.z1;
                return currentBrush2 == null ? ac8.e(i2).i : ac8.e(i2).f(String.valueOf(t11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override // dc9
    public final boolean h(float f, float f2, int i, View view) {
        uj4 uj4Var = (uj4) this.b;
        if (view instanceof oka) {
            uj4Var.f(((oka) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof rka) {
            uj4Var.f(((rka) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof kka) {
            uj4Var.f(((kka) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof sy2) {
            uj4Var.f(((sy2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof mh3) {
            if (!uj4Var.p0.x0()) {
                mh3 mh3Var = (mh3) view;
                if (mh3Var.b0(f)) {
                    uj4Var.j0.k(mh3Var);
                    return true;
                }
            }
            uj4Var.f(((mh3) view).getMessage(), view, 0);
        }
        return true;
    }

    public final void h0(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((g61) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // r40
    public final void i(boolean z) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new xgc((byte) 3, aj2Var, z));
        }
    }

    @Override // skc
    public final void invalidate() {
        ((qo4) this.b).o.invalidate();
    }

    @Override // byb
    public final void j(int i) {
        bn2 bn2Var = ((tr8) this.b).F;
        if (bn2Var != null) {
            ArrayList arrayList = bn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                an2 an2Var = (an2) obj;
                if (an2Var.a == i) {
                    an2Var.b.e(true, 1.0f);
                    bn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // r40
    public final void j0() {
        ((jq6) this.b).l1 = true;
    }

    @Override // vi4
    public final boolean k(yi4 yi4Var) {
        return false;
    }

    @Override // sd9
    public final void k0(View view, boolean z) {
        if (z == ((ke8) this.b).Y && (view instanceof dd8)) {
            dd8 dd8Var = (dd8) view;
            dd8Var.y.d(dd8Var);
        }
    }

    @Override // dc9
    public final void l(float f) {
        ((uj4) this.b).j0.j(f);
    }

    @Override // r40
    public final void m(long j) {
        jq6 jq6Var = (jq6) this.b;
        jq6Var.o1 = true;
        aj2 aj2Var = jq6Var.b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new vt((Object) aj2Var, j, (byte) 2));
        }
    }

    @Override // byb
    public final void m0(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.s0 = f;
        wdbVar.j = true;
        tr8Var.y(true);
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // vi4
    public final boolean o() {
        return false;
    }

    @Override // byb
    public final void p1(float f, int i) {
        ArrayList arrayList;
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null || (arrayList = wdbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((wdb) tr8Var.d.T.get(i)).V = f;
    }

    @Override // sd9
    public final void q(boolean z) {
        ro5 ro5Var;
        ke8 ke8Var = (ke8) this.b;
        ke8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            ro5Var = ((e) ke8Var).parentLayout;
            ro5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        ke8Var.L.i1(true);
    }

    @Override // r40
    public final void s(kj5 kj5Var) {
        aj2 aj2Var = ((jq6) this.b).b1;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, kj5Var, (byte) 0));
        }
    }

    @Override // sd9
    public final boolean s0(int i) {
        ke8 ke8Var = (ke8) this.b;
        bs6 bs6Var = ke8Var.K;
        return ke8Var.b.containsKey(bs6Var != null ? Integer.valueOf(((ls6) bs6Var.e.get(i)).C) : ((ps6) ke8Var.f.get(i)).B);
    }

    @Override // byb
    public final void s1(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.F = f;
        wdbVar.j = true;
        tr8Var.w(true);
    }

    @Override // byb
    public final void t(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.u0 = f;
        wdbVar.j = true;
        tr8Var.b();
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        b68 b68Var = (b68) this.b;
        if (b68Var.getParentActivity() == null || (w22Var = b68Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                w22Var.Y(i);
                b68Var.I1(i);
                return;
            }
            w22Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = b68Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = b68Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            ls6 ls6Var = (ls6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            cda cdaVar = new cda();
            String str = ls6Var.h;
            if (str != null) {
                cdaVar.c = str;
            } else {
                cdaVar.c = ls6Var.I;
            }
            arrayList.add(cdaVar);
            ls6Var.e();
        }
        b68Var.J1(arrayList);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                vib vibVar = vib.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // vi4
    public final int u(int i) {
        return 0;
    }

    @Override // r40
    public final void u0() {
        x84 x84Var = ((jq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override // sd9
    public final boolean v(int i) {
        return ((ke8) this.b).M.d(i) == 0;
    }

    @Override // byb
    public final void v0(boolean z) {
        tr8 tr8Var = (tr8) this.b;
        if (tr8Var.i()) {
            tr8Var.F.getClass();
        }
        tr8Var.x(-4, z);
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
        ky8 ky8Var = ((ny8) this.b).h.H0;
        if (ky8Var != null) {
            ky8Var.d();
        }
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // byb
    public final void y(float f) {
        tr8 tr8Var = (tr8) this.b;
        wdb wdbVar = tr8Var.d;
        if (wdbVar == null) {
            return;
        }
        wdbVar.G = f;
        wdbVar.j = true;
        tr8Var.b();
    }

    @Override // r40
    public final void z() {
        ((jq6) this.b).n1 = true;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    private final void T(float f) {
    }

    private final void W(float f) {
    }

    @Override // o7
    public final void J() {
    }

    @Override // uoc
    public final void L(ArrayList arrayList) {
    }

    @Override // w70
    public final void Q() {
    }

    @Override // q22
    public final void R() {
    }

    @Override // uoc
    public final void U() {
    }

    @Override // uoc
    public final void d() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // vi4
    public final void p(int i) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }

    @Override // vi4
    public final void r(int i, int i2) {
    }

    public /* synthetic */ gj4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ gj4(byte b, boolean z) {
        this.a = b;
    }

    @Override // e29
    public final Object get() {
        return new af6((Context) ((ju5) this.b).a);
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
