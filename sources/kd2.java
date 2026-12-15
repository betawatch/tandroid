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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kd2 {
    public final yd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public kd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        yd2 yd2Var = this.a;
        ArrayList arrayList = yd2Var.L5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int O1 = (int) yd2Var.O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = yd2Var.getWidthForButtons();
                if (yd2Var.T5.Q3()) {
                    M = (yd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
                } else if (yd2Var.u2()) {
                    M = yd2Var.getCompactLeft();
                } else {
                    M = yd2Var.S6 + bm.M(yd2Var.F6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fq0 fq0Var = (fq0) arrayList.get(i2);
                    int M2 = (fq0Var.d + yd2Var.j7) - bm.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (fq0Var.c * f2) + M;
                    if (f >= f3 && f <= (fq0Var.e * f2) + f3 && O1 >= M2 && O1 <= fq0Var.f + M2) {
                        yd2Var.Q5 = i2;
                        yd2Var.r2();
                        if (fq0Var.s == null) {
                            tv9 V = vxb.V(vxb.u0(vxb.Yc, yd2Var.ic), 6, 6);
                            fq0Var.s = V;
                            V.setCallback(yd2Var);
                            tv9 tv9Var = fq0Var.s;
                            int i3 = ((int) (fq0Var.c * f2)) + M;
                            tv9Var.setBounds(i3, M2, ((int) (fq0Var.e * f2)) + i3, fq0Var.f + M2);
                        }
                        fq0Var.s.setHotspot(f, O1);
                        fq0Var.s.setState(yd2Var.N2);
                        fq0Var.c(!fq0Var.m);
                        yd2Var.postDelayed(new be(this, yd2Var.Q5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (yd2Var.Q5 != -1) {
                    yd2Var.playSoundEffect(0);
                    fq0 fq0Var2 = (fq0) arrayList.get(yd2Var.Q5);
                    tv9 tv9Var2 = fq0Var2.s;
                    if (tv9Var2 != null) {
                        tv9Var2.setState(StateSet.NOTHING);
                    }
                    fq0Var2.c(false);
                    if (yd2Var.T5.r1) {
                        Toast.makeText(yd2Var.getContext(), fi6.M0(2131748248, null), 1).show();
                    } else {
                        sd2 sd2Var = yd2Var.kb;
                        if (sd2Var != null && !fq0Var2.m) {
                            rr0 rr0Var = fq0Var2.j;
                            if (rr0Var != null) {
                                sd2Var.N1(yd2Var, rr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    sd2Var.Z0(yd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    yd2Var.Q5 = -1;
                    yd2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = yd2Var.Q5) != -1) {
                fq0 fq0Var3 = (fq0) arrayList.get(i);
                tv9 tv9Var3 = fq0Var3.s;
                if (tv9Var3 != null) {
                    tv9Var3.setState(StateSet.NOTHING);
                }
                fq0Var3.c(false);
                yd2Var.Q5 = -1;
                yd2Var.r2();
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
        xa7 xa7Var = yd2Var.T5;
        if (xa7Var != null && xa7Var.Q3()) {
            M = (yd2Var.getMeasuredWidth() - widthForButtons) - bm.M(10.0f);
        } else if (yd2Var.u2()) {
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
            fq0 fq0Var = (fq0) arrayList.get(i4);
            float f2 = fq0Var.d + fq0Var.f;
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
            fq0 fq0Var2 = (fq0) arrayList.get(i5);
            float M3 = ((fq0Var2.d + yd2Var.j7) - bm.M(2.0f)) + fe2Var.j0;
            fq0Var2.b();
            if (fq0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (fq0Var2.c * f3) + i3;
                float f5 = ((fq0Var2.e * f3) + f4) - f4;
                float M4 = bm.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / bm.M(8.66f));
                float f7 = f6 / round;
                yd2Var.D3();
                float M5 = bm.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, fq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, yd2Var.Z1(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (fq0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (fq0Var2.e * f9) + f10, fq0Var2.f + M3);
                yd2Var.D3();
                boolean O0 = yd2Var.O0(fq0Var2.i);
                rr0 rr0Var = fq0Var2.j;
                if (rr0Var != null && yd2Var.T5 != null) {
                    byte b = rr0Var.a;
                    if (b == 2) {
                        O0 |= ij7.s1(i2).H2(yd2Var.T5.f1(), xa7.B0(yd2Var.T5.k), true);
                    } else if (b == 1) {
                        z = false;
                        O0 |= ij7.s1(i2).H2(yd2Var.T5.f1(), xa7.B0(yd2Var.T5.k), false);
                        rectF = rectF2;
                        if (!fq0Var2.a(canvas2, rectF, O0, (yd2Var.U1 || !yd2Var.V1) ? z : true, yd2Var.u2(), yd2Var.ic, yd2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!fq0Var2.a(canvas2, rectF, O0, (yd2Var.U1 || !yd2Var.V1) ? z : true, yd2Var.u2(), yd2Var.ic, yd2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            yd2Var.r2();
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
    public final void c(xa7 xa7Var, qd qdVar, int i, boolean z) {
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
        mub mubVar;
        String str;
        int i9 = qdVar.b;
        yd2 yd2Var = this.a;
        ArrayList arrayList2 = yd2Var.L5;
        int i10 = yd2Var.d6;
        pr0[][] pr0VarArr2 = (pr0[][]) qdVar.c;
        int length = pr0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + bm.M(1.0f) + (bm.M(48.0f) * length);
        yd2Var.x0 = M;
        yd2Var.O6 = M;
        int M2 = yd2Var.g7 - bm.M(yd2Var.F6 ? 0.0f : 9.0f);
        yd2Var.N5 = M2;
        if (xa7Var.x0 > M2) {
            int i13 = -bm.M((yd2Var.c7 ? 71 : z ? 52 : 0) + 10);
            yd2Var.N5 = Math.max(yd2Var.g7, Math.min(xa7Var.x0, bm.R1() ? bm.R0() + i13 : ds1.k(5.0f, Math.min(yd2Var.getParentWidth(), bm.q.y), i13)));
        }
        if (yd2Var.u2()) {
            yd2Var.N5 = bm.M(2.0f) + (yd2Var.F6 ? yd2Var.g7 - bm.M(8.0f) : yd2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = xa7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = xa7Var.F0;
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
                int E = zs8.E(2.0f, yd2Var.N5 - (bm.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    pr0 pr0Var = pr0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    fq0 fq0Var2 = new fq0(new id2(yd2Var, (byte) 0));
                    fq0Var2.k = pr0Var;
                    if (pr0Var instanceof qr0) {
                        fq0Var2.i = ((qr0) pr0Var).a;
                    } else if (pr0Var instanceof rr0) {
                        fq0Var2.j = (rr0) pr0Var;
                        xa7 xa7Var2 = yd2Var.T5;
                        if (xa7Var2 != null) {
                            i6 = i17;
                            if (bf2.z(i10, 24, xa7.B0(xa7Var2.k)) && !bf2.z(i10, 5, xa7.B0(yd2Var.T5.k)) && ((b = fq0Var2.j.a) == 2 || b == 3)) {
                                fq0Var2.m = true;
                            }
                            b2 = pr0Var.b();
                            int c = pr0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                qm qmVar = new qm(0, i10, b2);
                                fq0Var2.u = qmVar;
                                qmVar.a(new jd2(yd2Var, (byte) 0));
                                fq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = yd2Var.getResources().getDrawable(c);
                                fq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(ms9.a(keyboardInlineButton)) : "";
                            String m2 = go4.m(i14, i18, "_");
                            fq0Var = hashMap == null ? (fq0) hashMap.get(m2) : (fq0) hashMap8.get(f);
                            if (fq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, fq0Var2);
                            hashMap9.put(m2, fq0Var2);
                            fq0Var2.c = (i18 * (bm.M(5.0f) + E)) / yd2Var.N5;
                            int i22 = i16;
                            fq0Var2.d = ms9.v(2.5f, bm.M(48.0f) * i14, i22);
                            fq0Var2.e = E / yd2Var.N5;
                            fq0Var2.f = bm.M(44.0f);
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
                            TextPaint textPaint = (TextPaint) yd2Var.c2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (yqb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (xa7.o1(xa7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = pr0Var.d();
                            } else {
                                i8 = E;
                                charSequence = fi6.M0(2131747024, null);
                            }
                            if ((pr0Var instanceof rr0) || ((rr0) pr0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                ip2 ip2Var = new ip2(R.drawable.msg_inputarrow, 0);
                                ip2Var.I = 0.8f;
                                ip2Var.J = 0.8f;
                                ip2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(ip2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (yqb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (xa7.o1(xa7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = g9b.U0(charSequence2);
                                }
                            }
                            if (yqb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                ip2 ip2Var2 = new ip2(R.drawable.menu_copy_s, 0);
                                ip2Var2.I = 0.9f;
                                ip2Var2.J = 0.9f;
                                append2.setSpan(ip2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = oy3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (fq0Var == null && (mubVar = fq0Var.h) != null && TextUtils.equals(mubVar.i(), m)) {
                                fq0Var2.h = fq0Var.h;
                            } else {
                                fq0Var2.h = new mub(m, textPaint);
                            }
                            arrayList3.add(fq0Var2);
                            if (i18 != i7) {
                                float f2 = fq0Var2.c;
                                float f3 = yd2Var.N5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (fq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) yqb.a(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (xa7Var.r3() && tL_inlineButtonTypeUrl != null) {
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
                    String m22 = go4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (fq0Var == null) {
                    }
                    hashMap7.put(f, fq0Var2);
                    hashMap9.put(m22, fq0Var2);
                    fq0Var2.c = (i18 * (bm.M(5.0f) + E)) / yd2Var.N5;
                    int i222 = i16;
                    fq0Var2.d = ms9.v(2.5f, bm.M(48.0f) * i14, i222);
                    fq0Var2.e = E / yd2Var.N5;
                    fq0Var2.f = bm.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) yd2Var.c2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (yqb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = pr0Var.d();
                    if (pr0Var instanceof rr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (yqb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (yqb.c(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = oy3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (fq0Var == null) {
                    }
                    fq0Var2.h = new mub(m, textPaint2);
                    arrayList32.add(fq0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) yqb.a(fq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (xa7Var.r3()) {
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
                    fq0 fq0Var3 = new fq0(new id2(yd2Var, b3));
                    fq0Var3.b = true;
                    fq0Var3.d = bm.M(49.0f) + ms9.v(2.5f, bm.M(48.0f) * i14, i5);
                    fq0Var3.f = bm.M(2.0f);
                    fq0Var3.e = (yd2Var.N5 - bm.M(2.0f)) / yd2Var.N5;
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
        if (yd2Var.u2()) {
            return;
        }
        yd2Var.N5 = i15;
    }
}
