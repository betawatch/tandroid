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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lc2 {
    public final yc2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public lc2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        yc2 yc2Var = this.a;
        ArrayList arrayList = yc2Var.I5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) yc2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = yc2Var.getWidthForButtons();
                if (yc2Var.Q5.O3()) {
                    M = (yc2Var.getMeasuredWidth() - widthForButtons) - gl.M(10.0f);
                } else if (yc2Var.v2()) {
                    M = yc2Var.getCompactLeft();
                } else {
                    M = yc2Var.N6 + gl.M(yc2Var.C6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hp0 hp0Var = (hp0) arrayList.get(i2);
                    int M2 = (hp0Var.d + yc2Var.e7) - gl.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (hp0Var.c * f2) + M;
                    if (f >= f3 && f <= (hp0Var.e * f2) + f3 && P1 >= M2 && P1 <= hp0Var.f + M2) {
                        yc2Var.N5 = i2;
                        yc2Var.r2();
                        if (hp0Var.s == null) {
                            rf0 Y = ctb.Y(ctb.v0(ctb.ed, yc2Var.dc), 6, 6);
                            hp0Var.s = Y;
                            Y.setCallback(yc2Var);
                            rf0 rf0Var = hp0Var.s;
                            int i3 = ((int) (hp0Var.c * f2)) + M;
                            rf0Var.setBounds(i3, M2, ((int) (hp0Var.e * f2)) + i3, hp0Var.f + M2);
                        }
                        hp0Var.s.setHotspot(f, P1);
                        hp0Var.s.setState(yc2Var.N2);
                        hp0Var.c(!hp0Var.m);
                        yc2Var.postDelayed(new yd(this, yc2Var.N5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (yc2Var.N5 != -1) {
                    yc2Var.playSoundEffect(0);
                    hp0 hp0Var2 = (hp0) arrayList.get(yc2Var.N5);
                    rf0 rf0Var2 = hp0Var2.s;
                    if (rf0Var2 != null) {
                        rf0Var2.setState(StateSet.NOTHING);
                    }
                    hp0Var2.c(false);
                    if (yc2Var.Q5.r1) {
                        Toast.makeText(yc2Var.getContext(), ve6.M0(2131748276, null), 1).show();
                    } else {
                        sc2 sc2Var = yc2Var.fb;
                        if (sc2Var != null && !hp0Var2.m) {
                            tq0 tq0Var = hp0Var2.j;
                            if (tq0Var != null) {
                                sc2Var.B1(yc2Var, tq0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = hp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    sc2Var.L0(yc2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    yc2Var.N5 = -1;
                    yc2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = yc2Var.N5) != -1) {
                hp0 hp0Var3 = (hp0) arrayList.get(i);
                rf0 rf0Var3 = hp0Var3.s;
                if (rf0Var3 != null) {
                    rf0Var3.setState(StateSet.NOTHING);
                }
                hp0Var3.c(false);
                yc2Var.N5 = -1;
                yc2Var.r2();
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
        int M;
        boolean z;
        RectF rectF;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = arrayList;
        yc2 yc2Var = this.a;
        int i2 = yc2Var.a6;
        fd2 fd2Var = yc2Var.vb;
        RectF rectF2 = yc2Var.c4;
        if (vra.l0) {
            return;
        }
        int widthForButtons = yc2Var.getWidthForButtons();
        a87 a87Var = yc2Var.Q5;
        if (a87Var != null && a87Var.O3()) {
            M = (yc2Var.getMeasuredWidth() - widthForButtons) - gl.M(10.0f);
        } else if (yc2Var.v2()) {
            M = yc2Var.getCompactLeft();
        } else {
            M = yc2Var.N6 + gl.M((yc2Var.C6 || yc2Var.K) ? 1.0f : 7.0f);
        }
        if (fd2Var.x0) {
            M = (int) (M + fd2Var.h0);
        }
        int i3 = M;
        float f = 2.0f;
        float M2 = (yc2Var.e7 - gl.M(2.0f)) + fd2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            hp0 hp0Var = (hp0) arrayList2.get(i4);
            float f3 = f;
            float f4 = hp0Var.d + hp0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, M2, yc2Var.getMeasuredWidth(), f2 + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            hp0 hp0Var2 = (hp0) arrayList2.get(i5);
            float M3 = ((hp0Var2.d + yc2Var.e7) - gl.M(f5)) + fd2Var.j0;
            hp0Var2.b();
            if (hp0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (hp0Var2.c * f6) + i3;
                float f8 = ((hp0Var2.e * f6) + f7) - f7;
                float M4 = gl.M(3.66f);
                float f9 = f8 - M4;
                int round = Math.round(f9 / gl.M(8.66f));
                float f10 = f9 / round;
                yc2Var.y();
                float M5 = gl.M(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, M3, f12 + M4, hp0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, yc2Var.c2("paintChatActionBackground"));
                    if (yc2Var.i2()) {
                        canvas2.drawRoundRect(rectF2, M5, M5, ctb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (hp0Var2.c * f13) + i3;
                rectF2.set(f14, M3, (hp0Var2.e * f13) + f14, hp0Var2.f + M3);
                yc2Var.y();
                boolean P0 = yc2Var.P0(hp0Var2.i);
                tq0 tq0Var = hp0Var2.j;
                if (tq0Var != null && yc2Var.Q5 != null) {
                    byte b = tq0Var.a;
                    if (b == 2) {
                        P0 |= fg7.s1(i2).H2(yc2Var.Q5.e1(), a87.B0(yc2Var.Q5.k), true);
                    } else if (b == 1) {
                        z = false;
                        P0 |= fg7.s1(i2).H2(yc2Var.Q5.e1(), a87.B0(yc2Var.Q5.k), false);
                        rectF = rectF2;
                        if (!hp0Var2.a(canvas2, rectF, P0, (yc2Var.U1 || !yc2Var.V1) ? z : true, yc2Var.v2(), yc2Var.dc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!hp0Var2.a(canvas2, rectF, P0, (yc2Var.U1 || !yc2Var.V1) ? z : true, yc2Var.v2(), yc2Var.dc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            yc2Var.r2();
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
    public final void c(a87 a87Var, dd ddVar, int i, boolean z) {
        HashMap hashMap;
        rq0[][] rq0VarArr;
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
        hp0 hp0Var;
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
        spb spbVar;
        String str;
        int i9 = ddVar.b;
        yc2 yc2Var = this.a;
        ArrayList arrayList2 = yc2Var.I5;
        int i10 = yc2Var.a6;
        rq0[][] rq0VarArr2 = (rq0[][]) ddVar.c;
        int length = rq0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + gl.M(1.0f) + (gl.M(48.0f) * length);
        yc2Var.x0 = M;
        yc2Var.J6 = M;
        int M2 = yc2Var.b7 - gl.M(yc2Var.C6 ? 0.0f : 9.0f);
        yc2Var.K5 = M2;
        if (a87Var.x0 > M2) {
            int i13 = -gl.M((yc2Var.X6 ? 71 : z ? 52 : 0) + 10);
            yc2Var.K5 = Math.max(yc2Var.b7, Math.min(a87Var.x0, gl.P1() ? gl.Q0() + i13 : m00.A(5.0f, Math.min(yc2Var.getParentWidth(), gl.q.y), i13)));
        }
        if (yc2Var.v2()) {
            yc2Var.K5 = gl.M(2.0f) + (yc2Var.C6 ? yc2Var.b7 - gl.M(8.0f) : yc2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = a87Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = a87Var.F0;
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
            int length2 = rq0VarArr2[i14].length;
            if (length2 == 0) {
                rq0VarArr = rq0VarArr2;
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
                rq0VarArr = rq0VarArr2;
                int D = yo8.D(2.0f, yc2Var.K5 - (gl.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    rq0 rq0Var = rq0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    hp0 hp0Var2 = new hp0(new jc2(yc2Var, (byte) 0));
                    hp0Var2.k = rq0Var;
                    if (rq0Var instanceof sq0) {
                        hp0Var2.i = ((sq0) rq0Var).a;
                    } else if (rq0Var instanceof tq0) {
                        hp0Var2.j = (tq0) rq0Var;
                        a87 a87Var2 = yc2Var.Q5;
                        if (a87Var2 != null) {
                            i6 = i17;
                            if (ae2.z(i10, 24, a87.B0(a87Var2.k)) && !ae2.z(i10, 5, a87.B0(yc2Var.Q5.k)) && ((b = hp0Var2.j.a) == 2 || b == 3)) {
                                hp0Var2.m = true;
                            }
                            b2 = rq0Var.b();
                            int c = rq0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                vl vlVar = new vl(0, i10, b2);
                                hp0Var2.u = vlVar;
                                vlVar.a(new kc2(yc2Var, (byte) 0));
                                hp0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = yc2Var.getResources().getDrawable(c);
                                hp0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = hp0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(mm9.a(keyboardInlineButton)) : "";
                            String n = of4.n(i14, i18, "_");
                            hp0Var = hashMap == null ? (hp0) hashMap.get(n) : (hp0) hashMap8.get(f);
                            if (hp0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, hp0Var2);
                            hashMap9.put(n, hp0Var2);
                            hp0Var2.c = (i18 * (gl.M(5.0f) + D)) / yc2Var.K5;
                            int i22 = i16;
                            hp0Var2.d = mm9.v(2.5f, gl.M(48.0f) * i14, i22);
                            hp0Var2.e = D / yc2Var.K5;
                            hp0Var2.f = gl.M(44.0f);
                            if (i18 == 0) {
                                hp0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                hp0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                hp0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                hp0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) yc2Var.c2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (gmb.c(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (a87.n1(a87Var.k).flags & 4) == 0) {
                                i8 = D;
                                charSequence = rq0Var.d();
                            } else {
                                i8 = D;
                                charSequence = ve6.M0(2131747101, null);
                            }
                            if ((rq0Var instanceof tq0) || ((tq0) rq0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                zn2 zn2Var = new zn2(R.drawable.msg_inputarrow, 0);
                                zn2Var.I = 0.8f;
                                zn2Var.J = 0.8f;
                                zn2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(zn2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (gmb.c(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (a87.n1(a87Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = l4b.S0(charSequence2);
                                }
                            }
                            if (gmb.c(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                zn2 zn2Var2 = new zn2(R.drawable.menu_copy_s, 0);
                                zn2Var2.I = 0.9f;
                                zn2Var2.J = 0.9f;
                                append2.setSpan(zn2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = zw3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (hp0Var == null && (spbVar = hp0Var.h) != null && TextUtils.equals(spbVar.i(), m)) {
                                hp0Var2.h = hp0Var.h;
                            } else {
                                hp0Var2.h = new spb(m, textPaint);
                            }
                            arrayList3.add(hp0Var2);
                            if (i18 != i7) {
                                float f2 = hp0Var2.c;
                                float f3 = yc2Var.K5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (hp0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) gmb.a(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (a87Var.p3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    hp0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = rq0Var.b();
                    int c2 = rq0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = hp0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String n2 = of4.n(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (hp0Var == null) {
                    }
                    hashMap7.put(f, hp0Var2);
                    hashMap9.put(n2, hp0Var2);
                    hp0Var2.c = (i18 * (gl.M(5.0f) + D)) / yc2Var.K5;
                    int i222 = i16;
                    hp0Var2.d = mm9.v(2.5f, gl.M(48.0f) * i14, i222);
                    hp0Var2.e = D / yc2Var.K5;
                    hp0Var2.f = gl.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) yc2Var.c2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (gmb.c(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = D;
                    charSequence = rq0Var.d();
                    if (rq0Var instanceof tq0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (gmb.c(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (gmb.c(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = zw3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (hp0Var == null) {
                    }
                    hp0Var2.h = new spb(m, textPaint2);
                    arrayList32.add(hp0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) gmb.a(hp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (a87Var.p3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        hp0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                hashMap4 = hashMap;
                arrayList = arrayList2;
                if ((i2 & (1 << i14)) != 0) {
                    hp0 hp0Var3 = new hp0(new jc2(yc2Var, (byte) 1));
                    hp0Var3.b = true;
                    hp0Var3.d = gl.M(49.0f) + mm9.v(2.5f, gl.M(48.0f) * i14, i5);
                    hp0Var3.f = gl.M(2.0f);
                    hp0Var3.e = (yc2Var.K5 - gl.M(2.0f)) / yc2Var.K5;
                    arrayList.add(hp0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            rq0VarArr2 = rq0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (yc2Var.v2()) {
            return;
        }
        yc2Var.K5 = i15;
    }
}
