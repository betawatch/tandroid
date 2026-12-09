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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hd2 {
    public final vd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public hd2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        vd2 vd2Var = this.a;
        ArrayList arrayList = vd2Var.K5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int O1 = (int) vd2Var.O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = vd2Var.getWidthForButtons();
                if (vd2Var.S5.P3()) {
                    M = (vd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
                } else if (vd2Var.t2()) {
                    M = vd2Var.getCompactLeft();
                } else {
                    M = vd2Var.P6 + bm.M(vd2Var.E6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    eq0 eq0Var = (eq0) arrayList.get(i2);
                    int M2 = (eq0Var.d + vd2Var.g7) - bm.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (eq0Var.c * f2) + M;
                    if (f >= f3 && f <= (eq0Var.e * f2) + f3 && O1 >= M2 && O1 <= eq0Var.f + M2) {
                        vd2Var.P5 = i2;
                        vd2Var.q2();
                        if (eq0Var.s == null) {
                            pg0 Y = nwb.Y(nwb.w0(nwb.ed, vd2Var.fc), 6, 6);
                            eq0Var.s = Y;
                            Y.setCallback(vd2Var);
                            pg0 pg0Var = eq0Var.s;
                            int i3 = ((int) (eq0Var.c * f2)) + M;
                            pg0Var.setBounds(i3, M2, ((int) (eq0Var.e * f2)) + i3, eq0Var.f + M2);
                        }
                        eq0Var.s.setHotspot(f, O1);
                        eq0Var.s.setState(vd2Var.M2);
                        eq0Var.c(!eq0Var.m);
                        vd2Var.postDelayed(new be(this, vd2Var.P5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (vd2Var.P5 != -1) {
                    vd2Var.playSoundEffect(0);
                    eq0 eq0Var2 = (eq0) arrayList.get(vd2Var.P5);
                    pg0 pg0Var2 = eq0Var2.s;
                    if (pg0Var2 != null) {
                        pg0Var2.setState(StateSet.NOTHING);
                    }
                    eq0Var2.c(false);
                    if (vd2Var.S5.r1) {
                        Toast.makeText(vd2Var.getContext(), kh6.M0(2131748265, null), 1).show();
                    } else {
                        pd2 pd2Var = vd2Var.hb;
                        if (pd2Var != null && !eq0Var2.m) {
                            qr0 qr0Var = eq0Var2.j;
                            if (qr0Var != null) {
                                pd2Var.A1(vd2Var, qr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = eq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    pd2Var.J0(vd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    vd2Var.P5 = -1;
                    vd2Var.q2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = vd2Var.P5) != -1) {
                eq0 eq0Var3 = (eq0) arrayList.get(i);
                pg0 pg0Var3 = eq0Var3.s;
                if (pg0Var3 != null) {
                    pg0Var3.setState(StateSet.NOTHING);
                }
                eq0Var3.c(false);
                vd2Var.P5 = -1;
                vd2Var.q2();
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
        vd2 vd2Var = this.a;
        int i2 = vd2Var.c6;
        ce2 ce2Var = vd2Var.xb;
        RectF rectF2 = vd2Var.e4;
        int widthForButtons = vd2Var.getWidthForButtons();
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var != null && pa7Var.P3()) {
            M = (vd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
        } else if (vd2Var.t2()) {
            M = vd2Var.getCompactLeft();
        } else {
            M = vd2Var.P6 + bm.M((vd2Var.E6 || vd2Var.J) ? 1.0f : 7.0f);
        }
        if (ce2Var.x0) {
            M = (int) (M + ce2Var.h0);
        }
        int i3 = M;
        float f = 2.0f;
        float M2 = (vd2Var.g7 - bm.M(2.0f)) + ce2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            eq0 eq0Var = (eq0) arrayList2.get(i4);
            float f3 = f;
            float f4 = eq0Var.d + eq0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, M2, vd2Var.getMeasuredWidth(), f2 + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            eq0 eq0Var2 = (eq0) arrayList2.get(i5);
            float M3 = ((eq0Var2.d + vd2Var.g7) - bm.M(f5)) + ce2Var.j0;
            eq0Var2.b();
            if (eq0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (eq0Var2.c * f6) + i3;
                float f8 = ((eq0Var2.e * f6) + f7) - f7;
                float M4 = bm.M(3.66f);
                float f9 = f8 - M4;
                int round = Math.round(f9 / bm.M(8.66f));
                float f10 = f9 / round;
                vd2Var.x();
                float M5 = bm.M(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, M3, f12 + M4, eq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, vd2Var.b2("paintChatActionBackground"));
                    if (vd2Var.h2()) {
                        canvas2.drawRoundRect(rectF2, M5, M5, nwb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (eq0Var2.c * f13) + i3;
                rectF2.set(f14, M3, (eq0Var2.e * f13) + f14, eq0Var2.f + M3);
                vd2Var.x();
                boolean O0 = vd2Var.O0(eq0Var2.i);
                qr0 qr0Var = eq0Var2.j;
                if (qr0Var != null && vd2Var.S5 != null) {
                    byte b = qr0Var.a;
                    if (b == 2) {
                        O0 |= xi7.s1(i2).H2(vd2Var.S5.f1(), pa7.B0(vd2Var.S5.k), true);
                    } else if (b == 1) {
                        z = false;
                        O0 |= xi7.s1(i2).H2(vd2Var.S5.f1(), pa7.B0(vd2Var.S5.k), false);
                        rectF = rectF2;
                        if (!eq0Var2.a(canvas2, rectF, O0, (vd2Var.T1 || !vd2Var.U1) ? z : true, vd2Var.t2(), vd2Var.fc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!eq0Var2.a(canvas2, rectF, O0, (vd2Var.T1 || !vd2Var.U1) ? z : true, vd2Var.t2(), vd2Var.fc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            vd2Var.q2();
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
    public final void c(pa7 pa7Var, qd qdVar, int i, boolean z) {
        HashMap hashMap;
        or0[][] or0VarArr;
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
        eq0 eq0Var;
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
        dtb dtbVar;
        String str;
        int i9 = qdVar.b;
        vd2 vd2Var = this.a;
        ArrayList arrayList2 = vd2Var.K5;
        int i10 = vd2Var.c6;
        or0[][] or0VarArr2 = (or0[][]) qdVar.c;
        int length = or0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + bm.M(1.0f) + (bm.M(48.0f) * length);
        vd2Var.w0 = M;
        vd2Var.L6 = M;
        int M2 = vd2Var.d7 - bm.M(vd2Var.E6 ? 0.0f : 9.0f);
        vd2Var.M5 = M2;
        if (pa7Var.x0 > M2) {
            int i13 = -bm.M((vd2Var.Z6 ? 71 : z ? 52 : 0) + 10);
            vd2Var.M5 = Math.max(vd2Var.d7, Math.min(pa7Var.x0, bm.R1() ? bm.R0() + i13 : k10.A(5.0f, Math.min(vd2Var.getParentWidth(), bm.q.y), i13)));
        }
        if (vd2Var.t2()) {
            vd2Var.M5 = bm.M(2.0f) + (vd2Var.E6 ? vd2Var.d7 - bm.M(8.0f) : vd2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = pa7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = pa7Var.F0;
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
            int length2 = or0VarArr2[i14].length;
            if (length2 == 0) {
                or0VarArr = or0VarArr2;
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
                or0VarArr = or0VarArr2;
                int E = js8.E(2.0f, vd2Var.M5 - (bm.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    or0 or0Var = or0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    eq0 eq0Var2 = new eq0(new fd2(vd2Var, (byte) 0));
                    eq0Var2.k = or0Var;
                    if (or0Var instanceof pr0) {
                        eq0Var2.i = ((pr0) or0Var).a;
                    } else if (or0Var instanceof qr0) {
                        eq0Var2.j = (qr0) or0Var;
                        pa7 pa7Var2 = vd2Var.S5;
                        if (pa7Var2 != null) {
                            i6 = i17;
                            if (we2.z(i10, 24, pa7.B0(pa7Var2.k)) && !we2.z(i10, 5, pa7.B0(vd2Var.S5.k)) && ((b = eq0Var2.j.a) == 2 || b == 3)) {
                                eq0Var2.m = true;
                            }
                            b2 = or0Var.b();
                            int c = or0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                qm qmVar = new qm(0, i10, b2);
                                eq0Var2.u = qmVar;
                                qmVar.a(new gd2(vd2Var, (byte) 0));
                                eq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = vd2Var.getResources().getDrawable(c);
                                eq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = eq0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(op9.a(keyboardInlineButton)) : "";
                            String m2 = bh4.m(i14, i18, "_");
                            eq0Var = hashMap == null ? (eq0) hashMap.get(m2) : (eq0) hashMap8.get(f);
                            if (eq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, eq0Var2);
                            hashMap9.put(m2, eq0Var2);
                            eq0Var2.c = (i18 * (bm.M(5.0f) + E)) / vd2Var.M5;
                            int i22 = i16;
                            eq0Var2.d = op9.w(2.5f, bm.M(48.0f) * i14, i22);
                            eq0Var2.e = E / vd2Var.M5;
                            eq0Var2.f = bm.M(44.0f);
                            if (i18 == 0) {
                                eq0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                eq0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                eq0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                eq0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) vd2Var.b2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (rpb.c(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (pa7.o1(pa7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = or0Var.d();
                            } else {
                                i8 = E;
                                charSequence = kh6.M0(2131747048, null);
                            }
                            if ((or0Var instanceof qr0) || ((qr0) or0Var).a != 4) {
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
                            if (rpb.c(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (pa7.o1(pa7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = y7b.T0(charSequence2);
                                }
                            }
                            if (rpb.c(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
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
                            m = dy3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (eq0Var == null && (dtbVar = eq0Var.h) != null && TextUtils.equals(dtbVar.i(), m)) {
                                eq0Var2.h = eq0Var.h;
                            } else {
                                eq0Var2.h = new dtb(m, textPaint);
                            }
                            arrayList3.add(eq0Var2);
                            if (i18 != i7) {
                                float f2 = eq0Var2.c;
                                float f3 = vd2Var.M5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (eq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (pa7Var.q3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    eq0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = or0Var.b();
                    int c2 = or0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = eq0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String m22 = bh4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (eq0Var == null) {
                    }
                    hashMap7.put(f, eq0Var2);
                    hashMap9.put(m22, eq0Var2);
                    eq0Var2.c = (i18 * (bm.M(5.0f) + E)) / vd2Var.M5;
                    int i222 = i16;
                    eq0Var2.d = op9.w(2.5f, bm.M(48.0f) * i14, i222);
                    eq0Var2.e = E / vd2Var.M5;
                    eq0Var2.f = bm.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) vd2Var.b2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (rpb.c(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = or0Var.d();
                    if (or0Var instanceof qr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (rpb.c(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (rpb.c(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = dy3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (eq0Var == null) {
                    }
                    eq0Var2.h = new dtb(m, textPaint2);
                    arrayList32.add(eq0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(eq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (pa7Var.q3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        eq0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    eq0 eq0Var3 = new eq0(new fd2(vd2Var, b3));
                    eq0Var3.b = true;
                    eq0Var3.d = bm.M(49.0f) + op9.w(2.5f, bm.M(48.0f) * i14, i5);
                    eq0Var3.f = bm.M(2.0f);
                    eq0Var3.e = (vd2Var.M5 - bm.M(2.0f)) / vd2Var.M5;
                    arrayList.add(eq0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            or0VarArr2 = or0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (vd2Var.t2()) {
            return;
        }
        vd2Var.M5 = i15;
    }
}
