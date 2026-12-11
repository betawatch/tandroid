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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fd2 {
    public final td2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public fd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        td2 td2Var = this.a;
        ArrayList arrayList = td2Var.K5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int R1 = (int) td2Var.R1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = td2Var.getWidthForButtons();
                if (td2Var.S5.P3()) {
                    M = (td2Var.getMeasuredWidth() - widthForButtons) - am.M(10.0f);
                } else if (td2Var.w2()) {
                    M = td2Var.getCompactLeft();
                } else {
                    M = td2Var.P6 + am.M(td2Var.E6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fq0 fq0Var = (fq0) arrayList.get(i2);
                    int M2 = (fq0Var.d + td2Var.g7) - am.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (fq0Var.c * f2) + M;
                    if (f >= f3 && f <= (fq0Var.e * f2) + f3 && R1 >= M2 && R1 <= fq0Var.f + M2) {
                        td2Var.P5 = i2;
                        td2Var.t2();
                        if (fq0Var.s == null) {
                            pg0 Y = jwb.Y(jwb.w0(jwb.ed, td2Var.fc), 6, 6);
                            fq0Var.s = Y;
                            Y.setCallback(td2Var);
                            pg0 pg0Var = fq0Var.s;
                            int i3 = ((int) (fq0Var.c * f2)) + M;
                            pg0Var.setBounds(i3, M2, ((int) (fq0Var.e * f2)) + i3, fq0Var.f + M2);
                        }
                        fq0Var.s.setHotspot(f, R1);
                        fq0Var.s.setState(td2Var.M2);
                        fq0Var.c(!fq0Var.m);
                        td2Var.postDelayed(new ae(this, td2Var.P5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (td2Var.P5 != -1) {
                    td2Var.playSoundEffect(0);
                    fq0 fq0Var2 = (fq0) arrayList.get(td2Var.P5);
                    pg0 pg0Var2 = fq0Var2.s;
                    if (pg0Var2 != null) {
                        pg0Var2.setState(StateSet.NOTHING);
                    }
                    fq0Var2.c(false);
                    if (td2Var.S5.r1) {
                        Toast.makeText(td2Var.getContext(), jh6.M0(2131748257, null), 1).show();
                    } else {
                        nd2 nd2Var = td2Var.hb;
                        if (nd2Var != null && !fq0Var2.m) {
                            rr0 rr0Var = fq0Var2.j;
                            if (rr0Var != null) {
                                nd2Var.B1(td2Var, rr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    nd2Var.I0(td2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    td2Var.P5 = -1;
                    td2Var.t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = td2Var.P5) != -1) {
                fq0 fq0Var3 = (fq0) arrayList.get(i);
                pg0 pg0Var3 = fq0Var3.s;
                if (pg0Var3 != null) {
                    pg0Var3.setState(StateSet.NOTHING);
                }
                fq0Var3.c(false);
                td2Var.P5 = -1;
                td2Var.t2();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ArrayList arrayList, int i) {
        int M;
        boolean z;
        RectF rectF;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = arrayList;
        td2 td2Var = this.a;
        int i2 = td2Var.c6;
        ae2 ae2Var = td2Var.xb;
        RectF rectF2 = td2Var.e4;
        int widthForButtons = td2Var.getWidthForButtons();
        ca7 ca7Var = td2Var.S5;
        if (ca7Var != null && ca7Var.P3()) {
            M = (td2Var.getMeasuredWidth() - widthForButtons) - am.M(10.0f);
        } else if (td2Var.w2()) {
            M = td2Var.getCompactLeft();
        } else {
            M = td2Var.P6 + am.M((td2Var.E6 || td2Var.J) ? 1.0f : 7.0f);
        }
        if (ae2Var.x0) {
            M = (int) (M + ae2Var.h0);
        }
        int i3 = M;
        float f = 2.0f;
        float M2 = (td2Var.g7 - am.M(2.0f)) + ae2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            fq0 fq0Var = (fq0) arrayList2.get(i4);
            float f3 = f;
            float f4 = fq0Var.d + fq0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, M2, td2Var.getMeasuredWidth(), f2 + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            fq0 fq0Var2 = (fq0) arrayList2.get(i5);
            float M3 = ((fq0Var2.d + td2Var.g7) - am.M(f5)) + ae2Var.j0;
            fq0Var2.b();
            if (fq0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (fq0Var2.c * f6) + i3;
                float f8 = ((fq0Var2.e * f6) + f7) - f7;
                float M4 = am.M(3.66f);
                float f9 = f8 - M4;
                int round = Math.round(f9 / am.M(8.66f));
                float f10 = f9 / round;
                td2Var.x();
                float M5 = am.M(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, M3, f12 + M4, fq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, td2Var.e2("paintChatActionBackground"));
                    if (td2Var.k2()) {
                        canvas2.drawRoundRect(rectF2, M5, M5, jwb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (fq0Var2.c * f13) + i3;
                rectF2.set(f14, M3, (fq0Var2.e * f13) + f14, fq0Var2.f + M3);
                td2Var.x();
                boolean Q0 = td2Var.Q0(fq0Var2.i);
                rr0 rr0Var = fq0Var2.j;
                if (rr0Var != null && td2Var.S5 != null) {
                    byte b = rr0Var.a;
                    if (b == 2) {
                        Q0 |= li7.s1(i2).H2(td2Var.S5.f1(), ca7.B0(td2Var.S5.k), true);
                    } else if (b == 1) {
                        z = false;
                        Q0 |= li7.s1(i2).H2(td2Var.S5.f1(), ca7.B0(td2Var.S5.k), false);
                        rectF = rectF2;
                        if (!fq0Var2.a(canvas2, rectF, Q0, (td2Var.T1 || !td2Var.U1) ? z : true, td2Var.w2(), td2Var.fc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!fq0Var2.a(canvas2, rectF, Q0, (td2Var.T1 || !td2Var.U1) ? z : true, td2Var.w2(), td2Var.fc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            td2Var.t2();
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
    public final void c(ca7 ca7Var, pd pdVar, int i, boolean z) {
        HashMap hashMap;
        pr0[][] pr0VarArr;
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
        fq0 fq0Var;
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
        ysb ysbVar;
        String str;
        int i9 = pdVar.b;
        td2 td2Var = this.a;
        ArrayList arrayList2 = td2Var.K5;
        int i10 = td2Var.c6;
        pr0[][] pr0VarArr2 = (pr0[][]) pdVar.c;
        int length = pr0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + am.M(1.0f) + (am.M(48.0f) * length);
        td2Var.w0 = M;
        td2Var.L6 = M;
        int M2 = td2Var.d7 - am.M(td2Var.E6 ? 0.0f : 9.0f);
        td2Var.M5 = M2;
        if (ca7Var.x0 > M2) {
            int i13 = -am.M((td2Var.Z6 ? 71 : z ? 52 : 0) + 10);
            td2Var.M5 = Math.max(td2Var.d7, Math.min(ca7Var.x0, am.R1() ? am.R0() + i13 : j10.A(5.0f, Math.min(td2Var.getParentWidth(), am.q.y), i13)));
        }
        if (td2Var.w2()) {
            td2Var.M5 = am.M(2.0f) + (td2Var.E6 ? td2Var.d7 - am.M(8.0f) : td2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = ca7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = ca7Var.F0;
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
            int length2 = pr0VarArr2[i14].length;
            if (length2 == 0) {
                pr0VarArr = pr0VarArr2;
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
                pr0VarArr = pr0VarArr2;
                int E = zr8.E(2.0f, td2Var.M5 - (am.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    pr0 pr0Var = pr0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    fq0 fq0Var2 = new fq0(new dd2(td2Var, (byte) 0));
                    fq0Var2.k = pr0Var;
                    if (pr0Var instanceof qr0) {
                        fq0Var2.i = ((qr0) pr0Var).a;
                    } else if (pr0Var instanceof rr0) {
                        fq0Var2.j = (rr0) pr0Var;
                        ca7 ca7Var2 = td2Var.S5;
                        if (ca7Var2 != null) {
                            i6 = i17;
                            if (ve2.z(i10, 24, ca7.B0(ca7Var2.k)) && !ve2.z(i10, 5, ca7.B0(td2Var.S5.k)) && ((b = fq0Var2.j.a) == 2 || b == 3)) {
                                fq0Var2.m = true;
                            }
                            b2 = pr0Var.b();
                            int c = pr0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                pm pmVar = new pm(0, i10, b2);
                                fq0Var2.u = pmVar;
                                pmVar.a(new ed2(td2Var, (byte) 0));
                                fq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = td2Var.getResources().getDrawable(c);
                                fq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(gp9.a(keyboardInlineButton)) : "";
                            String m2 = ah4.m(i14, i18, "_");
                            fq0Var = hashMap == null ? (fq0) hashMap.get(m2) : (fq0) hashMap8.get(f);
                            if (fq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, fq0Var2);
                            hashMap9.put(m2, fq0Var2);
                            fq0Var2.c = (i18 * (am.M(5.0f) + E)) / td2Var.M5;
                            int i22 = i16;
                            fq0Var2.d = gp9.w(2.5f, am.M(48.0f) * i14, i22);
                            fq0Var2.e = E / td2Var.M5;
                            fq0Var2.f = am.M(44.0f);
                            if (i18 == 0) {
                                fq0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                fq0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                fq0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                fq0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) td2Var.e2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (npb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (ca7.o1(ca7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = pr0Var.d();
                            } else {
                                i8 = E;
                                charSequence = jh6.M0(2131747040, null);
                            }
                            if ((pr0Var instanceof rr0) || ((rr0) pr0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                wo2 wo2Var = new wo2(R.drawable.msg_inputarrow, 0);
                                wo2Var.I = 0.8f;
                                wo2Var.J = 0.8f;
                                wo2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(wo2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (npb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (ca7.o1(ca7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = t7b.U0(charSequence2);
                                }
                            }
                            if (npb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                wo2 wo2Var2 = new wo2(R.drawable.menu_copy_s, 0);
                                wo2Var2.I = 0.9f;
                                wo2Var2.J = 0.9f;
                                append2.setSpan(wo2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = ay3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (fq0Var == null && (ysbVar = fq0Var.h) != null && TextUtils.equals(ysbVar.i(), m)) {
                                fq0Var2.h = fq0Var.h;
                            } else {
                                fq0Var2.h = new ysb(m, textPaint);
                            }
                            arrayList3.add(fq0Var2);
                            if (i18 != i7) {
                                float f2 = fq0Var2.c;
                                float f3 = td2Var.M5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (fq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (ca7Var.q3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    fq0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = pr0Var.b();
                    int c2 = pr0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = fq0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String m22 = ah4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (fq0Var == null) {
                    }
                    hashMap7.put(f, fq0Var2);
                    hashMap9.put(m22, fq0Var2);
                    fq0Var2.c = (i18 * (am.M(5.0f) + E)) / td2Var.M5;
                    int i222 = i16;
                    fq0Var2.d = gp9.w(2.5f, am.M(48.0f) * i14, i222);
                    fq0Var2.e = E / td2Var.M5;
                    fq0Var2.f = am.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) td2Var.e2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (npb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = pr0Var.d();
                    if (pr0Var instanceof rr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (npb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (npb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = ay3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (fq0Var == null) {
                    }
                    fq0Var2.h = new ysb(m, textPaint2);
                    arrayList32.add(fq0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (ca7Var.q3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        fq0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    fq0 fq0Var3 = new fq0(new dd2(td2Var, b3));
                    fq0Var3.b = true;
                    fq0Var3.d = am.M(49.0f) + gp9.w(2.5f, am.M(48.0f) * i14, i5);
                    fq0Var3.f = am.M(2.0f);
                    fq0Var3.e = (td2Var.M5 - am.M(2.0f)) / td2Var.M5;
                    arrayList.add(fq0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            pr0VarArr2 = pr0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (td2Var.w2()) {
            return;
        }
        td2Var.M5 = i15;
    }
}
