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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kt9 extends FrameLayout implements kvb, stb {
    public ht9 E;
    public boolean F;
    public boolean G;
    public fo9 H;
    public String I;
    public int J;
    public ai9 K;
    public Drawable L;
    public ff4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public ml Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final nvb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final v8 d;
    public final ox8 e;
    public final en9 f;
    public final en9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public ql0 y;

    public kt9(Context context, nvb nvbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        final byte b = 1;
        this.a0 = new Paint(1);
        this.a = nvbVar;
        setPadding(ul.M(16.0f), ul.M(5.0f), ul.M(16.0f), ul.M(4.66f));
        final byte b2 = 0;
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        v8 v8Var = new v8(this, context);
        this.d = v8Var;
        v8Var.setGravity(8388627);
        v8Var.setPaddingRelative(ul.M(6.0f), 0, 0, 0);
        v8Var.setSingleLine(true);
        v8Var.setIncludeFontPadding(false);
        v8Var.setTextSize(1, 16.0f);
        linearLayout.addView(v8Var, n0f.o(18, -2));
        ox8 ox8Var = new ox8(context, nvbVar);
        this.e = ox8Var;
        ox8Var.setVisibility(8);
        ox8Var.setOnClickListener(new bt9(this, b2));
        linearLayout.addView(ox8Var, n0f.o(18, -2));
        en9 en9Var = new en9(context, nvbVar);
        this.f = en9Var;
        en9Var.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        en9Var.setListener(new ft9(this));
        en9Var.setDelegate(new dw3(this) { // from class: ct9
            public final /* synthetic */ kt9 b;

            {
                this.b = this;
            }

            @Override // dw3
            public final void n() {
                byte b3 = b2;
                kt9 kt9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!kt9Var.T && kt9Var.y != null) {
                            kt9Var.K();
                            kt9.b(kt9Var.y.b, kt9Var.f.getText());
                            ht9 ht9Var = kt9Var.E;
                            if (ht9Var != null) {
                                ((yo9) ht9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (kt9Var.y != null) {
                            kt9Var.v();
                            ht9 ht9Var2 = kt9Var.E;
                            if (ht9Var2 != null) {
                                ((yo9) ht9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        en9Var.setOnFocusChangeListener(new xt0(this, (byte) 17));
        linearLayout.addView(en9Var, n0f.l(1.0f, 0, -2));
        addView(linearLayout, n0f.e(-1, -2, 51));
        en9 en9Var2 = new en9(context, nvbVar);
        this.h = en9Var2;
        en9Var2.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(1.0f));
        en9Var2.setAllowNewlines(false);
        en9Var2.setInputType(147457);
        en9Var2.setListener(new gt9(this));
        en9Var2.setDelegate(new dw3(this) { // from class: ct9
            public final /* synthetic */ kt9 b;

            {
                this.b = this;
            }

            @Override // dw3
            public final void n() {
                byte b3 = b;
                kt9 kt9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!kt9Var.T && kt9Var.y != null) {
                            kt9Var.K();
                            kt9.b(kt9Var.y.b, kt9Var.f.getText());
                            ht9 ht9Var = kt9Var.E;
                            if (ht9Var != null) {
                                ((yo9) ht9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (kt9Var.y != null) {
                            kt9Var.v();
                            ht9 ht9Var2 = kt9Var.E;
                            if (ht9Var2 != null) {
                                ((yo9) ht9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        en9Var2.setVisibility(8);
        addView(en9Var2, n0f.e(-1, -2, 51));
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
        pageBlock.text = mt9.f(charSequence);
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
        ql0 ql0Var = this.y;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return fg6.M0(ql0Var.p ? 2131753999 : 2131754015, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return fg6.M0(2131754014, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return fg6.M0(2131754013, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return fg6.M0(2131754012, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return fg6.M0(2131754011, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return fg6.M0(2131754010, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return fg6.M0(2131754004, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return fg6.M0(2131754001, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return fg6.M0(2131754001, null);
            }
            if (ql0Var.q) {
                return fg6.M0(2131754000, null);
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

    public static boolean k(en9 en9Var, int i, int i2, int i3, int i4) {
        return en9Var.length() == 0 && i3 >= i && i3 <= en9Var.getWidth() + i && i4 >= i2 && i4 <= en9Var.getHeight() + i2;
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

    public static jt9 q(ql0 ql0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || ql0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new jt9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new jt9(u(charAt - '0'), ql0Var.c, ql0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new jt9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new jt9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new jt9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new jt9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(yt7.E1);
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
                return new jt9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new jt9(t(i3, i), 0, 0);
    }

    public static jt9 r(ql0 ql0Var, String str) {
        int length;
        char charAt;
        if (ql0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = ql0Var.b;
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
            return new jt9(u(i2), ql0Var.c, ql0Var.d);
        }
        if (!z) {
            return null;
        }
        if (ql0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new jt9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new jt9(pageblockblockquote, 0, 0);
            }
        }
        if (ql0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (ql0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (ql0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new jt9(pageblockparagraph2, 1, 1);
        }
        if (ql0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new jt9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new jt9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static jt9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new jt9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(sqb.f());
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

    public static boolean x(en9 en9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = en9Var.getLayout();
        if (layout != null && en9Var.length() != 0) {
            int paddingLeft = i3 - (en9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (en9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = ul.M(24.0f);
                int max = Math.max(0, (en9Var.getWidth() - en9Var.getPaddingLeft()) - en9Var.getPaddingRight());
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
        return mt9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return mt9.r(pageBlock.text, pageBlock, true);
    }

    public final void A() {
        this.f.P();
    }

    public final void B() {
        Runnable runnable = this.H;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.H = null;
        }
        ql0 ql0Var = this.y;
        byte b = 1;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                fo9 fo9Var = new fo9(this, b);
                this.H = fo9Var;
                postDelayed(fo9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (am2 am2Var : (am2[]) text.getSpans(0, text.length(), am2.class)) {
                text.removeSpan(am2Var);
            }
        }
        this.I = null;
    }

    public final void C(mm9 mm9Var) {
        if (this.E == null || this.y == null || mm9Var == null) {
            return;
        }
        List<String> list = mm9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((yo9) this.E).c(this.y, p);
                return;
            }
            jt9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, xg4.o(str, " "));
            }
            if (q != null) {
                ((yo9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        ql0 ql0Var = this.y;
        if (ql0Var != null && op9.F3(ql0Var.b) && er8.A(editable)) {
            en9 en9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = en9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((en9Var.getTextSize() * 0.85f) / 1.2f));
            for (vx3 vx3Var : (vx3[]) editable.getSpans(0, editable.length(), vx3.class)) {
                vx3Var.b = 0.85f;
            }
            for (um umVar : (um[]) editable.getSpans(0, editable.length(), um.class)) {
                umVar.replaceFontMetrics(fontMetricsInt);
                umVar.setSize(max);
            }
        }
    }

    public final void F() {
        ht9 ht9Var;
        ql0 ql0Var = this.y;
        if (ql0Var == null || ql0Var.c <= 0 || (ht9Var = this.E) == null) {
            return;
        }
        int b = ((yo9) ht9Var).b(ql0Var);
        int a = ((yo9) this.E).a(this.y);
        ql0 ql0Var2 = this.y;
        if (ql0Var2.n) {
            b = ql0Var2.l <= 0 ? 0 : ul.M(((r0 - 1) << 4) + 10);
        }
        ql0 ql0Var3 = this.y;
        if (ql0Var3.o) {
            a = ql0Var3.m <= 0 ? 0 : ul.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        ql0 ql0Var = this.y;
        en9 en9Var = this.f;
        en9 en9Var2 = this.h;
        if (ql0Var != null && n(ql0Var.b) && (en9Var.length() > 0 || en9Var2.length() > 0)) {
            if (en9Var2.getVisibility() != 0) {
                en9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (en9Var2.getVisibility() != 8) {
            if (en9Var2.isFocused()) {
                en9Var.requestFocus();
            }
            en9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        en9 en9Var = this.f;
        if (en9Var.getText() != null) {
            Editable text = en9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = en9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                ml mlVar = this.Q;
                if (mlVar != null) {
                    text.removeSpan(mlVar);
                }
                if (i2 >= 0) {
                    ml mlVar2 = this.Q;
                    if (mlVar2 == null) {
                        mlVar2 = new ml(this, (byte) 2);
                        this.Q = mlVar2;
                    }
                    text.setSpan(mlVar2, i2, i, 33);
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
        en9 en9Var = this.h;
        if (en9Var != null) {
            en9Var.updateColors();
        }
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.d.setTextColor(svb.w0(i, nvbVar));
        if (this.L != null) {
            int w0 = svb.w0(svb.Di, nvbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || w0 != this.V) {
                this.U = drawable;
                this.V = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
        }
        ai9 ai9Var = this.K;
        if (ai9Var != null) {
            l6f.a(ai9Var, nvbVar);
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
            ul.D2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = svb.i6;
            qwb.R(linearLayout3, svb.Y(svb.w0(i, this.a), ul.M(3.0f), ul.M(3.0f)), null, qwb.M(i), this.a);
            this.s.setPadding(ul.M(6.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
            addView(this.s, n0f.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, n0f.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, n0f.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            tt8 tt8Var = hm2.a;
            synchronized (tt8Var.a) {
                if (!tt8Var.f) {
                    tt8Var.b.execute(new ot8(tt8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new bt9(this, b));
            this.s.setOnLongClickListener(new dt9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = svb.G6;
        svb.r1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, svb.w0(i2, this.a));
        mwb K = qwb.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        nvb nvbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = qwb.P(i3, -1, 2, f, nvbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        qwb.N(imageView2, 5, i3, -1, 2, f, nvbVar, P, porterDuffColorFilter).h = mode;
        qwb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(fg6.M0(2131754002, null));
        } else {
            textView2.setText(h97.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        ql0 ql0Var = this.y;
        boolean z = false;
        if (ql0Var != null && ql0Var.d > 0) {
            en9 en9Var = this.f;
            if (en9Var.length() > 0 && (en9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? ul.o() : null);
        ql0 ql0Var2 = this.y;
        if (ql0Var2 == null || ql0Var2.d <= 0) {
            return;
        }
        a(ql0Var2);
    }

    public final void a(ql0 ql0Var) {
        int e;
        int i;
        ql0 ql0Var2;
        int i2;
        int i3 = ql0Var.c;
        ox8 ox8Var = this.e;
        v8 v8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            v8Var.setVisibility(8);
            ox8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = ul.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (ql0Var.e) {
            v8Var.setVisibility(8);
            ox8Var.setVisibility(0);
            ((CheckBoxBase) ox8Var.b).f(-1, ql0Var.f, false);
            return;
        }
        ox8Var.setVisibility(8);
        v8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) v8Var.getLayoutParams();
        if (ql0Var.d == 0) {
            e = ul.M(18.0f);
        } else {
            ht9 ht9Var = this.E;
            if (ht9Var != null) {
                TextPaint paint = v8Var.getPaint();
                ArrayList arrayList = ((yo9) ht9Var).a.u3;
                int indexOf = arrayList.indexOf(ql0Var);
                if (indexOf < 0 || (i = ql0Var.c) <= 0 || ql0Var.d <= 0) {
                    e = ez6.e(10.0f, (int) Math.ceil(paint.measureText(to9.l(new StringBuilder(), ql0Var.d, "."))), ul.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        ql0 ql0Var3 = (ql0) arrayList.get(i4 - 1);
                        int i5 = ql0Var3.c;
                        if (i5 < i || (i5 == i && ql0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (ql0Var2 = (ql0) arrayList.get(i6)).c) >= i && (i2 != i || ql0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(ul.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        ql0 ql0Var4 = (ql0) arrayList.get(i4);
                        if (ql0Var4.c == i && ql0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(ql0Var4.d + "."));
                        }
                        i4++;
                    }
                    e = ez6.e(10.0f, (int) Math.ceil(f), ul.M(28.0f));
                }
            } else {
                int M = ul.M(28.0f);
                TextPaint paint3 = v8Var.getPaint();
                e = ez6.e(10.0f, (int) Math.ceil(paint3.measureText(ql0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            v8Var.setLayoutParams(layoutParams2);
        }
        v8Var.setText(ql0Var.d == 0 ? "" : to9.l(new StringBuilder(), ql0Var.d, "."));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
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
    public final void d(ql0 ql0Var, ht9 ht9Var, boolean z) {
        float f;
        float f2;
        ql0 ql0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = ql0Var;
        this.E = ht9Var;
        this.F = z;
        this.S = -1;
        this.R = -1;
        TL_iv.PageBlock pageBlock = ql0Var.b;
        en9 en9Var = this.f;
        en9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = ql0Var.b;
        int i = fma.R0;
        en9Var.setCenterEmptyHint(false);
        en9Var.setHint(getHint());
        en9Var.setTextColorKey(svb.G6);
        en9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(ul.M(16.0f), ul.M(31.0f), ul.M(16.0f), ul.M(19.0f));
            en9Var.setInputType(655505);
            en9Var.setAllowNewlines(true);
            en9Var.setSoftEnterNewline(false);
            en9Var.setGravity(8388659);
            en9Var.setTextSize(1, i - 1);
            en9Var.setTypeface(Typeface.MONOSPACE);
            en9Var.setLineSpacing(en9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            en9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                en9Var.setInputType(147457);
                en9Var.setAllowNewlines(false);
                en9Var.setSoftEnterNewline(false);
                en9Var.setGravity(8388659);
                setPadding(ul.M(28.0f), ul.M(16.0f), ul.M(24.0f), ul.M(16.0f));
                en9Var.setTextSize(1, Math.max(8, i - 2));
                en9Var.setTypeface(null);
                en9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    en9Var.setInputType(147457);
                    en9Var.setAllowNewlines(false);
                    en9Var.setSoftEnterNewline(false);
                    en9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(ul.M(16.0f), ul.M(z4 ? 11.0f : 5.0f), ul.M(16.0f), ul.M(z4 ? 7.0f : 4.66f));
                    ql0 ql0Var3 = this.y;
                    if (ql0Var3 != null && ql0Var3.c > 0) {
                        int M = ul.M(16.0f);
                        ht9 ht9Var2 = this.E;
                        int b = ht9Var2 != null ? ((yo9) ht9Var2).b(this.y) : ul.M(8.0f);
                        int M2 = ul.M(16.0f);
                        ht9 ht9Var3 = this.E;
                        setPadding(M, b, M2, ht9Var3 != null ? ((yo9) ht9Var3).a(this.y) : ul.M(11.0f));
                    }
                    if (z3) {
                        en9Var.setTextSize(1, i + 3);
                        en9Var.setTypeface(ul.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        en9Var.setTextSize(1, i + 2);
                        en9Var.setTypeface(ul.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        en9Var.setTextSize(1, i + 1);
                        en9Var.setTypeface(ul.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        en9Var.setTextSize(1, i);
                        en9Var.setTypeface(ul.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        en9Var.setTextSize(1, i - 1);
                        en9Var.setTypeface(ul.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        en9Var.setTextSize(1, i - 2);
                        en9Var.setTypeface(ul.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        en9Var.setTextSize(1, i - 2);
                        en9Var.setTypeface(null);
                        en9Var.setTextColorKey(svb.Pd);
                    } else {
                        en9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (ql0Var2 = this.y) == null || ql0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        en9Var.setTypeface(null);
                    }
                    en9Var.setAccentHint(false);
                    c = l6f.c(ql0Var);
                    int d = l6f.d(ql0Var);
                    if (c <= 0 || d > 0) {
                        z2 = ql0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (ql0Var.n) {
                            paddingTop = (ql0Var.l <= 0 ? 0 : ul.M(((r7 - 1) << 4) + 10)) + (z2 ? ul.M(f2) : 0);
                        }
                        if (ql0Var.o) {
                            paddingBottom = ql0Var.m <= 0 ? 0 : ul.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += ul.M(f);
                            d += ul.M(f);
                        }
                        if (fg6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(ql0Var);
                    J(ql0Var.b, false);
                    if (!String.valueOf(en9Var.getText()).equals(y(ql0Var.b))) {
                        SpannableStringBuilder z5 = z(ql0Var.b);
                        if (op9.F3(ql0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            mt9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            mt9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        en9Var.setTextSilently(yx3.n(spannableStringBuilder, en9Var.getPaint().getFontMetricsInt(), false, null, 0, op9.F3(ql0Var.b) ? 0.85f : 1.0f, 0));
                        D(en9Var.getText());
                        en9Var.f();
                        this.I = null;
                    }
                    D(en9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = ql0Var.b;
                    n = n(pageBlock3);
                    en9 en9Var2 = this.h;
                    if (n) {
                        en9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        en9Var2.setTextSize(1, Math.max(8, fma.R0 - 2));
                        en9Var2.setTypeface(ul.p1("fonts/rmedium.ttf"));
                        en9Var2.setTextColorKey(svb.Di);
                        en9Var2.setAccentHint(true);
                        en9Var2.setHint(fg6.M0(2131754005, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            en9Var2.setGravity(49);
                        } else {
                            en9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(en9Var2.getText()).equals(mt9.l(h(pageBlock3)))) {
                            en9Var2.setTextSilently(yx3.m(mt9.r(h(pageBlock3), null, true), en9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            en9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                en9Var.setInputType(147457);
                en9Var.setAllowNewlines(false);
                en9Var.setSoftEnterNewline(true);
                en9Var.setGravity(49);
                en9Var.setCenterEmptyHint(true);
                setPadding(ul.M(40.0f), ul.M(16.0f), ul.M(40.0f), ul.M(16.0f));
                en9Var.setTextSize(1, Math.max(8, i - 2));
                en9Var.setTypeface(ul.p1("fonts/ritalic.ttf"));
                en9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = l6f.c(ql0Var);
        int d2 = l6f.d(ql0Var);
        if (c <= 0) {
        }
        z2 = ql0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (ql0Var.n) {
        }
        if (ql0Var.o) {
        }
        if (z2) {
        }
        if (fg6.a0) {
        }
        a(ql0Var);
        J(ql0Var.b, false);
        if (!String.valueOf(en9Var.getText()).equals(y(ql0Var.b))) {
        }
        D(en9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = ql0Var.b;
        n = n(pageBlock32);
        en9 en9Var22 = this.h;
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
        en9 en9Var;
        float f;
        ttb textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        ql0 ql0Var = this.y;
        Paint paint = this.a0;
        LinearLayout linearLayout = this.b;
        nvb nvbVar = this.a;
        en9 en9Var2 = this.f;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(svb.w0(svb.ml, nvbVar));
                int c = l6f.c(this.y);
                int d = l6f.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = ul.M(16.0f) + c;
                    int M2 = ul.M(16.0f) + d;
                    i = fg6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!fg6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? ul.M(8.0f) : 0;
                en9Var = en9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, ul.M(7.0f), width, getHeight() - ul.M(7.0f), M3, M3, paint);
            } else {
                en9Var = en9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.K == null) {
                        ai9 ai9Var = new ai9(this);
                        this.K = ai9Var;
                        ai9Var.a(null, null, null, this.a, 1);
                        l6f.a(this.K, nvbVar);
                    }
                    RectF rectF = ul.P;
                    rectF.set(ul.M(16.0f), ul.M(8.0f), getWidth() - ul.M(16.0f), getHeight() - ul.M(8.0f));
                    float floor = (float) Math.floor(fma.T0 / 3.0f);
                    canvas3 = canvas;
                    this.K.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.K.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.K == null) {
                            ai9 ai9Var2 = new ai9(this);
                            this.K = ai9Var2;
                            ai9Var2.a(null, null, null, this.a, 1);
                            l6f.a(this.K, nvbVar);
                        }
                        if (this.L == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.L = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.Di, nvbVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = en9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + en9Var.getPaddingLeft() + en9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + en9Var.getPaddingLeft() + en9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (en9Var.getHint() != null) {
                            float measureText = en9Var.getPaint().measureText(en9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + ul.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + ul.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        en9 en9Var3 = this.h;
                        if (en9Var3.getVisibility() == 0) {
                            Layout layout2 = en9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + en9Var3.getPaddingLeft() + en9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + en9Var3.getPaddingLeft() + en9Var3.getLeft());
                                }
                            } else if (en9Var3.getHint() != null) {
                                float measureText2 = en9Var3.getPaint().measureText(en9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + ul.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + ul.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - ul.M(30.0f);
                            float M5 = ul.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(fma.T0 / 2.0f);
                            int M6 = ul.M(8.0f);
                            int height = getHeight() - ul.M(8.0f);
                            RectF rectF2 = ul.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.K.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.L.setBounds(ul.M(8.0f) + i4, ul.M(7.0f) + M6, this.L.getIntrinsicWidth() + ul.M(8.0f) + i4, this.L.getIntrinsicHeight() + ul.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.L.setBounds((i5 - ul.M(8.0f)) - this.L.getIntrinsicWidth(), (height - ul.M(7.0f)) - this.L.getIntrinsicHeight(), i5 - ul.M(8.0f), height - ul.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            if (this.W) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = en9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + en9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + en9Var.getPaddingLeft() + en9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + en9Var.getPaddingLeft() + en9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + en9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - ul.M(4.0f);
                                    paint.setColor(svb.r1(0.05f, svb.w0(svb.G6, nvbVar)));
                                    canvas2.drawRoundRect(M7, height2 - ul.M(f), f2 + ul.M(4.0f), f3 + ul.M(f), ul.M(4.0f), ul.M(4.0f), paint);
                                }
                            }
                            ht9 ht9Var = this.E;
                            textSelectionHelper = ht9Var == null ? ((yo9) ht9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                j(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    dub dubVar = (dub) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(dubVar.getX(), dubVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.M == null) {
                                this.M = new ff4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int w0 = svb.w0(svb.Di, nvbVar);
                            int M8 = ul.M(3.333f);
                            this.M.c(canvas2, this.N, ez6.x(16.0f, getWidth(), M8), ez6.x(8.0f, getHeight(), M8), w0, pageblockblockquote.collapsed, i());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            en9Var = en9Var2;
        }
        f = 2.0f;
        if (this.W) {
        }
        ht9 ht9Var2 = this.E;
        if (ht9Var2 == null) {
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
                        ht9 ht9Var = this.E;
                        if (ht9Var != null) {
                            op9 op9Var = ((yo9) ht9Var).a;
                            co9 co9Var = op9Var.S3;
                            if (co9Var != null) {
                                co9Var.g();
                            }
                            op9Var.q3.onContentChanged();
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
            en9 en9Var = this.h;
            if (en9Var.getVisibility() == 0 && (layout = en9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new ff4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + en9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + en9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + en9Var.getPaddingTop() + measuredHeight;
                int M = ul.M(3.333f);
                float x = ez6.x(16.0f, i, M);
                this.M.getClass();
                float M2 = x - ((ul.M(23.66f) + r6.a) + (ul.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M;
                float M3 = i3 - ul.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + ul.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        ql0 ql0Var = this.y;
        if (ql0Var != null) {
            g(ql0Var.b);
        }
        en9 en9Var = this.h;
        if (en9Var.getVisibility() != 0) {
            en9Var.setVisibility(0);
            requestLayout();
        }
        en9Var.P();
        en9Var.setSelection(en9Var.length());
    }

    public en9 getAuthorEditText() {
        return this.h;
    }

    public en9 getEditText() {
        return this.f;
    }

    public ql0 getRow() {
        return this.y;
    }

    public op4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        Layout layout;
        en9 en9Var = this.f;
        Layout layout2 = en9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new ls9(layout2, en9Var.getPaddingLeft() + en9Var.getLeft() + linearLayout.getLeft(), en9Var.getPaddingTop() + en9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        en9 en9Var2 = this.h;
        if (en9Var2.getVisibility() != 0 || (layout = en9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new ls9(layout, en9Var2.getPaddingLeft() + en9Var2.getLeft(), en9Var2.getPaddingTop() + en9Var2.getTop(), (byte) 2));
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        ql0 ql0Var = this.y;
        return ql0Var != null && (ql0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        ht9 ht9Var;
        this.f.setHint(getHint());
        if (z || (ht9Var = this.E) == null) {
            return;
        }
        ((yo9) ht9Var).a.q3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        en9 en9Var = this.h;
        if (en9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        en9Var.layout(paddingLeft, measuredHeight, en9Var.getMeasuredWidth() + paddingLeft, en9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        en9 en9Var = this.h;
        if (en9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        en9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + en9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // kvb
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof vn9) {
                ((vn9) getBackground()).a(svb.w0(svb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void v() {
        ql0 ql0Var = this.y;
        if (ql0Var == null || !n(ql0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = mt9.f(this.h.getText());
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
        ff4 ff4Var = this.M;
        if (ff4Var != null) {
            return drawable == ((zn) ff4Var.e) || drawable == ((q89) ff4Var.f);
        }
        return false;
    }

    public final void w() {
        ql0 ql0Var = this.y;
        if (ql0Var != null) {
            b(ql0Var.b, this.f.getText());
        }
    }
}
