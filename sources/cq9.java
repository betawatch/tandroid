// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class cq9 extends FrameLayout implements tue, zse {
    public yl9 H;
    public boolean I;
    public boolean J;
    public gl9 K;
    public String L;
    public int M;
    public pf9 N;
    public Drawable O;
    public ne4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public hm T;
    public int U;
    public int V;
    public boolean W;
    public final wue a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final ti8 e;
    public final gk9 f;
    public final gk9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public hm0 y;

    public cq9(Context context, wue wueVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        final byte b = 1;
        this.d0 = new Paint(1);
        this.a = wueVar;
        setPadding(pm.M(16.0f), pm.M(5.0f), pm.M(16.0f), pm.M(4.66f));
        final byte b2 = 0;
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        w8 w8Var = new w8(this, context);
        this.d = w8Var;
        w8Var.setGravity(8388627);
        w8Var.setPaddingRelative(pm.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, g2i.o(18, -2));
        ti8 ti8Var = new ti8(context, wueVar);
        this.e = ti8Var;
        ti8Var.setVisibility(8);
        ti8Var.setOnClickListener(new yp9(this, b2));
        linearLayout.addView(ti8Var, g2i.o(18, -2));
        gk9 gk9Var = new gk9(context, wueVar);
        this.f = gk9Var;
        gk9Var.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        gk9Var.setListener(new fx6((Object) this, (byte) 23));
        gk9Var.setDelegate(new vv3(this) { // from class: zp9
            public final /* synthetic */ cq9 b;

            {
                this.b = this;
            }

            @Override // vv3
            public final void l() {
                byte b3 = b2;
                cq9 cq9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!cq9Var.W && cq9Var.y != null) {
                            cq9Var.K();
                            cq9.b(cq9Var.y.b, cq9Var.f.getText());
                            yl9 yl9Var = cq9Var.H;
                            if (yl9Var != null) {
                                yl9Var.a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (cq9Var.y != null) {
                            cq9Var.v();
                            yl9 yl9Var2 = cq9Var.H;
                            if (yl9Var2 != null) {
                                yl9Var2.a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        gk9Var.setOnFocusChangeListener(new au0(this, (byte) 17));
        linearLayout.addView(gk9Var, g2i.l(1.0f, 0, -2));
        addView(linearLayout, g2i.e(-1, -2, 51));
        gk9 gk9Var2 = new gk9(context, wueVar);
        this.h = gk9Var2;
        gk9Var2.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(1.0f));
        gk9Var2.setAllowNewlines(false);
        gk9Var2.setInputType(147457);
        gk9Var2.setListener(new m59(this, (byte) 8));
        gk9Var2.setDelegate(new vv3(this) { // from class: zp9
            public final /* synthetic */ cq9 b;

            {
                this.b = this;
            }

            @Override // vv3
            public final void l() {
                byte b3 = b;
                cq9 cq9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!cq9Var.W && cq9Var.y != null) {
                            cq9Var.K();
                            cq9.b(cq9Var.y.b, cq9Var.f.getText());
                            yl9 yl9Var = cq9Var.H;
                            if (yl9Var != null) {
                                yl9Var.a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (cq9Var.y != null) {
                            cq9Var.v();
                            yl9 yl9Var2 = cq9Var.H;
                            if (yl9Var2 != null) {
                                yl9Var2.a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        gk9Var2.setVisibility(8);
        addView(gk9Var2, g2i.e(-1, -2, 51));
        I();
    }

    public static String E(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.charAt(0) == '/') {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (charAt == ' ' || charAt == '\n' || charAt == '\t') {
                        return null;
                    }
                }
                return str;
            }
        }
        return null;
    }

    public static void b(wjc wjcVar, CharSequence charSequence) {
        wjcVar.text = eq9.f(charSequence);
    }

    public static void c(wjc wjcVar, String str) {
        ssc sscVar = new ssc();
        sscVar.text_plain = str;
        wjcVar.text = sscVar;
    }

    private String getHint() {
        hm0 hm0Var = this.y;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof wkc) {
                return rf6.M0(hm0Var.p ? 2131753967 : 2131753983, null);
            }
            if (wjcVar instanceof xkc) {
                return rf6.M0(2131753982, null);
            }
            if (wjcVar instanceof ykc) {
                return rf6.M0(2131753981, null);
            }
            if (wjcVar instanceof zkc) {
                return rf6.M0(2131753980, null);
            }
            if (wjcVar instanceof alc) {
                return rf6.M0(2131753979, null);
            }
            if (wjcVar instanceof blc) {
                return rf6.M0(2131753978, null);
            }
            if (wjcVar instanceof llc) {
                return rf6.M0(2131753972, null);
            }
            if (wjcVar instanceof dkc) {
                return rf6.M0(2131753969, null);
            }
            if (wjcVar instanceof mlc) {
                return rf6.M0(2131753969, null);
            }
            if (hm0Var.q) {
                return rf6.M0(2131753968, null);
            }
        }
        return null;
    }

    public static void h(wjc wjcVar) {
        if (wjcVar instanceof dkc) {
            dkc dkcVar = (dkc) wjcVar;
            if (dkcVar.caption_text == null) {
                dkcVar.caption_text = new isc();
                return;
            }
            return;
        }
        if (wjcVar instanceof mlc) {
            mlc mlcVar = (mlc) wjcVar;
            if (mlcVar.caption_text == null) {
                mlcVar.caption_text = new isc();
            }
        }
    }

    public static urc i(wjc wjcVar) {
        if (wjcVar instanceof dkc) {
            return ((dkc) wjcVar).caption_text;
        }
        if (wjcVar instanceof mlc) {
            return ((mlc) wjcVar).caption_text;
        }
        return null;
    }

    public static boolean k(gk9 gk9Var, int i, int i2, int i3, int i4) {
        return gk9Var.length() == 0 && i3 >= i && i3 <= gk9Var.getWidth() + i && i4 >= i2 && i4 <= gk9Var.getHeight() + i2;
    }

    public static boolean n(wjc wjcVar) {
        return (wjcVar instanceof dkc) || (wjcVar instanceof mlc);
    }

    public static int p(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.equals("/img") || lowerCase.equals("/pic") || lowerCase.equals("/image") || lowerCase.equals("/picture") || lowerCase.equals("/photo")) {
            return 4;
        }
        if (lowerCase.equals("/vid") || lowerCase.equals("/video")) {
            return 5;
        }
        if (lowerCase.equals("/audio") || lowerCase.equals("/music")) {
            return 1;
        }
        if (lowerCase.equals("/map") || lowerCase.equals("/location") || lowerCase.equals("/loc")) {
            return 2;
        }
        if (lowerCase.equals("/latex") || lowerCase.equals("/equation") || lowerCase.equals("/math")) {
            return 3;
        }
        if (lowerCase.equals("/toggle") || lowerCase.equals("/details")) {
            return 6;
        }
        return lowerCase.equals("/button") ? 7 : 0;
    }

    public static h86 q(hm0 hm0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || hm0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new h86(new nkc(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new h86(u(charAt - '0'), hm0Var.c, hm0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new h86(new llc(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new h86(new tkc(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            dkc dkcVar = new dkc();
            dkcVar.caption_text = new isc();
            return new h86(dkcVar, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            mlc mlcVar = new mlc();
            mlcVar.caption_text = new isc();
            return new h86(mlcVar, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(ws7.E1);
            if (indexOf < 0) {
                indexOf = trim2.indexOf(88);
            }
            if (indexOf > 0) {
                try {
                    i2 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(0, indexOf).trim())));
                    try {
                        i3 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(indexOf + 1).trim())));
                    } catch (NumberFormatException unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i2 = 2;
                }
                i = i3;
                i3 = i2;
                return new h86(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new h86(t(i3, i), 0, 0);
    }

    public static h86 r(hm0 hm0Var, String str) {
        int length;
        char charAt;
        if (hm0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        wjc wjcVar = hm0Var.b;
        boolean z = wjcVar instanceof ilc;
        boolean z2 = (wjcVar instanceof wkc) || (wjcVar instanceof xkc) || (wjcVar instanceof ykc) || (wjcVar instanceof zkc) || (wjcVar instanceof alc) || (wjcVar instanceof blc);
        if (str.charAt(0) == '#' && (z || z2)) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (str.charAt(i3) != '#') {
                    return null;
                }
                i2++;
            }
            if (i2 < 1 || i2 > 6) {
                return null;
            }
            return new h86(u(i2), hm0Var.c, hm0Var.d);
        }
        if (!z) {
            return null;
        }
        if (hm0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                ilc ilcVar = new ilc();
                c(ilcVar, "");
                return new h86(ilcVar, 1, 0);
            }
            if (charAt2 == '|') {
                dkc dkcVar = new dkc();
                dkcVar.caption_text = new isc();
                return new h86(dkcVar, 0, 0);
            }
        }
        if (hm0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (hm0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (hm0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            ilc ilcVar2 = new ilc();
            c(ilcVar2, "");
            return new h86(ilcVar2, 1, 1);
        }
        if (hm0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new h86(new nkc(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new h86(new llc(), 0, 0);
        }
        return null;
    }

    public static h86 s(boolean z) {
        ilc ilcVar = new ilc();
        c(ilcVar, "");
        return new h86(ilcVar, 1, 0, true, z);
    }

    public static slc t(int i, int i2) {
        slc slcVar = new slc();
        slcVar.bordered = true;
        slcVar.striped = false;
        slcVar.title = new isc();
        slcVar.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            lmc lmcVar = new lmc();
            lmcVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                lmcVar.cells.add(gqe.f());
            }
            slcVar.rows.add(lmcVar);
        }
        return slcVar;
    }

    public static wjc u(int i) {
        switch (i) {
            case 1:
                return new wkc();
            case 2:
                return new xkc();
            case 3:
                return new ykc();
            case 4:
                return new zkc();
            case 5:
                return new alc();
            case 6:
                return new blc();
            default:
                return null;
        }
    }

    public static boolean x(gk9 gk9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = gk9Var.getLayout();
        if (layout != null && gk9Var.length() != 0) {
            int paddingLeft = i3 - (gk9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (gk9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = pm.M(24.0f);
                int max = Math.max(0, (gk9Var.getWidth() - gk9Var.getPaddingLeft()) - gk9Var.getPaddingRight());
                float f = M;
                float max2 = Math.max(0.0f, layout.getLineLeft(lineForVertical) - f);
                float min = Math.min(max, layout.getLineRight(lineForVertical) + f);
                float f2 = paddingLeft;
                if (f2 >= max2 && f2 <= min) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String y(wjc wjcVar) {
        if (wjcVar == null) {
            return null;
        }
        return eq9.l(wjcVar.text);
    }

    public static SpannableStringBuilder z(wjc wjcVar) {
        if (wjcVar == null) {
            return null;
        }
        return eq9.r(wjcVar.text, wjcVar, true);
    }

    public final void A() {
        this.f.P();
    }

    public final void B() {
        Runnable runnable = this.K;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.K = null;
        }
        hm0 hm0Var = this.y;
        byte b = 1;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if ((wjcVar instanceof llc) && !TextUtils.isEmpty(((llc) wjcVar).language)) {
                gl9 gl9Var = new gl9(this, b);
                this.K = gl9Var;
                postDelayed(gl9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (mk2 mk2Var : (mk2[]) text.getSpans(0, text.length(), mk2.class)) {
                text.removeSpan(mk2Var);
            }
        }
        this.L = null;
    }

    public final void C(rj9 rj9Var) {
        if (this.H == null || this.y == null || rj9Var == null) {
            return;
        }
        List<String> list = rj9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                this.H.c(this.y, p);
                return;
            }
            h86 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, of4.r(str, " "));
            }
            if (q != null) {
                this.H.d(this.y, (wjc) q.f, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        hm0 hm0Var = this.y;
        if (hm0Var != null && om9.H3(hm0Var.b) && qp8.B(editable)) {
            gk9 gk9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = gk9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((gk9Var.getTextSize() * 0.85f) / 1.2f));
            for (tx3 tx3Var : (tx3[]) editable.getSpans(0, editable.length(), tx3.class)) {
                tx3Var.b = 0.85f;
            }
            for (pn pnVar : (pn[]) editable.getSpans(0, editable.length(), pn.class)) {
                pnVar.replaceFontMetrics(fontMetricsInt);
                pnVar.setSize(max);
            }
        }
    }

    public final void F() {
        yl9 yl9Var;
        hm0 hm0Var = this.y;
        if (hm0Var == null || hm0Var.c <= 0 || (yl9Var = this.H) == null) {
            return;
        }
        int b = yl9Var.b(hm0Var);
        int a = this.H.a(this.y);
        hm0 hm0Var2 = this.y;
        if (hm0Var2.n) {
            b = hm0Var2.l <= 0 ? 0 : pm.M(((r0 - 1) << 4) + 10);
        }
        hm0 hm0Var3 = this.y;
        if (hm0Var3.o) {
            a = hm0Var3.m <= 0 ? 0 : pm.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        hm0 hm0Var = this.y;
        gk9 gk9Var = this.f;
        gk9 gk9Var2 = this.h;
        if (hm0Var != null && n(hm0Var.b) && (gk9Var.length() > 0 || gk9Var2.length() > 0)) {
            if (gk9Var2.getVisibility() != 0) {
                gk9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (gk9Var2.getVisibility() != 8) {
            if (gk9Var2.isFocused()) {
                gk9Var.requestFocus();
            }
            gk9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        gk9 gk9Var = this.f;
        if (gk9Var.getText() != null) {
            Editable text = gk9Var.getText();
            int i2 = -1;
            if (!m() || !((dkc) this.y.b).collapsed || (layout = gk9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                hm hmVar = this.T;
                if (hmVar != null) {
                    text.removeSpan(hmVar);
                }
                if (i2 >= 0) {
                    hm hmVar2 = this.T;
                    if (hmVar2 == null) {
                        hmVar2 = new hm(this, (byte) 2);
                        this.T = hmVar2;
                    }
                    text.setSpan(hmVar2, i2, i, 33);
                }
                this.W = false;
                this.U = i2;
                this.V = i;
            } catch (Throwable th) {
                this.W = false;
                throw th;
            }
        }
    }

    public final void I() {
        this.f.updateColors();
        gk9 gk9Var = this.h;
        if (gk9Var != null) {
            gk9Var.updateColors();
        }
        int i = ave.A6;
        wue wueVar = this.a;
        this.d.setTextColor(ave.u0(i, wueVar));
        if (this.O != null) {
            int u0 = ave.u0(ave.xi, wueVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        pf9 pf9Var = this.N;
        if (pf9Var != null) {
            a8i.a(pf9Var, wueVar);
        }
    }

    public final void J(wjc wjcVar, boolean z) {
        boolean z2 = wjcVar instanceof llc;
        LinearLayout linearLayout = this.s;
        if (!z2) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (linearLayout != null && z) {
            pm.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = ave.c6;
            bwe.R(linearLayout3, ave.W(ave.u0(i, this.a), pm.M(3.0f), pm.M(3.0f)), null, bwe.M(i), this.a);
            this.s.setPadding(pm.M(6.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
            addView(this.s, g2i.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, g2i.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, g2i.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            fs8 fs8Var = tk2.a;
            synchronized (fs8Var.a) {
                if (!fs8Var.f) {
                    fs8Var.b.execute(new zr8(fs8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new yp9(this, b));
            this.s.setOnLongClickListener(new aq9());
        }
        String str = ((llc) wjcVar).language;
        int i2 = ave.A6;
        ave.q1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, ave.u0(i2, this.a));
        xve K = bwe.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        wue wueVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = bwe.P(i3, -1, 2, f, wueVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        bwe.N(imageView2, 5, i3, -1, 2, f, wueVar, P, porterDuffColorFilter).h = mode;
        bwe.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(rf6.M0(2131753970, null));
        } else {
            textView2.setText(w77.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        hm0 hm0Var = this.y;
        boolean z = false;
        if (hm0Var != null && hm0Var.d > 0) {
            gk9 gk9Var = this.f;
            if (gk9Var.length() > 0 && (gk9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? pm.o() : null);
        hm0 hm0Var2 = this.y;
        if (hm0Var2 == null || hm0Var2.d <= 0) {
            return;
        }
        a(hm0Var2);
    }

    public final void a(hm0 hm0Var) {
        int f;
        int i;
        hm0 hm0Var2;
        int i2;
        int i3 = hm0Var.c;
        ti8 ti8Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            ti8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = pm.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (hm0Var.e) {
            w8Var.setVisibility(8);
            ti8Var.setVisibility(0);
            ((CheckBoxBase) ti8Var.b).f(-1, hm0Var.f, false);
            return;
        }
        ti8Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (hm0Var.d == 0) {
            f = pm.M(18.0f);
        } else {
            yl9 yl9Var = this.H;
            if (yl9Var != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = yl9Var.a.w3;
                int indexOf = arrayList.indexOf(hm0Var);
                if (indexOf < 0 || (i = hm0Var.c) <= 0 || hm0Var.d <= 0) {
                    f = zo6.f(10.0f, (int) Math.ceil(paint.measureText(loa.l(new StringBuilder(), hm0Var.d, "."))), pm.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        hm0 hm0Var3 = (hm0) arrayList.get(i4 - 1);
                        int i5 = hm0Var3.c;
                        if (i5 < i || (i5 == i && hm0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (hm0Var2 = (hm0) arrayList.get(i6)).c) >= i && (i2 != i || hm0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(pm.o());
                    float f2 = 0.0f;
                    while (i4 < i6) {
                        hm0 hm0Var4 = (hm0) arrayList.get(i4);
                        if (hm0Var4.c == i && hm0Var4.d > 0) {
                            f2 = Math.max(f2, paint2.measureText(hm0Var4.d + "."));
                        }
                        i4++;
                    }
                    f = zo6.f(10.0f, (int) Math.ceil(f2), pm.M(28.0f));
                }
            } else {
                int M = pm.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                f = zo6.f(10.0f, (int) Math.ceil(paint3.measureText(hm0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != f) {
            layoutParams2.width = f;
            w8Var.setLayoutParams(layoutParams2);
        }
        w8Var.setText(hm0Var.d == 0 ? "" : loa.l(new StringBuilder(), hm0Var.d, "."));
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(hm0 hm0Var, yl9 yl9Var, boolean z) {
        float f;
        float f2;
        hm0 hm0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = hm0Var;
        this.H = yl9Var;
        this.I = z;
        this.V = -1;
        this.U = -1;
        wjc wjcVar = hm0Var.b;
        gk9 gk9Var = this.f;
        gk9Var.setBlock(wjcVar);
        wjc wjcVar2 = hm0Var.b;
        int i = oia.S0;
        gk9Var.setCenterEmptyHint(false);
        gk9Var.setHint(getHint());
        gk9Var.setTextColorKey(ave.A6);
        gk9Var.setLineSpacing(0.0f, 1.0f);
        if (wjcVar2 instanceof llc) {
            f = 8.0f;
            setPadding(pm.M(16.0f), pm.M(31.0f), pm.M(16.0f), pm.M(19.0f));
            gk9Var.setInputType(655505);
            gk9Var.setAllowNewlines(true);
            gk9Var.setSoftEnterNewline(false);
            gk9Var.setGravity(8388659);
            gk9Var.setTextSize(1, i - 1);
            gk9Var.setTypeface(Typeface.MONOSPACE);
            gk9Var.setLineSpacing(gk9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            gk9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (wjcVar2 instanceof dkc) {
                gk9Var.setInputType(147457);
                gk9Var.setAllowNewlines(false);
                gk9Var.setSoftEnterNewline(false);
                gk9Var.setGravity(8388659);
                setPadding(pm.M(28.0f), pm.M(16.0f), pm.M(24.0f), pm.M(16.0f));
                gk9Var.setTextSize(1, Math.max(8, i - 2));
                gk9Var.setTypeface(null);
                gk9Var.setAccentHint(true);
            } else {
                if (!(wjcVar2 instanceof mlc)) {
                    gk9Var.setInputType(147457);
                    gk9Var.setAllowNewlines(false);
                    gk9Var.setSoftEnterNewline(false);
                    gk9Var.setGravity(8388659);
                    boolean z3 = wjcVar2 instanceof wkc;
                    boolean z4 = z3 || (wjcVar2 instanceof xkc) || (wjcVar2 instanceof ykc) || (wjcVar2 instanceof zkc) || (wjcVar2 instanceof alc) || (wjcVar2 instanceof blc);
                    f2 = 24.0f;
                    setPadding(pm.M(16.0f), pm.M(z4 ? 11.0f : 5.0f), pm.M(16.0f), pm.M(z4 ? 7.0f : 4.66f));
                    hm0 hm0Var3 = this.y;
                    if (hm0Var3 != null && hm0Var3.c > 0) {
                        int M = pm.M(16.0f);
                        yl9 yl9Var2 = this.H;
                        int b = yl9Var2 != null ? yl9Var2.b(this.y) : pm.M(8.0f);
                        int M2 = pm.M(16.0f);
                        yl9 yl9Var3 = this.H;
                        setPadding(M, b, M2, yl9Var3 != null ? yl9Var3.a(this.y) : pm.M(11.0f));
                    }
                    if (z3) {
                        gk9Var.setTextSize(1, i + 3);
                        gk9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (wjcVar2 instanceof xkc) {
                        gk9Var.setTextSize(1, i + 2);
                        gk9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (wjcVar2 instanceof ykc) {
                        gk9Var.setTextSize(1, i + 1);
                        gk9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (wjcVar2 instanceof zkc) {
                        gk9Var.setTextSize(1, i);
                        gk9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (wjcVar2 instanceof alc) {
                        gk9Var.setTextSize(1, i - 1);
                        gk9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (wjcVar2 instanceof blc) {
                        gk9Var.setTextSize(1, i - 2);
                        gk9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (wjcVar2 instanceof tkc) {
                        gk9Var.setTextSize(1, i - 2);
                        gk9Var.setTypeface(null);
                        gk9Var.setTextColorKey(ave.Jd);
                    } else {
                        gk9Var.setTextSize(1, (!(wjcVar2 instanceof ilc) || (hm0Var2 = this.y) == null || hm0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        gk9Var.setTypeface(null);
                    }
                    gk9Var.setAccentHint(false);
                    c = a8i.c(hm0Var);
                    int d = a8i.d(hm0Var);
                    if (c <= 0 || d > 0) {
                        z2 = hm0Var.b instanceof llc;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (hm0Var.n) {
                            paddingTop = (hm0Var.l <= 0 ? 0 : pm.M(((r7 - 1) << 4) + 10)) + (z2 ? pm.M(f2) : 0);
                        }
                        if (hm0Var.o) {
                            paddingBottom = hm0Var.m <= 0 ? 0 : pm.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += pm.M(f);
                            d += pm.M(f);
                        }
                        if (rf6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(hm0Var);
                    J(hm0Var.b, false);
                    if (!String.valueOf(gk9Var.getText()).equals(y(hm0Var.b))) {
                        SpannableStringBuilder z5 = z(hm0Var.b);
                        if (om9.H3(hm0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            eq9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            eq9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        gk9Var.setTextSilently(wx3.n(spannableStringBuilder, gk9Var.getPaint().getFontMetricsInt(), false, null, 0, om9.H3(hm0Var.b) ? 0.85f : 1.0f, 0));
                        D(gk9Var.getText());
                        gk9Var.f();
                        this.L = null;
                    }
                    D(gk9Var.getText());
                    K();
                    wjc wjcVar3 = hm0Var.b;
                    n = n(wjcVar3);
                    gk9 gk9Var2 = this.h;
                    if (n) {
                        gk9Var2.setVisibility(8);
                    } else {
                        h(wjcVar3);
                        gk9Var2.setTextSize(1, Math.max(8, oia.S0 - 2));
                        gk9Var2.setTypeface(pm.r1("fonts/rmedium.ttf"));
                        gk9Var2.setTextColorKey(ave.xi);
                        gk9Var2.setAccentHint(true);
                        gk9Var2.setHint(rf6.M0(2131753973, null));
                        if (wjcVar3 instanceof mlc) {
                            gk9Var2.setGravity(49);
                        } else {
                            gk9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(gk9Var2.getText()).equals(eq9.l(i(wjcVar3)))) {
                            gk9Var2.setTextSilently(wx3.m(eq9.r(i(wjcVar3), null, true), gk9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            gk9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                gk9Var.setInputType(147457);
                gk9Var.setAllowNewlines(false);
                gk9Var.setSoftEnterNewline(true);
                gk9Var.setGravity(49);
                gk9Var.setCenterEmptyHint(true);
                setPadding(pm.M(40.0f), pm.M(16.0f), pm.M(40.0f), pm.M(16.0f));
                gk9Var.setTextSize(1, Math.max(8, i - 2));
                gk9Var.setTypeface(pm.r1("fonts/ritalic.ttf"));
                gk9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = a8i.c(hm0Var);
        int d2 = a8i.d(hm0Var);
        if (c <= 0) {
        }
        z2 = hm0Var.b instanceof llc;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (hm0Var.n) {
        }
        if (hm0Var.o) {
        }
        if (z2) {
        }
        if (rf6.a0) {
        }
        a(hm0Var);
        J(hm0Var.b, false);
        if (!String.valueOf(gk9Var.getText()).equals(y(hm0Var.b))) {
        }
        D(gk9Var.getText());
        K();
        wjc wjcVar32 = hm0Var.b;
        n = n(wjcVar32);
        gk9 gk9Var22 = this.h;
        if (n) {
        }
        B();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0443 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0409  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        gk9 gk9Var;
        float f;
        ate textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        hm0 hm0Var = this.y;
        Paint paint = this.d0;
        LinearLayout linearLayout = this.b;
        wue wueVar = this.a;
        gk9 gk9Var2 = this.f;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof llc) {
                paint.setColor(ave.u0(ave.gl, wueVar));
                int c = a8i.c(this.y);
                int d = a8i.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = pm.M(16.0f) + c;
                    int M2 = pm.M(16.0f) + d;
                    i = rf6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!rf6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? pm.M(8.0f) : 0;
                gk9Var = gk9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, pm.M(7.0f), width, getHeight() - pm.M(7.0f), M3, M3, paint);
            } else {
                gk9Var = gk9Var2;
                if (wjcVar instanceof dkc) {
                    if (this.N == null) {
                        pf9 pf9Var = new pf9(this);
                        this.N = pf9Var;
                        pf9Var.a(null, null, null, this.a, 1);
                        a8i.a(this.N, wueVar);
                    }
                    RectF rectF = pm.P;
                    rectF.set(pm.M(16.0f), pm.M(8.0f), getWidth() - pm.M(16.0f), getHeight() - pm.M(8.0f));
                    float floor = (float) Math.floor(oia.U0 / 3.0f);
                    canvas3 = canvas;
                    this.N.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.N.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (wjcVar instanceof mlc) {
                        if (this.N == null) {
                            pf9 pf9Var2 = new pf9(this);
                            this.N = pf9Var2;
                            pf9Var2.a(null, null, null, this.a, 1);
                            a8i.a(this.N, wueVar);
                        }
                        if (this.O == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.O = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.xi, wueVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = gk9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + gk9Var.getPaddingLeft() + gk9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + gk9Var.getPaddingLeft() + gk9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (gk9Var.getHint() != null) {
                            float measureText = gk9Var.getPaint().measureText(gk9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + pm.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + pm.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        gk9 gk9Var3 = this.h;
                        if (gk9Var3.getVisibility() == 0) {
                            Layout layout2 = gk9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + gk9Var3.getPaddingLeft() + gk9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + gk9Var3.getPaddingLeft() + gk9Var3.getLeft());
                                }
                            } else if (gk9Var3.getHint() != null) {
                                float measureText2 = gk9Var3.getPaint().measureText(gk9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + pm.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + pm.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - pm.M(30.0f);
                            float M5 = pm.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(oia.U0 / 2.0f);
                            int M6 = pm.M(8.0f);
                            int height = getHeight() - pm.M(8.0f);
                            RectF rectF2 = pm.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.N.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.O.setBounds(pm.M(8.0f) + i4, pm.M(7.0f) + M6, this.O.getIntrinsicWidth() + pm.M(8.0f) + i4, this.O.getIntrinsicHeight() + pm.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.O.setBounds((i5 - pm.M(8.0f)) - this.O.getIntrinsicWidth(), (height - pm.M(7.0f)) - this.O.getIntrinsicHeight(), i5 - pm.M(8.0f), height - pm.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            if (this.c0) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = gk9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + gk9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + gk9Var.getPaddingLeft() + gk9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + gk9Var.getPaddingLeft() + gk9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + gk9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - pm.M(4.0f);
                                    paint.setColor(ave.q1(0.05f, ave.u0(ave.A6, wueVar)));
                                    canvas2.drawRoundRect(M7, height2 - pm.M(f), f2 + pm.M(4.0f), f3 + pm.M(f), pm.M(4.0f), pm.M(4.0f), paint);
                                }
                            }
                            yl9 yl9Var = this.H;
                            textSelectionHelper = yl9Var == null ? yl9Var.a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                f(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    kte kteVar = (kte) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(kteVar.getX(), kteVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.P == null) {
                                this.P = new ne4(this);
                            }
                            dkc dkcVar = (dkc) this.y.b;
                            int u0 = ave.u0(ave.xi, wueVar);
                            int M8 = pm.M(3.333f);
                            this.P.c(canvas2, this.Q, zo6.A(16.0f, getWidth(), M8), zo6.A(8.0f, getHeight(), M8), u0, dkcVar.collapsed, j());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            gk9Var = gk9Var2;
        }
        f = 2.0f;
        if (this.c0) {
        }
        yl9 yl9Var2 = this.H;
        if (yl9Var2 == null) {
        }
        if (textSelectionHelper != null) {
        }
        super.dispatchDraw(canvas);
        if (m()) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (j() && this.P != null) {
            boolean contains = this.Q.contains(motionEvent.getX(), motionEvent.getY());
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3 && this.R) {
                            this.R = false;
                            this.P.d(false);
                            return true;
                        }
                    } else if (this.R) {
                        this.P.d(contains);
                        return true;
                    }
                } else if (this.R) {
                    this.R = false;
                    this.P.d(false);
                    if (contains && m()) {
                        ((dkc) this.y.b).collapsed = !r6.collapsed;
                        H();
                        invalidate();
                        yl9 yl9Var = this.H;
                        if (yl9Var != null) {
                            om9 om9Var = yl9Var.a;
                            dl9 dl9Var = om9Var.U3;
                            if (dl9Var != null) {
                                dl9Var.g();
                            }
                            om9Var.s3.onContentChanged();
                        }
                    }
                    return true;
                }
            } else if (contains) {
                this.R = true;
                this.P.d(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e(int i, int i2) {
        Layout layout;
        if (j()) {
            gk9 gk9Var = this.h;
            if (gk9Var.getVisibility() == 0 && (layout = gk9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new ne4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + gk9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + gk9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + gk9Var.getPaddingTop() + measuredHeight;
                int M = pm.M(3.333f);
                float A = zo6.A(16.0f, i, M);
                this.P.getClass();
                float M2 = A - ((pm.M(23.66f) + r6.a) + (pm.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M;
                float M3 = i3 - pm.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + pm.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        Layout layout;
        gk9 gk9Var = this.f;
        Layout layout2 = gk9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new lp9(layout2, gk9Var.getPaddingLeft() + gk9Var.getLeft() + linearLayout.getLeft(), gk9Var.getPaddingTop() + gk9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        gk9 gk9Var2 = this.h;
        if (gk9Var2.getVisibility() != 0 || (layout = gk9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new lp9(layout, gk9Var2.getPaddingLeft() + gk9Var2.getLeft(), gk9Var2.getPaddingTop() + gk9Var2.getTop(), (byte) 2));
    }

    public final void g() {
        hm0 hm0Var = this.y;
        if (hm0Var != null) {
            h(hm0Var.b);
        }
        gk9 gk9Var = this.h;
        if (gk9Var.getVisibility() != 0) {
            gk9Var.setVisibility(0);
            requestLayout();
        }
        gk9Var.P();
        gk9Var.setSelection(gk9Var.length());
    }

    public gk9 getAuthorEditText() {
        return this.h;
    }

    public gk9 getEditText() {
        return this.f;
    }

    public hm0 getRow() {
        return this.y;
    }

    public ro4 getStyleDelegate() {
        return this.f;
    }

    public final boolean j() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        hm0 hm0Var = this.y;
        return hm0Var != null && (hm0Var.b instanceof dkc);
    }

    public final void o(boolean z) {
        yl9 yl9Var;
        this.f.setHint(getHint());
        if (z || (yl9Var = this.H) == null) {
            return;
        }
        yl9Var.a.s3.o(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        gk9 gk9Var = this.h;
        if (gk9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        gk9Var.layout(paddingLeft, measuredHeight, gk9Var.getMeasuredWidth() + paddingLeft, gk9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        gk9 gk9Var = this.h;
        if (gk9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        gk9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + gk9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
        int e = e(size, paddingBottom);
        this.S = e;
        setMeasuredDimension(size, paddingBottom + e);
    }

    public void setLocked(boolean z) {
        this.f.setLocked(z);
        this.h.setLocked(z);
    }

    public void setShowCommandBackground(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        invalidate();
    }

    @Override // tue
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof wk9) {
                ((wk9) getBackground()).a(ave.u0(ave.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v() {
        hm0 hm0Var = this.y;
        if (hm0Var == null || !n(hm0Var.b)) {
            return;
        }
        wjc wjcVar = this.y.b;
        urc f = eq9.f(this.h.getText());
        if (wjcVar instanceof dkc) {
            ((dkc) wjcVar).caption_text = f;
        } else if (wjcVar instanceof mlc) {
            ((mlc) wjcVar).caption_text = f;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        ne4 ne4Var = this.P;
        if (ne4Var != null) {
            return drawable == ((wo) ne4Var.e) || drawable == ((n69) ne4Var.f);
        }
        return false;
    }

    public final void w() {
        hm0 hm0Var = this.y;
        if (hm0Var != null) {
            b(hm0Var.b, this.f.getText());
        }
    }
}
