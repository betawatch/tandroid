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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ne2 {
    public final bf2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public ne2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        bf2 bf2Var = this.a;
        ArrayList arrayList = bf2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) bf2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = bf2Var.getWidthForButtons();
                if (bf2Var.W5.T3()) {
                    M = (bf2Var.getMeasuredWidth() - widthForButtons) - cm.M(10.0f);
                } else if (bf2Var.w2()) {
                    M = bf2Var.getCompactLeft();
                } else {
                    M = bf2Var.V6 + cm.M(bf2Var.I6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    vq0 vq0Var = (vq0) arrayList.get(i2);
                    int M2 = (vq0Var.d + bf2Var.m7) - cm.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (vq0Var.c * f2) + M;
                    if (f >= f3 && f <= (vq0Var.e * f2) + f3 && P1 >= M2 && P1 <= vq0Var.f + M2) {
                        bf2Var.T5 = i2;
                        bf2Var.t2();
                        if (vq0Var.s == null) {
                            w2a V = j6c.V(j6c.u0(j6c.Yc, bf2Var.pc), 6, 6);
                            vq0Var.s = V;
                            V.setCallback(bf2Var);
                            w2a w2aVar = vq0Var.s;
                            int i3 = ((int) (vq0Var.c * f2)) + M;
                            w2aVar.setBounds(i3, M2, ((int) (vq0Var.e * f2)) + i3, vq0Var.f + M2);
                        }
                        vq0Var.s.setHotspot(f, P1);
                        vq0Var.s.setState(bf2Var.Q2);
                        vq0Var.c(!vq0Var.m);
                        bf2Var.postDelayed(new ce(this, bf2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (bf2Var.T5 != -1) {
                    bf2Var.playSoundEffect(0);
                    vq0 vq0Var2 = (vq0) arrayList.get(bf2Var.T5);
                    w2a w2aVar2 = vq0Var2.s;
                    if (w2aVar2 != null) {
                        w2aVar2.setState(StateSet.NOTHING);
                    }
                    vq0Var2.c(false);
                    if (bf2Var.W5.r1) {
                        Toast.makeText(bf2Var.getContext(), on6.M0(2131748212, null), 1).show();
                    } else {
                        ve2 ve2Var = bf2Var.rb;
                        if (ve2Var != null && !vq0Var2.m) {
                            hs0 hs0Var = vq0Var2.j;
                            if (hs0Var != null) {
                                ve2Var.v1(bf2Var, hs0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = vq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    ve2Var.I0(bf2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    bf2Var.T5 = -1;
                    bf2Var.t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = bf2Var.T5) != -1) {
                vq0 vq0Var3 = (vq0) arrayList.get(i);
                w2a w2aVar3 = vq0Var3.s;
                if (w2aVar3 != null) {
                    w2aVar3.setState(StateSet.NOTHING);
                }
                vq0Var3.c(false);
                bf2Var.T5 = -1;
                bf2Var.t2();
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
        bf2 bf2Var = this.a;
        int i2 = bf2Var.g6;
        if2 if2Var = bf2Var.Hb;
        RectF rectF2 = bf2Var.i4;
        int widthForButtons = bf2Var.getWidthForButtons();
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var != null && ug7Var.T3()) {
            M = (bf2Var.getMeasuredWidth() - widthForButtons) - cm.M(10.0f);
        } else if (bf2Var.w2()) {
            M = bf2Var.getCompactLeft();
        } else {
            M = bf2Var.V6 + cm.M((bf2Var.I6 || bf2Var.M) ? 1.0f : 7.0f);
        }
        if (if2Var.x0) {
            M = (int) (M + if2Var.h0);
        }
        int i3 = M;
        float M2 = (bf2Var.m7 - cm.M(2.0f)) + if2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vq0 vq0Var = (vq0) arrayList.get(i4);
            float f2 = vq0Var.d + vq0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, bf2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            vq0 vq0Var2 = (vq0) arrayList.get(i5);
            float M3 = ((vq0Var2.d + bf2Var.m7) - cm.M(2.0f)) + if2Var.j0;
            vq0Var2.b();
            if (vq0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (vq0Var2.c * f3) + i3;
                float f5 = ((vq0Var2.e * f3) + f4) - f4;
                float M4 = cm.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / cm.M(8.66f));
                float f7 = f6 / round;
                bf2Var.G3();
                float M5 = cm.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, vq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, bf2Var.a2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (vq0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (vq0Var2.e * f9) + f10, vq0Var2.f + M3);
                bf2Var.G3();
                boolean O0 = bf2Var.O0(vq0Var2.i);
                hs0 hs0Var = vq0Var2.j;
                if (hs0Var != null && bf2Var.W5 != null) {
                    byte b = hs0Var.a;
                    if (b == 2) {
                        O0 |= ep7.s1(i2).H2(bf2Var.W5.f1(), ug7.B0(bf2Var.W5.k), true);
                    } else if (b == 1) {
                        z = false;
                        O0 |= ep7.s1(i2).H2(bf2Var.W5.f1(), ug7.B0(bf2Var.W5.k), false);
                        rectF = rectF2;
                        if (!vq0Var2.a(canvas2, rectF, O0, (bf2Var.X1 || !bf2Var.Y1) ? z : true, bf2Var.w2(), bf2Var.pc, bf2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!vq0Var2.a(canvas2, rectF, O0, (bf2Var.X1 || !bf2Var.Y1) ? z : true, bf2Var.w2(), bf2Var.pc, bf2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            bf2Var.t2();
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
    public final void c(ug7 ug7Var, rd rdVar, int i, boolean z) {
        HashMap hashMap;
        fs0[][] fs0VarArr;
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
        vq0 vq0Var;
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
        y2c y2cVar;
        String str;
        int i9 = rdVar.b;
        bf2 bf2Var = this.a;
        ArrayList arrayList2 = bf2Var.O5;
        int i10 = bf2Var.g6;
        fs0[][] fs0VarArr2 = (fs0[][]) rdVar.c;
        int length = fs0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + cm.M(1.0f) + (cm.M(48.0f) * length);
        bf2Var.A0 = M;
        bf2Var.R6 = M;
        int M2 = bf2Var.j7 - cm.M(bf2Var.I6 ? 0.0f : 9.0f);
        bf2Var.Q5 = M2;
        if (ug7Var.x0 > M2) {
            int i13 = -cm.M((bf2Var.f7 ? 71 : z ? 52 : 0) + 10);
            bf2Var.Q5 = Math.max(bf2Var.j7, Math.min(ug7Var.x0, cm.R1() ? cm.R0() + i13 : fr1.h(5.0f, Math.min(bf2Var.getParentWidth(), cm.q.y), i13)));
        }
        if (bf2Var.w2()) {
            bf2Var.Q5 = cm.M(2.0f) + (bf2Var.I6 ? bf2Var.j7 - cm.M(8.0f) : bf2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = ug7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = ug7Var.F0;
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
            int length2 = fs0VarArr2[i14].length;
            if (length2 == 0) {
                fs0VarArr = fs0VarArr2;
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
                fs0VarArr = fs0VarArr2;
                int E = wz8.E(2.0f, bf2Var.Q5 - (cm.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    fs0 fs0Var = fs0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    vq0 vq0Var2 = new vq0(new le2(bf2Var, (byte) 0));
                    vq0Var2.k = fs0Var;
                    if (fs0Var instanceof gs0) {
                        vq0Var2.i = ((gs0) fs0Var).a;
                    } else if (fs0Var instanceof hs0) {
                        vq0Var2.j = (hs0) fs0Var;
                        ug7 ug7Var2 = bf2Var.W5;
                        if (ug7Var2 != null) {
                            i6 = i17;
                            if (dg2.z(i10, 24, ug7.B0(ug7Var2.k)) && !dg2.z(i10, 5, ug7.B0(bf2Var.W5.k)) && ((b = vq0Var2.j.a) == 2 || b == 3)) {
                                vq0Var2.m = true;
                            }
                            b2 = fs0Var.b();
                            int c = fs0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                rm rmVar = new rm(0, i10, b2);
                                vq0Var2.u = rmVar;
                                rmVar.a(new me2(bf2Var, (byte) 0));
                                vq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = bf2Var.getResources().getDrawable(c);
                                vq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = vq0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(cyb.b(keyboardInlineButton)) : "";
                            String o = nk4.o(i14, i18, "_");
                            vq0Var = hashMap == null ? (vq0) hashMap.get(o) : (vq0) hashMap8.get(f);
                            if (vq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, vq0Var2);
                            hashMap9.put(o, vq0Var2);
                            vq0Var2.c = (i18 * (cm.M(5.0f) + E)) / bf2Var.Q5;
                            int i22 = i16;
                            vq0Var2.d = le9.w(2.5f, cm.M(48.0f) * i14, i22);
                            vq0Var2.e = E / bf2Var.Q5;
                            vq0Var2.f = cm.M(44.0f);
                            if (i18 == 0) {
                                vq0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                vq0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                vq0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                vq0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) bf2Var.d2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (nzb.c(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (ug7.o1(ug7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = fs0Var.d();
                            } else {
                                i8 = E;
                                charSequence = on6.M0(2131746988, null);
                            }
                            if ((fs0Var instanceof hs0) || ((hs0) fs0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                mq2 mq2Var = new mq2(R.drawable.msg_inputarrow, 0);
                                mq2Var.L = 0.8f;
                                mq2Var.M = 0.8f;
                                mq2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(mq2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (nzb.c(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (ug7.o1(ug7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = fhb.b1(charSequence2);
                                }
                            }
                            if (nzb.c(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                mq2 mq2Var2 = new mq2(R.drawable.menu_copy_s, 0);
                                mq2Var2.L = 0.9f;
                                mq2Var2.M = 0.9f;
                                append2.setSpan(mq2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = m14.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (vq0Var == null && (y2cVar = vq0Var.h) != null && TextUtils.equals(y2cVar.i(), m)) {
                                vq0Var2.h = vq0Var.h;
                            } else {
                                vq0Var2.h = new y2c(m, textPaint);
                            }
                            arrayList3.add(vq0Var2);
                            if (i18 != i7) {
                                float f2 = vq0Var2.c;
                                float f3 = bf2Var.Q5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (vq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (ug7Var.u3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    vq0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = fs0Var.b();
                    int c2 = fs0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = vq0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String o2 = nk4.o(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (vq0Var == null) {
                    }
                    hashMap7.put(f, vq0Var2);
                    hashMap9.put(o2, vq0Var2);
                    vq0Var2.c = (i18 * (cm.M(5.0f) + E)) / bf2Var.Q5;
                    int i222 = i16;
                    vq0Var2.d = le9.w(2.5f, cm.M(48.0f) * i14, i222);
                    vq0Var2.e = E / bf2Var.Q5;
                    vq0Var2.f = cm.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) bf2Var.d2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (nzb.c(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = fs0Var.d();
                    if (fs0Var instanceof hs0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (nzb.c(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (nzb.c(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = m14.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (vq0Var == null) {
                    }
                    vq0Var2.h = new y2c(m, textPaint2);
                    arrayList32.add(vq0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(vq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (ug7Var.u3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        vq0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    vq0 vq0Var3 = new vq0(new le2(bf2Var, b3));
                    vq0Var3.b = true;
                    vq0Var3.d = cm.M(49.0f) + le9.w(2.5f, cm.M(48.0f) * i14, i5);
                    vq0Var3.f = cm.M(2.0f);
                    vq0Var3.e = (bf2Var.Q5 - cm.M(2.0f)) / bf2Var.Q5;
                    arrayList.add(vq0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            fs0VarArr2 = fs0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (bf2Var.w2()) {
            return;
        }
        bf2Var.Q5 = i15;
    }
}
