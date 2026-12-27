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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ff2 {
    public final vf2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public ff2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        vf2 vf2Var = this.a;
        ArrayList arrayList = vf2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int T1 = (int) vf2Var.T1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = vf2Var.getWidthForButtons();
                if (vf2Var.W5.a4()) {
                    M = (vf2Var.getMeasuredWidth() - widthForButtons) - an.M(10.0f);
                } else if (vf2Var.C2()) {
                    M = vf2Var.getCompactLeft();
                } else {
                    M = vf2Var.V6 + an.M(vf2Var.I6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qr0 qr0Var = (qr0) arrayList.get(i2);
                    int M2 = (qr0Var.d + vf2Var.m7) - an.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (qr0Var.c * f2) + M;
                    if (f >= f3 && f <= (qr0Var.e * f2) + f3 && T1 >= M2 && T1 <= qr0Var.f + M2) {
                        vf2Var.T5 = i2;
                        vf2Var.z2();
                        if (qr0Var.s == null) {
                            f3a W = fqd.W(fqd.u0(fqd.Yc, vf2Var.pc), 6, 6);
                            qr0Var.s = W;
                            W.setCallback(vf2Var);
                            f3a f3aVar = qr0Var.s;
                            int i3 = ((int) (qr0Var.c * f2)) + M;
                            f3aVar.setBounds(i3, M2, ((int) (qr0Var.e * f2)) + i3, qr0Var.f + M2);
                        }
                        qr0Var.s.setHotspot(f, T1);
                        qr0Var.s.setState(vf2Var.Q2);
                        qr0Var.c(!qr0Var.m);
                        vf2Var.postDelayed(new bf(this, vf2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (vf2Var.T5 != -1) {
                    vf2Var.playSoundEffect(0);
                    qr0 qr0Var2 = (qr0) arrayList.get(vf2Var.T5);
                    f3a f3aVar2 = qr0Var2.s;
                    if (f3aVar2 != null) {
                        f3aVar2.setState(StateSet.NOTHING);
                    }
                    qr0Var2.c(false);
                    if (vf2Var.W5.r1) {
                        Toast.makeText(vf2Var.getContext(), oo6.M0(2131748169, null), 1).show();
                    } else {
                        of2 of2Var = vf2Var.rb;
                        if (of2Var != null && !qr0Var2.m) {
                            ct0 ct0Var = qr0Var2.j;
                            if (ct0Var != null) {
                                of2Var.x1(vf2Var, ct0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = qr0Var2.i;
                                if (keyboardInlineButton != null) {
                                    of2Var.H0(vf2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    vf2Var.T5 = -1;
                    vf2Var.z2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = vf2Var.T5) != -1) {
                qr0 qr0Var3 = (qr0) arrayList.get(i);
                f3a f3aVar3 = qr0Var3.s;
                if (f3aVar3 != null) {
                    f3aVar3.setState(StateSet.NOTHING);
                }
                qr0Var3.c(false);
                vf2Var.T5 = -1;
                vf2Var.z2();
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
        vf2 vf2Var = this.a;
        int i2 = vf2Var.g6;
        cg2 cg2Var = vf2Var.Hb;
        RectF rectF2 = vf2Var.i4;
        int widthForButtons = vf2Var.getWidthForButtons();
        hh7 hh7Var = vf2Var.W5;
        if (hh7Var != null && hh7Var.a4()) {
            M = (vf2Var.getMeasuredWidth() - widthForButtons) - an.M(10.0f);
        } else if (vf2Var.C2()) {
            M = vf2Var.getCompactLeft();
        } else {
            M = vf2Var.V6 + an.M((vf2Var.I6 || vf2Var.M) ? 1.0f : 7.0f);
        }
        if (cg2Var.x0) {
            M = (int) (M + cg2Var.h0);
        }
        int i3 = M;
        float M2 = (vf2Var.m7 - an.M(2.0f)) + cg2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            qr0 qr0Var = (qr0) arrayList.get(i4);
            float f2 = qr0Var.d + qr0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, vf2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            qr0 qr0Var2 = (qr0) arrayList.get(i5);
            float M3 = ((qr0Var2.d + vf2Var.m7) - an.M(2.0f)) + cg2Var.j0;
            qr0Var2.b();
            if (qr0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (qr0Var2.c * f3) + i3;
                float f5 = ((qr0Var2.e * f3) + f4) - f4;
                float M4 = an.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / an.M(8.66f));
                float f7 = f6 / round;
                vf2Var.Q3();
                float M5 = an.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, qr0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, vf2Var.e2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (qr0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (qr0Var2.e * f9) + f10, qr0Var2.f + M3);
                vf2Var.Q3();
                boolean Q0 = vf2Var.Q0(qr0Var2.i);
                ct0 ct0Var = qr0Var2.j;
                if (ct0Var != null && vf2Var.W5 != null) {
                    byte b = ct0Var.a;
                    if (b == 2) {
                        Q0 |= wp7.w1(i2).L2(vf2Var.W5.i1(), hh7.E0(vf2Var.W5.k), true);
                    } else if (b == 1) {
                        z = false;
                        Q0 |= wp7.w1(i2).L2(vf2Var.W5.i1(), hh7.E0(vf2Var.W5.k), false);
                        rectF = rectF2;
                        if (!qr0Var2.a(canvas2, rectF, Q0, (vf2Var.X1 || !vf2Var.Y1) ? z : true, vf2Var.C2(), vf2Var.pc, vf2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!qr0Var2.a(canvas2, rectF, Q0, (vf2Var.X1 || !vf2Var.Y1) ? z : true, vf2Var.C2(), vf2Var.pc, vf2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            vf2Var.z2();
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
    public final void c(hh7 hh7Var, re reVar, int i, boolean z) {
        HashMap hashMap;
        at0[][] at0VarArr;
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
        qr0 qr0Var;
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
        vmd vmdVar;
        String str;
        int i9 = reVar.b;
        vf2 vf2Var = this.a;
        ArrayList arrayList2 = vf2Var.O5;
        int i10 = vf2Var.g6;
        at0[][] at0VarArr2 = (at0[][]) reVar.c;
        int length = at0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + an.M(1.0f) + (an.M(48.0f) * length);
        vf2Var.A0 = M;
        vf2Var.R6 = M;
        if (vf2Var.C2()) {
            int M2 = an.M(4.0f) + vf2Var.A0;
            vf2Var.A0 = M2;
            vf2Var.R6 = M2;
        }
        int M3 = vf2Var.j7 - an.M(vf2Var.I6 ? 0.0f : 9.0f);
        vf2Var.Q5 = M3;
        if (hh7Var.x0 > M3) {
            int i13 = -an.M((vf2Var.f7 ? 71 : z ? 52 : 0) + 10);
            vf2Var.Q5 = Math.max(vf2Var.j7, Math.min(hh7Var.x0, an.S1() ? an.S0() + i13 : wr1.h(5.0f, Math.min(vf2Var.getParentWidth(), an.q.y), i13)));
        }
        if (vf2Var.C2()) {
            vf2Var.Q5 = an.M(2.0f) + (vf2Var.I6 ? vf2Var.j7 - an.M(8.0f) : vf2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = hh7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = hh7Var.F0;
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
            int length2 = at0VarArr2[i14].length;
            if (length2 == 0) {
                at0VarArr = at0VarArr2;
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
                at0VarArr = at0VarArr2;
                int E = g09.E(2.0f, vf2Var.Q5 - (an.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    at0 at0Var = at0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    qr0 qr0Var2 = new qr0(new df2(vf2Var, (byte) 0));
                    qr0Var2.k = at0Var;
                    if (at0Var instanceof bt0) {
                        qr0Var2.i = ((bt0) at0Var).a;
                    } else if (at0Var instanceof ct0) {
                        qr0Var2.j = (ct0) at0Var;
                        hh7 hh7Var2 = vf2Var.W5;
                        if (hh7Var2 != null) {
                            i6 = i17;
                            if (xg2.z(i10, 24, hh7.E0(hh7Var2.k)) && !xg2.z(i10, 5, hh7.E0(vf2Var.W5.k)) && ((b = qr0Var2.j.a) == 2 || b == 3)) {
                                qr0Var2.m = true;
                            }
                            b2 = at0Var.b();
                            int c = at0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                pn pnVar = new pn(0, i10, b2);
                                qr0Var2.u = pnVar;
                                pnVar.a(new ef2(vf2Var, (byte) 0));
                                qr0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = vf2Var.getResources().getDrawable(c);
                                qr0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = qr0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(uwb.b(keyboardInlineButton)) : "";
                            String o = jl4.o(i14, i18, "_");
                            qr0Var = hashMap == null ? (qr0) hashMap.get(o) : (qr0) hashMap8.get(f);
                            if (qr0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, qr0Var2);
                            hashMap9.put(o, qr0Var2);
                            qr0Var2.c = (i18 * (an.M(5.0f) + E)) / vf2Var.Q5;
                            int i22 = i16;
                            qr0Var2.d = dd9.v(2.5f, an.M(48.0f) * i14, i22);
                            qr0Var2.e = E / vf2Var.Q5;
                            qr0Var2.f = an.M(44.0f);
                            if (i18 == 0) {
                                qr0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                qr0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                qr0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                qr0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) vf2Var.h2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (wpc.c(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (hh7.r1(hh7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = at0Var.d();
                            } else {
                                i8 = E;
                                charSequence = oo6.M0(2131746947, null);
                            }
                            if ((at0Var instanceof ct0) || ((ct0) at0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                gr2 gr2Var = new gr2(R.drawable.msg_inputarrow, 0);
                                gr2Var.L = 0.8f;
                                gr2Var.M = 0.8f;
                                gr2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(gr2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (wpc.c(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (hh7.r1(hh7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = xhb.b1(charSequence2);
                                }
                            }
                            if (wpc.c(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                gr2 gr2Var2 = new gr2(R.drawable.menu_copy_s, 0);
                                gr2Var2.L = 0.9f;
                                gr2Var2.M = 0.9f;
                                append2.setSpan(gr2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = o24.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (qr0Var == null && (vmdVar = qr0Var.h) != null && TextUtils.equals(vmdVar.i(), m)) {
                                qr0Var2.h = qr0Var.h;
                            } else {
                                qr0Var2.h = new vmd(m, textPaint);
                            }
                            arrayList3.add(qr0Var2);
                            if (i18 != i7) {
                                float f2 = qr0Var2.c;
                                float f3 = vf2Var.Q5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (qr0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) wpc.a(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (hh7Var.B3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    qr0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = at0Var.b();
                    int c2 = at0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = qr0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String o2 = jl4.o(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (qr0Var == null) {
                    }
                    hashMap7.put(f, qr0Var2);
                    hashMap9.put(o2, qr0Var2);
                    qr0Var2.c = (i18 * (an.M(5.0f) + E)) / vf2Var.Q5;
                    int i222 = i16;
                    qr0Var2.d = dd9.v(2.5f, an.M(48.0f) * i14, i222);
                    qr0Var2.e = E / vf2Var.Q5;
                    qr0Var2.f = an.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) vf2Var.h2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (wpc.c(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = at0Var.d();
                    if (at0Var instanceof ct0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (wpc.c(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (wpc.c(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = o24.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (qr0Var == null) {
                    }
                    qr0Var2.h = new vmd(m, textPaint2);
                    arrayList32.add(qr0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) wpc.a(qr0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (hh7Var.B3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        qr0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    qr0 qr0Var3 = new qr0(new df2(vf2Var, b3));
                    qr0Var3.b = true;
                    qr0Var3.d = an.M(49.0f) + dd9.v(2.5f, an.M(48.0f) * i14, i5);
                    qr0Var3.f = an.M(2.0f);
                    qr0Var3.e = (vf2Var.Q5 - an.M(2.0f)) / vf2Var.Q5;
                    arrayList.add(qr0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            at0VarArr2 = at0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (vf2Var.C2()) {
            return;
        }
        vf2Var.Q5 = i15;
    }
}
