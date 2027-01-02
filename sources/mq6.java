// default package

import android.content.Context;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mq6 implements q6a, vu7, gb1, tw8, ib9, q7, vb8, xof, iy1, ynf, r9b, jg9, i14, sf9, zo5, cr9, ny8, iv9, my8, zl3, uu9 {
    public final /* synthetic */ byte a;
    public final Object b;

    public mq6(Context context, xy6 xy6Var) {
        this.a = (byte) 0;
        wy6 wy6Var = ((ny6) xy6Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new gq6(context, wy6Var);
        } else {
            this.b = new fq6(context, wy6Var);
        }
    }

    @Override // iy1
    public final boolean A0(long j) {
        return false;
    }

    @Override // sf9
    public final void B0(CharSequence charSequence) {
        aj9 aj9Var = ((cj9) this.b).K;
        if (aj9Var != null) {
            li9 li9Var = (li9) aj9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            li9Var.a.D4(charSequence.toString());
        }
    }

    @Override // jg9
    public final void C(kg9 kg9Var, int i, int i2) {
        zh9 zh9Var;
        fte textSelectionHelper;
        ai9 ai9Var;
        fte textSelectionHelper2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                zf9 zf9Var = (zf9) obj;
                if (!zf9Var.n && i != i2 && (zh9Var = zf9Var.h) != null && (textSelectionHelper = zh9Var.a.getTextSelectionHelper()) != null) {
                    if (!textSelectionHelper.w() || textSelectionHelper.W != zf9Var) {
                        zf9Var.post(new j01((Object) this, (Object) kg9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
                        break;
                    }
                }
                break;
            default:
                wl9 wl9Var = (wl9) obj;
                if (!wl9Var.n && i != i2 && (ai9Var = wl9Var.H) != null && (textSelectionHelper2 = ai9Var.a.getTextSelectionHelper()) != null) {
                    kg9Var.post(new j01((Object) this, (Object) kg9Var, i2, (Object) textSelectionHelper2, i, (byte) 7));
                    break;
                }
                break;
        }
    }

    @Override // iy1
    public final boolean C0() {
        return false;
    }

    @Override // i14
    public final void D0(String str) {
        ch9 ch9Var = (ch9) this.b;
        kg9 B0 = ch9Var.B0();
        if (B0 != null) {
            int C0 = ch9Var.C0(B0);
            try {
                CharSequence m = lw3.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == ch9Var.V0) {
                    ch9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // jg9
    public final void E1(kg9 kg9Var) {
        em0 em0Var;
        ni9 ni9Var;
        ArrayList arrayList;
        int indexOf;
        em0 em0Var2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                zf9 zf9Var = (zf9) obj;
                zh9 zh9Var = zf9Var.h;
                if (zh9Var != null && (em0Var = zf9Var.f) != null && (indexOf = (arrayList = (ni9Var = zh9Var.a).w3).indexOf(em0Var)) >= 0) {
                    ejc ejcVar = (ejc) em0Var.b;
                    if (!ejcVar.open) {
                        ejcVar.open = true;
                        ni9Var.j3.O(true);
                    }
                    int i = indexOf + 1;
                    if (i < arrayList.size() && !((em0) arrayList.get(i)).i && !ni9.C3((em0) arrayList.get(i))) {
                        ni9Var.post(new mh9(ni9Var, (em0) arrayList.get(i), (byte) 25));
                        break;
                    }
                }
                break;
            default:
                wl9 wl9Var = (wl9) obj;
                ai9 ai9Var = wl9Var.H;
                if (ai9Var != null && (em0Var2 = wl9Var.y) != null) {
                    ai9Var.a.c4(em0Var2);
                    break;
                }
                break;
        }
    }

    @Override // r9b
    public final void F(long j, int i, p88 p88Var) {
        ls8 ls8Var = (ls8) this.b;
        int i2 = ProfileStoriesView.w0;
        ls8Var.f(true, false);
        p88Var.run();
    }

    @Override // i14
    public final int G() {
        return 0;
    }

    @Override // iy1
    public final boolean G0() {
        return false;
    }

    @Override // xof
    public final void I() {
        Iterator it = ((ni8) this.b).h.iterator();
        while (it.hasNext()) {
            ki8 ki8Var = (ki8) it.next();
            ki8Var.i.execute(new ji8(ki8Var.h, (byte) 1));
        }
    }

    @Override // gb1
    public final void J(String str) {
        String c = i4h.c(str);
        if (TextUtils.isEmpty(c)) {
            pm.h3(new ph6((byte) 8));
        } else {
            rd7.w1(((xm7) this.b).a).e2().Q(c, null, new rn0((byte) 19));
        }
    }

    @Override // iv9
    public final xj6 J0() {
        return null;
    }

    @Override // jg9
    public final boolean J1(boolean z) {
        byte b = this.a;
        return false;
    }

    @Override // i14
    public final boolean J2() {
        return ((ch9) this.b).G0;
    }

    @Override // jg9
    public final boolean K(kg9 kg9Var) {
        byte b = this.a;
        return false;
    }

    @Override // sf9
    public final ete K0() {
        return (cj9) this.b;
    }

    @Override // ib9
    public final void N() {
        wb wbVar = ((j8b) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // q6a
    public final void O0() {
        ((u27) this.b).Q();
    }

    @Override // iy1
    public final void P(CharSequence charSequence, boolean z, int i, int i2, long j) {
        PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
        ArrayList arrayList = popupNotificationActivity.e0;
        if (popupNotificationActivity.U == null) {
            return;
        }
        int i3 = popupNotificationActivity.W;
        if (i3 >= 0 && i3 < arrayList.size()) {
            arrayList.remove(popupNotificationActivity.W);
        }
        rd7.w1(popupNotificationActivity.U.K1).u3(n57.E0(popupNotificationActivity.U.k), popupNotificationActivity.U.j1(), Math.max(0, popupNotificationActivity.U.j1()), popupNotificationActivity.U.k.date, true, 0L, 0, true, 0);
        popupNotificationActivity.U = null;
        popupNotificationActivity.f();
    }

    @Override // i14
    public final boolean P2() {
        return false;
    }

    @Override // vb8
    public final void Q(String str) {
        ((ec8) this.b).u0(str);
    }

    @Override // jg9
    public final void Q0(CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                zh9 zh9Var = ((zf9) obj).h;
                if (zh9Var != null && charSequence != null && charSequence.length() > 0) {
                    zh9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
            default:
                ai9 ai9Var = ((wl9) obj).H;
                if (ai9Var != null && charSequence != null && charSequence.length() > 0) {
                    ai9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // iy1
    public final ohd S() {
        return null;
    }

    @Override // xof
    public final void T(zof zofVar) {
        Iterator it = ((ni8) this.b).h.iterator();
        while (it.hasNext()) {
            ki8 ki8Var = (ki8) it.next();
            kmf a = kmf.a(zofVar, -9223372036854775807L);
            ki8Var.i.execute(new uv7((Object) ki8Var, (Object) ki8Var.h, (Object) a, (byte) 21));
        }
    }

    @Override // iy1
    public final boolean T0() {
        return false;
    }

    @Override // sf9
    public final em0 U0() {
        return ((cj9) this.b).a;
    }

    @Override // ib9
    public final void V() {
        j8b j8bVar = (j8b) this.b;
        if (j8bVar.G0) {
            j8bVar.G0 = false;
        } else {
            j8bVar.O0.b(1);
            j8bVar.s((x11) x11.a.get(0));
        }
    }

    @Override // sf9
    public final boolean W0() {
        aj9 aj9Var = ((cj9) this.b).K;
        return aj9Var != null && ((li9) aj9Var).a.e5();
    }

    @Override // i14
    public final void W1(ArrayList arrayList) {
        ((ch9) this.b).presentFragment(new StickersActivity(5, arrayList));
    }

    public final void X() {
        ik7 ik7Var = (ik7) this.b;
        ik7Var.q = true;
        if (!ik7Var.i.isEmpty()) {
            ik7Var.b();
            return;
        }
        ce3 ce3Var = ik7Var.n;
        ce3Var.getClass();
        ce3Var.k();
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    @Override // jg9
    public final boolean Y(kg9 kg9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                zf9 zf9Var = (zf9) obj;
                if (zf9Var.h != null && zf9Var.f != null && kg9Var.length() == 0) {
                    zf9Var.h.a(zf9Var.f);
                    break;
                }
                break;
            default:
                kg9 kg9Var2 = ((wl9) obj).f;
                kg9Var2.P();
                kg9Var2.setSelection(kg9Var2.length());
                break;
        }
        return true;
    }

    @Override // sf9
    public final void Y0(int i, int i2) {
        gh9 gh9Var;
        aj9 aj9Var = ((cj9) this.b).K;
        if (aj9Var == null || (gh9Var = ((li9) aj9Var).a.U3) == null) {
            return;
        }
        gh9Var.f(i, i2);
    }

    @Override // iy1
    public final void Z0() {
        PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
        n57 n57Var = popupNotificationActivity.U;
        if (n57Var != null) {
            rd7.w1(n57Var.K1).U4(0, popupNotificationActivity.O, n57.E0(popupNotificationActivity.U.k), 0L, null);
        }
    }

    @Override // i14
    public final long a() {
        return 0L;
    }

    @Override // i14
    public final boolean a0() {
        return false;
    }

    @Override // ib9
    public final void a1() {
        j8b j8bVar = (j8b) this.b;
        j8bVar.h0.a.o();
        j8bVar.H0.setViewHidden(false);
    }

    @Override // i14, f2b
    public final boolean b() {
        return false;
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
        ((ik9) this.b).u0(true);
    }

    @Override // zl3
    public final void c(xj6 xj6Var, ArrayList arrayList) {
        lda ldaVar = (lda) this.b;
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((am3) arrayList.get(i)).a;
            if ((tLObject instanceof jlb) && !lc2.B((jlb) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        ldaVar.y2 = arrayList;
        for (int i2 = 0; i2 < ldaVar.y2.size(); i2++) {
            am3 am3Var = (am3) ldaVar.y2.get(i2);
            TLObject tLObject2 = am3Var.a;
            if (tLObject2 instanceof w8d) {
                rd7.w1(ldaVar.a).n4((w8d) am3Var.a, true, false);
            } else if (tLObject2 instanceof jlb) {
                rd7.w1(ldaVar.a).f4(true, (jlb) am3Var.a);
            } else if (tLObject2 instanceof eub) {
                rd7.w1(ldaVar.a).k4((eub) am3Var.a, true);
            }
        }
        ldaVar.G1.f();
    }

    @Override // jg9
    public final void d(kg9 kg9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                zh9 zh9Var = ((zf9) obj).h;
                if (zh9Var != null) {
                    ni9 ni9Var = zh9Var.a;
                    ni9Var.r4(kg9Var);
                    ni9Var.s3.q(kg9Var, true);
                    break;
                }
                break;
            case 19:
            default:
                ai9 ai9Var = ((wl9) obj).H;
                if (ai9Var != null) {
                    ni9 ni9Var2 = ai9Var.a;
                    ni9Var2.r4(kg9Var);
                    ni9Var2.s3.q(kg9Var, true);
                    break;
                }
                break;
            case 20:
                aj9 aj9Var = ((cj9) obj).K;
                if (aj9Var != null) {
                    ni9 ni9Var3 = ((li9) aj9Var).a;
                    ni9Var3.r4(kg9Var);
                    ni9Var3.s3.q(kg9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // uu9
    public final void e(float f) {
        yga ygaVar = (yga) this.b;
        t7 t7Var = ygaVar.e0;
        ega[] egaVarArr = ygaVar.b0;
        if (f != 1.0f || egaVarArr[1].getVisibility() == 0) {
            if (ygaVar.a1) {
                egaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                egaVarArr[1].setTranslationX(egaVarArr[0].getMeasuredWidth() - (egaVarArr[0].getMeasuredWidth() * f));
            } else {
                egaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                egaVarArr[1].setTranslationX((egaVarArr[0].getMeasuredWidth() * f) - egaVarArr[0].getMeasuredWidth());
            }
            ygaVar.a1(ygaVar.getTabProgress());
            float W = ygaVar.W(f);
            ygaVar.g0 = W;
            ygaVar.i0.setVisibility((W == 0.0f || !ygaVar.q() || ygaVar.o0()) ? 4 : 0);
            if (t7Var == null || ygaVar.q()) {
                ygaVar.f0 = ygaVar.X(f);
                ygaVar.R1();
            } else {
                ygaVar.setSearchItemVisibility(ygaVar.z0() ? 8 : 4);
                ygaVar.f0 = 0.0f;
            }
            ygaVar.M1(false);
            if (f == 1.0f) {
                ega egaVar = egaVarArr[0];
                egaVarArr[0] = egaVarArr[1];
                egaVarArr[1] = egaVar;
                egaVar.setVisibility(8);
                if (t7Var != null && ygaVar.o0 == 2) {
                    ygaVar.setSearchItemVisibility(ygaVar.z0() ? 8 : 4);
                }
                ygaVar.o0 = (byte) 0;
                ygaVar.w1();
            }
        }
    }

    @Override // i14, f2b
    public final boolean f() {
        return false;
    }

    @Override // jg9
    public final void f0() {
        em0 em0Var;
        switch (this.a) {
            case 18:
                zf9 zf9Var = (zf9) this.b;
                zh9 zh9Var = zf9Var.h;
                if (zh9Var != null && (em0Var = zf9Var.f) != null) {
                    zh9Var.a(em0Var);
                    break;
                }
                break;
        }
    }

    @Override // sf9
    public final void f1() {
        aj9 aj9Var = ((cj9) this.b).K;
        if (aj9Var != null) {
            ni9 ni9Var = ((li9) aj9Var).a;
            gh9 gh9Var = ni9Var.U3;
            if (gh9Var != null) {
                gh9Var.g();
            }
            ni9Var.s3.onContentChanged();
        }
    }

    @Override // uu9
    public final void g(int i, boolean z) {
        yga ygaVar = (yga) this.b;
        ygaVar.R0 = true;
        ega[] egaVarArr = ygaVar.b0;
        if (egaVarArr[0].y == i) {
            return;
        }
        efa efaVar = ygaVar.P;
        if (efaVar != null && i == 8) {
            efaVar.b.h(1.0f, 0);
        }
        ega egaVar = egaVarArr[1];
        egaVar.y = i;
        egaVar.setVisibility(0);
        ygaVar.k0();
        ygaVar.E1(true);
        ygaVar.a1 = z;
        ygaVar.Z0();
        ygaVar.m(!ygaVar.w0(i));
        ygaVar.M1(true);
    }

    @Override // iy1
    public final bu1 g0() {
        return null;
    }

    @Override // ny8
    public final Object get() {
        switch (this.a) {
            case 24:
                return new au9(au9.d, (Context) ((kg4) this.b).a, "com.google.android.datatransport.events");
            default:
                return new u8a((e9a) ((my8) this.b).get());
        }
    }

    @Override // xof
    public final void h(bpf bpfVar) {
        Iterator it = ((ni8) this.b).h.iterator();
        while (it.hasNext()) {
            ki8 ki8Var = (ki8) it.next();
            ki8Var.i.execute(new j58(ki8Var.h, bpfVar, (byte) 21));
        }
    }

    @Override // ib9
    public final boolean h0() {
        j8b j8bVar = (j8b) this.b;
        boolean z = j8bVar.n0 == null;
        if (!z) {
            j8bVar.x0(null, true);
        }
        return z;
    }

    @Override // uu9
    public final void i() {
        int a;
        yga ygaVar = (yga) this.b;
        ygaVar.R0 = true;
        ygaVar.w();
        ega[] egaVarArr = ygaVar.b0;
        int i = egaVarArr[0].y;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = pm.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? pm.M(58.0f) : pm.M(60.0f);
                }
            }
            a = pm.M(56.0f);
        } else {
            a = cha.a(1);
        }
        ega egaVar = egaVarArr[0];
        int i2 = egaVar.y;
        gfa gfaVar = egaVar.s;
        if ((i2 == 0 ? (gfaVar.K0() / ygaVar.f1[0]) * a : gfaVar.K0() * a) < egaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            egaVarArr[0].h.E0(0);
            return;
        }
        ox6 ox6Var = egaVarArr[0].x;
        ox6Var.b = 1;
        ox6Var.g(0, 0, false, false);
    }

    @Override // iy1
    public final boolean j0() {
        return true;
    }

    @Override // vb8
    public final void k() {
        ec8 ec8Var = (ec8) this.b;
        ec8Var.a.i0();
        ec8Var.b.i0();
    }

    @Override // q6a
    public final void k1(Location location) {
        u27 u27Var = (u27) this.b;
        w8d w8dVar = u27Var.A0;
        if (w8dVar == null || !w8dVar.bot_inline_geo) {
            return;
        }
        u27Var.D0 = location;
        u27Var.T(true, w8dVar, u27Var.v0, "");
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        ch9 ch9Var = (ch9) this.b;
        kg9 B0 = ch9Var.B0();
        if (B0 != null) {
            int C0 = ch9Var.C0(B0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                pn pnVar = dsbVar != null ? new pn(dsbVar, B0.getPaint().getFontMetricsInt()) : new pn(j, B0.getPaint().getFontMetricsInt());
                pnVar.cacheType = en.f();
                spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                B0.setText(B0.getText().insert(C0, spannableString));
                int length = C0 + spannableString.length();
                B0.setSelection(length, length);
                if (B0 == ch9Var.V0) {
                    ch9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // i14
    public final void m0(int i) {
        kg9 focusedEditTextOrNull;
        ch9 ch9Var = (ch9) this.b;
        if (i != 0 && (focusedEditTextOrNull = ch9Var.T.getFocusedEditTextOrNull()) != null) {
            ch9Var.V0 = focusedEditTextOrNull;
            ch9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        boolean z = i != 0;
        ch9Var.G0 = z;
        ch9Var.h0(z);
    }

    @Override // jg9
    public final void m1(Editable editable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                zf9 zf9Var = (zf9) obj;
                em0 em0Var = zf9Var.f;
                if (em0Var != null) {
                    em0Var.s = true;
                    em0Var.r = zf9Var.d.u2;
                }
                if (em0Var != null) {
                    oic oicVar = em0Var.b;
                    if (oicVar instanceof ejc) {
                        ((ejc) oicVar).title = gqg.f(editable);
                    }
                }
                zh9 zh9Var = zf9Var.h;
                if (zh9Var != null && zf9Var.f != null) {
                    ni9 ni9Var = zh9Var.a;
                    gh9 gh9Var = ni9Var.U3;
                    if (gh9Var != null) {
                        gh9Var.g();
                    }
                    ni9Var.s3.onContentChanged();
                    break;
                }
                break;
            default:
                wl9 wl9Var = (wl9) obj;
                if (wl9Var.y != null) {
                    wl9Var.v();
                    ai9 ai9Var = wl9Var.H;
                    if (ai9Var != null) {
                        ni9 ni9Var2 = ai9Var.a;
                        gh9 gh9Var2 = ni9Var2.U3;
                        if (gh9Var2 != null) {
                            gh9Var2.g();
                        }
                        ni9Var2.s3.onContentChanged();
                    }
                    oic oicVar2 = wl9Var.y.b;
                    if (!(oicVar2 instanceof ekc)) {
                        if (oicVar2 instanceof vic) {
                            wl9Var.invalidate();
                            int measuredWidth = wl9Var.getMeasuredWidth();
                            if (measuredWidth > 0) {
                                if (wl9Var.e(measuredWidth, wl9Var.getPaddingBottom() + wl9Var.h.getMeasuredHeight() + wl9Var.b.getMeasuredHeight() + wl9Var.getPaddingTop()) == wl9Var.S) {
                                }
                            }
                            wl9Var.requestLayout();
                            break;
                        }
                    } else {
                        wl9Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // q7
    public final void n() {
        wb8 wb8Var = (wb8) this.b;
        wb8Var.U.setText(md6.M0(wb8Var.c0 ? 2131744869 : 2131744868, null));
        wb8Var.U.setIcon(wb8Var.c0 ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // jg9
    public final boolean o() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                zf9 zf9Var = (zf9) obj;
                zh9 zh9Var = zf9Var.h;
                if (zh9Var == null || zf9Var.f == null) {
                    return false;
                }
                return zh9Var.a.e5();
            default:
                wl9 wl9Var = (wl9) obj;
                ai9 ai9Var = wl9Var.H;
                if (ai9Var == null || wl9Var.y == null) {
                    return false;
                }
                return ai9Var.a.e5();
        }
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // i14
    public final void o2() {
        ((ch9) this.b).presentFragment(new StickersActivity(0, null));
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
        byte b = this.a;
    }

    @Override // xof
    public final void onFirstFrameRendered() {
        Iterator it = ((ni8) this.b).h.iterator();
        while (it.hasNext()) {
            ki8 ki8Var = (ki8) it.next();
            ki8Var.i.execute(new ji8(ki8Var.h, (byte) 2));
        }
    }

    @Override // cr9
    public final void onRejoinRequested() {
        pm.h3(new vf9(this, (byte) 14));
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ro8 ro8Var = (ro8) obj;
                aof aofVar = ro8Var.y;
                if (aofVar != null) {
                    boolean c0 = aofVar.c0();
                    qo8 qo8Var = ro8Var.Q;
                    if (!c0) {
                        pm.r(qo8Var);
                        break;
                    } else {
                        pm.h3(qo8Var);
                        break;
                    }
                }
                break;
            default:
                w69 w69Var = (w69) obj;
                if (z && w69Var.n.S() >= 0) {
                    w69Var.x = true;
                }
                bi8 bi8Var = w69Var.f;
                xs8 xs8Var = w69Var.y;
                bi8Var.a(z, true);
                pm.r(xs8Var);
                if (z) {
                    pm.i3(xs8Var, 16L);
                    break;
                }
                break;
        }
    }

    @Override // cr9
    public final void onStreamChannels(ArrayList arrayList) {
        pm.h3(new hf9(this, arrayList, (byte) 21));
    }

    @Override // ynf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 12:
                np9 np9Var = ((ro8) this.b).x;
                if (np9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(np9Var.D0 - f2) >= 1.0E-4f) {
                        np9Var.D0 = f2;
                        np9Var.requestLayout();
                        break;
                    }
                }
                break;
        }
    }

    @Override // r9b
    public final boolean q(long j, int i, int i2, int i3, s9b s9bVar) {
        ImageReceiver imageReceiver;
        cx8 cx8Var;
        cx8 cx8Var2;
        s9bVar.b = null;
        s9bVar.c = null;
        ls8 ls8Var = (ls8) this.b;
        js8 js8Var = ls8Var.h;
        ArrayList arrayList = ls8Var.x;
        if (ls8Var.R < 0.2f) {
            s9bVar.b = js8Var.getImageReceiver();
            s9bVar.c = null;
            s9bVar.a = js8Var;
            s9bVar.h = 0.0f;
            s9bVar.i = pm.q.y;
            s9bVar.g = (View) ls8Var.getParent();
            s9bVar.d = ls8Var.H;
            s9bVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                cx8Var = null;
                cx8Var2 = null;
                break;
            }
            cx8 cx8Var3 = (cx8) arrayList.get(i4);
            if (cx8Var3.e < 1.0f || cx8Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                cx8 d = ProfileStoriesView.d(i5 >= 0 ? (cx8) arrayList.get(i5) : null, i6 >= 0 ? (cx8) arrayList.get(i6) : null, cx8Var3);
                imageReceiver = cx8Var3.b;
                cx8Var2 = d;
                cx8Var = cx8Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        s9bVar.c = imageReceiver;
        s9bVar.b = null;
        s9bVar.a = ls8Var;
        s9bVar.h = 0.0f;
        s9bVar.i = pm.q.y;
        s9bVar.g = (View) ls8Var.getParent();
        if (cx8Var == null || cx8Var2 == null) {
            s9bVar.f = null;
            return true;
        }
        s9bVar.f = new ti(this, new RectF(cx8Var.m), cx8Var, new RectF(cx8Var2.m), cx8Var2);
        return true;
    }

    @Override // gb1
    public final boolean q0(String str, za1 za1Var) {
        return false;
    }

    @Override // sf9
    public final void r() {
        cj9 cj9Var = (cj9) this.b;
        aj9 aj9Var = cj9Var.K;
        if (aj9Var != null) {
            ((li9) aj9Var).a.c4(cj9Var.a);
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        h77 h77Var = (h77) this.b;
        wr5 J0 = pm.J0(mbgVar, false);
        h77Var.d = J0;
        h77Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        h77Var.I.requestLayout();
        return mbg.b;
    }

    @Override // iy1
    public final boolean s() {
        return false;
    }

    @Override // i14
    public final boolean s0() {
        return false;
    }

    public final nv6 t() {
        nv6 nv6Var = (nv6) this.b;
        if (nv6Var.a == null) {
            ld6.l("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(nv6Var.d) && nv6Var.d < 0.0d) {
            ld6.l("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(nv6Var.e)) {
            ld6.l("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(nv6Var.f) && nv6Var.f >= 0.0d) {
            return nv6Var;
        }
        ld6.l("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // sf9
    public final void t1() {
        aj9 aj9Var = ((cj9) this.b).K;
        if (aj9Var != null) {
            ((li9) aj9Var).a.f4();
        }
    }

    @Override // jg9
    public final void u(int i, int i2) {
        gh9 gh9Var;
        switch (this.a) {
            case 18:
                break;
            default:
                wl9 wl9Var = (wl9) this.b;
                ai9 ai9Var = wl9Var.H;
                if (ai9Var != null && wl9Var.y != null && (gh9Var = ai9Var.a.U3) != null) {
                    gh9Var.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // sf9
    public final fte u0() {
        aj9 aj9Var = ((cj9) this.b).K;
        if (aj9Var != null) {
            return ((li9) aj9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // ib9
    public final void u1() {
        j8b j8bVar = (j8b) this.b;
        if (j8bVar.n0 != null) {
            j8bVar.x0(null, true);
        }
        j8bVar.H0.setViewHidden(true);
    }

    @Override // iy1
    public final int v0() {
        return 0;
    }

    @Override // iy1
    public final int w() {
        return 0;
    }

    @Override // iy1
    public final i0d w0() {
        return null;
    }

    @Override // uu9
    public final boolean w1(int i, View view) {
        x8d x8dVar;
        upc upcVar;
        yga ygaVar = (yga) this.b;
        e eVar = ygaVar.k1;
        if (eVar != null) {
            boolean q0 = ygaVar.q0();
            if (yga.a0(i, q0) != null) {
                byte b = 5;
                if (q0) {
                    if (lc2.w(5, eVar.getMessagesController().O0(Long.valueOf(ygaVar.W0.id)))) {
                        upcVar = ygaVar.W0.main_tab;
                        if (upcVar != null || (i != yga.b0(upcVar) && ygaVar.I1 != i)) {
                            uv5 K = uv5.K(eVar, view);
                            K.Z(eve.Z(pm.M(24.0f), eve.u0(eve.X5, ygaVar.u1)));
                            K.b(R.drawable.tabs_reorder, md6.M0(2131746153, null), new n64(this, q0, i, b), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (ygaVar.c1 == eVar.getUserConfig().e() && (x8dVar = ygaVar.X0) != null) {
                    upcVar = x8dVar.main_tab;
                    if (upcVar != null) {
                    }
                    uv5 K2 = uv5.K(eVar, view);
                    K2.Z(eve.Z(pm.M(24.0f), eve.u0(eve.X5, ygaVar.u1)));
                    K2.b(R.drawable.tabs_reorder, md6.M0(2131746153, null), new n64(this, q0, i, b), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // iv9
    public final void x(int i) {
        ut2 ut2Var = (ut2) this.b;
        ut2Var.f();
        if (i != 0) {
            ut2Var.F();
        }
    }

    @Override // gb1
    public final String x0() {
        return null;
    }

    @Override // i14
    public final float x1() {
        return 0.0f;
    }

    @Override // tw8
    public final void y() {
        ((ns7) this.b).a();
    }

    @Override // iy1
    public final ylc z() {
        return null;
    }

    @Override // i14
    public final boolean z0() {
        kg9 B0 = ((ch9) this.b).B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
        byte b = this.a;
    }

    private final void N0() {
    }

    private final void W() {
    }

    private final void t0() {
    }

    @Override // iy1
    public final void A() {
    }

    @Override // i14
    public final void B1() {
    }

    @Override // iy1
    public final void F0() {
    }

    @Override // iy1
    public final void H() {
    }

    @Override // iy1
    public final void H0() {
    }

    @Override // iy1
    public final void I0() {
    }

    @Override // ib9
    public final void L() {
    }

    @Override // iy1
    public final void L0() {
    }

    @Override // iy1
    public final void M() {
    }

    @Override // xof
    public final void U() {
    }

    @Override // iy1
    public final void X0() {
    }

    @Override // i14
    public final void Y1() {
    }

    @Override // iy1
    public final void c0() {
    }

    @Override // iy1
    public final void e0() {
    }

    @Override // iy1
    public final void h1() {
    }

    @Override // iy1
    public final void i0() {
    }

    @Override // i14
    public final void i1() {
    }

    @Override // iy1
    public final void k0() {
    }

    @Override // iy1
    public final void l() {
    }

    @Override // q7
    public final void m() {
    }

    @Override // iy1
    public final void n0() {
    }

    @Override // gb1
    public final void onDismiss() {
    }

    @Override // iy1
    public final void p() {
    }

    @Override // iy1
    public final void p0() {
    }

    @Override // iy1
    public final void p1() {
    }

    @Override // iy1
    public final void s1() {
    }

    @Override // iy1
    public final void v1() {
    }

    @Override // iy1
    public final void y1() {
    }

    private final void A1(SurfaceTexture surfaceTexture) {
    }

    private final void M0(cl clVar) {
    }

    private final void V0(cl clVar) {
    }

    private final void b1(cl clVar) {
    }

    private final void c1(cl clVar) {
    }

    private final void g1(cl clVar) {
    }

    private final void n1(cl clVar) {
    }

    private final void z1(SurfaceTexture surfaceTexture) {
    }

    @Override // iy1
    public final void B(float f) {
    }

    @Override // iy1
    public final void D(boolean z) {
    }

    @Override // i14
    public final void H1(int i) {
    }

    @Override // i14
    public final void H2(long j) {
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
    }

    @Override // i14
    public final void M2(vzc vzcVar) {
    }

    @Override // i14
    public final void R(ddf ddfVar) {
    }

    @Override // iy1
    public final void S0(CharSequence charSequence) {
    }

    @Override // iy1
    public final void d0(boolean z) {
    }

    @Override // gb1
    public final void d1(dj7 dj7Var) {
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
    }

    @Override // r9b
    public final void j(boolean z) {
    }

    @Override // iy1
    public final void j1(int i) {
    }

    @Override // iy1
    public final void q1(boolean z) {
    }

    @Override // iy1
    public final void r0(int i) {
    }

    @Override // tw8
    public final void v(vs7 vs7Var) {
    }

    public mq6(MediaInfo mediaInfo) {
        this.a = (byte) 1;
        nv6 nv6Var = new nv6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = nv6Var;
        } else {
            ld6.l("media cannot be null.");
            throw null;
        }
    }

    public mq6(JSONObject jSONObject) {
        this.a = (byte) 1;
        this.b = new nv6(jSONObject);
    }

    public /* synthetic */ mq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void C1(int i, int i2) {
    }

    private final void l0(aof aofVar, Exception exc) {
    }

    private final void o0(aof aofVar, Exception exc) {
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // iy1
    public final void Z(float f, int i) {
    }

    @Override // iy1
    public final void E0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    @Override // iy1
    public final void R0(View view, CharSequence charSequence, boolean z) {
    }

    private final void D1(int i, int i2, float f, int i3) {
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override // iy1
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }
}
