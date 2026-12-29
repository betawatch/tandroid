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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class bw9 extends FrameLayout implements rle, xje {
    public yv9 H;
    public boolean I;
    public boolean J;
    public xq9 K;
    public String L;
    public int M;
    public al9 N;
    public Drawable O;
    public rg4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public fm T;
    public int U;
    public int V;
    public boolean W;
    public final ule a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final u8 d;
    public final Paint d0;
    public final vv8 e;
    public final wp9 f;
    public final wp9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public nm0 y;

    public bw9(Context context, ule uleVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        final byte b = 1;
        this.d0 = new Paint(1);
        this.a = uleVar;
        setPadding(nm.M(16.0f), nm.M(5.0f), nm.M(16.0f), nm.M(4.66f));
        final byte b2 = 0;
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        u8 u8Var = new u8(this, context);
        this.d = u8Var;
        u8Var.setGravity(8388627);
        u8Var.setPaddingRelative(nm.M(6.0f), 0, 0, 0);
        u8Var.setSingleLine(true);
        u8Var.setIncludeFontPadding(false);
        u8Var.setTextSize(1, 16.0f);
        linearLayout.addView(u8Var, euh.o(18, -2));
        vv8 vv8Var = new vv8(context, uleVar);
        this.e = vv8Var;
        vv8Var.setVisibility(8);
        vv8Var.setOnClickListener(new tv9(this, b2));
        linearLayout.addView(vv8Var, euh.o(18, -2));
        wp9 wp9Var = new wp9(context, uleVar);
        this.f = wp9Var;
        wp9Var.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        wp9Var.setListener(new wv9(this));
        wp9Var.setDelegate(new mx3(this) { // from class: uv9
            public final /* synthetic */ bw9 b;

            {
                this.b = this;
            }

            @Override // mx3
            public final void l() {
                byte b3 = b2;
                bw9 bw9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!bw9Var.W && bw9Var.y != null) {
                            bw9Var.K();
                            bw9.b(bw9Var.y.b, bw9Var.f.getText());
                            yv9 yv9Var = bw9Var.H;
                            if (yv9Var != null) {
                                ((pr9) yv9Var).a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (bw9Var.y != null) {
                            bw9Var.v();
                            yv9 yv9Var2 = bw9Var.H;
                            if (yv9Var2 != null) {
                                ((pr9) yv9Var2).a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        wp9Var.setOnFocusChangeListener(new lu0(this, (byte) 17));
        linearLayout.addView(wp9Var, euh.l(1.0f, 0, -2));
        addView(linearLayout, euh.e(-1, -2, 51));
        wp9 wp9Var2 = new wp9(context, uleVar);
        this.h = wp9Var2;
        wp9Var2.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(1.0f));
        wp9Var2.setAllowNewlines(false);
        wp9Var2.setInputType(147457);
        wp9Var2.setListener(new xv9(this));
        wp9Var2.setDelegate(new mx3(this) { // from class: uv9
            public final /* synthetic */ bw9 b;

            {
                this.b = this;
            }

            @Override // mx3
            public final void l() {
                byte b3 = b;
                bw9 bw9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!bw9Var.W && bw9Var.y != null) {
                            bw9Var.K();
                            bw9.b(bw9Var.y.b, bw9Var.f.getText());
                            yv9 yv9Var = bw9Var.H;
                            if (yv9Var != null) {
                                ((pr9) yv9Var).a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (bw9Var.y != null) {
                            bw9Var.v();
                            yv9 yv9Var2 = bw9Var.H;
                            if (yv9Var2 != null) {
                                ((pr9) yv9Var2).a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        wp9Var2.setVisibility(8);
        addView(wp9Var2, euh.e(-1, -2, 51));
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

    public static void b(TL_iv.PageBlock pageBlock, CharSequence charSequence) {
        pageBlock.text = dw9.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    public static void g(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
            if (pageblockblockquote.caption == null) {
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
            if (pageblockpullquote.caption == null) {
                pageblockpullquote.caption = new TL_iv.textEmpty();
            }
        }
    }

    private String getHint() {
        nm0 nm0Var = this.y;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return fj6.M0(nm0Var.p ? 2131753967 : 2131753983, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return fj6.M0(2131753982, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return fj6.M0(2131753981, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return fj6.M0(2131753980, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return fj6.M0(2131753979, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return fj6.M0(2131753978, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return fj6.M0(2131753972, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return fj6.M0(2131753969, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return fj6.M0(2131753969, null);
            }
            if (nm0Var.q) {
                return fj6.M0(2131753968, null);
            }
        }
        return null;
    }

    public static TL_iv.RichText i(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return ((TL_iv.pageBlockPullquote) pageBlock).caption;
        }
        return null;
    }

    public static boolean k(wp9 wp9Var, int i, int i2, int i3, int i4) {
        return wp9Var.length() == 0 && i3 >= i && i3 <= wp9Var.getWidth() + i && i4 >= i2 && i4 <= wp9Var.getHeight() + i2;
    }

    public static boolean n(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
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

    public static aw9 q(nm0 nm0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || nm0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new aw9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new aw9(u(charAt - '0'), nm0Var.c, nm0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new aw9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new aw9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new aw9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new aw9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(ex7.E1);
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
                return new aw9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new aw9(t(i3, i), 0, 0);
    }

    public static aw9 r(nm0 nm0Var, String str) {
        int length;
        char charAt;
        if (nm0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = nm0Var.b;
        boolean z = pageBlock instanceof TL_iv.pageBlockParagraph;
        boolean z2 = (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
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
            return new aw9(u(i2), nm0Var.c, nm0Var.d);
        }
        if (!z) {
            return null;
        }
        if (nm0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new aw9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new aw9(pageblockblockquote, 0, 0);
            }
        }
        if (nm0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (nm0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (nm0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new aw9(pageblockparagraph2, 1, 1);
        }
        if (nm0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new aw9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new aw9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static aw9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new aw9(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            jkc jkcVar = new jkc();
            jkcVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                jkcVar.cells.add(dhe.f());
            }
            pageblocktable.rows.add(jkcVar);
        }
        return pageblocktable;
    }

    public static TL_iv.PageBlock u(int i) {
        switch (i) {
            case 1:
                return new TL_iv.pageBlockHeading1();
            case 2:
                return new TL_iv.pageBlockHeading2();
            case 3:
                return new TL_iv.pageBlockHeading3();
            case 4:
                return new TL_iv.pageBlockHeading4();
            case 5:
                return new TL_iv.pageBlockHeading5();
            case 6:
                return new TL_iv.pageBlockHeading6();
            default:
                return null;
        }
    }

    public static boolean x(wp9 wp9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = wp9Var.getLayout();
        if (layout != null && wp9Var.length() != 0) {
            int paddingLeft = i3 - (wp9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (wp9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = nm.M(24.0f);
                int max = Math.max(0, (wp9Var.getWidth() - wp9Var.getPaddingLeft()) - wp9Var.getPaddingRight());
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

    public static String y(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return dw9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return dw9.r(pageBlock.text, pageBlock, true);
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
        nm0 nm0Var = this.y;
        byte b = 1;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                xq9 xq9Var = new xq9(this, b);
                this.K = xq9Var;
                postDelayed(xq9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (zl2 zl2Var : (zl2[]) text.getSpans(0, text.length(), zl2.class)) {
                text.removeSpan(zl2Var);
            }
        }
        this.L = null;
    }

    public final void C(ep9 ep9Var) {
        if (this.H == null || this.y == null || ep9Var == null) {
            return;
        }
        List<String> list = ep9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((pr9) this.H).c(this.y, p);
                return;
            }
            aw9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, sh4.q(str, " "));
            }
            if (q != null) {
                ((pr9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        nm0 nm0Var = this.y;
        if (nm0Var != null && fs9.H3(nm0Var.b) && nu8.B(editable)) {
            wp9 wp9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = wp9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((wp9Var.getTextSize() * 0.85f) / 1.2f));
            for (lz3 lz3Var : (lz3[]) editable.getSpans(0, editable.length(), lz3.class)) {
                lz3Var.b = 0.85f;
            }
            for (nn nnVar : (nn[]) editable.getSpans(0, editable.length(), nn.class)) {
                nnVar.replaceFontMetrics(fontMetricsInt);
                nnVar.setSize(max);
            }
        }
    }

    public final void F() {
        yv9 yv9Var;
        nm0 nm0Var = this.y;
        if (nm0Var == null || nm0Var.c <= 0 || (yv9Var = this.H) == null) {
            return;
        }
        int b = ((pr9) yv9Var).b(nm0Var);
        int a = ((pr9) this.H).a(this.y);
        nm0 nm0Var2 = this.y;
        if (nm0Var2.n) {
            b = nm0Var2.l <= 0 ? 0 : nm.M(((r0 - 1) << 4) + 10);
        }
        nm0 nm0Var3 = this.y;
        if (nm0Var3.o) {
            a = nm0Var3.m <= 0 ? 0 : nm.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        nm0 nm0Var = this.y;
        wp9 wp9Var = this.f;
        wp9 wp9Var2 = this.h;
        if (nm0Var != null && n(nm0Var.b) && (wp9Var.length() > 0 || wp9Var2.length() > 0)) {
            if (wp9Var2.getVisibility() != 0) {
                wp9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (wp9Var2.getVisibility() != 8) {
            if (wp9Var2.isFocused()) {
                wp9Var.requestFocus();
            }
            wp9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        wp9 wp9Var = this.f;
        if (wp9Var.getText() != null) {
            Editable text = wp9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = wp9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                fm fmVar = this.T;
                if (fmVar != null) {
                    text.removeSpan(fmVar);
                }
                if (i2 >= 0) {
                    fm fmVar2 = this.T;
                    if (fmVar2 == null) {
                        fmVar2 = new fm(this, (byte) 2);
                        this.T = fmVar2;
                    }
                    text.setSpan(fmVar2, i2, i, 33);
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
        wp9 wp9Var = this.h;
        if (wp9Var != null) {
            wp9Var.updateColors();
        }
        int i = yle.A6;
        ule uleVar = this.a;
        this.d.setTextColor(yle.u0(i, uleVar));
        if (this.O != null) {
            int u0 = yle.u0(yle.xi, uleVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        al9 al9Var = this.N;
        if (al9Var != null) {
            zzh.a(al9Var, uleVar);
        }
    }

    public final void J(TL_iv.PageBlock pageBlock, boolean z) {
        boolean z2 = pageBlock instanceof TL_iv.pageBlockPreformatted;
        LinearLayout linearLayout = this.s;
        if (!z2) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (linearLayout != null && z) {
            nm.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = yle.c6;
            ane.R(linearLayout3, yle.W(yle.u0(i, this.a), nm.M(3.0f), nm.M(3.0f)), null, ane.M(i), this.a);
            this.s.setPadding(nm.M(6.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
            addView(this.s, euh.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, euh.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, euh.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            ex8 ex8Var = gm2.a;
            synchronized (ex8Var.a) {
                if (!ex8Var.f) {
                    ex8Var.b.execute(new yw8(ex8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new tv9(this, b));
            this.s.setOnLongClickListener(new vv9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = yle.A6;
        yle.q1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, yle.u0(i2, this.a));
        wme K = ane.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        ule uleVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = ane.P(i3, -1, 2, f, uleVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        ane.N(imageView2, 5, i3, -1, 2, f, uleVar, P, porterDuffColorFilter).h = mode;
        ane.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(fj6.M0(2131753970, null));
        } else {
            textView2.setText(zb7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        nm0 nm0Var = this.y;
        boolean z = false;
        if (nm0Var != null && nm0Var.d > 0) {
            wp9 wp9Var = this.f;
            if (wp9Var.length() > 0 && (wp9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? nm.o() : null);
        nm0 nm0Var2 = this.y;
        if (nm0Var2 == null || nm0Var2.d <= 0) {
            return;
        }
        a(nm0Var2);
    }

    public final void a(nm0 nm0Var) {
        int e;
        int i;
        nm0 nm0Var2;
        int i2;
        int i3 = nm0Var.c;
        vv8 vv8Var = this.e;
        u8 u8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            u8Var.setVisibility(8);
            vv8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = nm.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (nm0Var.e) {
            u8Var.setVisibility(8);
            vv8Var.setVisibility(0);
            ((CheckBoxBase) vv8Var.b).f(-1, nm0Var.f, false);
            return;
        }
        vv8Var.setVisibility(8);
        u8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) u8Var.getLayoutParams();
        if (nm0Var.d == 0) {
            e = nm.M(18.0f);
        } else {
            yv9 yv9Var = this.H;
            if (yv9Var != null) {
                TextPaint paint = u8Var.getPaint();
                ArrayList arrayList = ((pr9) yv9Var).a.w3;
                int indexOf = arrayList.indexOf(nm0Var);
                if (indexOf < 0 || (i = nm0Var.c) <= 0 || nm0Var.d <= 0) {
                    e = zt6.e(10.0f, (int) Math.ceil(paint.measureText(mob.k(new StringBuilder(), nm0Var.d, "."))), nm.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        nm0 nm0Var3 = (nm0) arrayList.get(i4 - 1);
                        int i5 = nm0Var3.c;
                        if (i5 < i || (i5 == i && nm0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (nm0Var2 = (nm0) arrayList.get(i6)).c) >= i && (i2 != i || nm0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(nm.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        nm0 nm0Var4 = (nm0) arrayList.get(i4);
                        if (nm0Var4.c == i && nm0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(nm0Var4.d + "."));
                        }
                        i4++;
                    }
                    e = zt6.e(10.0f, (int) Math.ceil(f), nm.M(28.0f));
                }
            } else {
                int M = nm.M(28.0f);
                TextPaint paint3 = u8Var.getPaint();
                e = zt6.e(10.0f, (int) Math.ceil(paint3.measureText(nm0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            u8Var.setLayoutParams(layoutParams2);
        }
        u8Var.setText(nm0Var.d == 0 ? "" : mob.k(new StringBuilder(), nm0Var.d, "."));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.xi));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0292  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(nm0 nm0Var, yv9 yv9Var, boolean z) {
        float f;
        float f2;
        nm0 nm0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = nm0Var;
        this.H = yv9Var;
        this.I = z;
        this.V = -1;
        this.U = -1;
        TL_iv.PageBlock pageBlock = nm0Var.b;
        wp9 wp9Var = this.f;
        wp9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = nm0Var.b;
        int i = apa.S0;
        wp9Var.setCenterEmptyHint(false);
        wp9Var.setHint(getHint());
        wp9Var.setTextColorKey(yle.A6);
        wp9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(nm.M(16.0f), nm.M(31.0f), nm.M(16.0f), nm.M(19.0f));
            wp9Var.setInputType(655505);
            wp9Var.setAllowNewlines(true);
            wp9Var.setSoftEnterNewline(false);
            wp9Var.setGravity(8388659);
            wp9Var.setTextSize(1, i - 1);
            wp9Var.setTypeface(Typeface.MONOSPACE);
            wp9Var.setLineSpacing(wp9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            wp9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                wp9Var.setInputType(147457);
                wp9Var.setAllowNewlines(false);
                wp9Var.setSoftEnterNewline(false);
                wp9Var.setGravity(8388659);
                setPadding(nm.M(28.0f), nm.M(16.0f), nm.M(24.0f), nm.M(16.0f));
                wp9Var.setTextSize(1, Math.max(8, i - 2));
                wp9Var.setTypeface(null);
                wp9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    wp9Var.setInputType(147457);
                    wp9Var.setAllowNewlines(false);
                    wp9Var.setSoftEnterNewline(false);
                    wp9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(nm.M(16.0f), nm.M(z4 ? 11.0f : 5.0f), nm.M(16.0f), nm.M(z4 ? 7.0f : 4.66f));
                    nm0 nm0Var3 = this.y;
                    if (nm0Var3 != null && nm0Var3.c > 0) {
                        int M = nm.M(16.0f);
                        yv9 yv9Var2 = this.H;
                        int b = yv9Var2 != null ? ((pr9) yv9Var2).b(this.y) : nm.M(8.0f);
                        int M2 = nm.M(16.0f);
                        yv9 yv9Var3 = this.H;
                        setPadding(M, b, M2, yv9Var3 != null ? ((pr9) yv9Var3).a(this.y) : nm.M(11.0f));
                    }
                    if (z3) {
                        wp9Var.setTextSize(1, i + 3);
                        wp9Var.setTypeface(nm.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        wp9Var.setTextSize(1, i + 2);
                        wp9Var.setTypeface(nm.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        wp9Var.setTextSize(1, i + 1);
                        wp9Var.setTypeface(nm.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        wp9Var.setTextSize(1, i);
                        wp9Var.setTypeface(nm.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        wp9Var.setTextSize(1, i - 1);
                        wp9Var.setTypeface(nm.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        wp9Var.setTextSize(1, i - 2);
                        wp9Var.setTypeface(nm.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        wp9Var.setTextSize(1, i - 2);
                        wp9Var.setTypeface(null);
                        wp9Var.setTextColorKey(yle.Jd);
                    } else {
                        wp9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (nm0Var2 = this.y) == null || nm0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        wp9Var.setTypeface(null);
                    }
                    wp9Var.setAccentHint(false);
                    c = zzh.c(nm0Var);
                    int d = zzh.d(nm0Var);
                    if (c <= 0 || d > 0) {
                        z2 = nm0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (nm0Var.n) {
                            paddingTop = (nm0Var.l <= 0 ? 0 : nm.M(((r7 - 1) << 4) + 10)) + (z2 ? nm.M(f2) : 0);
                        }
                        if (nm0Var.o) {
                            paddingBottom = nm0Var.m <= 0 ? 0 : nm.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += nm.M(f);
                            d += nm.M(f);
                        }
                        if (fj6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(nm0Var);
                    J(nm0Var.b, false);
                    if (!String.valueOf(wp9Var.getText()).equals(y(nm0Var.b))) {
                        SpannableStringBuilder z5 = z(nm0Var.b);
                        if (fs9.H3(nm0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            dw9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            dw9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        wp9Var.setTextSilently(oz3.n(spannableStringBuilder, wp9Var.getPaint().getFontMetricsInt(), false, null, 0, fs9.H3(nm0Var.b) ? 0.85f : 1.0f, 0));
                        D(wp9Var.getText());
                        wp9Var.f();
                        this.L = null;
                    }
                    D(wp9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = nm0Var.b;
                    n = n(pageBlock3);
                    wp9 wp9Var2 = this.h;
                    if (n) {
                        wp9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        wp9Var2.setTextSize(1, Math.max(8, apa.S0 - 2));
                        wp9Var2.setTypeface(nm.r1("fonts/rmedium.ttf"));
                        wp9Var2.setTextColorKey(yle.xi);
                        wp9Var2.setAccentHint(true);
                        wp9Var2.setHint(fj6.M0(2131753973, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            wp9Var2.setGravity(49);
                        } else {
                            wp9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(wp9Var2.getText()).equals(dw9.l(i(pageBlock3)))) {
                            wp9Var2.setTextSilently(oz3.m(dw9.r(i(pageBlock3), null, true), wp9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            wp9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                wp9Var.setInputType(147457);
                wp9Var.setAllowNewlines(false);
                wp9Var.setSoftEnterNewline(true);
                wp9Var.setGravity(49);
                wp9Var.setCenterEmptyHint(true);
                setPadding(nm.M(40.0f), nm.M(16.0f), nm.M(40.0f), nm.M(16.0f));
                wp9Var.setTextSize(1, Math.max(8, i - 2));
                wp9Var.setTypeface(nm.r1("fonts/ritalic.ttf"));
                wp9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = zzh.c(nm0Var);
        int d2 = zzh.d(nm0Var);
        if (c <= 0) {
        }
        z2 = nm0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (nm0Var.n) {
        }
        if (nm0Var.o) {
        }
        if (z2) {
        }
        if (fj6.a0) {
        }
        a(nm0Var);
        J(nm0Var.b, false);
        if (!String.valueOf(wp9Var.getText()).equals(y(nm0Var.b))) {
        }
        D(wp9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = nm0Var.b;
        n = n(pageBlock32);
        wp9 wp9Var22 = this.h;
        if (n) {
        }
        B();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0445 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x040b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wp9 wp9Var;
        float f;
        yje textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        nm0 nm0Var = this.y;
        Paint paint = this.d0;
        LinearLayout linearLayout = this.b;
        ule uleVar = this.a;
        wp9 wp9Var2 = this.f;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(yle.u0(yle.gl, uleVar));
                int c = zzh.c(this.y);
                int d = zzh.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = nm.M(16.0f) + c;
                    int M2 = nm.M(16.0f) + d;
                    i = fj6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!fj6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? nm.M(8.0f) : 0;
                wp9Var = wp9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, nm.M(7.0f), width, getHeight() - nm.M(7.0f), M3, M3, paint);
            } else {
                wp9Var = wp9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.N == null) {
                        al9 al9Var = new al9(this);
                        this.N = al9Var;
                        al9Var.a(null, null, null, this.a, 1);
                        zzh.a(this.N, uleVar);
                    }
                    RectF rectF = nm.P;
                    rectF.set(nm.M(16.0f), nm.M(8.0f), getWidth() - nm.M(16.0f), getHeight() - nm.M(8.0f));
                    float floor = (float) Math.floor(apa.U0 / 3.0f);
                    canvas3 = canvas;
                    this.N.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.N.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.N == null) {
                            al9 al9Var2 = new al9(this);
                            this.N = al9Var2;
                            al9Var2.a(null, null, null, this.a, 1);
                            zzh.a(this.N, uleVar);
                        }
                        if (this.O == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.O = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.xi, uleVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = wp9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + wp9Var.getPaddingLeft() + wp9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + wp9Var.getPaddingLeft() + wp9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (wp9Var.getHint() != null) {
                            float measureText = wp9Var.getPaint().measureText(wp9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + nm.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + nm.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        wp9 wp9Var3 = this.h;
                        if (wp9Var3.getVisibility() == 0) {
                            Layout layout2 = wp9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + wp9Var3.getPaddingLeft() + wp9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + wp9Var3.getPaddingLeft() + wp9Var3.getLeft());
                                }
                            } else if (wp9Var3.getHint() != null) {
                                float measureText2 = wp9Var3.getPaint().measureText(wp9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + nm.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + nm.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - nm.M(30.0f);
                            float M5 = nm.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(apa.U0 / 2.0f);
                            int M6 = nm.M(8.0f);
                            int height = getHeight() - nm.M(8.0f);
                            RectF rectF2 = nm.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.N.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.O.setBounds(nm.M(8.0f) + i4, nm.M(7.0f) + M6, this.O.getIntrinsicWidth() + nm.M(8.0f) + i4, this.O.getIntrinsicHeight() + nm.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.O.setBounds((i5 - nm.M(8.0f)) - this.O.getIntrinsicWidth(), (height - nm.M(7.0f)) - this.O.getIntrinsicHeight(), i5 - nm.M(8.0f), height - nm.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            if (this.c0) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = wp9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + wp9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + wp9Var.getPaddingLeft() + wp9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + wp9Var.getPaddingLeft() + wp9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + wp9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - nm.M(4.0f);
                                    paint.setColor(yle.q1(0.05f, yle.u0(yle.A6, uleVar)));
                                    canvas2.drawRoundRect(M7, height2 - nm.M(f), f2 + nm.M(4.0f), f3 + nm.M(f), nm.M(4.0f), nm.M(4.0f), paint);
                                }
                            }
                            yv9 yv9Var = this.H;
                            textSelectionHelper = yv9Var == null ? ((pr9) yv9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                h(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    ike ikeVar = (ike) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(ikeVar.getX(), ikeVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.P == null) {
                                this.P = new rg4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int u0 = yle.u0(yle.xi, uleVar);
                            int M8 = nm.M(3.333f);
                            this.P.c(canvas2, this.Q, zt6.A(16.0f, getWidth(), M8), zt6.A(8.0f, getHeight(), M8), u0, pageblockblockquote.collapsed, j());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            wp9Var = wp9Var2;
        }
        f = 2.0f;
        if (this.c0) {
        }
        yv9 yv9Var2 = this.H;
        if (yv9Var2 == null) {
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
                        ((TL_iv.pageBlockBlockquote) this.y.b).collapsed = !r6.collapsed;
                        H();
                        invalidate();
                        yv9 yv9Var = this.H;
                        if (yv9Var != null) {
                            fs9 fs9Var = ((pr9) yv9Var).a;
                            uq9 uq9Var = fs9Var.U3;
                            if (uq9Var != null) {
                                uq9Var.g();
                            }
                            fs9Var.s3.onContentChanged();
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
            wp9 wp9Var = this.h;
            if (wp9Var.getVisibility() == 0 && (layout = wp9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new rg4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + wp9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + wp9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + wp9Var.getPaddingTop() + measuredHeight;
                int M = nm.M(3.333f);
                float A = zt6.A(16.0f, i, M);
                this.P.getClass();
                float M2 = A - ((nm.M(23.66f) + r6.a) + (nm.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M;
                float M3 = i3 - nm.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + nm.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        nm0 nm0Var = this.y;
        if (nm0Var != null) {
            g(nm0Var.b);
        }
        wp9 wp9Var = this.h;
        if (wp9Var.getVisibility() != 0) {
            wp9Var.setVisibility(0);
            requestLayout();
        }
        wp9Var.P();
        wp9Var.setSelection(wp9Var.length());
    }

    public wp9 getAuthorEditText() {
        return this.h;
    }

    public wp9 getEditText() {
        return this.f;
    }

    public nm0 getRow() {
        return this.y;
    }

    public dr4 getStyleDelegate() {
        return this.f;
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        Layout layout;
        wp9 wp9Var = this.f;
        Layout layout2 = wp9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new dv9(layout2, wp9Var.getPaddingLeft() + wp9Var.getLeft() + linearLayout.getLeft(), wp9Var.getPaddingTop() + wp9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        wp9 wp9Var2 = this.h;
        if (wp9Var2.getVisibility() != 0 || (layout = wp9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new dv9(layout, wp9Var2.getPaddingLeft() + wp9Var2.getLeft(), wp9Var2.getPaddingTop() + wp9Var2.getTop(), (byte) 2));
    }

    public final boolean j() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        nm0 nm0Var = this.y;
        return nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        yv9 yv9Var;
        this.f.setHint(getHint());
        if (z || (yv9Var = this.H) == null) {
            return;
        }
        ((pr9) yv9Var).a.s3.c(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        wp9 wp9Var = this.h;
        if (wp9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        wp9Var.layout(paddingLeft, measuredHeight, wp9Var.getMeasuredWidth() + paddingLeft, wp9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        wp9 wp9Var = this.h;
        if (wp9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        wp9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + wp9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // rle
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof nq9) {
                ((nq9) getBackground()).a(yle.u0(yle.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void v() {
        nm0 nm0Var = this.y;
        if (nm0Var == null || !n(nm0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = dw9.f(this.h.getText());
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            ((TL_iv.pageBlockBlockquote) pageBlock).caption = f;
        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            ((TL_iv.pageBlockPullquote) pageBlock).caption = f;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        rg4 rg4Var = this.P;
        if (rg4Var != null) {
            return drawable == ((uo) rg4Var.e) || drawable == ((vb9) rg4Var.f);
        }
        return false;
    }

    public final void w() {
        nm0 nm0Var = this.y;
        if (nm0Var != null) {
            b(nm0Var.b, this.f.getText());
        }
    }
}
