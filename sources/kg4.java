// default package

import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.media.Rating;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kg4 implements mg4, aha, u9, iv9, ny8, r66, i14, s84, zv4, e76, ky9, xof, mcb, tg4, s08, gb1, a68, ub8, pa8, v4g {
    public Object a;

    public kg4(byte b) {
        switch (b) {
            case 18:
                this.a = new Bundle();
                break;
            case 20:
                this.a = new r18();
                break;
            case 29:
                this.a = new Paint();
                break;
            default:
                this.a = new SparseArray();
                break;
        }
    }

    @Override // a68
    public final boolean A(String str, String str2, boolean z, p2c p2cVar, xlc xlcVar) {
        return false;
    }

    @Override // zv4
    public final void B() {
        xq1 xq1Var = (xq1) this.a;
        View view = xq1Var.a;
        if (view != null) {
            view.setPressed(false);
            xq1Var.a.setSelected(false);
        }
        View view2 = xq1Var.n;
        if (view2 == null || xq1Var.d) {
            return;
        }
        view2.callOnClick();
        xq1Var.d = true;
    }

    @Override // i14
    public final void D0(String str) {
        wse wseVar;
        av3 editText;
        iw3[] iw3VarArr;
        y34 y34Var = ((g06) this.a).w0;
        if (!(y34Var instanceof wse) || (editText = (wseVar = (wse) y34Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = lw3.m(str, wseVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (iw3VarArr = (iw3[]) ((Spanned) m).getSpans(0, m.length(), iw3.class)) != null) {
                for (iw3 iw3Var : iw3VarArr) {
                    iw3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // tg4
    public final void F(ug4 ug4Var, boolean z) {
        lr1 lr1Var = ((eo7) this.a).x;
        if (lr1Var != null) {
            lr1Var.E(ug4Var.a);
        }
    }

    @Override // i14
    public final int G() {
        return 0;
    }

    @Override // ky9
    public final int G0() {
        return 0;
    }

    @Override // u9
    public final void H(Object obj) {
        Map map = (Map) obj;
        uq4 uq4Var = (uq4) this.a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        qq4 qq4Var = (qq4) uq4Var.F.pollFirst();
        if (qq4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = qq4Var.a;
            if (uq4Var.c.z(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // xof
    public final void I() {
        ap6 ap6Var = (ap6) this.a;
        if (ap6Var.y1 != null) {
            ap6Var.Y0(0, 1);
        }
    }

    @Override // iv9
    public final xj6 J0() {
        return ((jf5) this.a).x.X1;
    }

    @Override // i14
    public final boolean J2() {
        return false;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        ((j86) this.a).c(f);
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        Paint paint = (Paint) this.a;
        paint.setColor(i4gVar.j);
        paint.setAlpha(i4gVar.a);
        canvas.drawRect(i4gVar.b, paint);
    }

    @Override // e76
    public final void N(cvb cvbVar, TLObject tLObject) {
        ul6 ul6Var = (ul6) this.a;
        ArrayList arrayList = ul6Var.m0;
        if (tLObject instanceof xmd) {
            cvb cvbVar2 = ((xmd) tLObject).invite;
            ul6Var.l0(cvbVar2);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((cvb) arrayList.get(i)).link.equals(cvbVar.link)) {
                    if (!cvbVar2.revoked) {
                        arrayList.set(i, cvbVar2);
                        ul6Var.w0(true);
                        return;
                    } else {
                        pl6 t0 = ul6Var.t0();
                        arrayList.remove(i);
                        ul6Var.n0.add(0, cvbVar2);
                        ul6Var.v0(t0);
                        return;
                    }
                }
            }
        }
    }

    @Override // mg4
    public final boolean P() {
        return false;
    }

    @Override // i14
    public final boolean P2() {
        return false;
    }

    @Override // r66
    public final void Q() {
        ou5 ou5Var = ((ju5) this.a).c;
        e eVar = ou5Var.N1;
        if (eVar instanceof ul6) {
            ((ul6) eVar).k0(ou5Var.k1);
        } else {
            f8e f8eVar = new f8e();
            f8eVar.link = ou5Var.k1.link;
            f8eVar.peer = rd7.w1(ou5Var.a).n1(-ou5Var.Z1);
            ConnectionsManager.getInstance(ou5Var.a).sendRequest(f8eVar, new iu5(this, (byte) 1));
        }
        ou5Var.dismiss();
    }

    @Override // mcb
    public final void S(byte[] bArr, int i, int i2, lcb lcbVar, ct2 ct2Var) {
        s33 a;
        r18 r18Var = (r18) this.a;
        r18Var.L(i2 + i, bArr);
        r18Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (r18Var.a() > 0) {
            d7i.e("Incomplete Mp4Webvtt Top Level box header found.", r18Var.a() >= 8);
            int m = r18Var.m() - 8;
            if (r18Var.m() == 1987343459) {
                CharSequence charSequence = null;
                r33 r33Var = null;
                while (m > 0) {
                    d7i.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = r18Var.m();
                    int m3 = r18Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = r18Var.a;
                    int i4 = r18Var.b;
                    String str = ojf.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    r18Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        p8g p8gVar = new p8g();
                        q8g.e(str2, p8gVar);
                        r33Var = p8gVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = q8g.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (r33Var != null) {
                    r33Var.a = charSequence;
                    r33Var.b = null;
                    a = r33Var.a();
                } else {
                    Pattern pattern = q8g.a;
                    p8g p8gVar2 = new p8g();
                    p8gVar2.c = charSequence;
                    a = p8gVar2.a().a();
                }
                arrayList.add(a);
            } else {
                r18Var.O(m);
            }
        }
        ct2Var.accept(new v33(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // xof
    public final void T(zof zofVar) {
        ap6 ap6Var = (ap6) this.a;
        ap6Var.Q0 = ap6Var.d(zofVar, zofVar.a, false, 7001);
    }

    @Override // xof
    public final void U() {
        q64 q64Var = ((ap6) this.a).b0;
        if (q64Var != null) {
            q64Var.a();
        }
    }

    @Override // mg4
    public final boolean V() {
        return !((xp6) this.a).p.r();
    }

    public final void W() {
        ku1 ku1Var;
        jlb jlbVar;
        wb8 wb8Var = (wb8) ((st) this.a).e;
        if (!wb8Var.M || (ku1Var = wb8Var.Y) == null || (jlbVar = ku1Var.e) == null || lc2.N(jlbVar) || !jlbVar.slowmode_enabled || wb8Var.a0 == 2) {
            return;
        }
        sk.r0(wb8Var, md6.M0(2131744802, null), md6.M0(2131744795, null), null);
        if (wb8Var.a0 == 1) {
            wb8Var.a0 = (byte) 2;
        }
    }

    public final String X(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            fy5 fy5Var = (fy5) this.a;
            ly5 ly5Var = new ly5(stringWriter, fy5Var.a, fy5Var.b, fy5Var.c, fy5Var.d);
            ly5Var.h(obj);
            ly5Var.j();
            ly5Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // iv9
    public final boolean X1(int i) {
        return true;
    }

    @Override // e76
    public final void Y(TLObject tLObject) {
        if (tLObject instanceof cvb) {
            pm.i3(new hh6((Object) this, (Object) tLObject, (byte) 13), 200L);
        }
    }

    @Override // a68
    public final void Z(nje njeVar) {
        m mVar = (m) this.a;
        mVar.M0 = njeVar;
        mVar.P0(njeVar.info);
    }

    @Override // i14
    public final long a() {
        return 0L;
    }

    @Override // i14
    public final boolean a0() {
        return false;
    }

    @Override // i14, f2b
    public final boolean b() {
        return false;
    }

    public final vp6 b0(fu4 fu4Var) {
        SparseArray sparseArray = (SparseArray) this.a;
        xu4 xu4Var = (xu4) sparseArray.get(fu4Var.a);
        if (xu4Var == null) {
            int i = fu4Var.b;
            int i2 = fu4Var.a;
            long j = fu4Var.d;
            String str = fu4Var.e;
            xu4Var = new xu4(fu4Var, new vp6(i, i2, fu4Var.f, fu4Var.g, fu4Var.h, fu4Var.i, j, fu4Var.j, str, fu4Var.c));
            sparseArray.put(i2, xu4Var);
        }
        return xu4Var.b;
    }

    @Override // tg4
    public final boolean c() {
        return !((eo7) this.a).Q;
    }

    public final fu4 c0(vp6 vp6Var) {
        xu4 xu4Var = (xu4) ((SparseArray) this.a).get(vp6Var.C);
        if (xu4Var == null || xu4Var.b != vp6Var) {
            return null;
        }
        return xu4Var.a;
    }

    @Override // pa8
    public final void d(qa8 qa8Var) {
        boolean z;
        int intValue = ((Integer) qa8Var.getTag()).intValue();
        wb8 wb8Var = (wb8) ((st) this.a).e;
        mp6 mp6Var = wb8Var.N;
        int i = -1;
        if (mp6Var != null) {
            vp6 vp6Var = (vp6) mp6Var.e.get(intValue);
            boolean containsKey = wb8Var.b.containsKey(Integer.valueOf(vp6Var.C));
            z = !containsKey;
            if (!containsKey && wb8Var.L > 0 && wb8Var.b.size() >= wb8Var.L) {
                W();
                return;
            }
            if (wb8Var.e && !containsKey) {
                i = wb8Var.c.size();
            }
            qa8Var.e(i, z, true);
            wb8Var.h0(intValue, vp6Var);
        } else {
            pm.x1(wb8Var.getParentActivity().getCurrentFocus());
            zp6 zp6Var = (zp6) wb8Var.f.get(intValue);
            boolean containsKey2 = wb8Var.b.containsKey(zp6Var.B);
            z = !containsKey2;
            if (!containsKey2 && wb8Var.L > 0 && wb8Var.b.size() >= wb8Var.L) {
                W();
                return;
            }
            if (wb8Var.e && !containsKey2) {
                i = wb8Var.c.size();
            }
            qa8Var.e(i, z, true);
            wb8Var.h0(intValue, zp6Var);
        }
        wb8Var.v0(z ? 1 : 2);
        wb8Var.w0.k();
    }

    public final void d0(String str, Bitmap bitmap) {
        Integer num = (Integer) zu6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            ld6.l(tm6.p("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // gb1
    public final void d1(dj7 dj7Var) {
        i48 i48Var = (i48) this.a;
        if (!TextUtils.isEmpty(dj7Var.b)) {
            i48Var.c0[0].setText(dj7Var.b);
        }
        if (!TextUtils.isEmpty(dj7Var.d)) {
            i48Var.c0[1].setText(dj7Var.d);
        }
        if (!TextUtils.isEmpty(dj7Var.c)) {
            i48Var.c0[2].setText(dj7Var.c);
        }
        int i = dj7Var.n;
        if (i != 0) {
            if (i == 1) {
                i48Var.x = "male";
                i48Var.c0[4].setText(md6.M0(2131747040, null));
            } else if (i == 2) {
                i48Var.x = "female";
                i48Var.c0[4].setText(md6.M0(2131747101, null));
            }
        }
        if (!TextUtils.isEmpty(dj7Var.m)) {
            String str = dj7Var.m;
            i48Var.s = str;
            String str2 = (String) i48Var.c1.get(str);
            if (str2 != null) {
                i48Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(dj7Var.l)) {
            String str3 = dj7Var.l;
            i48Var.w = str3;
            String str4 = (String) i48Var.c1.get(str3);
            if (str4 != null) {
                i48Var.c0[6].setText(str4);
            }
        }
        int i2 = dj7Var.k;
        if (i2 <= 0 || dj7Var.j <= 0 || dj7Var.i <= 0) {
            return;
        }
        i48Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(dj7Var.j), Integer.valueOf(dj7Var.i)));
    }

    public final void e0(long j, String str) {
        Integer num = (Integer) zu6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            ld6.l(tm6.p("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // i14, f2b
    public final boolean f() {
        return false;
    }

    @Override // s84
    public final void f0(float f, int i) {
        ((j86) this.a).c(f);
    }

    @Override // ub8
    public final boolean g() {
        return true;
    }

    public final void g0(String str, g49 g49Var) {
        Rating rating;
        float f = g49Var.b;
        Integer num = (Integer) zu6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ld6.l(tm6.p("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = g49Var.c;
        if (rating2 == null) {
            boolean b = g49Var.b();
            int i = g49Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        g49Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        g49Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, g49Var.a());
                        g49Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !g49Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        g49Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            g49Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override // s08
    public final float get() {
        j8b j8bVar = (j8b) this.a;
        x11 currentBrush = j8bVar.s0.getCurrentBrush();
        int i = j8bVar.l1;
        return currentBrush == null ? r98.e(i).i : r98.e(i).f(String.valueOf(x11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // mg4
    public final float getBlurAngle() {
        return ((xp6) this.a).t;
    }

    @Override // mg4
    public final float getBlurExcludeBlurSize() {
        return ((xp6) this.a).s;
    }

    @Override // mg4
    public final PointF getBlurExcludePoint() {
        return ((xp6) this.a).r;
    }

    @Override // mg4
    public final float getBlurExcludeSize() {
        return ((xp6) this.a).q;
    }

    @Override // mg4
    public final int getBlurType() {
        return ((xp6) this.a).n;
    }

    @Override // ky9
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        v53 v53Var = (v53) this.a;
        sb.append((Object) v53Var.a.getText());
        sb.append(" ");
        sb.append((Object) v53Var.b.getText());
        return sb.toString();
    }

    @Override // mg4
    public final float getContrastValue() {
        return b50.B(((xp6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // mg4
    public final float getEnhanceValue() {
        return ((xp6) this.a).a / 100.0f;
    }

    @Override // mg4
    public final float getExposureValue() {
        return ((xp6) this.a).c / 100.0f;
    }

    @Override // mg4
    public final float getFadeValue() {
        return ((xp6) this.a).g / 100.0f;
    }

    @Override // mg4
    public final float getGrainValue() {
        return (((xp6) this.a).m / 100.0f) * 0.04f;
    }

    @Override // mg4
    public final float getHighlightsValue() {
        return b50.A(((xp6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // mg4
    public final float getSaturationValue() {
        float f = ((xp6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // mg4
    public final float getShadowsValue() {
        return b50.A(((xp6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // mg4
    public final float getSharpenValue() {
        return b50.B(((xp6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // mg4
    public final float getSoftenSkinValue() {
        return ((xp6) this.a).b / 100.0f;
    }

    @Override // mg4
    public final int getTintHighlightsColor() {
        return ((xp6) this.a).i;
    }

    @Override // mg4
    public final float getTintHighlightsIntensityValue() {
        return ((xp6) this.a).i == 0 ? 0.0f : 0.5f;
    }

    @Override // mg4
    public final int getTintShadowsColor() {
        return ((xp6) this.a).h;
    }

    @Override // mg4
    public final float getTintShadowsIntensityValue() {
        return ((xp6) this.a).h == 0 ? 0.0f : 0.5f;
    }

    @Override // mg4
    public final float getVignetteValue() {
        return ((xp6) this.a).l / 100.0f;
    }

    @Override // mg4
    public final float getWarmthValue() {
        return ((xp6) this.a).e / 100.0f;
    }

    public final void h0(String str, String str2) {
        Integer num = (Integer) zu6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            ld6.l(tm6.p("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // tg4
    public final void i() {
        ((eo7) this.a).x();
    }

    public final void i0(CharSequence charSequence, String str) {
        Integer num = (Integer) zu6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            ld6.l(tm6.p("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // i14
    public final void i1() {
        g06 g06Var = (g06) this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g06Var.v1, g06Var.getContext());
        String M0 = md6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751992, null);
        alertDialog$Builder.j(md6.M0(2131752022, null), new ix4((Object) this, (byte) 23));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override // tg4
    public final boolean j(wg4 wg4Var) {
        return false;
    }

    public final byte j0() {
        int read = ((k61) this.a).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // ub8
    public final void k() {
        ja8 ja8Var = (ja8) this.a;
        int size = ja8Var.b.size();
        wb wbVar = ja8Var.W;
        if (size != 0) {
            wbVar.invalidate();
            ja8Var.h0(true);
        } else {
            wbVar.setPivotX(0.0f);
            ja8Var.W.setPivotY(0.0f);
            ja8Var.h0(false);
        }
    }

    public final int k0() {
        return ((j0() & 255) << 24) | ((j0() & 255) << 16) | ((j0() & 255) << 8) | (j0() & 255);
    }

    @Override // ub8
    public final void l(Editable editable) {
        ja8 ja8Var = (ja8) this.a;
        zu3 zu3Var = ja8Var.S;
        ja8Var.a = editable;
        zu3Var.setText(editable);
    }

    public final int l0() {
        return ((j0() & Byte.MAX_VALUE) << 21) | ((j0() & Byte.MAX_VALUE) << 14) | ((j0() & Byte.MAX_VALUE) << 7) | (j0() & Byte.MAX_VALUE);
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        av3 editText = ((wse) ((g06) this.a).w0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(dsbVar != null ? new pn(dsbVar, editText.getPaint().getFontMetricsInt()) : new pn(j, editText.getPaint().getFontMetricsInt()), 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // mg4
    public final ByteBuffer m() {
        xp6 xp6Var = (xp6) this.a;
        xp6Var.p.c();
        return (ByteBuffer) xp6Var.p.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // ky9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        v53 v53Var = (v53) this.a;
        if (f <= 0.25f) {
            B = b50.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = b50.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    v53Var.b.setText(md6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, pm.j0(j, false, false)));
                    v53Var.d = j;
                    ase[] aseVarArr = v53Var.h;
                    AnimatorSet[] animatorSetArr = v53Var.n;
                    i2 = v53Var.e;
                    i3 = v53Var.r.videosRow;
                    if (i2 != i3) {
                        v53Var.f.setText(md6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, pm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != aseVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            aseVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new ve2((Object) v53Var, (byte) 8));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = b50.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        v53Var.b.setText(md6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, pm.j0(j2, false, false)));
        v53Var.d = j2;
        ase[] aseVarArr2 = v53Var.h;
        AnimatorSet[] animatorSetArr2 = v53Var.n;
        i2 = v53Var.e;
        i3 = v53Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    public final void n0(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((k61) this.a).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // s08
    public final void n1(float f) {
        j8b j8bVar = (j8b) this.a;
        r98.e(j8bVar.l1).k(String.valueOf(x11.a.indexOf(j8bVar.s0.getCurrentBrush())), f);
        ceb cebVar = j8bVar.g1;
        cebVar.c = f;
        j8bVar.y0(cebVar, null, false);
    }

    @Override // tg4
    public final boolean o() {
        return false;
    }

    public final void o0(ev4 ev4Var, wu4 wu4Var) {
        for (int size = ((SparseArray) this.a).size() - 1; size >= 0; size--) {
            xu4 xu4Var = (xu4) ((SparseArray) this.a).valueAt(size);
            fu4 fu4Var = xu4Var.a;
            fu4 c = ev4Var.c(fu4Var.a, fu4Var.c);
            if (c == null) {
                c = ev4Var.c(xu4Var.a.a, !r3.c);
            }
            if (c == null) {
                if (!wu4Var.d(xu4Var.b)) {
                    ((SparseArray) this.a).removeAt(size);
                }
            } else if (c != xu4Var.a) {
                vp6 vp6Var = xu4Var.b;
                boolean z = (TextUtils.equals(vp6Var.I, c.e) && vp6Var.H == c.j && vp6Var.D == c.d) ? false : true;
                vp6Var.B = c.b;
                vp6Var.D = c.d;
                vp6Var.I = c.e;
                vp6Var.J = c.f;
                vp6Var.E = c.g;
                vp6Var.F = c.h;
                vp6Var.G = c.i;
                vp6Var.H = c.j;
                if (z) {
                    synchronized (vp6Var) {
                        vp6Var.V = false;
                        vp6Var.W = false;
                        vp6Var.m = 0L;
                        vp6Var.P = 0L;
                        vp6Var.b = c.c;
                    }
                }
                xu4Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override // iv9
    public final xj6 o1() {
        return null;
    }

    @Override // zv4
    public final boolean onDown(MotionEvent motionEvent) {
        xq1 xq1Var = (xq1) this.a;
        View view = xq1Var.a;
        if (view != null) {
            view.setPressed(true);
            xq1Var.a.setSelected(true);
            xq1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // xof
    public final void onFirstFrameRendered() {
        ap6 ap6Var = (ap6) this.a;
        Surface surface = ap6Var.y1;
        if (surface != null) {
            ap6Var.f1.R(surface);
            ap6Var.B1 = true;
        }
    }

    @Override // zv4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // zv4
    public final void onLongPress(MotionEvent motionEvent) {
        xq1 xq1Var = (xq1) this.a;
        ku1 ku1Var = xq1Var.x;
        if (xq1Var.a != null) {
            ku1Var.p9 = e2h.b(ku1Var, xq1Var.w, ku1Var.q6, ku1Var.b(), ku1Var.Na);
            o8 o8Var = ku1Var.p9;
            if (o8Var != null) {
                xq1Var.b = o8Var;
                o8Var.setOnDismissListener(new a7(xq1Var, (byte) 3));
                ku1Var.E0.I0();
                ku1Var.G0.R = false;
                ImageView imageView = xq1Var.w;
                ku1Var.ac(imageView);
                ku1Var.F6(false, imageView != ku1Var.C1, 0.3f);
                ku1Var.P7(false);
                is1 is1Var = ku1Var.S3;
                if (is1Var != null) {
                    is1Var.d(true, 1);
                }
                UndoView undoView = ku1Var.R3;
                if (undoView != null) {
                    undoView.d(true, 1);
                }
                pr1 pr1Var = ku1Var.e0;
                if (pr1Var == null || pr1Var.getEditField() == null) {
                    return;
                }
                ku1Var.e0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // zv4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // zv4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        xq1 xq1Var = (xq1) this.a;
        if (xq1Var.e || (view = xq1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        xq1Var.e = true;
        return true;
    }

    @Override // r66
    public final void p() {
        ou5 ou5Var = ((ju5) this.a).c;
        e eVar = ou5Var.N1;
        if (eVar instanceof ul6) {
            ul6 ul6Var = (ul6) eVar;
            cvb cvbVar = ou5Var.k1;
            f76 f76Var = new f76(1, ul6Var.n);
            f76Var.W = ul6Var.w0;
            f76Var.j0(cvbVar);
            ul6Var.presentFragment(f76Var);
        } else {
            f76 f76Var2 = new f76(1, ou5Var.Z1);
            f76Var2.j0(ou5Var.k1);
            f76Var2.W = new se3((Object) this, (byte) 16);
            ou5Var.N1.presentFragment(f76Var2);
        }
        ou5Var.dismiss();
    }

    @Override // e76
    public final void q(cvb cvbVar) {
        ((ul6) this.a).r0(cvbVar);
    }

    @Override // gb1
    public final boolean q0(String str, za1 za1Var) {
        return false;
    }

    @Override // mcb
    public final int r0() {
        return 2;
    }

    @Override // r66
    public final void s() {
        ou5 ou5Var = ((ju5) this.a).c;
        e eVar = ou5Var.N1;
        if (eVar instanceof ul6) {
            ((ul6) eVar).r0(ou5Var.k1);
        } else {
            a9e a9eVar = new a9e();
            a9eVar.link = ou5Var.k1.link;
            a9eVar.revoked = true;
            a9eVar.peer = rd7.w1(ou5Var.a).n1(-ou5Var.Z1);
            ConnectionsManager.getInstance(ou5Var.a).sendRequest(a9eVar, new iu5(this, (byte) 0));
        }
        ou5Var.dismiss();
    }

    @Override // i14
    public final boolean s0() {
        return false;
    }

    @Override // ub8
    public final void v(int i, boolean z, boolean z2) {
        ja8 ja8Var = (ja8) this.a;
        ja8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        ja8Var.g0(ja8Var.b, ja8Var.c, z2, i);
    }

    @Override // mcb
    public final /* synthetic */ ccb w(int i, int i2, byte[] bArr) {
        return dja.c(this, bArr, i2);
    }

    @Override // iv9
    public final void x(int i) {
        jf5 jf5Var = (jf5) this.a;
        kf5 kf5Var = jf5Var.x;
        if (i < 0 || i != jf5Var.n || jf5Var.h) {
            return;
        }
        int i2 = jf5Var.f - 1;
        boolean z = kf5Var.s1.getVisibility() == 0;
        jf5Var.f();
        if (jf5Var.f > i2) {
            kf5Var.F0(i2);
        }
        if (jf5Var.d.e() || !kf5Var.m1.Z0()) {
            return;
        }
        kf5Var.s1.e(false, z);
    }

    @Override // gb1
    public final String x0() {
        return null;
    }

    @Override // i14
    public final float x1() {
        return 0.0f;
    }

    @Override // tg4
    public final int y(int i) {
        return 0;
    }

    @Override // i14
    public final boolean z0() {
        av3 editText = ((wse) ((g06) this.a).w0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override // i14
    public final void B1() {
    }

    @Override // r66
    public final void C() {
    }

    @Override // ky9
    public final void M() {
    }

    @Override // i14
    public final void Y1() {
    }

    @Override // i14
    public final void o2() {
    }

    @Override // gb1
    public final void onDismiss() {
    }

    @Override // mcb
    public final void reset() {
    }

    @Override // ub8
    public final void t() {
    }

    @Override // a68
    public final void z() {
    }

    @Override // a68
    public final void D(oed oedVar) {
    }

    @Override // i14
    public final void H1(int i) {
    }

    @Override // i14
    public final void H2(long j) {
    }

    @Override // gb1
    public final void J(String str) {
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

    @Override // i14
    public final void W1(ArrayList arrayList) {
    }

    @Override // tg4
    public final void e(float f) {
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
    }

    @Override // xof
    public final void h(bpf bpfVar) {
    }

    @Override // i14
    public final void m0(int i) {
    }

    @Override // tg4
    public final void r(int i) {
    }

    @Override // ny8
    public final Object get() {
        return this.a;
    }

    public /* synthetic */ kg4(Object obj) {
        this.a = obj;
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
    }

    @Override // tg4
    public final void u(int i, int i2) {
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }
}
