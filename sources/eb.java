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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class eb extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new eb());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:87|(1:89)(1:144)|90|(13:92|(1:94)(2:131|(1:133))|95|(5:123|(1:125)(1:130)|126|(1:128)|129)(1:99)|100|101|102|103|104|105|(1:107)|108|109)|134|135|136|137|138|(1:97)|123|(0)(0)|126|(0)|129|100|101|102|103|104|105|(0)|108|109) */
    /* JADX WARN: Can't wrap try/catch for region: R(36:3|(1:5)(1:84)|6|7|(1:9)(1:83)|10|(1:12)(1:82)|13|14|(17:16|(1:18)(2:62|(1:64))|19|20|(1:(5:54|(1:56)(1:61)|57|(1:59)|60)(1:53))(1:24)|25|(1:27)(1:49)|28|(1:30)(1:48)|31|32|33|34|35|(1:37)|38|39)|(23:66|(1:68)(2:69|(1:71))|19|20|(1:22)|(1:51)|54|(0)(0)|57|(0)|60|25|(0)(0)|28|(0)(0)|31|32|33|34|35|(0)|38|39)|72|73|74|75|76|20|(0)|(0)|54|(0)(0)|57|(0)|60|25|(0)(0)|28|(0)(0)|31|32|33|34|35|(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0356, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x035d, code lost:
    
        zf4.g(r0, true);
        r0 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0346, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0348, code lost:
    
        zf4.g(r0, false);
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
    
        zf4.g(r0, true);
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d0, code lost:
    
        zf4.g(r0, false);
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
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        FrameLayout.LayoutParams layoutParams;
        Bitmap bitmap;
        boolean z2;
        TLRPC.Photo photo;
        Bitmap bitmap2;
        fb fbVar = (fb) view;
        Object obj = ykcVar.I;
        if (!(obj instanceof fc7)) {
            if (obj instanceof t11) {
                t11 t11Var = (t11) obj;
                CharSequence charSequence = ykcVar.n;
                String charSequence2 = charSequence == null ? null : charSequence.toString();
                FrameLayout.LayoutParams layoutParams2 = fbVar.d;
                k0c k0cVar = fbVar.a;
                mf0 mf0Var = fbVar.b;
                TextView textView = fbVar.f;
                TextView textView2 = fbVar.e;
                fbVar.updateColors();
                String str = t11Var.c;
                icd icdVar = t11Var.d;
                if (icdVar != null) {
                    if (!TextUtils.isEmpty(icdVar.c)) {
                        textView2.setText(icdVar.c);
                    } else if (!TextUtils.isEmpty(icdVar.d)) {
                        textView2.setText(icdVar.d);
                    }
                    layoutParams = layoutParams2;
                    if (icdVar != null || (bitmap = icdVar.i) == null) {
                        String charSequence3 = textView2.getText() == null ? "" : textView2.getText().toString();
                        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                        characterInstance.setText(charSequence3);
                        jp2 jp2Var = new jp2(p0c.Z(bm.M(6.0f), p0c.p1(0.1f, fbVar.s)), new db(fbVar, charSequence3.isEmpty() ? "" : charSequence3.substring(characterInstance.first(), characterInstance.next()), (byte) 1));
                        int M = bm.M(28.0f);
                        int M2 = bm.M(28.0f);
                        jp2Var.h = M;
                        jp2Var.n = M2;
                        mf0Var.setImageDrawable(jp2Var);
                    } else {
                        mf0Var.setImageBitmap(bitmap);
                    }
                    fbVar.n.setVisibility(8);
                    Uri parse = Uri.parse(str);
                    String str2 = s11.x(parse, null, null, s11.a(parse.getHost()), null);
                    String str3 = URLDecoder.decode(str2.replaceAll("\\+", "%2b"), "UTF-8");
                    textView.setText(str3);
                    if (!TextUtils.isEmpty(charSequence2)) {
                        textView2.setText(bm.y1(textView2.getText(), charSequence2, k0cVar));
                        textView.setText(bm.y1(textView.getText(), charSequence2, k0cVar));
                    }
                    textView2.setText(sy3.m(textView2.getText(), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setText(sy3.m(textView.getText(), textView.getPaint().getFontMetricsInt(), false, null, 0));
                    fbVar.h.setText(wi6.D0().o0().format(t11Var.b));
                    fbVar.r.a(false, false);
                    FrameLayout.LayoutParams layoutParams3 = layoutParams;
                    layoutParams3.rightMargin = bm.M(70.0f);
                    fbVar.c.setLayoutParams(layoutParams3);
                    fbVar.x = z;
                    fbVar.setWillNotDraw(!z);
                    return;
                }
                String str4 = Uri.parse(str).getHost().split("\\.")[r10.length - 2];
                StringBuilder sb = new StringBuilder();
                layoutParams = layoutParams2;
                sb.append(str4.substring(0, 1).toUpperCase());
                sb.append(str4.substring(1));
                textView2.setText(sb.toString());
                if (icdVar != null) {
                }
                if (textView2.getText() == null) {
                }
                BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
                characterInstance2.setText(charSequence3);
                jp2 jp2Var2 = new jp2(p0c.Z(bm.M(6.0f), p0c.p1(0.1f, fbVar.s)), new db(fbVar, charSequence3.isEmpty() ? "" : charSequence3.substring(characterInstance2.first(), characterInstance2.next()), (byte) 1));
                int M3 = bm.M(28.0f);
                int M22 = bm.M(28.0f);
                jp2Var2.h = M3;
                jp2Var2.n = M22;
                mf0Var.setImageDrawable(jp2Var2);
                fbVar.n.setVisibility(8);
                Uri parse2 = Uri.parse(str);
                String str22 = s11.x(parse2, null, null, s11.a(parse2.getHost()), null);
                String str32 = URLDecoder.decode(str22.replaceAll("\\+", "%2b"), "UTF-8");
                textView.setText(str32);
                if (!TextUtils.isEmpty(charSequence2)) {
                }
                textView2.setText(sy3.m(textView2.getText(), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setText(sy3.m(textView.getText(), textView.getPaint().getFontMetricsInt(), false, null, 0));
                fbVar.h.setText(wi6.D0().o0().format(t11Var.b));
                fbVar.r.a(false, false);
                FrameLayout.LayoutParams layoutParams32 = layoutParams;
                layoutParams32.rightMargin = bm.M(70.0f);
                fbVar.c.setLayoutParams(layoutParams32);
                fbVar.x = z;
                fbVar.setWillNotDraw(!z);
                return;
            }
            return;
        }
        fc7 fc7Var = (fc7) obj;
        boolean z3 = ykcVar.r;
        CharSequence charSequence4 = ykcVar.n;
        String charSequence5 = charSequence4 == null ? null : charSequence4.toString();
        boolean z4 = ykcVar.e;
        FrameLayout.LayoutParams layoutParams4 = fbVar.d;
        k0c k0cVar2 = fbVar.a;
        TextView textView3 = fbVar.f;
        mf0 mf0Var2 = fbVar.b;
        TextView textView4 = fbVar.e;
        fbVar.updateColors();
        TLRPC.WebPage webPage = fc7.q1(fc7Var) != null ? fc7.q1(fc7Var).webpage : null;
        String a = webPage != null ? webPage.url : ib.a(fc7Var);
        icd b2 = eb4.c().b(bm.L0(a, true));
        if (webPage != null) {
            String str5 = webPage.title;
            if (str5 != null) {
                textView4.setText(str5);
            } else {
                String str6 = webPage.site_name;
                if (str6 != null) {
                    textView4.setText(str6);
                }
            }
            z2 = z4;
            mf0Var2.c();
            if (b2 == null && (bitmap2 = b2.i) != null) {
                mf0Var2.setImageBitmap(bitmap2);
            } else if (webPage != null || (photo = webPage.photo) == null) {
                String charSequence6 = textView4.getText() != null ? "" : textView4.getText().toString();
                BreakIterator characterInstance3 = BreakIterator.getCharacterInstance();
                characterInstance3.setText(charSequence6);
                jp2 jp2Var3 = new jp2(p0c.Z(bm.M(6.0f), p0c.p1(0.1f, fbVar.s)), new db(fbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance3.first(), characterInstance3.next()), (byte) 0));
                int M4 = bm.M(28.0f);
                int M5 = bm.M(28.0f);
                jp2Var3.h = M4;
                jp2Var3.n = M5;
                mf0Var2.setImageDrawable(jp2Var3);
            } else {
                mf0Var2.j(gu5.i(uf4.y(photo.sizes, bm.M(32.0f), true, null, true), webPage.photo), bm.M(32.0f) + "_" + bm.M(32.0f), gu5.i(uf4.y(webPage.photo.sizes, bm.M(32.0f), true, null, false), webPage.photo), bm.M(32.0f) + "_" + bm.M(32.0f), 0, fc7Var);
            }
            fbVar.h.setVisibility(8);
            fbVar.n.setVisibility(!z3 ? 0 : 8);
            String a2 = webPage == null ? webPage.url : ib.a(fc7Var);
            Uri parse3 = Uri.parse(a2);
            a2 = s11.x(parse3, null, null, s11.a(parse3.getHost()), null);
            a2 = URLDecoder.decode(a2.replaceAll("\\+", "%2b"), "UTF-8");
            String str7 = dz0.p(a2);
            textView3.setText(str7);
            if (!TextUtils.isEmpty(charSequence5)) {
                textView4.setText(bm.y1(textView4.getText(), charSequence5, k0cVar2));
                textView3.setText(bm.y1(textView3.getText(), charSequence5, k0cVar2));
            }
            textView4.setText(sy3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
            textView3.setText(sy3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
            fbVar.r.a(z2, false);
            layoutParams4.rightMargin = bm.M(52.0f);
            fbVar.c.setLayoutParams(layoutParams4);
            fbVar.x = z;
            fbVar.setWillNotDraw(!z);
        }
        if (b2 != null) {
            if (!TextUtils.isEmpty(b2.c)) {
                textView4.setText(b2.c);
            } else if (!TextUtils.isEmpty(b2.d)) {
                textView4.setText(b2.d);
            }
            z2 = z4;
            mf0Var2.c();
            if (b2 == null) {
            }
            if (webPage != null) {
            }
            if (textView4.getText() != null) {
            }
            BreakIterator characterInstance32 = BreakIterator.getCharacterInstance();
            characterInstance32.setText(charSequence6);
            jp2 jp2Var32 = new jp2(p0c.Z(bm.M(6.0f), p0c.p1(0.1f, fbVar.s)), new db(fbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance32.first(), characterInstance32.next()), (byte) 0));
            int M42 = bm.M(28.0f);
            int M52 = bm.M(28.0f);
            jp2Var32.h = M42;
            jp2Var32.n = M52;
            mf0Var2.setImageDrawable(jp2Var32);
            fbVar.h.setVisibility(8);
            fbVar.n.setVisibility(!z3 ? 0 : 8);
            String a22 = webPage == null ? webPage.url : ib.a(fc7Var);
            Uri parse32 = Uri.parse(a22);
            a22 = s11.x(parse32, null, null, s11.a(parse32.getHost()), null);
            a22 = URLDecoder.decode(a22.replaceAll("\\+", "%2b"), "UTF-8");
            String str72 = dz0.p(a22);
            textView3.setText(str72);
            if (!TextUtils.isEmpty(charSequence5)) {
            }
            textView4.setText(sy3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
            textView3.setText(sy3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
            fbVar.r.a(z2, false);
            layoutParams4.rightMargin = bm.M(52.0f);
            fbVar.c.setLayoutParams(layoutParams4);
            fbVar.x = z;
            fbVar.setWillNotDraw(!z);
        }
        String str8 = Uri.parse(a).getHost().split("\\.")[r3.length - 2];
        StringBuilder sb2 = new StringBuilder();
        z2 = z4;
        sb2.append(str8.substring(0, 1).toUpperCase());
        sb2.append(str8.substring(1));
        textView4.setText(sb2.toString());
        mf0Var2.c();
        if (b2 == null) {
        }
        if (webPage != null) {
        }
        if (textView4.getText() != null) {
        }
        BreakIterator characterInstance322 = BreakIterator.getCharacterInstance();
        characterInstance322.setText(charSequence6);
        jp2 jp2Var322 = new jp2(p0c.Z(bm.M(6.0f), p0c.p1(0.1f, fbVar.s)), new db(fbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance322.first(), characterInstance322.next()), (byte) 0));
        int M422 = bm.M(28.0f);
        int M522 = bm.M(28.0f);
        jp2Var322.h = M422;
        jp2Var322.n = M522;
        mf0Var2.setImageDrawable(jp2Var322);
        fbVar.h.setVisibility(8);
        fbVar.n.setVisibility(!z3 ? 0 : 8);
        String a222 = webPage == null ? webPage.url : ib.a(fc7Var);
        Uri parse322 = Uri.parse(a222);
        a222 = s11.x(parse322, null, null, s11.a(parse322.getHost()), null);
        a222 = URLDecoder.decode(a222.replaceAll("\\+", "%2b"), "UTF-8");
        String str722 = dz0.p(a222);
        textView3.setText(str722);
        if (!TextUtils.isEmpty(charSequence5)) {
        }
        textView4.setText(sy3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
        textView3.setText(sy3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
        fbVar.r.a(z2, false);
        layoutParams4.rightMargin = bm.M(52.0f);
        fbVar.c.setLayoutParams(layoutParams4);
        fbVar.x = z;
        fbVar.setWillNotDraw(!z);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.I == ykcVar2.I && TextUtils.equals(ykcVar.n, ykcVar2.n);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new fb(context, k0cVar);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.I == ykcVar2.I && TextUtils.isEmpty(ykcVar.n) == TextUtils.isEmpty(ykcVar2.n);
    }
}
