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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oc2 {
    public final bd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public oc2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int L;
        bd2 bd2Var = this.a;
        ArrayList arrayList = bd2Var.I5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) bd2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = bd2Var.getWidthForButtons();
                if (bd2Var.Q5.O3()) {
                    L = (bd2Var.getMeasuredWidth() - widthForButtons) - hm.L(10.0f);
                } else if (bd2Var.v2()) {
                    L = bd2Var.getCompactLeft();
                } else {
                    L = bd2Var.N6 + hm.L(bd2Var.C6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wp0 wp0Var = (wp0) arrayList.get(i2);
                    int L2 = (wp0Var.d + bd2Var.e7) - hm.L(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (wp0Var.c * f2) + L;
                    if (f >= f3 && f <= (wp0Var.e * f2) + f3 && P1 >= L2 && P1 <= wp0Var.f + L2) {
                        bd2Var.N5 = i2;
                        bd2Var.r2();
                        if (wp0Var.s == null) {
                            hg0 Y = brb.Y(brb.v0(brb.ed, bd2Var.dc), 6, 6);
                            wp0Var.s = Y;
                            Y.setCallback(bd2Var);
                            hg0 hg0Var = wp0Var.s;
                            int i3 = ((int) (wp0Var.c * f2)) + L;
                            hg0Var.setBounds(i3, L2, ((int) (wp0Var.e * f2)) + i3, wp0Var.f + L2);
                        }
                        wp0Var.s.setHotspot(f, P1);
                        wp0Var.s.setState(bd2Var.N2);
                        wp0Var.c(!wp0Var.m);
                        bd2Var.postDelayed(new ze(this, bd2Var.N5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (bd2Var.N5 != -1) {
                    bd2Var.playSoundEffect(0);
                    wp0 wp0Var2 = (wp0) arrayList.get(bd2Var.N5);
                    hg0 hg0Var2 = wp0Var2.s;
                    if (hg0Var2 != null) {
                        hg0Var2.setState(StateSet.NOTHING);
                    }
                    wp0Var2.c(false);
                    if (bd2Var.Q5.r1) {
                        Toast.makeText(bd2Var.getContext(), nd6.M0(2131748252, null), 1).show();
                    } else {
                        vc2 vc2Var = bd2Var.fb;
                        if (vc2Var != null && !wp0Var2.m) {
                            ir0 ir0Var = wp0Var2.j;
                            if (ir0Var != null) {
                                vc2Var.y1(bd2Var, ir0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = wp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    vc2Var.I0(bd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    bd2Var.N5 = -1;
                    bd2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = bd2Var.N5) != -1) {
                wp0 wp0Var3 = (wp0) arrayList.get(i);
                hg0 hg0Var3 = wp0Var3.s;
                if (hg0Var3 != null) {
                    hg0Var3.setState(StateSet.NOTHING);
                }
                wp0Var3.c(false);
                bd2Var.N5 = -1;
                bd2Var.r2();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ArrayList arrayList, int i) {
        int L;
        boolean z;
        RectF rectF;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = arrayList;
        bd2 bd2Var = this.a;
        int i2 = bd2Var.a6;
        id2 id2Var = bd2Var.vb;
        RectF rectF2 = bd2Var.c4;
        if (rpa.l0) {
            return;
        }
        int widthForButtons = bd2Var.getWidthForButtons();
        s67 s67Var = bd2Var.Q5;
        if (s67Var != null && s67Var.O3()) {
            L = (bd2Var.getMeasuredWidth() - widthForButtons) - hm.L(10.0f);
        } else if (bd2Var.v2()) {
            L = bd2Var.getCompactLeft();
        } else {
            L = bd2Var.N6 + hm.L((bd2Var.C6 || bd2Var.K) ? 1.0f : 7.0f);
        }
        if (id2Var.x0) {
            L = (int) (L + id2Var.h0);
        }
        int i3 = L;
        float f = 2.0f;
        float L2 = (bd2Var.e7 - hm.L(2.0f)) + id2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            wp0 wp0Var = (wp0) arrayList2.get(i4);
            float f3 = f;
            float f4 = wp0Var.d + wp0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, L2, bd2Var.getMeasuredWidth(), f2 + L2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            wp0 wp0Var2 = (wp0) arrayList2.get(i5);
            float L3 = ((wp0Var2.d + bd2Var.e7) - hm.L(f5)) + id2Var.j0;
            wp0Var2.b();
            if (wp0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (wp0Var2.c * f6) + i3;
                float f8 = ((wp0Var2.e * f6) + f7) - f7;
                float L4 = hm.L(3.66f);
                float f9 = f8 - L4;
                int round = Math.round(f9 / hm.L(8.66f));
                float f10 = f9 / round;
                bd2Var.z();
                float L5 = hm.L(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, L3, f12 + L4, wp0Var2.f + L3);
                    canvas2.drawRoundRect(rectF2, L5, L5, bd2Var.c2("paintChatActionBackground"));
                    if (bd2Var.i2()) {
                        canvas2.drawRoundRect(rectF2, L5, L5, brb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (wp0Var2.c * f13) + i3;
                rectF2.set(f14, L3, (wp0Var2.e * f13) + f14, wp0Var2.f + L3);
                bd2Var.z();
                boolean P0 = bd2Var.P0(wp0Var2.i);
                ir0 ir0Var = wp0Var2.j;
                if (ir0Var != null && bd2Var.Q5 != null) {
                    byte b = ir0Var.a;
                    if (b == 2) {
                        P0 |= ye7.t1(i2).I2(bd2Var.Q5.e1(), s67.B0(bd2Var.Q5.k), true);
                    } else if (b == 1) {
                        z = false;
                        P0 |= ye7.t1(i2).I2(bd2Var.Q5.e1(), s67.B0(bd2Var.Q5.k), false);
                        rectF = rectF2;
                        if (!wp0Var2.a(canvas2, rectF, P0, (bd2Var.U1 || !bd2Var.V1) ? z : true, bd2Var.v2(), bd2Var.dc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!wp0Var2.a(canvas2, rectF, P0, (bd2Var.U1 || !bd2Var.V1) ? z : true, bd2Var.v2(), bd2Var.dc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            bd2Var.r2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02dc  */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(s67 s67Var, ee eeVar, int i, boolean z) {
        HashMap hashMap;
        gr0[][] gr0VarArr;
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
        wp0 wp0Var;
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
        qnb qnbVar;
        String str;
        int i9 = eeVar.b;
        bd2 bd2Var = this.a;
        ArrayList arrayList2 = bd2Var.I5;
        int i10 = bd2Var.a6;
        gr0[][] gr0VarArr2 = (gr0[][]) eeVar.c;
        int length = gr0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int L = (i11 * i) + hm.L(1.0f) + (hm.L(48.0f) * length);
        bd2Var.x0 = L;
        bd2Var.J6 = L;
        int L2 = bd2Var.b7 - hm.L(bd2Var.C6 ? 0.0f : 9.0f);
        bd2Var.K5 = L2;
        if (s67Var.x0 > L2) {
            int i13 = -hm.L((bd2Var.X6 ? 71 : z ? 52 : 0) + 10);
            bd2Var.K5 = Math.max(bd2Var.b7, Math.min(s67Var.x0, hm.O1() ? hm.P0() + i13 : b10.A(5.0f, Math.min(bd2Var.getParentWidth(), hm.q.y), i13)));
        }
        if (bd2Var.v2()) {
            bd2Var.K5 = hm.L(2.0f) + (bd2Var.C6 ? bd2Var.b7 - hm.L(8.0f) : bd2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = s67Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = s67Var.F0;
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
            int length2 = gr0VarArr2[i14].length;
            if (length2 == 0) {
                gr0VarArr = gr0VarArr2;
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
                gr0VarArr = gr0VarArr2;
                int D = um8.D(2.0f, bd2Var.K5 - (hm.L(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    gr0 gr0Var = gr0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    wp0 wp0Var2 = new wp0(new mc2(bd2Var, (byte) 0));
                    wp0Var2.k = gr0Var;
                    if (gr0Var instanceof hr0) {
                        wp0Var2.i = ((hr0) gr0Var).a;
                    } else if (gr0Var instanceof ir0) {
                        wp0Var2.j = (ir0) gr0Var;
                        s67 s67Var2 = bd2Var.Q5;
                        if (s67Var2 != null) {
                            i6 = i17;
                            if (de2.z(i10, 24, s67.B0(s67Var2.k)) && !de2.z(i10, 5, s67.B0(bd2Var.Q5.k)) && ((b = wp0Var2.j.a) == 2 || b == 3)) {
                                wp0Var2.m = true;
                            }
                            b2 = gr0Var.b();
                            int c = gr0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                wm wmVar = new wm(0, i10, b2);
                                wp0Var2.u = wmVar;
                                wmVar.a(new nc2(bd2Var, (byte) 0));
                                wp0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = bd2Var.getResources().getDrawable(c);
                                wp0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = wp0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(mk9.a(keyboardInlineButton)) : "";
                            String m2 = te4.m(i14, i18, "_");
                            wp0Var = hashMap == null ? (wp0) hashMap.get(m2) : (wp0) hashMap8.get(f);
                            if (wp0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, wp0Var2);
                            hashMap9.put(m2, wp0Var2);
                            wp0Var2.c = (i18 * (hm.L(5.0f) + D)) / bd2Var.K5;
                            int i22 = i16;
                            wp0Var2.d = mk9.w(2.5f, hm.L(48.0f) * i14, i22);
                            wp0Var2.e = D / bd2Var.K5;
                            wp0Var2.f = hm.L(44.0f);
                            if (i18 == 0) {
                                wp0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                wp0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                wp0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                wp0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) bd2Var.c2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (ekb.c(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (s67.n1(s67Var.k).flags & 4) == 0) {
                                i8 = D;
                                charSequence = gr0Var.d();
                            } else {
                                i8 = D;
                                charSequence = nd6.M0(2131747077, null);
                            }
                            if ((gr0Var instanceof ir0) || ((ir0) gr0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                do2 do2Var = new do2(R.drawable.msg_inputarrow, 0);
                                do2Var.I = 0.8f;
                                do2Var.J = 0.8f;
                                do2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(do2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (ekb.c(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (s67.n1(s67Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = h2b.T0(charSequence2);
                                }
                            }
                            if (ekb.c(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                do2 do2Var2 = new do2(R.drawable.menu_copy_s, 0);
                                do2Var2.I = 0.9f;
                                do2Var2.J = 0.9f;
                                append2.setSpan(do2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = uw3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (wp0Var == null && (qnbVar = wp0Var.h) != null && TextUtils.equals(qnbVar.i(), m)) {
                                wp0Var2.h = wp0Var.h;
                            } else {
                                wp0Var2.h = new qnb(m, textPaint);
                            }
                            arrayList3.add(wp0Var2);
                            if (i18 != i7) {
                                float f2 = wp0Var2.c;
                                float f3 = bd2Var.K5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (wp0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (s67Var.p3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    wp0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
                                } catch (Exception unused) {
                                }
                            }
                            i18++;
                            i17 = i7;
                            length = i19;
                            i10 = i23;
                            D = i8;
                            hashMap9 = hashMap5;
                            hashMap8 = hashMap6;
                            arrayList2 = arrayList3;
                            hashMap = hashMap10;
                            i16 = i22;
                            length2 = i20;
                        }
                    }
                    i6 = i17;
                    b2 = gr0Var.b();
                    int c2 = gr0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = wp0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String m22 = te4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (wp0Var == null) {
                    }
                    hashMap7.put(f, wp0Var2);
                    hashMap9.put(m22, wp0Var2);
                    wp0Var2.c = (i18 * (hm.L(5.0f) + D)) / bd2Var.K5;
                    int i222 = i16;
                    wp0Var2.d = mk9.w(2.5f, hm.L(48.0f) * i14, i222);
                    wp0Var2.e = D / bd2Var.K5;
                    wp0Var2.f = hm.L(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) bd2Var.c2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (ekb.c(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = D;
                    charSequence = gr0Var.d();
                    if (gr0Var instanceof ir0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (ekb.c(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (ekb.c(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = uw3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (wp0Var == null) {
                    }
                    wp0Var2.h = new qnb(m, textPaint2);
                    arrayList32.add(wp0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(wp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (s67Var.p3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        wp0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
                    }
                    i18++;
                    i17 = i7;
                    length = i19;
                    i10 = i232;
                    D = i8;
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
                    wp0 wp0Var3 = new wp0(new mc2(bd2Var, b3));
                    wp0Var3.b = true;
                    wp0Var3.d = hm.L(49.0f) + mk9.w(2.5f, hm.L(48.0f) * i14, i5);
                    wp0Var3.f = hm.L(2.0f);
                    wp0Var3.e = (bd2Var.K5 - hm.L(2.0f)) / bd2Var.K5;
                    arrayList.add(wp0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            gr0VarArr2 = gr0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (bd2Var.v2()) {
            return;
        }
        bd2Var.K5 = i15;
    }
}
