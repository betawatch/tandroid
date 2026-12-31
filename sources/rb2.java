// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rb2 {
    public final hc2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public rb2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        hc2 hc2Var = this.a;
        ArrayList arrayList = hc2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int V1 = (int) hc2Var.V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = hc2Var.getWidthForButtons();
                if (hc2Var.W5.c4()) {
                    M = (hc2Var.getMeasuredWidth() - widthForButtons) - pm.M(10.0f);
                } else if (hc2Var.E2()) {
                    M = hc2Var.getCompactLeft();
                } else {
                    M = hc2Var.V6 + pm.M(hc2Var.I6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    kq0 kq0Var = (kq0) arrayList.get(i2);
                    int M2 = (kq0Var.d + hc2Var.m7) - pm.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (kq0Var.c * f2) + M;
                    if (f >= f3 && f <= (kq0Var.e * f2) + f3 && V1 >= M2 && V1 <= kq0Var.f + M2) {
                        hc2Var.T5 = i2;
                        hc2Var.B2();
                        if (kq0Var.s == null) {
                            rq9 W = ave.W(ave.u0(ave.Yc, hc2Var.Dc), 6, 6);
                            kq0Var.s = W;
                            W.setCallback(hc2Var);
                            rq9 rq9Var = kq0Var.s;
                            int i3 = ((int) (kq0Var.c * f2)) + M;
                            rq9Var.setBounds(i3, M2, ((int) (kq0Var.e * f2)) + i3, kq0Var.f + M2);
                        }
                        kq0Var.s.setHotspot(f, V1);
                        kq0Var.s.setState(hc2Var.Q2);
                        kq0Var.c(!kq0Var.m);
                        hc2Var.postDelayed(new ze(this, hc2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (hc2Var.T5 != -1) {
                    hc2Var.playSoundEffect(0);
                    kq0 kq0Var2 = (kq0) arrayList.get(hc2Var.T5);
                    rq9 rq9Var2 = kq0Var2.s;
                    if (rq9Var2 != null) {
                        rq9Var2.setState(StateSet.NOTHING);
                    }
                    kq0Var2.c(false);
                    if (hc2Var.W5.r1) {
                        Toast.makeText(hc2Var.getContext(), rf6.M0(2131748136, null), 1).show();
                    } else {
                        ac2 ac2Var = hc2Var.Eb;
                        if (ac2Var != null && !kq0Var2.m) {
                            wr0 wr0Var = kq0Var2.j;
                            if (wr0Var != null) {
                                ac2Var.A1(hc2Var, wr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = kq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    ac2Var.L0(hc2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    hc2Var.T5 = -1;
                    hc2Var.B2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = hc2Var.T5) != -1) {
                kq0 kq0Var3 = (kq0) arrayList.get(i);
                rq9 rq9Var3 = kq0Var3.s;
                if (rq9Var3 != null) {
                    rq9Var3.setState(StateSet.NOTHING);
                }
                kq0Var3.c(false);
                hc2Var.T5 = -1;
                hc2Var.B2();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ArrayList arrayList, int i) {
        int M;
        boolean z;
        RectF rectF;
        Canvas canvas2 = canvas;
        hc2 hc2Var = this.a;
        int i2 = hc2Var.g6;
        nc2 nc2Var = hc2Var.Vb;
        RectF rectF2 = hc2Var.i4;
        int widthForButtons = hc2Var.getWidthForButtons();
        z77 z77Var = hc2Var.W5;
        if (z77Var != null && z77Var.c4()) {
            M = (hc2Var.getMeasuredWidth() - widthForButtons) - pm.M(10.0f);
        } else if (hc2Var.E2()) {
            M = hc2Var.getCompactLeft();
        } else {
            M = hc2Var.V6 + pm.M((hc2Var.I6 || hc2Var.M) ? 1.0f : 7.0f);
        }
        if (nc2Var.x0) {
            M = (int) (M + nc2Var.h0);
        }
        int i3 = M;
        float M2 = (hc2Var.m7 - pm.M(2.0f)) + nc2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            kq0 kq0Var = (kq0) arrayList.get(i4);
            float f2 = kq0Var.d + kq0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, hc2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            kq0 kq0Var2 = (kq0) arrayList.get(i5);
            float M3 = ((kq0Var2.d + hc2Var.m7) - pm.M(2.0f)) + nc2Var.j0;
            kq0Var2.b();
            if (kq0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (kq0Var2.c * f3) + i3;
                float f5 = ((kq0Var2.e * f3) + f4) - f4;
                float M4 = pm.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / pm.M(8.66f));
                float f7 = f6 / round;
                hc2Var.T3();
                float M5 = pm.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, kq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, hc2Var.g2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (kq0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (kq0Var2.e * f9) + f10, kq0Var2.f + M3);
                hc2Var.T3();
                boolean Q0 = hc2Var.Q0(kq0Var2.i);
                wr0 wr0Var = kq0Var2.j;
                if (wr0Var != null && hc2Var.W5 != null) {
                    byte b = wr0Var.a;
                    if (b == 2) {
                        Q0 |= gg7.w1(i2).L2(hc2Var.W5.j1(), z77.E0(hc2Var.W5.k), true);
                    } else if (b == 1) {
                        z = false;
                        Q0 |= gg7.w1(i2).L2(hc2Var.W5.j1(), z77.E0(hc2Var.W5.k), false);
                        rectF = rectF2;
                        if (!kq0Var2.a(canvas2, rectF, Q0, (hc2Var.X1 || !hc2Var.Y1) ? z : true, hc2Var.E2(), hc2Var.Dc, hc2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!kq0Var2.a(canvas2, rectF, Q0, (hc2Var.X1 || !hc2Var.Y1) ? z : true, hc2Var.E2(), hc2Var.Dc, hc2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            hc2Var.B2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ef  */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(z77 z77Var, pe peVar, int i, boolean z) {
        HashMap hashMap;
        ur0[][] ur0VarArr;
        int i2;
        int i3;
        int i4;
        HashMap hashMap2;
        HashMap hashMap3;
        int i5;
        HashMap hashMap4;
        ArrayList arrayList;
        int i6;
        byte b;
        long b2;
        kq0 kq0Var;
        int i7;
        int i8;
        CharSequence charSequence;
        HashMap hashMap5;
        HashMap hashMap6;
        CharSequence charSequence2;
        ?? r9;
        CharSequence charSequence3;
        CharSequence m;
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl;
        ore oreVar;
        String str;
        int i9 = peVar.b;
        hc2 hc2Var = this.a;
        ArrayList arrayList2 = hc2Var.O5;
        int i10 = hc2Var.g6;
        ur0[][] ur0VarArr2 = (ur0[][]) peVar.c;
        int length = ur0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + pm.M(1.0f) + (pm.M(48.0f) * length);
        hc2Var.A0 = M;
        hc2Var.R6 = M;
        if (hc2Var.E2()) {
            int M2 = pm.M(4.0f) + hc2Var.A0;
            hc2Var.A0 = M2;
            hc2Var.R6 = M2;
        }
        int M3 = hc2Var.j7 - pm.M(hc2Var.I6 ? 0.0f : 9.0f);
        hc2Var.Q5 = M3;
        if (z77Var.x0 > M3) {
            int i13 = -pm.M((hc2Var.f7 ? 71 : z ? 52 : 0) + 10);
            hc2Var.Q5 = Math.max(hc2Var.j7, Math.min(z77Var.x0, pm.S1() ? pm.S0() + i13 : vp1.h(5.0f, Math.min(hc2Var.getParentWidth(), pm.q.y), i13)));
        }
        if (hc2Var.E2()) {
            hc2Var.Q5 = pm.M(2.0f) + (hc2Var.I6 ? hc2Var.j7 - pm.M(8.0f) : hc2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = z77Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = z77Var.F0;
            if (sb2 != null) {
                this.e = sb2.toString();
            }
            hashMap = null;
        } else {
            hashMap = new HashMap(hashMap9);
        }
        hashMap7.clear();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < length) {
            int length2 = ur0VarArr2[i14].length;
            if (length2 == 0) {
                ur0VarArr = ur0VarArr2;
                i2 = i9;
                i3 = i10;
                i4 = length;
                hashMap2 = hashMap9;
                hashMap3 = hashMap8;
                i5 = i16;
                hashMap4 = hashMap;
                arrayList = arrayList2;
            } else {
                int i17 = length2 - 1;
                ur0VarArr = ur0VarArr2;
                int E = qp8.E(2.0f, hc2Var.Q5 - (pm.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    ur0 ur0Var = ur0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    kq0 kq0Var2 = new kq0(new pb2(hc2Var, (byte) 0));
                    kq0Var2.k = ur0Var;
                    if (ur0Var instanceof vr0) {
                        kq0Var2.i = ((vr0) ur0Var).a;
                    } else if (ur0Var instanceof wr0) {
                        kq0Var2.j = (wr0) ur0Var;
                        z77 z77Var2 = hc2Var.W5;
                        if (z77Var2 != null) {
                            i6 = i17;
                            if (gd2.z(i10, 24, z77.E0(z77Var2.k)) && !gd2.z(i10, 5, z77.E0(hc2Var.W5.k)) && ((b = kq0Var2.j.a) == 2 || b == 3)) {
                                kq0Var2.m = true;
                            }
                            b2 = ur0Var.b();
                            int c = ur0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                en enVar = new en(0, i10, b2);
                                kq0Var2.u = enVar;
                                enVar.a(new qb2(hc2Var, (byte) 0));
                                kq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = hc2Var.getResources().getDrawable(c);
                                kq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = kq0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(loa.b(keyboardInlineButton)) : "";
                            String p = of4.p(i14, i18, "_");
                            kq0Var = hashMap == null ? (kq0) hashMap.get(p) : (kq0) hashMap8.get(f);
                            if (kq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, kq0Var2);
                            hashMap9.put(p, kq0Var2);
                            kq0Var2.c = (i18 * (pm.M(5.0f) + E)) / hc2Var.Q5;
                            int i22 = i16;
                            kq0Var2.d = dd8.v(2.5f, pm.M(48.0f) * i14, i22);
                            kq0Var2.e = E / hc2Var.Q5;
                            kq0Var2.f = pm.M(44.0f);
                            if (i18 == 0) {
                                kq0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                kq0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                kq0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                kq0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) hc2Var.j2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (jvd.c(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (z77.s1(z77Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = ur0Var.d();
                            } else {
                                i8 = E;
                                charSequence = rf6.M0(2131746914, null);
                            }
                            if ((ur0Var instanceof wr0) || ((wr0) ur0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                fn2 fn2Var = new fn2(R.drawable.msg_inputarrow, 0);
                                fn2Var.L = 0.8f;
                                fn2Var.M = 0.8f;
                                fn2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(fn2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (jvd.c(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (z77.s1(z77Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = n2b.c1(charSequence2);
                                }
                            }
                            if (jvd.c(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                fn2 fn2Var2 = new fn2(R.drawable.menu_copy_s, 0);
                                fn2Var2.L = 0.9f;
                                fn2Var2.M = 0.9f;
                                append2.setSpan(fn2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = wx3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (kq0Var == null && (oreVar = kq0Var.h) != null && TextUtils.equals(oreVar.i(), m)) {
                                kq0Var2.h = kq0Var.h;
                            } else {
                                kq0Var2.h = new ore(m, textPaint);
                            }
                            arrayList3.add(kq0Var2);
                            if (i18 != i7) {
                                float f2 = kq0Var2.c;
                                float f3 = hc2Var.Q5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (kq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (z77Var.D3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    kq0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
                                } catch (Exception unused) {
                                }
                            }
                            i18++;
                            i17 = i7;
                            length = i19;
                            i10 = i23;
                            E = i8;
                            hashMap9 = hashMap5;
                            hashMap8 = hashMap6;
                            arrayList2 = arrayList3;
                            hashMap = hashMap10;
                            i16 = i22;
                            length2 = i20;
                        }
                    }
                    i6 = i17;
                    b2 = ur0Var.b();
                    int c2 = ur0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = kq0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String p2 = of4.p(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (kq0Var == null) {
                    }
                    hashMap7.put(f, kq0Var2);
                    hashMap9.put(p2, kq0Var2);
                    kq0Var2.c = (i18 * (pm.M(5.0f) + E)) / hc2Var.Q5;
                    int i222 = i16;
                    kq0Var2.d = dd8.v(2.5f, pm.M(48.0f) * i14, i222);
                    kq0Var2.e = E / hc2Var.Q5;
                    kq0Var2.f = pm.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) hc2Var.j2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (jvd.c(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = ur0Var.d();
                    if (ur0Var instanceof wr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (jvd.c(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (jvd.c(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = wx3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (kq0Var == null) {
                    }
                    kq0Var2.h = new ore(m, textPaint2);
                    arrayList32.add(kq0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(kq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (z77Var.D3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        kq0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
                    }
                    i18++;
                    i17 = i7;
                    length = i19;
                    i10 = i232;
                    E = i8;
                    hashMap9 = hashMap5;
                    hashMap8 = hashMap6;
                    arrayList2 = arrayList32;
                    hashMap = hashMap102;
                    i16 = i222;
                    length2 = i20;
                }
                i3 = i10;
                i4 = length;
                hashMap2 = hashMap9;
                hashMap3 = hashMap8;
                i5 = i16;
                byte b3 = 1;
                hashMap4 = hashMap;
                arrayList = arrayList2;
                if ((i2 & (1 << i14)) != 0) {
                    kq0 kq0Var3 = new kq0(new pb2(hc2Var, b3));
                    kq0Var3.b = true;
                    kq0Var3.d = pm.M(49.0f) + dd8.v(2.5f, pm.M(48.0f) * i14, i5);
                    kq0Var3.f = pm.M(2.0f);
                    kq0Var3.e = (hc2Var.Q5 - pm.M(2.0f)) / hc2Var.Q5;
                    arrayList.add(kq0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            ur0VarArr2 = ur0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (hc2Var.E2()) {
            return;
        }
        hc2Var.Q5 = i15;
    }
}
