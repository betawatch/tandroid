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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class of2 {
    public final eg2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public of2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        eg2 eg2Var = this.a;
        ArrayList arrayList = eg2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int S1 = (int) eg2Var.S1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = eg2Var.getWidthForButtons();
                if (eg2Var.W5.a4()) {
                    M = (eg2Var.getMeasuredWidth() - widthForButtons) - cn.M(10.0f);
                } else if (eg2Var.B2()) {
                    M = eg2Var.getCompactLeft();
                } else {
                    M = eg2Var.V6 + cn.M(eg2Var.I6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vr0 vr0Var = (vr0) arrayList.get(i2);
                    int M2 = (vr0Var.d + eg2Var.m7) - cn.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (vr0Var.c * f2) + M;
                    if (f >= f3 && f <= (vr0Var.e * f2) + f3 && S1 >= M2 && S1 <= vr0Var.f + M2) {
                        eg2Var.T5 = i2;
                        eg2Var.y2();
                        if (vr0Var.s == null) {
                            l4a W = l8c.W(l8c.u0(l8c.Yc, eg2Var.pc), 6, 6);
                            vr0Var.s = W;
                            W.setCallback(eg2Var);
                            l4a l4aVar = vr0Var.s;
                            int i3 = ((int) (vr0Var.c * f2)) + M;
                            l4aVar.setBounds(i3, M2, ((int) (vr0Var.e * f2)) + i3, vr0Var.f + M2);
                        }
                        vr0Var.s.setHotspot(f, S1);
                        vr0Var.s.setState(eg2Var.Q2);
                        vr0Var.c(!vr0Var.m);
                        eg2Var.postDelayed(new cf(this, eg2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (eg2Var.T5 != -1) {
                    eg2Var.playSoundEffect(0);
                    vr0 vr0Var2 = (vr0) arrayList.get(eg2Var.T5);
                    l4a l4aVar2 = vr0Var2.s;
                    if (l4aVar2 != null) {
                        l4aVar2.setState(StateSet.NOTHING);
                    }
                    vr0Var2.c(false);
                    if (eg2Var.W5.r1) {
                        Toast.makeText(eg2Var.getContext(), xo6.M0(2131748166, null), 1).show();
                    } else {
                        xf2 xf2Var = eg2Var.rb;
                        if (xf2Var != null && !vr0Var2.m) {
                            ht0 ht0Var = vr0Var2.j;
                            if (ht0Var != null) {
                                xf2Var.u1(eg2Var, ht0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = vr0Var2.i;
                                if (keyboardInlineButton != null) {
                                    xf2Var.I0(eg2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    eg2Var.T5 = -1;
                    eg2Var.y2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = eg2Var.T5) != -1) {
                vr0 vr0Var3 = (vr0) arrayList.get(i);
                l4a l4aVar3 = vr0Var3.s;
                if (l4aVar3 != null) {
                    l4aVar3.setState(StateSet.NOTHING);
                }
                vr0Var3.c(false);
                eg2Var.T5 = -1;
                eg2Var.y2();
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
        eg2 eg2Var = this.a;
        int i2 = eg2Var.g6;
        lg2 lg2Var = eg2Var.Hb;
        RectF rectF2 = eg2Var.i4;
        int widthForButtons = eg2Var.getWidthForButtons();
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var != null && fi7Var.a4()) {
            M = (eg2Var.getMeasuredWidth() - widthForButtons) - cn.M(10.0f);
        } else if (eg2Var.B2()) {
            M = eg2Var.getCompactLeft();
        } else {
            M = eg2Var.V6 + cn.M((eg2Var.I6 || eg2Var.M) ? 1.0f : 7.0f);
        }
        if (lg2Var.x0) {
            M = (int) (M + lg2Var.h0);
        }
        int i3 = M;
        float M2 = (eg2Var.m7 - cn.M(2.0f)) + lg2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vr0 vr0Var = (vr0) arrayList.get(i4);
            float f2 = vr0Var.d + vr0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, eg2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            vr0 vr0Var2 = (vr0) arrayList.get(i5);
            float M3 = ((vr0Var2.d + eg2Var.m7) - cn.M(2.0f)) + lg2Var.j0;
            vr0Var2.b();
            if (vr0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (vr0Var2.c * f3) + i3;
                float f5 = ((vr0Var2.e * f3) + f4) - f4;
                float M4 = cn.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / cn.M(8.66f));
                float f7 = f6 / round;
                eg2Var.P3();
                float M5 = cn.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, vr0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, eg2Var.d2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (vr0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (vr0Var2.e * f9) + f10, vr0Var2.f + M3);
                eg2Var.P3();
                boolean Q0 = eg2Var.Q0(vr0Var2.i);
                ht0 ht0Var = vr0Var2.j;
                if (ht0Var != null && eg2Var.W5 != null) {
                    byte b = ht0Var.a;
                    if (b == 2) {
                        Q0 |= pq7.v1(i2).K2(eg2Var.W5.i1(), fi7.E0(eg2Var.W5.k), true);
                    } else if (b == 1) {
                        z = false;
                        Q0 |= pq7.v1(i2).K2(eg2Var.W5.i1(), fi7.E0(eg2Var.W5.k), false);
                        rectF = rectF2;
                        if (!vr0Var2.a(canvas2, rectF, Q0, (eg2Var.X1 || !eg2Var.Y1) ? z : true, eg2Var.B2(), eg2Var.pc, eg2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!vr0Var2.a(canvas2, rectF, Q0, (eg2Var.X1 || !eg2Var.Y1) ? z : true, eg2Var.B2(), eg2Var.pc, eg2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            eg2Var.y2();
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
    public final void c(fi7 fi7Var, re reVar, int i, boolean z) {
        HashMap hashMap;
        ft0[][] ft0VarArr;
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
        vr0 vr0Var;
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
        z4c z4cVar;
        String str;
        int i9 = reVar.b;
        eg2 eg2Var = this.a;
        ArrayList arrayList2 = eg2Var.O5;
        int i10 = eg2Var.g6;
        ft0[][] ft0VarArr2 = (ft0[][]) reVar.c;
        int length = ft0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + cn.M(1.0f) + (cn.M(48.0f) * length);
        eg2Var.A0 = M;
        eg2Var.R6 = M;
        if (eg2Var.B2()) {
            int M2 = cn.M(4.0f) + eg2Var.A0;
            eg2Var.A0 = M2;
            eg2Var.R6 = M2;
        }
        int M3 = eg2Var.j7 - cn.M(eg2Var.I6 ? 0.0f : 9.0f);
        eg2Var.Q5 = M3;
        if (fi7Var.x0 > M3) {
            int i13 = -cn.M((eg2Var.f7 ? 71 : z ? 52 : 0) + 10);
            eg2Var.Q5 = Math.max(eg2Var.j7, Math.min(fi7Var.x0, cn.S1() ? cn.S0() + i13 : ds1.h(5.0f, Math.min(eg2Var.getParentWidth(), cn.q.y), i13)));
        }
        if (eg2Var.B2()) {
            eg2Var.Q5 = cn.M(2.0f) + (eg2Var.I6 ? eg2Var.j7 - cn.M(8.0f) : eg2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = fi7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = fi7Var.F0;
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
            int length2 = ft0VarArr2[i14].length;
            if (length2 == 0) {
                ft0VarArr = ft0VarArr2;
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
                ft0VarArr = ft0VarArr2;
                int E = j19.E(2.0f, eg2Var.Q5 - (cn.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    ft0 ft0Var = ft0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    vr0 vr0Var2 = new vr0(new mf2(eg2Var, (byte) 0));
                    vr0Var2.k = ft0Var;
                    if (ft0Var instanceof gt0) {
                        vr0Var2.i = ((gt0) ft0Var).a;
                    } else if (ft0Var instanceof ht0) {
                        vr0Var2.j = (ht0) ft0Var;
                        fi7 fi7Var2 = eg2Var.W5;
                        if (fi7Var2 != null) {
                            i6 = i17;
                            if (hh2.z(i10, 24, fi7.E0(fi7Var2.k)) && !hh2.z(i10, 5, fi7.E0(eg2Var.W5.k)) && ((b = vr0Var2.j.a) == 2 || b == 3)) {
                                vr0Var2.m = true;
                            }
                            b2 = ft0Var.b();
                            int c = ft0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                rn rnVar = new rn(0, i10, b2);
                                vr0Var2.u = rnVar;
                                rnVar.a(new nf2(eg2Var, (byte) 0));
                                vr0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = eg2Var.getResources().getDrawable(c);
                                vr0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = vr0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(xyb.b(keyboardInlineButton)) : "";
                            String o = rl4.o(i14, i18, "_");
                            vr0Var = hashMap == null ? (vr0) hashMap.get(o) : (vr0) hashMap8.get(f);
                            if (vr0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, vr0Var2);
                            hashMap9.put(o, vr0Var2);
                            vr0Var2.c = (i18 * (cn.M(5.0f) + E)) / eg2Var.Q5;
                            int i22 = i16;
                            vr0Var2.d = dg9.w(2.5f, cn.M(48.0f) * i14, i22);
                            vr0Var2.e = E / eg2Var.Q5;
                            vr0Var2.f = cn.M(44.0f);
                            if (i18 == 0) {
                                vr0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                vr0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                vr0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                vr0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) eg2Var.g2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (p1c.c(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (fi7.r1(fi7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = ft0Var.d();
                            } else {
                                i8 = E;
                                charSequence = xo6.M0(2131746944, null);
                            }
                            if ((ft0Var instanceof ht0) || ((ht0) ft0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                pr2 pr2Var = new pr2(R.drawable.msg_inputarrow, 0);
                                pr2Var.L = 0.8f;
                                pr2Var.M = 0.8f;
                                pr2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(pr2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (p1c.c(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (fi7.r1(fi7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = djb.b1(charSequence2);
                                }
                            }
                            if (p1c.c(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                pr2 pr2Var2 = new pr2(R.drawable.menu_copy_s, 0);
                                pr2Var2.L = 0.9f;
                                pr2Var2.M = 0.9f;
                                append2.setSpan(pr2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = u24.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (vr0Var == null && (z4cVar = vr0Var.h) != null && TextUtils.equals(z4cVar.i(), m)) {
                                vr0Var2.h = vr0Var.h;
                            } else {
                                vr0Var2.h = new z4c(m, textPaint);
                            }
                            arrayList3.add(vr0Var2);
                            if (i18 != i7) {
                                float f2 = vr0Var2.c;
                                float f3 = eg2Var.Q5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (vr0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (fi7Var.B3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    vr0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = ft0Var.b();
                    int c2 = ft0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = vr0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String o2 = rl4.o(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (vr0Var == null) {
                    }
                    hashMap7.put(f, vr0Var2);
                    hashMap9.put(o2, vr0Var2);
                    vr0Var2.c = (i18 * (cn.M(5.0f) + E)) / eg2Var.Q5;
                    int i222 = i16;
                    vr0Var2.d = dg9.w(2.5f, cn.M(48.0f) * i14, i222);
                    vr0Var2.e = E / eg2Var.Q5;
                    vr0Var2.f = cn.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) eg2Var.g2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (p1c.c(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = ft0Var.d();
                    if (ft0Var instanceof ht0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (p1c.c(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (p1c.c(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = u24.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (vr0Var == null) {
                    }
                    vr0Var2.h = new z4c(m, textPaint2);
                    arrayList32.add(vr0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(vr0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (fi7Var.B3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        vr0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    vr0 vr0Var3 = new vr0(new mf2(eg2Var, b3));
                    vr0Var3.b = true;
                    vr0Var3.d = cn.M(49.0f) + dg9.w(2.5f, cn.M(48.0f) * i14, i5);
                    vr0Var3.f = cn.M(2.0f);
                    vr0Var3.e = (eg2Var.Q5 - cn.M(2.0f)) / eg2Var.Q5;
                    arrayList.add(vr0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            ft0VarArr2 = ft0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (eg2Var.B2()) {
            return;
        }
        eg2Var.Q5 = i15;
    }
}
