// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mi4 implements kb9, ujc, vnc, sm5, zm5, j70, z94, l19, n18, e40, bi4, d22, bd9, ml0, jhb {
    public final /* synthetic */ byte a;
    public Object b;

    public mi4(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = pr5.p();
                break;
            case 13:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.b = new qt4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    @Override // e40
    public final void A() {
        d84 d84Var = ((qp6) this.b).Y;
        if (d84Var != null) {
            d84Var.a.j0 = true;
        }
    }

    @Override // e40
    public final void A0(long j, int i, long j2) {
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new v30((Object) ni2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // vnc
    public final boolean B(int i) {
        return false;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // jhb
    public final void C(long j, int i, fa8 fa8Var) {
        dv8 dv8Var = (dv8) this.b;
        int i2 = ProfileStoriesView.t0;
        dv8Var.f(true, false);
        fa8Var.run();
    }

    @Override // z94
    public final void D(float f, int i) {
        ((fa6) this.b).h(f);
    }

    @Override // j70
    public final void E(int i, int i2) {
        yf5 yf5Var = (yf5) this.b;
        yf5Var.X = i;
        gl.W3(yf5Var.b);
    }

    @Override // n18
    public final void F(float f) {
        switch (this.a) {
            case 14:
                sg8 sg8Var = (sg8) this.b;
                jb8.e(sg8Var.a).k("-1", f);
                sg8Var.e.setBrushSize(f);
                break;
            default:
                yfb yfbVar = (yfb) this.b;
                jb8.e(yfbVar.v1).k(String.valueOf(h11.a.indexOf(yfbVar.E0.getCurrentBrush())), f);
                klb klbVar = yfbVar.q1;
                klbVar.c = f;
                yfbVar.D0(klbVar, null, false);
                break;
        }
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
    public final ViewGroup H(Activity activity, int i) {
        boolean z;
        String str;
        yb8 yb8Var;
        fl flVar;
        int i2;
        String str2;
        ac8 ac8Var = (ac8) this.b;
        ArrayList arrayList = ac8Var.B1;
        ArrayList arrayList2 = ac8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            yb8 yb8Var2 = new yb8(activity);
            TextView textView = new TextView(activity);
            yb8Var2.a = textView;
            int i3 = ctb.G6;
            int i4 = ac8.E1;
            ysb ysbVar = ac8Var.H0;
            boolean z3 = ac8Var.z1;
            aub.X(textView, i3, ysbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((ve6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = ve6.a0;
            yb8Var2.addView(textView, uxe.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            yb8Var2.b = textView2;
            aub.X(textView2, ctb.z6, ac8Var.H0);
            yo8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(ve6.a0 ? 5 : 3);
            boolean z5 = ve6.a0;
            yb8Var2.addView(textView2, uxe.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            yb8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            aub.s(imageView, ctb.m6, ac8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = ve6.a0;
            yb8Var2.addView(imageView, uxe.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            yb8Var = yb8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                yb8Var2.d = r8;
                int i5 = ctb.M6;
                int i6 = ctb.N6;
                int i7 = ctb.d6;
                r8.d(i5, i6, i7, i7);
                yb8Var2.addView(r8, uxe.d(37, 40.0f, (ve6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                yb8Var = yb8Var2;
            }
        } else {
            ?? zb8Var = new zb8(activity);
            zb8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = ac8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((fl) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = ve6.d0(ac8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            bc0 bc0Var = new bc0((ysb) null);
            bc0Var.s(gl.M(30.0f));
            bc0Var.q(tL_userContact_old2);
            ne0 ne0Var = new ne0(activity);
            ne0Var.setRoundRadius(gl.M(40.0f));
            ne0Var.g(tL_userContact_old2, bc0Var);
            zb8Var.addView(ne0Var, uxe.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            yo8.v(textView3, 1, 17.0f);
            aub.X(textView3, ctb.j5, ac8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(pw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            zb8Var.addView(textView3, uxe.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            yb8Var = zb8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                aub.X(textView4, ctb.r5, ac8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                zb8Var.addView(textView4, uxe.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                yb8Var = zb8Var;
            }
        }
        if (z2) {
            yb8 yb8Var3 = yb8Var;
            int i8 = ac8Var.v1;
            char c = 2;
            if (i < i8 || i >= ac8Var.w1) {
                flVar = (fl) arrayList.get(i - ac8Var.x1);
                int i9 = flVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(flVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                flVar = (fl) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != ac8Var.u1 - 1;
            yb8Var3.a.setText(flVar.c(true));
            TextView textView5 = yb8Var3.b;
            int i10 = flVar.c;
            if (i10 == 4) {
                str2 = ve6.M0(2131751744, null);
            } else if (i10 == 3) {
                str2 = ve6.M0(2131751738, null);
            } else if (i10 == 5) {
                str2 = ve6.M0(2131751760, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(flVar.a(true)) ? ve6.M0(2131751749, null) : ve6.M0(2131751748, null);
            } else {
                int indexOf = flVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = flVar.b.substring(0, indexOf);
                    if (flVar.c != 20) {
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
                                substring = ve6.M0(2131747010, null);
                                break;
                            case 2:
                                substring = ve6.M0(2131747012, null);
                                break;
                            case 3:
                                substring = ve6.M0(2131747011, null);
                                break;
                            case 4:
                                substring = ve6.M0(2131747000, null);
                                break;
                            case 5:
                                substring = ve6.M0(2131747001, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = yb8Var3.d;
            if (r2 != null) {
                r2.c(flVar.d, false);
            }
            yb8Var3.c.setImageResource(i2);
            yb8Var3.e = z7;
            yb8Var3.setWillNotDraw(!z7);
        }
        return yb8Var;
    }

    public final void I() {
        ((ir4) this.b).d.R();
    }

    @Override // e40
    public final void J(qi5 qi5Var) {
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, qi5Var, (byte) 1));
        }
    }

    @Override // ml0
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return ctb.p1(profileActivity.e2(), zl0Var.a(zl0Var.e));
    }

    public final void N(yc9 yc9Var, c59 c59Var, c59 c59Var2) {
        int i;
        int i2;
        boolean z;
        yc9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(yc9Var);
        recyclerView.h(yc9Var);
        yc9Var.q(false);
        bra braVar = (bra) recyclerView.d0;
        braVar.getClass();
        int i4 = c59Var.b;
        int i5 = c59Var.c;
        View view = yc9Var.a;
        if (c59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = c59Var2.b;
            i = c59Var2.c;
            i2 = i6;
        }
        if (yc9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = yc9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            yc9Var.i = (yc9Var.h - i8) + (i8 * 1000);
            braVar.s(yc9Var, c59Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = braVar.r(yc9Var, c59Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final byte P() {
        int read = ((u51) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int Q() {
        return ((P() & 255) << 24) | ((P() & 255) << 16) | ((P() & 255) << 8) | (P() & 255);
    }

    public final int R() {
        return ((P() & Byte.MAX_VALUE) << 21) | ((P() & Byte.MAX_VALUE) << 14) | ((P() & Byte.MAX_VALUE) << 7) | (P() & Byte.MAX_VALUE);
    }

    public final void S(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((u51) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    public final void T(yc9 yc9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        jc9 jc9Var = recyclerView.y;
        View view = yc9Var.a;
        qi2 qi2Var = recyclerView.b;
        v07 v07Var = jc9Var.a;
        ac9 ac9Var = (ac9) v07Var.b;
        int indexOfChild = ((RecyclerView) ac9Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((bi2) v07Var.c).y(indexOfChild)) {
                v07Var.C0(view);
            }
            ac9Var.G(indexOfChild);
        }
        qi2Var.h(view);
    }

    @Override // ml0
    public final int V() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return yn2.f(profileActivity.e2(), 553648127, zl0Var.a(zl0Var.c));
    }

    @Override // e40
    public final void W() {
        ((qp6) this.b).u();
    }

    @Override // vnc
    public final void a(float f) {
        byte b = this.a;
    }

    @Override // vnc
    public final boolean b() {
        switch (this.a) {
            case 4:
                return true;
            default:
                return !((gq7) this.b).M;
        }
    }

    @Override // d22
    public final void b0() {
        gl.u1(((j58) this.b).fragmentView.findFocus());
    }

    @Override // vnc
    public final void c(int i, boolean z) {
        n05 n05Var = (n05) this.b;
        if (n05Var.h2 == i) {
            return;
        }
        n05Var.h2 = i;
        n05Var.Z1.g();
        n05Var.P1.O(true);
    }

    @Override // j70
    public final void dismiss() {
        ((yf5) this.b).x.d(true);
    }

    @Override // bi4
    public final void e() {
        ((gq7) this.b).u();
    }

    @Override // e40
    public final void e0(Exception exc) {
        ald.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 1));
        }
    }

    @Override // e40
    public final void f(int i) {
        ml6 ml6Var;
        qp6 qp6Var = (qp6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ml6Var = qp6Var.d1) != null) {
            ml6Var.d(i);
        }
        ni2 ni2Var = qp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new yd((Object) ni2Var, i, (byte) 4));
        }
    }

    @Override // kb9
    public final void g() {
        ((aj4) this.b).j0.finish();
    }

    @Override // ml0
    public final int g0() {
        return 0;
    }

    @Override // ml0
    public final float g1() {
        return 0.0f;
    }

    @Override // n18
    public final float get() {
        switch (this.a) {
            case 14:
                sg8 sg8Var = (sg8) this.b;
                h11 currentBrush = sg8Var.e.getCurrentBrush();
                int i = sg8Var.a;
                return currentBrush == null ? jb8.e(i).i : jb8.e(i).f("-1", currentBrush.c());
            default:
                yfb yfbVar = (yfb) this.b;
                h11 currentBrush2 = yfbVar.E0.getCurrentBrush();
                int i2 = yfbVar.v1;
                return currentBrush2 == null ? jb8.e(i2).i : jb8.e(i2).f(String.valueOf(h11.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override // kb9
    public final boolean h(float f, float f2, int i, View view) {
        aj4 aj4Var = (aj4) this.b;
        if (view instanceof xja) {
            aj4Var.f(((xja) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof aka) {
            aj4Var.f(((aka) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof tja) {
            aj4Var.f(((tja) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof zx2) {
            aj4Var.f(((zx2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof tg3) {
            if (!aj4Var.p0.j0()) {
                tg3 tg3Var = (tg3) view;
                if (tg3Var.Z(f)) {
                    aj4Var.j0.C(tg3Var);
                    return true;
                }
            }
            aj4Var.f(((tg3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // ml0
    public final int h1() {
        return 0;
    }

    @Override // e40
    public final void i(boolean z) {
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new agc((byte) 3, ni2Var, z));
        }
    }

    @Override // e40
    public final void i0() {
        ((qp6) this.b).l1 = true;
    }

    @Override // ujc
    public final void invalidate() {
        ((xn4) this.b).o.invalidate();
    }

    @Override // bi4
    public final boolean k(ei4 ei4Var) {
        return false;
    }

    @Override // bd9
    public final void k0(View view, boolean z) {
        if (z == ((td8) this.b).Y && (view instanceof mc8)) {
            mc8 mc8Var = (mc8) view;
            mc8Var.y.d(mc8Var);
        }
    }

    @Override // kb9
    public final void l(float f) {
        ((aj4) this.b).j0.k(f);
    }

    @Override // e40
    public final void m(long j) {
        qp6 qp6Var = (qp6) this.b;
        qp6Var.o1 = true;
        ni2 ni2Var = qp6Var.b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new ht((Object) ni2Var, j, (byte) 2));
        }
    }

    @Override // jhb
    public final boolean n(long j, int i, int i2, int i3, khb khbVar) {
        ImageReceiver imageReceiver;
        a09 a09Var;
        a09 a09Var2;
        khbVar.b = null;
        khbVar.c = null;
        dv8 dv8Var = (dv8) this.b;
        av8 av8Var = dv8Var.h;
        ArrayList arrayList = dv8Var.x;
        if (dv8Var.O < 0.2f) {
            khbVar.b = av8Var.getImageReceiver();
            khbVar.c = null;
            khbVar.a = av8Var;
            khbVar.h = 0.0f;
            khbVar.i = gl.q.y;
            khbVar.g = (View) dv8Var.getParent();
            khbVar.d = dv8Var.E;
            khbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                a09Var = null;
                a09Var2 = null;
                break;
            }
            a09 a09Var3 = (a09) arrayList.get(i4);
            if (a09Var3.e < 1.0f || a09Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                a09 d = ProfileStoriesView.d(i5 >= 0 ? (a09) arrayList.get(i5) : null, i6 >= 0 ? (a09) arrayList.get(i6) : null, a09Var3);
                imageReceiver = a09Var3.b;
                a09Var2 = d;
                a09Var = a09Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        khbVar.c = imageReceiver;
        khbVar.b = null;
        khbVar.a = dv8Var;
        khbVar.h = 0.0f;
        khbVar.i = gl.q.y;
        khbVar.g = (View) dv8Var.getParent();
        if (a09Var == null || a09Var2 == null) {
            khbVar.f = null;
            return true;
        }
        khbVar.f = new wg(this, new RectF(a09Var.m), a09Var, new RectF(a09Var2.m), a09Var2);
        return true;
    }

    @Override // bi4
    public final boolean o() {
        return false;
    }

    @Override // d22
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override // bd9
    public final void q(boolean z) {
        xn5 xn5Var;
        td8 td8Var = (td8) this.b;
        td8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            xn5Var = ((e) td8Var).parentLayout;
            xn5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        td8Var.L.i1(true);
    }

    @Override // ml0
    public final int r1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return ctb.p1(profileActivity.e2(), zl0Var.a(zl0Var.b));
    }

    @Override // bd9
    public final boolean s0(int i) {
        td8 td8Var = (td8) this.b;
        ir6 ir6Var = td8Var.K;
        return td8Var.b.containsKey(ir6Var != null ? Integer.valueOf(((sr6) ir6Var.e.get(i)).C) : ((wr6) td8Var.f.get(i)).B);
    }

    @Override // e40
    public final void t(qi5 qi5Var) {
        ni2 ni2Var = ((qp6) this.b).b1;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, qi5Var, (byte) 0));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                bib bibVar = bib.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ha) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 17:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // bi4
    public final int u(int i) {
        return 0;
    }

    @Override // ml0
    public final int u0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        zl0 zl0Var = profileActivity.M5;
        return yn2.f(profileActivity.e2(), 352321535, zl0Var.a(zl0Var.d));
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ((fa6) this.b).h(f);
    }

    @Override // e40
    public final void v0() {
        d84 d84Var = ((qp6) this.b).Y;
        if (d84Var != null) {
            d84Var.a();
        }
    }

    @Override // bd9
    public final boolean w(int i) {
        return ((td8) this.b).M.d(i) == 0;
    }

    @Override // ml0
    public final float w0() {
        return -1.0f;
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // e40
    public final void y() {
        ((qp6) this.b).n1 = true;
    }

    @Override // ml0
    public final float y0() {
        return -1.0f;
    }

    @Override // bi4
    public final void z(ci4 ci4Var, boolean z) {
        vr1 vr1Var = ((gq7) this.b).w;
        if (vr1Var != null) {
            vr1Var.E(ci4Var.a);
        }
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var;
        j58 j58Var = (j58) this.b;
        if (j58Var.getParentActivity() == null || (j22Var = j58Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                j22Var.Y(i);
                j58Var.H1(i);
                return;
            }
            j22Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = j58Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = j58Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            sr6 sr6Var = (sr6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            mca mcaVar = new mca();
            String str = sr6Var.h;
            if (str != null) {
                mcaVar.c = str;
            } else {
                mcaVar.c = sr6Var.I;
            }
            arrayList.add(mcaVar);
            sr6Var.e();
        }
        j58Var.I1(arrayList);
    }

    private final void K(float f) {
    }

    private final void M(float f) {
    }

    @Override // j70
    public final void G() {
    }

    @Override // d22
    public final void L() {
    }

    @Override // vnc
    public final void O(ArrayList arrayList) {
    }

    @Override // vnc
    public final void d() {
    }

    @Override // vnc
    public final void d0() {
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // jhb
    public final void j(boolean z) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // bi4
    public final void r(int i) {
    }

    public /* synthetic */ mi4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ mi4(byte b, boolean z) {
        this.a = b;
    }

    @Override // bi4
    public final void s(int i, int i2) {
    }

    @Override // m19
    public final Object get() {
        return new ge6((Context) ((fo3) this.b).b);
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
