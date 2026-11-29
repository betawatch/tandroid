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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class bb extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new bb());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:87|(1:89)(1:144)|90|(13:92|(1:94)(2:131|(1:133))|95|(5:123|(1:125)(1:130)|126|(1:128)|129)(1:99)|100|101|102|103|104|105|(1:107)|108|109)|134|135|136|137|138|(1:97)|123|(0)(0)|126|(0)|129|100|101|102|103|104|105|(0)|108|109) */
    /* JADX WARN: Can't wrap try/catch for region: R(36:3|(1:5)(1:84)|6|7|(1:9)(1:83)|10|(1:12)(1:82)|13|14|(17:16|(1:18)(2:62|(1:64))|19|20|(1:(5:54|(1:56)(1:61)|57|(1:59)|60)(1:53))(1:24)|25|(1:27)(1:49)|28|(1:30)(1:48)|31|32|33|34|35|(1:37)|38|39)|(23:66|(1:68)(2:69|(1:71))|19|20|(1:22)|(1:51)|54|(0)(0)|57|(0)|60|25|(0)(0)|28|(0)(0)|31|32|33|34|35|(0)|38|39)|72|73|74|75|76|20|(0)|(0)|54|(0)(0)|57|(0)|60|25|(0)(0)|28|(0)(0)|31|32|33|34|35|(0)|38|39) */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0356, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x035d, code lost:
    
        fd4.g(r0, true);
        r0 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0346, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0348, code lost:
    
        fd4.g(r0, false);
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
    
        fd4.g(r0, true);
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d0, code lost:
    
        fd4.g(r0, false);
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
    @Override // dbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        FrameLayout.LayoutParams layoutParams;
        Bitmap bitmap;
        boolean z2;
        TLRPC.Photo photo;
        Bitmap bitmap2;
        cb cbVar = (cb) view;
        Object obj = ebcVar.I;
        if (!(obj instanceof s67)) {
            if (obj instanceof n11) {
                n11 n11Var = (n11) obj;
                CharSequence charSequence = ebcVar.n;
                String charSequence2 = charSequence == null ? null : charSequence.toString();
                FrameLayout.LayoutParams layoutParams2 = cbVar.d;
                wqb wqbVar = cbVar.a;
                df0 df0Var = cbVar.b;
                TextView textView = cbVar.f;
                TextView textView2 = cbVar.e;
                cbVar.updateColors();
                String str = n11Var.c;
                e1d e1dVar = n11Var.d;
                if (e1dVar != null) {
                    if (!TextUtils.isEmpty(e1dVar.c)) {
                        textView2.setText(e1dVar.c);
                    } else if (!TextUtils.isEmpty(e1dVar.d)) {
                        textView2.setText(e1dVar.d);
                    }
                    layoutParams = layoutParams2;
                    if (e1dVar != null || (bitmap = e1dVar.i) == null) {
                        String charSequence3 = textView2.getText() == null ? "" : textView2.getText().toString();
                        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                        characterInstance.setText(charSequence3);
                        go2 go2Var = new go2(brb.b0(hm.L(6.0f), brb.p1(0.1f, cbVar.s)), new ab(cbVar, charSequence3.isEmpty() ? "" : charSequence3.substring(characterInstance.first(), characterInstance.next()), (byte) 1));
                        int L = hm.L(28.0f);
                        int L2 = hm.L(28.0f);
                        go2Var.h = L;
                        go2Var.n = L2;
                        df0Var.setImageDrawable(go2Var);
                    } else {
                        df0Var.setImageBitmap(bitmap);
                    }
                    cbVar.n.setVisibility(8);
                    Uri parse = Uri.parse(str);
                    String str2 = m11.x(parse, null, null, m11.a(parse.getHost()), null);
                    String str3 = URLDecoder.decode(str2.replaceAll("\\+", "%2b"), "UTF-8");
                    textView.setText(str3);
                    if (!TextUtils.isEmpty(charSequence2)) {
                        textView2.setText(hm.u1(textView2.getText(), charSequence2, wqbVar));
                        textView.setText(hm.u1(textView.getText(), charSequence2, wqbVar));
                    }
                    textView2.setText(uw3.m(textView2.getText(), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                    textView.setText(uw3.m(textView.getText(), textView.getPaint().getFontMetricsInt(), false, null, 0));
                    cbVar.h.setText(nd6.D0().o0().format(n11Var.b));
                    cbVar.r.a(false, false);
                    FrameLayout.LayoutParams layoutParams3 = layoutParams;
                    layoutParams3.rightMargin = hm.L(70.0f);
                    cbVar.c.setLayoutParams(layoutParams3);
                    cbVar.x = z;
                    cbVar.setWillNotDraw(!z);
                    return;
                }
                String str4 = Uri.parse(str).getHost().split("\\.")[r10.length - 2];
                StringBuilder sb = new StringBuilder();
                layoutParams = layoutParams2;
                sb.append(str4.substring(0, 1).toUpperCase());
                sb.append(str4.substring(1));
                textView2.setText(sb.toString());
                if (e1dVar != null) {
                }
                if (textView2.getText() == null) {
                }
                BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
                characterInstance2.setText(charSequence3);
                go2 go2Var2 = new go2(brb.b0(hm.L(6.0f), brb.p1(0.1f, cbVar.s)), new ab(cbVar, charSequence3.isEmpty() ? "" : charSequence3.substring(characterInstance2.first(), characterInstance2.next()), (byte) 1));
                int L3 = hm.L(28.0f);
                int L22 = hm.L(28.0f);
                go2Var2.h = L3;
                go2Var2.n = L22;
                df0Var.setImageDrawable(go2Var2);
                cbVar.n.setVisibility(8);
                Uri parse2 = Uri.parse(str);
                String str22 = m11.x(parse2, null, null, m11.a(parse2.getHost()), null);
                String str32 = URLDecoder.decode(str22.replaceAll("\\+", "%2b"), "UTF-8");
                textView.setText(str32);
                if (!TextUtils.isEmpty(charSequence2)) {
                }
                textView2.setText(uw3.m(textView2.getText(), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView.setText(uw3.m(textView.getText(), textView.getPaint().getFontMetricsInt(), false, null, 0));
                cbVar.h.setText(nd6.D0().o0().format(n11Var.b));
                cbVar.r.a(false, false);
                FrameLayout.LayoutParams layoutParams32 = layoutParams;
                layoutParams32.rightMargin = hm.L(70.0f);
                cbVar.c.setLayoutParams(layoutParams32);
                cbVar.x = z;
                cbVar.setWillNotDraw(!z);
                return;
            }
            return;
        }
        s67 s67Var = (s67) obj;
        boolean z3 = ebcVar.r;
        CharSequence charSequence4 = ebcVar.n;
        String charSequence5 = charSequence4 == null ? null : charSequence4.toString();
        boolean z4 = ebcVar.e;
        FrameLayout.LayoutParams layoutParams4 = cbVar.d;
        wqb wqbVar2 = cbVar.a;
        TextView textView3 = cbVar.f;
        df0 df0Var2 = cbVar.b;
        TextView textView4 = cbVar.e;
        cbVar.updateColors();
        TLRPC.WebPage webPage = s67.m1(s67Var) != null ? s67.m1(s67Var).webpage : null;
        String a = webPage != null ? webPage.url : fb.a(s67Var);
        e1d b2 = m94.c().b(hm.J0(a, true));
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
            df0Var2.b();
            if (b2 == null && (bitmap2 = b2.i) != null) {
                df0Var2.setImageBitmap(bitmap2);
            } else if (webPage != null || (photo = webPage.photo) == null) {
                String charSequence6 = textView4.getText() != null ? "" : textView4.getText().toString();
                BreakIterator characterInstance3 = BreakIterator.getCharacterInstance();
                characterInstance3.setText(charSequence6);
                go2 go2Var3 = new go2(brb.b0(hm.L(6.0f), brb.p1(0.1f, cbVar.s)), new ab(cbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance3.first(), characterInstance3.next()), (byte) 0));
                int L4 = hm.L(28.0f);
                int L5 = hm.L(28.0f);
                go2Var3.h = L4;
                go2Var3.n = L5;
                df0Var2.setImageDrawable(go2Var3);
            } else {
                df0Var2.j(ep5.i(ad4.w(photo.sizes, hm.L(32.0f), true, null, true), webPage.photo), hm.L(32.0f) + "_" + hm.L(32.0f), ep5.i(ad4.w(webPage.photo.sizes, hm.L(32.0f), true, null, false), webPage.photo), hm.L(32.0f) + "_" + hm.L(32.0f), 0, s67Var);
            }
            cbVar.h.setVisibility(8);
            cbVar.n.setVisibility(!z3 ? 0 : 8);
            String a2 = webPage == null ? webPage.url : fb.a(s67Var);
            Uri parse3 = Uri.parse(a2);
            a2 = m11.x(parse3, null, null, m11.a(parse3.getHost()), null);
            a2 = URLDecoder.decode(a2.replaceAll("\\+", "%2b"), "UTF-8");
            String str7 = yy0.p(a2);
            textView3.setText(str7);
            if (!TextUtils.isEmpty(charSequence5)) {
                textView4.setText(hm.u1(textView4.getText(), charSequence5, wqbVar2));
                textView3.setText(hm.u1(textView3.getText(), charSequence5, wqbVar2));
            }
            textView4.setText(uw3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
            textView3.setText(uw3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
            cbVar.r.a(z2, false);
            layoutParams4.rightMargin = hm.L(52.0f);
            cbVar.c.setLayoutParams(layoutParams4);
            cbVar.x = z;
            cbVar.setWillNotDraw(!z);
        }
        if (b2 != null) {
            if (!TextUtils.isEmpty(b2.c)) {
                textView4.setText(b2.c);
            } else if (!TextUtils.isEmpty(b2.d)) {
                textView4.setText(b2.d);
            }
            z2 = z4;
            df0Var2.b();
            if (b2 == null) {
            }
            if (webPage != null) {
            }
            if (textView4.getText() != null) {
            }
            BreakIterator characterInstance32 = BreakIterator.getCharacterInstance();
            characterInstance32.setText(charSequence6);
            go2 go2Var32 = new go2(brb.b0(hm.L(6.0f), brb.p1(0.1f, cbVar.s)), new ab(cbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance32.first(), characterInstance32.next()), (byte) 0));
            int L42 = hm.L(28.0f);
            int L52 = hm.L(28.0f);
            go2Var32.h = L42;
            go2Var32.n = L52;
            df0Var2.setImageDrawable(go2Var32);
            cbVar.h.setVisibility(8);
            cbVar.n.setVisibility(!z3 ? 0 : 8);
            String a22 = webPage == null ? webPage.url : fb.a(s67Var);
            Uri parse32 = Uri.parse(a22);
            a22 = m11.x(parse32, null, null, m11.a(parse32.getHost()), null);
            a22 = URLDecoder.decode(a22.replaceAll("\\+", "%2b"), "UTF-8");
            String str72 = yy0.p(a22);
            textView3.setText(str72);
            if (!TextUtils.isEmpty(charSequence5)) {
            }
            textView4.setText(uw3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
            textView3.setText(uw3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
            cbVar.r.a(z2, false);
            layoutParams4.rightMargin = hm.L(52.0f);
            cbVar.c.setLayoutParams(layoutParams4);
            cbVar.x = z;
            cbVar.setWillNotDraw(!z);
        }
        String str8 = Uri.parse(a).getHost().split("\\.")[r3.length - 2];
        StringBuilder sb2 = new StringBuilder();
        z2 = z4;
        sb2.append(str8.substring(0, 1).toUpperCase());
        sb2.append(str8.substring(1));
        textView4.setText(sb2.toString());
        df0Var2.b();
        if (b2 == null) {
        }
        if (webPage != null) {
        }
        if (textView4.getText() != null) {
        }
        BreakIterator characterInstance322 = BreakIterator.getCharacterInstance();
        characterInstance322.setText(charSequence6);
        go2 go2Var322 = new go2(brb.b0(hm.L(6.0f), brb.p1(0.1f, cbVar.s)), new ab(cbVar, charSequence6.isEmpty() ? "" : charSequence6.substring(characterInstance322.first(), characterInstance322.next()), (byte) 0));
        int L422 = hm.L(28.0f);
        int L522 = hm.L(28.0f);
        go2Var322.h = L422;
        go2Var322.n = L522;
        df0Var2.setImageDrawable(go2Var322);
        cbVar.h.setVisibility(8);
        cbVar.n.setVisibility(!z3 ? 0 : 8);
        String a222 = webPage == null ? webPage.url : fb.a(s67Var);
        Uri parse322 = Uri.parse(a222);
        a222 = m11.x(parse322, null, null, m11.a(parse322.getHost()), null);
        a222 = URLDecoder.decode(a222.replaceAll("\\+", "%2b"), "UTF-8");
        String str722 = yy0.p(a222);
        textView3.setText(str722);
        if (!TextUtils.isEmpty(charSequence5)) {
        }
        textView4.setText(uw3.m(textView4.getText(), textView4.getPaint().getFontMetricsInt(), false, null, 0));
        textView3.setText(uw3.m(textView3.getText(), textView3.getPaint().getFontMetricsInt(), false, null, 0));
        cbVar.r.a(z2, false);
        layoutParams4.rightMargin = hm.L(52.0f);
        cbVar.c.setLayoutParams(layoutParams4);
        cbVar.x = z;
        cbVar.setWillNotDraw(!z);
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.I == ebcVar2.I && TextUtils.equals(ebcVar.n, ebcVar2.n);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new cb(context, wqbVar);
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.I == ebcVar2.I && TextUtils.isEmpty(ebcVar.n) == TextUtils.isEmpty(ebcVar2.n);
    }
}
