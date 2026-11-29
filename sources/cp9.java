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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class cp9 extends FrameLayout implements tqb, bpb {
    public zo9 E;
    public boolean F;
    public boolean G;
    public xj9 H;
    public String I;
    public int J;
    public td9 K;
    public Drawable L;
    public cd4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public zl Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final wqb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final fi9 e;
    public final vi9 f;
    public final vi9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public ml0 y;

    public cp9(Context context, wqb wqbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        final byte b = 1;
        this.a0 = new Paint(1);
        this.a = wqbVar;
        setPadding(hm.L(16.0f), hm.L(5.0f), hm.L(16.0f), hm.L(4.66f));
        final byte b2 = 0;
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        t8 t8Var = new t8(this, context);
        this.d = t8Var;
        t8Var.setGravity(8388627);
        t8Var.setPaddingRelative(hm.L(6.0f), 0, 0, 0);
        t8Var.setSingleLine(true);
        t8Var.setIncludeFontPadding(false);
        t8Var.setTextSize(1, 16.0f);
        linearLayout.addView(t8Var, dve.o(18, -2));
        fi9 fi9Var = new fi9(context, wqbVar);
        this.e = fi9Var;
        fi9Var.setVisibility(8);
        fi9Var.setOnClickListener(new uo9(this, b2));
        linearLayout.addView(fi9Var, dve.o(18, -2));
        vi9 vi9Var = new vi9(context, wqbVar);
        this.f = vi9Var;
        vi9Var.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        vi9Var.setListener(new xo9(this));
        vi9Var.setDelegate(new ev3(this) { // from class: vo9
            public final /* synthetic */ cp9 b;

            {
                this.b = this;
            }

            @Override // ev3
            public final void c() {
                byte b3 = b2;
                cp9 cp9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!cp9Var.T && cp9Var.y != null) {
                            cp9Var.K();
                            cp9.b(cp9Var.y.b, cp9Var.f.getText());
                            zo9 zo9Var = cp9Var.E;
                            if (zo9Var != null) {
                                ((rk9) zo9Var).a.Y3();
                                break;
                            }
                        }
                        break;
                    default:
                        if (cp9Var.y != null) {
                            cp9Var.v();
                            zo9 zo9Var2 = cp9Var.E;
                            if (zo9Var2 != null) {
                                ((rk9) zo9Var2).a.Y3();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        vi9Var.setOnFocusChangeListener(new ut0(this, (byte) 17));
        linearLayout.addView(vi9Var, dve.l(1.0f, 0, -2));
        addView(linearLayout, dve.e(-1, -2, 51));
        vi9 vi9Var2 = new vi9(context, wqbVar);
        this.h = vi9Var2;
        vi9Var2.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(1.0f));
        vi9Var2.setAllowNewlines(false);
        vi9Var2.setInputType(147457);
        vi9Var2.setListener(new yo9(this));
        vi9Var2.setDelegate(new ev3(this) { // from class: vo9
            public final /* synthetic */ cp9 b;

            {
                this.b = this;
            }

            @Override // ev3
            public final void c() {
                byte b3 = b;
                cp9 cp9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!cp9Var.T && cp9Var.y != null) {
                            cp9Var.K();
                            cp9.b(cp9Var.y.b, cp9Var.f.getText());
                            zo9 zo9Var = cp9Var.E;
                            if (zo9Var != null) {
                                ((rk9) zo9Var).a.Y3();
                                break;
                            }
                        }
                        break;
                    default:
                        if (cp9Var.y != null) {
                            cp9Var.v();
                            zo9 zo9Var2 = cp9Var.E;
                            if (zo9Var2 != null) {
                                ((rk9) zo9Var2).a.Y3();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        vi9Var2.setVisibility(8);
        addView(vi9Var2, dve.e(-1, -2, 51));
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
        pageBlock.text = ep9.f(charSequence);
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
        ml0 ml0Var = this.y;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return nd6.M0(ml0Var.p ? 2131753975 : 2131753991, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return nd6.M0(2131753990, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return nd6.M0(2131753989, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return nd6.M0(2131753988, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return nd6.M0(2131753987, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return nd6.M0(2131753986, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return nd6.M0(2131753980, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return nd6.M0(2131753977, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return nd6.M0(2131753977, null);
            }
            if (ml0Var.q) {
                return nd6.M0(2131753976, null);
            }
        }
        return null;
    }

    public static TL_iv.RichText h(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return ((TL_iv.pageBlockPullquote) pageBlock).caption;
        }
        return null;
    }

    public static boolean j(vi9 vi9Var, int i, int i2, int i3, int i4) {
        return vi9Var.length() == 0 && i3 >= i && i3 <= vi9Var.getWidth() + i && i4 >= i2 && i4 <= vi9Var.getHeight() + i2;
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

    public static bp9 q(ml0 ml0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || ml0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new bp9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new bp9(u(charAt - '0'), ml0Var.c, ml0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new bp9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new bp9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new bp9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new bp9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(op7.E1);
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
                return new bp9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new bp9(t(i3, i), 0, 0);
    }

    public static bp9 r(ml0 ml0Var, String str) {
        int length;
        char charAt;
        if (ml0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = ml0Var.b;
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
            return new bp9(u(i2), ml0Var.c, ml0Var.d);
        }
        if (!z) {
            return null;
        }
        if (ml0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new bp9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new bp9(pageblockblockquote, 0, 0);
            }
        }
        if (ml0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (ml0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (ml0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new bp9(pageblockparagraph2, 1, 1);
        }
        if (ml0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new bp9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new bp9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static bp9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new bp9(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
            pagetablerow.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                pagetablerow.cells.add(amb.f());
            }
            pageblocktable.rows.add(pagetablerow);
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

    public static boolean x(vi9 vi9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = vi9Var.getLayout();
        if (layout != null && vi9Var.length() != 0) {
            int paddingLeft = i3 - (vi9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (vi9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int L = hm.L(24.0f);
                int max = Math.max(0, (vi9Var.getWidth() - vi9Var.getPaddingLeft()) - vi9Var.getPaddingRight());
                float f = L;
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
        return ep9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return ep9.r(pageBlock.text, pageBlock, true);
    }

    public final void A() {
        this.f.O();
    }

    public final void B() {
        Runnable runnable = this.H;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.H = null;
        }
        ml0 ml0Var = this.y;
        byte b = 1;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                xj9 xj9Var = new xj9(this, b);
                this.H = xj9Var;
                postDelayed(xj9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (ml2 ml2Var : (ml2[]) text.getSpans(0, text.length(), ml2.class)) {
                text.removeSpan(ml2Var);
            }
        }
        this.I = null;
    }

    public final void C(ci9 ci9Var) {
        if (this.E == null || this.y == null || ci9Var == null) {
            return;
        }
        List<String> list = ci9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((rk9) this.E).c(this.y, p);
                return;
            }
            bp9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, te4.o(str, " "));
            }
            if (q != null) {
                ((rk9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        ml0 ml0Var = this.y;
        if (ml0Var != null && hl9.A3(ml0Var.b) && um8.A(editable)) {
            vi9 vi9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = vi9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((vi9Var.getTextSize() * 0.85f) / 1.2f));
            for (rw3 rw3Var : (rw3[]) editable.getSpans(0, editable.length(), rw3.class)) {
                rw3Var.b = 0.85f;
            }
            for (hn hnVar : (hn[]) editable.getSpans(0, editable.length(), hn.class)) {
                hnVar.replaceFontMetrics(fontMetricsInt);
                hnVar.setSize(max);
            }
        }
    }

    public final void F() {
        zo9 zo9Var;
        ml0 ml0Var = this.y;
        if (ml0Var == null || ml0Var.c <= 0 || (zo9Var = this.E) == null) {
            return;
        }
        int b = ((rk9) zo9Var).b(ml0Var);
        int a = ((rk9) this.E).a(this.y);
        ml0 ml0Var2 = this.y;
        if (ml0Var2.n) {
            b = ml0Var2.l <= 0 ? 0 : hm.L(((r0 - 1) << 4) + 10);
        }
        ml0 ml0Var3 = this.y;
        if (ml0Var3.o) {
            a = ml0Var3.m <= 0 ? 0 : hm.L(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        ml0 ml0Var = this.y;
        vi9 vi9Var = this.f;
        vi9 vi9Var2 = this.h;
        if (ml0Var != null && n(ml0Var.b) && (vi9Var.length() > 0 || vi9Var2.length() > 0)) {
            if (vi9Var2.getVisibility() != 0) {
                vi9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (vi9Var2.getVisibility() != 8) {
            if (vi9Var2.isFocused()) {
                vi9Var.requestFocus();
            }
            vi9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        vi9 vi9Var = this.f;
        if (vi9Var.getText() != null) {
            Editable text = vi9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = vi9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                zl zlVar = this.Q;
                if (zlVar != null) {
                    text.removeSpan(zlVar);
                }
                if (i2 >= 0) {
                    zl zlVar2 = this.Q;
                    if (zlVar2 == null) {
                        zlVar2 = new zl(this, (byte) 2);
                        this.Q = zlVar2;
                    }
                    text.setSpan(zlVar2, i2, i, 33);
                }
                this.T = false;
                this.R = i2;
                this.S = i;
            } catch (Throwable th) {
                this.T = false;
                throw th;
            }
        }
    }

    public final void I() {
        this.f.updateColors();
        vi9 vi9Var = this.h;
        if (vi9Var != null) {
            vi9Var.updateColors();
        }
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.d.setTextColor(brb.v0(i, wqbVar));
        if (this.L != null) {
            int v0 = brb.v0(brb.Fi, wqbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        td9 td9Var = this.K;
        if (td9Var != null) {
            x0f.a(td9Var, wqbVar);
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
            hm.B2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = brb.i6;
            asb.R(linearLayout3, brb.Y(brb.v0(i, this.a), hm.L(3.0f), hm.L(3.0f)), null, asb.M(i), this.a);
            this.s.setPadding(hm.L(6.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
            addView(this.s, dve.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, dve.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, dve.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            kp8 kp8Var = tl2.a;
            synchronized (kp8Var.a) {
                if (!kp8Var.f) {
                    kp8Var.b.execute(new fp8(kp8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new uo9(this, b));
            this.s.setOnLongClickListener(new wo9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = brb.G6;
        brb.p1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, brb.v0(i2, this.a));
        wrb K = asb.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        wqb wqbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = asb.P(i3, -1, 2, f, wqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        asb.N(imageView2, 5, i3, -1, 2, f, wqbVar, P, porterDuffColorFilter).h = mode;
        asb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(nd6.M0(2131753978, null));
        } else {
            textView2.setText(p67.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        ml0 ml0Var = this.y;
        boolean z = false;
        if (ml0Var != null && ml0Var.d > 0) {
            vi9 vi9Var = this.f;
            if (vi9Var.length() > 0 && (vi9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? hm.o() : null);
        ml0 ml0Var2 = this.y;
        if (ml0Var2 == null || ml0Var2.d <= 0) {
            return;
        }
        a(ml0Var2);
    }

    public final void a(ml0 ml0Var) {
        int e;
        int i;
        ml0 ml0Var2;
        int i2;
        int i3 = ml0Var.c;
        fi9 fi9Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            fi9Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = hm.L(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (ml0Var.e) {
            t8Var.setVisibility(8);
            fi9Var.setVisibility(0);
            ((CheckBoxBase) fi9Var.b).f(-1, ml0Var.f, false);
            return;
        }
        fi9Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (ml0Var.d == 0) {
            e = hm.L(18.0f);
        } else {
            zo9 zo9Var = this.E;
            if (zo9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((rk9) zo9Var).a.t3;
                int indexOf = arrayList.indexOf(ml0Var);
                if (indexOf < 0 || (i = ml0Var.c) <= 0 || ml0Var.d <= 0) {
                    e = ow6.e(10.0f, (int) Math.ceil(paint.measureText(mk9.l(new StringBuilder(), ml0Var.d, "."))), hm.L(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        ml0 ml0Var3 = (ml0) arrayList.get(i4 - 1);
                        int i5 = ml0Var3.c;
                        if (i5 < i || (i5 == i && ml0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (ml0Var2 = (ml0) arrayList.get(i6)).c) >= i && (i2 != i || ml0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(hm.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        ml0 ml0Var4 = (ml0) arrayList.get(i4);
                        if (ml0Var4.c == i && ml0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(ml0Var4.d + "."));
                        }
                        i4++;
                    }
                    e = ow6.e(10.0f, (int) Math.ceil(f), hm.L(28.0f));
                }
            } else {
                int L = hm.L(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = ow6.e(10.0f, (int) Math.ceil(paint3.measureText(ml0Var.d + ".")), L);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        t8Var.setText(ml0Var.d == 0 ? "" : mk9.l(new StringBuilder(), ml0Var.d, "."));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Fi));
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
    public final void d(ml0 ml0Var, zo9 zo9Var, boolean z) {
        float f;
        float f2;
        ml0 ml0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = ml0Var;
        this.E = zo9Var;
        this.F = z;
        this.S = -1;
        this.R = -1;
        TL_iv.PageBlock pageBlock = ml0Var.b;
        vi9 vi9Var = this.f;
        vi9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = ml0Var.b;
        int i = rha.S0;
        vi9Var.setCenterEmptyHint(false);
        vi9Var.setHint(getHint());
        vi9Var.setTextColorKey(brb.G6);
        vi9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(hm.L(16.0f), hm.L(31.0f), hm.L(16.0f), hm.L(19.0f));
            vi9Var.setInputType(655505);
            vi9Var.setAllowNewlines(true);
            vi9Var.setSoftEnterNewline(false);
            vi9Var.setGravity(8388659);
            vi9Var.setTextSize(1, i - 1);
            vi9Var.setTypeface(Typeface.MONOSPACE);
            vi9Var.setLineSpacing(vi9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            vi9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                vi9Var.setInputType(147457);
                vi9Var.setAllowNewlines(false);
                vi9Var.setSoftEnterNewline(false);
                vi9Var.setGravity(8388659);
                setPadding(hm.L(28.0f), hm.L(16.0f), hm.L(24.0f), hm.L(16.0f));
                vi9Var.setTextSize(1, Math.max(8, i - 2));
                vi9Var.setTypeface(null);
                vi9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    vi9Var.setInputType(147457);
                    vi9Var.setAllowNewlines(false);
                    vi9Var.setSoftEnterNewline(false);
                    vi9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(hm.L(16.0f), hm.L(z4 ? 11.0f : 5.0f), hm.L(16.0f), hm.L(z4 ? 7.0f : 4.66f));
                    ml0 ml0Var3 = this.y;
                    if (ml0Var3 != null && ml0Var3.c > 0) {
                        int L = hm.L(16.0f);
                        zo9 zo9Var2 = this.E;
                        int b = zo9Var2 != null ? ((rk9) zo9Var2).b(this.y) : hm.L(8.0f);
                        int L2 = hm.L(16.0f);
                        zo9 zo9Var3 = this.E;
                        setPadding(L, b, L2, zo9Var3 != null ? ((rk9) zo9Var3).a(this.y) : hm.L(11.0f));
                    }
                    if (z3) {
                        vi9Var.setTextSize(1, i + 3);
                        vi9Var.setTypeface(hm.n1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        vi9Var.setTextSize(1, i + 2);
                        vi9Var.setTypeface(hm.n1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        vi9Var.setTextSize(1, i + 1);
                        vi9Var.setTypeface(hm.n1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        vi9Var.setTextSize(1, i);
                        vi9Var.setTypeface(hm.n1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        vi9Var.setTextSize(1, i - 1);
                        vi9Var.setTypeface(hm.n1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        vi9Var.setTextSize(1, i - 2);
                        vi9Var.setTypeface(hm.n1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        vi9Var.setTextSize(1, i - 2);
                        vi9Var.setTypeface(null);
                        vi9Var.setTextColorKey(brb.Pd);
                    } else {
                        vi9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (ml0Var2 = this.y) == null || ml0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        vi9Var.setTypeface(null);
                    }
                    vi9Var.setAccentHint(false);
                    c = x0f.c(ml0Var);
                    int d = x0f.d(ml0Var);
                    if (c <= 0 || d > 0) {
                        z2 = ml0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (ml0Var.n) {
                            paddingTop = (ml0Var.l <= 0 ? 0 : hm.L(((r7 - 1) << 4) + 10)) + (z2 ? hm.L(f2) : 0);
                        }
                        if (ml0Var.o) {
                            paddingBottom = ml0Var.m <= 0 ? 0 : hm.L(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += hm.L(f);
                            d += hm.L(f);
                        }
                        if (nd6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(ml0Var);
                    J(ml0Var.b, false);
                    if (!String.valueOf(vi9Var.getText()).equals(y(ml0Var.b))) {
                        SpannableStringBuilder z5 = z(ml0Var.b);
                        if (hl9.A3(ml0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            ep9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            ep9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        vi9Var.setTextSilently(uw3.n(spannableStringBuilder, vi9Var.getPaint().getFontMetricsInt(), false, null, 0, hl9.A3(ml0Var.b) ? 0.85f : 1.0f, 0));
                        D(vi9Var.getText());
                        vi9Var.f();
                        this.I = null;
                    }
                    D(vi9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = ml0Var.b;
                    n = n(pageBlock3);
                    vi9 vi9Var2 = this.h;
                    if (n) {
                        vi9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        vi9Var2.setTextSize(1, Math.max(8, rha.S0 - 2));
                        vi9Var2.setTypeface(hm.n1("fonts/rmedium.ttf"));
                        vi9Var2.setTextColorKey(brb.Fi);
                        vi9Var2.setAccentHint(true);
                        vi9Var2.setHint(nd6.M0(2131753981, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            vi9Var2.setGravity(49);
                        } else {
                            vi9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(vi9Var2.getText()).equals(ep9.l(h(pageBlock3)))) {
                            vi9Var2.setTextSilently(uw3.m(ep9.r(h(pageBlock3), null, true), vi9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            vi9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                vi9Var.setInputType(147457);
                vi9Var.setAllowNewlines(false);
                vi9Var.setSoftEnterNewline(true);
                vi9Var.setGravity(49);
                vi9Var.setCenterEmptyHint(true);
                setPadding(hm.L(40.0f), hm.L(16.0f), hm.L(40.0f), hm.L(16.0f));
                vi9Var.setTextSize(1, Math.max(8, i - 2));
                vi9Var.setTypeface(hm.n1("fonts/ritalic.ttf"));
                vi9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = x0f.c(ml0Var);
        int d2 = x0f.d(ml0Var);
        if (c <= 0) {
        }
        z2 = ml0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (ml0Var.n) {
        }
        if (ml0Var.o) {
        }
        if (z2) {
        }
        if (nd6.a0) {
        }
        a(ml0Var);
        J(ml0Var.b, false);
        if (!String.valueOf(vi9Var.getText()).equals(y(ml0Var.b))) {
        }
        D(vi9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = ml0Var.b;
        n = n(pageBlock32);
        vi9 vi9Var22 = this.h;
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
        vi9 vi9Var;
        float f;
        cpb textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        ml0 ml0Var = this.y;
        Paint paint = this.a0;
        LinearLayout linearLayout = this.b;
        wqb wqbVar = this.a;
        vi9 vi9Var2 = this.f;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(brb.v0(brb.ol, wqbVar));
                int c = x0f.c(this.y);
                int d = x0f.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int L = hm.L(16.0f) + c;
                    int L2 = hm.L(16.0f) + d;
                    i = nd6.a0 ? L2 : L;
                    int width2 = getWidth();
                    if (!nd6.a0) {
                        L = L2;
                    }
                    width = width2 - L;
                } else {
                    i = 0;
                }
                float L3 = (i > 0 || width < getWidth()) ? hm.L(8.0f) : 0;
                vi9Var = vi9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, hm.L(7.0f), width, getHeight() - hm.L(7.0f), L3, L3, paint);
            } else {
                vi9Var = vi9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.K == null) {
                        td9 td9Var = new td9(this);
                        this.K = td9Var;
                        td9Var.a(null, null, null, this.a, 1);
                        x0f.a(this.K, wqbVar);
                    }
                    RectF rectF = hm.P;
                    rectF.set(hm.L(16.0f), hm.L(8.0f), getWidth() - hm.L(16.0f), getHeight() - hm.L(8.0f));
                    float floor = (float) Math.floor(rha.U0 / 3.0f);
                    canvas3 = canvas;
                    this.K.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.K.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.K == null) {
                            td9 td9Var2 = new td9(this);
                            this.K = td9Var2;
                            td9Var2.a(null, null, null, this.a, 1);
                            x0f.a(this.K, wqbVar);
                        }
                        if (this.L == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.L = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.Fi, wqbVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = vi9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + vi9Var.getPaddingLeft() + vi9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + vi9Var.getPaddingLeft() + vi9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (vi9Var.getHint() != null) {
                            float measureText = vi9Var.getPaint().measureText(vi9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + hm.L(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + hm.L(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        vi9 vi9Var3 = this.h;
                        if (vi9Var3.getVisibility() == 0) {
                            Layout layout2 = vi9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + vi9Var3.getPaddingLeft() + vi9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + vi9Var3.getPaddingLeft() + vi9Var3.getLeft());
                                }
                            } else if (vi9Var3.getHint() != null) {
                                float measureText2 = vi9Var3.getPaint().measureText(vi9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + hm.L(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + hm.L(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float L4 = width3 - hm.L(30.0f);
                            float L5 = hm.L(30.0f) + f4;
                            float floor2 = (float) Math.floor(rha.U0 / 2.0f);
                            int L6 = hm.L(8.0f);
                            int height = getHeight() - hm.L(8.0f);
                            RectF rectF2 = hm.P;
                            f = 2.0f;
                            rectF2.set(L4, L6, L5, height);
                            this.K.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) L4;
                            this.L.setBounds(hm.L(8.0f) + i4, hm.L(7.0f) + L6, this.L.getIntrinsicWidth() + hm.L(8.0f) + i4, this.L.getIntrinsicHeight() + hm.L(7.0f) + L6);
                            canvas2.scale(-1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) L5;
                            this.L.setBounds((i5 - hm.L(8.0f)) - this.L.getIntrinsicWidth(), (height - hm.L(7.0f)) - this.L.getIntrinsicHeight(), i5 - hm.L(8.0f), height - hm.L(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            if (this.W) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = vi9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + vi9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + vi9Var.getPaddingLeft() + vi9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + vi9Var.getPaddingLeft() + vi9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + vi9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float L7 = width4 - hm.L(4.0f);
                                    paint.setColor(brb.p1(0.05f, brb.v0(brb.G6, wqbVar)));
                                    canvas2.drawRoundRect(L7, height2 - hm.L(f), f2 + hm.L(4.0f), f3 + hm.L(f), hm.L(4.0f), hm.L(4.0f), paint);
                                }
                            }
                            zo9 zo9Var = this.E;
                            textSelectionHelper = zo9Var == null ? ((rk9) zo9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                k(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    mpb mpbVar = (mpb) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(mpbVar.getX(), mpbVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.M == null) {
                                this.M = new cd4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int v0 = brb.v0(brb.Fi, wqbVar);
                            int L8 = hm.L(3.333f);
                            this.M.c(canvas2, this.N, ow6.x(16.0f, getWidth(), L8), ow6.x(8.0f, getHeight(), L8), v0, pageblockblockquote.collapsed, i());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            vi9Var = vi9Var2;
        }
        f = 2.0f;
        if (this.W) {
        }
        zo9 zo9Var2 = this.E;
        if (zo9Var2 == null) {
        }
        if (textSelectionHelper != null) {
        }
        super.dispatchDraw(canvas);
        if (m()) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (i() && this.M != null) {
            boolean contains = this.N.contains(motionEvent.getX(), motionEvent.getY());
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3 && this.O) {
                            this.O = false;
                            this.M.d(false);
                            return true;
                        }
                    } else if (this.O) {
                        this.M.d(contains);
                        return true;
                    }
                } else if (this.O) {
                    this.O = false;
                    this.M.d(false);
                    if (contains && m()) {
                        ((TL_iv.pageBlockBlockquote) this.y.b).collapsed = !r6.collapsed;
                        H();
                        invalidate();
                        zo9 zo9Var = this.E;
                        if (zo9Var != null) {
                            hl9 hl9Var = ((rk9) zo9Var).a;
                            uj9 uj9Var = hl9Var.R3;
                            if (uj9Var != null) {
                                uj9Var.g();
                            }
                            hl9Var.p3.onContentChanged();
                        }
                    }
                    return true;
                }
            } else if (contains) {
                this.O = true;
                this.M.d(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e(int i, int i2) {
        Layout layout;
        if (i()) {
            vi9 vi9Var = this.h;
            if (vi9Var.getVisibility() == 0 && (layout = vi9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new cd4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + vi9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + vi9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + vi9Var.getPaddingTop() + measuredHeight;
                int L = hm.L(3.333f);
                float x = ow6.x(16.0f, i, L);
                this.M.getClass();
                float L2 = x - ((hm.L(23.66f) + r6.a) + (hm.L(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - L;
                float L3 = i3 - hm.L(17.66f);
                float f = i3;
                boolean z = lineRight > L2;
                boolean z2 = lineBottom > L3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + hm.L(4.0f)) + r9) + L) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        ml0 ml0Var = this.y;
        if (ml0Var != null) {
            g(ml0Var.b);
        }
        vi9 vi9Var = this.h;
        if (vi9Var.getVisibility() != 0) {
            vi9Var.setVisibility(0);
            requestLayout();
        }
        vi9Var.O();
        vi9Var.setSelection(vi9Var.length());
    }

    public vi9 getAuthorEditText() {
        return this.h;
    }

    public vi9 getEditText() {
        return this.f;
    }

    public ml0 getRow() {
        return this.y;
    }

    public nn4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        Layout layout;
        vi9 vi9Var = this.f;
        Layout layout2 = vi9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new eo9(layout2, vi9Var.getPaddingLeft() + vi9Var.getLeft() + linearLayout.getLeft(), vi9Var.getPaddingTop() + vi9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        vi9 vi9Var2 = this.h;
        if (vi9Var2.getVisibility() != 0 || (layout = vi9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new eo9(layout, vi9Var2.getPaddingLeft() + vi9Var2.getLeft(), vi9Var2.getPaddingTop() + vi9Var2.getTop(), (byte) 2));
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        ml0 ml0Var = this.y;
        return ml0Var != null && (ml0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        zo9 zo9Var;
        this.f.setHint(getHint());
        if (z || (zo9Var = this.E) == null) {
            return;
        }
        ((rk9) zo9Var).a.p3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        vi9 vi9Var = this.h;
        if (vi9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        vi9Var.layout(paddingLeft, measuredHeight, vi9Var.getMeasuredWidth() + paddingLeft, vi9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        vi9 vi9Var = this.h;
        if (vi9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        vi9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + vi9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
        int e = e(size, paddingBottom);
        this.P = e;
        setMeasuredDimension(size, paddingBottom + e);
    }

    public void setLocked(boolean z) {
        this.f.setLocked(z);
        this.h.setLocked(z);
    }

    public void setShowCommandBackground(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        invalidate();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof nj9) {
                ((nj9) getBackground()).a(brb.v0(brb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void v() {
        ml0 ml0Var = this.y;
        if (ml0Var == null || !n(ml0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = ep9.f(this.h.getText());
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
        cd4 cd4Var = this.M;
        if (cd4Var != null) {
            return drawable == ((io) cd4Var.e) || drawable == ((d49) cd4Var.f);
        }
        return false;
    }

    public final void w() {
        ml0 ml0Var = this.y;
        if (ml0Var != null) {
            b(ml0Var.b, this.f.getText());
        }
    }
}
