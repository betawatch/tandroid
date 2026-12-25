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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nf2 {
    public final dg2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public nf2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        dg2 dg2Var = this.a;
        ArrayList arrayList = dg2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int S1 = (int) dg2Var.S1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = dg2Var.getWidthForButtons();
                if (dg2Var.W5.a4()) {
                    M = (dg2Var.getMeasuredWidth() - widthForButtons) - cn.M(10.0f);
                } else if (dg2Var.B2()) {
                    M = dg2Var.getCompactLeft();
                } else {
                    M = dg2Var.V6 + cn.M(dg2Var.I6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ur0 ur0Var = (ur0) arrayList.get(i2);
                    int M2 = (ur0Var.d + dg2Var.m7) - cn.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (ur0Var.c * f2) + M;
                    if (f >= f3 && f <= (ur0Var.e * f2) + f3 && S1 >= M2 && S1 <= ur0Var.f + M2) {
                        dg2Var.T5 = i2;
                        dg2Var.y2();
                        if (ur0Var.s == null) {
                            k3a W = d7c.W(d7c.u0(d7c.Yc, dg2Var.pc), 6, 6);
                            ur0Var.s = W;
                            W.setCallback(dg2Var);
                            k3a k3aVar = ur0Var.s;
                            int i3 = ((int) (ur0Var.c * f2)) + M;
                            k3aVar.setBounds(i3, M2, ((int) (ur0Var.e * f2)) + i3, ur0Var.f + M2);
                        }
                        ur0Var.s.setHotspot(f, S1);
                        ur0Var.s.setState(dg2Var.Q2);
                        ur0Var.c(!ur0Var.m);
                        dg2Var.postDelayed(new cf(this, dg2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (dg2Var.T5 != -1) {
                    dg2Var.playSoundEffect(0);
                    ur0 ur0Var2 = (ur0) arrayList.get(dg2Var.T5);
                    k3a k3aVar2 = ur0Var2.s;
                    if (k3aVar2 != null) {
                        k3aVar2.setState(StateSet.NOTHING);
                    }
                    ur0Var2.c(false);
                    if (dg2Var.W5.r1) {
                        Toast.makeText(dg2Var.getContext(), uo6.M0(2131748169, null), 1).show();
                    } else {
                        wf2 wf2Var = dg2Var.rb;
                        if (wf2Var != null && !ur0Var2.m) {
                            gt0 gt0Var = ur0Var2.j;
                            if (gt0Var != null) {
                                wf2Var.t1(dg2Var, gt0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = ur0Var2.i;
                                if (keyboardInlineButton != null) {
                                    wf2Var.H0(dg2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    dg2Var.T5 = -1;
                    dg2Var.y2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = dg2Var.T5) != -1) {
                ur0 ur0Var3 = (ur0) arrayList.get(i);
                k3a k3aVar3 = ur0Var3.s;
                if (k3aVar3 != null) {
                    k3aVar3.setState(StateSet.NOTHING);
                }
                ur0Var3.c(false);
                dg2Var.T5 = -1;
                dg2Var.y2();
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
        dg2 dg2Var = this.a;
        int i2 = dg2Var.g6;
        kg2 kg2Var = dg2Var.Hb;
        RectF rectF2 = dg2Var.i4;
        int widthForButtons = dg2Var.getWidthForButtons();
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var != null && qh7Var.a4()) {
            M = (dg2Var.getMeasuredWidth() - widthForButtons) - cn.M(10.0f);
        } else if (dg2Var.B2()) {
            M = dg2Var.getCompactLeft();
        } else {
            M = dg2Var.V6 + cn.M((dg2Var.I6 || dg2Var.M) ? 1.0f : 7.0f);
        }
        if (kg2Var.x0) {
            M = (int) (M + kg2Var.h0);
        }
        int i3 = M;
        float M2 = (dg2Var.m7 - cn.M(2.0f)) + kg2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ur0 ur0Var = (ur0) arrayList.get(i4);
            float f2 = ur0Var.d + ur0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, dg2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            ur0 ur0Var2 = (ur0) arrayList.get(i5);
            float M3 = ((ur0Var2.d + dg2Var.m7) - cn.M(2.0f)) + kg2Var.j0;
            ur0Var2.b();
            if (ur0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (ur0Var2.c * f3) + i3;
                float f5 = ((ur0Var2.e * f3) + f4) - f4;
                float M4 = cn.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / cn.M(8.66f));
                float f7 = f6 / round;
                dg2Var.P3();
                float M5 = cn.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, ur0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, dg2Var.d2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (ur0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (ur0Var2.e * f9) + f10, ur0Var2.f + M3);
                dg2Var.P3();
                boolean Q0 = dg2Var.Q0(ur0Var2.i);
                gt0 gt0Var = ur0Var2.j;
                if (gt0Var != null && dg2Var.W5 != null) {
                    byte b = gt0Var.a;
                    if (b == 2) {
                        Q0 |= cq7.w1(i2).L2(dg2Var.W5.i1(), qh7.E0(dg2Var.W5.k), true);
                    } else if (b == 1) {
                        z = false;
                        Q0 |= cq7.w1(i2).L2(dg2Var.W5.i1(), qh7.E0(dg2Var.W5.k), false);
                        rectF = rectF2;
                        if (!ur0Var2.a(canvas2, rectF, Q0, (dg2Var.X1 || !dg2Var.Y1) ? z : true, dg2Var.B2(), dg2Var.pc, dg2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!ur0Var2.a(canvas2, rectF, Q0, (dg2Var.X1 || !dg2Var.Y1) ? z : true, dg2Var.B2(), dg2Var.pc, dg2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            dg2Var.y2();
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
    public final void c(qh7 qh7Var, re reVar, int i, boolean z) {
        HashMap hashMap;
        et0[][] et0VarArr;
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
        ur0 ur0Var;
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
        t3c t3cVar;
        String str;
        int i9 = reVar.b;
        dg2 dg2Var = this.a;
        ArrayList arrayList2 = dg2Var.O5;
        int i10 = dg2Var.g6;
        et0[][] et0VarArr2 = (et0[][]) reVar.c;
        int length = et0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + cn.M(1.0f) + (cn.M(48.0f) * length);
        dg2Var.A0 = M;
        dg2Var.R6 = M;
        if (dg2Var.B2()) {
            int M2 = cn.M(4.0f) + dg2Var.A0;
            dg2Var.A0 = M2;
            dg2Var.R6 = M2;
        }
        int M3 = dg2Var.j7 - cn.M(dg2Var.I6 ? 0.0f : 9.0f);
        dg2Var.Q5 = M3;
        if (qh7Var.x0 > M3) {
            int i13 = -cn.M((dg2Var.f7 ? 71 : z ? 52 : 0) + 10);
            dg2Var.Q5 = Math.max(dg2Var.j7, Math.min(qh7Var.x0, cn.S1() ? cn.S0() + i13 : bs1.h(5.0f, Math.min(dg2Var.getParentWidth(), cn.q.y), i13)));
        }
        if (dg2Var.B2()) {
            dg2Var.Q5 = cn.M(2.0f) + (dg2Var.I6 ? dg2Var.j7 - cn.M(8.0f) : dg2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = qh7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = qh7Var.F0;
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
            int length2 = et0VarArr2[i14].length;
            if (length2 == 0) {
                et0VarArr = et0VarArr2;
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
                et0VarArr = et0VarArr2;
                int E = k09.E(2.0f, dg2Var.Q5 - (cn.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    et0 et0Var = et0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    ur0 ur0Var2 = new ur0(new lf2(dg2Var, (byte) 0));
                    ur0Var2.k = et0Var;
                    if (et0Var instanceof ft0) {
                        ur0Var2.i = ((ft0) et0Var).a;
                    } else if (et0Var instanceof gt0) {
                        ur0Var2.j = (gt0) et0Var;
                        qh7 qh7Var2 = dg2Var.W5;
                        if (qh7Var2 != null) {
                            i6 = i17;
                            if (fh2.z(i10, 24, qh7.E0(qh7Var2.k)) && !fh2.z(i10, 5, qh7.E0(dg2Var.W5.k)) && ((b = ur0Var2.j.a) == 2 || b == 3)) {
                                ur0Var2.m = true;
                            }
                            b2 = et0Var.b();
                            int c = et0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                rn rnVar = new rn(0, i10, b2);
                                ur0Var2.u = rnVar;
                                rnVar.a(new mf2(dg2Var, (byte) 0));
                                ur0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = dg2Var.getResources().getDrawable(c);
                                ur0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = ur0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(bxb.b(keyboardInlineButton)) : "";
                            String o = pl4.o(i14, i18, "_");
                            ur0Var = hashMap == null ? (ur0) hashMap.get(o) : (ur0) hashMap8.get(f);
                            if (ur0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, ur0Var2);
                            hashMap9.put(o, ur0Var2);
                            ur0Var2.c = (i18 * (cn.M(5.0f) + E)) / dg2Var.Q5;
                            int i22 = i16;
                            ur0Var2.d = hd9.v(2.5f, cn.M(48.0f) * i14, i22);
                            ur0Var2.e = E / dg2Var.Q5;
                            ur0Var2.f = cn.M(44.0f);
                            if (i18 == 0) {
                                ur0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                ur0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                ur0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                ur0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) dg2Var.g2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (i0c.c(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (qh7.r1(qh7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = et0Var.d();
                            } else {
                                i8 = E;
                                charSequence = uo6.M0(2131746947, null);
                            }
                            if ((et0Var instanceof gt0) || ((gt0) et0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                nr2 nr2Var = new nr2(R.drawable.msg_inputarrow, 0);
                                nr2Var.L = 0.8f;
                                nr2Var.M = 0.8f;
                                nr2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(nr2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (i0c.c(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (qh7.r1(qh7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = eib.b1(charSequence2);
                                }
                            }
                            if (i0c.c(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                nr2 nr2Var2 = new nr2(R.drawable.menu_copy_s, 0);
                                nr2Var2.L = 0.9f;
                                nr2Var2.M = 0.9f;
                                append2.setSpan(nr2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = s24.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (ur0Var == null && (t3cVar = ur0Var.h) != null && TextUtils.equals(t3cVar.i(), m)) {
                                ur0Var2.h = ur0Var.h;
                            } else {
                                ur0Var2.h = new t3c(m, textPaint);
                            }
                            arrayList3.add(ur0Var2);
                            if (i18 != i7) {
                                float f2 = ur0Var2.c;
                                float f3 = dg2Var.Q5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (ur0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (qh7Var.B3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    ur0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = et0Var.b();
                    int c2 = et0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = ur0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String o2 = pl4.o(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (ur0Var == null) {
                    }
                    hashMap7.put(f, ur0Var2);
                    hashMap9.put(o2, ur0Var2);
                    ur0Var2.c = (i18 * (cn.M(5.0f) + E)) / dg2Var.Q5;
                    int i222 = i16;
                    ur0Var2.d = hd9.v(2.5f, cn.M(48.0f) * i14, i222);
                    ur0Var2.e = E / dg2Var.Q5;
                    ur0Var2.f = cn.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) dg2Var.g2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (i0c.c(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = et0Var.d();
                    if (et0Var instanceof gt0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (i0c.c(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (i0c.c(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = s24.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (ur0Var == null) {
                    }
                    ur0Var2.h = new t3c(m, textPaint2);
                    arrayList32.add(ur0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(ur0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (qh7Var.B3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        ur0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    ur0 ur0Var3 = new ur0(new lf2(dg2Var, b3));
                    ur0Var3.b = true;
                    ur0Var3.d = cn.M(49.0f) + hd9.v(2.5f, cn.M(48.0f) * i14, i5);
                    ur0Var3.f = cn.M(2.0f);
                    ur0Var3.e = (dg2Var.Q5 - cn.M(2.0f)) / dg2Var.Q5;
                    arrayList.add(ur0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            et0VarArr2 = et0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (dg2Var.B2()) {
            return;
        }
        dg2Var.Q5 = i15;
    }
}
