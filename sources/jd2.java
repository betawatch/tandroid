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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jd2 {
    public final yd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public jd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        yd2 yd2Var = this.a;
        ArrayList arrayList = yd2Var.L5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int R1 = (int) yd2Var.R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = yd2Var.getWidthForButtons();
                if (yd2Var.T5.Y3()) {
                    M = (yd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
                } else if (yd2Var.B2()) {
                    M = yd2Var.getCompactLeft();
                } else {
                    M = yd2Var.S6 + bm.M(yd2Var.F6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dq0 dq0Var = (dq0) arrayList.get(i2);
                    int M2 = (dq0Var.d + yd2Var.j7) - bm.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (dq0Var.c * f2) + M;
                    if (f >= f3 && f <= (dq0Var.e * f2) + f3 && R1 >= M2 && R1 <= dq0Var.f + M2) {
                        yd2Var.Q5 = i2;
                        yd2Var.y2();
                        if (dq0Var.s == null) {
                            tx9 W = p0c.W(p0c.u0(p0c.Yc, yd2Var.ic), 6, 6);
                            dq0Var.s = W;
                            W.setCallback(yd2Var);
                            tx9 tx9Var = dq0Var.s;
                            int i3 = ((int) (dq0Var.c * f2)) + M;
                            tx9Var.setBounds(i3, M2, ((int) (dq0Var.e * f2)) + i3, dq0Var.f + M2);
                        }
                        dq0Var.s.setHotspot(f, R1);
                        dq0Var.s.setState(yd2Var.N2);
                        dq0Var.c(!dq0Var.m);
                        yd2Var.postDelayed(new be(this, yd2Var.Q5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (yd2Var.Q5 != -1) {
                    yd2Var.playSoundEffect(0);
                    dq0 dq0Var2 = (dq0) arrayList.get(yd2Var.Q5);
                    tx9 tx9Var2 = dq0Var2.s;
                    if (tx9Var2 != null) {
                        tx9Var2.setState(StateSet.NOTHING);
                    }
                    dq0Var2.c(false);
                    if (yd2Var.T5.r1) {
                        Toast.makeText(yd2Var.getContext(), wi6.M0(2131748199, null), 1).show();
                    } else {
                        rd2 rd2Var = yd2Var.kb;
                        if (rd2Var != null && !dq0Var2.m) {
                            pr0 pr0Var = dq0Var2.j;
                            if (pr0Var != null) {
                                rd2Var.G1(yd2Var, pr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = dq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    rd2Var.R0(yd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    yd2Var.Q5 = -1;
                    yd2Var.y2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = yd2Var.Q5) != -1) {
                dq0 dq0Var3 = (dq0) arrayList.get(i);
                tx9 tx9Var3 = dq0Var3.s;
                if (tx9Var3 != null) {
                    tx9Var3.setState(StateSet.NOTHING);
                }
                dq0Var3.c(false);
                yd2Var.Q5 = -1;
                yd2Var.y2();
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
        yd2 yd2Var = this.a;
        int i2 = yd2Var.d6;
        fe2 fe2Var = yd2Var.Ab;
        RectF rectF2 = yd2Var.f4;
        int widthForButtons = yd2Var.getWidthForButtons();
        fc7 fc7Var = yd2Var.T5;
        if (fc7Var != null && fc7Var.Y3()) {
            M = (yd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
        } else if (yd2Var.B2()) {
            M = yd2Var.getCompactLeft();
        } else {
            M = yd2Var.S6 + bm.M((yd2Var.F6 || yd2Var.J) ? 1.0f : 7.0f);
        }
        if (fe2Var.x0) {
            M = (int) (M + fe2Var.h0);
        }
        int i3 = M;
        float M2 = (yd2Var.j7 - bm.M(2.0f)) + fe2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            dq0 dq0Var = (dq0) arrayList.get(i4);
            float f2 = dq0Var.d + dq0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, yd2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            dq0 dq0Var2 = (dq0) arrayList.get(i5);
            float M3 = ((dq0Var2.d + yd2Var.j7) - bm.M(2.0f)) + fe2Var.j0;
            dq0Var2.b();
            if (dq0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (dq0Var2.c * f3) + i3;
                float f5 = ((dq0Var2.e * f3) + f4) - f4;
                float M4 = bm.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / bm.M(8.66f));
                float f7 = f6 / round;
                yd2Var.O3();
                float M5 = bm.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, dq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, yd2Var.d2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (dq0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (dq0Var2.e * f9) + f10, dq0Var2.f + M3);
                yd2Var.O3();
                boolean P0 = yd2Var.P0(dq0Var2.i);
                pr0 pr0Var = dq0Var2.j;
                if (pr0Var != null && yd2Var.T5 != null) {
                    byte b = pr0Var.a;
                    if (b == 2) {
                        P0 |= pk7.u1(i2).I2(yd2Var.T5.i1(), fc7.E0(yd2Var.T5.k), true);
                    } else if (b == 1) {
                        z = false;
                        P0 |= pk7.u1(i2).I2(yd2Var.T5.i1(), fc7.E0(yd2Var.T5.k), false);
                        rectF = rectF2;
                        if (!dq0Var2.a(canvas2, rectF, P0, (yd2Var.U1 || !yd2Var.V1) ? z : true, yd2Var.B2(), yd2Var.ic, yd2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!dq0Var2.a(canvas2, rectF, P0, (yd2Var.U1 || !yd2Var.V1) ? z : true, yd2Var.B2(), yd2Var.ic, yd2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            yd2Var.y2();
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
    public final void c(fc7 fc7Var, qd qdVar, int i, boolean z) {
        HashMap hashMap;
        nr0[][] nr0VarArr;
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
        dq0 dq0Var;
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
        dxb dxbVar;
        String str;
        int i9 = qdVar.b;
        yd2 yd2Var = this.a;
        ArrayList arrayList2 = yd2Var.L5;
        int i10 = yd2Var.d6;
        nr0[][] nr0VarArr2 = (nr0[][]) qdVar.c;
        int length = nr0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + bm.M(1.0f) + (bm.M(48.0f) * length);
        yd2Var.x0 = M;
        yd2Var.O6 = M;
        if (yd2Var.B2()) {
            int M2 = bm.M(4.0f) + yd2Var.x0;
            yd2Var.x0 = M2;
            yd2Var.O6 = M2;
        }
        int M3 = yd2Var.g7 - bm.M(yd2Var.F6 ? 0.0f : 9.0f);
        yd2Var.N5 = M3;
        if (fc7Var.x0 > M3) {
            int i13 = -bm.M((yd2Var.c7 ? 71 : z ? 52 : 0) + 10);
            yd2Var.N5 = Math.max(yd2Var.g7, Math.min(fc7Var.x0, bm.S1() ? bm.S0() + i13 : xr1.k(5.0f, Math.min(yd2Var.getParentWidth(), bm.q.y), i13)));
        }
        if (yd2Var.B2()) {
            yd2Var.N5 = bm.M(2.0f) + (yd2Var.F6 ? yd2Var.g7 - bm.M(8.0f) : yd2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = fc7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = fc7Var.F0;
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
            int length2 = nr0VarArr2[i14].length;
            if (length2 == 0) {
                nr0VarArr = nr0VarArr2;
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
                nr0VarArr = nr0VarArr2;
                int E = vu8.E(2.0f, yd2Var.N5 - (bm.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    nr0 nr0Var = nr0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    dq0 dq0Var2 = new dq0(new hd2(yd2Var, (byte) 0));
                    dq0Var2.k = nr0Var;
                    if (nr0Var instanceof or0) {
                        dq0Var2.i = ((or0) nr0Var).a;
                    } else if (nr0Var instanceof pr0) {
                        dq0Var2.j = (pr0) nr0Var;
                        fc7 fc7Var2 = yd2Var.T5;
                        if (fc7Var2 != null) {
                            i6 = i17;
                            if (bf2.z(i10, 24, fc7.E0(fc7Var2.k)) && !bf2.z(i10, 5, fc7.E0(yd2Var.T5.k)) && ((b = dq0Var2.j.a) == 2 || b == 3)) {
                                dq0Var2.m = true;
                            }
                            b2 = nr0Var.b();
                            int c = nr0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                qm qmVar = new qm(0, i10, b2);
                                dq0Var2.u = qmVar;
                                qmVar.a(new id2(yd2Var, (byte) 0));
                                dq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = yd2Var.getResources().getDrawable(c);
                                dq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = dq0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(nu9.a(keyboardInlineButton)) : "";
                            String m2 = ho4.m(i14, i18, "_");
                            dq0Var = hashMap == null ? (dq0) hashMap.get(m2) : (dq0) hashMap8.get(f);
                            if (dq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, dq0Var2);
                            hashMap9.put(m2, dq0Var2);
                            dq0Var2.c = (i18 * (bm.M(5.0f) + E)) / yd2Var.N5;
                            int i22 = i16;
                            dq0Var2.d = nu9.w(2.5f, bm.M(48.0f) * i14, i22);
                            dq0Var2.e = E / yd2Var.N5;
                            dq0Var2.f = bm.M(44.0f);
                            if (i18 == 0) {
                                dq0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                dq0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                dq0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                dq0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) yd2Var.g2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (rtb.c(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (fc7.r1(fc7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = nr0Var.d();
                            } else {
                                i8 = E;
                                charSequence = wi6.M0(2131746975, null);
                            }
                            if ((nr0Var instanceof pr0) || ((pr0) nr0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                gp2 gp2Var = new gp2(R.drawable.msg_inputarrow, 0);
                                gp2Var.I = 0.8f;
                                gp2Var.J = 0.8f;
                                gp2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(gp2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (rtb.c(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (fc7.r1(fc7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = fbb.U0(charSequence2);
                                }
                            }
                            if (rtb.c(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                gp2 gp2Var2 = new gp2(R.drawable.menu_copy_s, 0);
                                gp2Var2.I = 0.9f;
                                gp2Var2.J = 0.9f;
                                append2.setSpan(gp2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = sy3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (dq0Var == null && (dxbVar = dq0Var.h) != null && TextUtils.equals(dxbVar.i(), m)) {
                                dq0Var2.h = dq0Var.h;
                            } else {
                                dq0Var2.h = new dxb(m, textPaint);
                            }
                            arrayList3.add(dq0Var2);
                            if (i18 != i7) {
                                float f2 = dq0Var2.c;
                                float f3 = yd2Var.N5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (dq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (fc7Var.z3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    dq0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = nr0Var.b();
                    int c2 = nr0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = dq0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String m22 = ho4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (dq0Var == null) {
                    }
                    hashMap7.put(f, dq0Var2);
                    hashMap9.put(m22, dq0Var2);
                    dq0Var2.c = (i18 * (bm.M(5.0f) + E)) / yd2Var.N5;
                    int i222 = i16;
                    dq0Var2.d = nu9.w(2.5f, bm.M(48.0f) * i14, i222);
                    dq0Var2.e = E / yd2Var.N5;
                    dq0Var2.f = bm.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) yd2Var.g2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (rtb.c(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = nr0Var.d();
                    if (nr0Var instanceof pr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (rtb.c(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (rtb.c(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = sy3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (dq0Var == null) {
                    }
                    dq0Var2.h = new dxb(m, textPaint2);
                    arrayList32.add(dq0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(dq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (fc7Var.z3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        dq0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    dq0 dq0Var3 = new dq0(new hd2(yd2Var, b3));
                    dq0Var3.b = true;
                    dq0Var3.d = bm.M(49.0f) + nu9.w(2.5f, bm.M(48.0f) * i14, i5);
                    dq0Var3.f = bm.M(2.0f);
                    dq0Var3.e = (yd2Var.N5 - bm.M(2.0f)) / yd2Var.N5;
                    arrayList.add(dq0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            nr0VarArr2 = nr0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (yd2Var.B2()) {
            return;
        }
        yd2Var.N5 = i15;
    }
}
