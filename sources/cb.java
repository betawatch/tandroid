// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.net.URLDecoder;
import java.text.BreakIterator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cb extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new cb());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:87|(1:89)(1:144)|90|(13:92|(1:94)(2:131|(1:133))|95|(5:123|(1:125)(1:130)|126|(1:128)|129)(1:99)|100|101|102|103|104|105|(1:107)|108|109)|134|135|136|137|138|(1:97)|123|(0)(0)|126|(0)|129|100|101|102|103|104|105|(0)|108|109) */
    /* JADX WARN: Can't wrap try/catch for region: R(36:3|(1:5)(1:84)|6|7|(1:9)(1:83)|10|(1:12)(1:82)|13|14|(17:16|(1:18)(2:62|(1:64))|19|20|(1:(5:54|(1:56)(1:61)|57|(1:59)|60)(1:53))(1:24)|25|(1:27)(1:49)|28|(1:30)(1:48)|31|32|33|34|35|(1:37)|38|39)|(23:66|(1:68)(2:69|(1:71))|19|20|(1:22)|(1:51)|54|(0)(0)|57|(0)|60|25|(0)(0)|28|(0)(0)|31|32|33|34|35|(0)|38|39)|72|73|74|75|76|20|(0)|(0)|54|(0)(0)|57|(0)|60|25|(0)(0)|28|(0)(0)|31|32|33|34|35|(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0356, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x035d, code lost:
    
        tg4.g(r0, true);
        r0 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0346, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0348, code lost:
    
        tg4.g(r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x034b, code lost:
    
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0359, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x035a, code lost:
    
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02cc, code lost:
    
        r12.setText("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ca, code lost:
    
        r17 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01e0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01e1, code lost:
    
        tg4.g(r0, true);
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d0, code lost:
    
        tg4.g(r0, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00cb, code lost:
    
        r11.setText("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00c9, code lost:
    
        r25 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d1  */
    @Override // c3f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        FrameLayout.LayoutParams layoutParams;
        Bitmap bitmap;
        boolean z2;
        TLRPC.Photo photo;
        Bitmap bitmap2;
        db dbVar = (db) view;
        Object obj = d3fVar.I;
        if (!(obj instanceof xa7)) {
            if (obj instanceof f21) {
                f21 f21Var = (f21) obj;
                CharSequence charSequence = d3fVar.n;
                String charSequence2 = charSequence == null ? null : charSequence.toString();
                FrameLayout.LayoutParams layoutParams2 = dbVar.d;
                wie wieVar = dbVar.a;
                cg0 cg0Var = dbVar.b;
                TextView textView = dbVar.f;
                TextView textView2 = dbVar.e;
                dbVar.updateColors();
                String str = f21Var.c;
                ovf ovfVar = f21Var.d;
                if (ovfVar != null) {
                    if (!TextUtils.isEmpty(ovfVar.c)) {
                        textView2.setText(ovfVar.c);
                    } else if (!TextUtils.isEmpty(ovfVar.d)) {
                        textView2.setText(ovfVar.d);
                    }
                    layoutParams = layoutParams2;
                    if (ovfVar != null || (bitmap = ovfVar.i) == null) {
                        String charSequence3 = textView2.getText() == null ? "" : textView2.getText().toString();
                        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                        characterInstance.setText(charSequence3);
                        vo2 vo2Var = new vo2(aje.Z(nm.M(6.0f), aje.q1(0.1f, dbVar.s)), new bb(dbVar, charSequence3.isEmpty() ? "" : charSequence3.substring(characterInstance.first(), characterInstance.next()), (byte) 1));
                        int M = nm.M(28.0f);
                        int M2 = nm.M(28.0f);
                        vo2Var.h = M;
                        vo2Var.n = M2;
                        cg0Var.setImageDrawable(vo2Var);
                    } else {
                        cg0Var.setImageBitmap(bitmap);
                    }
                    dbVar.n.setVisibility(8);
                    Uri parse = Uri.parse(str);
                    String str2 = e21.x(parse, null, null, e21.a(parse.getHost()), null);
                    String str3 = URLDecoder.decode(str2.replaceAll("\\+", "%2b"), "UTF-8");
                    textView.setText(str3);
                    if (!TextUtils.isEmpty(charSequence2)) {
                        textView2.setText(nm.y1(textView2.getText(), charSequence2, wieVar));
                        textView.setText(nm.y1(textView.getText(), charSequence2, wieVar));
                    }
                    textView2.setText(nz3.m(textView2.getText(), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setText(nz3.m(textView.getText(), textView.getPaint().getFontMetricsInt(), false, null, 0));
                    dbVar.h.setText(ki6.D0().o0().format(f21Var.b));
                    dbVar.r.a(false, false);
                    FrameLayout.LayoutParams layoutParams3 = layoutParams;
                    layoutParams3.rightMargin = nm.M(70.0f);
                    dbVar.c.setLayoutParams(layoutParams3);
                    dbVar.x = z;
                    dbVar.setWillNotDraw(!z);
                    return;
                }
                String str4 = Uri.parse(str).getHost().split("\\.")[r10.length - 2];
                StringBuilder sb = new StringBuilder();
                layoutParams = layoutParams2;
                sb.append(str4.substring(0, 1).toUpperCase());
                sb.append(str4.substring(1));
                textView2.setText(sb.toString());
                if (ovfVar != null) {
                }
                if (textView2.getText() == null) {
                }
                BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
                characterInstance2.setText(charSequence3);
                vo2 vo2Var2 = new vo2(aje.Z(nm.M(6.0f), aje.q1(0.1f, dbVar.s)), new bb(dbVar, charSequence3.isEmpty() ? "" : charSequence3.substring(characterInstance2.first(), characterInstance2.next()), (byte) 1));
                int M3 = nm.M(28.0f);
                int M22 = nm.M(28.0f);
                vo2Var2.h = M3;
                vo2Var2.n = M22;
                cg0Var.setImageDrawable(vo2Var2);
                dbVar.n.setVisibility(8);
                Uri parse2 = Uri.parse(str);
                String str22 = e21.x(parse2, null, null, e21.a(parse2.getHost()), null);
                String str32 = URLDecoder.decode(str22.replaceAll("\\+", "%2b"), "UTF-8");
                textView.setText(str32);
                if (!TextUtils.isEmpty(charSequence2)) {
                }
                textView2.setText(nz3.m(textView2.getText(), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setText(nz3.m(textView.getText(), textView.getPaint().getFontMetricsInt(), false, null, 0));
                dbVar.h.setText(ki6.D0().o0().format(f21Var.b));
                dbVar.r.a(false, false);
                FrameLayout.LayoutParams layoutParams32 = layoutParams;
                layoutParams32.rightMargin = nm.M(70.0f);
                dbVar.c.setLayoutParams(layoutParams32);
                dbVar.x = z;
                dbVar.setWillNotDraw(!z);
                return;
            }
            return;
        }
        xa7 xa7Var = (xa7) obj;
        boolean z3 = d3fVar.r;
        CharSequence charSequence4 = d3fVar.n;
        String charSequence5 = charSequence4 == null ? null : charSequence4.toString();
        boolean z4 = d3fVar.e;
        FrameLayout.LayoutParams layoutParams4 = dbVar.d;
        wie wieVar2 = dbVar.a;
        TextView textView3 = dbVar.f;
        cg0 cg0Var2 = dbVar.b;
        TextView textView4 = dbVar.e;
        dbVar.updateColors();
        j2d j2dVar = xa7.r1(xa7Var) != null ? xa7.r1(xa7Var).webpage : null;
        String a = j2dVar != null ? j2dVar.url : gb.a(xa7Var);
        ovf b2 = bc4.c().b(nm.L0(a, true));
        if (j2dVar != null) {
            String str5 = j2dVar.title;
            if (str5 != null) {
                textView4.setText(str5);
            } else {
                String str6 = j2dVar.site_name;
                if (str6 != null) {
                    textView4.setText(str6);
                }
            }
            z2 = z4;
            cg0Var2.c();
            if (b2 == null && (bitmap2 = b2.i) != null) {
                cg0Var2.setImageBitmap(bitmap2);
            } else if (j2dVar != null || (photo = j2dVar.photo) == null) {
                String charSequence6 = textView4.getText() != null ? "" : textView4.getText().toString();
                BreakIterator characterInstance3 = BreakIterator.getCharacterInstance();
                characterInstance3.setText(charSequence6);
                vo2 vo2Var3 = new vo2(aje.Z(nm.M(6.0f), aje.q1(0.1f, dbVar.s)), new bb(dbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance3.first(), characterInstance3.next()), (byte) 0));
                int M4 = nm.M(28.0f);
                int M5 = nm.M(28.0f);
                vo2Var3.h = M4;
                vo2Var3.n = M5;
                cg0Var2.setImageDrawable(vo2Var3);
            } else {
                cg0Var2.i(yt5.i(og4.y(photo.sizes, nm.M(32.0f), true, null, true), j2dVar.photo), nm.M(32.0f) + "_" + nm.M(32.0f), yt5.i(og4.y(j2dVar.photo.sizes, nm.M(32.0f), true, null, false), j2dVar.photo), nm.M(32.0f) + "_" + nm.M(32.0f), 0, xa7Var);
            }
            dbVar.h.setVisibility(8);
            dbVar.n.setVisibility(!z3 ? 0 : 8);
            String a2 = j2dVar == null ? j2dVar.url : gb.a(xa7Var);
            Uri parse3 = Uri.parse(a2);
            a2 = e21.x(parse3, null, null, e21.a(parse3.getHost()), null);
            a2 = URLDecoder.decode(a2.replaceAll("\\+", "%2b"), "UTF-8");
            String str7 = oz0.p(a2);
            textView3.setText(str7);
            if (!TextUtils.isEmpty(charSequence5)) {
                textView4.setText(nm.y1(textView4.getText(), charSequence5, wieVar2));
                textView3.setText(nm.y1(textView3.getText(), charSequence5, wieVar2));
            }
            textView4.setText(nz3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
            textView3.setText(nz3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
            dbVar.r.a(z2, false);
            layoutParams4.rightMargin = nm.M(52.0f);
            dbVar.c.setLayoutParams(layoutParams4);
            dbVar.x = z;
            dbVar.setWillNotDraw(!z);
        }
        if (b2 != null) {
            if (!TextUtils.isEmpty(b2.c)) {
                textView4.setText(b2.c);
            } else if (!TextUtils.isEmpty(b2.d)) {
                textView4.setText(b2.d);
            }
            z2 = z4;
            cg0Var2.c();
            if (b2 == null) {
            }
            if (j2dVar != null) {
            }
            if (textView4.getText() != null) {
            }
            BreakIterator characterInstance32 = BreakIterator.getCharacterInstance();
            characterInstance32.setText(charSequence6);
            vo2 vo2Var32 = new vo2(aje.Z(nm.M(6.0f), aje.q1(0.1f, dbVar.s)), new bb(dbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance32.first(), characterInstance32.next()), (byte) 0));
            int M42 = nm.M(28.0f);
            int M52 = nm.M(28.0f);
            vo2Var32.h = M42;
            vo2Var32.n = M52;
            cg0Var2.setImageDrawable(vo2Var32);
            dbVar.h.setVisibility(8);
            dbVar.n.setVisibility(!z3 ? 0 : 8);
            String a22 = j2dVar == null ? j2dVar.url : gb.a(xa7Var);
            Uri parse32 = Uri.parse(a22);
            a22 = e21.x(parse32, null, null, e21.a(parse32.getHost()), null);
            a22 = URLDecoder.decode(a22.replaceAll("\\+", "%2b"), "UTF-8");
            String str72 = oz0.p(a22);
            textView3.setText(str72);
            if (!TextUtils.isEmpty(charSequence5)) {
            }
            textView4.setText(nz3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
            textView3.setText(nz3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
            dbVar.r.a(z2, false);
            layoutParams4.rightMargin = nm.M(52.0f);
            dbVar.c.setLayoutParams(layoutParams4);
            dbVar.x = z;
            dbVar.setWillNotDraw(!z);
        }
        String str8 = Uri.parse(a).getHost().split("\\.")[r3.length - 2];
        StringBuilder sb2 = new StringBuilder();
        z2 = z4;
        sb2.append(str8.substring(0, 1).toUpperCase());
        sb2.append(str8.substring(1));
        textView4.setText(sb2.toString());
        cg0Var2.c();
        if (b2 == null) {
        }
        if (j2dVar != null) {
        }
        if (textView4.getText() != null) {
        }
        BreakIterator characterInstance322 = BreakIterator.getCharacterInstance();
        characterInstance322.setText(charSequence6);
        vo2 vo2Var322 = new vo2(aje.Z(nm.M(6.0f), aje.q1(0.1f, dbVar.s)), new bb(dbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance322.first(), characterInstance322.next()), (byte) 0));
        int M422 = nm.M(28.0f);
        int M522 = nm.M(28.0f);
        vo2Var322.h = M422;
        vo2Var322.n = M522;
        cg0Var2.setImageDrawable(vo2Var322);
        dbVar.h.setVisibility(8);
        dbVar.n.setVisibility(!z3 ? 0 : 8);
        String a222 = j2dVar == null ? j2dVar.url : gb.a(xa7Var);
        Uri parse322 = Uri.parse(a222);
        a222 = e21.x(parse322, null, null, e21.a(parse322.getHost()), null);
        a222 = URLDecoder.decode(a222.replaceAll("\\+", "%2b"), "UTF-8");
        String str722 = oz0.p(a222);
        textView3.setText(str722);
        if (!TextUtils.isEmpty(charSequence5)) {
        }
        textView4.setText(nz3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
        textView3.setText(nz3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
        dbVar.r.a(z2, false);
        layoutParams4.rightMargin = nm.M(52.0f);
        dbVar.c.setLayoutParams(layoutParams4);
        dbVar.x = z;
        dbVar.setWillNotDraw(!z);
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.I == d3fVar2.I && TextUtils.equals(d3fVar.n, d3fVar2.n);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new db(context, wieVar);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.I == d3fVar2.I && TextUtils.isEmpty(d3fVar.n) == TextUtils.isEmpty(d3fVar2.n);
    }
}
