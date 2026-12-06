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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cd2 {
    public final qd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public cd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        qd2 qd2Var = this.a;
        ArrayList arrayList = qd2Var.K5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int O1 = (int) qd2Var.O1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = qd2Var.getWidthForButtons();
                if (qd2Var.S5.P3()) {
                    M = (qd2Var.getMeasuredWidth() - widthForButtons) - ul.M(10.0f);
                } else if (qd2Var.t2()) {
                    M = qd2Var.getCompactLeft();
                } else {
                    M = qd2Var.P6 + ul.M(qd2Var.E6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    zp0 zp0Var = (zp0) arrayList.get(i2);
                    int M2 = (zp0Var.d + qd2Var.g7) - ul.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (zp0Var.c * f2) + M;
                    if (f >= f3 && f <= (zp0Var.e * f2) + f3 && O1 >= M2 && O1 <= zp0Var.f + M2) {
                        qd2Var.P5 = i2;
                        qd2Var.q2();
                        if (zp0Var.s == null) {
                            kg0 Y = svb.Y(svb.w0(svb.ed, qd2Var.fc), 6, 6);
                            zp0Var.s = Y;
                            Y.setCallback(qd2Var);
                            kg0 kg0Var = zp0Var.s;
                            int i3 = ((int) (zp0Var.c * f2)) + M;
                            kg0Var.setBounds(i3, M2, ((int) (zp0Var.e * f2)) + i3, zp0Var.f + M2);
                        }
                        zp0Var.s.setHotspot(f, O1);
                        zp0Var.s.setState(qd2Var.M2);
                        zp0Var.c(!zp0Var.m);
                        qd2Var.postDelayed(new ne(this, qd2Var.P5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (qd2Var.P5 != -1) {
                    qd2Var.playSoundEffect(0);
                    zp0 zp0Var2 = (zp0) arrayList.get(qd2Var.P5);
                    kg0 kg0Var2 = zp0Var2.s;
                    if (kg0Var2 != null) {
                        kg0Var2.setState(StateSet.NOTHING);
                    }
                    zp0Var2.c(false);
                    if (qd2Var.S5.r1) {
                        Toast.makeText(qd2Var.getContext(), fg6.M0(2131748274, null), 1).show();
                    } else {
                        kd2 kd2Var = qd2Var.hb;
                        if (kd2Var != null && !zp0Var2.m) {
                            lr0 lr0Var = zp0Var2.j;
                            if (lr0Var != null) {
                                kd2Var.A1(qd2Var, lr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = zp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    kd2Var.H0(qd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    qd2Var.P5 = -1;
                    qd2Var.q2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = qd2Var.P5) != -1) {
                zp0 zp0Var3 = (zp0) arrayList.get(i);
                kg0 kg0Var3 = zp0Var3.s;
                if (kg0Var3 != null) {
                    kg0Var3.setState(StateSet.NOTHING);
                }
                zp0Var3.c(false);
                qd2Var.P5 = -1;
                qd2Var.q2();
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
        qd2 qd2Var = this.a;
        int i2 = qd2Var.c6;
        xd2 xd2Var = qd2Var.xb;
        RectF rectF2 = qd2Var.e4;
        int widthForButtons = qd2Var.getWidthForButtons();
        k97 k97Var = qd2Var.S5;
        if (k97Var != null && k97Var.P3()) {
            M = (qd2Var.getMeasuredWidth() - widthForButtons) - ul.M(10.0f);
        } else if (qd2Var.t2()) {
            M = qd2Var.getCompactLeft();
        } else {
            M = qd2Var.P6 + ul.M((qd2Var.E6 || qd2Var.J) ? 1.0f : 7.0f);
        }
        if (xd2Var.x0) {
            M = (int) (M + xd2Var.h0);
        }
        int i3 = M;
        float f = 2.0f;
        float M2 = (qd2Var.g7 - ul.M(2.0f)) + xd2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            zp0 zp0Var = (zp0) arrayList2.get(i4);
            float f3 = f;
            float f4 = zp0Var.d + zp0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, M2, qd2Var.getMeasuredWidth(), f2 + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            zp0 zp0Var2 = (zp0) arrayList2.get(i5);
            float M3 = ((zp0Var2.d + qd2Var.g7) - ul.M(f5)) + xd2Var.j0;
            zp0Var2.b();
            if (zp0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (zp0Var2.c * f6) + i3;
                float f8 = ((zp0Var2.e * f6) + f7) - f7;
                float M4 = ul.M(3.66f);
                float f9 = f8 - M4;
                int round = Math.round(f9 / ul.M(8.66f));
                float f10 = f9 / round;
                qd2Var.z();
                float M5 = ul.M(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, M3, f12 + M4, zp0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, qd2Var.b2("paintChatActionBackground"));
                    if (qd2Var.h2()) {
                        canvas2.drawRoundRect(rectF2, M5, M5, svb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (zp0Var2.c * f13) + i3;
                rectF2.set(f14, M3, (zp0Var2.e * f13) + f14, zp0Var2.f + M3);
                qd2Var.z();
                boolean O0 = qd2Var.O0(zp0Var2.i);
                lr0 lr0Var = zp0Var2.j;
                if (lr0Var != null && qd2Var.S5 != null) {
                    byte b = lr0Var.a;
                    if (b == 2) {
                        O0 |= qh7.s1(i2).H2(qd2Var.S5.f1(), k97.B0(qd2Var.S5.k), true);
                    } else if (b == 1) {
                        z = false;
                        O0 |= qh7.s1(i2).H2(qd2Var.S5.f1(), k97.B0(qd2Var.S5.k), false);
                        rectF = rectF2;
                        if (!zp0Var2.a(canvas2, rectF, O0, (qd2Var.T1 || !qd2Var.U1) ? z : true, qd2Var.t2(), qd2Var.fc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!zp0Var2.a(canvas2, rectF, O0, (qd2Var.T1 || !qd2Var.U1) ? z : true, qd2Var.t2(), qd2Var.fc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            qd2Var.q2();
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
    public final void c(k97 k97Var, rd rdVar, int i, boolean z) {
        HashMap hashMap;
        jr0[][] jr0VarArr;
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
        zp0 zp0Var;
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
        hsb hsbVar;
        String str;
        int i9 = rdVar.b;
        qd2 qd2Var = this.a;
        ArrayList arrayList2 = qd2Var.K5;
        int i10 = qd2Var.c6;
        jr0[][] jr0VarArr2 = (jr0[][]) rdVar.c;
        int length = jr0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + ul.M(1.0f) + (ul.M(48.0f) * length);
        qd2Var.w0 = M;
        qd2Var.L6 = M;
        int M2 = qd2Var.d7 - ul.M(qd2Var.E6 ? 0.0f : 9.0f);
        qd2Var.M5 = M2;
        if (k97Var.x0 > M2) {
            int i13 = -ul.M((qd2Var.Z6 ? 71 : z ? 52 : 0) + 10);
            qd2Var.M5 = Math.max(qd2Var.d7, Math.min(k97Var.x0, ul.Q1() ? ul.Q0() + i13 : f10.A(5.0f, Math.min(qd2Var.getParentWidth(), ul.q.y), i13)));
        }
        if (qd2Var.t2()) {
            qd2Var.M5 = ul.M(2.0f) + (qd2Var.E6 ? qd2Var.d7 - ul.M(8.0f) : qd2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = k97Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = k97Var.F0;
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
            int length2 = jr0VarArr2[i14].length;
            if (length2 == 0) {
                jr0VarArr = jr0VarArr2;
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
                jr0VarArr = jr0VarArr2;
                int E = er8.E(2.0f, qd2Var.M5 - (ul.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    jr0 jr0Var = jr0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    zp0 zp0Var2 = new zp0(new ad2(qd2Var, (byte) 0));
                    zp0Var2.k = jr0Var;
                    if (jr0Var instanceof kr0) {
                        zp0Var2.i = ((kr0) jr0Var).a;
                    } else if (jr0Var instanceof lr0) {
                        zp0Var2.j = (lr0) jr0Var;
                        k97 k97Var2 = qd2Var.S5;
                        if (k97Var2 != null) {
                            i6 = i17;
                            if (se2.z(i10, 24, k97.B0(k97Var2.k)) && !se2.z(i10, 5, k97.B0(qd2Var.S5.k)) && ((b = zp0Var2.j.a) == 2 || b == 3)) {
                                zp0Var2.m = true;
                            }
                            b2 = jr0Var.b();
                            int c = jr0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                jm jmVar = new jm(0, i10, b2);
                                zp0Var2.u = jmVar;
                                jmVar.a(new bd2(qd2Var, (byte) 0));
                                zp0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = qd2Var.getResources().getDrawable(c);
                                zp0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = zp0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(to9.a(keyboardInlineButton)) : "";
                            String m2 = xg4.m(i14, i18, "_");
                            zp0Var = hashMap == null ? (zp0) hashMap.get(m2) : (zp0) hashMap8.get(f);
                            if (zp0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, zp0Var2);
                            hashMap9.put(m2, zp0Var2);
                            zp0Var2.c = (i18 * (ul.M(5.0f) + E)) / qd2Var.M5;
                            int i22 = i16;
                            zp0Var2.d = to9.w(2.5f, ul.M(48.0f) * i14, i22);
                            zp0Var2.e = E / qd2Var.M5;
                            zp0Var2.f = ul.M(44.0f);
                            if (i18 == 0) {
                                zp0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                zp0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                zp0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                zp0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) qd2Var.b2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (vob.c(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (k97.o1(k97Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = jr0Var.d();
                            } else {
                                i8 = E;
                                charSequence = fg6.M0(2131747057, null);
                            }
                            if ((jr0Var instanceof lr0) || ((lr0) jr0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                ro2 ro2Var = new ro2(R.drawable.msg_inputarrow, 0);
                                ro2Var.I = 0.8f;
                                ro2Var.J = 0.8f;
                                ro2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(ro2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (vob.c(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (k97.o1(k97Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = c7b.T0(charSequence2);
                                }
                            }
                            if (vob.c(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                ro2 ro2Var2 = new ro2(R.drawable.menu_copy_s, 0);
                                ro2Var2.I = 0.9f;
                                ro2Var2.J = 0.9f;
                                append2.setSpan(ro2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = yx3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (zp0Var == null && (hsbVar = zp0Var.h) != null && TextUtils.equals(hsbVar.i(), m)) {
                                zp0Var2.h = zp0Var.h;
                            } else {
                                zp0Var2.h = new hsb(m, textPaint);
                            }
                            arrayList3.add(zp0Var2);
                            if (i18 != i7) {
                                float f2 = zp0Var2.c;
                                float f3 = qd2Var.M5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (zp0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (k97Var.q3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    zp0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = jr0Var.b();
                    int c2 = jr0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = zp0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String m22 = xg4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (zp0Var == null) {
                    }
                    hashMap7.put(f, zp0Var2);
                    hashMap9.put(m22, zp0Var2);
                    zp0Var2.c = (i18 * (ul.M(5.0f) + E)) / qd2Var.M5;
                    int i222 = i16;
                    zp0Var2.d = to9.w(2.5f, ul.M(48.0f) * i14, i222);
                    zp0Var2.e = E / qd2Var.M5;
                    zp0Var2.f = ul.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) qd2Var.b2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (vob.c(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = jr0Var.d();
                    if (jr0Var instanceof lr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (vob.c(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (vob.c(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = yx3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (zp0Var == null) {
                    }
                    zp0Var2.h = new hsb(m, textPaint2);
                    arrayList32.add(zp0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(zp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (k97Var.q3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        zp0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    zp0 zp0Var3 = new zp0(new ad2(qd2Var, b3));
                    zp0Var3.b = true;
                    zp0Var3.d = ul.M(49.0f) + to9.w(2.5f, ul.M(48.0f) * i14, i5);
                    zp0Var3.f = ul.M(2.0f);
                    zp0Var3.e = (qd2Var.M5 - ul.M(2.0f)) / qd2Var.M5;
                    arrayList.add(zp0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            jr0VarArr2 = jr0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (qd2Var.t2()) {
            return;
        }
        qd2Var.M5 = i15;
    }
}
