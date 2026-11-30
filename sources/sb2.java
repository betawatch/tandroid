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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sb2 {
    public final fc2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public sb2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        fc2 fc2Var = this.a;
        ArrayList arrayList = fc2Var.I5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) fc2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = fc2Var.getWidthForButtons();
                if (fc2Var.Q5.O3()) {
                    M = (fc2Var.getMeasuredWidth() - widthForButtons) - hl.M(10.0f);
                } else if (fc2Var.v2()) {
                    M = fc2Var.getCompactLeft();
                } else {
                    M = fc2Var.N6 + hl.M(fc2Var.C6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wo0 wo0Var = (wo0) arrayList.get(i2);
                    int M2 = (wo0Var.d + fc2Var.e7) - hl.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (wo0Var.c * f2) + M;
                    if (f >= f3 && f <= (wo0Var.e * f2) + f3 && P1 >= M2 && P1 <= wo0Var.f + M2) {
                        fc2Var.N5 = i2;
                        fc2Var.r2();
                        if (wo0Var.s == null) {
                            hf0 Y = xrb.Y(xrb.v0(xrb.ed, fc2Var.dc), 6, 6);
                            wo0Var.s = Y;
                            Y.setCallback(fc2Var);
                            hf0 hf0Var = wo0Var.s;
                            int i3 = ((int) (wo0Var.c * f2)) + M;
                            hf0Var.setBounds(i3, M2, ((int) (wo0Var.e * f2)) + i3, wo0Var.f + M2);
                        }
                        wo0Var.s.setHotspot(f, P1);
                        wo0Var.s.setState(fc2Var.N2);
                        wo0Var.c(!wo0Var.m);
                        fc2Var.postDelayed(new zd(this, fc2Var.N5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (fc2Var.N5 != -1) {
                    fc2Var.playSoundEffect(0);
                    wo0 wo0Var2 = (wo0) arrayList.get(fc2Var.N5);
                    hf0 hf0Var2 = wo0Var2.s;
                    if (hf0Var2 != null) {
                        hf0Var2.setState(StateSet.NOTHING);
                    }
                    wo0Var2.c(false);
                    if (fc2Var.Q5.r1) {
                        Toast.makeText(fc2Var.getContext(), xd6.M0(2131748276, null), 1).show();
                    } else {
                        zb2 zb2Var = fc2Var.fb;
                        if (zb2Var != null && !wo0Var2.m) {
                            iq0 iq0Var = wo0Var2.j;
                            if (iq0Var != null) {
                                zb2Var.y1(fc2Var, iq0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = wo0Var2.i;
                                if (keyboardInlineButton != null) {
                                    zb2Var.I0(fc2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    fc2Var.N5 = -1;
                    fc2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = fc2Var.N5) != -1) {
                wo0 wo0Var3 = (wo0) arrayList.get(i);
                hf0 hf0Var3 = wo0Var3.s;
                if (hf0Var3 != null) {
                    hf0Var3.setState(StateSet.NOTHING);
                }
                wo0Var3.c(false);
                fc2Var.N5 = -1;
                fc2Var.r2();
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
        fc2 fc2Var = this.a;
        int i2 = fc2Var.a6;
        mc2 mc2Var = fc2Var.vb;
        RectF rectF2 = fc2Var.c4;
        if (rqa.l0) {
            return;
        }
        int widthForButtons = fc2Var.getWidthForButtons();
        a77 a77Var = fc2Var.Q5;
        if (a77Var != null && a77Var.O3()) {
            M = (fc2Var.getMeasuredWidth() - widthForButtons) - hl.M(10.0f);
        } else if (fc2Var.v2()) {
            M = fc2Var.getCompactLeft();
        } else {
            M = fc2Var.N6 + hl.M((fc2Var.C6 || fc2Var.K) ? 1.0f : 7.0f);
        }
        if (mc2Var.x0) {
            M = (int) (M + mc2Var.h0);
        }
        int i3 = M;
        float f = 2.0f;
        float M2 = (fc2Var.e7 - hl.M(2.0f)) + mc2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            wo0 wo0Var = (wo0) arrayList2.get(i4);
            float f3 = f;
            float f4 = wo0Var.d + wo0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, M2, fc2Var.getMeasuredWidth(), f2 + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            wo0 wo0Var2 = (wo0) arrayList2.get(i5);
            float M3 = ((wo0Var2.d + fc2Var.e7) - hl.M(f5)) + mc2Var.j0;
            wo0Var2.b();
            if (wo0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (wo0Var2.c * f6) + i3;
                float f8 = ((wo0Var2.e * f6) + f7) - f7;
                float M4 = hl.M(3.66f);
                float f9 = f8 - M4;
                int round = Math.round(f9 / hl.M(8.66f));
                float f10 = f9 / round;
                fc2Var.z();
                float M5 = hl.M(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, M3, f12 + M4, wo0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, fc2Var.c2("paintChatActionBackground"));
                    if (fc2Var.i2()) {
                        canvas2.drawRoundRect(rectF2, M5, M5, xrb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (wo0Var2.c * f13) + i3;
                rectF2.set(f14, M3, (wo0Var2.e * f13) + f14, wo0Var2.f + M3);
                fc2Var.z();
                boolean P0 = fc2Var.P0(wo0Var2.i);
                iq0 iq0Var = wo0Var2.j;
                if (iq0Var != null && fc2Var.Q5 != null) {
                    byte b = iq0Var.a;
                    if (b == 2) {
                        P0 |= ef7.s1(i2).H2(fc2Var.Q5.e1(), a77.B0(fc2Var.Q5.k), true);
                    } else if (b == 1) {
                        z = false;
                        P0 |= ef7.s1(i2).H2(fc2Var.Q5.e1(), a77.B0(fc2Var.Q5.k), false);
                        rectF = rectF2;
                        if (!wo0Var2.a(canvas2, rectF, P0, (fc2Var.U1 || !fc2Var.V1) ? z : true, fc2Var.v2(), fc2Var.dc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!wo0Var2.a(canvas2, rectF, P0, (fc2Var.U1 || !fc2Var.V1) ? z : true, fc2Var.v2(), fc2Var.dc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            fc2Var.r2();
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
    public final void c(a77 a77Var, ed edVar, int i, boolean z) {
        HashMap hashMap;
        gq0[][] gq0VarArr;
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
        wo0 wo0Var;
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
        mob mobVar;
        String str;
        int i9 = edVar.b;
        fc2 fc2Var = this.a;
        ArrayList arrayList2 = fc2Var.I5;
        int i10 = fc2Var.a6;
        gq0[][] gq0VarArr2 = (gq0[][]) edVar.c;
        int length = gq0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + hl.M(1.0f) + (hl.M(48.0f) * length);
        fc2Var.x0 = M;
        fc2Var.J6 = M;
        int M2 = fc2Var.b7 - hl.M(fc2Var.C6 ? 0.0f : 9.0f);
        fc2Var.K5 = M2;
        if (a77Var.x0 > M2) {
            int i13 = -hl.M((fc2Var.X6 ? 71 : z ? 52 : 0) + 10);
            fc2Var.K5 = Math.max(fc2Var.b7, Math.min(a77Var.x0, hl.P1() ? hl.Q0() + i13 : b00.A(5.0f, Math.min(fc2Var.getParentWidth(), hl.q.y), i13)));
        }
        if (fc2Var.v2()) {
            fc2Var.K5 = hl.M(2.0f) + (fc2Var.C6 ? fc2Var.b7 - hl.M(8.0f) : fc2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = a77Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = a77Var.F0;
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
            int length2 = gq0VarArr2[i14].length;
            if (length2 == 0) {
                gq0VarArr = gq0VarArr2;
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
                gq0VarArr = gq0VarArr2;
                int D = tn8.D(2.0f, fc2Var.K5 - (hl.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    gq0 gq0Var = gq0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    wo0 wo0Var2 = new wo0(new qb2(fc2Var, (byte) 0));
                    wo0Var2.k = gq0Var;
                    if (gq0Var instanceof hq0) {
                        wo0Var2.i = ((hq0) gq0Var).a;
                    } else if (gq0Var instanceof iq0) {
                        wo0Var2.j = (iq0) gq0Var;
                        a77 a77Var2 = fc2Var.Q5;
                        if (a77Var2 != null) {
                            i6 = i17;
                            if (gd2.z(i10, 24, a77.B0(a77Var2.k)) && !gd2.z(i10, 5, a77.B0(fc2Var.Q5.k)) && ((b = wo0Var2.j.a) == 2 || b == 3)) {
                                wo0Var2.m = true;
                            }
                            b2 = gq0Var.b();
                            int c = gq0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                wl wlVar = new wl(0, i10, b2);
                                wo0Var2.u = wlVar;
                                wlVar.a(new rb2(fc2Var, (byte) 0));
                                wo0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = fc2Var.getResources().getDrawable(c);
                                wo0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = wo0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(jl9.a(keyboardInlineButton)) : "";
                            String n = se4.n(i14, i18, "_");
                            wo0Var = hashMap == null ? (wo0) hashMap.get(n) : (wo0) hashMap8.get(f);
                            if (wo0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, wo0Var2);
                            hashMap9.put(n, wo0Var2);
                            wo0Var2.c = (i18 * (hl.M(5.0f) + D)) / fc2Var.K5;
                            int i22 = i16;
                            wo0Var2.d = jl9.v(2.5f, hl.M(48.0f) * i14, i22);
                            wo0Var2.e = D / fc2Var.K5;
                            wo0Var2.f = hl.M(44.0f);
                            if (i18 == 0) {
                                wo0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                wo0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                wo0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                wo0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) fc2Var.c2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (blb.c(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (a77.n1(a77Var.k).flags & 4) == 0) {
                                i8 = D;
                                charSequence = gq0Var.d();
                            } else {
                                i8 = D;
                                charSequence = xd6.M0(2131747101, null);
                            }
                            if ((gq0Var instanceof iq0) || ((iq0) gq0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                gn2 gn2Var = new gn2(R.drawable.msg_inputarrow, 0);
                                gn2Var.I = 0.8f;
                                gn2Var.J = 0.8f;
                                gn2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(gn2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (blb.c(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (a77.n1(a77Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = h3b.S0(charSequence2);
                                }
                            }
                            if (blb.c(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                gn2 gn2Var2 = new gn2(R.drawable.menu_copy_s, 0);
                                gn2Var2.I = 0.9f;
                                gn2Var2.J = 0.9f;
                                append2.setSpan(gn2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = bw3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (wo0Var == null && (mobVar = wo0Var.h) != null && TextUtils.equals(mobVar.i(), m)) {
                                wo0Var2.h = wo0Var.h;
                            } else {
                                wo0Var2.h = new mob(m, textPaint);
                            }
                            arrayList3.add(wo0Var2);
                            if (i18 != i7) {
                                float f2 = wo0Var2.c;
                                float f3 = fc2Var.K5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (wo0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (a77Var.p3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    wo0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = gq0Var.b();
                    int c2 = gq0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = wo0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String n2 = se4.n(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (wo0Var == null) {
                    }
                    hashMap7.put(f, wo0Var2);
                    hashMap9.put(n2, wo0Var2);
                    wo0Var2.c = (i18 * (hl.M(5.0f) + D)) / fc2Var.K5;
                    int i222 = i16;
                    wo0Var2.d = jl9.v(2.5f, hl.M(48.0f) * i14, i222);
                    wo0Var2.e = D / fc2Var.K5;
                    wo0Var2.f = hl.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) fc2Var.c2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (blb.c(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = D;
                    charSequence = gq0Var.d();
                    if (gq0Var instanceof iq0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (blb.c(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (blb.c(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = bw3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (wo0Var == null) {
                    }
                    wo0Var2.h = new mob(m, textPaint2);
                    arrayList32.add(wo0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(wo0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (a77Var.p3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        wo0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                byte b3 = 1;
                hashMap4 = hashMap;
                arrayList = arrayList2;
                if ((i2 & (1 << i14)) != 0) {
                    wo0 wo0Var3 = new wo0(new qb2(fc2Var, b3));
                    wo0Var3.b = true;
                    wo0Var3.d = hl.M(49.0f) + jl9.v(2.5f, hl.M(48.0f) * i14, i5);
                    wo0Var3.f = hl.M(2.0f);
                    wo0Var3.e = (fc2Var.K5 - hl.M(2.0f)) / fc2Var.K5;
                    arrayList.add(wo0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            gq0VarArr2 = gq0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (fc2Var.v2()) {
            return;
        }
        fc2Var.K5 = i15;
    }
}
